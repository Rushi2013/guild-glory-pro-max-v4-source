package c0;
/* renamed from: c0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0292e implements c0.InterfaceC0291d {

    /* renamed from: A  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicBoolean f3809A = null;

    /* renamed from: b  reason: collision with root package name */
    public final Z.C0216q f3810b;

    /* renamed from: c  reason: collision with root package name */
    public final b0.C0273b f3811c;

    /* renamed from: d  reason: collision with root package name */
    public final android.view.RenderNode f3812d;

    /* renamed from: e  reason: collision with root package name */
    public long f3813e;

    /* renamed from: f  reason: collision with root package name */
    public android.graphics.Matrix f3814f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3815g;

    /* renamed from: h  reason: collision with root package name */
    public long f3816h;

    /* renamed from: i  reason: collision with root package name */
    public int f3817i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3818j;

    /* renamed from: k  reason: collision with root package name */
    public float f3819k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3820l;

    /* renamed from: m  reason: collision with root package name */
    public float f3821m;

    /* renamed from: n  reason: collision with root package name */
    public float f3822n;

    /* renamed from: o  reason: collision with root package name */
    public float f3823o;

    /* renamed from: p  reason: collision with root package name */
    public float f3824p;

    /* renamed from: q  reason: collision with root package name */
    public float f3825q;

    /* renamed from: r  reason: collision with root package name */
    public long f3826r;

    /* renamed from: s  reason: collision with root package name */
    public long f3827s;

    /* renamed from: t  reason: collision with root package name */
    public float f3828t;

    /* renamed from: u  reason: collision with root package name */
    public float f3829u;

    /* renamed from: v  reason: collision with root package name */
    public float f3830v;

    /* renamed from: w  reason: collision with root package name */
    public float f3831w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f3832x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f3833y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f3834z;

    static {
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 1
            r0.<init>(r1)
            c0.C0292e.f3809A = r0
            return
    }

    public C0292e(r0.C0851w r2, Z.C0216q r3, b0.C0273b r4) {
            r1 = this;
            r1.<init>()
            r1.f3810b = r3
            r1.f3811c = r4
            java.lang.String r3 = "Compose"
            android.view.RenderNode r2 = android.view.RenderNode.create(r3, r2)
            r1.f3812d = r2
            r3 = 0
            r1.f3813e = r3
            r1.f3816h = r3
            java.util.concurrent.atomic.AtomicBoolean r3 = c0.C0292e.f3809A
            r4 = 0
            boolean r3 = r3.getAndSet(r4)
            if (r3 == 0) goto Lad
            float r3 = r2.getScaleX()
            r2.setScaleX(r3)
            float r3 = r2.getScaleY()
            r2.setScaleY(r3)
            float r3 = r2.getTranslationX()
            r2.setTranslationX(r3)
            float r3 = r2.getTranslationY()
            r2.setTranslationY(r3)
            float r3 = r2.getElevation()
            r2.setElevation(r3)
            float r3 = r2.getRotation()
            r2.setRotation(r3)
            float r3 = r2.getRotationX()
            r2.setRotationX(r3)
            float r3 = r2.getRotationY()
            r2.setRotationY(r3)
            float r3 = r2.getCameraDistance()
            r2.setCameraDistance(r3)
            float r3 = r2.getPivotX()
            r2.setPivotX(r3)
            float r3 = r2.getPivotY()
            r2.setPivotY(r3)
            boolean r3 = r2.getClipToOutline()
            r2.setClipToOutline(r3)
            r2.setClipToBounds(r4)
            float r3 = r2.getAlpha()
            r2.setAlpha(r3)
            r2.isValid()
            r2.setLeftTopRightBottom(r4, r4, r4, r4)
            r2.offsetLeftAndRight(r4)
            r2.offsetTopAndBottom(r4)
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r3 < r0) goto L9e
            c0.m r3 = c0.m.f3887a
            int r0 = r3.a(r2)
            r3.c(r2, r0)
            int r0 = r3.b(r2)
            r3.d(r2, r0)
        L9e:
            c0.l r3 = c0.l.f3886a
            r3.a(r2)
            r2.setLayerType(r4)
            boolean r3 = r2.hasOverlappingRendering()
            r2.setHasOverlappingRendering(r3)
        Lad:
            r2.setClipToBounds(r4)
            r1.h(r4)
            r1.f3817i = r4
            r2 = 3
            r1.f3818j = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.f3819k = r2
            r1.f3821m = r2
            r1.f3822n = r2
            int r2 = Z.C0218t.f3289h
            long r2 = Z.J.s()
            r1.f3826r = r2
            long r2 = Z.J.s()
            r1.f3827s = r2
            r2 = 1090519040(0x41000000, float:8.0)
            r1.f3831w = r2
            return
    }

    @Override // c0.InterfaceC0291d
    public final float A() {
            r1 = this;
            float r0 = r1.f3825q
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void B(android.graphics.Outline r1, long r2) {
            r0 = this;
            r0.f3816h = r2
            android.view.RenderNode r2 = r0.f3812d
            r2.setOutline(r1)
            if (r1 == 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.f3815g = r1
            r0.f()
            return
    }

    @Override // c0.InterfaceC0291d
    public final float C() {
            r1 = this;
            float r0 = r1.f3822n
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float D() {
            r1 = this;
            float r0 = r1.f3831w
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float E() {
            r1 = this;
            float r0 = r1.f3830v
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void F(L0.b r17, L0.k r18, c0.C0289b r19, A.h0 r20) {
            r16 = this;
            r1 = r16
            android.view.RenderNode r0 = r1.f3812d
            long r2 = r1.f3813e
            int r2 = L0.j.c(r2)
            long r3 = r1.f3816h
            int r3 = L0.j.c(r3)
            int r2 = java.lang.Math.max(r2, r3)
            long r3 = r1.f3813e
            int r3 = L0.j.b(r3)
            long r4 = r1.f3816h
            int r4 = L0.j.b(r4)
            int r3 = java.lang.Math.max(r3, r4)
            android.view.DisplayListCanvas r2 = r0.start(r2, r3)
            Z.q r0 = r1.f3810b     // Catch: java.lang.Throwable -> Lb4
            Z.c r3 = r0.a()     // Catch: java.lang.Throwable -> Lb4
            android.graphics.Canvas r3 = r3.u()     // Catch: java.lang.Throwable -> Lb4
            Z.c r4 = r0.a()     // Catch: java.lang.Throwable -> Lb4
            r5 = r2
            android.graphics.Canvas r5 = (android.graphics.Canvas) r5     // Catch: java.lang.Throwable -> Lb4
            r4.v(r5)     // Catch: java.lang.Throwable -> Lb4
            Z.c r4 = r0.a()     // Catch: java.lang.Throwable -> Lb4
            b0.b r5 = r1.f3811c     // Catch: java.lang.Throwable -> Lb4
            long r6 = r1.f3813e     // Catch: java.lang.Throwable -> Lb4
            long r6 = i0.c.I(r6)     // Catch: java.lang.Throwable -> Lb4
            F0.n r8 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            L0.b r8 = r8.j()     // Catch: java.lang.Throwable -> Lb4
            F0.n r9 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            L0.k r9 = r9.n()     // Catch: java.lang.Throwable -> Lb4
            F0.n r10 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            Z.p r10 = r10.h()     // Catch: java.lang.Throwable -> Lb4
            F0.n r11 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            long r11 = r11.p()     // Catch: java.lang.Throwable -> Lb4
            F0.n r13 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            c0.b r13 = r13.k()     // Catch: java.lang.Throwable -> Lb4
            F0.n r14 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            r15 = r17
            r14.x(r15)     // Catch: java.lang.Throwable -> Lb4
            r15 = r18
            r14.z(r15)     // Catch: java.lang.Throwable -> Lb4
            r14.w(r4)     // Catch: java.lang.Throwable -> Lb4
            r14.A(r6)     // Catch: java.lang.Throwable -> Lb4
            r6 = r19
            r14.y(r6)     // Catch: java.lang.Throwable -> Lb4
            r4.h()     // Catch: java.lang.Throwable -> Lb4
            r6 = r20
            r6.invoke(r5)     // Catch: java.lang.Throwable -> Lb6
            r4.b()     // Catch: java.lang.Throwable -> Lb4
            F0.n r4 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            r4.x(r8)     // Catch: java.lang.Throwable -> Lb4
            r4.z(r9)     // Catch: java.lang.Throwable -> Lb4
            r4.w(r10)     // Catch: java.lang.Throwable -> Lb4
            r4.A(r11)     // Catch: java.lang.Throwable -> Lb4
            r4.y(r13)     // Catch: java.lang.Throwable -> Lb4
            Z.c r0 = r0.a()     // Catch: java.lang.Throwable -> Lb4
            r0.v(r3)     // Catch: java.lang.Throwable -> Lb4
            android.view.RenderNode r0 = r1.f3812d
            r0.end(r2)
            return
        Lb4:
            r0 = move-exception
            goto Lcf
        Lb6:
            r0 = move-exception
            r3 = r0
            r4.b()     // Catch: java.lang.Throwable -> Lb4
            F0.n r0 = r5.S()     // Catch: java.lang.Throwable -> Lb4
            r0.x(r8)     // Catch: java.lang.Throwable -> Lb4
            r0.z(r9)     // Catch: java.lang.Throwable -> Lb4
            r0.w(r10)     // Catch: java.lang.Throwable -> Lb4
            r0.A(r11)     // Catch: java.lang.Throwable -> Lb4
            r0.y(r13)     // Catch: java.lang.Throwable -> Lb4
            throw r3     // Catch: java.lang.Throwable -> Lb4
        Lcf:
            android.view.RenderNode r3 = r1.f3812d
            r3.end(r2)
            throw r0
    }

    @Override // c0.InterfaceC0291d
    public final int G() {
            r1 = this;
            int r0 = r1.f3818j
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void H(long r4) {
            r3 = this;
            boolean r0 = Y.d.c0(r4)
            if (r0 == 0) goto L26
            r4 = 1
            r3.f3820l = r4
            android.view.RenderNode r4 = r3.f3812d
            long r0 = r3.f3813e
            int r5 = L0.j.c(r0)
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            r4.setPivotX(r5)
            android.view.RenderNode r4 = r3.f3812d
            long r1 = r3.f3813e
            int r5 = L0.j.b(r1)
            float r5 = (float) r5
            float r5 = r5 / r0
            r4.setPivotY(r5)
            goto L3b
        L26:
            r0 = 0
            r3.f3820l = r0
            android.view.RenderNode r0 = r3.f3812d
            float r1 = Y.c.d(r4)
            r0.setPivotX(r1)
            android.view.RenderNode r0 = r3.f3812d
            float r4 = Y.c.e(r4)
            r0.setPivotY(r4)
        L3b:
            return
    }

    @Override // c0.InterfaceC0291d
    public final long I() {
            r2 = this;
            long r0 = r2.f3826r
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float J() {
            r1 = this;
            float r0 = r1.f3823o
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void K(boolean r1) {
            r0 = this;
            r0.f3832x = r1
            r0.f()
            return
    }

    @Override // c0.InterfaceC0291d
    public final int L() {
            r1 = this;
            int r0 = r1.f3817i
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float M() {
            r1 = this;
            float r0 = r1.f3828t
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float a() {
            r1 = this;
            float r0 = r1.f3819k
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void b(float r2) {
            r1 = this;
            r1.f3829u = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setRotationY(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void c(float r2) {
            r1 = this;
            r1.f3823o = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setTranslationX(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void d(float r2) {
            r1 = this;
            r1.f3819k = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setAlpha(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void e(float r2) {
            r1 = this;
            r1.f3822n = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setScaleY(r2)
            return
    }

    public final void f() {
            r4 = this;
            boolean r0 = r4.f3832x
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            boolean r3 = r4.f3815g
            if (r3 != 0) goto Lc
            r3 = r2
            goto Ld
        Lc:
            r3 = r1
        Ld:
            if (r0 == 0) goto L14
            boolean r0 = r4.f3815g
            if (r0 == 0) goto L14
            r1 = r2
        L14:
            boolean r0 = r4.f3833y
            if (r3 == r0) goto L1f
            r4.f3833y = r3
            android.view.RenderNode r0 = r4.f3812d
            r0.setClipToBounds(r3)
        L1f:
            boolean r0 = r4.f3834z
            if (r1 == r0) goto L2a
            r4.f3834z = r1
            android.view.RenderNode r0 = r4.f3812d
            r0.setClipToOutline(r1)
        L2a:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void g() {
            r0 = this;
            return
    }

    public final void h(int r6) {
            r5 = this;
            android.view.RenderNode r0 = r5.f3812d
            r1 = 1
            boolean r2 = Y.h.n(r6, r1)
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L15
            r0.setLayerType(r3)
            r0.setLayerPaint(r4)
            r0.setHasOverlappingRendering(r1)
            goto L2f
        L15:
            boolean r6 = Y.h.n(r6, r3)
            r2 = 0
            if (r6 == 0) goto L26
            r0.setLayerType(r2)
            r0.setLayerPaint(r4)
            r0.setHasOverlappingRendering(r2)
            goto L2f
        L26:
            r0.setLayerType(r2)
            r0.setLayerPaint(r4)
            r0.setHasOverlappingRendering(r1)
        L2f:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void i(float r2) {
            r1 = this;
            r1.f3830v = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setRotation(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void j(float r2) {
            r1 = this;
            r1.f3824p = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setTranslationY(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void k(float r2) {
            r1 = this;
            r1.f3831w = r2
            android.view.RenderNode r0 = r1.f3812d
            float r2 = -r2
            r0.setCameraDistance(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final boolean l() {
            r1 = this;
            android.view.RenderNode r0 = r1.f3812d
            boolean r0 = r0.isValid()
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void m(float r2) {
            r1 = this;
            r1.f3821m = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setScaleX(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void n(float r2) {
            r1 = this;
            r1.f3828t = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setRotationX(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void o() {
            r2 = this;
            c0.l r0 = c0.l.f3886a
            android.view.RenderNode r1 = r2.f3812d
            r0.a(r1)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void p(int r3) {
            r2 = this;
            r2.f3817i = r3
            r0 = 1
            boolean r3 = Y.h.n(r3, r0)
            if (r3 != 0) goto L18
            r3 = 3
            int r1 = r2.f3818j
            boolean r3 = Z.J.m(r1, r3)
            if (r3 == 0) goto L18
            int r3 = r2.f3817i
            r2.h(r3)
            goto L1b
        L18:
            r2.h(r0)
        L1b:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void q(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L13
            r2.f3827s = r3
            c0.m r0 = c0.m.f3887a
            android.view.RenderNode r1 = r2.f3812d
            int r3 = Z.J.B(r3)
            r0.d(r1, r3)
        L13:
            return
    }

    @Override // c0.InterfaceC0291d
    public final float r() {
            r1 = this;
            float r0 = r1.f3821m
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final android.graphics.Matrix s() {
            r2 = this;
            android.graphics.Matrix r0 = r2.f3814f
            if (r0 != 0) goto Lb
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.f3814f = r0
        Lb:
            android.view.RenderNode r1 = r2.f3812d
            r1.getMatrix(r0)
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void t(float r2) {
            r1 = this;
            r1.f3825q = r2
            android.view.RenderNode r0 = r1.f3812d
            r0.setElevation(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final float u() {
            r1 = this;
            float r0 = r1.f3824p
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void v(Z.InterfaceC0215p r2) {
            r1 = this;
            android.graphics.Canvas r2 = Z.AbstractC0203d.a(r2)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.DisplayListCanvas"
            D1.i.c(r2, r0)
            android.view.DisplayListCanvas r2 = (android.view.DisplayListCanvas) r2
            android.view.RenderNode r0 = r1.f3812d
            r2.drawRenderNode(r0)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void w(int r4, int r5, long r6) {
            r3 = this;
            android.view.RenderNode r0 = r3.f3812d
            int r1 = L0.j.c(r6)
            int r1 = r1 + r4
            int r2 = L0.j.b(r6)
            int r2 = r2 + r5
            r0.setLeftTopRightBottom(r4, r5, r1, r2)
            long r4 = r3.f3813e
            boolean r4 = L0.j.a(r4, r6)
            if (r4 != 0) goto L35
            boolean r4 = r3.f3820l
            if (r4 == 0) goto L33
            android.view.RenderNode r4 = r3.f3812d
            int r5 = L0.j.c(r6)
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            r4.setPivotX(r5)
            android.view.RenderNode r4 = r3.f3812d
            int r5 = L0.j.b(r6)
            float r5 = (float) r5
            float r5 = r5 / r0
            r4.setPivotY(r5)
        L33:
            r3.f3813e = r6
        L35:
            return
    }

    @Override // c0.InterfaceC0291d
    public final float x() {
            r1 = this;
            float r0 = r1.f3829u
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final long y() {
            r2 = this;
            long r0 = r2.f3827s
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void z(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L13
            r2.f3826r = r3
            c0.m r0 = c0.m.f3887a
            android.view.RenderNode r1 = r2.f3812d
            int r3 = Z.J.B(r3)
            r0.c(r1, r3)
        L13:
            return
    }
}
