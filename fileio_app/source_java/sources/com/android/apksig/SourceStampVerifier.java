package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SourceStampVerifier {
    private final com.android.apksig.util.DataSource mApkDataSource;
    private final java.io.File mApkFile;
    private final int mMaxSdkVersion;
    private final int mMinSdkVersion;

    /* renamed from: com.android.apksig.SourceStampVerifier$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Builder {
        private final com.android.apksig.util.DataSource mApkDataSource;
        private final java.io.File mApkFile;
        private int mMaxSdkVersion;
        private int mMinSdkVersion;

        public Builder(com.android.apksig.util.DataSource r3) {
                r2 = this;
                r2.<init>()
                r0 = 1
                r2.mMinSdkVersion = r0
                r0 = 2147483647(0x7fffffff, float:NaN)
                r2.mMaxSdkVersion = r0
                if (r3 == 0) goto L13
                r2.mApkDataSource = r3
                r0 = 0
                r2.mApkFile = r0
                return
            L13:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "apk == null"
                r0.<init>(r1)
                throw r0
        }

        public Builder(java.io.File r3) {
                r2 = this;
                r2.<init>()
                r0 = 1
                r2.mMinSdkVersion = r0
                r0 = 2147483647(0x7fffffff, float:NaN)
                r2.mMaxSdkVersion = r0
                if (r3 == 0) goto L13
                r2.mApkFile = r3
                r0 = 0
                r2.mApkDataSource = r0
                return
            L13:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "apk == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.SourceStampVerifier build() {
                r7 = this;
                com.android.apksig.SourceStampVerifier r6 = new com.android.apksig.SourceStampVerifier
                java.io.File r1 = r7.mApkFile
                com.android.apksig.util.DataSource r2 = r7.mApkDataSource
                int r3 = r7.mMinSdkVersion
                int r4 = r7.mMaxSdkVersion
                r5 = 0
                r0 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
        }

        public com.android.apksig.SourceStampVerifier.Builder setMaxCheckedPlatformVersion(int r1) {
                r0 = this;
                r0.mMaxSdkVersion = r1
                return r0
        }

        public com.android.apksig.SourceStampVerifier.Builder setMinCheckedPlatformVersion(int r1) {
                r0 = this;
                r0.mMinSdkVersion = r1
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Result {
        private final java.util.List<java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo>> mAllSchemeSigners;
        private final java.util.List<com.android.apksig.ApkVerificationIssue> mErrors;
        private com.android.apksig.SourceStampVerifier.Result.SourceStampInfo mSourceStampInfo;
        private final java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo> mV1SchemeSigners;
        private final java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo> mV2SchemeSigners;
        private final java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo> mV3SchemeSigners;
        private boolean mVerified;
        private final java.util.List<com.android.apksig.ApkVerificationIssue> mWarnings;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class SignerInfo {
            private final java.util.List<com.android.apksig.ApkVerificationIssue> mErrors;
            private java.security.cert.X509Certificate mSigningCertificate;
            private final java.util.List<com.android.apksig.ApkVerificationIssue> mWarnings;

            public SignerInfo() {
                    r1 = this;
                    r1.<init>()
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.mErrors = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.mWarnings = r0
                    return
            }

            void addVerificationError(int r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mErrors
                    com.android.apksig.ApkVerificationIssue r1 = new com.android.apksig.ApkVerificationIssue
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            void addVerificationWarning(int r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mWarnings
                    com.android.apksig.ApkVerificationIssue r1 = new com.android.apksig.ApkVerificationIssue
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerificationIssue> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
                    return r0
            }

            public java.security.cert.X509Certificate getSigningCertificate() {
                    r1 = this;
                    java.security.cert.X509Certificate r0 = r1.mSigningCertificate
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerificationIssue> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
                    return r0
            }

            void setSigningCertificate(java.security.cert.X509Certificate r1) {
                    r0 = this;
                    r0.mSigningCertificate = r1
                    return
            }
        }

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class SourceStampInfo {
            private static final boolean mWarningsAsErrors = true;
            private final java.util.List<java.security.cert.X509Certificate> mCertificateLineage;
            private final java.util.List<java.security.cert.X509Certificate> mCertificates;
            private final java.util.List<com.android.apksig.ApkVerificationIssue> mErrors;
            private final java.util.List<com.android.apksig.ApkVerificationIssue> mInfoMessages;
            private final long mTimestamp;
            private final java.util.List<com.android.apksig.ApkVerificationIssue> mWarnings;

            private SourceStampInfo(com.android.apksig.internal.apk.ApkSignerInfo r3) {
                    r2 = this;
                    r2.<init>()
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r2.mErrors = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r2.mWarnings = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r2.mInfoMessages = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r3.certs
                    r2.mCertificates = r0
                    java.util.List<java.security.cert.X509Certificate> r0 = r3.certificateLineage
                    r2.mCertificateLineage = r0
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mErrors
                    java.util.List r1 = r3.getErrors()
                    r0.addAll(r1)
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mWarnings
                    java.util.List r1 = r3.getWarnings()
                    r0.addAll(r1)
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mInfoMessages
                    java.util.List r1 = r3.getInfoMessages()
                    r0.addAll(r1)
                    long r0 = r3.timestamp
                    r2.mTimestamp = r0
                    return
            }

            /* synthetic */ SourceStampInfo(com.android.apksig.internal.apk.ApkSignerInfo r1, com.android.apksig.SourceStampVerifier.AnonymousClass1 r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L13
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L11
                    goto L13
                L11:
                    r0 = 0
                    goto L14
                L13:
                    r0 = 1
                L14:
                    return r0
            }

            public boolean containsInfoMessages() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mInfoMessages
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

            public java.util.List<com.android.apksig.ApkVerificationIssue> getErrors() {
                    r2 = this;
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    java.util.List<com.android.apksig.ApkVerificationIssue> r1 = r2.mErrors
                    r0.addAll(r1)
                    java.util.List<com.android.apksig.ApkVerificationIssue> r1 = r2.mWarnings
                    r0.addAll(r1)
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerificationIssue> getInfoMessages() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mInfoMessages
                    return r0
            }

            public long getTimestampEpochSeconds() {
                    r2 = this;
                    long r0 = r2.mTimestamp
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerificationIssue> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
                    return r0
            }
        }

        public Result() {
                r3 = this;
                r3.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.mV1SchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.mV2SchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.mV3SchemeSigners = r0
                r0 = 3
                java.util.List[] r0 = new java.util.List[r0]
                r1 = 0
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r2 = r3.mV1SchemeSigners
                r0[r1] = r2
                r1 = 1
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r2 = r3.mV2SchemeSigners
                r0[r1] = r2
                r1 = 2
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r2 = r3.mV3SchemeSigners
                r0[r1] = r2
                java.util.List r0 = java.util.Arrays.asList(r0)
                r3.mAllSchemeSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.mErrors = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.mWarnings = r0
                return
        }

        static /* synthetic */ void access$000(com.android.apksig.SourceStampVerifier.Result r0, com.android.apksig.internal.apk.ApkSigResult r1) {
                r0.mergeFrom(r1)
                return
        }

        static /* synthetic */ void access$100(com.android.apksig.SourceStampVerifier.Result r0, com.android.apksig.SourceStampVerifier.Result.SignerInfo r1) {
                r0.addV2Signer(r1)
                return
        }

        static /* synthetic */ void access$200(com.android.apksig.SourceStampVerifier.Result r0, com.android.apksig.SourceStampVerifier.Result.SignerInfo r1) {
                r0.addV3Signer(r1)
                return
        }

        static /* synthetic */ void access$300(com.android.apksig.SourceStampVerifier.Result r0, com.android.apksig.SourceStampVerifier.Result.SignerInfo r1) {
                r0.addV1Signer(r1)
                return
        }

        private void addV1Signer(com.android.apksig.SourceStampVerifier.Result.SignerInfo r2) {
                r1 = this;
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r0 = r1.mV1SchemeSigners
                r0.add(r2)
                return
        }

        private void addV2Signer(com.android.apksig.SourceStampVerifier.Result.SignerInfo r2) {
                r1 = this;
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r0 = r1.mV2SchemeSigners
                r0.add(r2)
                return
        }

        private void addV3Signer(com.android.apksig.SourceStampVerifier.Result.SignerInfo r2) {
                r1 = this;
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r0 = r1.mV3SchemeSigners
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
                r3.mVerified = r0
                java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r0 = r4.mSigners
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3d
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r0 = new com.android.apksig.SourceStampVerifier$Result$SourceStampInfo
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

        void addVerificationError(int r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mErrors
                com.android.apksig.ApkVerificationIssue r1 = new com.android.apksig.ApkVerificationIssue
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        void addVerificationWarning(int r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mWarnings
                com.android.apksig.ApkVerificationIssue r1 = new com.android.apksig.ApkVerificationIssue
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        public boolean containsErrors() {
                r6 = this;
                java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r6.mErrors
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto La
                return r1
            La:
                java.util.List<java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo>> r0 = r6.mAllSchemeSigners
                java.util.Iterator r0 = r0.iterator()
            L10:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L35
                java.lang.Object r2 = r0.next()
                java.util.List r2 = (java.util.List) r2
                java.util.Iterator r3 = r2.iterator()
            L20:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L34
                java.lang.Object r4 = r3.next()
                com.android.apksig.SourceStampVerifier$Result$SignerInfo r4 = (com.android.apksig.SourceStampVerifier.Result.SignerInfo) r4
                boolean r5 = r4.containsErrors()
                if (r5 == 0) goto L33
                return r1
            L33:
                goto L20
            L34:
                goto L10
            L35:
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r0 = r6.mSourceStampInfo
                if (r0 == 0) goto L42
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r0 = r6.mSourceStampInfo
                boolean r0 = r0.containsErrors()
                if (r0 == 0) goto L42
                return r1
            L42:
                r0 = 0
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerificationIssue> getAllErrors() {
                r6 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List<com.android.apksig.ApkVerificationIssue> r1 = r6.mErrors
                r0.addAll(r1)
                java.util.List<java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo>> r1 = r6.mAllSchemeSigners
                java.util.Iterator r1 = r1.iterator()
            L10:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L35
                java.lang.Object r2 = r1.next()
                java.util.List r2 = (java.util.List) r2
                java.util.Iterator r3 = r2.iterator()
            L20:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L34
                java.lang.Object r4 = r3.next()
                com.android.apksig.SourceStampVerifier$Result$SignerInfo r4 = (com.android.apksig.SourceStampVerifier.Result.SignerInfo) r4
                java.util.List r5 = r4.getErrors()
                r0.addAll(r5)
                goto L20
            L34:
                goto L10
            L35:
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r1 = r6.mSourceStampInfo
                if (r1 == 0) goto L42
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r1 = r6.mSourceStampInfo
                java.util.List r1 = r1.getErrors()
                r0.addAll(r1)
            L42:
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerificationIssue> getAllWarnings() {
                r6 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List<com.android.apksig.ApkVerificationIssue> r1 = r6.mWarnings
                r0.addAll(r1)
                java.util.List<java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo>> r1 = r6.mAllSchemeSigners
                java.util.Iterator r1 = r1.iterator()
            L10:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L35
                java.lang.Object r2 = r1.next()
                java.util.List r2 = (java.util.List) r2
                java.util.Iterator r3 = r2.iterator()
            L20:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L34
                java.lang.Object r4 = r3.next()
                com.android.apksig.SourceStampVerifier$Result$SignerInfo r4 = (com.android.apksig.SourceStampVerifier.Result.SignerInfo) r4
                java.util.List r5 = r4.getWarnings()
                r0.addAll(r5)
                goto L20
            L34:
                goto L10
            L35:
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r1 = r6.mSourceStampInfo
                if (r1 == 0) goto L42
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r1 = r6.mSourceStampInfo
                java.util.List r1 = r1.getWarnings()
                r0.addAll(r1)
            L42:
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerificationIssue> getErrors() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
                return r0
        }

        public com.android.apksig.SourceStampVerifier.Result.SourceStampInfo getSourceStampInfo() {
                r1 = this;
                com.android.apksig.SourceStampVerifier$Result$SourceStampInfo r0 = r1.mSourceStampInfo
                return r0
        }

        public java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo> getV1SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r0 = r1.mV1SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo> getV2SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r0 = r1.mV2SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.SourceStampVerifier.Result.SignerInfo> getV3SchemeSigners() {
                r1 = this;
                java.util.List<com.android.apksig.SourceStampVerifier$Result$SignerInfo> r0 = r1.mV3SchemeSigners
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerificationIssue> getWarnings() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
                return r0
        }

        public boolean isVerified() {
                r1 = this;
                boolean r0 = r1.mVerified
                return r0
        }
    }

    private SourceStampVerifier(java.io.File r1, com.android.apksig.util.DataSource r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.mApkFile = r1
            r0.mApkDataSource = r2
            r0.mMinSdkVersion = r3
            r0.mMaxSdkVersion = r4
            return
    }

    /* synthetic */ SourceStampVerifier(java.io.File r1, com.android.apksig.util.DataSource r2, int r3, int r4, com.android.apksig.SourceStampVerifier.AnonymousClass1 r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    private static java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> getApkContentDigestFromV1SigningScheme(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r11, com.android.apksig.util.DataSource r12, com.android.apksig.zip.ZipSections r13, com.android.apksig.SourceStampVerifier.Result r14) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            r0 = 0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            java.util.EnumMap r2 = new java.util.EnumMap
            java.lang.Class<com.android.apksig.internal.apk.ContentDigestAlgorithm> r3 = com.android.apksig.internal.apk.ContentDigestAlgorithm.class
            r2.<init>(r3)
            java.util.Iterator r3 = r11.iterator()
        L12:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L55
            java.lang.Object r4 = r3.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r4 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r4
            java.lang.String r5 = r4.getName()
            if (r5 != 0) goto L25
            goto L12
        L25:
            if (r0 != 0) goto L31
            java.lang.String r6 = "META-INF/MANIFEST.MF"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L31
            r0 = r4
            goto L12
        L31:
            java.lang.String r6 = "META-INF/"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L54
            java.lang.String r6 = ".RSA"
            boolean r6 = r5.endsWith(r6)
            if (r6 != 0) goto L51
            java.lang.String r6 = ".DSA"
            boolean r6 = r5.endsWith(r6)
            if (r6 != 0) goto L51
            java.lang.String r6 = ".EC"
            boolean r6 = r5.endsWith(r6)
            if (r6 == 0) goto L54
        L51:
            r1.add(r4)
        L54:
            goto L12
        L55:
            if (r0 != 0) goto L58
            return r2
        L58:
            boolean r3 = r1.isEmpty()
            java.lang.String r4 = "Failed to read APK"
            if (r3 == 0) goto L69
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r5 = 36
            r14.addVerificationWarning(r5, r3)
            goto Lce
        L69:
            java.util.Iterator r3 = r1.iterator()
        L6d:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lce
            java.lang.Object r5 = r3.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r5 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r5
            java.lang.String r6 = "X.509"
            java.security.cert.CertificateFactory r6 = java.security.cert.CertificateFactory.getInstance(r6)     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            long r7 = r13.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            byte[] r7 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r12, r5, r7)     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            java.io.ByteArrayInputStream r8 = new java.io.ByteArrayInputStream     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            r8.<init>(r7)     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            java.util.Collection r8 = r6.generateCertificates(r8)     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            java.util.Iterator r8 = r8.iterator()     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
        L95:
            boolean r9 = r8.hasNext()     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            if (r9 == 0) goto Lb5
            java.lang.Object r9 = r8.next()     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            java.security.cert.Certificate r9 = (java.security.cert.Certificate) r9     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            boolean r10 = r9 instanceof java.security.cert.X509Certificate     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            if (r10 == 0) goto Lb4
            com.android.apksig.SourceStampVerifier$Result$SignerInfo r8 = new com.android.apksig.SourceStampVerifier$Result$SignerInfo     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            r8.<init>()     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            r10 = r9
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            r8.setSigningCertificate(r10)     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            com.android.apksig.SourceStampVerifier.Result.access$300(r14, r8)     // Catch: com.android.apksig.zip.ZipFormatException -> Lb7 java.security.cert.CertificateException -> Lbe
            goto Lb5
        Lb4:
            goto L95
        Lb5:
            goto L6d
        Lb7:
            r3 = move-exception
            com.android.apksig.apk.ApkFormatException r6 = new com.android.apksig.apk.ApkFormatException
            r6.<init>(r4, r3)
            throw r6
        Lbe:
            r3 = move-exception
            java.lang.String r6 = r5.getName()
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r3}
            r7 = 37
            r14.addVerificationWarning(r7, r6)
        Lce:
            long r5 = r13.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.zip.ZipFormatException -> Le1
            byte[] r3 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r12, r0, r5)     // Catch: com.android.apksig.zip.ZipFormatException -> Le1
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.SHA256     // Catch: com.android.apksig.zip.ZipFormatException -> Le1
            byte[] r6 = com.android.apksig.apk.ApkUtilsLite.computeSha256DigestBytes(r3)     // Catch: com.android.apksig.zip.ZipFormatException -> Le1
            r2.put(r5, r6)     // Catch: com.android.apksig.zip.ZipFormatException -> Le1
            return r2
        Le1:
            r3 = move-exception
            com.android.apksig.apk.ApkFormatException r5 = new com.android.apksig.apk.ApkFormatException
            r5.<init>(r4, r3)
            throw r5
    }

    private static void parseSigner(java.nio.ByteBuffer r10, int r11, java.security.cert.CertificateFactory r12, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r13, com.android.apksig.SourceStampVerifier.Result.SignerInfo r14) throws com.android.apksig.apk.ApkFormatException {
            r0 = 2
            r1 = 0
            if (r11 != r0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = r1
        L7:
            java.nio.ByteBuffer r2 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r10)
            java.nio.ByteBuffer r3 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r2)
            java.nio.ByteBuffer r4 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r2)
        L13:
            boolean r5 = r3.hasRemaining()
            if (r5 == 0) goto L46
            java.nio.ByteBuffer r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r3)     // Catch: java.nio.BufferUnderflowException -> L35 com.android.apksig.apk.ApkFormatException -> L37
            int r6 = r5.getInt()     // Catch: java.nio.BufferUnderflowException -> L35 com.android.apksig.apk.ApkFormatException -> L37
            byte[] r7 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r5)     // Catch: java.nio.BufferUnderflowException -> L35 com.android.apksig.apk.ApkFormatException -> L37
            com.android.apksig.internal.apk.SignatureAlgorithm r8 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r6)     // Catch: java.nio.BufferUnderflowException -> L35 com.android.apksig.apk.ApkFormatException -> L37
            if (r8 != 0) goto L2c
            goto L13
        L2c:
            com.android.apksig.internal.apk.ContentDigestAlgorithm r9 = r8.getContentDigestAlgorithm()     // Catch: java.nio.BufferUnderflowException -> L35 com.android.apksig.apk.ApkFormatException -> L37
            r13.put(r9, r7)     // Catch: java.nio.BufferUnderflowException -> L35 com.android.apksig.apk.ApkFormatException -> L37
            goto L13
        L35:
            r5 = move-exception
            goto L38
        L37:
            r5 = move-exception
        L38:
            if (r0 == 0) goto L3e
            r6 = 8
            goto L40
        L3e:
            r6 = 16
        L40:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r14.addVerificationWarning(r6, r1)
            return
        L46:
            boolean r5 = r4.hasRemaining()
            if (r5 == 0) goto L74
            byte[] r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r4)
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> L66
            r6.<init>(r5)     // Catch: java.security.cert.CertificateException -> L66
            java.security.cert.Certificate r6 = r12.generateCertificate(r6)     // Catch: java.security.cert.CertificateException -> L66
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6     // Catch: java.security.cert.CertificateException -> L66
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r7 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate
            r7.<init>(r6, r5)
            r6 = r7
            r14.setSigningCertificate(r6)
            goto L74
        L66:
            r6 = move-exception
            if (r0 == 0) goto L6c
            r7 = 6
            goto L6e
        L6c:
            r7 = 14
        L6e:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r14.addVerificationWarning(r7, r1)
            return
        L74:
            java.security.cert.X509Certificate r5 = r14.getSigningCertificate()
            if (r5 != 0) goto L87
        L7b:
            if (r0 == 0) goto L7f
            r5 = 7
            goto L81
        L7f:
            r5 = 15
        L81:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r14.addVerificationWarning(r5, r1)
            return
        L87:
            return
    }

    public static void parseSigners(java.nio.ByteBuffer r7, int r8, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r9, com.android.apksig.SourceStampVerifier.Result r10) {
            r0 = 1
            r1 = 0
            r2 = 2
            if (r8 != r2) goto L7
            r3 = r0
            goto L8
        L7:
            r3 = r1
        L8:
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r7)     // Catch: com.android.apksig.apk.ApkFormatException -> L5c
            boolean r4 = r0.hasRemaining()
            if (r4 != 0) goto L1e
            if (r3 == 0) goto L16
            goto L18
        L16:
            r2 = 10
        L18:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r10.addVerificationWarning(r2, r1)
            return
        L1e:
            java.lang.String r2 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r2)     // Catch: java.security.cert.CertificateException -> L53
        L25:
            boolean r4 = r0.hasRemaining()
            if (r4 == 0) goto L52
            com.android.apksig.SourceStampVerifier$Result$SignerInfo r4 = new com.android.apksig.SourceStampVerifier$Result$SignerInfo
            r4.<init>()
            if (r3 == 0) goto L36
            com.android.apksig.SourceStampVerifier.Result.access$100(r10, r4)
            goto L39
        L36:
            com.android.apksig.SourceStampVerifier.Result.access$200(r10, r4)
        L39:
            java.nio.ByteBuffer r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r0)     // Catch: java.nio.BufferUnderflowException -> L42 com.android.apksig.apk.ApkFormatException -> L44
            parseSigner(r5, r8, r2, r9, r4)     // Catch: java.nio.BufferUnderflowException -> L42 com.android.apksig.apk.ApkFormatException -> L44
            goto L25
        L42:
            r5 = move-exception
            goto L45
        L44:
            r5 = move-exception
        L45:
            if (r3 == 0) goto L4a
            r6 = 3
            goto L4c
        L4a:
            r6 = 11
        L4c:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r4.addVerificationWarning(r6, r1)
            return
        L52:
            return
        L53:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r4 = "Failed to obtain X.509 CertificateFactory"
            r2.<init>(r4, r1)
            throw r2
        L5c:
            r2 = move-exception
            if (r3 == 0) goto L60
            goto L62
        L60:
            r0 = 9
        L62:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r10.addVerificationWarning(r0, r1)
            return
    }

    private com.android.apksig.SourceStampVerifier.Result verifySourceStamp(com.android.apksig.util.DataSource r14, java.lang.String r15) {
            r13 = this;
            com.android.apksig.SourceStampVerifier$Result r0 = new com.android.apksig.SourceStampVerifier$Result
            r0.<init>()
            r1 = 0
            r2 = 28
            com.android.apksig.zip.ZipSections r3 = com.android.apksig.apk.ApkUtilsLite.findZipSections(r14)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.util.List r4 = com.android.apksig.internal.zip.ZipUtils.parseZipCentralDirectory(r14, r3)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r10 = r4
            r4 = 0
            java.util.Iterator r5 = r10.iterator()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
        L17:
            boolean r6 = r5.hasNext()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r6 == 0) goto L33
            java.lang.Object r6 = r5.next()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            com.android.apksig.internal.zip.CentralDirectoryRecord r6 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r6     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.lang.String r7 = "stamp-cert-sha256"
            java.lang.String r8 = r6.getName()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            boolean r7 = r7.equals(r8)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r7 == 0) goto L32
            r4 = r6
            r11 = r4
            goto L34
        L32:
            goto L17
        L33:
            r11 = r4
        L34:
            r4 = 24
            if (r11 != 0) goto L4e
            r5 = 1845461005(0x6dff800d, float:9.884185E27)
            com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.findSignature(r14, r3, r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L40 java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r5 = 1
            goto L43
        L40:
            r5 = move-exception
            r6 = 0
            r5 = r6
        L43:
            if (r5 == 0) goto L46
            goto L48
        L46:
            r4 = 25
        L48:
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r0.addVerificationError(r4, r6)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            return r0
        L4e:
            long r5 = r3.getZipCentralDirectoryOffset()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            byte[] r6 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r14, r11, r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r15 == 0) goto L6d
            java.lang.String r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.toHex(r6)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            boolean r7 = r15.equalsIgnoreCase(r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r7 != 0) goto L6d
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r15}     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r7 = 23
            r0.addVerificationError(r7, r4)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            return r0
        L6d:
            java.util.HashMap r5 = new java.util.HashMap     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r5.<init>()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r12 = r5
            int r5 = r13.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r5 < r2) goto L99
            r5 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.SignatureInfo r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.findSignature(r14, r3, r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L7f java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            goto L82
        L7f:
            r5 = move-exception
            r7 = 0
            r5 = r7
        L82:
            if (r5 == 0) goto L99
            java.util.EnumMap r7 = new java.util.EnumMap     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.lang.Class<com.android.apksig.internal.apk.ContentDigestAlgorithm> r8 = com.android.apksig.internal.apk.ContentDigestAlgorithm.class
            r7.<init>(r8)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.nio.ByteBuffer r8 = r5.signatureBlock     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r9 = 3
            parseSigners(r8, r9, r7, r0)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r12.put(r8, r7)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
        L99:
            int r5 = r13.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r5 < r4) goto Lc9
            int r5 = r13.mMinSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r5 < r2) goto La7
            boolean r5 = r12.isEmpty()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r5 == 0) goto Lc9
        La7:
            r5 = 1896449818(0x7109871a, float:6.810044E29)
            com.android.apksig.internal.apk.SignatureInfo r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.findSignature(r14, r3, r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Laf java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            goto Lb2
        Laf:
            r5 = move-exception
            r7 = 0
            r5 = r7
        Lb2:
            if (r5 == 0) goto Lc9
            java.util.EnumMap r7 = new java.util.EnumMap     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.lang.Class<com.android.apksig.internal.apk.ContentDigestAlgorithm> r8 = com.android.apksig.internal.apk.ContentDigestAlgorithm.class
            r7.<init>(r8)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.nio.ByteBuffer r8 = r5.signatureBlock     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r9 = 2
            parseSigners(r8, r9, r7, r0)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r12.put(r8, r7)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
        Lc9:
            int r5 = r13.mMinSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r5 < r4) goto Ld3
            boolean r4 = r12.isEmpty()     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            if (r4 == 0) goto Le0
        Ld3:
        Ld4:
            java.util.Map r4 = getApkContentDigestFromV1SigningScheme(r10, r14, r3, r0)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r5 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r12.put(r5, r4)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
        Le0:
            int r8 = r13.mMinSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            int r9 = r13.mMaxSdkVersion     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            r4 = r14
            r5 = r3
            r7 = r12
            com.android.apksig.internal.apk.ApkSigResult r4 = com.android.apksig.internal.apk.stamp.V2SourceStampVerifier.verify(r4, r5, r6, r7, r8, r9)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            com.android.apksig.SourceStampVerifier.Result.access$000(r0, r4)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> Lef java.security.NoSuchAlgorithmException -> Lf8 com.android.apksig.zip.ZipFormatException -> L103 java.io.IOException -> L105 com.android.apksig.apk.ApkFormatException -> L107
            return r0
        Lef:
            r2 = move-exception
            r3 = 30
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.addVerificationError(r3, r1)
            goto L110
        Lf8:
            r1 = move-exception
            r2 = 29
            java.lang.Object[] r3 = new java.lang.Object[]{r1}
            r0.addVerificationError(r2, r3)
            goto L10f
        L103:
            r1 = move-exception
            goto L108
        L105:
            r1 = move-exception
            goto L108
        L107:
            r1 = move-exception
        L108:
            java.lang.Object[] r3 = new java.lang.Object[]{r1}
            r0.addVerificationError(r2, r3)
        L10f:
        L110:
            return r0
    }

    public com.android.apksig.SourceStampVerifier.Result verifySourceStamp() {
            r1 = this;
            r0 = 0
            com.android.apksig.SourceStampVerifier$Result r0 = r1.verifySourceStamp(r0)
            return r0
    }

    public com.android.apksig.SourceStampVerifier.Result verifySourceStamp(java.lang.String r7) {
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
            com.android.apksig.SourceStampVerifier$Result r2 = r6.verifySourceStamp(r1, r7)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38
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
            goto L50
        L38:
            r1 = move-exception
            com.android.apksig.SourceStampVerifier$Result r2 = new com.android.apksig.SourceStampVerifier$Result     // Catch: java.lang.Throwable -> L36
            r2.<init>()     // Catch: java.lang.Throwable -> L36
            java.lang.Object[] r3 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L36
            r4 = 29
            r2.addVerificationError(r4, r3)     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.io.IOException -> L4e
            goto L4f
        L4e:
            r3 = move-exception
        L4f:
            return r2
        L50:
            if (r0 == 0) goto L57
            r0.close()     // Catch: java.io.IOException -> L56
            goto L57
        L56:
            r2 = move-exception
        L57:
            throw r1
    }
}
