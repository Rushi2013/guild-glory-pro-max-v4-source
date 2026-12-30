package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final long f1901a;

    public /* synthetic */ a(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1901a = r1
            return
    }

    public static long a(long r1, int r3, int r4, int r5, int r6, int r7) {
            r0 = r7 & 1
            if (r0 == 0) goto L8
            int r3 = j(r1)
        L8:
            r0 = r7 & 2
            if (r0 == 0) goto L10
            int r4 = h(r1)
        L10:
            r0 = r7 & 4
            if (r0 == 0) goto L18
            int r5 = i(r1)
        L18:
            r7 = r7 & 8
            if (r7 == 0) goto L20
            int r6 = g(r1)
        L20:
            r1 = 1
            r2 = 0
            if (r5 < 0) goto L28
            if (r3 < 0) goto L28
            r7 = r1
            goto L29
        L28:
            r7 = r2
        L29:
            r0 = 0
            if (r7 == 0) goto L75
            if (r4 < r3) goto L2f
            goto L30
        L2f:
            r1 = r2
        L30:
            r2 = 41
            if (r1 == 0) goto L58
            if (r6 < r5) goto L3b
            long r1 = F1.a.B(r3, r4, r5, r6)
            return r1
        L3b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "maxHeight("
            r1.<init>(r3)
            r1.append(r6)
            java.lang.String r3 = ") must be >= minHeight("
            r1.append(r3)
            r1.append(r5)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            F1.a.g0(r1)
            throw r0
        L58:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "maxWidth("
            r1.<init>(r5)
            r1.append(r4)
            java.lang.String r4 = ") must be >= minWidth("
            r1.append(r4)
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            F1.a.g0(r1)
            throw r0
        L75:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "minHeight("
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = ") and minWidth("
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = ") must be >= 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            F1.a.g0(r1)
            throw r0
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

    public static final boolean c(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r0 = r0 + 46
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r1
            if (r3 == 0) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    public static final boolean d(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            r1 = 33
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 == 0) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    public static final boolean e(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r3 = r0 + 15
            long r3 = r5 >> r3
            int r3 = (int) r3
            r3 = r3 & r1
            int r0 = r0 + 46
            long r5 = r5 >> r0
            int r5 = (int) r5
            r5 = r5 & r1
            if (r5 != 0) goto L24
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L25
        L24:
            int r5 = r5 - r2
        L25:
            if (r3 != r5) goto L28
            goto L29
        L28:
            r2 = 0
        L29:
            return r2
    }

    public static final boolean f(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r3 = 2
            r0 = r0 & r3
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            long r3 = r5 >> r3
            int r1 = (int) r3
            r1 = r1 & r0
            r3 = 33
            long r5 = r5 >> r3
            int r5 = (int) r5
            r5 = r5 & r0
            if (r5 != 0) goto L22
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L23
        L22:
            int r5 = r5 - r2
        L23:
            if (r1 != r5) goto L26
            goto L27
        L26:
            r2 = 0
        L27:
            return r2
    }

    public static final int g(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r0 = r0 + 46
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r1
            if (r3 != 0) goto L1e
            r3 = 2147483647(0x7fffffff, float:NaN)
            goto L1f
        L1e:
            int r3 = r3 - r2
        L1f:
            return r3
    }

    public static final int h(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            r1 = 33
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 != 0) goto L1e
            r3 = 2147483647(0x7fffffff, float:NaN)
            goto L1f
        L1e:
            int r3 = r3 - r2
        L1f:
            return r3
    }

    public static final int i(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r0 = r0 + 15
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r1
            return r3
    }

    public static final int j(long r4) {
            r0 = 3
            long r0 = r0 & r4
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r3 = 2
            r0 = r0 & r3
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            long r4 = r4 >> r3
            int r4 = (int) r4
            r4 = r4 & r0
            return r4
    }

    public static java.lang.String k(long r4) {
            int r0 = h(r4)
            java.lang.String r1 = "Infinity"
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r2) goto Ld
            r0 = r1
            goto L11
        Ld:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L11:
            int r3 = g(r4)
            if (r3 != r2) goto L18
            goto L1c
        L18:
            java.lang.String r1 = java.lang.String.valueOf(r3)
        L1c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Constraints(minWidth = "
            r2.<init>(r3)
            int r3 = j(r4)
            r2.append(r3)
            java.lang.String r3 = ", maxWidth = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = ", minHeight = "
            r2.append(r0)
            int r4 = i(r4)
            r2.append(r4)
            java.lang.String r4 = ", maxHeight = "
            r2.append(r4)
            r2.append(r1)
            r4 = 41
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            return r4
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.a
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.a r7 = (L0.a) r7
            long r2 = r7.f1901a
            long r4 = r6.f1901a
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
            long r0 = r2.f1901a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f1901a
            java.lang.String r0 = k(r0)
            return r0
    }
}
