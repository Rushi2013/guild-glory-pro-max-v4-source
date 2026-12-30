package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e {

    /* renamed from: e  reason: collision with root package name */
    public static final Y.e f3096e = null;

    /* renamed from: a  reason: collision with root package name */
    public final float f3097a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3098b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3099c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3100d;

    static {
            Y.e r0 = new Y.e
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            Y.e.f3096e = r0
            return
    }

    public e(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f3097a = r1
            r0.f3098b = r2
            r0.f3099c = r3
            r0.f3100d = r4
            return
    }

    public final long a() {
            r3 = this;
            float r0 = r3.c()
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            float r2 = r3.f3097a
            float r0 = r0 + r2
            float r2 = r3.b()
            float r2 = r2 / r1
            float r1 = r3.f3098b
            float r2 = r2 + r1
            long r0 = Y.d.z(r0, r2)
            return r0
    }

    public final float b() {
            r2 = this;
            float r0 = r2.f3100d
            float r1 = r2.f3098b
            float r0 = r0 - r1
            return r0
    }

    public final float c() {
            r2 = this;
            float r0 = r2.f3099c
            float r1 = r2.f3097a
            float r0 = r0 - r1
            return r0
    }

    public final Y.e d(Y.e r6) {
            r5 = this;
            Y.e r0 = new Y.e
            float r1 = r6.f3097a
            float r2 = r5.f3097a
            float r1 = java.lang.Math.max(r2, r1)
            float r2 = r5.f3098b
            float r3 = r6.f3098b
            float r2 = java.lang.Math.max(r2, r3)
            float r3 = r5.f3099c
            float r4 = r6.f3099c
            float r3 = java.lang.Math.min(r3, r4)
            float r4 = r5.f3100d
            float r6 = r6.f3100d
            float r6 = java.lang.Math.min(r4, r6)
            r0.<init>(r1, r2, r3, r6)
            return r0
    }

    public final boolean e() {
            r2 = this;
            float r0 = r2.f3097a
            float r1 = r2.f3099c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L13
            float r0 = r2.f3098b
            float r1 = r2.f3100d
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Y.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Y.e r5 = (Y.e) r5
            float r1 = r5.f3097a
            float r3 = r4.f3097a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f3098b
            float r3 = r5.f3098b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.f3099c
            float r3 = r5.f3099c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r1 = r4.f3100d
            float r5 = r5.f3100d
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L38
            return r2
        L38:
            return r0
    }

    public final boolean f(Y.e r4) {
            r3 = this;
            float r0 = r4.f3097a
            float r1 = r3.f3099c
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L25
            float r0 = r4.f3099c
            float r2 = r3.f3097a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L12
            goto L25
        L12:
            float r0 = r3.f3100d
            float r2 = r4.f3098b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L25
            float r4 = r4.f3100d
            float r0 = r3.f3098b
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L23
            goto L25
        L23:
            r4 = 1
            return r4
        L25:
            return r1
    }

    public final Y.e g(float r5, float r6) {
            r4 = this;
            Y.e r0 = new Y.e
            float r1 = r4.f3097a
            float r1 = r1 + r5
            float r2 = r4.f3098b
            float r2 = r2 + r6
            float r3 = r4.f3099c
            float r3 = r3 + r5
            float r5 = r4.f3100d
            float r5 = r5 + r6
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public final Y.e h(long r6) {
            r5 = this;
            Y.e r0 = new Y.e
            float r1 = r5.f3097a
            float r2 = Y.c.d(r6)
            float r2 = r2 + r1
            float r1 = r5.f3098b
            float r3 = Y.c.e(r6)
            float r3 = r3 + r1
            float r1 = r5.f3099c
            float r4 = Y.c.d(r6)
            float r4 = r4 + r1
            float r1 = r5.f3100d
            float r6 = Y.c.e(r6)
            float r6 = r6 + r1
            r0.<init>(r2, r3, r4, r6)
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f3097a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f3098b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f3099c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f3100d
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Rect.fromLTRB("
            r0.<init>(r1)
            float r1 = r3.f3097a
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = r3.f3098b
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r0.append(r1)
            float r2 = r3.f3099c
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r0.append(r1)
            float r1 = r3.f3100d
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
