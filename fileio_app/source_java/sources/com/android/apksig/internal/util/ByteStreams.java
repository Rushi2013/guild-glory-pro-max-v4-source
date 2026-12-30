package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class ByteStreams {
    private ByteStreams() {
            r0 = this;
            r0.<init>()
            return
    }

    public static byte[] toByteArray(java.io.InputStream r5) throws java.io.IOException {
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 16384(0x4000, float:2.2959E-41)
            byte[] r1 = new byte[r1]
        L9:
            int r2 = r5.read(r1)
            r3 = r2
            r4 = -1
            if (r2 == r4) goto L16
            r2 = 0
            r0.write(r1, r2, r3)
            goto L9
        L16:
            byte[] r2 = r0.toByteArray()
            return r2
    }
}
