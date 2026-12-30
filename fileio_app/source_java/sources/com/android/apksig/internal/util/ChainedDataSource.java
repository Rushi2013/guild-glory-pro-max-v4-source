package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ChainedDataSource implements com.android.apksig.util.DataSource {
    private final com.android.apksig.util.DataSource[] mSources;
    private final long mTotalSize;

    public ChainedDataSource(com.android.apksig.util.DataSource... r3) {
            r2 = this;
            r2.<init>()
            r2.mSources = r3
            java.util.stream.Stream r0 = java.util.Arrays.stream(r3)
            com.android.apksig.internal.util.ChainedDataSource$$ExternalSyntheticLambda0 r1 = new com.android.apksig.internal.util.ChainedDataSource$$ExternalSyntheticLambda0
            r1.<init>()
            java.util.stream.LongStream r0 = r0.mapToLong(r1)
            long r0 = r0.sum()
            r2.mTotalSize = r0
            return
    }

    static /* synthetic */ long lambda$new$0(com.android.apksig.util.DataSource r2) {
            long r0 = r2.size()
            return r0
    }

    private com.android.apksig.internal.util.Pair<java.lang.Integer, java.lang.Long> locateDataSource(long r7) {
            r6 = this;
            r0 = r7
            r2 = 0
        L2:
            com.android.apksig.util.DataSource[] r3 = r6.mSources
            int r3 = r3.length
            if (r2 >= r3) goto L2c
            com.android.apksig.util.DataSource[] r3 = r6.mSources
            r3 = r3[r2]
            long r3 = r3.size()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L20
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            com.android.apksig.internal.util.Pair r3 = com.android.apksig.internal.util.Pair.of(r3, r4)
            return r3
        L20:
            com.android.apksig.util.DataSource[] r3 = r6.mSources
            r3 = r3[r2]
            long r3 = r3.size()
            long r0 = r0 - r3
            int r2 = r2 + 1
            goto L2
        L2c:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Access is out of bound, offset: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r4 = ", totalSize: "
            java.lang.StringBuilder r3 = r3.append(r4)
            long r4 = r6.mTotalSize
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // com.android.apksig.util.DataSource
    public void copyTo(long r7, int r9, java.nio.ByteBuffer r10) throws java.io.IOException {
            r6 = this;
            long r3 = (long) r9
            com.android.apksig.internal.util.ByteBufferSink r5 = new com.android.apksig.internal.util.ByteBufferSink
            r5.<init>(r10)
            r0 = r6
            r1 = r7
            r0.feed(r1, r3, r5)
            return
    }

    @Override // com.android.apksig.util.DataSource
    public void feed(long r18, long r20, com.android.apksig.util.DataSink r22) throws java.io.IOException {
            r17 = this;
            r0 = r17
            long r1 = r18 + r20
            long r3 = r0.mTotalSize
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L47
            com.android.apksig.util.DataSource[] r1 = r0.mSources
            int r2 = r1.length
            r3 = 0
            r10 = r18
            r12 = r20
        L12:
            if (r3 >= r2) goto L46
            r14 = r1[r3]
            long r4 = r14.size()
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 < 0) goto L24
            long r4 = r14.size()
            long r10 = r10 - r4
            goto L43
        L24:
            long r4 = r14.size()
            long r15 = r4 - r10
            int r4 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r4 < 0) goto L37
            r4 = r14
            r5 = r10
            r7 = r12
            r9 = r22
            r4.feed(r5, r7, r9)
            goto L46
        L37:
            r4 = r14
            r5 = r10
            r7 = r15
            r9 = r22
            r4.feed(r5, r7, r9)
            long r12 = r12 - r15
            r4 = 0
            r10 = r4
        L43:
            int r3 = r3 + 1
            goto L12
        L46:
            return
        L47:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "Requested more than available"
            r1.<init>(r2)
            throw r1
    }

    @Override // com.android.apksig.util.DataSource
    public java.nio.ByteBuffer getByteBuffer(long r8, int r10) throws java.io.IOException {
            r7 = this;
            long r0 = (long) r10
            long r0 = r0 + r8
            long r2 = r7.mTotalSize
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L6c
            com.android.apksig.internal.util.Pair r0 = r7.locateDataSource(r8)
            java.lang.Object r1 = r0.getFirst()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            java.lang.Object r2 = r0.getSecond()
            java.lang.Long r2 = (java.lang.Long) r2
            long r8 = r2.longValue()
            long r2 = (long) r10
            long r2 = r2 + r8
            com.android.apksig.util.DataSource[] r4 = r7.mSources
            r4 = r4[r1]
            long r4 = r4.size()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L37
            com.android.apksig.util.DataSource[] r2 = r7.mSources
            r2 = r2[r1]
            java.nio.ByteBuffer r2 = r2.getByteBuffer(r8, r10)
            return r2
        L37:
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r10)
        L3b:
            com.android.apksig.util.DataSource[] r3 = r7.mSources
            int r3 = r3.length
            if (r1 >= r3) goto L68
            boolean r3 = r2.hasRemaining()
            if (r3 == 0) goto L68
            com.android.apksig.util.DataSource[] r3 = r7.mSources
            r3 = r3[r1]
            long r3 = r3.size()
            long r3 = r3 - r8
            int r5 = r2.remaining()
            long r5 = (long) r5
            long r3 = java.lang.Math.min(r3, r5)
            com.android.apksig.util.DataSource[] r5 = r7.mSources
            r5 = r5[r1]
            int r6 = java.lang.Math.toIntExact(r3)
            r5.copyTo(r8, r6, r2)
            r8 = 0
            int r1 = r1 + 1
            goto L3b
        L68:
            r2.rewind()
            return r2
        L6c:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Requested more than available"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSource
    public long size() {
            r2 = this;
            long r0 = r2.mTotalSize
            return r0
    }

    @Override // com.android.apksig.util.DataSource
    public com.android.apksig.util.DataSource slice(long r18, long r20) {
            r17 = this;
            r0 = r17
            r1 = r20
            com.android.apksig.internal.util.Pair r3 = r17.locateDataSource(r18)
            java.lang.Object r4 = r3.getFirst()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r5 = r3.getSecond()
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            com.android.apksig.util.DataSource[] r7 = r0.mSources
            r7 = r7[r4]
            long r8 = r5 + r1
            long r10 = r7.size()
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 > 0) goto L2f
            com.android.apksig.util.DataSource r8 = r7.slice(r5, r1)
            return r8
        L2f:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            long r9 = r7.size()
            long r9 = r9 - r5
            com.android.apksig.util.DataSource r9 = r7.slice(r5, r9)
            r8.add(r9)
            long r9 = r18 + r1
            r11 = 1
            long r9 = r9 - r11
            com.android.apksig.internal.util.Pair r9 = r0.locateDataSource(r9)
            java.lang.Object r10 = r9.getFirst()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            java.lang.Object r13 = r9.getSecond()
            java.lang.Long r13 = (java.lang.Long) r13
            long r13 = r13.longValue()
            int r15 = r4 + 1
        L60:
            if (r15 >= r10) goto L6e
            com.android.apksig.util.DataSource[] r11 = r0.mSources
            r11 = r11[r15]
            r8.add(r11)
            int r15 = r15 + 1
            r11 = 1
            goto L60
        L6e:
            com.android.apksig.util.DataSource[] r11 = r0.mSources
            r11 = r11[r10]
            r0 = 0
            r12 = r3
            r15 = 1
            long r2 = r13 + r15
            com.android.apksig.util.DataSource r0 = r11.slice(r0, r2)
            r8.add(r0)
            com.android.apksig.internal.util.ChainedDataSource r0 = new com.android.apksig.internal.util.ChainedDataSource
            r1 = 0
            com.android.apksig.util.DataSource[] r1 = new com.android.apksig.util.DataSource[r1]
            java.lang.Object[] r1 = r8.toArray(r1)
            com.android.apksig.util.DataSource[] r1 = (com.android.apksig.util.DataSource[]) r1
            r0.<init>(r1)
            return r0
    }
}
