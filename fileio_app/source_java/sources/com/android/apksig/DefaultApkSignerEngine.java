package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class DefaultApkSignerEngine implements com.android.apksig.ApkSignerEngine {
    private static final java.util.Set<java.lang.Integer> DISCARDED_SIGNATURE_BLOCK_IDS = null;
    private com.android.apksig.DefaultApkSignerEngine.OutputApkSigningBlockRequestImpl mAddSigningBlockRequest;
    private com.android.apksig.DefaultApkSignerEngine.OutputJarSignatureRequestImpl mAddV1SignatureRequest;
    private boolean mClosed;
    private final java.lang.String mCreatedBy;
    private java.lang.Boolean mDebuggable;
    private final boolean mDebuggableApkPermitted;
    private final java.util.Map<java.lang.String, byte[]> mEmittedSignatureJarEntryData;
    private com.android.apksig.util.RunnablesExecutor mExecutor;
    private com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest mInputJarManifestEntryDataRequest;
    private final int mMinSdkVersion;
    private final boolean mOtherSignersSignaturesPreserved;
    private com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest mOutputAndroidManifestEntryDataRequest;
    private final java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataDigestRequest> mOutputJarEntryDigestRequests;
    private final java.util.Map<java.lang.String, byte[]> mOutputJarEntryDigests;
    private final java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest> mOutputSignatureJarEntryDataRequests;
    private java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> mPreservedSignatureBlocks;
    private java.util.List<byte[]> mPreservedV2Signers;
    private final int mRotationMinSdkVersion;
    private final boolean mRotationTargetsDevRelease;
    private java.util.Set<java.lang.String> mSignatureExpectedOutputJarEntryNames;
    private final java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> mSignerConfigs;
    private final com.android.apksig.SigningCertificateLineage mSigningCertificateLineage;
    private final com.android.apksig.DefaultApkSignerEngine.SignerConfig mSourceStampSignerConfig;
    private final com.android.apksig.SigningCertificateLineage mSourceStampSigningCertificateLineage;
    private final boolean mSourceStampTimestampEnabled;
    private com.android.apksig.internal.apk.v1.DigestAlgorithm mV1ContentDigestAlgorithm;
    private boolean mV1SignaturePending;
    private java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig> mV1SignerConfigs;
    private final boolean mV1SigningEnabled;
    private boolean mV2SignaturePending;
    private final boolean mV2SigningEnabled;
    private boolean mV3SignaturePending;
    private final boolean mV3SigningEnabled;
    private final boolean mVerityEnabled;

    /* renamed from: com.android.apksig.DefaultApkSignerEngine$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy = null;

        static {
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[] r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.DefaultApkSignerEngine.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy = r0
                int[] r0 = com.android.apksig.DefaultApkSignerEngine.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.DefaultApkSignerEngine.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                int[] r0 = com.android.apksig.DefaultApkSignerEngine.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE     // Catch: java.lang.NoSuchFieldError -> L2f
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
        private java.lang.String mCreatedBy;
        private boolean mDebuggableApkPermitted;
        private final int mMinSdkVersion;
        private boolean mOtherSignersSignaturesPreserved;
        private int mRotationMinSdkVersion;
        private boolean mRotationTargetsDevRelease;
        private java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> mSignerConfigs;
        private com.android.apksig.SigningCertificateLineage mSigningCertificateLineage;
        private com.android.apksig.SigningCertificateLineage mSourceStampSigningCertificateLineage;
        private boolean mSourceStampTimestampEnabled;
        private com.android.apksig.DefaultApkSignerEngine.SignerConfig mStampSignerConfig;
        private boolean mV1SigningEnabled;
        private boolean mV2SigningEnabled;
        private boolean mV3SigningEnabled;
        private boolean mV3SigningExplicitlyDisabled;
        private boolean mV3SigningExplicitlyEnabled;
        private boolean mVerityEnabled;

        public Builder(java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> r4, int r5) {
                r3 = this;
                r3.<init>()
                r0 = 1
                r3.mSourceStampTimestampEnabled = r0
                r3.mV1SigningEnabled = r0
                r3.mV2SigningEnabled = r0
                r3.mV3SigningEnabled = r0
                r1 = 33
                r3.mRotationMinSdkVersion = r1
                r1 = 0
                r3.mRotationTargetsDevRelease = r1
                r3.mVerityEnabled = r1
                r3.mDebuggableApkPermitted = r0
                java.lang.String r2 = "1.0 (Android)"
                r3.mCreatedBy = r2
                r3.mV3SigningExplicitlyDisabled = r1
                r3.mV3SigningExplicitlyEnabled = r1
                boolean r2 = r4.isEmpty()
                if (r2 != 0) goto L37
                int r2 = r4.size()
                if (r2 <= r0) goto L2d
                r3.mV3SigningEnabled = r1
            L2d:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r4)
                r3.mSignerConfigs = r0
                r3.mMinSdkVersion = r5
                return
            L37:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "At least one signer config must be provided"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.DefaultApkSignerEngine build() throws java.security.InvalidKeyException {
                r20 = this;
                r1 = r20
                boolean r0 = r1.mV3SigningExplicitlyDisabled
                if (r0 == 0) goto L13
                boolean r0 = r1.mV3SigningExplicitlyEnabled
                if (r0 != 0) goto Lb
                goto L13
            Lb:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "Builder configured to both enable and disable APK Signature Scheme v3 signing"
                r0.<init>(r2)
                throw r0
            L13:
                boolean r0 = r1.mV3SigningExplicitlyDisabled
                r2 = 1
                if (r0 == 0) goto L1c
                r0 = 0
                r1.mV3SigningEnabled = r0
                goto L22
            L1c:
                boolean r0 = r1.mV3SigningExplicitlyEnabled
                if (r0 == 0) goto L22
                r1.mV3SigningEnabled = r2
            L22:
                com.android.apksig.SigningCertificateLineage r0 = r1.mSigningCertificateLineage
                if (r0 == 0) goto L4f
                com.android.apksig.SigningCertificateLineage r0 = r1.mSigningCertificateLineage     // Catch: java.lang.IllegalArgumentException -> L46
                java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r3 = r1.mSignerConfigs     // Catch: java.lang.IllegalArgumentException -> L46
                java.util.List r0 = r0.sortSignerConfigs(r3)     // Catch: java.lang.IllegalArgumentException -> L46
                r1.mSignerConfigs = r0     // Catch: java.lang.IllegalArgumentException -> L46
                boolean r0 = r1.mV3SigningEnabled     // Catch: java.lang.IllegalArgumentException -> L46
                if (r0 != 0) goto L45
                java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r0 = r1.mSignerConfigs     // Catch: java.lang.IllegalArgumentException -> L46
                int r0 = r0.size()     // Catch: java.lang.IllegalArgumentException -> L46
                if (r0 > r2) goto L3d
                goto L45
            L3d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.IllegalArgumentException -> L46
                java.lang.String r2 = "Provided multiple signers which are part of the SigningCertificateLineage, but not signing with APK Signature Scheme v3"
                r0.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L46
                throw r0     // Catch: java.lang.IllegalArgumentException -> L46
            L45:
                goto L64
            L46:
                r0 = move-exception
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "Provided signer configs do not match the provided SigningCertificateLineage"
                r2.<init>(r3, r0)
                throw r2
            L4f:
                boolean r0 = r1.mV3SigningEnabled
                if (r0 == 0) goto L64
                java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r0 = r1.mSignerConfigs
                int r0 = r0.size()
                if (r0 > r2) goto L5c
                goto L64
            L5c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "Multiple signing certificates provided for use with APK Signature Scheme v3 without an accompanying SigningCertificateLineage"
                r0.<init>(r2)
                throw r0
            L64:
                com.android.apksig.DefaultApkSignerEngine r0 = new com.android.apksig.DefaultApkSignerEngine
                r3 = r0
                java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r4 = r1.mSignerConfigs
                com.android.apksig.DefaultApkSignerEngine$SignerConfig r5 = r1.mStampSignerConfig
                com.android.apksig.SigningCertificateLineage r6 = r1.mSourceStampSigningCertificateLineage
                boolean r7 = r1.mSourceStampTimestampEnabled
                int r8 = r1.mMinSdkVersion
                int r9 = r1.mRotationMinSdkVersion
                boolean r10 = r1.mRotationTargetsDevRelease
                boolean r11 = r1.mV1SigningEnabled
                boolean r12 = r1.mV2SigningEnabled
                boolean r13 = r1.mV3SigningEnabled
                boolean r14 = r1.mVerityEnabled
                boolean r15 = r1.mDebuggableApkPermitted
                boolean r2 = r1.mOtherSignersSignaturesPreserved
                r16 = r2
                java.lang.String r2 = r1.mCreatedBy
                r17 = r2
                com.android.apksig.SigningCertificateLineage r2 = r1.mSigningCertificateLineage
                r18 = r2
                r19 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setCreatedBy(java.lang.String r2) {
                r1 = this;
                if (r2 == 0) goto L5
                r1.mCreatedBy = r2
                return r1
            L5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>()
                throw r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setDebuggableApkPermitted(boolean r1) {
                r0 = this;
                r0.mDebuggableApkPermitted = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setMinSdkVersionForRotation(int r2) {
                r1 = this;
                r0 = 33
                if (r2 >= r0) goto L9
                r0 = 28
                r1.mRotationMinSdkVersion = r0
                goto Lb
            L9:
                r1.mRotationMinSdkVersion = r2
            Lb:
                return r1
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setOtherSignersSignaturesPreserved(boolean r1) {
                r0 = this;
                r0.mOtherSignersSignaturesPreserved = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setRotationTargetsDevRelease(boolean r1) {
                r0 = this;
                r0.mRotationTargetsDevRelease = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setSigningCertificateLineage(com.android.apksig.SigningCertificateLineage r2) {
                r1 = this;
                if (r2 == 0) goto L7
                r0 = 1
                r1.mV3SigningEnabled = r0
                r1.mSigningCertificateLineage = r2
            L7:
                return r1
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setSourceStampSigningCertificateLineage(com.android.apksig.SigningCertificateLineage r1) {
                r0 = this;
                r0.mSourceStampSigningCertificateLineage = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setSourceStampTimestampEnabled(boolean r1) {
                r0 = this;
                r0.mSourceStampTimestampEnabled = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setStampSignerConfig(com.android.apksig.DefaultApkSignerEngine.SignerConfig r1) {
                r0 = this;
                r0.mStampSignerConfig = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setV1SigningEnabled(boolean r1) {
                r0 = this;
                r0.mV1SigningEnabled = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setV2SigningEnabled(boolean r1) {
                r0 = this;
                r0.mV2SigningEnabled = r1
                return r0
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setV3SigningEnabled(boolean r2) {
                r1 = this;
                r1.mV3SigningEnabled = r2
                r0 = 1
                if (r2 == 0) goto L8
                r1.mV3SigningExplicitlyEnabled = r0
                goto La
            L8:
                r1.mV3SigningExplicitlyDisabled = r0
            La:
                return r1
        }

        public com.android.apksig.DefaultApkSignerEngine.Builder setVerityEnabled(boolean r1) {
                r0 = this;
                r0.mVerityEnabled = r1
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class CompoundInspectJarEntryRequest implements com.android.apksig.ApkSignerEngine.InspectJarEntryRequest {
        private final java.lang.String mEntryName;
        private final java.lang.Object mLock;
        private final com.android.apksig.ApkSignerEngine.InspectJarEntryRequest[] mRequests;
        private com.android.apksig.util.DataSink mSink;

        private CompoundInspectJarEntryRequest(java.lang.String r2, com.android.apksig.ApkSignerEngine.InspectJarEntryRequest... r3) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.mLock = r0
                r1.mEntryName = r2
                r1.mRequests = r3
                return
        }

        /* synthetic */ CompoundInspectJarEntryRequest(java.lang.String r1, com.android.apksig.ApkSignerEngine.InspectJarEntryRequest[] r2, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public void done() {
                r4 = this;
                com.android.apksig.ApkSignerEngine$InspectJarEntryRequest[] r0 = r4.mRequests
                int r1 = r0.length
                r2 = 0
            L4:
                if (r2 >= r1) goto Le
                r3 = r0[r2]
                r3.done()
                int r2 = r2 + 1
                goto L4
            Le:
                return
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public com.android.apksig.util.DataSink getDataSink() {
                r4 = this;
                java.lang.Object r0 = r4.mLock
                monitor-enter(r0)
                com.android.apksig.util.DataSink r1 = r4.mSink     // Catch: java.lang.Throwable -> L28
                if (r1 != 0) goto L24
                com.android.apksig.ApkSignerEngine$InspectJarEntryRequest[] r1 = r4.mRequests     // Catch: java.lang.Throwable -> L28
                int r1 = r1.length     // Catch: java.lang.Throwable -> L28
                com.android.apksig.util.DataSink[] r1 = new com.android.apksig.util.DataSink[r1]     // Catch: java.lang.Throwable -> L28
                r2 = 0
            Ld:
                int r3 = r1.length     // Catch: java.lang.Throwable -> L28
                if (r2 >= r3) goto L1d
                com.android.apksig.ApkSignerEngine$InspectJarEntryRequest[] r3 = r4.mRequests     // Catch: java.lang.Throwable -> L28
                r3 = r3[r2]     // Catch: java.lang.Throwable -> L28
                com.android.apksig.util.DataSink r3 = r3.getDataSink()     // Catch: java.lang.Throwable -> L28
                r1[r2] = r3     // Catch: java.lang.Throwable -> L28
                int r2 = r2 + 1
                goto Ld
            L1d:
                com.android.apksig.internal.util.TeeDataSink r2 = new com.android.apksig.internal.util.TeeDataSink     // Catch: java.lang.Throwable -> L28
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L28
                r4.mSink = r2     // Catch: java.lang.Throwable -> L28
            L24:
                com.android.apksig.util.DataSink r1 = r4.mSink     // Catch: java.lang.Throwable -> L28
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
                return r1
            L28:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public java.lang.String getEntryName() {
                r1 = this;
                java.lang.String r0 = r1.mEntryName
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class GetJarEntryDataDigestRequest implements com.android.apksig.ApkSignerEngine.InspectJarEntryRequest {
        private com.android.apksig.util.DataSink mDataSink;
        private byte[] mDigest;
        private boolean mDone;
        private final java.lang.String mEntryName;
        private final java.lang.String mJcaDigestAlgorithm;
        private final java.lang.Object mLock;
        private java.security.MessageDigest mMessageDigest;

        private GetJarEntryDataDigestRequest(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.mLock = r0
                r1.mEntryName = r2
                r1.mJcaDigestAlgorithm = r3
                return
        }

        /* synthetic */ GetJarEntryDataDigestRequest(java.lang.String r1, java.lang.String r2, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        static /* synthetic */ boolean access$500(com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataDigestRequest r1) {
                boolean r0 = r1.isDone()
                return r0
        }

        static /* synthetic */ byte[] access$600(com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataDigestRequest r1) {
                byte[] r0 = r1.getDigest()
                return r0
        }

        private void checkNotDone() throws java.lang.IllegalStateException {
                r3 = this;
                java.lang.Object r0 = r3.mLock
                monitor-enter(r0)
                boolean r1 = r3.mDone     // Catch: java.lang.Throwable -> L11
                if (r1 != 0) goto L9
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                return
            L9:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L11
                java.lang.String r2 = "Already done"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
                throw r1     // Catch: java.lang.Throwable -> L11
            L11:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                throw r1
        }

        private byte[] getDigest() {
                r3 = this;
                java.lang.Object r0 = r3.mLock
                monitor-enter(r0)
                boolean r1 = r3.mDone     // Catch: java.lang.Throwable -> L19
                if (r1 == 0) goto L11
                byte[] r1 = r3.mDigest     // Catch: java.lang.Throwable -> L19
                java.lang.Object r1 = r1.clone()     // Catch: java.lang.Throwable -> L19
                byte[] r1 = (byte[]) r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return r1
            L11:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L19
                java.lang.String r2 = "Not yet done"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.Throwable -> L19
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1
        }

        private java.security.MessageDigest getMessageDigest() {
                r5 = this;
                java.lang.Object r0 = r5.mLock
                monitor-enter(r0)
                java.security.MessageDigest r1 = r5.mMessageDigest     // Catch: java.lang.Throwable -> L30
                if (r1 != 0) goto L2c
                java.lang.String r1 = r5.mJcaDigestAlgorithm     // Catch: java.security.NoSuchAlgorithmException -> L10 java.lang.Throwable -> L30
                java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.security.NoSuchAlgorithmException -> L10 java.lang.Throwable -> L30
                r5.mMessageDigest = r1     // Catch: java.security.NoSuchAlgorithmException -> L10 java.lang.Throwable -> L30
                goto L2c
            L10:
                r1 = move-exception
                java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L30
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30
                r3.<init>()     // Catch: java.lang.Throwable -> L30
                java.lang.String r4 = r5.mJcaDigestAlgorithm     // Catch: java.lang.Throwable -> L30
                java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L30
                java.lang.String r4 = " MessageDigest not available"
                java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L30
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L30
                r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L30
                throw r2     // Catch: java.lang.Throwable -> L30
            L2c:
                java.security.MessageDigest r1 = r5.mMessageDigest     // Catch: java.lang.Throwable -> L30
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return r1
            L30:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                throw r1
        }

        private boolean isDone() {
                r2 = this;
                java.lang.Object r0 = r2.mLock
                monitor-enter(r0)
                boolean r1 = r2.mDone     // Catch: java.lang.Throwable -> L7
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                return r1
            L7:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public void done() {
                r2 = this;
                java.lang.Object r0 = r2.mLock
                monitor-enter(r0)
                boolean r1 = r2.mDone     // Catch: java.lang.Throwable -> L1d
                if (r1 == 0) goto L9
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                return
            L9:
                r1 = 1
                r2.mDone = r1     // Catch: java.lang.Throwable -> L1d
                java.security.MessageDigest r1 = r2.getMessageDigest()     // Catch: java.lang.Throwable -> L1d
                byte[] r1 = r1.digest()     // Catch: java.lang.Throwable -> L1d
                r2.mDigest = r1     // Catch: java.lang.Throwable -> L1d
                r1 = 0
                r2.mMessageDigest = r1     // Catch: java.lang.Throwable -> L1d
                r2.mDataSink = r1     // Catch: java.lang.Throwable -> L1d
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                return
            L1d:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public com.android.apksig.util.DataSink getDataSink() {
                r4 = this;
                java.lang.Object r0 = r4.mLock
                monitor-enter(r0)
                r4.checkNotDone()     // Catch: java.lang.Throwable -> L1e
                com.android.apksig.util.DataSink r1 = r4.mDataSink     // Catch: java.lang.Throwable -> L1e
                if (r1 != 0) goto L1a
                r1 = 1
                java.security.MessageDigest[] r1 = new java.security.MessageDigest[r1]     // Catch: java.lang.Throwable -> L1e
                java.security.MessageDigest r2 = r4.getMessageDigest()     // Catch: java.lang.Throwable -> L1e
                r3 = 0
                r1[r3] = r2     // Catch: java.lang.Throwable -> L1e
                com.android.apksig.util.DataSink r1 = com.android.apksig.util.DataSinks.asDataSink(r1)     // Catch: java.lang.Throwable -> L1e
                r4.mDataSink = r1     // Catch: java.lang.Throwable -> L1e
            L1a:
                com.android.apksig.util.DataSink r1 = r4.mDataSink     // Catch: java.lang.Throwable -> L1e
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
                return r1
            L1e:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public java.lang.String getEntryName() {
                r1 = this;
                java.lang.String r0 = r1.mEntryName
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class GetJarEntryDataRequest implements com.android.apksig.ApkSignerEngine.InspectJarEntryRequest {
        private com.android.apksig.util.DataSink mDataSink;
        private java.io.ByteArrayOutputStream mDataSinkBuf;
        private boolean mDone;
        private final java.lang.String mEntryName;
        private final java.lang.Object mLock;

        private GetJarEntryDataRequest(java.lang.String r2) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.mLock = r0
                r1.mEntryName = r2
                return
        }

        /* synthetic */ GetJarEntryDataRequest(java.lang.String r1, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        static /* synthetic */ boolean access$400(com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest r1) {
                boolean r0 = r1.isDone()
                return r0
        }

        static /* synthetic */ byte[] access$700(com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest r1) {
                byte[] r0 = r1.getData()
                return r0
        }

        private void checkNotDone() throws java.lang.IllegalStateException {
                r3 = this;
                java.lang.Object r0 = r3.mLock
                monitor-enter(r0)
                boolean r1 = r3.mDone     // Catch: java.lang.Throwable -> L11
                if (r1 != 0) goto L9
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                return
            L9:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L11
                java.lang.String r2 = "Already done"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
                throw r1     // Catch: java.lang.Throwable -> L11
            L11:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                throw r1
        }

        private byte[] getData() {
                r3 = this;
                java.lang.Object r0 = r3.mLock
                monitor-enter(r0)
                boolean r1 = r3.mDone     // Catch: java.lang.Throwable -> L1f
                if (r1 == 0) goto L17
                java.io.ByteArrayOutputStream r1 = r3.mDataSinkBuf     // Catch: java.lang.Throwable -> L1f
                if (r1 == 0) goto L12
                java.io.ByteArrayOutputStream r1 = r3.mDataSinkBuf     // Catch: java.lang.Throwable -> L1f
                byte[] r1 = r1.toByteArray()     // Catch: java.lang.Throwable -> L1f
                goto L15
            L12:
                r1 = 0
                byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1f
            L15:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
                return r1
            L17:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1f
                java.lang.String r2 = "Not yet done"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L1f
                throw r1     // Catch: java.lang.Throwable -> L1f
            L1f:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
                throw r1
        }

        private boolean isDone() {
                r2 = this;
                java.lang.Object r0 = r2.mLock
                monitor-enter(r0)
                boolean r1 = r2.mDone     // Catch: java.lang.Throwable -> L7
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                return r1
            L7:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public void done() {
                r2 = this;
                java.lang.Object r0 = r2.mLock
                monitor-enter(r0)
                boolean r1 = r2.mDone     // Catch: java.lang.Throwable -> Le
                if (r1 == 0) goto L9
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
                return
            L9:
                r1 = 1
                r2.mDone = r1     // Catch: java.lang.Throwable -> Le
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
                return
            Le:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public com.android.apksig.util.DataSink getDataSink() {
                r2 = this;
                java.lang.Object r0 = r2.mLock
                monitor-enter(r0)
                r2.checkNotDone()     // Catch: java.lang.Throwable -> L21
                java.io.ByteArrayOutputStream r1 = r2.mDataSinkBuf     // Catch: java.lang.Throwable -> L21
                if (r1 != 0) goto L11
                java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L21
                r1.<init>()     // Catch: java.lang.Throwable -> L21
                r2.mDataSinkBuf = r1     // Catch: java.lang.Throwable -> L21
            L11:
                com.android.apksig.util.DataSink r1 = r2.mDataSink     // Catch: java.lang.Throwable -> L21
                if (r1 != 0) goto L1d
                java.io.ByteArrayOutputStream r1 = r2.mDataSinkBuf     // Catch: java.lang.Throwable -> L21
                com.android.apksig.util.DataSink r1 = com.android.apksig.util.DataSinks.asDataSink(r1)     // Catch: java.lang.Throwable -> L21
                r2.mDataSink = r1     // Catch: java.lang.Throwable -> L21
            L1d:
                com.android.apksig.util.DataSink r1 = r2.mDataSink     // Catch: java.lang.Throwable -> L21
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
                return r1
            L21:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
                throw r1
        }

        @Override // com.android.apksig.ApkSignerEngine.InspectJarEntryRequest
        public java.lang.String getEntryName() {
                r1 = this;
                java.lang.String r0 = r1.mEntryName
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class OutputApkSigningBlockRequestImpl implements com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest, com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest2 {
        private final byte[] mApkSigningBlock;
        private volatile boolean mDone;
        private final int mPaddingBeforeApkSigningBlock;

        private OutputApkSigningBlockRequestImpl(byte[] r2, int r3) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = r2.clone()
                byte[] r0 = (byte[]) r0
                r1.mApkSigningBlock = r0
                r1.mPaddingBeforeApkSigningBlock = r3
                return
        }

        /* synthetic */ OutputApkSigningBlockRequestImpl(byte[] r1, int r2, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        static /* synthetic */ boolean access$1100(com.android.apksig.DefaultApkSignerEngine.OutputApkSigningBlockRequestImpl r1) {
                boolean r0 = r1.isDone()
                return r0
        }

        private boolean isDone() {
                r1 = this;
                boolean r0 = r1.mDone
                return r0
        }

        @Override // com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest, com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest2
        public void done() {
                r1 = this;
                r0 = 1
                r1.mDone = r0
                return
        }

        @Override // com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest, com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest2
        public byte[] getApkSigningBlock() {
                r1 = this;
                byte[] r0 = r1.mApkSigningBlock
                java.lang.Object r0 = r0.clone()
                byte[] r0 = (byte[]) r0
                return r0
        }

        @Override // com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest2
        public int getPaddingSizeBeforeApkSigningBlock() {
                r1 = this;
                int r0 = r1.mPaddingBeforeApkSigningBlock
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class OutputJarSignatureRequestImpl implements com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest {
        private final java.util.List<com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest.JarEntry> mAdditionalJarEntries;
        private volatile boolean mDone;

        private OutputJarSignatureRequestImpl(java.util.List<com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest.JarEntry> r2) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r2)
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.mAdditionalJarEntries = r0
                return
        }

        /* synthetic */ OutputJarSignatureRequestImpl(java.util.List r1, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        static /* synthetic */ boolean access$800(com.android.apksig.DefaultApkSignerEngine.OutputJarSignatureRequestImpl r1) {
                boolean r0 = r1.isDone()
                return r0
        }

        private boolean isDone() {
                r1 = this;
                boolean r0 = r1.mDone
                return r0
        }

        @Override // com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest
        public void done() {
                r1 = this;
                r0 = 1
                r1.mDone = r0
                return
        }

        @Override // com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest
        public java.util.List<com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest.JarEntry> getAdditionalJarEntries() {
                r1 = this;
                java.util.List<com.android.apksig.ApkSignerEngine$OutputJarSignatureRequest$JarEntry> r0 = r1.mAdditionalJarEntries
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerConfig {
        private final java.util.List<java.security.cert.X509Certificate> mCertificates;
        private final boolean mDeterministicDsaSigning;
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

            public com.android.apksig.DefaultApkSignerEngine.SignerConfig build() {
                    r7 = this;
                    com.android.apksig.DefaultApkSignerEngine$SignerConfig r6 = new com.android.apksig.DefaultApkSignerEngine$SignerConfig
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

        /* synthetic */ SignerConfig(java.lang.String r1, java.security.PrivateKey r2, java.util.List r3, boolean r4, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r5) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        static /* synthetic */ java.util.List access$000(com.android.apksig.DefaultApkSignerEngine.SignerConfig r1) {
                java.util.List<java.security.cert.X509Certificate> r0 = r1.mCertificates
                return r0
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

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 3
            r0.<init>(r1)
            com.android.apksig.DefaultApkSignerEngine.DISCARDED_SIGNATURE_BLOCK_IDS = r0
            java.util.Set<java.lang.Integer> r0 = com.android.apksig.DefaultApkSignerEngine.DISCARDED_SIGNATURE_BLOCK_IDS
            r1 = 1114793335(0x42726577, float:60.599087)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            java.util.Set<java.lang.Integer> r0 = com.android.apksig.DefaultApkSignerEngine.DISCARDED_SIGNATURE_BLOCK_IDS
            r1 = 722016414(0x2b09189e, float:4.870634E-13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            java.util.Set<java.lang.Integer> r0 = com.android.apksig.DefaultApkSignerEngine.DISCARDED_SIGNATURE_BLOCK_IDS
            r1 = 1845461005(0x6dff800d, float:9.884185E27)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            return
    }

    private DefaultApkSignerEngine(java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> r19, com.android.apksig.DefaultApkSignerEngine.SignerConfig r20, com.android.apksig.SigningCertificateLineage r21, boolean r22, int r23, int r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, java.lang.String r32, com.android.apksig.SigningCertificateLineage r33) throws java.security.InvalidKeyException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r23
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r33
            r18.<init>()
            java.util.List r7 = java.util.Collections.emptyList()
            r0.mPreservedV2Signers = r7
            java.util.List r7 = java.util.Collections.emptyList()
            r0.mPreservedSignatureBlocks = r7
            java.util.List r7 = java.util.Collections.emptyList()
            r0.mV1SignerConfigs = r7
            java.util.Set r7 = java.util.Collections.emptySet()
            r0.mSignatureExpectedOutputJarEntryNames = r7
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r0.mOutputJarEntryDigestRequests = r7
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r0.mOutputJarEntryDigests = r7
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r0.mEmittedSignatureJarEntryData = r7
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r0.mOutputSignatureJarEntryDataRequests = r7
            com.android.apksig.util.RunnablesExecutor r7 = com.android.apksig.util.RunnablesExecutor.MULTI_THREADED
            r0.mExecutor = r7
            boolean r7 = r19.isEmpty()
            if (r7 != 0) goto Lbf
            r0.mV1SigningEnabled = r3
            r0.mV2SigningEnabled = r4
            r0.mV3SigningEnabled = r5
            r7 = r29
            r0.mVerityEnabled = r7
            r0.mV1SignaturePending = r3
            r0.mV2SignaturePending = r4
            r0.mV3SignaturePending = r5
            r8 = r30
            r0.mDebuggableApkPermitted = r8
            r9 = r31
            r0.mOtherSignersSignaturesPreserved = r9
            r10 = r32
            r0.mCreatedBy = r10
            r0.mSignerConfigs = r1
            r11 = r20
            r0.mSourceStampSignerConfig = r11
            r12 = r21
            r0.mSourceStampSigningCertificateLineage = r12
            r13 = r22
            r0.mSourceStampTimestampEnabled = r13
            r0.mMinSdkVersion = r2
            r14 = r24
            r0.mRotationMinSdkVersion = r14
            r15 = r25
            r0.mRotationTargetsDevRelease = r15
            r0.mSigningCertificateLineage = r6
            if (r3 == 0) goto Lbe
            if (r5 == 0) goto Lbb
            r3 = 0
            java.lang.Object r16 = r1.get(r3)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r16 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r16
            if (r6 == 0) goto Lb3
        L93:
            java.util.List r4 = com.android.apksig.DefaultApkSignerEngine.SignerConfig.access$000(r16)
            java.lang.Object r3 = r4.get(r3)
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            com.android.apksig.SigningCertificateLineage r3 = r6.getSubLineage(r3)
            int r4 = r3.size()
            r17 = r3
            r3 = 1
            if (r4 != r3) goto Lab
            goto Lb3
        Lab:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "v1 signing enabled but the oldest signer in the SigningCertificateLineage is missing.  Please provide the oldest signer to enable v1 signing"
            r3.<init>(r4)
            throw r3
        Lb3:
            java.util.List r3 = java.util.Collections.singletonList(r16)
            r0.createV1SignerConfigs(r3, r2)
            goto Lbe
        Lbb:
            r0.createV1SignerConfigs(r1, r2)
        Lbe:
            return
        Lbf:
            r11 = r20
            r12 = r21
            r13 = r22
            r14 = r24
            r15 = r25
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "At least one signer config must be provided"
            r3.<init>(r4)
            throw r3
    }

    /* synthetic */ DefaultApkSignerEngine(java.util.List r1, com.android.apksig.DefaultApkSignerEngine.SignerConfig r2, com.android.apksig.SigningCertificateLineage r3, boolean r4, int r5, int r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, java.lang.String r14, com.android.apksig.SigningCertificateLineage r15, com.android.apksig.DefaultApkSignerEngine.AnonymousClass1 r16) throws java.security.InvalidKeyException {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    private void checkNotClosed() {
            r2 = this;
            boolean r0 = r2.mClosed
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Engine closed"
            r0.<init>(r1)
            throw r0
    }

    private void checkOutputApkNotDebuggableIfDebuggableMustBeRejected() throws java.security.SignatureException {
            r3 = this;
            boolean r0 = r3.mDebuggableApkPermitted
            if (r0 == 0) goto L5
            return
        L5:
            boolean r0 = r3.isOutputApkDebuggable()     // Catch: com.android.apksig.apk.ApkFormatException -> L15
            if (r0 != 0) goto Ld
        Lc:
            return
        Ld:
            java.security.SignatureException r0 = new java.security.SignatureException     // Catch: com.android.apksig.apk.ApkFormatException -> L15
            java.lang.String r1 = "APK is debuggable (see android:debuggable attribute) and this engine is configured to refuse to sign debuggable APKs"
            r0.<init>(r1)     // Catch: com.android.apksig.apk.ApkFormatException -> L15
            throw r0     // Catch: com.android.apksig.apk.ApkFormatException -> L15
        L15:
            r0 = move-exception
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.String r2 = "Failed to determine whether the APK is debuggable"
            r1.<init>(r2, r0)
            throw r1
    }

    private void checkSigningBlockDoneIfEnabled() {
            r2 = this;
            boolean r0 = r2.mV2SignaturePending
            if (r0 != 0) goto L9
            boolean r0 = r2.mV3SignaturePending
            if (r0 != 0) goto L9
            return
        L9:
            com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl r0 = r2.mAddSigningBlockRequest
            if (r0 == 0) goto L26
            com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl r0 = r2.mAddSigningBlockRequest
            boolean r0 = com.android.apksig.DefaultApkSignerEngine.OutputApkSigningBlockRequestImpl.access$1100(r0)
            if (r0 == 0) goto L1e
            r0 = 0
            r2.mAddSigningBlockRequest = r0
            r0 = 0
            r2.mV2SignaturePending = r0
            r2.mV3SignaturePending = r0
            return
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "APK Signing Block addition of signature(s) requested by outputZipSections() hasn't been fulfilled yet"
            r0.<init>(r1)
            throw r0
        L26:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Signed APK Signing BLock not yet generated. Skipped outputZipSections()?"
            r0.<init>(r1)
            throw r0
    }

    private void checkV1SigningDoneIfEnabled() {
            r8 = this;
            boolean r0 = r8.mV1SignaturePending
            if (r0 != 0) goto L5
            return
        L5:
            com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl r0 = r8.mAddV1SignatureRequest
            if (r0 == 0) goto Lb1
            com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl r0 = r8.mAddV1SignatureRequest
            boolean r0 = com.android.apksig.DefaultApkSignerEngine.OutputJarSignatureRequestImpl.access$800(r0)
            if (r0 == 0) goto La9
            java.util.Map<java.lang.String, byte[]> r0 = r8.mEmittedSignatureJarEntryData
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La5
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.getValue()
            byte[] r3 = (byte[]) r3
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest> r4 = r8.mOutputSignatureJarEntryDataRequests
            java.lang.Object r4 = r4.get(r2)
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r4 = (com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest) r4
            if (r4 == 0) goto L86
            boolean r5 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$400(r4)
            if (r5 == 0) goto L6d
            byte[] r5 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$700(r4)
            boolean r6 = java.util.Arrays.equals(r3, r5)
            if (r6 == 0) goto L4e
            goto L1b
        L4e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Output APK entry "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.String r7 = " data differs from what was requested"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        L6d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Still waiting to inspect output APK's "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L86:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "APK entry "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r6 = " not yet output despite this having been requested"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        La5:
            r0 = 0
            r8.mV1SignaturePending = r0
            return
        La9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "v1 signature (JAR signature) addition requested by outputJarEntries() hasn't been fulfilled"
            r0.<init>(r1)
            throw r0
        Lb1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "v1 signature (JAR signature) not yet generated. Skipped outputJarEntries()?"
            r0.<init>(r1)
            throw r0
    }

    private com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig createSigningBlockSignerConfig(com.android.apksig.DefaultApkSignerEngine.SignerConfig r9, boolean r10, int r11) throws java.security.InvalidKeyException {
            r8 = this;
            java.util.List r0 = r9.getCertificates()
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            java.security.PublicKey r2 = r2.getPublicKey()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r3 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig
            r3.<init>()
            java.security.PrivateKey r4 = r9.getPrivateKey()
            r3.privateKey = r4
            r3.certificates = r0
            r4 = 0
            r5 = 1
            switch(r11) {
                case 0: goto L66;
                case 1: goto L21;
                case 2: goto L52;
                case 3: goto L3a;
                case 4: goto L29;
                default: goto L21;
            }
        L21:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Unknown APK Signature Scheme ID requested"
            r1.<init>(r4)
            throw r1
        L29:
            int r1 = r8.mMinSdkVersion     // Catch: java.security.InvalidKeyException -> L36
            boolean r5 = r9.getDeterministicDsaSigning()     // Catch: java.security.InvalidKeyException -> L36
            java.util.List r1 = com.android.apksig.internal.apk.v4.V4SchemeSigner.getSuggestedSignatureAlgorithms(r2, r1, r10, r5)     // Catch: java.security.InvalidKeyException -> L36
            r3.signatureAlgorithms = r1     // Catch: java.security.InvalidKeyException -> L36
            goto L6f
        L36:
            r1 = move-exception
            r3.signatureAlgorithms = r4
            goto L6f
        L3a:
            int r6 = r8.mMinSdkVersion     // Catch: java.security.InvalidKeyException -> L4e
            if (r10 == 0) goto L43
            boolean r7 = r8.mVerityEnabled     // Catch: java.security.InvalidKeyException -> L4e
            if (r7 == 0) goto L43
            r1 = r5
        L43:
            boolean r5 = r9.getDeterministicDsaSigning()     // Catch: java.security.InvalidKeyException -> L4e
            java.util.List r1 = com.android.apksig.internal.apk.v3.V3SchemeSigner.getSuggestedSignatureAlgorithms(r2, r6, r1, r5)     // Catch: java.security.InvalidKeyException -> L4e
            r3.signatureAlgorithms = r1     // Catch: java.security.InvalidKeyException -> L4e
            goto L6f
        L4e:
            r1 = move-exception
            r3.signatureAlgorithms = r4
            goto L6f
        L52:
            int r4 = r8.mMinSdkVersion
            if (r10 == 0) goto L5b
            boolean r6 = r8.mVerityEnabled
            if (r6 == 0) goto L5b
            r1 = r5
        L5b:
            boolean r5 = r9.getDeterministicDsaSigning()
            java.util.List r1 = com.android.apksig.internal.apk.v2.V2SchemeSigner.getSuggestedSignatureAlgorithms(r2, r4, r1, r5)
            r3.signatureAlgorithms = r1
            goto L6f
        L66:
            com.android.apksig.internal.apk.SignatureAlgorithm r1 = com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA256
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r3.signatureAlgorithms = r1
        L6f:
            return r3
    }

    private java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> createSigningBlockSignerConfigs(boolean r5, int r6) throws java.security.InvalidKeyException {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r1 = r4.mSignerConfigs
            int r1 = r1.size()
            r0.<init>(r1)
            r1 = 0
        Lc:
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r2 = r4.mSignerConfigs
            int r2 = r2.size()
            if (r1 >= r2) goto L27
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r2 = r4.mSignerConfigs
            java.lang.Object r2 = r2.get(r1)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r2 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r2
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r3 = r4.createSigningBlockSignerConfig(r2, r5, r6)
            r0.add(r3)
            int r1 = r1 + 1
            goto Lc
        L27:
            return r0
    }

    private com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig createSourceStampSignerConfig() throws java.security.InvalidKeyException {
            r4 = this;
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r0 = r4.mSourceStampSignerConfig
            r1 = 0
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r0 = r4.createSigningBlockSignerConfig(r0, r1, r1)
            com.android.apksig.SigningCertificateLineage r2 = r4.mSourceStampSigningCertificateLineage
            if (r2 == 0) goto L1b
            com.android.apksig.SigningCertificateLineage r2 = r4.mSourceStampSigningCertificateLineage
            java.util.List<java.security.cert.X509Certificate> r3 = r0.certificates
            java.lang.Object r1 = r3.get(r1)
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            com.android.apksig.SigningCertificateLineage r1 = r2.getSubLineage(r1)
            r0.mSigningCertificateLineage = r1
        L1b:
            return r0
    }

    private void createV1SignerConfigs(java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> r12, int r13) throws java.security.InvalidKeyException {
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r12.size()
            r0.<init>(r1)
            r11.mV1SignerConfigs = r0
            java.util.HashMap r0 = new java.util.HashMap
            int r1 = r12.size()
            r0.<init>(r1)
            r1 = 0
            r2 = 0
        L16:
            int r3 = r12.size()
            if (r2 >= r3) goto Lb1
            java.lang.Object r3 = r12.get(r2)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r3 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r3
            java.util.List r4 = r3.getCertificates()
            r5 = 0
            java.lang.Object r5 = r4.get(r5)
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5
            java.security.PublicKey r5 = r5.getPublicKey()
            java.lang.String r6 = r3.getName()
            java.lang.String r6 = com.android.apksig.internal.apk.v1.V1SchemeSigner.getSafeSignerName(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r0.put(r6, r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto L76
        L46:
            com.android.apksig.internal.apk.v1.DigestAlgorithm r8 = com.android.apksig.internal.apk.v1.V1SchemeSigner.getSuggestedSignatureDigestAlgorithm(r5, r13)
            com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig r9 = new com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig
            r9.<init>()
            r9.name = r6
            java.security.PrivateKey r10 = r3.getPrivateKey()
            r9.privateKey = r10
            r9.certificates = r4
            r9.signatureDigestAlgorithm = r8
            boolean r10 = r3.getDeterministicDsaSigning()
            r9.deterministicDsaSigning = r10
            if (r1 != 0) goto L65
            r1 = r8
            goto L6e
        L65:
            java.util.Comparator<com.android.apksig.internal.apk.v1.DigestAlgorithm> r10 = com.android.apksig.internal.apk.v1.DigestAlgorithm.BY_STRENGTH_COMPARATOR
            int r10 = r10.compare(r8, r1)
            if (r10 <= 0) goto L6e
            r1 = r8
        L6e:
            java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig> r10 = r11.mV1SignerConfigs
            r10.add(r9)
            int r2 = r2 + 1
            goto L16
        L76:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Signers #"
            java.lang.StringBuilder r9 = r9.append(r10)
            int r10 = r7.intValue()
            int r10 = r10 + 1
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r10 = " and #"
            java.lang.StringBuilder r9 = r9.append(r10)
            int r10 = r2 + 1
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r10 = " have the same name: "
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r9 = r9.append(r6)
            java.lang.String r10 = ". v1 signer names must be unique"
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Lb1:
            r11.mV1ContentDigestAlgorithm = r1
            java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig> r2 = r11.mV1SignerConfigs
            java.util.Set r2 = com.android.apksig.internal.apk.v1.V1SchemeSigner.getOutputEntryNames(r2)
            r11.mSignatureExpectedOutputJarEntryNames = r2
            return
    }

    private java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> createV2SignerConfigs(boolean r8) throws java.security.InvalidKeyException {
            r7 = this;
            boolean r0 = r7.mV3SigningEnabled
            r1 = 2
            if (r0 == 0) goto L47
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r2 = r7.mSignerConfigs
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r2 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r2
            com.android.apksig.SigningCertificateLineage r4 = r7.mSigningCertificateLineage
            if (r4 == 0) goto L37
            com.android.apksig.SigningCertificateLineage r4 = r7.mSigningCertificateLineage
            java.util.List r5 = com.android.apksig.DefaultApkSignerEngine.SignerConfig.access$000(r2)
            java.lang.Object r5 = r5.get(r3)
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5
            com.android.apksig.SigningCertificateLineage r4 = r4.getSubLineage(r5)
            int r5 = r4.size()
            r6 = 1
            if (r5 != r6) goto L2f
            goto L37
        L2f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "v2 signing enabled but the oldest signer in the SigningCertificateLineage is missing.  Please provide the oldest signer to enable v2 signing."
            r1.<init>(r3)
            throw r1
        L37:
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r4 = r7.mSignerConfigs
            java.lang.Object r3 = r4.get(r3)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r3 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r3
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r1 = r7.createSigningBlockSignerConfig(r3, r8, r1)
            r0.add(r1)
            return r0
        L47:
            java.util.List r0 = r7.createSigningBlockSignerConfigs(r8, r1)
            return r0
    }

    private java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> createV3SignerConfigs(boolean r2) throws java.security.InvalidKeyException {
            r1 = this;
            r0 = 3
            java.util.List r0 = r1.createSigningBlockSignerConfigs(r2, r0)
            java.util.List r0 = r1.processV3Configs(r0)
            return r0
    }

    private com.android.apksig.internal.apk.v4.V4SchemeSigner.SignerConfig createV4SignerConfig() throws java.security.InvalidKeyException {
            r3 = this;
            r0 = 4
            r1 = 1
            java.util.List r0 = r3.createSigningBlockSignerConfigs(r1, r0)
            int r2 = r0.size()
            if (r2 == r1) goto L10
            java.util.List r0 = r3.processV3Configs(r0)
        L10:
            java.util.List r1 = r3.processV31SignerConfigs(r0)
            com.android.apksig.internal.apk.v4.V4SchemeSigner$SignerConfig r2 = new com.android.apksig.internal.apk.v4.V4SchemeSigner$SignerConfig
            r2.<init>(r0, r1)
            return r2
    }

    private void forgetOutputApkDebuggableStatus() {
            r1 = this;
            r0 = 0
            r1.mDebuggable = r0
            return
    }

    private com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy getInputJarEntryOutputPolicy(java.lang.String r2) {
            r1 = this;
            java.util.Set<java.lang.String> r0 = r1.mSignatureExpectedOutputJarEntryNames
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Lb
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE
            return r0
        Lb:
            boolean r0 = r1.mOtherSignersSignaturesPreserved
            if (r0 != 0) goto L19
            boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.isJarEntryDigestNeededInManifest(r2)
            if (r0 == 0) goto L16
            goto L19
        L16:
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP
            return r0
        L19:
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT
            return r0
    }

    private int getMinSdkFromV3SignatureAlgorithms(java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r6) {
            r5 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            java.util.Iterator r1 = r6.iterator()
        L7:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = (com.android.apksig.internal.apk.SignatureAlgorithm) r2
            int r3 = r2.getMinSdkVersion()
            if (r3 >= r0) goto L25
            int r4 = r5.mMinSdkVersion
            if (r3 <= r4) goto L24
            r4 = 28
            if (r3 > r4) goto L22
            goto L24
        L22:
            r0 = r3
            goto L25
        L24:
            return r3
        L25:
            goto L7
        L26:
            return r0
    }

    private void invalidateV1Signature() {
            r1 = this;
            boolean r0 = r1.mV1SigningEnabled
            if (r0 == 0) goto L7
            r0 = 1
            r1.mV1SignaturePending = r0
        L7:
            r1.invalidateV2Signature()
            return
    }

    private void invalidateV2Signature() {
            r1 = this;
            boolean r0 = r1.mV2SigningEnabled
            if (r0 == 0) goto La
            r0 = 1
            r1.mV2SignaturePending = r0
            r0 = 0
            r1.mAddSigningBlockRequest = r0
        La:
            return
    }

    private void invalidateV3Signature() {
            r1 = this;
            boolean r0 = r1.mV3SigningEnabled
            if (r0 == 0) goto La
            r0 = 1
            r1.mV3SignaturePending = r0
            r0 = 0
            r1.mAddSigningBlockRequest = r0
        La:
            return
    }

    private boolean isConfiguredWithSigner(java.util.List<java.security.cert.X509Certificate> r4) {
            r3 = this;
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r0 = r3.mSignerConfigs
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r1 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r1
            java.util.List r2 = r1.getCertificates()
            boolean r2 = r4.containsAll(r2)
            if (r2 == 0) goto L1e
            r0 = 1
            return r0
        L1e:
            goto L6
        L1f:
            r0 = 0
            return r0
    }

    private boolean isDebuggable(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.mDebuggableApkPermitted
            if (r0 != 0) goto Lf
            java.lang.String r0 = "AndroidManifest.xml"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            return r0
    }

    private boolean isOutputApkDebuggable() throws com.android.apksig.apk.ApkFormatException {
            r3 = this;
            java.lang.Boolean r0 = r3.mDebuggable
            if (r0 == 0) goto Lb
            java.lang.Boolean r0 = r3.mDebuggable
            boolean r0 = r0.booleanValue()
            return r0
        Lb:
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r3.mOutputAndroidManifestEntryDataRequest
            if (r0 == 0) goto L51
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r3.mOutputAndroidManifestEntryDataRequest
            boolean r0 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$400(r0)
            if (r0 == 0) goto L32
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r3.mOutputAndroidManifestEntryDataRequest
            byte[] r0 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$700(r0)
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            boolean r0 = com.android.apksig.apk.ApkUtils.getDebuggableFromBinaryAndroidManifest(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.mDebuggable = r0
            java.lang.Boolean r0 = r3.mDebuggable
            boolean r0 = r0.booleanValue()
            return r0
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Still waiting to inspect output APK's "
            java.lang.StringBuilder r1 = r1.append(r2)
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r2 = r3.mOutputAndroidManifestEntryDataRequest
            java.lang.String r2 = r2.getEntryName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L51:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot determine debuggable status of output APK because AndroidManifest.xml entry contents have not yet been requested"
            r0.<init>(r1)
            throw r0
    }

    private com.android.apksig.DefaultApkSignerEngine.OutputApkSigningBlockRequestImpl outputZipSectionsInternal(com.android.apksig.util.DataSource r21, com.android.apksig.util.DataSource r22, com.android.apksig.util.DataSource r23, boolean r24) throws java.io.IOException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchAlgorithmException {
            r20 = this;
            r1 = r20
            r9 = r22
            r10 = r24
            r20.checkNotClosed()
            r20.checkV1SigningDoneIfEnabled()
            boolean r0 = r1.mV2SigningEnabled
            r11 = 0
            if (r0 != 0) goto L1c
            boolean r0 = r1.mV3SigningEnabled
            if (r0 != 0) goto L1c
            boolean r0 = r20.isEligibleForSourceStamp()
            if (r0 != 0) goto L1c
            return r11
        L1c:
            r20.checkOutputApkNotDebuggableIfDebuggableMustBeRejected()
            r12 = r21
            com.android.apksig.internal.util.Pair r13 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateApkSigningBlockPadding(r12, r10)
            java.lang.Object r0 = r13.getFirst()
            r14 = r0
            com.android.apksig.util.DataSource r14 = (com.android.apksig.util.DataSource) r14
            java.lang.Object r0 = r13.getSecond()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r15 = r0.intValue()
            r8 = r23
            com.android.apksig.util.DataSource r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.copyWithModifiedCDOffset(r14, r8)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6 = r0
            r0 = 0
            r16 = 0
            boolean r2 = r1.mOtherSignersSignaturesPreserved
            if (r2 == 0) goto L5b
            java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> r2 = r1.mPreservedSignatureBlocks
            if (r2 == 0) goto L5b
            java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> r2 = r1.mPreservedSignatureBlocks
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5b
            java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> r2 = r1.mPreservedSignatureBlocks
            r6.addAll(r2)
        L5b:
            boolean r2 = r1.mV2SigningEnabled
            if (r2 == 0) goto L8f
            r20.invalidateV2Signature()
            java.util.List r17 = r1.createV2SignerConfigs(r10)
            com.android.apksig.util.RunnablesExecutor r2 = r1.mExecutor
            boolean r5 = r1.mV3SigningEnabled
            boolean r3 = r1.mOtherSignersSignaturesPreserved
            if (r3 == 0) goto L74
            java.util.List<byte[]> r3 = r1.mPreservedV2Signers
            r18 = r3
            goto L76
        L74:
            r18 = r11
        L76:
            r3 = r14
            r4 = r22
            r19 = r5
            r5 = r7
            r11 = r6
            r6 = r17
            r12 = r7
            r7 = r19
            r8 = r18
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r0 = com.android.apksig.internal.apk.v2.V2SchemeSigner.generateApkSignatureSchemeV2Block(r2, r3, r4, r5, r6, r7, r8)
            com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> r2 = r0.signingSchemeBlock
            r11.add(r2)
            r2 = r0
            goto L92
        L8f:
            r11 = r6
            r12 = r7
            r2 = r0
        L92:
            boolean r0 = r1.mV3SigningEnabled
            if (r0 == 0) goto Lfb
            r20.invalidateV3Signature()
            java.util.List r0 = r1.createV3SignerConfigs(r10)
            java.util.List r3 = r1.processV31SignerConfigs(r0)
            if (r3 == 0) goto Lcf
            int r4 = r3.size()
            if (r4 <= 0) goto Lcf
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = new com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder
            r4.<init>(r14, r9, r12, r3)
            com.android.apksig.util.RunnablesExecutor r5 = r1.mExecutor
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = r4.setRunnablesExecutor(r5)
            r5 = 462663009(0x1b93ad61, float:2.4431154E-22)
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = r4.setBlockId(r5)
            boolean r5 = r1.mRotationTargetsDevRelease
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = r4.setRotationTargetsDevRelease(r5)
            com.android.apksig.internal.apk.v3.V3SchemeSigner r4 = r4.build()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r4 = r4.generateApkSignatureSchemeV3BlockAndDigests()
            com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> r5 = r4.signingSchemeBlock
            r11.add(r5)
        Lcf:
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = new com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder
            r4.<init>(r14, r9, r12, r0)
            com.android.apksig.util.RunnablesExecutor r5 = r1.mExecutor
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = r4.setRunnablesExecutor(r5)
            r5 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.v3.V3SchemeSigner$Builder r4 = r4.setBlockId(r5)
            boolean r5 = r20.signingLineageHas31Support()
            if (r5 == 0) goto Lec
            int r5 = r1.mRotationMinSdkVersion
            r4.setRotationMinSdkVersion(r5)
        Lec:
            com.android.apksig.internal.apk.v3.V3SchemeSigner r5 = r4.build()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SigningSchemeBlockAndDigests r5 = r5.generateApkSignatureSchemeV3BlockAndDigests()
            com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> r6 = r5.signingSchemeBlock
            r11.add(r6)
            goto Lfd
        Lfb:
            r5 = r16
        Lfd:
            boolean r0 = r20.isEligibleForSourceStamp()
            if (r0 == 0) goto L182
        L104:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r3 = r20.createSourceStampSignerConfig()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4 = r0
            boolean r0 = r1.mV3SigningEnabled
            if (r0 == 0) goto L11d
        L113:
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r6 = r5.digestInfo
            r4.put(r0, r6)
        L11d:
            boolean r0 = r1.mV2SigningEnabled
            if (r0 == 0) goto L12c
        L122:
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r6 = r2.digestInfo
            r4.put(r0, r6)
        L12c:
            boolean r0 = r1.mV1SigningEnabled
            if (r0 == 0) goto L16c
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6 = r0
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r1.mInputJarManifestEntryDataRequest     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            if (r0 == 0) goto L141
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r1.mInputJarManifestEntryDataRequest     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            byte[] r0 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$700(r0)     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            goto L142
        L141:
            r0 = 0
        L142:
            com.android.apksig.internal.apk.v1.DigestAlgorithm r7 = r1.mV1ContentDigestAlgorithm     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            java.util.Map<java.lang.String, byte[]> r8 = r1.mOutputJarEntryDigests     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            com.android.apksig.internal.apk.v1.V1SchemeSigner$OutputManifestFile r7 = com.android.apksig.internal.apk.v1.V1SchemeSigner.generateManifestFile(r7, r8, r0)     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            byte[] r7 = r7.contents     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            com.android.apksig.internal.apk.ContentDigestAlgorithm r8 = com.android.apksig.internal.apk.ContentDigestAlgorithm.SHA256     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            r16 = r0
            byte[] r0 = com.android.apksig.apk.ApkUtils.computeSha256DigestBytes(r7)     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            r6.put(r8, r0)     // Catch: com.android.apksig.apk.ApkFormatException -> L163
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r0, r6)
            goto L16c
        L163:
            r0 = move-exception
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r8 = "Failed to generate manifest file"
            r7.<init>(r8, r0)
            throw r7
        L16c:
            com.android.apksig.internal.apk.stamp.V2SourceStampSigner$Builder r0 = new com.android.apksig.internal.apk.stamp.V2SourceStampSigner$Builder
            r0.<init>(r3, r4)
            boolean r6 = r1.mSourceStampTimestampEnabled
            com.android.apksig.internal.apk.stamp.V2SourceStampSigner$Builder r0 = r0.setSourceStampTimestampEnabled(r6)
            com.android.apksig.internal.apk.stamp.V2SourceStampSigner r0 = r0.build()
            com.android.apksig.internal.util.Pair r6 = r0.generateSourceStampBlock()
            r11.add(r6)
        L182:
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateApkSigningBlock(r11)
            com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl r3 = new com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl
            r4 = 0
            r3.<init>(r0, r15, r4)
            r1.mAddSigningBlockRequest = r3
            com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl r3 = r1.mAddSigningBlockRequest
            return r3
    }

    private java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> processV31SignerConfigs(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r6) {
            r5 = this;
            boolean r0 = r5.signingLineageHas31Support()
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r6.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r2
            int r3 = r2.minSdkVersion
            int r4 = r5.mRotationMinSdkVersion
            if (r3 < r4) goto L2a
            r0.add(r2)
            r1.remove()
        L2a:
            goto L12
        L2b:
            return r0
    }

    private java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> processV3Configs(java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r10) throws java.security.InvalidKeyException {
            r9 = this;
            boolean r0 = r9.signingLineageHas31Support()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2f
            com.android.apksig.SigningCertificateLineage r0 = r9.mSigningCertificateLineage
            java.util.List<com.android.apksig.DefaultApkSignerEngine$SignerConfig> r3 = r9.mSignerConfigs
            java.lang.Object r3 = r3.get(r1)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r3 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r3
            java.util.List r3 = com.android.apksig.DefaultApkSignerEngine.SignerConfig.access$000(r3)
            java.lang.Object r3 = r3.get(r1)
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            com.android.apksig.SigningCertificateLineage r0 = r0.getSubLineage(r3)
            int r3 = r0.size()
            if (r3 != r2) goto L27
            goto L2f
        L27:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "v3.1 signing enabled but the oldest signer in the SigningCertificateLineage for the v3.0 signing block is missing.  Please provide the oldest signer to enable v3.1 signing."
            r1.<init>(r2)
            throw r1
        L2f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r4 = r10.size()
            int r4 = r4 - r2
        L3c:
            r5 = 28
            if (r4 < 0) goto Le7
            java.lang.Object r6 = r10.get(r4)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r6 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r6
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r7 = r6.signatureAlgorithms
            if (r7 == 0) goto Lb8
            int r7 = r10.size()
            int r7 = r7 - r2
            if (r4 != r7) goto L57
            r7 = 2147483647(0x7fffffff, float:NaN)
            r6.maxSdkVersion = r7
            goto L66
        L57:
            boolean r7 = r9.mRotationTargetsDevRelease
            if (r7 == 0) goto L62
            int r7 = r9.mRotationMinSdkVersion
            if (r3 != r7) goto L62
            r6.maxSdkVersion = r3
            goto L66
        L62:
            int r7 = r3 + (-1)
            r6.maxSdkVersion = r7
        L66:
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r7 = r6.signatureAlgorithms
            int r7 = r9.getMinSdkFromV3SignatureAlgorithms(r7)
            r6.minSdkVersion = r7
            com.android.apksig.SigningCertificateLineage r7 = r9.mSigningCertificateLineage
            if (r7 == 0) goto L9d
            boolean r7 = r9.mRotationTargetsDevRelease
            if (r7 == 0) goto L7d
            int r7 = r6.maxSdkVersion
            int r8 = r9.mRotationMinSdkVersion
            if (r7 <= r8) goto L9d
            goto L83
        L7d:
            int r7 = r6.maxSdkVersion
            int r8 = r9.mRotationMinSdkVersion
            if (r7 < r8) goto L9d
        L83:
            com.android.apksig.SigningCertificateLineage r7 = r9.mSigningCertificateLineage
            java.util.List<java.security.cert.X509Certificate> r8 = r6.certificates
            java.lang.Object r8 = r8.get(r1)
            java.security.cert.X509Certificate r8 = (java.security.cert.X509Certificate) r8
            com.android.apksig.SigningCertificateLineage r7 = r7.getSubLineage(r8)
            r6.mSigningCertificateLineage = r7
            int r7 = r6.minSdkVersion
            int r8 = r9.mRotationMinSdkVersion
            if (r7 >= r8) goto L9d
            int r7 = r9.mRotationMinSdkVersion
            r6.minSdkVersion = r7
        L9d:
            r0.add(r6)
            int r3 = r6.minSdkVersion
            boolean r7 = r9.mRotationTargetsDevRelease
            if (r7 == 0) goto Laa
            int r7 = r9.mMinSdkVersion
            if (r3 < r7) goto Le7
        Laa:
            boolean r7 = r9.mRotationTargetsDevRelease
            if (r7 != 0) goto Lb2
            int r7 = r9.mMinSdkVersion
            if (r3 <= r7) goto Le7
        Lb2:
            if (r3 > r5) goto Lb5
            goto Le7
        Lb5:
            int r4 = r4 + (-1)
            goto L3c
        Lb8:
            java.util.List<java.security.cert.X509Certificate> r2 = r6.certificates
            java.lang.Object r1 = r2.get(r1)
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            java.security.PublicKey r1 = r1.getPublicKey()
            java.lang.String r1 = r1.getAlgorithm()
            java.security.InvalidKeyException r2 = new java.security.InvalidKeyException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Unsupported key algorithm "
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r7 = " is not supported for APK Signature Scheme v3 signing"
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r5 = r5.toString()
            r2.<init>(r5)
            throw r2
        Le7:
            if (r3 <= r5) goto Lf6
            int r1 = r9.mMinSdkVersion
            if (r3 > r1) goto Lee
            goto Lf6
        Lee:
            java.security.InvalidKeyException r1 = new java.security.InvalidKeyException
            java.lang.String r2 = "Provided key algorithms not supported on all desired Android SDK versions"
            r1.<init>(r2)
            throw r1
        Lf6:
            return r0
    }

    private boolean signingLineageHas31Support() {
            r2 = this;
            com.android.apksig.SigningCertificateLineage r0 = r2.mSigningCertificateLineage
            if (r0 == 0) goto L12
            int r0 = r2.mRotationMinSdkVersion
            r1 = 33
            if (r0 < r1) goto L12
            int r0 = r2.mMinSdkVersion
            int r1 = r2.mRotationMinSdkVersion
            if (r0 >= r1) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    @Override // com.android.apksig.ApkSignerEngine, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
            r2 = this;
            r0 = 1
            r2.mClosed = r0
            r0 = 0
            r2.mAddV1SignatureRequest = r0
            r2.mInputJarManifestEntryDataRequest = r0
            r2.mOutputAndroidManifestEntryDataRequest = r0
            r2.mDebuggable = r0
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest> r1 = r2.mOutputJarEntryDigestRequests
            r1.clear()
            java.util.Map<java.lang.String, byte[]> r1 = r2.mOutputJarEntryDigests
            r1.clear()
            java.util.Map<java.lang.String, byte[]> r1 = r2.mEmittedSignatureJarEntryData
            r1.clear()
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest> r1 = r2.mOutputSignatureJarEntryDataRequests
            r1.clear()
            r2.mAddSigningBlockRequest = r0
            return
    }

    @Override // com.android.apksig.ApkSignerEngine
    public byte[] generateSourceStampCertificateDigest() throws java.security.SignatureException {
            r3 = this;
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r0 = r3.mSourceStampSignerConfig
            java.util.List r0 = r0.getCertificates()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2b
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r0 = r3.mSourceStampSignerConfig     // Catch: java.security.cert.CertificateEncodingException -> L22
            java.util.List r0 = r0.getCertificates()     // Catch: java.security.cert.CertificateEncodingException -> L22
            r1 = 0
            java.lang.Object r0 = r0.get(r1)     // Catch: java.security.cert.CertificateEncodingException -> L22
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: java.security.cert.CertificateEncodingException -> L22
            byte[] r0 = r0.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L22
            byte[] r0 = com.android.apksig.apk.ApkUtils.computeSha256DigestBytes(r0)     // Catch: java.security.cert.CertificateEncodingException -> L22
            return r0
        L22:
            r0 = move-exception
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.String r2 = "Failed to encode source stamp certificate"
            r1.<init>(r2, r0)
            throw r1
        L2b:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "No certificates configured for stamp"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.ApkSignerEngine
    public java.util.Set<java.lang.String> initWith(byte[] r12, java.util.Set<java.lang.String> r13) {
            r11 = this;
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result r0 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result
            r0.<init>()
            com.android.apksig.internal.util.Pair r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.parseManifest(r12, r13, r0)
            com.android.apksig.internal.apk.v1.DigestAlgorithm r2 = r11.mV1ContentDigestAlgorithm
            java.lang.String r2 = com.android.apksig.internal.apk.v1.V1SchemeSigner.getJcaMessageDigestAlgorithm(r2)
            java.lang.Object r3 = r1.getSecond()
            java.util.Map r3 = (java.util.Map) r3
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L7a
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r4.getKey()
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = com.android.apksig.internal.apk.v1.V1SchemeSigner.isJarEntryDigestNeededInManifest(r6)
            if (r6 == 0) goto L79
            boolean r6 = r11.isDebuggable(r5)
            if (r6 == 0) goto L79
            r6 = 0
            java.lang.Object r7 = r4.getValue()
            com.android.apksig.internal.jar.ManifestParser$Section r7 = (com.android.apksig.internal.jar.ManifestParser.Section) r7
            int r8 = r11.mMinSdkVersion
            java.lang.String r9 = "-Digest"
            r10 = 2147483647(0x7fffffff, float:NaN)
            java.util.Collection r7 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.getDigestsToVerify(r7, r9, r8, r10)
            java.util.Iterator r8 = r7.iterator()
        L59:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L70
            java.lang.Object r9 = r8.next()
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r9 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r9
            java.lang.String r10 = r9.jcaDigestAlgorithm
            boolean r10 = r10.equals(r2)
            if (r10 == 0) goto L6f
            r6 = r9
            goto L70
        L6f:
            goto L59
        L70:
            if (r6 == 0) goto L79
            java.util.Map<java.lang.String, byte[]> r8 = r11.mOutputJarEntryDigests
            byte[] r9 = r6.digest
            r8.put(r5, r9)
        L79:
            goto L1e
        L7a:
            java.util.Map<java.lang.String, byte[]> r3 = r11.mOutputJarEntryDigests
            java.util.Set r3 = r3.keySet()
            return r3
    }

    @Override // com.android.apksig.ApkSignerEngine
    public void inputApkSigningBlock(com.android.apksig.util.DataSource r10) {
            r9 = this;
            r9.checkNotClosed()
            if (r10 == 0) goto L134
            long r0 = r10.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L11
            goto L134
        L11:
            boolean r0 = r9.mOtherSignersSignaturesPreserved
            if (r0 == 0) goto L133
            r0 = 0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.mPreservedSignatureBlocks = r1
            java.util.List r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getApkSignatureBlocks(r10)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.Iterator r2 = r1.iterator()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
        L26:
            boolean r3 = r2.hasNext()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r3 == 0) goto L115
            java.lang.Object r3 = r2.next()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            com.android.apksig.internal.util.Pair r3 = (com.android.apksig.internal.util.Pair) r3     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Object r4 = r3.getSecond()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            int r4 = r4.intValue()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r5 = 1896449818(0x7109871a, float:6.810044E29)
            if (r4 != r5) goto L8e
            boolean r4 = r9.mV2SigningEnabled     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r4 == 0) goto L86
        L46:
            java.lang.Object r4 = r3.getFirst()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            byte[] r4 = (byte[]) r4     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.List r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getApkSignatureBlockSigners(r4)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            int r6 = r4.size()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r5.<init>(r6)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r9.mPreservedV2Signers = r5     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.Iterator r5 = r4.iterator()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
        L5f:
            boolean r6 = r5.hasNext()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r6 == 0) goto L84
            java.lang.Object r6 = r5.next()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            com.android.apksig.internal.util.Pair r6 = (com.android.apksig.internal.util.Pair) r6     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Object r7 = r6.getFirst()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.List r7 = (java.util.List) r7     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            boolean r7 = r9.isConfiguredWithSigner(r7)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r7 != 0) goto L83
            java.util.List<byte[]> r7 = r9.mPreservedV2Signers     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Object r8 = r6.getSecond()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            byte[] r8 = (byte[]) r8     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r7.add(r8)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r0 = 1
        L83:
            goto L5f
        L84:
            goto L113
        L86:
            java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> r4 = r9.mPreservedSignatureBlocks     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r4.add(r3)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r0 = 1
            goto L113
        L8e:
            java.lang.Object r4 = r3.getSecond()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            int r4 = r4.intValue()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r5 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            if (r4 != r5) goto L100
            boolean r4 = r9.mV3SigningEnabled     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r4 == 0) goto Lf8
        La2:
            java.lang.Object r4 = r3.getFirst()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            byte[] r4 = (byte[]) r4     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.List r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getApkSignatureBlockSigners(r4)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            int r5 = r4.size()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r6 = 1
            if (r5 > r6) goto Ld5
            int r5 = r4.size()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r5 != r6) goto L112
            r5 = 0
            java.lang.Object r5 = r4.get(r5)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            com.android.apksig.internal.util.Pair r5 = (com.android.apksig.internal.util.Pair) r5     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Object r5 = r5.getFirst()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.util.List r5 = (java.util.List) r5     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            boolean r5 = r9.isConfiguredWithSigner(r5)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r5 == 0) goto Lcd
            goto L112
        Lcd:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.String r5 = "The V3 signature scheme only supports one signer; a request was made to preserve the existing V3 signature, but the engine is configured to sign with a different signer"
            r2.<init>(r5)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            throw r2     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
        Ld5:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r5.<init>()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.String r6 = "The provided APK signing block contains "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            int r6 = r4.size()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.String r6 = " V3 signers; the V3 signature scheme only supports one signer"
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.String r5 = r5.toString()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r2.<init>(r5)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            throw r2     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
        Lf8:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.String r4 = "Preserving an existing V3 signature is not supported"
            r2.<init>(r4)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            throw r2     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
        L100:
            java.util.Set<java.lang.Integer> r4 = com.android.apksig.DefaultApkSignerEngine.DISCARDED_SIGNATURE_BLOCK_IDS     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            java.lang.Object r5 = r3.getSecond()     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            boolean r4 = r4.contains(r5)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            if (r4 != 0) goto L112
            java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> r4 = r9.mPreservedSignatureBlocks     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            r4.add(r3)     // Catch: java.io.IOException -> L126 java.security.cert.CertificateException -> L128 com.android.apksig.apk.ApkFormatException -> L12a
            goto L113
        L112:
        L113:
            goto L26
        L115:
            boolean r1 = r9.mV3SigningEnabled
            if (r1 == 0) goto L125
            if (r0 != 0) goto L11d
            goto L125
        L11d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Signature scheme V3+ only supports a single signer and cannot be appended to the existing signature scheme blocks"
            r1.<init>(r2)
            throw r1
        L125:
            return
        L126:
            r1 = move-exception
            goto L12b
        L128:
            r1 = move-exception
            goto L12b
        L12a:
            r1 = move-exception
        L12b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Unable to parse the provided signing block"
            r2.<init>(r3, r1)
            throw r2
        L133:
            return
        L134:
            return
    }

    @Override // com.android.apksig.ApkSignerEngine
    public com.android.apksig.ApkSignerEngine.InputJarEntryInstructions inputJarEntry(java.lang.String r5) {
            r4 = this;
            r4.checkNotClosed()
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = r4.getInputJarEntryOutputPolicy(r5)
            int[] r1 = com.android.apksig.DefaultApkSignerEngine.AnonymousClass1.$SwitchMap$com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy
            int r2 = r0.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L56;
                case 2: goto L4e;
                case 3: goto L2c;
                default: goto L13;
            }
        L13:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported output policy: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L2c:
            java.lang.String r1 = "META-INF/MANIFEST.MF"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L46
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r1 = new com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest
            r2 = 0
            r1.<init>(r5, r2)
            r4.mInputJarManifestEntryDataRequest = r1
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions r1 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r2 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r3 = r4.mInputJarManifestEntryDataRequest
            r1.<init>(r2, r3)
            return r1
        L46:
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions r1 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r2 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE
            r1.<init>(r2)
            return r1
        L4e:
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions r1 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r2 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT
            r1.<init>(r2)
            return r1
        L56:
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions r1 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r2 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP
            r1.<init>(r2)
            return r1
    }

    @Override // com.android.apksig.ApkSignerEngine
    public com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy inputJarEntryRemoved(java.lang.String r2) {
            r1 = this;
            r1.checkNotClosed()
            com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = r1.getInputJarEntryOutputPolicy(r2)
            return r0
    }

    @Override // com.android.apksig.ApkSignerEngine
    public boolean isEligibleForSourceStamp() {
            r1 = this;
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r0 = r1.mSourceStampSignerConfig
            if (r0 == 0) goto L12
            boolean r0 = r1.mV2SigningEnabled
            if (r0 != 0) goto L10
            boolean r0 = r1.mV3SigningEnabled
            if (r0 != 0) goto L10
            boolean r0 = r1.mV1SigningEnabled
            if (r0 == 0) goto L12
        L10:
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    @Override // com.android.apksig.ApkSignerEngine
    public void outputDone() {
            r0 = this;
            r0.checkNotClosed()
            r0.checkV1SigningDoneIfEnabled()
            r0.checkSigningBlockDoneIfEnabled()
            return
    }

    @Override // com.android.apksig.ApkSignerEngine
    public com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest outputJarEntries() throws com.android.apksig.apk.ApkFormatException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchAlgorithmException {
            r13 = this;
            r13.checkNotClosed()
            boolean r0 = r13.mV1SignaturePending
            r1 = 0
            if (r0 != 0) goto L9
            return r1
        L9:
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r13.mInputJarManifestEntryDataRequest
            if (r0 == 0) goto L35
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r13.mInputJarManifestEntryDataRequest
            boolean r0 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$400(r0)
            if (r0 == 0) goto L16
            goto L35
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Still waiting to inspect input APK's "
            java.lang.StringBuilder r1 = r1.append(r2)
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r2 = r13.mInputJarManifestEntryDataRequest
            java.lang.String r2 = r2.getEntryName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L35:
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest> r0 = r13.mOutputJarEntryDigestRequests
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L3f:
            boolean r2 = r0.hasNext()
            java.lang.String r3 = "Still waiting to inspect output APK's "
            if (r2 == 0) goto L78
            java.lang.Object r2 = r0.next()
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest r2 = (com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataDigestRequest) r2
            java.lang.String r4 = r2.getEntryName()
            boolean r5 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataDigestRequest.access$500(r2)
            if (r5 == 0) goto L61
            java.util.Map<java.lang.String, byte[]> r3 = r13.mOutputJarEntryDigests
            byte[] r5 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataDigestRequest.access$600(r2)
            r3.put(r4, r5)
            goto L3f
        L61:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L78:
            boolean r0 = r13.isEligibleForSourceStamp()
            if (r0 == 0) goto L9a
            com.android.apksig.internal.apk.v1.DigestAlgorithm r0 = r13.mV1ContentDigestAlgorithm
            java.lang.String r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.getJcaMessageDigestAlgorithm(r0)
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            byte[] r2 = r13.generateSourceStampCertificateDigest()
            r0.update(r2)
            java.util.Map<java.lang.String, byte[]> r2 = r13.mOutputJarEntryDigests
            byte[] r4 = r0.digest()
            java.lang.String r5 = "stamp-cert-sha256"
            r2.put(r5, r4)
        L9a:
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest> r0 = r13.mOutputJarEntryDigestRequests
            r0.clear()
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest> r0 = r13.mOutputSignatureJarEntryDataRequests
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        La9:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Ld7
            java.lang.Object r2 = r0.next()
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r2 = (com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest) r2
            boolean r4 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$400(r2)
            if (r4 == 0) goto Lbc
            goto La9
        Lbc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = r2.getEntryName()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Ld7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r2 = r13.mV2SigningEnabled
            if (r2 == 0) goto Le8
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
        Le8:
            boolean r2 = r13.mV3SigningEnabled
            if (r2 == 0) goto Lf4
            r2 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
        Lf4:
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r2 = r13.mInputJarManifestEntryDataRequest
            if (r2 == 0) goto Lff
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r2 = r13.mInputJarManifestEntryDataRequest
            byte[] r2 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$700(r2)
            goto L100
        Lff:
            r2 = r1
        L100:
            boolean r3 = r13.isEligibleForSourceStamp()
            if (r3 == 0) goto L113
            com.android.apksig.internal.apk.v1.DigestAlgorithm r3 = r13.mV1ContentDigestAlgorithm
            java.util.Map<java.lang.String, byte[]> r4 = r13.mOutputJarEntryDigests
            com.android.apksig.internal.apk.v1.V1SchemeSigner$OutputManifestFile r3 = com.android.apksig.internal.apk.v1.V1SchemeSigner.generateManifestFile(r3, r4, r2)
            byte[] r2 = r3.contents
            r8 = r2
            goto L114
        L113:
            r8 = r2
        L114:
            r13.checkOutputApkNotDebuggableIfDebuggableMustBeRejected()
            com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl r2 = r13.mAddV1SignatureRequest
            java.lang.String r9 = "Failed to generate v1 signature"
            if (r2 == 0) goto L1a5
            com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl r2 = r13.mAddV1SignatureRequest
            boolean r2 = com.android.apksig.DefaultApkSignerEngine.OutputJarSignatureRequestImpl.access$800(r2)
            if (r2 != 0) goto L127
            goto L1a5
        L127:
            com.android.apksig.internal.apk.v1.DigestAlgorithm r2 = r13.mV1ContentDigestAlgorithm
            java.util.Map<java.lang.String, byte[]> r3 = r13.mOutputJarEntryDigests
            com.android.apksig.internal.apk.v1.V1SchemeSigner$OutputManifestFile r2 = com.android.apksig.internal.apk.v1.V1SchemeSigner.generateManifestFile(r2, r3, r8)
            java.util.Map<java.lang.String, byte[]> r3 = r13.mEmittedSignatureJarEntryData
            java.lang.String r4 = "META-INF/MANIFEST.MF"
            java.lang.Object r3 = r3.get(r4)
            byte[] r3 = (byte[]) r3
            byte[] r4 = r2.contents
            boolean r4 = java.util.Arrays.equals(r4, r3)
            if (r4 != 0) goto L153
            java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig> r4 = r13.mV1SignerConfigs     // Catch: java.security.cert.CertificateException -> L14c
            com.android.apksig.internal.apk.v1.DigestAlgorithm r5 = r13.mV1ContentDigestAlgorithm     // Catch: java.security.cert.CertificateException -> L14c
            java.lang.String r6 = r13.mCreatedBy     // Catch: java.security.cert.CertificateException -> L14c
            java.util.List r4 = com.android.apksig.internal.apk.v1.V1SchemeSigner.signManifest(r4, r5, r0, r6, r2)     // Catch: java.security.cert.CertificateException -> L14c
            goto L1b5
        L14c:
            r1 = move-exception
            java.security.SignatureException r4 = new java.security.SignatureException
            r4.<init>(r9, r1)
            throw r4
        L153:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Map<java.lang.String, byte[]> r5 = r13.mEmittedSignatureJarEntryData
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L162:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L19e
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r9 = r6.getValue()
            byte[] r9 = (byte[]) r9
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest> r10 = r13.mOutputSignatureJarEntryDataRequests
            java.lang.Object r10 = r10.get(r7)
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r10 = (com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest) r10
            if (r10 != 0) goto L18c
            com.android.apksig.internal.util.Pair r11 = com.android.apksig.internal.util.Pair.of(r7, r9)
            r4.add(r11)
            goto L162
        L18c:
            byte[] r11 = com.android.apksig.DefaultApkSignerEngine.GetJarEntryDataRequest.access$700(r10)
            boolean r12 = java.util.Arrays.equals(r9, r11)
            if (r12 != 0) goto L19d
            com.android.apksig.internal.util.Pair r12 = com.android.apksig.internal.util.Pair.of(r7, r9)
            r4.add(r12)
        L19d:
            goto L162
        L19e:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L1b5
            return r1
        L1a5:
            java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig> r2 = r13.mV1SignerConfigs     // Catch: java.security.cert.CertificateException -> L1fc
            com.android.apksig.internal.apk.v1.DigestAlgorithm r3 = r13.mV1ContentDigestAlgorithm     // Catch: java.security.cert.CertificateException -> L1fc
            java.util.Map<java.lang.String, byte[]> r4 = r13.mOutputJarEntryDigests     // Catch: java.security.cert.CertificateException -> L1fc
            java.lang.String r7 = r13.mCreatedBy     // Catch: java.security.cert.CertificateException -> L1fc
            r5 = r0
            r6 = r8
            java.util.List r2 = com.android.apksig.internal.apk.v1.V1SchemeSigner.sign(r2, r3, r4, r5, r6, r7)     // Catch: java.security.cert.CertificateException -> L1fc
            r4 = r2
        L1b5:
            boolean r2 = r4.isEmpty()
            if (r2 == 0) goto L1bf
            r2 = 0
            r13.mV1SignaturePending = r2
            return r1
        L1bf:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r4.size()
            r2.<init>(r3)
            java.util.Iterator r3 = r4.iterator()
        L1cc:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L1f2
            java.lang.Object r5 = r3.next()
            com.android.apksig.internal.util.Pair r5 = (com.android.apksig.internal.util.Pair) r5
            java.lang.Object r6 = r5.getFirst()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r5.getSecond()
            byte[] r7 = (byte[]) r7
            com.android.apksig.ApkSignerEngine$OutputJarSignatureRequest$JarEntry r9 = new com.android.apksig.ApkSignerEngine$OutputJarSignatureRequest$JarEntry
            r9.<init>(r6, r7)
            r2.add(r9)
            java.util.Map<java.lang.String, byte[]> r9 = r13.mEmittedSignatureJarEntryData
            r9.put(r6, r7)
            goto L1cc
        L1f2:
            com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl r3 = new com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl
            r3.<init>(r2, r1)
            r13.mAddV1SignatureRequest = r3
            com.android.apksig.DefaultApkSignerEngine$OutputJarSignatureRequestImpl r1 = r13.mAddV1SignatureRequest
            return r1
        L1fc:
            r1 = move-exception
            java.security.SignatureException r2 = new java.security.SignatureException
            r2.<init>(r9, r1)
            throw r2
    }

    @Override // com.android.apksig.ApkSignerEngine
    public com.android.apksig.ApkSignerEngine.InspectJarEntryRequest outputJarEntry(java.lang.String r7) {
            r6 = this;
            r6.checkNotClosed()
            r6.invalidateV2Signature()
            boolean r0 = r6.isDebuggable(r7)
            if (r0 != 0) goto Lf
            r6.forgetOutputApkDebuggableStatus()
        Lf:
            boolean r0 = r6.mV1SigningEnabled
            r1 = 0
            if (r0 != 0) goto L25
            boolean r0 = r6.isDebuggable(r7)
            if (r0 != 0) goto L24
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = new com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest
            r0.<init>(r7, r1)
            r6.mOutputAndroidManifestEntryDataRequest = r0
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = r6.mOutputAndroidManifestEntryDataRequest
            return r0
        L24:
            return r1
        L25:
            boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.isJarEntryDigestNeededInManifest(r7)
            if (r0 == 0) goto L68
            r6.invalidateV1Signature()
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest r0 = new com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest
            com.android.apksig.internal.apk.v1.DigestAlgorithm r2 = r6.mV1ContentDigestAlgorithm
            java.lang.String r2 = com.android.apksig.internal.apk.v1.V1SchemeSigner.getJcaMessageDigestAlgorithm(r2)
            r0.<init>(r7, r2, r1)
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest> r2 = r6.mOutputJarEntryDigestRequests
            r2.put(r7, r0)
            java.util.Map<java.lang.String, byte[]> r2 = r6.mOutputJarEntryDigests
            r2.remove(r7)
            boolean r2 = r6.mDebuggableApkPermitted
            if (r2 != 0) goto L67
            java.lang.String r2 = "AndroidManifest.xml"
            boolean r2 = r2.equals(r7)
            if (r2 == 0) goto L67
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r2 = new com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest
            r2.<init>(r7, r1)
            r6.mOutputAndroidManifestEntryDataRequest = r2
            com.android.apksig.DefaultApkSignerEngine$CompoundInspectJarEntryRequest r2 = new com.android.apksig.DefaultApkSignerEngine$CompoundInspectJarEntryRequest
            r3 = 2
            com.android.apksig.ApkSignerEngine$InspectJarEntryRequest[] r3 = new com.android.apksig.ApkSignerEngine.InspectJarEntryRequest[r3]
            r4 = 0
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r5 = r6.mOutputAndroidManifestEntryDataRequest
            r3[r4] = r5
            r4 = 1
            r3[r4] = r0
            r2.<init>(r7, r3, r1)
            return r2
        L67:
            return r0
        L68:
            java.util.Set<java.lang.String> r0 = r6.mSignatureExpectedOutputJarEntryNames
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L9c
            r6.invalidateV1Signature()
            java.lang.String r0 = "META-INF/MANIFEST.MF"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L83
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = new com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest
            r0.<init>(r7, r1)
            r6.mInputJarManifestEntryDataRequest = r0
            goto L94
        L83:
            java.util.Map<java.lang.String, byte[]> r0 = r6.mEmittedSignatureJarEntryData
            boolean r0 = r0.containsKey(r7)
            if (r0 == 0) goto L92
            com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest r0 = new com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest
            r0.<init>(r7, r1)
            r1 = r0
            goto L93
        L92:
        L93:
            r0 = r1
        L94:
            if (r0 == 0) goto L9b
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest> r1 = r6.mOutputSignatureJarEntryDataRequests
            r1.put(r7, r0)
        L9b:
            return r0
        L9c:
            return r1
    }

    @Override // com.android.apksig.ApkSignerEngine
    public void outputJarEntryRemoved(java.lang.String r2) {
            r1 = this;
            r1.checkNotClosed()
            r1.invalidateV2Signature()
            boolean r0 = r1.mV1SigningEnabled
            if (r0 != 0) goto Lb
            return
        Lb:
            boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.isJarEntryDigestNeededInManifest(r2)
            if (r0 == 0) goto L24
            r1.invalidateV1Signature()
            java.util.Map<java.lang.String, byte[]> r0 = r1.mOutputJarEntryDigests
            r0.remove(r2)
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataDigestRequest> r0 = r1.mOutputJarEntryDigestRequests
            r0.remove(r2)
            java.util.Map<java.lang.String, com.android.apksig.DefaultApkSignerEngine$GetJarEntryDataRequest> r0 = r1.mOutputSignatureJarEntryDataRequests
            r0.remove(r2)
            return
        L24:
            java.util.Set<java.lang.String> r0 = r1.mSignatureExpectedOutputJarEntryNames
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L30
            r1.invalidateV1Signature()
            return
        L30:
            return
    }

    @Override // com.android.apksig.ApkSignerEngine
    @java.lang.Deprecated
    public com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest outputZipSections(com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3, com.android.apksig.util.DataSource r4) throws java.io.IOException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchAlgorithmException {
            r1 = this;
            r0 = 0
            com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl r0 = r1.outputZipSectionsInternal(r2, r3, r4, r0)
            return r0
    }

    @Override // com.android.apksig.ApkSignerEngine
    public com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest2 outputZipSections2(com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3, com.android.apksig.util.DataSource r4) throws java.io.IOException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchAlgorithmException {
            r1 = this;
            r0 = 1
            com.android.apksig.DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl r0 = r1.outputZipSectionsInternal(r2, r3, r4, r0)
            return r0
    }

    public byte[] produceV4Signature(com.android.apksig.util.DataSource r4, java.io.OutputStream r5) throws java.security.SignatureException {
            r3 = this;
            if (r5 == 0) goto L28
            com.android.apksig.internal.apk.v4.V4SchemeSigner$SignerConfig r0 = r3.createV4SignerConfig()     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            com.android.apksig.internal.util.Pair r1 = com.android.apksig.internal.apk.v4.V4SchemeSigner.generateV4Signature(r4, r0)     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            java.lang.Object r2 = r1.getFirst()     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            com.android.apksig.internal.apk.v4.V4Signature r2 = (com.android.apksig.internal.apk.v4.V4Signature) r2     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            r2.writeTo(r5)     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            java.lang.Object r2 = r1.getSecond()     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            byte[] r2 = (byte[]) r2     // Catch: java.security.NoSuchAlgorithmException -> L1b java.io.IOException -> L1d java.security.InvalidKeyException -> L1f
            return r2
        L1b:
            r0 = move-exception
            goto L20
        L1d:
            r0 = move-exception
            goto L20
        L1f:
            r0 = move-exception
        L20:
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.String r2 = "V4 signing failed"
            r1.<init>(r2, r0)
            throw r1
        L28:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "Missing V4 output streams."
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.ApkSignerEngine
    public void setExecutor(com.android.apksig.util.RunnablesExecutor r1) {
            r0 = this;
            r0.mExecutor = r1
            return
    }

    @Override // com.android.apksig.ApkSignerEngine
    public void signV4(com.android.apksig.util.DataSource r4, java.io.File r5, boolean r6) throws java.security.SignatureException {
            r3 = this;
            if (r5 != 0) goto Ld
            if (r6 == 0) goto L5
            return
        L5:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "Missing V4 output file."
            r0.<init>(r1)
            throw r0
        Ld:
            com.android.apksig.internal.apk.v4.V4SchemeSigner$SignerConfig r0 = r3.createV4SignerConfig()     // Catch: java.security.NoSuchAlgorithmException -> L16 java.io.IOException -> L18 java.security.InvalidKeyException -> L1a
            com.android.apksig.internal.apk.v4.V4SchemeSigner.generateV4Signature(r4, r0, r5)     // Catch: java.security.NoSuchAlgorithmException -> L16 java.io.IOException -> L18 java.security.InvalidKeyException -> L1a
            return
        L16:
            r0 = move-exception
            goto L1b
        L18:
            r0 = move-exception
            goto L1b
        L1a:
            r0 = move-exception
        L1b:
            if (r6 == 0) goto L1e
            return
        L1e:
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.String r2 = "V4 signing failed"
            r1.<init>(r2, r0)
            throw r1
    }
}
