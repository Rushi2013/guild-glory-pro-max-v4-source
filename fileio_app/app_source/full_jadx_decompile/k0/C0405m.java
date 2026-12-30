package k0;
/* renamed from: k0.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0405m extends S.p implements q0.p0, q0.k0, q0.InterfaceC0759k {

    /* renamed from: q  reason: collision with root package name */
    public boolean f4452q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f4453r;

    @Override // q0.k0
    public final void N() {
            r0 = this;
            r0.y0()
            return
    }

    @Override // q0.k0
    public final void W(k0.C0401i r1, k0.EnumC0402j r2, long r3) {
            r0 = this;
            k0.j r3 = k0.EnumC0402j.f4447e
            if (r2 != r3) goto L20
            int r2 = r1.f4445c
            r3 = 4
            boolean r2 = k0.q.d(r2, r3)
            if (r2 == 0) goto L14
            r1 = 1
            r0.f4453r = r1
            r0.x0()
            goto L20
        L14:
            int r1 = r1.f4445c
            r2 = 5
            boolean r1 = k0.q.d(r1, r2)
            if (r1 == 0) goto L20
            r0.y0()
        L20:
            return
    }

    @Override // S.p
    public final void p0() {
            r0 = this;
            r0.y0()
            return
    }

    @Override // q0.p0
    public final /* bridge */ /* synthetic */ java.lang.Object t() {
            r1 = this;
            java.lang.String r0 = "androidx.compose.ui.input.pointer.PointerHoverIcon"
            return r0
    }

    public final void w0() {
            r4 = this;
            k0.a r0 = w.N.f7389b
            D1.t r1 = new D1.t
            r1.<init>()
            k0.l r2 = new k0.l
            r3 = 2
            r2.<init>(r1, r3)
            q0.AbstractC0754f.w(r4, r2)
            java.lang.Object r1 = r1.f943d
            k0.m r1 = (k0.C0405m) r1
            G.T0 r1 = r0.AbstractC0833m0.f6844s
            java.lang.Object r1 = q0.AbstractC0754f.i(r4, r1)
            k0.p r1 = (k0.p) r1
            if (r1 == 0) goto L27
            r0.t r1 = (r0.C0845t) r1
            r0.O r2 = r0.O.f6666a
            r0.w r1 = r1.f6889a
            r2.a(r1, r0)
        L27:
            return
    }

    public final void x0() {
            r2 = this;
            D1.p r0 = new D1.p
            r0.<init>()
            r1 = 1
            r0.f939d = r1
            boolean r1 = r2.f4452q
            if (r1 != 0) goto L14
            V.d r1 = new V.d
            r1.<init>(r0)
            q0.AbstractC0754f.x(r2, r1)
        L14:
            boolean r0 = r0.f939d
            if (r0 == 0) goto L1b
            r2.w0()
        L1b:
            return
    }

    public final void y0() {
            r3 = this;
            boolean r0 = r3.f4453r
            if (r0 == 0) goto L42
            r0 = 0
            r3.f4453r = r0
            boolean r0 = r3.f2873p
            if (r0 == 0) goto L42
            D1.t r0 = new D1.t
            r0.<init>()
            k0.l r1 = new k0.l
            r2 = 0
            r1.<init>(r0, r2)
            q0.AbstractC0754f.w(r3, r1)
            java.lang.Object r0 = r0.f943d
            k0.m r0 = (k0.C0405m) r0
            if (r0 == 0) goto L25
            r0.w0()
            r1.m r0 = r1.C0871m.f7018a
            goto L26
        L25:
            r0 = 0
        L26:
            if (r0 != 0) goto L42
            G.T0 r0 = r0.AbstractC0833m0.f6844s
            java.lang.Object r0 = q0.AbstractC0754f.i(r3, r0)
            k0.p r0 = (k0.p) r0
            if (r0 == 0) goto L42
            r0.t r0 = (r0.C0845t) r0
            k0.n r1 = k0.o.f4455a
            r1.getClass()
            k0.a r1 = k0.q.f4456a
            r0.O r2 = r0.O.f6666a
            r0.w r0 = r0.f6889a
            r2.a(r0, r1)
        L42:
            return
    }
}
