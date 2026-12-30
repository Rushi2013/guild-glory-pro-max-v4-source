package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.List f2785a = null;

    static {
            r0 = 1
            N1.b r1 = new N1.b     // Catch: java.lang.Throwable -> L29
            r1.<init>()     // Catch: java.lang.Throwable -> L29
            M1.u[] r2 = new M1.InterfaceC0154u[r0]     // Catch: java.lang.Throwable -> L29
            r3 = 0
            r2[r3] = r1     // Catch: java.lang.Throwable -> L29
            java.util.List r1 = java.util.Arrays.asList(r2)     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)
            K1.d r2 = new K1.d
            r2.<init>(r0, r1)
            K1.a r0 = new K1.a
            r0.<init>(r2)
            java.util.List r0 = K1.h.n0(r0)
            R1.e.f2785a = r0
            return
        L29:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
    }
}
