package c0;
/* renamed from: c0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0294g implements c0.InterfaceC0291d {

    /* renamed from: b  reason: collision with root package name */
    public final Z.C0216q f3835b;

    /* renamed from: c  reason: collision with root package name */
    public final b0.C0273b f3836c;

    /* renamed from: d  reason: collision with root package name */
    public final android.graphics.RenderNode f3837d;

    /* renamed from: e  reason: collision with root package name */
    public long f3838e;

    /* renamed from: f  reason: collision with root package name */
    public android.graphics.Matrix f3839f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3840g;

    /* renamed from: h  reason: collision with root package name */
    public float f3841h;

    /* renamed from: i  reason: collision with root package name */
    public final int f3842i;

    /* renamed from: j  reason: collision with root package name */
    public float f3843j;

    /* renamed from: k  reason: collision with root package name */
    public float f3844k;

    /* renamed from: l  reason: collision with root package name */
    public float f3845l;

    /* renamed from: m  reason: collision with root package name */
    public float f3846m;

    /* renamed from: n  reason: collision with root package name */
    public float f3847n;

    /* renamed from: o  reason: collision with root package name */
    public long f3848o;

    /* renamed from: p  reason: collision with root package name */
    public long f3849p;

    /* renamed from: q  reason: collision with root package name */
    public float f3850q;

    /* renamed from: r  reason: collision with root package name */
    public float f3851r;

    /* renamed from: s  reason: collision with root package name */
    public float f3852s;

    /* renamed from: t  reason: collision with root package name */
    public float f3853t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f3854u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f3855v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f3856w;

    /* renamed from: x  reason: collision with root package name */
    public int f3857x;

    public C0294g() {
            r4 = this;
            Z.q r0 = new Z.q
            r0.<init>()
            b0.b r1 = new b0.b
            r1.<init>()
            r4.<init>()
            r4.f3835b = r0
            r4.f3836c = r1
            android.graphics.RenderNode r0 = Z.r.a()
            r4.f3837d = r0
            r1 = 0
            r4.f3838e = r1
            Z.r.B(r0)
            r1 = 0
            h(r0, r1)
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.f3841h = r0
            r2 = 3
            r4.f3842i = r2
            r4.f3843j = r0
            r4.f3844k = r0
            long r2 = Z.C0218t.f3283b
            r4.f3848o = r2
            r4.f3849p = r2
            r0 = 1090519040(0x41000000, float:8.0)
            r4.f3853t = r0
            r4.f3857x = r1
            return
    }

    public static void h(android.graphics.RenderNode r1, int r2) {
            r0 = 1
            boolean r0 = Y.h.n(r2, r0)
            if (r0 == 0) goto Le
            Z.r.o(r1)
            Z.r.s(r1)
            goto L22
        Le:
            r0 = 2
            boolean r2 = Y.h.n(r2, r0)
            if (r2 == 0) goto L1c
            Z.r.v(r1)
            Z.r.x(r1)
            goto L22
        L1c:
            Z.r.v(r1)
            Z.r.s(r1)
        L22:
            return
    }

    @Override // c0.InterfaceC0291d
    public final float A() {
            r1 = this;
            float r0 = r1.f3847n
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void B(android.graphics.Outline r1, long r2) {
            r0 = this;
            android.graphics.RenderNode r2 = r0.f3837d
            Z.r.i(r2, r1)
            if (r1 == 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            r0.f3840g = r1
            r0.f()
            return
    }

    @Override // c0.InterfaceC0291d
    public final float C() {
            r1 = this;
            float r0 = r1.f3844k
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float D() {
            r1 = this;
            float r0 = r1.f3853t
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float E() {
            r1 = this;
            float r0 = r1.f3852s
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void F(L0.b r6, L0.k r7, c0.C0289b r8, A.h0 r9) {
            r5 = this;
            b0.b r0 = r5.f3836c
            android.graphics.RenderNode r1 = r5.f3837d
            android.graphics.RecordingCanvas r1 = c0.AbstractC0293f.d(r1)
            Z.q r2 = r5.f3835b     // Catch: java.lang.Throwable -> L2f
            Z.c r3 = r2.f3281a     // Catch: java.lang.Throwable -> L2f
            android.graphics.Canvas r4 = r3.f3257a     // Catch: java.lang.Throwable -> L2f
            r3.f3257a = r1     // Catch: java.lang.Throwable -> L2f
            F0.n r1 = r0.f3754e     // Catch: java.lang.Throwable -> L2f
            r1.x(r6)     // Catch: java.lang.Throwable -> L2f
            r1.z(r7)     // Catch: java.lang.Throwable -> L2f
            r1.f1268a = r8     // Catch: java.lang.Throwable -> L2f
            long r6 = r5.f3838e     // Catch: java.lang.Throwable -> L2f
            r1.A(r6)     // Catch: java.lang.Throwable -> L2f
            r1.w(r3)     // Catch: java.lang.Throwable -> L2f
            r9.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            Z.c r6 = r2.f3281a     // Catch: java.lang.Throwable -> L2f
            r6.f3257a = r4     // Catch: java.lang.Throwable -> L2f
            android.graphics.RenderNode r6 = r5.f3837d
            c0.AbstractC0293f.g(r6)
            return
        L2f:
            r6 = move-exception
            android.graphics.RenderNode r7 = r5.f3837d
            c0.AbstractC0293f.g(r7)
            throw r6
    }

    @Override // c0.InterfaceC0291d
    public final int G() {
            r1 = this;
            int r0 = r1.f3842i
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void H(long r3) {
            r2 = this;
            boolean r0 = Y.d.c0(r3)
            if (r0 == 0) goto Lc
            android.graphics.RenderNode r3 = r2.f3837d
            Z.r.z(r3)
            goto L1e
        Lc:
            android.graphics.RenderNode r0 = r2.f3837d
            float r1 = Y.c.d(r3)
            Z.r.A(r0, r1)
            android.graphics.RenderNode r0 = r2.f3837d
            float r3 = Y.c.e(r3)
            Z.r.C(r0, r3)
        L1e:
            return
    }

    @Override // c0.InterfaceC0291d
    public final long I() {
            r2 = this;
            long r0 = r2.f3848o
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float J() {
            r1 = this;
            float r0 = r1.f3845l
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void K(boolean r1) {
            r0 = this;
            r0.f3854u = r1
            r0.f()
            return
    }

    @Override // c0.InterfaceC0291d
    public final int L() {
            r1 = this;
            int r0 = r1.f3857x
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float M() {
            r1 = this;
            float r0 = r1.f3850q
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float a() {
            r1 = this;
            float r0 = r1.f3841h
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void b(float r2) {
            r1 = this;
            r1.f3851r = r2
            android.graphics.RenderNode r0 = r1.f3837d
            c0.AbstractC0293f.t(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void c(float r2) {
            r1 = this;
            r1.f3845l = r2
            android.graphics.RenderNode r0 = r1.f3837d
            c0.AbstractC0293f.h(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void d(float r2) {
            r1 = this;
            r1.f3841h = r2
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.p(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void e(float r2) {
            r1 = this;
            r1.f3844k = r2
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.g(r0, r2)
            return
    }

    public final void f() {
            r4 = this;
            boolean r0 = r4.f3854u
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            boolean r3 = r4.f3840g
            if (r3 != 0) goto Lc
            r3 = r2
            goto Ld
        Lc:
            r3 = r1
        Ld:
            if (r0 == 0) goto L14
            boolean r0 = r4.f3840g
            if (r0 == 0) goto L14
            r1 = r2
        L14:
            boolean r0 = r4.f3855v
            if (r3 == r0) goto L1f
            r4.f3855v = r3
            android.graphics.RenderNode r0 = r4.f3837d
            c0.AbstractC0293f.l(r0, r3)
        L1f:
            boolean r0 = r4.f3856w
            if (r1 == r0) goto L2a
            r4.f3856w = r1
            android.graphics.RenderNode r0 = r4.f3837d
            Z.r.j(r0, r1)
        L2a:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void g() {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Le
            c0.n r0 = c0.n.f3888a
            android.graphics.RenderNode r1 = r3.f3837d
            r2 = 0
            r0.a(r1, r2)
        Le:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void i(float r2) {
            r1 = this;
            r1.f3852s = r2
            android.graphics.RenderNode r0 = r1.f3837d
            c0.AbstractC0293f.x(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void j(float r2) {
            r1 = this;
            r1.f3846m = r2
            android.graphics.RenderNode r0 = r1.f3837d
            c0.AbstractC0293f.A(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void k(float r2) {
            r1 = this;
            r1.f3853t = r2
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.D(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final boolean l() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.f3837d
            boolean r0 = Z.r.l(r0)
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void m(float r2) {
            r1 = this;
            r1.f3843j = r2
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.t(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void n(float r2) {
            r1 = this;
            r1.f3850q = r2
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.y(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void o() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.f(r0)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void p(int r3) {
            r2 = this;
            r2.f3857x = r3
            r0 = 1
            boolean r3 = Y.h.n(r3, r0)
            if (r3 != 0) goto L1a
            r3 = 3
            int r1 = r2.f3842i
            boolean r3 = Z.J.m(r1, r3)
            if (r3 == 0) goto L1a
            android.graphics.RenderNode r3 = r2.f3837d
            int r0 = r2.f3857x
            h(r3, r0)
            goto L1f
        L1a:
            android.graphics.RenderNode r3 = r2.f3837d
            h(r3, r0)
        L1f:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void q(long r2) {
            r1 = this;
            r1.f3849p = r2
            android.graphics.RenderNode r0 = r1.f3837d
            int r2 = Z.J.B(r2)
            c0.AbstractC0293f.u(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final float r() {
            r1 = this;
            float r0 = r1.f3843j
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final android.graphics.Matrix s() {
            r2 = this;
            android.graphics.Matrix r0 = r2.f3839f
            if (r0 != 0) goto Lb
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.f3839f = r0
        Lb:
            android.graphics.RenderNode r1 = r2.f3837d
            Z.r.h(r1, r0)
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void t(float r2) {
            r1 = this;
            r1.f3847n = r2
            android.graphics.RenderNode r0 = r1.f3837d
            Z.r.w(r0, r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final float u() {
            r1 = this;
            float r0 = r1.f3846m
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void v(Z.InterfaceC0215p r2) {
            r1 = this;
            android.graphics.Canvas r2 = Z.AbstractC0203d.a(r2)
            android.graphics.RenderNode r0 = r1.f3837d
            c0.AbstractC0293f.f(r2, r0)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void w(int r5, int r6, long r7) {
            r4 = this;
            android.graphics.RenderNode r0 = r4.f3837d
            r1 = 32
            long r1 = r7 >> r1
            int r1 = (int) r1
            int r1 = r1 + r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r7
            int r2 = (int) r2
            int r2 = r2 + r6
            c0.AbstractC0293f.k(r0, r5, r6, r1, r2)
            long r5 = i0.c.I(r7)
            r4.f3838e = r5
            return
    }

    @Override // c0.InterfaceC0291d
    public final float x() {
            r1 = this;
            float r0 = r1.f3851r
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final long y() {
            r2 = this;
            long r0 = r2.f3849p
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void z(long r2) {
            r1 = this;
            r1.f3848o = r2
            android.graphics.RenderNode r0 = r1.f3837d
            int r2 = Z.J.B(r2)
            c0.AbstractC0293f.i(r0, r2)
            return
    }
}
