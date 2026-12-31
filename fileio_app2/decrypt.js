// Replicates file.io / LimeWire browser-side E2E decryption.
const crypto = require('crypto');
const fs = require('fs');

const passphrase = process.argv[2];
const encryptedFile = process.argv[3];
const outFile = process.argv[4];

const salt = Buffer.from('wvsoOvbI854RHQMiSiPmnw==', 'base64');
const passphraseWrappedPrivateKey = Buffer.from(process.argv[5], 'base64');
const ephemeralPublicKeyPoint = Buffer.from(process.argv[6], 'base64');
const aesCtrIv = Buffer.from('C8aZG384/qPpBzg=', 'base64');

(async () => {
  const subtle = crypto.webcrypto.subtle;

  // 1. PBKDF2 -> AES-KW wrapping key
  const baseKey = await subtle.importKey('raw', new Uint8Array(Buffer.from(passphrase, 'utf8')), 'PBKDF2', false, ['deriveKey']);
  const wrappingKey = await subtle.deriveKey(
    { name: 'PBKDF2', salt: new Uint8Array(salt), iterations: 100000, hash: 'SHA-256' },
    baseKey,
    { name: 'AES-KW', length: 256 },
    true,
    ['wrapKey', 'unwrapKey']
  );

  // 2. AES-KW unwrap -> raw ECDH P-256 private scalar
  const unwrapped = await subtle.unwrapKey(
    'raw',
    new Uint8Array(passphraseWrappedPrivateKey),
    wrappingKey,
    'AES-KW',
    { name: 'AES-CTR' },
    true,
    ['wrapKey']
  );
  const privRaw = new Uint8Array(await subtle.exportKey('raw', unwrapped));
  console.log('Unwrapped private scalar bytes:', privRaw.length);

  // 3. ECDH(P-256): private scalar + ephemeral public key -> shared secret
  const pointRaw = Buffer.from(ephemeralPublicKeyPoint);
  console.log('Ephemeral public key bytes:', pointRaw.length, 'first byte:', pointRaw[0].toString(16));
  const ecdh = crypto.createECDH('prime256v1');
  ecdh.setPrivateKey(Buffer.from(privRaw));
  const sharedSecret = ecdh.computeSecret(pointRaw);
  console.log('ECDH shared secret bytes:', sharedSecret.length);

  // 4. AES-CTR decrypt with 40-bit counter in the last 5 bytes
  const data = fs.readFileSync(encryptedFile);
  const out = Buffer.alloc(data.length);
  let off = 0;
  let blockCounter = 0n;
  const CHUNK = 16 * 1000;
  while (off < data.length) {
    const chunkLen = Math.min(CHUNK, data.length - off);
    const chunk = data.subarray(off, off + chunkLen);
    const c = Number(blockCounter);
    const cb = Buffer.alloc(16);
    aesCtrIv.copy(cb, 0);
    cb.writeUInt32BE(Math.floor(c / 256), 11);
    cb.writeUInt8(c % 256, 15);
    const d = crypto.createDecipheriv('aes-256-ctr', sharedSecret, cb);
    Buffer.concat([d.update(chunk), d.final()]).copy(out, off);
    off += chunkLen;
    blockCounter += BigInt(Math.floor(chunkLen / 16));
  }
  fs.writeFileSync(outFile, out);
  console.log('Decrypted', out.length, 'bytes ->', outFile);
  console.log('First bytes:', out.subarray(0, 8).toString('hex'));
})().catch(e => { console.error(e); process.exit(1); });
