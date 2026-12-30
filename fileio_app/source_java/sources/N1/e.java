package N1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f2058a = 0;
    private static volatile android.view.Choreographer choreographer;

    static {
            N1.d r0 = new N1.d     // Catch: java.lang.Throwable -> Le
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> Le
            android.os.Handler r1 = a(r1)     // Catch: java.lang.Throwable -> Le
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Le
            goto L13
        Le:
            r0 = move-exception
            r1.i r0 = Y.d.O(r0)
        L13:
            boolean r1 = r0 instanceof r1.C0867i
            if (r1 == 0) goto L18
            r0 = 0
        L18:
            N1.d r0 = (N1.d) r0
            return
    }

    public static final android.os.Handler a(android.os.Looper r5) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            java.lang.Class<android.os.Looper> r3 = android.os.Looper.class
            java.lang.Class<android.os.Handler> r4 = android.os.Handler.class
            if (r0 < r1) goto L25
            java.lang.String r0 = "createAsync"
            java.lang.Class[] r1 = new java.lang.Class[]{r3}
            java.lang.reflect.Method r0 = r4.getDeclaredMethod(r0, r1)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.Object r5 = r0.invoke(r2, r5)
            java.lang.String r0 = "null cannot be cast to non-null type android.os.Handler"
            D1.i.c(r5, r0)
            android.os.Handler r5 = (android.os.Handler) r5
            return r5
        L25:
            java.lang.Class<android.os.Handler$Callback> r0 = android.os.Handler.Callback.class
            java.lang.Class r1 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L3e
            java.lang.Class[] r0 = new java.lang.Class[]{r3, r0, r1}     // Catch: java.lang.NoSuchMethodException -> L3e
            java.lang.reflect.Constructor r0 = r4.getDeclaredConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L3e
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r2, r1}
            java.lang.Object r5 = r0.newInstance(r5)
            android.os.Handler r5 = (android.os.Handler) r5
            return r5
        L3e:
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r5)
            return r0
    }
}
