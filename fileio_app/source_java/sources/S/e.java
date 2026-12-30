package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e implements S.c {

    /* renamed from: a  reason: collision with root package name */
    public final float f2849a;

    public e(float r1) {
            r0 = this;
            r0.<init>()
            r0.f2849a = r1
            return
    }

    @Override // S.c
    public final int a(int r1, int r2, L0.k r3) {
            r0 = this;
            int r2 = r2 - r1
            float r1 = (float) r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r2 = 1
            float r2 = (float) r2
            float r3 = r0.f2849a
            float r2 = r2 + r3
            float r2 = r2 * r1
            int r1 = java.lang.Math.round(r2)
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.e r4 = (S.e) r4
            float r1 = r3.f2849a
            float r4 = r4.f2849a
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f2849a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Horizontal(bias="
            r0.<init>(r1)
            float r1 = r3.f2849a
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
