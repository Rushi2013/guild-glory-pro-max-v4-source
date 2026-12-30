package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final long f3087a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f3088b = 0;

    static {
            r0 = 0
            long r0 = a.AbstractC0220a.a(r0, r0)
            Y.a.f3087a = r0
            return
    }

    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static final float b(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    public static final float c(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static java.lang.String d(long r3) {
            float r0 = b(r3)
            float r1 = c(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 41
            if (r0 != 0) goto L28
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "CornerRadius.circular("
            r0.<init>(r2)
            float r3 = b(r3)
            java.lang.String r3 = i0.c.J(r3)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            goto L51
        L28:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "CornerRadius.elliptical("
            r0.<init>(r2)
            float r2 = b(r3)
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            java.lang.String r2 = ", "
            r0.append(r2)
            float r3 = c(r3)
            java.lang.String r3 = i0.c.J(r3)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
        L51:
            return r3
    }
}
