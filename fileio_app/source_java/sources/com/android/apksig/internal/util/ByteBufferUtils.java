package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class ByteBufferUtils {
    private ByteBufferUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static byte[] toByteArray(java.nio.ByteBuffer r1) {
            int r0 = r1.remaining()
            byte[] r0 = new byte[r0]
            r1.get(r0)
            return r0
    }
}
