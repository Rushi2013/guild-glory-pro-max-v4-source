package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkVerificationIssue {
    public static final int JAR_SIG_NO_SIGNATURES = 36;
    public static final int JAR_SIG_PARSE_EXCEPTION = 37;
    public static final int MALFORMED_APK = 28;
    public static final int SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK = 27;
    public static final int SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING = 25;
    public static final int SOURCE_STAMP_DID_NOT_VERIFY = 21;
    public static final int SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH = 23;
    public static final int SOURCE_STAMP_INVALID_TIMESTAMP = 38;
    public static final int SOURCE_STAMP_MALFORMED_ATTRIBUTE = 31;
    public static final int SOURCE_STAMP_MALFORMED_CERTIFICATE = 18;
    public static final int SOURCE_STAMP_MALFORMED_LINEAGE = 33;
    public static final int SOURCE_STAMP_MALFORMED_SIGNATURE = 20;
    public static final int SOURCE_STAMP_NO_SIGNATURE = 17;
    public static final int SOURCE_STAMP_NO_SUPPORTED_SIGNATURE = 26;
    public static final int SOURCE_STAMP_POR_CERT_MISMATCH = 34;
    public static final int SOURCE_STAMP_POR_DID_NOT_VERIFY = 35;
    public static final int SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST = 24;
    public static final int SOURCE_STAMP_SIG_MISSING = 30;
    public static final int SOURCE_STAMP_UNKNOWN_ATTRIBUTE = 32;
    public static final int SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM = 19;
    public static final int SOURCE_STAMP_VERIFY_EXCEPTION = 22;
    public static final int UNEXPECTED_EXCEPTION = 29;
    public static final int V2_SIG_MALFORMED_CERTIFICATE = 6;
    public static final int V2_SIG_MALFORMED_DIGEST = 8;
    public static final int V2_SIG_MALFORMED_SIGNATURE = 4;
    public static final int V2_SIG_MALFORMED_SIGNER = 3;
    public static final int V2_SIG_MALFORMED_SIGNERS = 1;
    public static final int V2_SIG_NO_CERTIFICATES = 7;
    public static final int V2_SIG_NO_SIGNATURES = 5;
    public static final int V2_SIG_NO_SIGNERS = 2;
    public static final int V3_SIG_MALFORMED_CERTIFICATE = 14;
    public static final int V3_SIG_MALFORMED_DIGEST = 16;
    public static final int V3_SIG_MALFORMED_SIGNATURE = 12;
    public static final int V3_SIG_MALFORMED_SIGNER = 11;
    public static final int V3_SIG_MALFORMED_SIGNERS = 9;
    public static final int V3_SIG_NO_CERTIFICATES = 15;
    public static final int V3_SIG_NO_SIGNATURES = 13;
    public static final int V3_SIG_NO_SIGNERS = 10;
    private final java.lang.String mFormat;
    private final int mIssueId;
    private final java.lang.Object[] mParams;

    public ApkVerificationIssue(int r2, java.lang.Object... r3) {
            r1 = this;
            r1.<init>()
            r1.mIssueId = r2
            r0 = 0
            r1.mFormat = r0
            r1.mParams = r3
            return
    }

    public ApkVerificationIssue(java.lang.String r2, java.lang.Object... r3) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.mIssueId = r0
            r1.mFormat = r2
            r1.mParams = r3
            return
    }

    public int getIssueId() {
            r1 = this;
            int r0 = r1.mIssueId
            return r0
    }

    public java.lang.Object[] getParams() {
            r1 = this;
            java.lang.Object[] r0 = r1.mParams
            return r0
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.String r0 = r7.mFormat
            if (r0 == 0) goto Ld
            java.lang.String r0 = r7.mFormat
            java.lang.Object[] r1 = r7.mParams
            java.lang.String r0 = java.lang.String.format(r0, r1)
            return r0
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "mIssueId: "
            r0.<init>(r1)
            int r1 = r7.mIssueId
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Object[] r1 = r7.mParams
            int r2 = r1.length
            r3 = 0
        L1e:
            if (r3 >= r2) goto L32
            r4 = r1[r3]
            java.lang.String r5 = ", "
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r6 = r4.toString()
            r5.append(r6)
            int r3 = r3 + 1
            goto L1e
        L32:
            java.lang.String r1 = r0.toString()
            return r1
    }
}
