package com.softworks.ytlite;
/* compiled from: f.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/softworks/ytlite/f;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class f extends android.content.BroadcastReceiver {
    public static final java.lang.String ACTION = null;
    public static final com.softworks.ytlite.f.Companion Companion = null;
    private static final long MAX_INTERVAL_MS = 60000;
    private static final long MIN_INTERVAL_MS = 20000;
    private static final java.lang.String TAG = null;
    private static final long WAKELOCK_MS = 15000;
    private static final java.lang.String WAKELOCK_TAG = null;

    /* compiled from: f.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/softworks/ytlite/f$Companion;", "", "()V", "ACTION", "", "MAX_INTERVAL_MS", "", "MIN_INTERVAL_MS", "TAG", "WAKELOCK_MS", "WAKELOCK_TAG", "buildPendingIntent", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "cancel", "", "schedule", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final android.app.PendingIntent buildPendingIntent(android.content.Context r7) {
                r6 = this;
                android.content.Intent r0 = new android.content.Intent
                java.lang.Class<com.softworks.ytlite.f> r1 = com.softworks.ytlite.f.class
                r0.<init>(r7, r1)
                r1 = r0
                r2 = 0
                r3 = 8
                byte[] r4 = new byte[r3]
                r4 = {x003c: FILL_ARRAY_DATA  , data: [-97, 102, 44, -18, 0, -12, 73, 97} // fill-array
                byte[] r5 = new byte[r3]
                r5 = {x0044: FILL_ARRAY_DATA  , data: [-25, 95, 2, -97, 52, -38, 40, 80} // fill-array
                java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
                r1.setAction(r4)
                r1 = 0
                r2 = 201326592(0xc000000, float:9.8607613E-32)
                android.app.PendingIntent r1 = android.app.PendingIntent.getBroadcast(r7, r1, r0, r2)
                r2 = 17
                byte[] r2 = new byte[r2]
                r2 = {x004c: FILL_ARRAY_DATA  , data: [76, -43, -88, 126, -118, -93, 17, -111, 72, -47, -81, 72, -48, -30, 94, -37, 2} // fill-array
                byte[] r3 = new byte[r3]
                r3 = {x005a: FILL_ARRAY_DATA  , data: [43, -80, -36, 60, -8, -52, 112, -11} // fill-array
                java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                return r1
        }

        public final void cancel(android.content.Context r5) {
                r4 = this;
                r0 = 7
                byte[] r0 = new byte[r0]
                r0 = {x0068: FILL_ARRAY_DATA  , data: [-57, -81, -32, 112, -109, -44, -4} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0070: FILL_ARRAY_DATA  , data: [-92, -64, -114, 4, -10, -84, -120, 40} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x0078: FILL_ARRAY_DATA  , data: [-101, 11, 38, 0, -51} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x0080: FILL_ARRAY_DATA  , data: [-6, 103, 71, 114, -96, 59, -28, 0} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                java.lang.Object r0 = r5.getSystemService(r0)
                r2 = 61
                byte[] r2 = new byte[r2]
                r2 = {x0088: FILL_ARRAY_DATA  , data: [-24, -101, 84, 113, -46, -60, 32, 12, -24, -127, 76, 61, -112, -62, 97, 1, -25, -99, 76, 61, -122, -56, 97, 12, -23, -128, 21, 115, -121, -53, 45, 66, -14, -105, 72, 120, -46, -58, 47, 6, -12, -127, 81, 121, -36, -58, 49, 18, -88, -81, 84, 124, -128, -54, 12, 3, -24, -113, 95, 120, -128} // fill-array
                byte[] r3 = new byte[r1]
                r3 = {x00ac: FILL_ARRAY_DATA  , data: [-122, -18, 56, 29, -14, -89, 65, 98} // fill-array
                java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
                android.app.AlarmManager r0 = (android.app.AlarmManager) r0
                android.app.PendingIntent r2 = r4.buildPendingIntent(r5)
                r0.cancel(r2)
                r2 = 14
                byte[] r2 = new byte[r2]
                r2 = {x00b4: FILL_ARRAY_DATA  , data: [-55, 42, -60, -120, -119, -98, 114, 113, -8, 39, -55, -109, -110, -80} // fill-array
                byte[] r3 = new byte[r1]
                r3 = {x00c0: FILL_ARRAY_DATA  , data: [-120, 70, -91, -6, -28, -43, 23, 20} // fill-array
                java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
                r3 = 21
                byte[] r3 = new byte[r3]
                r3 = {x00c8: FILL_ARRAY_DATA  , data: [19, 62, 117, 94, 62, 22, -12, 12, 51, 59, 122, 12, 48, 87, -7, 7, 55, 62, 120, 73, 55} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x00d8: FILL_ARRAY_DATA  , data: [82, 82, 20, 44, 83, 54, -105, 100} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
                android.util.Log.d(r2, r1)
                return
        }

        public final void schedule(android.content.Context r15) {
                r14 = this;
                r0 = 7
                byte[] r0 = new byte[r0]
                r0 = {x00f6: FILL_ARRAY_DATA  , data: [-126, 61, -35, 49, -70, 37, -56} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x00fe: FILL_ARRAY_DATA  , data: [-31, 82, -77, 69, -33, 93, -68, 94} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x0106: FILL_ARRAY_DATA  , data: [71, 107, 70, -23, 85} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x010e: FILL_ARRAY_DATA  , data: [38, 7, 39, -101, 56, 91, -5, 25} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                java.lang.Object r0 = r15.getSystemService(r0)
                r2 = 61
                byte[] r2 = new byte[r2]
                r2 = {x0116: FILL_ARRAY_DATA  , data: [-18, 79, -30, 102, -13, 85, 124, -112, -18, 85, -6, 42, -79, 83, 61, -99, -31, 73, -6, 42, -89, 89, 61, -112, -17, 84, -93, 100, -90, 90, 113, -34, -12, 67, -2, 111, -13, 87, 115, -102, -14, 85, -25, 110, -3, 87, 109, -114, -82, 123, -30, 107, -95, 91, 80, -97, -18, 91, -23, 111, -95} // fill-array
                byte[] r3 = new byte[r1]
                r3 = {x013a: FILL_ARRAY_DATA  , data: [-128, 58, -114, 10, -45, 54, 29, -2} // fill-array
                java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
                android.app.AlarmManager r0 = (android.app.AlarmManager) r0
                android.app.PendingIntent r2 = r14.buildPendingIntent(r15)
                double r3 = java.lang.Math.random()
                r5 = 40000(0x9c40, double:1.97626E-319)
                double r5 = (double) r5
                double r3 = r3 * r5
                long r3 = (long) r3
                r5 = 20000(0x4e20, double:9.8813E-320)
                long r3 = r3 + r5
                long r5 = java.lang.System.currentTimeMillis()
                long r5 = r5 + r3
                r7 = 14
                android.app.AlarmManager$AlarmClockInfo r8 = new android.app.AlarmManager$AlarmClockInfo     // Catch: java.lang.Exception -> L8f
                r9 = 0
                r8.<init>(r5, r9)     // Catch: java.lang.Exception -> L8f
                r0.setAlarmClock(r8, r2)     // Catch: java.lang.Exception -> L8f
                byte[] r9 = new byte[r7]     // Catch: java.lang.Exception -> L8f
                r9 = {x0142: FILL_ARRAY_DATA  , data: [77, -80, 24, 92, -126, -97, -117, 41, 124, -67, 21, 71, -103, -79} // fill-array     // Catch: java.lang.Exception -> L8f
                byte[] r10 = new byte[r1]     // Catch: java.lang.Exception -> L8f
                r10 = {x014e: FILL_ARRAY_DATA  , data: [12, -36, 121, 46, -17, -44, -18, 76} // fill-array     // Catch: java.lang.Exception -> L8f
                java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)     // Catch: java.lang.Exception -> L8f
                r10 = 1000(0x3e8, float:1.401E-42)
                long r10 = (long) r10     // Catch: java.lang.Exception -> L8f
                long r10 = r3 / r10
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8f
                r12.<init>()     // Catch: java.lang.Exception -> L8f
                java.lang.String r13 = "setAlarmClock in "
                java.lang.StringBuilder r12 = r12.append(r13)     // Catch: java.lang.Exception -> L8f
                java.lang.StringBuilder r10 = r12.append(r10)     // Catch: java.lang.Exception -> L8f
                java.lang.String r11 = "s"
                java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.lang.Exception -> L8f
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Exception -> L8f
                android.util.Log.d(r9, r10)     // Catch: java.lang.Exception -> L8f
                goto Lf5
            L8f:
                r8 = move-exception
                byte[] r9 = new byte[r7]
                r9 = {x0156: FILL_ARRAY_DATA  , data: [-44, -83, 83, -106, 13, 55, -43, -16, -27, -96, 94, -115, 22, 25} // fill-array
                byte[] r10 = new byte[r1]
                r10 = {x0162: FILL_ARRAY_DATA  , data: [-107, -63, 50, -28, 96, 124, -80, -107} // fill-array
                java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
                java.lang.String r10 = r8.getMessage()
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>()
                java.lang.String r12 = "setAlarmClock failed: "
                java.lang.StringBuilder r11 = r11.append(r12)
                java.lang.StringBuilder r10 = r11.append(r10)
                java.lang.String r11 = " — fallback exact"
                java.lang.StringBuilder r10 = r10.append(r11)
                java.lang.String r10 = r10.toString()
                android.util.Log.w(r9, r10)
                long r9 = android.os.SystemClock.elapsedRealtime()
                long r9 = r9 + r3
                r11 = 2
                r0.setExactAndAllowWhileIdle(r11, r9, r2)     // Catch: java.lang.Exception -> Lcc
                goto Lf5
            Lcc:
                r11 = move-exception
                byte[] r7 = new byte[r7]
                r7 = {x016a: FILL_ARRAY_DATA  , data: [-8, -118, 28, -72, 115, -5, -23, -128, -55, -121, 17, -93, 104, -43} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0176: FILL_ARRAY_DATA  , data: [-71, -26, 125, -54, 30, -80, -116, -27} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r7, r1)
                java.lang.String r7 = r11.getMessage()
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r13 = "fallback alarm failed: "
                java.lang.StringBuilder r12 = r12.append(r13)
                java.lang.StringBuilder r7 = r12.append(r7)
                java.lang.String r7 = r7.toString()
                android.util.Log.e(r1, r7)
            Lf5:
                return
        }
    }

    static {
            r0 = 14
            byte[] r0 = new byte[r0]
            r0 = {x0040: FILL_ARRAY_DATA  , data: [-29, -3, -9, 15, 113, -15, 33, 10, -46, -16, -6, 20, 106, -33} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x004c: FILL_ARRAY_DATA  , data: [-94, -111, -106, 125, 28, -70, 68, 111} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.f.TAG = r0
            byte[] r0 = new byte[r1]
            r0 = {x0054: FILL_ARRAY_DATA  , data: [-98, -105, -98, -7, -85, 89, 36, -79} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x005c: FILL_ARRAY_DATA  , data: [-26, -82, -80, -120, -97, 119, 69, -128} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.f.ACTION = r0
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x0064: FILL_ARRAY_DATA  , data: [70, -34, -74, 32, -66, -109, 7, 44, 119, -123, -25, 22, -122, -99, 22, 51} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0070: FILL_ARRAY_DATA  , data: [32, -28, -116, 115, -54, -14, 117, 88} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.f.WAKELOCK_TAG = r0
            com.softworks.ytlite.f$Companion r0 = new com.softworks.ytlite.f$Companion
            r1 = 0
            r0.<init>(r1)
            com.softworks.ytlite.f.Companion = r0
            return
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r11, android.content.Intent r12) {
            r10 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0148: FILL_ARRAY_DATA  , data: [15, 117, 88, -45, -116, -106, -13} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0150: FILL_ARRAY_DATA  , data: [108, 26, 54, -89, -23, -18, -121, -27} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0158: FILL_ARRAY_DATA  , data: [72, -26, 71, -70, 105, -23} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0160: FILL_ARRAY_DATA  , data: [33, -120, 51, -33, 7, -99, -68, 7} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = r12.getAction()
            java.lang.String r2 = com.softworks.ytlite.f.ACTION
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L33
            return
        L33:
            android.content.BroadcastReceiver$PendingResult r0 = r10.goAsync()
            android.content.Context r2 = r11.getApplicationContext()
            r3 = 5
            byte[] r3 = new byte[r3]
            r3 = {x0168: FILL_ARRAY_DATA  , data: [52, -128, 14, -104, -6} // fill-array
            byte[] r4 = new byte[r1]
            r4 = {x0170: FILL_ARRAY_DATA  , data: [68, -17, 121, -3, -120, -68, 38, 4} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            java.lang.Object r3 = r2.getSystemService(r3)
            r4 = 60
            byte[] r4 = new byte[r4]
            r4 = {x0178: FILL_ARRAY_DATA  , data: [-64, 80, 96, 108, -68, -107, 98, 53, -64, 74, 120, 32, -2, -109, 35, 56, -49, 86, 120, 32, -24, -103, 35, 53, -63, 75, 33, 110, -23, -102, 111, 123, -38, 92, 124, 101, -68, -105, 109, 63, -36, 74, 101, 100, -78, -103, 112, 117, -2, 74, 123, 101, -18, -69, 98, 53, -49, 66, 105, 114} // fill-array
            byte[] r5 = new byte[r1]
            r5 = {x019a: FILL_ARRAY_DATA  , data: [-82, 37, 12, 0, -100, -10, 3, 91} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            android.os.PowerManager r3 = (android.os.PowerManager) r3
            r4 = 1
            java.lang.String r5 = com.softworks.ytlite.f.WAKELOCK_TAG
            android.os.PowerManager$WakeLock r4 = r3.newWakeLock(r4, r5)
            r5 = 15000(0x3a98, double:7.411E-320)
            r4.acquire(r5)     // Catch: java.lang.Exception -> L70
            goto L71
        L70:
            r5 = move-exception
        L71:
            java.lang.String r5 = com.softworks.ytlite.f.TAG     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            com.softworks.ytlite.e$Companion r6 = com.softworks.ytlite.e.Companion     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            boolean r6 = r6.isRunning()     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r7.<init>()     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.String r8 = "AlarmClock fired isRunning="
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.StringBuilder r6 = r7.append(r6)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            android.util.Log.i(r5, r6)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            com.softworks.ytlite.SessionState r5 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L9b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> L9b
            boolean r5 = r5.ensureActive(r2)     // Catch: java.lang.Throwable -> L9b
            goto L9e
        L9b:
            r5 = move-exception
            r6 = 0
            r5 = r6
        L9e:
            if (r5 == 0) goto Lc2
            android.content.Intent r6 = new android.content.Intent     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.Class<com.softworks.ytlite.e> r7 = com.softworks.ytlite.e.class
            r6.<init>(r2, r7)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r7 = r6
            r8 = 0
            byte[] r9 = new byte[r1]     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r9 = {x01a2: FILL_ARRAY_DATA  , data: [-93, 0, 1, 51, 53, -5, -47, 71} // fill-array     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r1 = {x01aa: FILL_ARRAY_DATA  , data: [-37, 57, 47, 66, 1, -43, -80, 116} // fill-array     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r9, r1)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r7.setAction(r1)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r1 = r6
            r2.startForegroundService(r1)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            goto Ld7
        Lc2:
            java.lang.String r6 = com.softworks.ytlite.f.TAG     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r7 = 36
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r7 = {x01b2: FILL_ARRAY_DATA  , data: [1, 88, -125, 72, -80, 61, 36, -111, 5, 82, -110, 73, -80, -67, -56, 109, 70, 88, -101, 76, -30, 50, 104, -112, 19, 93, -112, 72, -80, 44, 35, -105, 22, 73, -110, 73} // fill-array     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            r1 = {x01c8: FILL_ARRAY_DATA  , data: [102, 57, -9, 45, -112, 95, 72, -2} // fill-array     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r7, r1)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
            android.util.Log.i(r6, r1)     // Catch: java.lang.Throwable -> Lf2 java.lang.Exception -> Lf4
        Ld7:
            com.softworks.ytlite.f$Companion r1 = com.softworks.ytlite.f.Companion     // Catch: java.lang.Exception -> Le0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> Le0
            r1.schedule(r2)     // Catch: java.lang.Exception -> Le0
            goto Le1
        Le0:
            r1 = move-exception
        Le1:
            boolean r1 = r4.isHeld()     // Catch: java.lang.Exception -> Leb
            if (r1 == 0) goto Lec
            r4.release()     // Catch: java.lang.Exception -> Leb
            goto Lec
        Leb:
            r1 = move-exception
        Lec:
            r0.finish()     // Catch: java.lang.Exception -> Lf0
            goto L12b
        Lf0:
            r1 = move-exception
            goto L12b
        Lf2:
            r1 = move-exception
            goto L12d
        Lf4:
            r1 = move-exception
            java.lang.String r5 = com.softworks.ytlite.f.TAG     // Catch: java.lang.Throwable -> Lf2
            java.lang.String r6 = r1.getMessage()     // Catch: java.lang.Throwable -> Lf2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf2
            r7.<init>()     // Catch: java.lang.Throwable -> Lf2
            java.lang.String r8 = "Failed to start service: "
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> Lf2
            java.lang.StringBuilder r6 = r7.append(r6)     // Catch: java.lang.Throwable -> Lf2
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lf2
            android.util.Log.e(r5, r6)     // Catch: java.lang.Throwable -> Lf2
            com.softworks.ytlite.f$Companion r1 = com.softworks.ytlite.f.Companion     // Catch: java.lang.Exception -> L11a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L11a
            r1.schedule(r2)     // Catch: java.lang.Exception -> L11a
            goto L11b
        L11a:
            r1 = move-exception
        L11b:
            boolean r1 = r4.isHeld()     // Catch: java.lang.Exception -> L125
            if (r1 == 0) goto L126
            r4.release()     // Catch: java.lang.Exception -> L125
            goto L126
        L125:
            r1 = move-exception
        L126:
            r0.finish()     // Catch: java.lang.Exception -> L12a
            goto L12b
        L12a:
            r1 = move-exception
        L12b:
            return
        L12d:
            com.softworks.ytlite.f$Companion r5 = com.softworks.ytlite.f.Companion     // Catch: java.lang.Exception -> L136
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L136
            r5.schedule(r2)     // Catch: java.lang.Exception -> L136
            goto L137
        L136:
            r5 = move-exception
        L137:
            boolean r5 = r4.isHeld()     // Catch: java.lang.Exception -> L141
            if (r5 == 0) goto L142
            r4.release()     // Catch: java.lang.Exception -> L141
            goto L142
        L141:
            r5 = move-exception
        L142:
            r0.finish()     // Catch: java.lang.Exception -> L146
            goto L147
        L146:
            r5 = move-exception
        L147:
            throw r1
    }
}
