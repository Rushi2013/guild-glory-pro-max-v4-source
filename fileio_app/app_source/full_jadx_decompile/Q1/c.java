package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final v1.d[] f2720a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final R1.u f2721b = null;

    static {
            r0 = 0
            v1.d[] r0 = new v1.d[r0]
            Q1.c.f2720a = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "NULL"
            r2 = 0
            r0.<init>(r1, r2)
            Q1.c.f2721b = r0
            return
    }

    public static final java.lang.Object a(v1.i r2, java.lang.Object r3, java.lang.Object r4, kotlin.jvm.functions.Function2 r5, v1.d r6) {
            java.lang.Object r4 = R1.a.m(r2, r4)
            Q1.x r0 = new Q1.x     // Catch: java.lang.Throwable -> L1e
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L1e
            r1 = 2
            D1.w.d(r1, r5)     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r3 = r5.invoke(r3, r0)     // Catch: java.lang.Throwable -> L1e
            R1.a.g(r2, r4)
            w1.a r2 = w1.a.f7763d
            if (r3 != r2) goto L1d
            java.lang.String r2 = "frame"
            D1.i.e(r6, r2)
        L1d:
            return r3
        L1e:
            r3 = move-exception
            R1.a.g(r2, r4)
            throw r3
    }
}
