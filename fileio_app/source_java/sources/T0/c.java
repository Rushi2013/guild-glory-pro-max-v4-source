package T0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final i0.c f2894a = null;

    static {
            java.lang.String r0 = "TypefaceCompat static init"
            Y.d.M(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L13
            T0.h r0 = new T0.h
            r0.<init>()
            T0.c.f2894a = r0
            goto L47
        L13:
            r1 = 28
            if (r0 < r1) goto L1f
            T0.g r0 = new T0.g
            r0.<init>()
            T0.c.f2894a = r0
            goto L47
        L1f:
            r1 = 26
            if (r0 < r1) goto L2b
            T0.f r0 = new T0.f
            r0.<init>()
            T0.c.f2894a = r0
            goto L47
        L2b:
            java.lang.reflect.Method r0 = T0.e.f2897i
            if (r0 != 0) goto L36
            java.lang.String r1 = "TypefaceCompatApi24Impl"
            java.lang.String r2 = "Unable to collect necessary private methods.Fallback to legacy implementation."
            android.util.Log.w(r1, r2)
        L36:
            if (r0 == 0) goto L40
            T0.e r0 = new T0.e
            r0.<init>()
            T0.c.f2894a = r0
            goto L47
        L40:
            T0.d r0 = new T0.d
            r0.<init>()
            T0.c.f2894a = r0
        L47:
            A.Z r0 = new A.Z
            r1 = 22
            r0.<init>(r1)
            android.os.Trace.endSection()
            return
    }
}
