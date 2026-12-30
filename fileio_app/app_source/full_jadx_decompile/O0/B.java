package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B extends r0.AbstractC0808a {

    /* renamed from: A  reason: collision with root package name */
    public java.lang.Object f2279A;
    public final G.C0102j0 B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f2280C;

    /* renamed from: D  reason: collision with root package name */
    public final int[] f2281D;

    /* renamed from: l  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f2282l;

    /* renamed from: m  reason: collision with root package name */
    public O0.F f2283m;

    /* renamed from: n  reason: collision with root package name */
    public java.lang.String f2284n;

    /* renamed from: o  reason: collision with root package name */
    public final android.view.View f2285o;

    /* renamed from: p  reason: collision with root package name */
    public final O0.D f2286p;

    /* renamed from: q  reason: collision with root package name */
    public final android.view.WindowManager f2287q;

    /* renamed from: r  reason: collision with root package name */
    public final android.view.WindowManager.LayoutParams f2288r;

    /* renamed from: s  reason: collision with root package name */
    public O0.E f2289s;

    /* renamed from: t  reason: collision with root package name */
    public L0.k f2290t;

    /* renamed from: u  reason: collision with root package name */
    public final G.C0102j0 f2291u;

    /* renamed from: v  reason: collision with root package name */
    public final G.C0102j0 f2292v;

    /* renamed from: w  reason: collision with root package name */
    public L0.i f2293w;

    /* renamed from: x  reason: collision with root package name */
    public final G.F f2294x;

    /* renamed from: y  reason: collision with root package name */
    public final android.graphics.Rect f2295y;

    /* renamed from: z  reason: collision with root package name */
    public final Q.v f2296z;

    public B(kotlin.jvm.functions.Function0 r3, O0.F r4, java.lang.String r5, android.view.View r6, L0.b r7, O0.E r8, java.util.UUID r9) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lc
            O0.C r0 = new O0.C
            r0.<init>()
            goto L11
        Lc:
            O0.D r0 = new O0.D
            r0.<init>()
        L11:
            android.content.Context r1 = r6.getContext()
            r2.<init>(r1)
            r2.f2282l = r3
            r2.f2283m = r4
            r2.f2284n = r5
            r2.f2285o = r6
            r2.f2286p = r0
            android.content.Context r3 = r6.getContext()
            java.lang.String r4 = "window"
            java.lang.Object r3 = r3.getSystemService(r4)
            java.lang.String r4 = "null cannot be cast to non-null type android.view.WindowManager"
            D1.i.c(r3, r4)
            android.view.WindowManager r3 = (android.view.WindowManager) r3
            r2.f2287q = r3
            android.view.WindowManager$LayoutParams r3 = new android.view.WindowManager$LayoutParams
            r3.<init>()
            r4 = 8388659(0x800033, float:1.1755015E-38)
            r3.gravity = r4
            O0.F r4 = r2.f2283m
            boolean r5 = O0.o.b(r6)
            boolean r0 = r4.f2298b
            int r4 = r4.f2297a
            if (r0 == 0) goto L50
            if (r5 == 0) goto L50
            r4 = r4 | 8192(0x2000, float:1.148E-41)
            goto L56
        L50:
            if (r0 == 0) goto L56
            if (r5 != 0) goto L56
            r4 = r4 & (-8193(0xffffffffffffdfff, float:NaN))
        L56:
            r3.flags = r4
            r4 = 1002(0x3ea, float:1.404E-42)
            r3.type = r4
            android.os.IBinder r4 = r6.getApplicationWindowToken()
            r3.token = r4
            r4 = -2
            r3.width = r4
            r3.height = r4
            r4 = -3
            r3.format = r4
            android.content.Context r4 = r6.getContext()
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131361804(0x7f0a000c, float:1.834337E38)
            java.lang.String r4 = r4.getString(r5)
            r3.setTitle(r4)
            r2.f2288r = r3
            r2.f2289s = r8
            L0.k r3 = L0.k.f1917d
            r2.f2290t = r3
            G.W r3 = G.W.f1429i
            r4 = 0
            G.j0 r5 = G.C0089d.J(r4, r3)
            r2.f2291u = r5
            G.j0 r4 = G.C0089d.J(r4, r3)
            r2.f2292v = r4
            A.K r4 = new A.K
            r5 = 9
            r4.<init>(r5, r2)
            G.F r4 = G.C0089d.B(r4)
            r2.f2294x = r4
            r4 = 8
            float r4 = (float) r4
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r2.f2295y = r5
            Q.v r5 = new Q.v
            O0.k r8 = new O0.k
            r0 = 2
            r8.<init>(r2, r0)
            r5.<init>(r8)
            r2.f2296z = r5
            r5 = 16908290(0x1020002, float:2.3877235E-38)
            r2.setId(r5)
            androidx.lifecycle.u r5 = androidx.lifecycle.J.d(r6)
            androidx.lifecycle.J.h(r2, r5)
            androidx.lifecycle.U r5 = androidx.lifecycle.J.e(r6)
            r8 = 2131034198(0x7f050056, float:1.7678907E38)
            r2.setTag(r8, r5)
            k1.g r5 = Y.h.t(r6)
            r6 = 2131034197(0x7f050055, float:1.7678905E38)
            r2.setTag(r6, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Popup:"
            r5.<init>(r6)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r6 = 2131034154(0x7f05002a, float:1.7678818E38)
            r2.setTag(r6, r5)
            r5 = 0
            r2.setClipChildren(r5)
            float r4 = r7.H(r4)
            r2.setElevation(r4)
            O0.x r4 = new O0.x
            r5 = 1
            r4.<init>(r5)
            r2.setOutlineProvider(r4)
            O.o r4 = O0.t.f2358a
            G.j0 r3 = G.C0089d.J(r4, r3)
            r2.B = r3
            r3 = 2
            int[] r3 = new int[r3]
            r2.f2281D = r3
            return
    }

    public static final /* synthetic */ o0.InterfaceC0564p g(O0.B r0) {
            o0.p r0 = r0.getParentLayoutCoordinates()
            return r0
    }

    private final kotlin.jvm.functions.Function2<G.C0113p, java.lang.Integer, r1.C0871m> getContent() {
            r1 = this;
            G.j0 r0 = r1.B
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    private final int getDisplayHeight() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.screenHeightDp
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
    }

    private final int getDisplayWidth() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.screenWidthDp
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
            return
    }

    private final o0.InterfaceC0564p getParentLayoutCoordinates() {
            r1 = this;
            G.j0 r0 = r1.f2292v
            java.lang.Object r0 = r0.getValue()
            o0.p r0 = (o0.InterfaceC0564p) r0
            return r0
    }

    private final void setContent(kotlin.jvm.functions.Function2<? super G.C0113p, ? super java.lang.Integer, r1.C0871m> r2) {
            r1 = this;
            G.j0 r0 = r1.B
            r0.setValue(r2)
            return
    }

    private final void setParentLayoutCoordinates(o0.InterfaceC0564p r2) {
            r1 = this;
            G.j0 r0 = r1.f2292v
            r0.setValue(r2)
            return
    }

    @Override // r0.AbstractC0808a
    public final void a(int r3, G.C0113p r4) {
            r2 = this;
            r0 = -857613600(0xffffffffcce1dae0, float:-1.1841306E8)
            r4.W(r0)
            r0 = r3 & 6
            r1 = 2
            if (r0 != 0) goto L16
            boolean r0 = r4.h(r2)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = r1
        L14:
            r0 = r0 | r3
            goto L17
        L16:
            r0 = r3
        L17:
            r0 = r0 & 3
            if (r0 != r1) goto L26
            boolean r0 = r4.B()
            if (r0 != 0) goto L22
            goto L26
        L22:
            r4.P()
            goto L32
        L26:
            kotlin.jvm.functions.Function2 r0 = r2.getContent()
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r4, r1)
        L32:
            G.s0 r4 = r4.t()
            if (r4 == 0) goto L40
            O0.u r0 = new O0.u
            r1 = 1
            r0.<init>(r3, r1, r2)
            r4.f1552d = r0
        L40:
            return
    }

    @Override // r0.AbstractC0808a
    public final void d(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.d(r1, r2, r3, r4, r5)
            O0.F r1 = r0.f2283m
            r1.getClass()
            r1 = 0
            android.view.View r1 = r0.getChildAt(r1)
            if (r1 != 0) goto L10
            return
        L10:
            android.view.WindowManager$LayoutParams r2 = r0.f2288r
            int r3 = r1.getMeasuredWidth()
            r2.width = r3
            int r1 = r1.getMeasuredHeight()
            r2.height = r1
            O0.D r1 = r0.f2286p
            r1.getClass()
            android.view.WindowManager r1 = r0.f2287q
            r1.updateViewLayout(r0, r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r3) {
            r2 = this;
            int r0 = r3.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L4f
            O0.F r0 = r2.f2283m
            boolean r0 = r0.f2299c
            if (r0 == 0) goto L4f
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 != 0) goto L18
            boolean r3 = super.dispatchKeyEvent(r3)
            return r3
        L18:
            int r0 = r3.getAction()
            r1 = 1
            if (r0 != 0) goto L2f
            int r0 = r3.getRepeatCount()
            if (r0 != 0) goto L2f
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 == 0) goto L2e
            r0.startTracking(r3, r2)
        L2e:
            return r1
        L2f:
            int r0 = r3.getAction()
            if (r0 != r1) goto L4f
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 == 0) goto L4f
            boolean r0 = r0.isTracking(r3)
            if (r0 == 0) goto L4f
            boolean r0 = r3.isCanceled()
            if (r0 != 0) goto L4f
            kotlin.jvm.functions.Function0 r3 = r2.f2282l
            if (r3 == 0) goto L4e
            r3.invoke()
        L4e:
            return r1
        L4f:
            boolean r3 = super.dispatchKeyEvent(r3)
            return r3
    }

    @Override // r0.AbstractC0808a
    public final void e(int r2, int r3) {
            r1 = this;
            O0.F r2 = r1.f2283m
            r2.getClass()
            int r2 = r1.getDisplayWidth()
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r3)
            int r0 = r1.getDisplayHeight()
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            super.e(r2, r3)
            return
    }

    public final boolean getCanCalculatePosition() {
            r1 = this;
            G.F r0 = r1.f2294x
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final android.view.WindowManager.LayoutParams getParams$ui_release() {
            r1 = this;
            android.view.WindowManager$LayoutParams r0 = r1.f2288r
            return r0
    }

    public final L0.k getParentLayoutDirection() {
            r1 = this;
            L0.k r0 = r1.f2290t
            return r0
    }

    /* renamed from: getPopupContentSize-bOM6tXw  reason: not valid java name */
    public final L0.j m0getPopupContentSizebOM6tXw() {
            r1 = this;
            G.j0 r0 = r1.f2291u
            java.lang.Object r0 = r0.getValue()
            L0.j r0 = (L0.j) r0
            return r0
    }

    public final O0.E getPositionProvider() {
            r1 = this;
            O0.E r0 = r1.f2289s
            return r0
    }

    @Override // r0.AbstractC0808a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            boolean r0 = r1.f2280C
            return r0
    }

    public r0.AbstractC0808a getSubCompositionView() {
            r0 = this;
            return r0
    }

    public final java.lang.String getTestTag() {
            r1 = this;
            java.lang.String r0 = r1.f2284n
            return r0
    }

    public /* bridge */ /* synthetic */ android.view.View getViewRoot() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final void h(G.r r1, kotlin.jvm.functions.Function2 r2) {
            r0 = this;
            r0.setParentCompositionContext(r1)
            r0.setContent(r2)
            r1 = 1
            r0.f2280C = r1
            return
    }

    public final void i(kotlin.jvm.functions.Function0 r2, O0.F r3, java.lang.String r4, L0.k r5) {
            r1 = this;
            r1.f2282l = r2
            r1.f2284n = r4
            O0.F r2 = r1.f2283m
            boolean r2 = D1.i.a(r2, r3)
            if (r2 == 0) goto Ld
            goto L37
        Ld:
            r3.getClass()
            android.view.WindowManager$LayoutParams r2 = r1.f2288r
            r1.f2283m = r3
            android.view.View r4 = r1.f2285o
            boolean r4 = O0.o.b(r4)
            boolean r0 = r3.f2298b
            int r3 = r3.f2297a
            if (r0 == 0) goto L25
            if (r4 == 0) goto L25
            r3 = r3 | 8192(0x2000, float:1.148E-41)
            goto L2b
        L25:
            if (r0 == 0) goto L2b
            if (r4 != 0) goto L2b
            r3 = r3 & (-8193(0xffffffffffffdfff, float:NaN))
        L2b:
            r2.flags = r3
            O0.D r3 = r1.f2286p
            r3.getClass()
            android.view.WindowManager r3 = r1.f2287q
            r3.updateViewLayout(r1, r2)
        L37:
            int r2 = r5.ordinal()
            if (r2 == 0) goto L47
            r3 = 1
            if (r2 != r3) goto L41
            goto L48
        L41:
            M1.o r2 = new M1.o
            r2.<init>()
            throw r2
        L47:
            r3 = 0
        L48:
            super.setLayoutDirection(r3)
            return
    }

    public final void j() {
            r9 = this;
            o0.p r0 = r9.getParentLayoutCoordinates()
            if (r0 == 0) goto L54
            boolean r1 = r0.r()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L11
            goto L54
        L11:
            long r1 = r0.L()
            r3 = 0
            long r3 = r0.m(r3)
            float r0 = Y.c.d(r3)
            int r0 = java.lang.Math.round(r0)
            float r3 = Y.c.e(r3)
            int r3 = java.lang.Math.round(r3)
            long r3 = a.AbstractC0220a.d(r0, r3)
            L0.i r0 = new L0.i
            r5 = 32
            long r6 = r3 >> r5
            int r6 = (int) r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            int r3 = (int) r3
            long r4 = r1 >> r5
            int r4 = (int) r4
            int r4 = r4 + r6
            long r1 = r1 & r7
            int r1 = (int) r1
            int r1 = r1 + r3
            r0.<init>(r6, r3, r4, r1)
            L0.i r1 = r9.f2293w
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L54
            r9.f2293w = r0
            r9.l()
        L54:
            return
    }

    public final void k(o0.InterfaceC0564p r1) {
            r0 = this;
            r0.setParentLayoutCoordinates(r1)
            r0.j()
            return
    }

    public final void l() {
            r14 = this;
            L0.i r3 = r14.f2293w
            if (r3 != 0) goto L5
            return
        L5:
            L0.j r0 = r14.m0getPopupContentSizebOM6tXw()
            if (r0 == 0) goto L68
            O0.D r8 = r14.f2286p
            r8.getClass()
            android.view.View r1 = r14.f2285o
            android.graphics.Rect r2 = r14.f2295y
            r1.getWindowVisibleDisplayFrame(r2)
            int r1 = r2.left
            int r4 = r2.top
            int r5 = r2.right
            int r2 = r2.bottom
            int r5 = r5 - r1
            int r2 = r2 - r4
            long r9 = i0.c.c(r5, r2)
            D1.s r11 = new D1.s
            r11.<init>()
            r1 = 0
            r11.f942d = r1
            O0.d r12 = O0.C0163d.f2316k
            O0.A r13 = new O0.A
            long r6 = r0.f1916a
            r0 = r13
            r1 = r11
            r2 = r14
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r6)
            Q.v r0 = r14.f2296z
            r0.c(r14, r12, r13)
            android.view.WindowManager$LayoutParams r0 = r14.f2288r
            long r1 = r11.f942d
            r3 = 32
            long r4 = r1 >> r3
            int r4 = (int) r4
            r0.x = r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            r0.y = r1
            O0.F r1 = r14.f2283m
            boolean r1 = r1.f2301e
            if (r1 == 0) goto L63
            long r1 = r9 >> r3
            int r1 = (int) r1
            long r2 = r9 & r4
            int r2 = (int) r2
            r8.a(r14, r1, r2)
        L63:
            android.view.WindowManager r1 = r14.f2287q
            r1.updateViewLayout(r14, r0)
        L68:
            return
    }

    @Override // r0.AbstractC0808a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            Q.v r0 = r2.f2296z
            r0.d()
            O0.F r0 = r2.f2283m
            boolean r0 = r0.f2299c
            if (r0 == 0) goto L26
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto L15
            goto L26
        L15:
            java.lang.Object r0 = r2.f2279A
            if (r0 != 0) goto L21
            kotlin.jvm.functions.Function0 r0 = r2.f2282l
            android.window.OnBackInvokedCallback r0 = O0.q.a(r0)
            r2.f2279A = r0
        L21:
            java.lang.Object r0 = r2.f2279A
            O0.q.b(r2, r0)
        L26:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            Q.v r0 = r2.f2296z
            Q.h r1 = r0.f2682g
            if (r1 == 0) goto Lc
            r1.a()
        Lc:
            r0.b()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L1a
            java.lang.Object r0 = r2.f2279A
            O0.q.c(r2, r0)
        L1a:
            r0 = 0
            r2.f2279A = r0
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            O0.F r0 = r4.f2283m
            boolean r0 = r0.f2300d
            if (r0 != 0) goto Lb
            boolean r5 = super.onTouchEvent(r5)
            return r5
        Lb:
            r0 = 1
            if (r5 == 0) goto L47
            int r1 = r5.getAction()
            if (r1 != 0) goto L47
            float r1 = r5.getX()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L3f
            float r1 = r5.getX()
            int r3 = r4.getWidth()
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L3f
            float r1 = r5.getY()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L3f
            float r1 = r5.getY()
            int r2 = r4.getHeight()
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L47
        L3f:
            kotlin.jvm.functions.Function0 r5 = r4.f2282l
            if (r5 == 0) goto L46
            r5.invoke()
        L46:
            return r0
        L47:
            if (r5 == 0) goto L58
            int r1 = r5.getAction()
            r2 = 4
            if (r1 != r2) goto L58
            kotlin.jvm.functions.Function0 r5 = r4.f2282l
            if (r5 == 0) goto L57
            r5.invoke()
        L57:
            return r0
        L58:
            boolean r5 = super.onTouchEvent(r5)
            return r5
    }

    @Override // android.view.View
    public void setLayoutDirection(int r1) {
            r0 = this;
            return
    }

    public final void setParentLayoutDirection(L0.k r1) {
            r0 = this;
            r0.f2290t = r1
            return
    }

    /* renamed from: setPopupContentSize-fhxjrPA  reason: not valid java name */
    public final void m1setPopupContentSizefhxjrPA(L0.j r2) {
            r1 = this;
            G.j0 r0 = r1.f2291u
            r0.setValue(r2)
            return
    }

    public final void setPositionProvider(O0.E r1) {
            r0 = this;
            r0.f2289s = r1
            return
    }

    public final void setTestTag(java.lang.String r1) {
            r0 = this;
            r0.f2284n = r1
            return
    }
}
