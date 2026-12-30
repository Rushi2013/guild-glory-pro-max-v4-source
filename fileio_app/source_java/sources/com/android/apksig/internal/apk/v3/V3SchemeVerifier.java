package com.android.apksig.internal.apk.v3;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class V3SchemeVerifier {
    private final com.android.apksig.util.DataSource mApk;
    private java.nio.ByteBuffer mApkSignatureSchemeV3Block;
    private final int mBlockId;
    private final java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> mContentDigestsToVerify;
    private final com.android.apksig.util.RunnablesExecutor mExecutor;
    private final boolean mFullVerification;
    private final int mMaxSdkVersion;
    private final int mMinSdkVersion;
    private final java.util.OptionalInt mOptionalRotationMinSdkVersion;
    private final com.android.apksig.internal.apk.ApkSigningBlockUtils.Result mResult;
    private final com.android.apksig.apk.ApkUtils.ZipSections mZipSections;

    /* renamed from: com.android.apksig.internal.apk.v3.V3SchemeVerifier$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Builder {
        private com.android.apksig.util.DataSource mApk;
        private java.nio.ByteBuffer mApkSignatureSchemeV3Block;
        private int mBlockId;
        private java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> mContentDigestsToVerify;
        private com.android.apksig.util.RunnablesExecutor mExecutor;
        private boolean mFullVerification;
        private int mMaxSdkVersion;
        private int mMinSdkVersion;
        private java.util.OptionalInt mOptionalRotationMinSdkVersion;
        private com.android.apksig.internal.apk.ApkSigningBlockUtils.Result mResult;
        private com.android.apksig.apk.ApkUtils.ZipSections mZipSections;

        public Builder(com.android.apksig.util.DataSource r2, com.android.apksig.apk.ApkUtils.ZipSections r3, int r4, int r5) {
                r1 = this;
                r1.<init>()
                com.android.apksig.util.RunnablesExecutor r0 = com.android.apksig.util.RunnablesExecutor.SINGLE_THREADED
                r1.mExecutor = r0
                r0 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
                r1.mBlockId = r0
                r0 = 1
                r1.mFullVerification = r0
                java.util.OptionalInt r0 = java.util.OptionalInt.empty()
                r1.mOptionalRotationMinSdkVersion = r0
                r1.mApk = r2
                r1.mZipSections = r3
                r1.mMinSdkVersion = r4
                r1.mMaxSdkVersion = r5
                return
        }

        public Builder(java.nio.ByteBuffer r2) {
                r1 = this;
                r1.<init>()
                com.android.apksig.util.RunnablesExecutor r0 = com.android.apksig.util.RunnablesExecutor.SINGLE_THREADED
                r1.mExecutor = r0
                r0 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
                r1.mBlockId = r0
                r0 = 1
                r1.mFullVerification = r0
                java.util.OptionalInt r0 = java.util.OptionalInt.empty()
                r1.mOptionalRotationMinSdkVersion = r0
                r1.mApkSignatureSchemeV3Block = r2
                return
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier build() {
                r15 = this;
                int r0 = r15.mBlockId
                switch(r0) {
                    case -262969152: goto L22;
                    case 462663009: goto L1b;
                    default: goto L5;
                }
            L5:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                int r1 = r15.mBlockId
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.String r2 = "Unsupported APK Signature Scheme V3 block ID: 0x%08x"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                r0.<init>(r1)
                throw r0
            L1b:
                r0 = 31
                int r1 = r15.mMaxSdkVersion
                r15.mMinSdkVersion = r1
                goto L2e
            L22:
                r0 = 3
                int r1 = r15.mMinSdkVersion
                r2 = 28
                int r1 = java.lang.Math.max(r1, r2)
                r15.mMinSdkVersion = r1
            L2e:
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r1 = r15.mResult
                if (r1 != 0) goto L39
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
                r1.<init>(r0)
                r15.mResult = r1
            L39:
                java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r1 = r15.mContentDigestsToVerify
                if (r1 != 0) goto L45
                java.util.HashSet r1 = new java.util.HashSet
                r2 = 1
                r1.<init>(r2)
                r15.mContentDigestsToVerify = r1
            L45:
                com.android.apksig.internal.apk.v3.V3SchemeVerifier r1 = new com.android.apksig.internal.apk.v3.V3SchemeVerifier
                com.android.apksig.util.RunnablesExecutor r4 = r15.mExecutor
                com.android.apksig.util.DataSource r5 = r15.mApk
                com.android.apksig.apk.ApkUtils$ZipSections r6 = r15.mZipSections
                java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r7 = r15.mContentDigestsToVerify
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r8 = r15.mResult
                int r9 = r15.mMinSdkVersion
                int r10 = r15.mMaxSdkVersion
                int r11 = r15.mBlockId
                java.util.OptionalInt r12 = r15.mOptionalRotationMinSdkVersion
                boolean r13 = r15.mFullVerification
                r14 = 0
                r3 = r1
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                java.nio.ByteBuffer r2 = r15.mApkSignatureSchemeV3Block
                if (r2 == 0) goto L69
                java.nio.ByteBuffer r2 = r15.mApkSignatureSchemeV3Block
                com.android.apksig.internal.apk.v3.V3SchemeVerifier.access$102(r1, r2)
            L69:
                return r1
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier.Builder setBlockId(int r1) {
                r0 = this;
                r0.mBlockId = r1
                return r0
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier.Builder setContentDigestsToVerify(java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r1) {
                r0 = this;
                r0.mContentDigestsToVerify = r1
                return r0
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier.Builder setFullVerification(boolean r1) {
                r0 = this;
                r0.mFullVerification = r1
                return r0
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier.Builder setResult(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r1) {
                r0 = this;
                r0.mResult = r1
                return r0
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier.Builder setRotationMinSdkVersion(int r2) {
                r1 = this;
                java.util.OptionalInt r0 = java.util.OptionalInt.of(r2)
                r1.mOptionalRotationMinSdkVersion = r0
                return r1
        }

        public com.android.apksig.internal.apk.v3.V3SchemeVerifier.Builder setRunnablesExecutor(com.android.apksig.util.RunnablesExecutor r1) {
                r0 = this;
                r0.mExecutor = r1
                return r0
        }
    }

    private V3SchemeVerifier(com.android.apksig.util.RunnablesExecutor r1, com.android.apksig.util.DataSource r2, com.android.apksig.apk.ApkUtils.ZipSections r3, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r4, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r5, int r6, int r7, int r8, java.util.OptionalInt r9, boolean r10) {
            r0 = this;
            r0.<init>()
            r0.mExecutor = r1
            r0.mApk = r2
            r0.mZipSections = r3
            r0.mContentDigestsToVerify = r4
            r0.mResult = r5
            r0.mMinSdkVersion = r6
            r0.mMaxSdkVersion = r7
            r0.mBlockId = r8
            r0.mOptionalRotationMinSdkVersion = r9
            r0.mFullVerification = r10
            return
    }

    /* synthetic */ V3SchemeVerifier(com.android.apksig.util.RunnablesExecutor r1, com.android.apksig.util.DataSource r2, com.android.apksig.apk.ApkUtils.ZipSections r3, java.util.Set r4, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r5, int r6, int r7, int r8, java.util.OptionalInt r9, boolean r10, com.android.apksig.internal.apk.v3.V3SchemeVerifier.AnonymousClass1 r11) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    static /* synthetic */ java.nio.ByteBuffer access$102(com.android.apksig.internal.apk.v3.V3SchemeVerifier r0, java.nio.ByteBuffer r1) {
            r0.mApkSignatureSchemeV3Block = r1
            return r1
    }

    private void parseSigner(java.nio.ByteBuffer r35, java.security.cert.CertificateFactory r36, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r37) throws com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
            r34 = this;
            r1 = r34
            r2 = r37
            java.nio.ByteBuffer r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r35)
            int r0 = r3.remaining()
            byte[] r4 = new byte[r0]
            r3.get(r4)
            r3.flip()
            r2.signedData = r4
            int r5 = r35.getInt()
            int r6 = r35.getInt()
            r2.minSdkVersion = r5
            r2.maxSdkVersion = r6
            if (r5 < 0) goto L26
            if (r5 <= r6) goto L37
        L26:
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_INVALID_SDK_VERSIONS
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            r2.addError(r0, r7)
        L37:
            java.nio.ByteBuffer r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r35)
            byte[] r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r35)
            r0 = 0
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 1
            r9.<init>(r10)
            r11 = r0
        L47:
            boolean r0 = r7.hasRemaining()
            if (r0 == 0) goto L9a
            int r11 = r11 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r7)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            int r13 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            byte[] r14 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r0)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r15 = r2.signatures     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature r12 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r12.<init>(r13, r14)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r15.add(r12)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            com.android.apksig.internal.apk.SignatureAlgorithm r12 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r13)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            if (r12 != 0) goto L7d
            com.android.apksig.ApkVerifier$Issue r15 = com.android.apksig.ApkVerifier.Issue.V3_SIG_UNKNOWN_SIG_ALGORITHM     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r17 = r0
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            java.lang.Integer r18 = java.lang.Integer.valueOf(r13)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r16 = 0
            r0[r16] = r18     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r2.addWarning(r15, r0)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            goto L47
        L7d:
            r17 = r0
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SupportedSignature r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SupportedSignature     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r0.<init>(r12, r14)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            r9.add(r0)     // Catch: java.nio.BufferUnderflowException -> L89 com.android.apksig.apk.ApkFormatException -> L8b
            goto L47
        L89:
            r0 = move-exception
            goto L8c
        L8b:
            r0 = move-exception
        L8c:
            com.android.apksig.ApkVerifier$Issue r10 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNATURE
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            r2.addError(r10, r12)
            return
        L9a:
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r0 = r2.signatures
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lab
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNATURES
            r10 = 0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r2.addError(r0, r10)
            return
        Lab:
            r12 = 0
            int r0 = r2.minSdkVersion     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.NoSupportedSignaturesException -> L4b5
            int r13 = r2.maxSdkVersion     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.NoSupportedSignaturesException -> L4b5
            java.util.List r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getSignaturesToVerify(r9, r0, r13)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.NoSupportedSignaturesException -> L4b5
            r12 = r0
            java.util.Iterator r0 = r12.iterator()
        Lba:
            boolean r13 = r0.hasNext()
            if (r13 == 0) goto L17e
            java.lang.Object r13 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SupportedSignature r13 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SupportedSignature) r13
            com.android.apksig.internal.apk.SignatureAlgorithm r14 = r13.algorithm
            com.android.apksig.internal.util.Pair r15 = r14.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r15 = r15.getFirst()
            java.lang.String r15 = (java.lang.String) r15
            com.android.apksig.internal.util.Pair r17 = r14.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r17 = r17.getSecond()
            r10 = r17
            java.security.spec.AlgorithmParameterSpec r10 = (java.security.spec.AlgorithmParameterSpec) r10
            java.lang.String r17 = r14.getJcaKeyAlgorithm()
            r19 = r0
            java.security.KeyFactory r0 = java.security.KeyFactory.getInstance(r17)     // Catch: java.lang.Exception -> L16f
            r20 = r4
            java.security.spec.X509EncodedKeySpec r4 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Exception -> L16b
            r4.<init>(r8)     // Catch: java.lang.Exception -> L16b
            java.security.PublicKey r0 = r0.generatePublic(r4)     // Catch: java.lang.Exception -> L16b
            r4 = r0
            java.security.Signature r0 = java.security.Signature.getInstance(r15)     // Catch: java.security.SignatureException -> L158 java.security.InvalidAlgorithmParameterException -> L15a java.security.InvalidKeyException -> L15c
            r0.initVerify(r4)     // Catch: java.security.SignatureException -> L158 java.security.InvalidAlgorithmParameterException -> L15a java.security.InvalidKeyException -> L15c
            if (r10 == 0) goto L10f
            r0.setParameter(r10)     // Catch: java.security.SignatureException -> L105 java.security.InvalidAlgorithmParameterException -> L107 java.security.InvalidKeyException -> L109
            goto L10f
        L105:
            r0 = move-exception
            goto L10a
        L107:
            r0 = move-exception
            goto L10a
        L109:
            r0 = move-exception
        L10a:
            r21 = r4
            r23 = r7
            goto L161
        L10f:
            r21 = r4
            r4 = 0
            r3.position(r4)     // Catch: java.security.SignatureException -> L150 java.security.InvalidAlgorithmParameterException -> L152 java.security.InvalidKeyException -> L154
            r0.update(r3)     // Catch: java.security.SignatureException -> L150 java.security.InvalidAlgorithmParameterException -> L152 java.security.InvalidKeyException -> L154
            byte[] r4 = r13.signature     // Catch: java.security.SignatureException -> L150 java.security.InvalidAlgorithmParameterException -> L152 java.security.InvalidKeyException -> L154
            boolean r22 = r0.verify(r4)     // Catch: java.security.SignatureException -> L150 java.security.InvalidAlgorithmParameterException -> L152 java.security.InvalidKeyException -> L154
            if (r22 != 0) goto L12e
            r22 = r0
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_DID_NOT_VERIFY     // Catch: java.security.SignatureException -> L150 java.security.InvalidAlgorithmParameterException -> L152 java.security.InvalidKeyException -> L154
            r23 = r7
            java.lang.Object[] r7 = new java.lang.Object[]{r14}     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            r2.addError(r0, r7)     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            return
        L12e:
            r22 = r0
            r23 = r7
            java.util.Map<com.android.apksig.internal.apk.SignatureAlgorithm, byte[]> r0 = r2.verifiedSignatures     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            r0.put(r14, r4)     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r0 = r1.mContentDigestsToVerify     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            com.android.apksig.internal.apk.ContentDigestAlgorithm r7 = r14.getContentDigestAlgorithm()     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            r0.add(r7)     // Catch: java.security.SignatureException -> L14a java.security.InvalidAlgorithmParameterException -> L14c java.security.InvalidKeyException -> L14e
            r0 = r19
            r4 = r20
            r7 = r23
            r10 = 1
            goto Lba
        L14a:
            r0 = move-exception
            goto L161
        L14c:
            r0 = move-exception
            goto L161
        L14e:
            r0 = move-exception
            goto L161
        L150:
            r0 = move-exception
            goto L155
        L152:
            r0 = move-exception
            goto L155
        L154:
            r0 = move-exception
        L155:
            r23 = r7
            goto L161
        L158:
            r0 = move-exception
            goto L15d
        L15a:
            r0 = move-exception
            goto L15d
        L15c:
            r0 = move-exception
        L15d:
            r21 = r4
            r23 = r7
        L161:
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V3_SIG_VERIFY_EXCEPTION
            java.lang.Object[] r7 = new java.lang.Object[]{r14, r0}
            r2.addError(r4, r7)
            return
        L16b:
            r0 = move-exception
            r23 = r7
            goto L174
        L16f:
            r0 = move-exception
            r20 = r4
            r23 = r7
        L174:
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_PUBLIC_KEY
            java.lang.Object[] r7 = new java.lang.Object[]{r0}
            r2.addError(r4, r7)
            return
        L17e:
            r20 = r4
            r23 = r7
            r4 = 0
            r3.position(r4)
            java.nio.ByteBuffer r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r3)
            java.nio.ByteBuffer r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r3)
            int r10 = r3.getInt()
            if (r10 == r5) goto L1a5
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_MIN_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r14}
            r2.addError(r0, r13)
        L1a5:
            int r13 = r3.getInt()
            if (r13 == r6) goto L1bc
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_MAX_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD
            java.lang.Integer r14 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r15}
            r2.addError(r0, r14)
        L1bc:
            java.nio.ByteBuffer r14 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r3)
            r0 = -1
            r15 = r0
        L1c2:
            boolean r0 = r7.hasRemaining()
            if (r0 == 0) goto L204
            int r15 = r15 + 1
            r17 = r3
            byte[] r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r7)
            r19 = r5
            r5 = r36
            java.security.cert.X509Certificate r0 = com.android.apksig.internal.util.X509CertificateUtils.generateCertificate(r3, r5)     // Catch: java.security.cert.CertificateException -> L1e9
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r5 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate
            r5.<init>(r0, r3)
            r0 = r5
            java.util.List<java.security.cert.X509Certificate> r5 = r2.certs
            r5.add(r0)
            r3 = r17
            r5 = r19
            goto L1c2
        L1e9:
            r0 = move-exception
            r5 = r0
            r0 = r5
            com.android.apksig.ApkVerifier$Issue r5 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_CERTIFICATE
            r21 = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            int r16 = r15 + 1
            r22 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r16)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r6, r0}
            r2.addError(r5, r3)
            return
        L204:
            r17 = r3
            r19 = r5
            r22 = r6
            java.util.List<java.security.cert.X509Certificate> r0 = r2.certs
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L21b
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_CERTIFICATES
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r2.addError(r0, r3)
            return
        L21b:
            r3 = 0
            java.util.List<java.security.cert.X509Certificate> r0 = r2.certs
            java.lang.Object r0 = r0.get(r3)
            r3 = r0
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            java.security.PublicKey r0 = r3.getPublicKey()     // Catch: java.security.InvalidKeyException -> L231
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodePublicKey(r0)     // Catch: java.security.InvalidKeyException -> L231
            r5 = r0
            r21 = r7
            goto L257
        L231:
            r0 = move-exception
            java.io.PrintStream r5 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r21 = r7
            java.lang.String r7 = "Caught an exception encoding the public key: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.println(r6)
            r0.printStackTrace()
            java.security.PublicKey r5 = r3.getPublicKey()
            byte[] r5 = r5.getEncoded()
        L257:
            boolean r0 = java.util.Arrays.equals(r8, r5)
            if (r0 != 0) goto L26f
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD
            java.lang.String r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r5)
            java.lang.String r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r8)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            r2.addError(r0, r6)
            return
        L26f:
            r0 = 0
            r6 = r0
        L271:
            boolean r0 = r4.hasRemaining()
            if (r0 == 0) goto L2bd
            int r6 = r6 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r4)     // Catch: java.nio.BufferUnderflowException -> L2a8 com.android.apksig.apk.ApkFormatException -> L2aa
            int r7 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L2a8 com.android.apksig.apk.ApkFormatException -> L2aa
            byte[] r24 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r0)     // Catch: java.nio.BufferUnderflowException -> L2a8 com.android.apksig.apk.ApkFormatException -> L2aa
            r25 = r24
            r24 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r2.contentDigests     // Catch: java.nio.BufferUnderflowException -> L2a8 com.android.apksig.apk.ApkFormatException -> L2aa
            r26 = r3
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r3 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest     // Catch: java.nio.BufferUnderflowException -> L2a2 com.android.apksig.apk.ApkFormatException -> L2a4
            r27 = r4
            r4 = r25
            r3.<init>(r7, r4)     // Catch: java.nio.BufferUnderflowException -> L29e com.android.apksig.apk.ApkFormatException -> L2a0
            r0.add(r3)     // Catch: java.nio.BufferUnderflowException -> L29e com.android.apksig.apk.ApkFormatException -> L2a0
            r3 = r26
            r4 = r27
            goto L271
        L29e:
            r0 = move-exception
            goto L2af
        L2a0:
            r0 = move-exception
            goto L2af
        L2a2:
            r0 = move-exception
            goto L2a5
        L2a4:
            r0 = move-exception
        L2a5:
            r27 = r4
            goto L2af
        L2a8:
            r0 = move-exception
            goto L2ab
        L2aa:
            r0 = move-exception
        L2ab:
            r26 = r3
            r27 = r4
        L2af:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_DIGEST
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r2.addError(r3, r4)
            return
        L2bd:
            r26 = r3
            r27 = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r3 = r2.signatures
            int r3 = r3.size()
            r0.<init>(r3)
            r3 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r0 = r2.signatures
            java.util.Iterator r0 = r0.iterator()
        L2d3:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L2eb
            java.lang.Object r4 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature r4 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.Signature) r4
            int r7 = r4.getAlgorithmId()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r3.add(r7)
            goto L2d3
        L2eb:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r4 = r2.contentDigests
            int r4 = r4.size()
            r0.<init>(r4)
            r4 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r2.contentDigests
            java.util.Iterator r0 = r0.iterator()
        L2fd:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L319
            java.lang.Object r7 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r7 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r7
            int r24 = r7.getSignatureAlgorithmId()
            r25 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r24)
            r4.add(r0)
            r0 = r25
            goto L2fd
        L319:
            boolean r0 = r3.equals(r4)
            if (r0 != 0) goto L329
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS
            java.lang.Object[] r7 = new java.lang.Object[]{r3, r4}
            r2.addError(r0, r7)
            return
        L329:
            r0 = 0
            r7 = 0
        L32b:
            boolean r24 = r14.hasRemaining()
            if (r24 == 0) goto L48b
            int r24 = r0 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r14)     // Catch: java.nio.BufferUnderflowException -> L472 com.android.apksig.apk.ApkFormatException -> L474
            r25 = r0
            int r0 = r25.getInt()     // Catch: java.nio.BufferUnderflowException -> L472 com.android.apksig.apk.ApkFormatException -> L474
            r28 = r0
            byte[] r0 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r25)     // Catch: java.nio.BufferUnderflowException -> L472 com.android.apksig.apk.ApkFormatException -> L474
            r29 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute> r0 = r2.additionalAttributes     // Catch: java.nio.BufferUnderflowException -> L472 com.android.apksig.apk.ApkFormatException -> L474
            r30 = r3
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute r3 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute     // Catch: java.nio.BufferUnderflowException -> L468 com.android.apksig.apk.ApkFormatException -> L46a
            r31 = r4
            r4 = r28
            r28 = r5
            r5 = r29
            r3.<init>(r4, r5)     // Catch: java.nio.BufferUnderflowException -> L462 com.android.apksig.apk.ApkFormatException -> L464
            r0.add(r3)     // Catch: java.nio.BufferUnderflowException -> L462 com.android.apksig.apk.ApkFormatException -> L464
            r0 = 1000370060(0x3ba06f8c, float:0.00489611)
            if (r4 != r0) goto L3c3
        L360:
            com.android.apksig.SigningCertificateLineage r0 = com.android.apksig.SigningCertificateLineage.readFromV3AttributeValue(r5)     // Catch: java.lang.Exception -> L397 java.lang.IllegalArgumentException -> L3a5 java.lang.SecurityException -> L3b3 java.nio.BufferUnderflowException -> L462 com.android.apksig.apk.ApkFormatException -> L464
            r2.signingCertificateLineage = r0     // Catch: java.lang.Exception -> L397 java.lang.IllegalArgumentException -> L3a5 java.lang.SecurityException -> L3b3 java.nio.BufferUnderflowException -> L462 com.android.apksig.apk.ApkFormatException -> L464
            com.android.apksig.SigningCertificateLineage r0 = r2.signingCertificateLineage     // Catch: java.lang.Exception -> L397 java.lang.IllegalArgumentException -> L3a5 java.lang.SecurityException -> L3b3 java.nio.BufferUnderflowException -> L462 com.android.apksig.apk.ApkFormatException -> L464
            java.util.List<java.security.cert.X509Certificate> r3 = r2.certs     // Catch: java.lang.Exception -> L397 java.lang.IllegalArgumentException -> L3a5 java.lang.SecurityException -> L3b3 java.nio.BufferUnderflowException -> L462 com.android.apksig.apk.ApkFormatException -> L464
            r29 = r6
            r6 = 0
            java.lang.Object r3 = r3.get(r6)     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            com.android.apksig.SigningCertificateLineage r0 = r0.getSubLineage(r3)     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            com.android.apksig.SigningCertificateLineage r3 = r2.signingCertificateLineage     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            int r3 = r3.size()     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            int r6 = r0.size()     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            if (r3 == r6) goto L38e
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_CERT_MISMATCH     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r32 = r0
            r6 = 0
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addError(r3, r0)     // Catch: java.lang.Exception -> L391 java.lang.IllegalArgumentException -> L393 java.lang.SecurityException -> L395 java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            goto L3c0
        L38e:
            r32 = r0
            goto L3c0
        L391:
            r0 = move-exception
            goto L39a
        L393:
            r0 = move-exception
            goto L3a8
        L395:
            r0 = move-exception
            goto L3b6
        L397:
            r0 = move-exception
            r29 = r6
        L39a:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_LINEAGE     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r32 = r0
            r6 = 0
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addError(r3, r0)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            goto L3c0
        L3a5:
            r0 = move-exception
            r29 = r6
        L3a8:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_CERT_MISMATCH     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r32 = r0
            r6 = 0
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addError(r3, r0)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            goto L3c0
        L3b3:
            r0 = move-exception
            r29 = r6
        L3b6:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_DID_NOT_VERIFY     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r32 = r0
            r6 = 0
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addError(r3, r0)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
        L3c0:
            r3 = 1
            goto L456
        L3c3:
            r29 = r6
            r0 = 1436519170(0x559f8b02, float:2.1927423E13)
            if (r4 != r0) goto L42c
            r7 = 1
            int r0 = r1.mMaxSdkVersion     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r3 = 33
            if (r0 < r3) goto L424
            boolean r0 = r1.mFullVerification     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            if (r0 == 0) goto L424
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r5)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.nio.ByteBuffer r0 = r0.order(r3)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            int r0 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.util.OptionalInt r3 = r1.mOptionalRotationMinSdkVersion     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            boolean r3 = r3.isPresent()     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            if (r3 == 0) goto L411
            java.util.OptionalInt r3 = r1.mOptionalRotationMinSdkVersion     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            int r3 = r3.getAsInt()     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            if (r0 == r3) goto L40e
            com.android.apksig.ApkVerifier$Issue r6 = com.android.apksig.ApkVerifier.Issue.V31_ROTATION_MIN_SDK_MISMATCH     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r32 = r5
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.lang.Integer r33 = java.lang.Integer.valueOf(r0)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r16 = 0
            r5[r16] = r33     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.lang.Integer r33 = java.lang.Integer.valueOf(r3)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r18 = 1
            r5[r18] = r33     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addError(r6, r5)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            goto L410
        L40e:
            r32 = r5
        L410:
            goto L423
        L411:
            r32 = r5
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V31_BLOCK_MISSING     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r16 = 0
            r6[r16] = r5     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addError(r3, r6)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
        L423:
            goto L426
        L424:
            r32 = r5
        L426:
            r3 = 1
            goto L456
        L428:
            r0 = move-exception
            goto L47d
        L42a:
            r0 = move-exception
            goto L47d
        L42c:
            r32 = r5
            r0 = -1029262406(0xffffffffc2a6b3ba, float:-83.35103)
            if (r4 != r0) goto L446
            int r0 = r1.mBlockId     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r3 = 462663009(0x1b93ad61, float:2.4431154E-22)
            if (r0 == r3) goto L444
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V31_ROTATION_TARGETS_DEV_RELEASE_ATTR_ON_V3_SIGNER     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r3 = 0
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addWarning(r0, r5)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r3 = 1
            goto L456
        L444:
            r3 = 1
            goto L456
        L446:
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r3 = 1
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r16 = 0
            r5[r16] = r6     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
            r2.addWarning(r0, r5)     // Catch: java.nio.BufferUnderflowException -> L428 com.android.apksig.apk.ApkFormatException -> L42a
        L456:
            r0 = r24
            r5 = r28
            r6 = r29
            r3 = r30
            r4 = r31
            goto L32b
        L462:
            r0 = move-exception
            goto L465
        L464:
            r0 = move-exception
        L465:
            r29 = r6
            goto L47d
        L468:
            r0 = move-exception
            goto L46b
        L46a:
            r0 = move-exception
        L46b:
            r31 = r4
            r28 = r5
            r29 = r6
            goto L47d
        L472:
            r0 = move-exception
            goto L475
        L474:
            r0 = move-exception
        L475:
            r30 = r3
            r31 = r4
            r28 = r5
            r29 = r6
        L47d:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE
            java.lang.Integer r4 = java.lang.Integer.valueOf(r24)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r2.addError(r3, r4)
            return
        L48b:
            r30 = r3
            r31 = r4
            r28 = r5
            r29 = r6
            boolean r3 = r1.mFullVerification
            if (r3 == 0) goto L4b4
            java.util.OptionalInt r3 = r1.mOptionalRotationMinSdkVersion
            boolean r3 = r3.isPresent()
            if (r3 == 0) goto L4b4
            if (r7 != 0) goto L4b4
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V31_ROTATION_MIN_SDK_ATTR_MISSING
            java.util.OptionalInt r4 = r1.mOptionalRotationMinSdkVersion
            int r4 = r4.getAsInt()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r2.addWarning(r3, r4)
        L4b4:
            return
        L4b5:
            r0 = move-exception
            r17 = r3
            r20 = r4
            r19 = r5
            r22 = r6
            r23 = r7
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SUPPORTED_SIGNATURES
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r2.addError(r3, r4)
            return
    }

    public static void parseSigners(java.nio.ByteBuffer r3, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r4, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r5) throws java.security.NoSuchAlgorithmException {
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = new com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            r0.<init>(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setResult(r5)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setContentDigestsToVerify(r4)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            r1 = 0
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setFullVerification(r1)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            com.android.apksig.internal.apk.v3.V3SchemeVerifier r0 = r0.build()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            r0.parseSigners()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1b java.io.IOException -> L1d
            return
        L1b:
            r0 = move-exception
            goto L1e
        L1d:
            r0 = move-exception
        L1e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "An exception was encountered when attempting to parse the signers from the provided APK Signature Scheme v3 block"
            r1.<init>(r2, r0)
            throw r1
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.Result verify(com.android.apksig.util.RunnablesExecutor r2, com.android.apksig.util.DataSource r3, com.android.apksig.apk.ApkUtils.ZipSections r4, int r5, int r6) throws java.io.IOException, java.security.NoSuchAlgorithmException, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = new com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder
            r0.<init>(r3, r4, r5, r6)
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setRunnablesExecutor(r2)
            r1 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setBlockId(r1)
            com.android.apksig.internal.apk.v3.V3SchemeVerifier r0 = r0.build()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r0.verify()
            return r0
    }

    public com.android.apksig.internal.apk.ApkSigningBlockUtils.Result parseSigners() throws java.io.IOException, java.security.NoSuchAlgorithmException, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            r8 = this;
            r0 = 0
            java.nio.ByteBuffer r1 = r8.mApkSignatureSchemeV3Block     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            if (r1 != 0) goto L15
            com.android.apksig.util.DataSource r1 = r8.mApk     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            com.android.apksig.apk.ApkUtils$ZipSections r2 = r8.mZipSections     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            int r3 = r8.mBlockId     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r4 = r8.mResult     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            com.android.apksig.internal.apk.SignatureInfo r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r1, r2, r3, r4)     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            java.nio.ByteBuffer r2 = r1.signatureBlock     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            r8.mApkSignatureSchemeV3Block = r2     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
        L15:
            java.nio.ByteBuffer r1 = r8.mApkSignatureSchemeV3Block     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            java.nio.ByteBuffer r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r1)     // Catch: com.android.apksig.apk.ApkFormatException -> L6f
            boolean r2 = r1.hasRemaining()
            if (r2 != 0) goto L2e
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r2 = r8.mResult
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNERS
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.addError(r3, r0)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r8.mResult
            return r0
        L2e:
            java.lang.String r2 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r2)     // Catch: java.security.cert.CertificateException -> L66
            r3 = 0
        L36:
            boolean r4 = r1.hasRemaining()
            if (r4 == 0) goto L63
            r4 = r3
            int r3 = r3 + 1
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r5 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo
            r5.<init>()
            r5.index = r4
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r6 = r8.mResult
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r6 = r6.signers
            r6.add(r5)
            java.nio.ByteBuffer r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r1)     // Catch: java.nio.BufferUnderflowException -> L56 com.android.apksig.apk.ApkFormatException -> L58
            r8.parseSigner(r6, r2, r5)     // Catch: java.nio.BufferUnderflowException -> L56 com.android.apksig.apk.ApkFormatException -> L58
            goto L36
        L56:
            r6 = move-exception
            goto L59
        L58:
            r6 = move-exception
        L59:
            com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNER
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r5.addError(r7, r0)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r8.mResult
            return r0
        L63:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r8.mResult
            return r0
        L66:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Failed to obtain X.509 CertificateFactory"
            r2.<init>(r3, r0)
            throw r2
        L6f:
            r1 = move-exception
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r2 = r8.mResult
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNERS
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.addError(r3, r0)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r8.mResult
            return r0
    }

    public com.android.apksig.internal.apk.ApkSigningBlockUtils.Result verify() throws java.io.IOException, java.security.NoSuchAlgorithmException, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            r18 = this;
            r1 = r18
            com.android.apksig.util.DataSource r0 = r1.mApk
            if (r0 == 0) goto L138
            com.android.apksig.apk.ApkUtils$ZipSections r0 = r1.mZipSections
            if (r0 == 0) goto L138
            com.android.apksig.util.DataSource r0 = r1.mApk
            com.android.apksig.apk.ApkUtils$ZipSections r2 = r1.mZipSections
            int r3 = r1.mBlockId
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r4 = r1.mResult
            com.android.apksig.internal.apk.SignatureInfo r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r0, r2, r3, r4)
            java.nio.ByteBuffer r0 = r2.signatureBlock
            r1.mApkSignatureSchemeV3Block = r0
            com.android.apksig.util.DataSource r0 = r1.mApk
            r3 = 0
            long r5 = r2.apkSigningBlockOffset
            com.android.apksig.util.DataSource r3 = r0.slice(r3, r5)
            com.android.apksig.util.DataSource r0 = r1.mApk
            long r4 = r2.centralDirOffset
            long r6 = r2.eocdOffset
            long r8 = r2.centralDirOffset
            long r6 = r6 - r8
            com.android.apksig.util.DataSource r4 = r0.slice(r4, r6)
            java.nio.ByteBuffer r5 = r2.eocd
            r18.parseSigners()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            boolean r0 = r0.containsErrors()
            if (r0 == 0) goto L41
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            return r0
        L41:
            com.android.apksig.util.RunnablesExecutor r7 = r1.mExecutor
            java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r11 = r1.mContentDigestsToVerify
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r12 = r1.mResult
            r8 = r3
            r9 = r4
            r10 = r5
            com.android.apksig.internal.apk.ApkSigningBlockUtils.verifyIntegrity(r7, r8, r9, r10, r11, r12)
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r6 = r0
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r0.signers
            java.util.Iterator r0 = r0.iterator()
        L5b:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L71
            java.lang.Object r7 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r7 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r7
            int r8 = r7.minSdkVersion
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.put(r8, r7)
            goto L5b
        L71:
            r0 = 0
            r7 = 0
            r8 = 0
            java.util.ArrayList r9 = new java.util.ArrayList
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r10 = r1.mResult
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r10 = r10.signers
            int r10 = r10.size()
            r9.<init>(r10)
            java.util.Collection r10 = r6.values()
            java.util.Iterator r10 = r10.iterator()
        L89:
            boolean r11 = r10.hasNext()
            r12 = 0
            if (r11 == 0) goto Le4
            java.lang.Object r11 = r10.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r11 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r11
            int r13 = r11.minSdkVersion
            int r14 = r11.maxSdkVersion
            if (r0 != 0) goto L9e
            r0 = r13
            goto Lb2
        L9e:
            int r15 = r7 + 1
            if (r13 == r15) goto Lb0
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r10 = r1.mResult
            com.android.apksig.ApkVerifier$Issue r15 = com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_SDK_VERSIONS
            r16 = r0
            java.lang.Object[] r0 = new java.lang.Object[r12]
            r10.addError(r15, r0)
            r17 = r2
            goto Le8
        Lb0:
            r16 = r0
        Lb2:
            r7 = r14
            com.android.apksig.SigningCertificateLineage r15 = r11.signingCertificateLineage
            if (r15 == 0) goto Ldb
            com.android.apksig.SigningCertificateLineage r15 = r11.signingCertificateLineage
            int r15 = r15.size()
            if (r15 >= r8) goto Lcf
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r10 = r1.mResult
            r16 = r0
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_LINEAGES
            r17 = r2
            java.lang.Object[] r2 = new java.lang.Object[r12]
            r10.addError(r0, r2)
            r2 = r16
            goto Lea
        Lcf:
            r16 = r0
            r17 = r2
            r0 = r15
            com.android.apksig.SigningCertificateLineage r2 = r11.signingCertificateLineage
            r9.add(r2)
            r8 = r0
            goto Ldf
        Ldb:
            r16 = r0
            r17 = r2
        Ldf:
            r0 = r16
            r2 = r17
            goto L89
        Le4:
            r16 = r0
            r17 = r2
        Le8:
            r2 = r16
        Lea:
            int r0 = r1.mMinSdkVersion
            r10 = 1
            if (r2 > r0) goto L103
            java.util.OptionalInt r0 = r1.mOptionalRotationMinSdkVersion
            boolean r0 = r0.isPresent()
            if (r0 == 0) goto Lff
            java.util.OptionalInt r0 = r1.mOptionalRotationMinSdkVersion
            int r0 = r0.getAsInt()
            int r0 = r0 - r10
            goto L101
        Lff:
            int r0 = r1.mMaxSdkVersion
        L101:
            if (r7 >= r0) goto L116
        L103:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            com.android.apksig.ApkVerifier$Issue r11 = com.android.apksig.ApkVerifier.Issue.V3_MISSING_SDK_VERSIONS
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r14}
            r0.addError(r11, r13)
        L116:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult     // Catch: java.lang.IllegalArgumentException -> L11f
            com.android.apksig.SigningCertificateLineage r11 = com.android.apksig.SigningCertificateLineage.consolidateLineages(r9)     // Catch: java.lang.IllegalArgumentException -> L11f
            r0.signingCertificateLineage = r11     // Catch: java.lang.IllegalArgumentException -> L11f
            goto L129
        L11f:
            r0 = move-exception
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r11 = r1.mResult
            com.android.apksig.ApkVerifier$Issue r13 = com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_LINEAGES
            java.lang.Object[] r12 = new java.lang.Object[r12]
            r11.addError(r13, r12)
        L129:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            boolean r0 = r0.containsErrors()
            if (r0 != 0) goto L135
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            r0.verified = r10
        L135:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r1.mResult
            return r0
        L138:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "A non-null apk and zip sections must be specified to verify an APK's v3 signatures"
            r0.<init>(r2)
            throw r0
    }
}
