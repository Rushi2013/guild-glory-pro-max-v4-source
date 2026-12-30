package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final N1.d f2811a = null;

    static {
            java.lang.String r0 = "kotlinx.coroutines.fast.service.loader"
            int r1 = R1.v.f2819a
            r1 = 0
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> La
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 == 0) goto L10
            java.lang.Boolean.parseBoolean(r0)
        L10:
            N1.a r0 = new N1.a     // Catch: java.lang.Throwable -> L95
            r0.<init>()     // Catch: java.lang.Throwable -> L95
            N1.a[] r0 = new N1.a[]{r0}     // Catch: java.lang.Throwable -> L95
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: java.lang.Throwable -> L95
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = "<this>"
            D1.i.e(r0, r2)
            K1.d r2 = new K1.d
            r3 = 1
            r2.<init>(r3, r0)
            K1.a r0 = new K1.a
            r0.<init>(r2)
            java.util.List r0 = K1.h.n0(r0)
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L40
            goto L67
        L40:
            java.lang.Object r1 = r0.next()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L4b
            goto L67
        L4b:
            r2 = r1
            N1.a r2 = (N1.a) r2
            int r2 = r2.a()
        L52:
            java.lang.Object r3 = r0.next()
            r4 = r3
            N1.a r4 = (N1.a) r4
            int r4 = r4.a()
            if (r2 >= r4) goto L61
            r1 = r3
            r2 = r4
        L61:
            boolean r3 = r0.hasNext()
            if (r3 != 0) goto L52
        L67:
            N1.a r1 = (N1.a) r1
            if (r1 == 0) goto L8d
            r1.getClass()     // Catch: java.lang.Throwable -> L88
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L80
            N1.d r2 = new N1.d     // Catch: java.lang.Throwable -> L88
            android.os.Handler r0 = N1.e.a(r0)     // Catch: java.lang.Throwable -> L88
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L88
            R1.n.f2811a = r2
            return
        L80:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L88
            java.lang.String r2 = "The main looper is not available"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L88
            throw r0     // Catch: java.lang.Throwable -> L88
        L88:
            r0 = move-exception
            r1.getClass()
            throw r0
        L8d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'"
            r0.<init>(r1)
            throw r0
        L95:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
    }
}
