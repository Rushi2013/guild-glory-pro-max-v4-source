package c0;
/* renamed from: c0.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0296i implements c0.InterfaceC0291d {

    /* renamed from: A  reason: collision with root package name */
    public static final c0.C0295h f3858A = null;

    /* renamed from: b  reason: collision with root package name */
    public final d0.AbstractC0301a f3859b;

    /* renamed from: c  reason: collision with root package name */
    public final Z.C0216q f3860c;

    /* renamed from: d  reason: collision with root package name */
    public final c0.o f3861d;

    /* renamed from: e  reason: collision with root package name */
    public final android.content.res.Resources f3862e;

    /* renamed from: f  reason: collision with root package name */
    public final android.graphics.Rect f3863f;

    /* renamed from: g  reason: collision with root package name */
    public int f3864g;

    /* renamed from: h  reason: collision with root package name */
    public int f3865h;

    /* renamed from: i  reason: collision with root package name */
    public long f3866i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3867j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3868k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3869l;

    /* renamed from: m  reason: collision with root package name */
    public final int f3870m;

    /* renamed from: n  reason: collision with root package name */
    public int f3871n;

    /* renamed from: o  reason: collision with root package name */
    public float f3872o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3873p;

    /* renamed from: q  reason: collision with root package name */
    public float f3874q;

    /* renamed from: r  reason: collision with root package name */
    public float f3875r;

    /* renamed from: s  reason: collision with root package name */
    public float f3876s;

    /* renamed from: t  reason: collision with root package name */
    public float f3877t;

    /* renamed from: u  reason: collision with root package name */
    public float f3878u;

    /* renamed from: v  reason: collision with root package name */
    public long f3879v;

    /* renamed from: w  reason: collision with root package name */
    public long f3880w;

    /* renamed from: x  reason: collision with root package name */
    public float f3881x;

    /* renamed from: y  reason: collision with root package name */
    public float f3882y;

    /* renamed from: z  reason: collision with root package name */
    public float f3883z;

    static {
            c0.h r0 = new c0.h
            r0.<init>()
            c0.C0296i.f3858A = r0
            return
    }

    public C0296i(d0.AbstractC0301a r4) {
            r3 = this;
            Z.q r0 = new Z.q
            r0.<init>()
            b0.b r1 = new b0.b
            r1.<init>()
            r3.<init>()
            r3.f3859b = r4
            r3.f3860c = r0
            c0.o r2 = new c0.o
            r2.<init>(r4, r0, r1)
            r3.f3861d = r2
            android.content.res.Resources r0 = r4.getResources()
            r3.f3862e = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f3863f = r0
            r4.addView(r2)
            r4 = 0
            r2.setClipBounds(r4)
            r0 = 0
            r3.f3866i = r0
            android.view.View.generateViewId()
            r4 = 3
            r3.f3870m = r4
            r4 = 0
            r3.f3871n = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f3872o = r4
            r3.f3874q = r4
            r3.f3875r = r4
            long r0 = Z.C0218t.f3283b
            r3.f3879v = r0
            r3.f3880w = r0
            return
    }

    @Override // c0.InterfaceC0291d
    public final float A() {
            r1 = this;
            float r0 = r1.f3878u
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void B(android.graphics.Outline r3, long r4) {
            r2 = this;
            c0.o r4 = r2.f3861d
            r4.f3894h = r3
            r4.invalidateOutline()
            boolean r5 = r2.h()
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L1c
            if (r3 == 0) goto L1c
            r4.setClipToOutline(r1)
            boolean r4 = r2.f3869l
            if (r4 == 0) goto L1c
            r2.f3869l = r0
            r2.f3867j = r1
        L1c:
            if (r3 == 0) goto L1f
            r0 = r1
        L1f:
            r2.f3868k = r0
            return
    }

    @Override // c0.InterfaceC0291d
    public final float C() {
            r1 = this;
            float r0 = r1.f3875r
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float D() {
            r2 = this;
            c0.o r0 = r2.f3861d
            float r0 = r0.getCameraDistance()
            android.content.res.Resources r1 = r2.f3862e
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float E() {
            r1 = this;
            float r0 = r1.f3883z
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void F(L0.b r6, L0.k r7, c0.C0289b r8, A.h0 r9) {
            r5 = this;
            c0.o r0 = r5.f3861d
            android.view.ViewParent r1 = r0.getParent()
            d0.a r2 = r5.f3859b
            if (r1 != 0) goto Ld
            r2.addView(r0)
        Ld:
            r0.f3896j = r6
            r0.f3897k = r7
            r0.f3898l = r9
            r0.f3899m = r8
            boolean r6 = r0.isAttachedToWindow()
            if (r6 == 0) goto L38
            r6 = 4
            r0.setVisibility(r6)
            r6 = 0
            r0.setVisibility(r6)
            Z.q r6 = r5.f3860c     // Catch: java.lang.Throwable -> L38
            c0.h r7 = c0.C0296i.f3858A     // Catch: java.lang.Throwable -> L38
            Z.c r8 = r6.f3281a     // Catch: java.lang.Throwable -> L38
            android.graphics.Canvas r9 = r8.f3257a     // Catch: java.lang.Throwable -> L38
            r8.f3257a = r7     // Catch: java.lang.Throwable -> L38
            long r3 = r0.getDrawingTime()     // Catch: java.lang.Throwable -> L38
            r2.a(r8, r0, r3)     // Catch: java.lang.Throwable -> L38
            Z.c r6 = r6.f3281a     // Catch: java.lang.Throwable -> L38
            r6.f3257a = r9     // Catch: java.lang.Throwable -> L38
        L38:
            return
    }

    @Override // c0.InterfaceC0291d
    public final int G() {
            r1 = this;
            int r0 = r1.f3870m
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void H(long r7) {
            r6 = this;
            boolean r0 = Y.d.c0(r7)
            c0.o r1 = r6.f3861d
            if (r0 == 0) goto L31
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 28
            if (r7 < r8) goto L12
            A0.z.i(r1)
            goto L42
        L12:
            r7 = 1
            r6.f3873p = r7
            long r7 = r6.f3866i
            r0 = 32
            long r7 = r7 >> r0
            int r7 = (int) r7
            float r7 = (float) r7
            r8 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r8
            r1.setPivotX(r7)
            long r2 = r6.f3866i
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r7 = (int) r2
            float r7 = (float) r7
            float r7 = r7 / r8
            r1.setPivotY(r7)
            goto L42
        L31:
            r0 = 0
            r6.f3873p = r0
            float r0 = Y.c.d(r7)
            r1.setPivotX(r0)
            float r7 = Y.c.e(r7)
            r1.setPivotY(r7)
        L42:
            return
    }

    @Override // c0.InterfaceC0291d
    public final long I() {
            r2 = this;
            long r0 = r2.f3879v
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float J() {
            r1 = this;
            float r0 = r1.f3876s
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void K(boolean r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == 0) goto La
            boolean r2 = r3.f3868k
            if (r2 != 0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            r3.f3869l = r2
            r3.f3867j = r1
            if (r4 == 0) goto L16
            boolean r4 = r3.f3868k
            if (r4 == 0) goto L16
            r0 = r1
        L16:
            c0.o r4 = r3.f3861d
            r4.setClipToOutline(r0)
            return
    }

    @Override // c0.InterfaceC0291d
    public final int L() {
            r1 = this;
            int r0 = r1.f3871n
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float M() {
            r1 = this;
            float r0 = r1.f3881x
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final float a() {
            r1 = this;
            float r0 = r1.f3872o
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void b(float r2) {
            r1 = this;
            r1.f3882y = r2
            c0.o r0 = r1.f3861d
            r0.setRotationY(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void c(float r2) {
            r1 = this;
            r1.f3876s = r2
            c0.o r0 = r1.f3861d
            r0.setTranslationX(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void d(float r2) {
            r1 = this;
            r1.f3872o = r2
            c0.o r0 = r1.f3861d
            r0.setAlpha(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void e(float r2) {
            r1 = this;
            r1.f3875r = r2
            c0.o r0 = r1.f3861d
            r0.setScaleY(r2)
            return
    }

    public final void f(int r6) {
            r5 = this;
            r0 = 1
            boolean r1 = Y.h.n(r6, r0)
            r2 = 2
            r3 = 0
            c0.o r4 = r5.f3861d
            if (r1 == 0) goto Lf
            r4.setLayerType(r2, r3)
            goto L1e
        Lf:
            boolean r6 = Y.h.n(r6, r2)
            r1 = 0
            if (r6 == 0) goto L1b
            r4.setLayerType(r1, r3)
            r0 = r1
            goto L1e
        L1b:
            r4.setLayerType(r1, r3)
        L1e:
            r4.setCanUseCompositingLayer$ui_graphics_release(r0)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void g() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Lb
            c0.o r0 = r2.f3861d
            A0.n.r(r0)
        Lb:
            return
    }

    public final boolean h() {
            r1 = this;
            boolean r0 = r1.f3869l
            if (r0 != 0) goto Lf
            c0.o r0 = r1.f3861d
            boolean r0 = r0.getClipToOutline()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void i(float r2) {
            r1 = this;
            r1.f3883z = r2
            c0.o r0 = r1.f3861d
            r0.setRotation(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void j(float r2) {
            r1 = this;
            r1.f3877t = r2
            c0.o r0 = r1.f3861d
            r0.setTranslationY(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void k(float r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.f3862e
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.densityDpi
            float r0 = (float) r0
            float r2 = r2 * r0
            c0.o r0 = r1.f3861d
            r0.setCameraDistance(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void m(float r2) {
            r1 = this;
            r1.f3874q = r2
            c0.o r0 = r1.f3861d
            r0.setScaleX(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void n(float r2) {
            r1 = this;
            r1.f3881x = r2
            c0.o r0 = r1.f3861d
            r0.setRotationX(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void o() {
            r2 = this;
            d0.a r0 = r2.f3859b
            c0.o r1 = r2.f3861d
            r0.removeViewInLayout(r1)
            return
    }

    @Override // c0.InterfaceC0291d
    public final void p(int r3) {
            r2 = this;
            r2.f3871n = r3
            r0 = 1
            boolean r3 = Y.h.n(r3, r0)
            if (r3 != 0) goto L19
            r3 = 3
            int r1 = r2.f3870m
            boolean r3 = Z.J.m(r1, r3)
            if (r3 != 0) goto L13
            goto L19
        L13:
            int r3 = r2.f3871n
            r2.f(r3)
            goto L1c
        L19:
            r2.f(r0)
        L1c:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void q(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L11
            r2.f3880w = r3
            int r3 = Z.J.B(r3)
            c0.o r4 = r2.f3861d
            A0.z.j(r4, r3)
        L11:
            return
    }

    @Override // c0.InterfaceC0291d
    public final float r() {
            r1 = this;
            float r0 = r1.f3874q
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final android.graphics.Matrix s() {
            r1 = this;
            c0.o r0 = r1.f3861d
            android.graphics.Matrix r0 = r0.getMatrix()
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void t(float r2) {
            r1 = this;
            r1.f3878u = r2
            c0.o r0 = r1.f3861d
            r0.setElevation(r2)
            return
    }

    @Override // c0.InterfaceC0291d
    public final float u() {
            r1 = this;
            float r0 = r1.f3877t
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void v(Z.InterfaceC0215p r5) {
            r4 = this;
            boolean r0 = r4.f3867j
            c0.o r1 = r4.f3861d
            if (r0 == 0) goto L28
            boolean r0 = r4.h()
            if (r0 == 0) goto L24
            boolean r0 = r4.f3868k
            if (r0 != 0) goto L24
            android.graphics.Rect r0 = r4.f3863f
            r2 = 0
            r0.left = r2
            r0.top = r2
            int r2 = r1.getWidth()
            r0.right = r2
            int r2 = r1.getHeight()
            r0.bottom = r2
            goto L25
        L24:
            r0 = 0
        L25:
            r1.setClipBounds(r0)
        L28:
            android.graphics.Canvas r0 = Z.AbstractC0203d.a(r5)
            boolean r0 = r0.isHardwareAccelerated()
            if (r0 == 0) goto L3b
            long r2 = r1.getDrawingTime()
            d0.a r0 = r4.f3859b
            r0.a(r5, r1, r2)
        L3b:
            return
    }

    @Override // c0.InterfaceC0291d
    public final void w(int r6, int r7, long r8) {
            r5 = this;
            long r0 = r5.f3866i
            boolean r0 = L0.j.a(r0, r8)
            c0.o r1 = r5.f3861d
            if (r0 != 0) goto L39
            boolean r0 = r5.h()
            if (r0 == 0) goto L13
            r0 = 1
            r5.f3867j = r0
        L13:
            r0 = 32
            long r2 = r8 >> r0
            int r0 = (int) r2
            int r2 = r6 + r0
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r8
            int r3 = (int) r3
            int r4 = r7 + r3
            r1.layout(r6, r7, r2, r4)
            r5.f3866i = r8
            boolean r8 = r5.f3873p
            if (r8 == 0) goto L4b
            float r8 = (float) r0
            r9 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r9
            r1.setPivotX(r8)
            float r8 = (float) r3
            float r8 = r8 / r9
            r1.setPivotY(r8)
            goto L4b
        L39:
            int r8 = r5.f3864g
            if (r8 == r6) goto L42
            int r8 = r6 - r8
            r1.offsetLeftAndRight(r8)
        L42:
            int r8 = r5.f3865h
            if (r8 == r7) goto L4b
            int r8 = r7 - r8
            r1.offsetTopAndBottom(r8)
        L4b:
            r5.f3864g = r6
            r5.f3865h = r7
            return
    }

    @Override // c0.InterfaceC0291d
    public final float x() {
            r1 = this;
            float r0 = r1.f3882y
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final long y() {
            r2 = this;
            long r0 = r2.f3880w
            return r0
    }

    @Override // c0.InterfaceC0291d
    public final void z(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L11
            r2.f3879v = r3
            int r3 = Z.J.B(r3)
            c0.o r4 = r2.f3861d
            A0.z.p(r4, r3)
        L11:
            return
    }
}
