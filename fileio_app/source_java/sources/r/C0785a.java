package r;
/* renamed from: r.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0785a implements r.T {

    /* renamed from: a  reason: collision with root package name */
    public final int f6489a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.String f6490b;

    /* renamed from: c  reason: collision with root package name */
    public final G.C0102j0 f6491c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f6492d;

    public C0785a(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f6489a = r2
            r0.f6490b = r1
            T0.a r1 = T0.a.f2888e
            G.W r2 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r1, r2)
            r0.f6491c = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            G.j0 r1 = G.C0089d.J(r1, r2)
            r0.f6492d = r1
            return
    }

    @Override // r.T
    public final int a(L0.b r1) {
            r0 = this;
            T0.a r1 = r0.e()
            int r1 = r1.f2892d
            return r1
    }

    @Override // r.T
    public final int b(L0.b r1, L0.k r2) {
            r0 = this;
            T0.a r1 = r0.e()
            int r1 = r1.f2889a
            return r1
    }

    @Override // r.T
    public final int c(L0.b r1) {
            r0 = this;
            T0.a r1 = r0.e()
            int r1 = r1.f2890b
            return r1
    }

    @Override // r.T
    public final int d(L0.b r1, L0.k r2) {
            r0 = this;
            T0.a r1 = r0.e()
            int r1 = r1.f2891c
            return r1
    }

    public final T0.a e() {
            r1 = this;
            G.j0 r0 = r1.f6491c
            java.lang.Object r0 = r0.getValue()
            T0.a r0 = (T0.a) r0
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof r.C0785a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.a r4 = (r.C0785a) r4
            int r4 = r4.f6489a
            int r1 = r3.f6489a
            if (r1 != r4) goto L13
            goto L14
        L13:
            r0 = r2
        L14:
            return r0
    }

    public final void f(Y0.S r3, int r4) {
            r2 = this;
            int r0 = r2.f6489a
            if (r4 == 0) goto L7
            r4 = r4 & r0
            if (r4 == 0) goto L21
        L7:
            Y0.O r4 = r3.f3149a
            T0.a r4 = r4.f(r0)
            G.j0 r1 = r2.f6491c
            r1.setValue(r4)
            Y0.O r3 = r3.f3149a
            boolean r3 = r3.o(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            G.j0 r4 = r2.f6492d
            r4.setValue(r3)
        L21:
            return
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f6489a
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f6490b
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            T0.a r1 = r3.e()
            int r1 = r1.f2889a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            T0.a r2 = r3.e()
            int r2 = r2.f2890b
            r0.append(r2)
            r0.append(r1)
            T0.a r2 = r3.e()
            int r2 = r2.f2891c
            r0.append(r2)
            r0.append(r1)
            T0.a r1 = r3.e()
            int r1 = r1.f2892d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
