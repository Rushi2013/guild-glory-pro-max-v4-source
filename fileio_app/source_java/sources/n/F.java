package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends S.p implements q0.InterfaceC0759k, q0.b0 {

    /* renamed from: q  reason: collision with root package name */
    public t.w f4946q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f4947r;

    @Override // q0.b0
    public final void g0() {
            r3 = this;
            D1.t r0 = new D1.t
            r0.<init>()
            A.g0 r1 = new A.g0
            r2 = 4
            r1.<init>(r0, r2, r3)
            q0.AbstractC0754f.q(r3, r1)
            java.lang.Object r0 = r0.f943d
            t.w r0 = (t.w) r0
            boolean r1 = r3.f4947r
            if (r1 == 0) goto L26
            t.w r1 = r3.f4946q
            if (r1 == 0) goto L1d
            r1.b()
        L1d:
            if (r0 == 0) goto L23
            r0.a()
            goto L24
        L23:
            r0 = 0
        L24:
            r3.f4946q = r0
        L26:
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // S.p
    public final void q0() {
            r1 = this;
            t.w r0 = r1.f4946q
            if (r0 == 0) goto L7
            r0.b()
        L7:
            r0 = 0
            r1.f4946q = r0
            return
    }
}
