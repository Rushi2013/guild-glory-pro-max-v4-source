package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class OutputStreamDataSink implements com.android.apksig.util.DataSink {
    private static final int MAX_READ_CHUNK_SIZE = 65536;
    private final java.io.OutputStream mOut;

    public OutputStreamDataSink(java.io.OutputStream r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L8
            r2.mOut = r3
            return
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "out == null"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(java.nio.ByteBuffer r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5.hasRemaining()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r5.hasArray()
            if (r0 == 0) goto L2b
            java.io.OutputStream r0 = r4.mOut
            byte[] r1 = r5.array()
            int r2 = r5.arrayOffset()
            int r3 = r5.position()
            int r2 = r2 + r3
            int r3 = r5.remaining()
            r0.write(r1, r2, r3)
            int r0 = r5.limit()
            r5.position(r0)
            goto L50
        L2b:
            int r0 = r5.remaining()
            r1 = 65536(0x10000, float:9.1835E-41)
            int r0 = java.lang.Math.min(r0, r1)
            byte[] r0 = new byte[r0]
        L37:
            boolean r1 = r5.hasRemaining()
            if (r1 == 0) goto L50
            int r1 = r5.remaining()
            int r2 = r0.length
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r5.get(r0, r2, r1)
            java.io.OutputStream r3 = r4.mOut
            r3.write(r0, r2, r1)
            goto L37
        L50:
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            java.io.OutputStream r0 = r1.mOut
            r0.write(r2, r3, r4)
            return
    }

    public java.io.OutputStream getOutputStream() {
            r1 = this;
            java.io.OutputStream r0 = r1.mOut
            return r0
    }
}
