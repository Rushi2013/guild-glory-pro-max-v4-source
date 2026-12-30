package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n extends M1.AbstractC0135a implements O1.o, O1.f {

    /* renamed from: g  reason: collision with root package name */
    public final O1.b f2422g;

    public n(v1.i r2, O1.b r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r0)
            r1.f2422g = r3
            return
    }

    @Override // M1.d0
    public final void F(java.util.concurrent.CancellationException r3) {
            r2 = this;
            r0 = 1
            O1.b r1 = r2.f2422g
            r1.f(r3, r0)
            r2.E(r3)
            return
    }

    @Override // M1.d0, M1.U
    public final void a(java.util.concurrent.CancellationException r3) {
            r2 = this;
            java.lang.Object r0 = r2.Q()
            boolean r1 = r0 instanceof M1.C0147m
            if (r1 != 0) goto L24
            boolean r1 = r0 instanceof M1.b0
            if (r1 == 0) goto L15
            M1.b0 r0 = (M1.b0) r0
            boolean r0 = r0.e()
            if (r0 == 0) goto L15
            goto L24
        L15:
            if (r3 != 0) goto L21
            M1.V r3 = new M1.V
            java.lang.String r0 = r2.H()
            r1 = 0
            r3.<init>(r0, r1, r2)
        L21:
            r2.F(r3)
        L24:
            return
    }

    @Override // M1.AbstractC0135a
    public final void e0(java.lang.Throwable r3, boolean r4) {
            r2 = this;
            r0 = 0
            O1.b r1 = r2.f2422g
            boolean r0 = r1.f(r3, r0)
            if (r0 != 0) goto L10
            if (r4 != 0) goto L10
            v1.i r4 = r2.f1983f
            M1.AbstractC0157x.k(r3, r4)
        L10:
            return
    }

    @Override // M1.AbstractC0135a
    public final void f0(java.lang.Object r3) {
            r2 = this;
            r1.m r3 = (r1.C0871m) r3
            r3 = 0
            O1.b r0 = r2.f2422g
            r1 = 0
            r0.f(r1, r3)
            return
    }

    @Override // O1.p
    public final java.lang.Object i() {
            r1 = this;
            O1.b r0 = r1.f2422g
            java.lang.Object r0 = r0.i()
            return r0
    }

    @Override // O1.p
    public final java.lang.Object k(x1.i r2) {
            r1 = this;
            O1.b r0 = r1.f2422g
            java.lang.Object r2 = r0.k(r2)
            return r2
    }

    @Override // O1.q
    public final java.lang.Object m(java.lang.Object r2) {
            r1 = this;
            O1.b r0 = r1.f2422g
            java.lang.Object r2 = r0.m(r2)
            return r2
    }

    @Override // O1.q
    public final java.lang.Object t(java.lang.Object r2, v1.d r3) {
            r1 = this;
            O1.b r0 = r1.f2422g
            java.lang.Object r2 = r0.t(r2, r3)
            return r2
    }
}
