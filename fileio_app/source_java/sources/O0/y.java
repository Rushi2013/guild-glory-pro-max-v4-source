package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends android.app.Dialog implements androidx.lifecycle.InterfaceC0260u, b.H, k1.InterfaceC0413g {

    /* renamed from: d  reason: collision with root package name */
    public androidx.lifecycle.w f2370d;

    /* renamed from: e  reason: collision with root package name */
    public final k1.C0412f f2371e;

    /* renamed from: f  reason: collision with root package name */
    public final b.F f2372f;

    /* renamed from: g  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f2373g;

    /* renamed from: h  reason: collision with root package name */
    public O0.w f2374h;

    /* renamed from: i  reason: collision with root package name */
    public final android.view.View f2375i;

    /* renamed from: j  reason: collision with root package name */
    public final O0.v f2376j;

    /* renamed from: k  reason: collision with root package name */
    public final int f2377k;

    public y(kotlin.jvm.functions.Function0 r7, O0.w r8, android.view.View r9, L0.k r10, L0.b r11, java.util.UUID r12) {
            r6 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r9.getContext()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 >= r3) goto Lf
            r8.getClass()
        Lf:
            r2 = 2131427328(0x7f0b0000, float:1.847627E38)
            r0.<init>(r1, r2)
            r1 = 0
            r6.<init>(r0, r1)
            k1.f r0 = new k1.f
            r0.<init>(r6)
            r6.f2371e = r0
            b.F r0 = new b.F
            C.t r2 = new C.t
            r3 = 6
            r2.<init>(r3, r6)
            r0.<init>(r2)
            r6.f2372f = r0
            r6.f2373g = r7
            r6.f2374h = r8
            r6.f2375i = r9
            r7 = 8
            float r7 = (float) r7
            android.view.Window r8 = r6.getWindow()
            if (r8 == 0) goto Lce
            android.view.WindowManager$LayoutParams r2 = r8.getAttributes()
            int r2 = r2.softInputMode
            r2 = r2 & 240(0xf0, float:3.36E-43)
            r6.f2377k = r2
            r2 = 1
            r8.requestFeature(r2)
            r3 = 17170445(0x106000d, float:2.461195E-38)
            r8.setBackgroundDrawableResource(r3)
            O0.w r3 = r6.f2374h
            r3.getClass()
            Y.h.G(r8, r2)
            O0.v r3 = new O0.v
            android.content.Context r4 = r6.getContext()
            r3.<init>(r4, r8)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Dialog:"
            r4.<init>(r5)
            r4.append(r12)
            java.lang.String r12 = r4.toString()
            r4 = 2131034154(0x7f05002a, float:1.7678818E38)
            r3.setTag(r4, r12)
            r3.setClipChildren(r1)
            float r7 = r11.H(r7)
            r3.setElevation(r7)
            O0.x r7 = new O0.x
            r11 = 0
            r7.<init>(r11)
            r3.setOutlineProvider(r7)
            r6.f2376j = r3
            android.view.View r7 = r8.getDecorView()
            boolean r8 = r7 instanceof android.view.ViewGroup
            if (r8 == 0) goto L94
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L95
        L94:
            r7 = 0
        L95:
            if (r7 == 0) goto L9a
            b(r7)
        L9a:
            r6.setContentView(r3)
            androidx.lifecycle.u r7 = androidx.lifecycle.J.d(r9)
            androidx.lifecycle.J.h(r3, r7)
            androidx.lifecycle.U r7 = androidx.lifecycle.J.e(r9)
            r8 = 2131034198(0x7f050056, float:1.7678907E38)
            r3.setTag(r8, r7)
            k1.g r7 = Y.h.t(r9)
            r8 = 2131034197(0x7f050055, float:1.7678905E38)
            r3.setTag(r8, r7)
            kotlin.jvm.functions.Function0 r7 = r6.f2373g
            O0.w r8 = r6.f2374h
            r6.e(r7, r8, r10)
            O0.b r7 = new O0.b
            r8 = 1
            r7.<init>(r6, r8)
            b.G r8 = new b.G
            r8.<init>(r2, r7)
            r0.a(r6, r8)
            return
        Lce:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Dialog has no window"
            r7.<init>(r8)
            throw r7
    }

    public static void a(O0.y r1) {
            java.lang.String r0 = "this$0"
            D1.i.e(r1, r0)
            super.onBackPressed()
            return
    }

    public static final void b(android.view.ViewGroup r4) {
            r0 = 0
            r4.setClipChildren(r0)
            boolean r1 = r4 instanceof O0.v
            if (r1 == 0) goto L9
            return
        L9:
            int r1 = r4.getChildCount()
        Ld:
            if (r0 >= r1) goto L23
            android.view.View r2 = r4.getChildAt(r0)
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1a
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto L1b
        L1a:
            r2 = 0
        L1b:
            if (r2 == 0) goto L20
            b(r2)
        L20:
            int r0 = r0 + 1
            goto Ld
        L23:
            return
    }

    @Override // android.app.Dialog
    public final void addContentView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            java.lang.String r0 = "view"
            D1.i.e(r2, r0)
            r1.d()
            super.addContentView(r2, r3)
            return
    }

    public final androidx.lifecycle.w c() {
            r1 = this;
            androidx.lifecycle.w r0 = r1.f2370d
            if (r0 != 0) goto Lb
            androidx.lifecycle.w r0 = new androidx.lifecycle.w
            r0.<init>(r1)
            r1.f2370d = r0
        Lb:
            return r0
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
            r0 = this;
            return
    }

    public final void d() {
            r3 = this;
            android.view.Window r0 = r3.getWindow()
            D1.i.b(r0)
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window!!.decorView"
            D1.i.d(r0, r1)
            androidx.lifecycle.J.h(r0, r3)
            android.view.Window r0 = r3.getWindow()
            D1.i.b(r0)
            android.view.View r0 = r0.getDecorView()
            D1.i.d(r0, r1)
            r2 = 2131034196(0x7f050054, float:1.7678903E38)
            r0.setTag(r2, r3)
            android.view.Window r0 = r3.getWindow()
            D1.i.b(r0)
            android.view.View r0 = r0.getDecorView()
            D1.i.d(r0, r1)
            r1 = 2131034197(0x7f050055, float:1.7678905E38)
            r0.setTag(r1, r3)
            return
    }

    public final void e(kotlin.jvm.functions.Function0 r5, O0.w r6, L0.k r7) {
            r4 = this;
            r4.f2373g = r5
            r4.f2374h = r6
            r6.getClass()
            android.view.View r5 = r4.f2375i
            boolean r5 = O0.o.b(r5)
            r0 = 1
            int r1 = m.AbstractC0457g.c(r0)
            r2 = 0
            if (r1 == 0) goto L23
            if (r1 == r0) goto L22
            r5 = 2
            if (r1 != r5) goto L1c
            r5 = r2
            goto L23
        L1c:
            M1.o r5 = new M1.o
            r5.<init>()
            throw r5
        L22:
            r5 = r0
        L23:
            android.view.Window r1 = r4.getWindow()
            D1.i.b(r1)
            r3 = 8192(0x2000, float:1.148E-41)
            if (r5 == 0) goto L30
            r5 = r3
            goto L32
        L30:
            r5 = -8193(0xffffffffffffdfff, float:NaN)
        L32:
            r1.setFlags(r5, r3)
            int r5 = r7.ordinal()
            if (r5 == 0) goto L44
            if (r5 != r0) goto L3e
            goto L45
        L3e:
            M1.o r5 = new M1.o
            r5.<init>()
            throw r5
        L44:
            r0 = r2
        L45:
            O0.v r5 = r4.f2376j
            r5.setLayoutDirection(r0)
            boolean r6 = r6.f2368c
            if (r6 == 0) goto L5c
            boolean r7 = r5.f2364n
            if (r7 != 0) goto L5c
            android.view.Window r7 = r4.getWindow()
            if (r7 == 0) goto L5c
            r0 = -2
            r7.setLayout(r0, r0)
        L5c:
            r5.f2364n = r6
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 31
            if (r5 >= r6) goto L6f
            android.view.Window r5 = r4.getWindow()
            if (r5 == 0) goto L6f
            int r6 = r4.f2377k
            r5.setSoftInputMode(r6)
        L6f:
            return
    }

    @Override // androidx.lifecycle.InterfaceC0260u
    public final androidx.lifecycle.AbstractC0256p getLifecycle() {
            r1 = this;
            androidx.lifecycle.w r0 = r1.c()
            return r0
    }

    @Override // b.H
    public final b.F getOnBackPressedDispatcher() {
            r1 = this;
            b.F r0 = r1.f2372f
            return r0
    }

    @Override // k1.InterfaceC0413g
    public final k1.C0411e getSavedStateRegistry() {
            r1 = this;
            k1.f r0 = r1.f2371e
            k1.e r0 = r0.f4508b
            return r0
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
            r1 = this;
            b.F r0 = r1.f2372f
            r0.c()
            return
    }

    @Override // android.app.Dialog
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L1e
            android.window.OnBackInvokedDispatcher r0 = A0.AbstractC0032d.k(r2)
            java.lang.String r1 = "onBackInvokedDispatcher"
            D1.i.d(r0, r1)
            b.F r1 = r2.f2372f
            r1.getClass()
            r1.f3704e = r0
            boolean r0 = r1.f3706g
            r1.d(r0)
        L1e:
            k1.f r0 = r2.f2371e
            r0.b(r3)
            androidx.lifecycle.w r3 = r2.c()
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_CREATE
            r3.e(r0)
            return
    }

    @Override // android.app.Dialog
    public final android.os.Bundle onSaveInstanceState() {
            r2 = this;
            android.os.Bundle r0 = super.onSaveInstanceState()
            java.lang.String r1 = "super.onSaveInstanceState()"
            D1.i.d(r0, r1)
            k1.f r1 = r2.f2371e
            r1.c(r0)
            return r0
    }

    @Override // android.app.Dialog
    public final void onStart() {
            r2 = this;
            super.onStart()
            androidx.lifecycle.w r0 = r2.c()
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_RESUME
            r0.e(r1)
            return
    }

    @Override // android.app.Dialog
    public final void onStop() {
            r2 = this;
            androidx.lifecycle.w r0 = r2.c()
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            r0.e(r1)
            r0 = 0
            r2.f2370d = r0
            super.onStop()
            return
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(android.view.MotionEvent r2) {
            r1 = this;
            boolean r2 = super.onTouchEvent(r2)
            if (r2 == 0) goto L11
            O0.w r0 = r1.f2374h
            boolean r0 = r0.f2367b
            if (r0 == 0) goto L11
            kotlin.jvm.functions.Function0 r0 = r1.f2373g
            r0.invoke()
        L11:
            return r2
    }

    @Override // android.app.Dialog
    public final void setContentView(int r1) {
            r0 = this;
            r0.d()
            super.setContentView(r1)
            return
    }

    @Override // android.app.Dialog
    public final void setContentView(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            D1.i.e(r2, r0)
            r1.d()
            super.setContentView(r2)
            return
    }

    @Override // android.app.Dialog
    public final void setContentView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            java.lang.String r0 = "view"
            D1.i.e(r2, r0)
            r1.d()
            super.setContentView(r2, r3)
            return
    }
}
