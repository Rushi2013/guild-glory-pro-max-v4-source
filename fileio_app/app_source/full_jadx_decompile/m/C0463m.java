package m;
/* renamed from: m.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0463m extends m.AbstractC0465o {

    /* renamed from: a  reason: collision with root package name */
    public float f4852a;

    /* renamed from: b  reason: collision with root package name */
    public float f4853b;

    /* renamed from: c  reason: collision with root package name */
    public float f4854c;

    public C0463m(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.f4852a = r1
            r0.f4853b = r2
            r0.f4854c = r3
            return
    }

    @Override // m.AbstractC0465o
    public final float a(int r2) {
            r1 = this;
            if (r2 == 0) goto L10
            r0 = 1
            if (r2 == r0) goto Ld
            r0 = 2
            if (r2 == r0) goto La
            r2 = 0
            goto L12
        La:
            float r2 = r1.f4854c
            goto L12
        Ld:
            float r2 = r1.f4853b
            goto L12
        L10:
            float r2 = r1.f4852a
        L12:
            return r2
    }

    @Override // m.AbstractC0465o
    public final int b() {
            r1 = this;
            r0 = 3
            return r0
    }

    @Override // m.AbstractC0465o
    public final m.AbstractC0465o c() {
            r2 = this;
            m.m r0 = new m.m
            r1 = 0
            r0.<init>(r1, r1, r1)
            return r0
    }

    @Override // m.AbstractC0465o
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f4852a = r0
            r1.f4853b = r0
            r1.f4854c = r0
            return
    }

    @Override // m.AbstractC0465o
    public final void e(float r2, int r3) {
            r1 = this;
            if (r3 == 0) goto Lf
            r0 = 1
            if (r3 == r0) goto Lc
            r0 = 2
            if (r3 == r0) goto L9
            goto L11
        L9:
            r1.f4854c = r2
            goto L11
        Lc:
            r1.f4853b = r2
            goto L11
        Lf:
            r1.f4852a = r2
        L11:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof m.C0463m
            if (r0 == 0) goto L20
            m.m r3 = (m.C0463m) r3
            float r0 = r3.f4852a
            float r1 = r2.f4852a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            float r0 = r3.f4853b
            float r1 = r2.f4853b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            float r3 = r3.f4854c
            float r0 = r2.f4854c
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            return r3
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f4852a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4853b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f4854c
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector3D: v1 = "
            r0.<init>(r1)
            float r1 = r2.f4852a
            r0.append(r1)
            java.lang.String r1 = ", v2 = "
            r0.append(r1)
            float r1 = r2.f4853b
            r0.append(r1)
            java.lang.String r1 = ", v3 = "
            r0.append(r1)
            float r1 = r2.f4854c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
