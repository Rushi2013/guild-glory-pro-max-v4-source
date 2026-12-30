package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d implements L0.b {

    /* renamed from: d  reason: collision with root package name */
    public final float f1904d;

    /* renamed from: e  reason: collision with root package name */
    public final float f1905e;

    /* renamed from: f  reason: collision with root package name */
    public final M0.a f1906f;

    public d(float r1, float r2, M0.a r3) {
            r0 = this;
            r0.<init>()
            r0.f1904d = r1
            r0.f1905e = r2
            r0.f1906f = r3
            return
    }

    @Override // L0.b
    public final long D(float r3) {
            r2 = this;
            M0.a r0 = r2.f1906f
            float r3 = r0.a(r3)
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            long r0 = F1.a.V(r3, r0)
            return r0
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            float r0 = r1.f1904d
            return r0
    }

    @Override // L0.b
    public final float e0(long r5) {
            r4 = this;
            long r0 = L0.m.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = L0.n.a(r0, r2)
            if (r0 == 0) goto L1a
            M0.a r0 = r4.f1906f
            float r5 = L0.m.c(r5)
            float r5 = r0.b(r5)
            return r5
        L1a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Only Sp can convert to Px"
            r5.<init>(r6)
            throw r5
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof L0.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            L0.d r5 = (L0.d) r5
            float r1 = r5.f1904d
            float r3 = r4.f1904d
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f1905e
            float r3 = r5.f1905e
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            M0.a r1 = r4.f1906f
            M0.a r5 = r5.f1906f
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f1904d
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f1905e
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            M0.a r1 = r3.f1906f
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            float r0 = r1.f1905e
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DensityWithConverter(density="
            r0.<init>(r1)
            float r1 = r2.f1904d
            r0.append(r1)
            java.lang.String r1 = ", fontScale="
            r0.append(r1)
            float r1 = r2.f1905e
            r0.append(r1)
            java.lang.String r1 = ", converter="
            r0.append(r1)
            M0.a r1 = r2.f1906f
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
