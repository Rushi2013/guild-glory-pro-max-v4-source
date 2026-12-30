package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends K.c {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object[] f1793d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object[] f1794e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1795f;

    /* renamed from: g  reason: collision with root package name */
    public final int f1796g;

    public f(java.lang.Object[] r1, java.lang.Object[] r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f1793d = r1
            r0.f1794e = r2
            r0.f1795f = r3
            r0.f1796g = r4
            int r1 = r0.a()
            r3 = 32
            if (r1 <= r3) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 == 0) goto L1a
            int r1 = r2.length
            return
        L1a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Trie-based persistent vector should have at least 33 elements, got "
            r1.<init>(r2)
            int r2 = r0.a()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            G.C0089d.R(r1)
            r1 = 0
            throw r1
    }

    public static java.lang.Object[] i(java.lang.Object[] r5, int r6, int r7, java.lang.Object r8, K.e r9) {
            int r0 = i0.c.B(r7, r6)
            java.lang.String r1 = "copyOf(this, newSize)"
            r2 = 32
            if (r6 != 0) goto L24
            if (r0 != 0) goto Lf
            java.lang.Object[] r6 = new java.lang.Object[r2]
            goto L16
        Lf:
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r5, r2)
            D1.i.d(r6, r1)
        L16:
            int r7 = r0 + 1
            r1 = 31
            s1.k.t0(r5, r6, r7, r0, r1)
            r5 = r5[r1]
            r9.f1792a = r5
            r6[r0] = r8
            return r6
        L24:
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r5, r2)
            D1.i.d(r3, r1)
            int r6 = r6 + (-5)
            r1 = r5[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r1, r4)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r7 = i(r1, r6, r7, r8, r9)
            r3[r0] = r7
        L3c:
            int r0 = r0 + 1
            if (r0 >= r2) goto L55
            r7 = r3[r0]
            if (r7 == 0) goto L55
            r7 = r5[r0]
            D1.i.c(r7, r4)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            java.lang.Object r8 = r9.f1792a
            r1 = 0
            java.lang.Object[] r7 = i(r7, r6, r1, r8, r9)
            r3[r0] = r7
            goto L3c
        L55:
            return r3
    }

    public static java.lang.Object[] k(java.lang.Object[] r5, int r6, int r7, K.e r8) {
            int r0 = i0.c.B(r7, r6)
            r1 = 0
            r2 = 5
            if (r6 != r2) goto Le
            r6 = r5[r0]
            r8.f1792a = r6
            r6 = r1
            goto L1c
        Le:
            r3 = r5[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r6 = r6 - r2
            java.lang.Object[] r6 = k(r3, r6, r7, r8)
        L1c:
            if (r6 != 0) goto L21
            if (r0 != 0) goto L21
            return r1
        L21:
            r7 = 32
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r7)
            java.lang.String r7 = "copyOf(this, newSize)"
            D1.i.d(r5, r7)
            r5[r0] = r6
            return r5
    }

    public static java.lang.Object[] q(java.lang.Object[] r3, int r4, int r5, java.lang.Object r6) {
            int r0 = i0.c.B(r5, r4)
            r1 = 32
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            D1.i.d(r3, r1)
            if (r4 != 0) goto L14
            r3[r0] = r6
            goto L25
        L14:
            r1 = r3[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r4 = r4 + (-5)
            java.lang.Object[] r4 = q(r1, r4, r5, r6)
            r3[r0] = r4
        L25:
            return r3
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            int r0 = r1.f1795f
            return r0
    }

    @Override // K.c
    public final K.c b(int r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f1795f
            a.AbstractC0220a.m(r4, r0)
            if (r4 != r0) goto Lc
            K.c r4 = r3.c(r5)
            return r4
        Lc:
            int r0 = r3.p()
            java.lang.Object[] r1 = r3.f1793d
            if (r4 < r0) goto L1a
            int r4 = r4 - r0
            K.f r4 = r3.j(r1, r4, r5)
            return r4
        L1a:
            K.e r0 = new K.e
            r2 = 0
            r0.<init>(r2)
            int r2 = r3.f1796g
            java.lang.Object[] r4 = i(r1, r2, r4, r5, r0)
            java.lang.Object r5 = r0.f1792a
            r0 = 0
            K.f r4 = r3.j(r4, r0, r5)
            return r4
    }

    @Override // K.c
    public final K.c c(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.p()
            int r1 = r5.f1795f
            int r0 = r1 - r0
            r2 = 32
            java.lang.Object[] r3 = r5.f1793d
            java.lang.Object[] r4 = r5.f1794e
            if (r0 >= r2) goto L25
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r4, r2)
            java.lang.String r4 = "copyOf(this, newSize)"
            D1.i.d(r2, r4)
            r2[r0] = r6
            K.f r6 = new K.f
            int r1 = r1 + 1
            int r0 = r5.f1796g
            r6.<init>(r3, r2, r1, r0)
            return r6
        L25:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r1 = 0
            r0[r1] = r6
            K.f r6 = r5.l(r3, r4, r0)
            return r6
    }

    @Override // K.c
    public final K.g e() {
            r4 = this;
            K.g r0 = new K.g
            java.lang.Object[] r1 = r4.f1793d
            java.lang.Object[] r2 = r4.f1794e
            int r3 = r4.f1796g
            r0.<init>(r4, r1, r2, r3)
            return r0
    }

    @Override // K.c
    public final K.c f(K.b r5) {
            r4 = this;
            K.g r0 = new K.g
            java.lang.Object[] r1 = r4.f1793d
            java.lang.Object[] r2 = r4.f1794e
            int r3 = r4.f1796g
            r0.<init>(r4, r1, r2, r3)
            r0.y(r5)
            K.c r5 = r0.c()
            return r5
    }

    @Override // K.c
    public final K.c g(int r7) {
            r6 = this;
            int r0 = r6.f1795f
            a.AbstractC0220a.l(r7, r0)
            int r0 = r6.p()
            java.lang.Object[] r1 = r6.f1793d
            int r2 = r6.f1796g
            if (r7 < r0) goto L15
            int r7 = r7 - r0
            K.c r7 = r6.o(r1, r0, r2, r7)
            return r7
        L15:
            K.e r3 = new K.e
            java.lang.Object[] r4 = r6.f1794e
            r5 = 0
            r4 = r4[r5]
            r3.<init>(r4)
            java.lang.Object[] r7 = r6.n(r1, r2, r7, r3)
            K.c r7 = r6.o(r7, r0, r2, r5)
            return r7
    }

    @Override // java.util.List
    public final java.lang.Object get(int r4) {
            r3 = this;
            int r0 = r3.a()
            a.AbstractC0220a.l(r4, r0)
            int r0 = r3.p()
            if (r0 > r4) goto L10
            java.lang.Object[] r0 = r3.f1794e
            goto L26
        L10:
            java.lang.Object[] r0 = r3.f1793d
            int r1 = r3.f1796g
        L14:
            if (r1 <= 0) goto L26
            int r2 = i0.c.B(r4, r1)
            r0 = r0[r2]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r0, r2)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r1 = r1 + (-5)
            goto L14
        L26:
            r4 = r4 & 31
            r4 = r0[r4]
            return r4
    }

    @Override // K.c
    public final K.c h(int r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.f1795f
            a.AbstractC0220a.l(r6, r0)
            int r1 = r5.p()
            java.lang.Object[] r2 = r5.f1793d
            java.lang.Object[] r3 = r5.f1794e
            int r4 = r5.f1796g
            if (r1 > r6) goto L26
            r1 = 32
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            D1.i.d(r1, r3)
            r6 = r6 & 31
            r1[r6] = r7
            K.f r6 = new K.f
            r6.<init>(r2, r1, r0, r4)
            return r6
        L26:
            java.lang.Object[] r6 = q(r2, r4, r6, r7)
            K.f r7 = new K.f
            r7.<init>(r6, r3, r0, r4)
            return r7
    }

    public final K.f j(java.lang.Object[] r7, int r8, java.lang.Object r9) {
            r6 = this;
            int r0 = r6.p()
            int r1 = r6.f1795f
            int r0 = r1 - r0
            java.lang.Object[] r2 = r6.f1794e
            r3 = 32
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r5 = "copyOf(this, newSize)"
            D1.i.d(r4, r5)
            if (r0 >= r3) goto L28
            int r3 = r8 + 1
            s1.k.t0(r2, r4, r3, r8, r0)
            r4[r8] = r9
            K.f r8 = new K.f
            int r1 = r1 + 1
            int r9 = r6.f1796g
            r8.<init>(r7, r4, r1, r9)
            return r8
        L28:
            r1 = 31
            r1 = r2[r1]
            int r5 = r8 + 1
            int r0 = r0 + (-1)
            s1.k.t0(r2, r4, r5, r8, r0)
            r4[r8] = r9
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r9 = 0
            r8[r9] = r1
            K.f r7 = r6.l(r7, r4, r8)
            return r7
    }

    public final K.f l(java.lang.Object[] r6, java.lang.Object[] r7, java.lang.Object[] r8) {
            r5 = this;
            int r0 = r5.f1795f
            int r1 = r0 >> 5
            r2 = 1
            int r3 = r5.f1796g
            int r4 = r2 << r3
            if (r1 <= r4) goto L1f
            r1 = 32
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r4 = 0
            r1[r4] = r6
            int r3 = r3 + 5
            java.lang.Object[] r6 = r5.m(r3, r1, r7)
            K.f r7 = new K.f
            int r0 = r0 + r2
            r7.<init>(r6, r8, r0, r3)
            return r7
        L1f:
            java.lang.Object[] r6 = r5.m(r3, r6, r7)
            K.f r7 = new K.f
            int r0 = r0 + r2
            r7.<init>(r6, r8, r0, r3)
            return r7
    }

    @Override // s1.e, java.util.List
    public final java.util.ListIterator listIterator(int r8) {
            r7 = this;
            int r0 = r7.f1795f
            a.AbstractC0220a.m(r8, r0)
            K.h r0 = new K.h
            int r1 = r7.f1796g
            int r1 = r1 / 5
            int r6 = r1 + 1
            java.lang.Object[] r2 = r7.f1793d
            java.lang.Object[] r3 = r7.f1794e
            int r5 = r7.f1795f
            r1 = r0
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
    }

    public final java.lang.Object[] m(int r4, java.lang.Object[] r5, java.lang.Object[] r6) {
            r3 = this;
            int r0 = r3.a()
            int r0 = r0 + (-1)
            int r0 = i0.c.B(r0, r4)
            r1 = 32
            if (r5 == 0) goto L18
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            D1.i.d(r5, r1)
            goto L1a
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r1]
        L1a:
            r1 = 5
            if (r4 != r1) goto L20
            r5[r0] = r6
            goto L2b
        L20:
            r2 = r5[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r4 = r4 - r1
            java.lang.Object[] r4 = r3.m(r4, r2, r6)
            r5[r0] = r4
        L2b:
            return r5
    }

    public final java.lang.Object[] n(java.lang.Object[] r7, int r8, int r9, K.e r10) {
            r6 = this;
            int r0 = i0.c.B(r9, r8)
            r1 = 31
            java.lang.String r2 = "copyOf(this, newSize)"
            r3 = 32
            if (r8 != 0) goto L26
            if (r0 != 0) goto L11
            java.lang.Object[] r8 = new java.lang.Object[r3]
            goto L18
        L11:
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r7, r3)
            D1.i.d(r8, r2)
        L18:
            int r9 = r0 + 1
            s1.k.t0(r7, r8, r0, r9, r3)
            java.lang.Object r9 = r10.f1792a
            r8[r1] = r9
            r7 = r7[r0]
            r10.f1792a = r7
            return r8
        L26:
            r4 = r7[r1]
            if (r4 != 0) goto L34
            int r1 = r6.p()
            int r1 = r1 + (-1)
            int r1 = i0.c.B(r1, r8)
        L34:
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r3)
            D1.i.d(r7, r2)
            int r8 = r8 + (-5)
            int r2 = r0 + 1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r2 > r1) goto L56
        L43:
            r4 = r7[r1]
            D1.i.c(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 0
            java.lang.Object[] r4 = r6.n(r4, r8, r5, r10)
            r7[r1] = r4
            if (r1 == r2) goto L56
            int r1 = r1 + (-1)
            goto L43
        L56:
            r1 = r7[r0]
            D1.i.c(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r8 = r6.n(r1, r8, r9, r10)
            r7[r0] = r8
            return r7
    }

    public final K.c o(java.lang.Object[] r8, int r9, int r10, int r11) {
            r7 = this;
            int r0 = r7.f1795f
            int r0 = r0 - r9
            r1 = 1
            r2 = 0
            java.lang.String r3 = "copyOf(this, newSize)"
            r4 = 32
            if (r0 != r1) goto L52
            if (r10 != 0) goto L1f
            int r9 = r8.length
            r10 = 33
            if (r9 != r10) goto L19
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r4)
            D1.i.d(r8, r3)
        L19:
            K.j r9 = new K.j
            r9.<init>(r8)
            goto L51
        L1f:
            K.e r11 = new K.e
            r11.<init>(r2)
            int r0 = r9 + (-1)
            java.lang.Object[] r8 = k(r8, r10, r0, r11)
            D1.i.b(r8)
            java.lang.Object r11 = r11.f1792a
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r11, r0)
            java.lang.Object[] r11 = (java.lang.Object[]) r11
            r1 = r8[r1]
            if (r1 != 0) goto L4b
            r1 = 0
            r8 = r8[r1]
            D1.i.c(r8, r0)
            java.lang.Object[] r8 = (java.lang.Object[]) r8
            K.f r0 = new K.f
            int r10 = r10 + (-5)
            r0.<init>(r8, r11, r9, r10)
        L49:
            r9 = r0
            goto L51
        L4b:
            K.f r0 = new K.f
            r0.<init>(r8, r11, r9, r10)
            goto L49
        L51:
            return r9
        L52:
            java.lang.Object[] r5 = r7.f1794e
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r5, r4)
            D1.i.d(r4, r3)
            int r3 = r0 + (-1)
            if (r11 >= r3) goto L64
            int r6 = r11 + 1
            s1.k.t0(r5, r4, r11, r6, r0)
        L64:
            r4[r3] = r2
            K.f r11 = new K.f
            int r9 = r9 + r0
            int r9 = r9 - r1
            r11.<init>(r8, r4, r9, r10)
            return r11
    }

    public final int p() {
            r1 = this;
            int r0 = r1.f1795f
            int r0 = r0 + (-1)
            r0 = r0 & (-32)
            return r0
    }
}
