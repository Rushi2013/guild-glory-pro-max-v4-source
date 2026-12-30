package m;
/* renamed from: m.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0461k extends m.AbstractC0465o {

    /* renamed from: a  reason: collision with root package name */
    public float f4846a;

    public C0461k(float r1) {
            r0 = this;
            r0.<init>()
            r0.f4846a = r1
            return
    }

    @Override // m.AbstractC0465o
    public final float a(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            float r1 = r0.f4846a
            return r1
        L5:
            r1 = 0
            return r1
    }

    @Override // m.AbstractC0465o
    public final int b() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // m.AbstractC0465o
    public final m.AbstractC0465o c() {
            r2 = this;
            m.k r0 = new m.k
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    @Override // m.AbstractC0465o
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f4846a = r0
            return
    }

    @Override // m.AbstractC0465o
    public final void e(float r1, int r2) {
            r0 = this;
            if (r2 != 0) goto L4
            r0.f4846a = r1
        L4:
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof m.C0461k
            if (r0 == 0) goto L10
            m.k r2 = (m.C0461k) r2
            float r2 = r2.f4846a
            float r0 = r1.f4846a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f4846a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector1D: value = "
            r0.<init>(r1)
            float r1 = r2.f4846a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
