package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public static final D1.v f944a = null;

    static {
            r0 = 0
            java.lang.String r1 = "kotlin.reflect.jvm.internal.ReflectionFactoryImpl"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> Le
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Throwable -> Le
            D1.v r1 = (D1.v) r1     // Catch: java.lang.Throwable -> Le
            r0 = r1
        Le:
            if (r0 == 0) goto L11
            goto L16
        L11:
            D1.v r0 = new D1.v
            r0.<init>()
        L16:
            D1.u.f944a = r0
            return
    }

    public static D1.e a(java.lang.Class r1) {
            D1.v r0 = D1.u.f944a
            r0.getClass()
            D1.e r0 = new D1.e
            r0.<init>(r1)
            return r0
    }
}
