package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ByteArrayDataSink implements com.android.apksig.util.ReadableDataSink {
    private static final int MAX_READ_CHUNK_SIZE = 65536;
    private byte[] mArray;
    private int mSize;

    /* renamed from: com.android.apksig.internal.util.ByteArrayDataSink$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private class SliceDataSource implements com.android.apksig.util.DataSource {
        private final int mSliceOffset;
        private final int mSliceSize;
        final /* synthetic */ com.android.apksig.internal.util.ByteArrayDataSink this$0;

        private SliceDataSource(com.android.apksig.internal.util.ByteArrayDataSink r1, int r2, int r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.mSliceOffset = r2
                r0.mSliceSize = r3
                return
        }

        /* synthetic */ SliceDataSource(com.android.apksig.internal.util.ByteArrayDataSink r1, int r2, int r3, com.android.apksig.internal.util.ByteArrayDataSink.AnonymousClass1 r4) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                return
        }

        private void checkChunkValid(long r10, long r12) {
                r9 = this;
                r0 = 0
                int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r2 < 0) goto Lb7
                int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r0 < 0) goto L9e
                int r0 = r9.mSliceSize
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
                int r0 = r9.mSliceSize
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
                int r3 = r9.mSliceSize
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
                int r3 = r9.mSliceSize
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
        public void copyTo(long r4, int r6, java.nio.ByteBuffer r7) throws java.io.IOException {
                r3 = this;
                long r0 = (long) r6
                r3.checkChunkValid(r4, r0)
                com.android.apksig.internal.util.ByteArrayDataSink r0 = r3.this$0
                byte[] r0 = com.android.apksig.internal.util.ByteArrayDataSink.access$100(r0)
                int r1 = r3.mSliceOffset
                long r1 = (long) r1
                long r1 = r1 + r4
                int r1 = (int) r1
                r7.put(r0, r1, r6)
                return
        }

        @Override // com.android.apksig.util.DataSource
        public void feed(long r4, long r6, com.android.apksig.util.DataSink r8) throws java.io.IOException {
                r3 = this;
                r3.checkChunkValid(r4, r6)
                com.android.apksig.internal.util.ByteArrayDataSink r0 = r3.this$0
                byte[] r0 = com.android.apksig.internal.util.ByteArrayDataSink.access$100(r0)
                int r1 = r3.mSliceOffset
                long r1 = (long) r1
                long r1 = r1 + r4
                int r1 = (int) r1
                int r2 = (int) r6
                r8.consume(r0, r1, r2)
                return
        }

        @Override // com.android.apksig.util.DataSource
        public java.nio.ByteBuffer getByteBuffer(long r4, int r6) throws java.io.IOException {
                r3 = this;
                long r0 = (long) r6
                r3.checkChunkValid(r4, r0)
                com.android.apksig.internal.util.ByteArrayDataSink r0 = r3.this$0
                byte[] r0 = com.android.apksig.internal.util.ByteArrayDataSink.access$100(r0)
                int r1 = r3.mSliceOffset
                long r1 = (long) r1
                long r1 = r1 + r4
                int r1 = (int) r1
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0, r1, r6)
                java.nio.ByteBuffer r0 = r0.slice()
                return r0
        }

        @Override // com.android.apksig.util.DataSource
        public long size() {
                r2 = this;
                int r0 = r2.mSliceSize
                long r0 = (long) r0
                return r0
        }

        @Override // com.android.apksig.util.DataSource
        public com.android.apksig.util.DataSource slice(long r5, long r7) {
                r4 = this;
                r4.checkChunkValid(r5, r7)
                com.android.apksig.internal.util.ByteArrayDataSink$SliceDataSource r0 = new com.android.apksig.internal.util.ByteArrayDataSink$SliceDataSource
                com.android.apksig.internal.util.ByteArrayDataSink r1 = r4.this$0
                int r2 = r4.mSliceOffset
                long r2 = (long) r2
                long r2 = r2 + r5
                int r2 = (int) r2
                int r3 = (int) r7
                r0.<init>(r1, r2, r3)
                return r0
        }
    }

    public ByteArrayDataSink() {
            r1 = this;
            r0 = 65536(0x10000, float:9.1835E-41)
            r1.<init>(r0)
            return
    }

    public ByteArrayDataSink(int r4) {
            r3 = this;
            r3.<init>()
            if (r4 < 0) goto La
            byte[] r0 = new byte[r4]
            r3.mArray = r0
            return
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "initial capacity: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ byte[] access$100(com.android.apksig.internal.util.ByteArrayDataSink r1) {
            byte[] r0 = r1.mArray
            return r0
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

    private void ensureAvailable(int r9) throws java.io.IOException {
            r8 = this;
            if (r9 > 0) goto L3
            return
        L3:
            int r0 = r8.mSize
            long r0 = (long) r0
            long r2 = (long) r9
            long r0 = r0 + r2
            byte[] r2 = r8.mArray
            int r2 = r2.length
            long r2 = (long) r2
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L11
            return
        L11:
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L33
            byte[] r4 = r8.mArray
            int r4 = r4.length
            long r4 = (long) r4
            r6 = 2
            long r4 = r4 * r6
            long r2 = java.lang.Math.min(r4, r2)
            int r2 = (int) r2
            long r3 = (long) r2
            long r3 = java.lang.Math.max(r0, r3)
            int r3 = (int) r3
            byte[] r4 = r8.mArray
            byte[] r4 = java.util.Arrays.copyOf(r4, r3)
            r8.mArray = r4
            return
        L33:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Required capacity too large: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r4 = ", max: "
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = 2147483647(0x7fffffff, float:NaN)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(java.nio.ByteBuffer r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6.hasRemaining()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r6.hasArray()
            if (r0 == 0) goto L29
            byte[] r0 = r6.array()
            int r1 = r6.arrayOffset()
            int r2 = r6.position()
            int r1 = r1 + r2
            int r2 = r6.remaining()
            r5.consume(r0, r1, r2)
            int r0 = r6.limit()
            r6.position(r0)
            return
        L29:
            int r0 = r6.remaining()
            r5.ensureAvailable(r0)
            int r0 = r6.remaining()
            r1 = 65536(0x10000, float:9.1835E-41)
            int r0 = java.lang.Math.min(r0, r1)
            byte[] r0 = new byte[r0]
        L3c:
            boolean r1 = r6.hasRemaining()
            if (r1 == 0) goto L5c
            int r1 = r6.remaining()
            int r2 = r0.length
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r6.get(r0, r2, r1)
            byte[] r3 = r5.mArray
            int r4 = r5.mSize
            java.lang.System.arraycopy(r0, r2, r3, r4, r1)
            int r2 = r5.mSize
            int r2 = r2 + r1
            r5.mSize = r2
            goto L3c
        L5c:
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(byte[] r4, int r5, int r6) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = "offset: "
            if (r5 < 0) goto L3c
            int r1 = r4.length
            if (r5 > r1) goto L1a
            if (r6 != 0) goto La
            return
        La:
            r3.ensureAvailable(r6)
            byte[] r0 = r3.mArray
            int r1 = r3.mSize
            java.lang.System.arraycopy(r4, r5, r0, r1, r6)
            int r0 = r3.mSize
            int r0 = r0 + r6
            r3.mSize = r0
            return
        L1a:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r2 = ", buf.length: "
            java.lang.StringBuilder r0 = r0.append(r2)
            int r2 = r4.length
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L3c:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // com.android.apksig.util.DataSource
    public void copyTo(long r3, int r5, java.nio.ByteBuffer r6) throws java.io.IOException {
            r2 = this;
            long r0 = (long) r5
            r2.checkChunkValid(r3, r0)
            byte[] r0 = r2.mArray
            int r1 = (int) r3
            r6.put(r0, r1, r5)
            return
    }

    @Override // com.android.apksig.util.DataSource
    public void feed(long r4, long r6, com.android.apksig.util.DataSink r8) throws java.io.IOException {
            r3 = this;
            r3.checkChunkValid(r4, r6)
            byte[] r0 = r3.mArray
            int r1 = (int) r4
            int r2 = (int) r6
            r8.consume(r0, r1, r2)
            return
    }

    @Override // com.android.apksig.util.DataSource
    public java.nio.ByteBuffer getByteBuffer(long r3, int r5) {
            r2 = this;
            long r0 = (long) r5
            r2.checkChunkValid(r3, r0)
            byte[] r0 = r2.mArray
            int r1 = (int) r3
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0, r1, r5)
            java.nio.ByteBuffer r0 = r0.slice()
            return r0
    }

    @Override // com.android.apksig.util.DataSource
    public long size() {
            r2 = this;
            int r0 = r2.mSize
            long r0 = (long) r0
            return r0
    }

    @Override // com.android.apksig.util.DataSource
    public com.android.apksig.util.DataSource slice(long r5, long r7) {
            r4 = this;
            r4.checkChunkValid(r5, r7)
            com.android.apksig.internal.util.ByteArrayDataSink$SliceDataSource r0 = new com.android.apksig.internal.util.ByteArrayDataSink$SliceDataSource
            int r1 = (int) r5
            int r2 = (int) r7
            r3 = 0
            r0.<init>(r4, r1, r2, r3)
            return r0
    }
}
