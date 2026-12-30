package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SigningCertificateLineage {
    private static final int CURRENT_VERSION = 1;
    private static final int FIRST_VERSION = 1;
    public static final int MAGIC = 1056913873;
    private static final int PAST_CERT_AUTH = 16;
    private static final int PAST_CERT_INSTALLED_DATA = 1;
    private static final int PAST_CERT_PERMISSION = 4;
    private static final int PAST_CERT_ROLLBACK = 8;
    private static final int PAST_CERT_SHARED_USER_ID = 2;
    private final int mMinSdkVersion;
    private final java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode> mSigningLineage;

    /* renamed from: com.android.apksig.SigningCertificateLineage$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Builder {
        private int mMinSdkVersion;
        private com.android.apksig.SigningCertificateLineage.SignerCapabilities mNewCapabilities;
        private final com.android.apksig.SigningCertificateLineage.SignerConfig mNewSignerConfig;
        private com.android.apksig.SigningCertificateLineage.SignerCapabilities mOriginalCapabilities;
        private final com.android.apksig.SigningCertificateLineage.SignerConfig mOriginalSignerConfig;

        public Builder(com.android.apksig.SigningCertificateLineage.SignerConfig r3, com.android.apksig.SigningCertificateLineage.SignerConfig r4) {
                r2 = this;
                r2.<init>()
                if (r3 == 0) goto Lc
                if (r4 == 0) goto Lc
                r2.mOriginalSignerConfig = r3
                r2.mNewSignerConfig = r4
                return
            Lc:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "Can't pass null SignerConfigs when constructing a new SigningCertificateLineage"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.SigningCertificateLineage build() throws java.security.cert.CertificateEncodingException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
                r5 = this;
                int r0 = r5.mMinSdkVersion
                r1 = 28
                if (r0 >= r1) goto L8
                r5.mMinSdkVersion = r1
            L8:
                com.android.apksig.SigningCertificateLineage$SignerCapabilities r0 = r5.mOriginalCapabilities
                if (r0 != 0) goto L17
                com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder r0 = new com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder
                r0.<init>()
                com.android.apksig.SigningCertificateLineage$SignerCapabilities r0 = r0.build()
                r5.mOriginalCapabilities = r0
            L17:
                com.android.apksig.SigningCertificateLineage$SignerCapabilities r0 = r5.mNewCapabilities
                if (r0 != 0) goto L26
                com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder r0 = new com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder
                r0.<init>()
                com.android.apksig.SigningCertificateLineage$SignerCapabilities r0 = r0.build()
                r5.mNewCapabilities = r0
            L26:
                int r0 = r5.mMinSdkVersion
                com.android.apksig.SigningCertificateLineage$SignerConfig r1 = r5.mOriginalSignerConfig
                com.android.apksig.SigningCertificateLineage$SignerCapabilities r2 = r5.mOriginalCapabilities
                com.android.apksig.SigningCertificateLineage$SignerConfig r3 = r5.mNewSignerConfig
                com.android.apksig.SigningCertificateLineage$SignerCapabilities r4 = r5.mNewCapabilities
                com.android.apksig.SigningCertificateLineage r0 = com.android.apksig.SigningCertificateLineage.access$600(r0, r1, r2, r3, r4)
                return r0
        }

        public com.android.apksig.SigningCertificateLineage.Builder setMinSdkVersion(int r1) {
                r0 = this;
                r0.mMinSdkVersion = r1
                return r0
        }

        public com.android.apksig.SigningCertificateLineage.Builder setNewCapabilities(com.android.apksig.SigningCertificateLineage.SignerCapabilities r3) {
                r2 = this;
                if (r3 == 0) goto L5
                r2.mNewCapabilities = r3
                return r2
            L5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "signerCapabilities == null"
                r0.<init>(r1)
                throw r0
        }

        public com.android.apksig.SigningCertificateLineage.Builder setOriginalCapabilities(com.android.apksig.SigningCertificateLineage.SignerCapabilities r3) {
                r2 = this;
                if (r3 == 0) goto L5
                r2.mOriginalCapabilities = r3
                return r2
            L5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "signerCapabilities == null"
                r0.<init>(r1)
                throw r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerCapabilities {
        private final int mCallerConfiguredFlags;
        private final int mFlags;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class Builder {
            private int mCallerConfiguredFlags;
            private int mFlags;

            public Builder() {
                    r1 = this;
                    r1.<init>()
                    int r0 = com.android.apksig.SigningCertificateLineage.access$100()
                    r1.mFlags = r0
                    return
            }

            public Builder(int r1) {
                    r0 = this;
                    r0.<init>()
                    r0.mFlags = r1
                    return
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities build() {
                    r4 = this;
                    com.android.apksig.SigningCertificateLineage$SignerCapabilities r0 = new com.android.apksig.SigningCertificateLineage$SignerCapabilities
                    int r1 = r4.mFlags
                    int r2 = r4.mCallerConfiguredFlags
                    r3 = 0
                    r0.<init>(r1, r2, r3)
                    return r0
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities.Builder setAuth(boolean r2) {
                    r1 = this;
                    int r0 = r1.mCallerConfiguredFlags
                    r0 = r0 | 16
                    r1.mCallerConfiguredFlags = r0
                    if (r2 == 0) goto Lf
                    int r0 = r1.mFlags
                    r0 = r0 | 16
                    r1.mFlags = r0
                    goto L15
                Lf:
                    int r0 = r1.mFlags
                    r0 = r0 & (-17)
                    r1.mFlags = r0
                L15:
                    return r1
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities.Builder setCallerConfiguredCapabilities(com.android.apksig.SigningCertificateLineage.SignerCapabilities r4) {
                    r3 = this;
                    int r0 = r3.mFlags
                    int r1 = com.android.apksig.SigningCertificateLineage.SignerCapabilities.access$200(r4)
                    int r1 = ~r1
                    r0 = r0 & r1
                    int r1 = com.android.apksig.SigningCertificateLineage.SignerCapabilities.access$300(r4)
                    int r2 = com.android.apksig.SigningCertificateLineage.SignerCapabilities.access$200(r4)
                    r1 = r1 & r2
                    r0 = r0 | r1
                    r3.mFlags = r0
                    return r3
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities.Builder setInstalledData(boolean r2) {
                    r1 = this;
                    int r0 = r1.mCallerConfiguredFlags
                    r0 = r0 | 1
                    r1.mCallerConfiguredFlags = r0
                    if (r2 == 0) goto Lf
                    int r0 = r1.mFlags
                    r0 = r0 | 1
                    r1.mFlags = r0
                    goto L15
                Lf:
                    int r0 = r1.mFlags
                    r0 = r0 & (-2)
                    r1.mFlags = r0
                L15:
                    return r1
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities.Builder setPermission(boolean r2) {
                    r1 = this;
                    int r0 = r1.mCallerConfiguredFlags
                    r0 = r0 | 4
                    r1.mCallerConfiguredFlags = r0
                    if (r2 == 0) goto Lf
                    int r0 = r1.mFlags
                    r0 = r0 | 4
                    r1.mFlags = r0
                    goto L15
                Lf:
                    int r0 = r1.mFlags
                    r0 = r0 & (-5)
                    r1.mFlags = r0
                L15:
                    return r1
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities.Builder setRollback(boolean r2) {
                    r1 = this;
                    int r0 = r1.mCallerConfiguredFlags
                    r0 = r0 | 8
                    r1.mCallerConfiguredFlags = r0
                    if (r2 == 0) goto Lf
                    int r0 = r1.mFlags
                    r0 = r0 | 8
                    r1.mFlags = r0
                    goto L15
                Lf:
                    int r0 = r1.mFlags
                    r0 = r0 & (-9)
                    r1.mFlags = r0
                L15:
                    return r1
            }

            public com.android.apksig.SigningCertificateLineage.SignerCapabilities.Builder setSharedUid(boolean r2) {
                    r1 = this;
                    int r0 = r1.mCallerConfiguredFlags
                    r0 = r0 | 2
                    r1.mCallerConfiguredFlags = r0
                    if (r2 == 0) goto Lf
                    int r0 = r1.mFlags
                    r0 = r0 | 2
                    r1.mFlags = r0
                    goto L15
                Lf:
                    int r0 = r1.mFlags
                    r0 = r0 & (-3)
                    r1.mFlags = r0
                L15:
                    return r1
            }
        }

        private SignerCapabilities(int r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        private SignerCapabilities(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.mFlags = r1
                r0.mCallerConfiguredFlags = r2
                return
        }

        /* synthetic */ SignerCapabilities(int r1, int r2, com.android.apksig.SigningCertificateLineage.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        static /* synthetic */ int access$000(com.android.apksig.SigningCertificateLineage.SignerCapabilities r1) {
                int r0 = r1.getFlags()
                return r0
        }

        static /* synthetic */ int access$200(com.android.apksig.SigningCertificateLineage.SignerCapabilities r1) {
                int r0 = r1.mCallerConfiguredFlags
                return r0
        }

        static /* synthetic */ int access$300(com.android.apksig.SigningCertificateLineage.SignerCapabilities r1) {
                int r0 = r1.mFlags
                return r0
        }

        private int getFlags() {
                r1 = this;
                int r0 = r1.mFlags
                return r0
        }

        public boolean equals(com.android.apksig.SigningCertificateLineage.SignerCapabilities r3) {
                r2 = this;
                int r0 = r2.mFlags
                int r1 = r3.mFlags
                if (r0 != r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        public boolean hasAuth() {
                r1 = this;
                int r0 = r1.mFlags
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        public boolean hasInstalledData() {
                r2 = this;
                int r0 = r2.mFlags
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto L7
                goto L8
            L7:
                r1 = 0
            L8:
                return r1
        }

        public boolean hasPermission() {
                r1 = this;
                int r0 = r1.mFlags
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        public boolean hasRollback() {
                r1 = this;
                int r0 = r1.mFlags
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        public boolean hasSharedUid() {
                r1 = this;
                int r0 = r1.mFlags
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerConfig {
        private final java.security.cert.X509Certificate mCertificate;
        private final java.security.PrivateKey mPrivateKey;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class Builder {
            private final java.security.cert.X509Certificate mCertificate;
            private final java.security.PrivateKey mPrivateKey;

            public Builder(java.security.PrivateKey r1, java.security.cert.X509Certificate r2) {
                    r0 = this;
                    r0.<init>()
                    r0.mPrivateKey = r1
                    r0.mCertificate = r2
                    return
            }

            public com.android.apksig.SigningCertificateLineage.SignerConfig build() {
                    r4 = this;
                    com.android.apksig.SigningCertificateLineage$SignerConfig r0 = new com.android.apksig.SigningCertificateLineage$SignerConfig
                    java.security.PrivateKey r1 = r4.mPrivateKey
                    java.security.cert.X509Certificate r2 = r4.mCertificate
                    r3 = 0
                    r0.<init>(r1, r2, r3)
                    return r0
            }
        }

        private SignerConfig(java.security.PrivateKey r1, java.security.cert.X509Certificate r2) {
                r0 = this;
                r0.<init>()
                r0.mPrivateKey = r1
                r0.mCertificate = r2
                return
        }

        /* synthetic */ SignerConfig(java.security.PrivateKey r1, java.security.cert.X509Certificate r2, com.android.apksig.SigningCertificateLineage.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public java.security.cert.X509Certificate getCertificate() {
                r1 = this;
                java.security.cert.X509Certificate r0 = r1.mCertificate
                return r0
        }

        public java.security.PrivateKey getPrivateKey() {
                r1 = this;
                java.security.PrivateKey r0 = r1.mPrivateKey
                return r0
        }
    }

    private SigningCertificateLineage(int r1, java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode> r2) {
            r0 = this;
            r0.<init>()
            r0.mMinSdkVersion = r1
            r0.mSigningLineage = r2
            return
    }

    static /* synthetic */ int access$100() {
            int r0 = calculateDefaultFlags()
            return r0
    }

    static /* synthetic */ com.android.apksig.SigningCertificateLineage access$600(int r1, com.android.apksig.SigningCertificateLineage.SignerConfig r2, com.android.apksig.SigningCertificateLineage.SignerCapabilities r3, com.android.apksig.SigningCertificateLineage.SignerConfig r4, com.android.apksig.SigningCertificateLineage.SignerCapabilities r5) throws java.security.cert.CertificateEncodingException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            com.android.apksig.SigningCertificateLineage r0 = createSigningLineage(r1, r2, r3, r4, r5)
            return r0
    }

    private static int calculateDefaultFlags() {
            r0 = 23
            return r0
    }

    private static int calculateMinSdkVersion(java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode> r4) {
            if (r4 == 0) goto L23
            r0 = 28
            java.util.Iterator r1 = r4.iterator()
        L8:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r2 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r2
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = r2.sigAlgorithm
            if (r3 == 0) goto L21
            com.android.apksig.internal.apk.SignatureAlgorithm r3 = r2.sigAlgorithm
            int r3 = r3.getMinSdkVersion()
            if (r3 <= r0) goto L21
            r0 = r3
        L21:
            goto L8
        L22:
            return r0
        L23:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Can't calculate minimum SDK version of null nodes"
            r0.<init>(r1)
            throw r0
    }

    public static com.android.apksig.SigningCertificateLineage consolidateLineages(java.util.List<com.android.apksig.SigningCertificateLineage> r7) {
            if (r7 == 0) goto L5e
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L9
            goto L5e
        L9:
            r0 = 0
            r1 = 0
            r2 = 0
        Lc:
            int r3 = r7.size()
            if (r2 >= r3) goto L23
            java.lang.Object r3 = r7.get(r2)
            com.android.apksig.SigningCertificateLineage r3 = (com.android.apksig.SigningCertificateLineage) r3
            int r3 = r3.size()
            if (r3 <= r1) goto L20
            r0 = r2
            r1 = r3
        L20:
            int r2 = r2 + 1
            goto Lc
        L23:
            java.lang.Object r2 = r7.get(r0)
            com.android.apksig.SigningCertificateLineage r2 = (com.android.apksig.SigningCertificateLineage) r2
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r2.mSigningLineage
            r3 = 0
        L2c:
            int r4 = r7.size()
            if (r3 >= r4) goto L57
            if (r3 != r0) goto L35
            goto L4c
        L35:
            java.lang.Object r4 = r7.get(r3)
            com.android.apksig.SigningCertificateLineage r4 = (com.android.apksig.SigningCertificateLineage) r4
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r4 = r4.mSigningLineage
            r5 = 0
            int r6 = r4.size()
            java.util.List r5 = r2.subList(r5, r6)
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L4f
        L4c:
            int r3 = r3 + 1
            goto L2c
        L4f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Inconsistent SigningCertificateLineages. Not all lineages are subsets of each other."
            r5.<init>(r6)
            throw r5
        L57:
            java.lang.Object r3 = r7.get(r0)
            com.android.apksig.SigningCertificateLineage r3 = (com.android.apksig.SigningCertificateLineage) r3
            return r3
        L5e:
            r0 = 0
            return r0
    }

    private static com.android.apksig.SigningCertificateLineage createSigningLineage(int r2, com.android.apksig.SigningCertificateLineage.SignerConfig r3, com.android.apksig.SigningCertificateLineage.SignerCapabilities r4, com.android.apksig.SigningCertificateLineage.SignerConfig r5, com.android.apksig.SigningCertificateLineage.SignerCapabilities r6) throws java.security.cert.CertificateEncodingException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            com.android.apksig.SigningCertificateLineage r0 = new com.android.apksig.SigningCertificateLineage
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.<init>(r2, r1)
            com.android.apksig.SigningCertificateLineage r0 = r0.spawnFirstDescendant(r3, r4)
            com.android.apksig.SigningCertificateLineage r1 = r0.spawnDescendant(r3, r5, r6)
            return r1
    }

    private com.android.apksig.internal.apk.SignatureAlgorithm getSignatureAlgorithm(com.android.apksig.SigningCertificateLineage.SignerConfig r4) throws java.security.InvalidKeyException {
            r3 = this;
            java.security.cert.X509Certificate r0 = r4.getCertificate()
            java.security.PublicKey r0 = r0.getPublicKey()
            int r1 = r3.mMinSdkVersion
            r2 = 0
            java.util.List r1 = com.android.apksig.internal.apk.v3.V3SchemeSigner.getSuggestedSignatureAlgorithms(r0, r1, r2, r2)
            java.lang.Object r2 = r1.get(r2)
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = (com.android.apksig.internal.apk.SignatureAlgorithm) r2
            return r2
    }

    private static com.android.apksig.SigningCertificateLineage read(java.nio.ByteBuffer r2) throws java.io.IOException {
            com.android.apksig.internal.apk.ApkSigningBlockUtils.checkByteOrderLittleEndian(r2)
            int r0 = r2.remaining()
            r1 = 8
            if (r0 < r1) goto L25
            int r0 = r2.getInt()
            r1 = 1056913873(0x3eff39d1, float:0.49848798)
            if (r0 != r1) goto L1d
            int r0 = r2.getInt()
            com.android.apksig.SigningCertificateLineage r0 = read(r2, r0)
            return r0
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Improper SigningCertificateLineage format: MAGIC header mismatch."
            r0.<init>(r1)
            throw r0
        L25:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Improper SigningCertificateLineage format: insufficient data for header."
            r0.<init>(r1)
            throw r0
    }

    private static com.android.apksig.SigningCertificateLineage read(java.nio.ByteBuffer r3, int r4) throws java.io.IOException {
            switch(r4) {
                case 1: goto Lb;
                default: goto L3;
            }
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Improper SigningCertificateLineage format: unrecognized version."
            r0.<init>(r1)
            throw r0
        Lb:
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r3)     // Catch: com.android.apksig.apk.ApkFormatException -> L1e
            java.util.List r0 = com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.readSigningCertificateLineage(r0)     // Catch: com.android.apksig.apk.ApkFormatException -> L1e
            int r1 = calculateMinSdkVersion(r0)     // Catch: com.android.apksig.apk.ApkFormatException -> L1e
            com.android.apksig.SigningCertificateLineage r2 = new com.android.apksig.SigningCertificateLineage     // Catch: com.android.apksig.apk.ApkFormatException -> L1e
            r2.<init>(r1, r0)     // Catch: com.android.apksig.apk.ApkFormatException -> L1e
            return r2
        L1e:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Unable to read list of signing certificate nodes in SigningCertificateLineage"
            r1.<init>(r2, r0)
            throw r1
    }

    public static com.android.apksig.SigningCertificateLineage readFromApkDataSource(com.android.apksig.util.DataSource r10) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            com.android.apksig.apk.ApkUtils$ZipSections r0 = com.android.apksig.apk.ApkUtils.findZipSections(r10)     // Catch: com.android.apksig.zip.ZipFormatException -> L98
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r2 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1e
            r3 = 31
            r2.<init>(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1e
            r3 = 462663009(0x1b93ad61, float:2.4431154E-22)
            com.android.apksig.internal.apk.SignatureInfo r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r10, r0, r3, r2)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1e
            r1.add(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L1e
            goto L1f
        L1e:
            r2 = move-exception
        L1f:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r2 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L32
            r3 = 3
            r2.<init>(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L32
            r3 = -262969152(0xfffffffff05368c0, float:-2.6171189E29)
            com.android.apksig.internal.apk.SignatureInfo r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r10, r0, r3, r2)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L32
            r1.add(r3)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException -> L32
            goto L33
        L32:
            r2 = move-exception
        L33:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L90
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            java.util.Iterator r4 = r1.iterator()
        L43:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6f
            java.lang.Object r5 = r4.next()
            com.android.apksig.internal.apk.SignatureInfo r5 = (com.android.apksig.internal.apk.SignatureInfo) r5
            java.nio.ByteBuffer r6 = r5.signatureBlock
            java.nio.ByteBuffer r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r6)
        L55:
            boolean r7 = r6.hasRemaining()
            if (r7 == 0) goto L6e
            java.nio.ByteBuffer r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r6)
            java.nio.ByteBuffer r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r7)
            com.android.apksig.SigningCertificateLineage r9 = readFromSignedData(r8)     // Catch: java.lang.IllegalArgumentException -> L6c
            r2.add(r9)     // Catch: java.lang.IllegalArgumentException -> L6c
            goto L6d
        L6c:
            r9 = move-exception
        L6d:
            goto L55
        L6e:
            goto L43
        L6f:
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L88
            int r4 = r2.size()
            if (r4 <= r3) goto L80
            com.android.apksig.SigningCertificateLineage r3 = consolidateLineages(r2)
            goto L87
        L80:
            r3 = 0
            java.lang.Object r3 = r2.get(r3)
            com.android.apksig.SigningCertificateLineage r3 = (com.android.apksig.SigningCertificateLineage) r3
        L87:
            return r3
        L88:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "The provided APK does not contain a valid lineage."
            r3.<init>(r4)
            throw r3
        L90:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The provided APK does not contain a valid V3 signature block."
            r2.<init>(r3)
            throw r2
        L98:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2)
            throw r1
    }

    public static com.android.apksig.SigningCertificateLineage readFromApkFile(java.io.File r5) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.lang.String r1 = "r"
            r0.<init>(r5, r1)
            long r1 = r0.length()     // Catch: java.lang.Throwable -> L19
            r3 = 0
            com.android.apksig.util.DataSource r1 = com.android.apksig.util.DataSources.asDataSource(r0, r3, r1)     // Catch: java.lang.Throwable -> L19
            com.android.apksig.SigningCertificateLineage r2 = readFromApkDataSource(r1)     // Catch: java.lang.Throwable -> L19
            r0.close()
            return r2
        L19:
            r1 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L1e
            goto L22
        L1e:
            r2 = move-exception
            r1.addSuppressed(r2)
        L22:
            throw r1
    }

    public static com.android.apksig.SigningCertificateLineage readFromBytes(byte[] r1) throws java.io.IOException {
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r1)
            com.android.apksig.util.DataSource r0 = com.android.apksig.util.DataSources.asDataSource(r0)
            com.android.apksig.SigningCertificateLineage r0 = readFromDataSource(r0)
            return r0
    }

    public static com.android.apksig.SigningCertificateLineage readFromDataSource(com.android.apksig.util.DataSource r3) throws java.io.IOException {
            if (r3 == 0) goto L17
            long r0 = r3.size()
            int r0 = (int) r0
            r1 = 0
            java.nio.ByteBuffer r0 = r3.getByteBuffer(r1, r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            com.android.apksig.SigningCertificateLineage r1 = read(r0)
            return r1
        L17:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "dataSource == null"
            r0.<init>(r1)
            throw r0
    }

    public static com.android.apksig.SigningCertificateLineage readFromFile(java.io.File r2) throws java.io.IOException {
            if (r2 == 0) goto L12
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.lang.String r1 = "r"
            r0.<init>(r2, r1)
            com.android.apksig.util.DataSource r1 = com.android.apksig.util.DataSources.asDataSource(r0)
            com.android.apksig.SigningCertificateLineage r1 = readFromDataSource(r1)
            return r1
        L12:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "file == null"
            r0.<init>(r1)
            throw r0
    }

    public static com.android.apksig.SigningCertificateLineage readFromSignedData(java.nio.ByteBuffer r7) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r7)
            com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r7)
            r7.getInt()
            r7.getInt()
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r7)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
        L16:
            boolean r3 = r0.hasRemaining()
            if (r3 == 0) goto L35
            java.nio.ByteBuffer r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r0)
            int r4 = r3.getInt()
            r5 = 1000370060(0x3ba06f8c, float:0.00489611)
            if (r4 != r5) goto L34
            byte[] r5 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r3)
            com.android.apksig.SigningCertificateLineage r6 = readFromV3AttributeValue(r5)
            r1.add(r6)
        L34:
            goto L16
        L35:
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L4e
            int r3 = r1.size()
            if (r3 <= r2) goto L46
            com.android.apksig.SigningCertificateLineage r2 = consolidateLineages(r1)
            goto L4d
        L46:
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            com.android.apksig.SigningCertificateLineage r2 = (com.android.apksig.SigningCertificateLineage) r2
        L4d:
            return r2
        L4e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The signed data does not contain a valid lineage."
            r2.<init>(r3)
            throw r2
    }

    public static com.android.apksig.SigningCertificateLineage readFromV3AttributeValue(byte[] r3) throws java.io.IOException {
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r3)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r0 = r0.order(r1)
            java.util.List r0 = com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.readSigningCertificateLineage(r0)
            int r1 = calculateMinSdkVersion(r0)
            com.android.apksig.SigningCertificateLineage r2 = new com.android.apksig.SigningCertificateLineage
            r2.<init>(r1, r0)
            return r2
    }

    private com.android.apksig.SigningCertificateLineage spawnFirstDescendant(com.android.apksig.SigningCertificateLineage.SignerConfig r8, com.android.apksig.SigningCertificateLineage.SignerCapabilities r9) {
            r7 = this;
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r0 = r7.mSigningLineage
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L34
            r7.getSignatureAlgorithm(r8)     // Catch: java.security.InvalidKeyException -> L2b
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r0 = new com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode
            java.security.cert.X509Certificate r2 = r8.getCertificate()
            r3 = 0
            r4 = 0
            r1 = 0
            byte[] r5 = new byte[r1]
            int r6 = com.android.apksig.SigningCertificateLineage.SignerCapabilities.access$000(r9)
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            com.android.apksig.SigningCertificateLineage r1 = new com.android.apksig.SigningCertificateLineage
            int r2 = r7.mMinSdkVersion
            java.util.List r3 = java.util.Collections.singletonList(r0)
            r1.<init>(r2, r3)
            return r1
        L2b:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Algorithm associated with first signing certificate invalid on desired platform versions"
            r1.<init>(r2, r0)
            throw r1
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "SigningCertificateLineage already has its first node"
            r0.<init>(r1)
            throw r0
    }

    private java.nio.ByteBuffer write() {
            r4 = this;
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r0 = r4.mSigningLineage
            byte[] r0 = com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.encodeSigningCertificateLineage(r0)
            int r1 = r0.length
            int r1 = r1 + 12
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2.order(r3)
            r3 = 1056913873(0x3eff39d1, float:0.49848798)
            r2.putInt(r3)
            r3 = 1
            r2.putInt(r3)
            int r3 = r0.length
            r2.putInt(r3)
            r2.put(r0)
            r2.flip()
            return r2
    }

    public byte[] encodeSigningCertificateLineage() {
            r1 = this;
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r0 = r1.mSigningLineage
            byte[] r0 = com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.encodeSigningCertificateLineage(r0)
            return r0
    }

    public byte[] getBytes() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.write()
            byte[] r0 = r0.array()
            return r0
    }

    public java.util.List<java.security.cert.X509Certificate> getCertificatesInLineage() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r3.mSigningLineage
            int r2 = r2.size()
            if (r1 >= r2) goto L1e
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r3.mSigningLineage
            java.lang.Object r2 = r2.get(r1)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r2 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r2
            java.security.cert.X509Certificate r2 = r2.signingCert
            r0.add(r2)
            int r1 = r1 + 1
            goto L6
        L1e:
            return r0
    }

    public com.android.apksig.SigningCertificateLineage.SignerCapabilities getSignerCapabilities(com.android.apksig.SigningCertificateLineage.SignerConfig r3) {
            r2 = this;
            if (r3 == 0) goto Lb
            java.security.cert.X509Certificate r0 = r3.getCertificate()
            com.android.apksig.SigningCertificateLineage$SignerCapabilities r1 = r2.getSignerCapabilities(r0)
            return r1
        Lb:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "config == null"
            r0.<init>(r1)
            throw r0
    }

    public com.android.apksig.SigningCertificateLineage.SignerCapabilities getSignerCapabilities(java.security.cert.X509Certificate r5) {
            r4 = this;
            if (r5 == 0) goto L4d
            r0 = 0
        L3:
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r4.mSigningLineage
            int r1 = r1.size()
            if (r0 >= r1) goto L2a
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r4.mSigningLineage
            java.lang.Object r1 = r1.get(r0)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r1 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r1
            java.security.cert.X509Certificate r2 = r1.signingCert
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L27
            int r2 = r1.flags
            com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder r3 = new com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder
            r3.<init>(r2)
            com.android.apksig.SigningCertificateLineage$SignerCapabilities r3 = r3.build()
            return r3
        L27:
            int r0 = r0 + 1
            goto L3
        L2a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Certificate ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.security.Principal r2 = r5.getSubjectDN()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ") not found in the SigningCertificateLineage"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L4d:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "cert == null"
            r0.<init>(r1)
            throw r0
    }

    public com.android.apksig.SigningCertificateLineage getSubLineage(java.security.cert.X509Certificate r8) {
            r7 = this;
            if (r8 == 0) goto L3c
            r0 = 0
        L3:
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r7.mSigningLineage
            int r1 = r1.size()
            if (r0 >= r1) goto L34
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r7.mSigningLineage
            java.lang.Object r1 = r1.get(r0)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r1 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r1
            java.security.cert.X509Certificate r1 = r1.signingCert
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L31
            com.android.apksig.SigningCertificateLineage r1 = new com.android.apksig.SigningCertificateLineage
            int r2 = r7.mMinSdkVersion
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r4 = r7.mSigningLineage
            int r5 = r0 + 1
            r6 = 0
            java.util.List r4 = r4.subList(r6, r5)
            r3.<init>(r4)
            r1.<init>(r2, r3)
            return r1
        L31:
            int r0 = r0 + 1
            goto L3
        L34:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Certificate not found in SigningCertificateLineage"
            r0.<init>(r1)
            throw r0
        L3c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "x509Certificate == null"
            r0.<init>(r1)
            throw r0
    }

    public boolean isCertificateInLineage(java.security.cert.X509Certificate r3) {
            r2 = this;
            if (r3 == 0) goto L22
            r0 = 0
        L3:
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r2.mSigningLineage
            int r1 = r1.size()
            if (r0 >= r1) goto L20
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r2.mSigningLineage
            java.lang.Object r1 = r1.get(r0)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r1 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r1
            java.security.cert.X509Certificate r1 = r1.signingCert
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L1d
            r1 = 1
            return r1
        L1d:
            int r0 = r0 + 1
            goto L3
        L20:
            r0 = 0
            return r0
        L22:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "cert == null"
            r0.<init>(r1)
            throw r0
    }

    public boolean isSignerInLineage(com.android.apksig.SigningCertificateLineage.SignerConfig r3) {
            r2 = this;
            if (r3 == 0) goto Lb
            java.security.cert.X509Certificate r0 = r3.getCertificate()
            boolean r1 = r2.isCertificateInLineage(r0)
            return r1
        Lb:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "config == null"
            r0.<init>(r1)
            throw r0
    }

    public int size() {
            r1 = this;
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r0 = r1.mSigningLineage
            int r0 = r0.size()
            return r0
    }

    public java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> sortSignerConfigs(java.util.List<com.android.apksig.DefaultApkSignerEngine.SignerConfig> r8) {
            r7 = this;
            if (r8 == 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            r1 = 0
        Lc:
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r7.mSigningLineage
            int r2 = r2.size()
            if (r1 >= r2) goto L44
            r2 = 0
        L15:
            int r3 = r8.size()
            if (r2 >= r3) goto L41
            java.lang.Object r3 = r8.get(r2)
            com.android.apksig.DefaultApkSignerEngine$SignerConfig r3 = (com.android.apksig.DefaultApkSignerEngine.SignerConfig) r3
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r4 = r7.mSigningLineage
            java.lang.Object r4 = r4.get(r1)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r4 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r4
            java.security.cert.X509Certificate r4 = r4.signingCert
            java.util.List r5 = r3.getCertificates()
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L3e
            r0.add(r3)
            goto L41
        L3e:
            int r2 = r2 + 1
            goto L15
        L41:
            int r1 = r1 + 1
            goto Lc
        L44:
            int r1 = r0.size()
            int r2 = r8.size()
            if (r1 != r2) goto L4f
            return r0
        L4f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "SignerConfigs supplied which are not present in the SigningCertificateLineage"
            r1.<init>(r2)
            throw r1
        L57:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "signerConfigs == null"
            r0.<init>(r1)
            throw r0
    }

    public com.android.apksig.SigningCertificateLineage spawnDescendant(com.android.apksig.SigningCertificateLineage.SignerConfig r3, com.android.apksig.SigningCertificateLineage.SignerConfig r4) throws java.security.cert.CertificateEncodingException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            r2 = this;
            if (r3 == 0) goto L12
            if (r4 == 0) goto L12
            com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder r0 = new com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder
            r0.<init>()
            com.android.apksig.SigningCertificateLineage$SignerCapabilities r0 = r0.build()
            com.android.apksig.SigningCertificateLineage r1 = r2.spawnDescendant(r3, r4, r0)
            return r1
        L12:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "can't add new descendant to lineage with null inputs"
            r0.<init>(r1)
            throw r0
    }

    public com.android.apksig.SigningCertificateLineage spawnDescendant(com.android.apksig.SigningCertificateLineage.SignerConfig r19, com.android.apksig.SigningCertificateLineage.SignerConfig r20, com.android.apksig.SigningCertificateLineage.SignerCapabilities r21) throws java.security.cert.CertificateEncodingException, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            r18 = this;
            r0 = r18
            if (r19 == 0) goto Le8
            if (r20 == 0) goto Le0
            if (r21 == 0) goto Ld8
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r0.mSigningLineage
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Ld0
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r1 = r0.mSigningLineage
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r0.mSigningLineage
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            java.lang.Object r1 = r1.get(r2)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r1 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r1
            java.security.cert.X509Certificate r2 = r1.signingCert
            byte[] r2 = r2.getEncoded()
            java.security.cert.X509Certificate r4 = r19.getCertificate()
            byte[] r4 = r4.getEncoded()
            boolean r2 = java.util.Arrays.equals(r2, r4)
            if (r2 == 0) goto Lc8
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = r18.getSignatureAlgorithm(r19)
            java.security.cert.X509Certificate r4 = r20.getCertificate()
            int r5 = r2.getId()
            byte[] r4 = com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.encodeSignedData(r4, r5)
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r4)
            r5 = 4
            r4.position(r5)
            int r5 = r4.remaining()
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r5)
            r5.put(r4)
            byte[] r6 = r5.array()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r3)
            r3 = r7
            java.security.cert.X509Certificate r7 = r19.getCertificate()
            r3.add(r7)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r7 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig
            r7.<init>()
            java.security.PrivateKey r8 = r19.getPrivateKey()
            r7.privateKey = r8
            r7.certificates = r3
            java.util.List r8 = java.util.Collections.singletonList(r2)
            r7.signatureAlgorithms = r8
            java.util.List r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r7, r6)
            r9 = 0
            java.lang.Object r10 = r8.get(r9)
            com.android.apksig.internal.util.Pair r10 = (com.android.apksig.internal.util.Pair) r10
            java.lang.Object r10 = r10.getFirst()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            com.android.apksig.internal.apk.SignatureAlgorithm r10 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r10)
            java.lang.Object r9 = r8.get(r9)
            com.android.apksig.internal.util.Pair r9 = (com.android.apksig.internal.util.Pair) r9
            java.lang.Object r9 = r9.getSecond()
            byte[] r9 = (byte[]) r9
            r1.sigAlgorithm = r10
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r17 = new com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode
            java.security.cert.X509Certificate r12 = r20.getCertificate()
            r14 = 0
            int r16 = com.android.apksig.SigningCertificateLineage.SignerCapabilities.access$000(r21)
            r11 = r17
            r13 = r10
            r15 = r9
            r11.<init>(r12, r13, r14, r15, r16)
            java.util.ArrayList r12 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r13 = r0.mSigningLineage
            r12.<init>(r13)
            r12.add(r11)
            com.android.apksig.SigningCertificateLineage r13 = new com.android.apksig.SigningCertificateLineage
            int r14 = r0.mMinSdkVersion
            r13.<init>(r14, r12)
            return r13
        Lc8:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "SignerConfig Certificate containing private key to sign the new SigningCertificateLineage record does not match the existing most recent record"
            r2.<init>(r3)
            throw r2
        Ld0:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot spawn descendant signing certificate on an empty SigningCertificateLineage: no parent node"
            r1.<init>(r2)
            throw r1
        Ld8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "childCapabilities == null"
            r1.<init>(r2)
            throw r1
        Le0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "child == null"
            r1.<init>(r2)
            throw r1
        Le8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "parent == null"
            r1.<init>(r2)
            throw r1
    }

    public void updateSignerCapabilities(com.android.apksig.SigningCertificateLineage.SignerConfig r7, com.android.apksig.SigningCertificateLineage.SignerCapabilities r8) {
            r6 = this;
            if (r7 == 0) goto L5b
            java.security.cert.X509Certificate r0 = r7.getCertificate()
            r1 = 0
        L7:
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r6.mSigningLineage
            int r2 = r2.size()
            if (r1 >= r2) goto L38
            java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode> r2 = r6.mSigningLineage
            java.lang.Object r2 = r2.get(r1)
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r2 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r2
            java.security.cert.X509Certificate r3 = r2.signingCert
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L35
            int r3 = r2.flags
            com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder r4 = new com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder
            r4.<init>(r3)
            com.android.apksig.SigningCertificateLineage$SignerCapabilities$Builder r4 = r4.setCallerConfiguredCapabilities(r8)
            com.android.apksig.SigningCertificateLineage$SignerCapabilities r4 = r4.build()
            int r5 = com.android.apksig.SigningCertificateLineage.SignerCapabilities.access$000(r4)
            r2.flags = r5
            return
        L35:
            int r1 = r1 + 1
            goto L7
        L38:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Certificate ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.security.Principal r3 = r0.getSubjectDN()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ") not found in the SigningCertificateLineage"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L5b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "config == null"
            r0.<init>(r1)
            throw r0
    }

    public void writeToDataSink(com.android.apksig.util.DataSink r3) throws java.io.IOException {
            r2 = this;
            if (r3 == 0) goto La
            java.nio.ByteBuffer r0 = r2.write()
            r3.consume(r0)
            return
        La:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "dataSink == null"
            r0.<init>(r1)
            throw r0
    }

    public void writeToFile(java.io.File r3) throws java.io.IOException {
            r2 = this;
            if (r3 == 0) goto L12
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.lang.String r1 = "rw"
            r0.<init>(r3, r1)
            com.android.apksig.internal.util.RandomAccessFileDataSink r1 = new com.android.apksig.internal.util.RandomAccessFileDataSink
            r1.<init>(r0)
            r2.writeToDataSink(r1)
            return
        L12:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "file == null"
            r0.<init>(r1)
            throw r0
    }
}
