package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final long f1909a;

    public /* synthetic */ g(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1909a = r1
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.g
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.g r7 = (L0.g) r7
            long r2 = r7.f1909a
            long r4 = r6.f1909a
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
            long r0 = r2.f1909a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f1909a
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 32
            long r3 = r0 >> r3
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            java.lang.String r3 = L0.e.b(r3)
            r2.append(r3)
            java.lang.String r3 = " x "
            r2.append(r3)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.String r0 = L0.e.b(r0)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L3e
        L3c:
            java.lang.String r0 = "DpSize.Unspecified"
        L3e:
            return r0
    }
}
