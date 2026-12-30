package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final A.C0020q f183a;

    /* renamed from: b  reason: collision with root package name */
    public final A.C0020q f184b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f185c;

    public r(A.C0020q r1, A.C0020q r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f183a = r1
            r0.f184b = r2
            r0.f185c = r3
            return
    }

    public static A.r a(A.r r1, A.C0020q r2, A.C0020q r3, boolean r4, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            A.q r2 = r1.f183a
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            A.q r3 = r1.f184b
        Lc:
            r1.getClass()
            A.r r1 = new A.r
            r1.<init>(r2, r3, r4)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof A.r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            A.r r5 = (A.r) r5
            A.q r1 = r5.f183a
            A.q r3 = r4.f183a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            A.q r1 = r4.f184b
            A.q r3 = r5.f184b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f185c
            boolean r5 = r5.f185c
            if (r1 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            A.q r0 = r2.f183a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            A.q r1 = r2.f184b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r0 = r2.f185c
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Selection(start="
            r0.<init>(r1)
            A.q r1 = r2.f183a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            A.q r1 = r2.f184b
            r0.append(r1)
            java.lang.String r1 = ", handlesCrossed="
            r0.append(r1)
            boolean r1 = r2.f185c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
