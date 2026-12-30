package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements L0.b {

    /* renamed from: d  reason: collision with root package name */
    public final float f1902d;

    /* renamed from: e  reason: collision with root package name */
    public final float f1903e;

    public c(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f1902d = r1
            r0.f1903e = r2
            return
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            float r0 = r1.f1902d
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof L0.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            L0.c r5 = (L0.c) r5
            float r1 = r5.f1902d
            float r3 = r4.f1902d
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f1903e
            float r5 = r5.f1903e
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f1902d
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f1903e
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            float r0 = r1.f1903e
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DensityImpl(density="
            r0.<init>(r1)
            float r1 = r3.f1902d
            r0.append(r1)
            java.lang.String r1 = ", fontScale="
            r0.append(r1)
            float r1 = r3.f1903e
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
