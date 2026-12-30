package m;
/* renamed from: m.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0462l extends m.AbstractC0465o {

    /* renamed from: a  reason: collision with root package name */
    public float f4849a;

    /* renamed from: b  reason: collision with root package name */
    public float f4850b;

    public C0462l(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f4849a = r1
            r0.f4850b = r2
            return
    }

    @Override // m.AbstractC0465o
    public final float a(int r2) {
            r1 = this;
            if (r2 == 0) goto La
            r0 = 1
            if (r2 == r0) goto L7
            r2 = 0
            goto Lc
        L7:
            float r2 = r1.f4850b
            goto Lc
        La:
            float r2 = r1.f4849a
        Lc:
            return r2
    }

    @Override // m.AbstractC0465o
    public final int b() {
            r1 = this;
            r0 = 2
            return r0
    }

    @Override // m.AbstractC0465o
    public final m.AbstractC0465o c() {
            r2 = this;
            m.l r0 = new m.l
            r1 = 0
            r0.<init>(r1, r1)
            return r0
    }

    @Override // m.AbstractC0465o
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f4849a = r0
            r1.f4850b = r0
            return
    }

    @Override // m.AbstractC0465o
    public final void e(float r2, int r3) {
            r1 = this;
            if (r3 == 0) goto L9
            r0 = 1
            if (r3 == r0) goto L6
            goto Lb
        L6:
            r1.f4850b = r2
            goto Lb
        L9:
            r1.f4849a = r2
        Lb:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof m.C0462l
            if (r0 == 0) goto L18
            m.l r3 = (m.C0462l) r3
            float r0 = r3.f4849a
            float r1 = r2.f4849a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L18
            float r3 = r3.f4850b
            float r0 = r2.f4850b
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            return r3
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f4849a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f4850b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector2D: v1 = "
            r0.<init>(r1)
            float r1 = r2.f4849a
            r0.append(r1)
            java.lang.String r1 = ", v2 = "
            r0.append(r1)
            float r1 = r2.f4850b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
