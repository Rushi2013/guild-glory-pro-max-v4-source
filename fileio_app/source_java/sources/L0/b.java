package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface b {
    default long B(long r4) {
            r3 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L29
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r0 = r3.H(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r3.H(r4)
            long r0 = Y.d.E(r0, r4)
        L29:
            return r0
    }

    default long D(float r4) {
            r3 = this;
            float[] r0 = M0.b.f1948a
            float r0 = r3.q()
            r1 = 1065604874(0x3f83d70a, float:1.03)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            r1 = 4294967296(0x100000000, double:2.121995791E-314)
            if (r0 != 0) goto L21
            float r0 = r3.q()
            float r4 = r4 / r0
            long r0 = F1.a.V(r4, r1)
            return r0
        L21:
            float r0 = r3.q()
            M0.a r0 = M0.b.a(r0)
            if (r0 == 0) goto L30
            float r4 = r0.a(r4)
            goto L35
        L30:
            float r0 = r3.q()
            float r4 = r4 / r0
        L35:
            long r0 = F1.a.V(r4, r1)
            return r0
    }

    default long E(long r4) {
            r3 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L1d
            float r0 = Y.i.d(r4)
            float r0 = r3.f0(r0)
            float r4 = Y.i.b(r4)
            float r4 = r3.f0(r4)
            long r0 = i0.c.b(r0, r4)
        L1d:
            return r0
    }

    default float H(float r2) {
            r1 = this;
            float r0 = r1.b()
            float r0 = r0 * r2
            return r0
    }

    default float I(long r5) {
            r4 = this;
            long r0 = L0.m.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = L0.n.a(r0, r2)
            if (r0 == 0) goto L18
            float r5 = r4.e0(r5)
            float r5 = r4.H(r5)
            return r5
        L18:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Only Sp can convert to Px"
            r5.<init>(r6)
            throw r5
    }

    default long U(float r3) {
            r2 = this;
            float r3 = r2.f0(r3)
            long r0 = r2.D(r3)
            return r0
    }

    float b();

    default float d0(int r2) {
            r1 = this;
            float r2 = (float) r2
            float r0 = r1.b()
            float r2 = r2 / r0
            return r2
    }

    default float e0(long r5) {
            r4 = this;
            long r0 = L0.m.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = L0.n.a(r0, r2)
            if (r0 == 0) goto L3f
            float[] r0 = M0.b.f1948a
            float r0 = r4.q()
            r1 = 1065604874(0x3f83d70a, float:1.03)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L35
            float r0 = r4.q()
            M0.a r0 = M0.b.a(r0)
            float r5 = L0.m.c(r5)
            if (r0 != 0) goto L30
            float r6 = r4.q()
            float r6 = r6 * r5
            goto L34
        L30:
            float r6 = r0.b(r5)
        L34:
            return r6
        L35:
            float r5 = L0.m.c(r5)
            float r6 = r4.q()
            float r6 = r6 * r5
            return r6
        L3f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Only Sp can convert to Px"
            r5.<init>(r6)
            throw r5
    }

    default float f0(float r2) {
            r1 = this;
            float r0 = r1.b()
            float r2 = r2 / r0
            return r2
    }

    default int k(float r2) {
            r1 = this;
            float r2 = r1.H(r2)
            boolean r0 = java.lang.Float.isInfinite(r2)
            if (r0 == 0) goto Le
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L12
        Le:
            int r2 = java.lang.Math.round(r2)
        L12:
            return r2
    }

    float q();
}
