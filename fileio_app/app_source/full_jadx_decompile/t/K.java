package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class K {

    /* renamed from: a  reason: collision with root package name */
    public long f7221a;

    /* renamed from: b  reason: collision with root package name */
    public long f7222b;

    public static final long a(t.K r4, long r5, long r7) {
            r4.getClass()
            r0 = 0
            int r4 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r4 != 0) goto La
            goto L12
        La:
            r4 = 4
            long r0 = (long) r4
            long r7 = r7 / r0
            r4 = 3
            long r2 = (long) r4
            long r7 = r7 * r2
            long r5 = r5 / r0
            long r5 = r5 + r7
        L12:
            return r5
    }
}
