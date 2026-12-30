package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n {

    /* renamed from: e  reason: collision with root package name */
    public static final L.n f1891e = null;

    /* renamed from: a  reason: collision with root package name */
    public int f1892a;

    /* renamed from: b  reason: collision with root package name */
    public int f1893b;

    /* renamed from: c  reason: collision with root package name */
    public final N.b f1894c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object[] f1895d;

    static {
            L.n r0 = new L.n
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r0.<init>(r1, r1, r2, r3)
            L.n.f1891e = r0
            return
    }

    public n(int r1, int r2, java.lang.Object[] r3, N.b r4) {
            r0 = this;
            r0.<init>()
            r0.f1892a = r1
            r0.f1893b = r2
            r0.f1894c = r4
            r0.f1895d = r3
            return
    }

    public static L.n j(int r12, java.lang.Object r13, java.lang.Object r14, int r15, java.lang.Object r16, java.lang.Object r17, int r18, N.b r19) {
            r1 = r13
            r2 = r14
            r4 = r16
            r5 = r17
            r0 = r18
            r8 = r19
            r3 = 30
            r9 = 0
            if (r0 <= r3) goto L19
            L.n r0 = new L.n
            java.lang.Object[] r1 = new java.lang.Object[]{r13, r14, r4, r5}
            r0.<init>(r9, r9, r1, r8)
            return r0
        L19:
            r3 = r12
            int r10 = a.AbstractC0220a.G(r12, r0)
            r6 = r15
            int r7 = a.AbstractC0220a.G(r15, r0)
            r11 = 1
            if (r10 == r7) goto L4b
            r0 = 3
            r3 = 2
            r6 = 4
            if (r10 >= r7) goto L36
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r9] = r1
            r6[r11] = r2
            r6[r3] = r4
            r6[r0] = r5
            goto L40
        L36:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r9] = r4
            r6[r11] = r5
            r6[r3] = r1
            r6[r0] = r2
        L40:
            L.n r0 = new L.n
            int r1 = r11 << r10
            int r2 = r11 << r7
            r1 = r1 | r2
            r0.<init>(r1, r9, r6, r8)
            return r0
        L4b:
            int r7 = r0 + 5
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r7
            r7 = r19
            L.n r0 = j(r0, r1, r2, r3, r4, r5, r6, r7)
            L.n r1 = new L.n
            int r2 = r11 << r10
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1.<init>(r9, r2, r0, r8)
            return r1
    }

    public final java.lang.Object[] a(int r12, int r13, int r14, java.lang.Object r15, java.lang.Object r16, int r17, N.b r18) {
            r11 = this;
            r0 = r11
            r1 = r12
            java.lang.Object[] r2 = r0.f1895d
            r4 = r2[r1]
            r2 = 0
            if (r4 == 0) goto Le
            int r3 = r4.hashCode()
            goto Lf
        Le:
            r3 = r2
        Lf:
            java.lang.Object r5 = r11.x(r12)
            int r9 = r17 + 5
            r6 = r14
            r7 = r15
            r8 = r16
            r10 = r18
            L.n r3 = j(r3, r4, r5, r6, r7, r8, r9, r10)
            r4 = r13
            int r4 = r11.t(r13)
            int r5 = r4 + 1
            java.lang.Object[] r6 = r0.f1895d
            int r7 = r4 + (-1)
            int r8 = r6.length
            int r8 = r8 + (-1)
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r9 = 6
            s1.k.v0(r6, r8, r2, r12, r9)
            int r2 = r1 + 2
            s1.k.t0(r6, r8, r12, r2, r5)
            r8[r7] = r3
            int r1 = r6.length
            s1.k.t0(r6, r8, r4, r5, r1)
            return r8
    }

    public final int b() {
            r4 = this;
            int r0 = r4.f1893b
            if (r0 != 0) goto La
            java.lang.Object[] r0 = r4.f1895d
            int r0 = r0.length
            int r0 = r0 / 2
            return r0
        La:
            int r0 = r4.f1892a
            int r0 = java.lang.Integer.bitCount(r0)
            int r1 = r0 * 2
            java.lang.Object[] r2 = r4.f1895d
            int r2 = r2.length
        L15:
            if (r1 >= r2) goto L23
            L.n r3 = r4.s(r1)
            int r3 = r3.b()
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L15
        L23:
            return r0
    }

    public final boolean c(java.lang.Object r6) {
            r5 = this;
            java.lang.Object[] r0 = r5.f1895d
            int r0 = r0.length
            r1 = 0
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            I1.b r0 = a.AbstractC0220a.M(r0)
            int r2 = r0.f1770d
            int r3 = r0.f1771e
            int r0 = r0.f1772f
            if (r0 <= 0) goto L16
            if (r2 <= r3) goto L1a
        L16:
            if (r0 >= 0) goto L2a
            if (r3 > r2) goto L2a
        L1a:
            java.lang.Object[] r4 = r5.f1895d
            r4 = r4[r2]
            boolean r4 = D1.i.a(r6, r4)
            if (r4 == 0) goto L26
            r6 = 1
            return r6
        L26:
            if (r2 == r3) goto L2a
            int r2 = r2 + r0
            goto L1a
        L2a:
            return r1
    }

    public final boolean d(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            r0 = 1
            int r1 = a.AbstractC0220a.G(r3, r4)
            int r0 = r0 << r1
            boolean r1 = r2.h(r0)
            if (r1 == 0) goto L19
            int r3 = r2.f(r0)
            java.lang.Object[] r4 = r2.f1895d
            r3 = r4[r3]
            boolean r3 = D1.i.a(r5, r3)
            return r3
        L19:
            boolean r1 = r2.i(r0)
            if (r1 == 0) goto L37
            int r0 = r2.t(r0)
            L.n r0 = r2.s(r0)
            r1 = 30
            if (r4 != r1) goto L30
            boolean r3 = r0.c(r5)
            return r3
        L30:
            int r4 = r4 + 5
            boolean r3 = r0.d(r3, r4, r5)
            return r3
        L37:
            r3 = 0
            return r3
    }

    public final boolean e(L.n r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.f1893b
            int r2 = r7.f1893b
            r3 = 0
            if (r1 == r2) goto Lc
            return r3
        Lc:
            int r1 = r6.f1892a
            int r2 = r7.f1892a
            if (r1 == r2) goto L13
            return r3
        L13:
            java.lang.Object[] r1 = r6.f1895d
            int r1 = r1.length
            r2 = r3
        L17:
            if (r2 >= r1) goto L27
            java.lang.Object[] r4 = r6.f1895d
            r4 = r4[r2]
            java.lang.Object[] r5 = r7.f1895d
            r5 = r5[r2]
            if (r4 == r5) goto L24
            return r3
        L24:
            int r2 = r2 + 1
            goto L17
        L27:
            return r0
    }

    public final int f(int r2) {
            r1 = this;
            int r0 = r1.f1892a
            int r2 = r2 + (-1)
            r2 = r2 & r0
            int r2 = java.lang.Integer.bitCount(r2)
            int r2 = r2 * 2
            return r2
    }

    public final java.lang.Object g(int r5, int r6, java.lang.Object r7) {
            r4 = this;
            r0 = 1
            int r1 = a.AbstractC0220a.G(r5, r6)
            int r0 = r0 << r1
            boolean r1 = r4.h(r0)
            r2 = 0
            if (r1 == 0) goto L21
            int r5 = r4.f(r0)
            java.lang.Object[] r6 = r4.f1895d
            r6 = r6[r5]
            boolean r6 = D1.i.a(r7, r6)
            if (r6 == 0) goto L20
            java.lang.Object r5 = r4.x(r5)
            return r5
        L20:
            return r2
        L21:
            boolean r1 = r4.i(r0)
            if (r1 == 0) goto L68
            int r0 = r4.t(r0)
            L.n r0 = r4.s(r0)
            r1 = 30
            if (r6 != r1) goto L61
            java.lang.Object[] r5 = r0.f1895d
            int r5 = r5.length
            r6 = 0
            I1.d r5 = a.AbstractC0220a.O(r6, r5)
            I1.b r5 = a.AbstractC0220a.M(r5)
            int r6 = r5.f1770d
            int r1 = r5.f1771e
            int r5 = r5.f1772f
            if (r5 <= 0) goto L49
            if (r6 <= r1) goto L4d
        L49:
            if (r5 >= 0) goto L60
            if (r1 > r6) goto L60
        L4d:
            java.lang.Object[] r3 = r0.f1895d
            r3 = r3[r6]
            boolean r3 = D1.i.a(r7, r3)
            if (r3 == 0) goto L5c
            java.lang.Object r2 = r0.x(r6)
            goto L60
        L5c:
            if (r6 == r1) goto L60
            int r6 = r6 + r5
            goto L4d
        L60:
            return r2
        L61:
            int r6 = r6 + 5
            java.lang.Object r5 = r0.g(r5, r6, r7)
            return r5
        L68:
            return r2
    }

    public final boolean h(int r2) {
            r1 = this;
            int r0 = r1.f1892a
            r2 = r2 & r0
            if (r2 == 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            return r2
    }

    public final boolean i(int r2) {
            r1 = this;
            int r0 = r1.f1893b
            r2 = r2 & r0
            if (r2 == 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            return r2
    }

    public final L.n k(int r4, O.q r5) {
            r3 = this;
            r5.getClass()
            int r0 = r5.f2267h
            int r0 = r0 + (-1)
            r5.e(r0)
            java.lang.Object r0 = r3.x(r4)
            r5.f2265f = r0
            java.lang.Object[] r0 = r3.f1895d
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L18
            r4 = 0
            return r4
        L18:
            N.b r1 = r5.f2263d
            N.b r2 = r3.f1894c
            if (r2 != r1) goto L25
            java.lang.Object[] r4 = a.AbstractC0220a.j(r4, r0)
            r3.f1895d = r4
            return r3
        L25:
            java.lang.Object[] r4 = a.AbstractC0220a.j(r4, r0)
            L.n r0 = new L.n
            N.b r5 = r5.f2263d
            r1 = 0
            r0.<init>(r1, r1, r4, r5)
            return r0
    }

    public final L.n l(int r11, java.lang.Object r12, java.lang.Object r13, int r14, O.q r15) {
            r10 = this;
            int r0 = a.AbstractC0220a.G(r11, r14)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r10.h(r0)
            java.lang.String r3 = "copyOf(this, size)"
            N.b r4 = r10.f1894c
            if (r2 == 0) goto L94
            int r5 = r10.f(r0)
            java.lang.Object[] r2 = r10.f1895d
            r2 = r2[r5]
            boolean r2 = D1.i.a(r12, r2)
            if (r2 == 0) goto L55
            java.lang.Object r11 = r10.x(r5)
            r15.f2265f = r11
            java.lang.Object r11 = r10.x(r5)
            if (r11 != r13) goto L2c
            return r10
        L2c:
            N.b r11 = r15.f2263d
            if (r4 != r11) goto L37
            java.lang.Object[] r11 = r10.f1895d
            int r5 = r5 + r1
            r11[r5] = r13
            r12 = r10
            goto L54
        L37:
            int r11 = r15.f2266g
            int r11 = r11 + r1
            r15.f2266g = r11
            java.lang.Object[] r11 = r10.f1895d
            int r12 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r12)
            D1.i.d(r11, r3)
            int r5 = r5 + r1
            r11[r5] = r13
            L.n r12 = new L.n
            int r13 = r10.f1892a
            int r14 = r10.f1893b
            N.b r15 = r15.f2263d
            r12.<init>(r13, r14, r11, r15)
        L54:
            return r12
        L55:
            r15.getClass()
            int r2 = r15.f2267h
            int r2 = r2 + r1
            r15.e(r2)
            N.b r15 = r15.f2263d
            if (r4 != r15) goto L7c
            r2 = r10
            r3 = r5
            r4 = r0
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            java.lang.Object[] r11 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            r10.f1895d = r11
            int r11 = r10.f1892a
            r11 = r11 ^ r0
            r10.f1892a = r11
            int r11 = r10.f1893b
            r11 = r11 | r0
            r10.f1893b = r11
            r12 = r10
            goto L93
        L7c:
            r2 = r10
            r3 = r5
            r4 = r0
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            java.lang.Object[] r11 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            L.n r12 = new L.n
            int r13 = r10.f1892a
            r13 = r13 ^ r0
            int r14 = r10.f1893b
            r14 = r14 | r0
            r12.<init>(r13, r14, r11, r15)
        L93:
            return r12
        L94:
            boolean r2 = r10.i(r0)
            if (r2 == 0) goto L127
            int r0 = r10.t(r0)
            L.n r2 = r10.s(r0)
            r4 = 30
            if (r14 != r4) goto L112
            java.lang.Object[] r11 = r2.f1895d
            int r11 = r11.length
            r14 = 0
            I1.d r11 = a.AbstractC0220a.O(r14, r11)
            I1.b r11 = a.AbstractC0220a.M(r11)
            int r4 = r11.f1770d
            int r5 = r11.f1771e
            int r11 = r11.f1772f
            if (r11 <= 0) goto Lbc
            if (r4 <= r5) goto Lc0
        Lbc:
            if (r11 >= 0) goto Lfb
            if (r5 > r4) goto Lfb
        Lc0:
            java.lang.Object[] r6 = r2.f1895d
            r6 = r6[r4]
            boolean r6 = D1.i.a(r12, r6)
            if (r6 == 0) goto Lf7
            java.lang.Object r11 = r2.x(r4)
            r15.f2265f = r11
            N.b r11 = r15.f2263d
            N.b r12 = r2.f1894c
            if (r12 != r11) goto Ldd
            java.lang.Object[] r11 = r2.f1895d
            int r4 = r4 + r1
            r11[r4] = r13
            r12 = r2
            goto L11d
        Ldd:
            int r11 = r15.f2266g
            int r11 = r11 + r1
            r15.f2266g = r11
            java.lang.Object[] r11 = r2.f1895d
            int r12 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r12)
            D1.i.d(r11, r3)
            int r4 = r4 + r1
            r11[r4] = r13
            L.n r12 = new L.n
            N.b r13 = r15.f2263d
            r12.<init>(r14, r14, r11, r13)
            goto L11d
        Lf7:
            if (r4 == r5) goto Lfb
            int r4 = r4 + r11
            goto Lc0
        Lfb:
            r15.getClass()
            int r11 = r15.f2267h
            int r11 = r11 + r1
            r15.e(r11)
            java.lang.Object[] r11 = r2.f1895d
            java.lang.Object[] r11 = a.AbstractC0220a.i(r11, r14, r12, r13)
            L.n r12 = new L.n
            N.b r13 = r15.f2263d
            r12.<init>(r14, r14, r11, r13)
            goto L11d
        L112:
            int r8 = r14 + 5
            r4 = r2
            r5 = r11
            r6 = r12
            r7 = r13
            r9 = r15
            L.n r12 = r4.l(r5, r6, r7, r8, r9)
        L11d:
            if (r2 != r12) goto L120
            return r10
        L120:
            N.b r11 = r15.f2263d
            L.n r11 = r10.r(r0, r12, r11)
            return r11
        L127:
            r15.getClass()
            int r11 = r15.f2267h
            int r11 = r11 + r1
            r15.e(r11)
            N.b r11 = r15.f2263d
            int r14 = r10.f(r0)
            if (r4 != r11) goto L147
            java.lang.Object[] r11 = r10.f1895d
            java.lang.Object[] r11 = a.AbstractC0220a.i(r11, r14, r12, r13)
            r10.f1895d = r11
            int r11 = r10.f1892a
            r11 = r11 | r0
            r10.f1892a = r11
            r13 = r10
            goto L157
        L147:
            java.lang.Object[] r15 = r10.f1895d
            java.lang.Object[] r12 = a.AbstractC0220a.i(r15, r14, r12, r13)
            L.n r13 = new L.n
            int r14 = r10.f1892a
            r14 = r14 | r0
            int r15 = r10.f1893b
            r13.<init>(r14, r15, r12, r11)
        L157:
            return r13
    }

    public final L.n m(L.n r29, int r30, N.a r31, O.q r32) {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            r10 = r32
            if (r0 != r1) goto L16
            int r1 = r28.b()
            int r2 = r3.f2049a
            int r2 = r2 + r1
            r3.f2049a = r2
            return r0
        L16:
            r11 = 1
            r4 = 30
            r12 = 0
            if (r2 <= r4) goto L93
            N.b r2 = r10.f2263d
            int r4 = r1.f1893b
            java.lang.Object[] r4 = r0.f1895d
            int r5 = r4.length
            java.lang.Object[] r6 = r1.f1895d
            int r6 = r6.length
            int r5 = r5 + r6
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            java.lang.String r5 = "copyOf(this, newSize)"
            D1.i.d(r4, r5)
            java.lang.Object[] r6 = r0.f1895d
            int r6 = r6.length
            java.lang.Object[] r7 = r1.f1895d
            int r7 = r7.length
            I1.d r7 = a.AbstractC0220a.O(r12, r7)
            I1.b r7 = a.AbstractC0220a.M(r7)
            int r8 = r7.f1770d
            int r9 = r7.f1771e
            int r7 = r7.f1772f
            if (r7 <= 0) goto L48
            if (r8 <= r9) goto L4c
        L48:
            if (r7 >= 0) goto L70
            if (r9 > r8) goto L70
        L4c:
            java.lang.Object[] r10 = r1.f1895d
            r10 = r10[r8]
            boolean r10 = r0.c(r10)
            if (r10 != 0) goto L67
            java.lang.Object[] r10 = r1.f1895d
            r13 = r10[r8]
            r4[r6] = r13
            int r13 = r6 + 1
            int r14 = r8 + 1
            r10 = r10[r14]
            r4[r13] = r10
            int r6 = r6 + 2
            goto L6c
        L67:
            int r10 = r3.f2049a
            int r10 = r10 + r11
            r3.f2049a = r10
        L6c:
            if (r8 == r9) goto L70
            int r8 = r8 + r7
            goto L4c
        L70:
            java.lang.Object[] r3 = r0.f1895d
            int r3 = r3.length
            if (r6 != r3) goto L77
            r1 = r0
            goto L92
        L77:
            java.lang.Object[] r3 = r1.f1895d
            int r3 = r3.length
            if (r6 != r3) goto L7d
            goto L92
        L7d:
            int r1 = r4.length
            if (r6 != r1) goto L86
            L.n r1 = new L.n
            r1.<init>(r12, r12, r4, r2)
            goto L92
        L86:
            L.n r1 = new L.n
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r4, r6)
            D1.i.d(r3, r5)
            r1.<init>(r12, r12, r3, r2)
        L92:
            return r1
        L93:
            int r4 = r0.f1893b
            int r5 = r1.f1893b
            r4 = r4 | r5
            int r5 = r0.f1892a
            int r6 = r1.f1892a
            r7 = r5 ^ r6
            int r8 = ~r4
            r7 = r7 & r8
            r5 = r5 & r6
            r13 = r7
        La2:
            if (r5 == 0) goto Lc5
            int r6 = java.lang.Integer.lowestOneBit(r5)
            int r7 = r0.f(r6)
            java.lang.Object[] r8 = r0.f1895d
            r7 = r8[r7]
            int r8 = r1.f(r6)
            java.lang.Object[] r9 = r1.f1895d
            r8 = r9[r8]
            boolean r7 = D1.i.a(r7, r8)
            if (r7 == 0) goto Lc2
            r7 = r13 | r6
            r13 = r7
            goto Lc3
        Lc2:
            r4 = r4 | r6
        Lc3:
            r5 = r5 ^ r6
            goto La2
        Lc5:
            r5 = r4 & r13
            if (r5 != 0) goto Lcb
            r5 = r11
            goto Lcc
        Lcb:
            r5 = r12
        Lcc:
            r6 = 0
            if (r5 == 0) goto L246
            N.b r5 = r10.f2263d
            N.b r7 = r0.f1894c
            boolean r5 = D1.i.a(r7, r5)
            if (r5 == 0) goto Le3
            int r5 = r0.f1892a
            if (r5 != r13) goto Le3
            int r5 = r0.f1893b
            if (r5 != r4) goto Le3
            r14 = r0
            goto Lf6
        Le3:
            int r5 = java.lang.Integer.bitCount(r13)
            int r5 = r5 * 2
            int r7 = java.lang.Integer.bitCount(r4)
            int r7 = r7 + r5
            java.lang.Object[] r5 = new java.lang.Object[r7]
            L.n r7 = new L.n
            r7.<init>(r13, r4, r5, r6)
            r14 = r7
        Lf6:
            r15 = r4
            r16 = r12
        Lf9:
            if (r15 == 0) goto L1ef
            int r9 = java.lang.Integer.lowestOneBit(r15)
            java.lang.Object[] r8 = r14.f1895d
            int r4 = r8.length
            int r4 = r4 - r11
            int r17 = r4 - r16
            boolean r4 = r0.i(r9)
            if (r4 == 0) goto L167
            int r4 = r0.t(r9)
            L.n r4 = r0.s(r4)
            boolean r5 = r1.i(r9)
            if (r5 == 0) goto L12c
            int r5 = r1.t(r9)
            L.n r5 = r1.s(r5)
            int r6 = r2 + 5
            L.n r4 = r4.m(r5, r6, r3, r10)
        L127:
            r18 = r8
            r12 = r9
            goto L1e7
        L12c:
            boolean r5 = r1.h(r9)
            if (r5 == 0) goto L127
            int r5 = r1.f(r9)
            java.lang.Object[] r6 = r1.f1895d
            r6 = r6[r5]
            java.lang.Object r7 = r1.x(r5)
            int r5 = r10.f2267h
            if (r6 == 0) goto L147
            int r18 = r6.hashCode()
            goto L149
        L147:
            r18 = r12
        L149:
            int r19 = r2 + 5
            r12 = r5
            r5 = r18
            r18 = r8
            r8 = r19
            r20 = r9
            r9 = r32
            L.n r4 = r4.l(r5, r6, r7, r8, r9)
            int r5 = r10.f2267h
            if (r5 != r12) goto L163
            int r5 = r3.f2049a
            int r5 = r5 + r11
            r3.f2049a = r5
        L163:
            r12 = r20
            goto L1e7
        L167:
            r18 = r8
            r12 = r9
            boolean r4 = r1.i(r12)
            if (r4 == 0) goto L1af
            int r4 = r1.t(r12)
            L.n r4 = r1.s(r4)
            boolean r5 = r0.h(r12)
            if (r5 == 0) goto L1e7
            int r5 = r0.f(r12)
            java.lang.Object[] r6 = r0.f1895d
            r6 = r6[r5]
            if (r6 == 0) goto L18d
            int r7 = r6.hashCode()
            goto L18e
        L18d:
            r7 = 0
        L18e:
            int r8 = r2 + 5
            boolean r7 = r4.d(r7, r8, r6)
            if (r7 == 0) goto L19c
            int r5 = r3.f2049a
            int r5 = r5 + r11
            r3.f2049a = r5
            goto L1e7
        L19c:
            java.lang.Object r7 = r0.x(r5)
            if (r6 == 0) goto L1a7
            int r5 = r6.hashCode()
            goto L1a8
        L1a7:
            r5 = 0
        L1a8:
            r9 = r32
            L.n r4 = r4.l(r5, r6, r7, r8, r9)
            goto L1e7
        L1af:
            int r4 = r0.f(r12)
            java.lang.Object[] r5 = r0.f1895d
            r21 = r5[r4]
            java.lang.Object r22 = r0.x(r4)
            int r4 = r1.f(r12)
            java.lang.Object[] r5 = r1.f1895d
            r24 = r5[r4]
            java.lang.Object r25 = r1.x(r4)
            if (r21 == 0) goto L1d0
            int r4 = r21.hashCode()
            r20 = r4
            goto L1d2
        L1d0:
            r20 = 0
        L1d2:
            if (r24 == 0) goto L1db
            int r4 = r24.hashCode()
            r23 = r4
            goto L1dd
        L1db:
            r23 = 0
        L1dd:
            int r26 = r2 + 5
            N.b r4 = r10.f2263d
            r27 = r4
            L.n r4 = j(r20, r21, r22, r23, r24, r25, r26, r27)
        L1e7:
            r18[r17] = r4
            int r16 = r16 + 1
            r15 = r15 ^ r12
            r12 = 0
            goto Lf9
        L1ef:
            r12 = 0
        L1f0:
            if (r13 == 0) goto L236
            int r2 = java.lang.Integer.lowestOneBit(r13)
            int r4 = r12 * 2
            boolean r5 = r1.h(r2)
            if (r5 != 0) goto L213
            int r5 = r0.f(r2)
            java.lang.Object[] r6 = r14.f1895d
            java.lang.Object[] r7 = r0.f1895d
            r7 = r7[r5]
            r6[r4] = r7
            int r4 = r4 + 1
            java.lang.Object r5 = r0.x(r5)
            r6[r4] = r5
            goto L232
        L213:
            int r5 = r1.f(r2)
            java.lang.Object[] r6 = r14.f1895d
            java.lang.Object[] r7 = r1.f1895d
            r7 = r7[r5]
            r6[r4] = r7
            int r4 = r4 + 1
            java.lang.Object r5 = r1.x(r5)
            r6[r4] = r5
            boolean r4 = r0.h(r2)
            if (r4 == 0) goto L232
            int r4 = r3.f2049a
            int r4 = r4 + r11
            r3.f2049a = r4
        L232:
            int r12 = r12 + 1
            r13 = r13 ^ r2
            goto L1f0
        L236:
            boolean r2 = r0.e(r14)
            if (r2 == 0) goto L23e
            r14 = r0
            goto L245
        L23e:
            boolean r2 = r1.e(r14)
            if (r2 == 0) goto L245
            r14 = r1
        L245:
            return r14
        L246:
            java.lang.String r1 = "Check failed."
            G.C0089d.S(r1)
            throw r6
    }

    public final L.n n(int r9, java.lang.Object r10, int r11, O.q r12) {
            r8 = this;
            r0 = 1
            int r1 = a.AbstractC0220a.G(r9, r11)
            int r6 = r0 << r1
            boolean r0 = r8.h(r6)
            if (r0 == 0) goto L21
            int r9 = r8.f(r6)
            java.lang.Object[] r11 = r8.f1895d
            r11 = r11[r9]
            boolean r10 = D1.i.a(r10, r11)
            if (r10 == 0) goto L20
            L.n r9 = r8.p(r9, r6, r12)
            return r9
        L20:
            return r8
        L21:
            boolean r0 = r8.i(r6)
            if (r0 == 0) goto L72
            int r5 = r8.t(r6)
            L.n r3 = r8.s(r5)
            r0 = 30
            if (r11 != r0) goto L63
            java.lang.Object[] r9 = r3.f1895d
            int r9 = r9.length
            r11 = 0
            I1.d r9 = a.AbstractC0220a.O(r11, r9)
            I1.b r9 = a.AbstractC0220a.M(r9)
            int r11 = r9.f1770d
            int r0 = r9.f1771e
            int r9 = r9.f1772f
            if (r9 <= 0) goto L49
            if (r11 <= r0) goto L4d
        L49:
            if (r9 >= 0) goto L60
            if (r0 > r11) goto L60
        L4d:
            java.lang.Object[] r1 = r3.f1895d
            r1 = r1[r11]
            boolean r1 = D1.i.a(r10, r1)
            if (r1 == 0) goto L5c
            L.n r9 = r3.k(r11, r12)
            goto L61
        L5c:
            if (r11 == r0) goto L60
            int r11 = r11 + r9
            goto L4d
        L60:
            r9 = r3
        L61:
            r4 = r9
            goto L6a
        L63:
            int r11 = r11 + 5
            L.n r9 = r3.n(r9, r10, r11, r12)
            goto L61
        L6a:
            N.b r7 = r12.f2263d
            r2 = r8
            L.n r9 = r2.q(r3, r4, r5, r6, r7)
            return r9
        L72:
            return r8
    }

    public final L.n o(int r12, java.lang.Object r13, java.lang.Object r14, int r15, O.q r16) {
            r11 = this;
            r6 = r11
            r2 = r13
            r3 = r14
            r0 = r15
            r7 = r16
            r1 = 1
            r4 = r12
            int r5 = a.AbstractC0220a.G(r12, r15)
            int r8 = r1 << r5
            boolean r1 = r11.h(r8)
            if (r1 == 0) goto L32
            int r0 = r11.f(r8)
            java.lang.Object[] r1 = r6.f1895d
            r1 = r1[r0]
            boolean r1 = D1.i.a(r13, r1)
            if (r1 == 0) goto L31
            java.lang.Object r1 = r11.x(r0)
            boolean r1 = D1.i.a(r14, r1)
            if (r1 == 0) goto L31
            L.n r0 = r11.p(r0, r8, r7)
            return r0
        L31:
            return r6
        L32:
            boolean r1 = r11.i(r8)
            if (r1 == 0) goto L97
            int r9 = r11.t(r8)
            L.n r10 = r11.s(r9)
            r1 = 30
            if (r0 != r1) goto L7e
            java.lang.Object[] r0 = r10.f1895d
            int r0 = r0.length
            r1 = 0
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            I1.b r0 = a.AbstractC0220a.M(r0)
            int r1 = r0.f1770d
            int r4 = r0.f1771e
            int r0 = r0.f1772f
            if (r0 <= 0) goto L5a
            if (r1 <= r4) goto L5e
        L5a:
            if (r0 >= 0) goto L7b
            if (r4 > r1) goto L7b
        L5e:
            java.lang.Object[] r5 = r10.f1895d
            r5 = r5[r1]
            boolean r5 = D1.i.a(r13, r5)
            if (r5 == 0) goto L77
            java.lang.Object r5 = r10.x(r1)
            boolean r5 = D1.i.a(r14, r5)
            if (r5 == 0) goto L77
            L.n r0 = r10.k(r1, r7)
            goto L7c
        L77:
            if (r1 == r4) goto L7b
            int r1 = r1 + r0
            goto L5e
        L7b:
            r0 = r10
        L7c:
            r2 = r0
            goto L8c
        L7e:
            int r5 = r0 + 5
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r5
            r5 = r16
            L.n r0 = r0.o(r1, r2, r3, r4, r5)
            goto L7c
        L8c:
            N.b r5 = r7.f2263d
            r0 = r11
            r1 = r10
            r3 = r9
            r4 = r8
            L.n r0 = r0.q(r1, r2, r3, r4, r5)
            return r0
        L97:
            return r6
    }

    public final L.n p(int r4, int r5, O.q r6) {
            r3 = this;
            r6.getClass()
            int r0 = r6.f2267h
            int r0 = r0 + (-1)
            r6.e(r0)
            java.lang.Object r0 = r3.x(r4)
            r6.f2265f = r0
            java.lang.Object[] r0 = r3.f1895d
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L18
            r4 = 0
            return r4
        L18:
            N.b r1 = r6.f2263d
            N.b r2 = r3.f1894c
            if (r2 != r1) goto L2a
            java.lang.Object[] r4 = a.AbstractC0220a.j(r4, r0)
            r3.f1895d = r4
            int r4 = r3.f1892a
            r4 = r4 ^ r5
            r3.f1892a = r4
            return r3
        L2a:
            java.lang.Object[] r4 = a.AbstractC0220a.j(r4, r0)
            L.n r0 = new L.n
            int r1 = r3.f1892a
            r5 = r5 ^ r1
            int r1 = r3.f1893b
            N.b r6 = r6.f2263d
            r0.<init>(r5, r1, r4, r6)
            return r0
    }

    public final L.n q(L.n r3, L.n r4, int r5, int r6, N.b r7) {
            r2 = this;
            N.b r0 = r2.f1894c
            if (r4 != 0) goto L2a
            java.lang.Object[] r3 = r2.f1895d
            int r4 = r3.length
            r1 = 1
            if (r4 != r1) goto Lc
            r3 = 0
            goto L35
        Lc:
            if (r0 != r7) goto L1a
            java.lang.Object[] r3 = a.AbstractC0220a.k(r5, r3)
            r2.f1895d = r3
            int r3 = r2.f1893b
            r3 = r3 ^ r6
            r2.f1893b = r3
            goto L2f
        L1a:
            java.lang.Object[] r3 = a.AbstractC0220a.k(r5, r3)
            L.n r4 = new L.n
            int r5 = r2.f1892a
            int r0 = r2.f1893b
            r6 = r6 ^ r0
            r4.<init>(r5, r6, r3, r7)
            r3 = r4
            goto L35
        L2a:
            if (r0 == r7) goto L31
            if (r3 == r4) goto L2f
            goto L31
        L2f:
            r3 = r2
            goto L35
        L31:
            L.n r3 = r2.r(r5, r4, r7)
        L35:
            return r3
    }

    public final L.n r(int r4, L.n r5, N.b r6) {
            r3 = this;
            java.lang.Object[] r0 = r3.f1895d
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L15
            java.lang.Object[] r1 = r5.f1895d
            int r1 = r1.length
            r2 = 2
            if (r1 != r2) goto L15
            int r1 = r5.f1893b
            if (r1 != 0) goto L15
            int r4 = r3.f1893b
            r5.f1892a = r4
            return r5
        L15:
            N.b r1 = r3.f1894c
            if (r1 != r6) goto L1c
            r0[r4] = r5
            return r3
        L1c:
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            D1.i.d(r0, r1)
            r0[r4] = r5
            L.n r4 = new L.n
            int r5 = r3.f1892a
            int r1 = r3.f1893b
            r4.<init>(r5, r1, r0, r6)
            return r4
    }

    public final L.n s(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.f1895d
            r2 = r0[r2]
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>"
            D1.i.c(r2, r0)
            L.n r2 = (L.n) r2
            return r2
    }

    public final int t(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f1895d
            int r0 = r0.length
            int r0 = r0 + (-1)
            int r1 = r2.f1893b
            int r3 = r3 + (-1)
            r3 = r3 & r1
            int r3 = java.lang.Integer.bitCount(r3)
            int r0 = r0 - r3
            return r0
    }

    public final L.m u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
            r11 = this;
            int r0 = a.AbstractC0220a.G(r12, r13)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r11.h(r0)
            r3 = 0
            java.lang.String r4 = "copyOf(this, size)"
            r10 = 0
            if (r2 == 0) goto L61
            int r5 = r11.f(r0)
            java.lang.Object[] r2 = r11.f1895d
            r2 = r2[r5]
            boolean r2 = D1.i.a(r14, r2)
            if (r2 == 0) goto L43
            java.lang.Object r12 = r11.x(r5)
            if (r12 != r15) goto L26
            return r10
        L26:
            java.lang.Object[] r12 = r11.f1895d
            int r13 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r13)
            D1.i.d(r12, r4)
            int r5 = r5 + r1
            r12[r5] = r15
            L.n r13 = new L.n
            int r14 = r11.f1892a
            int r15 = r11.f1893b
            r13.<init>(r14, r15, r12, r10)
            L.m r12 = new L.m
            r14 = 0
            r12.<init>(r3, r14, r13)
            return r12
        L43:
            r9 = 0
            r2 = r11
            r3 = r5
            r4 = r0
            r5 = r12
            r6 = r14
            r7 = r15
            r8 = r13
            java.lang.Object[] r12 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            L.n r13 = new L.n
            int r14 = r11.f1892a
            r14 = r14 ^ r0
            int r15 = r11.f1893b
            r15 = r15 | r0
            r13.<init>(r14, r15, r12, r10)
            L.m r12 = new L.m
            r14 = 0
            r12.<init>(r1, r14, r13)
            return r12
        L61:
            boolean r2 = r11.i(r0)
            if (r2 == 0) goto Le3
            int r2 = r11.t(r0)
            L.n r5 = r11.s(r2)
            r6 = 30
            if (r13 != r6) goto Lcf
            java.lang.Object[] r12 = r5.f1895d
            int r12 = r12.length
            I1.d r12 = a.AbstractC0220a.O(r3, r12)
            I1.b r12 = a.AbstractC0220a.M(r12)
            int r13 = r12.f1770d
            int r6 = r12.f1771e
            int r12 = r12.f1772f
            if (r12 <= 0) goto L88
            if (r13 <= r6) goto L8c
        L88:
            if (r12 >= 0) goto Lbb
            if (r6 > r13) goto Lbb
        L8c:
            java.lang.Object[] r7 = r5.f1895d
            r7 = r7[r13]
            boolean r7 = D1.i.a(r14, r7)
            if (r7 == 0) goto Lb7
            java.lang.Object r12 = r5.x(r13)
            if (r15 != r12) goto L9e
            r12 = r10
            goto Lcc
        L9e:
            java.lang.Object[] r12 = r5.f1895d
            int r14 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r14)
            D1.i.d(r12, r4)
            int r13 = r13 + r1
            r12[r13] = r15
            L.n r13 = new L.n
            r13.<init>(r3, r3, r12, r10)
            L.m r12 = new L.m
            r14 = 0
            r12.<init>(r3, r14, r13)
            goto Lcc
        Lb7:
            if (r13 == r6) goto Lbb
            int r13 = r13 + r12
            goto L8c
        Lbb:
            java.lang.Object[] r12 = r5.f1895d
            java.lang.Object[] r12 = a.AbstractC0220a.i(r12, r3, r14, r15)
            L.n r13 = new L.n
            r13.<init>(r3, r3, r12, r10)
            L.m r12 = new L.m
            r14 = 0
            r12.<init>(r1, r14, r13)
        Lcc:
            if (r12 != 0) goto Ld8
            return r10
        Lcf:
            int r13 = r13 + 5
            L.m r12 = r5.u(r12, r13, r14, r15)
            if (r12 != 0) goto Ld8
            return r10
        Ld8:
            java.lang.Object r13 = r12.f1890c
            L.n r13 = (L.n) r13
            L.n r13 = r11.w(r2, r0, r13)
            r12.f1890c = r13
            return r12
        Le3:
            int r12 = r11.f(r0)
            java.lang.Object[] r13 = r11.f1895d
            java.lang.Object[] r12 = a.AbstractC0220a.i(r13, r12, r14, r15)
            L.n r13 = new L.n
            int r14 = r11.f1892a
            r14 = r14 | r0
            int r15 = r11.f1893b
            r13.<init>(r14, r15, r12, r10)
            L.m r12 = new L.m
            r14 = 0
            r12.<init>(r1, r14, r13)
            return r12
    }

    public final L.n v(int r10, G.W r11, int r12) {
            r9 = this;
            int r0 = a.AbstractC0220a.G(r10, r12)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r9.h(r0)
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L34
            int r10 = r9.f(r0)
            java.lang.Object[] r12 = r9.f1895d
            r12 = r12[r10]
            boolean r11 = D1.i.a(r11, r12)
            if (r11 == 0) goto L33
            java.lang.Object[] r11 = r9.f1895d
            int r12 = r11.length
            if (r12 != r3) goto L23
            goto L32
        L23:
            java.lang.Object[] r10 = a.AbstractC0220a.j(r10, r11)
            L.n r11 = new L.n
            int r12 = r9.f1892a
            r12 = r12 ^ r0
            int r0 = r9.f1893b
            r11.<init>(r12, r0, r10, r4)
            r4 = r11
        L32:
            return r4
        L33:
            return r9
        L34:
            boolean r2 = r9.i(r0)
            if (r2 == 0) goto La8
            int r2 = r9.t(r0)
            L.n r5 = r9.s(r2)
            r6 = 30
            if (r12 != r6) goto L81
            java.lang.Object[] r10 = r5.f1895d
            int r10 = r10.length
            r12 = 0
            I1.d r10 = a.AbstractC0220a.O(r12, r10)
            I1.b r10 = a.AbstractC0220a.M(r10)
            int r6 = r10.f1770d
            int r7 = r10.f1771e
            int r10 = r10.f1772f
            if (r10 <= 0) goto L5c
            if (r6 <= r7) goto L60
        L5c:
            if (r10 >= 0) goto L7f
            if (r7 > r6) goto L7f
        L60:
            java.lang.Object[] r8 = r5.f1895d
            r8 = r8[r6]
            boolean r8 = D1.i.a(r11, r8)
            if (r8 == 0) goto L7b
            java.lang.Object[] r10 = r5.f1895d
            int r11 = r10.length
            if (r11 != r3) goto L71
            r11 = r4
            goto L87
        L71:
            java.lang.Object[] r10 = a.AbstractC0220a.j(r6, r10)
            L.n r11 = new L.n
            r11.<init>(r12, r12, r10, r4)
            goto L87
        L7b:
            if (r6 == r7) goto L7f
            int r6 = r6 + r10
            goto L60
        L7f:
            r11 = r5
            goto L87
        L81:
            int r12 = r12 + 5
            L.n r11 = r5.v(r10, r11, r12)
        L87:
            if (r11 != 0) goto L9f
            java.lang.Object[] r10 = r9.f1895d
            int r11 = r10.length
            if (r11 != r1) goto L8f
            goto La7
        L8f:
            java.lang.Object[] r10 = a.AbstractC0220a.k(r2, r10)
            L.n r11 = new L.n
            int r12 = r9.f1892a
            int r1 = r9.f1893b
            r0 = r0 ^ r1
            r11.<init>(r12, r0, r10, r4)
            r4 = r11
            goto La7
        L9f:
            if (r5 == r11) goto La6
            L.n r4 = r9.w(r2, r0, r11)
            goto La7
        La6:
            r4 = r9
        La7:
            return r4
        La8:
            return r9
    }

    public final L.n w(int r9, int r10, L.n r11) {
            r8 = this;
            java.lang.Object[] r0 = r11.f1895d
            int r1 = r0.length
            r2 = 2
            r3 = 0
            java.lang.String r4 = "copyOf(this, newSize)"
            if (r1 != r2) goto L4a
            int r1 = r11.f1893b
            if (r1 != 0) goto L4a
            java.lang.Object[] r1 = r8.f1895d
            int r1 = r1.length
            r2 = 1
            if (r1 != r2) goto L18
            int r9 = r8.f1893b
            r11.f1892a = r9
            return r11
        L18:
            int r11 = r8.f(r10)
            java.lang.Object[] r1 = r8.f1895d
            r5 = 0
            r5 = r0[r5]
            r0 = r0[r2]
            int r6 = r1.length
            int r6 = r6 + r2
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r1, r6)
            D1.i.d(r6, r4)
            int r4 = r9 + 2
            int r7 = r9 + 1
            int r1 = r1.length
            s1.k.t0(r6, r6, r4, r7, r1)
            int r1 = r11 + 2
            s1.k.t0(r6, r6, r1, r11, r9)
            r6[r11] = r5
            int r11 = r11 + r2
            r6[r11] = r0
            L.n r9 = new L.n
            int r11 = r8.f1892a
            r11 = r11 ^ r10
            int r0 = r8.f1893b
            r10 = r10 ^ r0
            r9.<init>(r11, r10, r6, r3)
            return r9
        L4a:
            java.lang.Object[] r10 = r8.f1895d
            int r0 = r10.length
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r0)
            D1.i.d(r10, r4)
            r10[r9] = r11
            L.n r9 = new L.n
            int r11 = r8.f1892a
            int r0 = r8.f1893b
            r9.<init>(r11, r0, r10, r3)
            return r9
    }

    public final java.lang.Object x(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.f1895d
            int r2 = r2 + 1
            r2 = r0[r2]
            return r2
    }
}
