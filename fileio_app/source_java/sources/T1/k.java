package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final java.lang.String f2935a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final long f2936b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f2937c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f2938d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final long f2939e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final T1.f f2940f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final T1.i f2941g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final T1.i f2942h = null;

    static {
            java.lang.String r0 = "kotlinx.coroutines.scheduler.default.name"
            int r1 = R1.v.f2819a
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L9
            goto La
        L9:
            r0 = 0
        La:
            if (r0 != 0) goto Le
            java.lang.String r0 = "DefaultDispatcher"
        Le:
            T1.k.f2935a = r0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 1
            java.lang.String r1 = "kotlinx.coroutines.scheduler.resolution.ns"
            r2 = 100000(0x186a0, double:4.94066E-319)
            long r0 = R1.a.j(r1, r2, r4, r6)
            T1.k.f2936b = r0
            int r0 = R1.v.f2819a
            r1 = 2
            if (r0 >= r1) goto L28
            r0 = r1
        L28:
            r1 = 8
            java.lang.String r2 = "kotlinx.coroutines.scheduler.core.pool.size"
            r3 = 1
            r4 = 0
            int r0 = R1.a.k(r2, r0, r3, r4, r1)
            T1.k.f2937c = r0
            r0 = 4
            java.lang.String r1 = "kotlinx.coroutines.scheduler.max.pool.size"
            r2 = 2097150(0x1ffffe, float:2.938733E-39)
            int r0 = R1.a.k(r1, r2, r4, r2, r0)
            T1.k.f2938d = r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 1
            java.lang.String r5 = "kotlinx.coroutines.scheduler.keep.alive.sec"
            r6 = 60
            long r1 = R1.a.j(r5, r6, r8, r10)
            long r0 = r0.toNanos(r1)
            T1.k.f2939e = r0
            T1.f r0 = T1.f.f2929a
            T1.k.f2940f = r0
            T1.i r0 = new T1.i
            r0.<init>(r4)
            T1.k.f2941g = r0
            T1.i r0 = new T1.i
            r0.<init>(r3)
            T1.k.f2942h = r0
            return
    }
}
