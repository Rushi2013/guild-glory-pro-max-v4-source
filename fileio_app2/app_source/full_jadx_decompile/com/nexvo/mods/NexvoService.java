package com.nexvo.mods;
/* compiled from: NexvoService.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010\u0017\u001a\u00020\rH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\rH\u0002J\b\u0010\u001b\u001a\u00020\rH\u0002J\b\u0010\u001c\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/nexvo/mods/NexvoService;", "Landroid/app/Service;", "<init>", "()V", "wm", "Landroid/view/WindowManager;", "bubble", "Landroid/view/View;", "job", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onBind", "Landroid/os/IBinder;", "onDestroy", "createChannel", "buildNotification", "Landroid/app/Notification;", "showBubble", "removeBubble", "startWatchdog", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class NexvoService extends android.app.Service {
    public static final int $stable = 8;
    private android.view.View bubble;
    private kotlinx.coroutines.Job job;
    private final kotlinx.coroutines.CoroutineScope scope;
    private android.view.WindowManager wm;

    /* renamed from: $r8$lambda$J366aACFaZLk-f84Zev71nnm1iI  reason: not valid java name */
    public static /* synthetic */ boolean m6617$r8$lambda$J366aACFaZLkf84Zev71nnm1iI(kotlin.jvm.internal.Ref.FloatRef r0, kotlin.jvm.internal.Ref.FloatRef r1, kotlin.jvm.internal.Ref.IntRef r2, android.view.WindowManager.LayoutParams r3, kotlin.jvm.internal.Ref.IntRef r4, kotlin.jvm.internal.Ref.BooleanRef r5, float r6, android.view.WindowManager r7, android.widget.FrameLayout r8, com.nexvo.mods.NexvoService r9, android.view.View r10, android.view.MotionEvent r11) {
            boolean r0 = showBubble$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    static {
            return
    }

    public NexvoService() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 1
            kotlinx.coroutines.CompletableJob r0 = kotlinx.coroutines.SupervisorKt.SupervisorJob$default(r0, r1, r0)
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlin.coroutines.CoroutineContext r0 = r0.plus(r1)
            kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r2.scope = r0
            return
    }

    private final android.app.Notification buildNotification() {
            r4 = this;
            r0 = r4
            android.content.Context r0 = (android.content.Context) r0
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.nexvo.mods.MainActivity> r2 = com.nexvo.mods.MainActivity.class
            r1.<init>(r0, r2)
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            android.content.Intent r1 = r1.addFlags(r2)
            r2 = 0
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r1 = android.app.PendingIntent.getActivity(r0, r2, r1, r3)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r2 < r3) goto L25
            android.app.Notification$Builder r2 = new android.app.Notification$Builder
            java.lang.String r3 = "nexvo_service"
            r2.<init>(r0, r3)
            goto L2a
        L25:
            android.app.Notification$Builder r2 = new android.app.Notification$Builder
            r2.<init>(r0)
        L2a:
            java.lang.String r0 = "NEXVO MODS"
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            android.app.Notification$Builder r0 = r2.setContentTitle(r0)
            java.lang.String r2 = "NEXVO MODS चालू है · tap करके खोलो"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            android.app.Notification$Builder r0 = r0.setContentText(r2)
            r2 = 2130968598(0x7f040016, float:1.7545854E38)
            android.app.Notification$Builder r0 = r0.setSmallIcon(r2)
            android.app.Notification$Builder r0 = r0.setContentIntent(r1)
            r1 = 1
            android.app.Notification$Builder r0 = r0.setOngoing(r1)
            android.app.Notification r0 = r0.build()
            java.lang.String r1 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    private final void createChannel() {
            r5 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L2b
            java.lang.String r0 = "notification"
            java.lang.Object r0 = r5.getSystemService(r0)
            java.lang.String r1 = "null cannot be cast to non-null type android.app.NotificationManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            android.app.NotificationChannel r1 = new android.app.NotificationChannel
            java.lang.String r2 = "NEXVO MODS"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 2
            java.lang.String r4 = "nexvo_service"
            r1.<init>(r4, r2, r3)
            java.lang.String r2 = "NEXVO MODS engine service"
            r1.setDescription(r2)
            r2 = 0
            r1.setShowBadge(r2)
            r0.createNotificationChannel(r1)
        L2b:
            return
    }

    private final void removeBubble() {
            r2 = this;
            android.view.View r0 = r2.bubble
            if (r0 != 0) goto L5
            return
        L5:
            android.view.WindowManager r1 = r2.wm     // Catch: java.lang.Exception -> Lc
            if (r1 == 0) goto Lc
            r1.removeView(r0)     // Catch: java.lang.Exception -> Lc
        Lc:
            r0 = 0
            r2.bubble = r0
            return
    }

    private final void showBubble() {
            r15 = this;
            android.view.View r0 = r15.bubble
            if (r0 == 0) goto L5
            return
        L5:
            r0 = r15
            android.content.Context r0 = (android.content.Context) r0
            boolean r0 = android.provider.Settings.canDrawOverlays(r0)
            if (r0 != 0) goto Lf
            return
        Lf:
            java.lang.String r0 = "window"
            java.lang.Object r0 = r15.getSystemService(r0)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            r15.wm = r0
            android.content.res.Resources r1 = r15.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r9 = r1.density
            r1 = 56
            float r1 = (float) r1
            float r1 = r1 * r9
            int r4 = (int) r1
            android.widget.ImageView r1 = new android.widget.ImageView
            r2 = r15
            android.content.Context r2 = (android.content.Context) r2
            r1.<init>(r2)
            int r3 = com.nexvo.mods.R.drawable.nexvo_bubble
            r1.setImageResource(r3)
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.CENTER_CROP
            r1.setScaleType(r3)
            r3 = 0
            r1.setBackgroundColor(r3)
            android.widget.FrameLayout r13 = new android.widget.FrameLayout
            r13.<init>(r2)
            android.view.View r1 = (android.view.View) r1
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r2.<init>(r4, r4)
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r13.addView(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L5d
            r1 = 2038(0x7f6, float:2.856E-42)
            goto L5f
        L5d:
            r1 = 2002(0x7d2, float:2.805E-42)
        L5f:
            r5 = r1
            android.view.WindowManager$LayoutParams r1 = new android.view.WindowManager$LayoutParams
            r6 = 520(0x208, float:7.29E-43)
            r7 = -3
            r2 = r1
            r3 = r4
            r2.<init>(r3, r4, r5, r6, r7)
            r2 = 8388659(0x800033, float:1.1755015E-38)
            r1.gravity = r2
            r2 = 8
            float r2 = (float) r2
            float r2 = r2 * r9
            int r2 = (int) r2
            r1.x = r2
            r2 = 260(0x104, float:3.64E-43)
            float r2 = (float) r2
            float r2 = r2 * r9
            int r2 = (int) r2
            r1.y = r2
            kotlin.jvm.internal.Ref$FloatRef r3 = new kotlin.jvm.internal.Ref$FloatRef
            r3.<init>()
            kotlin.jvm.internal.Ref$FloatRef r4 = new kotlin.jvm.internal.Ref$FloatRef
            r4.<init>()
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            com.nexvo.mods.NexvoService$$ExternalSyntheticLambda0 r14 = new com.nexvo.mods.NexvoService$$ExternalSyntheticLambda0
            r2 = r14
            r6 = r1
            r10 = r0
            r11 = r13
            r12 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.setOnTouchListener(r14)
            android.view.View r13 = (android.view.View) r13
            android.view.ViewGroup$LayoutParams r1 = (android.view.ViewGroup.LayoutParams) r1
            r0.addView(r13, r1)
            r15.bubble = r13
            return
    }

    private static final boolean showBubble$lambda$0(kotlin.jvm.internal.Ref.FloatRef r2, kotlin.jvm.internal.Ref.FloatRef r3, kotlin.jvm.internal.Ref.IntRef r4, android.view.WindowManager.LayoutParams r5, kotlin.jvm.internal.Ref.IntRef r6, kotlin.jvm.internal.Ref.BooleanRef r7, float r8, android.view.WindowManager r9, android.widget.FrameLayout r10, com.nexvo.mods.NexvoService r11, android.view.View r12, android.view.MotionEvent r13) {
            int r12 = r13.getAction()
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L51
            if (r12 == r1) goto L46
            r11 = 2
            if (r12 == r11) goto Le
            goto L68
        Le:
            float r11 = r13.getRawX()
            float r2 = r2.element
            float r11 = r11 - r2
            float r2 = r13.getRawY()
            float r3 = r3.element
            float r2 = r2 - r3
            float r3 = java.lang.Math.abs(r11)
            r12 = 12
            float r12 = (float) r12
            float r12 = r12 * r8
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 > 0) goto L30
            float r3 = java.lang.Math.abs(r2)
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 <= 0) goto L32
        L30:
            r7.element = r1
        L32:
            int r3 = r4.element
            int r4 = (int) r11
            int r3 = r3 + r4
            r5.x = r3
            int r3 = r6.element
            int r2 = (int) r2
            int r3 = r3 + r2
            r5.y = r3
            android.view.View r10 = (android.view.View) r10     // Catch: java.lang.Exception -> L67
            android.view.ViewGroup$LayoutParams r5 = (android.view.ViewGroup.LayoutParams) r5     // Catch: java.lang.Exception -> L67
            r9.updateViewLayout(r10, r5)     // Catch: java.lang.Exception -> L67
            goto L67
        L46:
            boolean r2 = r7.element
            if (r2 != 0) goto L67
            r2 = r11
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Exception -> L67
            com.nexvo.mods.MiniTerm.toggle(r2)     // Catch: java.lang.Exception -> L67
            goto L67
        L51:
            float r8 = r13.getRawX()
            r2.element = r8
            float r2 = r13.getRawY()
            r3.element = r2
            int r2 = r5.x
            r4.element = r2
            int r2 = r5.y
            r6.element = r2
            r7.element = r0
        L67:
            r0 = r1
        L68:
            return r0
    }

    private final void startWatchdog() {
            r8 = this;
            kotlinx.coroutines.Job r0 = r8.job
            if (r0 == 0) goto Lc
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto Lc
            return
        Lc:
            kotlinx.coroutines.CoroutineScope r2 = r8.scope
            com.nexvo.mods.NexvoService$startWatchdog$1 r0 = new com.nexvo.mods.NexvoService$startWatchdog$1
            r1 = 0
            r0.<init>(r8, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            r8.job = r0
            return
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.app.Service
    public void onCreate() {
            r0 = this;
            super.onCreate()
            r0.createChannel()
            return
    }

    @Override // android.app.Service
    public void onDestroy() {
            r3 = this;
            r3.removeBubble()     // Catch: java.lang.Exception -> L3
        L3:
            kotlinx.coroutines.CoroutineScope r0 = r3.scope     // Catch: java.lang.Exception -> La
            r1 = 1
            r2 = 0
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(r0, r2, r1, r2)     // Catch: java.lang.Exception -> La
        La:
            super.onDestroy()
            return
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent r1, int r2, int r3) {
            r0 = this;
            r1 = 1001(0x3e9, float:1.403E-42)
            android.app.Notification r2 = r0.buildNotification()     // Catch: java.lang.Throwable -> Lc
            r0.startForeground(r1, r2)     // Catch: java.lang.Throwable -> Lc
            r0.showBubble()
        Lc:
            r0.startWatchdog()
            r1 = 1
            return r1
    }

    @Override // android.app.Service
    public void onTaskRemoved(android.content.Intent r3) {
            r2 = this;
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> La
            java.lang.Class<com.nexvo.mods.NexvoService> r1 = com.nexvo.mods.NexvoService.class
            r0.<init>(r2, r1)     // Catch: java.lang.Exception -> La
            r2.startForegroundService(r0)     // Catch: java.lang.Exception -> La
        La:
            super.onTaskRemoved(r3)
            return
    }
}
