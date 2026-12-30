package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class J extends Y0.O {

    /* renamed from: h  reason: collision with root package name */
    public static boolean f3131h = false;

    /* renamed from: i  reason: collision with root package name */
    public static java.lang.reflect.Method f3132i;

    /* renamed from: j  reason: collision with root package name */
    public static java.lang.Class f3133j;

    /* renamed from: k  reason: collision with root package name */
    public static java.lang.reflect.Field f3134k;

    /* renamed from: l  reason: collision with root package name */
    public static java.lang.reflect.Field f3135l;

    /* renamed from: c  reason: collision with root package name */
    public final android.view.WindowInsets f3136c;

    /* renamed from: d  reason: collision with root package name */
    public T0.a[] f3137d;

    /* renamed from: e  reason: collision with root package name */
    public T0.a f3138e;

    /* renamed from: f  reason: collision with root package name */
    public Y0.S f3139f;

    /* renamed from: g  reason: collision with root package name */
    public T0.a f3140g;

    public J(Y0.S r1, android.view.WindowInsets r2) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.f3138e = r1
            r0.f3136c = r2
            return
    }

    private T0.a s(int r4, boolean r5) {
            r3 = this;
            T0.a r0 = T0.a.f2888e
            r1 = 1
        L3:
            r2 = 256(0x100, float:3.59E-43)
            if (r1 > r2) goto L17
            r2 = r4 & r1
            if (r2 != 0) goto Lc
            goto L14
        Lc:
            T0.a r2 = r3.t(r1, r5)
            T0.a r0 = T0.a.a(r0, r2)
        L14:
            int r1 = r1 << 1
            goto L3
        L17:
            return r0
    }

    private T0.a u() {
            r1 = this;
            Y0.S r0 = r1.f3139f
            if (r0 == 0) goto Lb
            Y0.O r0 = r0.f3149a
            T0.a r0 = r0.i()
            return r0
        Lb:
            T0.a r0 = T0.a.f2888e
            return r0
    }

    private T0.a v(android.view.View r6) {
            r5 = this;
            java.lang.String r0 = "WindowInsetsCompat"
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 >= r2) goto L63
            boolean r1 = Y0.J.f3131h
            if (r1 != 0) goto Lf
            x()
        Lf:
            java.lang.reflect.Method r1 = Y0.J.f3132i
            r2 = 0
            if (r1 == 0) goto L62
            java.lang.Class r3 = Y0.J.f3133j
            if (r3 == 0) goto L62
            java.lang.reflect.Field r3 = Y0.J.f3134k
            if (r3 != 0) goto L1d
            goto L62
        L1d:
            java.lang.Object r6 = r1.invoke(r6, r2)     // Catch: java.lang.ReflectiveOperationException -> L2e
            if (r6 != 0) goto L30
            java.lang.String r6 = "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden"
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.ReflectiveOperationException -> L2e
            r1.<init>()     // Catch: java.lang.ReflectiveOperationException -> L2e
            android.util.Log.w(r0, r6, r1)     // Catch: java.lang.ReflectiveOperationException -> L2e
            return r2
        L2e:
            r6 = move-exception
            goto L4d
        L30:
            java.lang.reflect.Field r1 = Y0.J.f3135l     // Catch: java.lang.ReflectiveOperationException -> L2e
            java.lang.Object r6 = r1.get(r6)     // Catch: java.lang.ReflectiveOperationException -> L2e
            java.lang.reflect.Field r1 = Y0.J.f3134k     // Catch: java.lang.ReflectiveOperationException -> L2e
            java.lang.Object r6 = r1.get(r6)     // Catch: java.lang.ReflectiveOperationException -> L2e
            android.graphics.Rect r6 = (android.graphics.Rect) r6     // Catch: java.lang.ReflectiveOperationException -> L2e
            if (r6 == 0) goto L4c
            int r1 = r6.left     // Catch: java.lang.ReflectiveOperationException -> L2e
            int r3 = r6.top     // Catch: java.lang.ReflectiveOperationException -> L2e
            int r4 = r6.right     // Catch: java.lang.ReflectiveOperationException -> L2e
            int r6 = r6.bottom     // Catch: java.lang.ReflectiveOperationException -> L2e
            T0.a r2 = T0.a.b(r1, r3, r4, r6)     // Catch: java.lang.ReflectiveOperationException -> L2e
        L4c:
            return r2
        L4d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to get visible insets. (Reflection error). "
            r1.<init>(r3)
            java.lang.String r3 = r6.getMessage()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1, r6)
        L62:
            return r2
        L63:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead."
            r6.<init>(r0)
            throw r6
    }

    private static void x() {
            r0 = 1
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.String r2 = "getViewRootImpl"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r3)     // Catch: java.lang.ReflectiveOperationException -> L35
            Y0.J.f3132i = r1     // Catch: java.lang.ReflectiveOperationException -> L35
            java.lang.String r1 = "android.view.View$AttachInfo"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ReflectiveOperationException -> L35
            Y0.J.f3133j = r1     // Catch: java.lang.ReflectiveOperationException -> L35
            java.lang.String r2 = "mVisibleInsets"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.ReflectiveOperationException -> L35
            Y0.J.f3134k = r1     // Catch: java.lang.ReflectiveOperationException -> L35
            java.lang.String r1 = "android.view.ViewRootImpl"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ReflectiveOperationException -> L35
            java.lang.String r2 = "mAttachInfo"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.ReflectiveOperationException -> L35
            Y0.J.f3135l = r1     // Catch: java.lang.ReflectiveOperationException -> L35
            java.lang.reflect.Field r1 = Y0.J.f3134k     // Catch: java.lang.ReflectiveOperationException -> L35
            r1.setAccessible(r0)     // Catch: java.lang.ReflectiveOperationException -> L35
            java.lang.reflect.Field r1 = Y0.J.f3135l     // Catch: java.lang.ReflectiveOperationException -> L35
            r1.setAccessible(r0)     // Catch: java.lang.ReflectiveOperationException -> L35
            goto L4d
        L35:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to get visible insets. (Reflection error). "
            r2.<init>(r3)
            java.lang.String r3 = r1.getMessage()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "WindowInsetsCompat"
            android.util.Log.e(r3, r2, r1)
        L4d:
            Y0.J.f3131h = r0
            return
    }

    @Override // Y0.O
    public void d(android.view.View r1) {
            r0 = this;
            T0.a r1 = r0.v(r1)
            if (r1 != 0) goto L8
            T0.a r1 = T0.a.f2888e
        L8:
            r0.y(r1)
            return
    }

    @Override // Y0.O
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = super.equals(r2)
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            Y0.J r2 = (Y0.J) r2
            T0.a r0 = r1.f3140g
            T0.a r2 = r2.f3140g
            boolean r2 = java.util.Objects.equals(r0, r2)
            return r2
    }

    @Override // Y0.O
    public T0.a f(int r2) {
            r1 = this;
            r0 = 0
            T0.a r2 = r1.s(r2, r0)
            return r2
    }

    @Override // Y0.O
    public T0.a g(int r2) {
            r1 = this;
            r0 = 1
            T0.a r2 = r1.s(r2, r0)
            return r2
    }

    @Override // Y0.O
    public final T0.a k() {
            r4 = this;
            T0.a r0 = r4.f3138e
            if (r0 != 0) goto L1c
            android.view.WindowInsets r0 = r4.f3136c
            int r1 = r0.getSystemWindowInsetLeft()
            int r2 = r0.getSystemWindowInsetTop()
            int r3 = r0.getSystemWindowInsetRight()
            int r0 = r0.getSystemWindowInsetBottom()
            T0.a r0 = T0.a.b(r1, r2, r3, r0)
            r4.f3138e = r0
        L1c:
            T0.a r0 = r4.f3138e
            return r0
    }

    @Override // Y0.O
    public boolean n() {
            r1 = this;
            android.view.WindowInsets r0 = r1.f3136c
            boolean r0 = r0.isRound()
            return r0
    }

    @Override // Y0.O
    public boolean o(int r4) {
            r3 = this;
            r0 = 1
            r1 = r0
        L2:
            r2 = 256(0x100, float:3.59E-43)
            if (r1 > r2) goto L16
            r2 = r4 & r1
            if (r2 != 0) goto Lb
            goto L13
        Lb:
            boolean r2 = r3.w(r1)
            if (r2 != 0) goto L13
            r4 = 0
            return r4
        L13:
            int r1 = r1 << 1
            goto L2
        L16:
            return r0
    }

    @Override // Y0.O
    public void p(T0.a[] r1) {
            r0 = this;
            r0.f3137d = r1
            return
    }

    @Override // Y0.O
    public void q(Y0.S r1) {
            r0 = this;
            r0.f3139f = r1
            return
    }

    public T0.a t(int r6, boolean r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            if (r6 == r0) goto Lef
            r0 = 2
            r2 = 0
            if (r6 == r0) goto La7
            T0.a r7 = T0.a.f2888e
            r0 = 8
            if (r6 == r0) goto L6f
            r0 = 16
            if (r6 == r0) goto L6a
            r0 = 32
            if (r6 == r0) goto L65
            r0 = 64
            if (r6 == r0) goto L60
            r0 = 128(0x80, float:1.8E-43)
            if (r6 == r0) goto L1f
            return r7
        L1f:
            Y0.S r6 = r5.f3139f
            if (r6 == 0) goto L2a
            Y0.O r6 = r6.f3149a
            Y0.c r6 = r6.e()
            goto L2e
        L2a:
            Y0.c r6 = r5.e()
        L2e:
            if (r6 == 0) goto L5f
            int r7 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r7 < r0) goto L3d
            android.view.DisplayCutout r2 = r6.f3157a
            int r2 = Q0.f.e(r2)
            goto L3e
        L3d:
            r2 = r1
        L3e:
            if (r7 < r0) goto L47
            android.view.DisplayCutout r3 = r6.f3157a
            int r3 = Q0.f.g(r3)
            goto L48
        L47:
            r3 = r1
        L48:
            if (r7 < r0) goto L51
            android.view.DisplayCutout r4 = r6.f3157a
            int r4 = Q0.f.f(r4)
            goto L52
        L51:
            r4 = r1
        L52:
            if (r7 < r0) goto L5a
            android.view.DisplayCutout r6 = r6.f3157a
            int r1 = Q0.f.d(r6)
        L5a:
            T0.a r6 = T0.a.b(r2, r3, r4, r1)
            return r6
        L5f:
            return r7
        L60:
            T0.a r6 = r5.l()
            return r6
        L65:
            T0.a r6 = r5.h()
            return r6
        L6a:
            T0.a r6 = r5.j()
            return r6
        L6f:
            T0.a[] r6 = r5.f3137d
            if (r6 == 0) goto L79
            int r0 = Y.d.X(r0)
            r2 = r6[r0]
        L79:
            if (r2 == 0) goto L7c
            return r2
        L7c:
            T0.a r6 = r5.k()
            T0.a r0 = r5.u()
            int r6 = r6.f2892d
            int r2 = r0.f2892d
            if (r6 <= r2) goto L8f
            T0.a r6 = T0.a.b(r1, r1, r1, r6)
            return r6
        L8f:
            T0.a r6 = r5.f3140g
            if (r6 == 0) goto La6
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto La6
            T0.a r6 = r5.f3140g
            int r6 = r6.f2892d
            int r0 = r0.f2892d
            if (r6 <= r0) goto La6
            T0.a r6 = T0.a.b(r1, r1, r1, r6)
            return r6
        La6:
            return r7
        La7:
            if (r7 == 0) goto Lce
            T0.a r6 = r5.u()
            T0.a r7 = r5.i()
            int r0 = r6.f2889a
            int r2 = r7.f2889a
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r6.f2891c
            int r3 = r7.f2891c
            int r2 = java.lang.Math.max(r2, r3)
            int r6 = r6.f2892d
            int r7 = r7.f2892d
            int r6 = java.lang.Math.max(r6, r7)
            T0.a r6 = T0.a.b(r0, r1, r2, r6)
            return r6
        Lce:
            T0.a r6 = r5.k()
            Y0.S r7 = r5.f3139f
            if (r7 == 0) goto Ldc
            Y0.O r7 = r7.f3149a
            T0.a r2 = r7.i()
        Ldc:
            int r7 = r6.f2892d
            if (r2 == 0) goto Le6
            int r0 = r2.f2892d
            int r7 = java.lang.Math.min(r7, r0)
        Le6:
            int r0 = r6.f2889a
            int r6 = r6.f2891c
            T0.a r6 = T0.a.b(r0, r1, r6, r7)
            return r6
        Lef:
            if (r7 == 0) goto L106
            T0.a r6 = r5.u()
            int r6 = r6.f2890b
            T0.a r7 = r5.k()
            int r7 = r7.f2890b
            int r6 = java.lang.Math.max(r6, r7)
            T0.a r6 = T0.a.b(r1, r6, r1, r1)
            return r6
        L106:
            T0.a r6 = r5.k()
            int r6 = r6.f2890b
            T0.a r6 = T0.a.b(r1, r6, r1, r1)
            return r6
    }

    public boolean w(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L14
            r2 = 2
            if (r4 == r2) goto L14
            r2 = 4
            if (r4 == r2) goto L13
            r2 = 8
            if (r4 == r2) goto L14
            r2 = 128(0x80, float:1.8E-43)
            if (r4 == r2) goto L14
            return r1
        L13:
            return r0
        L14:
            T0.a r4 = r3.t(r4, r0)
            T0.a r0 = T0.a.f2888e
            boolean r4 = r4.equals(r0)
            r4 = r4 ^ r1
            return r4
    }

    public void y(T0.a r1) {
            r0 = this;
            r0.f3140g = r1
            return
    }
}
