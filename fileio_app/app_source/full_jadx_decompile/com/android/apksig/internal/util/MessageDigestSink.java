package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class MessageDigestSink implements com.android.apksig.util.DataSink {
    private final java.security.MessageDigest[] mMessageDigests;

    public MessageDigestSink(java.security.MessageDigest[] r1) {
            r0 = this;
            r0.<init>()
            r0.mMessageDigests = r1
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(java.nio.ByteBuffer r6) {
            r5 = this;
            int r0 = r6.position()
            java.security.MessageDigest[] r1 = r5.mMessageDigests
            int r2 = r1.length
            r3 = 0
        L8:
            if (r3 >= r2) goto L15
            r4 = r1[r3]
            r6.position(r0)
            r4.update(r6)
            int r3 = r3 + 1
            goto L8
        L15:
            return
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(byte[] r5, int r6, int r7) {
            r4 = this;
            java.security.MessageDigest[] r0 = r4.mMessageDigests
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto Le
            r3 = r0[r2]
            r3.update(r5, r6, r7)
            int r2 = r2 + 1
            goto L4
        Le:
            return
    }
}
