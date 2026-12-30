package f0;
/* renamed from: f0.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0337p extends f0.AbstractC0341t {

    /* renamed from: b  reason: collision with root package name */
    public final float f4130b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4131c;

    public C0337p(float r3, float r4) {
            r2 = this;
            r0 = 3
            r1 = 0
            r2.<init>(r0, r1)
            r2.f4130b = r3
            r2.f4131c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof f0.C0337p
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            f0.p r5 = (f0.C0337p) r5
            float r1 = r5.f4130b
            float r3 = r4.f4130b
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f4131c
            float r5 = r5.f4131c
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f4130b
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f4131c
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RelativeLineTo(dx="
            r0.<init>(r1)
            float r1 = r3.f4130b
            r0.append(r1)
            java.lang.String r1 = ", dy="
            r0.append(r1)
            float r1 = r3.f4131c
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
