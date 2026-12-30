package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: b  reason: collision with root package name */
    public static final L0.n[] f1921b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final long f1922c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final long f1923a;

    static {
            L0.n r0 = new L0.n
            r1 = 0
            r0.<init>(r1)
            L0.n r3 = new L0.n
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            r3.<init>(r4)
            L0.n r4 = new L0.n
            r5 = 8589934592(0x200000000, double:4.243991582E-314)
            r4.<init>(r5)
            L0.n[] r0 = new L0.n[]{r0, r3, r4}
            L0.m.f1921b = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            long r0 = F1.a.V(r0, r1)
            L0.m.f1922c = r0
            return
    }

    public /* synthetic */ m(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1923a = r1
            return
    }

    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static final long b(long r3) {
            L0.n[] r0 = L0.m.f1921b
            r1 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r3 = r3 & r1
            r1 = 32
            long r3 = r3 >>> r1
            int r3 = (int) r3
            r3 = r0[r3]
            long r3 = r3.f1924a
            return r3
    }

    public static final float c(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static java.lang.String d(long r4) {
            long r0 = b(r4)
            r2 = 0
            boolean r2 = L0.n.a(r0, r2)
            if (r2 == 0) goto Lf
            java.lang.String r4 = "Unspecified"
            goto L53
        Lf:
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = L0.n.a(r0, r2)
            if (r2 == 0) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r4 = c(r4)
            r0.append(r4)
            java.lang.String r4 = ".sp"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            goto L53
        L30:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = L0.n.a(r0, r2)
            if (r0 == 0) goto L51
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r4 = c(r4)
            r0.append(r4)
            java.lang.String r4 = ".em"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            goto L53
        L51:
            java.lang.String r4 = "Invalid"
        L53:
            return r4
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.m
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.m r7 = (L0.m) r7
            long r2 = r7.f1923a
            long r4 = r6.f1923a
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
            long r0 = r2.f1923a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f1923a
            java.lang.String r0 = d(r0)
            return r0
    }
}
