package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkSigner {
    private static final short ALIGNMENT_ZIP_EXTRA_DATA_FIELD_HEADER_ID = -9931;
    private static final short ALIGNMENT_ZIP_EXTRA_DATA_FIELD_MIN_SIZE_BYTES = 6;
    private static final short ANDROID_COMMON_PAGE_ALIGNMENT_BYTES = 4096;
    private static final short ANDROID_FILE_ALIGNMENT_BYTES = 4096;
    private static final java.lang.String ANDROID_MANIFEST_ZIP_ENTRY_NAME = "AndroidManifest.xml";
    private final boolean mAlignFileSize;
    private final java.lang.String mCreatedBy;
    private final boolean mDebuggableApkPermitted;
    private final boolean mForceSourceStampOverwrite;
    private final com.android.apksig.util.DataSource mInputApkDataSource;
    private final java.io.File mInputApkFile;
    private final java.lang.Integer mMinSdkVersion;
    private final boolean mOtherSignersSignaturesPreserved;
    private final com.android.apksig.util.DataSink mOutputApkDataSink;
    private final com.android.apksig.util.DataSource mOutputApkDataSource;
    private final java.io.File mOutputApkFile;
    private final java.io.File mOutputV4File;
    private final int mRotationMinSdkVersion;
    private final boolean mRotationTargetsDevRelease;
    private final java.util.List<com.android.apksig.ApkSigner.SignerConfig> mSignerConfigs;
    private final com.android.apksig.ApkSignerEngine mSignerEngine;
    private final com.android.apksig.SigningCertificateLineage mSigningCertificateLineage;
    private final com.android.apksig.ApkSigner.SignerConfig mSourceStampSignerConfig;
    private final com.android.apksig.SigningCertificateLineage mSourceStampSigningCertificateLineage;
    private final boolean mSourceStampTimestampEnabled;
    private final boolean mV1SigningEnabled;
    private final boolean mV2SigningEnabled;
    private final boolean mV3SigningEnabled;
    private final boolean mV4ErrorReportingEnabled;
    private final boolean mV4SigningEnabled;
    private final boolean mVerityEnabled;

    /* renamed from: com.android.apksig.ApkSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy = null;

        static {
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[] r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.ApkSigner.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy = r0
                int[] r0 = com.android.apksig.ApkSigner.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.ApkSigner.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                int[] r0 = com.android.apksig.ApkSigner.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP     // Catch: java.lang.NoSuchFieldError -> L2f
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
    public static class Builder {
        private boolean mAlignFileSize;
        private java.lang.String mCreatedBy;
        private boolean mDebuggableApkPermitted;
        private boolean mForceSourceStampOverwrite;
        private com.android.apksig.util.DataSource mInputApkDataSource;
        private java.io.File mInputApkFile;
        private java.lang.Integer mMinSdkVersion;
        private boolean mOtherSignersSignaturesPreserved;
        private com.android.apksig.util.DataSink mOutputApkDataSink;
        private com.android.apksig.util.DataSource mOutputApkDataSource;
        private java.io.File mOutputApkFile;
        private java.io.File mOutputV4File;
        private int mRotationMinSdkVersion;
        private boolean mRotationTargetsDevRelease;
        private final java.util.List<com.android.apksig.ApkSigner.SignerConfig> mSignerConfigs;
        private final com.android.apksig.ApkSignerEngine mSignerEngine;
        private com.android.apksig.SigningCertificateLineage mSigningCertificateLineage;
        private com.android.apksig.ApkSigner.SignerConfig mSourceStampSignerConfig;
        private com.android.apksig.SigningCertificateLineage mSourceStampSigningCertificateLineage;
        private boolean mSourceStampTimestampEnabled;
        private boolean mV1SigningEnabled;
        private boolean mV2SigningEnabled;
        private boolean mV3SigningEnabled;
        private boolean mV3SigningExplicitlyDisabled;
        private boolean mV3SigningExplicitlyEnabled;
        private boolean mV4ErrorReportingEnabled;
        private boolean mV4SigningEnabled;
        private boolean mVerityEnabled;

        public Builder(com.android.apksig.ApkSignerEngine r3) {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.mForceSourceStampOverwrite = r0
                r1 = 1
                r2.mSourceStampTimestampEnabled = r1
                r2.mV1SigningEnabled = r1
                r2.mV2SigningEnabled = r1
                r2.mV3SigningEnabled = r1
                r2.mV4SigningEnabled = r0
                r2.mAlignFileSize = r0
                r2.mVerityEnabled = r0
                r2.mV4ErrorReportingEnabled = r0
                r2.mDebuggableApkPermitted = r1
                r1 = 33
                r2.mRotationMinSdkVersion = r1
                r2.mRotationTargetsDevRelease = r0
                r2.mV3SigningExplicitlyDisabled = r0
                r2.mV3SigningExplicitlyEnabled = r0
                if (r3 == 0) goto L2b
                r2.mSignerEngine = r3
                r0 = 0
                r2.mSignerConfigs = r0
                return
            L2b:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "signerEngine == null"
                r0.<init>(r1)
                throw r0
        }

        public Builder(java.util.List<com.android.apksig.ApkSigner.SignerConfig> r4) {
                r3 = this;
                r3.<init>()
                r0 = 0
                r3.mForceSourceStampOverwrite = r0
                r1 = 1
                r3.mSourceStampTimestampEnabled = r1
                r3.mV1SigningEnabled = r1
                r3.mV2SigningEnabled = r1
                r3.mV3SigningEnabled = r1
                r3.mV4SigningEnabled = r0
                r3.mAlignFileSize = r0
                r3.mVerityEnabled = r0
                r3.mV4ErrorReportingEnabled = r0
                r3.mDebuggableApkPermitted = r1
                r2 = 33
                r3.mRotationMinSdkVersion = r2
                r3.mRotationTargetsDevRelease = r0
                r3.mV3SigningExplicitlyDisabled = r0
                r3.mV3SigningExplicitlyEnabled = r0
                boolean r2 = r4.isEmpty()
                if (r2 != 0) goto L3c
                int r2 = r4.size()
                if (r2 <= r1) goto L31
                r3.mV3SigningEnabled = r0
            L31:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r4)
                r3.mSignerConfigs = r0
                r0 = 0
                r3.mSignerEngine = r0
                return
            L3c:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "At least one signer config must be provided"
                r0.<init>(r1)
                throw r0
        }

        private void checkInitializedWithoutEngine() {
                r2 = this;
                com.android.apksig.ApkSignerEngine r0 = r2.mSignerEngine
                if (r0 != 0) goto L5
                return
            L5:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Operation is not available when builder initialized with an engine"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner build() {
                r31 = this;
                r0 = r31
                boolean r1 = r0.mV3SigningExplicitlyDisabled
                if (r1 == 0) goto L13
                boolean r1 = r0.mV3SigningExplicitlyEnabled
                if (r1 != 0) goto Lb
                goto L13
            Lb:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Builder configured to both enable and disable APK Signature Scheme v3 signing"
                r1.<init>(r2)
                throw r1
            L13:
                boolean r1 = r0.mV3SigningExplicitlyDisabled
                r2 = 0
                if (r1 == 0) goto L1a
                r0.mV3SigningEnabled = r2
            L1a:
                boolean r1 = r0.mV3SigningExplicitlyEnabled
                if (r1 == 0) goto L21
                r1 = 1
                r0.mV3SigningEnabled = r1
            L21:
                boolean r1 = r0.mV4SigningEnabled
                if (r1 == 0) goto L3c
                boolean r1 = r0.mV2SigningEnabled
                if (r1 != 0) goto L3c
                boolean r1 = r0.mV3SigningEnabled
                if (r1 != 0) goto L3c
                boolean r1 = r0.mV4ErrorReportingEnabled
                if (r1 != 0) goto L34
                r0.mV4SigningEnabled = r2
                goto L3c
            L34:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "APK Signature Scheme v4 signing requires at least v2 or v3 signing to be enabled"
                r1.<init>(r2)
                throw r1
            L3c:
                com.android.apksig.ApkSigner r1 = new com.android.apksig.ApkSigner
                r3 = r1
                java.util.List<com.android.apksig.ApkSigner$SignerConfig> r4 = r0.mSignerConfigs
                com.android.apksig.ApkSigner$SignerConfig r5 = r0.mSourceStampSignerConfig
                com.android.apksig.SigningCertificateLineage r6 = r0.mSourceStampSigningCertificateLineage
                boolean r7 = r0.mForceSourceStampOverwrite
                boolean r8 = r0.mSourceStampTimestampEnabled
                java.lang.Integer r9 = r0.mMinSdkVersion
                int r10 = r0.mRotationMinSdkVersion
                boolean r11 = r0.mRotationTargetsDevRelease
                boolean r12 = r0.mV1SigningEnabled
                boolean r13 = r0.mV2SigningEnabled
                boolean r14 = r0.mV3SigningEnabled
                boolean r15 = r0.mV4SigningEnabled
                boolean r2 = r0.mAlignFileSize
                r16 = r2
                boolean r2 = r0.mVerityEnabled
                r17 = r2
                boolean r2 = r0.mV4ErrorReportingEnabled
                r18 = r2
                boolean r2 = r0.mDebuggableApkPermitted
                r19 = r2
                boolean r2 = r0.mOtherSignersSignaturesPreserved
                r20 = r2
                java.lang.String r2 = r0.mCreatedBy
                r21 = r2
                com.android.apksig.ApkSignerEngine r2 = r0.mSignerEngine
                r22 = r2
                java.io.File r2 = r0.mInputApkFile
                r23 = r2
                com.android.apksig.util.DataSource r2 = r0.mInputApkDataSource
                r24 = r2
                java.io.File r2 = r0.mOutputApkFile
                r25 = r2
                com.android.apksig.util.DataSink r2 = r0.mOutputApkDataSink
                r26 = r2
                com.android.apksig.util.DataSource r2 = r0.mOutputApkDataSource
                r27 = r2
                java.io.File r2 = r0.mOutputV4File
                r28 = r2
                com.android.apksig.SigningCertificateLineage r2 = r0.mSigningCertificateLineage
                r29 = r2
                r30 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
                return r1
        }

        public com.android.apksig.ApkSigner.Builder setAlignFileSize(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mAlignFileSize = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setCreatedBy(java.lang.String r2) {
                r1 = this;
                r1.checkInitializedWithoutEngine()
                if (r2 == 0) goto L8
                r1.mCreatedBy = r2
                return r1
            L8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>()
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setDebuggableApkPermitted(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mDebuggableApkPermitted = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setForceSourceStampOverwrite(boolean r1) {
                r0 = this;
                r0.mForceSourceStampOverwrite = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setInputApk(com.android.apksig.util.DataSource r3) {
                r2 = this;
                if (r3 == 0) goto L8
                r2.mInputApkDataSource = r3
                r0 = 0
                r2.mInputApkFile = r0
                return r2
            L8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "inputApk == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setInputApk(java.io.File r3) {
                r2 = this;
                if (r3 == 0) goto L8
                r2.mInputApkFile = r3
                r0 = 0
                r2.mInputApkDataSource = r0
                return r2
            L8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "inputApk == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setMinSdkVersion(int r2) {
                r1 = this;
                r1.checkInitializedWithoutEngine()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                r1.mMinSdkVersion = r0
                return r1
        }

        public com.android.apksig.ApkSigner.Builder setMinSdkVersionForRotation(int r2) {
                r1 = this;
                r1.checkInitializedWithoutEngine()
                r0 = 33
                if (r2 >= r0) goto Lc
                r0 = 28
                r1.mRotationMinSdkVersion = r0
                goto Le
            Lc:
                r1.mRotationMinSdkVersion = r2
            Le:
                return r1
        }

        public com.android.apksig.ApkSigner.Builder setOtherSignersSignaturesPreserved(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mOtherSignersSignaturesPreserved = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setOutputApk(com.android.apksig.util.DataSink r3, com.android.apksig.util.DataSource r4) {
                r2 = this;
                if (r3 == 0) goto L14
                if (r4 == 0) goto Lc
                r0 = 0
                r2.mOutputApkFile = r0
                r2.mOutputApkDataSink = r3
                r2.mOutputApkDataSource = r4
                return r2
            Lc:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "outputApkIn == null"
                r0.<init>(r1)
                throw r0
            L14:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "outputApkOut == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setOutputApk(com.android.apksig.util.ReadableDataSink r3) {
                r2 = this;
                if (r3 == 0) goto L7
                com.android.apksig.ApkSigner$Builder r0 = r2.setOutputApk(r3, r3)
                return r0
            L7:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "outputApk == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setOutputApk(java.io.File r3) {
                r2 = this;
                if (r3 == 0) goto La
                r2.mOutputApkFile = r3
                r0 = 0
                r2.mOutputApkDataSink = r0
                r2.mOutputApkDataSource = r0
                return r2
            La:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "outputApk == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setRotationTargetsDevRelease(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mRotationTargetsDevRelease = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setSigningCertificateLineage(com.android.apksig.SigningCertificateLineage r2) {
                r1 = this;
                if (r2 == 0) goto L7
                r0 = 1
                r1.mV3SigningEnabled = r0
                r1.mSigningCertificateLineage = r2
            L7:
                return r1
        }

        public com.android.apksig.ApkSigner.Builder setSourceStampSignerConfig(com.android.apksig.ApkSigner.SignerConfig r1) {
                r0 = this;
                r0.mSourceStampSignerConfig = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setSourceStampSigningCertificateLineage(com.android.apksig.SigningCertificateLineage r1) {
                r0 = this;
                r0.mSourceStampSigningCertificateLineage = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setSourceStampTimestampEnabled(boolean r1) {
                r0 = this;
                r0.mSourceStampTimestampEnabled = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setV1SigningEnabled(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mV1SigningEnabled = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setV2SigningEnabled(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mV2SigningEnabled = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setV3SigningEnabled(boolean r2) {
                r1 = this;
                r1.checkInitializedWithoutEngine()
                r1.mV3SigningEnabled = r2
                r0 = 1
                if (r2 == 0) goto Lb
                r1.mV3SigningExplicitlyEnabled = r0
                goto Ld
            Lb:
                r1.mV3SigningExplicitlyDisabled = r0
            Ld:
                return r1
        }

        public com.android.apksig.ApkSigner.Builder setV4ErrorReportingEnabled(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mV4ErrorReportingEnabled = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setV4SignatureOutputFile(java.io.File r3) {
                r2 = this;
                if (r3 == 0) goto L5
                r2.mOutputV4File = r3
                return r2
            L5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "v4HashRootOutputFile == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.ApkSigner.Builder setV4SigningEnabled(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mV4SigningEnabled = r1
                r0.mV4ErrorReportingEnabled = r1
                return r0
        }

        public com.android.apksig.ApkSigner.Builder setVerityEnabled(boolean r1) {
                r0 = this;
                r0.checkInitializedWithoutEngine()
                r0.mVerityEnabled = r1
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class OutputSizeAndDataOffset {
        public long dataOffsetBytes;
        public long outputBytes;

        public OutputSizeAndDataOffset(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.outputBytes = r1
                r0.dataOffsetBytes = r3
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerConfig {
        private final java.util.List<java.security.cert.X509Certificate> mCertificates;
        private boolean mDeterministicDsaSigning;
        private final java.lang.String mName;
        private final java.security.PrivateKey mPrivateKey;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class Builder {
            private final java.util.List<java.security.cert.X509Certificate> mCertificates;
            private final boolean mDeterministicDsaSigning;
            private final java.lang.String mName;
            private final java.security.PrivateKey mPrivateKey;

            public Builder(java.lang.String r2, java.security.PrivateKey r3, java.util.List<java.security.cert.X509Certificate> r4) {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r2, r3, r4, r0)
                    return
            }

            public Builder(java.lang.String r3, java.security.PrivateKey r4, java.util.List<java.security.cert.X509Certificate> r5, boolean r6) {
                    r2 = this;
                    r2.<init>()
                    boolean r0 = r3.isEmpty()
                    if (r0 != 0) goto L17
                    r2.mName = r3
                    r2.mPrivateKey = r4
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>(r5)
                    r2.mCertificates = r0
                    r2.mDeterministicDsaSigning = r6
                    return
                L17:
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.String r1 = "Empty name"
                    r0.<init>(r1)
                    throw r0
            }

            public com.android.apksig.ApkSigner.SignerConfig build() {
                    r7 = this;
                    com.android.apksig.ApkSigner$SignerConfig r6 = new com.android.apksig.ApkSigner$SignerConfig
                    java.lang.String r1 = r7.mName
                    java.security.PrivateKey r2 = r7.mPrivateKey
                    java.util.List<java.security.cert.X509Certificate> r3 = r7.mCertificates
                    boolean r4 = r7.mDeterministicDsaSigning
                    r5 = 0
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r6
            }
        }

        private SignerConfig(java.lang.String r2, java.security.PrivateKey r3, java.util.List<java.security.cert.X509Certificate> r4, boolean r5) {
                r1 = this;
                r1.<init>()
                r1.mName = r2
                r1.mPrivateKey = r3
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r4)
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.mCertificates = r0
                r1.mDeterministicDsaSigning = r5
                return
        }

        /* synthetic */ SignerConfig(java.lang.String r1, java.security.PrivateKey r2, java.util.List r3, boolean r4, com.android.apksig.ApkSigner.AnonymousClass1 r5) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        public java.util.List<java.security.cert.X509Certificate> getCertificates() {
                r1 = this;
                java.util.List<java.security.cert.X509Certificate> r0 = r1.mCertificates
                return r0
        }

        public boolean getDeterministicDsaSigning() {
                r1 = this;
                boolean r0 = r1.mDeterministicDsaSigning
                return r0
        }

        public java.lang.String getName() {
                r1 = this;
                java.lang.String r0 = r1.mName
                return r0
        }

        public java.security.PrivateKey getPrivateKey() {
                r1 = this;
                java.security.PrivateKey r0 = r1.mPrivateKey
                return r0
        }
    }

    private ApkSigner(java.util.List<com.android.apksig.ApkSigner.SignerConfig> r17, com.android.apksig.ApkSigner.SignerConfig r18, com.android.apksig.SigningCertificateLineage r19, boolean r20, boolean r21, java.lang.Integer r22, int r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, java.lang.String r34, com.android.apksig.ApkSignerEngine r35, java.io.File r36, com.android.apksig.util.DataSource r37, java.io.File r38, com.android.apksig.util.DataSink r39, com.android.apksig.util.DataSource r40, java.io.File r41, com.android.apksig.SigningCertificateLineage r42) {
            r16 = this;
            r0 = r16
            r16.<init>()
            r1 = r17
            r0.mSignerConfigs = r1
            r2 = r18
            r0.mSourceStampSignerConfig = r2
            r3 = r19
            r0.mSourceStampSigningCertificateLineage = r3
            r4 = r20
            r0.mForceSourceStampOverwrite = r4
            r5 = r21
            r0.mSourceStampTimestampEnabled = r5
            r6 = r22
            r0.mMinSdkVersion = r6
            r7 = r23
            r0.mRotationMinSdkVersion = r7
            r8 = r24
            r0.mRotationTargetsDevRelease = r8
            r9 = r25
            r0.mV1SigningEnabled = r9
            r10 = r26
            r0.mV2SigningEnabled = r10
            r11 = r27
            r0.mV3SigningEnabled = r11
            r12 = r28
            r0.mV4SigningEnabled = r12
            r13 = r29
            r0.mAlignFileSize = r13
            r14 = r30
            r0.mVerityEnabled = r14
            r15 = r31
            r0.mV4ErrorReportingEnabled = r15
            r1 = r32
            r0.mDebuggableApkPermitted = r1
            r1 = r33
            r0.mOtherSignersSignaturesPreserved = r1
            r1 = r34
            r0.mCreatedBy = r1
            r1 = r35
            r0.mSignerEngine = r1
            r1 = r36
            r0.mInputApkFile = r1
            r1 = r37
            r0.mInputApkDataSource = r1
            r1 = r38
            r0.mOutputApkFile = r1
            r1 = r39
            r0.mOutputApkDataSink = r1
            r1 = r40
            r0.mOutputApkDataSource = r1
            r1 = r41
            r0.mOutputV4File = r1
            r1 = r42
            r0.mSigningCertificateLineage = r1
            return
    }

    /* synthetic */ ApkSigner(java.util.List r1, com.android.apksig.ApkSigner.SignerConfig r2, com.android.apksig.SigningCertificateLineage r3, boolean r4, boolean r5, java.lang.Integer r6, int r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, java.lang.String r18, com.android.apksig.ApkSignerEngine r19, java.io.File r20, com.android.apksig.util.DataSource r21, java.io.File r22, com.android.apksig.util.DataSink r23, com.android.apksig.util.DataSource r24, java.io.File r25, com.android.apksig.SigningCertificateLineage r26, com.android.apksig.ApkSigner.AnonymousClass1 r27) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
    }

    private static java.nio.ByteBuffer createExtraFieldToAlignData(java.nio.ByteBuffer r7, long r8, int r10) {
            r0 = 1
            if (r10 > r0) goto L4
            return r7
        L4:
            int r0 = r7.remaining()
            int r0 = r0 + 5
            int r0 = r0 + r10
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
        L14:
            int r1 = r7.remaining()
            r2 = -9931(0xffffffffffffd935, float:NaN)
            r3 = 4
            if (r1 < r3) goto L57
            short r1 = r7.getShort()
            int r4 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r7)
            int r5 = r7.remaining()
            if (r4 <= r5) goto L2c
            goto L57
        L2c:
            if (r1 != 0) goto L30
            if (r4 == 0) goto L32
        L30:
            if (r1 != r2) goto L3b
        L32:
            int r2 = r7.position()
            int r2 = r2 + r4
            r7.position(r2)
            goto L14
        L3b:
            int r2 = r7.position()
            int r2 = r2 - r3
            r7.position(r2)
            int r2 = r7.limit()
            int r5 = r7.position()
            int r5 = r5 + r3
            int r5 = r5 + r4
            r7.limit(r5)
            r0.put(r7)
            r7.limit(r2)
            goto L14
        L57:
            int r1 = r0.position()
            long r3 = (long) r1
            long r3 = r3 + r8
            r5 = 6
            long r3 = r3 + r5
            long r5 = (long) r10
            long r5 = r3 % r5
            int r1 = (int) r5
            int r1 = r10 - r1
            int r1 = r1 % r10
            r0.putShort(r2)
            int r2 = r1 + 2
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r0, r2)
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r0, r10)
            int r2 = r0.position()
            int r2 = r2 + r1
            r0.position(r2)
            r0.flip()
            return r0
    }

    private static java.util.List<com.android.apksig.Hints.PatternWithRange> extractPinPatterns(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r6, com.android.apksig.util.DataSource r7) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            java.lang.String r0 = "assets/com.android.hints.pins.txt"
            com.android.apksig.internal.zip.CentralDirectoryRecord r0 = findCdRecord(r6, r0)
            r1 = 0
            if (r0 == 0) goto L39
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1 = r2
            long r2 = r7.size()     // Catch: com.android.apksig.zip.ZipFormatException -> L1f
            byte[] r2 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r7, r0, r2)     // Catch: com.android.apksig.zip.ZipFormatException -> L1f
            java.util.ArrayList r1 = com.android.apksig.Hints.parsePinPatterns(r2)
            goto L39
        L1f:
            r2 = move-exception
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Bad "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L39:
            return r1
    }

    private static com.android.apksig.internal.zip.CentralDirectoryRecord findCdRecord(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r3, java.lang.String r4) {
            java.util.Iterator r0 = r3.iterator()
        L4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r1 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r1
            java.lang.String r2 = r1.getName()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1b
            return r1
        L1b:
            goto L4
        L1c:
            r0 = 0
            return r0
    }

    private static void fulfillInspectInputJarEntryRequest(com.android.apksig.util.DataSource r4, com.android.apksig.internal.zip.LocalFileRecord r5, com.android.apksig.ApkSignerEngine.InspectJarEntryRequest r6) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            com.android.apksig.util.DataSink r0 = r6.getDataSink()     // Catch: com.android.apksig.zip.ZipFormatException -> Lc
            r5.outputUncompressedData(r4, r0)     // Catch: com.android.apksig.zip.ZipFormatException -> Lc
            r6.done()
            return
        Lc:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Malformed ZIP entry: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = r5.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
    }

    static java.nio.ByteBuffer getAndroidManifestFromApk(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r3, com.android.apksig.util.DataSource r4) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, com.android.apksig.zip.ZipFormatException {
            java.lang.String r0 = "AndroidManifest.xml"
            com.android.apksig.internal.zip.CentralDirectoryRecord r0 = findCdRecord(r3, r0)
            if (r0 == 0) goto L17
        La:
            long r1 = r4.size()
            byte[] r1 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r4, r0, r1)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)
            return r1
        L17:
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Missing AndroidManifest.xml"
            r1.<init>(r2)
            throw r1
    }

    private static int getInputJarEntryDataAlignmentMultiple(com.android.apksig.internal.zip.LocalFileRecord r5) {
            boolean r0 = r5.isDataCompressed()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            java.nio.ByteBuffer r0 = r5.getExtra()
            boolean r1 = r0.hasRemaining()
            r2 = 4
            if (r1 == 0) goto L43
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
        L18:
            int r1 = r0.remaining()
            if (r1 < r2) goto L43
            short r1 = r0.getShort()
            int r3 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r0)
            int r4 = r0.remaining()
            if (r3 <= r4) goto L2d
            goto L43
        L2d:
            r4 = -9931(0xffffffffffffd935, float:NaN)
            if (r1 == r4) goto L3a
            int r4 = r0.position()
            int r4 = r4 + r3
            r0.position(r4)
            goto L18
        L3a:
            r4 = 2
            if (r3 >= r4) goto L3e
            goto L43
        L3e:
            int r2 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r0)
            return r2
        L43:
            java.lang.String r1 = r5.getName()
            java.lang.String r3 = ".so"
            boolean r1 = r1.endsWith(r3)
            if (r1 == 0) goto L51
            r2 = 4096(0x1000, float:5.74E-42)
        L51:
            return r2
    }

    private static int getMinSdkVersionFromApk(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r3, com.android.apksig.util.DataSource r4) throws java.io.IOException, com.android.apksig.apk.MinSdkVersionException {
            java.nio.ByteBuffer r0 = getAndroidManifestFromApk(r3, r4)     // Catch: com.android.apksig.apk.ApkFormatException -> La com.android.apksig.zip.ZipFormatException -> Lc
            int r1 = com.android.apksig.apk.ApkUtils.getMinSdkVersionFromBinaryAndroidManifest(r0)
            return r1
        La:
            r0 = move-exception
            goto Ld
        Lc:
            r0 = move-exception
        Ld:
            com.android.apksig.apk.MinSdkVersionException r1 = new com.android.apksig.apk.MinSdkVersionException
            java.lang.String r2 = "Failed to determine APK's minimum supported Android platform version"
            r1.<init>(r2, r0)
            throw r1
    }

    private static java.nio.ByteBuffer getZipCentralDirectory(com.android.apksig.util.DataSource r6, com.android.apksig.apk.ApkUtils.ZipSections r7) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            long r0 = r7.getZipCentralDirectorySizeBytes()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L1a
            long r2 = r7.getZipCentralDirectoryOffset()
            int r4 = (int) r0
            java.nio.ByteBuffer r4 = r6.getByteBuffer(r2, r4)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r5)
            return r4
        L1a:
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ZIP Central Directory too large: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    private static long outputDataToOutputApk(java.lang.String r23, byte[] r24, long r25, java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r27, int r28, int r29, com.android.apksig.util.DataSink r30) throws java.io.IOException {
            r0 = r24
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r24)
            com.android.apksig.internal.zip.ZipUtils$DeflateResult r1 = com.android.apksig.internal.zip.ZipUtils.deflate(r1)
            byte[] r11 = r1.output
            long r14 = r1.inputCrc32
            int r2 = r0.length
            long r8 = (long) r2
            r2 = r23
            r3 = r28
            r4 = r29
            r5 = r11
            r6 = r14
            r10 = r30
            long r2 = com.android.apksig.internal.zip.LocalFileRecord.outputRecordWithDeflateCompressedData(r2, r3, r4, r5, r6, r8, r10)
            int r4 = r11.length
            long r4 = (long) r4
            int r6 = r0.length
            long r6 = (long) r6
            r12 = r23
            r13 = r28
            r8 = r14
            r14 = r29
            r15 = r8
            r17 = r4
            r19 = r6
            r21 = r25
            com.android.apksig.internal.zip.CentralDirectoryRecord r4 = com.android.apksig.internal.zip.CentralDirectoryRecord.createWithDeflateCompressedData(r12, r13, r14, r15, r17, r19, r21)
            r5 = r27
            r5.add(r4)
            return r2
    }

    private static com.android.apksig.ApkSigner.OutputSizeAndDataOffset outputInputJarEntryLfhRecordPreservingDataAlignment(com.android.apksig.util.DataSource r11, com.android.apksig.internal.zip.LocalFileRecord r12, com.android.apksig.util.DataSink r13, long r14) throws java.io.IOException {
            long r0 = r12.getStartOffsetInArchive()
            int r2 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r2 != 0) goto L17
            com.android.apksig.ApkSigner$OutputSizeAndDataOffset r2 = new com.android.apksig.ApkSigner$OutputSizeAndDataOffset
            long r3 = r12.outputRecord(r11, r13)
            int r5 = r12.getDataStartOffsetInRecord()
            long r5 = (long) r5
            r2.<init>(r3, r5)
            return r2
        L17:
            int r2 = getInputJarEntryDataAlignmentMultiple(r12)
            r3 = 1
            if (r2 <= r3) goto L76
            long r3 = (long) r2
            long r3 = r0 % r3
            long r5 = (long) r2
            long r5 = r14 % r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L29
            goto L76
        L29:
            int r3 = r12.getDataStartOffsetInRecord()
            long r3 = (long) r3
            long r3 = r3 + r0
            long r5 = (long) r2
            long r5 = r3 % r5
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L47
            com.android.apksig.ApkSigner$OutputSizeAndDataOffset r5 = new com.android.apksig.ApkSigner$OutputSizeAndDataOffset
            long r6 = r12.outputRecord(r11, r13)
            int r8 = r12.getDataStartOffsetInRecord()
            long r8 = (long) r8
            r5.<init>(r6, r8)
            return r5
        L47:
            java.nio.ByteBuffer r5 = r12.getExtra()
            int r6 = r12.getExtraFieldStartOffsetInsideRecord()
            long r6 = (long) r6
            long r6 = r6 + r14
            java.nio.ByteBuffer r5 = createExtraFieldToAlignData(r5, r6, r2)
            int r6 = r12.getDataStartOffsetInRecord()
            long r6 = (long) r6
            int r8 = r5.remaining()
            long r8 = (long) r8
            long r6 = r6 + r8
            java.nio.ByteBuffer r8 = r12.getExtra()
            int r8 = r8.remaining()
            long r8 = (long) r8
            long r6 = r6 - r8
            com.android.apksig.ApkSigner$OutputSizeAndDataOffset r8 = new com.android.apksig.ApkSigner$OutputSizeAndDataOffset
            long r9 = r12.outputRecordWithModifiedExtra(r11, r5, r13)
            r8.<init>(r9, r6)
            return r8
        L76:
            com.android.apksig.ApkSigner$OutputSizeAndDataOffset r3 = new com.android.apksig.ApkSigner$OutputSizeAndDataOffset
            long r4 = r12.outputRecord(r11, r13)
            int r6 = r12.getDataStartOffsetInRecord()
            long r6 = (long) r6
            r3.<init>(r4, r6)
            return r3
    }

    private static java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> parseZipCentralDirectory(java.nio.ByteBuffer r12, com.android.apksig.apk.ApkUtils.ZipSections r13) throws com.android.apksig.apk.ApkFormatException {
            long r0 = r13.getZipCentralDirectoryOffset()
            int r2 = r13.getZipCentralDirectoryRecordCount()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>(r2)
            r5 = 0
        L13:
            if (r5 >= r2) goto L6f
            int r6 = r12.position()
            com.android.apksig.internal.zip.CentralDirectoryRecord r7 = com.android.apksig.internal.zip.CentralDirectoryRecord.getRecord(r12)     // Catch: com.android.apksig.zip.ZipFormatException -> L47
            java.lang.String r8 = r7.getName()
            boolean r9 = r4.add(r8)
            if (r9 == 0) goto L2e
            r3.add(r7)
            int r5 = r5 + 1
            goto L13
        L2e:
            com.android.apksig.apk.ApkFormatException r9 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Multiple ZIP entries with the same name: "
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.StringBuilder r10 = r10.append(r8)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L47:
            r7 = move-exception
            com.android.apksig.apk.ApkFormatException r8 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Malformed ZIP Central Directory record #"
            java.lang.StringBuilder r9 = r9.append(r10)
            int r10 = r5 + 1
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r10 = " at file offset "
            java.lang.StringBuilder r9 = r9.append(r10)
            long r10 = (long) r6
            long r10 = r10 + r0
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9, r7)
            throw r8
        L6f:
            boolean r5 = r12.hasRemaining()
            if (r5 != 0) goto L76
            return r3
        L76:
            com.android.apksig.apk.ApkFormatException r5 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Unused space at the end of ZIP Central Directory: "
            java.lang.StringBuilder r6 = r6.append(r7)
            int r7 = r12.remaining()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " bytes starting at file offset "
            java.lang.StringBuilder r6 = r6.append(r7)
            int r7 = r12.position()
            long r7 = (long) r7
            long r7 = r7 + r0
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    private static void requestOutputEntryInspection(com.android.apksig.ApkSignerEngine r4, java.lang.String r5, byte[] r6) throws java.io.IOException {
            com.android.apksig.ApkSignerEngine$InspectJarEntryRequest r0 = r4.outputJarEntry(r5)
            if (r0 == 0) goto L13
            com.android.apksig.util.DataSink r1 = r0.getDataSink()
            r2 = 0
            int r3 = r6.length
            r1.consume(r6, r2, r3)
            r0.done()
        L13:
            return
    }

    private void sign(com.android.apksig.util.DataSource r50, com.android.apksig.util.DataSink r51, com.android.apksig.util.DataSource r52) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            r49 = this;
            r1 = r49
            r2 = r50
            r11 = r51
            r12 = r52
            com.android.apksig.apk.ApkUtils$ZipSections r0 = com.android.apksig.apk.ApkUtils.findZipSections(r50)     // Catch: com.android.apksig.zip.ZipFormatException -> L582
            r13 = r0
            r3 = -1
            r5 = 0
            com.android.apksig.apk.ApkUtils$ApkSigningBlock r0 = com.android.apksig.apk.ApkUtils.findApkSigningBlock(r2, r13)     // Catch: com.android.apksig.apk.ApkSigningBlockNotFoundException -> L23
            long r6 = r0.getStartOffset()     // Catch: com.android.apksig.apk.ApkSigningBlockNotFoundException -> L23
            r3 = r6
            com.android.apksig.util.DataSource r6 = r0.getContents()     // Catch: com.android.apksig.apk.ApkSigningBlockNotFoundException -> L23
            r5 = r6
            r14 = r3
            r10 = r5
            goto L26
        L23:
            r0 = move-exception
            r14 = r3
            r10 = r5
        L26:
            r3 = -1
            int r0 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r0 == 0) goto L2f
            r3 = r14
            goto L33
        L2f:
            long r3 = r13.getZipCentralDirectoryOffset()
        L33:
            r8 = 0
            com.android.apksig.util.DataSource r6 = r2.slice(r8, r3)
            java.nio.ByteBuffer r7 = getZipCentralDirectory(r2, r13)
            java.util.List r4 = parseZipCentralDirectory(r7, r13)
            java.util.List r16 = extractPinPatterns(r4, r6)
            if (r16 != 0) goto L4b
            r0 = 0
            goto L50
        L4b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L50:
            r5 = r0
            com.android.apksig.ApkSignerEngine r0 = r1.mSignerEngine
            if (r0 == 0) goto L60
            com.android.apksig.ApkSignerEngine r0 = r1.mSignerEngine
            r2 = r0
            r19 = r5
            r20 = r7
            r22 = r14
            goto L140
        L60:
            java.lang.Integer r0 = r1.mMinSdkVersion
            if (r0 == 0) goto L6b
            java.lang.Integer r0 = r1.mMinSdkVersion
            int r0 = r0.intValue()
            goto L6f
        L6b:
            int r0 = getMinSdkVersionFromApk(r4, r6)
        L6f:
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.List<com.android.apksig.ApkSigner$SignerConfig> r8 = r1.mSignerConfigs
            int r8 = r8.size()
            r3.<init>(r8)
            java.util.List<com.android.apksig.ApkSigner$SignerConfig> r8 = r1.mSignerConfigs
            java.util.Iterator r8 = r8.iterator()
        L80:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lbb
            java.lang.Object r9 = r8.next()
            com.android.apksig.ApkSigner$SignerConfig r9 = (com.android.apksig.ApkSigner.SignerConfig) r9
            com.android.apksig.DefaultApkSignerEngine$SignerConfig$Builder r2 = new com.android.apksig.DefaultApkSignerEngine$SignerConfig$Builder
            r19 = r5
            java.lang.String r5 = r9.getName()
            r20 = r7
            java.security.PrivateKey r7 = r9.getPrivateKey()
            r21 = r8
            java.util.List r8 = r9.getCertificates()
            r22 = r14
            boolean r14 = r9.getDeterministicDsaSigning()
            r2.<init>(r5, r7, r8, r14)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r2 = r2.build()
            r3.add(r2)
            r2 = r50
            r5 = r19
            r7 = r20
            r8 = r21
            r14 = r22
            goto L80
        Lbb:
            r19 = r5
            r20 = r7
            r22 = r14
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = new com.android.apksig.DefaultApkSignerEngine$Builder
            r2.<init>(r3, r0)
            boolean r5 = r1.mV1SigningEnabled
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setV1SigningEnabled(r5)
            boolean r5 = r1.mV2SigningEnabled
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setV2SigningEnabled(r5)
            boolean r5 = r1.mV3SigningEnabled
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setV3SigningEnabled(r5)
            boolean r5 = r1.mVerityEnabled
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setVerityEnabled(r5)
            boolean r5 = r1.mDebuggableApkPermitted
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setDebuggableApkPermitted(r5)
            boolean r5 = r1.mOtherSignersSignaturesPreserved
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setOtherSignersSignaturesPreserved(r5)
            com.android.apksig.SigningCertificateLineage r5 = r1.mSigningCertificateLineage
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setSigningCertificateLineage(r5)
            int r5 = r1.mRotationMinSdkVersion
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setMinSdkVersionForRotation(r5)
            boolean r5 = r1.mRotationTargetsDevRelease
            com.android.apksig.DefaultApkSignerEngine$Builder r2 = r2.setRotationTargetsDevRelease(r5)
            java.lang.String r5 = r1.mCreatedBy
            if (r5 == 0) goto L105
            java.lang.String r5 = r1.mCreatedBy
            r2.setCreatedBy(r5)
        L105:
            com.android.apksig.ApkSigner$SignerConfig r5 = r1.mSourceStampSignerConfig
            if (r5 == 0) goto L132
            com.android.apksig.DefaultApkSignerEngine$SignerConfig$Builder r5 = new com.android.apksig.DefaultApkSignerEngine$SignerConfig$Builder
            com.android.apksig.ApkSigner$SignerConfig r7 = r1.mSourceStampSignerConfig
            java.lang.String r7 = r7.getName()
            com.android.apksig.ApkSigner$SignerConfig r8 = r1.mSourceStampSignerConfig
            java.security.PrivateKey r8 = r8.getPrivateKey()
            com.android.apksig.ApkSigner$SignerConfig r9 = r1.mSourceStampSignerConfig
            java.util.List r9 = r9.getCertificates()
            com.android.apksig.ApkSigner$SignerConfig r14 = r1.mSourceStampSignerConfig
            boolean r14 = r14.getDeterministicDsaSigning()
            r5.<init>(r7, r8, r9, r14)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r5 = r5.build()
            r2.setStampSignerConfig(r5)
            boolean r5 = r1.mSourceStampTimestampEnabled
            r2.setSourceStampTimestampEnabled(r5)
        L132:
            com.android.apksig.SigningCertificateLineage r5 = r1.mSourceStampSigningCertificateLineage
            if (r5 == 0) goto L13b
            com.android.apksig.SigningCertificateLineage r5 = r1.mSourceStampSigningCertificateLineage
            r2.setSourceStampSigningCertificateLineage(r5)
        L13b:
            com.android.apksig.DefaultApkSignerEngine r5 = r2.build()
            r2 = r5
        L140:
            if (r10 == 0) goto L145
            r2.inputApkSigningBlock(r10)
        L145:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            r14 = r0
            java.util.Comparator<com.android.apksig.internal.zip.CentralDirectoryRecord> r0 = com.android.apksig.internal.zip.CentralDirectoryRecord.BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR
            java.util.Collections.sort(r14, r0)
            r0 = -1
            r3 = -1
            r7 = 0
            r24 = 0
            r5 = 0
            java.util.HashMap r9 = new java.util.HashMap
            int r15 = r4.size()
            r9.<init>(r15)
            r15 = r9
            java.util.Iterator r9 = r14.iterator()
            r26 = r24
            r24 = r7
            r8 = r0
            r7 = r3
        L16b:
            boolean r0 = r9.hasNext()
            r3 = -1
            r21 = r10
            java.lang.String r10 = "stamp-cert-sha256"
            if (r0 == 0) goto L33a
            java.lang.Object r0 = r9.next()
            r28 = r9
            r9 = r0
            com.android.apksig.internal.zip.CentralDirectoryRecord r9 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r9
            r29 = r14
            java.lang.String r14 = r9.getName()
            java.lang.String r0 = "pinlist.meta"
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L194
            r10 = r21
            r9 = r28
            r14 = r29
            goto L16b
        L194:
            boolean r0 = r10.equals(r14)
            if (r0 == 0) goto L1b8
        L19b:
            r30 = r4
            long r3 = r6.size()     // Catch: com.android.apksig.zip.ZipFormatException -> L1af
            byte[] r0 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r6, r9, r3)     // Catch: com.android.apksig.zip.ZipFormatException -> L1af
            r5 = r0
            r10 = r21
            r9 = r28
            r14 = r29
            r4 = r30
            goto L16b
        L1af:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r4 = "Bad source stamp entry"
            r3.<init>(r4)
            throw r3
        L1b8:
            r30 = r4
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions r10 = r2.inputJarEntry(r14)
            int[] r0 = com.android.apksig.ApkSigner.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r4 = r10.getOutputPolicy()
            int r4 = r4.ordinal()
            r0 = r0[r4]
            switch(r0) {
                case 1: goto L1ee;
                case 2: goto L1ea;
                case 3: goto L1ea;
                default: goto L1cd;
            }
        L1cd:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unknown output policy: "
            java.lang.StringBuilder r3 = r3.append(r4)
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r4 = r10.getOutputPolicy()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L1ea:
            r0 = 0
            r31 = r0
            goto L1f1
        L1ee:
            r0 = 1
            r31 = r0
        L1f1:
            long r32 = r9.getLocalFileHeaderOffset()
            int r0 = (r32 > r24 ? 1 : (r32 == r24 ? 0 : -1))
            if (r0 <= 0) goto L21e
            long r34 = r32 - r24
            r0 = r3
            r3 = r6
            r12 = r5
            r48 = r30
            r30 = r13
            r13 = r19
            r19 = r48
            r4 = r24
            r36 = r12
            r37 = r20
            r20 = r6
            r12 = r7
            r6 = r34
            r1 = r8
            r17 = 0
            r8 = r51
            r3.feed(r4, r6, r8)
            long r26 = r26 + r34
            r24 = r32
            goto L231
        L21e:
            r0 = r3
            r36 = r5
            r12 = r7
            r1 = r8
            r37 = r20
            r17 = 0
            r20 = r6
            r48 = r30
            r30 = r13
            r13 = r19
            r19 = r48
        L231:
            long r3 = r20.size()     // Catch: com.android.apksig.zip.ZipFormatException -> L31a
            r8 = r20
            com.android.apksig.internal.zip.LocalFileRecord r3 = com.android.apksig.internal.zip.LocalFileRecord.getRecord(r8, r9, r3)     // Catch: com.android.apksig.zip.ZipFormatException -> L318
            long r4 = r3.getSize()
            long r24 = r24 + r4
            com.android.apksig.ApkSignerEngine$InspectJarEntryRequest r4 = r10.getInspectJarEntryRequest()
            if (r4 == 0) goto L24d
            fulfillInspectInputJarEntryRequest(r8, r3, r4)
        L24d:
            if (r31 == 0) goto L2fd
            int r5 = r9.getLastModificationDate()
            int r6 = r9.getLastModificationTime()
            if (r1 == r0) goto L263
            if (r5 > r1) goto L263
            if (r5 != r1) goto L260
            if (r6 <= r12) goto L260
            goto L263
        L260:
            r0 = r1
            r7 = r12
            goto L265
        L263:
            r0 = r5
            r7 = r6
        L265:
            com.android.apksig.ApkSignerEngine$InspectJarEntryRequest r1 = r2.outputJarEntry(r14)
            if (r1 == 0) goto L26e
            fulfillInspectInputJarEntryRequest(r8, r3, r1)
        L26e:
            r34 = r26
            r12 = r0
            r20 = r1
            r0 = r34
            com.android.apksig.ApkSigner$OutputSizeAndDataOffset r4 = outputInputJarEntryLfhRecordPreservingDataAlignment(r8, r3, r11, r0)
            r34 = r5
            r35 = r6
            long r5 = r4.outputBytes
            long r5 = r26 + r5
            r38 = r12
            long r11 = r4.dataOffsetBytes
            long r11 = r11 + r0
            if (r16 == 0) goto L2de
            r26 = 0
            java.util.Iterator r27 = r16.iterator()
        L28f:
            boolean r39 = r27.hasNext()
            if (r39 == 0) goto L2cd
            java.lang.Object r39 = r27.next()
            r40 = r4
            r4 = r39
            com.android.apksig.Hints$PatternWithRange r4 = (com.android.apksig.Hints.PatternWithRange) r4
            r39 = r7
            java.lang.String r7 = r9.getName()
            java.util.regex.Matcher r7 = r4.matcher(r7)
            boolean r7 = r7.matches()
            if (r7 == 0) goto L2c4
            com.android.apksig.Hints$ByteRange r7 = new com.android.apksig.Hints$ByteRange
            r7.<init>(r11, r5)
            r41 = r5
            com.android.apksig.Hints$ByteRange r5 = r4.ClampToAbsoluteByteRange(r7)
            if (r5 == 0) goto L2c6
            r6 = 1
            r13.add(r5)
            r26 = r6
            goto L2c6
        L2c4:
            r41 = r5
        L2c6:
            r7 = r39
            r4 = r40
            r5 = r41
            goto L28f
        L2cd:
            r40 = r4
            r41 = r5
            r39 = r7
            if (r26 == 0) goto L2e4
            com.android.apksig.Hints$ByteRange r4 = new com.android.apksig.Hints$ByteRange
            r4.<init>(r0, r11)
            r13.add(r4)
            goto L2e4
        L2de:
            r40 = r4
            r41 = r5
            r39 = r7
        L2e4:
            long r4 = r3.getStartOffsetInArchive()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L2ee
            r4 = r9
            goto L2f3
        L2ee:
            com.android.apksig.internal.zip.CentralDirectoryRecord r4 = r9.createWithModifiedLocalFileHeaderOffset(r0)
        L2f3:
            r15.put(r14, r4)
            r1 = r38
            r7 = r39
            r26 = r41
            goto L2fe
        L2fd:
            r7 = r12
        L2fe:
            r11 = r51
            r12 = r52
            r6 = r8
            r4 = r19
            r10 = r21
            r9 = r28
            r14 = r29
            r5 = r36
            r20 = r37
            r8 = r1
            r19 = r13
            r13 = r30
            r1 = r49
            goto L16b
        L318:
            r0 = move-exception
            goto L31d
        L31a:
            r0 = move-exception
            r8 = r20
        L31d:
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Malformed ZIP entry: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = r9.getName()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4, r0)
            throw r3
        L33a:
            r0 = r3
            r36 = r5
            r12 = r7
            r1 = r8
            r30 = r13
            r29 = r14
            r13 = r19
            r37 = r20
            r17 = 0
            r19 = r4
            r8 = r6
            long r31 = r8.size()
            int r3 = (r24 > r31 ? 1 : (r24 == r31 ? 0 : -1))
            if (r3 >= 0) goto L366
            long r33 = r31 - r24
            r3 = r8
            r4 = r24
            r6 = r33
            r11 = r8
            r8 = r51
            r3.feed(r4, r6, r8)
            long r26 = r26 + r33
            r24 = r31
            goto L367
        L366:
            r11 = r8
        L367:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r19.size()
            int r4 = r4 + 10
            r3.<init>(r4)
            r14 = r3
            java.util.Iterator r3 = r19.iterator()
        L377:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L393
            java.lang.Object r4 = r3.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r4 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r4
            java.lang.String r5 = r4.getName()
            java.lang.Object r6 = r15.get(r5)
            com.android.apksig.internal.zip.CentralDirectoryRecord r6 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r6
            if (r6 == 0) goto L392
            r14.add(r6)
        L392:
            goto L377
        L393:
            if (r1 != r0) goto L39a
            r8 = 14881(0x3a21, float:2.0853E-41)
            r7 = 0
            r12 = r7
            r1 = r8
        L39a:
            boolean r0 = r2.isEligibleForSourceStamp()
            if (r0 == 0) goto L3e0
            byte[] r0 = r2.generateSourceStampCertificateDigest()
            r9 = r49
            boolean r3 = r9.mForceSourceStampOverwrite
            if (r3 != 0) goto L3c5
            if (r36 == 0) goto L3c5
            r8 = r36
            boolean r3 = java.util.Arrays.equals(r0, r8)
            if (r3 == 0) goto L3b5
            goto L3c7
        L3b5:
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.Object[] r4 = new java.lang.Object[]{r10}
            java.lang.String r5 = "Cannot generate SourceStamp. APK contains an existing entry with the name: %s, and it is different than the provided source stamp certificate"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            r3.<init>(r4)
            throw r3
        L3c5:
            r8 = r36
        L3c7:
            java.lang.String r3 = "stamp-cert-sha256"
            r4 = r0
            r5 = r26
            r7 = r14
            r36 = r8
            r8 = r12
            r10 = r9
            r9 = r1
            r20 = r11
            r11 = r10
            r10 = r51
            long r3 = outputDataToOutputApk(r3, r4, r5, r7, r8, r9, r10)
            long r26 = r26 + r3
            r9 = r26
            goto L3e6
        L3e0:
            r20 = r11
            r11 = r49
            r9 = r26
        L3e6:
            if (r13 == 0) goto L412
            com.android.apksig.Hints$ByteRange r0 = new com.android.apksig.Hints$ByteRange
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r0.<init>(r9, r3)
            r13.add(r0)
            java.lang.String r0 = "pinlist.meta"
            byte[] r8 = com.android.apksig.Hints.encodeByteRangeList(r13)
            requestOutputEntryInspection(r2, r0, r8)
            r3 = r0
            r4 = r8
            r5 = r9
            r7 = r14
            r26 = r8
            r8 = r12
            r27 = r9
            r9 = r1
            r10 = r51
            long r3 = outputDataToOutputApk(r3, r4, r5, r7, r8, r9, r10)
            long r9 = r27 + r3
            goto L414
        L412:
            r27 = r9
        L414:
            com.android.apksig.ApkSignerEngine$OutputJarSignatureRequest r0 = r2.outputJarEntries()
            if (r0 == 0) goto L458
            java.util.List r3 = r0.getAdditionalJarEntries()
            java.util.Iterator r26 = r3.iterator()
            r27 = r9
        L425:
            boolean r3 = r26.hasNext()
            if (r3 == 0) goto L453
            java.lang.Object r3 = r26.next()
            r33 = r3
            com.android.apksig.ApkSignerEngine$OutputJarSignatureRequest$JarEntry r33 = (com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest.JarEntry) r33
            java.lang.String r10 = r33.getName()
            byte[] r9 = r33.getData()
            requestOutputEntryInspection(r2, r10, r9)
            r3 = r10
            r4 = r9
            r5 = r27
            r7 = r14
            r8 = r12
            r34 = r9
            r9 = r1
            r35 = r10
            r10 = r51
            long r3 = outputDataToOutputApk(r3, r4, r5, r7, r8, r9, r10)
            long r27 = r27 + r3
            goto L425
        L453:
            r0.done()
            r9 = r27
        L458:
            r3 = 0
            java.util.Iterator r5 = r14.iterator()
            r6 = r3
        L45f:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L47a
            java.lang.Object r3 = r5.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r3 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r3
            int r4 = r3.getSize()
            r27 = r0
            r26 = r1
            long r0 = (long) r4
            long r6 = r6 + r0
            r1 = r26
            r0 = r27
            goto L45f
        L47a:
            r27 = r0
            r26 = r1
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L563
            int r0 = (int) r6
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.util.Iterator r1 = r14.iterator()
        L48e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L49e
            java.lang.Object r3 = r1.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r3 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r3
            r3.copyTo(r0)
            goto L48e
        L49e:
            r0.flip()
            com.android.apksig.internal.util.ByteBufferDataSource r1 = new com.android.apksig.internal.util.ByteBufferDataSource
            r1.<init>(r0)
            r33 = r9
            int r28 = r14.size()
            java.nio.ByteBuffer r38 = r30.getZipEndOfCentralDirectory()
            long r40 = r1.size()
            r39 = r28
            r42 = r33
            java.nio.ByteBuffer r3 = com.android.apksig.internal.zip.EocdRecord.createWithModifiedCentralDirectoryInfo(r38, r39, r40, r42)
            com.android.apksig.util.DataSource r4 = com.android.apksig.util.DataSources.asDataSource(r3)
            r8 = r52
            com.android.apksig.ApkSignerEngine$OutputApkSigningBlockRequest2 r4 = r2.outputZipSections2(r8, r1, r4)
            if (r4 == 0) goto L534
            int r5 = r4.getPaddingSizeBeforeApkSigningBlock()
            r38 = r6
            byte[] r6 = r4.getApkSigningBlock()
            r4.done()
            long r40 = r1.size()
            long r40 = r33 + r40
            r42 = r9
            long r9 = (long) r5
            long r40 = r40 + r9
            int r7 = r6.length
            long r9 = (long) r7
            long r40 = r40 + r9
            int r7 = r3.remaining()
            long r9 = (long) r7
            long r40 = r40 + r9
            boolean r7 = r11.mAlignFileSize
            if (r7 == 0) goto L517
            r9 = 4096(0x1000, double:2.0237E-320)
            long r44 = r40 % r9
            int r7 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r7 == 0) goto L517
            long r17 = r40 % r9
            long r9 = r9 - r17
            int r7 = (int) r9
            java.nio.ByteBuffer r3 = com.android.apksig.internal.zip.EocdRecord.createWithPaddedComment(r3, r7)
            com.android.apksig.internal.util.ByteBufferDataSource r9 = new com.android.apksig.internal.util.ByteBufferDataSource
            r9.<init>(r0)
            com.android.apksig.util.DataSource r10 = com.android.apksig.util.DataSources.asDataSource(r3)
            com.android.apksig.ApkSignerEngine$OutputApkSigningBlockRequest2 r4 = r2.outputZipSections2(r8, r9, r10)
            byte[] r6 = r4.getApkSigningBlock()
            r4.done()
        L517:
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.allocate(r5)
            r9 = r51
            r9.consume(r7)
            r7 = 0
            int r10 = r6.length
            r9.consume(r6, r7, r10)
            long r7 = (long) r5
            long r7 = r33 + r7
            int r10 = r6.length
            r18 = r4
            r17 = r5
            long r4 = (long) r10
            long r7 = r7 + r4
            com.android.apksig.internal.zip.ZipUtils.setZipEocdCentralDirectoryOffset(r3, r7)
            r10 = r3
            goto L53d
        L534:
            r38 = r6
            r42 = r9
            r9 = r51
            r10 = r3
            r18 = r4
        L53d:
            r4 = 0
            long r6 = r1.size()
            r3 = r1
            r46 = r38
            r17 = r1
            r1 = r52
            r8 = r51
            r3.feed(r4, r6, r8)
            r9.consume(r10)
            r2.outputDone()
            boolean r3 = r11.mV4SigningEnabled
            if (r3 == 0) goto L562
            java.io.File r3 = r11.mOutputV4File
            boolean r4 = r11.mV4ErrorReportingEnabled
            r4 = r4 ^ 1
            r2.signV4(r1, r3, r4)
        L562:
            return
        L563:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Output ZIP Central Directory too large: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r4 = " bytes"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L582:
            r0 = move-exception
            r9 = r11
            r11 = r1
            r1 = r12
            r2 = r0
            r0 = r2
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r3 = "Malformed APK: not a ZIP archive"
            r2.<init>(r3, r0)
            throw r2
    }

    public void sign() throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.lang.IllegalStateException {
            r7 = this;
            r0 = 0
            com.android.apksig.util.DataSource r1 = r7.mInputApkDataSource     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L8
            com.android.apksig.util.DataSource r1 = r7.mInputApkDataSource     // Catch: java.lang.Throwable -> L6b
            goto L1c
        L8:
            java.io.File r1 = r7.mInputApkFile     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L63
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L6b
            java.io.File r2 = r7.mInputApkFile     // Catch: java.lang.Throwable -> L6b
            java.lang.String r3 = "r"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L6b
            r0 = r1
            com.android.apksig.util.DataSource r2 = com.android.apksig.util.DataSources.asDataSource(r1)     // Catch: java.lang.Throwable -> L6b
            r1 = r2
        L1c:
            r2 = 0
            com.android.apksig.util.DataSink r3 = r7.mOutputApkDataSink     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L26
            com.android.apksig.util.DataSink r3 = r7.mOutputApkDataSink     // Catch: java.lang.Throwable -> L5b
            com.android.apksig.util.DataSource r4 = r7.mOutputApkDataSource     // Catch: java.lang.Throwable -> L5b
            goto L45
        L26:
            java.io.File r3 = r7.mOutputApkFile     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L53
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L5b
            java.io.File r4 = r7.mOutputApkFile     // Catch: java.lang.Throwable -> L5b
            java.lang.String r5 = "rw"
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L5b
            r2 = r3
            r4 = 0
            r3.setLength(r4)     // Catch: java.lang.Throwable -> L5b
            com.android.apksig.util.DataSink r4 = com.android.apksig.util.DataSinks.asDataSink(r3)     // Catch: java.lang.Throwable -> L5b
            com.android.apksig.util.DataSource r5 = com.android.apksig.util.DataSources.asDataSource(r3)     // Catch: java.lang.Throwable -> L5b
            r3 = r5
            r6 = r4
            r4 = r3
            r3 = r6
        L45:
            r7.sign(r1, r3, r4)     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L4d
            r2.close()     // Catch: java.lang.Throwable -> L6b
        L4d:
            if (r0 == 0) goto L52
            r0.close()
        L52:
            return
        L53:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5b
            java.lang.String r4 = "Output APK not specified"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5b
            throw r3     // Catch: java.lang.Throwable -> L5b
        L5b:
            r3 = move-exception
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.lang.Throwable -> L6b
        L61:
            throw r3     // Catch: java.lang.Throwable -> L6b
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6b
            java.lang.String r2 = "Input APK not specified"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L6b
            throw r1     // Catch: java.lang.Throwable -> L6b
        L6b:
            r1 = move-exception
            if (r0 == 0) goto L71
            r0.close()
        L71:
            throw r1
    }
}
