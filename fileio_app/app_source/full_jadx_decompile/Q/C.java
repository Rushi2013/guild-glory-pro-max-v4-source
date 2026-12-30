package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C extends Q.C0177d {

    /* renamed from: o  reason: collision with root package name */
    public final Q.C0177d f2592o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f2593p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f2594q;

    /* renamed from: r  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f2595r;

    /* renamed from: s  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f2596s;

    /* renamed from: t  reason: collision with root package name */
    public final long f2597t;

    public C(Q.C0177d r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, boolean r6, boolean r7) {
            r2 = this;
            Q.n r0 = Q.n.f2640h
            if (r3 == 0) goto La
            kotlin.jvm.functions.Function1 r1 = r3.x()
            if (r1 != 0) goto L14
        La:
            java.util.concurrent.atomic.AtomicReference r1 = Q.p.f2656i
            java.lang.Object r1 = r1.get()
            Q.c r1 = (Q.C0176c) r1
            kotlin.jvm.functions.Function1 r1 = r1.f2608e
        L14:
            kotlin.jvm.functions.Function1 r4 = Q.p.l(r4, r1, r6)
            if (r3 == 0) goto L20
            kotlin.jvm.functions.Function1 r1 = r3.i()
            if (r1 != 0) goto L2a
        L20:
            java.util.concurrent.atomic.AtomicReference r1 = Q.p.f2656i
            java.lang.Object r1 = r1.get()
            Q.c r1 = (Q.C0176c) r1
            kotlin.jvm.functions.Function1 r1 = r1.f2609f
        L2a:
            kotlin.jvm.functions.Function1 r5 = Q.p.b(r5, r1)
            r1 = 0
            r2.<init>(r1, r0, r4, r5)
            r2.f2592o = r3
            r2.f2593p = r6
            r2.f2594q = r7
            kotlin.jvm.functions.Function1 r3 = r2.f2608e
            r2.f2595r = r3
            kotlin.jvm.functions.Function1 r3 = r2.f2609f
            r2.f2596s = r3
            long r3 = G.C0089d.y()
            r2.f2597t = r3
            return
    }

    @Override // Q.C0177d
    public final void A(j.C r1) {
            r0 = this;
            Q.t.g()
            r1 = 0
            throw r1
    }

    @Override // Q.C0177d
    public final Q.C0177d B(kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10) {
            r8 = this;
            kotlin.jvm.functions.Function1 r0 = r8.f2595r
            r1 = 1
            kotlin.jvm.functions.Function1 r4 = Q.p.l(r9, r0, r1)
            kotlin.jvm.functions.Function1 r9 = r8.f2596s
            kotlin.jvm.functions.Function1 r5 = Q.p.b(r10, r9)
            boolean r9 = r8.f2593p
            if (r9 != 0) goto L23
            Q.d r9 = r8.C()
            r10 = 0
            Q.d r3 = r9.B(r10, r5)
            Q.C r9 = new Q.C
            r6 = 0
            r7 = 1
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            goto L2b
        L23:
            Q.d r9 = r8.C()
            Q.d r9 = r9.B(r4, r5)
        L2b:
            return r9
    }

    public final Q.C0177d C() {
            r1 = this;
            Q.d r0 = r1.f2592o
            if (r0 != 0) goto Lc
            java.util.concurrent.atomic.AtomicReference r0 = Q.p.f2656i
            java.lang.Object r0 = r0.get()
            Q.d r0 = (Q.C0177d) r0
        Lc:
            return r0
    }

    @Override // Q.C0177d, Q.i
    public final void c() {
            r1 = this;
            r0 = 1
            r1.f2626c = r0
            boolean r0 = r1.f2594q
            if (r0 == 0) goto Le
            Q.d r0 = r1.f2592o
            if (r0 == 0) goto Le
            r0.c()
        Le:
            return
    }

    @Override // Q.i
    public final int d() {
            r1 = this;
            Q.d r0 = r1.C()
            int r0 = r0.d()
            return r0
    }

    @Override // Q.i
    public final Q.n e() {
            r1 = this;
            Q.d r0 = r1.C()
            Q.n r0 = r0.e()
            return r0
    }

    @Override // Q.C0177d, Q.i
    public final kotlin.jvm.functions.Function1 f() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2595r
            return r0
    }

    @Override // Q.C0177d, Q.i
    public final boolean g() {
            r1 = this;
            Q.d r0 = r1.C()
            boolean r0 = r0.g()
            return r0
    }

    @Override // Q.C0177d, Q.i
    public final int h() {
            r1 = this;
            Q.d r0 = r1.C()
            int r0 = r0.h()
            return r0
    }

    @Override // Q.C0177d, Q.i
    public final kotlin.jvm.functions.Function1 i() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2596s
            return r0
    }

    @Override // Q.C0177d, Q.i
    public final void k() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.C0177d, Q.i
    public final void l() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.C0177d, Q.i
    public final void m() {
            r1 = this;
            Q.d r0 = r1.C()
            r0.m()
            return
    }

    @Override // Q.C0177d, Q.i
    public final void n(Q.x r2) {
            r1 = this;
            Q.d r0 = r1.C()
            r0.n(r2)
            return
    }

    @Override // Q.i
    public final void q(int r1) {
            r0 = this;
            Q.t.g()
            r1 = 0
            throw r1
    }

    @Override // Q.i
    public final void r(Q.n r1) {
            r0 = this;
            Q.t.g()
            r1 = 0
            throw r1
    }

    @Override // Q.C0177d, Q.i
    public final void s(int r2) {
            r1 = this;
            Q.d r0 = r1.C()
            r0.s(r2)
            return
    }

    @Override // Q.C0177d, Q.i
    public final Q.i t(kotlin.jvm.functions.Function1 r4) {
            r3 = this;
            kotlin.jvm.functions.Function1 r0 = r3.f2595r
            r1 = 1
            kotlin.jvm.functions.Function1 r4 = Q.p.l(r4, r0, r1)
            boolean r0 = r3.f2593p
            if (r0 != 0) goto L19
            Q.d r0 = r3.C()
            r2 = 0
            Q.i r0 = r0.t(r2)
            Q.i r4 = Q.p.h(r0, r4, r1)
            goto L21
        L19:
            Q.d r0 = r3.C()
            Q.i r4 = r0.t(r4)
        L21:
            return r4
    }

    @Override // Q.C0177d
    public final Q.t v() {
            r1 = this;
            Q.d r0 = r1.C()
            Q.t r0 = r0.v()
            return r0
    }

    @Override // Q.C0177d
    public final j.C w() {
            r1 = this;
            Q.d r0 = r1.C()
            j.C r0 = r0.w()
            return r0
    }

    @Override // Q.C0177d
    public final kotlin.jvm.functions.Function1 x() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2595r
            return r0
    }
}
