package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ByteBufferSink implements com.android.apksig.util.DataSink {
    private final java.nio.ByteBuffer mBuffer;

    public ByteBufferSink(java.nio.ByteBuffer r1) {
            r0 = this;
            r0.<init>()
            r0.mBuffer = r1
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(java.nio.ByteBuffer r6) throws java.io.IOException {
            r5 = this;
            int r0 = r6.remaining()
            java.nio.ByteBuffer r1 = r5.mBuffer     // Catch: java.nio.BufferOverflowException -> Lb
            r1.put(r6)     // Catch: java.nio.BufferOverflowException -> Lb
            return
        Lb:
            r1 = move-exception
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Insufficient space in output buffer for "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r4 = " bytes"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r1)
            throw r2
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(byte[] r5, int r6, int r7) throws java.io.IOException {
            r4 = this;
            java.nio.ByteBuffer r0 = r4.mBuffer     // Catch: java.nio.BufferOverflowException -> L7
            r0.put(r5, r6, r7)     // Catch: java.nio.BufferOverflowException -> L7
            return
        L7:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Insufficient space in output buffer for "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r3 = " bytes"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
    }

    public java.nio.ByteBuffer getBuffer() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mBuffer
            return r0
    }
}
