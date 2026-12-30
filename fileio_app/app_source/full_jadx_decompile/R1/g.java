package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends M1.C implements x1.d, v1.d {

    /* renamed from: k  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2787k = null;
    private volatile java.lang.Object _reusableCancellableContinuation;

    /* renamed from: g  reason: collision with root package name */
    public final M1.AbstractC0152s f2788g;

    /* renamed from: h  reason: collision with root package name */
    public final x1.c f2789h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.Object f2790i;

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.Object f2791j;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_reusableCancellableContinuation"
            java.lang.Class<R1.g> r2 = R1.g.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            R1.g.f2787k = r0
            return
    }

    public g(M1.AbstractC0152s r2, x1.c r3) {
            r1 = this;
            r0 = -1
            r1.<init>(r0)
            r1.f2788g = r2
            r1.f2789h = r3
            R1.u r2 = R1.a.f2777c
            r1.f2790i = r2
            v1.i r2 = r3.l()
            java.lang.Object r2 = R1.a.l(r2)
            r1.f2791j = r2
            return
    }

    @Override // M1.C
    public final void b(java.lang.Object r2, java.util.concurrent.CancellationException r3) {
            r1 = this;
            boolean r0 = r2 instanceof M1.C0148n
            if (r0 == 0) goto Lb
            M1.n r2 = (M1.C0148n) r2
            kotlin.jvm.functions.Function1 r2 = r2.f2021b
            r2.invoke(r3)
        Lb:
            return
    }

    @Override // M1.C
    public final v1.d c() {
            r0 = this;
            return r0
    }

    @Override // M1.C
    public final java.lang.Object g() {
            r2 = this;
            java.lang.Object r0 = r2.f2790i
            R1.u r1 = R1.a.f2777c
            r2.f2790i = r1
            return r0
    }

    @Override // x1.d
    public final x1.d h() {
            r1 = this;
            x1.c r0 = r1.f2789h
            if (r0 == 0) goto L5
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            x1.c r0 = r1.f2789h
            v1.i r0 = r0.l()
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r7) {
            r6 = this;
            x1.c r0 = r6.f2789h
            v1.i r1 = r0.l()
            java.lang.Throwable r2 = r1.AbstractC0868j.a(r7)
            r3 = 0
            if (r2 != 0) goto Lf
            r4 = r7
            goto L14
        Lf:
            M1.m r4 = new M1.m
            r4.<init>(r2, r3)
        L14:
            M1.s r2 = r6.f2788g
            boolean r5 = r2.k()
            if (r5 == 0) goto L24
            r6.f2790i = r4
            r6.f1954f = r3
            r2.i(r1, r6)
            goto L60
        L24:
            M1.L r1 = M1.n0.a()
            boolean r2 = r1.t()
            if (r2 == 0) goto L36
            r6.f2790i = r4
            r6.f1954f = r3
            r1.m(r6)
            goto L60
        L36:
            r2 = 1
            r1.r(r2)
            v1.i r3 = r0.l()     // Catch: java.lang.Throwable -> L54
            java.lang.Object r4 = r6.f2791j     // Catch: java.lang.Throwable -> L54
            java.lang.Object r4 = R1.a.m(r3, r4)     // Catch: java.lang.Throwable -> L54
            r0.r(r7)     // Catch: java.lang.Throwable -> L56
            R1.a.g(r3, r4)     // Catch: java.lang.Throwable -> L54
        L4a:
            boolean r7 = r1.x()     // Catch: java.lang.Throwable -> L54
            if (r7 != 0) goto L4a
        L50:
            r1.l(r2)
            goto L60
        L54:
            r7 = move-exception
            goto L5b
        L56:
            r7 = move-exception
            R1.a.g(r3, r4)     // Catch: java.lang.Throwable -> L54
            throw r7     // Catch: java.lang.Throwable -> L54
        L5b:
            r0 = 0
            r6.f(r7, r0)     // Catch: java.lang.Throwable -> L61
            goto L50
        L60:
            return
        L61:
            r7 = move-exception
            r1.l(r2)
            throw r7
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DispatchedContinuation["
            r0.<init>(r1)
            M1.s r1 = r2.f2788g
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            x1.c r1 = r2.f2789h
            java.lang.String r1 = M1.AbstractC0157x.t(r1)
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
