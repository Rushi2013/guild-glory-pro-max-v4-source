package com.android.apksig.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public interface DataSource {
    void copyTo(long r1, int r3, java.nio.ByteBuffer r4) throws java.io.IOException;

    void feed(long r1, long r3, com.android.apksig.util.DataSink r5) throws java.io.IOException;

    java.nio.ByteBuffer getByteBuffer(long r1, int r3) throws java.io.IOException;

    long size();

    com.android.apksig.util.DataSource slice(long r1, long r3);
}
