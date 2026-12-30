package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E extends q0.AbstractC0761m implements X.c, q0.m0, q0.InterfaceC0764p, X.q {

    /* renamed from: s  reason: collision with root package name */
    public X.s f4942s;

    /* renamed from: t  reason: collision with root package name */
    public final n.C f4943t;

    /* renamed from: u  reason: collision with root package name */
    public final n.F f4944u;

    /* renamed from: v  reason: collision with root package name */
    public final n.G f4945v;

    public E(q.C0735i r2) {
            r1 = this;
            r1.<init>()
            n.C r0 = new n.C
            r0.<init>()
            r0.f4938q = r2
            r1.w0(r0)
            r1.f4943t = r0
            n.F r2 = new n.F
            r2.<init>()
            r1.w0(r2)
            r1.f4944u = r2
            n.G r2 = new n.G
            r2.<init>()
            r1.w0(r2)
            r1.f4945v = r2
            X.t r2 = new X.t
            r2.<init>()
            r1.w0(r2)
            return
    }

    @Override // q0.m0
    public final void C(x0.i r5) {
            r4 = this;
            X.s r0 = r4.f4942s
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.a()
            r2 = 1
            if (r0 != r2) goto Ld
            r1 = r2
        Ld:
            J1.d[] r0 = x0.r.f7886a
            x0.s r0 = x0.p.f7869k
            J1.d[] r2 = x0.r.f7886a
            r3 = 4
            r2 = r2[r3]
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.a(r5, r1)
            A.K r0 = new A.K
            r1 = 19
            r0.<init>(r1, r4)
            x0.s r1 = x0.h.f7819u
            x0.a r2 = new x0.a
            r3 = 0
            r2.<init>(r3, r0)
            r5.c(r1, r2)
            return
    }

    @Override // X.c
    public final void L(X.s r7) {
            r6 = this;
            X.s r0 = r6.f4942s
            boolean r0 = D1.i.a(r0, r7)
            if (r0 != 0) goto Lae
            boolean r0 = r7.a()
            r1 = 0
            if (r0 == 0) goto L1d
            M1.w r2 = r6.k0()
            n.D r3 = new n.D
            r3.<init>(r6, r1)
            r4 = 3
            r5 = 0
            M1.AbstractC0157x.p(r2, r1, r5, r3, r4)
        L1d:
            boolean r2 = r6.f2873p
            if (r2 == 0) goto L24
            q0.AbstractC0754f.o(r6)
        L24:
            n.C r2 = r6.f4943t
            q.i r3 = r2.f4938q
            if (r3 == 0) goto L53
            if (r0 == 0) goto L45
            q.d r4 = r2.f4939r
            if (r4 == 0) goto L3a
            q.e r5 = new q.e
            r5.<init>(r4)
            r2.w0(r3, r5)
            r2.f4939r = r1
        L3a:
            q.d r4 = new q.d
            r4.<init>()
            r2.w0(r3, r4)
            r2.f4939r = r4
            goto L53
        L45:
            q.d r4 = r2.f4939r
            if (r4 == 0) goto L53
            q.e r5 = new q.e
            r5.<init>(r4)
            r2.w0(r3, r5)
            r2.f4939r = r1
        L53:
            n.G r2 = r6.f4945v
            boolean r3 = r2.f4949q
            if (r0 != r3) goto L5a
            goto L7f
        L5a:
            if (r0 != 0) goto L66
            n.H r3 = r2.w0()
            if (r3 == 0) goto L7d
            r3.w0(r1)
            goto L7d
        L66:
            q0.Z r3 = r2.f4950r
            if (r3 == 0) goto L7d
            S.p r3 = r3.I0()
            boolean r3 = r3.f2873p
            if (r3 == 0) goto L7d
            n.H r3 = r2.w0()
            if (r3 == 0) goto L7d
            q0.Z r4 = r2.f4950r
            r3.w0(r4)
        L7d:
            r2.f4949q = r0
        L7f:
            n.F r2 = r6.f4944u
            if (r0 == 0) goto La1
            r2.getClass()
            D1.t r3 = new D1.t
            r3.<init>()
            A.g0 r4 = new A.g0
            r5 = 4
            r4.<init>(r3, r5, r2)
            q0.AbstractC0754f.q(r2, r4)
            java.lang.Object r3 = r3.f943d
            t.w r3 = (t.w) r3
            if (r3 == 0) goto L9e
            r3.a()
            r1 = r3
        L9e:
            r2.f4946q = r1
            goto Laa
        La1:
            t.w r3 = r2.f4946q
            if (r3 == 0) goto La8
            r3.b()
        La8:
            r2.f4946q = r1
        Laa:
            r2.f4947r = r0
            r6.f4942s = r7
        Lae:
            return
    }

    @Override // q0.InterfaceC0764p
    public final void P(q0.Z r2) {
            r1 = this;
            n.G r0 = r1.f4945v
            r0.P(r2)
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final void z0(q.C0735i r5) {
            r4 = this;
            n.C r0 = r4.f4943t
            q.i r1 = r0.f4938q
            boolean r1 = D1.i.a(r1, r5)
            if (r1 != 0) goto L1f
            q.i r1 = r0.f4938q
            if (r1 == 0) goto L1a
            q.d r2 = r0.f4939r
            if (r2 == 0) goto L1a
            q.e r3 = new q.e
            r3.<init>(r2)
            r1.b(r3)
        L1a:
            r1 = 0
            r0.f4939r = r1
            r0.f4938q = r5
        L1f:
            return
    }
}
