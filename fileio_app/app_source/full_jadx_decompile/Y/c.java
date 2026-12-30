package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final long f3093a;

    public /* synthetic */ c(long r1) {
            r0 = this;
            r0.<init>()
            r0.f3093a = r1
            return
    }

    public static long a(long r4, float r6, int r7) {
            r0 = r7 & 1
            r1 = 32
            if (r0 == 0) goto Le
            long r2 = r4 >> r1
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            goto Lf
        Le:
            r0 = 0
        Lf:
            r7 = r7 & 2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r7 == 0) goto L1e
            long r4 = r4 & r2
            int r4 = (int) r4
            float r6 = java.lang.Float.intBitsToFloat(r4)
        L1e:
            int r4 = java.lang.Float.floatToRawIntBits(r0)
            long r4 = (long) r4
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r6 = (long) r6
            long r4 = r4 << r1
            long r6 = r6 & r2
            long r4 = r4 | r6
            return r4
    }

    public static final boolean b(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static final float c(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r0 = r0 * r0
            float r3 = r3 * r3
            float r3 = r3 + r0
            double r3 = (double) r3
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            return r3
    }

    public static final float d(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    public static final float e(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static final boolean f(long r2) {
            r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r0 = 9187343246269874177(0x7f8000017f800001, double:1.4044497680738353E306)
            long r0 = r2 - r0
            long r2 = ~r2
            long r2 = r2 & r0
            r0 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r2 = r2 & r0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    public static final long g(long r6, long r8) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r8 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            long r7 = r8 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r6 = r6 - r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r8 = r4 & r2
            long r6 = r6 | r8
            return r6
    }

    public static final long h(long r5, long r7) {
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r7 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r6 = r7 & r3
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 + r5
            int r5 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r7 = r7 << r0
            long r5 = r5 & r3
            long r5 = r5 | r7
            return r5
    }

    public static final long i(float r6, long r7) {
            r0 = 32
            long r1 = r7 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 * r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 * r6
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r4 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            long r0 = r4 << r0
            long r6 = r6 & r2
            long r6 = r6 | r0
            return r6
    }

    public static java.lang.String j(long r2) {
            boolean r0 = Y.d.b0(r2)
            if (r0 == 0) goto L32
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Offset("
            r0.<init>(r1)
            float r1 = d(r2)
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = e(r2)
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            goto L34
        L32:
            java.lang.String r2 = "Offset.Unspecified"
        L34:
            return r2
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof Y.c
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            Y.c r7 = (Y.c) r7
            long r2 = r7.f3093a
            long r4 = r6.f3093a
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L11
            goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f3093a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f3093a
            java.lang.String r0 = j(r0)
            return r0
    }
}
