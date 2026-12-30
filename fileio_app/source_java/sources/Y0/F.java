package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends Y0.I {

    /* renamed from: d  reason: collision with root package name */
    public static java.lang.reflect.Field f3123d = null;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f3124e = false;

    /* renamed from: f  reason: collision with root package name */
    public static java.lang.reflect.Constructor f3125f = null;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f3126g = false;

    /* renamed from: c  reason: collision with root package name */
    public android.view.WindowInsets f3127c;

    public F() {
            r1 = this;
            r1.<init>()
            android.view.WindowInsets r0 = h()
            r1.f3127c = r0
            return
    }

    public F(Y0.S r1) {
            r0 = this;
            r0.<init>(r1)
            android.view.WindowInsets r1 = r1.a()
            r0.f3127c = r1
            return
    }

    private static android.view.WindowInsets h() {
            boolean r0 = Y0.F.f3124e
            r1 = 1
            java.lang.Class<android.view.WindowInsets> r2 = android.view.WindowInsets.class
            java.lang.String r3 = "WindowInsetsCompat"
            if (r0 != 0) goto L1a
            java.lang.String r0 = "CONSUMED"
            java.lang.reflect.Field r0 = r2.getDeclaredField(r0)     // Catch: java.lang.ReflectiveOperationException -> L12
            Y0.F.f3123d = r0     // Catch: java.lang.ReflectiveOperationException -> L12
            goto L18
        L12:
            r0 = move-exception
            java.lang.String r4 = "Could not retrieve WindowInsets.CONSUMED field"
            android.util.Log.i(r3, r4, r0)
        L18:
            Y0.F.f3124e = r1
        L1a:
            java.lang.reflect.Field r0 = Y0.F.f3123d
            r4 = 0
            if (r0 == 0) goto L33
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.ReflectiveOperationException -> L2d
            android.view.WindowInsets r0 = (android.view.WindowInsets) r0     // Catch: java.lang.ReflectiveOperationException -> L2d
            if (r0 == 0) goto L33
            android.view.WindowInsets r5 = new android.view.WindowInsets     // Catch: java.lang.ReflectiveOperationException -> L2d
            r5.<init>(r0)     // Catch: java.lang.ReflectiveOperationException -> L2d
            return r5
        L2d:
            r0 = move-exception
            java.lang.String r5 = "Could not get value from WindowInsets.CONSUMED field"
            android.util.Log.i(r3, r5, r0)
        L33:
            boolean r0 = Y0.F.f3126g
            if (r0 != 0) goto L4c
            java.lang.Class<android.graphics.Rect> r0 = android.graphics.Rect.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.ReflectiveOperationException -> L44
            java.lang.reflect.Constructor r0 = r2.getConstructor(r0)     // Catch: java.lang.ReflectiveOperationException -> L44
            Y0.F.f3125f = r0     // Catch: java.lang.ReflectiveOperationException -> L44
            goto L4a
        L44:
            r0 = move-exception
            java.lang.String r2 = "Could not retrieve WindowInsets(Rect) constructor"
            android.util.Log.i(r3, r2, r0)
        L4a:
            Y0.F.f3126g = r1
        L4c:
            java.lang.reflect.Constructor r0 = Y0.F.f3125f
            if (r0 == 0) goto L66
            android.graphics.Rect r1 = new android.graphics.Rect     // Catch: java.lang.ReflectiveOperationException -> L60
            r1.<init>()     // Catch: java.lang.ReflectiveOperationException -> L60
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.ReflectiveOperationException -> L60
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.ReflectiveOperationException -> L60
            android.view.WindowInsets r0 = (android.view.WindowInsets) r0     // Catch: java.lang.ReflectiveOperationException -> L60
            return r0
        L60:
            r0 = move-exception
            java.lang.String r1 = "Could not invoke WindowInsets(Rect) constructor"
            android.util.Log.i(r3, r1, r0)
        L66:
            return r4
    }

    @Override // Y0.I
    public Y0.S b() {
            r3 = this;
            r3.a()
            android.view.WindowInsets r0 = r3.f3127c
            r1 = 0
            Y0.S r0 = Y0.S.b(r1, r0)
            T0.a[] r1 = r3.f3130b
            Y0.O r2 = r0.f3149a
            r2.p(r1)
            r1 = 0
            r2.r(r1)
            return r0
    }

    @Override // Y0.I
    public void f(T0.a r5) {
            r4 = this;
            android.view.WindowInsets r0 = r4.f3127c
            if (r0 == 0) goto L12
            int r1 = r5.f2889a
            int r2 = r5.f2891c
            int r3 = r5.f2892d
            int r5 = r5.f2890b
            android.view.WindowInsets r5 = r0.replaceSystemWindowInsets(r1, r5, r2, r3)
            r4.f3127c = r5
        L12:
            return
    }
}
