package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements K0.k {

    /* renamed from: a  reason: collision with root package name */
    public final Z.M f1817a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1818b;

    public b(Z.M r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f1817a = r1
            r0.f1818b = r2
            return
    }

    @Override // K0.k
    public final float a() {
            r1 = this;
            float r0 = r1.f1818b
            return r0
    }

    @Override // K0.k
    public final long b() {
            r2 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = Z.C0218t.f3288g
            return r0
    }

    @Override // K0.k
    public final Z.J c() {
            r1 = this;
            Z.M r0 = r1.f1817a
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K0.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.b r5 = (K0.b) r5
            Z.M r1 = r5.f1817a
            Z.M r3 = r4.f1817a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.f1818b
            float r5 = r5.f1818b
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Z.M r0 = r2.f1817a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r2.f1818b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BrushStyle(value="
            r0.<init>(r1)
            Z.M r1 = r3.f1817a
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r3.f1818b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
