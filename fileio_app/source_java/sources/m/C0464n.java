package m;
/* renamed from: m.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0464n extends m.AbstractC0465o {

    /* renamed from: a  reason: collision with root package name */
    public float f4858a;

    /* renamed from: b  reason: collision with root package name */
    public float f4859b;

    /* renamed from: c  reason: collision with root package name */
    public float f4860c;

    /* renamed from: d  reason: collision with root package name */
    public float f4861d;

    public C0464n(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f4858a = r1
            r0.f4859b = r2
            r0.f4860c = r3
            r0.f4861d = r4
            return
    }

    @Override // m.AbstractC0465o
    public final float a(int r2) {
            r1 = this;
            if (r2 == 0) goto L16
            r0 = 1
            if (r2 == r0) goto L13
            r0 = 2
            if (r2 == r0) goto L10
            r0 = 3
            if (r2 == r0) goto Ld
            r2 = 0
            goto L18
        Ld:
            float r2 = r1.f4861d
            goto L18
        L10:
            float r2 = r1.f4860c
            goto L18
        L13:
            float r2 = r1.f4859b
            goto L18
        L16:
            float r2 = r1.f4858a
        L18:
            return r2
    }

    @Override // m.AbstractC0465o
    public final int b() {
            r1 = this;
            r0 = 4
            return r0
    }

    @Override // m.AbstractC0465o
    public final m.AbstractC0465o c() {
            r2 = this;
            m.n r0 = new m.n
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            return r0
    }

    @Override // m.AbstractC0465o
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f4858a = r0
            r1.f4859b = r0
            r1.f4860c = r0
            r1.f4861d = r0
            return
    }

    @Override // m.AbstractC0465o
    public final void e(float r2, int r3) {
            r1 = this;
            if (r3 == 0) goto L15
            r0 = 1
            if (r3 == r0) goto L12
            r0 = 2
            if (r3 == r0) goto Lf
            r0 = 3
            if (r3 == r0) goto Lc
            goto L17
        Lc:
            r1.f4861d = r2
            goto L17
        Lf:
            r1.f4860c = r2
            goto L17
        L12:
            r1.f4859b = r2
            goto L17
        L15:
            r1.f4858a = r2
        L17:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof m.C0464n
            if (r0 == 0) goto L28
            m.n r3 = (m.C0464n) r3
            float r0 = r3.f4858a
            float r1 = r2.f4858a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r3.f4859b
            float r1 = r2.f4859b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r3.f4860c
            float r1 = r2.f4860c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r3 = r3.f4861d
            float r0 = r2.f4861d
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            return r3
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f4858a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4859b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4860c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f4861d
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector4D: v1 = "
            r0.<init>(r1)
            float r1 = r2.f4858a
            r0.append(r1)
            java.lang.String r1 = ", v2 = "
            r0.append(r1)
            float r1 = r2.f4859b
            r0.append(r1)
            java.lang.String r1 = ", v3 = "
            r0.append(r1)
            float r1 = r2.f4860c
            r0.append(r1)
            java.lang.String r1 = ", v4 = "
            r0.append(r1)
            float r1 = r2.f4861d
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
