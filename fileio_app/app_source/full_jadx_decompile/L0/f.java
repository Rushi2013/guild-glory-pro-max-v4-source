package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final long f1908a;

    public /* synthetic */ f(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1908a = r1
            return
    }

    public static java.lang.String a(long r3) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            r1 = 32
            long r1 = r3 >> r1
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            java.lang.String r3 = L0.e.b(r3)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            goto L43
        L41:
            java.lang.String r3 = "DpOffset.Unspecified"
        L43:
            return r3
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.f
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.f r7 = (L0.f) r7
            long r2 = r7.f1908a
            long r4 = r6.f1908a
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
            long r0 = r2.f1908a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f1908a
            java.lang.String r0 = a(r0)
            return r0
    }
}
