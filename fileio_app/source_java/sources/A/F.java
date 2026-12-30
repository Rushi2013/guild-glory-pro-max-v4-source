package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final w.EnumC0935F f20a;

    /* renamed from: b  reason: collision with root package name */
    public final long f21b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23d;

    public F(w.EnumC0935F r1, long r2, int r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f20a = r1
            r0.f21b = r2
            r0.f22c = r4
            r0.f23d = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof A.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            A.F r8 = (A.F) r8
            w.F r1 = r8.f20a
            w.F r3 = r7.f20a
            if (r3 == r1) goto L13
            return r2
        L13:
            long r3 = r7.f21b
            long r5 = r8.f21b
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            int r1 = r7.f22c
            int r3 = r8.f22c
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r1 = r7.f23d
            boolean r8 = r8.f23d
            if (r1 == r8) goto L2c
            return r2
        L2c:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            w.F r0 = r4.f20a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f21b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            int r2 = r4.f22c
            int r2 = m.AbstractC0457g.c(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f23d
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionHandleInfo(handle="
            r0.<init>(r1)
            w.F r1 = r3.f20a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f21b
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", anchor="
            r0.append(r1)
            int r1 = r3.f22c
            r2 = 1
            if (r1 == r2) goto L33
            r2 = 2
            if (r1 == r2) goto L30
            r2 = 3
            if (r1 == r2) goto L2d
            java.lang.String r1 = "null"
            goto L35
        L2d:
            java.lang.String r1 = "Right"
            goto L35
        L30:
            java.lang.String r1 = "Middle"
            goto L35
        L33:
            java.lang.String r1 = "Left"
        L35:
            r0.append(r1)
            java.lang.String r1 = ", visible="
            r0.append(r1)
            boolean r1 = r3.f23d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
