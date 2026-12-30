package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class FileChannelDataSource implements com.android.apksig.util.DataSource {
    private static final int MAX_READ_CHUNK_SIZE = 1048576;
    private final java.nio.channels.FileChannel mChannel;
    private final long mOffset;
    private final long mSize;

    public FileChannelDataSource(java.nio.channels.FileChannel r3) {
            r2 = this;
            r2.<init>()
            r2.mChannel = r3
            r0 = 0
            r2.mOffset = r0
            r0 = -1
            r2.mSize = r0
            return
    }

    public FileChannelDataSource(java.nio.channels.FileChannel r4, long r5, long r7) {
            r3 = this;
            r3.<init>()
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 < 0) goto L2d
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 < 0) goto L14
            r3.mChannel = r4
            r3.mOffset = r5
            r3.mSize = r7
            return
        L14:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2d:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "offset: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static void checkChunkValid(long r8, long r10, long r12) {
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto Lad
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 < 0) goto L94
            int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            java.lang.String r1 = ")"
            java.lang.String r2 = ") > source size ("
            java.lang.String r3 = "offset ("
            if (r0 > 0) goto L71
            long r4 = r8 + r10
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            java.lang.String r6 = ") + size ("
            if (r0 < 0) goto L4c
            int r0 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r0 > 0) goto L21
            return
        L21:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r3 = r7.append(r3)
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L4c:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r2 = ") overflow"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L71:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L94:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lad:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "offset: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public void copyTo(long r11, int r13, java.nio.ByteBuffer r14) throws java.io.IOException {
            r10 = this;
            long r6 = r10.size()
            long r2 = (long) r13
            r0 = r11
            r4 = r6
            checkChunkValid(r0, r2, r4)
            if (r13 != 0) goto Ld
            return
        Ld:
            int r0 = r14.remaining()
            if (r13 > r0) goto L45
            long r0 = r10.mOffset
            long r0 = r0 + r11
            r2 = r13
            int r3 = r14.limit()
            int r4 = r14.position()     // Catch: java.lang.Throwable -> L40
            int r4 = r4 + r13
            r14.limit(r4)     // Catch: java.lang.Throwable -> L40
        L23:
            if (r2 <= 0) goto L3b
            java.nio.channels.FileChannel r4 = r10.mChannel     // Catch: java.lang.Throwable -> L40
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L40
            java.nio.channels.FileChannel r5 = r10.mChannel     // Catch: java.lang.Throwable -> L38
            r5.position(r0)     // Catch: java.lang.Throwable -> L38
            java.nio.channels.FileChannel r5 = r10.mChannel     // Catch: java.lang.Throwable -> L38
            int r5 = r5.read(r14)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            long r8 = (long) r5     // Catch: java.lang.Throwable -> L38
            long r0 = r0 + r8
            int r2 = r2 - r5
            goto L23
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5     // Catch: java.lang.Throwable -> L40
        L3b:
            r14.limit(r3)
            return
        L40:
            r4 = move-exception
            r14.limit(r3)
            throw r4
        L45:
            java.nio.BufferOverflowException r0 = new java.nio.BufferOverflowException
            r0.<init>()
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public void feed(long r16, long r18, com.android.apksig.util.DataSink r20) throws java.io.IOException {
            r15 = this;
            r1 = r15
            long r8 = r15.size()
            r2 = r16
            r4 = r18
            r6 = r8
            checkChunkValid(r2, r4, r6)
            r2 = 0
            int r0 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            if (r0 != 0) goto L14
            return
        L14:
            long r4 = r1.mOffset
            long r4 = r4 + r16
            r6 = r18
            r10 = 1048576(0x100000, double:5.180654E-318)
            long r10 = java.lang.Math.min(r6, r10)
            int r0 = (int) r10
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocateDirect(r0)
        L26:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto L6e
            int r0 = r10.capacity()
            long r11 = (long) r0
            long r11 = java.lang.Math.min(r6, r11)
            int r11 = (int) r11
            r12 = r11
            r10.limit(r11)
            java.nio.channels.FileChannel r13 = r1.mChannel
            monitor-enter(r13)
            java.nio.channels.FileChannel r0 = r1.mChannel     // Catch: java.lang.Throwable -> L67
            r0.position(r4)     // Catch: java.lang.Throwable -> L67
        L40:
            if (r12 <= 0) goto L54
            java.nio.channels.FileChannel r0 = r1.mChannel     // Catch: java.lang.Throwable -> L67
            int r0 = r0.read(r10)     // Catch: java.lang.Throwable -> L67
            if (r0 < 0) goto L4c
            int r12 = r12 - r0
            goto L40
        L4c:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = "Unexpected EOF encountered"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L67
            throw r2     // Catch: java.lang.Throwable -> L67
        L54:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L67
            r10.flip()
            r14 = r20
            r14.consume(r10)
            r10.clear()
            long r2 = (long) r11
            long r4 = r4 + r2
            long r2 = (long) r11
            long r6 = r6 - r2
            r2 = 0
            goto L26
        L67:
            r0 = move-exception
            r14 = r20
        L6a:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6c
            throw r0
        L6c:
            r0 = move-exception
            goto L6a
        L6e:
            r14 = r20
            return
    }

    @Override // com.android.apksig.util.DataSource
    public java.nio.ByteBuffer getByteBuffer(long r4, int r6) throws java.io.IOException {
            r3 = this;
            if (r6 < 0) goto Ld
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r6)
            r3.copyTo(r4, r6, r0)
            r0.flip()
            return r0
        Ld:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public long size() {
            r4 = this;
            long r0 = r4.mSize
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L13
            java.nio.channels.FileChannel r0 = r4.mChannel     // Catch: java.io.IOException -> Lf
            long r0 = r0.size()     // Catch: java.io.IOException -> Lf
            return r0
        Lf:
            r0 = move-exception
            r1 = 0
            return r1
        L13:
            long r0 = r4.mSize
            return r0
    }

    @Override // com.android.apksig.util.DataSource
    public com.android.apksig.internal.util.FileChannelDataSource slice(long r16, long r18) {
            r15 = this;
            r0 = r15
            long r7 = r15.size()
            r1 = r16
            r3 = r18
            r5 = r7
            checkChunkValid(r1, r3, r5)
            r1 = 0
            int r1 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r1 != 0) goto L18
            int r1 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r1 != 0) goto L18
            return r0
        L18:
            com.android.apksig.internal.util.FileChannelDataSource r1 = new com.android.apksig.internal.util.FileChannelDataSource
            java.nio.channels.FileChannel r10 = r0.mChannel
            long r2 = r0.mOffset
            long r11 = r2 + r16
            r9 = r1
            r13 = r18
            r9.<init>(r10, r11, r13)
            return r1
    }

    @Override // com.android.apksig.util.DataSource
    public /* bridge */ /* synthetic */ com.android.apksig.util.DataSource slice(long r1, long r3) {
            r0 = this;
            com.android.apksig.internal.util.FileChannelDataSource r1 = r0.slice(r1, r3)
            return r1
    }
}
