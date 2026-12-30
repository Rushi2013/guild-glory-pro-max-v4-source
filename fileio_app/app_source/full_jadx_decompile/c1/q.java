package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q implements c1.h {

    /* renamed from: d  reason: collision with root package name */
    public final android.content.Context f3930d;

    /* renamed from: e  reason: collision with root package name */
    public final W0.c f3931e;

    /* renamed from: f  reason: collision with root package name */
    public final E0.a f3932f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Object f3933g;

    /* renamed from: h  reason: collision with root package name */
    public android.os.Handler f3934h;

    /* renamed from: i  reason: collision with root package name */
    public java.util.concurrent.ThreadPoolExecutor f3935i;

    /* renamed from: j  reason: collision with root package name */
    public java.util.concurrent.ThreadPoolExecutor f3936j;

    /* renamed from: k  reason: collision with root package name */
    public Y.h f3937k;

    public q(android.content.Context r3, W0.c r4) {
            r2 = this;
            E0.a r0 = c1.r.f3938d
            r2.<init>()
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r2.f3933g = r1
            java.lang.String r1 = "Context cannot be null"
            F1.a.s(r3, r1)
            android.content.Context r3 = r3.getApplicationContext()
            r2.f3930d = r3
            r2.f3931e = r4
            r2.f3932f = r0
            return
    }

    public final void a() {
            r4 = this;
            java.lang.Object r0 = r4.f3933g
            monitor-enter(r0)
            r1 = 0
            r4.f3937k = r1     // Catch: java.lang.Throwable -> Lf
            android.os.Handler r2 = r4.f3934h     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            r3 = 0
            r2.removeCallbacks(r3)     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L20
        L11:
            r4.f3934h = r1     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.ThreadPoolExecutor r2 = r4.f3936j     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L1a
            r2.shutdown()     // Catch: java.lang.Throwable -> Lf
        L1a:
            r4.f3935i = r1     // Catch: java.lang.Throwable -> Lf
            r4.f3936j = r1     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public final W0.d b() {
            r4 = this;
            E0.a r0 = r4.f3932f     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            android.content.Context r1 = r4.f3930d     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            W0.c r2 = r4.f3931e     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            r0.getClass()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            java.lang.Object[] r0 = new java.lang.Object[]{r2}     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            r3 = 1
            r2.<init>(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            r3 = 0
            r0 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            java.util.Objects.requireNonNull(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            r2.add(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            java.util.List r0 = java.util.Collections.unmodifiableList(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            L.m r0 = W0.b.a(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            int r1 = r0.f1889b
            if (r1 != 0) goto L42
            java.lang.Object r0 = r0.f1890c
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r0.get(r3)
            W0.d[] r0 = (W0.d[]) r0
            if (r0 == 0) goto L3a
            int r1 = r0.length
            if (r1 == 0) goto L3a
            r0 = r0[r3]
            return r0
        L3a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "fetchFonts failed (empty result)"
            r0.<init>(r1)
            throw r0
        L42:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "fetchFonts failed ("
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ")"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L5b:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "provider not found"
            r1.<init>(r2, r0)
            throw r1
    }

    @Override // c1.h
    public final void g(Y.h r10) {
            r9 = this;
            java.lang.Object r0 = r9.f3933g
            monitor-enter(r0)
            r9.f3937k = r10     // Catch: java.lang.Throwable -> L44
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
            java.lang.Object r10 = r9.f3933g
            monitor-enter(r10)
            Y.h r0 = r9.f3937k     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lf
            goto L41
        Lf:
            r0 = move-exception
            goto L42
        L11:
            java.util.concurrent.ThreadPoolExecutor r0 = r9.f3935i     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L35
            java.lang.String r0 = "emojiCompat"
            c1.a r8 = new c1.a     // Catch: java.lang.Throwable -> Lf
            r8.<init>(r0)     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.LinkedBlockingDeque r7 = new java.util.concurrent.LinkedBlockingDeque     // Catch: java.lang.Throwable -> Lf
            r7.<init>()     // Catch: java.lang.Throwable -> Lf
            r2 = 0
            r3 = 1
            r4 = 15
            r1 = r0
            r1.<init>(r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> Lf
            r1 = 1
            r0.allowCoreThreadTimeOut(r1)     // Catch: java.lang.Throwable -> Lf
            r9.f3936j = r0     // Catch: java.lang.Throwable -> Lf
            r9.f3935i = r0     // Catch: java.lang.Throwable -> Lf
        L35:
            java.util.concurrent.ThreadPoolExecutor r0 = r9.f3935i     // Catch: java.lang.Throwable -> Lf
            C.t r1 = new C.t     // Catch: java.lang.Throwable -> Lf
            r2 = 7
            r1.<init>(r2, r9)     // Catch: java.lang.Throwable -> Lf
            r0.execute(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lf
        L41:
            return
        L42:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lf
            throw r0
        L44:
            r10 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
            throw r10
    }
}
