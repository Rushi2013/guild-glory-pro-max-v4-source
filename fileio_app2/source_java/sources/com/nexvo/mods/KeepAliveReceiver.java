package com.nexvo.mods;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes3.dex */
public final class KeepAliveReceiver extends android.content.BroadcastReceiver {
    public KeepAliveReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Throwable -> L1b
            r4.<init>()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r0 = r3.getPackageName()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "com.nexvo.mods.NexvoService"
            r4.setClassName(r0, r1)     // Catch: java.lang.Throwable -> L1b
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1b
            r1 = 26
            if (r0 < r1) goto L18
            r3.startForegroundService(r4)     // Catch: java.lang.Throwable -> L1b
            goto L1b
        L18:
            r3.startService(r4)     // Catch: java.lang.Throwable -> L1b
        L1b:
            com.nexvo.mods.KeepAlive.start(r3)     // Catch: java.lang.Throwable -> L1e
        L1e:
            return
    }
}
