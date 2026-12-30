package T0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final T0.a f2888e = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f2889a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2890b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2891c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2892d;

    static {
            T0.a r0 = new T0.a
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            T0.a.f2888e = r0
            return
    }

    public a(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f2889a = r1
            r0.f2890b = r2
            r0.f2891c = r3
            r0.f2892d = r4
            return
    }

    public static T0.a a(T0.a r4, T0.a r5) {
            int r0 = r4.f2889a
            int r1 = r5.f2889a
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r4.f2890b
            int r2 = r5.f2890b
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r4.f2891c
            int r3 = r5.f2891c
            int r2 = java.lang.Math.max(r2, r3)
            int r4 = r4.f2892d
            int r5 = r5.f2892d
            int r4 = java.lang.Math.max(r4, r5)
            T0.a r4 = b(r0, r1, r2, r4)
            return r4
    }

    public static T0.a b(int r1, int r2, int r3, int r4) {
            if (r1 != 0) goto Lb
            if (r2 != 0) goto Lb
            if (r3 != 0) goto Lb
            if (r4 != 0) goto Lb
            T0.a r1 = T0.a.f2888e
            return r1
        Lb:
            T0.a r0 = new T0.a
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static T0.a c(android.graphics.Insets r3) {
            int r0 = A0.j.a(r3)
            int r1 = A0.j.q(r3)
            int r2 = A0.j.v(r3)
            int r3 = A0.j.z(r3)
            T0.a r3 = b(r0, r1, r2, r3)
            return r3
    }

    public final android.graphics.Insets d() {
            r4 = this;
            int r0 = r4.f2889a
            int r1 = r4.f2890b
            int r2 = r4.f2891c
            int r3 = r4.f2892d
            android.graphics.Insets r0 = Q0.g.a(r0, r1, r2, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L2f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<T0.a> r3 = T0.a.class
            if (r3 == r2) goto L10
            goto L2f
        L10:
            T0.a r5 = (T0.a) r5
            int r2 = r4.f2892d
            int r3 = r5.f2892d
            if (r2 == r3) goto L19
            return r1
        L19:
            int r2 = r4.f2889a
            int r3 = r5.f2889a
            if (r2 == r3) goto L20
            return r1
        L20:
            int r2 = r4.f2891c
            int r3 = r5.f2891c
            if (r2 == r3) goto L27
            return r1
        L27:
            int r2 = r4.f2890b
            int r5 = r5.f2890b
            if (r2 == r5) goto L2e
            return r1
        L2e:
            return r0
        L2f:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f2889a
            int r0 = r0 * 31
            int r1 = r2.f2890b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f2891c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f2892d
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Insets{left="
            r0.<init>(r1)
            int r1 = r3.f2889a
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            int r1 = r3.f2890b
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            int r1 = r3.f2891c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            int r1 = r3.f2892d
            r2 = 125(0x7d, float:1.75E-43)
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
