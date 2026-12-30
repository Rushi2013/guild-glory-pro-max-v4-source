package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkSigningBlockUtils {
    public static final int ANDROID_COMMON_PAGE_ALIGNMENT_BYTES = 4096;
    private static final byte[] APK_SIGNING_BLOCK_MAGIC = null;
    private static final long CONTENT_DIGESTED_CHUNK_MAX_SIZE_BYTES = 1048576;
    private static final com.android.apksig.internal.apk.ContentDigestAlgorithm[] V4_CONTENT_DIGEST_ALGORITHMS = null;
    public static final int VERITY_PADDING_BLOCK_ID = 1114793335;
    public static final int VERSION_APK_SIGNATURE_SCHEME_V2 = 2;
    public static final int VERSION_APK_SIGNATURE_SCHEME_V3 = 3;
    public static final int VERSION_APK_SIGNATURE_SCHEME_V31 = 31;
    public static final int VERSION_APK_SIGNATURE_SCHEME_V4 = 4;
    public static final int VERSION_JAR_SIGNATURE_SCHEME = 1;
    public static final int VERSION_SOURCE_STAMP = 0;

    /* renamed from: com.android.apksig.internal.apk.ApkSigningBlockUtils$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ChunkDigester implements java.lang.Runnable {
        private final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests> chunkDigests;
        private final com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier dataSupplier;
        private final com.android.apksig.util.DataSink mdSink;
        private final java.util.List<java.security.MessageDigest> messageDigests;

        private ChunkDigester(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier r5, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests> r6) {
                r4 = this;
                r4.<init>()
                r4.dataSupplier = r5
                r4.chunkDigests = r6
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r6.size()
                r0.<init>(r1)
                r4.messageDigests = r0
                java.util.Iterator r0 = r6.iterator()
            L16:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L34
                java.lang.Object r1 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests r1 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests) r1
                java.util.List<java.security.MessageDigest> r2 = r4.messageDigests     // Catch: java.security.NoSuchAlgorithmException -> L2d
                java.security.MessageDigest r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$200(r1)     // Catch: java.security.NoSuchAlgorithmException -> L2d
                r2.add(r3)     // Catch: java.security.NoSuchAlgorithmException -> L2d
                goto L16
            L2d:
                r0 = move-exception
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                r2.<init>(r0)
                throw r2
            L34:
                java.util.List<java.security.MessageDigest> r0 = r4.messageDigests
                r1 = 0
                java.security.MessageDigest[] r1 = new java.security.MessageDigest[r1]
                java.lang.Object[] r0 = r0.toArray(r1)
                java.security.MessageDigest[] r0 = (java.security.MessageDigest[]) r0
                com.android.apksig.util.DataSink r0 = com.android.apksig.util.DataSinks.asDataSink(r0)
                r4.mdSink = r0
                return
        }

        /* synthetic */ ChunkDigester(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier r1, java.util.List r2, com.android.apksig.internal.apk.ApkSigningBlockUtils.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r10 = this;
                r0 = 5
                byte[] r0 = new byte[r0]
                r1 = -91
                r2 = 0
                r0[r2] = r1
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier r1 = r10.dataSupplier     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier$Chunk r1 = r1.get()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
            Le:
                if (r1 == 0) goto Lae
                int r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk.access$600(r1)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                long r4 = (long) r3     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r6 = 1048576(0x100000, double:5.180654E-318)
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 > 0) goto L95
                r4 = 1
                com.android.apksig.internal.apk.ApkSigningBlockUtils.access$500(r3, r0, r4)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                com.android.apksig.util.DataSink r4 = r10.mdSink     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r5 = r0.length     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r4.consume(r0, r2, r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                com.android.apksig.util.DataSink r4 = r10.mdSink     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.nio.ByteBuffer r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk.access$700(r1)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r4.consume(r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r4 = 0
            L30:
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests> r5 = r10.chunkDigests     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r5 = r5.size()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                if (r4 >= r5) goto L8c
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests> r5 = r10.chunkDigests     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.Object r5 = r5.get(r4)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests r5 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests) r5     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.util.List<java.security.MessageDigest> r6 = r10.messageDigests     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.Object r6 = r6.get(r4)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.security.MessageDigest r6 = (java.security.MessageDigest) r6     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                byte[] r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$400(r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk.access$800(r1)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$900(r5, r8)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r9 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$1000(r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r6 = r6.digest(r7, r8, r9)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                int r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$1000(r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                if (r6 != r7) goto L65
                int r4 = r4 + 1
                goto L30
            L65:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r7.<init>()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.String r8 = "Unexpected output size of "
                java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                com.android.apksig.internal.apk.ContentDigestAlgorithm r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$300(r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.String r8 = " digest: "
                java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.StringBuilder r7 = r7.append(r6)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.String r7 = r7.toString()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r2.<init>(r7)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                throw r2     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
            L8c:
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier r3 = r10.dataSupplier     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier$Chunk r3 = r3.get()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r1 = r3
                goto Le
            L95:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r4.<init>()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.String r5 = "Chunk size greater than expected: "
                java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.StringBuilder r4 = r4.append(r3)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                java.lang.String r4 = r4.toString()     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                r2.<init>(r4)     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
                throw r2     // Catch: java.security.DigestException -> Lb0 java.io.IOException -> Lb2
            Lae:
                return
            Lb0:
                r1 = move-exception
                goto Lb3
            Lb2:
                r1 = move-exception
            Lb3:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                r2.<init>(r1)
                throw r2
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ChunkDigests {
        private final com.android.apksig.internal.apk.ContentDigestAlgorithm algorithm;
        private final byte[] concatOfDigestsOfChunks;
        private final int digestOutputSize;

        private ChunkDigests(com.android.apksig.internal.apk.ContentDigestAlgorithm r4, int r5) {
                r3 = this;
                r3.<init>()
                r3.algorithm = r4
                com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = r3.algorithm
                int r0 = r0.getChunkDigestOutputSizeBytes()
                r3.digestOutputSize = r0
                int r0 = r3.digestOutputSize
                int r0 = r0 * r5
                int r0 = r0 + 5
                byte[] r0 = new byte[r0]
                r3.concatOfDigestsOfChunks = r0
                byte[] r0 = r3.concatOfDigestsOfChunks
                r1 = 0
                r2 = 90
                r0[r1] = r2
                byte[] r0 = r3.concatOfDigestsOfChunks
                r1 = 1
                com.android.apksig.internal.apk.ApkSigningBlockUtils.access$500(r5, r0, r1)
                return
        }

        /* synthetic */ ChunkDigests(com.android.apksig.internal.apk.ContentDigestAlgorithm r1, int r2, com.android.apksig.internal.apk.ApkSigningBlockUtils.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        static /* synthetic */ int access$1000(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests r1) {
                int r0 = r1.digestOutputSize
                return r0
        }

        static /* synthetic */ java.security.MessageDigest access$200(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests r1) throws java.security.NoSuchAlgorithmException {
                java.security.MessageDigest r0 = r1.createMessageDigest()
                return r0
        }

        static /* synthetic */ com.android.apksig.internal.apk.ContentDigestAlgorithm access$300(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests r1) {
                com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = r1.algorithm
                return r0
        }

        static /* synthetic */ byte[] access$400(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests r1) {
                byte[] r0 = r1.concatOfDigestsOfChunks
                return r0
        }

        static /* synthetic */ int access$900(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests r1, int r2) {
                int r0 = r1.getOffset(r2)
                return r0
        }

        private java.security.MessageDigest createMessageDigest() throws java.security.NoSuchAlgorithmException {
                r1 = this;
                com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = r1.algorithm
                java.lang.String r0 = r0.getJcaMessageDigestAlgorithm()
                java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
                return r0
        }

        private int getOffset(int r2) {
                r1 = this;
                int r0 = r1.digestOutputSize
                int r0 = r0 * r2
                int r0 = r0 + 5
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ChunkSupplier implements java.util.function.Supplier<com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk> {
        private final int[] chunkCounts;
        private final com.android.apksig.util.DataSource[] dataSources;
        private final java.util.concurrent.atomic.AtomicInteger nextIndex;
        private final int totalChunkCount;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        static class Chunk {
            private final int chunkIndex;
            private final java.nio.ByteBuffer data;
            private final int size;

            private Chunk(int r1, java.nio.ByteBuffer r2, int r3) {
                    r0 = this;
                    r0.<init>()
                    r0.chunkIndex = r1
                    r0.data = r2
                    r0.size = r3
                    return
            }

            /* synthetic */ Chunk(int r1, java.nio.ByteBuffer r2, int r3, com.android.apksig.internal.apk.ApkSigningBlockUtils.AnonymousClass1 r4) {
                    r0 = this;
                    r0.<init>(r1, r2, r3)
                    return
            }

            static /* synthetic */ int access$600(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk r1) {
                    int r0 = r1.size
                    return r0
            }

            static /* synthetic */ java.nio.ByteBuffer access$700(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk r1) {
                    java.nio.ByteBuffer r0 = r1.data
                    return r0
            }

            static /* synthetic */ int access$800(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk r1) {
                    int r0 = r1.chunkIndex
                    return r0
            }
        }

        private ChunkSupplier(com.android.apksig.util.DataSource[] r8) {
                r7 = this;
                r7.<init>()
                r7.dataSources = r8
                int r0 = r8.length
                int[] r0 = new int[r0]
                r7.chunkCounts = r0
                r0 = 0
                r1 = 0
            Lc:
                int r2 = r8.length
                if (r1 >= r2) goto L42
                r2 = r8[r1]
                long r2 = r2.size()
                r4 = 1048576(0x100000, double:5.180654E-318)
                long r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.access$1100(r2, r4)
                r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 > 0) goto L2e
                int[] r4 = r7.chunkCounts
                int r5 = (int) r2
                r4[r1] = r5
                long r4 = (long) r0
                long r4 = r4 + r2
                int r0 = (int) r4
                int r1 = r1 + 1
                goto Lc
            L2e:
                java.lang.RuntimeException r4 = new java.lang.RuntimeException
                java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r5 = new java.lang.Object[]{r5}
                java.lang.String r6 = "Number of chunks in dataSource[%d] is greater than max int."
                java.lang.String r5 = java.lang.String.format(r6, r5)
                r4.<init>(r5)
                throw r4
            L42:
                r7.totalChunkCount = r0
                java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
                r2 = 0
                r1.<init>(r2)
                r7.nextIndex = r1
                return
        }

        /* synthetic */ ChunkSupplier(com.android.apksig.util.DataSource[] r1, com.android.apksig.internal.apk.ApkSigningBlockUtils.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.function.Supplier
        public com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk get() {
                r12 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r12.nextIndex
                int r0 = r0.getAndIncrement()
                r1 = 0
                if (r0 < 0) goto L5a
                int r2 = r12.totalChunkCount
                if (r0 < r2) goto Le
                goto L5a
            Le:
                r2 = 0
                long r3 = (long) r0
            L10:
                com.android.apksig.util.DataSource[] r5 = r12.dataSources
                int r5 = r5.length
                if (r2 >= r5) goto L28
                int[] r5 = r12.chunkCounts
                r5 = r5[r2]
                long r5 = (long) r5
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 >= 0) goto L1f
                goto L28
            L1f:
                int[] r5 = r12.chunkCounts
                r5 = r5[r2]
                long r5 = (long) r5
                long r3 = r3 - r5
                int r2 = r2 + 1
                goto L10
            L28:
                com.android.apksig.util.DataSource[] r5 = r12.dataSources
                r5 = r5[r2]
                long r5 = r5.size()
                r7 = 1048576(0x100000, double:5.180654E-318)
                long r9 = r3 * r7
                long r5 = r5 - r9
                long r5 = java.lang.Math.min(r5, r7)
                int r9 = (int) r5
                java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocate(r9)
                com.android.apksig.util.DataSource[] r11 = r12.dataSources     // Catch: java.io.IOException -> L51
                r11 = r11[r2]     // Catch: java.io.IOException -> L51
                long r7 = r7 * r3
                r11.copyTo(r7, r9, r10)     // Catch: java.io.IOException -> L51
                r10.rewind()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier$Chunk r7 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier$Chunk
                r7.<init>(r0, r10, r9, r1)
                return r7
            L51:
                r1 = move-exception
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "Failed to read chunk"
                r7.<init>(r8, r1)
                throw r7
            L5a:
                return r1
        }

        @Override // java.util.function.Supplier
        public /* bridge */ /* synthetic */ com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier.Chunk get() {
                r1 = this;
                com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier$Chunk r0 = r1.get()
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class NoSupportedSignaturesException extends com.android.apksig.internal.apk.NoApkSupportedSignaturesException {
        public NoSupportedSignaturesException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Result extends com.android.apksig.internal.apk.ApkSigResult {
        private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
        private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;
        public final java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo> signers;
        public com.android.apksig.SigningCertificateLineage signingCertificateLineage;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class SignerInfo extends com.android.apksig.internal.apk.ApkSignerInfo {
            public java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.AdditionalAttribute> additionalAttributes;
            public java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest> contentDigests;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;
            public int maxSdkVersion;
            public int minSdkVersion;
            public java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.Signature> signatures;
            public byte[] signedData;
            public com.android.apksig.SigningCertificateLineage signingCertificateLineage;
            public java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> verifiedContentDigests;
            public java.util.Map<com.android.apksig.internal.apk.SignatureAlgorithm, byte[]> verifiedSignatures;

            /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
            public static class AdditionalAttribute {
                private final int mId;
                private final byte[] mValue;

                public AdditionalAttribute(int r2, byte[] r3) {
                        r1 = this;
                        r1.<init>()
                        r1.mId = r2
                        java.lang.Object r0 = r3.clone()
                        byte[] r0 = (byte[]) r0
                        r1.mValue = r0
                        return
                }

                public int getId() {
                        r1 = this;
                        int r0 = r1.mId
                        return r0
                }

                public byte[] getValue() {
                        r1 = this;
                        byte[] r0 = r1.mValue
                        java.lang.Object r0 = r0.clone()
                        byte[] r0 = (byte[]) r0
                        return r0
                }
            }

            /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
            public static class ContentDigest {
                private final int mSignatureAlgorithmId;
                private final byte[] mValue;

                public ContentDigest(int r1, byte[] r2) {
                        r0 = this;
                        r0.<init>()
                        r0.mSignatureAlgorithmId = r1
                        r0.mValue = r2
                        return
                }

                public int getSignatureAlgorithmId() {
                        r1 = this;
                        int r0 = r1.mSignatureAlgorithmId
                        return r0
                }

                public byte[] getValue() {
                        r1 = this;
                        byte[] r0 = r1.mValue
                        return r0
                }
            }

            /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
            public static class Signature {
                private final int mAlgorithmId;
                private final byte[] mValue;

                public Signature(int r1, byte[] r2) {
                        r0 = this;
                        r0.<init>()
                        r0.mAlgorithmId = r1
                        r0.mValue = r2
                        return
                }

                public int getAlgorithmId() {
                        r1 = this;
                        int r0 = r1.mAlgorithmId
                        return r0
                }

                public byte[] getValue() {
                        r1 = this;
                        byte[] r0 = r1.mValue
                        return r0
                }
            }

            public SignerInfo() {
                    r1 = this;
                    r1.<init>()
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.contentDigests = r0
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                    r1.verifiedContentDigests = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.signatures = r0
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                    r1.verifiedSignatures = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.additionalAttributes = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.mWarnings = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.mErrors = r0
                    return
            }

            public void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                    com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            public void addWarning(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mWarnings
                    com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            @Override // com.android.apksig.internal.apk.ApkSignerInfo
            public boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            @Override // com.android.apksig.internal.apk.ApkSignerInfo
            public boolean containsWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            @Override // com.android.apksig.internal.apk.ApkSignerInfo
            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            @Override // com.android.apksig.internal.apk.ApkSignerInfo
            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        public Result(int r2) {
                r1 = this;
                r1.<init>(r2)
                r0 = 0
                r1.signingCertificateLineage = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.signers = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mWarnings = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mErrors = r0
                return
        }

        public void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        public void addWarning(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mWarnings
                com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        @Override // com.android.apksig.internal.apk.ApkSigResult
        public boolean containsErrors() {
                r4 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r4.mErrors
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto La
                return r1
            La:
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r4.signers
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L2c
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r4.signers
                java.util.Iterator r0 = r0.iterator()
            L18:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L2c
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
                boolean r3 = r2.containsErrors()
                if (r3 == 0) goto L2b
                return r1
            L2b:
                goto L18
            L2c:
                r0 = 0
                return r0
        }

        @Override // com.android.apksig.internal.apk.ApkSigResult
        public boolean containsWarnings() {
                r4 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r4.mWarnings
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto La
                return r1
            La:
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r4.signers
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L2c
                java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r4.signers
                java.util.Iterator r0 = r0.iterator()
            L18:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L2c
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r2
                boolean r3 = r2.containsWarnings()
                if (r3 == 0) goto L2b
                return r1
            L2b:
                goto L18
            L2c:
                r0 = 0
                return r0
        }

        @Override // com.android.apksig.internal.apk.ApkSigResult
        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                return r0
        }

        @Override // com.android.apksig.internal.apk.ApkSigResult
        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignatureNotFoundException extends java.lang.Exception {
        private static final long serialVersionUID = 1;

        public SignatureNotFoundException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public SignatureNotFoundException(java.lang.String r1, java.lang.Throwable r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerConfig {
        public java.util.List<java.security.cert.X509Certificate> certificates;
        public com.android.apksig.SigningCertificateLineage mSigningCertificateLineage;
        public int maxSdkVersion;
        public int minSdkVersion;
        public java.security.PrivateKey privateKey;
        public java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> signatureAlgorithms;

        public SignerConfig() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SigningSchemeBlockAndDigests {
        public final java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> digestInfo;
        public final com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> signingSchemeBlock;

        public SigningSchemeBlockAndDigests(com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> r1, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r2) {
                r0 = this;
                r0.<init>()
                r0.signingSchemeBlock = r1
                r0.digestInfo = r2
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SupportedSignature extends com.android.apksig.internal.apk.ApkSupportedSignature {
        public SupportedSignature(com.android.apksig.internal.apk.SignatureAlgorithm r1, byte[] r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class VerityTreeAndDigest {
        public final com.android.apksig.internal.apk.ContentDigestAlgorithm contentDigestAlgorithm;
        public final byte[] rootHash;
        public final byte[] tree;

        VerityTreeAndDigest(com.android.apksig.internal.apk.ContentDigestAlgorithm r1, byte[] r2, byte[] r3) {
                r0 = this;
                r0.<init>()
                r0.contentDigestAlgorithm = r1
                r0.rootHash = r2
                r0.tree = r3
                return
        }
    }

    static {
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [65, 80, 75, 32, 83, 105, 103, 32, 66, 108, 111, 99, 107, 32, 52, 50} // fill-array
            com.android.apksig.internal.apk.ApkSigningBlockUtils.APK_SIGNING_BLOCK_MAGIC = r0
            r0 = 3
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = new com.android.apksig.internal.apk.ContentDigestAlgorithm[r0]
            r1 = 0
            com.android.apksig.internal.apk.ContentDigestAlgorithm r2 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            r0[r1] = r2
            r1 = 1
            com.android.apksig.internal.apk.ContentDigestAlgorithm r2 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            r0[r1] = r2
            r1 = 2
            com.android.apksig.internal.apk.ContentDigestAlgorithm r2 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            r0[r1] = r2
            com.android.apksig.internal.apk.ApkSigningBlockUtils.V4_CONTENT_DIGEST_ALGORITHMS = r0
            return
    }

    public ApkSigningBlockUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ long access$1100(long r2, long r4) {
            long r0 = getChunkCount(r2, r4)
            return r0
    }

    static /* synthetic */ void access$500(int r0, byte[] r1, int r2) {
            setUnsignedInt32LittleEndian(r0, r1, r2)
            return
    }

    public static void checkByteOrderLittleEndian(java.nio.ByteBuffer r0) {
            com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.checkByteOrderLittleEndian(r0)
            return
    }

    public static int compareSignatureAlgorithm(com.android.apksig.internal.apk.SignatureAlgorithm r1, com.android.apksig.internal.apk.SignatureAlgorithm r2) {
            int r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.compareSignatureAlgorithm(r1, r2)
            return r0
    }

    private static void computeApkVerityDigest(com.android.apksig.util.DataSource r7, com.android.apksig.util.DataSource r8, com.android.apksig.util.DataSource r9, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r10) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            r0 = 1
            java.nio.ByteBuffer r0 = createVerityDigestBuffer(r0)
            com.android.apksig.internal.util.VerityTreeBuilder r1 = new com.android.apksig.internal.util.VerityTreeBuilder
            r2 = 8
            byte[] r2 = new byte[r2]
            r1.<init>(r2)
            byte[] r2 = r1.generateVerityTreeRootHash(r7, r8, r9)     // Catch: java.lang.Throwable -> L34
            r0.put(r2)     // Catch: java.lang.Throwable -> L34
            long r3 = r7.size()     // Catch: java.lang.Throwable -> L34
            long r5 = r8.size()     // Catch: java.lang.Throwable -> L34
            long r3 = r3 + r5
            long r5 = r9.size()     // Catch: java.lang.Throwable -> L34
            long r3 = r3 + r5
            r0.putLong(r3)     // Catch: java.lang.Throwable -> L34
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256     // Catch: java.lang.Throwable -> L34
            byte[] r4 = r0.array()     // Catch: java.lang.Throwable -> L34
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L34
            r1.close()
            return
        L34:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L39
            goto L3d
        L39:
            r3 = move-exception
            r2.addSuppressed(r3)
        L3d:
            throw r2
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.VerityTreeAndDigest computeChunkVerityTreeAndDigest(com.android.apksig.util.DataSource r8) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            r0 = 0
            java.nio.ByteBuffer r0 = createVerityDigestBuffer(r0)
            com.android.apksig.internal.util.VerityTreeBuilder r1 = new com.android.apksig.internal.util.VerityTreeBuilder
            r2 = 0
            r1.<init>(r2)
            java.nio.ByteBuffer r2 = r1.generateVerityTree(r8)     // Catch: java.lang.Throwable -> L29
            byte[] r3 = r1.getRootHashFromTree(r2)     // Catch: java.lang.Throwable -> L29
            r0.put(r3)     // Catch: java.lang.Throwable -> L29
            com.android.apksig.internal.apk.ApkSigningBlockUtils$VerityTreeAndDigest r4 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$VerityTreeAndDigest     // Catch: java.lang.Throwable -> L29
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256     // Catch: java.lang.Throwable -> L29
            byte[] r6 = r0.array()     // Catch: java.lang.Throwable -> L29
            byte[] r7 = r2.array()     // Catch: java.lang.Throwable -> L29
            r4.<init>(r5, r6, r7)     // Catch: java.lang.Throwable -> L29
            r1.close()
            return r4
        L29:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L2e
            goto L32
        L2e:
            r3 = move-exception
            r2.addSuppressed(r3)
        L32:
            throw r2
    }

    public static com.android.apksig.internal.util.Pair<java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig>, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> computeContentDigests(com.android.apksig.util.RunnablesExecutor r6, com.android.apksig.util.DataSource r7, com.android.apksig.util.DataSource r8, com.android.apksig.util.DataSource r9, java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig> r10) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L54
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 1
            r0.<init>(r1)
            java.util.Iterator r1 = r10.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig) r2
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r3 = r2.signatureAlgorithms
            java.util.Iterator r3 = r3.iterator()
        L22:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L36
            java.lang.Object r4 = r3.next()
            com.android.apksig.internal.apk.SignatureAlgorithm r4 = (com.android.apksig.internal.apk.SignatureAlgorithm) r4
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = r4.getContentDigestAlgorithm()
            r0.add(r5)
            goto L22
        L36:
            goto L10
        L37:
            java.util.Map r1 = computeContentDigests(r6, r0, r7, r8, r9)     // Catch: java.security.DigestException -> L42 java.io.IOException -> L4b
            com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r10, r1)
            return r2
        L42:
            r1 = move-exception
            java.security.SignatureException r2 = new java.security.SignatureException
            java.lang.String r3 = "Failed to compute digests of APK"
            r2.<init>(r3, r1)
            throw r2
        L4b:
            r1 = move-exception
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "Failed to read APK being signed"
            r2.<init>(r3, r1)
            throw r2
        L54:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No signer configs provided. At least one is required"
            r0.<init>(r1)
            throw r0
    }

    public static java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> computeContentDigests(com.android.apksig.util.RunnablesExecutor r5, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r6, com.android.apksig.util.DataSource r7, com.android.apksig.util.DataSource r8, com.android.apksig.util.DataSource r9) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.DigestException {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r2 = r6.iterator()
        Le:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L26
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = (com.android.apksig.internal.apk.ContentDigestAlgorithm) r3
            com.android.apksig.internal.apk.ContentDigestAlgorithm r4 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256
            if (r3 == r4) goto L22
            com.android.apksig.internal.apk.ContentDigestAlgorithm r4 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512
            if (r3 != r4) goto L25
        L22:
            r1.add(r3)
        L25:
            goto Le
        L26:
            r2 = 3
            com.android.apksig.util.DataSource[] r2 = new com.android.apksig.util.DataSource[r2]
            r3 = 0
            r2[r3] = r7
            r3 = 1
            r2[r3] = r8
            r3 = 2
            r2[r3] = r9
            computeOneMbChunkContentDigests(r5, r1, r2, r0)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r2 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            boolean r2 = r6.contains(r2)
            if (r2 == 0) goto L40
            computeApkVerityDigest(r7, r8, r9, r0)
        L40:
            return r0
    }

    static void computeOneMbChunkContentDigests(com.android.apksig.util.RunnablesExecutor r10, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r11, com.android.apksig.util.DataSource[] r12, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r13) throws java.security.NoSuchAlgorithmException, java.security.DigestException {
            r0 = 0
            int r2 = r12.length
            r3 = 0
        L4:
            if (r3 >= r2) goto L18
            r4 = r12[r3]
            long r5 = r4.size()
            r7 = 1048576(0x100000, double:5.180654E-318)
            long r5 = getChunkCount(r5, r7)
            long r0 = r0 + r5
            int r3 = r3 + 1
            goto L4
        L18:
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L76
            int r2 = (int) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r11.size()
            r3.<init>(r4)
            java.util.Iterator r4 = r11.iterator()
        L2d:
            boolean r5 = r4.hasNext()
            r6 = 0
            if (r5 == 0) goto L43
            java.lang.Object r5 = r4.next()
            com.android.apksig.internal.apk.ContentDigestAlgorithm r5 = (com.android.apksig.internal.apk.ContentDigestAlgorithm) r5
            com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests r7 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests
            r7.<init>(r5, r2, r6)
            r3.add(r7)
            goto L2d
        L43:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier r4 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkSupplier
            r4.<init>(r12, r6)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$$ExternalSyntheticLambda0 r5 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$$ExternalSyntheticLambda0
            r5.<init>(r4, r3)
            r10.execute(r5)
            java.util.Iterator r5 = r3.iterator()
        L54:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L75
            java.lang.Object r6 = r5.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigests r6 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests) r6
            java.security.MessageDigest r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$200(r6)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$300(r6)
            byte[] r9 = com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkDigests.access$400(r6)
            byte[] r9 = r7.digest(r9)
            r13.put(r8, r9)
            goto L54
        L75:
            return
        L76:
            java.security.DigestException r2 = new java.security.DigestException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Input too long: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r4 = " chunks"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    static void computeOneMbChunkContentDigests(java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r28, com.android.apksig.util.DataSource[] r29, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r30) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.DigestException {
            r1 = r29
            r2 = 0
            int r0 = r1.length
            r4 = 0
            r5 = r4
        L7:
            r6 = 1048576(0x100000, double:5.180654E-318)
            if (r5 >= r0) goto L1b
            r8 = r1[r5]
            long r9 = r8.size()
            long r6 = getChunkCount(r9, r6)
            long r2 = r2 + r6
            int r5 = r5 + 1
            goto L7
        L1b:
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 > 0) goto L16b
            int r5 = (int) r2
            int r0 = r28.size()
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = new com.android.apksig.internal.apk.ContentDigestAlgorithm[r0]
            r8 = r28
            java.lang.Object[] r0 = r8.toArray(r0)
            r9 = r0
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r9 = (com.android.apksig.internal.apk.ContentDigestAlgorithm[]) r9
            int r0 = r9.length
            java.security.MessageDigest[] r10 = new java.security.MessageDigest[r0]
            int r0 = r9.length
            byte[][] r11 = new byte[r0]
            int r0 = r9.length
            int[] r12 = new int[r0]
            r0 = 0
        L3d:
            int r13 = r9.length
            r14 = 5
            r15 = 1
            if (r0 >= r13) goto L66
            r13 = r9[r0]
            int r16 = r13.getChunkDigestOutputSizeBytes()
            r12[r0] = r16
            int r17 = r5 * r16
            int r14 = r17 + 5
            byte[] r14 = new byte[r14]
            r17 = 90
            r14[r4] = r17
            setUnsignedInt32LittleEndian(r5, r14, r15)
            r11[r0] = r14
            java.lang.String r15 = r13.getJcaMessageDigestAlgorithm()
            java.security.MessageDigest r17 = java.security.MessageDigest.getInstance(r15)
            r10[r0] = r17
            int r0 = r0 + 1
            goto L3d
        L66:
            com.android.apksig.util.DataSink r13 = com.android.apksig.util.DataSinks.asDataSink(r10)
            byte[] r15 = new byte[r14]
            r16 = -91
            r15[r4] = r16
            r16 = 0
            int r0 = r1.length
        L73:
            if (r4 >= r0) goto L14e
            r22 = r1[r4]
            r18 = 0
            long r20 = r22.size()
            r14 = r16
            r23 = r18
            r6 = r20
        L83:
            r18 = 0
            int r16 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r16 <= 0) goto L137
        L8a:
            r27 = r0
            r25 = r2
            r0 = 1048576(0x100000, double:5.180654E-318)
            long r2 = java.lang.Math.min(r6, r0)
            int r2 = (int) r2
            r3 = 1
            setUnsignedInt32LittleEndian(r2, r15, r3)
            r16 = 0
            r0 = r16
        L9e:
            int r1 = r10.length
            if (r0 >= r1) goto La9
            r1 = r10[r0]
            r1.update(r15)
            int r0 = r0 + 1
            goto L9e
        La9:
            long r0 = (long) r2
            r16 = r22
            r17 = r23
            r19 = r0
            r21 = r13
            r16.feed(r17, r19, r21)     // Catch: java.io.IOException -> L119
            r0 = 0
        Lb7:
            int r1 = r9.length
            if (r0 >= r1) goto L101
            r1 = r10[r0]
            r3 = r11[r0]
            r18 = r5
            r5 = r12[r0]
            int r16 = r14 * r5
            r19 = 5
            int r8 = r16 + 5
            int r8 = r1.digest(r3, r8, r5)
            if (r8 != r5) goto Ld6
            int r0 = r0 + 1
            r3 = 1
            r8 = r28
            r5 = r18
            goto Lb7
        Ld6:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r16 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r20 = r3
            java.lang.String r3 = "Unexpected output size of "
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = r1.getAlgorithm()
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = " digest: "
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L101:
            r16 = r0
            r18 = r5
            r19 = 5
            long r0 = (long) r2
            long r23 = r23 + r0
            long r0 = (long) r2
            long r6 = r6 - r0
            int r14 = r14 + 1
            r8 = r28
            r1 = r29
            r2 = r25
            r0 = r27
            goto L83
        L119:
            r0 = move-exception
            r18 = r5
            r1 = r0
            r0 = r1
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Failed to read chunk #"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r14)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r0)
            throw r1
        L137:
            r27 = r0
            r25 = r2
            r18 = r5
            r19 = 5
            int r4 = r4 + 1
            r8 = r28
            r1 = r29
            r16 = r14
            r14 = r19
            r6 = 1048576(0x100000, double:5.180654E-318)
            goto L73
        L14e:
            r25 = r2
            r18 = r5
            r0 = 0
        L153:
            int r1 = r9.length
            if (r0 >= r1) goto L168
            r1 = r9[r0]
            r2 = r11[r0]
            r3 = r10[r0]
            byte[] r4 = r3.digest(r2)
            r5 = r30
            r5.put(r1, r4)
            int r0 = r0 + 1
            goto L153
        L168:
            r5 = r30
            return
        L16b:
            r25 = r2
            java.security.DigestException r0 = new java.security.DigestException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Input too long: "
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = r25
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r4 = " chunks"
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static com.android.apksig.util.DataSource copyWithModifiedCDOffset(com.android.apksig.util.DataSource r6, com.android.apksig.util.DataSource r7) throws java.io.IOException {
            long r0 = r6.size()
            long r2 = r7.size()
            int r2 = (int) r2
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2.order(r3)
            long r3 = r7.size()
            int r3 = (int) r3
            r4 = 0
            r7.copyTo(r4, r3, r2)
            r2.flip()
            com.android.apksig.internal.zip.ZipUtils.setZipEocdCentralDirectoryOffset(r2, r0)
            com.android.apksig.util.DataSource r3 = com.android.apksig.util.DataSources.asDataSource(r2)
            return r3
    }

    private static java.nio.ByteBuffer createVerityDigestBuffer(boolean r3) {
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256
            int r0 = r0.getChunkDigestOutputSizeBytes()
            if (r3 == 0) goto La
            int r0 = r0 + 8
        La:
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            return r1
    }

    public static byte[] encodeAsLengthPrefixedElement(byte[] r2) {
            r0 = 1
            byte[][] r0 = new byte[r0]
            r1 = 0
            r0[r1] = r2
            byte[] r1 = encodeAsSequenceOfLengthPrefixedElements(r0)
            return r1
    }

    public static byte[] encodeAsSequenceOfLengthPrefixedElements(java.util.List<byte[]> r1) {
            int r0 = r1.size()
            byte[][] r0 = new byte[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            byte[][] r0 = (byte[][]) r0
            byte[] r0 = encodeAsSequenceOfLengthPrefixedElements(r0)
            return r0
    }

    public static byte[] encodeAsSequenceOfLengthPrefixedElements(byte[][] r6) {
            r0 = 0
            int r1 = r6.length
            r2 = 0
            r3 = r2
        L4:
            if (r3 >= r1) goto Lf
            r4 = r6[r3]
            int r5 = r4.length
            int r5 = r5 + 4
            int r0 = r0 + r5
            int r3 = r3 + 1
            goto L4
        Lf:
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r3)
            int r3 = r6.length
        L19:
            if (r2 >= r3) goto L27
            r4 = r6[r2]
            int r5 = r4.length
            r1.putInt(r5)
            r1.put(r4)
            int r2 = r2 + 1
            goto L19
        L27:
            byte[] r2 = r1.array()
            return r2
    }

    public static byte[] encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r1) {
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r1)
            return r0
    }

    public static java.util.List<byte[]> encodeCertificates(java.util.List<java.security.cert.X509Certificate> r4) throws java.security.cert.CertificateEncodingException {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            r0.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r1.next()
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            byte[] r3 = r2.getEncoded()
            r0.add(r3)
            goto Ld
        L21:
            return r0
    }

    public static byte[] encodePublicKey(java.security.PublicKey r14) throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException {
            r0 = 0
            java.lang.String r1 = "X.509"
            java.lang.String r2 = r14.getFormat()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L9b
            byte[] r0 = r14.getEncoded()
            java.lang.String r1 = r14.getAlgorithm()
            java.lang.String r2 = "RSA"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L25
            java.lang.String r2 = "1.2.840.113549.1.1.1"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L9b
        L25:
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r0)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.lang.Class<com.android.apksig.internal.x509.SubjectPublicKeyInfo> r3 = com.android.apksig.internal.x509.SubjectPublicKeyInfo.class
            java.lang.Object r3 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r2, r3)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            com.android.apksig.internal.x509.SubjectPublicKeyInfo r3 = (com.android.apksig.internal.x509.SubjectPublicKeyInfo) r3     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.nio.ByteBuffer r4 = r3.subjectPublicKey     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            byte r5 = r4.get()     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.lang.Class<com.android.apksig.internal.x509.RSAPublicKey> r6 = com.android.apksig.internal.x509.RSAPublicKey.class
            java.lang.Object r6 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r4, r6)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            com.android.apksig.internal.x509.RSAPublicKey r6 = (com.android.apksig.internal.x509.RSAPublicKey) r6     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.math.BigInteger r7 = r6.modulus     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.math.BigInteger r8 = java.math.BigInteger.ZERO     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            int r7 = r7.compareTo(r8)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            if (r7 >= 0) goto L7b
            java.math.BigInteger r7 = r6.modulus     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            byte[] r7 = r7.toByteArray()     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            int r8 = r7.length     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r9 = 1
            int r8 = r8 + r9
            byte[] r8 = new byte[r8]     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r10 = 0
            r8[r10] = r10     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            int r11 = r7.length     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.lang.System.arraycopy(r7, r10, r8, r9, r11)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.math.BigInteger r11 = new java.math.BigInteger     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r11.<init>(r8)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r6.modulus = r11     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            byte[] r11 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r6)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            int r12 = r11.length     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            int r12 = r12 + r9
            byte[] r12 = new byte[r12]     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r12[r10] = r5     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            int r13 = r11.length     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.lang.System.arraycopy(r11, r10, r12, r9, r13)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            java.nio.ByteBuffer r9 = java.nio.ByteBuffer.wrap(r12)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r3.subjectPublicKey = r9     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            byte[] r9 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r3)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L7c com.android.apksig.internal.asn1.Asn1DecodingException -> L7e
            r0 = r9
        L7b:
            goto L9b
        L7c:
            r2 = move-exception
            goto L7f
        L7e:
            r2 = move-exception
        L7f:
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Caught a exception encoding the public key: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            r2.printStackTrace()
            r0 = 0
        L9b:
            java.lang.String r1 = " of class "
            java.lang.String r2 = "Failed to obtain X.509 encoded form of public key "
            if (r0 != 0) goto Le0
        La2:
            java.lang.String r3 = r14.getAlgorithm()     // Catch: java.security.spec.InvalidKeySpecException -> Lb8
            java.security.KeyFactory r3 = java.security.KeyFactory.getInstance(r3)     // Catch: java.security.spec.InvalidKeySpecException -> Lb8
            java.lang.Class<java.security.spec.X509EncodedKeySpec> r4 = java.security.spec.X509EncodedKeySpec.class
            java.security.spec.KeySpec r3 = r3.getKeySpec(r14, r4)     // Catch: java.security.spec.InvalidKeySpecException -> Lb8
            java.security.spec.X509EncodedKeySpec r3 = (java.security.spec.X509EncodedKeySpec) r3     // Catch: java.security.spec.InvalidKeySpecException -> Lb8
            byte[] r3 = r3.getEncoded()     // Catch: java.security.spec.InvalidKeySpecException -> Lb8
            r0 = r3
            goto Le0
        Lb8:
            r3 = move-exception
            java.security.InvalidKeyException r4 = new java.security.InvalidKeyException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r2 = r5.append(r2)
            java.lang.StringBuilder r2 = r2.append(r14)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.Class r2 = r14.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r4.<init>(r1, r3)
            throw r4
        Le0:
            if (r0 == 0) goto Le6
            int r3 = r0.length
            if (r3 == 0) goto Le6
            return r0
        Le6:
            java.security.InvalidKeyException r3 = new java.security.InvalidKeyException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.StringBuilder r2 = r2.append(r14)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.Class r2 = r14.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3.<init>(r1)
            throw r3
    }

    public static java.nio.ByteBuffer findApkSignatureSchemeBlock(java.nio.ByteBuffer r3, int r4, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r5) throws com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.findApkSignatureSchemeBlock(r3, r4)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L5
            return r0
        L5:
            r0 = move-exception
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignatureNotFoundException r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SignatureNotFoundException
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2)
            throw r1
    }

    public static com.android.apksig.internal.apk.SignatureInfo findSignature(com.android.apksig.util.DataSource r3, com.android.apksig.apk.ApkUtils.ZipSections r4, int r5, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r6) throws java.io.IOException, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            com.android.apksig.internal.apk.SignatureInfo r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.findSignature(r3, r4, r5)     // Catch: com.android.apksig.internal.apk.SignatureNotFoundException -> L5
            return r0
        L5:
            r0 = move-exception
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignatureNotFoundException r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SignatureNotFoundException
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2)
            throw r1
    }

    public static byte[] generateApkSigningBlock(java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> r14) {
            r0 = 0
            java.util.Iterator r1 = r14.iterator()
        L5:
            boolean r2 = r1.hasNext()
            r3 = 12
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.util.Pair r2 = (com.android.apksig.internal.util.Pair) r2
            java.lang.Object r4 = r2.getFirst()
            byte[] r4 = (byte[]) r4
            int r4 = r4.length
            int r4 = r4 + r3
            int r0 = r0 + r4
            goto L5
        L1d:
            int r1 = r0 + 8
            int r1 = r1 + 8
            int r1 = r1 + 16
            r2 = 0
            int r4 = r1 % 4096
            if (r4 == 0) goto L4a
            int r4 = r1 % 4096
            int r4 = 4096 - r4
            if (r4 >= r3) goto L30
            int r4 = r4 + 4096
        L30:
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r2 = r3.order(r5)
            int r3 = r4 + (-8)
            long r5 = (long) r3
            r2.putLong(r5)
            r3 = 1114793335(0x42726577, float:60.599087)
            r2.putInt(r3)
            r2.rewind()
            int r1 = r1 + r4
        L4a:
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            r3.order(r4)
            long r4 = (long) r1
            r6 = 8
            long r4 = r4 - r6
            r3.putLong(r4)
            java.util.Iterator r6 = r14.iterator()
        L5e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L89
            java.lang.Object r7 = r6.next()
            com.android.apksig.internal.util.Pair r7 = (com.android.apksig.internal.util.Pair) r7
            java.lang.Object r8 = r7.getFirst()
            byte[] r8 = (byte[]) r8
            java.lang.Object r9 = r7.getSecond()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            int r10 = r8.length
            long r10 = (long) r10
            r12 = 4
            long r10 = r10 + r12
            r3.putLong(r10)
            r3.putInt(r9)
            r3.put(r8)
            goto L5e
        L89:
            if (r2 == 0) goto L8e
            r3.put(r2)
        L8e:
            r3.putLong(r4)
            byte[] r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.APK_SIGNING_BLOCK_MAGIC
            r3.put(r6)
            byte[] r6 = r3.array()
            return r6
    }

    public static com.android.apksig.internal.util.Pair<com.android.apksig.util.DataSource, java.lang.Integer> generateApkSigningBlockPadding(com.android.apksig.util.DataSource r7, boolean r8) {
            r0 = 0
            if (r8 == 0) goto L2f
            long r1 = r7.size()
            r3 = 4096(0x1000, double:2.0237E-320)
            long r1 = r1 % r3
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L2f
        L11:
            long r1 = r7.size()
            long r1 = r1 % r3
            long r3 = r3 - r1
            int r0 = (int) r3
            com.android.apksig.internal.util.ChainedDataSource r1 = new com.android.apksig.internal.util.ChainedDataSource
            r2 = 2
            com.android.apksig.util.DataSource[] r2 = new com.android.apksig.util.DataSource[r2]
            r3 = 0
            r2[r3] = r7
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r0)
            com.android.apksig.util.DataSource r3 = com.android.apksig.util.DataSources.asDataSource(r3)
            r4 = 1
            r2[r4] = r3
            r1.<init>(r2)
            r7 = r1
        L2f:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.android.apksig.internal.util.Pair r1 = com.android.apksig.internal.util.Pair.of(r7, r1)
            return r1
    }

    public static byte[] generatePkcs7DerEncodedMessage(byte[] r10, java.nio.ByteBuffer r11, java.util.List<java.security.cert.X509Certificate> r12, com.android.apksig.internal.pkcs7.AlgorithmIdentifier r13, com.android.apksig.internal.pkcs7.AlgorithmIdentifier r14) throws com.android.apksig.internal.asn1.Asn1EncodingException, java.security.cert.CertificateEncodingException {
            com.android.apksig.internal.pkcs7.SignerInfo r0 = new com.android.apksig.internal.pkcs7.SignerInfo
            r0.<init>()
            r1 = 1
            r0.version = r1
            r2 = 0
            java.lang.Object r2 = r12.get(r2)
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            javax.security.auth.x500.X500Principal r3 = r2.getIssuerX500Principal()
            com.android.apksig.internal.pkcs7.SignerIdentifier r4 = new com.android.apksig.internal.pkcs7.SignerIdentifier
            com.android.apksig.internal.pkcs7.IssuerAndSerialNumber r5 = new com.android.apksig.internal.pkcs7.IssuerAndSerialNumber
            com.android.apksig.internal.asn1.Asn1OpaqueObject r6 = new com.android.apksig.internal.asn1.Asn1OpaqueObject
            byte[] r7 = r3.getEncoded()
            r6.<init>(r7)
            java.math.BigInteger r7 = r2.getSerialNumber()
            r5.<init>(r6, r7)
            r4.<init>(r5)
            r0.sid = r4
            r0.digestAlgorithm = r13
            r0.signatureAlgorithm = r14
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r10)
            r0.signature = r4
            com.android.apksig.internal.pkcs7.SignedData r4 = new com.android.apksig.internal.pkcs7.SignedData
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r12.size()
            r5.<init>(r6)
            r4.certificates = r5
            java.util.Iterator r5 = r12.iterator()
        L4a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L65
            java.lang.Object r6 = r5.next()
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
            java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject> r7 = r4.certificates
            com.android.apksig.internal.asn1.Asn1OpaqueObject r8 = new com.android.apksig.internal.asn1.Asn1OpaqueObject
            byte[] r9 = r6.getEncoded()
            r8.<init>(r9)
            r7.add(r8)
            goto L4a
        L65:
            r4.version = r1
            java.util.List r1 = java.util.Collections.singletonList(r13)
            r4.digestAlgorithms = r1
            com.android.apksig.internal.pkcs7.EncapsulatedContentInfo r1 = new com.android.apksig.internal.pkcs7.EncapsulatedContentInfo
            java.lang.String r5 = "1.2.840.113549.1.7.1"
            r1.<init>(r5)
            r4.encapContentInfo = r1
            com.android.apksig.internal.pkcs7.EncapsulatedContentInfo r1 = r4.encapContentInfo
            r1.content = r11
            java.util.List r1 = java.util.Collections.singletonList(r0)
            r4.signerInfos = r1
            com.android.apksig.internal.pkcs7.ContentInfo r1 = new com.android.apksig.internal.pkcs7.ContentInfo
            r1.<init>()
            java.lang.String r5 = "1.2.840.113549.1.7.2"
            r1.contentType = r5
            com.android.apksig.internal.asn1.Asn1OpaqueObject r5 = new com.android.apksig.internal.asn1.Asn1OpaqueObject
            byte[] r6 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r4)
            r5.<init>(r6)
            r1.content = r5
            byte[] r5 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r1)
            return r5
    }

    public static java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> generateSignaturesOverData(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r13, byte[] r14) throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, java.security.SignatureException {
            java.lang.String r0 = "Failed to sign using "
            java.lang.String r1 = " signature using public key from certificate"
            java.lang.String r2 = "Failed to verify generated "
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r4 = r13.signatureAlgorithms
            int r4 = r4.size()
            r3.<init>(r4)
            java.util.List<java.security.cert.X509Certificate> r4 = r13.certificates
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4
            java.security.PublicKey r4 = r4.getPublicKey()
            java.util.List<com.android.apksig.internal.apk.SignatureAlgorithm> r5 = r13.signatureAlgorithms
            java.util.Iterator r5 = r5.iterator()
        L24:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L105
            java.lang.Object r6 = r5.next()
            com.android.apksig.internal.apk.SignatureAlgorithm r6 = (com.android.apksig.internal.apk.SignatureAlgorithm) r6
            com.android.apksig.internal.util.Pair r7 = r6.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r8 = r7.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r7.getSecond()
            java.security.spec.AlgorithmParameterSpec r9 = (java.security.spec.AlgorithmParameterSpec) r9
            java.security.Signature r10 = java.security.Signature.getInstance(r8)     // Catch: java.security.SignatureException -> Ld3 java.security.InvalidAlgorithmParameterException -> Ld5 java.security.InvalidKeyException -> Led
            java.security.PrivateKey r11 = r13.privateKey     // Catch: java.security.SignatureException -> Ld3 java.security.InvalidAlgorithmParameterException -> Ld5 java.security.InvalidKeyException -> Led
            r10.initSign(r11)     // Catch: java.security.SignatureException -> Ld3 java.security.InvalidAlgorithmParameterException -> Ld5 java.security.InvalidKeyException -> Led
            if (r9 == 0) goto L4f
            r10.setParameter(r9)     // Catch: java.security.SignatureException -> Ld3 java.security.InvalidAlgorithmParameterException -> Ld5 java.security.InvalidKeyException -> Led
        L4f:
            r10.update(r14)     // Catch: java.security.SignatureException -> Ld3 java.security.InvalidAlgorithmParameterException -> Ld5 java.security.InvalidKeyException -> Led
            byte[] r11 = r10.sign()     // Catch: java.security.SignatureException -> Ld3 java.security.InvalidAlgorithmParameterException -> Ld5 java.security.InvalidKeyException -> Led
            r10 = r11
            java.security.Signature r11 = java.security.Signature.getInstance(r8)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            r11.initVerify(r4)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            if (r9 == 0) goto L64
            r11.setParameter(r9)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
        L64:
            r11.update(r14)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            boolean r12 = r11.verify(r10)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            if (r12 == 0) goto L7e
        L6e:
            int r11 = r6.getId()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            com.android.apksig.internal.util.Pair r11 = com.android.apksig.internal.util.Pair.of(r11, r10)
            r3.add(r11)
            goto L24
        L7e:
            java.security.SignatureException r0 = new java.security.SignatureException     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            r5.<init>()     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            java.lang.StringBuilder r5 = r5.append(r2)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            java.lang.StringBuilder r5 = r5.append(r8)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            java.lang.StringBuilder r5 = r5.append(r1)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            java.lang.String r5 = r5.toString()     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            r0.<init>(r5)     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
            throw r0     // Catch: java.security.SignatureException -> L99 java.security.InvalidAlgorithmParameterException -> L9b java.security.InvalidKeyException -> Lb7
        L99:
            r0 = move-exception
            goto L9c
        L9b:
            r0 = move-exception
        L9c:
            java.security.SignatureException r5 = new java.security.SignatureException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r2 = r11.append(r2)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r5.<init>(r1, r0)
            throw r5
        Lb7:
            r0 = move-exception
            java.security.InvalidKeyException r5 = new java.security.InvalidKeyException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r2 = r11.append(r2)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r5.<init>(r1, r0)
            throw r5
        Ld3:
            r1 = move-exception
            goto Ld6
        Ld5:
            r1 = move-exception
        Ld6:
            java.security.SignatureException r2 = new java.security.SignatureException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0, r1)
            throw r2
        Led:
            r1 = move-exception
            java.security.InvalidKeyException r2 = new java.security.InvalidKeyException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0, r1)
            throw r2
        L105:
            return r3
    }

    public static java.util.List<com.android.apksig.internal.util.Pair<java.util.List<java.security.cert.X509Certificate>, byte[]>> getApkSignatureBlockSigners(byte[] r13) throws com.android.apksig.apk.ApkFormatException, java.security.cert.CertificateException {
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r13)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            java.nio.ByteBuffer r1 = getLengthPrefixedSlice(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L12:
            boolean r3 = r1.hasRemaining()
            if (r3 == 0) goto L9c
            java.nio.ByteBuffer r3 = getLengthPrefixedSlice(r1)
            int r4 = r3.remaining()
            byte[] r4 = new byte[r4]
            r3.get(r4)
            r3.rewind()
            java.nio.ByteBuffer r5 = getLengthPrefixedSlice(r3)
            getLengthPrefixedSlice(r5)
            java.nio.ByteBuffer r6 = getLengthPrefixedSlice(r5)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L38:
            boolean r8 = r6.hasRemaining()
            if (r8 == 0) goto L93
            int r8 = r6.getInt()
            byte[] r9 = new byte[r8]
            int r10 = r6.remaining()
            if (r8 > r10) goto L5a
            r6.get(r9)
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r10 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate
            java.security.cert.X509Certificate r11 = com.android.apksig.internal.util.X509CertificateUtils.generateCertificate(r9)
            r10.<init>(r11, r9)
            r7.add(r10)
            goto L38
        L5a:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Cert index "
            java.lang.StringBuilder r11 = r11.append(r12)
            int r12 = r7.size()
            int r12 = r12 + 1
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r12 = " under signer index "
            java.lang.StringBuilder r11 = r11.append(r12)
            int r12 = r2.size()
            int r12 = r12 + 1
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r12 = " size out of range: "
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r8)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L93:
            com.android.apksig.internal.util.Pair r8 = com.android.apksig.internal.util.Pair.of(r7, r4)
            r2.add(r8)
            goto L12
        L9c:
            return r2
    }

    public static java.util.List<com.android.apksig.internal.util.Pair<byte[], java.lang.Integer>> getApkSignatureBlocks(com.android.apksig.util.DataSource r11) throws java.io.IOException {
            long r0 = r11.size()
            long r2 = r11.size()
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L83
            r2 = 32
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L83
        L16:
            long r2 = r11.size()
            int r2 = (int) r2
            int r2 = r2 + (-32)
            r6 = 8
            java.nio.ByteBuffer r2 = r11.getByteBuffer(r6, r2)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2.order(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L2d:
            boolean r6 = r2.hasRemaining()
            if (r6 == 0) goto L82
            long r6 = r2.getLong()
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 > 0) goto L59
            r8 = 4
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 < 0) goto L59
            int r8 = r2.getInt()
            int r9 = (int) r6
            int r9 = r9 + (-4)
            byte[] r9 = new byte[r9]
            r2.get(r9)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            com.android.apksig.internal.util.Pair r10 = com.android.apksig.internal.util.Pair.of(r9, r10)
            r3.add(r10)
            goto L2d
        L59:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = "Block index "
            java.lang.StringBuilder r5 = r5.append(r8)
            int r8 = r3.size()
            int r8 = r8 + 1
            java.lang.StringBuilder r5 = r5.append(r8)
            java.lang.String r8 = " size out of range: "
            java.lang.StringBuilder r5 = r5.append(r8)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L82:
            return r3
        L83:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "APK signing block size out of range: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    private static long getChunkCount(long r4, long r6) {
            long r0 = r4 + r6
            r2 = 1
            long r0 = r0 - r2
            long r0 = r0 / r6
            return r0
    }

    public static java.nio.ByteBuffer getLengthPrefixedSlice(java.nio.ByteBuffer r1) throws com.android.apksig.apk.ApkFormatException {
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r1)
            return r0
    }

    public static <T extends com.android.apksig.internal.apk.ApkSupportedSignature> java.util.List<T> getSignaturesToVerify(java.util.List<T> r1, int r2, int r3) throws com.android.apksig.internal.apk.ApkSigningBlockUtils.NoSupportedSignaturesException {
            r0 = 0
            java.util.List r0 = getSignaturesToVerify(r1, r2, r3, r0)
            return r0
    }

    public static <T extends com.android.apksig.internal.apk.ApkSupportedSignature> java.util.List<T> getSignaturesToVerify(java.util.List<T> r3, int r4, int r5, boolean r6) throws com.android.apksig.internal.apk.ApkSigningBlockUtils.NoSupportedSignaturesException {
            java.util.List r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getSignaturesToVerify(r3, r4, r5, r6)     // Catch: com.android.apksig.internal.apk.NoApkSupportedSignaturesException -> L5
            return r0
        L5:
            r0 = move-exception
            com.android.apksig.internal.apk.ApkSigningBlockUtils$NoSupportedSignaturesException r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$NoSupportedSignaturesException
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2)
            throw r1
    }

    static /* synthetic */ java.lang.Runnable lambda$computeOneMbChunkContentDigests$0(com.android.apksig.internal.apk.ApkSigningBlockUtils.ChunkSupplier r2, java.util.List r3) {
            com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigester r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$ChunkDigester
            r1 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static byte[] pickBestDigestForV4(java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r5) {
            com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.V4_CONTENT_DIGEST_ALGORITHMS
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            boolean r4 = r5.containsKey(r3)
            if (r4 == 0) goto L15
            java.lang.Object r0 = r5.get(r3)
            byte[] r0 = (byte[]) r0
            return r0
        L15:
            int r2 = r2 + 1
            goto L4
        L18:
            r0 = 0
            return r0
    }

    public static byte[] readLengthPrefixedByteArray(java.nio.ByteBuffer r1) throws com.android.apksig.apk.ApkFormatException {
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r1)
            return r0
    }

    private static void setUnsignedInt32LittleEndian(int r2, byte[] r3, int r4) {
            r0 = r2 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r3[r4] = r0
            int r0 = r4 + 1
            int r1 = r2 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r3[r0] = r1
            int r0 = r4 + 2
            int r1 = r2 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r3[r0] = r1
            int r0 = r4 + 3
            int r1 = r2 >> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r3[r0] = r1
            return
    }

    public static java.lang.String toHex(byte[] r1) {
            java.lang.String r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.toHex(r1)
            return r0
    }

    public static void verifyIntegrity(com.android.apksig.util.RunnablesExecutor r18, com.android.apksig.util.DataSource r19, com.android.apksig.util.DataSource r20, java.nio.ByteBuffer r21, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r22, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r23) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            r1 = r21
            r2 = r22
            r3 = r23
            boolean r0 = r22.isEmpty()
            if (r0 != 0) goto L1a0
            int r0 = r21.remaining()
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r0)
            int r5 = r21.position()
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r0)
            r4.put(r1)
            r4.flip()
            r1.position(r5)
            long r6 = r19.size()
            com.android.apksig.internal.zip.ZipUtils.setZipEocdCentralDirectoryOffset(r4, r6)
            com.android.apksig.internal.util.ByteBufferDataSource r0 = new com.android.apksig.internal.util.ByteBufferDataSource     // Catch: java.security.DigestException -> L18f
            r0.<init>(r4)     // Catch: java.security.DigestException -> L18f
            r6 = r18
            r7 = r19
            r8 = r20
            java.util.Map r0 = computeContentDigests(r6, r2, r7, r8, r0)     // Catch: java.security.DigestException -> L18d
            com.android.apksig.internal.apk.ContentDigestAlgorithm r9 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256     // Catch: java.security.DigestException -> L18d
            boolean r9 = r0.containsKey(r9)     // Catch: java.security.DigestException -> L18d
            if (r9 == 0) goto La1
            long r9 = r19.size()     // Catch: java.security.DigestException -> L9a
            r11 = 4096(0x1000, double:2.0237E-320)
            long r9 = r9 % r11
            r13 = 0
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 != 0) goto L7d
            long r9 = com.android.apksig.internal.zip.ZipUtils.getZipEocdCentralDirectoryOffset(r21)     // Catch: java.security.DigestException -> L9a
            long r15 = r19.size()     // Catch: java.security.DigestException -> L9a
            long r13 = r9 - r15
            long r11 = r13 % r11
            r15 = 0
            int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r11 != 0) goto L64
            goto La1
        L64:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException     // Catch: java.security.DigestException -> L9a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.security.DigestException -> L9a
            r12.<init>()     // Catch: java.security.DigestException -> L9a
            java.lang.String r15 = "APK Signing Block size is not multiple of page size: "
            java.lang.StringBuilder r12 = r12.append(r15)     // Catch: java.security.DigestException -> L9a
            java.lang.StringBuilder r12 = r12.append(r13)     // Catch: java.security.DigestException -> L9a
            java.lang.String r12 = r12.toString()     // Catch: java.security.DigestException -> L9a
            r11.<init>(r12)     // Catch: java.security.DigestException -> L9a
            throw r11     // Catch: java.security.DigestException -> L9a
        L7d:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException     // Catch: java.security.DigestException -> L9a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.security.DigestException -> L9a
            r10.<init>()     // Catch: java.security.DigestException -> L9a
            java.lang.String r11 = "APK Signing Block is not aligned on 4k boundary: "
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.security.DigestException -> L9a
            long r11 = r19.size()     // Catch: java.security.DigestException -> L9a
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.security.DigestException -> L9a
            java.lang.String r10 = r10.toString()     // Catch: java.security.DigestException -> L9a
            r9.<init>(r10)     // Catch: java.security.DigestException -> L9a
            throw r9     // Catch: java.security.DigestException -> L9a
        L9a:
            r0 = move-exception
            r16 = r4
            r17 = r5
            goto L198
        La1:
            java.util.Set r9 = r0.keySet()
            boolean r9 = r2.equals(r9)
            if (r9 == 0) goto L162
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r9 = r3.signers
            java.util.Iterator r9 = r9.iterator()
        Lb2:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L161
            java.lang.Object r10 = r9.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r10 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo) r10
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r11 = r10.contentDigests
            java.util.Iterator r11 = r11.iterator()
        Lc4:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L157
            java.lang.Object r12 = r11.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r12 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r12
            int r13 = r12.getSignatureAlgorithmId()
            com.android.apksig.internal.apk.SignatureAlgorithm r13 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r13)
            if (r13 != 0) goto Ldc
            goto Lc4
        Ldc:
            com.android.apksig.internal.apk.ContentDigestAlgorithm r14 = r13.getContentDigestAlgorithm()
            boolean r15 = r2.contains(r14)
            if (r15 != 0) goto Le8
            goto Lc4
        Le8:
            byte[] r15 = r12.getValue()
            java.lang.Object r16 = r0.get(r14)
            r1 = r16
            byte[] r1 = (byte[]) r1
            boolean r16 = java.util.Arrays.equals(r15, r1)
            if (r16 != 0) goto L146
            r16 = r4
            int r4 = r3.signatureSchemeVersion
            r17 = r5
            r5 = 2
            if (r4 != r5) goto L11d
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V2_SIG_APK_DIGEST_DID_NOT_VERIFY
            java.lang.String r5 = toHex(r15)
            java.lang.String r6 = toHex(r1)
            java.lang.Object[] r5 = new java.lang.Object[]{r14, r5, r6}
            r10.addError(r4, r5)
            r6 = r18
            r1 = r21
            r4 = r16
            r5 = r17
            goto Lc4
        L11d:
            int r4 = r3.signatureSchemeVersion
            r5 = 3
            if (r4 != r5) goto L13c
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V3_SIG_APK_DIGEST_DID_NOT_VERIFY
            java.lang.String r5 = toHex(r15)
            java.lang.String r6 = toHex(r1)
            java.lang.Object[] r5 = new java.lang.Object[]{r14, r5, r6}
            r10.addError(r4, r5)
            r6 = r18
            r1 = r21
            r4 = r16
            r5 = r17
            goto Lc4
        L13c:
            r6 = r18
            r1 = r21
            r4 = r16
            r5 = r17
            goto Lc4
        L146:
            r16 = r4
            r17 = r5
            java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r4 = r10.verifiedContentDigests
            r4.put(r14, r1)
            r6 = r18
            r1 = r21
            r4 = r16
            goto Lc4
        L157:
            r16 = r4
            r17 = r5
            r6 = r18
            r1 = r21
            goto Lb2
        L161:
            return
        L162:
            r16 = r4
            r17 = r5
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Mismatch between sets of requested and computed content digests . Requested: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r5 = ", computed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.util.Set r5 = r0.keySet()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
        L18d:
            r0 = move-exception
            goto L194
        L18f:
            r0 = move-exception
            r7 = r19
            r8 = r20
        L194:
            r16 = r4
            r17 = r5
        L198:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r4 = "Failed to compute content digests"
            r1.<init>(r4, r0)
            throw r1
        L1a0:
            r7 = r19
            r8 = r20
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "No content digests found"
            r0.<init>(r1)
            throw r0
    }
}
