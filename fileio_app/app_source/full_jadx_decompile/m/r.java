package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public double f4890a;

    /* renamed from: b  reason: collision with root package name */
    public double f4891b;

    public r(double r1, double r3) {
            r0 = this;
            r0.<init>()
            r0.f4890a = r1
            r0.f4891b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof m.r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m.r r8 = (m.r) r8
            double r3 = r7.f4890a
            double r5 = r8.f4890a
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7.f4891b
            double r5 = r8.f4891b
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            double r0 = r3.f4890a
            int r0 = java.lang.Double.hashCode(r0)
            int r0 = r0 * 31
            double r1 = r3.f4891b
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComplexDouble(_real="
            r0.<init>(r1)
            double r1 = r3.f4890a
            r0.append(r1)
            java.lang.String r1 = ", _imaginary="
            r0.append(r1)
            double r1 = r3.f4891b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
