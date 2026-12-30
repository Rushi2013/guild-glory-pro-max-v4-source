package com.android.apksig.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class DataSources {
    private DataSources() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.android.apksig.util.DataSource asDataSource(java.io.RandomAccessFile r1) {
            java.nio.channels.FileChannel r0 = r1.getChannel()
            com.android.apksig.util.DataSource r0 = asDataSource(r0)
            return r0
    }

    public static com.android.apksig.util.DataSource asDataSource(java.io.RandomAccessFile r1, long r2, long r4) {
            java.nio.channels.FileChannel r0 = r1.getChannel()
            com.android.apksig.util.DataSource r0 = asDataSource(r0, r2, r4)
            return r0
    }

    public static com.android.apksig.util.DataSource asDataSource(java.nio.ByteBuffer r1) {
            if (r1 == 0) goto L8
            com.android.apksig.internal.util.ByteBufferDataSource r0 = new com.android.apksig.internal.util.ByteBufferDataSource
            r0.<init>(r1)
            return r0
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>()
            throw r0
    }

    public static com.android.apksig.util.DataSource asDataSource(java.nio.channels.FileChannel r1) {
            if (r1 == 0) goto L8
            com.android.apksig.internal.util.FileChannelDataSource r0 = new com.android.apksig.internal.util.FileChannelDataSource
            r0.<init>(r1)
            return r0
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>()
            throw r0
    }

    public static com.android.apksig.util.DataSource asDataSource(java.nio.channels.FileChannel r7, long r8, long r10) {
            if (r7 == 0) goto Lc
            com.android.apksig.internal.util.FileChannelDataSource r6 = new com.android.apksig.internal.util.FileChannelDataSource
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r0.<init>(r1, r2, r4)
            return r6
        Lc:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>()
            throw r0
    }
}
