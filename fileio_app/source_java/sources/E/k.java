package E;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k implements E.g {

    /* renamed from: a  reason: collision with root package name */
    public final S.h f975a;

    /* renamed from: b  reason: collision with root package name */
    public final int f976b;

    public k(S.h r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f975a = r1
            r0.f976b = r2
            return
    }

    @Override // E.g
    public final int a(L0.i r3, long r4, int r6) {
            r2 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r4 & r0
            int r3 = (int) r3
            int r4 = r2.f976b
            int r5 = r4 * 2
            int r5 = r3 - r5
            if (r6 < r5) goto L1f
            int r3 = r3 - r6
            float r3 = (float) r3
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            r4 = 1
            float r4 = (float) r4
            r5 = 0
            float r4 = r4 + r5
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            return r3
        L1f:
            S.h r5 = r2.f975a
            int r5 = r5.a(r6, r3)
            int r3 = r3 - r4
            int r3 = r3 - r6
            int r3 = a.AbstractC0220a.u(r5, r4, r3)
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E.k
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E.k r5 = (E.k) r5
            S.h r1 = r5.f975a
            S.h r3 = r4.f975a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f976b
            int r5 = r5.f976b
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            S.h r0 = r2.f975a
            float r0 = r0.f2852a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.f976b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Vertical(alignment="
            r0.<init>(r1)
            S.h r1 = r3.f975a
            r0.append(r1)
            java.lang.String r1 = ", margin="
            r0.append(r1)
            int r1 = r3.f976b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
