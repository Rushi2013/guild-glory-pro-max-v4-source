package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ByteBufferDataSource implements com.android.apksig.util.DataSource {
    private final java.nio.ByteBuffer mBuffer;
    private final int mSize;

    public ByteBufferDataSource(java.nio.ByteBuffer r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r0)
            return
    }

    private ByteBufferDataSource(java.nio.ByteBuffer r2, boolean r3) {
            r1 = this;
            r1.<init>()
            if (r3 == 0) goto La
            java.nio.ByteBuffer r0 = r2.slice()
            goto Lb
        La:
            r0 = r2
        Lb:
            r1.mBuffer = r0
            int r0 = r2.remaining()
            r1.mSize = r0
            return
    }

    private void checkChunkValid(long r10, long r12) {
            r9 = this;
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto Lb7
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 < 0) goto L9e
            int r0 = r9.mSize
            long r0 = (long) r0
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            java.lang.String r1 = ")"
            java.lang.String r2 = ") > source size ("
            java.lang.String r3 = "offset ("
            if (r0 > 0) goto L79
            long r4 = r10 + r12
            int r0 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            java.lang.String r6 = ") + size ("
            if (r0 < 0) goto L54
            int r0 = r9.mSize
            long r7 = (long) r0
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 > 0) goto L27
            return
        L27:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r3 = r7.append(r3)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.StringBuilder r3 = r3.append(r12)
            java.lang.StringBuilder r2 = r3.append(r2)
            int r3 = r9.mSize
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L54:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.StringBuilder r1 = r1.append(r12)
            java.lang.String r2 = ") overflow"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L79:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r2 = r3.append(r2)
            int r3 = r9.mSize
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9e:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r12)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lb7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "offset: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public void copyTo(long r2, int r4, java.nio.ByteBuffer r5) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.getByteBuffer(r2, r4)
            r5.put(r0)
            return
    }

    @Override // com.android.apksig.util.DataSource
    public void feed(long r4, long r6, com.android.apksig.util.DataSink r8) throws java.io.IOException {
            r3 = this;
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L16
            int r0 = r3.mSize
            long r0 = (long) r0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L16
            int r0 = (int) r6
            java.nio.ByteBuffer r0 = r3.getByteBuffer(r4, r0)
            r8.consume(r0)
            return
        L16:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = ", source size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.mSize
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public java.nio.ByteBuffer getByteBuffer(long r6, int r8) {
            r5 = this;
            long r0 = (long) r8
            r5.checkChunkValid(r6, r0)
            int r0 = (int) r6
            int r1 = r0 + r8
            java.nio.ByteBuffer r2 = r5.mBuffer
            monitor-enter(r2)
            java.nio.ByteBuffer r3 = r5.mBuffer     // Catch: java.lang.Throwable -> L22
            r4 = 0
            r3.position(r4)     // Catch: java.lang.Throwable -> L22
            java.nio.ByteBuffer r3 = r5.mBuffer     // Catch: java.lang.Throwable -> L22
            r3.limit(r1)     // Catch: java.lang.Throwable -> L22
            java.nio.ByteBuffer r3 = r5.mBuffer     // Catch: java.lang.Throwable -> L22
            r3.position(r0)     // Catch: java.lang.Throwable -> L22
            java.nio.ByteBuffer r3 = r5.mBuffer     // Catch: java.lang.Throwable -> L22
            java.nio.ByteBuffer r3 = r3.slice()     // Catch: java.lang.Throwable -> L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            return r3
        L22:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r3
    }

    @Override // com.android.apksig.util.DataSource
    public long size() {
            r2 = this;
            int r0 = r2.mSize
            long r0 = (long) r0
            return r0
    }

    @Override // com.android.apksig.util.DataSource
    public com.android.apksig.internal.util.ByteBufferDataSource slice(long r5, long r7) {
            r4 = this;
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 != 0) goto Le
            int r2 = r4.mSize
            long r2 = (long) r2
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 != 0) goto Le
            return r4
        Le:
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 < 0) goto L25
            int r0 = r4.mSize
            long r0 = (long) r0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto L25
            com.android.apksig.internal.util.ByteBufferDataSource r0 = new com.android.apksig.internal.util.ByteBufferDataSource
            int r1 = (int) r7
            java.nio.ByteBuffer r1 = r4.getByteBuffer(r5, r1)
            r2 = 0
            r0.<init>(r1, r2)
            return r0
        L25:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r2 = ", source size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.mSize
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public /* bridge */ /* synthetic */ com.android.apksig.util.DataSource slice(long r1, long r3) {
            r0 = this;
            com.android.apksig.internal.util.ByteBufferDataSource r1 = r0.slice(r1, r3)
            return r1
    }
}
