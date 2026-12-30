package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f implements S.d {

    /* renamed from: a  reason: collision with root package name */
    public final float f2850a;

    public f(float r1) {
            r0 = this;
            r0.<init>()
            r0.f2850a = r1
            return
    }

    @Override // S.d
    public final long a(long r4, long r6, L0.k r8) {
            r3 = this;
            r8 = 32
            long r0 = r6 >> r8
            int r0 = (int) r0
            long r1 = r4 >> r8
            int r1 = (int) r1
            int r0 = r0 - r1
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r1
            int r6 = (int) r6
            long r4 = r4 & r1
            int r4 = (int) r4
            int r6 = r6 - r4
            long r4 = i0.c.c(r0, r6)
            long r6 = r4 >> r8
            int r6 = (int) r6
            float r6 = (float) r6
            r7 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r7
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = (float) r4
            float r4 = r4 / r7
            r5 = 1
            float r5 = (float) r5
            float r7 = r3.f2850a
            float r7 = r7 + r5
            float r7 = r7 * r6
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r5 + r6
            float r5 = r5 * r4
            int r4 = java.lang.Math.round(r7)
            int r5 = java.lang.Math.round(r5)
            long r4 = a.AbstractC0220a.d(r4, r5)
            return r4
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.f r4 = (S.f) r4
            float r4 = r4.f2850a
            float r1 = r3.f2850a
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = java.lang.Float.compare(r4, r4)
            if (r4 == 0) goto L20
            return r2
        L20:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f2850a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BiasAbsoluteAlignment(horizontalBias="
            r0.<init>(r1)
            float r1 = r2.f2850a
            r0.append(r1)
            java.lang.String r1 = ", verticalBias=-1.0)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
