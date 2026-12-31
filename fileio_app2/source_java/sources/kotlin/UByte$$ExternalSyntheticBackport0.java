package kotlin;
/* compiled from: D8$$SyntheticClass */
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final /* synthetic */ class UByte$$ExternalSyntheticBackport0 {
    public static /* synthetic */ int m(int r4, int r5) {
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = (long) r5
            long r4 = r4 & r2
            long r0 = r0 / r4
            int r4 = (int) r0
            return r4
    }

    public static /* synthetic */ int m(long r2, long r4) {
            r0 = -9223372036854775808
            long r2 = r2 ^ r0
            long r4 = r4 ^ r0
            int r2 = java.lang.Long.compare(r2, r4)
            return r2
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* synthetic */ long m6691m(long r7, long r9) {
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r3 = -9223372036854775808
            if (r2 >= 0) goto L13
            long r0 = r7 ^ r3
            long r2 = r9 ^ r3
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L11
            return r7
        L11:
            long r7 = r7 - r9
            return r7
        L13:
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 < 0) goto L19
            long r7 = r7 % r9
            return r7
        L19:
            r2 = 1
            long r5 = r7 >>> r2
            long r5 = r5 / r9
            long r5 = r5 << r2
            long r5 = r5 * r9
            long r7 = r7 - r5
            long r5 = r7 ^ r3
            long r2 = r9 ^ r3
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 < 0) goto L29
            goto L2a
        L29:
            r9 = r0
        L2a:
            long r7 = r7 - r9
            return r7
    }

    public static /* synthetic */ int m$1(int r4, int r5) {
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = (long) r5
            long r4 = r4 & r2
            long r0 = r0 % r4
            int r4 = (int) r0
            return r4
    }

    public static /* synthetic */ long m$1(long r7, long r9) {
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r3 = -9223372036854775808
            if (r2 >= 0) goto L12
            long r7 = r7 ^ r3
            long r9 = r9 ^ r3
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto Lf
            return r0
        Lf:
            r7 = 1
            return r7
        L12:
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 < 0) goto L18
            long r7 = r7 / r9
            return r7
        L18:
            r0 = 1
            long r1 = r7 >>> r0
            long r1 = r1 / r9
            long r1 = r1 << r0
            long r5 = r1 * r9
            long r7 = r7 - r5
            long r7 = r7 ^ r3
            long r9 = r9 ^ r3
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 < 0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            long r7 = (long) r0
            long r1 = r1 + r7
            return r1
    }

    public static /* synthetic */ int m$2(int r1, int r2) {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 ^ r0
            r2 = r2 ^ r0
            int r1 = java.lang.Integer.compare(r1, r2)
            return r1
    }
}
