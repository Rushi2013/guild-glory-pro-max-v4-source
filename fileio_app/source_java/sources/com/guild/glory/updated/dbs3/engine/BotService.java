package com.guild.glory.updated.dbs3.engine;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class BotService extends android.app.Service {
    public static final int $stable = 8;
    public static final java.lang.String ACTION_REFRESH = "com.devlopby.sureshv4.action.REFRESH";
    public static final java.lang.String ACTION_START = "com.devlopby.sureshv4.action.START";
    public static final java.lang.String ACTION_STOP = "com.devlopby.sureshv4.action.STOP";
    private static final java.lang.String CHANNEL_ID = "develop_by_suresh_engine";
    public static final p1.C0707g Companion = null;
    private static final java.lang.String EXTRA_GUILD = "guild_id";
    private static final java.lang.String EXTRA_REGION = "region";
    private static final int NOTIF_ID = 1001;
    private static volatile boolean running = false;
    private static volatile java.lang.String statsLine = "Idle";
    private final java.util.concurrent.ExecutorService accessExecutor;
    private final android.os.Handler accessHandler;
    private final java.lang.Runnable accessTask;
    private java.lang.String activeGuildId;
    private java.lang.String activeRegion;
    private android.view.View bubbleRoot;
    private final android.os.Handler guardHandler;
    private final java.lang.Runnable guardTask;
    private final java.util.concurrent.ExecutorService overlayExecutor;
    private final android.os.Handler overlayHandler;
    private android.widget.TextView overlayLog;
    private android.widget.TextView overlayMatches;
    private android.widget.TextView overlayOnline;
    private android.view.WindowManager.LayoutParams overlayParams;
    private final java.lang.Runnable overlayPoll;
    private android.view.View overlayRoot;
    private long overlayStartedAt;
    private android.widget.TextView overlayStatus;
    private android.widget.TextView overlayUptime;
    private android.view.WindowManager overlayWindow;
    private volatile boolean stopRequested;
    private final java.lang.Runnable stopWatch;

    static {
            p1.g r0 = new p1.g
            r0.<init>()
            com.guild.glory.updated.dbs3.engine.BotService.Companion = r0
            return
    }

    public BotService() {
            r2 = this;
            r2.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.guardHandler = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.accessHandler = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.overlayHandler = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r2.accessExecutor = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r2.overlayExecutor = r0
            java.lang.String r0 = ""
            r2.activeGuildId = r0
            java.lang.String r0 = "IND"
            r2.activeRegion = r0
            p1.i r0 = new p1.i
            r1 = 1
            r0.<init>(r1, r2)
            r2.guardTask = r0
            p1.i r0 = new p1.i
            r1 = 0
            r0.<init>(r1, r2)
            r2.accessTask = r0
            p1.i r0 = new p1.i
            r1 = 3
            r0.<init>(r1, r2)
            r2.stopWatch = r0
            p1.i r0 = new p1.i
            r1 = 2
            r0.<init>(r1, r2)
            r2.overlayPoll = r0
            return
    }

    public static /* synthetic */ void a(com.guild.glory.updated.dbs3.engine.BotService r0, android.widget.LinearLayout r1, int r2, int r3) {
            showExpandedOverlay$lambda$34(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.util.concurrent.ExecutorService access$getAccessExecutor$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            java.util.concurrent.ExecutorService r0 = r0.accessExecutor
            return r0
    }

    public static final /* synthetic */ android.view.View access$getBubbleRoot$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.view.View r0 = r0.bubbleRoot
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getGuardHandler$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.os.Handler r0 = r0.guardHandler
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.ExecutorService access$getOverlayExecutor$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            java.util.concurrent.ExecutorService r0 = r0.overlayExecutor
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getOverlayHandler$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.os.Handler r0 = r0.overlayHandler
            return r0
    }

    public static final /* synthetic */ android.widget.TextView access$getOverlayLog$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.widget.TextView r0 = r0.overlayLog
            return r0
    }

    public static final /* synthetic */ android.widget.TextView access$getOverlayMatches$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.widget.TextView r0 = r0.overlayMatches
            return r0
    }

    public static final /* synthetic */ android.widget.TextView access$getOverlayOnline$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.widget.TextView r0 = r0.overlayOnline
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$getOverlayPoll$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            java.lang.Runnable r0 = r0.overlayPoll
            return r0
    }

    public static final /* synthetic */ android.view.View access$getOverlayRoot$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.view.View r0 = r0.overlayRoot
            return r0
    }

    public static final /* synthetic */ long access$getOverlayStartedAt$p(com.guild.glory.updated.dbs3.engine.BotService r2) {
            long r0 = r2.overlayStartedAt
            return r0
    }

    public static final /* synthetic */ android.widget.TextView access$getOverlayStatus$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.widget.TextView r0 = r0.overlayStatus
            return r0
    }

    public static final /* synthetic */ android.widget.TextView access$getOverlayUptime$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            android.widget.TextView r0 = r0.overlayUptime
            return r0
    }

    public static final /* synthetic */ boolean access$getRunning$cp() {
            boolean r0 = com.guild.glory.updated.dbs3.engine.BotService.running
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getStatsLine$cp() {
            java.lang.String r0 = com.guild.glory.updated.dbs3.engine.BotService.statsLine
            return r0
    }

    public static final /* synthetic */ boolean access$getStopRequested$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            boolean r0 = r0.stopRequested
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$getStopWatch$p(com.guild.glory.updated.dbs3.engine.BotService r0) {
            java.lang.Runnable r0 = r0.stopWatch
            return r0
    }

    public static final /* synthetic */ void access$removeOverlay(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r0.removeOverlay()
            return
    }

    public static final /* synthetic */ void access$scheduleAccessCheck(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r0.scheduleAccessCheck()
            return
    }

    public static final /* synthetic */ void access$setStatsLine$cp(java.lang.String r0) {
            com.guild.glory.updated.dbs3.engine.BotService.statsLine = r0
            return
    }

    public static final /* synthetic */ void access$setStopRequested$p(com.guild.glory.updated.dbs3.engine.BotService r0, boolean r1) {
            r0.stopRequested = r1
            return
    }

    private final android.widget.TextView actionButton(java.lang.String r5, int r6, kotlin.jvm.functions.Function0<r1.C0871m> r7) {
            r4 = this;
            r0 = 1091567616(0x41100000, float:9.0)
            r1 = 1
            android.widget.TextView r5 = r4.label(r5, r0, r6, r1)
            r6 = 8
            int r0 = r4.dp(r6)
            r1 = 6
            int r2 = r4.dp(r1)
            int r3 = r4.dp(r6)
            int r1 = r4.dp(r1)
            r5.setPadding(r0, r2, r3, r1)
            r0 = -1906448(0xffffffffffe2e8f0, float:NaN)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = -1
            android.graphics.drawable.GradientDrawable r6 = r4.surface(r1, r6, r0)
            r5.setBackground(r6)
            p1.d r6 = new p1.d
            r0 = 1
            r6.<init>(r7, r0)
            r5.setOnClickListener(r6)
            return r5
    }

    private static final void actionButton$lambda$6$lambda$5(kotlin.jvm.functions.Function0 r0, android.view.View r1) {
            r0.invoke()
            return
    }

    public static /* synthetic */ r1.C0871m b(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r1.m r0 = showExpandedOverlay$lambda$31(r0)
            return r0
    }

    private final android.app.Notification buildNotification(java.lang.String r5) {
            r4 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.guild.glory.updated.dbs3.engine.BotService> r1 = com.guild.glory.updated.dbs3.engine.BotService.class
            r0.<init>(r4, r1)
            java.lang.String r1 = "com.devlopby.sureshv4.action.STOP"
            android.content.Intent r0 = r0.setAction(r1)
            r1 = 201326592(0xc000000, float:9.8607613E-32)
            r2 = 0
            android.app.PendingIntent r0 = android.app.PendingIntent.getService(r4, r2, r0, r1)
            Q0.d r1 = new Q0.d
            r1.<init>(r4)
            java.lang.String r2 = "Guild Glory Pro Max"
            java.lang.CharSequence r2 = Q0.d.a(r2)
            r1.f2704e = r2
            java.lang.CharSequence r5 = Q0.d.a(r5)
            r1.f2705f = r5
            int r5 = com.guild.glory.updated.dbs3.R$drawable.ic_launcher_legacy
            android.app.Notification r2 = r1.f2712m
            r2.icon = r5
            int r3 = r2.flags
            r3 = r3 | 2
            r2.flags = r3
            r2 = -1
            r1.f2706g = r2
            java.lang.String r2 = "service"
            r1.f2708i = r2
            java.util.ArrayList r2 = r1.f2701b
            Q0.c r3 = new Q0.c
            r3.<init>(r5, r0)
            r2.add(r3)
            F0.n r5 = new F0.n
            r5.<init>(r1)
            java.lang.Object r0 = r5.f1268a
            Q0.d r0 = (Q0.d) r0
            r0.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r5 = r5.f1269b
            android.app.Notification$Builder r5 = (android.app.Notification.Builder) r5
            r1 = 26
            if (r0 < r1) goto L5f
            android.app.Notification r5 = r5.build()
            goto L63
        L5f:
            android.app.Notification r5 = r5.build()
        L63:
            java.lang.String r0 = "build(...)"
            D1.i.d(r5, r0)
            return r5
    }

    public static /* synthetic */ void c(kotlin.jvm.functions.Function0 r0, android.view.View r1) {
            actionButton$lambda$6$lambda$5(r0, r1)
            return
    }

    private final android.graphics.drawable.GradientDrawable circleSurface(int r3, java.lang.Integer r4) {
            r2 = this;
            android.graphics.drawable.GradientDrawable r0 = new android.graphics.drawable.GradientDrawable
            r0.<init>()
            r1 = 1
            r0.setShape(r1)
            r0.setColor(r3)
            if (r4 == 0) goto L19
            int r3 = r4.intValue()
            int r4 = r2.dp(r1)
            r0.setStroke(r4, r3)
        L19:
            return r0
    }

    public static /* synthetic */ android.graphics.drawable.GradientDrawable circleSurface$default(com.guild.glory.updated.dbs3.engine.BotService r0, int r1, java.lang.Integer r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            android.graphics.drawable.GradientDrawable r0 = r0.circleSurface(r1, r2)
            return r0
    }

    private final void createChannel() {
            r2 = this;
            java.lang.Class<android.app.NotificationManager> r0 = android.app.NotificationManager.class
            java.lang.Object r0 = r2.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            if (r0 == 0) goto L17
            Z.v.q()
            android.app.NotificationChannel r1 = Z.v.a()
            Z.v.g(r1)
            Z.v.h(r0, r1)
        L17:
            return
    }

    public static /* synthetic */ r1.C0871m d(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r1.m r0 = minimizeOverlay$lambda$40(r0)
            return r0
    }

    private final int dp(int r2) {
            r1 = this;
            float r2 = (float) r2
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r2 = r2 * r0
            int r2 = (int) r2
            return r2
    }

    public static /* synthetic */ r1.C0871m e(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r1.m r0 = showExpandedOverlay$lambda$32(r0)
            return r0
    }

    public static /* synthetic */ boolean f(com.guild.glory.updated.dbs3.engine.BotService r0, D1.q r1, D1.q r2, D1.r r3, D1.r r4, D1.p r5, android.view.View r6, android.view.View r7, kotlin.jvm.functions.Function0 r8, android.view.View r9, android.view.MotionEvent r10) {
            boolean r0 = makeDraggable$lambda$14(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static /* synthetic */ void g(kotlin.jvm.functions.Function0 r0, android.view.View r1) {
            overlayActionButton$lambda$42$lambda$41(r0, r1)
            return
    }

    private final android.widget.TextView label(java.lang.String r2, float r3, int r4, boolean r5) {
            r1 = this;
            android.widget.TextView r0 = new android.widget.TextView
            r0.<init>(r1)
            r0.setText(r2)
            r0.setTextSize(r3)
            r0.setTextColor(r4)
            if (r5 == 0) goto L18
            android.graphics.Typeface r2 = r0.getTypeface()
            r3 = 1
            r0.setTypeface(r2, r3)
        L18:
            return r0
    }

    public static /* synthetic */ android.widget.TextView label$default(com.guild.glory.updated.dbs3.engine.BotService r0, java.lang.String r1, float r2, int r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            android.widget.TextView r0 = r0.label(r1, r2, r3, r4)
            return r0
    }

    private final void makeDraggable(android.view.View r12, android.view.View r13, kotlin.jvm.functions.Function0<r1.C0871m> r14) {
            r11 = this;
            D1.q r2 = new D1.q
            r2.<init>()
            D1.q r3 = new D1.q
            r3.<init>()
            D1.r r4 = new D1.r
            r4.<init>()
            D1.r r5 = new D1.r
            r5.<init>()
            D1.p r6 = new D1.p
            r6.<init>()
            p1.c r10 = new p1.c
            r0 = r10
            r1 = r11
            r7 = r13
            r8 = r12
            r9 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r12.setOnTouchListener(r10)
            return
    }

    public static /* synthetic */ void makeDraggable$default(com.guild.glory.updated.dbs3.engine.BotService r0, android.view.View r1, android.view.View r2, kotlin.jvm.functions.Function0 r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = r1
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto La
            r3 = 0
        La:
            r0.makeDraggable(r1, r2, r3)
            return
    }

    private static final boolean makeDraggable$lambda$14(com.guild.glory.updated.dbs3.engine.BotService r3, D1.q r4, D1.q r5, D1.r r6, D1.r r7, D1.p r8, android.view.View r9, android.view.View r10, kotlin.jvm.functions.Function0 r11, android.view.View r12, android.view.MotionEvent r13) {
            android.view.WindowManager$LayoutParams r12 = r3.overlayParams
            r0 = 0
            if (r12 != 0) goto L6
            return r0
        L6:
            int r1 = r13.getActionMasked()
            r2 = 1
            if (r1 == 0) goto Ldf
            if (r1 == r2) goto Ld5
            r11 = 2
            if (r1 == r11) goto L14
            goto Lf5
        L14:
            float r11 = r13.getRawX()
            float r4 = r4.f940d
            float r11 = r11 - r4
            float r4 = r13.getRawY()
            float r5 = r5.f940d
            float r4 = r4 - r5
            float r5 = java.lang.Math.abs(r11)
            r13 = 3
            int r1 = r3.dp(r13)
            float r1 = (float) r1
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L3d
            float r5 = java.lang.Math.abs(r4)
            int r13 = r3.dp(r13)
            float r13 = (float) r13
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 <= 0) goto L3f
        L3d:
            r8.f939d = r2
        L3f:
            int r5 = r9.getWidth()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r8 = r5.intValue()
            r13 = 0
            if (r8 <= 0) goto L4f
            goto L50
        L4f:
            r5 = r13
        L50:
            if (r5 == 0) goto L57
        L52:
            int r5 = r5.intValue()
            goto L6c
        L57:
            int r5 = r12.width
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r8 = r5.intValue()
            if (r8 <= 0) goto L64
            goto L65
        L64:
            r5 = r13
        L65:
            if (r5 == 0) goto L68
            goto L52
        L68:
            int r5 = r10.getWidth()
        L6c:
            int r8 = r9.getHeight()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r1 = r8.intValue()
            if (r1 <= 0) goto L7b
            goto L7c
        L7b:
            r8 = r13
        L7c:
            if (r8 == 0) goto L83
            int r8 = r8.intValue()
            goto L9b
        L83:
            int r8 = r12.height
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r1 = r8.intValue()
            if (r1 <= 0) goto L90
            r13 = r8
        L90:
            if (r13 == 0) goto L97
            int r8 = r13.intValue()
            goto L9b
        L97:
            int r8 = r10.getHeight()
        L9b:
            android.content.res.Resources r10 = r3.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            int r10 = r10.widthPixels
            int r10 = r10 - r5
            if (r10 >= 0) goto La9
            r10 = r0
        La9:
            android.content.res.Resources r5 = r3.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            int r5 = r5.heightPixels
            int r5 = r5 - r8
            if (r5 >= 0) goto Lb7
            r5 = r0
        Lb7:
            int r6 = r6.f941d
            float r6 = (float) r6
            float r6 = r6 + r11
            int r6 = (int) r6
            int r6 = a.AbstractC0220a.u(r6, r0, r10)
            r12.x = r6
            int r6 = r7.f941d
            float r6 = (float) r6
            float r6 = r6 + r4
            int r4 = (int) r6
            int r4 = a.AbstractC0220a.u(r4, r0, r5)
            r12.y = r4
            android.view.WindowManager r3 = r3.overlayWindow     // Catch: java.lang.Throwable -> Lf5
            if (r3 == 0) goto Lf5
            r3.updateViewLayout(r9, r12)     // Catch: java.lang.Throwable -> Lf5
            goto Lf5
        Ld5:
            boolean r3 = r8.f939d
            if (r3 != 0) goto Lf5
            if (r11 == 0) goto Lf5
            r11.invoke()
            goto Lf5
        Ldf:
            float r3 = r13.getRawX()
            r4.f940d = r3
            float r3 = r13.getRawY()
            r5.f940d = r3
            int r3 = r12.x
            r6.f941d = r3
            int r3 = r12.y
            r7.f941d = r3
            r8.f939d = r0
        Lf5:
            return r2
    }

    private final void minimizeOverlay() {
            r11 = this;
            android.view.WindowManager$LayoutParams r0 = r11.overlayParams
            android.view.View r1 = r11.overlayRoot
            r11.removeOverlayView(r1)
            r1 = 0
            r11.overlayRoot = r1
            android.widget.FrameLayout r3 = new android.widget.FrameLayout
            r3.<init>(r11)
            r2 = -10193781(0xffffffffff64748b, float:-3.036691E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4 = -16118764(0xffffffffff0a0c14, float:-1.8349618E38)
            android.graphics.drawable.GradientDrawable r2 = r11.circleSurface(r4, r2)
            r3.setBackground(r2)
            r2 = 1
            r3.setClipToOutline(r2)
            r4 = 10
            int r5 = r11.dp(r4)
            float r5 = (float) r5
            r3.setElevation(r5)
            r3.setClickable(r2)
            android.widget.ImageView r5 = new android.widget.ImageView
            r5.<init>(r11)
            int r6 = com.guild.glory.updated.dbs3.R$drawable.guild_glory_logo
            r5.setImageResource(r6)
            android.widget.ImageView$ScaleType r6 = android.widget.ImageView.ScaleType.FIT_CENTER
            r5.setScaleType(r6)
            r6 = -16184560(0xffffffffff090b10, float:-1.8216168E38)
            r7 = 2
            android.graphics.drawable.GradientDrawable r1 = circleSurface$default(r11, r6, r1, r7, r1)
            r5.setBackground(r1)
            r5.setClipToOutline(r2)
            r1 = 3
            int r2 = r11.dp(r1)
            int r6 = r11.dp(r1)
            int r8 = r11.dp(r1)
            int r9 = r11.dp(r1)
            r5.setPadding(r2, r6, r8, r9)
            java.lang.String r2 = "Open Guild Glory floating panel"
            r5.setContentDescription(r2)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r6 = -1
            r2.<init>(r6, r6)
            int r8 = r11.dp(r1)
            int r9 = r11.dp(r1)
            int r10 = r11.dp(r1)
            int r1 = r11.dp(r1)
            r2.setMargins(r8, r9, r10, r1)
            r3.addView(r5, r2)
            android.view.View r1 = new android.view.View
            r1.<init>(r11)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r5 = -13249638(0xffffffffff35d39a, float:-2.4168897E38)
            android.graphics.drawable.GradientDrawable r2 = r11.circleSurface(r5, r2)
            r1.setBackground(r2)
            int r2 = r11.dp(r7)
            float r2 = (float) r2
            r1.setElevation(r2)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            int r5 = r11.dp(r4)
            int r4 = r11.dp(r4)
            r6 = 8388693(0x800055, float:1.1755063E-38)
            r2.<init>(r5, r4, r6)
            int r4 = r11.dp(r7)
            int r5 = r11.dp(r7)
            r6 = 0
            r2.setMargins(r6, r6, r4, r5)
            r3.addView(r1, r2)
            r11.bubbleRoot = r3
            android.content.res.Resources r1 = r11.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.widthPixels
            r2 = 56
            int r4 = r11.dp(r2)
            int r1 = r1 - r4
            if (r1 >= 0) goto Ld3
            r1 = r6
        Ld3:
            android.content.res.Resources r4 = r11.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.heightPixels
            int r5 = r11.dp(r2)
            int r4 = r4 - r5
            r5 = 48
            int r5 = r11.dp(r5)
            int r4 = r4 - r5
            if (r4 >= 0) goto Lec
            r4 = r6
        Lec:
            int r5 = r11.dp(r2)
            int r2 = r11.dp(r2)
            if (r0 == 0) goto Lf9
            int r7 = r0.x
            goto Lfa
        Lf9:
            r7 = r1
        Lfa:
            int r1 = a.AbstractC0220a.u(r7, r6, r1)
            if (r0 == 0) goto L103
            int r0 = r0.y
            goto L104
        L103:
            r0 = r4
        L104:
            int r0 = a.AbstractC0220a.u(r0, r6, r4)
            android.view.WindowManager$LayoutParams r0 = r11.windowParams(r5, r2, r1, r0)
            r11.overlayParams = r0
            android.view.WindowManager r1 = r11.overlayWindow
            if (r1 == 0) goto L115
            r1.addView(r3, r0)
        L115:
            p1.e r5 = new p1.e
            r0 = 2
            r5.<init>(r11, r0)
            r7 = 0
            r4 = 0
            r6 = 2
            r2 = r11
            makeDraggable$default(r2, r3, r4, r5, r6, r7)
            return
    }

    private static final r1.C0871m minimizeOverlay$lambda$40(com.guild.glory.updated.dbs3.engine.BotService r3) {
            android.view.WindowManager$LayoutParams r0 = r3.overlayParams
            android.view.View r1 = r3.bubbleRoot
            r3.removeOverlayView(r1)
            r1 = 0
            r3.bubbleRoot = r1
            if (r0 == 0) goto L13
            int r2 = r0.x
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L14
        L13:
            r2 = r1
        L14:
            if (r0 == 0) goto L1c
            int r0 = r0.y
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L1c:
            r3.showExpandedOverlay(r2, r1)
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }

    private final android.widget.TextView overlayActionButton(java.lang.String r10, int r11, int r12, kotlin.jvm.functions.Function0<r1.C0871m> r13) {
            r9 = this;
            r0 = 1090519040(0x41000000, float:8.0)
            r1 = 1
            android.widget.TextView r10 = r9.label(r10, r0, r11, r1)
            r11 = 17
            r10.setGravity(r11)
            r11 = 9
            int r0 = r9.dp(r11)
            r1 = 7
            int r2 = r9.dp(r1)
            int r11 = r9.dp(r11)
            int r1 = r9.dp(r1)
            r10.setPadding(r0, r2, r11, r1)
            r5 = 8
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            r4 = r12
            android.graphics.drawable.GradientDrawable r11 = surface$default(r3, r4, r5, r6, r7, r8)
            r10.setBackground(r11)
            p1.d r11 = new p1.d
            r12 = 0
            r11.<init>(r13, r12)
            r10.setOnClickListener(r11)
            return r10
    }

    private static final void overlayActionButton$lambda$42$lambda$41(kotlin.jvm.functions.Function0 r0, android.view.View r1) {
            r0.invoke()
            return
    }

    private final void refreshOverlay() {
            r2 = this;
            android.view.View r0 = r2.overlayRoot
            if (r0 != 0) goto L8
            android.view.View r0 = r2.bubbleRoot
            if (r0 == 0) goto L16
        L8:
            android.os.Handler r0 = r2.overlayHandler
            java.lang.Runnable r1 = r2.overlayPoll
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r2.overlayHandler
            java.lang.Runnable r1 = r2.overlayPoll
            r0.post(r1)
        L16:
            return
    }

    private final void removeOverlay() {
            r2 = this;
            android.os.Handler r0 = r2.overlayHandler
            java.lang.Runnable r1 = r2.overlayPoll
            r0.removeCallbacks(r1)
            android.view.View r0 = r2.overlayRoot
            r2.removeOverlayView(r0)
            android.view.View r0 = r2.bubbleRoot
            r2.removeOverlayView(r0)
            r0 = 0
            r2.overlayRoot = r0
            r2.bubbleRoot = r0
            r2.overlayParams = r0
            r2.overlayMatches = r0
            r2.overlayOnline = r0
            r2.overlayUptime = r0
            r2.overlayLog = r0
            r2.overlayStatus = r0
            return
    }

    private final void removeOverlayView(android.view.View r2) {
            r1 = this;
            if (r2 == 0) goto L9
            android.view.WindowManager r0 = r1.overlayWindow     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto L9
            r0.removeView(r2)     // Catch: java.lang.Throwable -> L9
        L9:
            return
    }

    private final void requestGracefulStop() {
            r3 = this;
            boolean r0 = r3.stopRequested
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r3.stopRequested = r0
            p1.F r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            android.content.Context r1 = r3.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            D1.i.d(r1, r2)
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r0.a(r1)
            r0.gracefulStop()
            p1.u r0 = p1.C0721u.f6070f
            if (r0 == 0) goto L21
            r0.d()
        L21:
            java.lang.String r0 = "Finishing live matches before stop…"
            com.guild.glory.updated.dbs3.engine.BotService.statsLine = r0
            r3.updateNotification()
            android.os.Handler r0 = r3.overlayHandler
            java.lang.Runnable r1 = r3.stopWatch
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r3.overlayHandler
            java.lang.Runnable r1 = r3.stopWatch
            r0.post(r1)
            return
    }

    private final void restartFromOverlay() {
            r3 = this;
            java.lang.String r0 = r3.activeGuildId
            boolean r0 = L1.g.v0(r0)
            if (r0 == 0) goto L9
            return
        L9:
            p1.F r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            android.content.Context r1 = r3.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            D1.i.d(r1, r2)
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r0.a(r1)
            r1 = 1
            r2 = 0
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.start$default(r0, r2, r1, r2)
            long r0 = java.lang.System.currentTimeMillis()
            r3.overlayStartedAt = r0
            r3.refreshOverlay()
            return
    }

    private final void scheduleAccessCheck() {
            r4 = this;
            android.os.Handler r0 = r4.accessHandler
            java.lang.Runnable r1 = r4.accessTask
            r2 = 300000(0x493e0, double:1.482197E-318)
            r0.postDelayed(r1, r2)
            return
    }

    private final void showExpandedOverlay(java.lang.Integer r21, java.lang.Integer r22) {
            r20 = this;
            r7 = r20
            boolean r0 = android.provider.Settings.canDrawOverlays(r20)
            if (r0 == 0) goto L2fc
            android.view.View r0 = r7.overlayRoot
            if (r0 == 0) goto Le
            goto L2fc
        Le:
            android.content.res.Resources r0 = r20.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r8 = r0.widthPixels
            r0 = 328(0x148, float:4.6E-43)
            int r0 = r7.dp(r0)
            r9 = 16
            int r1 = r7.dp(r9)
            int r1 = r8 - r1
            r10 = 180(0xb4, float:2.52E-43)
            int r2 = r7.dp(r10)
            if (r1 >= r2) goto L2f
            r1 = r2
        L2f:
            int r11 = java.lang.Math.min(r0, r1)
            android.widget.LinearLayout r12 = new android.widget.LinearLayout
            r12.<init>(r7)
            r13 = 1
            r12.setOrientation(r13)
            r0 = 12
            int r1 = r7.dp(r0)
            r2 = 10
            int r3 = r7.dp(r2)
            int r0 = r7.dp(r0)
            int r2 = r7.dp(r2)
            r12.setPadding(r1, r3, r0, r2)
            r0 = -14011064(0xffffffffff2a3548, float:-2.2624541E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = -15723231(0xffffffffff101521, float:-1.9151854E38)
            android.graphics.drawable.GradientDrawable r0 = r7.surface(r1, r9, r0)
            r12.setBackground(r0)
            r0 = 14
            int r0 = r7.dp(r0)
            float r0 = (float) r0
            r12.setElevation(r0)
            android.widget.LinearLayout r14 = new android.widget.LinearLayout
            r14.<init>(r7)
            r15 = 0
            r14.setOrientation(r15)
            r14.setGravity(r9)
            android.widget.ImageView r0 = new android.widget.ImageView
            r0.<init>(r7)
            int r1 = com.guild.glory.updated.dbs3.R$drawable.guild_glory_logo
            r0.setImageResource(r1)
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER
            r0.setScaleType(r1)
            r1 = -12958117(0xffffffffff3a465b, float:-2.4760171E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = -16184560(0xffffffffff090b10, float:-1.8216168E38)
            android.graphics.drawable.GradientDrawable r1 = r7.circleSurface(r2, r1)
            r0.setBackground(r1)
            r0.setClipToOutline(r13)
            r6 = 2
            int r1 = r7.dp(r6)
            int r2 = r7.dp(r6)
            int r3 = r7.dp(r6)
            int r4 = r7.dp(r6)
            r0.setPadding(r1, r2, r3, r4)
            java.lang.String r1 = "Guild Glory logo"
            r0.setContentDescription(r1)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r5 = 34
            int r2 = r7.dp(r5)
            int r3 = r7.dp(r5)
            r1.<init>(r2, r3)
            r14.addView(r0, r1)
            android.widget.LinearLayout r4 = new android.widget.LinearLayout
            r4.<init>(r7)
            r4.setOrientation(r13)
            r0 = 9
            int r0 = r7.dp(r0)
            r4.setPadding(r0, r15, r15, r15)
            java.lang.String r0 = "Guild Glory Pro Max"
            r1 = 1094713344(0x41400000, float:12.0)
            r3 = -1
            android.widget.TextView r0 = r7.label(r0, r1, r3, r13)
            r4.addView(r0)
            r16 = -12003945(0xffffffffff48d597, float:-2.6695462E38)
            r17 = 0
            java.lang.String r1 = "● Engine running"
            r2 = 1091567616(0x41100000, float:9.0)
            r18 = 8
            r19 = 0
            r0 = r20
            r10 = r3
            r3 = r16
            r9 = r4
            r4 = r17
            r5 = r18
            r6 = r19
            android.widget.TextView r0 = label$default(r0, r1, r2, r3, r4, r5, r6)
            r7.overlayStatus = r0
            r9.addView(r0)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r6 = -2
            r5 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r15, r6, r5)
            r14.addView(r9, r0)
            r0 = -6509888(0xffffffffff9caac0, float:NaN)
            java.lang.String r1 = "⠿"
            r2 = 1101004800(0x41a00000, float:20.0)
            android.widget.TextView r0 = r7.label(r1, r2, r0, r13)
            r9 = 17
            r0.setGravity(r9)
            r4 = 8
            int r1 = r7.dp(r4)
            r0.setPadding(r1, r15, r15, r15)
            r14.addView(r0)
            r12.addView(r14)
            r17 = 0
            r3 = 0
            r18 = 4
            r0 = r20
            r1 = r14
            r2 = r12
            r14 = r4
            r4 = r18
            r5 = r17
            makeDraggable$default(r0, r1, r2, r3, r4, r5)
            r3 = -4800304(0xffffffffffb6c0d0, float:NaN)
            r4 = 0
            java.lang.String r1 = "●  Waiting for live logs…"
            r2 = 1091567616(0x41100000, float:9.0)
            r5 = 8
            r6 = r17
            android.widget.TextView r6 = label$default(r0, r1, r2, r3, r4, r5, r6)
            r6.setSingleLine(r13)
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r6.setEllipsize(r0)
            int r0 = r7.dp(r14)
            r5 = 7
            int r1 = r7.dp(r5)
            int r2 = r7.dp(r14)
            int r3 = r7.dp(r5)
            r6.setPadding(r0, r1, r2, r3)
            r2 = 8
            r3 = 0
            r1 = -15262165(0xffffffffff171e2b, float:-2.0087007E38)
            r4 = 4
            r0 = r20
            r13 = r5
            r5 = r17
            android.graphics.drawable.GradientDrawable r0 = surface$default(r0, r1, r2, r3, r4, r5)
            r6.setBackground(r0)
            r7.overlayLog = r6
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r1 = 28
            int r1 = r7.dp(r1)
            r0.<init>(r10, r1)
            int r1 = r7.dp(r14)
            int r2 = r7.dp(r13)
            r0.setMargins(r15, r1, r15, r2)
            r12.addView(r6, r0)
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            r0.<init>(r7)
            r0.setOrientation(r15)
            r0.setGravity(r9)
            java.lang.String r1 = "0\nMatches done"
            r2 = 1091567616(0x41100000, float:9.0)
            r3 = -1577740(0xffffffffffe7ecf4, float:NaN)
            r4 = 1
            android.widget.TextView r5 = r7.label(r1, r2, r3, r4)
            r7.overlayMatches = r5
            java.lang.String r5 = "0/0\nOnline"
            android.widget.TextView r6 = r7.label(r5, r2, r3, r4)
            r7.overlayOnline = r6
            java.lang.String r6 = "00:00\nUptime"
            android.widget.TextView r2 = r7.label(r6, r2, r3, r4)
            r7.overlayUptime = r2
            android.widget.TextView r2 = r7.overlayMatches
            D1.i.b(r2)
            android.widget.TextView r3 = r7.overlayOnline
            D1.i.b(r3)
            android.widget.TextView r4 = r7.overlayUptime
            D1.i.b(r4)
            android.widget.LinearLayout r1 = showExpandedOverlay$metric(r7, r1)
            r1.removeAllViews()
            r1.addView(r2)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r9 = 34
            int r13 = r7.dp(r9)
            r10 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r15, r13, r10)
            r13 = 4
            int r14 = r7.dp(r13)
            r2.setMargins(r15, r15, r14, r15)
            r0.addView(r1, r2)
            android.widget.LinearLayout r1 = showExpandedOverlay$metric(r7, r5)
            r1.removeAllViews()
            r1.addView(r3)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            int r3 = r7.dp(r9)
            r2.<init>(r15, r3, r10)
            r3 = 2
            int r5 = r7.dp(r3)
            int r3 = r7.dp(r3)
            r2.setMargins(r5, r15, r3, r15)
            r0.addView(r1, r2)
            android.widget.LinearLayout r1 = showExpandedOverlay$metric(r7, r6)
            r1.removeAllViews()
            r1.addView(r4)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            int r3 = r7.dp(r9)
            r2.<init>(r15, r3, r10)
            int r3 = r7.dp(r13)
            r2.setMargins(r3, r15, r15, r15)
            r0.addView(r1, r2)
            r12.addView(r0)
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            r0.<init>(r7)
            r0.setOrientation(r15)
            r1 = 16
            r0.setGravity(r1)
            r1 = 8
            int r1 = r7.dp(r1)
            r0.setPadding(r15, r1, r15, r15)
            r1 = -12003945(0xffffffffff48d597, float:-2.6695462E38)
            java.lang.String r2 = "● LIVE"
            r3 = 1090519040(0x41000000, float:8.0)
            r4 = 1
            android.widget.TextView r1 = r7.label(r2, r3, r1, r4)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r15, r3, r10)
            r0.addView(r1, r2)
            p1.e r1 = new p1.e
            r2 = 0
            r1.<init>(r7, r2)
            r2 = -1774861(0xffffffffffe4eaf3, float:NaN)
            r4 = -14669254(0xffffffffff202a3a, float:-2.1289573E38)
            java.lang.String r5 = "MINIMIZE"
            android.widget.TextView r1 = r7.overlayActionButton(r5, r2, r4, r1)
            r0.addView(r1)
            p1.e r1 = new p1.e
            r2 = 1
            r1.<init>(r7, r2)
            java.lang.String r2 = "STOP"
            r4 = -4702128(0xffffffffffb84050, float:NaN)
            r5 = -1
            android.widget.TextView r1 = r7.overlayActionButton(r2, r5, r4, r1)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r2.<init>(r3, r3)
            r4 = 6
            int r4 = r7.dp(r4)
            r2.setMargins(r4, r15, r15, r15)
            r0.addView(r1, r2)
            r12.addView(r0)
            java.lang.String r0 = "window"
            java.lang.Object r0 = r7.getSystemService(r0)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.WindowManager"
            D1.i.c(r0, r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            r7.overlayWindow = r0
            r7.overlayRoot = r12
            int r0 = r8 - r11
            if (r0 >= 0) goto L2b1
            r0 = r15
        L2b1:
            android.content.res.Resources r1 = r20.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.heightPixels
            r2 = 180(0xb4, float:2.52E-43)
            int r2 = r7.dp(r2)
            int r2 = r1 - r2
            if (r2 >= 0) goto L2c6
            r2 = r15
        L2c6:
            if (r22 == 0) goto L2cd
            int r4 = r22.intValue()
            goto L2d3
        L2cd:
            float r4 = (float) r1
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            float r4 = r4 * r5
            int r4 = (int) r4
        L2d3:
            int r2 = a.AbstractC0220a.u(r4, r15, r2)
            if (r21 == 0) goto L2de
            int r4 = r21.intValue()
            goto L2e0
        L2de:
            int r4 = r0 / 2
        L2e0:
            int r0 = a.AbstractC0220a.u(r4, r15, r0)
            android.view.WindowManager$LayoutParams r0 = r7.windowParams(r11, r3, r0, r2)
            r7.overlayParams = r0
            android.view.WindowManager r2 = r7.overlayWindow
            if (r2 == 0) goto L2f1
            r2.addView(r12, r0)
        L2f1:
            p1.f r0 = new p1.f
            r0.<init>(r7, r12, r8, r1)
            r12.post(r0)
            r20.refreshOverlay()
        L2fc:
            return
    }

    public static /* synthetic */ void showExpandedOverlay$default(com.guild.glory.updated.dbs3.engine.BotService r1, java.lang.Integer r2, java.lang.Integer r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.showExpandedOverlay(r2, r3)
            return
    }

    private static final r1.C0871m showExpandedOverlay$lambda$31(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r0.minimizeOverlay()
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }

    private static final r1.C0871m showExpandedOverlay$lambda$32(com.guild.glory.updated.dbs3.engine.BotService r0) {
            r0.stopFromOverlay()
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }

    private static final void showExpandedOverlay$lambda$34(com.guild.glory.updated.dbs3.engine.BotService r4, android.widget.LinearLayout r5, int r6, int r7) {
            android.view.WindowManager$LayoutParams r0 = r4.overlayParams
            if (r0 == 0) goto L38
            android.view.View r1 = r4.overlayRoot
            if (r1 != r5) goto L38
            int r1 = r0.x
            int r2 = r5.getWidth()
            int r6 = r6 - r2
            r2 = 0
            if (r6 >= 0) goto L13
            r6 = r2
        L13:
            int r6 = a.AbstractC0220a.u(r1, r2, r6)
            int r1 = r0.y
            int r3 = r5.getHeight()
            int r7 = r7 - r3
            if (r7 >= 0) goto L21
            r7 = r2
        L21:
            int r7 = a.AbstractC0220a.u(r1, r2, r7)
            int r1 = r0.x
            if (r6 != r1) goto L2d
            int r1 = r0.y
            if (r7 == r1) goto L38
        L2d:
            r0.x = r6
            r0.y = r7
            android.view.WindowManager r4 = r4.overlayWindow     // Catch: java.lang.Throwable -> L38
            if (r4 == 0) goto L38
            r4.updateViewLayout(r5, r0)     // Catch: java.lang.Throwable -> L38
        L38:
            return
    }

    private static final android.widget.LinearLayout showExpandedOverlay$metric(com.guild.glory.updated.dbs3.engine.BotService r6, java.lang.String r7) {
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            r0.<init>(r6)
            r1 = 1
            r0.setOrientation(r1)
            r2 = 17
            r0.setGravity(r2)
            r2 = -14208441(0xffffffffff273247, float:-2.2224213E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = -15262165(0xffffffffff171e2b, float:-2.0087007E38)
            r4 = 9
            android.graphics.drawable.GradientDrawable r2 = r6.surface(r3, r4, r2)
            r0.setBackground(r2)
            r2 = 5
            int r3 = r6.dp(r2)
            int r4 = r6.dp(r2)
            int r5 = r6.dp(r2)
            int r2 = r6.dp(r2)
            r0.setPadding(r3, r4, r5, r2)
            r2 = 1091567616(0x41100000, float:9.0)
            r3 = -1577740(0xffffffffffe7ecf4, float:NaN)
            android.widget.TextView r7 = r6.label(r7, r2, r3, r1)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = 34
            int r6 = r6.dp(r2)
            r2 = -1
            r1.<init>(r2, r6)
            r0.addView(r7, r1)
            return r0
    }

    private final void stopFromOverlay() {
            r0 = this;
            r0.requestGracefulStop()
            return
    }

    private final android.graphics.drawable.GradientDrawable surface(int r2, int r3, java.lang.Integer r4) {
            r1 = this;
            android.graphics.drawable.GradientDrawable r0 = new android.graphics.drawable.GradientDrawable
            r0.<init>()
            r0.setColor(r2)
            int r2 = r1.dp(r3)
            float r2 = (float) r2
            r0.setCornerRadius(r2)
            if (r4 == 0) goto L1e
            int r2 = r4.intValue()
            r3 = 1
            int r3 = r1.dp(r3)
            r0.setStroke(r3, r2)
        L1e:
            return r0
    }

    public static /* synthetic */ android.graphics.drawable.GradientDrawable surface$default(com.guild.glory.updated.dbs3.engine.BotService r0, int r1, int r2, java.lang.Integer r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            android.graphics.drawable.GradientDrawable r0 = r0.surface(r1, r2, r3)
            return r0
    }

    private final android.view.WindowManager.LayoutParams windowParams(int r8, int r9, int r10, int r11) {
            r7 = this;
            android.view.WindowManager$LayoutParams r6 = new android.view.WindowManager$LayoutParams
            r4 = 8
            r5 = -3
            r3 = 2038(0x7f6, float:2.856E-42)
            r0 = r6
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = 8388659(0x800033, float:1.1755015E-38)
            r6.gravity = r8
            r6.x = r10
            r6.y = r11
            return r6
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.app.Service
    public void onCreate() {
            r4 = this;
            super.onCreate()
            r0 = 1
            com.guild.glory.updated.dbs3.engine.BotService.running = r0
            r4.createChannel()
            java.lang.String r0 = "Initializing…"
            android.app.Notification r0 = r4.buildNotification(r0)
            r1 = 1001(0x3e9, float:1.403E-42)
            r4.startForeground(r1, r0)
            boolean r0 = p1.AbstractC0718r.g()
            if (r0 == 0) goto L33
            boolean r0 = p1.AbstractC0718r.j()
            if (r0 != 0) goto L21
            goto L33
        L21:
            android.os.Handler r0 = r4.guardHandler
            java.lang.Runnable r1 = r4.guardTask
            r0.post(r1)
            android.os.Handler r0 = r4.accessHandler
            java.lang.Runnable r1 = r4.accessTask
            r2 = 300000(0x493e0, double:1.482197E-318)
            r0.postDelayed(r1, r2)
            return
        L33:
            p1.F r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            r0.getClass()
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.access$getInstance$cp()
            if (r0 == 0) goto L41
            r0.forceStop()
        L41:
            p1.u r0 = p1.C0721u.f6070f
            if (r0 == 0) goto L48
            r0.d()
        L48:
            r4.stopSelf()
            return
    }

    @Override // android.app.Service
    public void onDestroy() {
            r2 = this;
            android.os.Handler r0 = r2.guardHandler
            java.lang.Runnable r1 = r2.guardTask
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r2.accessHandler
            java.lang.Runnable r1 = r2.accessTask
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r2.overlayHandler
            java.lang.Runnable r1 = r2.overlayPoll
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r2.overlayHandler
            java.lang.Runnable r1 = r2.stopWatch
            r0.removeCallbacks(r1)
            r0 = 0
            r2.stopRequested = r0
            java.util.concurrent.ExecutorService r1 = r2.accessExecutor
            r1.shutdownNow()
            java.util.concurrent.ExecutorService r1 = r2.overlayExecutor
            r1.shutdownNow()
            r2.removeOverlay()
            com.guild.glory.updated.dbs3.engine.BotService.running = r0
            p1.F r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            r0.getClass()
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.access$getInstance$cp()
            if (r0 == 0) goto L3c
            r0.forceStop()
        L3c:
            p1.u r0 = p1.C0721u.f6070f
            if (r0 == 0) goto L43
            r0.d()
        L43:
            super.onDestroy()
            return
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent r3, int r4, int r5) {
            r2 = this;
            boolean r4 = p1.AbstractC0718r.g()
            if (r4 == 0) goto L85
            boolean r4 = p1.AbstractC0718r.j()
            if (r4 != 0) goto Le
            goto L85
        Le:
            r4 = 0
            if (r3 == 0) goto L16
            java.lang.String r5 = r3.getAction()
            goto L17
        L16:
            r5 = r4
        L17:
            if (r5 == 0) goto L83
            int r0 = r5.hashCode()
            r1 = -1613398057(0xffffffff9fd57fd7, float:-9.04205E-20)
            if (r0 == r1) goto L74
            r1 = -764558242(0xffffffffd26dc45e, float:-2.5530044E11)
            if (r0 == r1) goto L3a
            r3 = 1914999910(0x72249466, float:3.2598364E30)
            if (r0 == r3) goto L2d
            goto L83
        L2d:
            java.lang.String r3 = "com.devlopby.sureshv4.action.STOP"
            boolean r3 = r5.equals(r3)
            if (r3 != 0) goto L36
            goto L83
        L36:
            r2.requestGracefulStop()
            goto L83
        L3a:
            java.lang.String r0 = "com.devlopby.sureshv4.action.START"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L83
            java.lang.String r5 = "guild_id"
            java.lang.String r5 = r3.getStringExtra(r5)
            java.lang.String r0 = ""
            if (r5 != 0) goto L4d
            r5 = r0
        L4d:
            r2.activeGuildId = r5
            java.lang.String r5 = "region"
            java.lang.String r3 = r3.getStringExtra(r5)
            if (r3 != 0) goto L58
            goto L59
        L58:
            r0 = r3
        L59:
            boolean r3 = L1.g.v0(r0)
            if (r3 == 0) goto L61
            java.lang.String r0 = "IND"
        L61:
            r2.activeRegion = r0
            r3 = 0
            r2.stopRequested = r3
            long r0 = java.lang.System.currentTimeMillis()
            r2.overlayStartedAt = r0
            r3 = 3
            showExpandedOverlay$default(r2, r4, r4, r3, r4)
            r2.updateNotification()
            goto L83
        L74:
            java.lang.String r3 = "com.devlopby.sureshv4.action.REFRESH"
            boolean r3 = r5.equals(r3)
            if (r3 != 0) goto L7d
            goto L83
        L7d:
            r2.updateNotification()
            r2.refreshOverlay()
        L83:
            r3 = 1
            return r3
        L85:
            p1.F r3 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            r3.getClass()
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r3 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.access$getInstance$cp()
            if (r3 == 0) goto L93
            r3.forceStop()
        L93:
            p1.u r3 = p1.C0721u.f6070f
            if (r3 == 0) goto L9a
            r3.d()
        L9a:
            r2.removeOverlay()
            r2.stopSelf()
            r3 = 2
            return r3
    }

    public final void updateNotification() {
            r3 = this;
            java.lang.Class<android.app.NotificationManager> r0 = android.app.NotificationManager.class
            java.lang.Object r0 = r3.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            if (r0 == 0) goto L15
            java.lang.String r1 = com.guild.glory.updated.dbs3.engine.BotService.statsLine
            android.app.Notification r1 = r3.buildNotification(r1)
            r2 = 1001(0x3e9, float:1.403E-42)
            r0.notify(r2, r1)
        L15:
            return
    }
}
