package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f1289a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1290b;

    /* renamed from: c  reason: collision with root package name */
    public final z0.C1002F f1291c;

    static {
            y.s r0 = P.o.f2465a
            return
    }

    public y(java.lang.String r3, long r4, int r6) {
            r2 = this;
            r0 = r6 & 1
            if (r0 == 0) goto L6
            java.lang.String r3 = ""
        L6:
            r6 = r6 & 2
            if (r6 == 0) goto Lc
            long r4 = z0.C1002F.f8105b
        Lc:
            z0.f r6 = new z0.f
            r0 = 6
            r1 = 0
            r6.<init>(r3, r1, r0)
            r2.<init>(r6, r4, r1)
            return
    }

    public y(z0.C1011f r2, long r3, z0.C1002F r5) {
            r1 = this;
            r1.<init>()
            r1.f1289a = r2
            java.lang.String r0 = r2.f8132a
            int r0 = r0.length()
            long r3 = Y.f.m(r3, r0)
            r1.f1290b = r3
            if (r5 == 0) goto L25
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            long r3 = r5.f8107a
            long r2 = Y.f.m(r3, r2)
            z0.F r4 = new z0.F
            r4.<init>(r2)
            goto L26
        L25:
            r4 = 0
        L26:
            r1.f1291c = r4
            return
    }

    public static F0.y a(F0.y r1, z0.C1011f r2, long r3, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            z0.f r2 = r1.f1289a
        L6:
            r0 = r5 & 2
            if (r0 == 0) goto Lc
            long r3 = r1.f1290b
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L13
            z0.F r5 = r1.f1291c
            goto L14
        L13:
            r5 = 0
        L14:
            r1.getClass()
            F0.y r1 = new F0.y
            r1.<init>(r2, r3, r5)
            return r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof F0.y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.y r8 = (F0.y) r8
            long r3 = r8.f1290b
            long r5 = r7.f1290b
            boolean r1 = z0.C1002F.a(r5, r3)
            if (r1 == 0) goto L2b
            z0.F r1 = r7.f1291c
            z0.F r3 = r8.f1291c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L2b
            z0.f r1 = r7.f1289a
            z0.f r8 = r8.f1289a
            boolean r8 = D1.i.a(r1, r8)
            if (r8 == 0) goto L2b
            goto L2c
        L2b:
            r0 = r2
        L2c:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            z0.f r0 = r4.f1289a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = z0.C1002F.f8106c
            long r2 = r4.f1290b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            z0.F r1 = r4.f1291c
            if (r1 == 0) goto L1c
            long r1 = r1.f8107a
            int r1 = java.lang.Long.hashCode(r1)
            goto L1d
        L1c:
            r1 = 0
        L1d:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldValue(text='"
            r0.<init>(r1)
            z0.f r1 = r3.f1289a
            r0.append(r1)
            java.lang.String r1 = "', selection="
            r0.append(r1)
            long r1 = r3.f1290b
            java.lang.String r1 = z0.C1002F.g(r1)
            r0.append(r1)
            java.lang.String r1 = ", composition="
            r0.append(r1)
            z0.F r1 = r3.f1291c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
