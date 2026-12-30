package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class M implements o0.InterfaceC0529E, r.J {

    /* renamed from: a  reason: collision with root package name */
    public final r.InterfaceC0790f f6452a;

    /* renamed from: b  reason: collision with root package name */
    public final S.h f6453b;

    public M(r.InterfaceC0790f r1, S.h r2) {
            r0 = this;
            r0.<init>()
            r0.f6452a = r1
            r0.f6453b = r2
            return
    }

    @Override // o0.InterfaceC0529E
    public final int a(o0.InterfaceC0561m r10, java.util.List r11, int r12) {
            r9 = this;
            r.f r0 = r9.f6452a
            float r0 = r0.a()
            int r10 = r10.k(r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 == 0) goto L12
            goto L56
        L12:
            int r0 = r11.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L1a:
            if (r1 >= r0) goto L46
            java.lang.Object r6 = r11.get(r1)
            o0.D r6 = (o0.InterfaceC0528D) r6
            r.K r7 = r.AbstractC0787c.b(r6)
            float r7 = r.AbstractC0787c.c(r7)
            int r6 = r6.N(r12)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L34
            int r4 = r4 + r6
            goto L43
        L34:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L43
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L43:
            int r1 = r1 + 1
            goto L1a
        L46:
            float r12 = (float) r3
            float r12 = r12 * r5
            int r12 = java.lang.Math.round(r12)
            int r12 = r12 + r4
            int r11 = r11.size()
            int r11 = r11 + (-1)
            int r11 = r11 * r10
            int r1 = r11 + r12
        L56:
            return r1
    }

    @Override // r.J
    public final void b(int r7, o0.InterfaceC0531G r8, int[] r9, int[] r10) {
            r6 = this;
            r.f r0 = r6.f6452a
            L0.k r4 = r8.getLayoutDirection()
            r1 = r8
            r2 = r7
            r3 = r9
            r5 = r10
            r0.b(r1, r2, r3, r4, r5)
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r11, java.util.List r12, long r13) {
            r10 = this;
            int r1 = L0.a.j(r13)
            int r2 = L0.a.i(r13)
            int r3 = L0.a.h(r13)
            int r4 = L0.a.g(r13)
            r.f r13 = r10.f6452a
            float r13 = r13.a()
            int r5 = r11.k(r13)
            int r13 = r12.size()
            o0.M[] r8 = new o0.AbstractC0537M[r13]
            int r9 = r12.size()
            r0 = r10
            r6 = r11
            r7 = r12
            o0.F r11 = r.AbstractC0787c.d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    @Override // r.J
    public final o0.InterfaceC0530F d(o0.AbstractC0537M[] r8, o0.InterfaceC0531G r9, int[] r10, int r11, int r12) {
            r7 = this;
            D.f r6 = new D.f
            r5 = 4
            r0 = r6
            r1 = r8
            r2 = r7
            r3 = r12
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            s1.u r8 = s1.u.f7170d
            o0.F r8 = r9.s(r11, r12, r8, r6)
            return r8
    }

    @Override // r.J
    public final int e(o0.AbstractC0537M r1) {
            r0 = this;
            int r1 = r1.f5240e
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof r.M
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.M r5 = (r.M) r5
            r.f r1 = r5.f6452a
            r.f r3 = r4.f6452a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            S.h r1 = r4.f6453b
            S.h r5 = r5.f6453b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final int f(o0.InterfaceC0561m r11, java.util.List r12, int r13) {
            r10 = this;
            r.f r0 = r10.f6452a
            float r0 = r0.a()
            int r11 = r11.k(r0)
            boolean r0 = r12.isEmpty()
            r1 = 0
            if (r0 == 0) goto L13
            goto La0
        L13:
            int r0 = r12.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r11
            int r11 = java.lang.Math.min(r0, r13)
            int r0 = r12.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L26:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L5d
            java.lang.Object r7 = r12.get(r3)
            o0.D r7 = (o0.InterfaceC0528D) r7
            r.K r8 = r.AbstractC0787c.b(r7)
            float r8 = r.AbstractC0787c.c(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L55
            if (r13 != r6) goto L41
            r8 = r6
            goto L43
        L41:
            int r8 = r13 - r11
        L43:
            int r6 = r7.Q(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r11 = r11 + r6
            int r6 = r7.c(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L5a
        L55:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L5a
            float r4 = r4 + r8
        L5a:
            int r3 = r3 + 1
            goto L26
        L5d:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L63
            r11 = r1
            goto L72
        L63:
            if (r13 != r6) goto L67
            r11 = r6
            goto L72
        L67:
            int r13 = r13 - r11
            int r11 = java.lang.Math.max(r13, r1)
            float r11 = (float) r11
            float r11 = r11 / r4
            int r11 = java.lang.Math.round(r11)
        L72:
            int r13 = r12.size()
        L76:
            if (r1 >= r13) goto L9f
            java.lang.Object r0 = r12.get(r1)
            o0.D r0 = (o0.InterfaceC0528D) r0
            r.K r3 = r.AbstractC0787c.b(r0)
            float r3 = r.AbstractC0787c.c(r3)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L9c
            if (r11 == r6) goto L93
            float r4 = (float) r11
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            goto L94
        L93:
            r3 = r6
        L94:
            int r0 = r0.c(r3)
            int r5 = java.lang.Math.max(r5, r0)
        L9c:
            int r1 = r1 + 1
            goto L76
        L9f:
            r1 = r5
        La0:
            return r1
    }

    @Override // o0.InterfaceC0529E
    public final int g(o0.InterfaceC0561m r11, java.util.List r12, int r13) {
            r10 = this;
            r.f r0 = r10.f6452a
            float r0 = r0.a()
            int r11 = r11.k(r0)
            boolean r0 = r12.isEmpty()
            r1 = 0
            if (r0 == 0) goto L13
            goto La0
        L13:
            int r0 = r12.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r11
            int r11 = java.lang.Math.min(r0, r13)
            int r0 = r12.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L26:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L5d
            java.lang.Object r7 = r12.get(r3)
            o0.D r7 = (o0.InterfaceC0528D) r7
            r.K r8 = r.AbstractC0787c.b(r7)
            float r8 = r.AbstractC0787c.c(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L55
            if (r13 != r6) goto L41
            r8 = r6
            goto L43
        L41:
            int r8 = r13 - r11
        L43:
            int r6 = r7.Q(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r11 = r11 + r6
            int r6 = r7.R(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L5a
        L55:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L5a
            float r4 = r4 + r8
        L5a:
            int r3 = r3 + 1
            goto L26
        L5d:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L63
            r11 = r1
            goto L72
        L63:
            if (r13 != r6) goto L67
            r11 = r6
            goto L72
        L67:
            int r13 = r13 - r11
            int r11 = java.lang.Math.max(r13, r1)
            float r11 = (float) r11
            float r11 = r11 / r4
            int r11 = java.lang.Math.round(r11)
        L72:
            int r13 = r12.size()
        L76:
            if (r1 >= r13) goto L9f
            java.lang.Object r0 = r12.get(r1)
            o0.D r0 = (o0.InterfaceC0528D) r0
            r.K r3 = r.AbstractC0787c.b(r0)
            float r3 = r.AbstractC0787c.c(r3)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L9c
            if (r11 == r6) goto L93
            float r4 = (float) r11
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            goto L94
        L93:
            r3 = r6
        L94:
            int r0 = r0.R(r3)
            int r5 = java.lang.Math.max(r5, r0)
        L9c:
            int r1 = r1 + 1
            goto L76
        L9f:
            r1 = r5
        La0:
            return r1
    }

    @Override // o0.InterfaceC0529E
    public final int h(o0.InterfaceC0561m r10, java.util.List r11, int r12) {
            r9 = this;
            r.f r0 = r9.f6452a
            float r0 = r0.a()
            int r10 = r10.k(r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 == 0) goto L12
            goto L56
        L12:
            int r0 = r11.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L1a:
            if (r1 >= r0) goto L46
            java.lang.Object r6 = r11.get(r1)
            o0.D r6 = (o0.InterfaceC0528D) r6
            r.K r7 = r.AbstractC0787c.b(r6)
            float r7 = r.AbstractC0787c.c(r7)
            int r6 = r6.Q(r12)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L34
            int r4 = r4 + r6
            goto L43
        L34:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L43
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L43:
            int r1 = r1 + 1
            goto L1a
        L46:
            float r12 = (float) r3
            float r12 = r12 * r5
            int r12 = java.lang.Math.round(r12)
            int r12 = r12 + r4
            int r11 = r11.size()
            int r11 = r11 + (-1)
            int r11 = r11 * r10
            int r1 = r11 + r12
        L56:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            r.f r0 = r2.f6452a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            S.h r1 = r2.f6453b
            float r1 = r1.f2852a
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // r.J
    public final int i(o0.AbstractC0537M r1) {
            r0 = this;
            int r1 = r1.f5239d
            return r1
    }

    @Override // r.J
    public final long j(int r3, int r4, int r5, boolean r6) {
            r2 = this;
            r0 = 0
            if (r6 != 0) goto L8
            long r3 = F1.a.a(r3, r4, r0, r5)
            goto L32
        L8:
            r6 = 262142(0x3fffe, float:3.67339E-40)
            int r3 = java.lang.Math.min(r3, r6)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r1) goto L16
            r4 = r1
            goto L1a
        L16:
            int r4 = java.lang.Math.min(r4, r6)
        L1a:
            if (r4 != r1) goto L1e
            r6 = r3
            goto L1f
        L1e:
            r6 = r4
        L1f:
            int r6 = F1.a.i(r6)
            if (r5 != r1) goto L26
            goto L2a
        L26:
            int r1 = java.lang.Math.min(r6, r5)
        L2a:
            int r5 = java.lang.Math.min(r6, r0)
            long r3 = F1.a.a(r3, r4, r5, r1)
        L32:
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowMeasurePolicy(horizontalArrangement="
            r0.<init>(r1)
            r.f r1 = r2.f6452a
            r0.append(r1)
            java.lang.String r1 = ", verticalAlignment="
            r0.append(r1)
            S.h r1 = r2.f6453b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
