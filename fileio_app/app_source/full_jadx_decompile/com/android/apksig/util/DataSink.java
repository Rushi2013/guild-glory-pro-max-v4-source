package com.android.apksig.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public interface DataSink {
    void consume(java.nio.ByteBuffer r1) throws java.io.IOException;

    void consume(byte[] r1, int r2, int r3) throws java.io.IOException;
}
