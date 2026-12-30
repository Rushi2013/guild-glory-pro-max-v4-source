package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkVerifier {
    private static final java.util.Map<java.lang.Integer, java.lang.String> SUPPORTED_APK_SIG_SCHEME_NAMES = null;
    private final com.android.apksig.util.DataSource mApkDataSource;
    private final java.io.File mApkFile;
    private final int mMaxSdkVersion;
    private final java.lang.Integer mMinSdkVersion;
    private final java.io.File mV4SignatureFile;

    /* renamed from: com.android.apksig.ApkVerifier$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class ApkVerificationIssueAdapter {
        static final java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier.Issue> sVerificationIssueIdToIssue = null;

        static {
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue = r0
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNERS
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 2
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNERS
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNER
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 4
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNATURE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 5
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNATURES
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 6
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_CERTIFICATE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 7
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_CERTIFICATES
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 8
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_DIGEST
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 9
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNERS
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 10
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNERS
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 11
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNER
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 12
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNATURE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 13
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNATURES
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 14
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_CERTIFICATE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 15
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_CERTIFICATES
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 16
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_DIGEST
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 17
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_NO_SIGNATURE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 18
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_CERTIFICATE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 19
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 20
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_SIGNATURE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 21
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_DID_NOT_VERIFY
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 22
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 23
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 24
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 25
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 26
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_NO_SUPPORTED_SIGNATURE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 27
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 28
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.MALFORMED_APK
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 29
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.UNEXPECTED_EXCEPTION
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 30
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIG_MISSING
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 31
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_ATTRIBUTE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 32
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_ATTRIBUTE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 33
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_LINEAGE
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 34
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_POR_CERT_MISMATCH
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 35
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_POR_DID_NOT_VERIFY
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 36
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNATURES
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 37
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_PARSE_EXCEPTION
                r0.put(r1, r2)
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                r1 = 38
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_INVALID_TIMESTAMP
                r0.put(r1, r2)
                return
        }

        private ApkVerificationIssueAdapter() {
                r0 = this;
                r0.<init>()
                return
        }

        public static java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getIssuesFromVerificationIssues(java.util.List<? extends com.android.apksig.ApkVerificationIssue> r6) {
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r6.size()
                r0.<init>(r1)
                java.util.Iterator r1 = r6.iterator()
            Ld:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L41
                java.lang.Object r2 = r1.next()
                com.android.apksig.ApkVerificationIssue r2 = (com.android.apksig.ApkVerificationIssue) r2
                boolean r3 = r2 instanceof com.android.apksig.ApkVerifier.IssueWithParams
                if (r3 == 0) goto L24
                r3 = r2
                com.android.apksig.ApkVerifier$IssueWithParams r3 = (com.android.apksig.ApkVerifier.IssueWithParams) r3
                r0.add(r3)
                goto L40
            L24:
                com.android.apksig.ApkVerifier$IssueWithParams r3 = new com.android.apksig.ApkVerifier$IssueWithParams
                java.util.Map<java.lang.Integer, com.android.apksig.ApkVerifier$Issue> r4 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.sVerificationIssueIdToIssue
                int r5 = r2.getIssueId()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r4 = r4.get(r5)
                com.android.apksig.ApkVerifier$Issue r4 = (com.android.apksig.ApkVerifier.Issue) r4
                java.lang.Object[] r5 = r2.getParams()
                r3.<init>(r4, r5)
                r0.add(r3)
            L40:
                goto Ld
            L41:
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Builder {
        private final com.android.apksig.util.DataSource mApkDataSource;
        private final java.io.File mApkFile;
        private int mMaxSdkVersion;
        private java.lang.Integer mMinSdkVersion;
        private java.io.File mV4SignatureFile;

        public Builder(com.android.apksig.util.DataSource r3) {
                r2 = this;
                r2.<init>()
                r0 = 2147483647(0x7fffffff, float:NaN)
                r2.mMaxSdkVersion = r0
                if (r3 == 0) goto L10
                r2.mApkDataSource = r3
                r0 = 0
                r2.mApkFile = r0
                return
            L10:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "apk == null"
                r0.<init>(r1)
                throw r0
        }

        public Builder(java.io.File r3) {
                r2 = this;
                r2.<init>()
                r0 = 2147483647(0x7fffffff, float:NaN)
                r2.mMaxSdkVersion = r0
                if (r3 == 0) goto L10
                r2.mApkFile = r3
                r0 = 0
                r2.mApkDataSource = r0
                return
            L10:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "apk == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkVerifier build() {
                r8 = this;
                com.android.apksig.ApkVerifier r7 = new com.android.apksig.ApkVerifier
                java.io.File r1 = r8.mApkFile
                com.android.apksig.util.DataSource r2 = r8.mApkDataSource
                java.io.File r3 = r8.mV4SignatureFile
                java.lang.Integer r4 = r8.mMinSdkVersion
                int r5 = r8.mMaxSdkVersion
                r6 = 0
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r7
        }

        public com.android.apksig.ApkVerifier.Builder setMaxCheckedPlatformVersion(int r1) {
                r0 = this;
                r0.mMaxSdkVersion = r1
                return r0
        }

        public com.android.apksig.ApkVerifier.Builder setMinCheckedPlatformVersion(int r2) {
                r1 = this;
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                r1.mMinSdkVersion = r0
                return r1
        }

        public com.android.apksig.ApkVerifier.Builder setV4SignatureFile(java.io.File r1) {
                r0 = this;
                r0.mV4SignatureFile = r1
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ByteArray {
        private final byte[] mArray;
        private final int mHashCode;

        private ByteArray(byte[] r2) {
                r1 = this;
                r1.<init>()
                r1.mArray = r2
                byte[] r0 = r1.mArray
                int r0 = java.util.Arrays.hashCode(r0)
                r1.mHashCode = r0
                return
        }

        /* synthetic */ ByteArray(byte[] r1, com.android.apksig.ApkVerifier.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.android.apksig.ApkVerifier.ByteArray
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = r6
                com.android.apksig.ApkVerifier$ByteArray r1 = (com.android.apksig.ApkVerifier.ByteArray) r1
                int r3 = r5.hashCode()
                int r4 = r1.hashCode()
                if (r3 == r4) goto L18
                return r2
            L18:
                byte[] r3 = r5.mArray
                byte[] r4 = r1.mArray
                boolean r3 = java.util.Arrays.equals(r3, r4)
                if (r3 != 0) goto L23
                return r2
            L23:
                return r0
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.mHashCode
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public enum Issue extends java.lang.Enum<com.android.apksig.ApkVerifier.Issue> {
        private static final /* synthetic */ com.android.apksig.ApkVerifier.Issue[] $VALUES = null;
        public static final com.android.apksig.ApkVerifier.Issue APK_SIG_BLOCK_UNKNOWN_ENTRY_ID = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_DUPLICATE_MANIFEST_SECTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_DUPLICATE_SIG_FILE_SECTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_DUPLICATE_ZIP_ENTRY = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MALFORMED_CERTIFICATE = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MANIFEST_MAIN_SECTION_DIGEST_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MANIFEST_SECTION_DIGEST_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MISSING = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MISSING_APK_SIG_REFERENCED = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MISSING_FILE = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MISSING_VERSION_ATTR_IN_SIG_FILE = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_MISSING_ZIP_ENTRY_REFERENCED_IN_MANIFEST = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_APK_SIG_STRIP_PROTECTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_MANIFEST = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_MANIFEST_DIGEST_IN_SIG_FILE = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_SIGNED_ZIP_ENTRIES = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_MANIFEST = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_SIG_FILE = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_PARSE_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_UNKNOWN_APK_SIG_SCHEME_ID = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_UNNNAMED_MANIFEST_SECTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_UNNNAMED_SIG_FILE_SECTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_UNPROTECTED_ZIP_ENTRY = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_UNSUPPORTED_SIG_ALG = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_VERIFY_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_ZIP_ENTRY_DIGEST_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_ZIP_ENTRY_NOT_SIGNED = null;
        public static final com.android.apksig.ApkVerifier.Issue JAR_SIG_ZIP_ENTRY_SIGNERS_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue MALFORMED_APK = null;
        public static final com.android.apksig.ApkVerifier.Issue MIN_SIG_SCHEME_FOR_TARGET_SDK_NOT_MET = null;
        public static final com.android.apksig.ApkVerifier.Issue NO_SIG_FOR_TARGET_SANDBOX_VERSION = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_INVALID_TIMESTAMP = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_MALFORMED_ATTRIBUTE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_MALFORMED_CERTIFICATE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_MALFORMED_LINEAGE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_MALFORMED_SIGNATURE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_NO_SIGNATURE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_NO_SUPPORTED_SIGNATURE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_POR_CERT_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_POR_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_SIG_MISSING = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_UNKNOWN_ATTRIBUTE = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM = null;
        public static final com.android.apksig.ApkVerifier.Issue SOURCE_STAMP_VERIFY_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue UNEXPECTED_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_APK_DIGEST_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_CERTIFICATE = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_DIGEST = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_PUBLIC_KEY = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_SIGNATURE = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_SIGNER = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MALFORMED_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MISSING = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_MISSING_APK_SIG_REFERENCED = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_NO_CERTIFICATES = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_NO_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_NO_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_NO_SUPPORTED_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_UNKNOWN_APK_SIG_SCHEME_ID = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_UNKNOWN_SIG_ALGORITHM = null;
        public static final com.android.apksig.ApkVerifier.Issue V2_SIG_VERIFY_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue V31_BLOCK_FOUND_WITHOUT_V3_BLOCK = null;
        public static final com.android.apksig.ApkVerifier.Issue V31_BLOCK_MISSING = null;
        public static final com.android.apksig.ApkVerifier.Issue V31_ROTATION_MIN_SDK_ATTR_MISSING = null;
        public static final com.android.apksig.ApkVerifier.Issue V31_ROTATION_MIN_SDK_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue V31_ROTATION_TARGETS_DEV_RELEASE_ATTR_ON_V3_SIGNER = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_INCONSISTENT_LINEAGES = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_INCONSISTENT_SDK_VERSIONS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_MAX_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_MIN_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_MISSING_SDK_VERSIONS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_APK_DIGEST_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_INVALID_SDK_VERSIONS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_CERTIFICATE = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_DIGEST = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_LINEAGE = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_PUBLIC_KEY = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_SIGNATURE = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_SIGNER = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MALFORMED_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MULTIPLE_PAST_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_MULTIPLE_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_NO_CERTIFICATES = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_NO_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_NO_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_NO_SUPPORTED_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_PAST_SIGNERS_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_POR_CERT_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_POR_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_UNKNOWN_SIG_ALGORITHM = null;
        public static final com.android.apksig.ApkVerifier.Issue V3_SIG_VERIFY_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_APK_ROOT_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_APK_TREE_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_DID_NOT_VERIFY = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_MALFORMED_CERTIFICATE = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_MALFORMED_PUBLIC_KEY = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_MALFORMED_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_MULTIPLE_SIGNERS = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_NO_CERTIFICATE = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_NO_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_NO_SUPPORTED_SIGNATURES = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_UNKNOWN_SIG_ALGORITHM = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_V2_V3_DIGESTS_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_V2_V3_SIGNERS_MISMATCH = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_VERIFY_EXCEPTION = null;
        public static final com.android.apksig.ApkVerifier.Issue V4_SIG_VERSION_NOT_CURRENT = null;
        private final java.lang.String mFormat;

        private static /* synthetic */ com.android.apksig.ApkVerifier.Issue[] $values() {
                com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNED_ZIP_ENTRIES
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_ZIP_ENTRY
                com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_MANIFEST_SECTION
                com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNNNAMED_MANIFEST_SECTION
                com.android.apksig.ApkVerifier$Issue r5 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNNNAMED_SIG_FILE_SECTION
                com.android.apksig.ApkVerifier$Issue r6 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_MANIFEST
                com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_ZIP_ENTRY_REFERENCED_IN_MANIFEST
                com.android.apksig.ApkVerifier$Issue r8 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_MANIFEST
                com.android.apksig.ApkVerifier$Issue r9 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_SIG_FILE
                com.android.apksig.ApkVerifier$Issue r10 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_NOT_SIGNED
                com.android.apksig.ApkVerifier$Issue r11 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_SIGNERS_MISMATCH
                com.android.apksig.ApkVerifier$Issue r12 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_DIGEST_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r13 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MANIFEST_MAIN_SECTION_DIGEST_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r14 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MANIFEST_SECTION_DIGEST_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r15 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_MANIFEST_DIGEST_IN_SIG_FILE
                com.android.apksig.ApkVerifier$Issue r16 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_APK_SIG_STRIP_PROTECTION
                com.android.apksig.ApkVerifier$Issue r17 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_FILE
                com.android.apksig.ApkVerifier$Issue r18 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_VERIFY_EXCEPTION
                com.android.apksig.ApkVerifier$Issue r19 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNSUPPORTED_SIG_ALG
                com.android.apksig.ApkVerifier$Issue r20 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_PARSE_EXCEPTION
                com.android.apksig.ApkVerifier$Issue r21 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MALFORMED_CERTIFICATE
                com.android.apksig.ApkVerifier$Issue r22 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r23 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNERS
                com.android.apksig.ApkVerifier$Issue r24 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_SIG_FILE_SECTION
                com.android.apksig.ApkVerifier$Issue r25 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_VERSION_ATTR_IN_SIG_FILE
                com.android.apksig.ApkVerifier$Issue r26 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNKNOWN_APK_SIG_SCHEME_ID
                com.android.apksig.ApkVerifier$Issue r27 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_APK_SIG_REFERENCED
                com.android.apksig.ApkVerifier$Issue r28 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNPROTECTED_ZIP_ENTRY
                com.android.apksig.ApkVerifier$Issue r29 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING
                com.android.apksig.ApkVerifier$Issue r30 = com.android.apksig.ApkVerifier.Issue.NO_SIG_FOR_TARGET_SANDBOX_VERSION
                com.android.apksig.ApkVerifier$Issue r31 = com.android.apksig.ApkVerifier.Issue.MIN_SIG_SCHEME_FOR_TARGET_SDK_NOT_MET
                com.android.apksig.ApkVerifier$Issue r32 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MISSING
                com.android.apksig.ApkVerifier$Issue r33 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNERS
                com.android.apksig.ApkVerifier$Issue r34 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNER
                com.android.apksig.ApkVerifier$Issue r35 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_PUBLIC_KEY
                com.android.apksig.ApkVerifier$Issue r36 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_CERTIFICATE
                com.android.apksig.ApkVerifier$Issue r37 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNATURE
                com.android.apksig.ApkVerifier$Issue r38 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_DIGEST
                com.android.apksig.ApkVerifier$Issue r39 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE
                com.android.apksig.ApkVerifier$Issue r40 = com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_APK_SIG_SCHEME_ID
                com.android.apksig.ApkVerifier$Issue r41 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MISSING_APK_SIG_REFERENCED
                com.android.apksig.ApkVerifier$Issue r42 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNERS
                com.android.apksig.ApkVerifier$Issue r43 = com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_SIG_ALGORITHM
                com.android.apksig.ApkVerifier$Issue r44 = com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE
                com.android.apksig.ApkVerifier$Issue r45 = com.android.apksig.ApkVerifier.Issue.V2_SIG_VERIFY_EXCEPTION
                com.android.apksig.ApkVerifier$Issue r46 = com.android.apksig.ApkVerifier.Issue.V2_SIG_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r47 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r48 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SUPPORTED_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r49 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_CERTIFICATES
                com.android.apksig.ApkVerifier$Issue r50 = com.android.apksig.ApkVerifier.Issue.V2_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD
                com.android.apksig.ApkVerifier$Issue r51 = com.android.apksig.ApkVerifier.Issue.V2_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS
                com.android.apksig.ApkVerifier$Issue r52 = com.android.apksig.ApkVerifier.Issue.V2_SIG_APK_DIGEST_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r53 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNERS
                com.android.apksig.ApkVerifier$Issue r54 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNER
                com.android.apksig.ApkVerifier$Issue r55 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_PUBLIC_KEY
                com.android.apksig.ApkVerifier$Issue r56 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_CERTIFICATE
                com.android.apksig.ApkVerifier$Issue r57 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNATURE
                com.android.apksig.ApkVerifier$Issue r58 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_DIGEST
                com.android.apksig.ApkVerifier$Issue r59 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE
                com.android.apksig.ApkVerifier$Issue r60 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNERS
                com.android.apksig.ApkVerifier$Issue r61 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_SIGNERS
                com.android.apksig.ApkVerifier$Issue r62 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_PAST_SIGNERS
                com.android.apksig.ApkVerifier$Issue r63 = com.android.apksig.ApkVerifier.Issue.V3_SIG_PAST_SIGNERS_MISMATCH
                com.android.apksig.ApkVerifier$Issue r64 = com.android.apksig.ApkVerifier.Issue.V3_SIG_UNKNOWN_SIG_ALGORITHM
                com.android.apksig.ApkVerifier$Issue r65 = com.android.apksig.ApkVerifier.Issue.V3_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE
                com.android.apksig.ApkVerifier$Issue r66 = com.android.apksig.ApkVerifier.Issue.V3_SIG_VERIFY_EXCEPTION
                com.android.apksig.ApkVerifier$Issue r67 = com.android.apksig.ApkVerifier.Issue.V3_SIG_INVALID_SDK_VERSIONS
                com.android.apksig.ApkVerifier$Issue r68 = com.android.apksig.ApkVerifier.Issue.V3_SIG_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r69 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r70 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SUPPORTED_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r71 = com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_CERTIFICATES
                com.android.apksig.ApkVerifier$Issue r72 = com.android.apksig.ApkVerifier.Issue.V3_MIN_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD
                com.android.apksig.ApkVerifier$Issue r73 = com.android.apksig.ApkVerifier.Issue.V3_MAX_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD
                com.android.apksig.ApkVerifier$Issue r74 = com.android.apksig.ApkVerifier.Issue.V3_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD
                com.android.apksig.ApkVerifier$Issue r75 = com.android.apksig.ApkVerifier.Issue.V3_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS
                com.android.apksig.ApkVerifier$Issue r76 = com.android.apksig.ApkVerifier.Issue.V3_SIG_APK_DIGEST_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r77 = com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r78 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_LINEAGE
                com.android.apksig.ApkVerifier$Issue r79 = com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_CERT_MISMATCH
                com.android.apksig.ApkVerifier$Issue r80 = com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_SDK_VERSIONS
                com.android.apksig.ApkVerifier$Issue r81 = com.android.apksig.ApkVerifier.Issue.V3_MISSING_SDK_VERSIONS
                com.android.apksig.ApkVerifier$Issue r82 = com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_LINEAGES
                com.android.apksig.ApkVerifier$Issue r83 = com.android.apksig.ApkVerifier.Issue.V31_BLOCK_MISSING
                com.android.apksig.ApkVerifier$Issue r84 = com.android.apksig.ApkVerifier.Issue.V31_ROTATION_MIN_SDK_MISMATCH
                com.android.apksig.ApkVerifier$Issue r85 = com.android.apksig.ApkVerifier.Issue.V31_ROTATION_MIN_SDK_ATTR_MISSING
                com.android.apksig.ApkVerifier$Issue r86 = com.android.apksig.ApkVerifier.Issue.V31_BLOCK_FOUND_WITHOUT_V3_BLOCK
                com.android.apksig.ApkVerifier$Issue r87 = com.android.apksig.ApkVerifier.Issue.V31_ROTATION_TARGETS_DEV_RELEASE_ATTR_ON_V3_SIGNER
                com.android.apksig.ApkVerifier$Issue r88 = com.android.apksig.ApkVerifier.Issue.APK_SIG_BLOCK_UNKNOWN_ENTRY_ID
                com.android.apksig.ApkVerifier$Issue r89 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_SIGNERS
                com.android.apksig.ApkVerifier$Issue r90 = com.android.apksig.ApkVerifier.Issue.V4_SIG_UNKNOWN_SIG_ALGORITHM
                com.android.apksig.ApkVerifier$Issue r91 = com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r92 = com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_SUPPORTED_SIGNATURES
                com.android.apksig.ApkVerifier$Issue r93 = com.android.apksig.ApkVerifier.Issue.V4_SIG_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r94 = com.android.apksig.ApkVerifier.Issue.V4_SIG_VERIFY_EXCEPTION
                com.android.apksig.ApkVerifier$Issue r95 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_PUBLIC_KEY
                com.android.apksig.ApkVerifier$Issue r96 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_CERTIFICATE
                com.android.apksig.ApkVerifier$Issue r97 = com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_CERTIFICATE
                com.android.apksig.ApkVerifier$Issue r98 = com.android.apksig.ApkVerifier.Issue.V4_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD
                com.android.apksig.ApkVerifier$Issue r99 = com.android.apksig.ApkVerifier.Issue.V4_SIG_APK_ROOT_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r100 = com.android.apksig.ApkVerifier.Issue.V4_SIG_APK_TREE_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r101 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MULTIPLE_SIGNERS
                com.android.apksig.ApkVerifier$Issue r102 = com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_SIGNERS_MISMATCH
                com.android.apksig.ApkVerifier$Issue r103 = com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_DIGESTS_MISMATCH
                com.android.apksig.ApkVerifier$Issue r104 = com.android.apksig.ApkVerifier.Issue.V4_SIG_VERSION_NOT_CURRENT
                com.android.apksig.ApkVerifier$Issue r105 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING
                com.android.apksig.ApkVerifier$Issue r106 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIG_MISSING
                com.android.apksig.ApkVerifier$Issue r107 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_CERTIFICATE
                com.android.apksig.ApkVerifier$Issue r108 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_SIGNATURE
                com.android.apksig.ApkVerifier$Issue r109 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM
                com.android.apksig.ApkVerifier$Issue r110 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION
                com.android.apksig.ApkVerifier$Issue r111 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r112 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_NO_SIGNATURE
                com.android.apksig.ApkVerifier$Issue r113 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_NO_SUPPORTED_SIGNATURE
                com.android.apksig.ApkVerifier$Issue r114 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK
                com.android.apksig.ApkVerifier$Issue r115 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST
                com.android.apksig.ApkVerifier$Issue r116 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH
                com.android.apksig.ApkVerifier$Issue r117 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_ATTRIBUTE
                com.android.apksig.ApkVerifier$Issue r118 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_ATTRIBUTE
                com.android.apksig.ApkVerifier$Issue r119 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_LINEAGE
                com.android.apksig.ApkVerifier$Issue r120 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_POR_CERT_MISMATCH
                com.android.apksig.ApkVerifier$Issue r121 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_POR_DID_NOT_VERIFY
                com.android.apksig.ApkVerifier$Issue r122 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_INVALID_TIMESTAMP
                com.android.apksig.ApkVerifier$Issue r123 = com.android.apksig.ApkVerifier.Issue.MALFORMED_APK
                com.android.apksig.ApkVerifier$Issue r124 = com.android.apksig.ApkVerifier.Issue.UNEXPECTED_EXCEPTION
                com.android.apksig.ApkVerifier$Issue[] r0 = new com.android.apksig.ApkVerifier.Issue[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124}
                return r0
        }

        static {
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 0
                java.lang.String r2 = "No JAR signatures"
                java.lang.String r3 = "JAR_SIG_NO_SIGNATURES"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 1
                java.lang.String r2 = "No JAR entries covered by JAR signatures"
                java.lang.String r3 = "JAR_SIG_NO_SIGNED_ZIP_ENTRIES"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNED_ZIP_ENTRIES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 2
                java.lang.String r2 = "Duplicate entry: %1$s"
                java.lang.String r3 = "JAR_SIG_DUPLICATE_ZIP_ENTRY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_ZIP_ENTRY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 3
                java.lang.String r2 = "Duplicate section in META-INF/MANIFEST.MF: %1$s"
                java.lang.String r3 = "JAR_SIG_DUPLICATE_MANIFEST_SECTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_MANIFEST_SECTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 4
                java.lang.String r2 = "Malformed META-INF/MANIFEST.MF: invidual section #%1$d does not have a name"
                java.lang.String r3 = "JAR_SIG_UNNNAMED_MANIFEST_SECTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNNNAMED_MANIFEST_SECTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 5
                java.lang.String r2 = "Malformed %1$s: invidual section #%2$d does not have a name"
                java.lang.String r3 = "JAR_SIG_UNNNAMED_SIG_FILE_SECTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNNNAMED_SIG_FILE_SECTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 6
                java.lang.String r2 = "Missing META-INF/MANIFEST.MF"
                java.lang.String r3 = "JAR_SIG_NO_MANIFEST"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_MANIFEST = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 7
                java.lang.String r2 = "%1$s entry referenced by META-INF/MANIFEST.MF not found in the APK"
                java.lang.String r3 = "JAR_SIG_MISSING_ZIP_ENTRY_REFERENCED_IN_MANIFEST"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_ZIP_ENTRY_REFERENCED_IN_MANIFEST = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 8
                java.lang.String r2 = "No digest for %1$s in META-INF/MANIFEST.MF"
                java.lang.String r3 = "JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_MANIFEST"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_MANIFEST = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 9
                java.lang.String r2 = "No digest for %1$s in %2$s"
                java.lang.String r3 = "JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_SIG_FILE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_SIG_FILE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 10
                java.lang.String r2 = "%1$s entry not signed"
                java.lang.String r3 = "JAR_SIG_ZIP_ENTRY_NOT_SIGNED"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_NOT_SIGNED = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 11
                java.lang.String r2 = "Entries %1$s and %3$s are signed with different sets of signers : <%2$s> vs <%4$s>"
                java.lang.String r3 = "JAR_SIG_ZIP_ENTRY_SIGNERS_MISMATCH"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_SIGNERS_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 12
                java.lang.String r2 = "%2$s digest of %1$s does not match the digest specified in %3$s. Expected: <%5$s>, actual: <%4$s>"
                java.lang.String r3 = "JAR_SIG_ZIP_ENTRY_DIGEST_DID_NOT_VERIFY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_DIGEST_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 13
                java.lang.String r2 = "%1$s digest of META-INF/MANIFEST.MF main section does not match the digest specified in %2$s. Expected: <%4$s>, actual: <%3$s>"
                java.lang.String r3 = "JAR_SIG_MANIFEST_MAIN_SECTION_DIGEST_DID_NOT_VERIFY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MANIFEST_MAIN_SECTION_DIGEST_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 14
                java.lang.String r2 = "%2$s digest of META-INF/MANIFEST.MF section for %1$s does not match the digest specified in %3$s. Expected: <%5$s>, actual: <%4$s>"
                java.lang.String r3 = "JAR_SIG_MANIFEST_SECTION_DIGEST_DID_NOT_VERIFY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MANIFEST_SECTION_DIGEST_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 15
                java.lang.String r2 = "%1$s does not specify digest of META-INF/MANIFEST.MF. This slows down verification."
                java.lang.String r3 = "JAR_SIG_NO_MANIFEST_DIGEST_IN_SIG_FILE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_MANIFEST_DIGEST_IN_SIG_FILE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 16
                java.lang.String r2 = "APK is signed using APK Signature Scheme v2 but these signatures may be stripped without being detected because %1$s does not contain anti-stripping protections."
                java.lang.String r3 = "JAR_SIG_NO_APK_SIG_STRIP_PROTECTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_APK_SIG_STRIP_PROTECTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 17
                java.lang.String r2 = "Partial JAR signature. Found: %1$s, missing: %2$s"
                java.lang.String r3 = "JAR_SIG_MISSING_FILE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_FILE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 18
                java.lang.String r2 = "Failed to verify JAR signature %1$s against %2$s: %3$s"
                java.lang.String r3 = "JAR_SIG_VERIFY_EXCEPTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_VERIFY_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 19
                java.lang.String r2 = "JAR signature %1$s uses digest algorithm %5$s and signature algorithm %6$s which is not supported on API Level(s) %4$s for which this APK is being verified"
                java.lang.String r3 = "JAR_SIG_UNSUPPORTED_SIG_ALG"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNSUPPORTED_SIG_ALG = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 20
                java.lang.String r2 = "Failed to parse JAR signature %1$s: %2$s"
                java.lang.String r3 = "JAR_SIG_PARSE_EXCEPTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_PARSE_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 21
                java.lang.String r2 = "Malformed certificate in JAR signature %1$s: %2$s"
                java.lang.String r3 = "JAR_SIG_MALFORMED_CERTIFICATE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MALFORMED_CERTIFICATE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 22
                java.lang.String r2 = "JAR signature %1$s did not verify against %2$s"
                java.lang.String r3 = "JAR_SIG_DID_NOT_VERIFY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 23
                java.lang.String r2 = "JAR signature %1$s contains no signers"
                java.lang.String r3 = "JAR_SIG_NO_SIGNERS"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 24
                java.lang.String r2 = "Duplicate section in %1$s: %2$s"
                java.lang.String r3 = "JAR_SIG_DUPLICATE_SIG_FILE_SECTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_SIG_FILE_SECTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 25
                java.lang.String r2 = "Malformed %1$s: missing Signature-Version attribute"
                java.lang.String r3 = "JAR_SIG_MISSING_VERSION_ATTR_IN_SIG_FILE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_VERSION_ATTR_IN_SIG_FILE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 26
                java.lang.String r2 = "JAR signature %1$s references unknown APK signature scheme ID: %2$d"
                java.lang.String r3 = "JAR_SIG_UNKNOWN_APK_SIG_SCHEME_ID"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNKNOWN_APK_SIG_SCHEME_ID = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 27
                java.lang.String r2 = "JAR signature %1$s indicates the APK is signed using %3$s but no such signature was found. Signature stripped?"
                java.lang.String r3 = "JAR_SIG_MISSING_APK_SIG_REFERENCED"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_APK_SIG_REFERENCED = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 28
                java.lang.String r2 = "%1$s not protected by signature. Unauthorized modifications to this JAR entry will not be detected. Delete or move the entry outside of META-INF/."
                java.lang.String r3 = "JAR_SIG_UNPROTECTED_ZIP_ENTRY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNPROTECTED_ZIP_ENTRY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 29
                java.lang.String r2 = "No JAR signature from this signer"
                java.lang.String r3 = "JAR_SIG_MISSING"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 30
                java.lang.String r2 = "Missing APK Signature Scheme v2 signature required for target sandbox version %1$d"
                java.lang.String r3 = "NO_SIG_FOR_TARGET_SANDBOX_VERSION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.NO_SIG_FOR_TARGET_SANDBOX_VERSION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 31
                java.lang.String r2 = "Target SDK version %1$d requires a minimum of signature scheme v%2$d; the APK is not signed with this or a later signature scheme"
                java.lang.String r3 = "MIN_SIG_SCHEME_FOR_TARGET_SDK_NOT_MET"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.MIN_SIG_SCHEME_FOR_TARGET_SDK_NOT_MET = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 32
                java.lang.String r2 = "No APK Signature Scheme v2 signature from this signer"
                java.lang.String r3 = "V2_SIG_MISSING"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MISSING = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_MALFORMED_SIGNERS"
                r2 = 33
                java.lang.String r3 = "Malformed list of signers"
                r0.<init>(r1, r2, r3)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_MALFORMED_SIGNER"
                r2 = 34
                java.lang.String r4 = "Malformed signer block"
                r0.<init>(r1, r2, r4)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNER = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_MALFORMED_PUBLIC_KEY"
                r2 = 35
                java.lang.String r5 = "Malformed public key: %1$s"
                r0.<init>(r1, r2, r5)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_PUBLIC_KEY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_MALFORMED_CERTIFICATE"
                r2 = 36
                java.lang.String r6 = "Malformed certificate #%2$d: %3$s"
                r0.<init>(r1, r2, r6)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_CERTIFICATE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 37
                java.lang.String r2 = "Malformed APK Signature Scheme v2 signature record #%1$d"
                java.lang.String r7 = "V2_SIG_MALFORMED_SIGNATURE"
                r0.<init>(r7, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNATURE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 38
                java.lang.String r2 = "Malformed APK Signature Scheme v2 digest record #%1$d"
                java.lang.String r7 = "V2_SIG_MALFORMED_DIGEST"
                r0.<init>(r7, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_DIGEST = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE"
                r2 = 39
                java.lang.String r7 = "Malformed additional attribute #%1$d"
                r0.<init>(r1, r2, r7)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 40
                java.lang.String r2 = "APK Signature Scheme v2 signer: %1$s references unknown APK signature scheme ID: %2$d"
                java.lang.String r8 = "V2_SIG_UNKNOWN_APK_SIG_SCHEME_ID"
                r0.<init>(r8, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_APK_SIG_SCHEME_ID = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 41
                java.lang.String r2 = "APK Signature Scheme v2 signature %1$s indicates the APK is signed using %2$s but no such signature was found. Signature stripped?"
                java.lang.String r8 = "V2_SIG_MISSING_APK_SIG_REFERENCED"
                r0.<init>(r8, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_MISSING_APK_SIG_REFERENCED = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 42
                java.lang.String r2 = "No signers in APK Signature Scheme v2 signature"
                java.lang.String r8 = "V2_SIG_NO_SIGNERS"
                r0.<init>(r8, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_UNKNOWN_SIG_ALGORITHM"
                r2 = 43
                java.lang.String r8 = "Unknown signature algorithm: %1$#x"
                r0.<init>(r1, r2, r8)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_SIG_ALGORITHM = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE"
                r2 = 44
                java.lang.String r9 = "Unknown additional attribute: ID %1$#x"
                r0.<init>(r1, r2, r9)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_VERIFY_EXCEPTION"
                r2 = 45
                java.lang.String r10 = "Failed to verify %1$s signature: %2$s"
                r0.<init>(r1, r2, r10)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_VERIFY_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_DID_NOT_VERIFY"
                r2 = 46
                java.lang.String r11 = "%1$s signature over signed-data did not verify"
                r0.<init>(r1, r2, r11)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_NO_SIGNATURES"
                r2 = 47
                java.lang.String r12 = "No signatures"
                r0.<init>(r1, r2, r12)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 48
                java.lang.String r2 = "No supported signatures: %1$s"
                java.lang.String r13 = "V2_SIG_NO_SUPPORTED_SIGNATURES"
                r0.<init>(r13, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SUPPORTED_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_NO_CERTIFICATES"
                r2 = 49
                java.lang.String r13 = "No certificates"
                r0.<init>(r1, r2, r13)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_CERTIFICATES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD"
                r2 = 50
                java.lang.String r14 = "Public key mismatch between certificate and signature record: <%1$s> vs <%2$s>"
                r0.<init>(r1, r2, r14)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS"
                r2 = 51
                java.lang.String r15 = "Signature algorithms mismatch between signatures and digests records: %1$s vs %2$s"
                r0.<init>(r1, r2, r15)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V2_SIG_APK_DIGEST_DID_NOT_VERIFY"
                r2 = 52
                r16 = r15
                java.lang.String r15 = "APK integrity check failed. %1$s digest mismatch. Expected: <%2$s>, actual: <%3$s>"
                r0.<init>(r1, r2, r15)
                com.android.apksig.ApkVerifier.Issue.V2_SIG_APK_DIGEST_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_MALFORMED_SIGNERS"
                r2 = 53
                r0.<init>(r1, r2, r3)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_MALFORMED_SIGNER"
                r2 = 54
                r0.<init>(r1, r2, r4)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNER = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_MALFORMED_PUBLIC_KEY"
                r2 = 55
                r0.<init>(r1, r2, r5)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_PUBLIC_KEY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_MALFORMED_CERTIFICATE"
                r2 = 56
                r0.<init>(r1, r2, r6)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_CERTIFICATE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 57
                java.lang.String r2 = "Malformed APK Signature Scheme v3 signature record #%1$d"
                java.lang.String r3 = "V3_SIG_MALFORMED_SIGNATURE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_SIGNATURE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 58
                java.lang.String r2 = "Malformed APK Signature Scheme v3 digest record #%1$d"
                java.lang.String r3 = "V3_SIG_MALFORMED_DIGEST"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_DIGEST = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE"
                r2 = 59
                r0.<init>(r1, r2, r7)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 60
                java.lang.String r2 = "No signers in APK Signature Scheme v3 signature"
                java.lang.String r3 = "V3_SIG_NO_SIGNERS"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 61
                java.lang.String r2 = "Multiple APK Signature Scheme v3 signatures found for a single  platform version."
                java.lang.String r3 = "V3_SIG_MULTIPLE_SIGNERS"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 62
                java.lang.String r2 = "Multiple signatures found for pre-v3 signing with an APK  Signature Scheme v3 signer.  Only one allowed."
                java.lang.String r3 = "V3_SIG_MULTIPLE_PAST_SIGNERS"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_PAST_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 63
                java.lang.String r2 = "v3 signer differs from v1/v2 signer without proper signing certificate lineage."
                java.lang.String r3 = "V3_SIG_PAST_SIGNERS_MISMATCH"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_PAST_SIGNERS_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_UNKNOWN_SIG_ALGORITHM"
                r2 = 64
                r0.<init>(r1, r2, r8)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_UNKNOWN_SIG_ALGORITHM = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE"
                r2 = 65
                r0.<init>(r1, r2, r9)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_VERIFY_EXCEPTION"
                r2 = 66
                r0.<init>(r1, r2, r10)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_VERIFY_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 67
                java.lang.String r2 = "Invalid SDK Version parameter(s) encountered in APK Signature scheme v3 signature: minSdkVersion %1$s maxSdkVersion: %2$s"
                java.lang.String r3 = "V3_SIG_INVALID_SDK_VERSIONS"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_INVALID_SDK_VERSIONS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_DID_NOT_VERIFY"
                r2 = 68
                r0.<init>(r1, r2, r11)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_NO_SIGNATURES"
                r2 = 69
                r0.<init>(r1, r2, r12)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 70
                java.lang.String r2 = "No supported signatures"
                java.lang.String r3 = "V3_SIG_NO_SUPPORTED_SIGNATURES"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_SUPPORTED_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_NO_CERTIFICATES"
                r2 = 71
                r0.<init>(r1, r2, r13)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_NO_CERTIFICATES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 72
                java.lang.String r2 = "minSdkVersion mismatch between signed data and signature record: <%1$s> vs <%2$s>"
                java.lang.String r3 = "V3_MIN_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_MIN_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 73
                java.lang.String r2 = "maxSdkVersion mismatch between signed data and signature record: <%1$s> vs <%2$s>"
                java.lang.String r3 = "V3_MAX_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_MAX_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD"
                r2 = 74
                r0.<init>(r1, r2, r14)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS"
                r2 = 75
                r3 = r16
                r0.<init>(r1, r2, r3)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_APK_DIGEST_DID_NOT_VERIFY"
                r2 = 76
                r0.<init>(r1, r2, r15)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_APK_DIGEST_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 77
                java.lang.String r2 = "SigningCertificateLineage attribute containd a proof-of-rotation record with signature(s) that did not verify."
                java.lang.String r3 = "V3_SIG_POR_DID_NOT_VERIFY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 78
                java.lang.String r2 = "Failed to parse the SigningCertificateLineage structure in the APK Signature Scheme v3 signature's additional attributes section."
                java.lang.String r3 = "V3_SIG_MALFORMED_LINEAGE"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_MALFORMED_LINEAGE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V3_SIG_POR_CERT_MISMATCH"
                r2 = 79
                java.lang.String r3 = "APK signing certificate differs from the associated certificate found in the signer's SigningCertificateLineage."
                r0.<init>(r1, r2, r3)
                com.android.apksig.ApkVerifier.Issue.V3_SIG_POR_CERT_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 80
                java.lang.String r2 = "APK Signature Scheme v3 signers supported min/max SDK versions are not continuous."
                java.lang.String r4 = "V3_INCONSISTENT_SDK_VERSIONS"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_SDK_VERSIONS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 81
                java.lang.String r2 = "APK Signature Scheme v3 signers supported min/max SDK versions do not cover the entire desired range.  Found min:  %1$s max %2$s"
                java.lang.String r4 = "V3_MISSING_SDK_VERSIONS"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_MISSING_SDK_VERSIONS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 82
                java.lang.String r2 = "SigningCertificateLineages targeting different platform versions using APK Signature Scheme v3 are not all a part of the same overall lineage."
                java.lang.String r4 = "V3_INCONSISTENT_LINEAGES"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V3_INCONSISTENT_LINEAGES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 83
                java.lang.String r2 = "The v3 signer indicates key rotation should be supported starting from SDK version %1$s, but a v3.1 block was not found"
                java.lang.String r4 = "V31_BLOCK_MISSING"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V31_BLOCK_MISSING = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 84
                java.lang.String r2 = "The v3 signer indicates key rotation should be supported starting from SDK version %1$s, but the v3.1 block targets %2$s for rotation"
                java.lang.String r4 = "V31_ROTATION_MIN_SDK_MISMATCH"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V31_ROTATION_MIN_SDK_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 85
                java.lang.String r2 = "APK supports key rotation starting from SDK version %1$s, but the v3 signer does not contain the attribute to detect if this signature is stripped"
                java.lang.String r4 = "V31_ROTATION_MIN_SDK_ATTR_MISSING"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V31_ROTATION_MIN_SDK_ATTR_MISSING = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 86
                java.lang.String r2 = "The APK contains a v3.1 signing block without a v3.0 base block"
                java.lang.String r4 = "V31_BLOCK_FOUND_WITHOUT_V3_BLOCK"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V31_BLOCK_FOUND_WITHOUT_V3_BLOCK = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 87
                java.lang.String r2 = "The rotation-targets-dev-release attribute is only supported on v3.1 signers; this attribute will be ignored by the platform in a v3.0 signer"
                java.lang.String r4 = "V31_ROTATION_TARGETS_DEV_RELEASE_ATTR_ON_V3_SIGNER"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V31_ROTATION_TARGETS_DEV_RELEASE_ATTR_ON_V3_SIGNER = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 88
                java.lang.String r2 = "APK Signing Block contains unknown entry: ID %1$#x"
                java.lang.String r4 = "APK_SIG_BLOCK_UNKNOWN_ENTRY_ID"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.APK_SIG_BLOCK_UNKNOWN_ENTRY_ID = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 89
                java.lang.String r2 = "V4 signature has malformed signer block"
                java.lang.String r4 = "V4_SIG_MALFORMED_SIGNERS"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 90
                java.lang.String r2 = "V4 signature has unknown signing algorithm: %1$#x"
                java.lang.String r4 = "V4_SIG_UNKNOWN_SIG_ALGORITHM"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_UNKNOWN_SIG_ALGORITHM = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 91
                java.lang.String r2 = "V4 signature has no signature found"
                java.lang.String r4 = "V4_SIG_NO_SIGNATURES"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 92
                java.lang.String r2 = "V4 signature has no supported signature"
                java.lang.String r4 = "V4_SIG_NO_SUPPORTED_SIGNATURES"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_SUPPORTED_SIGNATURES = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V4_SIG_DID_NOT_VERIFY"
                r2 = 93
                r0.<init>(r1, r2, r11)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V4_SIG_VERIFY_EXCEPTION"
                r2 = 94
                r0.<init>(r1, r2, r10)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_VERIFY_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "V4_SIG_MALFORMED_PUBLIC_KEY"
                r2 = 95
                r0.<init>(r1, r2, r5)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_PUBLIC_KEY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 96
                java.lang.String r2 = "V4 signature has malformed certificate"
                java.lang.String r4 = "V4_SIG_MALFORMED_CERTIFICATE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_CERTIFICATE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 97
                java.lang.String r2 = "V4 signature has no certificate"
                java.lang.String r4 = "V4_SIG_NO_CERTIFICATE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_CERTIFICATE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 98
                java.lang.String r2 = "V4 signature has mismatched certificate and signature: <%1$s> vs <%2$s>"
                java.lang.String r4 = "V4_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 99
                java.lang.String r2 = "V4 signature's hash tree root (content digest) did not verity"
                java.lang.String r4 = "V4_SIG_APK_ROOT_DID_NOT_VERIFY"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_APK_ROOT_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 100
                java.lang.String r2 = "V4 signature's hash tree did not verity"
                java.lang.String r4 = "V4_SIG_APK_TREE_DID_NOT_VERIFY"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_APK_TREE_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 101(0x65, float:1.42E-43)
                java.lang.String r2 = "V4 signature only supports one signer"
                java.lang.String r4 = "V4_SIG_MULTIPLE_SIGNERS"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_MULTIPLE_SIGNERS = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 102(0x66, float:1.43E-43)
                java.lang.String r2 = "V4 signature and V2/V3 signature have mismatched certificates"
                java.lang.String r4 = "V4_SIG_V2_V3_SIGNERS_MISMATCH"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_SIGNERS_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 103(0x67, float:1.44E-43)
                java.lang.String r2 = "V4 signature and V2/V3 signature have mismatched digests"
                java.lang.String r4 = "V4_SIG_V2_V3_DIGESTS_MISMATCH"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_DIGESTS_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 104(0x68, float:1.46E-43)
                java.lang.String r2 = "V4 signature format version %1$d is different from the tool's current version %2$d"
                java.lang.String r4 = "V4_SIG_VERSION_NOT_CURRENT"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.V4_SIG_VERSION_NOT_CURRENT = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 105(0x69, float:1.47E-43)
                java.lang.String r2 = "Neither the source stamp certificate digest file nor the signature block are present in the APK"
                java.lang.String r4 = "SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 106(0x6a, float:1.49E-43)
                java.lang.String r2 = "No SourceStamp signature"
                java.lang.String r4 = "SOURCE_STAMP_SIG_MISSING"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIG_MISSING = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 107(0x6b, float:1.5E-43)
                java.lang.String r2 = "Malformed certificate: %1$s"
                java.lang.String r4 = "SOURCE_STAMP_MALFORMED_CERTIFICATE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_CERTIFICATE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 108(0x6c, float:1.51E-43)
                java.lang.String r2 = "Malformed SourceStamp signature"
                java.lang.String r4 = "SOURCE_STAMP_MALFORMED_SIGNATURE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_SIGNATURE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM"
                r2 = 109(0x6d, float:1.53E-43)
                r0.<init>(r1, r2, r8)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "SOURCE_STAMP_VERIFY_EXCEPTION"
                r2 = 110(0x6e, float:1.54E-43)
                r0.<init>(r1, r2, r10)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "SOURCE_STAMP_DID_NOT_VERIFY"
                r2 = 111(0x6f, float:1.56E-43)
                r0.<init>(r1, r2, r11)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 112(0x70, float:1.57E-43)
                java.lang.String r2 = "No signature"
                java.lang.String r4 = "SOURCE_STAMP_NO_SIGNATURE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_NO_SIGNATURE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 113(0x71, float:1.58E-43)
                java.lang.String r2 = "Signature(s) {%1$s} not supported: %2$s"
                java.lang.String r4 = "SOURCE_STAMP_NO_SUPPORTED_SIGNATURE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_NO_SUPPORTED_SIGNATURE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 114(0x72, float:1.6E-43)
                java.lang.String r2 = "Certificate mismatch between SourceStamp block in APK signing block and SourceStamp file in APK: <%1$s> vs <%2$s>"
                java.lang.String r4 = "SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 115(0x73, float:1.61E-43)
                java.lang.String r2 = "A source stamp signature block was found without a corresponding certificate digest in the APK"
                java.lang.String r4 = "SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 116(0x74, float:1.63E-43)
                java.lang.String r2 = "The source stamp certificate digest in the APK, %1$s, does not match the expected digest, %2$s"
                java.lang.String r4 = "SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 117(0x75, float:1.64E-43)
                java.lang.String r2 = "Malformed stamp attribute #%1$d"
                java.lang.String r4 = "SOURCE_STAMP_MALFORMED_ATTRIBUTE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_ATTRIBUTE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 118(0x76, float:1.65E-43)
                java.lang.String r2 = "Unknown stamp attribute: ID %1$#x"
                java.lang.String r4 = "SOURCE_STAMP_UNKNOWN_ATTRIBUTE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_ATTRIBUTE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 119(0x77, float:1.67E-43)
                java.lang.String r2 = "Failed to parse the SigningCertificateLineage structure in the source stamp attributes section."
                java.lang.String r4 = "SOURCE_STAMP_MALFORMED_LINEAGE"
                r0.<init>(r4, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_LINEAGE = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                java.lang.String r1 = "SOURCE_STAMP_POR_CERT_MISMATCH"
                r2 = 120(0x78, float:1.68E-43)
                r0.<init>(r1, r2, r3)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_POR_CERT_MISMATCH = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 121(0x79, float:1.7E-43)
                java.lang.String r2 = "Source stamp SigningCertificateLineage attribute contains a proof-of-rotation record with signature(s) that did not verify."
                java.lang.String r3 = "SOURCE_STAMP_POR_DID_NOT_VERIFY"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_POR_DID_NOT_VERIFY = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 122(0x7a, float:1.71E-43)
                java.lang.String r2 = "The source stamp timestamp attribute has an invalid value: %1$d"
                java.lang.String r3 = "SOURCE_STAMP_INVALID_TIMESTAMP"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_INVALID_TIMESTAMP = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 123(0x7b, float:1.72E-43)
                java.lang.String r2 = "Malformed APK; the following exception was caught when attempting to parse the APK: %1$s"
                java.lang.String r3 = "MALFORMED_APK"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.MALFORMED_APK = r0
                com.android.apksig.ApkVerifier$Issue r0 = new com.android.apksig.ApkVerifier$Issue
                r1 = 124(0x7c, float:1.74E-43)
                java.lang.String r2 = "An unexpected exception was caught when verifying the signature: %1$s"
                java.lang.String r3 = "UNEXPECTED_EXCEPTION"
                r0.<init>(r3, r1, r2)
                com.android.apksig.ApkVerifier.Issue.UNEXPECTED_EXCEPTION = r0
                com.android.apksig.ApkVerifier$Issue[] r0 = $values()
                com.android.apksig.ApkVerifier.Issue.$VALUES = r0
                return
        }

        Issue(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.mFormat = r3
                return
        }

        static /* synthetic */ java.lang.String access$2100(com.android.apksig.ApkVerifier.Issue r1) {
                java.lang.String r0 = r1.mFormat
                return r0
        }

        static /* synthetic */ java.lang.String access$2200(com.android.apksig.ApkVerifier.Issue r1) {
                java.lang.String r0 = r1.getFormat()
                return r0
        }

        private java.lang.String getFormat() {
                r1 = this;
                java.lang.String r0 = r1.mFormat
                return r0
        }

        public static com.android.apksig.ApkVerifier.Issue valueOf(java.lang.String r1) {
                java.lang.Class<com.android.apksig.ApkVerifier$Issue> r0 = com.android.apksig.ApkVerifier.Issue.class
                java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
                com.android.apksig.ApkVerifier$Issue r0 = (com.android.apksig.ApkVerifier.Issue) r0
                return r0
        }

        public static com.android.apksig.ApkVerifier.Issue[] values() {
                com.android.apksig.ApkVerifier$Issue[] r0 = com.android.apksig.ApkVerifier.Issue.$VALUES
                java.lang.Object r0 = r0.clone()
                com.android.apksig.ApkVerifier$Issue[] r0 = (com.android.apksig.ApkVerifier.Issue[]) r0
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class IssueWithParams extends com.android.apksig.ApkVerificationIssue {
        private final com.android.apksig.ApkVerifier.Issue mIssue;
        private final java.lang.Object[] mParams;

        public IssueWithParams(com.android.apksig.ApkVerifier.Issue r2, java.lang.Object[] r3) {
                r1 = this;
                java.lang.String r0 = com.android.apksig.ApkVerifier.Issue.access$2100(r2)
                r1.<init>(r0, r3)
                r1.mIssue = r2
                r1.mParams = r3
                return
        }

        public com.android.apksig.ApkVerifier.Issue getIssue() {
                r1 = this;
                com.android.apksig.ApkVerifier$Issue r0 = r1.mIssue
                return r0
        }

        @Override // com.android.apksig.ApkVerificationIssue
        public java.lang.Object[] getParams() {
                r1 = this;
                java.lang.Object[] r0 = r1.mParams
                java.lang.Object r0 = r0.clone()
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                return r0
        }

        @Override // com.android.apksig.ApkVerificationIssue
        public java.lang.String toString() {
                r2 = this;
                com.android.apksig.ApkVerifier$Issue r0 = r2.mIssue
                java.lang.String r0 = com.android.apksig.ApkVerifier.Issue.access$2200(r0)
                java.lang.Object[] r1 = r2.mParams
                java.lang.String r0 = java.lang.String.format(r0, r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Result {
        private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
        private final java.util.List<java.security.cert.X509Certificate> mSignerCerts;
        private com.android.apksig.SigningCertificateLineage mSigningCertificateLineage;
        private com.android.apksig.ApkVerifier.Result.SourceStampInfo mSourceStampInfo;
        private boolean mSourceStampVerified;
        private final java.util.List<com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo> mV1SchemeIgnoredSigners;
        private final java.util.List<com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo> mV1SchemeSigners;
        private final java.util.List<com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo> mV2SchemeSigners;
        private final java.util.List<com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo> mV31SchemeSigners;
        private final java.util.List<com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo> mV3SchemeSigners;
        private final java.util.List<com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo> mV4SchemeSigners;
        private boolean mVerified;
        private boolean mVerifiedUsingV1Scheme;
        private boolean mVerifiedUsingV2Scheme;
        private boolean mVerifiedUsingV31Scheme;
        private boolean mVerifiedUsingV3Scheme;
        private boolean mVerifiedUsingV4Scheme;
        private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;
        private boolean mWarningsAsErrors;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class SourceStampInfo {
            private final java.util.List<java.security.cert.X509Certificate> mCertificateLineage;
            private final java.util.List<java.security.cert.X509Certificate> mCertificates;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mInfoMessages;
            private final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus mSourceStampVerificationStatus;
            private final long mTimestamp;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;

            /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
            public enum SourceStampVerificationStatus extends java.lang.Enum<com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus> {
                private static final /* synthetic */ com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus[] $VALUES = null;
                public static final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus CERT_DIGEST_MISMATCH = null;
                public static final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus STAMP_MISSING = null;
                public static final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus STAMP_NOT_VERIFIED = null;
                public static final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus STAMP_VERIFICATION_FAILED = null;
                public static final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus STAMP_VERIFIED = null;
                public static final com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus VERIFICATION_ERROR = null;

                private static /* synthetic */ com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus[] $values() {
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_VERIFIED
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r1 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_VERIFICATION_FAILED
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r2 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.CERT_DIGEST_MISMATCH
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r3 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_MISSING
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r4 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_NOT_VERIFIED
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r5 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus[] r0 = new com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus[]{r0, r1, r2, r3, r4, r5}
                        return r0
                }

                static {
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus
                        java.lang.String r1 = "STAMP_VERIFIED"
                        r2 = 0
                        r0.<init>(r1, r2)
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_VERIFIED = r0
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus
                        java.lang.String r1 = "STAMP_VERIFICATION_FAILED"
                        r2 = 1
                        r0.<init>(r1, r2)
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_VERIFICATION_FAILED = r0
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus
                        java.lang.String r1 = "CERT_DIGEST_MISMATCH"
                        r2 = 2
                        r0.<init>(r1, r2)
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.CERT_DIGEST_MISMATCH = r0
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus
                        java.lang.String r1 = "STAMP_MISSING"
                        r2 = 3
                        r0.<init>(r1, r2)
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_MISSING = r0
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus
                        java.lang.String r1 = "STAMP_NOT_VERIFIED"
                        r2 = 4
                        r0.<init>(r1, r2)
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_NOT_VERIFIED = r0
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus
                        java.lang.String r1 = "VERIFICATION_ERROR"
                        r2 = 5
                        r0.<init>(r1, r2)
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR = r0
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus[] r0 = $values()
                        com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.$VALUES = r0
                        return
                }

                SourceStampVerificationStatus(java.lang.String r1, int r2) {
                        r0 = this;
                        r0.<init>(r1, r2)
                        return
                }

                public static com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus valueOf(java.lang.String r1) {
                        java.lang.Class<com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus> r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.class
                        java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = (com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus) r0
                        return r0
                }

                public static com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus[] values() {
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus[] r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.$VALUES
                        java.lang.Object r0 = r0.clone()
                        com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus[] r0 = (com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus[]) r0
                        return r0
                }
            }

            SourceStampInfo(com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus r3) {
                    r2 = this;
                    r2.<init>()
                    java.util.List r0 = java.util.Collections.emptyList()
                    r2.mCertificates = r0
                    java.util.List r0 = java.util.Collections.emptyList()
                    r2.mCertificateLineage = r0
                    java.util.List r0 = java.util.Collections.emptyList()
                    r2.mErrors = r0
                    java.util.List r0 = java.util.Collections.emptyList()
                    r2.mWarnings = r0
                    java.util.List r0 = java.util.Collections.emptyList()
                    r2.mInfoMessages = r0
                    r2.mSourceStampVerificationStatus = r3
                    r0 = 0
                    r2.mTimestamp = r0
                    return
            }

            private SourceStampInfo(com.android.apksig.internal.apk.ApkSignerInfo r3) {
                    r2 = this;
                    r2.<init>()
                    java.util.List<java.security.cert.X509Certificate> r0 = r3.certs
                    r2.mCertificates = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r3.certificateLineage
                    r2.mCertificateLineage = r0
                    java.util.List r0 = r3.getErrors()
                    java.util.List r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.getIssuesFromVerificationIssues(r0)
                    r2.mErrors = r0
                    java.util.List r0 = r3.getWarnings()
                    java.util.List r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.getIssuesFromVerificationIssues(r0)
                    r2.mWarnings = r0
                    java.util.List r0 = r3.getInfoMessages()
                    java.util.List r0 = com.android.apksig.ApkVerifier.ApkVerificationIssueAdapter.getIssuesFromVerificationIssues(r0)
                    r2.mInfoMessages = r0
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L41
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mWarnings
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L41
                    com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_VERIFIED
                    r2.mSourceStampVerificationStatus = r0
                    goto L45
                L41:
                    com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_VERIFICATION_FAILED
                    r2.mSourceStampVerificationStatus = r0
                L45:
                    long r0 = r3.timestamp
                    r2.mTimestamp = r0
                    return
            }

            /* synthetic */ SourceStampInfo(com.android.apksig.internal.apk.ApkSignerInfo r1, com.android.apksig.ApkVerifier.AnonymousClass1 r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public boolean containsInfoMessages() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mInfoMessages
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.security.cert.X509Certificate getCertificate() {
                    r2 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCertificates
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto La
                    r0 = 0
                    goto L13
                La:
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCertificates
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
                L13:
                    return r0
            }

            public java.util.List<java.security.cert.X509Certificate> getCertificatesInLineage() {
                    r1 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCertificateLineage
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getInfoMessages() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mInfoMessages
                    return r0
            }

            public com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus getSourceStampVerificationStatus() {
                    r1 = this;
                    com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = r1.mSourceStampVerificationStatus
                    return r0
            }

            public long getTimestampEpochSeconds() {
                    r2 = this;
                    long r0 = r2.mTimestamp
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class V1SchemeSignerInfo {
            private final java.util.List<java.security.cert.X509Certificate> mCertChain;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final java.lang.String mName;
            private final java.lang.String mSignatureBlockFileName;
            private final java.lang.String mSignatureFileName;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;

            private V1SchemeSignerInfo(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = r2.name
                    r1.mName = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.certChain
                    r1.mCertChain = r0
                    java.lang.String r0 = r2.signatureBlockFileName
                    r1.mSignatureBlockFileName = r0
                    java.lang.String r0 = r2.signatureFileName
                    r1.mSignatureFileName = r0
                    java.util.List r0 = r2.getErrors()
                    r1.mErrors = r0
                    java.util.List r0 = r2.getWarnings()
                    r1.mWarnings = r0
                    return
            }

            /* synthetic */ V1SchemeSignerInfo(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r1, com.android.apksig.ApkVerifier.AnonymousClass1 r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            static /* synthetic */ java.util.List access$1800(com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo r1) {
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            static /* synthetic */ void access$400(com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo r0, com.android.apksig.ApkVerifier.Issue r1, java.lang.Object[] r2) {
                    r0.addError(r1, r2)
                    return
            }

            static /* synthetic */ java.util.List access$600(com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo r1) {
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCertChain
                    return r0
            }

            private void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                    com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.security.cert.X509Certificate getCertificate() {
                    r2 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCertChain
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto La
                    r0 = 0
                    goto L13
                La:
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCertChain
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
                L13:
                    return r0
            }

            public java.util.List<java.security.cert.X509Certificate> getCertificateChain() {
                    r1 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCertChain
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            public java.lang.String getName() {
                    r1 = this;
                    java.lang.String r0 = r1.mName
                    return r0
            }

            public java.lang.String getSignatureBlockFileName() {
                    r1 = this;
                    java.lang.String r0 = r1.mSignatureBlockFileName
                    return r0
            }

            public java.lang.String getSignatureFileName() {
                    r1 = this;
                    java.lang.String r0 = r1.mSignatureFileName
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class V2SchemeSignerInfo {
            private final java.util.List<java.security.cert.X509Certificate> mCerts;
            private final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> mContentDigests;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final int mIndex;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;

            private V2SchemeSignerInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r2) {
                    r1 = this;
                    r1.<init>()
                    int r0 = r2.index
                    r1.mIndex = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.certs
                    r1.mCerts = r0
                    java.util.List r0 = r2.getErrors()
                    r1.mErrors = r0
                    java.util.List r0 = r2.getWarnings()
                    r1.mWarnings = r0
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r2.contentDigests
                    r1.mContentDigests = r0
                    return
            }

            /* synthetic */ V2SchemeSignerInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r1, com.android.apksig.ApkVerifier.AnonymousClass1 r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            static /* synthetic */ java.util.List access$1900(com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo r1) {
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            static /* synthetic */ void access$500(com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo r0, com.android.apksig.ApkVerifier.Issue r1, java.lang.Object[] r2) {
                    r0.addError(r1, r2)
                    return
            }

            static /* synthetic */ java.util.List access$700(com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo r1) {
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCerts
                    return r0
            }

            private void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                    com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.security.cert.X509Certificate getCertificate() {
                    r2 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCerts
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto La
                    r0 = 0
                    goto L13
                La:
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCerts
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
                L13:
                    return r0
            }

            public java.util.List<java.security.cert.X509Certificate> getCertificates() {
                    r1 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCerts
                    return r0
            }

            public java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> getContentDigests() {
                    r1 = this;
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r1.mContentDigests
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            public int getIndex() {
                    r1 = this;
                    int r0 = r1.mIndex
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class V3SchemeSignerInfo {
            private final java.util.List<java.security.cert.X509Certificate> mCerts;
            private final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> mContentDigests;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final int mIndex;
            private final int mMaxSdkVersion;
            private final int mMinSdkVersion;
            private final boolean mRotationTargetsDevRelease;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;

            private V3SchemeSignerInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r3) {
                    r2 = this;
                    r2.<init>()
                    int r0 = r3.index
                    r2.mIndex = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r3.certs
                    r2.mCerts = r0
                    java.util.List r0 = r3.getErrors()
                    r2.mErrors = r0
                    java.util.List r0 = r3.getWarnings()
                    r2.mWarnings = r0
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r3.contentDigests
                    r2.mContentDigests = r0
                    int r0 = r3.minSdkVersion
                    r2.mMinSdkVersion = r0
                    int r0 = r3.maxSdkVersion
                    r2.mMaxSdkVersion = r0
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute> r0 = r3.additionalAttributes
                    java.util.stream.Stream r0 = r0.stream()
                    com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda0 r1 = new com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda0
                    r1.<init>()
                    java.util.stream.IntStream r0 = r0.mapToInt(r1)
                    com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda1 r1 = new com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda1
                    r1.<init>()
                    boolean r0 = r0.anyMatch(r1)
                    r2.mRotationTargetsDevRelease = r0
                    return
            }

            /* synthetic */ V3SchemeSignerInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r1, com.android.apksig.ApkVerifier.AnonymousClass1 r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            static /* synthetic */ java.util.List access$2000(com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo r1) {
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            static /* synthetic */ java.util.List access$800(com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo r1) {
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCerts
                    return r0
            }

            static /* synthetic */ int lambda$new$0(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.AdditionalAttribute r1) {
                    int r0 = r1.getId()
                    return r0
            }

            static /* synthetic */ boolean lambda$new$1(int r1) {
                    r0 = -1029262406(0xffffffffc2a6b3ba, float:-83.35103)
                    if (r1 != r0) goto L7
                    r0 = 1
                    goto L8
                L7:
                    r0 = 0
                L8:
                    return r0
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.security.cert.X509Certificate getCertificate() {
                    r2 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCerts
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto La
                    r0 = 0
                    goto L13
                La:
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCerts
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
                L13:
                    return r0
            }

            public java.util.List<java.security.cert.X509Certificate> getCertificates() {
                    r1 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCerts
                    return r0
            }

            public java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> getContentDigests() {
                    r1 = this;
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r1.mContentDigests
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            public int getIndex() {
                    r1 = this;
                    int r0 = r1.mIndex
                    return r0
            }

            public int getMaxSdkVersion() {
                    r1 = this;
                    int r0 = r1.mMaxSdkVersion
                    return r0
            }

            public int getMinSdkVersion() {
                    r1 = this;
                    int r0 = r1.mMinSdkVersion
                    return r0
            }

            public boolean getRotationTargetsDevRelease() {
                    r1 = this;
                    boolean r0 = r1.mRotationTargetsDevRelease
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class V4SchemeSignerInfo {
            private final java.util.List<java.security.cert.X509Certificate> mCerts;
            private final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> mContentDigests;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final int mIndex;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;

            private V4SchemeSignerInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r2) {
                    r1 = this;
                    r1.<init>()
                    int r0 = r2.index
                    r1.mIndex = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.certs
                    r1.mCerts = r0
                    java.util.List r0 = r2.getErrors()
                    r1.mErrors = r0
                    java.util.List r0 = r2.getWarnings()
                    r1.mWarnings = r0
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r2.contentDigests
                    r1.mContentDigests = r0
                    return
            }

            /* synthetic */ V4SchemeSignerInfo(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r1, com.android.apksig.ApkVerifier.AnonymousClass1 r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            static /* synthetic */ java.util.List access$900(com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo r1) {
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCerts
                    return r0
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.security.cert.X509Certificate getCertificate() {
                    r2 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCerts
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto La
                    r0 = 0
                    goto L13
                La:
                    java.util.List<java.security.cert.X509Certificate> r0 = r2.mCerts
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
                L13:
                    return r0
            }

            public java.util.List<java.security.cert.X509Certificate> getCertificates() {
                    r1 = this;
                    java.util.List<java.security.cert.X509Certificate> r0 = r1.mCerts
                    return r0
            }

            public java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> getContentDigests() {
                    r1 = this;
                    java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r1.mContentDigests
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            public int getIndex() {
                    r1 = this;
                    int r0 = r1.mIndex
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        public Result() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mErrors = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mWarnings = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mSignerCerts = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mV1SchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mV1SchemeIgnoredSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mV2SchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mV3SchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mV31SchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mV4SchemeSigners = r0
                return
        }

        static /* synthetic */ void access$000(com.android.apksig.ApkVerifier.Result r0, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r1) {
                r0.mergeFrom(r1)
                return
        }

        static /* synthetic */ void access$100(com.android.apksig.ApkVerifier.Result r0, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r1) {
                r0.mergeFrom(r1)
                return
        }

        static /* synthetic */ void access$1000(com.android.apksig.ApkVerifier.Result r0) {
                r0.setVerified()
                return
        }

        static /* synthetic */ void access$1100(com.android.apksig.ApkVerifier.Result r0, java.security.cert.X509Certificate r1) {
                r0.addSignerCertificate(r1)
                return
        }

        static /* synthetic */ com.android.apksig.ApkVerifier.Result.SourceStampInfo access$1202(com.android.apksig.ApkVerifier.Result r0, com.android.apksig.ApkVerifier.Result.SourceStampInfo r1) {
                r0.mSourceStampInfo = r1
                return r1
        }

        static /* synthetic */ void access$200(com.android.apksig.ApkVerifier.Result r0, com.android.apksig.internal.apk.ApkSigResult r1) {
                r0.mergeFrom(r1)
                return
        }

        private void addSignerCertificate(java.security.cert.X509Certificate r2) {
                r1 = this;
                java.util.List<java.security.cert.X509Certificate> r0 = r1.mSignerCerts
                r0.add(r2)
                return
        }

        private void mergeFrom(com.android.apksig.internal.apk.ApkSigResult r4) {
                r3 = this;
                int r0 = r4.signatureSchemeVersion
                switch(r0) {
                    case 0: goto L20;
                    default: goto L5;
                }
            L5:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Unknown ApkSigResult Signing Block Scheme Id "
                java.lang.StringBuilder r1 = r1.append(r2)
                int r2 = r4.signatureSchemeVersion
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L20:
                boolean r0 = r4.verified
                r3.mSourceStampVerified = r0
                java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r0 = r4.mSigners
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3d
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo
                java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r1 = r4.mSigners
                r2 = 0
                java.lang.Object r1 = r1.get(r2)
                com.android.apksig.internal.apk.ApkSignerInfo r1 = (com.android.apksig.internal.apk.ApkSignerInfo) r1
                r2 = 0
                r0.<init>(r1, r2)
                r3.mSourceStampInfo = r0
            L3d:
                return
        }

        private void mergeFrom(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r6) {
                r5 = this;
                int r0 = r6.signatureSchemeVersion
                r1 = 0
                switch(r0) {
                    case 0: goto La3;
                    case 2: goto L81;
                    case 3: goto L57;
                    case 4: goto L35;
                    case 31: goto Le;
                    default: goto L6;
                }
            L6:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Unknown Signing Block Scheme Id"
                r0.<init>(r1)
                throw r0
            Le:
                boolean r0 = r6.verified
                r5.mVerifiedUsingV31Scheme = r0
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r6.signers
                java.util.Iterator r0 = r0.iterator()
            L18:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r3 = r5.mV31SchemeSigners
                com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r4 = new com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo
                r4.<init>(r2, r1)
                r3.add(r4)
                goto L18
            L2f:
                com.android.apksig.SigningCertificateLineage r0 = r6.signingCertificateLineage
                r5.mSigningCertificateLineage = r0
                goto Lbf
            L35:
                boolean r0 = r6.verified
                r5.mVerifiedUsingV4Scheme = r0
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r6.signers
                java.util.Iterator r0 = r0.iterator()
            L3f:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L56
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
                java.util.List<com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo> r3 = r5.mV4SchemeSigners
                com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo r4 = new com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo
                r4.<init>(r2, r1)
                r3.add(r4)
                goto L3f
            L56:
                goto Lbf
            L57:
                boolean r0 = r6.verified
                r5.mVerifiedUsingV3Scheme = r0
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r6.signers
                java.util.Iterator r0 = r0.iterator()
            L61:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L78
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r3 = r5.mV3SchemeSigners
                com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r4 = new com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo
                r4.<init>(r2, r1)
                r3.add(r4)
                goto L61
            L78:
                com.android.apksig.SigningCertificateLineage r0 = r5.mSigningCertificateLineage
                if (r0 != 0) goto Lbf
                com.android.apksig.SigningCertificateLineage r0 = r6.signingCertificateLineage
                r5.mSigningCertificateLineage = r0
                goto Lbf
            L81:
                boolean r0 = r6.verified
                r5.mVerifiedUsingV2Scheme = r0
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r6.signers
                java.util.Iterator r0 = r0.iterator()
            L8b:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto La2
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
                java.util.List<com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo> r3 = r5.mV2SchemeSigners
                com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r4 = new com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo
                r4.<init>(r2, r1)
                r3.add(r4)
                goto L8b
            La2:
                goto Lbf
            La3:
                boolean r0 = r6.verified
                r5.mSourceStampVerified = r0
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r6.signers
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lbf
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r2 = r6.signers
                r3 = 0
                java.lang.Object r2 = r2.get(r3)
                com.android.apksig.internal.apk.ApkSignerInfo r2 = (com.android.apksig.internal.apk.ApkSignerInfo) r2
                r0.<init>(r2, r1)
                r5.mSourceStampInfo = r0
            Lbf:
                return
        }

        private void mergeFrom(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r6) {
                r5 = this;
                boolean r0 = r6.verified
                r5.mVerifiedUsingV1Scheme = r0
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r5.mErrors
                java.util.List r1 = r6.getErrors()
                r0.addAll(r1)
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r5.mWarnings
                java.util.List r1 = r6.getWarnings()
                r0.addAll(r1)
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r0 = r6.signers
                java.util.Iterator r0 = r0.iterator()
            L1c:
                boolean r1 = r0.hasNext()
                r2 = 0
                if (r1 == 0) goto L34
                java.lang.Object r1 = r0.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo) r1
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r3 = r5.mV1SchemeSigners
                com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r4 = new com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo
                r4.<init>(r1, r2)
                r3.add(r4)
                goto L1c
            L34:
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r0 = r6.ignoredSigners
                java.util.Iterator r0 = r0.iterator()
            L3a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L51
                java.lang.Object r1 = r0.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo) r1
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r3 = r5.mV1SchemeIgnoredSigners
                com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r4 = new com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo
                r4.<init>(r1, r2)
                r3.add(r4)
                goto L3a
            L51:
                return
        }

        private void setVerified() {
                r1 = this;
                r0 = 1
                r1.mVerified = r0
                return
        }

        void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        void addWarning(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mWarnings
                com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        public boolean containsErrors() {
                r4 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r4.mErrors
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto La
                return r1
            La:
                boolean r0 = r4.mWarningsAsErrors
                if (r0 == 0) goto L17
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r4.mWarnings
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L17
                return r1
            L17:
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r0 = r4.mV1SchemeSigners
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L48
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r0 = r4.mV1SchemeSigners
                java.util.Iterator r0 = r0.iterator()
            L25:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L48
                java.lang.Object r2 = r0.next()
                com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo) r2
                boolean r3 = r2.containsErrors()
                if (r3 == 0) goto L38
                return r1
            L38:
                boolean r3 = r4.mWarningsAsErrors
                if (r3 == 0) goto L47
                java.util.List r3 = r2.getWarnings()
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto L47
                return r1
            L47:
                goto L25
            L48:
                java.util.List<com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo> r0 = r4.mV2SchemeSigners
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L79
                java.util.List<com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo> r0 = r4.mV2SchemeSigners
                java.util.Iterator r0 = r0.iterator()
            L56:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L79
                java.lang.Object r2 = r0.next()
                com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r2
                boolean r3 = r2.containsErrors()
                if (r3 == 0) goto L69
                return r1
            L69:
                boolean r3 = r4.mWarningsAsErrors
                if (r3 == 0) goto L78
                java.util.List r3 = r2.getWarnings()
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto L78
                return r1
            L78:
                goto L56
            L79:
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r0 = r4.mV3SchemeSigners
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Laa
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r0 = r4.mV3SchemeSigners
                java.util.Iterator r0 = r0.iterator()
            L87:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto Laa
                java.lang.Object r2 = r0.next()
                com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r2
                boolean r3 = r2.containsErrors()
                if (r3 == 0) goto L9a
                return r1
            L9a:
                boolean r3 = r4.mWarningsAsErrors
                if (r3 == 0) goto La9
                java.util.List r3 = r2.getWarnings()
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto La9
                return r1
            La9:
                goto L87
            Laa:
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = r4.mSourceStampInfo
                if (r0 == 0) goto Lc8
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = r4.mSourceStampInfo
                boolean r0 = r0.containsErrors()
                if (r0 == 0) goto Lb7
                return r1
            Lb7:
                boolean r0 = r4.mWarningsAsErrors
                if (r0 == 0) goto Lc8
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = r4.mSourceStampInfo
                java.util.List r0 = r0.getWarnings()
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lc8
                return r1
            Lc8:
                r0 = 0
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getAllErrors() {
                r4 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r1 = r4.mErrors
                r0.addAll(r1)
                boolean r1 = r4.mWarningsAsErrors
                if (r1 == 0) goto L13
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r1 = r4.mWarnings
                r0.addAll(r1)
            L13:
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r1 = r4.mV1SchemeSigners
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L40
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r1 = r4.mV1SchemeSigners
                java.util.Iterator r1 = r1.iterator()
            L21:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L40
                java.lang.Object r2 = r1.next()
                com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo) r2
                java.util.List r3 = com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo.access$1800(r2)
                r0.addAll(r3)
                boolean r3 = r4.mWarningsAsErrors
                if (r3 == 0) goto L3f
                java.util.List r3 = r2.getWarnings()
                r0.addAll(r3)
            L3f:
                goto L21
            L40:
                java.util.List<com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo> r1 = r4.mV2SchemeSigners
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L6d
                java.util.List<com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo> r1 = r4.mV2SchemeSigners
                java.util.Iterator r1 = r1.iterator()
            L4e:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L6d
                java.lang.Object r2 = r1.next()
                com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r2
                java.util.List r3 = com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo.access$1900(r2)
                r0.addAll(r3)
                boolean r3 = r4.mWarningsAsErrors
                if (r3 == 0) goto L6c
                java.util.List r3 = r2.getWarnings()
                r0.addAll(r3)
            L6c:
                goto L4e
            L6d:
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r1 = r4.mV3SchemeSigners
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L9a
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r1 = r4.mV3SchemeSigners
                java.util.Iterator r1 = r1.iterator()
            L7b:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L9a
                java.lang.Object r2 = r1.next()
                com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r2
                java.util.List r3 = com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo.access$2000(r2)
                r0.addAll(r3)
                boolean r3 = r4.mWarningsAsErrors
                if (r3 == 0) goto L99
                java.util.List r3 = r2.getWarnings()
                r0.addAll(r3)
            L99:
                goto L7b
            L9a:
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r1 = r4.mSourceStampInfo
                if (r1 == 0) goto Lb4
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r1 = r4.mSourceStampInfo
                java.util.List r1 = r1.getErrors()
                r0.addAll(r1)
                boolean r1 = r4.mWarningsAsErrors
                if (r1 == 0) goto Lb4
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r1 = r4.mSourceStampInfo
                java.util.List r1 = r1.getWarnings()
                r0.addAll(r1)
            Lb4:
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                r2 = this;
                boolean r0 = r2.mWarningsAsErrors
                if (r0 != 0) goto L7
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                return r0
            L7:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r1 = r2.mErrors
                r0.addAll(r1)
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r1 = r2.mWarnings
                r0.addAll(r1)
                return r0
        }

        public java.util.List<java.security.cert.X509Certificate> getSignerCertificates() {
                r1 = this;
                java.util.List<java.security.cert.X509Certificate> r0 = r1.mSignerCerts
                return r0
        }

        public com.android.apksig.SigningCertificateLineage getSigningCertificateLineage() {
                r1 = this;
                com.android.apksig.SigningCertificateLineage r0 = r1.mSigningCertificateLineage
                return r0
        }

        public com.android.apksig.ApkVerifier.Result.SourceStampInfo getSourceStampInfo() {
                r1 = this;
                com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = r1.mSourceStampInfo
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo> getV1SchemeIgnoredSigners() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r0 = r1.mV1SchemeIgnoredSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo> getV1SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo> r0 = r1.mV1SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo> getV2SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo> r0 = r1.mV2SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo> getV31SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r0 = r1.mV31SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo> getV3SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo> r0 = r1.mV3SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo> getV4SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo> r0 = r1.mV4SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                return r0
        }

        public boolean isSourceStampVerified() {
                r1 = this;
                boolean r0 = r1.mSourceStampVerified
                return r0
        }

        public boolean isVerified() {
                r1 = this;
                boolean r0 = r1.mVerified
                return r0
        }

        public boolean isVerifiedUsingV1Scheme() {
                r1 = this;
                boolean r0 = r1.mVerifiedUsingV1Scheme
                return r0
        }

        public boolean isVerifiedUsingV2Scheme() {
                r1 = this;
                boolean r0 = r1.mVerifiedUsingV2Scheme
                return r0
        }

        public boolean isVerifiedUsingV31Scheme() {
                r1 = this;
                boolean r0 = r1.mVerifiedUsingV31Scheme
                return r0
        }

        public boolean isVerifiedUsingV3Scheme() {
                r1 = this;
                boolean r0 = r1.mVerifiedUsingV3Scheme
                return r0
        }

        public boolean isVerifiedUsingV4Scheme() {
                r1 = this;
                boolean r0 = r1.mVerifiedUsingV4Scheme
                return r0
        }

        void setWarningsAsErrors(boolean r1) {
                r0 = this;
                r0.mWarningsAsErrors = r1
                return
        }
    }

    static {
            java.util.Map r0 = loadSupportedApkSigSchemeNames()
            com.android.apksig.ApkVerifier.SUPPORTED_APK_SIG_SCHEME_NAMES = r0
            return
    }

    private ApkVerifier(java.io.File r1, com.android.apksig.util.DataSource r2, java.io.File r3, java.lang.Integer r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.mApkFile = r1
            r0.mApkDataSource = r2
            r0.mV4SignatureFile = r3
            r0.mMinSdkVersion = r4
            r0.mMaxSdkVersion = r5
            return
    }

    /* synthetic */ ApkVerifier(java.io.File r1, com.android.apksig.util.DataSource r2, java.io.File r3, java.lang.Integer r4, int r5, com.android.apksig.ApkVerifier.AnonymousClass1 r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private static void checkV4Certificate(java.util.List<java.security.cert.X509Certificate> r4, java.util.List<java.security.cert.X509Certificate> r5, com.android.apksig.ApkVerifier.Result r6) {
            r0 = 0
            java.lang.Object r1 = r4.get(r0)     // Catch: java.security.cert.CertificateEncodingException -> L24
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1     // Catch: java.security.cert.CertificateEncodingException -> L24
            byte[] r1 = r1.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L24
            java.lang.Object r2 = r5.get(r0)     // Catch: java.security.cert.CertificateEncodingException -> L24
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: java.security.cert.CertificateEncodingException -> L24
            byte[] r2 = r2.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L24
            boolean r3 = java.util.Arrays.equals(r2, r1)     // Catch: java.security.cert.CertificateEncodingException -> L24
            if (r3 != 0) goto L22
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_SIGNERS_MISMATCH     // Catch: java.security.cert.CertificateEncodingException -> L24
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.security.cert.CertificateEncodingException -> L24
            r6.addError(r3, r0)     // Catch: java.security.cert.CertificateEncodingException -> L24
        L22:
            return
        L24:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Failed to encode APK signer cert"
            r1.<init>(r2, r0)
            throw r1
    }

    private static void checkV4Signer(java.util.List<com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo> r3, java.util.List<java.security.cert.X509Certificate> r4, byte[] r5, com.android.apksig.ApkVerifier.Result r6) {
            int r0 = r3.size()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto Lf
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MULTIPLE_SIGNERS
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r6.addError(r0, r1)
        Lf:
            java.lang.Object r0 = r3.get(r2)
            com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r0 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r0
            java.util.List r0 = com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo.access$800(r0)
            checkV4Certificate(r4, r0, r6)
            java.lang.Object r0 = r3.get(r2)
            com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r0 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r0
            java.util.List r0 = r0.getContentDigests()
            byte[] r0 = pickBestDigestForV4(r0)
            boolean r1 = java.util.Arrays.equals(r5, r0)
            if (r1 != 0) goto L37
            com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_DIGESTS_MISMATCH
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r6.addError(r1, r2)
        L37:
            return
    }

    private static void collectApkContentDigests(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> r5, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r6) {
            java.util.Iterator r0 = r5.iterator()
        L4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r1 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r1
            int r2 = r1.getSignatureAlgorithmId()
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r2)
            if (r2 != 0) goto L1c
            goto L4
        L1c:
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = r2.getContentDigestAlgorithm()
            byte[] r4 = r1.getValue()
            r6.put(r3, r4)
            goto L4
        L29:
            return
    }

    private static com.android.apksig.ApkVerifier.Result createSourceStampResultWithError(com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus r2, com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
            com.android.apksig.ApkVerifier$Result r0 = new com.android.apksig.ApkVerifier$Result
            r0.<init>()
            r0.addError(r3, r4)
            com.android.apksig.ApkVerifier$Result r1 = mergeSourceStampResult(r2, r0)
            return r1
    }

    private static java.nio.ByteBuffer getAndroidManifestFromApk(com.android.apksig.util.DataSource r5, com.android.apksig.apk.ApkUtils.ZipSections r6) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            java.util.List r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.parseZipCentralDirectory(r5, r6)
            long r1 = r6.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.zip.ZipFormatException -> L15
            r3 = 0
            com.android.apksig.util.DataSource r1 = r5.slice(r3, r1)     // Catch: com.android.apksig.zip.ZipFormatException -> L15
            java.nio.ByteBuffer r1 = com.android.apksig.ApkSigner.getAndroidManifestFromApk(r0, r1)     // Catch: com.android.apksig.zip.ZipFormatException -> L15
            return r1
        L15:
            r1 = move-exception
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r3 = "Failed to read AndroidManifest.xml"
            r2.<init>(r3, r1)
            throw r2
    }

    private static java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> getApkContentDigestFromV1SigningScheme(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r6, com.android.apksig.util.DataSource r7, com.android.apksig.apk.ApkUtils.ZipSections r8) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            r0 = 0
            java.util.EnumMap r1 = new java.util.EnumMap
            java.lang.Class<com.android.apksig.internal.apk.ContentDigestAlgorithm> r2 = com.android.apksig.internal.apk.ContentDigestAlgorithm.class
            r1.<init>(r2)
            java.util.Iterator r2 = r6.iterator()
        Lc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L27
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r3 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r3
            java.lang.String r4 = "META-INF/MANIFEST.MF"
            java.lang.String r5 = r3.getName()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L26
            r0 = r3
            goto L27
        L26:
            goto Lc
        L27:
            if (r0 != 0) goto L2a
            return r1
        L2a:
            long r2 = r8.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.zip.ZipFormatException -> L3d
            byte[] r2 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r7, r0, r2)     // Catch: com.android.apksig.zip.ZipFormatException -> L3d
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = com.android.apksig.internal.apk.ContentDigestAlgorithm.SHA256     // Catch: com.android.apksig.zip.ZipFormatException -> L3d
            byte[] r4 = com.android.apksig.apk.ApkUtils.computeSha256DigestBytes(r2)     // Catch: com.android.apksig.zip.ZipFormatException -> L3d
            r1.put(r3, r4)     // Catch: com.android.apksig.zip.ZipFormatException -> L3d
            return r1
        L3d:
            r2 = move-exception
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r4 = "Failed to read APK"
            r3.<init>(r4, r2)
            throw r3
    }

    private com.android.apksig.internal.apk.ApkSigningBlockUtils.Result getApkContentDigests(com.android.apksig.util.DataSource r17, com.android.apksig.apk.ApkUtils.ZipSections r18, java.util.Set<java.lang.Integer> r19, java.util.Map<java.lang.Integer, java.lang.String> r20, java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r21, int r22, int r23) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            r16 = this;
            r1 = r22
            r2 = 0
            r0 = 3
            r3 = 2
            if (r1 == r3) goto La
            if (r1 == r0) goto La
            return r2
        La:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r4 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
            r4.<init>(r1)
            if (r1 != r0) goto L15
            r0 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            goto L18
        L15:
            r0 = 1896449818(0x7109871a, float:6.810044E29)
        L18:
            r12 = r17
            r13 = r18
            com.android.apksig.internal.apk.SignatureInfo r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r12, r13, r0, r4)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L9b
            r0 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r22)
            r14 = r19
            r14.add(r2)
            java.util.HashSet r2 = new java.util.HashSet
            r5 = 1
            r2.<init>(r5)
            if (r1 != r3) goto L46
            java.nio.ByteBuffer r5 = r0.signatureBlock
            r3 = r16
            int r10 = r3.mMaxSdkVersion
            r6 = r2
            r7 = r20
            r8 = r19
            r9 = r23
            r11 = r4
            com.android.apksig.internal.apk.v2.V2SchemeVerifier.parseSigners(r5, r6, r7, r8, r9, r10, r11)
            goto L4d
        L46:
            r3 = r16
            java.nio.ByteBuffer r5 = r0.signatureBlock
            com.android.apksig.internal.apk.v3.V3SchemeVerifier.parseSigners(r5, r2, r4)
        L4d:
            java.util.EnumMap r5 = new java.util.EnumMap
            java.lang.Class<com.android.apksig.internal.apk.ContentDigestAlgorithm> r6 = com.android.apksig.internal.apk.ContentDigestAlgorithm.class
            r5.<init>(r6)
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r6 = r4.signers
            java.util.Iterator r6 = r6.iterator()
        L5a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L91
            java.lang.Object r7 = r6.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r7 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r7
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r8 = r7.contentDigests
            java.util.Iterator r8 = r8.iterator()
        L6c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L90
            java.lang.Object r9 = r8.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r9 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r9
            int r10 = r9.getSignatureAlgorithmId()
            com.android.apksig.internal.apk.SignatureAlgorithm r10 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r10)
            if (r10 != 0) goto L84
            goto L6c
        L84:
            com.android.apksig.internal.apk.ContentDigestAlgorithm r11 = r10.getContentDigestAlgorithm()
            byte[] r15 = r9.getValue()
            r5.put(r11, r15)
            goto L6c
        L90:
            goto L5a
        L91:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r22)
            r7 = r21
            r7.put(r6, r5)
            return r4
        L9b:
            r0 = move-exception
            r3 = r16
            r14 = r19
            r7 = r21
            r5 = r0
            r0 = r5
            return r2
    }

    private static java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> getApkContentDigestsFromSigningSchemeResult(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r4) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r1 = r4.signers
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r3 = r2.contentDigests
            collectApkContentDigests(r3, r0)
            goto Lb
        L1d:
            return r0
    }

    private static int getMinimumSignatureSchemeVersionForTargetSdk(int r1) {
            r0 = 30
            if (r1 < r0) goto L6
            r0 = 2
            return r0
        L6:
            r0 = 1
            return r0
    }

    private static java.util.Map<java.lang.Integer, java.lang.String> getSupportedSchemeNames(int r4) {
            r0 = 28
            if (r4 < r0) goto L7
            java.util.Map<java.lang.Integer, java.lang.String> r0 = com.android.apksig.ApkVerifier.SUPPORTED_APK_SIG_SCHEME_NAMES
            goto L2a
        L7:
            r0 = 24
            if (r4 < r0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 1
            r0.<init>(r1)
            r1 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.util.Map<java.lang.Integer, java.lang.String> r3 = com.android.apksig.ApkVerifier.SUPPORTED_APK_SIG_SCHEME_NAMES
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r3.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.put(r2, r1)
            goto L2a
        L26:
            java.util.Map r0 = java.util.Collections.emptyMap()
        L2a:
            return r0
    }

    static /* synthetic */ int lambda$verify$0(com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r1) {
            int r0 = r1.minSdkVersion
            return r0
    }

    private static java.util.Map<java.lang.Integer, java.lang.String> loadSupportedApkSigSchemeNames() {
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 2
            r0.<init>(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "APK Signature Scheme v2"
            r0.put(r1, r2)
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "APK Signature Scheme v3"
            r0.put(r1, r2)
            return r0
    }

    private static com.android.apksig.ApkVerifier.Result mergeSourceStampResult(com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus r1, com.android.apksig.ApkVerifier.Result r2) {
            com.android.apksig.ApkVerifier$Result$SourceStampInfo r0 = new com.android.apksig.ApkVerifier$Result$SourceStampInfo
            r0.<init>(r1)
            com.android.apksig.ApkVerifier.Result.access$1202(r2, r0)
            return r2
    }

    private static byte[] pickBestDigestForV4(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> r2) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            collectApkContentDigests(r2, r0)
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.pickBestDigestForV4(r0)
            return r1
    }

    private com.android.apksig.ApkVerifier.Result verify(com.android.apksig.util.DataSource r24) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
            r23 = this;
            r1 = r23
            r9 = r24
            int r10 = r1.mMaxSdkVersion
            com.android.apksig.apk.ApkUtils$ZipSections r0 = com.android.apksig.apk.ApkUtils.findZipSections(r24)     // Catch: com.android.apksig.zip.ZipFormatException -> L5f2
            r11 = r0
            r12 = 0
            int r13 = r1.verifyAndGetMinSdkVersion(r9, r11)
            com.android.apksig.ApkVerifier$Result r0 = new com.android.apksig.ApkVerifier$Result
            r0.<init>()
            r14 = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r15 = r0
            java.util.Map r16 = getSupportedSchemeNames(r10)
            java.util.HashSet r0 = new java.util.HashSet
            r8 = 2
            r0.<init>(r8)
            r7 = r0
            r6 = 24
            r5 = 0
            if (r10 < r6) goto L16b
            com.android.apksig.util.RunnablesExecutor r4 = com.android.apksig.util.RunnablesExecutor.SINGLE_THREADED
            r2 = 0
            r3 = 31
            r8 = 33
            if (r10 < r8) goto L8c
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = new com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            int r6 = java.lang.Math.max(r13, r8)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            r0.<init>(r9, r11, r6, r10)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setRunnablesExecutor(r4)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            r6 = 462663009(0x1b93ad61, float:2.4431154E-22)
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setBlockId(r6)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            com.android.apksig.internal.apk.v3.V3SchemeVerifier r0 = r0.build()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = r0.verify()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            r7.add(r6)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r6 = r0.signers     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.util.stream.Stream r6 = r6.stream()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            com.android.apksig.ApkVerifier$$ExternalSyntheticLambda0 r8 = new com.android.apksig.ApkVerifier$$ExternalSyntheticLambda0     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            r8.<init>()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.util.stream.IntStream r6 = r6.mapToInt(r8)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.util.OptionalInt r6 = r6.min()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            int r6 = r6.orElse(r5)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            r2 = r6
            com.android.apksig.ApkVerifier.Result.access$000(r14, r0)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            java.util.Map r8 = getApkContentDigestsFromSigningSchemeResult(r0)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            r15.put(r6, r8)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L82
            goto L83
        L82:
            r0 = move-exception
        L83:
            boolean r0 = r14.containsErrors()
            if (r0 == 0) goto L8a
            return r14
        L8a:
            r8 = r2
            goto L8d
        L8c:
            r8 = r2
        L8d:
            r2 = 28
            r6 = 33
            if (r13 < r6) goto L99
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lf1
        L99:
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = new com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            int r6 = java.lang.Math.max(r13, r2)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            r0.<init>(r9, r11, r6, r10)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setRunnablesExecutor(r4)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            r6 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.v3.V3SchemeVerifier$Builder r0 = r0.setBlockId(r6)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            if (r8 <= 0) goto Lb2
            r0.setRotationMinSdkVersion(r8)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
        Lb2:
            com.android.apksig.internal.apk.v3.V3SchemeVerifier r6 = r0.build()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r6 = r6.verify()     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            r19 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r19)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            r7.add(r2)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            com.android.apksig.ApkVerifier.Result.access$000(r14, r6)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r19)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            java.util.Map r5 = getApkContentDigestsFromSigningSchemeResult(r6)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            r15.put(r2, r5)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> Ld4
            r5 = 0
            goto Lea
        Ld4:
            r0 = move-exception
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            boolean r2 = r7.contains(r2)
            if (r2 == 0) goto Le9
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V31_BLOCK_FOUND_WITHOUT_V3_BLOCK
            r5 = 0
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r14.addError(r2, r3)
            goto Lea
        Le9:
            r5 = 0
        Lea:
            boolean r0 = r14.containsErrors()
            if (r0 == 0) goto Lf1
            return r14
        Lf1:
            r2 = 28
            if (r13 < r2) goto L106
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lfc
            goto L106
        Lfc:
            r18 = r4
            r20 = r8
            r19 = r13
            r17 = 2
            r13 = r7
            goto L14e
        L106:
            r6 = 24
            int r0 = java.lang.Math.max(r13, r6)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13d
            r2 = r4
            r3 = r24
            r18 = r4
            r4 = r11
            r5 = r16
            r6 = r7
            r19 = r13
            r13 = r7
            r7 = r0
            r20 = r8
            r17 = 2
            r8 = r10
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = com.android.apksig.internal.apk.v2.V2SchemeVerifier.verify(r2, r3, r4, r5, r6, r7, r8)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            r13.add(r2)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            com.android.apksig.ApkVerifier.Result.access$000(r14, r0)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            java.util.Map r3 = getApkContentDigestsFromSigningSchemeResult(r0)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            r15.put(r2, r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L13b
            goto L147
        L13b:
            r0 = move-exception
            goto L147
        L13d:
            r0 = move-exception
            r18 = r4
            r20 = r8
            r19 = r13
            r17 = 2
            r13 = r7
        L147:
            boolean r0 = r14.containsErrors()
            if (r0 == 0) goto L14e
            return r14
        L14e:
            java.io.File r0 = r1.mV4SignatureFile
            if (r0 == 0) goto L170
            java.io.File r0 = r1.mV4SignatureFile
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = com.android.apksig.internal.apk.v4.V4SchemeVerifier.verify(r9, r0)
            r2 = 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r13.add(r2)
            com.android.apksig.ApkVerifier.Result.access$000(r14, r0)
            boolean r2 = r14.containsErrors()
            if (r2 == 0) goto L170
            return r14
        L16b:
            r17 = r8
            r19 = r13
            r13 = r7
        L170:
            r0 = 26
            r8 = 1
            if (r10 < r0) goto L199
            if (r12 != 0) goto L17b
            java.nio.ByteBuffer r12 = getAndroidManifestFromApk(r9, r11)
        L17b:
            java.nio.ByteBuffer r0 = r12.slice()
            int r0 = com.android.apksig.apk.ApkUtils.getTargetSandboxVersionFromBinaryAndroidManifest(r0)
            if (r0 <= r8) goto L199
            boolean r2 = r13.isEmpty()
            if (r2 == 0) goto L199
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.NO_SIG_FOR_TARGET_SANDBOX_VERSION
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r14.addError(r2, r3)
        L199:
            java.util.List r7 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.parseZipCentralDirectory(r9, r11)
            r6 = r19
            r2 = 24
            if (r6 < r2) goto L1ae
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L1ab
            goto L1ae
        L1ab:
            r19 = r6
            goto L1cf
        L1ae:
            r2 = r24
            r3 = r11
            r4 = r16
            r5 = r13
            r19 = r6
            r22 = r7
            r7 = r10
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.verify(r2, r3, r4, r5, r6, r7)
            com.android.apksig.ApkVerifier.Result.access$100(r14, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r7 = r22
            java.util.Map r3 = getApkContentDigestFromV1SigningScheme(r7, r9, r11)
            r15.put(r2, r3)
        L1cf:
            boolean r0 = r14.containsErrors()
            if (r0 == 0) goto L1d6
            return r14
        L1d6:
            r0 = 0
            java.util.Iterator r2 = r7.iterator()     // Catch: com.android.apksig.zip.ZipFormatException -> L239 com.android.apksig.internal.apk.SignatureNotFoundException -> L244
        L1db:
            boolean r3 = r2.hasNext()     // Catch: com.android.apksig.zip.ZipFormatException -> L239 com.android.apksig.internal.apk.SignatureNotFoundException -> L244
            if (r3 == 0) goto L1fe
            java.lang.Object r3 = r2.next()     // Catch: com.android.apksig.zip.ZipFormatException -> L1f6 com.android.apksig.internal.apk.SignatureNotFoundException -> L1fa
            com.android.apksig.internal.zip.CentralDirectoryRecord r3 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r3     // Catch: com.android.apksig.zip.ZipFormatException -> L1f6 com.android.apksig.internal.apk.SignatureNotFoundException -> L1fa
            java.lang.String r4 = "stamp-cert-sha256"
            java.lang.String r5 = r3.getName()     // Catch: com.android.apksig.zip.ZipFormatException -> L1f6 com.android.apksig.internal.apk.SignatureNotFoundException -> L1fa
            boolean r4 = r4.equals(r5)     // Catch: com.android.apksig.zip.ZipFormatException -> L1f6 com.android.apksig.internal.apk.SignatureNotFoundException -> L1fa
            if (r4 == 0) goto L1f5
            r0 = r3
            goto L1fe
        L1f5:
            goto L1db
        L1f6:
            r0 = move-exception
            r18 = r7
            goto L23c
        L1fa:
            r0 = move-exception
            r18 = r7
            goto L247
        L1fe:
            if (r0 == 0) goto L235
        L201:
            long r2 = r11.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.zip.ZipFormatException -> L239 com.android.apksig.internal.apk.SignatureNotFoundException -> L244
            byte[] r4 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r9, r0, r2)     // Catch: com.android.apksig.zip.ZipFormatException -> L239 com.android.apksig.internal.apk.SignatureNotFoundException -> L244
            r2 = 30
            r6 = r19
            int r18 = java.lang.Math.max(r6, r2)     // Catch: com.android.apksig.zip.ZipFormatException -> L229 com.android.apksig.internal.apk.SignatureNotFoundException -> L22f
            r2 = r24
            r3 = r11
            r5 = r15
            r19 = r6
            r6 = r18
            r18 = r7
            r7 = r10
            com.android.apksig.internal.apk.ApkSigResult r2 = com.android.apksig.internal.apk.stamp.V2SourceStampVerifier.verify(r2, r3, r4, r5, r6, r7)     // Catch: com.android.apksig.zip.ZipFormatException -> L225 com.android.apksig.internal.apk.SignatureNotFoundException -> L227
            com.android.apksig.ApkVerifier.Result.access$200(r14, r2)     // Catch: com.android.apksig.zip.ZipFormatException -> L225 com.android.apksig.internal.apk.SignatureNotFoundException -> L227
            goto L237
        L225:
            r0 = move-exception
            goto L23c
        L227:
            r0 = move-exception
            goto L247
        L229:
            r0 = move-exception
            r19 = r6
            r18 = r7
            goto L23c
        L22f:
            r0 = move-exception
            r19 = r6
            r18 = r7
            goto L247
        L235:
            r18 = r7
        L237:
            r3 = 0
            goto L250
        L239:
            r0 = move-exception
            r18 = r7
        L23c:
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r3 = "Failed to read APK"
            r2.<init>(r3, r0)
            throw r2
        L244:
            r0 = move-exception
            r18 = r7
        L247:
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIG_MISSING
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r14.addWarning(r2, r4)
        L250:
            boolean r0 = r14.containsErrors()
            if (r0 == 0) goto L257
            return r14
        L257:
            boolean r0 = r14.isVerifiedUsingV1Scheme()
            if (r0 == 0) goto L369
            boolean r0 = r14.isVerifiedUsingV2Scheme()
            if (r0 == 0) goto L369
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r2 = r14.getV1SchemeSigners()
            r0.<init>(r2)
            r2 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r4 = r14.getV2SchemeSigners()
            r0.<init>(r4)
            r4 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6 = r0
            java.util.Iterator r0 = r2.iterator()
        L287:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L2d0
            java.lang.Object r7 = r0.next()
            com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r7 = (com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo) r7
            com.android.apksig.ApkVerifier$ByteArray r3 = new com.android.apksig.ApkVerifier$ByteArray     // Catch: java.security.cert.CertificateEncodingException -> L2ac
            java.security.cert.X509Certificate r21 = r7.getCertificate()     // Catch: java.security.cert.CertificateEncodingException -> L2ac
            byte[] r8 = r21.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L2ac
            r21 = r0
            r0 = 0
            r3.<init>(r8, r0)     // Catch: java.security.cert.CertificateEncodingException -> L2ac
            r5.add(r3)     // Catch: java.security.cert.CertificateEncodingException -> L2ac
            r0 = r21
            r3 = 0
            r8 = 1
            goto L287
        L2ac:
            r0 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r1 = "Failed to encode JAR signer "
            java.lang.StringBuilder r1 = r8.append(r1)
            java.lang.String r8 = r7.getName()
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r8 = " certs"
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r3.<init>(r1, r0)
            throw r3
        L2d0:
            java.util.Iterator r0 = r4.iterator()
        L2d4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L317
            java.lang.Object r1 = r0.next()
            com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r1 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r1
            com.android.apksig.ApkVerifier$ByteArray r3 = new com.android.apksig.ApkVerifier$ByteArray     // Catch: java.security.cert.CertificateEncodingException -> L2f3
            java.security.cert.X509Certificate r7 = r1.getCertificate()     // Catch: java.security.cert.CertificateEncodingException -> L2f3
            byte[] r7 = r7.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L2f3
            r8 = 0
            r3.<init>(r7, r8)     // Catch: java.security.cert.CertificateEncodingException -> L2f3
            r6.add(r3)     // Catch: java.security.cert.CertificateEncodingException -> L2f3
            goto L2d4
        L2f3:
            r0 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Failed to encode APK Signature Scheme v2 signer (index: "
            java.lang.StringBuilder r7 = r7.append(r8)
            int r8 = r1.getIndex()
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = ") certs"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r3.<init>(r7, r0)
            throw r3
        L317:
            r0 = 0
        L318:
            int r1 = r5.size()
            if (r0 >= r1) goto L340
            java.lang.Object r1 = r5.get(r0)
            com.android.apksig.ApkVerifier$ByteArray r1 = (com.android.apksig.ApkVerifier.ByteArray) r1
            boolean r3 = r6.contains(r1)
            if (r3 != 0) goto L33b
            java.lang.Object r3 = r2.get(r0)
            com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r3 = (com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo) r3
            com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MISSING
            r21 = r1
            r8 = 0
            java.lang.Object[] r1 = new java.lang.Object[r8]
            com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo.access$400(r3, r7, r1)
            goto L340
        L33b:
            r21 = r1
            int r0 = r0 + 1
            goto L318
        L340:
            r0 = 0
        L341:
            int r1 = r6.size()
            if (r0 >= r1) goto L369
            java.lang.Object r1 = r6.get(r0)
            com.android.apksig.ApkVerifier$ByteArray r1 = (com.android.apksig.ApkVerifier.ByteArray) r1
            boolean r3 = r5.contains(r1)
            if (r3 != 0) goto L364
            java.lang.Object r3 = r4.get(r0)
            com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r3 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r3
            com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING
            r21 = r1
            r8 = 0
            java.lang.Object[] r1 = new java.lang.Object[r8]
            com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo.access$500(r3, r7, r1)
            goto L369
        L364:
            r21 = r1
            int r0 = r0 + 1
            goto L341
        L369:
            boolean r0 = r14.isVerifiedUsingV3Scheme()
            if (r0 == 0) goto L436
            boolean r0 = r14.isVerifiedUsingV1Scheme()
            if (r0 != 0) goto L37b
            boolean r0 = r14.isVerifiedUsingV2Scheme()
            if (r0 == 0) goto L436
        L37b:
            com.android.apksig.SigningCertificateLineage r1 = r14.getSigningCertificateLineage()
            boolean r0 = r14.isVerifiedUsingV1Scheme()
            if (r0 == 0) goto L3ad
            java.util.List r0 = r14.getV1SchemeSigners()
            int r2 = r0.size()
            r3 = 1
            if (r2 == r3) goto L399
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_PAST_SIGNERS
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r14.addError(r2, r4)
            goto L39a
        L399:
            r3 = 0
        L39a:
            java.lang.Object r2 = r0.get(r3)
            com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo) r2
            java.util.List r2 = com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo.access$600(r2)
            java.lang.Object r2 = r2.get(r3)
            r0 = r2
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            r2 = r0
            goto L3d0
        L3ad:
            r3 = 0
            java.util.List r0 = r14.getV2SchemeSigners()
            int r2 = r0.size()
            r4 = 1
            if (r2 == r4) goto L3c0
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_PAST_SIGNERS
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r14.addError(r2, r4)
        L3c0:
            java.lang.Object r2 = r0.get(r3)
            com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r2
            java.util.List r2 = com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo.access$700(r2)
            java.lang.Object r2 = r2.get(r3)
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
        L3d0:
            if (r1 != 0) goto L418
            java.util.List r3 = r14.getV3SchemeSigners()
            int r0 = r3.size()
            r4 = 1
            if (r0 == r4) goto L3e6
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_MULTIPLE_SIGNERS
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r14.addError(r0, r5)
            goto L3e7
        L3e6:
            r4 = 0
        L3e7:
            byte[] r0 = r2.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L40f
            java.lang.Object r5 = r3.get(r4)     // Catch: java.security.cert.CertificateEncodingException -> L40f
            com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r5 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r5     // Catch: java.security.cert.CertificateEncodingException -> L40f
            java.util.List r5 = com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo.access$800(r5)     // Catch: java.security.cert.CertificateEncodingException -> L40f
            java.lang.Object r5 = r5.get(r4)     // Catch: java.security.cert.CertificateEncodingException -> L40f
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5     // Catch: java.security.cert.CertificateEncodingException -> L40f
            byte[] r4 = r5.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L40f
            boolean r0 = java.util.Arrays.equals(r0, r4)     // Catch: java.security.cert.CertificateEncodingException -> L40f
            if (r0 != 0) goto L40d
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_PAST_SIGNERS_MISMATCH     // Catch: java.security.cert.CertificateEncodingException -> L40f
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: java.security.cert.CertificateEncodingException -> L40f
            r14.addError(r0, r5)     // Catch: java.security.cert.CertificateEncodingException -> L40f
        L40d:
            goto L436
        L40f:
            r0 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "Failed to encode APK Signature Scheme v3 signer cert"
            r4.<init>(r5, r0)
            throw r4
        L418:
            com.android.apksig.SigningCertificateLineage r0 = r1.getSubLineage(r2)     // Catch: java.lang.IllegalArgumentException -> L42d
            r1 = r0
            int r0 = r1.size()     // Catch: java.lang.IllegalArgumentException -> L42d
            r3 = 1
            if (r0 == r3) goto L42c
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V3_SIG_PAST_SIGNERS_MISMATCH     // Catch: java.lang.IllegalArgumentException -> L42d
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.IllegalArgumentException -> L42d
            r14.addError(r0, r4)     // Catch: java.lang.IllegalArgumentException -> L42d
        L42c:
            goto L436
        L42d:
            r0 = move-exception
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V3_SIG_PAST_SIGNERS_MISMATCH
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r14.addError(r3, r5)
        L436:
            boolean r0 = r14.isVerifiedUsingV4Scheme()
            if (r0 == 0) goto L515
            java.util.List r0 = r14.getV4SchemeSigners()
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo r2 = (com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo) r2
            java.util.List r2 = r2.getContentDigests()
            int r3 = r2.size()
            r4 = 1
            if (r3 == r4) goto L45a
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_DIGESTS_MISMATCH
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r14.addError(r3, r4)
        L45a:
            java.lang.Object r3 = r2.get(r1)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r3 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r3
            byte[] r1 = r3.getValue()
            boolean r3 = r14.isVerifiedUsingV3Scheme()
            if (r3 == 0) goto L4af
            boolean r3 = r14.isVerifiedUsingV31Scheme()
            if (r3 == 0) goto L473
            r8 = r17
            goto L474
        L473:
            r8 = 1
        L474:
            r3 = r8
            int r4 = r0.size()
            if (r4 == r3) goto L484
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MULTIPLE_SIGNERS
            r5 = 0
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r14.addError(r4, r6)
            goto L485
        L484:
            r5 = 0
        L485:
            java.util.List r4 = r14.getV3SchemeSigners()
            java.lang.Object r5 = r0.get(r5)
            com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo r5 = (com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo) r5
            java.util.List r5 = com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo.access$900(r5)
            checkV4Signer(r4, r5, r1, r14)
            boolean r4 = r14.isVerifiedUsingV31Scheme()
            if (r4 == 0) goto L4ae
            java.util.List r4 = r14.getV31SchemeSigners()
            r5 = 1
            java.lang.Object r6 = r0.get(r5)
            com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo r6 = (com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo) r6
            java.util.List r5 = com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo.access$900(r6)
            checkV4Signer(r4, r5, r1, r14)
        L4ae:
            goto L515
        L4af:
            boolean r3 = r14.isVerifiedUsingV2Scheme()
            if (r3 == 0) goto L50d
            int r3 = r0.size()
            r4 = 1
            if (r3 == r4) goto L4c4
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MULTIPLE_SIGNERS
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r14.addError(r3, r5)
        L4c4:
            java.util.List r3 = r14.getV2SchemeSigners()
            int r4 = r3.size()
            r5 = 1
            if (r4 == r5) goto L4d8
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MULTIPLE_SIGNERS
            r5 = 0
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r14.addError(r4, r6)
            goto L4d9
        L4d8:
            r5 = 0
        L4d9:
            java.lang.Object r4 = r0.get(r5)
            com.android.apksig.ApkVerifier$Result$V4SchemeSignerInfo r4 = (com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo) r4
            java.util.List r4 = com.android.apksig.ApkVerifier.Result.V4SchemeSignerInfo.access$900(r4)
            java.lang.Object r6 = r3.get(r5)
            com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r6 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r6
            java.util.List r6 = com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo.access$700(r6)
            checkV4Certificate(r4, r6, r14)
            java.lang.Object r4 = r3.get(r5)
            com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r4 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r4
            java.util.List r4 = r4.getContentDigests()
            byte[] r4 = pickBestDigestForV4(r4)
            boolean r6 = java.util.Arrays.equals(r1, r4)
            if (r6 != 0) goto L50c
            com.android.apksig.ApkVerifier$Issue r6 = com.android.apksig.ApkVerifier.Issue.V4_SIG_V2_V3_DIGESTS_MISMATCH
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r14.addError(r6, r5)
        L50c:
            goto L515
        L50d:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "V4 signature must be also verified with V2/V3"
            r3.<init>(r4)
            throw r3
        L515:
            if (r12 != 0) goto L51f
            java.nio.ByteBuffer r0 = getAndroidManifestFromApk(r9, r11)     // Catch: com.android.apksig.apk.ApkFormatException -> L51d
            r12 = r0
            goto L51f
        L51d:
            r0 = move-exception
            goto L520
        L51f:
        L520:
            if (r12 == 0) goto L55d
        L523:
            java.nio.ByteBuffer r0 = r12.slice()
            int r0 = com.android.apksig.apk.ApkUtils.getTargetSdkVersionFromBinaryAndroidManifest(r0)
            int r1 = getMinimumSignatureSchemeVersionForTargetSdk(r0)
            r2 = 1
            if (r1 <= r2) goto L55d
            if (r10 < r0) goto L55d
            switch(r1) {
                case 2: goto L538;
                case 3: goto L53f;
                default: goto L537;
            }
        L537:
            goto L55d
        L538:
            boolean r2 = r14.isVerifiedUsingV2Scheme()
            if (r2 == 0) goto L53f
            goto L55d
        L53f:
            boolean r2 = r14.isVerifiedUsingV3Scheme()
            if (r2 != 0) goto L55d
            boolean r2 = r14.isVerifiedUsingV31Scheme()
            if (r2 == 0) goto L54c
            goto L55d
        L54c:
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.MIN_SIG_SCHEME_FOR_TARGET_SDK_NOT_MET
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            r14.addError(r2, r3)
        L55d:
            boolean r0 = r14.containsErrors()
            if (r0 == 0) goto L564
            return r14
        L564:
            com.android.apksig.ApkVerifier.Result.access$1000(r14)
            boolean r0 = r14.isVerifiedUsingV31Scheme()
            if (r0 == 0) goto L585
            java.util.List r0 = r14.getV31SchemeSigners()
            int r1 = r0.size()
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object r1 = r0.get(r1)
            com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r1 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r1
            java.security.cert.X509Certificate r1 = r1.getCertificate()
            com.android.apksig.ApkVerifier.Result.access$1100(r14, r1)
            goto L5e9
        L585:
            boolean r0 = r14.isVerifiedUsingV3Scheme()
            if (r0 == 0) goto L5a3
            java.util.List r0 = r14.getV3SchemeSigners()
            int r1 = r0.size()
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object r1 = r0.get(r1)
            com.android.apksig.ApkVerifier$Result$V3SchemeSignerInfo r1 = (com.android.apksig.ApkVerifier.Result.V3SchemeSignerInfo) r1
            java.security.cert.X509Certificate r1 = r1.getCertificate()
            com.android.apksig.ApkVerifier.Result.access$1100(r14, r1)
            goto L5e9
        L5a3:
            boolean r0 = r14.isVerifiedUsingV2Scheme()
            if (r0 == 0) goto L5c6
            java.util.List r0 = r14.getV2SchemeSigners()
            java.util.Iterator r0 = r0.iterator()
        L5b1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c5
            java.lang.Object r1 = r0.next()
            com.android.apksig.ApkVerifier$Result$V2SchemeSignerInfo r1 = (com.android.apksig.ApkVerifier.Result.V2SchemeSignerInfo) r1
            java.security.cert.X509Certificate r2 = r1.getCertificate()
            com.android.apksig.ApkVerifier.Result.access$1100(r14, r2)
            goto L5b1
        L5c5:
            goto L5e9
        L5c6:
            boolean r0 = r14.isVerifiedUsingV1Scheme()
            if (r0 == 0) goto L5ea
            java.util.List r0 = r14.getV1SchemeSigners()
            java.util.Iterator r0 = r0.iterator()
        L5d4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5e8
            java.lang.Object r1 = r0.next()
            com.android.apksig.ApkVerifier$Result$V1SchemeSignerInfo r1 = (com.android.apksig.ApkVerifier.Result.V1SchemeSignerInfo) r1
            java.security.cert.X509Certificate r2 = r1.getCertificate()
            com.android.apksig.ApkVerifier.Result.access$1100(r14, r2)
            goto L5d4
        L5e8:
        L5e9:
            return r14
        L5ea:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "APK verified, but has not verified using any of v1, v2 or v3 schemes"
            r0.<init>(r1)
            throw r0
        L5f2:
            r0 = move-exception
            r1 = r0
            r0 = r1
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Malformed APK: not a ZIP archive"
            r1.<init>(r2, r0)
            throw r1
    }

    private int verifyAndGetMinSdkVersion(com.android.apksig.util.DataSource r8, com.android.apksig.apk.ApkUtils.ZipSections r9) throws com.android.apksig.apk.ApkFormatException, java.io.IOException {
            r7 = this;
            java.lang.Integer r0 = r7.mMinSdkVersion
            java.lang.String r1 = ")"
            java.lang.String r2 = ") > maxSdkVersion ("
            if (r0 == 0) goto L6a
            java.lang.Integer r0 = r7.mMinSdkVersion
            int r0 = r0.intValue()
            if (r0 < 0) goto L4f
            java.lang.Integer r0 = r7.mMinSdkVersion
            if (r0 == 0) goto L48
            java.lang.Integer r0 = r7.mMinSdkVersion
            int r0 = r0.intValue()
            int r3 = r7.mMaxSdkVersion
            if (r0 > r3) goto L1f
            goto L48
        L1f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "minSdkVersion ("
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.Integer r4 = r7.mMinSdkVersion
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            int r3 = r7.mMaxSdkVersion
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L48:
            java.lang.Integer r0 = r7.mMinSdkVersion
            int r0 = r0.intValue()
            return r0
        L4f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "minSdkVersion must not be negative: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.Integer r2 = r7.mMinSdkVersion
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L6a:
            r0 = 0
            if (r0 != 0) goto L71
            java.nio.ByteBuffer r0 = getAndroidManifestFromApk(r8, r9)
        L71:
            java.nio.ByteBuffer r3 = r0.slice()
            int r3 = com.android.apksig.apk.ApkUtils.getMinSdkVersionFromBinaryAndroidManifest(r3)
            int r4 = r7.mMaxSdkVersion
            if (r3 > r4) goto L7f
            return r3
        L7f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "minSdkVersion from APK ("
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.StringBuilder r2 = r5.append(r2)
            int r5 = r7.mMaxSdkVersion
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r4.<init>(r1)
            throw r4
    }

    private com.android.apksig.ApkVerifier.Result verifySourceStamp(com.android.apksig.util.DataSource r27, java.lang.String r28) {
            r26 = this;
            r14 = r26
            r15 = r27
            r13 = r28
            r12 = 0
            com.android.apksig.apk.ApkUtils$ZipSections r0 = com.android.apksig.apk.ApkUtils.findZipSections(r27)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r11 = r0
            int r0 = r14.verifyAndGetMinSdkVersion(r15, r11)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r10 = r0
            java.util.List r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.parseZipCentralDirectory(r15, r11)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r9 = r0
            r0 = 0
            java.util.Iterator r1 = r9.iterator()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
        L1c:
            boolean r2 = r1.hasNext()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r2 == 0) goto L38
            java.lang.Object r2 = r1.next()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.internal.zip.CentralDirectoryRecord r2 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r2     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            java.lang.String r3 = "stamp-cert-sha256"
            java.lang.String r4 = r2.getName()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            boolean r3 = r3.equals(r4)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r3 == 0) goto L37
            r0 = r2
            r8 = r0
            goto L39
        L37:
            goto L1c
        L38:
            r8 = r0
        L39:
            if (r8 != 0) goto L62
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L48 com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r0.<init>(r12)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L48 com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r1 = 1845461005(0x6dff800d, float:9.884185E27)
            com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r15, r11, r1, r0)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L48 com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r1 = 1
            goto L4a
        L48:
            r0 = move-exception
            r1 = 0
        L4a:
            if (r1 == 0) goto L57
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_NOT_VERIFIED     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            java.lang.Object[] r3 = new java.lang.Object[r12]     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result r0 = createSourceStampResultWithError(r0, r2, r3)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            return r0
        L57:
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r0 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_MISSING     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            java.lang.Object[] r3 = new java.lang.Object[r12]     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result r0 = createSourceStampResultWithError(r0, r2, r3)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            return r0
        L62:
            long r0 = r11.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            byte[] r17 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r15, r8, r0)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r13 == 0) goto L84
            java.lang.String r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r17)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            boolean r1 = r13.equalsIgnoreCase(r0)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r1 != 0) goto L84
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r1 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.CERT_DIGEST_MISMATCH     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r13}     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result r1 = createSourceStampResultWithError(r1, r2, r3)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            return r1
        L84:
            java.util.HashMap r0 = new java.util.HashMap     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r0.<init>()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            int r1 = r14.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            java.util.Map r5 = getSupportedSchemeNames(r1)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            java.util.HashSet r4 = new java.util.HashSet     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r1 = 2
            r4.<init>(r1)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result r1 = new com.android.apksig.ApkVerifier$Result     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r1.<init>()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r7 = r1
            r16 = 0
            int r1 = r14.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L176 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r6 = 28
            if (r1 < r6) goto Lcd
            r18 = 3
            int r19 = java.lang.Math.max(r10, r6)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r1 = r26
            r2 = r27
            r3 = r11
            r12 = r6
            r6 = r0
            r12 = r7
            r7 = r18
            r22 = r8
            r8 = r19
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r1 = r1.getApkContentDigests(r2, r3, r4, r5, r6, r7, r8)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r1 == 0) goto Ld2
            boolean r2 = r1.containsErrors()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r2 == 0) goto Ld2
            com.android.apksig.ApkVerifier.Result.access$000(r12, r1)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r2 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result r2 = mergeSourceStampResult(r2, r12)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            return r2
        Lcd:
            r12 = r7
            r22 = r8
            r1 = r16
        Ld2:
            r2 = 0
            int r3 = r14.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r8 = 24
            if (r3 < r8) goto L125
            r3 = 28
            if (r10 < r3) goto Lf2
            boolean r3 = r4.isEmpty()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r3 == 0) goto Le4
            goto Lf2
        Le4:
            r21 = r1
            r18 = r2
            r25 = r5
            r23 = r9
            r24 = r10
            r1 = r11
            r2 = r12
            r5 = 0
            goto L132
        Lf2:
            r3 = 2
            int r16 = java.lang.Math.max(r10, r8)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L173 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r6 = r26
            r7 = r27
            r8 = r11
            r23 = r9
            r9 = r4
            r24 = r10
            r10 = r5
            r21 = r1
            r1 = r11
            r11 = r0
            r18 = r2
            r25 = r5
            r2 = r12
            r5 = 0
            r12 = r3
            r13 = r16
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r3 = r6.getApkContentDigests(r7, r8, r9, r10, r11, r12, r13)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r3 == 0) goto L134
            boolean r6 = r3.containsErrors()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r6 == 0) goto L134
            com.android.apksig.ApkVerifier.Result.access$000(r2, r3)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r6 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier$Result r5 = mergeSourceStampResult(r6, r2)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            return r5
        L125:
            r21 = r1
            r18 = r2
            r25 = r5
            r23 = r9
            r24 = r10
            r1 = r11
            r2 = r12
            r5 = 0
        L132:
            r3 = r18
        L134:
            r6 = 1
            r7 = r24
            r8 = 24
            if (r7 < r8) goto L145
            boolean r8 = r4.isEmpty()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r8 == 0) goto L142
            goto L145
        L142:
            r9 = r23
            goto L152
        L145:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r9 = r23
            java.util.Map r10 = getApkContentDigestFromV1SigningScheme(r9, r15, r1)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r0.put(r8, r10)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
        L152:
            int r8 = r14.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            r15 = r27
            r16 = r1
            r18 = r0
            r19 = r7
            r20 = r8
            com.android.apksig.internal.apk.ApkSigResult r8 = com.android.apksig.internal.apk.stamp.V2SourceStampVerifier.verify(r15, r16, r17, r18, r19, r20)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            com.android.apksig.ApkVerifier.Result.access$200(r2, r8)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            boolean r10 = r8.verified     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            if (r10 == 0) goto L16d
            com.android.apksig.ApkVerifier.Result.access$1000(r2)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
            goto L170
        L16d:
            r2.setWarningsAsErrors(r6)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L171 java.security.NoSuchAlgorithmException -> L183 com.android.apksig.zip.ZipFormatException -> L191 java.io.IOException -> L193 com.android.apksig.apk.ApkFormatException -> L195
        L170:
            return r2
        L171:
            r0 = move-exception
            goto L178
        L173:
            r0 = move-exception
            r5 = 0
            goto L178
        L176:
            r0 = move-exception
            r5 = r12
        L178:
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r1 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.STAMP_NOT_VERIFIED
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_SIG_MISSING
            java.lang.Object[] r3 = new java.lang.Object[r5]
            com.android.apksig.ApkVerifier$Result r1 = createSourceStampResultWithError(r1, r2, r3)
            return r1
        L183:
            r0 = move-exception
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r1 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.UNEXPECTED_EXCEPTION
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            com.android.apksig.ApkVerifier$Result r1 = createSourceStampResultWithError(r1, r2, r3)
            return r1
        L191:
            r0 = move-exception
            goto L196
        L193:
            r0 = move-exception
            goto L196
        L195:
            r0 = move-exception
        L196:
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r1 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.MALFORMED_APK
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            com.android.apksig.ApkVerifier$Result r1 = createSourceStampResultWithError(r1, r2, r3)
            return r1
    }

    public com.android.apksig.ApkVerifier.Result verify() throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, java.lang.IllegalStateException {
            r6 = this;
            r0 = 0
            com.android.apksig.util.DataSource r1 = r6.mApkDataSource     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L8
            com.android.apksig.util.DataSource r1 = r6.mApkDataSource     // Catch: java.lang.Throwable -> L34
            goto L22
        L8:
            java.io.File r1 = r6.mApkFile     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L2c
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L34
            java.io.File r2 = r6.mApkFile     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = "r"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L34
            r0 = r1
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L34
            r4 = 0
            com.android.apksig.util.DataSource r2 = com.android.apksig.util.DataSources.asDataSource(r1, r4, r2)     // Catch: java.lang.Throwable -> L34
            r1 = r2
        L22:
            com.android.apksig.ApkVerifier$Result r2 = r6.verify(r1)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L2b
            r0.close()
        L2b:
            return r2
        L2c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L34
            java.lang.String r2 = "APK not provided"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L34
            throw r1     // Catch: java.lang.Throwable -> L34
        L34:
            r1 = move-exception
            if (r0 == 0) goto L3a
            r0.close()
        L3a:
            throw r1
    }

    public com.android.apksig.ApkVerifier.Result verifySourceStamp() {
            r1 = this;
            r0 = 0
            com.android.apksig.ApkVerifier$Result r0 = r1.verifySourceStamp(r0)
            return r0
    }

    public com.android.apksig.ApkVerifier.Result verifySourceStamp(java.lang.String r7) {
            r6 = this;
            r0 = 0
            com.android.apksig.util.DataSource r1 = r6.mApkDataSource     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            if (r1 == 0) goto L8
            com.android.apksig.util.DataSource r1 = r6.mApkDataSource     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            goto L22
        L8:
            java.io.File r1 = r6.mApkFile     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            if (r1 == 0) goto L2e
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            java.io.File r2 = r6.mApkFile     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            java.lang.String r3 = "r"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            r0 = r1
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            r4 = 0
            com.android.apksig.util.DataSource r2 = com.android.apksig.util.DataSources.asDataSource(r1, r4, r2)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            r1 = r2
        L22:
            com.android.apksig.ApkVerifier$Result r2 = r6.verifySourceStamp(r1, r7)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            if (r0 == 0) goto L2d
            r0.close()     // Catch: java.io.IOException -> L2c
            goto L2d
        L2c:
            r3 = move-exception
        L2d:
            return r2
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            java.lang.String r2 = "APK not provided"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
            throw r1     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
        L36:
            r1 = move-exception
            goto L4d
        L38:
            r1 = move-exception
            com.android.apksig.ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus r2 = com.android.apksig.ApkVerifier.Result.SourceStampInfo.SourceStampVerificationStatus.VERIFICATION_ERROR     // Catch: java.lang.Throwable -> L36
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.UNEXPECTED_EXCEPTION     // Catch: java.lang.Throwable -> L36
            java.lang.Object[] r4 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L36
            com.android.apksig.ApkVerifier$Result r2 = createSourceStampResultWithError(r2, r3, r4)     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L4c
            r0.close()     // Catch: java.io.IOException -> L4b
            goto L4c
        L4b:
            r3 = move-exception
        L4c:
            return r2
        L4d:
            if (r0 == 0) goto L54
            r0.close()     // Catch: java.io.IOException -> L53
            goto L54
        L53:
            r2 = move-exception
        L54:
            throw r1
    }
}
