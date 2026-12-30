package com.android.apksig.internal.apk.v4;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V4SchemeSigner {

    /* renamed from: com.android.apksig.internal.apk.v4.V4SchemeSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm = null;

        static {
                com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = com.android.apksig.internal.apk.ContentDigestAlgorithm.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.apk.v4.V4SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm = r0
                int[] r0 = com.android.apksig.internal.apk.v4.V4SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.internal.apk.v4.V4SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                int[] r0 = com.android.apksig.internal.apk.v4.V4SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512     // Catch: java.lang.NoSuchFieldError -> L2f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2f
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2f
                goto L30
            L2f:
                r0 = move-exception
            L30:
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerConfig {
        public final com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig v41Config;
        public final com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig v4Config;

        public SignerConfig(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r3, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r4) throws java.security.InvalidKeyException {
                r2 = this;
                r2.<init>()
                if (r3 == 0) goto L33
                int r0 = r3.size()
                r1 = 1
                if (r0 != r1) goto L33
                if (r4 == 0) goto L1d
                int r0 = r4.size()
                if (r0 != r1) goto L15
                goto L1d
            L15:
                java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
                java.lang.String r1 = "Only accepting one signer config for V4.1 Signature."
                r0.<init>(r1)
                throw r0
            L1d:
                r0 = 0
                java.lang.Object r1 = r3.get(r0)
                com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r1 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r1
                r2.v4Config = r1
                if (r4 == 0) goto L2f
                java.lang.Object r0 = r4.get(r0)
                com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r0 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r0
                goto L30
            L2f:
                r0 = 0
            L30:
                r2.v41Config = r0
                return
            L33:
                java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
                java.lang.String r1 = "Only accepting one signer config for V4 Signature."
                r0.<init>(r1)
                throw r0
        }
    }

    private V4SchemeSigner() {
            r0 = this;
            r0.<init>()
            return
    }

    private static com.android.apksig.internal.util.Pair<java.lang.Integer, java.lang.Byte> convertToV4HashingInfo(com.android.apksig.internal.apk.ContentDigestAlgorithm r2) throws java.security.NoSuchAlgorithmException {
            int[] r0 = com.android.apksig.internal.apk.v4.V4SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm
            int r1 = r2.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 2: goto L13;
                default: goto Lb;
            }
        Lb:
            java.security.NoSuchAlgorithmException r0 = new java.security.NoSuchAlgorithmException
            java.lang.String r1 = "Invalid hash algorithm, only SHA2-256 over 4 KB chunks supported."
            r0.<init>(r1)
            throw r0
        L13:
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 12
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r1)
            return r0
    }

    public static int digestAlgorithmSortingOrder(com.android.apksig.internal.apk.ContentDigestAlgorithm r2) {
            int[] r0 = com.android.apksig.internal.apk.v4.V4SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm
            int r1 = r2.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L11;
                case 2: goto Lf;
                case 3: goto Ld;
                default: goto Lb;
            }
        Lb:
            r0 = -1
            return r0
        Ld:
            r0 = 2
            return r0
        Lf:
            r0 = 1
            return r0
        L11:
            r0 = 0
            return r0
    }

    private static com.android.apksig.internal.apk.v4.V4Signature generateSignature(com.android.apksig.internal.apk.v4.V4SchemeSigner.SignerConfig r8, com.android.apksig.internal.apk.v4.V4Signature.HashingInfo r9, byte[] r10, byte[] r11, long r12) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.security.cert.CertificateEncodingException {
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r0 = r8.v4Config
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r0 = generateSigningInfo(r0, r1, r2, r3, r4)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r1 = r8.v41Config
            if (r1 == 0) goto L31
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock r1 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.v41Config
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r2 = generateSigningInfo(r2, r3, r4, r5, r6)
            byte[] r2 = r2.toByteArray()
            r3 = 462663009(0x1b93ad61, float:2.4431154E-22)
            r1.<init>(r3, r2)
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfos r2 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfos
            r3 = 1
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r3 = new com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock[r3]
            r4 = 0
            r3[r4] = r1
            r2.<init>(r0, r3)
            r1 = r2
            goto L36
        L31:
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfos r1 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfos
            r1.<init>(r0)
        L36:
            com.android.apksig.internal.apk.v4.V4Signature r2 = new com.android.apksig.internal.apk.v4.V4Signature
            byte[] r3 = r9.toByteArray()
            byte[] r4 = r1.toByteArray()
            r5 = 2
            r2.<init>(r5, r3, r4)
            return r2
    }

    private static com.android.apksig.internal.apk.v4.V4Signature.SigningInfo generateSigningInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r19, com.android.apksig.internal.apk.v4.V4Signature.HashingInfo r20, byte[] r21, byte[] r22, long r23) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.security.cert.CertificateEncodingException {
            r0 = r19
            java.util.List<java.security.cert.X509Certificate> r1 = r0.certificates
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L95
            java.util.List<java.security.cert.X509Certificate> r1 = r0.certificates
            int r1 = r1.size()
            r2 = 1
            if (r1 != r2) goto L8b
            java.util.List<java.security.cert.X509Certificate> r1 = r0.certificates
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            java.security.PublicKey r1 = r1.getPublicKey()
            java.util.List<java.security.cert.X509Certificate> r4 = r0.certificates
            java.util.List r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeCertificates(r4)
            java.lang.Object r5 = r4.get(r3)
            byte[] r5 = (byte[]) r5
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r13 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfo
            byte[] r10 = r1.getEncoded()
            r11 = -1
            r12 = 0
            r6 = r13
            r7 = r21
            r8 = r5
            r9 = r22
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r14 = r20
            r11 = r23
            byte[] r15 = com.android.apksig.internal.apk.v4.V4Signature.getSignedData(r11, r14, r13)
            java.util.List r10 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r0, r15)
            int r6 = r10.size()
            if (r6 != r2) goto L83
            java.lang.Object r2 = r10.get(r3)
            com.android.apksig.internal.util.Pair r2 = (com.android.apksig.internal.util.Pair) r2
            java.lang.Object r2 = r2.getFirst()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r10.get(r3)
            com.android.apksig.internal.util.Pair r3 = (com.android.apksig.internal.util.Pair) r3
            java.lang.Object r3 = r3.getSecond()
            byte[] r3 = (byte[]) r3
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r16 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfo
            byte[] r17 = r1.getEncoded()
            r6 = r16
            r7 = r21
            r8 = r5
            r9 = r22
            r18 = r10
            r10 = r17
            r11 = r2
            r12 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return r16
        L83:
            java.security.SignatureException r2 = new java.security.SignatureException
            java.lang.String r3 = "Should only be one signature generated"
            r2.<init>(r3)
            throw r2
        L8b:
            r14 = r20
            java.security.cert.CertificateEncodingException r1 = new java.security.cert.CertificateEncodingException
            java.lang.String r2 = "Should only have one certificate"
            r1.<init>(r2)
            throw r1
        L95:
            r14 = r20
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.String r2 = "No certificates configured for signer"
            r1.<init>(r2)
            throw r1
    }

    public static com.android.apksig.internal.util.Pair<com.android.apksig.internal.apk.v4.V4Signature, byte[]> generateV4Signature(com.android.apksig.util.DataSource r17, com.android.apksig.internal.apk.v4.V4SchemeSigner.SignerConfig r18) throws java.io.IOException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException {
            r1 = 0
            r8 = 0
            long r9 = r17.size()
            byte[] r11 = getApkDigest(r17)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$VerityTreeAndDigest r12 = com.android.apksig.internal.apk.ApkSigningBlockUtils.computeChunkVerityTreeAndDigest(r17)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r13 = r12.contentDigestAlgorithm
            byte[] r14 = r12.rootHash
            byte[] r15 = r12.tree
            com.android.apksig.internal.util.Pair r16 = convertToV4HashingInfo(r13)
            com.android.apksig.internal.apk.v4.V4Signature$HashingInfo r3 = new com.android.apksig.internal.apk.v4.V4Signature$HashingInfo
            java.lang.Object r0 = r16.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r2 = r16.getSecond()
            java.lang.Byte r2 = (java.lang.Byte) r2
            byte r2 = r2.byteValue()
            r3.<init>(r0, r2, r1, r14)
            r2 = r18
            r4 = r11
            r5 = r8
            r6 = r9
            com.android.apksig.internal.apk.v4.V4Signature r0 = generateSignature(r2, r3, r4, r5, r6)     // Catch: java.security.cert.CertificateEncodingException -> L41 java.security.SignatureException -> L43 java.security.InvalidKeyException -> L45
            com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r0, r15)
            return r2
        L41:
            r0 = move-exception
            goto L46
        L43:
            r0 = move-exception
            goto L46
        L45:
            r0 = move-exception
        L46:
            java.security.InvalidKeyException r2 = new java.security.InvalidKeyException
            java.lang.String r4 = "Signer failed"
            r2.<init>(r4, r0)
            throw r2
    }

    public static void generateV4Signature(com.android.apksig.util.DataSource r4, com.android.apksig.internal.apk.v4.V4SchemeSigner.SignerConfig r5, java.io.File r6) throws java.io.IOException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException {
            com.android.apksig.internal.util.Pair r0 = generateV4Signature(r4, r5)
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L2a
            r1.<init>(r6)     // Catch: java.io.IOException -> L2a
            java.lang.Object r2 = r0.getFirst()     // Catch: java.lang.Throwable -> L20
            com.android.apksig.internal.apk.v4.V4Signature r2 = (com.android.apksig.internal.apk.v4.V4Signature) r2     // Catch: java.lang.Throwable -> L20
            r2.writeTo(r1)     // Catch: java.lang.Throwable -> L20
            java.lang.Object r2 = r0.getSecond()     // Catch: java.lang.Throwable -> L20
            byte[] r2 = (byte[]) r2     // Catch: java.lang.Throwable -> L20
            com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)     // Catch: java.lang.Throwable -> L20
            r1.close()     // Catch: java.io.IOException -> L2a
            return
        L20:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L25
            goto L29
        L25:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch: java.io.IOException -> L2a
        L29:
            throw r2     // Catch: java.io.IOException -> L2a
        L2a:
            r1 = move-exception
            r6.delete()
            throw r1
    }

    private static byte[] getApkDigest(com.android.apksig.util.DataSource r6) throws java.io.IOException {
            com.android.apksig.apk.ApkUtils$ZipSections r0 = com.android.apksig.apk.ApkUtils.findZipSections(r6)     // Catch: com.android.apksig.zip.ZipFormatException -> L36
            byte[] r1 = getBestV3Digest(r6, r0)     // Catch: java.security.SignatureException -> La
            return r1
        La:
            r1 = move-exception
            r2 = r1
            byte[] r1 = getBestV2Digest(r6, r0)     // Catch: java.security.SignatureException -> L11
            return r1
        L11:
            r1 = move-exception
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Failed to obtain v2/v3 digest, v3 exception: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r5 = ", v2 exception: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L36:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Malformed APK: not a ZIP archive"
            r1.<init>(r2, r0)
            throw r1
    }

    private static byte[] getBestV2Digest(com.android.apksig.util.DataSource r10, com.android.apksig.apk.ApkUtils.ZipSections r11) throws java.security.SignatureException {
            java.util.HashSet r1 = new java.util.HashSet
            r7 = 1
            r1.<init>(r7)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>(r7)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
            r2 = 2
            r0.<init>(r2)
            r8 = r0
            r0 = 1896449818(0x7109871a, float:6.810044E29)
            com.android.apksig.internal.apk.SignatureInfo r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r10, r11, r0, r8)     // Catch: java.lang.Exception -> L85
            r9 = r0
            java.nio.ByteBuffer r0 = r9.signatureBlock     // Catch: java.lang.Exception -> L85
            java.util.Map r2 = java.util.Collections.emptyMap()     // Catch: java.lang.Exception -> L85
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = r8
            com.android.apksig.internal.apk.v2.V2SchemeVerifier.parseSigners(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L85
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r8.signers
            int r0 = r0.size()
            if (r0 != r7) goto L68
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r8.signers
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r0 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r0
            boolean r2 = r0.containsErrors()
            if (r2 != 0) goto L4b
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r2 = r0.contentDigests
            byte[] r4 = pickBestDigest(r2)
            return r4
        L4b:
            java.security.SignatureException r2 = new java.security.SignatureException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Parsing failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.util.List r5 = r0.getErrors()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2.<init>(r4)
            throw r2
        L68:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Should only have one signer, errors: "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.util.List r4 = r8.getErrors()
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L85:
            r0 = move-exception
            java.security.SignatureException r2 = new java.security.SignatureException
            java.lang.String r4 = "Failed to extract and parse v2 block"
            r2.<init>(r4, r0)
            throw r2
    }

    private static byte[] getBestV3Digest(com.android.apksig.util.DataSource r6, com.android.apksig.apk.ApkUtils.ZipSections r7) throws java.security.SignatureException {
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 1
            r0.<init>(r1)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r2 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
            r3 = 3
            r2.<init>(r3)
            r3 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.SignatureInfo r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r6, r7, r3, r2)     // Catch: java.lang.Exception -> L7a
            java.nio.ByteBuffer r4 = r3.signatureBlock     // Catch: java.lang.Exception -> L7a
            com.android.apksig.internal.apk.v3.V3SchemeVerifier.parseSigners(r4, r0, r2)     // Catch: java.lang.Exception -> L7a
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r3 = r2.signers
            int r3 = r3.size()
            if (r3 != r1) goto L5d
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r1 = r2.signers
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r1 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r1
            boolean r4 = r1.containsErrors()
            if (r4 != 0) goto L40
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r4 = r2.signers
            java.lang.Object r3 = r4.get(r3)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r3 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r3
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r3 = r3.contentDigests
            byte[] r4 = pickBestDigest(r3)
            return r4
        L40:
            java.security.SignatureException r3 = new java.security.SignatureException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Parsing failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.util.List r5 = r1.getErrors()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L5d:
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Should only have one signer, errors: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.util.List r4 = r2.getErrors()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3)
            throw r1
        L7a:
            r1 = move-exception
            java.security.SignatureException r3 = new java.security.SignatureException
            java.lang.String r4 = "Failed to extract and parse v3 block"
            r3.<init>(r4, r1)
            throw r3
    }

    public static java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> getSuggestedSignatureAlgorithms(java.security.PublicKey r5, int r6, boolean r7, boolean r8) throws java.security.InvalidKeyException {
            java.util.List r0 = com.android.apksig.internal.apk.v3.V3SchemeSigner.getSuggestedSignatureAlgorithms(r5, r6, r7, r8)
            java.util.ListIterator r1 = r0.listIterator()
        L8:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L23
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = (com.android.apksig.internal.apk.SignatureAlgorithm) r2
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = r2.getContentDigestAlgorithm()
            r4 = 0
            boolean r3 = isSupported(r3, r4)
            if (r3 != 0) goto L22
            r1.remove()
        L22:
            goto L8
        L23:
            return r0
    }

    private static boolean isSupported(com.android.apksig.internal.apk.ContentDigestAlgorithm r2, boolean r3) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            if (r2 == r1) goto L14
            com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            if (r2 == r1) goto L14
            if (r3 == 0) goto L13
            com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            if (r2 != r1) goto L13
            goto L14
        L13:
            return r0
        L14:
            r0 = 1
            return r0
    }

    private static byte[] pickBestDigest(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> r7) throws java.security.SignatureException {
            if (r7 == 0) goto L47
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L47
            r0 = -1
            r1 = 0
            java.util.Iterator r2 = r7.iterator()
        Le:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r3 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r3
            int r4 = r3.getSignatureAlgorithmId()
            com.android.apksig.internal.apk.SignatureAlgorithm r4 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r4)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = r4.getContentDigestAlgorithm()
            r6 = 1
            boolean r6 = isSupported(r5, r6)
            if (r6 != 0) goto L30
            goto Le
        L30:
            int r6 = digestAlgorithmSortingOrder(r5)
            if (r0 >= r6) goto L3b
            r0 = r6
            byte[] r1 = r3.getValue()
        L3b:
            goto Le
        L3c:
            if (r1 == 0) goto L3f
            return r1
        L3f:
            java.security.SignatureException r2 = new java.security.SignatureException
            java.lang.String r3 = "Failed to find a supported digest in the source APK"
            r2.<init>(r3)
            throw r2
        L47:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "Should have at least one digest"
            r0.<init>(r1)
            throw r0
    }
}
