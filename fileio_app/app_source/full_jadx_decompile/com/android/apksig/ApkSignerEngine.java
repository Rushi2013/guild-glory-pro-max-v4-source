package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public interface ApkSignerEngine extends java.io.Closeable {

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class InputJarEntryInstructions {
        private final com.android.apksig.ApkSignerEngine.InspectJarEntryRequest mInspectJarEntryRequest;
        private final com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy mOutputPolicy;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public enum OutputPolicy extends java.lang.Enum<com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy> {
            private static final /* synthetic */ com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy[] $VALUES = null;
            public static final com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy OUTPUT = null;
            public static final com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy OUTPUT_BY_ENGINE = null;
            public static final com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy SKIP = null;

            private static /* synthetic */ com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy[] $values() {
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r1 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r2 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[] r0 = new com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy[]{r0, r1, r2}
                    return r0
            }

            static {
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy
                    java.lang.String r1 = "SKIP"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP = r0
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy
                    java.lang.String r1 = "OUTPUT"
                    r2 = 1
                    r0.<init>(r1, r2)
                    com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT = r0
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = new com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy
                    java.lang.String r1 = "OUTPUT_BY_ENGINE"
                    r2 = 2
                    r0.<init>(r1, r2)
                    com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE = r0
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[] r0 = $values()
                    com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.$VALUES = r0
                    return
            }

            OutputPolicy(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy valueOf(java.lang.String r1) {
                    java.lang.Class<com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy> r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.class
                    java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = (com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy) r0
                    return r0
            }

            public static com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy[] values() {
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[] r0 = com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[] r0 = (com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy[]) r0
                    return r0
            }
        }

        public InputJarEntryInstructions(com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        public InputJarEntryInstructions(com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy r1, com.android.apksig.ApkSignerEngine.InspectJarEntryRequest r2) {
                r0 = this;
                r0.<init>()
                r0.mOutputPolicy = r1
                r0.mInspectJarEntryRequest = r2
                return
        }

        public com.android.apksig.ApkSignerEngine.InspectJarEntryRequest getInspectJarEntryRequest() {
                r1 = this;
                com.android.apksig.ApkSignerEngine$InspectJarEntryRequest r0 = r1.mInspectJarEntryRequest
                return r0
        }

        public com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy getOutputPolicy() {
                r1 = this;
                com.android.apksig.ApkSignerEngine$InputJarEntryInstructions$OutputPolicy r0 = r1.mOutputPolicy
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public interface InspectJarEntryRequest {
        void done();

        com.android.apksig.util.DataSink getDataSink();

        java.lang.String getEntryName();
    }

    @java.lang.Deprecated
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public interface OutputApkSigningBlockRequest {
        void done();

        byte[] getApkSigningBlock();
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public interface OutputApkSigningBlockRequest2 {
        void done();

        byte[] getApkSigningBlock();

        int getPaddingSizeBeforeApkSigningBlock();
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public interface OutputJarSignatureRequest {

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class JarEntry {
            private final byte[] mData;
            private final java.lang.String mName;

            public JarEntry(java.lang.String r2, byte[] r3) {
                    r1 = this;
                    r1.<init>()
                    r1.mName = r2
                    java.lang.Object r0 = r3.clone()
                    byte[] r0 = (byte[]) r0
                    r1.mData = r0
                    return
            }

            public byte[] getData() {
                    r1 = this;
                    byte[] r0 = r1.mData
                    java.lang.Object r0 = r0.clone()
                    byte[] r0 = (byte[]) r0
                    return r0
            }

            public java.lang.String getName() {
                    r1 = this;
                    java.lang.String r0 = r1.mName
                    return r0
            }
        }

        void done();

        java.util.List<com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest.JarEntry> getAdditionalJarEntries();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    default byte[] generateSourceStampCertificateDigest() throws java.security.SignatureException {
            r1 = this;
            r0 = 0
            byte[] r0 = new byte[r0]
            return r0
    }

    default java.util.Set<java.lang.String> initWith(byte[] r3, java.util.Set<java.lang.String> r4) {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "initWith method is not implemented"
            r0.<init>(r1)
            throw r0
    }

    void inputApkSigningBlock(com.android.apksig.util.DataSource r1) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.lang.IllegalStateException;

    com.android.apksig.ApkSignerEngine.InputJarEntryInstructions inputJarEntry(java.lang.String r1) throws java.lang.IllegalStateException;

    com.android.apksig.ApkSignerEngine.InputJarEntryInstructions.OutputPolicy inputJarEntryRemoved(java.lang.String r1) throws java.lang.IllegalStateException;

    default boolean isEligibleForSourceStamp() {
            r1 = this;
            r0 = 0
            return r0
    }

    void outputDone() throws java.lang.IllegalStateException;

    com.android.apksig.ApkSignerEngine.OutputJarSignatureRequest outputJarEntries() throws com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.lang.IllegalStateException;

    com.android.apksig.ApkSignerEngine.InspectJarEntryRequest outputJarEntry(java.lang.String r1) throws java.lang.IllegalStateException;

    void outputJarEntryRemoved(java.lang.String r1) throws java.lang.IllegalStateException;

    @java.lang.Deprecated
    com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest outputZipSections(com.android.apksig.util.DataSource r1, com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.lang.IllegalStateException;

    com.android.apksig.ApkSignerEngine.OutputApkSigningBlockRequest2 outputZipSections2(com.android.apksig.util.DataSource r1, com.android.apksig.util.DataSource r2, com.android.apksig.util.DataSource r3) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.lang.IllegalStateException;

    default void setExecutor(com.android.apksig.util.RunnablesExecutor r3) {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "setExecutor method is not implemented"
            r0.<init>(r1)
            throw r0
    }

    void signV4(com.android.apksig.util.DataSource r1, java.io.File r2, boolean r3) throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException, java.io.IOException;
}
