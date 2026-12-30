package com.android.apksig.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class DataSinks {
    private DataSinks() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.android.apksig.util.DataSink asDataSink(java.io.OutputStream r1) {
            com.android.apksig.internal.util.OutputStreamDataSink r0 = new com.android.apksig.internal.util.OutputStreamDataSink
            r0.<init>(r1)
            return r0
    }

    public static com.android.apksig.util.DataSink asDataSink(java.io.RandomAccessFile r1) {
            com.android.apksig.internal.util.RandomAccessFileDataSink r0 = new com.android.apksig.internal.util.RandomAccessFileDataSink
            r0.<init>(r1)
            return r0
    }

    public static com.android.apksig.util.DataSink asDataSink(java.security.MessageDigest... r1) {
            com.android.apksig.internal.util.MessageDigestSink r0 = new com.android.apksig.internal.util.MessageDigestSink
            r0.<init>(r1)
            return r0
    }

    public static com.android.apksig.util.ReadableDataSink newInMemoryDataSink() {
            com.android.apksig.internal.util.ByteArrayDataSink r0 = new com.android.apksig.internal.util.ByteArrayDataSink
            r0.<init>()
            return r0
    }

    public static com.android.apksig.util.ReadableDataSink newInMemoryDataSink(int r1) {
            com.android.apksig.internal.util.ByteArrayDataSink r0 = new com.android.apksig.internal.util.ByteArrayDataSink
            r0.<init>(r1)
            return r0
    }
}
