package U;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class a implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2949d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2950e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2951f;

    public /* synthetic */ a(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2949d = r2
            r0.f2950e = r1
            r0.f2951f = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f2949d
            switch(r0) {
                case 0: goto L7f;
                case 1: goto L73;
                case 2: goto L33;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f2950e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            boolean r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getStopRequested$p(r0)
            if (r1 != 0) goto L10
            goto L32
        L10:
            java.lang.Object r1 = r5.f2951f
            p1.H r1 = (p1.C0698H) r1
            if (r1 == 0) goto L25
            boolean r1 = r1.f5931b
            if (r1 != 0) goto L25
            r1 = 0
            com.guild.glory.updated.dbs3.engine.BotService.access$setStopRequested$p(r0, r1)
            com.guild.glory.updated.dbs3.engine.BotService.access$removeOverlay(r0)
            r0.stopSelf()
            goto L32
        L25:
            android.os.Handler r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getOverlayHandler$p(r0)
            java.lang.Runnable r0 = com.guild.glory.updated.dbs3.engine.BotService.access$getStopWatch$p(r0)
            r2 = 700(0x2bc, double:3.46E-321)
            r1.postDelayed(r0, r2)
        L32:
            return
        L33:
            java.lang.Object r0 = r5.f2950e
            androidx.profileinstaller.ProfileInstallerInitializer r0 = (androidx.profileinstaller.ProfileInstallerInitializer) r0
            r0.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L49
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Handler r0 = j1.h.a(r0)
            goto L52
        L49:
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
        L52:
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            r2 = 1000(0x3e8, float:1.401E-42)
            r3 = 1
            int r2 = java.lang.Math.max(r2, r3)
            int r1 = r1.nextInt(r2)
            j1.f r2 = new j1.f
            java.lang.Object r3 = r5.f2951f
            android.content.Context r3 = (android.content.Context) r3
            r4 = 0
            r2.<init>(r3, r4)
            int r1 = r1 + 5000
            long r3 = (long) r1
            r0.postDelayed(r2, r3)
            return
        L73:
            java.lang.Object r0 = r5.f2950e
            com.guild.glory.updated.dbs3.MainActivity r0 = (com.guild.glory.updated.dbs3.MainActivity) r0
            java.lang.Object r1 = r5.f2951f
            b.F r1 = (b.F) r1
            b.p.access$addObserverForBackInvoker(r0, r1)
            return
        L7f:
            java.lang.Object r0 = r5.f2950e
            U.d r0 = (U.d) r0
            java.lang.Object r1 = r5.f2951f
            android.util.LongSparseArray r1 = (android.util.LongSparseArray) r1
            U.b.a(r0, r1)
            return
    }
}
