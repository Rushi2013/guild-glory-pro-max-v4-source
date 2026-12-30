package com.android.apksig.internal.apk.v2;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V2SchemeSigner {
    public static final int APK_SIGNATURE_SCHEME_V2_BLOCK_ID = 1896449818;

    /* renamed from: com.android.apksig.internal.apk.v2.V2SchemeSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class V2SignatureSchemeBlock {

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        private static final class SignedData {
            public byte[] additionalAttributes;
            public java.util.List<byte[]> certificates;
            public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> digests;

            private SignedData() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* synthetic */ SignedData(com.android.apksig.internal.apk.v2.V2SchemeSigner.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        private static final class Signer {
            public byte[] publicKey;
            public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> signatures;
            public byte[] signedData;

            private Signer() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* synthetic */ Signer(com.android.apksig.internal.apk.v2.V2SchemeSigner.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        private V2SignatureSchemeBlock() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    private V2SchemeSigner() {
            r0 = this;
            r0.<init>()
            return
    }

    private static byte[] generateAdditionalAttributes(boolean r3) {
            if (r3 == 0) goto L21
            r0 = 12
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            int r2 = r0 + (-4)
            r1.putInt(r2)
            r2 = -1091571699(0xffffffffbeeff00d, float:-0.46862832)
            r1.putInt(r2)
            r2 = 3
            r1.putInt(r2)
            byte[] r2 = r1.array()
            return r2
        L21:
            r0 = 0
            byte[] r0 = new byte[r0]
            return r0
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.SigningSchemeBlockAndDigests generateApkSignatureSchemeV2Block(com.android.apksig.util.RunnablesExecutor r7, com.android.apksig.util.DataSource r8, com.android.apksig.util.DataSource r9, com.android.apksig.util.DataSource r10, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r11, boolean r12) throws java.io.IOException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r0 = generateApkSignatureSchemeV2Block(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.SigningSchemeBlockAndDigests generateApkSignatureSchemeV2Block(com.android.apksig.util.RunnablesExecutor r4, com.android.apksig.util.DataSource r5, com.android.apksig.util.DataSource r6, com.android.apksig.util.DataSource r7, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r8, boolean r9, java.util.List<byte[]> r10) throws java.io.IOException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.computeContentDigests(r4, r5, r6, r7, r8)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests
            java.lang.Object r2 = r0.getFirst()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r0.getSecond()
            java.util.Map r3 = (java.util.Map) r3
            com.android.apksig.internal.util.Pair r2 = generateApkSignatureSchemeV2Block(r2, r3, r9, r10)
            java.lang.Object r3 = r0.getSecond()
            java.util.Map r3 = (java.util.Map) r3
            r1.<init>(r2, r3)
            return r1
    }

    private static com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> generateApkSignatureSchemeV2Block(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r8, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r9, boolean r10, java.util.List<byte[]> r11) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            java.lang.String r0 = " failed"
            java.lang.String r1 = "Signer #"
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r8.size()
            r2.<init>(r3)
            if (r11 == 0) goto L18
            int r3 = r11.size()
            if (r3 <= 0) goto L18
            r2.addAll(r11)
        L18:
            r3 = 0
            java.util.Iterator r4 = r8.iterator()
        L1d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6c
            java.lang.Object r5 = r4.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r5 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r5
            int r3 = r3 + 1
            byte[] r6 = generateSignerBlock(r5, r9, r10)     // Catch: java.security.SignatureException -> L34 java.security.InvalidKeyException -> L50
            r2.add(r6)
            goto L1d
        L34:
            r4 = move-exception
            java.security.SignatureException r6 = new java.security.SignatureException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r1 = r7.append(r1)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0, r4)
            throw r6
        L50:
            r4 = move-exception
            java.security.InvalidKeyException r6 = new java.security.InvalidKeyException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r1 = r7.append(r1)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0, r4)
            throw r6
        L6c:
            r0 = 1
            byte[][] r0 = new byte[r0]
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r2)
            r4 = 0
            r0[r4] = r1
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r0)
            r1 = 1896449818(0x7109871a, float:6.810044E29)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r1)
            return r0
    }

    private static byte[] generateSignerBlock(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r11, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r12, boolean r13) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            java.util.List<java.security.cert.X509Certificate> r0 = r11.certificates
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le8
            java.util.List<java.security.cert.X509Certificate> r0 = r11.certificates
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.security.PublicKey r0 = r0.getPublicKey()
            byte[] r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodePublicKey(r0)
            com.android.apksig.internal.apk.v2.V2SchemeSigner$V2SignatureSchemeBlock$SignedData r3 = new com.android.apksig.internal.apk.v2.V2SchemeSigner$V2SignatureSchemeBlock$SignedData
            r4 = 0
            r3.<init>(r4)
            java.util.List<java.security.cert.X509Certificate> r5 = r11.certificates     // Catch: java.security.cert.CertificateEncodingException -> Ldf
            java.util.List r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeCertificates(r5)     // Catch: java.security.cert.CertificateEncodingException -> Ldf
            r3.certificates = r5     // Catch: java.security.cert.CertificateEncodingException -> Ldf
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r6 = r11.signatureAlgorithms
            int r6 = r6.size()
            r5.<init>(r6)
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r6 = r11.signatureAlgorithms
            java.util.Iterator r6 = r6.iterator()
        L39:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L85
            java.lang.Object r7 = r6.next()
            com.android.apksig.internal.apk.SignatureAlgorithm r7 = (com.android.apksig.internal.apk.SignatureAlgorithm) r7
            com.android.apksig.internal.apk.ContentDigestAlgorithm r8 = r7.getContentDigestAlgorithm()
            java.lang.Object r9 = r12.get(r8)
            byte[] r9 = (byte[]) r9
            if (r9 == 0) goto L62
            int r10 = r7.getId()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            com.android.apksig.internal.util.Pair r10 = com.android.apksig.internal.util.Pair.of(r10, r9)
            r5.add(r10)
            goto L39
        L62:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r6 = " content digest for "
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r6 = " not computed"
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
        L85:
            r3.digests = r5
            byte[] r6 = generateAdditionalAttributes(r13)
            r3.additionalAttributes = r6
            com.android.apksig.internal.apk.v2.V2SchemeSigner$V2SignatureSchemeBlock$Signer r6 = new com.android.apksig.internal.apk.v2.V2SchemeSigner$V2SignatureSchemeBlock$Signer
            r6.<init>(r4)
            r4 = r6
            r6 = 4
            byte[][] r6 = new byte[r6]
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r7 = r3.digests
            byte[] r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r7)
            r6[r1] = r7
            java.util.List<byte[]> r7 = r3.certificates
            byte[] r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r7)
            r8 = 1
            r6[r8] = r7
            byte[] r7 = r3.additionalAttributes
            r9 = 2
            r6[r9] = r7
            byte[] r7 = new byte[r1]
            r10 = 3
            r6[r10] = r7
            byte[] r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r6)
            r4.signedData = r6
            r4.publicKey = r2
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.signatures = r6
            byte[] r6 = r4.signedData
            java.util.List r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r11, r6)
            r4.signatures = r6
            byte[][] r6 = new byte[r10]
            byte[] r7 = r4.signedData
            r6[r1] = r7
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r1 = r4.signatures
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r1)
            r6[r8] = r1
            byte[] r1 = r4.publicKey
            r6[r9] = r1
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r6)
            return r1
        Ldf:
            r1 = move-exception
            java.security.SignatureException r4 = new java.security.SignatureException
            java.lang.String r5 = "Failed to encode certificates"
            r4.<init>(r5, r1)
            throw r4
        Le8:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "No certificates configured for signer"
            r0.<init>(r1)
            throw r0
    }

    public static java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> getSuggestedSignatureAlgorithms(java.security.PublicKey r4, int r5, boolean r6, boolean r7) throws java.security.InvalidKeyException {
            java.lang.String r0 = r4.getAlgorithm()
            java.lang.String r1 = "RSA"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L34
            r1 = r4
            java.security.interfaces.RSAKey r1 = (java.security.interfaces.RSAKey) r1
            java.math.BigInteger r1 = r1.getModulus()
            int r1 = r1.bitLength()
            r2 = 3072(0xc00, float:4.305E-42)
            if (r1 > r2) goto L2d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA256
            r2.add(r3)
            if (r6 == 0) goto L2c
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_RSA_PKCS1_V1_5_WITH_SHA256
            r2.add(r3)
        L2c:
            return r2
        L2d:
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA512
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L34:
            java.lang.String r1 = "DSA"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L54
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r7 == 0) goto L47
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.DETDSA_WITH_SHA256
            goto L49
        L47:
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.DSA_WITH_SHA256
        L49:
            r1.add(r2)
            if (r6 == 0) goto L53
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_DSA_WITH_SHA256
            r1.add(r2)
        L53:
            return r1
        L54:
            java.lang.String r1 = "EC"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L88
            r1 = r4
            java.security.interfaces.ECKey r1 = (java.security.interfaces.ECKey) r1
            java.security.spec.ECParameterSpec r1 = r1.getParams()
            java.math.BigInteger r1 = r1.getOrder()
            int r1 = r1.bitLength()
            r2 = 256(0x100, float:3.59E-43)
            if (r1 > r2) goto L81
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA256
            r2.add(r3)
            if (r6 == 0) goto L80
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_ECDSA_WITH_SHA256
            r2.add(r3)
        L80:
            return r2
        L81:
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA512
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L88:
            java.security.InvalidKeyException r1 = new java.security.InvalidKeyException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported key algorithm: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }
}
