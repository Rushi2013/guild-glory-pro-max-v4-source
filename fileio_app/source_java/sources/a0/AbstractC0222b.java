package a0;
/* renamed from: a0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0222b {

    /* renamed from: a  reason: collision with root package name */
    public static final long f3324a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final long f3325b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final long f3326c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final long f3327d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f3328e = 0;

    static {
            r0 = 3
            long r0 = (long) r0
            r2 = 32
            long r3 = r0 << r2
            r5 = 0
            long r5 = (long) r5
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r5 = r5 | r3
            a0.AbstractC0222b.f3324a = r5
            r5 = 1
            long r5 = (long) r5
            long r5 = r5 & r7
            long r5 = r5 | r3
            a0.AbstractC0222b.f3325b = r5
            r5 = 2
            long r5 = (long) r5
            long r5 = r5 & r7
            long r3 = r3 | r5
            a0.AbstractC0222b.f3326c = r3
            r3 = 4
            long r3 = (long) r3
            long r2 = r3 << r2
            long r0 = r0 & r7
            long r0 = r0 | r2
            a0.AbstractC0222b.f3327d = r0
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

    public static java.lang.String b(long r2) {
            long r0 = a0.AbstractC0222b.f3324a
            boolean r0 = a(r2, r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "Rgb"
            goto L2e
        Lb:
            long r0 = a0.AbstractC0222b.f3325b
            boolean r0 = a(r2, r0)
            if (r0 == 0) goto L16
            java.lang.String r2 = "Xyz"
            goto L2e
        L16:
            long r0 = a0.AbstractC0222b.f3326c
            boolean r0 = a(r2, r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "Lab"
            goto L2e
        L21:
            long r0 = a0.AbstractC0222b.f3327d
            boolean r2 = a(r2, r0)
            if (r2 == 0) goto L2c
            java.lang.String r2 = "Cmyk"
            goto L2e
        L2c:
            java.lang.String r2 = "Unknown"
        L2e:
            return r2
    }
}
