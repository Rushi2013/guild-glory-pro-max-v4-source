package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x extends Q1.d {

    /* renamed from: a  reason: collision with root package name */
    public long f2578a;

    /* renamed from: b  reason: collision with root package name */
    public M1.C0140f f2579b;

    @Override // Q1.d
    public final boolean a(Q1.b r5) {
            r4 = this;
            P1.v r5 = (P1.v) r5
            long r0 = r4.f2578a
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto Lc
            r5 = 0
            goto L19
        Lc:
            long r0 = r5.f2571l
            long r2 = r5.f2572m
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L16
            r5.f2572m = r0
        L16:
            r4.f2578a = r0
            r5 = 1
        L19:
            return r5
    }

    @Override // Q1.d
    public final v1.d[] b(Q1.b r5) {
            r4 = this;
            P1.v r5 = (P1.v) r5
            long r0 = r4.f2578a
            r2 = -1
            r4.f2578a = r2
            r2 = 0
            r4.f2579b = r2
            v1.d[] r5 = r5.v(r0)
            return r5
    }
}
