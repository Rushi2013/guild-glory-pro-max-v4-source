package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends s1.g implements java.util.Collection, E1.b {

    /* renamed from: d  reason: collision with root package name */
    public K.c f1797d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object[] f1798e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object[] f1799f;

    /* renamed from: g  reason: collision with root package name */
    public int f1800g;

    /* renamed from: h  reason: collision with root package name */
    public N.b f1801h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.Object[] f1802i;

    /* renamed from: j  reason: collision with root package name */
    public java.lang.Object[] f1803j;

    /* renamed from: k  reason: collision with root package name */
    public int f1804k;

    public g(K.c r1, java.lang.Object[] r2, java.lang.Object[] r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f1797d = r1
            r0.f1798e = r2
            r0.f1799f = r3
            r0.f1800g = r4
            N.b r4 = new N.b
            r4.<init>()
            r0.f1801h = r4
            r0.f1802i = r2
            r0.f1803j = r3
            int r1 = r1.a()
            r0.f1804k = r1
            return
    }

    public static void d(java.lang.Object[] r2, int r3, java.util.Iterator r4) {
        L0:
            r0 = 32
            if (r3 >= r0) goto L14
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L14
            int r0 = r3 + 1
            java.lang.Object r1 = r4.next()
            r2[r3] = r1
            r3 = r0
            goto L0
        L14:
            return
    }

    public final java.lang.Object A(java.lang.Object[] r7, int r8, int r9, int r10) {
            r6 = this;
            int r0 = r6.f1804k
            int r0 = r0 - r8
            r1 = 1
            if (r0 != r1) goto Lf
            java.lang.Object[] r10 = r6.f1803j
            r0 = 0
            r10 = r10[r0]
            r6.q(r7, r8, r9)
            goto L2c
        Lf:
            java.lang.Object[] r2 = r6.f1803j
            r3 = r2[r10]
            java.lang.Object[] r4 = r6.k(r2)
            int r5 = r10 + 1
            s1.k.t0(r2, r4, r10, r5, r0)
            int r10 = r0 + (-1)
            r2 = 0
            r4[r10] = r2
            r6.f1802i = r7
            r6.f1803j = r4
            int r8 = r8 + r0
            int r8 = r8 - r1
            r6.f1804k = r8
            r6.f1800g = r9
            r10 = r3
        L2c:
            return r10
    }

    public final int B() {
            r2 = this;
            int r0 = r2.f1804k
            r1 = 32
            if (r0 > r1) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r0 + (-1)
            r0 = r0 & (-32)
            return r0
    }

    public final java.lang.Object[] C(java.lang.Object[] r10, int r11, int r12, java.lang.Object r13, K.e r14) {
            r9 = this;
            int r0 = i0.c.B(r12, r11)
            java.lang.Object[] r1 = r9.k(r10)
            if (r11 != 0) goto L19
            if (r1 == r10) goto L12
            int r10 = r9.modCount
            int r10 = r10 + 1
            r9.modCount = r10
        L12:
            r10 = r1[r0]
            r14.f1792a = r10
            r1[r0] = r13
            return r1
        L19:
            r10 = r1[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r10, r2)
            r4 = r10
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r5 = r11 + (-5)
            r3 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r10 = r3.C(r4, r5, r6, r7, r8)
            r1[r0] = r10
            return r1
    }

    public final void D(java.util.Collection r6, int r7, java.lang.Object[] r8, int r9, java.lang.Object[][] r10, int r11, java.lang.Object[] r12) {
            r5 = this;
            r0 = 1
            if (r11 < r0) goto L51
            java.lang.Object[] r8 = r5.k(r8)
            r1 = 0
            r10[r1] = r8
            r2 = r7 & 31
            int r3 = r6.size()
            int r3 = r3 + r7
            int r3 = r3 - r0
            r7 = r3 & 31
            int r3 = r9 - r2
            int r3 = r3 + r7
            r4 = 32
            if (r3 >= r4) goto L20
            int r7 = r7 + r0
            s1.k.t0(r8, r12, r7, r2, r9)
            goto L38
        L20:
            int r3 = r3 + (-31)
            if (r11 != r0) goto L26
            r4 = r8
            goto L2e
        L26:
            java.lang.Object[] r4 = r5.m()
            int r11 = r11 + (-1)
            r10[r11] = r4
        L2e:
            int r3 = r9 - r3
            s1.k.t0(r8, r12, r1, r3, r9)
            int r7 = r7 + r0
            s1.k.t0(r8, r4, r7, r2, r3)
            r12 = r4
        L38:
            java.util.Iterator r6 = r6.iterator()
            d(r8, r2, r6)
        L3f:
            if (r0 >= r11) goto L4d
            java.lang.Object[] r7 = r5.m()
            d(r7, r1, r6)
            r10[r0] = r7
            int r0 = r0 + 1
            goto L3f
        L4d:
            d(r12, r1, r6)
            return
        L51:
            java.lang.String r6 = "requires at least one nullBuffer"
            G.C0089d.R(r6)
            r6 = 0
            throw r6
    }

    public final int E() {
            r2 = this;
            int r0 = r2.f1804k
            r1 = 32
            if (r0 > r1) goto L7
            goto Lc
        L7:
            int r1 = r0 + (-1)
            r1 = r1 & (-32)
            int r0 = r0 - r1
        Lc:
            return r0
    }

    @Override // s1.g
    public final int a() {
            r1 = this;
            int r0 = r1.f1804k
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.a()
            a.AbstractC0220a.m(r9, r0)
            int r0 = r8.a()
            if (r9 != r0) goto L11
            r8.add(r10)
            return
        L11:
            int r0 = r8.modCount
            int r0 = r0 + 1
            r8.modCount = r0
            int r0 = r8.B()
            if (r9 < r0) goto L24
            java.lang.Object[] r1 = r8.f1802i
            int r9 = r9 - r0
            r8.h(r1, r9, r10)
            return
        L24:
            K.e r0 = new K.e
            r1 = 0
            r0.<init>(r1)
            java.lang.Object[] r3 = r8.f1802i
            D1.i.b(r3)
            int r4 = r8.f1800g
            r2 = r8
            r5 = r9
            r6 = r10
            r7 = r0
            java.lang.Object[] r9 = r2.g(r3, r4, r5, r6, r7)
            java.lang.Object r10 = r0.f1792a
            r0 = 0
            r8.h(r9, r0, r10)
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.modCount
            r1 = 1
            int r0 = r0 + r1
            r3.modCount = r0
            int r0 = r3.E()
            r2 = 32
            if (r0 >= r2) goto L20
            java.lang.Object[] r2 = r3.f1803j
            java.lang.Object[] r2 = r3.k(r2)
            r2[r0] = r4
            r3.f1803j = r2
            int r4 = r3.a()
            int r4 = r4 + r1
            r3.f1804k = r4
            goto L2b
        L20:
            java.lang.Object[] r4 = r3.n(r4)
            java.lang.Object[] r0 = r3.f1802i
            java.lang.Object[] r2 = r3.f1803j
            r3.t(r0, r2, r4)
        L2b:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r15, java.util.Collection r16) {
            r14 = this;
            r8 = r14
            r2 = r15
            int r0 = r8.f1804k
            a.AbstractC0220a.m(r15, r0)
            int r0 = r8.f1804k
            if (r2 != r0) goto L12
            r9 = r16
            boolean r0 = r14.addAll(r9)
            return r0
        L12:
            r9 = r16
            boolean r0 = r16.isEmpty()
            r1 = 0
            if (r0 == 0) goto L1c
            return r1
        L1c:
            int r0 = r8.modCount
            r10 = 1
            int r0 = r0 + r10
            r8.modCount = r0
            int r0 = r2 >> 5
            int r11 = r0 << 5
            int r0 = r8.f1804k
            int r0 = r0 - r11
            int r3 = r16.size()
            int r3 = r3 + r0
            int r3 = r3 - r10
            r0 = 32
            int r6 = r3 / 32
            if (r6 != 0) goto L60
            r0 = r2 & 31
            int r1 = r16.size()
            int r1 = r1 + r2
            int r1 = r1 - r10
            r1 = r1 & 31
            java.lang.Object[] r2 = r8.f1803j
            java.lang.Object[] r3 = r14.k(r2)
            int r1 = r1 + r10
            int r4 = r14.E()
            s1.k.t0(r2, r3, r1, r0, r4)
            java.util.Iterator r1 = r16.iterator()
            d(r3, r0, r1)
            r8.f1803j = r3
            int r0 = r8.f1804k
            int r1 = r16.size()
            int r1 = r1 + r0
            r8.f1804k = r1
            return r10
        L60:
            java.lang.Object[][] r12 = new java.lang.Object[r6]
            int r4 = r14.E()
            int r3 = r8.f1804k
            int r5 = r16.size()
            int r5 = r5 + r3
            if (r5 > r0) goto L70
            goto L75
        L70:
            int r3 = r5 + (-1)
            r3 = r3 & (-32)
            int r5 = r5 - r3
        L75:
            int r3 = r14.B()
            if (r2 < r3) goto L8b
            java.lang.Object[] r13 = r14.m()
            java.lang.Object[] r3 = r8.f1803j
            r0 = r14
            r1 = r16
            r2 = r15
            r5 = r12
            r7 = r13
            r0.D(r1, r2, r3, r4, r5, r6, r7)
            goto Lc0
        L8b:
            if (r5 <= r4) goto La0
            int r3 = r5 - r4
            java.lang.Object[] r0 = r8.f1803j
            java.lang.Object[] r13 = r14.l(r3, r0)
            r0 = r14
            r1 = r16
            r2 = r15
            r4 = r12
            r5 = r6
            r6 = r13
            r0.f(r1, r2, r3, r4, r5, r6)
            goto Lc0
        La0:
            java.lang.Object[] r3 = r8.f1803j
            java.lang.Object[] r13 = r14.m()
            int r5 = r4 - r5
            s1.k.t0(r3, r13, r1, r5, r4)
            int r3 = 32 - r5
            java.lang.Object[] r0 = r8.f1803j
            java.lang.Object[] r7 = r14.l(r3, r0)
            int r5 = r6 + (-1)
            r12[r5] = r7
            r0 = r14
            r1 = r16
            r2 = r15
            r4 = r12
            r6 = r7
            r0.f(r1, r2, r3, r4, r5, r6)
        Lc0:
            java.lang.Object[] r0 = r8.f1802i
            java.lang.Object[] r0 = r14.s(r0, r11, r12)
            r8.f1802i = r0
            r8.f1803j = r13
            int r0 = r8.f1804k
            int r1 = r16.size()
            int r1 = r1 + r0
            r8.f1804k = r1
            return r10
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r8) {
            r7 = this;
            boolean r0 = r8.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r7.modCount
            r2 = 1
            int r0 = r0 + r2
            r7.modCount = r0
            int r0 = r7.E()
            java.util.Iterator r3 = r8.iterator()
            int r4 = 32 - r0
            int r5 = r8.size()
            if (r4 < r5) goto L33
            java.lang.Object[] r1 = r7.f1803j
            java.lang.Object[] r1 = r7.k(r1)
            d(r1, r0, r3)
            r7.f1803j = r1
            int r0 = r7.f1804k
            int r8 = r8.size()
            int r8 = r8 + r0
            r7.f1804k = r8
            goto L75
        L33:
            int r4 = r8.size()
            int r4 = r4 + r0
            int r4 = r4 - r2
            int r4 = r4 / 32
            java.lang.Object[][] r5 = new java.lang.Object[r4]
            java.lang.Object[] r6 = r7.f1803j
            java.lang.Object[] r6 = r7.k(r6)
            d(r6, r0, r3)
            r5[r1] = r6
            r0 = r2
        L49:
            if (r0 >= r4) goto L57
            java.lang.Object[] r6 = r7.m()
            d(r6, r1, r3)
            r5[r0] = r6
            int r0 = r0 + 1
            goto L49
        L57:
            java.lang.Object[] r0 = r7.f1802i
            int r4 = r7.B()
            java.lang.Object[] r0 = r7.s(r0, r4, r5)
            r7.f1802i = r0
            java.lang.Object[] r0 = r7.m()
            d(r0, r1, r3)
            r7.f1803j = r0
            int r0 = r7.f1804k
            int r8 = r8.size()
            int r8 = r8 + r0
            r7.f1804k = r8
        L75:
            return r2
    }

    @Override // s1.g
    public final java.lang.Object b(int r6) {
            r5 = this;
            int r0 = r5.a()
            a.AbstractC0220a.l(r6, r0)
            int r0 = r5.modCount
            int r0 = r0 + 1
            r5.modCount = r0
            int r0 = r5.B()
            if (r6 < r0) goto L1d
            java.lang.Object[] r1 = r5.f1802i
            int r2 = r5.f1800g
            int r6 = r6 - r0
            java.lang.Object r6 = r5.A(r1, r0, r2, r6)
            return r6
        L1d:
            K.e r1 = new K.e
            java.lang.Object[] r2 = r5.f1803j
            r3 = 0
            r2 = r2[r3]
            r1.<init>(r2)
            java.lang.Object[] r2 = r5.f1802i
            D1.i.b(r2)
            int r4 = r5.f1800g
            java.lang.Object[] r6 = r5.z(r2, r4, r6, r1)
            int r2 = r5.f1800g
            r5.A(r6, r0, r2, r3)
            java.lang.Object r6 = r1.f1792a
            return r6
    }

    public final K.c c() {
            r5 = this;
            java.lang.Object[] r0 = r5.f1802i
            java.lang.Object[] r1 = r5.f1798e
            if (r0 != r1) goto Lf
            java.lang.Object[] r1 = r5.f1803j
            java.lang.Object[] r2 = r5.f1799f
            if (r1 != r2) goto Lf
            K.c r0 = r5.f1797d
            goto L41
        Lf:
            N.b r1 = new N.b
            r1.<init>()
            r5.f1801h = r1
            r5.f1798e = r0
            java.lang.Object[] r1 = r5.f1803j
            r5.f1799f = r1
            if (r0 != 0) goto L37
            int r0 = r1.length
            if (r0 != 0) goto L24
            K.j r0 = K.j.f1811e
            goto L41
        L24:
            K.j r0 = new K.j
            java.lang.Object[] r1 = r5.f1803j
            int r2 = r5.f1804k
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(this, newSize)"
            D1.i.d(r1, r2)
            r0.<init>(r1)
            goto L41
        L37:
            K.f r2 = new K.f
            int r3 = r5.f1804k
            int r4 = r5.f1800g
            r2.<init>(r0, r1, r3, r4)
            r0 = r2
        L41:
            r5.f1797d = r0
            return r0
    }

    public final int e() {
            r1 = this;
            int r0 = r1.modCount
            return r0
    }

    public final void f(java.util.Collection r10, int r11, int r12, java.lang.Object[][] r13, int r14, java.lang.Object[] r15) {
            r9 = this;
            java.lang.Object[] r0 = r9.f1802i
            if (r0 == 0) goto L53
            int r0 = r11 >> 5
            int r1 = r9.B()
            int r1 = r1 >> 5
            K.a r1 = r9.j(r1)
            r3 = r14
            r2 = r15
        L12:
            int r4 = r1.f1786d
            int r4 = r4 + (-1)
            if (r4 == r0) goto L2f
            java.lang.Object r4 = r1.previous()
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r5 = 32 - r12
            r6 = 0
            r7 = 32
            s1.k.t0(r4, r2, r6, r5, r7)
            java.lang.Object[] r2 = r9.l(r12, r4)
            int r3 = r3 + (-1)
            r13[r3] = r2
            goto L12
        L2f:
            java.lang.Object r12 = r1.previous()
            r4 = r12
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r12 = r9.B()
            int r12 = r12 >> 5
            int r12 = r12 + (-1)
            int r12 = r12 - r0
            int r7 = r14 - r12
            if (r7 >= r14) goto L48
            r15 = r13[r7]
            D1.i.b(r15)
        L48:
            r8 = r15
            r5 = 32
            r1 = r9
            r2 = r10
            r3 = r11
            r6 = r13
            r1.D(r2, r3, r4, r5, r6, r7, r8)
            return
        L53:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "root is null"
            r10.<init>(r11)
            throw r10
    }

    public final java.lang.Object[] g(java.lang.Object[] r8, int r9, int r10, java.lang.Object r11, K.e r12) {
            r7 = this;
            int r0 = i0.c.B(r10, r9)
            if (r9 != 0) goto L18
            r9 = 31
            r10 = r8[r9]
            r12.f1792a = r10
            java.lang.Object[] r10 = r7.k(r8)
            int r12 = r0 + 1
            s1.k.t0(r8, r10, r12, r0, r9)
            r10[r0] = r11
            return r10
        L18:
            java.lang.Object[] r8 = r7.k(r8)
            int r9 = r9 + (-5)
            r1 = r8[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r1, r2)
            r2 = r1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            java.lang.Object[] r10 = r1.g(r2, r3, r4, r5, r6)
            r8[r0] = r10
        L33:
            int r0 = r0 + 1
            r10 = 32
            if (r0 >= r10) goto L4d
            r10 = r8[r0]
            if (r10 == 0) goto L4d
            r2 = r10
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r5 = r12.f1792a
            r4 = 0
            r1 = r7
            r3 = r9
            r6 = r12
            java.lang.Object[] r10 = r1.g(r2, r3, r4, r5, r6)
            r8[r0] = r10
            goto L33
        L4d:
            return r8
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r4) {
            r3 = this;
            int r0 = r3.a()
            a.AbstractC0220a.l(r4, r0)
            int r0 = r3.B()
            if (r0 > r4) goto L10
            java.lang.Object[] r0 = r3.f1803j
            goto L29
        L10:
            java.lang.Object[] r0 = r3.f1802i
            D1.i.b(r0)
            int r1 = r3.f1800g
        L17:
            if (r1 <= 0) goto L29
            int r2 = i0.c.B(r4, r1)
            r0 = r0[r2]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r0, r2)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r1 = r1 + (-5)
            goto L17
        L29:
            r4 = r4 & 31
            r4 = r0[r4]
            return r4
    }

    public final void h(java.lang.Object[] r6, int r7, java.lang.Object r8) {
            r5 = this;
            int r0 = r5.E()
            java.lang.Object[] r1 = r5.f1803j
            java.lang.Object[] r1 = r5.k(r1)
            r2 = 32
            if (r0 >= r2) goto L22
            java.lang.Object[] r2 = r5.f1803j
            int r3 = r7 + 1
            s1.k.t0(r2, r1, r3, r7, r0)
            r1[r7] = r8
            r5.f1802i = r6
            r5.f1803j = r1
            int r6 = r5.f1804k
            int r6 = r6 + 1
            r5.f1804k = r6
            goto L36
        L22:
            java.lang.Object[] r0 = r5.f1803j
            r2 = 31
            r3 = r0[r2]
            int r4 = r7 + 1
            s1.k.t0(r0, r1, r4, r7, r2)
            r1[r7] = r8
            java.lang.Object[] r7 = r5.n(r3)
            r5.t(r6, r1, r7)
        L36:
            return
    }

    public final boolean i(java.lang.Object[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 33
            if (r0 != r1) goto Lf
            r0 = 32
            r3 = r3[r0]
            N.b r0 = r2.f1801h
            if (r3 != r0) goto Lf
            r3 = 1
            goto L10
        Lf:
            r3 = 0
        L10:
            return r3
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    public final K.a j(int r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f1802i
            if (r0 == 0) goto L1f
            int r1 = r4.B()
            int r1 = r1 >> 5
            a.AbstractC0220a.m(r5, r1)
            int r2 = r4.f1800g
            if (r2 != 0) goto L17
            K.d r1 = new K.d
            r1.<init>(r5, r0)
            return r1
        L17:
            int r2 = r2 / 5
            K.k r3 = new K.k
            r3.<init>(r0, r5, r1, r2)
            return r3
        L1f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid root"
            r5.<init>(r0)
            throw r5
    }

    public final java.lang.Object[] k(java.lang.Object[] r5) {
            r4 = this;
            if (r5 != 0) goto L7
            java.lang.Object[] r5 = r4.m()
            return r5
        L7:
            boolean r0 = r4.i(r5)
            if (r0 == 0) goto Le
            return r5
        Le:
            java.lang.Object[] r0 = r4.m()
            int r1 = r5.length
            r2 = 32
            if (r1 <= r2) goto L18
            r1 = r2
        L18:
            r2 = 6
            r3 = 0
            s1.k.v0(r5, r0, r3, r1, r2)
            return r0
    }

    public final java.lang.Object[] l(int r4, java.lang.Object[] r5) {
            r3 = this;
            boolean r0 = r3.i(r5)
            r1 = 0
            if (r0 == 0) goto Ld
            int r0 = 32 - r4
            s1.k.t0(r5, r5, r4, r1, r0)
            return r5
        Ld:
            java.lang.Object[] r0 = r3.m()
            int r2 = 32 - r4
            s1.k.t0(r5, r0, r4, r1, r2)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator listIterator(int r2) {
            r1 = this;
            int r0 = r1.f1804k
            a.AbstractC0220a.m(r2, r0)
            K.i r0 = new K.i
            r0.<init>(r1, r2)
            return r0
    }

    public final java.lang.Object[] m() {
            r3 = this;
            r0 = 33
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 32
            N.b r2 = r3.f1801h
            r0[r1] = r2
            return r0
    }

    public final java.lang.Object[] n(java.lang.Object r3) {
            r2 = this;
            r0 = 33
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 32
            N.b r1 = r2.f1801h
            r0[r3] = r1
            return r0
    }

    public final java.lang.Object[] o(java.lang.Object[] r6, int r7, int r8) {
            r5 = this;
            r0 = 0
            if (r8 < 0) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            r2 = 0
            if (r1 == 0) goto L47
            if (r8 != 0) goto Lc
            return r6
        Lc:
            int r1 = i0.c.B(r7, r8)
            r3 = r6[r1]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r8 = r8 + (-5)
            java.lang.Object[] r7 = r5.o(r3, r7, r8)
            r8 = 31
            if (r1 >= r8) goto L3c
            int r8 = r1 + 1
            r3 = r6[r8]
            if (r3 == 0) goto L3c
            boolean r3 = r5.i(r6)
            if (r3 == 0) goto L34
            r3 = 32
            java.util.Arrays.fill(r6, r8, r3, r2)
        L34:
            java.lang.Object[] r2 = r5.m()
            s1.k.t0(r6, r2, r0, r0, r8)
            r6 = r2
        L3c:
            r8 = r6[r1]
            if (r7 == r8) goto L46
            java.lang.Object[] r6 = r5.k(r6)
            r6[r1] = r7
        L46:
            return r6
        L47:
            java.lang.String r6 = "shift should be positive"
            G.C0089d.R(r6)
            throw r2
    }

    public final java.lang.Object[] p(java.lang.Object[] r6, int r7, int r8, K.e r9) {
            r5 = this;
            int r0 = r8 + (-1)
            int r0 = i0.c.B(r0, r7)
            r1 = 0
            r2 = 5
            if (r7 != r2) goto L10
            r7 = r6[r0]
            r9.f1792a = r7
            r7 = r1
            goto L1e
        L10:
            r3 = r6[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 - r2
            java.lang.Object[] r7 = r5.p(r3, r7, r8, r9)
        L1e:
            if (r7 != 0) goto L23
            if (r0 != 0) goto L23
            return r1
        L23:
            java.lang.Object[] r6 = r5.k(r6)
            r6[r0] = r7
            return r6
    }

    public final void q(java.lang.Object[] r4, int r5, int r6) {
            r3 = this;
            r0 = 0
            r1 = 0
            if (r6 != 0) goto L11
            r3.f1802i = r1
            if (r4 != 0) goto La
            java.lang.Object[] r4 = new java.lang.Object[r0]
        La:
            r3.f1803j = r4
            r3.f1804k = r5
            r3.f1800g = r6
            return
        L11:
            K.e r2 = new K.e
            r2.<init>(r1)
            D1.i.b(r4)
            java.lang.Object[] r4 = r3.p(r4, r6, r5, r2)
            D1.i.b(r4)
            java.lang.Object r1 = r2.f1792a
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r3.f1803j = r1
            r3.f1804k = r5
            r5 = 1
            r5 = r4[r5]
            if (r5 != 0) goto L3d
            r4 = r4[r0]
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r3.f1802i = r4
            int r6 = r6 + (-5)
            r3.f1800g = r6
            goto L41
        L3d:
            r3.f1802i = r4
            r3.f1800g = r6
        L41:
            return
    }

    public final java.lang.Object[] r(java.lang.Object[] r5, int r6, int r7, java.util.Iterator r8) {
            r4 = this;
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L4a
            r0 = 0
            r2 = 1
            if (r7 < 0) goto Ld
            r3 = r2
            goto Le
        Ld:
            r3 = r0
        Le:
            if (r3 == 0) goto L44
            if (r7 != 0) goto L19
            java.lang.Object r5 = r8.next()
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            return r5
        L19:
            java.lang.Object[] r5 = r4.k(r5)
            int r1 = i0.c.B(r6, r7)
            r3 = r5[r1]
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 + (-5)
            java.lang.Object[] r6 = r4.r(r3, r6, r7, r8)
            r5[r1] = r6
        L2d:
            int r1 = r1 + r2
            r6 = 32
            if (r1 >= r6) goto L43
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L43
            r6 = r5[r1]
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            java.lang.Object[] r6 = r4.r(r6, r0, r7, r8)
            r5[r1] = r6
            goto L2d
        L43:
            return r5
        L44:
            java.lang.String r5 = "negative shift"
            G.C0089d.R(r5)
            throw r1
        L4a:
            java.lang.String r5 = "invalid buffersIterator"
            G.C0089d.R(r5)
            throw r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection r3) {
            r2 = this;
            K.b r0 = new K.b
            r1 = 1
            r0.<init>(r1, r3)
            boolean r3 = r2.y(r0)
            return r3
    }

    public final java.lang.Object[] s(java.lang.Object[] r5, int r6, java.lang.Object[][] r7) {
            r4 = this;
            D1.a r0 = new D1.a
            r1 = 0
            r0.<init>(r1, r7)
            int r7 = r6 >> 5
            int r1 = r4.f1800g
            r2 = 1
            int r3 = r2 << r1
            if (r7 >= r3) goto L14
            java.lang.Object[] r5 = r4.r(r5, r6, r1, r0)
            goto L18
        L14:
            java.lang.Object[] r5 = r4.k(r5)
        L18:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L30
            int r6 = r4.f1800g
            int r6 = r6 + 5
            r4.f1800g = r6
            java.lang.Object[] r5 = r4.n(r5)
            int r6 = r4.f1800g
            int r7 = r2 << r6
            r4.r(r5, r7, r6, r0)
            goto L18
        L30:
            return r5
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.a()
            a.AbstractC0220a.l(r9, r0)
            int r0 = r8.B()
            if (r0 > r9) goto L26
            java.lang.Object[] r0 = r8.f1803j
            java.lang.Object[] r0 = r8.k(r0)
            java.lang.Object[] r1 = r8.f1803j
            if (r0 == r1) goto L1d
            int r1 = r8.modCount
            int r1 = r1 + 1
            r8.modCount = r1
        L1d:
            r9 = r9 & 31
            r1 = r0[r9]
            r0[r9] = r10
            r8.f1803j = r0
            return r1
        L26:
            K.e r0 = new K.e
            r1 = 0
            r0.<init>(r1)
            java.lang.Object[] r3 = r8.f1802i
            D1.i.b(r3)
            int r4 = r8.f1800g
            r2 = r8
            r5 = r9
            r6 = r10
            r7 = r0
            java.lang.Object[] r9 = r2.C(r3, r4, r5, r6, r7)
            r8.f1802i = r9
            java.lang.Object r9 = r0.f1792a
            return r9
    }

    public final void t(java.lang.Object[] r6, java.lang.Object[] r7, java.lang.Object[] r8) {
            r5 = this;
            int r0 = r5.f1804k
            int r1 = r0 >> 5
            int r2 = r5.f1800g
            r3 = 1
            int r4 = r3 << r2
            if (r1 <= r4) goto L27
            java.lang.Object[] r6 = r5.n(r6)
            int r0 = r5.f1800g
            int r0 = r0 + 5
            java.lang.Object[] r6 = r5.u(r0, r6, r7)
            r5.f1802i = r6
            r5.f1803j = r8
            int r6 = r5.f1800g
            int r6 = r6 + 5
            r5.f1800g = r6
            int r6 = r5.f1804k
            int r6 = r6 + r3
            r5.f1804k = r6
            goto L3e
        L27:
            if (r6 != 0) goto L31
            r5.f1802i = r7
            r5.f1803j = r8
            int r0 = r0 + r3
            r5.f1804k = r0
            goto L3e
        L31:
            java.lang.Object[] r6 = r5.u(r2, r6, r7)
            r5.f1802i = r6
            r5.f1803j = r8
            int r6 = r5.f1804k
            int r6 = r6 + r3
            r5.f1804k = r6
        L3e:
            return
    }

    public final java.lang.Object[] u(int r4, java.lang.Object[] r5, java.lang.Object[] r6) {
            r3 = this;
            int r0 = r3.a()
            int r0 = r0 + (-1)
            int r0 = i0.c.B(r0, r4)
            java.lang.Object[] r5 = r3.k(r5)
            r1 = 5
            if (r4 != r1) goto L14
            r5[r0] = r6
            goto L1f
        L14:
            r2 = r5[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r4 = r4 - r1
            java.lang.Object[] r4 = r3.u(r4, r2, r6)
            r5[r0] = r4
        L1f:
            return r5
    }

    public final int v(kotlin.jvm.functions.Function1 r7, java.lang.Object[] r8, int r9, int r10, K.e r11, java.util.ArrayList r12, java.util.ArrayList r13) {
            r6 = this;
            boolean r0 = r6.i(r8)
            if (r0 == 0) goto L9
            r12.add(r8)
        L9:
            java.lang.Object r0 = r11.f1792a
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 0
            r3 = r0
            r2 = r1
        L15:
            if (r2 >= r9) goto L4b
            r4 = r8[r2]
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L48
            r5 = 32
            if (r10 != r5) goto L43
            boolean r10 = r12.isEmpty()
            if (r10 != 0) goto L3d
            int r10 = r12.size()
            int r10 = r10 + (-1)
            java.lang.Object r10 = r12.remove(r10)
            java.lang.Object[] r10 = (java.lang.Object[]) r10
        L3b:
            r3 = r10
            goto L42
        L3d:
            java.lang.Object[] r10 = r6.m()
            goto L3b
        L42:
            r10 = r1
        L43:
            int r5 = r10 + 1
            r3[r10] = r4
            r10 = r5
        L48:
            int r2 = r2 + 1
            goto L15
        L4b:
            r11.f1792a = r3
            if (r0 == r3) goto L52
            r13.add(r0)
        L52:
            return r10
    }

    public final int w(kotlin.jvm.functions.Function1 r7, java.lang.Object[] r8, int r9, K.e r10) {
            r6 = this;
            r0 = 0
            r2 = r8
            r3 = r9
            r1 = r0
        L4:
            if (r0 >= r9) goto L27
            r4 = r8[r0]
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1d
            if (r1 != 0) goto L24
            java.lang.Object[] r2 = r6.k(r8)
            r1 = 1
            r3 = r0
            goto L24
        L1d:
            if (r1 == 0) goto L24
            int r5 = r3 + 1
            r2[r3] = r4
            r3 = r5
        L24:
            int r0 = r0 + 1
            goto L4
        L27:
            r10.f1792a = r2
            return r3
    }

    public final int x(kotlin.jvm.functions.Function1 r2, int r3, K.e r4) {
            r1 = this;
            java.lang.Object[] r0 = r1.f1803j
            int r2 = r1.w(r2, r0, r3, r4)
            if (r2 != r3) goto L9
            return r3
        L9:
            java.lang.Object r4 = r4.f1792a
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r4, r0)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r0 = 0
            java.util.Arrays.fill(r4, r2, r3, r0)
            r1.f1803j = r4
            int r4 = r1.f1804k
            int r3 = r3 - r2
            int r4 = r4 - r3
            r1.f1804k = r4
            return r2
    }

    public final boolean y(kotlin.jvm.functions.Function1 r19) {
            r18 = this;
            r8 = r18
            r9 = r19
            int r10 = r18.E()
            K.e r11 = new K.e
            r12 = 0
            r11.<init>(r12)
            java.lang.Object[] r0 = r8.f1802i
            r13 = 1
            r14 = 0
            if (r0 != 0) goto L1d
            int r0 = r8.x(r9, r10, r11)
            if (r0 == r10) goto Le7
        L1a:
            r14 = r13
            goto Le7
        L1d:
            K.a r15 = r8.j(r14)
            r7 = 32
            r0 = r7
        L24:
            if (r0 != r7) goto L37
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r0 = r15.next()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r8.w(r9, r0, r7, r11)
            goto L24
        L37:
            if (r0 != r7) goto L4b
            int r0 = r8.x(r9, r10, r11)
            if (r0 != 0) goto L48
            java.lang.Object[] r1 = r8.f1802i
            int r2 = r8.f1804k
            int r3 = r8.f1800g
            r8.q(r1, r2, r3)
        L48:
            if (r0 == r10) goto Le7
            goto L1a
        L4b:
            int r1 = r15.f1786d
            int r1 = r1 - r13
            int r6 = r1 << 5
            java.util.ArrayList r16 = new java.util.ArrayList
            r16.<init>()
            java.util.ArrayList r17 = new java.util.ArrayList
            r17.<init>()
            r4 = r0
        L5b:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r15.next()
            r2 = r0
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r3 = 32
            r0 = r18
            r1 = r19
            r5 = r11
            r13 = r6
            r6 = r17
            r14 = r7
            r7 = r16
            int r4 = r0.v(r1, r2, r3, r4, r5, r6, r7)
            r6 = r13
            r7 = r14
            r13 = 1
            r14 = 0
            goto L5b
        L7e:
            r13 = r6
            r14 = r7
            java.lang.Object[] r2 = r8.f1803j
            r0 = r18
            r1 = r19
            r3 = r10
            r5 = r11
            r6 = r17
            r7 = r16
            int r0 = r0.v(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r1 = r11.f1792a
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.util.Arrays.fill(r1, r0, r14, r12)
            boolean r3 = r16.isEmpty()
            if (r3 == 0) goto La8
            java.lang.Object[] r3 = r8.f1802i
            D1.i.b(r3)
            goto Lb4
        La8:
            java.lang.Object[] r3 = r8.f1802i
            int r4 = r8.f1800g
            java.util.Iterator r5 = r16.iterator()
            java.lang.Object[] r3 = r8.r(r3, r13, r4, r5)
        Lb4:
            int r4 = r16.size()
            int r4 = r4 << 5
            int r6 = r13 + r4
            r4 = r6 & 31
            if (r4 != 0) goto Lf0
            if (r6 != 0) goto Lc6
            r4 = 0
            r8.f1800g = r4
            goto Ldf
        Lc6:
            r4 = 0
            int r5 = r6 + (-1)
        Lc9:
            int r7 = r8.f1800g
            int r9 = r5 >> r7
            if (r9 != 0) goto Ldb
            int r7 = r7 + (-5)
            r8.f1800g = r7
            r3 = r3[r4]
            D1.i.c(r3, r2)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            goto Lc9
        Ldb:
            java.lang.Object[] r12 = r8.o(r3, r5, r7)
        Ldf:
            r8.f1802i = r12
            r8.f1803j = r1
            int r6 = r6 + r0
            r8.f1804k = r6
            r14 = 1
        Le7:
            if (r14 == 0) goto Lef
            int r0 = r8.modCount
            r1 = 1
            int r0 = r0 + r1
            r8.modCount = r0
        Lef:
            return r14
        Lf0:
            java.lang.String r0 = "invalid size"
            G.C0089d.R(r0)
            throw r12
    }

    public final java.lang.Object[] z(java.lang.Object[] r7, int r8, int r9, K.e r10) {
            r6 = this;
            int r0 = i0.c.B(r9, r8)
            r1 = 31
            if (r8 != 0) goto L1c
            r8 = r7[r0]
            java.lang.Object[] r9 = r6.k(r7)
            int r2 = r0 + 1
            r3 = 32
            s1.k.t0(r7, r9, r0, r2, r3)
            java.lang.Object r7 = r10.f1792a
            r9[r1] = r7
            r10.f1792a = r8
            return r9
        L1c:
            r2 = r7[r1]
            if (r2 != 0) goto L2a
            int r1 = r6.B()
            int r1 = r1 + (-1)
            int r1 = i0.c.B(r1, r8)
        L2a:
            java.lang.Object[] r7 = r6.k(r7)
            int r8 = r8 + (-5)
            int r2 = r0 + 1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r2 > r1) goto L49
        L36:
            r4 = r7[r1]
            D1.i.c(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 0
            java.lang.Object[] r4 = r6.z(r4, r8, r5, r10)
            r7[r1] = r4
            if (r1 == r2) goto L49
            int r1 = r1 + (-1)
            goto L36
        L49:
            r1 = r7[r0]
            D1.i.c(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r8 = r6.z(r1, r8, r9, r10)
            r7[r0] = r8
            return r7
    }
}
