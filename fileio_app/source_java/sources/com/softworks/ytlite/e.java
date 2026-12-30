package com.softworks.ytlite;
/* compiled from: e.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\nH\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0014H\u0016J\b\u0010 \u001a\u00020\u0014H\u0016J\"\u0010!\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0016J\u0012\u0010$\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010&\u001a\n (*\u0004\u0018\u00010'0'H\u0002J\b\u0010)\u001a\u00020\u0014H\u0002J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0006H\u0002J\b\u0010,\u001a\u00020\nH\u0002J\u0010\u0010-\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0006H\u0002J\b\u0010.\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0018\u00010\u0011R\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/softworks/ytlite/e;", "Landroid/app/Service;", "()V", "cycleCount", "", "engine", "Lcom/softworks/ytlite/VideoEngine;", "mainHandler", "Landroid/os/Handler;", "value", "", "playedThisOpen", "getPlayedThisOpen", "()Z", "setPlayedThisOpen", "(Z)V", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "acquireWakeLock", "", "allTargetsDoneForDay", "buildNotification", "Landroid/app/Notification;", "createEngine", "createNotificationChannel", "isDeviceAllowed", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "onTaskRemoved", "rootIntent", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "releaseWakeLock", "scheduleNextCycle", "eng", "shouldRunAmbient", "startAmbientThen", "startForegroundWithNotification", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class e extends android.app.Service {
    public static final java.lang.String ACTION_ALARM_NUDGE = null;
    public static final java.lang.String ACTION_START_PLAYBACK = null;
    private static final java.lang.String CHANNEL_ID = null;
    public static final com.softworks.ytlite.e.Companion Companion = null;
    private static final java.lang.String KEY_PLAYED_THIS_OPEN = null;
    private static final java.lang.String NOOP_ACTION = null;
    private static final int NOTIF_ID = 9001;
    private static final java.lang.String TAG = null;
    private static volatile boolean isRunning;
    private int cycleCount;
    private com.softworks.ytlite.VideoEngine engine;
    private final android.os.Handler mainHandler;
    private android.os.PowerManager.WakeLock wakeLock;

    /* compiled from: e.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/softworks/ytlite/e$Companion;", "", "()V", "ACTION_ALARM_NUDGE", "", "ACTION_START_PLAYBACK", "CHANNEL_ID", "KEY_PLAYED_THIS_OPEN", "NOOP_ACTION", "NOTIF_ID", "", "TAG", "<set-?>", "", "isRunning", "()Z", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        public final boolean isRunning() {
                r1 = this;
                boolean r0 = com.softworks.ytlite.e.access$isRunning$cp()
                return r0
        }
    }

    public static /* synthetic */ void $r8$lambda$0SuxDuxQkxzjeWPTq8rJSRwWcqk(com.softworks.ytlite.VideoEngine r0) {
            scheduleNextCycle$lambda$4(r0)
            return
    }

    static {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0070: FILL_ARRAY_DATA  , data: [-25, -81, 101, 89, 111, 62} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0078: FILL_ARRAY_DATA  , data: [-66, -37, 41, 48, 27, 91, -115, 90} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.e.TAG = r0
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x0080: FILL_ARRAY_DATA  , data: [-61, 2, 69, 3, 13, 69, 105, -82, -34, 21, 78, 12} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x008a: FILL_ARRAY_DATA  , data: [-80, 123, 43, 96, 82, 38, 1, -49} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.e.CHANNEL_ID = r0
            byte[] r0 = new byte[r1]
            r0 = {x0092: FILL_ARRAY_DATA  , data: [-60, -27, 79, 112, -60, -36, -62, -85} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x009a: FILL_ARRAY_DATA  , data: [-68, -36, 97, 1, -16, -14, -93, -103} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.e.NOOP_ACTION = r0
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x00a2: FILL_ARRAY_DATA  , data: [-66, 104, 112, -64, -115, -105, 121, -110, -90, 109, 98, -26, -121, -125, 67, -120} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00ae: FILL_ARRAY_DATA  , data: [-50, 4, 17, -71, -24, -13, 38, -26} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.e.KEY_PLAYED_THIS_OPEN = r0
            byte[] r0 = new byte[r1]
            r0 = {x00b6: FILL_ARRAY_DATA  , data: [-13, 1, -61, -92, -78, 47, -39, 12} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00be: FILL_ARRAY_DATA  , data: [-117, 56, -19, -43, -122, 1, -72, 63} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.e.ACTION_ALARM_NUDGE = r0
            byte[] r0 = new byte[r1]
            r0 = {x00c6: FILL_ARRAY_DATA  , data: [81, -50, -20, 11, 126, -82, -34, -74} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00ce: FILL_ARRAY_DATA  , data: [41, -9, -62, 122, 74, -128, -65, -126} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.e.ACTION_START_PLAYBACK = r0
            com.softworks.ytlite.e$Companion r0 = new com.softworks.ytlite.e$Companion
            r1 = 0
            r0.<init>(r1)
            com.softworks.ytlite.e.Companion = r0
            return
    }

    public e() {
            r2 = this;
            r2.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.mainHandler = r0
            return
    }

    public static final /* synthetic */ int access$getCycleCount$p(com.softworks.ytlite.e r1) {
            int r0 = r1.cycleCount
            return r0
    }

    public static final /* synthetic */ boolean access$getPlayedThisOpen(com.softworks.ytlite.e r1) {
            boolean r0 = r1.getPlayedThisOpen()
            return r0
    }

    public static final /* synthetic */ boolean access$isRunning$cp() {
            boolean r0 = com.softworks.ytlite.e.isRunning
            return r0
    }

    public static final /* synthetic */ void access$scheduleNextCycle(com.softworks.ytlite.e r0, com.softworks.ytlite.VideoEngine r1) {
            r0.scheduleNextCycle(r1)
            return
    }

    public static final /* synthetic */ void access$setCycleCount$p(com.softworks.ytlite.e r0, int r1) {
            r0.cycleCount = r1
            return
    }

    public static final /* synthetic */ void access$setPlayedThisOpen(com.softworks.ytlite.e r0, boolean r1) {
            r0.setPlayedThisOpen(r1)
            return
    }

    private final void acquireWakeLock() {
            r6 = this;
            r0 = 5
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L53
            r0 = {x0072: FILL_ARRAY_DATA  , data: [10, -23, -111, 112, 118} // fill-array     // Catch: java.lang.Throwable -> L53
            r1 = 8
            byte[] r2 = new byte[r1]     // Catch: java.lang.Throwable -> L53
            r2 = {x007a: FILL_ARRAY_DATA  , data: [122, -122, -26, 21, 4, 65, 97, -107} // fill-array     // Catch: java.lang.Throwable -> L53
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)     // Catch: java.lang.Throwable -> L53
            java.lang.Object r0 = r6.getSystemService(r0)     // Catch: java.lang.Throwable -> L53
            r2 = 60
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L53
            r2 = {x0082: FILL_ARRAY_DATA  , data: [67, -52, -111, 104, 46, -68, 101, -52, 67, -42, -119, 36, 108, -70, 36, -63, 76, -54, -119, 36, 122, -80, 36, -52, 66, -41, -48, 106, 123, -77, 104, -126, 89, -64, -115, 97, 46, -66, 106, -58, 95, -42, -108, 96, 32, -80, 119, -116, 125, -42, -118, 97, 124, -110, 101, -52, 76, -34, -104, 118} // fill-array     // Catch: java.lang.Throwable -> L53
            byte[] r3 = new byte[r1]     // Catch: java.lang.Throwable -> L53
            r3 = {x00a4: FILL_ARRAY_DATA  , data: [45, -71, -3, 4, 14, -33, 4, -94} // fill-array     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L53
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)     // Catch: java.lang.Throwable -> L53
            android.os.PowerManager r0 = (android.os.PowerManager) r0     // Catch: java.lang.Throwable -> L53
            r2 = 16
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L53
            r2 = {x00ac: FILL_ARRAY_DATA  , data: [-39, -34, -114, 110, -88, -51, -56, -81, -45, -45, -84, 100, -117, -55, -103, -16} // fill-array     // Catch: java.lang.Throwable -> L53
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L53
            r1 = {x00b8: FILL_ARRAY_DATA  , data: [-128, -86, -62, 7, -36, -88, -14, -107} // fill-array     // Catch: java.lang.Throwable -> L53
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)     // Catch: java.lang.Throwable -> L53
            r2 = 1
            android.os.PowerManager$WakeLock r1 = r0.newWakeLock(r2, r1)     // Catch: java.lang.Throwable -> L53
            r2 = r1
            r3 = 0
            r4 = 0
            r2.setReferenceCounted(r4)     // Catch: java.lang.Throwable -> L53
            r4 = 600000(0x927c0, double:2.964394E-318)
            r2.acquire(r4)     // Catch: java.lang.Throwable -> L53
            r6.wakeLock = r1     // Catch: java.lang.Throwable -> L53
            goto L70
        L53:
            r0 = move-exception
            java.lang.String r1 = com.softworks.ytlite.e.TAG
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "wake lock fail: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r1, r2)
        L70:
            return
    }

    private final boolean allTargetsDoneForDay() {
            r12 = this;
            r0 = 0
            com.softworks.ytlite.TargetStore r1 = com.softworks.ytlite.TargetStore.INSTANCE     // Catch: java.lang.Throwable -> L4a
            r2 = r12
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L4a
            java.util.List r1 = r1.enabledTargets(r2)     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L12
            return r0
        L12:
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L4a
            r3 = 0
            boolean r4 = r2 instanceof java.util.Collection     // Catch: java.lang.Throwable -> L4a
            r5 = 1
            if (r4 == 0) goto L26
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L4a
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L26
            r0 = r5
            goto L49
        L26:
            java.util.Iterator r4 = r2.iterator()     // Catch: java.lang.Throwable -> L4a
        L2a:
            boolean r6 = r4.hasNext()     // Catch: java.lang.Throwable -> L4a
            if (r6 == 0) goto L48
            java.lang.Object r6 = r4.next()     // Catch: java.lang.Throwable -> L4a
            r7 = r6
            com.softworks.ytlite.TargetStore$Target r7 = (com.softworks.ytlite.TargetStore.Target) r7     // Catch: java.lang.Throwable -> L4a
            r8 = 0
            com.softworks.ytlite.Heartbeat r9 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L4a
            r10 = r12
            android.content.Context r10 = (android.content.Context) r10     // Catch: java.lang.Throwable -> L4a
            java.lang.String r11 = r7.getId()     // Catch: java.lang.Throwable -> L4a
            boolean r9 = r9.isVidFresh(r10, r11)     // Catch: java.lang.Throwable -> L4a
            if (r9 == 0) goto L2a
            goto L49
        L48:
            r0 = r5
        L49:
            goto L4c
        L4a:
            r1 = move-exception
        L4c:
            return r0
    }

    private final android.app.Notification buildNotification() {
            r5 = this;
            r0 = r5
            android.content.Context r0 = (android.content.Context) r0
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = com.softworks.ytlite.e.NOOP_ACTION
            r1.<init>(r2)
            r2 = 0
            r3 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = android.app.PendingIntent.getBroadcast(r0, r2, r1, r3)
            android.app.Notification$Builder r1 = new android.app.Notification$Builder
            r2 = r5
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r3 = com.softworks.ytlite.e.CHANNEL_ID
            r1.<init>(r2, r3)
            r2 = 26
            byte[] r2 = new byte[r2]
            r2 = {x0074: FILL_ARRAY_DATA  , data: [67, -11, 23, 3, 125, -9, 64, -3, 100, -8, 31, 30, 125, -18, 82, -87, 112, -1, 8, 7, 52, -23, 70, 107, -121, 54} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0086: FILL_ARRAY_DATA  , data: [7, -112, 122, 108, 93, -121, 33, -119} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            android.app.Notification$Builder r1 = r1.setContentTitle(r2)
            r2 = 17301599(0x108005f, float:2.497952E-38)
            android.app.Notification$Builder r1 = r1.setSmallIcon(r2)
            r2 = 1
            android.app.Notification$Builder r1 = r1.setOngoing(r2)
            r2 = -1
            android.app.Notification$Builder r1 = r1.setPriority(r2)
            r2 = 7
            byte[] r2 = new byte[r2]
            r2 = {x008e: FILL_ARRAY_DATA  , data: [-28, 100, 71, 89, -37, 67, -65} // fill-array
            byte[] r4 = new byte[r3]
            r4 = {x0096: FILL_ARRAY_DATA  , data: [-105, 1, 53, 47, -78, 32, -38, 29} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            android.app.Notification$Builder r1 = r1.setCategory(r2)
            android.app.Notification$Builder r1 = r1.setContentIntent(r0)
            android.app.Notification r1 = r1.build()
            r2 = 10
            byte[] r2 = new byte[r2]
            r2 = {x009e: FILL_ARRAY_DATA  , data: [77, -99, -120, 23, -11, -44, -38, 3, 1, -63} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00a8: FILL_ARRAY_DATA  , data: [47, -24, -31, 123, -111, -4, -12, 45} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            return r1
    }

    private final void createEngine() {
            r4 = this;
            com.softworks.ytlite.VideoEngine r0 = new com.softworks.ytlite.VideoEngine
            android.content.Context r1 = r4.getApplicationContext()
            r2 = 26
            byte[] r2 = new byte[r2]
            r2 = {x002e: FILL_ARRAY_DATA  , data: [-84, 15, 91, -91, -37, 56, 111, 20, -88, 11, 91, -115, -60, 38, 64, 18, -91, 30, 74, -100, -33, 96, 45, 83, -27, 67} // fill-array
            r3 = 8
            byte[] r3 = new byte[r3]
            r3 = {x0040: FILL_ARRAY_DATA  , data: [-53, 106, 47, -28, -85, 72, 3, 125} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.<init>(r1)
            r1 = r0
            r2 = 0
            com.softworks.ytlite.e$createEngine$1$1 r3 = new com.softworks.ytlite.e$createEngine$1$1
            r3.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r1.setOnCycleComplete(r3)
            r4.engine = r0
            return
    }

    private final void createNotificationChannel() {
            r5 = this;
            android.app.NotificationChannel r0 = new android.app.NotificationChannel
            java.lang.String r1 = com.softworks.ytlite.e.CHANNEL_ID
            r2 = 4
            byte[] r2 = new byte[r2]
            r2 = {x004a: FILL_ARRAY_DATA  , data: [18, 22, 22, 37} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0050: FILL_ARRAY_DATA  , data: [65, 111, 120, 70, -53, -37, -124, 25} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r4 = 3
            r0.<init>(r1, r2, r4)
            r1 = r0
            r2 = 0
            r4 = 15
            byte[] r4 = new byte[r4]
            r4 = {x0058: FILL_ARRAY_DATA  , data: [-74, -83, 121, -37, 89, -103, -101, 102, -102, -88, 58, -61, 71, -123, -105} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x0064: FILL_ARRAY_DATA  , data: [-12, -52, 26, -80, 62, -21, -12, 19} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r3)
            r1.setDescription(r3)
            r3 = 0
            r1.setShowBadge(r3)
            r3 = 0
            r1.setSound(r3, r3)
            java.lang.Class<android.app.NotificationManager> r1 = android.app.NotificationManager.class
            java.lang.Object r1 = r5.getSystemService(r1)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            r1.createNotificationChannel(r0)
            return
    }

    private final boolean getPlayedThisOpen() {
            r3 = this;
            android.content.SharedPreferences r0 = r3.prefs()
            java.lang.String r1 = com.softworks.ytlite.e.KEY_PLAYED_THIS_OPEN
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            return r0
    }

    private final boolean isDeviceAllowed() {
            r1 = this;
            r0 = 1
            return r0
    }

    private final android.content.SharedPreferences prefs() {
            r2 = this;
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x0018: FILL_ARRAY_DATA  , data: [27, 0, 46, -112, 54, 18, -12, -127, 16, 17, 36, -118} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0022: FILL_ARRAY_DATA  , data: [98, 116, 66, -7, 66, 119, -85, -15} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r1 = 0
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)
            return r0
    }

    private final void releaseWakeLock() {
            r3 = this;
            android.os.PowerManager$WakeLock r0 = r3.wakeLock     // Catch: java.lang.Exception -> Lf
            if (r0 == 0) goto L10
            r1 = 0
            boolean r2 = r0.isHeld()     // Catch: java.lang.Exception -> Lf
            if (r2 == 0) goto L10
            r0.release()     // Catch: java.lang.Exception -> Lf
            goto L10
        Lf:
            r0 = move-exception
        L10:
            r0 = 0
            r3.wakeLock = r0
            return
    }

    private final void scheduleNextCycle(com.softworks.ytlite.VideoEngine r6) {
            r5 = this;
            java.util.concurrent.ThreadLocalRandom r0 = java.util.concurrent.ThreadLocalRandom.current()
            r1 = 6001(0x1771, double:2.965E-320)
            long r0 = r0.nextLong(r1)
            r2 = 5000(0x1388, double:2.4703E-320)
            long r0 = r0 + r2
            java.lang.String r2 = com.softworks.ytlite.e.TAG
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "scheduling next cycle in "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r4 = "ms"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.i(r2, r3)
            android.os.Handler r2 = r5.mainHandler
            com.softworks.ytlite.e$$ExternalSyntheticLambda0 r3 = new com.softworks.ytlite.e$$ExternalSyntheticLambda0
            r3.<init>(r6)
            r2.postDelayed(r3, r0)
            return
    }

    private static final void scheduleNextCycle$lambda$4(com.softworks.ytlite.VideoEngine r2) {
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [-5, -40, 103, -120} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0024: FILL_ARRAY_DATA  , data: [-33, -67, 9, -17, 84, -117, -80, 1} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2.isPlaying()
            if (r0 != 0) goto L1d
            r2.start()
        L1d:
            return
    }

    private final void setPlayedThisOpen(boolean r3) {
            r2 = this;
            android.content.SharedPreferences r0 = r2.prefs()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = com.softworks.ytlite.e.KEY_PLAYED_THIS_OPEN
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r1, r3)
            r0.apply()
            return
    }

    private final boolean shouldRunAmbient() {
            r13 = this;
            r0 = 12
            r1 = 0
            byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L10a
            r0 = {x010c: FILL_ARRAY_DATA  , data: [-66, 123, 89, 15, 54, 74, 30, -117, -75, 106, 83, 21} // fill-array     // Catch: java.lang.Exception -> L10a
            r2 = 8
            byte[] r3 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r3 = {x0116: FILL_ARRAY_DATA  , data: [-57, 15, 53, 102, 66, 47, 65, -5} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)     // Catch: java.lang.Exception -> L10a
            android.content.SharedPreferences r0 = r13.getSharedPreferences(r0, r1)     // Catch: java.lang.Exception -> L10a
            android.content.SharedPreferences$Editor r3 = r0.edit()     // Catch: java.lang.Exception -> L10a
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> L10a
            byte[] r5 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r5 = {x011e: FILL_ARRAY_DATA  , data: [-19, 95, 7, -120, -127, -12, -74, -116} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r6 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r6 = {x0126: FILL_ARRAY_DATA  , data: [-108, 38, 126, -15, -52, -71, -46, -24} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Exception -> L10a
            java.util.Locale r6 = java.util.Locale.US     // Catch: java.lang.Exception -> L10a
            r4.<init>(r5, r6)     // Catch: java.lang.Exception -> L10a
            java.util.Date r5 = new java.util.Date     // Catch: java.lang.Exception -> L10a
            r5.<init>()     // Catch: java.lang.Exception -> L10a
            java.lang.String r4 = r4.format(r5)     // Catch: java.lang.Exception -> L10a
            r5 = 19
            byte[] r5 = new byte[r5]     // Catch: java.lang.Exception -> L10a
            r5 = {x012e: FILL_ARRAY_DATA  , data: [-74, 3, -69, -101, -121, 70, -22, -33, -76, 15, -67, -105, -116, 75, -5, -33, -77, 15, -96} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r6 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r6 = {x013c: FILL_ARRAY_DATA  , data: [-41, 110, -39, -14, -30, 40, -98, -128} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Exception -> L10a
            r6 = 15
            byte[] r7 = new byte[r6]     // Catch: java.lang.Exception -> L10a
            r7 = {x0144: FILL_ARRAY_DATA  , data: [-53, -108, -48, -18, -100, 99, 99, -71, -39, -100, -63, -12, -112, 98, 121} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r8 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r8 = {x0150: FILL_ARRAY_DATA  , data: [-86, -7, -78, -121, -7, 13, 23, -26} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)     // Catch: java.lang.Exception -> L10a
            r8 = 0
            java.lang.String r8 = r0.getString(r5, r8)     // Catch: java.lang.Exception -> L10a
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)     // Catch: java.lang.Exception -> L10a
            r9 = 4
            r10 = 2
            if (r8 != 0) goto L8f
        L68:
            java.util.Random r8 = new java.util.Random     // Catch: java.lang.Exception -> L10a
            r8.<init>()     // Catch: java.lang.Exception -> L10a
            int r8 = r8.nextInt()     // Catch: java.lang.Exception -> L10a
            int r8 = java.lang.Math.abs(r8)     // Catch: java.lang.Exception -> L10a
            int r8 = r8 % r9
            int r8 = r8 + r10
            android.content.SharedPreferences$Editor r10 = r3.putString(r5, r4)     // Catch: java.lang.Exception -> L10a
            byte[] r6 = new byte[r6]     // Catch: java.lang.Exception -> L10a
            r6 = {x0158: FILL_ARRAY_DATA  , data: [-59, 59, 18, -83, 79, 22, 24, 80, -57, 55, 20, -95, 68, 27, 9} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r11 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r11 = {x0164: FILL_ARRAY_DATA  , data: [-92, 86, 112, -60, 42, 120, 108, 15} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r11)     // Catch: java.lang.Exception -> L10a
            r10.putInt(r6, r8)     // Catch: java.lang.Exception -> L10a
            goto La1
        L8f:
            byte[] r6 = new byte[r6]     // Catch: java.lang.Exception -> L10a
            r6 = {x016c: FILL_ARRAY_DATA  , data: [70, 36, -118, -48, -122, -36, 113, -46, 68, 40, -116, -36, -115, -47, 96} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r8 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r8 = {x0178: FILL_ARRAY_DATA  , data: [39, 73, -24, -71, -29, -78, 5, -115} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r8)     // Catch: java.lang.Exception -> L10a
            int r8 = r0.getInt(r6, r10)     // Catch: java.lang.Exception -> L10a
        La1:
            r6 = r8
            int r8 = r0.getInt(r7, r1)     // Catch: java.lang.Exception -> L10a
            r10 = 1
            int r8 = r8 + r10
            r3.putInt(r7, r8)     // Catch: java.lang.Exception -> L10a
            r3.apply()     // Catch: java.lang.Exception -> L10a
            if (r8 < r6) goto Lb1
            goto Lb2
        Lb1:
            r10 = r1
        Lb2:
            if (r10 == 0) goto Lbb
            android.content.SharedPreferences$Editor r11 = r3.putInt(r7, r1)     // Catch: java.lang.Exception -> L10a
            r11.apply()     // Catch: java.lang.Exception -> L10a
        Lbb:
            java.lang.String r11 = com.softworks.ytlite.e.TAG     // Catch: java.lang.Exception -> L10a
            if (r10 == 0) goto Ld0
            r9 = 11
            byte[] r9 = new byte[r9]     // Catch: java.lang.Exception -> L10a
            r9 = {x0180: FILL_ARRAY_DATA  , data: [87, -28, 124, -22, 68, -27, -103, 77, 40, -60, 66} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r2 = {x018a: FILL_ARRAY_DATA  , data: [5, -79, 50, -54, 51, -124, -21, 32} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r9, r2)     // Catch: java.lang.Exception -> L10a
            goto Lde
        Ld0:
            byte[] r9 = new byte[r9]     // Catch: java.lang.Exception -> L10a
            r9 = {x0192: FILL_ARRAY_DATA  , data: [-72, 110, 30, 17} // fill-array     // Catch: java.lang.Exception -> L10a
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L10a
            r2 = {x0198: FILL_ARRAY_DATA  , data: [-53, 5, 119, 97, -35, -117, -119, 68} // fill-array     // Catch: java.lang.Exception -> L10a
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r9, r2)     // Catch: java.lang.Exception -> L10a
        Lde:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L10a
            r9.<init>()     // Catch: java.lang.Exception -> L10a
            java.lang.String r12 = "ambient counter: "
            java.lang.StringBuilder r9 = r9.append(r12)     // Catch: java.lang.Exception -> L10a
            java.lang.StringBuilder r9 = r9.append(r8)     // Catch: java.lang.Exception -> L10a
            java.lang.String r12 = "/"
            java.lang.StringBuilder r9 = r9.append(r12)     // Catch: java.lang.Exception -> L10a
            java.lang.StringBuilder r9 = r9.append(r6)     // Catch: java.lang.Exception -> L10a
            java.lang.String r12 = " → "
            java.lang.StringBuilder r9 = r9.append(r12)     // Catch: java.lang.Exception -> L10a
            java.lang.StringBuilder r2 = r9.append(r2)     // Catch: java.lang.Exception -> L10a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L10a
            android.util.Log.i(r11, r2)     // Catch: java.lang.Exception -> L10a
            r1 = r10
            goto L10b
        L10a:
            r0 = move-exception
        L10b:
            return r1
    }

    private final void startAmbientThen(com.softworks.ytlite.VideoEngine r6) {
            r5 = this;
            boolean r0 = r5.shouldRunAmbient()
            r1 = 8
            if (r0 != 0) goto L22
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r2 = 52
            byte[] r2 = new byte[r2]
            r2 = {x006a: FILL_ARRAY_DATA  , data: [-108, 61, -23, -89, -77, -40, -119, -118, -122, 59, -30, -66, -10, -98, -114, -49, -122, 35, -30, -95, -72, -106, -98, -59, -128, 62, -1, -85, -92, -106, 31, 42, 102, 112, -27, -95, -94, -106, -100, -118, -58, 34, -17, -31, -30, -62, -107, -118, -121, 37, -27, -25} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0088: FILL_ARRAY_DATA  , data: [-11, 80, -117, -50, -42, -74, -3, -86} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            android.util.Log.i(r0, r1)
            r6.start()
            return
        L22:
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r2 = 49
            byte[] r2 = new byte[r2]
            r2 = {x0090: FILL_ARRAY_DATA  , data: [-99, -114, -32, 22, 123, 113, 120, -106, -117, -126, -16, 18, 51, 106, 124, -106, -113, -122, -15, 12, 119, 112, 98, -106, -113, -105, -29, 13, 106, 63, 36, -43, -99, -109, -14, 26, 122, 51, 44, -33, -110, -107, -21, 12, 119, 125, 96, -45, -43} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x00ae: FILL_ARRAY_DATA  , data: [-4, -29, -126, 127, 30, 31, 12, -74} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            android.util.Log.i(r0, r2)
            com.softworks.ytlite.AmbientSession r0 = new com.softworks.ytlite.AmbientSession
            android.content.Context r2 = r5.getApplicationContext()
            r3 = 26
            byte[] r3 = new byte[r3]
            r3 = {x00b6: FILL_ARRAY_DATA  , data: [30, -84, 24, 50, 101, 111, -34, 46, 26, -88, 24, 26, 122, 113, -15, 40, 23, -67, 9, 11, 97, 55, -100, 105, 87, -32} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00c8: FILL_ARRAY_DATA  , data: [121, -55, 108, 115, 21, 31, -78, 71} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            com.softworks.ytlite.e$startAmbientThen$1 r1 = new com.softworks.ytlite.e$startAmbientThen$1
            r1.<init>(r6)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.softworks.ytlite.e$startAmbientThen$2 r3 = new com.softworks.ytlite.e$startAmbientThen$2
            r3.<init>(r6)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            com.softworks.ytlite.e$startAmbientThen$3 r4 = com.softworks.ytlite.e$startAmbientThen$3.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r0.<init>(r2, r1, r3, r4)
            r0.start()
            return
    }

    private final void startForegroundWithNotification() {
            r7 = this;
            r7.createNotificationChannel()
            android.app.Notification r0 = r7.buildNotification()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            r3 = 9001(0x2329, float:1.2613E-41)
            if (r1 < r2) goto L35
        L13:
            r1 = 1
            r7.startForeground(r3, r0, r1)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.e.TAG
            java.lang.String r4 = r1.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "startForeground(type=dataSync) failed: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r2, r4)
        L35:
            r7.startForeground(r3, r0)     // Catch: java.lang.Throwable -> L3a
            goto L57
        L3a:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.e.TAG
            java.lang.String r3 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "startForeground(2-arg) failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r2, r3)
        L57:
            return
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent r2) {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.app.Service
    public void onCreate() {
            r3 = this;
            super.onCreate()
            r3.createNotificationChannel()
            r3.startForegroundWithNotification()
            r0 = 1
            com.softworks.ytlite.e.isRunning = r0
            r3.acquireWakeLock()
            com.softworks.ytlite.f$Companion r0 = com.softworks.ytlite.f.Companion
            r1 = r3
            android.content.Context r1 = (android.content.Context) r1
            r0.schedule(r1)
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r1 = 30
            byte[] r1 = new byte[r1]
            r1 = {x0030: FILL_ARRAY_DATA  , data: [-23, 114, -93, 1, -48, -6, 93, -1, -8, 55, -20, -115, 19, 28, 24, -1, -32, 51, -66, 2, -77, -5, 91, -10, -23, 54, -71, 3, -10, -20} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0044: FILL_ARRAY_DATA  , data: [-116, 82, -52, 111, -109, -120, 56, -98} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            android.util.Log.i(r0, r1)
            return
    }

    @Override // android.app.Service
    public void onDestroy() {
            r3 = this;
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r1 = 11
            byte[] r1 = new byte[r1]
            r1 = {x002c: FILL_ARRAY_DATA  , data: [-39, 126, -61, -94, 81, 13, 58, -70, -50, 49, -43} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0036: FILL_ARRAY_DATA  , data: [-68, 94, -84, -52, 21, 104, 73, -50} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            android.util.Log.i(r0, r1)
            r0 = 0
            com.softworks.ytlite.e.isRunning = r0
            com.softworks.ytlite.VideoEngine r0 = r3.engine
            if (r0 == 0) goto L21
            r0.stop()
        L21:
            r0 = 0
            r3.engine = r0
            r3.releaseWakeLock()
            super.onDestroy()
            return
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent r21, int r22, int r23) {
            r20 = this;
            r1 = r20
            r20.startForegroundWithNotification()     // Catch: java.lang.Exception -> L6
            goto L7
        L6:
            r0 = move-exception
        L7:
            r0 = 0
            if (r21 == 0) goto Lf
            java.lang.String r2 = r21.getAction()
            goto L10
        Lf:
            r2 = r0
        L10:
            java.lang.String r3 = com.softworks.ytlite.e.ACTION_ALARM_NUDGE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r21 == 0) goto L1c
            java.lang.String r0 = r21.getAction()
        L1c:
            java.lang.String r3 = com.softworks.ytlite.e.ACTION_START_PLAYBACK
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r4 = 0
            if (r3 == 0) goto L31
            r1.cycleCount = r4
            r1.setPlayedThisOpen(r4)
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 == 0) goto L31
            r0.onNewAppOpen()
        L31:
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            boolean r5 = com.softworks.ytlite.e.isRunning
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "onStartCommand startId="
            java.lang.StringBuilder r6 = r6.append(r7)
            r7 = r23
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r8 = " fromAlarm="
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.String r8 = " fromAppOpen="
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r3)
            java.lang.String r8 = " isRunning="
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            android.util.Log.i(r0, r5)
            android.os.PowerManager$WakeLock r0 = r1.wakeLock
            r5 = 1
            if (r0 == 0) goto L79
            boolean r0 = r0.isHeld()
            if (r0 != 0) goto L79
            r0 = r5
            goto L7a
        L79:
            r0 = r4
        L7a:
            r6 = 8
            if (r0 == 0) goto La0
        L7f:
            android.os.PowerManager$WakeLock r0 = r1.wakeLock     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L89
            r8 = 600000(0x927c0, double:2.964394E-318)
            r0.acquire(r8)     // Catch: java.lang.Exception -> L9f
        L89:
            java.lang.String r0 = com.softworks.ytlite.e.TAG     // Catch: java.lang.Exception -> L9f
            r8 = 38
            byte[] r8 = new byte[r8]     // Catch: java.lang.Exception -> L9f
            r8 = {x02fe: FILL_ARRAY_DATA  , data: [-115, 90, 75, -45, -6, -23, 20, -14, -6, 73, 69, -101, -41, -27, 6, -20, -77, 73, 69, -46, -106, -17, 25, -71, -75, 85, 115, -62, -41, -12, 3, -38, -75, 86, 77, -41, -40, -30} // fill-array     // Catch: java.lang.Exception -> L9f
            byte[] r9 = new byte[r6]     // Catch: java.lang.Exception -> L9f
            r9 = {x0316: FILL_ARRAY_DATA  , data: [-38, 59, 32, -74, -74, -122, 119, -103} // fill-array     // Catch: java.lang.Exception -> L9f
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)     // Catch: java.lang.Exception -> L9f
            android.util.Log.w(r0, r8)     // Catch: java.lang.Exception -> L9f
            goto La0
        L9f:
            r0 = move-exception
        La0:
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> Lab
            r8 = r1
            android.content.Context r8 = (android.content.Context) r8     // Catch: java.lang.Throwable -> Lab
            boolean r0 = r0.ensureActive(r8)     // Catch: java.lang.Throwable -> Lab
            goto Lad
        Lab:
            r0 = move-exception
            r0 = r4
        Lad:
            r8 = 2
            if (r0 != 0) goto Lca
            java.lang.String r4 = com.softworks.ytlite.e.TAG
            r5 = 35
            byte[] r5 = new byte[r5]
            r5 = {x031e: FILL_ARRAY_DATA  , data: [76, -86, -38, 21, -61, 20, 27, -117, 72, -96, -53, 20, -61, -108, -9, 119, 11, -82, -64, 23, -118, 24, 18, -60, 69, -92, -38, 80, -112, 2, 22, -106, 95, -82, -54} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0334: FILL_ARRAY_DATA  , data: [43, -53, -82, 112, -29, 118, 119, -28} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            android.util.Log.i(r4, r5)
            r20.stopSelf()
            return r8
        Lca:
            boolean r9 = r20.isDeviceAllowed()
            r10 = 51
            if (r9 != 0) goto Le9
            java.lang.String r4 = com.softworks.ytlite.e.TAG
            byte[] r5 = new byte[r10]
            r5 = {x033c: FILL_ARRAY_DATA  , data: [103, 50, 11, -24, 97, -108, 63, 23, 108, 35, 93, -32, 110, -99, 112, 14, 102, 51, 93, -87, 103, -100, 106, 21, 98, 35, 18, -13, 45, -125, 112, 22, 119, 120, 28, -29, 107, -40, 63, -101, -125, -60, 93, -13, 103, -105, 106, 10, 106, 57, 26} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x035a: FILL_ARRAY_DATA  , data: [3, 87, 125, -127, 2, -15, 31, 121} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            android.util.Log.i(r4, r5)
            r20.stopSelf()
            return r8
        Le9:
            com.softworks.ytlite.VideoEngine r8 = r1.engine
            if (r8 == 0) goto Lf5
            boolean r8 = r8.getTargetPlayedFull()
            if (r8 != r5) goto Lf5
            r8 = r5
            goto Lf6
        Lf5:
            r8 = r4
        Lf6:
            if (r8 != 0) goto L118
            com.softworks.ytlite.VideoEngine r8 = r1.engine
            if (r8 == 0) goto L104
            boolean r8 = r8.getMissionExhausted()
            if (r8 != r5) goto L104
            r8 = r5
            goto L105
        L104:
            r8 = r4
        L105:
            if (r8 != 0) goto L118
            com.softworks.ytlite.VideoEngine r8 = r1.engine
            if (r8 == 0) goto L113
            boolean r8 = r8.getAllTargetsDone()
            if (r8 != r5) goto L113
            r8 = r5
            goto L114
        L113:
            r8 = r4
        L114:
            if (r8 != 0) goto L118
            r8 = r5
            goto L119
        L118:
            r8 = r4
        L119:
            boolean r9 = r20.getPlayedThisOpen()
            if (r9 != 0) goto L128
            boolean r9 = r20.allTargetsDoneForDay()
            if (r9 != 0) goto L128
            r9 = r5
            goto L129
        L128:
            r9 = r4
        L129:
            r11 = 0
            if (r3 != 0) goto L25c
            com.softworks.ytlite.VideoEngine r10 = r1.engine
            if (r10 == 0) goto L14f
            if (r8 == 0) goto L14f
            com.softworks.ytlite.VideoEngine r10 = r1.engine
            if (r10 == 0) goto L13f
            boolean r10 = r10.isPlaying()
            if (r10 != r5) goto L13f
            r10 = r5
            goto L140
        L13f:
            r10 = r4
        L140:
            if (r10 == 0) goto L14f
            com.softworks.ytlite.Heartbeat r10 = com.softworks.ytlite.Heartbeat.INSTANCE
            r13 = r1
            android.content.Context r13 = (android.content.Context) r13
            boolean r10 = r10.isAlive(r13)
            if (r10 != 0) goto L14f
            r10 = r5
            goto L150
        L14f:
            r10 = r4
        L150:
            if (r10 != 0) goto L195
            com.softworks.ytlite.VideoEngine r13 = r1.engine
            if (r13 != 0) goto L15a
            if (r9 == 0) goto L15a
            goto L195
        L15a:
            java.lang.String r4 = com.softworks.ytlite.e.TAG
            com.softworks.ytlite.Heartbeat r11 = com.softworks.ytlite.Heartbeat.INSTANCE
            r12 = r1
            android.content.Context r12 = (android.content.Context) r12
            boolean r11 = r11.isAlive(r12)
            if (r11 == 0) goto L179
            r11 = 18
            byte[] r11 = new byte[r11]
            r11 = {x0362: FILL_ARRAY_DATA  , data: [62, 53, 21, -12, 51, -88, 7, 30, 123, 124, 9, -79, 51, -74, 26, 10, 123, 52} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0370: FILL_ARRAY_DATA  , data: [30, 29, 125, -111, 82, -38, 115, 124} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r11, r6)
            goto L17b
        L179:
            java.lang.String r6 = ""
        L17b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "background start – keepalive only, no playback"
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r6 = r11.append(r6)
            java.lang.String r6 = r6.toString()
            android.util.Log.i(r4, r6)
            r16 = r0
            goto L25a
        L195:
            r13 = 12
            byte[] r13 = new byte[r13]
            r13 = {x0378: FILL_ARRAY_DATA  , data: [45, 41, -111, 47, 116, -6, 71, -33, 38, 56, -101, 53} // fill-array
            byte[] r14 = new byte[r6]
            r14 = {x0382: FILL_ARRAY_DATA  , data: [84, 93, -3, 70, 0, -97, 24, -81} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)
            android.content.SharedPreferences r4 = r1.getSharedPreferences(r13, r4)
            r13 = 17
            byte[] r14 = new byte[r13]
            r14 = {x038a: FILL_ARRAY_DATA  , data: [124, 97, -17, 59, -123, -81, 15, 51, 124, 108, -61, 61, -65, -81, 14, 63, 117} // fill-array
            byte[] r15 = new byte[r6]
            r15 = {x0398: FILL_ARRAY_DATA  , data: [16, 0, -100, 79, -38, -36, 123, 82} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)
            long r11 = r4.getLong(r14, r11)
            long r14 = java.lang.System.currentTimeMillis()
            long r16 = r14 - r11
            r18 = 240000(0x3a980, double:1.18576E-318)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L1f7
            java.lang.String r6 = com.softworks.ytlite.e.TAG
            long r16 = r14 - r11
            r13 = 1000(0x3e8, float:1.401E-42)
            r19 = r6
            long r5 = (long) r13
            long r5 = r16 / r5
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r16 = r0
            java.lang.String r0 = "stall resume throttled (last resume "
            java.lang.StringBuilder r0 = r13.append(r0)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = "s ago)"
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            r5 = r19
            android.util.Log.i(r5, r0)
            r5 = 1
            return r5
        L1f7:
            r16 = r0
            android.content.SharedPreferences$Editor r0 = r4.edit()
            byte[] r5 = new byte[r13]
            r5 = {x03a0: FILL_ARRAY_DATA  , data: [16, -107, 14, 69, 32, 1, 106, -31, 16, -104, 34, 67, 26, 1, 107, -19, 25} // fill-array
            byte[] r13 = new byte[r6]
            r13 = {x03ae: FILL_ARRAY_DATA  , data: [124, -12, 125, 49, 127, 114, 30, -128} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r13)
            android.content.SharedPreferences$Editor r0 = r0.putLong(r5, r14)
            r0.apply()
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 != 0) goto L23e
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r5 = 75
            byte[] r5 = new byte[r5]
            r5 = {x03b6: FILL_ARRAY_DATA  , data: [-86, 93, -58, 106, -57, -109, 123, 17, -90, 88, -123, 111, -43, -123, 115, 1, -14, 28, -64, 111, -57, -120, 122, 1, -24, 81, -52, 114, -45, -120, 122, 3, -24, 93, -61, 117, -59, -109, 52, 20, -70, 83, -58, 100, -45, -110, 52, 15, -95, 80, -55, 33, 66, 97, -121, 68, -70, 89, -57, 116, -55, -115, 112, 13, -90, 91, -123, 42, -128, -109, 113, 23, -67, 81, -64} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x03e0: FILL_ARRAY_DATA  , data: [-56, 60, -91, 1, -96, -31, 20, 100} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            android.util.Log.i(r0, r5)
            r20.createEngine()
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 == 0) goto L25a
            r5 = 0
            boolean r6 = r0.isPlaying()
            if (r6 != 0) goto L23c
            r0.start()
        L23c:
            goto L25a
        L23e:
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r5 = 79
            byte[] r5 = new byte[r5]
            r5 = {x03e8: FILL_ARRAY_DATA  , data: [43, 33, -27, 118, -64, -37, -62, -16, 39, 36, -90, 115, -46, -51, -54, -32, 115, 96, -29, 115, -64, -64, -61, -32, 105, 45, -17, 110, -44, -64, -62, -21, 105, 53, -24, 123, -50, -57, -60, -10, 33, 37, -30, 61, -116, -119, -59, -32, 40, 50, -14, 127, -62, -56, -39, -91, 58, 52, -25, 113, -62, -119, 79, 5, -38, 96, -44, 88, -12, -4, -32, -64, 105, 37, -24, 122, -50, -57, -56} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0414: FILL_ARRAY_DATA  , data: [73, 64, -122, 29, -89, -87, -83, -123} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            android.util.Log.i(r0, r5)
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 == 0) goto L25a
            r0.resumeAfterStall()
        L25a:
            r5 = 1
            return r5
        L25c:
            r16 = r0
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 == 0) goto L269
            boolean r0 = r0.isPlaying()
            if (r0 != r5) goto L269
            r4 = 1
        L269:
            if (r4 == 0) goto L280
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            byte[] r4 = new byte[r10]
            r4 = {x041c: FILL_ARRAY_DATA  , data: [-34, -50, -68, 52, -101, 97, -81, 23, -114, -61, -79, 63, -100, 97, -88, 5, -114, -46, -79, 44, -128, 105, -94, 27, -114, 64, 93, -34, -39, 107, -87, 25, -34, -126, -68, 33, -112, 118, -87, 80, -114, -52, -78, 109, -117, 101, -65, 8, -49, -48, -87} // fill-array
            byte[] r5 = new byte[r6]
            r5 = {x043a: FILL_ARRAY_DATA  , data: [-82, -94, -35, 77, -7, 0, -52, 124} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            android.util.Log.i(r0, r4)
            r4 = 1
            return r4
        L280:
            com.softworks.ytlite.q r0 = com.softworks.ytlite.q.INSTANCE
            r4 = r1
            android.content.Context r4 = (android.content.Context) r4
            boolean r0 = r0.requiresLogin(r4)
            if (r0 == 0) goto L2ac
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r4 = 54
            byte[] r4 = new byte[r4]
            r4 = {x0442: FILL_ARRAY_DATA  , data: [37, 106, -108, 89, -46, 53, 88, 70, 56, 112, -102, 66, -39, 113, 10, -63, -55, -106, -45, 66, -39, 115, 95, 80, 32, 107, -108, 16, -49, 97, 75, 81, 61, 37, -37, 94, -45, 53, 75, 77, 38, 107, -118, 93, -45, 96, 89, 3, 63, 108, -106, 71, -49, 60} // fill-array
            byte[] r5 = new byte[r6]
            r5 = {x0462: FILL_ARRAY_DATA  , data: [73, 5, -13, 48, -68, 21, 42, 35} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            android.util.Log.i(r0, r4)
            if (r3 == 0) goto L2aa
            com.softworks.ytlite.q r0 = com.softworks.ytlite.q.INSTANCE
            r4 = r1
            android.content.Context r4 = (android.content.Context) r4
            r0.showLogin(r4)
        L2aa:
            r4 = 1
            return r4
        L2ac:
            com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
            r4 = r1
            android.content.Context r4 = (android.content.Context) r4
            long r4 = r0.botWallRemainingMs(r4)
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 <= 0) goto L2d0
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r4 = 59
            byte[] r4 = new byte[r4]
            r4 = {x046a: FILL_ARRAY_DATA  , data: [-2, -12, -10, 104, 82, 14, -114, -4, -68, -8, -19, 42, 73, 11, -115, -25, -14, -69, -29, 38, 81, 6, -108, -11, -68, 121, 2, -42, 5, 29, -121, -10, -23, -24, -21, 43, 66, 79, -111, -28, -3, -23, -10, 101, 13, 10, -116, -9, -11, -11, -25, 101, 86, 6, -114, -11, -14, -17, -85} // fill-array
            byte[] r5 = new byte[r6]
            r5 = {x048c: FILL_ARRAY_DATA  , data: [-100, -101, -126, 69, 37, 111, -30, -112} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            android.util.Log.i(r0, r4)
            r4 = 1
            return r4
        L2d0:
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 != 0) goto L2d7
            r20.createEngine()
        L2d7:
            com.softworks.ytlite.VideoEngine r0 = r1.engine
            if (r0 == 0) goto L2fc
            r4 = 0
            boolean r5 = r0.isPlaying()
            if (r5 != 0) goto L2fa
            java.lang.String r5 = com.softworks.ytlite.e.TAG
            r10 = 40
            byte[] r10 = new byte[r10]
            r10 = {x0494: FILL_ARRAY_DATA  , data: [47, -106, 26, 7, -84, 88, 7, 125, 32, -102, 81, 87, 34, -71, -19, 63, 50, -115, 91, 5, -76, 80, 16, 120, 97, -104, 87, 21, -87, 92, 16, 107, 97, -46, 26, 20, -71, 90, 18, 122} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x04ac: FILL_ARRAY_DATA  , data: [65, -7, 58, 119, -64, 57, 126, 31} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r10, r6)
            android.util.Log.i(r5, r6)
            r1.startAmbientThen(r0)
        L2fa:
        L2fc:
            r4 = 1
            return r4
    }

    @Override // android.app.Service
    public void onTaskRemoved(android.content.Intent r8) {
            r7 = this;
            super.onTaskRemoved(r8)
            java.lang.String r0 = com.softworks.ytlite.e.TAG
            r1 = 47
            byte[] r1 = new byte[r1]
            r1 = {x006a: FILL_ARRAY_DATA  , data: [-39, 24, -6, 76, -54, -26, 33, 4, -30, 15, -20, 67, -54, 118, -60, -3, -83, 10, -22, 79, -113, -16, 49, 5, -28, 23, -18, 7, -103, -15, 40, 15, -96, 11, -20, 84, -98, -11, 54, 29, -83, 16, -25, 7, -37, -76, 55} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0086: FILL_ARRAY_DATA  , data: [-115, 121, -119, 39, -22, -108, 68, 105} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            android.util.Log.i(r0, r1)
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r7.getApplicationContext()
            java.lang.Class<com.softworks.ytlite.e> r3 = com.softworks.ytlite.e.class
            r0.<init>(r1, r3)
            android.content.Context r1 = r7.getApplicationContext()
            r3 = 1
            r4 = 1140850688(0x44000000, float:512.0)
            android.app.PendingIntent r1 = android.app.PendingIntent.getService(r1, r3, r0, r4)
            r3 = 5
            byte[] r3 = new byte[r3]
            r3 = {x008e: FILL_ARRAY_DATA  , data: [16, -1, -73, -65, -29} // fill-array
            byte[] r4 = new byte[r2]
            r4 = {x0096: FILL_ARRAY_DATA  , data: [113, -109, -42, -51, -114, -61, 23, -100} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            java.lang.Object r3 = r7.getSystemService(r3)
            r4 = 61
            byte[] r4 = new byte[r4]
            r4 = {x009e: FILL_ARRAY_DATA  , data: [28, 78, -123, 26, 61, 125, -91, -70, 28, 84, -99, 86, 127, 123, -28, -73, 19, 72, -99, 86, 105, 113, -28, -70, 29, 85, -60, 24, 104, 114, -88, -12, 6, 66, -103, 19, 61, 127, -86, -80, 0, 84, -128, 18, 51, 127, -76, -92, 92, 122, -123, 23, 111, 115, -119, -75, 28, 90, -114, 19, 111} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00c2: FILL_ARRAY_DATA  , data: [114, 59, -23, 118, 29, 30, -60, -44} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r2)
            r2 = r3
            android.app.AlarmManager r2 = (android.app.AlarmManager) r2
            long r3 = android.os.SystemClock.elapsedRealtime()
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 + r5
            r5 = 2
            r2.setExactAndAllowWhileIdle(r5, r3, r1)
            return
    }
}
