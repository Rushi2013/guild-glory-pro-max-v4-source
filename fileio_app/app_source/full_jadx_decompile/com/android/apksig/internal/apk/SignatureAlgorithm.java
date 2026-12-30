package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public enum SignatureAlgorithm extends java.lang.Enum<com.android.apksig.internal.apk.SignatureAlgorithm> {
    private static final /* synthetic */ com.android.apksig.internal.apk.SignatureAlgorithm[] $VALUES = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm DETDSA_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm DSA_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm ECDSA_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm ECDSA_WITH_SHA512 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm RSA_PKCS1_V1_5_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm RSA_PKCS1_V1_5_WITH_SHA512 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm RSA_PSS_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm RSA_PSS_WITH_SHA512 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm VERITY_DSA_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm VERITY_ECDSA_WITH_SHA256 = null;
    public static final com.android.apksig.internal.apk.SignatureAlgorithm VERITY_RSA_PKCS1_V1_5_WITH_SHA256 = null;
    private final com.android.apksig.internal.apk.ContentDigestAlgorithm mContentDigestAlgorithm;
    private final int mId;
    private final java.lang.String mJcaKeyAlgorithm;
    private final int mJcaSigAlgMinSdkVersion;
    private final com.android.apksig.internal.util.Pair<java.lang.String, ? extends java.security.spec.AlgorithmParameterSpec> mJcaSignatureAlgAndParams;
    private final int mMinSdkVersion;

    private static /* synthetic */ com.android.apksig.internal.apk.SignatureAlgorithm[] $values() {
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PSS_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r1 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PSS_WITH_SHA512
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA512
            com.android.apksig.internal.apk.SignatureAlgorithm r4 = com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r5 = com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA512
            com.android.apksig.internal.apk.SignatureAlgorithm r6 = com.android.apksig.internal.apk.SignatureAlgorithm.DSA_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r7 = com.android.apksig.internal.apk.SignatureAlgorithm.DETDSA_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r8 = com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_RSA_PKCS1_V1_5_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r9 = com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_ECDSA_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm r10 = com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_DSA_WITH_SHA256
            com.android.apksig.internal.apk.SignatureAlgorithm[] r0 = new com.android.apksig.internal.apk.SignatureAlgorithm[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            return r0
    }

    static {
            com.android.apksig.internal.apk.SignatureAlgorithm r9 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r1 = "RSA_PSS_WITH_SHA256"
            r2 = 0
            r3 = 257(0x101, float:3.6E-43)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r4 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            java.lang.String r5 = "RSA"
            java.security.spec.PSSParameterSpec r0 = new java.security.spec.PSSParameterSpec
            java.lang.String r11 = "SHA-256"
            java.lang.String r12 = "MGF1"
            java.security.spec.MGF1ParameterSpec r13 = java.security.spec.MGF1ParameterSpec.SHA256
            r14 = 32
            r15 = 1
            r10 = r0
            r10.<init>(r11, r12, r13, r14, r15)
            java.lang.String r6 = "SHA256withRSA/PSS"
            com.android.apksig.internal.util.Pair r6 = com.android.apksig.internal.util.Pair.of(r6, r0)
            r7 = 24
            r8 = 23
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PSS_WITH_SHA256 = r9
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r11 = "RSA_PSS_WITH_SHA512"
            r12 = 1
            r13 = 258(0x102, float:3.62E-43)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r14 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            java.lang.String r15 = "RSA"
            java.security.spec.PSSParameterSpec r7 = new java.security.spec.PSSParameterSpec
            java.lang.String r2 = "SHA-512"
            java.lang.String r3 = "MGF1"
            java.security.spec.MGF1ParameterSpec r4 = java.security.spec.MGF1ParameterSpec.SHA512
            r5 = 64
            r6 = 1
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r1 = "SHA512withRSA/PSS"
            com.android.apksig.internal.util.Pair r16 = com.android.apksig.internal.util.Pair.of(r1, r7)
            r17 = 24
            r18 = 23
            r10 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PSS_WITH_SHA512 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r2 = "RSA_PKCS1_V1_5_WITH_SHA256"
            r3 = 2
            r4 = 259(0x103, float:3.63E-43)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            java.lang.String r6 = "RSA"
            java.lang.String r10 = "SHA256withRSA"
            r11 = 0
            com.android.apksig.internal.util.Pair r7 = com.android.apksig.internal.util.Pair.of(r10, r11)
            r8 = 24
            r9 = 1
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r13 = "RSA_PKCS1_V1_5_WITH_SHA512"
            r14 = 3
            r15 = 260(0x104, float:3.64E-43)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r16 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            java.lang.String r17 = "RSA"
            java.lang.String r1 = "SHA512withRSA"
            com.android.apksig.internal.util.Pair r18 = com.android.apksig.internal.util.Pair.of(r1, r11)
            r19 = 24
            r20 = 1
            r12 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20)
            com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA512 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r2 = "ECDSA_WITH_SHA256"
            r3 = 4
            r4 = 513(0x201, float:7.19E-43)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            java.lang.String r6 = "EC"
            java.lang.String r12 = "SHA256withECDSA"
            com.android.apksig.internal.util.Pair r7 = com.android.apksig.internal.util.Pair.of(r12, r11)
            r9 = 11
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r14 = "ECDSA_WITH_SHA512"
            r15 = 5
            r16 = 514(0x202, float:7.2E-43)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r17 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            java.lang.String r18 = "EC"
            java.lang.String r1 = "SHA512withECDSA"
            com.android.apksig.internal.util.Pair r19 = com.android.apksig.internal.util.Pair.of(r1, r11)
            r20 = 24
            r21 = 11
            r13 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
            com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA512 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r2 = "DSA_WITH_SHA256"
            r3 = 6
            r4 = 769(0x301, float:1.078E-42)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            java.lang.String r6 = "DSA"
            java.lang.String r13 = "SHA256withDSA"
            com.android.apksig.internal.util.Pair r7 = com.android.apksig.internal.util.Pair.of(r13, r11)
            r9 = 1
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.android.apksig.internal.apk.SignatureAlgorithm.DSA_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r15 = "DETDSA_WITH_SHA256"
            r16 = 7
            r17 = 769(0x301, float:1.078E-42)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r18 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            java.lang.String r19 = "DSA"
            java.lang.String r1 = "SHA256withDetDSA"
            com.android.apksig.internal.util.Pair r20 = com.android.apksig.internal.util.Pair.of(r1, r11)
            r21 = 24
            r22 = 1
            r14 = r0
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22)
            com.android.apksig.internal.apk.SignatureAlgorithm.DETDSA_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r2 = "VERITY_RSA_PKCS1_V1_5_WITH_SHA256"
            r3 = 8
            r4 = 1057(0x421, float:1.481E-42)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            java.lang.String r6 = "RSA"
            com.android.apksig.internal.util.Pair r7 = com.android.apksig.internal.util.Pair.of(r10, r11)
            r8 = 28
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_RSA_PKCS1_V1_5_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r15 = "VERITY_ECDSA_WITH_SHA256"
            r16 = 9
            r17 = 1059(0x423, float:1.484E-42)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r18 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            java.lang.String r19 = "EC"
            com.android.apksig.internal.util.Pair r20 = com.android.apksig.internal.util.Pair.of(r12, r11)
            r21 = 28
            r22 = 11
            r14 = r0
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22)
            com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_ECDSA_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = new com.android.apksig.internal.apk.SignatureAlgorithm
            java.lang.String r2 = "VERITY_DSA_WITH_SHA256"
            r3 = 10
            r4 = 1061(0x425, float:1.487E-42)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            java.lang.String r6 = "DSA"
            com.android.apksig.internal.util.Pair r7 = com.android.apksig.internal.util.Pair.of(r13, r11)
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_DSA_WITH_SHA256 = r0
            com.android.apksig.internal.apk.SignatureAlgorithm[] r0 = $values()
            com.android.apksig.internal.apk.SignatureAlgorithm.$VALUES = r0
            return
    }

    SignatureAlgorithm(java.lang.String r1, int r2, int r3, com.android.apksig.internal.apk.ContentDigestAlgorithm r4, java.lang.String r5, com.android.apksig.internal.util.Pair r6, int r7, int r8) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.mId = r3
            r0.mContentDigestAlgorithm = r4
            r0.mJcaKeyAlgorithm = r5
            r0.mJcaSignatureAlgAndParams = r6
            r0.mMinSdkVersion = r7
            r0.mJcaSigAlgMinSdkVersion = r8
            return
    }

    public static com.android.apksig.internal.apk.SignatureAlgorithm findById(int r5) {
            com.android.apksig.internal.apk.SignatureAlgorithm[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L14
            r3 = r0[r2]
            int r4 = r3.getId()
            if (r4 != r5) goto L11
            return r3
        L11:
            int r2 = r2 + 1
            goto L6
        L14:
            r0 = 0
            return r0
    }

    public static com.android.apksig.internal.apk.SignatureAlgorithm valueOf(java.lang.String r1) {
            java.lang.Class<com.android.apksig.internal.apk.SignatureAlgorithm> r0 = com.android.apksig.internal.apk.SignatureAlgorithm.class
            java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = (com.android.apksig.internal.apk.SignatureAlgorithm) r0
            return r0
    }

    public static com.android.apksig.internal.apk.SignatureAlgorithm[] values() {
            com.android.apksig.internal.apk.SignatureAlgorithm[] r0 = com.android.apksig.internal.apk.SignatureAlgorithm.$VALUES
            java.lang.Object r0 = r0.clone()
            com.android.apksig.internal.apk.SignatureAlgorithm[] r0 = (com.android.apksig.internal.apk.SignatureAlgorithm[]) r0
            return r0
    }

    public com.android.apksig.internal.apk.ContentDigestAlgorithm getContentDigestAlgorithm() {
            r1 = this;
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = r1.mContentDigestAlgorithm
            return r0
    }

    public int getId() {
            r1 = this;
            int r0 = r1.mId
            return r0
    }

    public java.lang.String getJcaKeyAlgorithm() {
            r1 = this;
            java.lang.String r0 = r1.mJcaKeyAlgorithm
            return r0
    }

    public int getJcaSigAlgMinSdkVersion() {
            r1 = this;
            int r0 = r1.mJcaSigAlgMinSdkVersion
            return r0
    }

    public com.android.apksig.internal.util.Pair<java.lang.String, ? extends java.security.spec.AlgorithmParameterSpec> getJcaSignatureAlgorithmAndParams() {
            r1 = this;
            com.android.apksig.internal.util.Pair<java.lang.String, ? extends java.security.spec.AlgorithmParameterSpec> r0 = r1.mJcaSignatureAlgAndParams
            return r0
    }

    public int getMinSdkVersion() {
            r1 = this;
            int r0 = r1.mMinSdkVersion
            return r0
    }
}
