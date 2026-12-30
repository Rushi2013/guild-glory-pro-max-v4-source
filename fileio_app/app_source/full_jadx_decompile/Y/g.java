package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final float f3103a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3104b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3105c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3106d;

    /* renamed from: e  reason: collision with root package name */
    public final long f3107e;

    /* renamed from: f  reason: collision with root package name */
    public final long f3108f;

    /* renamed from: g  reason: collision with root package name */
    public final long f3109g;

    /* renamed from: h  reason: collision with root package name */
    public final long f3110h;

    static {
            long r0 = Y.a.f3087a
            float r2 = Y.a.b(r0)
            float r0 = Y.a.c(r0)
            a.AbstractC0220a.a(r2, r0)
            return
    }

    public g(float r1, float r2, float r3, float r4, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.f3103a = r1
            r0.f3104b = r2
            r0.f3105c = r3
            r0.f3106d = r4
            r0.f3107e = r5
            r0.f3108f = r7
            r0.f3109g = r9
            r0.f3110h = r11
            return
    }

    public final float a() {
            r2 = this;
            float r0 = r2.f3106d
            float r1 = r2.f3104b
            float r0 = r0 - r1
            return r0
    }

    public final float b() {
            r2 = this;
            float r0 = r2.f3105c
            float r1 = r2.f3103a
            float r0 = r0 - r1
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Y.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Y.g r8 = (Y.g) r8
            float r1 = r8.f3103a
            float r3 = r7.f3103a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r7.f3104b
            float r3 = r8.f3104b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r7.f3105c
            float r3 = r8.f3105c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r1 = r7.f3106d
            float r3 = r8.f3106d
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L38
            return r2
        L38:
            long r3 = r7.f3107e
            long r5 = r8.f3107e
            boolean r1 = Y.a.a(r3, r5)
            if (r1 != 0) goto L43
            return r2
        L43:
            long r3 = r7.f3108f
            long r5 = r8.f3108f
            boolean r1 = Y.a.a(r3, r5)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            long r3 = r7.f3109g
            long r5 = r8.f3109g
            boolean r1 = Y.a.a(r3, r5)
            if (r1 != 0) goto L59
            return r2
        L59:
            long r3 = r7.f3110h
            long r5 = r8.f3110h
            boolean r8 = Y.a.a(r3, r5)
            if (r8 != 0) goto L64
            return r2
        L64:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f3103a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r4.f3104b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r4.f3105c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r4.f3106d
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            int r2 = Y.a.f3088b
            long r2 = r4.f3107e
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f3108f
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f3109g
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r1 = r4.f3110h
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = r12.f3103a
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = r12.f3104b
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r0.append(r1)
            float r2 = r12.f3105c
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r0.append(r1)
            float r1 = r12.f3106d
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            long r1 = r12.f3107e
            long r3 = r12.f3108f
            boolean r5 = Y.a.a(r1, r3)
            r6 = 41
            java.lang.String r7 = "RoundRect(rect="
            long r8 = r12.f3109g
            long r10 = r12.f3110h
            if (r5 == 0) goto Lb2
            boolean r5 = Y.a.a(r3, r8)
            if (r5 == 0) goto Lb2
            boolean r5 = Y.a.a(r8, r10)
            if (r5 == 0) goto Lb2
            float r3 = Y.a.b(r1)
            float r4 = Y.a.c(r1)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            r3.append(r0)
            java.lang.String r0 = ", radius="
            r3.append(r0)
            float r0 = Y.a.b(r1)
            java.lang.String r0 = i0.c.J(r0)
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = r3.toString()
            return r0
        L82:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            r3.append(r0)
            java.lang.String r0 = ", x="
            r3.append(r0)
            float r0 = Y.a.b(r1)
            java.lang.String r0 = i0.c.J(r0)
            r3.append(r0)
            java.lang.String r0 = ", y="
            r3.append(r0)
            float r0 = Y.a.c(r1)
            java.lang.String r0 = i0.c.J(r0)
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = r3.toString()
            return r0
        Lb2:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r7)
            r5.append(r0)
            java.lang.String r0 = ", topLeft="
            r5.append(r0)
            java.lang.String r0 = Y.a.d(r1)
            r5.append(r0)
            java.lang.String r0 = ", topRight="
            r5.append(r0)
            java.lang.String r0 = Y.a.d(r3)
            r5.append(r0)
            java.lang.String r0 = ", bottomRight="
            r5.append(r0)
            java.lang.String r0 = Y.a.d(r8)
            r5.append(r0)
            java.lang.String r0 = ", bottomLeft="
            r5.append(r0)
            java.lang.String r0 = Y.a.d(r10)
            r5.append(r0)
            r5.append(r6)
            java.lang.String r0 = r5.toString()
            return r0
    }
}
