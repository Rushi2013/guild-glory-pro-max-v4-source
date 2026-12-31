package com.nexvo.mods;
/* compiled from: ToastUtil.kt */
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ToastUtil {


    public ToastUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void show(java.lang.String r2) {
            if (r2 == 0) goto L13
            com.nexvo.mods.ToastUtil$1 r0 = new com.nexvo.mods.ToastUtil$1
            r0.<init>(r2)
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            android.os.Handler r1 = new android.os.Handler
            r1.<init>(r2)
            r1.post(r0)
        L13:
            return
    }
}
