package r0;
/* renamed from: r0.w0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0852w0 implements v1.h, E0.d {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ r0.C0852w0 f6994d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final r0.e1 f6995e = null;

    static {
            r0.w0 r0 = new r0.w0
            r0.<init>()
            r0.C0852w0.f6994d = r0
            r0.e1 r0 = new r0.e1
            r0.<init>()
            r0.C0852w0.f6995e = r0
            return
    }

    public static final boolean a() {
            java.lang.Class r0 = r0.C0851w.f6923B0
            r0 = 0
            java.lang.Class r1 = r0.C0851w.f6923B0     // Catch: java.lang.Exception -> L3f
            if (r1 != 0) goto L1f
            java.lang.String r1 = "android.os.SystemProperties"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L3f
            r0.C0851w.f6923B0 = r1     // Catch: java.lang.Exception -> L3f
            java.lang.String r2 = "getBoolean"
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch: java.lang.Exception -> L3f
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r4}     // Catch: java.lang.Exception -> L3f
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r3)     // Catch: java.lang.Exception -> L3f
            r0.C0851w.f6924C0 = r1     // Catch: java.lang.Exception -> L3f
        L1f:
            java.lang.reflect.Method r1 = r0.C0851w.f6924C0     // Catch: java.lang.Exception -> L3f
            r2 = 0
            if (r1 == 0) goto L31
            java.lang.String r3 = "debug.layout"
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L3f
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch: java.lang.Exception -> L3f
            java.lang.Object r1 = r1.invoke(r2, r3)     // Catch: java.lang.Exception -> L3f
            goto L32
        L31:
            r1 = r2
        L32:
            boolean r3 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Exception -> L3f
            if (r3 == 0) goto L39
            r2 = r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L3f
        L39:
            if (r2 == 0) goto L3f
            boolean r0 = r2.booleanValue()     // Catch: java.lang.Exception -> L3f
        L3f:
            return r0
    }
}
