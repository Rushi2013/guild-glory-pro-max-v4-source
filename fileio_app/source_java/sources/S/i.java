package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i implements S.d {

    /* renamed from: a  reason: collision with root package name */
    public final float f2853a;

    /* renamed from: b  reason: collision with root package name */
    public final float f2854b;

    public i(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f2853a = r1
            r0.f2854b = r2
            return
    }

    @Override // S.d
    public final long a(long r5, long r7, L0.k r9) {
            r4 = this;
            r0 = 32
            long r1 = r7 >> r0
            int r1 = (int) r1
            long r2 = r5 >> r0
            int r0 = (int) r2
            int r1 = r1 - r0
            float r0 = (float) r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            long r5 = r5 & r2
            int r5 = (int) r5
            int r7 = r7 - r5
            float r5 = (float) r7
            float r5 = r5 / r1
            L0.k r6 = L0.k.f1917d
            float r7 = r4.f2853a
            if (r9 != r6) goto L20
            goto L23
        L20:
            r6 = -1
            float r6 = (float) r6
            float r7 = r7 * r6
        L23:
            r6 = 1
            float r6 = (float) r6
            float r7 = r7 + r6
            float r7 = r7 * r0
            float r8 = r4.f2854b
            float r6 = r6 + r8
            float r6 = r6 * r5
            int r5 = java.lang.Math.round(r7)
            int r6 = java.lang.Math.round(r6)
            long r5 = a.AbstractC0220a.d(r5, r6)
            return r5
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.i r5 = (S.i) r5
            float r1 = r5.f2853a
            float r3 = r4.f2853a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f2854b
            float r5 = r5.f2854b
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f2853a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f2854b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BiasAlignment(horizontalBias="
            r0.<init>(r1)
            float r1 = r3.f2853a
            r0.append(r1)
            java.lang.String r1 = ", verticalBias="
            r0.append(r1)
            float r1 = r3.f2854b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
