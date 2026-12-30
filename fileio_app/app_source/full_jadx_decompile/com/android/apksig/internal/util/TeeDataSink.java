package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class TeeDataSink implements com.android.apksig.util.DataSink {
    private final com.android.apksig.util.DataSink[] mSinks;

    public TeeDataSink(com.android.apksig.util.DataSink[] r1) {
            r0 = this;
            r0.<init>()
            r0.mSinks = r1
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(java.nio.ByteBuffer r4) throws java.io.IOException {
            r3 = this;
            int r0 = r4.position()
            r1 = 0
        L5:
            com.android.apksig.util.DataSink[] r2 = r3.mSinks
            int r2 = r2.length
            if (r1 >= r2) goto L19
            if (r1 <= 0) goto Lf
            r4.position(r0)
        Lf:
            com.android.apksig.util.DataSink[] r2 = r3.mSinks
            r2 = r2[r1]
            r2.consume(r4)
            int r1 = r1 + 1
            goto L5
        L19:
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(byte[] r5, int r6, int r7) throws java.io.IOException {
            r4 = this;
            com.android.apksig.util.DataSink[] r0 = r4.mSinks
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto Le
            r3 = r0[r2]
            r3.consume(r5, r6, r7)
            int r2 = r2 + 1
            goto L4
        Le:
            return
    }
}
