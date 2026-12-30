package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y0 extends android.view.View implements q0.e0 {

    /* renamed from: s  reason: collision with root package name */
    public static final O0.x f6728s = null;

    /* renamed from: t  reason: collision with root package name */
    public static java.lang.reflect.Method f6729t;

    /* renamed from: u  reason: collision with root package name */
    public static java.lang.reflect.Field f6730u;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f6731v;

    /* renamed from: w  reason: collision with root package name */
    public static boolean f6732w;

    /* renamed from: d  reason: collision with root package name */
    public final r0.C0851w f6733d;

    /* renamed from: e  reason: collision with root package name */
    public final r0.C0844s0 f6734e;

    /* renamed from: f  reason: collision with root package name */
    public D.C0075z f6735f;

    /* renamed from: g  reason: collision with root package name */
    public A.K f6736g;

    /* renamed from: h  reason: collision with root package name */
    public final r0.E0 f6737h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6738i;

    /* renamed from: j  reason: collision with root package name */
    public android.graphics.Rect f6739j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6740k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f6741l;

    /* renamed from: m  reason: collision with root package name */
    public final Z.C0216q f6742m;

    /* renamed from: n  reason: collision with root package name */
    public final r0.B0 f6743n;

    /* renamed from: o  reason: collision with root package name */
    public long f6744o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6745p;

    /* renamed from: q  reason: collision with root package name */
    public final long f6746q;

    /* renamed from: r  reason: collision with root package name */
    public int f6747r;

    static {
            O0.x r0 = new O0.x
            r1 = 3
            r0.<init>(r1)
            r0.Y0.f6728s = r0
            return
    }

    public Y0(r0.C0851w r2, r0.C0844s0 r3, D.C0075z r4, A.K r5) {
            r1 = this;
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0)
            r1.f6733d = r2
            r1.f6734e = r3
            r1.f6735f = r4
            r1.f6736g = r5
            r0.E0 r2 = new r0.E0
            r2.<init>()
            r1.f6737h = r2
            Z.q r2 = new Z.q
            r2.<init>()
            r1.f6742m = r2
            r0.B0 r2 = new r0.B0
            r0.H r4 = r0.H.f6599i
            r2.<init>(r4)
            r1.f6743n = r2
            long r4 = Z.T.f3252b
            r1.f6744o = r4
            r2 = 1
            r1.f6745p = r2
            r2 = 0
            r1.setWillNotDraw(r2)
            r3.addView(r1)
            int r2 = android.view.View.generateViewId()
            long r2 = (long) r2
            r1.f6746q = r2
            return
    }

    private final Z.I getManualClipPath() {
            r2 = this;
            boolean r0 = r2.getClipToOutline()
            if (r0 == 0) goto L13
            r0.E0 r0 = r2.f6737h
            boolean r1 = r0.f6581g
            if (r1 != 0) goto Ld
            goto L13
        Ld:
            r0.d()
            Z.I r0 = r0.f6579e
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    private final void setInvalidated(boolean r2) {
            r1 = this;
            boolean r0 = r1.f6740k
            if (r2 == r0) goto Lb
            r1.f6740k = r2
            r0.w r0 = r1.f6733d
            r0.v(r1, r2)
        Lb:
            return
    }

    @Override // q0.e0
    public final void a(Z.InterfaceC0215p r3, c0.C0289b r4) {
            r2 = this;
            float r4 = r2.getElevation()
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto Lb
            r4 = 1
            goto Lc
        Lb:
            r4 = 0
        Lc:
            r2.f6741l = r4
            if (r4 == 0) goto L13
            r3.o()
        L13:
            r0.s0 r4 = r2.f6734e
            long r0 = r2.getDrawingTime()
            r4.a(r3, r2, r0)
            boolean r4 = r2.f6741l
            if (r4 == 0) goto L23
            r3.j()
        L23:
            return
    }

    @Override // q0.e0
    public final void b(Z.L r15) {
            r14 = this;
            int r0 = r15.f3207d
            int r1 = r14.f6747r
            r0 = r0 | r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L29
            long r1 = r15.f3220q
            r14.f6744o = r1
            float r1 = Z.T.b(r1)
            int r2 = r14.getWidth()
            float r2 = (float) r2
            float r1 = r1 * r2
            r14.setPivotX(r1)
            long r1 = r14.f6744o
            float r1 = Z.T.c(r1)
            int r2 = r14.getHeight()
            float r2 = (float) r2
            float r1 = r1 * r2
            r14.setPivotY(r1)
        L29:
            r1 = r0 & 1
            if (r1 == 0) goto L32
            float r1 = r15.f3208e
            r14.setScaleX(r1)
        L32:
            r1 = r0 & 2
            if (r1 == 0) goto L3b
            float r1 = r15.f3209f
            r14.setScaleY(r1)
        L3b:
            r1 = r0 & 4
            if (r1 == 0) goto L44
            float r1 = r15.f3210g
            r14.setAlpha(r1)
        L44:
            r1 = r0 & 8
            if (r1 == 0) goto L4d
            float r1 = r15.f3211h
            r14.setTranslationX(r1)
        L4d:
            r1 = r0 & 16
            if (r1 == 0) goto L56
            float r1 = r15.f3212i
            r14.setTranslationY(r1)
        L56:
            r1 = r0 & 32
            if (r1 == 0) goto L5f
            float r1 = r15.f3213j
            r14.setElevation(r1)
        L5f:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L68
            float r1 = r15.f3218o
            r14.setRotation(r1)
        L68:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L71
            float r1 = r15.f3216m
            r14.setRotationX(r1)
        L71:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L7a
            float r1 = r15.f3217n
            r14.setRotationY(r1)
        L7a:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L83
            float r1 = r15.f3219p
            r14.setCameraDistancePx(r1)
        L83:
            Z.I r1 = r14.getManualClipPath()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L8d
            r1 = r2
            goto L8e
        L8d:
            r1 = r3
        L8e:
            boolean r4 = r15.f3222s
            E0.a r5 = Z.J.f3203a
            if (r4 == 0) goto L9a
            Z.O r6 = r15.f3221r
            if (r6 == r5) goto L9a
            r10 = r2
            goto L9b
        L9a:
            r10 = r3
        L9b:
            r6 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r6 == 0) goto Lb0
            if (r4 == 0) goto La7
            Z.O r4 = r15.f3221r
            if (r4 != r5) goto La7
            r4 = r2
            goto La8
        La7:
            r4 = r3
        La8:
            r14.f6738i = r4
            r14.m()
            r14.setClipToOutline(r10)
        Lb0:
            Z.H r8 = r15.f3227x
            float r9 = r15.f3210g
            float r11 = r15.f3213j
            long r12 = r15.f3224u
            r0.E0 r7 = r14.f6737h
            boolean r4 = r7.c(r8, r9, r10, r11, r12)
            r0.E0 r5 = r14.f6737h
            boolean r6 = r5.f6580f
            r7 = 0
            if (r6 == 0) goto Ld2
            android.graphics.Outline r5 = r5.b()
            if (r5 == 0) goto Lce
            O0.x r5 = r0.Y0.f6728s
            goto Lcf
        Lce:
            r5 = r7
        Lcf:
            r14.setOutlineProvider(r5)
        Ld2:
            Z.I r5 = r14.getManualClipPath()
            if (r5 == 0) goto Lda
            r5 = r2
            goto Ldb
        Lda:
            r5 = r3
        Ldb:
            if (r1 != r5) goto Le1
            if (r5 == 0) goto Le4
            if (r4 == 0) goto Le4
        Le1:
            r14.invalidate()
        Le4:
            boolean r1 = r14.f6741l
            if (r1 != 0) goto Lf8
            float r1 = r14.getElevation()
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto Lf8
            A.K r1 = r14.f6736g
            if (r1 == 0) goto Lf8
            r1.invoke()
        Lf8:
            r1 = r0 & 7963(0x1f1b, float:1.1159E-41)
            if (r1 == 0) goto L101
            r0.B0 r1 = r14.f6743n
            r1.c()
        L101:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r1 < r4) goto L123
            r4 = r0 & 64
            r0.a1 r5 = r0.a1.f6757a
            if (r4 == 0) goto L116
            long r8 = r15.f3214k
            int r4 = Z.J.B(r8)
            r5.a(r14, r4)
        L116:
            r4 = r0 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L123
            long r8 = r15.f3215l
            int r4 = Z.J.B(r8)
            r5.b(r14, r4)
        L123:
            r4 = 31
            if (r1 < r4) goto L131
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L131
            r0.b1 r1 = r0.b1.f6772a
            r1.a(r14, r7)
        L131:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L154
            int r0 = r15.f3223t
            boolean r1 = Z.J.n(r0, r2)
            r4 = 2
            if (r1 == 0) goto L144
            r14.setLayerType(r4, r7)
            goto L152
        L144:
            boolean r0 = Z.J.n(r0, r4)
            if (r0 == 0) goto L14f
            r14.setLayerType(r3, r7)
            r2 = r3
            goto L152
        L14f:
            r14.setLayerType(r3, r7)
        L152:
            r14.f6745p = r2
        L154:
            int r15 = r15.f3207d
            r14.f6747r = r15
            return
    }

    @Override // q0.e0
    public final void c(float[] r2) {
            r1 = this;
            r0.B0 r0 = r1.f6743n
            float[] r0 = r0.a(r1)
            if (r0 == 0) goto Lb
            Z.D.g(r2, r0)
        Lb:
            return
    }

    @Override // q0.e0
    public final void d() {
            r2 = this;
            r0 = 0
            r2.setInvalidated(r0)
            r0.w r0 = r2.f6733d
            r1 = 1
            r0.B = r1
            r1 = 0
            r2.f6735f = r1
            r2.f6736g = r1
            r0.D(r2)
            r0.s0 r0 = r2.f6734e
            r0.removeViewInLayout(r2)
            return
    }

    @Override // android.view.View
    public final void dispatchDraw(android.graphics.Canvas r7) {
            r6 = this;
            Z.q r0 = r6.f6742m
            Z.c r1 = r0.f3281a
            android.graphics.Canvas r2 = r1.f3257a
            r1.f3257a = r7
            Z.I r3 = r6.getManualClipPath()
            r4 = 0
            if (r3 != 0) goto L18
            boolean r7 = r7.isHardwareAccelerated()
            if (r7 != 0) goto L16
            goto L18
        L16:
            r7 = r4
            goto L21
        L18:
            r1.h()
            r0.E0 r7 = r6.f6737h
            r7.a(r1)
            r7 = 1
        L21:
            D.z r3 = r6.f6735f
            if (r3 == 0) goto L29
            r5 = 0
            r3.invoke(r1, r5)
        L29:
            if (r7 == 0) goto L2e
            r1.b()
        L2e:
            Z.c r7 = r0.f3281a
            r7.f3257a = r2
            r6.setInvalidated(r4)
            return
    }

    @Override // q0.e0
    public final long e(long r2, boolean r4) {
            r1 = this;
            r0.B0 r0 = r1.f6743n
            if (r4 == 0) goto L15
            float[] r4 = r0.a(r1)
            if (r4 == 0) goto Lf
            long r2 = Z.D.b(r2, r4)
            goto L1d
        Lf:
            r2 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            goto L1d
        L15:
            float[] r4 = r0.b(r1)
            long r2 = Z.D.b(r2, r4)
        L1d:
            return r2
    }

    @Override // q0.e0
    public final void f(long r4) {
            r3 = this;
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            int r1 = r3.getLeft()
            r0.B0 r2 = r3.f6743n
            if (r0 == r1) goto L18
            int r1 = r3.getLeft()
            int r0 = r0 - r1
            r3.offsetLeftAndRight(r0)
            r2.c()
        L18:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            int r4 = (int) r4
            int r5 = r3.getTop()
            if (r4 == r5) goto L30
            int r5 = r3.getTop()
            int r4 = r4 - r5
            r3.offsetTopAndBottom(r4)
            r2.c()
        L30:
            return
    }

    @Override // android.view.View
    public final void forceLayout() {
            r0 = this;
            return
    }

    @Override // q0.e0
    public final void g() {
            r1 = this;
            boolean r0 = r1.f6740k
            if (r0 == 0) goto Lf
            boolean r0 = r0.Y0.f6732w
            if (r0 != 0) goto Lf
            r0.Q.r(r1)
            r0 = 0
            r1.setInvalidated(r0)
        Lf:
            return
    }

    public final float getCameraDistancePx() {
            r2 = this;
            float r0 = r2.getCameraDistance()
            android.content.res.Resources r1 = r2.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
    }

    public final r0.C0844s0 getContainer() {
            r1 = this;
            r0.s0 r0 = r1.f6734e
            return r0
    }

    public long getLayerId() {
            r2 = this;
            long r0 = r2.f6746q
            return r0
    }

    public final r0.C0851w getOwnerView() {
            r1 = this;
            r0.w r0 = r1.f6733d
            return r0
    }

    public long getOwnerViewId() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Ld
            r0.w r0 = r2.f6733d
            long r0 = r0.X0.a(r0)
            goto Lf
        Ld:
            r0 = -1
        Lf:
            return r0
    }

    @Override // q0.e0
    public final void h(long r4) {
            r3 = this;
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            int r5 = r3.getWidth()
            if (r0 != r5) goto L18
            int r5 = r3.getHeight()
            if (r4 == r5) goto L5a
        L18:
            long r1 = r3.f6744o
            float r5 = Z.T.b(r1)
            float r1 = (float) r0
            float r5 = r5 * r1
            r3.setPivotX(r5)
            long r1 = r3.f6744o
            float r5 = Z.T.c(r1)
            float r1 = (float) r4
            float r5 = r5 * r1
            r3.setPivotY(r5)
            r0.E0 r5 = r3.f6737h
            android.graphics.Outline r5 = r5.b()
            if (r5 == 0) goto L39
            O0.x r5 = r0.Y0.f6728s
            goto L3a
        L39:
            r5 = 0
        L3a:
            r3.setOutlineProvider(r5)
            int r5 = r3.getLeft()
            int r1 = r3.getTop()
            int r2 = r3.getLeft()
            int r2 = r2 + r0
            int r0 = r3.getTop()
            int r0 = r0 + r4
            r3.layout(r5, r1, r2, r0)
            r3.m()
            r0.B0 r4 = r3.f6743n
            r4.c()
        L5a:
            return
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
            r1 = this;
            boolean r0 = r1.f6745p
            return r0
    }

    @Override // q0.e0
    public final void i(float[] r2) {
            r1 = this;
            r0.B0 r0 = r1.f6743n
            float[] r0 = r0.b(r1)
            Z.D.g(r2, r0)
            return
    }

    @Override // android.view.View, q0.e0
    public final void invalidate() {
            r1 = this;
            boolean r0 = r1.f6740k
            if (r0 != 0) goto L10
            r0 = 1
            r1.setInvalidated(r0)
            super.invalidate()
            r0.w r0 = r1.f6733d
            r0.invalidate()
        L10:
            return
    }

    @Override // q0.e0
    public final boolean j(long r5) {
            r4 = this;
            float r0 = Y.c.d(r5)
            float r1 = Y.c.e(r5)
            boolean r2 = r4.f6738i
            r3 = 1
            if (r2 == 0) goto L2b
            r5 = 0
            int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r6 > 0) goto L29
            int r6 = r4.getWidth()
            float r6 = (float) r6
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 >= 0) goto L29
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L29
            int r5 = r4.getHeight()
            float r5 = (float) r5
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 >= 0) goto L29
            goto L2a
        L29:
            r3 = 0
        L2a:
            return r3
        L2b:
            boolean r0 = r4.getClipToOutline()
            if (r0 == 0) goto L4a
            r0.E0 r0 = r4.f6737h
            boolean r1 = r0.f6587m
            if (r1 != 0) goto L38
            goto L4a
        L38:
            Z.H r0 = r0.f6577c
            if (r0 != 0) goto L3d
            goto L4a
        L3d:
            float r1 = Y.c.d(r5)
            float r5 = Y.c.e(r5)
            r6 = 0
            boolean r3 = r0.Q.j(r0, r1, r5, r6, r6)
        L4a:
            return r3
    }

    @Override // q0.e0
    public final void k(D.C0075z r3, A.K r4) {
            r2 = this;
            r0.s0 r0 = r2.f6734e
            r0.addView(r2)
            r0 = 0
            r2.f6738i = r0
            r2.f6741l = r0
            long r0 = Z.T.f3252b
            r2.f6744o = r0
            r2.f6735f = r3
            r2.f6736g = r4
            return
    }

    @Override // q0.e0
    public final void l(Y.b r2, boolean r3) {
            r1 = this;
            r0.B0 r0 = r1.f6743n
            if (r3 == 0) goto L18
            float[] r3 = r0.a(r1)
            if (r3 == 0) goto Le
            Z.D.c(r3, r2)
            goto L1f
        Le:
            r3 = 0
            r2.f3089a = r3
            r2.f3090b = r3
            r2.f3091c = r3
            r2.f3092d = r3
            goto L1f
        L18:
            float[] r3 = r0.b(r1)
            Z.D.c(r3, r2)
        L1f:
            return
    }

    public final void m() {
            r4 = this;
            boolean r0 = r4.f6738i
            if (r0 == 0) goto L2a
            android.graphics.Rect r0 = r4.f6739j
            r1 = 0
            if (r0 != 0) goto L19
            android.graphics.Rect r0 = new android.graphics.Rect
            int r2 = r4.getWidth()
            int r3 = r4.getHeight()
            r0.<init>(r1, r1, r2, r3)
            r4.f6739j = r0
            goto L27
        L19:
            D1.i.b(r0)
            int r2 = r4.getWidth()
            int r3 = r4.getHeight()
            r0.set(r1, r1, r2, r3)
        L27:
            android.graphics.Rect r0 = r4.f6739j
            goto L2b
        L2a:
            r0 = 0
        L2b:
            r4.setClipBounds(r0)
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    public final void setCameraDistancePx(float r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.densityDpi
            float r0 = (float) r0
            float r2 = r2 * r0
            r1.setCameraDistance(r2)
            return
    }
}
