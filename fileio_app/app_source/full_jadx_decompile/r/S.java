package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S implements r.T {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f6464a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0102j0 f6465b;

    public S(r.D r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f6464a = r2
            G.W r2 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r1, r2)
            r0.f6465b = r1
            return
    }

    @Override // r.T
    public final int a(L0.b r1) {
            r0 = this;
            r.D r1 = r0.e()
            int r1 = r1.f6433d
            return r1
    }

    @Override // r.T
    public final int b(L0.b r1, L0.k r2) {
            r0 = this;
            r.D r1 = r0.e()
            int r1 = r1.f6430a
            return r1
    }

    @Override // r.T
    public final int c(L0.b r1) {
            r0 = this;
            r.D r1 = r0.e()
            int r1 = r1.f6431b
            return r1
    }

    @Override // r.T
    public final int d(L0.b r1, L0.k r2) {
            r0 = this;
            r.D r1 = r0.e()
            int r1 = r1.f6432c
            return r1
    }

    public final r.D e() {
            r1 = this;
            G.j0 r0 = r1.f6465b
            java.lang.Object r0 = r0.getValue()
            r.D r0 = (r.D) r0
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof r.S
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r.D r0 = r1.e()
            r.S r2 = (r.S) r2
            r.D r2 = r2.e()
            boolean r2 = D1.i.a(r0, r2)
            return r2
    }

    public final void f(r.D r2) {
            r1 = this;
            G.j0 r0 = r1.f6465b
            r0.setValue(r2)
            return
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f6464a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f6464a
            r0.append(r1)
            java.lang.String r1 = "(left="
            r0.append(r1)
            r.D r1 = r3.e()
            int r1 = r1.f6430a
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            r.D r1 = r3.e()
            int r1 = r1.f6431b
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            r.D r1 = r3.e()
            int r1 = r1.f6432c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            r.D r1 = r3.e()
            int r1 = r1.f6433d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
