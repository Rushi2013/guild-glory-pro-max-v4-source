package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class VerityTreeBuilder implements java.lang.AutoCloseable {
    private static final int CHUNK_SIZE = 4096;
    private static final int DIGEST_PARALLELISM = 0;
    private static final java.lang.String JCA_ALGORITHM = "SHA-256";
    private static final int MAX_OUTSTANDING_CHUNKS = 4;
    private static final int MAX_PREFETCH_CHUNKS = 1024;
    private static final int MIN_CHUNKS_PER_WORKER = 8;
    private final java.util.concurrent.ExecutorService mExecutor;
    private final java.security.MessageDigest mMd;
    private final byte[] mSalt;

    static {
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            r1 = 32
            int r0 = java.lang.Math.min(r1, r0)
            com.android.apksig.internal.util.VerityTreeBuilder.DIGEST_PARALLELISM = r0
            return
    }

    public VerityTreeBuilder(byte[] r10) throws java.security.NoSuchAlgorithmException {
            r9 = this;
            r9.<init>()
            java.util.concurrent.ThreadPoolExecutor r8 = new java.util.concurrent.ThreadPoolExecutor
            int r1 = com.android.apksig.internal.util.VerityTreeBuilder.DIGEST_PARALLELISM
            int r2 = com.android.apksig.internal.util.VerityTreeBuilder.DIGEST_PARALLELISM
            r3 = 0
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ArrayBlockingQueue r6 = new java.util.concurrent.ArrayBlockingQueue
            r0 = 4
            r6.<init>(r0)
            java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy r7 = new java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy
            r7.<init>()
            r0 = r8
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r9.mExecutor = r8
            r9.mSalt = r10
            java.security.MessageDigest r0 = getNewMessageDigest()
            r9.mMd = r0
            return
    }

    private static int[] calculateLevelOffset(long r9, int r11) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            r1 = 4096(0x1000, double:2.0237E-320)
            long r3 = divideRoundup(r9, r1)
            long r5 = (long) r11
            long r5 = r5 * r3
            long r5 = divideRoundup(r5, r1)
            long r5 = r5 * r1
            java.lang.Long r7 = java.lang.Long.valueOf(r5)
            r0.add(r7)
            long r7 = (long) r11
            long r7 = r7 * r3
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 > 0) goto L52
        L20:
            int r1 = r0.size()
            int r1 = r1 + 1
            int[] r1 = new int[r1]
            r2 = 0
            r1[r2] = r2
            r2 = 0
        L2c:
            int r3 = r0.size()
            if (r2 >= r3) goto L51
            int r3 = r2 + 1
            r4 = r1[r2]
            int r5 = r0.size()
            int r5 = r5 - r2
            int r5 = r5 + (-1)
            java.lang.Object r5 = r0.get(r5)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            int r5 = java.lang.Math.toIntExact(r5)
            int r4 = r4 + r5
            r1[r3] = r4
            int r2 = r2 + 1
            goto L2c
        L51:
            return r1
        L52:
            long r1 = (long) r11
            long r9 = r3 * r1
            goto L5
    }

    private java.security.MessageDigest cloneMessageDigest() {
            r4 = this;
            java.security.MessageDigest r0 = r4.mMd     // Catch: java.lang.CloneNotSupportedException -> L9
            java.lang.Object r0 = r0.clone()     // Catch: java.lang.CloneNotSupportedException -> L9
            java.security.MessageDigest r0 = (java.security.MessageDigest) r0     // Catch: java.lang.CloneNotSupportedException -> L9
            return r0
        L9:
            r0 = move-exception
            java.security.MessageDigest r1 = getNewMessageDigest()     // Catch: java.security.NoSuchAlgorithmException -> Lf
            return r1
        Lf:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Failed to obtain an instance of a previously available message digest"
            r2.<init>(r3, r1)
            throw r2
    }

    private void digestDataByChunks(com.android.apksig.util.DataSource r24, com.android.apksig.util.DataSink r25) throws java.io.IOException {
            r23 = this;
            long r0 = r24.size()
            r2 = 4096(0x1000, double:2.0237E-320)
            long r4 = divideRoundup(r0, r2)
            int r4 = (int) r4
            r5 = 1024(0x400, float:1.435E-42)
            byte[][] r12 = new byte[r4]
            java.util.concurrent.Phaser r11 = new java.util.concurrent.Phaser
            r6 = 1
            r11.<init>(r6)
            r13 = 4194304(0x400000, double:2.0722615E-317)
            r6 = 0
            r8 = 0
            r15 = r8
            r7 = r6
        L1d:
            int r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r6 >= 0) goto L66
            r9 = 4194304(0x400000, double:2.0722615E-317)
            long r9 = r9 + r7
            long r16 = java.lang.Math.min(r9, r0)
            long r9 = r16 - r7
            int r10 = (int) r9
            r18 = r0
            long r0 = (long) r10
            long r0 = divideRoundup(r0, r2)
            int r0 = (int) r0
            int r1 = r0 * 4096
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            r6 = r24
            r6.copyTo(r7, r10, r1)
            r1.rewind()
            r9 = r15
            com.android.apksig.internal.util.VerityTreeBuilder$$ExternalSyntheticLambda0 r20 = new com.android.apksig.internal.util.VerityTreeBuilder$$ExternalSyntheticLambda0
            r6 = r20
            r21 = r7
            r7 = r23
            r8 = r1
            r2 = r10
            r10 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            r3 = r20
            r11.register()
            r6 = r23
            java.util.concurrent.ExecutorService r7 = r6.mExecutor
            r7.execute(r3)
            int r15 = r15 + r0
            long r7 = (long) r2
            long r7 = r21 + r7
            r0 = r18
            r2 = 4096(0x1000, double:2.0237E-320)
            goto L1d
        L66:
            r6 = r23
            r18 = r0
            r21 = r7
            r11.arriveAndAwaitAdvance()
            int r0 = r12.length
            r1 = 0
            r2 = r1
        L72:
            if (r2 >= r0) goto L7f
            r3 = r12[r2]
            int r7 = r3.length
            r8 = r25
            r8.consume(r3, r1, r7)
            int r2 = r2 + 1
            goto L72
        L7f:
            r8 = r25
            return
    }

    private static long divideRoundup(long r4, long r6) {
            long r0 = r4 + r6
            r2 = 1
            long r0 = r0 - r2
            long r0 = r0 / r6
            return r0
    }

    private static java.security.MessageDigest getNewMessageDigest() throws java.security.NoSuchAlgorithmException {
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            return r0
    }

    private byte[] saltedDigest(java.nio.ByteBuffer r2) {
            r1 = this;
            java.security.MessageDigest r0 = r1.mMd
            byte[] r0 = r1.saltedDigest(r0, r2)
            return r0
    }

    private byte[] saltedDigest(java.security.MessageDigest r2, java.nio.ByteBuffer r3) {
            r1 = this;
            r2.reset()
            byte[] r0 = r1.mSalt
            if (r0 == 0) goto Lc
            byte[] r0 = r1.mSalt
            r2.update(r0)
        Lc:
            r2.update(r3)
            byte[] r0 = r2.digest()
            return r0
    }

    private static java.nio.ByteBuffer slice(java.nio.ByteBuffer r2, int r3, int r4) {
            java.nio.ByteBuffer r0 = r2.duplicate()
            r1 = 0
            r0.position(r1)
            r0.limit(r4)
            r0.position(r3)
            java.nio.ByteBuffer r1 = r0.slice()
            return r1
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r1 = this;
            java.util.concurrent.ExecutorService r0 = r1.mExecutor
            r0.shutdownNow()
            return
    }

    public java.nio.ByteBuffer generateVerityTree(com.android.apksig.util.DataSource r13) throws java.io.IOException {
            r12 = this;
            java.security.MessageDigest r0 = r12.mMd
            int r0 = r0.getDigestLength()
            long r1 = r13.size()
            int[] r1 = calculateLevelOffset(r1, r0)
            int r2 = r1.length
            int r2 = r2 + (-1)
            r2 = r1[r2]
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            int r3 = r1.length
            int r3 = r3 + (-2)
        L1a:
            if (r3 < 0) goto L69
            com.android.apksig.internal.util.ByteBufferSink r4 = new com.android.apksig.internal.util.ByteBufferSink
            r5 = r1[r3]
            int r6 = r3 + 1
            r6 = r1[r6]
            java.nio.ByteBuffer r5 = slice(r2, r5, r6)
            r4.<init>(r5)
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r3 != r5) goto L35
            r5 = r13
            r12.digestDataByChunks(r5, r4)
            goto L4c
        L35:
            java.nio.ByteBuffer r5 = r2.asReadOnlyBuffer()
            int r6 = r3 + 1
            r6 = r1[r6]
            int r7 = r3 + 2
            r7 = r1[r7]
            java.nio.ByteBuffer r5 = slice(r5, r6, r7)
            com.android.apksig.util.DataSource r5 = com.android.apksig.util.DataSources.asDataSource(r5)
            r12.digestDataByChunks(r5, r4)
        L4c:
            long r6 = r5.size()
            r8 = 4096(0x1000, double:2.0237E-320)
            long r6 = divideRoundup(r6, r8)
            long r10 = (long) r0
            long r6 = r6 * r10
            long r8 = r6 % r8
            int r8 = (int) r8
            if (r8 <= 0) goto L66
            int r9 = 4096 - r8
            byte[] r9 = new byte[r9]
            r10 = 0
            int r11 = r9.length
            r4.consume(r9, r10, r11)
        L66:
            int r3 = r3 + (-1)
            goto L1a
        L69:
            return r2
    }

    public byte[] generateVerityTreeRootHash(com.android.apksig.util.DataSource r3) throws java.io.IOException {
            r2 = this;
            java.nio.ByteBuffer r0 = r2.generateVerityTree(r3)
            byte[] r1 = r2.getRootHashFromTree(r0)
            return r1
    }

    public byte[] generateVerityTreeRootHash(com.android.apksig.util.DataSource r8, com.android.apksig.util.DataSource r9, com.android.apksig.util.DataSource r10) throws java.io.IOException {
            r7 = this;
            long r0 = r8.size()
            r2 = 4096(0x1000, double:2.0237E-320)
            long r0 = r0 % r2
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L47
            long r0 = r8.size()
            long r4 = r10.size()
            int r4 = (int) r4
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r5)
            long r5 = r10.size()
            int r5 = (int) r5
            r10.copyTo(r2, r5, r4)
            r4.flip()
            com.android.apksig.internal.zip.ZipUtils.setZipEocdCentralDirectoryOffset(r4, r0)
            com.android.apksig.internal.util.ChainedDataSource r2 = new com.android.apksig.internal.util.ChainedDataSource
            r3 = 3
            com.android.apksig.util.DataSource[] r3 = new com.android.apksig.util.DataSource[r3]
            r5 = 0
            r3[r5] = r8
            r5 = 1
            r3[r5] = r9
            com.android.apksig.util.DataSource r5 = com.android.apksig.util.DataSources.asDataSource(r4)
            r6 = 2
            r3[r6] = r5
            r2.<init>(r3)
            byte[] r2 = r7.generateVerityTreeRootHash(r2)
            return r2
        L47:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "APK Signing Block size not a multiple of 4096: "
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r8.size()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public byte[] getRootHashFromTree(java.nio.ByteBuffer r4) throws java.io.IOException {
            r3 = this;
            java.nio.ByteBuffer r0 = r4.asReadOnlyBuffer()
            r1 = 0
            r2 = 4096(0x1000, float:5.74E-42)
            java.nio.ByteBuffer r0 = slice(r0, r1, r2)
            byte[] r1 = r3.saltedDigest(r0)
            return r1
    }

    /* renamed from: lambda$digestDataByChunks$0$com-android-apksig-internal-util-VerityTreeBuilder  reason: not valid java name */
    /* synthetic */ void m2x53c710b9(java.nio.ByteBuffer r7, int r8, byte[][] r9, java.util.concurrent.Phaser r10) {
            r6 = this;
            java.security.MessageDigest r0 = r6.cloneMessageDigest()
            r1 = 0
            int r2 = r7.capacity()
            r3 = r8
        La:
            if (r1 >= r2) goto L1d
            int r4 = r1 + 4096
            java.nio.ByteBuffer r4 = slice(r7, r1, r4)
            byte[] r5 = r6.saltedDigest(r0, r4)
            r9[r3] = r5
            int r1 = r1 + 4096
            int r3 = r3 + 1
            goto La
        L1d:
            r10.arriveAndDeregister()
            return
    }
}
