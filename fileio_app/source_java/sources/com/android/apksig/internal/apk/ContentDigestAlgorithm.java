package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public enum ContentDigestAlgorithm extends java.lang.Enum<com.android.apksig.internal.apk.ContentDigestAlgorithm> {
    private static final /* synthetic */ com.android.apksig.internal.apk.ContentDigestAlgorithm[] $VALUES = null;
    public static final com.android.apksig.internal.apk.ContentDigestAlgorithm CHUNKED_SHA256 = null;
    public static final com.android.apksig.internal.apk.ContentDigestAlgorithm CHUNKED_SHA512 = null;
    public static final com.android.apksig.internal.apk.ContentDigestAlgorithm SHA256 = null;
    public static final com.android.apksig.internal.apk.ContentDigestAlgorithm VERITY_CHUNKED_SHA256 = null;
    private final int mChunkDigestOutputSizeBytes;
    private final int mId;
    private final java.lang.String mJcaMessageDigestAlgorithm;

    private static /* synthetic */ com.android.apksig.internal.apk.ContentDigestAlgorithm[] $values() {
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            com.android.apksig.internal.apk.ContentDigestAlgorithm r2 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = com.android.apksig.internal.apk.ContentDigestAlgorithm.SHA256
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = new com.android.apksig.internal.apk.ContentDigestAlgorithm[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.android.apksig.internal.apk.ContentDigestAlgorithm r6 = new com.android.apksig.internal.apk.ContentDigestAlgorithm
            java.lang.String r1 = "CHUNKED_SHA256"
            r2 = 0
            r3 = 1
            java.lang.String r4 = "SHA-256"
            r5 = 32
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256 = r6
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = new com.android.apksig.internal.apk.ContentDigestAlgorithm
            java.lang.String r8 = "CHUNKED_SHA512"
            r9 = 1
            r10 = 2
            java.lang.String r11 = "SHA-512"
            r12 = 64
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12)
            com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512 = r0
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = new com.android.apksig.internal.apk.ContentDigestAlgorithm
            java.lang.String r2 = "VERITY_CHUNKED_SHA256"
            r3 = 2
            r4 = 3
            java.lang.String r5 = "SHA-256"
            r6 = 32
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256 = r0
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = new com.android.apksig.internal.apk.ContentDigestAlgorithm
            java.lang.String r8 = "SHA256"
            r9 = 3
            r10 = 4
            java.lang.String r11 = "SHA-256"
            r12 = 32
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12)
            com.android.apksig.internal.apk.ContentDigestAlgorithm.SHA256 = r0
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = $values()
            com.android.apksig.internal.apk.ContentDigestAlgorithm.$VALUES = r0
            return
    }

    ContentDigestAlgorithm(java.lang.String r1, int r2, int r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.mId = r3
            r0.mJcaMessageDigestAlgorithm = r4
            r0.mChunkDigestOutputSizeBytes = r5
            return
    }

    public static com.android.apksig.internal.apk.ContentDigestAlgorithm valueOf(java.lang.String r1) {
            java.lang.Class<com.android.apksig.internal.apk.ContentDigestAlgorithm> r0 = com.android.apksig.internal.apk.ContentDigestAlgorithm.class
            java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = (com.android.apksig.internal.apk.ContentDigestAlgorithm) r0
            return r0
    }

    public static com.android.apksig.internal.apk.ContentDigestAlgorithm[] values() {
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = com.android.apksig.internal.apk.ContentDigestAlgorithm.$VALUES
            java.lang.Object r0 = r0.clone()
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = (com.android.apksig.internal.apk.ContentDigestAlgorithm[]) r0
            return r0
    }

    int getChunkDigestOutputSizeBytes() {
            r1 = this;
            int r0 = r1.mChunkDigestOutputSizeBytes
            return r0
    }

    public int getId() {
            r1 = this;
            int r0 = r1.mId
            return r0
    }

    java.lang.String getJcaMessageDigestAlgorithm() {
            r1 = this;
            java.lang.String r0 = r1.mJcaMessageDigestAlgorithm
            return r0
    }
}
