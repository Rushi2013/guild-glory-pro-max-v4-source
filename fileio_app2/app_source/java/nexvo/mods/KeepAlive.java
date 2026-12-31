package com.nexvo.mods;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes3.dex */
public final class KeepAlive {
    private static final long PERIOD_MS = 600000;
    private static final int REQ = 77123;

    public KeepAlive() {
            r0 = this;
            r0.<init>()
            return
    }

    private static android.app.PendingIntent pending(android.content.Context r3) {
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.nexvo.mods.KeepAliveReceiver> r1 = com.nexvo.mods.KeepAliveReceiver.class
            r0.<init>(r3, r1)
            r1 = 77123(0x12d43, float:1.08072E-40)
            r2 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r3 = android.app.PendingIntent.getBroadcast(r3, r1, r0, r2)
            return r3
    }

    public static void start(android.content.Context r8) {
            java.lang.String r0 = "alarm"
            java.lang.Object r0 = r8.getSystemService(r0)     // Catch: java.lang.Throwable -> L20
            r1 = r0
            android.app.AlarmManager r1 = (android.app.AlarmManager) r1     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto Lc
            return
        Lc:
            android.app.PendingIntent r7 = pending(r8)     // Catch: java.lang.Throwable -> L20
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L20
            r4 = 600000(0x927c0, double:2.964394E-318)
            long r3 = r2 + r4
            r5 = 600000(0x927c0, double:2.964394E-318)
            r2 = 2
            r1.setInexactRepeating(r2, r3, r5, r7)     // Catch: java.lang.Throwable -> L20
        L20:
            return
    }

    public static void stop(android.content.Context r1) {
            java.lang.String r0 = "alarm"
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L12
            android.app.AlarmManager r0 = (android.app.AlarmManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lb
            return
        Lb:
            android.app.PendingIntent r1 = pending(r1)     // Catch: java.lang.Throwable -> L12
            r0.cancel(r1)     // Catch: java.lang.Throwable -> L12
        L12:
            return
    }
}
