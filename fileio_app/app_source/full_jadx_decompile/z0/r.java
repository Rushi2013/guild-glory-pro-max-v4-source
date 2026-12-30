package z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final int f8173a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8174b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8175c;

    /* renamed from: d  reason: collision with root package name */
    public final K0.m f8176d;

    /* renamed from: e  reason: collision with root package name */
    public final z0.t f8177e;

    /* renamed from: f  reason: collision with root package name */
    public final K0.e f8178f;

    /* renamed from: g  reason: collision with root package name */
    public final int f8179g;

    /* renamed from: h  reason: collision with root package name */
    public final int f8180h;

    /* renamed from: i  reason: collision with root package name */
    public final K0.n f8181i;

    public r(int r1, int r2, long r3, K0.m r5, z0.t r6, K0.e r7, int r8, int r9, K0.n r10) {
            r0 = this;
            r0.<init>()
            r0.f8173a = r1
            r0.f8174b = r2
            r0.f8175c = r3
            r0.f8176d = r5
            r0.f8177e = r6
            r0.f8178f = r7
            r0.f8179g = r8
            r0.f8180h = r9
            r0.f8181i = r10
            long r1 = L0.m.f1922c
            boolean r1 = L0.m.a(r3, r1)
            if (r1 != 0) goto L48
            float r1 = L0.m.c(r3)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L27
            goto L48
        L27:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "lineHeight can't be negative ("
            r1.<init>(r2)
            float r2 = L0.m.c(r3)
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L48:
            return
    }

    public final z0.r a(z0.r r12) {
            r11 = this;
            if (r12 != 0) goto L3
            return r11
        L3:
            int r9 = r12.f8180h
            K0.n r10 = r12.f8181i
            int r1 = r12.f8173a
            int r2 = r12.f8174b
            long r3 = r12.f8175c
            K0.m r5 = r12.f8176d
            z0.t r6 = r12.f8177e
            K0.e r7 = r12.f8178f
            int r8 = r12.f8179g
            r0 = r11
            z0.r r12 = z0.s.a(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return r12
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof z0.r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.r r8 = (z0.r) r8
            int r1 = r8.f8173a
            int r3 = r7.f8173a
            boolean r1 = K0.g.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r7.f8174b
            int r3 = r8.f8174b
            boolean r1 = K0.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f8175c
            long r5 = r8.f8175c
            boolean r1 = L0.m.a(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            K0.m r1 = r7.f8176d
            K0.m r3 = r8.f8176d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            z0.t r1 = r7.f8177e
            z0.t r3 = r8.f8177e
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            K0.e r1 = r7.f8178f
            K0.e r3 = r8.f8178f
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            int r1 = r7.f8179g
            int r3 = r8.f8179g
            if (r1 != r3) goto L6b
            int r1 = r7.f8180h
            int r3 = r8.f8180h
            boolean r1 = F1.a.F(r1, r3)
            if (r1 != 0) goto L5f
            return r2
        L5f:
            K0.n r1 = r7.f8181i
            K0.n r8 = r8.f8181i
            boolean r8 = D1.i.a(r1, r8)
            if (r8 != 0) goto L6a
            return r2
        L6a:
            return r0
        L6b:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f8173a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r4.f8174b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            L0.n[] r2 = L0.m.f1921b
            long r2 = r4.f8175c
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            r2 = 0
            K0.m r3 = r4.f8176d
            if (r3 == 0) goto L21
            int r3 = r3.hashCode()
            goto L22
        L21:
            r3 = r2
        L22:
            int r0 = r0 + r3
            int r0 = r0 * r1
            z0.t r3 = r4.f8177e
            if (r3 == 0) goto L2d
            int r3 = r3.hashCode()
            goto L2e
        L2d:
            r3 = r2
        L2e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            K0.e r3 = r4.f8178f
            if (r3 == 0) goto L39
            int r3 = r3.hashCode()
            goto L3a
        L39:
            r3 = r2
        L3a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r4.f8179g
            int r0 = m.AbstractC0457g.a(r3, r0, r1)
            int r3 = r4.f8180h
            int r0 = m.AbstractC0457g.a(r3, r0, r1)
            K0.n r1 = r4.f8181i
            if (r1 == 0) goto L50
            int r2 = r1.hashCode()
        L50:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphStyle(textAlign="
            r0.<init>(r1)
            int r1 = r3.f8173a
            java.lang.String r1 = K0.g.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", textDirection="
            r0.append(r1)
            int r1 = r3.f8174b
            java.lang.String r1 = K0.i.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", lineHeight="
            r0.append(r1)
            long r1 = r3.f8175c
            java.lang.String r1 = L0.m.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", textIndent="
            r0.append(r1)
            K0.m r1 = r3.f8176d
            r0.append(r1)
            java.lang.String r1 = ", platformStyle="
            r0.append(r1)
            z0.t r1 = r3.f8177e
            r0.append(r1)
            java.lang.String r1 = ", lineHeightStyle="
            r0.append(r1)
            K0.e r1 = r3.f8178f
            r0.append(r1)
            java.lang.String r1 = ", lineBreak="
            r0.append(r1)
            int r1 = r3.f8179g
            java.lang.String r1 = F1.a.i0(r1)
            r0.append(r1)
            java.lang.String r1 = ", hyphens="
            r0.append(r1)
            int r1 = r3.f8180h
            java.lang.String r1 = F1.a.h0(r1)
            r0.append(r1)
            java.lang.String r1 = ", textMotion="
            r0.append(r1)
            K0.n r1 = r3.f8181i
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
