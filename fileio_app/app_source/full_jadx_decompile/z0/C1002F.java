package z0;
/* renamed from: z0.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1002F {

    /* renamed from: b  reason: collision with root package name */
    public static final long f8105b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f8106c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final long f8107a;

    static {
            r0 = 0
            long r0 = Y.f.e(r0, r0)
            z0.C1002F.f8105b = r0
            return
    }

    public /* synthetic */ C1002F(long r1) {
            r0 = this;
            r0.<init>()
            r0.f8107a = r1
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

    public static final boolean b(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            if (r0 != r3) goto L10
            r3 = 1
            goto L11
        L10:
            r3 = 0
        L11:
            return r3
    }

    public static final int c(long r1) {
            int r0 = d(r1)
            int r1 = e(r1)
            int r0 = r0 - r1
            return r0
    }

    public static final int d(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            if (r0 <= r3) goto Lf
            goto L10
        Lf:
            r0 = r3
        L10:
            return r0
    }

    public static final int e(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            if (r0 <= r3) goto Lf
            r0 = r3
        Lf:
            return r0
    }

    public static final boolean f(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            if (r0 <= r3) goto L10
            r3 = 1
            goto L11
        L10:
            r3 = 0
        L11:
            return r3
    }

    public static java.lang.String g(long r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextRange("
            r0.<init>(r1)
            r1 = 32
            long r1 = r3 >> r1
            int r1 = (int) r1
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            r4 = 41
            java.lang.String r3 = A.AbstractC0016m.g(r0, r3, r4)
            return r3
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof z0.C1002F
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            z0.F r7 = (z0.C1002F) r7
            long r2 = r7.f8107a
            long r4 = r6.f8107a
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
            long r0 = r2.f8107a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f8107a
            java.lang.String r0 = g(r0)
            return r0
    }
}
