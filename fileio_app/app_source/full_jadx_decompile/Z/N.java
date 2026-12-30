package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N {

    /* renamed from: d  reason: collision with root package name */
    public static final Z.N f3230d = null;

    /* renamed from: a  reason: collision with root package name */
    public final long f3231a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3232b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3233c;

    static {
            Z.N r6 = new Z.N
            r0 = 4278190080(0xff000000, double:2.113706745E-314)
            long r1 = Z.J.d(r0)
            r5 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r3, r5)
            Z.N.f3230d = r6
            return
    }

    public N(long r1, long r3, float r5) {
            r0 = this;
            r0.<init>()
            r0.f3231a = r1
            r0.f3232b = r3
            r0.f3233c = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Z.N
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z.N r8 = (Z.N) r8
            long r3 = r8.f3231a
            long r5 = r7.f3231a
            boolean r1 = Z.C0218t.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f3232b
            long r5 = r8.f3232b
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r7.f3233c
            float r8 = r8.f3233c
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 != 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r4.f3231a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f3232b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            float r1 = r4.f3233c
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shadow(color="
            r0.<init>(r1)
            long r1 = r4.f3231a
            java.lang.String r3 = ", offset="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f3232b
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", blurRadius="
            r0.append(r1)
            float r1 = r4.f3233c
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
