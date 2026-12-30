package r;
/* renamed from: r.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0783A extends S.p implements q0.i0 {

    /* renamed from: q  reason: collision with root package name */
    public S.g f6420q;

    @Override // q0.i0
    public final java.lang.Object Z(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof r.K
            if (r0 == 0) goto L7
            r.K r3 = (r.K) r3
            goto L8
        L7:
            r3 = 0
        L8:
            if (r3 != 0) goto Lf
            r.K r3 = new r.K
            r3.<init>()
        Lf:
            S.g r0 = r2.f6420q
            r.w r1 = new r.w
            r1.<init>(r0)
            r3.f6450c = r1
            return r3
    }
}
