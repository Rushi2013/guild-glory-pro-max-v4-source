package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u extends S.p implements q0.InterfaceC0759k, q0.InterfaceC0764p, q0.InterfaceC0760l {

    /* renamed from: q  reason: collision with root package name */
    public y.C0981f f7954q;

    /* renamed from: r  reason: collision with root package name */
    public w.Q f7955r;

    /* renamed from: s  reason: collision with root package name */
    public A.b0 f7956s;

    /* renamed from: t  reason: collision with root package name */
    public final G.C0102j0 f7957t;

    public u(y.C0981f r1, w.Q r2, A.b0 r3) {
            r0 = this;
            r0.<init>()
            r0.f7954q = r1
            r0.f7955r = r2
            r0.f7956s = r3
            G.W r1 = G.W.f1429i
            r2 = 0
            G.j0 r1 = G.C0089d.J(r2, r1)
            r0.f7957t = r1
            return
    }

    @Override // q0.InterfaceC0764p
    public final void P(q0.Z r2) {
            r1 = this;
            G.j0 r0 = r1.f7957t
            r0.setValue(r2)
            return
    }

    @Override // S.p
    public final void o0() {
            r2 = this;
            y.f r0 = r2.f7954q
            y.u r1 = r0.f7932a
            if (r1 != 0) goto L9
            r0.f7932a = r2
            return
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Expected textInputModifierNode to be null"
            r0.<init>(r1)
            throw r0
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            y.f r0 = r1.f7954q
            r0.k(r1)
            return
    }
}
