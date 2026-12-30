package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k implements b.InterfaceExecutorC0271j, android.view.ViewTreeObserver.OnDrawListener, java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final long f3724d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Runnable f3725e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3726f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ com.guild.glory.updated.dbs3.MainActivity f3727g;

    public k(com.guild.glory.updated.dbs3.MainActivity r5) {
            r4 = this;
            r4.<init>()
            r4.f3727g = r5
            long r0 = android.os.SystemClock.uptimeMillis()
            r5 = 10000(0x2710, float:1.4013E-41)
            long r2 = (long) r5
            long r0 = r0 + r2
            r4.f3724d = r0
            return
    }

    public final void a(android.view.View r2) {
            r1 = this;
            boolean r0 = r1.f3726f
            if (r0 != 0) goto Le
            r0 = 1
            r1.f3726f = r0
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.addOnDrawListener(r1)
        Le:
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r3) {
            r2 = this;
            java.lang.String r0 = "runnable"
            D1.i.e(r3, r0)
            r2.f3725e = r3
            com.guild.glory.updated.dbs3.MainActivity r3 = r2.f3727g
            android.view.Window r3 = r3.getWindow()
            android.view.View r3 = r3.getDecorView()
            java.lang.String r0 = "window.decorView"
            D1.i.d(r3, r0)
            boolean r0 = r2.f3726f
            if (r0 == 0) goto L30
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = D1.i.a(r0, r1)
            if (r0 == 0) goto L2c
            r3.invalidate()
            goto L39
        L2c:
            r3.postInvalidate()
            goto L39
        L30:
            C.t r0 = new C.t
            r1 = 5
            r0.<init>(r1, r2)
            r3.postOnAnimation(r0)
        L39:
            return
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
            r6 = this;
            java.lang.Runnable r0 = r6.f3725e
            r1 = 0
            if (r0 == 0) goto L2c
            r0.run()
            r0 = 0
            r6.f3725e = r0
            com.guild.glory.updated.dbs3.MainActivity r0 = r6.f3727g
            b.w r0 = r0.getFullyDrawnReporter()
            java.lang.Object r2 = r0.f3739a
            monitor-enter(r2)
            boolean r0 = r0.f3740b     // Catch: java.lang.Throwable -> L29
            monitor-exit(r2)
            if (r0 == 0) goto L45
            r6.f3726f = r1
            com.guild.glory.updated.dbs3.MainActivity r0 = r6.f3727g
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            r0.post(r6)
            goto L45
        L29:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L2c:
            long r2 = android.os.SystemClock.uptimeMillis()
            long r4 = r6.f3724d
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L45
            r6.f3726f = r1
            com.guild.glory.updated.dbs3.MainActivity r0 = r6.f3727g
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            r0.post(r6)
        L45:
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            com.guild.glory.updated.dbs3.MainActivity r0 = r1.f3727g
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnDrawListener(r1)
            return
    }
}
