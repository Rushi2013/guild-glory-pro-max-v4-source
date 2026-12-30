package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final long f1910a;

    public /* synthetic */ h(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1910a = r1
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

    public static final long b(long r4, long r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            long r2 = r6 >> r0
            int r2 = (int) r2
            int r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            long r5 = r6 & r2
            int r5 = (int) r5
            int r4 = r4 - r5
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            return r4
    }

    public static final long c(long r4, long r6) {
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            long r2 = r6 >> r0
            int r2 = (int) r2
            int r1 = r1 + r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            long r5 = r6 & r2
            int r5 = (int) r5
            int r4 = r4 + r5
            long r5 = (long) r1
            long r5 = r5 << r0
            long r0 = (long) r4
            long r0 = r0 & r2
            long r4 = r5 | r0
            return r4
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.h
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.h r7 = (L0.h) r7
            long r2 = r7.f1910a
            long r4 = r6.f1910a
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
            long r0 = r2.f1910a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            r1 = 32
            long r2 = r6.f1910a
            long r4 = r2 >> r1
            int r1 = (int) r4
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r2 & r4
            int r1 = (int) r1
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
