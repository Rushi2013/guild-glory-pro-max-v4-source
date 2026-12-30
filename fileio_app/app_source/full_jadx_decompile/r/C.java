package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C implements o0.InterfaceC0565q, p0.InterfaceC0685c, p0.InterfaceC0688f {

    /* renamed from: a  reason: collision with root package name */
    public final r.C0785a f6427a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0102j0 f6428b;

    /* renamed from: c  reason: collision with root package name */
    public final G.C0102j0 f6429c;

    public C(r.C0785a r3) {
            r2 = this;
            r2.<init>()
            r2.f6427a = r3
            G.W r0 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r3, r0)
            r2.f6428b = r1
            G.j0 r3 = G.C0089d.J(r3, r0)
            r2.f6429c = r3
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof r.C
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r.C r2 = (r.C) r2
            r.a r2 = r2.f6427a
            r.a r0 = r1.f6427a
            boolean r2 = D1.i.a(r2, r0)
            return r2
    }

    @Override // p0.InterfaceC0688f
    public final p0.C0690h getKey() {
            r1 = this;
            p0.h r0 = r.W.f6488a
            return r0
    }

    @Override // p0.InterfaceC0688f
    public final java.lang.Object getValue() {
            r1 = this;
            G.j0 r0 = r1.f6429c
            java.lang.Object r0 = r0.getValue()
            r.T r0 = (r.T) r0
            return r0
    }

    @Override // o0.InterfaceC0565q
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r7, o0.InterfaceC0528D r8, long r9) {
            r6 = this;
            G.j0 r0 = r6.f6428b
            java.lang.Object r1 = r0.getValue()
            r.T r1 = (r.T) r1
            L0.k r2 = r7.getLayoutDirection()
            int r1 = r1.b(r7, r2)
            java.lang.Object r2 = r0.getValue()
            r.T r2 = (r.T) r2
            int r2 = r2.c(r7)
            java.lang.Object r3 = r0.getValue()
            r.T r3 = (r.T) r3
            L0.k r4 = r7.getLayoutDirection()
            int r3 = r3.d(r7, r4)
            java.lang.Object r0 = r0.getValue()
            r.T r0 = (r.T) r0
            int r0 = r0.a(r7)
            int r3 = r3 + r1
            int r0 = r0 + r2
            int r4 = -r3
            int r5 = -r0
            long r4 = F1.a.U(r4, r5, r9)
            o0.M r8 = r8.a(r4)
            int r4 = r8.f5239d
            int r4 = r4 + r3
            int r3 = F1.a.y(r9, r4)
            int r4 = r8.f5240e
            int r4 = r4 + r0
            int r9 = F1.a.x(r9, r4)
            D.a0 r10 = new D.a0
            r0 = 1
            r10.<init>(r8, r1, r2, r0)
            s1.u r8 = s1.u.f7170d
            o0.F r7 = r7.s(r3, r9, r8, r10)
            return r7
    }

    public final int hashCode() {
            r1 = this;
            r.a r0 = r1.f6427a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p0.InterfaceC0685c
    public final void j(p0.InterfaceC0689g r4) {
            r3 = this;
            p0.h r0 = r.W.f6488a
            java.lang.Object r4 = r4.i(r0)
            r.T r4 = (r.T) r4
            r.x r0 = new r.x
            r.a r1 = r3.f6427a
            r0.<init>(r1, r4)
            G.j0 r2 = r3.f6428b
            r2.setValue(r0)
            r.P r0 = new r.P
            r0.<init>(r4, r1)
            G.j0 r4 = r3.f6429c
            r4.setValue(r0)
            return
    }
}
