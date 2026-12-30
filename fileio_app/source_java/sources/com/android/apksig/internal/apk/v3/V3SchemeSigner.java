package com.android.apksig.internal.apk.v3;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class V3SchemeSigner {
    public static final int APK_SIGNATURE_SCHEME_V3_BLOCK_ID = -262969152;
    public static final int PROOF_OF_ROTATION_ATTR_ID = 1000370060;
    private final com.android.apksig.util.DataSource mBeforeCentralDir;
    private final int mBlockId;
    private final com.android.apksig.util.DataSource mCentralDir;
    private final com.android.apksig.util.DataSource mEocd;
    private final com.android.apksig.util.RunnablesExecutor mExecutor;
    private final java.util.OptionalInt mOptionalRotationMinSdkVersion;
    private final boolean mRotationTargetsDevRelease;
    private final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> mSignerConfigs;

    /* renamed from: com.android.apksig.internal.apk.v3.V3SchemeSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Builder {
        private final com.android.apksig.util.DataSource mBeforeCentralDir;
        private int mBlockId;
        private final com.android.apksig.util.DataSource mCentralDir;
        private final com.android.apksig.util.DataSource mEocd;
        private com.android.apksig.util.RunnablesExecutor mExecutor;
        private java.util.OptionalInt mOptionalRotationMinSdkVersion;
        private boolean mRotationTargetsDevRelease;
        private final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> mSignerConfigs;

        public Builder(com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3, com.android.apksig.util.DataSource r4, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r5) {
                r1 = this;
                r1.<init>()
                com.android.apksig.util.RunnablesExecutor r0 = com.android.apksig.util.RunnablesExecutor.MULTI_THREADED
                r1.mExecutor = r0
                r0 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
                r1.mBlockId = r0
                java.util.OptionalInt r0 = java.util.OptionalInt.empty()
                r1.mOptionalRotationMinSdkVersion = r0
                r0 = 0
                r1.mRotationTargetsDevRelease = r0
                r1.mBeforeCentralDir = r2
                r1.mCentralDir = r3
                r1.mEocd = r4
                r1.mSignerConfigs = r5
                return
        }

        public com.android.apksig.internal.apk.v3.V3SchemeSigner build() {
                r11 = this;
                com.android.apksig.internal.apk.v3.V3SchemeSigner r10 = new com.android.apksig.internal.apk.v3.V3SchemeSigner
                com.android.apksig.util.DataSource r1 = r11.mBeforeCentralDir
                com.android.apksig.util.DataSource r2 = r11.mCentralDir
                com.android.apksig.util.DataSource r3 = r11.mEocd
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig> r4 = r11.mSignerConfigs
                com.android.apksig.util.RunnablesExecutor r5 = r11.mExecutor
                int r6 = r11.mBlockId
                java.util.OptionalInt r7 = r11.mOptionalRotationMinSdkVersion
                boolean r8 = r11.mRotationTargetsDevRelease
                r9 = 0
                r0 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r10
        }

        public com.android.apksig.internal.apk.v3.V3SchemeSigner.Builder setBlockId(int r1) {
                r0 = this;
                r0.mBlockId = r1
                return r0
        }

        public com.android.apksig.internal.apk.v3.V3SchemeSigner.Builder setRotationMinSdkVersion(int r2) {
                r1 = this;
                java.util.OptionalInt r0 = java.util.OptionalInt.of(r2)
                r1.mOptionalRotationMinSdkVersion = r0
                return r1
        }

        public com.android.apksig.internal.apk.v3.V3SchemeSigner.Builder setRotationTargetsDevRelease(boolean r1) {
                r0 = this;
                r0.mRotationTargetsDevRelease = r1
                return r0
        }

        public com.android.apksig.internal.apk.v3.V3SchemeSigner.Builder setRunnablesExecutor(com.android.apksig.util.RunnablesExecutor r1) {
                r0 = this;
                r0.mExecutor = r1
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class V3SignatureSchemeBlock {

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        private static final class SignedData {
            public byte[] additionalAttributes;
            public java.util.List<byte[]> certificates;
            public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> digests;
            public int maxSdkVersion;
            public int minSdkVersion;

            private SignedData() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* synthetic */ SignedData(com.android.apksig.internal.apk.v3.V3SchemeSigner.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        private static final class Signer {
            public int maxSdkVersion;
            public int minSdkVersion;
            public byte[] publicKey;
            public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> signatures;
            public byte[] signedData;

            private Signer() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* synthetic */ Signer(com.android.apksig.internal.apk.v3.V3SchemeSigner.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        private V3SignatureSchemeBlock() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    private V3SchemeSigner(com.android.apksig.util.DataSource r1, com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r4, com.android.apksig.util.RunnablesExecutor r5, int r6, java.util.OptionalInt r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.mBeforeCentralDir = r1
            r0.mCentralDir = r2
            r0.mEocd = r3
            r0.mSignerConfigs = r4
            r0.mExecutor = r5
            r0.mBlockId = r6
            r0.mOptionalRotationMinSdkVersion = r7
            r0.mRotationTargetsDevRelease = r8
            return
    }

    /* synthetic */ V3SchemeSigner(com.android.apksig.util.DataSource r1, com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3, java.util.List r4, com.android.apksig.util.RunnablesExecutor r5, int r6, java.util.OptionalInt r7, boolean r8, com.android.apksig.internal.apk.v3.V3SchemeSigner.AnonymousClass1 r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    private byte[] encodeSignedData(com.android.apksig.internal.apk.v3.V3SchemeSigner.V3SignatureSchemeBlock.SignedData r7) {
            r6 = this;
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r0 = r7.digests
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r0)
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r0)
            java.util.List<byte[]> r1 = r7.certificates
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r1)
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r1)
            byte[] r2 = r7.additionalAttributes
            byte[] r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r2)
            int r3 = r0.length
            int r4 = r1.length
            int r3 = r3 + r4
            int r3 = r3 + 4
            int r3 = r3 + 4
            int r4 = r2.length
            int r3 = r3 + r4
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r5)
            r4.put(r0)
            r4.put(r1)
            int r5 = r7.minSdkVersion
            r4.putInt(r5)
            int r5 = r7.maxSdkVersion
            r4.putInt(r5)
            r4.put(r2)
            byte[] r5 = r4.array()
            return r5
    }

    private byte[] encodeSigner(com.android.apksig.internal.apk.v3.V3SchemeSigner.V3SignatureSchemeBlock.Signer r7) {
            r6 = this;
            byte[] r0 = r7.signedData
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r0)
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r1 = r7.signatures
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r1)
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r1)
            byte[] r2 = r7.publicKey
            byte[] r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r2)
            int r3 = r0.length
            int r3 = r3 + 4
            int r3 = r3 + 4
            int r4 = r1.length
            int r3 = r3 + r4
            int r4 = r2.length
            int r3 = r3 + r4
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r5)
            r4.put(r0)
            int r5 = r7.minSdkVersion
            r4.putInt(r5)
            int r5 = r7.maxSdkVersion
            r4.putInt(r5)
            r4.put(r1)
            r4.put(r2)
            byte[] r5 = r4.array()
            return r5
    }

    private byte[] generateAdditionalAttributes(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r7) {
            r6 = this;
            com.android.apksig.SigningCertificateLineage r0 = r7.mSigningCertificateLineage
            r1 = 0
            if (r0 == 0) goto L2b
            com.android.apksig.SigningCertificateLineage r0 = r7.mSigningCertificateLineage
            byte[] r0 = generateV3SignerAttribute(r0)
            boolean r2 = r6.mRotationTargetsDevRelease
            if (r2 == 0) goto L2a
            int r2 = r6.mBlockId
            r3 = 462663009(0x1b93ad61, float:2.4431154E-22)
            if (r2 == r3) goto L17
            goto L2a
        L17:
            byte[] r2 = generateV31RotationTargetsDevReleaseAttribute()
            int r3 = r0.length
            int r4 = r2.length
            int r3 = r3 + r4
            byte[] r3 = new byte[r3]
            int r4 = r0.length
            java.lang.System.arraycopy(r0, r1, r3, r1, r4)
            int r4 = r0.length
            int r5 = r2.length
            java.lang.System.arraycopy(r2, r1, r3, r4, r5)
            return r3
        L2a:
            return r0
        L2b:
            java.util.OptionalInt r0 = r6.mOptionalRotationMinSdkVersion
            boolean r0 = r0.isPresent()
            if (r0 == 0) goto L3e
            java.util.OptionalInt r0 = r6.mOptionalRotationMinSdkVersion
            int r0 = r0.getAsInt()
            byte[] r0 = generateV3RotationMinSdkVersionStrippingProtectionAttribute(r0)
            return r0
        L3e:
            byte[] r0 = new byte[r1]
            return r0
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.SigningSchemeBlockAndDigests generateApkSignatureSchemeV3Block(com.android.apksig.util.RunnablesExecutor r2, com.android.apksig.util.DataSource r3, com.android.apksig.util.DataSource r4, com.android.apksig.util.DataSource r5, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r6) throws java.io.IOException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r0 = new com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder
            r0.<init>(r3, r4, r5, r6)
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r0 = r0.setRunnablesExecutor(r2)
            r1 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r0 = r0.setBlockId(r1)
            com.android.apksig.internal.apk.v3.V3SchemeSigner r0 = r0.build()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r0 = r0.generateApkSignatureSchemeV3BlockAndDigests()
            return r0
    }

    private com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> generateApkSignatureSchemeV3Block(java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r9) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            r8 = this;
            java.lang.String r0 = " failed"
            java.lang.String r1 = "Signer #"
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig> r3 = r8.mSignerConfigs
            int r3 = r3.size()
            r2.<init>(r3)
            r3 = 0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig> r4 = r8.mSignerConfigs
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L65
            java.lang.Object r5 = r4.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r5 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r5
            int r3 = r3 + 1
            byte[] r6 = r8.generateSignerBlock(r5, r9)     // Catch: java.security.SignatureException -> L2d java.security.InvalidKeyException -> L49
            r2.add(r6)
            goto L16
        L2d:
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
        L49:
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
        L65:
            r0 = 1
            byte[][] r0 = new byte[r0]
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r2)
            r4 = 0
            r0[r4] = r1
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r0)
            int r1 = r8.mBlockId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r1)
            return r0
    }

    private byte[] generateSignerBlock(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r11, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r12) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            r10 = this;
            java.util.List<java.security.cert.X509Certificate> r0 = r11.certificates
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc1
            java.util.List<java.security.cert.X509Certificate> r0 = r11.certificates
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.security.PublicKey r0 = r0.getPublicKey()
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodePublicKey(r0)
            com.android.apksig.internal.apk.v3.V3SchemeSigner$V3SignatureSchemeBlock$SignedData r2 = new com.android.apksig.internal.apk.v3.V3SchemeSigner$V3SignatureSchemeBlock$SignedData
            r3 = 0
            r2.<init>(r3)
            java.util.List<java.security.cert.X509Certificate> r4 = r11.certificates     // Catch: java.security.cert.CertificateEncodingException -> Lb8
            java.util.List r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeCertificates(r4)     // Catch: java.security.cert.CertificateEncodingException -> Lb8
            r2.certificates = r4     // Catch: java.security.cert.CertificateEncodingException -> Lb8
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r5 = r11.signatureAlgorithms
            int r5 = r5.size()
            r4.<init>(r5)
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r5 = r11.signatureAlgorithms
            java.util.Iterator r5 = r5.iterator()
        L39:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L85
            java.lang.Object r6 = r5.next()
            com.android.apksig.internal.apk.SignatureAlgorithm r6 = (com.android.apksig.internal.apk.SignatureAlgorithm) r6
            com.android.apksig.internal.apk.ContentDigestAlgorithm r7 = r6.getContentDigestAlgorithm()
            java.lang.Object r8 = r12.get(r7)
            byte[] r8 = (byte[]) r8
            if (r8 == 0) goto L62
            int r9 = r6.getId()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            com.android.apksig.internal.util.Pair r9 = com.android.apksig.internal.util.Pair.of(r9, r8)
            r4.add(r9)
            goto L39
        L62:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r9 = " content digest for "
            java.lang.StringBuilder r5 = r5.append(r9)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r9 = " not computed"
            java.lang.StringBuilder r5 = r5.append(r9)
            java.lang.String r5 = r5.toString()
            r3.<init>(r5)
            throw r3
        L85:
            r2.digests = r4
            int r5 = r11.minSdkVersion
            r2.minSdkVersion = r5
            int r5 = r11.maxSdkVersion
            r2.maxSdkVersion = r5
            byte[] r5 = r10.generateAdditionalAttributes(r11)
            r2.additionalAttributes = r5
            com.android.apksig.internal.apk.v3.V3SchemeSigner$V3SignatureSchemeBlock$Signer r5 = new com.android.apksig.internal.apk.v3.V3SchemeSigner$V3SignatureSchemeBlock$Signer
            r5.<init>(r3)
            r3 = r5
            byte[] r5 = r10.encodeSignedData(r2)
            r3.signedData = r5
            int r5 = r11.minSdkVersion
            r3.minSdkVersion = r5
            int r5 = r11.maxSdkVersion
            r3.maxSdkVersion = r5
            r3.publicKey = r1
            byte[] r5 = r3.signedData
            java.util.List r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r11, r5)
            r3.signatures = r5
            byte[] r5 = r10.encodeSigner(r3)
            return r5
        Lb8:
            r3 = move-exception
            java.security.SignatureException r4 = new java.security.SignatureException
            java.lang.String r5 = "Failed to encode certificates"
            r4.<init>(r5, r3)
            throw r4
        Lc1:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "No certificates configured for signer"
            r0.<init>(r1)
            throw r0
    }

    private static byte[] generateV31RotationTargetsDevReleaseAttribute() {
            r0 = 8
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            int r2 = r0 + (-4)
            r1.putInt(r2)
            r2 = -1029262406(0xffffffffc2a6b3ba, float:-83.35103)
            r1.putInt(r2)
            byte[] r2 = r1.array()
            return r2
    }

    private static byte[] generateV3RotationMinSdkVersionStrippingProtectionAttribute(int r3) {
            r0 = 12
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            int r2 = r0 + (-4)
            r1.putInt(r2)
            r2 = 1436519170(0x559f8b02, float:2.1927423E13)
            r1.putInt(r2)
            r1.putInt(r3)
            byte[] r2 = r1.array()
            return r2
    }

    public static byte[] generateV3SignerAttribute(com.android.apksig.SigningCertificateLineage r4) {
            byte[] r0 = r4.encodeSigningCertificateLineage()
            int r1 = r0.length
            int r1 = r1 + 8
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2.order(r3)
            int r3 = r0.length
            int r3 = r3 + 4
            r2.putInt(r3)
            r3 = 1000370060(0x3ba06f8c, float:0.00489611)
            r2.putInt(r3)
            r2.put(r0)
            byte[] r3 = r2.array()
            return r3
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

    public com.android.apksig.internal.apk.ApkSigningBlockUtils.SigningSchemeBlockAndDigests generateApkSignatureSchemeV3BlockAndDigests() throws java.io.IOException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            r5 = this;
            com.android.apksig.util.RunnablesExecutor r0 = r5.mExecutor
            com.android.apksig.util.DataSource r1 = r5.mBeforeCentralDir
            com.android.apksig.util.DataSource r2 = r5.mCentralDir
            com.android.apksig.util.DataSource r3 = r5.mEocd
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig> r4 = r5.mSignerConfigs
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.computeContentDigests(r0, r1, r2, r3, r4)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests
            java.lang.Object r2 = r0.getSecond()
            java.util.Map r2 = (java.util.Map) r2
            com.android.apksig.internal.util.Pair r2 = r5.generateApkSignatureSchemeV3Block(r2)
            java.lang.Object r3 = r0.getSecond()
            java.util.Map r3 = (java.util.Map) r3
            r1.<init>(r2, r3)
            return r1
    }
}
