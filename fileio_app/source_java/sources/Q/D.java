package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D extends Q.i {

    /* renamed from: e  reason: collision with root package name */
    public final Q.i f2598e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2599f;

    /* renamed from: g  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f2600g;

    /* renamed from: h  reason: collision with root package name */
    public final long f2601h;

    public D(Q.i r3, kotlin.jvm.functions.Function1 r4, boolean r5) {
            r2 = this;
            Q.n r0 = Q.n.f2640h
            r1 = 0
            r2.<init>(r1, r0)
            r2.f2598e = r3
            r2.f2599f = r5
            if (r3 == 0) goto L12
            kotlin.jvm.functions.Function1 r3 = r3.f()
            if (r3 != 0) goto L1c
        L12:
            java.util.concurrent.atomic.AtomicReference r3 = Q.p.f2656i
            java.lang.Object r3 = r3.get()
            Q.c r3 = (Q.C0176c) r3
            kotlin.jvm.functions.Function1 r3 = r3.f2608e
        L1c:
            kotlin.jvm.functions.Function1 r3 = Q.p.l(r4, r3, r1)
            r2.f2600g = r3
            long r3 = G.C0089d.y()
            r2.f2601h = r3
            return
    }

    @Override // Q.i
    public final void c() {
            r1 = this;
            r0 = 1
            r1.f2626c = r0
            boolean r0 = r1.f2599f
            if (r0 == 0) goto Le
            Q.i r0 = r1.f2598e
            if (r0 == 0) goto Le
            r0.c()
        Le:
            return
    }

    @Override // Q.i
    public final int d() {
            r1 = this;
            Q.i r0 = r1.u()
            int r0 = r0.d()
            return r0
    }

    @Override // Q.i
    public final Q.n e() {
            r1 = this;
            Q.i r0 = r1.u()
            Q.n r0 = r0.e()
            return r0
    }

    @Override // Q.i
    public final kotlin.jvm.functions.Function1 f() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2600g
            return r0
    }

    @Override // Q.i
    public final boolean g() {
            r1 = this;
            Q.i r0 = r1.u()
            boolean r0 = r0.g()
            return r0
    }

    @Override // Q.i
    public final kotlin.jvm.functions.Function1 i() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // Q.i
    public final void k() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.i
    public final void l() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.i
    public final void m() {
            r1 = this;
            Q.i r0 = r1.u()
            r0.m()
            return
    }

    @Override // Q.i
    public final void n(Q.x r2) {
            r1 = this;
            Q.i r0 = r1.u()
            r0.n(r2)
            return
    }

    @Override // Q.i
    public final Q.i t(kotlin.jvm.functions.Function1 r4) {
            r3 = this;
            kotlin.jvm.functions.Function1 r0 = r3.f2600g
            r1 = 1
            kotlin.jvm.functions.Function1 r4 = Q.p.l(r4, r0, r1)
            Q.i r0 = r3.u()
            r2 = 0
            Q.i r0 = r0.t(r2)
            Q.i r4 = Q.p.h(r0, r4, r1)
            return r4
    }

    public final Q.i u() {
            r1 = this;
            Q.i r0 = r1.f2598e
            if (r0 != 0) goto Lc
            java.util.concurrent.atomic.AtomicReference r0 = Q.p.f2656i
            java.lang.Object r0 = r0.get()
            Q.i r0 = (Q.i) r0
        Lc:
            return r0
    }
}
