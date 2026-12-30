package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final long f1916a;

    public /* synthetic */ j(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1916a = r1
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

    public static final int b(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            return r2
    }

    public static final int c(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            return r1
    }

    public static java.lang.String d(long r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 32
            long r1 = r3 >> r1
            int r1 = (int) r1
            r0.append(r1)
            java.lang.String r1 = " x "
            r0.append(r1)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.j
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.j r7 = (L0.j) r7
            long r2 = r7.f1916a
            long r4 = r6.f1916a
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
            long r0 = r2.f1916a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f1916a
            java.lang.String r0 = d(r0)
            return r0
    }
}
