package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h extends M1.AbstractC0152s implements M1.A {

    /* renamed from: k  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2792k = null;

    /* renamed from: f  reason: collision with root package name */
    public final T1.l f2793f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2794g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ M1.A f2795h;

    /* renamed from: i  reason: collision with root package name */
    public final R1.k f2796i;

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.Object f2797j;
    private volatile int runningWorkers;

    static {
            java.lang.Class<R1.h> r0 = R1.h.class
            java.lang.String r1 = "runningWorkers"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            R1.h.f2792k = r0
            return
    }

    public h(T1.l r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f2793f = r1
            r0.f2794g = r2
            boolean r2 = r1 instanceof M1.A
            if (r2 == 0) goto Le
            M1.A r1 = (M1.A) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r1 != 0) goto L13
            M1.A r1 = M1.AbstractC0159z.f2048a
        L13:
            r0.f2795h = r1
            R1.k r1 = new R1.k
            r1.<init>()
            r0.f2796i = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f2797j = r1
            return
    }

    @Override // M1.A
    public final void h(long r2, M1.C0140f r4) {
            r1 = this;
            M1.A r0 = r1.f2795h
            r0.h(r2, r4)
            return
    }

    @Override // M1.AbstractC0152s
    public final void i(v1.i r3, java.lang.Runnable r4) {
            r2 = this;
            R1.k r3 = r2.f2796i
            r3.a(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = R1.h.f2792k
            int r3 = r3.get(r2)
            int r4 = r2.f2794g
            if (r3 >= r4) goto L3b
            java.lang.Object r3 = r2.f2797j
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = R1.h.f2792k     // Catch: java.lang.Throwable -> L38
            int r0 = r4.get(r2)     // Catch: java.lang.Throwable -> L38
            int r1 = r2.f2794g     // Catch: java.lang.Throwable -> L38
            if (r0 < r1) goto L1f
            monitor-exit(r3)
            r3 = 0
            goto L24
        L1f:
            r4.incrementAndGet(r2)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r3)
            r3 = 1
        L24:
            if (r3 == 0) goto L3b
            java.lang.Runnable r3 = r2.l()
            if (r3 != 0) goto L2d
            goto L3b
        L2d:
            N1.c r4 = new N1.c
            r4.<init>(r2, r3)
            T1.l r3 = r2.f2793f
            r3.i(r2, r4)
            goto L3b
        L38:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        L3b:
            return
    }

    public final java.lang.Runnable l() {
            r3 = this;
        L0:
            R1.k r0 = r3.f2796i
            java.lang.Object r0 = r0.d()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != 0) goto L25
            java.lang.Object r0 = r3.f2797j
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = R1.h.f2792k     // Catch: java.lang.Throwable -> L22
            r1.decrementAndGet(r3)     // Catch: java.lang.Throwable -> L22
            R1.k r2 = r3.f2796i     // Catch: java.lang.Throwable -> L22
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L1d
            monitor-exit(r0)
            r0 = 0
            return r0
        L1d:
            r1.incrementAndGet(r3)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            goto L0
        L22:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L25:
            return r0
    }
}
