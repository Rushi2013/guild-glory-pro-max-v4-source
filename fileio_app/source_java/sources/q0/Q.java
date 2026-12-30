package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q {

    /* renamed from: a  reason: collision with root package name */
    public final q0.C0743D f6221a;

    /* renamed from: b  reason: collision with root package name */
    public final y.s f6222b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6223c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6224d;

    /* renamed from: e  reason: collision with root package name */
    public final y.s f6225e;

    /* renamed from: f  reason: collision with root package name */
    public final I.d f6226f;

    /* renamed from: g  reason: collision with root package name */
    public final long f6227g;

    /* renamed from: h  reason: collision with root package name */
    public final I.d f6228h;

    /* renamed from: i  reason: collision with root package name */
    public L0.a f6229i;

    public Q(q0.C0743D r4) {
            r3 = this;
            r3.<init>()
            r3.f6221a = r4
            y.s r4 = new y.s
            r0 = 14
            r4.<init>(r0)
            r3.f6222b = r4
            y.s r4 = new y.s
            r0 = 17
            r4.<init>(r0)
            r3.f6225e = r4
            I.d r4 = new I.d
            r0 = 16
            q0.D[] r1 = new q0.C0743D[r0]
            r4.<init>(r1)
            r3.f6226f = r4
            r1 = 1
            r3.f6227g = r1
            I.d r4 = new I.d
            q0.P[] r0 = new q0.P[r0]
            r4.<init>(r0)
            r3.f6228h = r4
            return
    }

    public static boolean b(q0.C0743D r5, L0.a r6) {
            q0.D r0 = r5.f6101f
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            q0.K r2 = r5.f6121z
            if (r6 == 0) goto L1a
            if (r0 == 0) goto L18
            q0.I r0 = r2.f6197s
            D1.i.b(r0)
            long r2 = r6.f1901a
            boolean r6 = r0.q0(r2)
            goto L2f
        L18:
            r6 = r1
            goto L2f
        L1a:
            q0.I r6 = r2.f6197s
            if (r6 == 0) goto L21
            L0.a r2 = r6.f6142o
            goto L22
        L21:
            r2 = 0
        L22:
            if (r2 == 0) goto L18
            if (r0 == 0) goto L18
            D1.i.b(r6)
            long r2 = r2.f1901a
            boolean r6 = r6.q0(r2)
        L2f:
            q0.D r0 = r5.s()
            if (r6 == 0) goto L55
            if (r0 == 0) goto L55
            q0.D r2 = r0.f6101f
            r3 = 3
            if (r2 != 0) goto L40
            q0.C0743D.R(r0, r1, r3)
            goto L55
        L40:
            int r2 = r5.q()
            r4 = 1
            if (r2 != r4) goto L4b
            q0.C0743D.P(r0, r1, r3)
            goto L55
        L4b:
            int r5 = r5.q()
            r2 = 2
            if (r5 != r2) goto L55
            r0.O(r1)
        L55:
            return r6
    }

    public static boolean c(q0.C0743D r4, L0.a r5) {
            r0 = 3
            if (r5 == 0) goto L15
            int r1 = r4.f6097H
            if (r1 != r0) goto La
            r4.f()
        La:
            q0.K r1 = r4.f6121z
            q0.J r1 = r1.f6196r
            long r2 = r5.f1901a
            boolean r5 = r1.r0(r2)
            goto L3f
        L15:
            q0.K r5 = r4.f6121z
            q0.J r5 = r5.f6196r
            boolean r1 = r5.f6164l
            if (r1 == 0) goto L25
            long r1 = r5.f5242g
            L0.a r5 = new L0.a
            r5.<init>(r1)
            goto L26
        L25:
            r5 = 0
        L26:
            if (r5 == 0) goto L3b
            int r1 = r4.f6097H
            r2 = 3
            if (r1 != r2) goto L30
            r4.f()
        L30:
            q0.K r1 = r4.f6121z
            q0.J r1 = r1.f6196r
            long r2 = r5.f1901a
            boolean r5 = r1.r0(r2)
            goto L3f
        L3b:
            r4.getClass()
            r5 = 0
        L3f:
            q0.D r1 = r4.s()
            if (r5 == 0) goto L5b
            if (r1 == 0) goto L5b
            q0.K r4 = r4.f6121z
            q0.J r4 = r4.f6196r
            int r4 = r4.f6166n
            r2 = 1
            r3 = 0
            if (r4 != r2) goto L55
            q0.C0743D.R(r1, r3, r0)
            goto L5b
        L55:
            r0 = 2
            if (r4 != r0) goto L5b
            r1.Q(r3)
        L5b:
            return r5
    }

    public static boolean h(q0.C0743D r1) {
            q0.K r0 = r1.f6121z
            boolean r0 = r0.f6182d
            if (r0 == 0) goto Le
            boolean r1 = i(r1)
            if (r1 == 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    public static boolean i(q0.C0743D r2) {
            q0.K r2 = r2.f6121z
            q0.J r2 = r2.f6196r
            int r0 = r2.f6166n
            r1 = 1
            if (r0 == r1) goto L13
            q0.E r2 = r2.f6174v
            boolean r2 = r2.e()
            if (r2 == 0) goto L12
            goto L13
        L12:
            r1 = 0
        L13:
            return r1
    }

    public final void a(boolean r7) {
            r6 = this;
            y.s r0 = r6.f6225e
            r1 = 1
            if (r7 == 0) goto L13
            java.lang.Object r7 = r0.f7949e
            I.d r7 = (I.d) r7
            r7.g()
            q0.D r2 = r6.f6221a
            r7.b(r2)
            r2.f6095F = r1
        L13:
            q0.d0 r7 = q0.d0.f6284b
            java.lang.Object r2 = r0.f7949e
            I.d r2 = (I.d) r2
            r2.p(r7)
            int r7 = r2.f1755f
            java.lang.Object r3 = r0.f7950f
            q0.D[] r3 = (q0.C0743D[]) r3
            if (r3 == 0) goto L27
            int r4 = r3.length
            if (r4 >= r7) goto L2f
        L27:
            r3 = 16
            int r3 = java.lang.Math.max(r3, r7)
            q0.D[] r3 = new q0.C0743D[r3]
        L2f:
            r4 = 0
            r0.f7950f = r4
            r4 = 0
        L33:
            if (r4 >= r7) goto L3e
            java.lang.Object[] r5 = r2.f1753d
            r5 = r5[r4]
            r3[r4] = r5
            int r4 = r4 + 1
            goto L33
        L3e:
            r2.g()
            int r7 = r7 - r1
        L42:
            r1 = -1
            if (r1 >= r7) goto L54
            r1 = r3[r7]
            D1.i.b(r1)
            boolean r2 = r1.f6095F
            if (r2 == 0) goto L51
            y.s.s(r1)
        L51:
            int r7 = r7 + (-1)
            goto L42
        L54:
            r0.f7950f = r3
            return
    }

    public final void d() {
            r8 = this;
            I.d r0 = r8.f6228h
            boolean r1 = r0.l()
            if (r1 == 0) goto L32
            int r1 = r0.f1755f
            if (r1 <= 0) goto L2f
            java.lang.Object[] r2 = r0.f1753d
            r3 = 0
        Lf:
            r4 = r2[r3]
            q0.P r4 = (q0.P) r4
            q0.D r5 = r4.f6218a
            boolean r5 = r5.D()
            if (r5 == 0) goto L2b
            boolean r5 = r4.f6219b
            r6 = 2
            boolean r7 = r4.f6220c
            q0.D r4 = r4.f6218a
            if (r5 != 0) goto L28
            q0.C0743D.R(r4, r7, r6)
            goto L2b
        L28:
            q0.C0743D.P(r4, r7, r6)
        L2b:
            int r3 = r3 + 1
            if (r3 < r1) goto Lf
        L2f:
            r0.g()
        L32:
            return
    }

    public final void e(q0.C0743D r6) {
            r5 = this;
            I.d r6 = r6.v()
            int r0 = r6.f1755f
            if (r0 <= 0) goto L32
            java.lang.Object[] r6 = r6.f1753d
            r1 = 0
        Lb:
            r2 = r6[r1]
            q0.D r2 = (q0.C0743D) r2
            java.lang.Boolean r3 = r2.F()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = D1.i.a(r3, r4)
            if (r3 == 0) goto L2e
            boolean r3 = r2.f6096G
            if (r3 != 0) goto L2e
            y.s r3 = r5.f6222b
            r4 = 1
            boolean r3 = r3.q(r2, r4)
            if (r3 == 0) goto L2b
            r2.G()
        L2b:
            r5.e(r2)
        L2e:
            int r1 = r1 + 1
            if (r1 < r0) goto Lb
        L32:
            return
    }

    public final void f(q0.C0743D r3, boolean r4) {
            r2 = this;
            y.s r0 = r2.f6222b
            if (r4 == 0) goto L11
            java.lang.Object r0 = r0.f7949e
        L6:
            y.s r0 = (y.s) r0
            java.lang.Object r0 = r0.f7949e
            q0.q0 r0 = (q0.q0) r0
            boolean r0 = r0.isEmpty()
            goto L14
        L11:
            java.lang.Object r0 = r0.f7950f
            goto L6
        L14:
            if (r0 == 0) goto L17
            return
        L17:
            boolean r0 = r2.f6223c
            r1 = 0
            if (r0 == 0) goto L33
            if (r4 == 0) goto L23
            q0.K r0 = r3.f6121z
            boolean r0 = r0.f6185g
            goto L27
        L23:
            q0.K r0 = r3.f6121z
            boolean r0 = r0.f6182d
        L27:
            if (r0 != 0) goto L2d
            r2.g(r3, r4)
            return
        L2d:
            java.lang.String r3 = "node not yet measured"
            Y.h.H(r3)
            throw r1
        L33:
            java.lang.String r3 = "forceMeasureTheSubtree should be executed during the measureAndLayout pass"
            Y.h.I(r3)
            throw r1
    }

    public final void g(q0.C0743D r10, boolean r11) {
            r9 = this;
            I.d r0 = r10.v()
            int r1 = r0.f1755f
            y.s r2 = r9.f6222b
            r3 = 0
            if (r1 <= 0) goto L70
            java.lang.Object[] r0 = r0.f1753d
            r4 = r3
        Le:
            r5 = r0[r4]
            q0.D r5 = (q0.C0743D) r5
            r6 = 1
            if (r11 != 0) goto L1b
            boolean r7 = i(r5)
            if (r7 != 0) goto L33
        L1b:
            if (r11 == 0) goto L6c
            int r7 = r5.q()
            if (r7 == r6) goto L33
            q0.K r7 = r5.f6121z
            q0.I r7 = r7.f6197s
            if (r7 == 0) goto L6c
            q0.E r7 = r7.f6146s
            if (r7 == 0) goto L6c
            boolean r7 = r7.e()
            if (r7 != r6) goto L6c
        L33:
            boolean r7 = q0.AbstractC0754f.p(r5)
            q0.K r8 = r5.f6121z
            if (r7 == 0) goto L4e
            if (r11 != 0) goto L4e
            boolean r7 = r8.f6185g
            if (r7 == 0) goto L4b
            boolean r7 = r2.q(r5, r6)
            if (r7 == 0) goto L4b
            r9.m(r5, r6, r3)
            goto L4e
        L4b:
            r9.f(r5, r6)
        L4e:
            if (r11 == 0) goto L53
            boolean r6 = r8.f6185g
            goto L55
        L53:
            boolean r6 = r8.f6182d
        L55:
            if (r6 == 0) goto L60
            boolean r6 = r2.q(r5, r11)
            if (r6 == 0) goto L60
            r9.m(r5, r11, r3)
        L60:
            if (r11 == 0) goto L65
            boolean r6 = r8.f6185g
            goto L67
        L65:
            boolean r6 = r8.f6182d
        L67:
            if (r6 != 0) goto L6c
            r9.g(r5, r11)
        L6c:
            int r4 = r4 + 1
            if (r4 < r1) goto Le
        L70:
            q0.K r0 = r10.f6121z
            if (r11 == 0) goto L77
            boolean r0 = r0.f6185g
            goto L79
        L77:
            boolean r0 = r0.f6182d
        L79:
            if (r0 == 0) goto L84
            boolean r0 = r2.q(r10, r11)
            if (r0 == 0) goto L84
            r9.m(r10, r11, r3)
        L84:
            return
    }

    public final boolean j(r0.C0847u r17) {
            r16 = this;
            r1 = r16
            r0 = 1
            y.s r2 = r1.f6222b
            q0.D r3 = r1.f6221a
            boolean r4 = r3.D()
            if (r4 == 0) goto L11e
            boolean r4 = r3.E()
            if (r4 == 0) goto L117
            boolean r4 = r1.f6223c
            if (r4 != 0) goto L110
            L0.a r4 = r1.f6229i
            r6 = 0
            if (r4 == 0) goto L7a
            r1.f6223c = r0
            r1.f6224d = r0
            boolean r4 = r2.v()     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L6f
            r4 = r6
        L27:
            boolean r7 = r2.v()     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r8 = r2.f7949e
            y.s r8 = (y.s) r8
            if (r7 == 0) goto L67
            java.lang.Object r7 = r8.f7949e     // Catch: java.lang.Throwable -> L6d
            q0.q0 r7 = (q0.q0) r7     // Catch: java.lang.Throwable -> L6d
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> L6d
            r9 = r7 ^ 1
            if (r7 != 0) goto L4b
            java.lang.Object r7 = r8.f7949e     // Catch: java.lang.Throwable -> L6d
            q0.q0 r7 = (q0.q0) r7     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r7 = r7.first()     // Catch: java.lang.Throwable -> L6d
            q0.D r7 = (q0.C0743D) r7     // Catch: java.lang.Throwable -> L6d
            r8.w(r7)     // Catch: java.lang.Throwable -> L6d
            goto L5d
        L4b:
            java.lang.Object r7 = r2.f7950f     // Catch: java.lang.Throwable -> L6d
            y.s r7 = (y.s) r7     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r8 = r7.f7949e     // Catch: java.lang.Throwable -> L6d
            q0.q0 r8 = (q0.q0) r8     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r8 = r8.first()     // Catch: java.lang.Throwable -> L6d
            q0.D r8 = (q0.C0743D) r8     // Catch: java.lang.Throwable -> L6d
            r7.w(r8)     // Catch: java.lang.Throwable -> L6d
            r7 = r8
        L5d:
            boolean r8 = r1.m(r7, r9, r0)     // Catch: java.lang.Throwable -> L6d
            if (r7 != r3) goto L27
            if (r8 == 0) goto L27
            r4 = r0
            goto L27
        L67:
            if (r17 == 0) goto L70
            r17.invoke()     // Catch: java.lang.Throwable -> L6d
            goto L70
        L6d:
            r0 = move-exception
            goto L75
        L6f:
            r4 = r6
        L70:
            r1.f6223c = r6
            r1.f6224d = r6
            goto L7b
        L75:
            r1.f6223c = r6
            r1.f6224d = r6
            throw r0
        L7a:
            r4 = r6
        L7b:
            I.d r2 = r1.f6226f
            int r3 = r2.f1755f
            if (r3 <= 0) goto L10c
            java.lang.Object[] r7 = r2.f1753d
            r8 = r6
        L84:
            r9 = r7[r8]
            q0.D r9 = (q0.C0743D) r9
            G.t r9 = r9.f6120y
            java.lang.Object r10 = r9.f1558c
            q0.t r10 = (q0.C0767t) r10
            r11 = 128(0x80, float:1.8E-43)
            boolean r12 = q0.a0.h(r11)
            if (r12 == 0) goto L99
            q0.n0 r13 = r10.f6344M
            goto La1
        L99:
            q0.n0 r13 = r10.f6344M
            S.p r13 = r13.f2865h
            if (r13 != 0) goto La1
            goto L105
        La1:
            Z.L r14 = q0.Z.f6253H
            S.p r10 = r10.K0(r12)
        La7:
            if (r10 == 0) goto L105
            int r12 = r10.f2864g
            r12 = r12 & r11
            if (r12 == 0) goto L105
            int r12 = r10.f2863f
            r12 = r12 & r11
            if (r12 == 0) goto Lff
            r12 = r10
            r14 = 0
        Lb5:
            if (r12 == 0) goto Lff
            boolean r15 = r12 instanceof q0.InterfaceC0769v
            if (r15 == 0) goto Lc5
            q0.v r12 = (q0.InterfaceC0769v) r12
            java.lang.Object r15 = r9.f1558c
            q0.t r15 = (q0.C0767t) r15
            r12.x(r15)
            goto Lfa
        Lc5:
            int r15 = r12.f2863f
            r15 = r15 & r11
            if (r15 == 0) goto Lfa
            boolean r15 = r12 instanceof q0.AbstractC0761m
            if (r15 == 0) goto Lfa
            r15 = r12
            q0.m r15 = (q0.AbstractC0761m) r15
            S.p r15 = r15.f6326r
        Ld3:
            if (r15 == 0) goto Lf6
            int r5 = r15.f2863f
            r5 = r5 & r11
            if (r5 == 0) goto Lf3
            int r6 = r6 + r0
            if (r6 != r0) goto Ldf
            r12 = r15
            goto Lf3
        Ldf:
            if (r14 != 0) goto Lea
            I.d r14 = new I.d
            r5 = 16
            S.p[] r5 = new S.p[r5]
            r14.<init>(r5)
        Lea:
            if (r12 == 0) goto Lf0
            r14.b(r12)
            r12 = 0
        Lf0:
            r14.b(r15)
        Lf3:
            S.p r15 = r15.f2866i
            goto Ld3
        Lf6:
            if (r6 != r0) goto Lfa
        Lf8:
            r6 = 0
            goto Lb5
        Lfa:
            S.p r12 = q0.AbstractC0754f.f(r14)
            goto Lf8
        Lff:
            if (r10 == r13) goto L105
            S.p r10 = r10.f2866i
            r6 = 0
            goto La7
        L105:
            int r8 = r8 + r0
            if (r8 < r3) goto L109
            goto L10c
        L109:
            r6 = 0
            goto L84
        L10c:
            r2.g()
            return r4
        L110:
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            Y.h.H(r0)
            r0 = 0
            throw r0
        L117:
            r0 = 0
            java.lang.String r2 = "performMeasureAndLayout called with unplaced root"
            Y.h.H(r2)
            throw r0
        L11e:
            r0 = 0
            java.lang.String r2 = "performMeasureAndLayout called with unattached root"
            Y.h.H(r2)
            throw r0
    }

    public final void k(q0.C0743D r17, long r18) {
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            r4 = 1
            boolean r5 = r0.f6096G
            if (r5 == 0) goto Lc
            return
        Lc:
            q0.D r5 = r1.f6221a
            boolean r6 = r0.equals(r5)
            r7 = 0
            if (r6 != 0) goto L158
            boolean r6 = r5.D()
            if (r6 == 0) goto L152
            boolean r5 = r5.E()
            if (r5 == 0) goto L14c
            boolean r5 = r1.f6223c
            if (r5 != 0) goto L146
            L0.a r5 = r1.f6229i
            r6 = 0
            if (r5 == 0) goto Laf
            r1.f6223c = r4
            r1.f6224d = r6
            y.s r5 = r1.f6222b     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r8 = r5.f7949e     // Catch: java.lang.Throwable -> L5f
            y.s r8 = (y.s) r8     // Catch: java.lang.Throwable -> L5f
            r8.w(r0)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r5 = r5.f7950f     // Catch: java.lang.Throwable -> L5f
            y.s r5 = (y.s) r5     // Catch: java.lang.Throwable -> L5f
            r5.w(r0)     // Catch: java.lang.Throwable -> L5f
            L0.a r5 = new L0.a     // Catch: java.lang.Throwable -> L5f
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L5f
            boolean r5 = b(r0, r5)     // Catch: java.lang.Throwable -> L5f
            q0.K r8 = r0.f6121z
            if (r5 != 0) goto L4f
            boolean r5 = r8.f6186h     // Catch: java.lang.Throwable -> L5f
            if (r5 == 0) goto L61
        L4f:
            java.lang.Boolean r5 = r17.F()     // Catch: java.lang.Throwable -> L5f
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L5f
            boolean r5 = D1.i.a(r5, r9)     // Catch: java.lang.Throwable -> L5f
            if (r5 == 0) goto L61
            r17.G()     // Catch: java.lang.Throwable -> L5f
            goto L61
        L5f:
            r0 = move-exception
            goto Laa
        L61:
            r16.e(r17)     // Catch: java.lang.Throwable -> L5f
            int r5 = r0.f6097H     // Catch: java.lang.Throwable -> L5f
            r9 = 3
            if (r5 != r9) goto L6c
            r17.f()     // Catch: java.lang.Throwable -> L5f
        L6c:
            q0.J r5 = r8.f6196r     // Catch: java.lang.Throwable -> L5f
            boolean r2 = r5.r0(r2)     // Catch: java.lang.Throwable -> L5f
            q0.D r3 = r17.s()     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto L8a
            if (r3 == 0) goto L8a
            q0.J r2 = r8.f6196r     // Catch: java.lang.Throwable -> L5f
            int r2 = r2.f6166n     // Catch: java.lang.Throwable -> L5f
            if (r2 != r4) goto L84
            q0.C0743D.R(r3, r6, r9)     // Catch: java.lang.Throwable -> L5f
            goto L8a
        L84:
            r5 = 2
            if (r2 != r5) goto L8a
            r3.Q(r6)     // Catch: java.lang.Throwable -> L5f
        L8a:
            boolean r2 = r8.f6183e     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto La2
            boolean r2 = r17.E()     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto La2
            r17.N()     // Catch: java.lang.Throwable -> L5f
            y.s r2 = r1.f6225e     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r2 = r2.f7949e     // Catch: java.lang.Throwable -> L5f
            I.d r2 = (I.d) r2     // Catch: java.lang.Throwable -> L5f
            r2.b(r0)     // Catch: java.lang.Throwable -> L5f
            r0.f6095F = r4     // Catch: java.lang.Throwable -> L5f
        La2:
            r16.d()     // Catch: java.lang.Throwable -> L5f
            r1.f6223c = r6
            r1.f6224d = r6
            goto Laf
        Laa:
            r1.f6223c = r6
            r1.f6224d = r6
            throw r0
        Laf:
            I.d r0 = r1.f6226f
            int r2 = r0.f1755f
            if (r2 <= 0) goto L142
            java.lang.Object[] r3 = r0.f1753d
            r5 = r6
        Lb8:
            r8 = r3[r5]
            q0.D r8 = (q0.C0743D) r8
            G.t r8 = r8.f6120y
            java.lang.Object r9 = r8.f1558c
            q0.t r9 = (q0.C0767t) r9
            r10 = 128(0x80, float:1.8E-43)
            boolean r11 = q0.a0.h(r10)
            if (r11 == 0) goto Lcd
            q0.n0 r12 = r9.f6344M
            goto Ld5
        Lcd:
            q0.n0 r12 = r9.f6344M
            S.p r12 = r12.f2865h
            if (r12 != 0) goto Ld5
            goto L13b
        Ld5:
            Z.L r13 = q0.Z.f6253H
            S.p r9 = r9.K0(r11)
        Ldb:
            if (r9 == 0) goto L13b
            int r11 = r9.f2864g
            r11 = r11 & r10
            if (r11 == 0) goto L13b
            int r11 = r9.f2863f
            r11 = r11 & r10
            if (r11 == 0) goto L135
            r13 = r7
            r11 = r9
        Le9:
            if (r11 == 0) goto L135
            boolean r14 = r11 instanceof q0.InterfaceC0769v
            if (r14 == 0) goto Lf9
            q0.v r11 = (q0.InterfaceC0769v) r11
            java.lang.Object r14 = r8.f1558c
            q0.t r14 = (q0.C0767t) r14
            r11.x(r14)
            goto L130
        Lf9:
            int r14 = r11.f2863f
            r14 = r14 & r10
            if (r14 == 0) goto L130
            boolean r14 = r11 instanceof q0.AbstractC0761m
            if (r14 == 0) goto L130
            r14 = r11
            q0.m r14 = (q0.AbstractC0761m) r14
            S.p r14 = r14.f6326r
            r15 = r6
        L108:
            if (r14 == 0) goto L12c
            int r6 = r14.f2863f
            r6 = r6 & r10
            if (r6 == 0) goto L128
            int r15 = r15 + r4
            if (r15 != r4) goto L114
            r11 = r14
            goto L128
        L114:
            if (r13 != 0) goto L11f
            I.d r13 = new I.d
            r6 = 16
            S.p[] r6 = new S.p[r6]
            r13.<init>(r6)
        L11f:
            if (r11 == 0) goto L125
            r13.b(r11)
            r11 = r7
        L125:
            r13.b(r14)
        L128:
            S.p r14 = r14.f2866i
            r6 = 0
            goto L108
        L12c:
            if (r15 != r4) goto L130
        L12e:
            r6 = 0
            goto Le9
        L130:
            S.p r11 = q0.AbstractC0754f.f(r13)
            goto L12e
        L135:
            if (r9 == r12) goto L13b
            S.p r9 = r9.f2866i
            r6 = 0
            goto Ldb
        L13b:
            int r5 = r5 + r4
            if (r5 < r2) goto L13f
            goto L142
        L13f:
            r6 = 0
            goto Lb8
        L142:
            r0.g()
            return
        L146:
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            Y.h.H(r0)
            throw r7
        L14c:
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            Y.h.H(r0)
            throw r7
        L152:
            java.lang.String r0 = "performMeasureAndLayout called with unattached root"
            Y.h.H(r0)
            throw r7
        L158:
            java.lang.String r0 = "measureAndLayout called on root"
            Y.h.H(r0)
            throw r7
    }

    public final void l() {
            r4 = this;
            y.s r0 = r4.f6222b
            boolean r1 = r0.v()
            if (r1 == 0) goto L5f
            q0.D r1 = r4.f6221a
            boolean r2 = r1.D()
            r3 = 0
            if (r2 == 0) goto L59
            boolean r2 = r1.E()
            if (r2 == 0) goto L53
            boolean r2 = r4.f6223c
            if (r2 != 0) goto L4d
            L0.a r2 = r4.f6229i
            if (r2 == 0) goto L5f
            r2 = 1
            r4.f6223c = r2
            r3 = 0
            r4.f6224d = r3
            java.lang.Object r0 = r0.f7949e     // Catch: java.lang.Throwable -> L3b
            y.s r0 = (y.s) r0     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r0.f7949e     // Catch: java.lang.Throwable -> L3b
            q0.q0 r0 = (q0.q0) r0     // Catch: java.lang.Throwable -> L3b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L3b
            if (r0 != 0) goto L40
            q0.D r0 = r1.f6101f     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L3d
            r4.o(r1, r2)     // Catch: java.lang.Throwable -> L3b
            goto L40
        L3b:
            r0 = move-exception
            goto L48
        L3d:
            r4.n(r1)     // Catch: java.lang.Throwable -> L3b
        L40:
            r4.o(r1, r3)     // Catch: java.lang.Throwable -> L3b
            r4.f6223c = r3
            r4.f6224d = r3
            goto L5f
        L48:
            r4.f6223c = r3
            r4.f6224d = r3
            throw r0
        L4d:
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            Y.h.H(r0)
            throw r3
        L53:
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            Y.h.H(r0)
            throw r3
        L59:
            java.lang.String r0 = "performMeasureAndLayout called with unattached root"
            Y.h.H(r0)
            throw r3
        L5f:
            return
    }

    public final boolean m(q0.C0743D r6, boolean r7, boolean r8) {
            r5 = this;
            boolean r0 = r6.f6096G
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r6.E()
            r2 = 1
            q0.K r3 = r6.f6121z
            if (r0 != 0) goto L58
            q0.J r0 = r3.f6196r
            boolean r0 = r0.f6173u
            if (r0 != 0) goto L58
            boolean r0 = h(r6)
            if (r0 != 0) goto L58
            java.lang.Boolean r0 = r6.F()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = D1.i.a(r0, r4)
            if (r0 != 0) goto L58
            boolean r0 = r3.f6185g
            if (r0 == 0) goto L40
            int r0 = r6.q()
            if (r0 == r2) goto L58
            q0.I r0 = r3.f6197s
            if (r0 == 0) goto L40
            q0.E r0 = r0.f6146s
            if (r0 == 0) goto L40
            boolean r0 = r0.e()
            if (r0 != r2) goto L40
            goto L58
        L40:
            q0.J r0 = r3.f6196r
            q0.E r0 = r0.f6174v
            boolean r0 = r0.e()
            if (r0 != 0) goto L58
            q0.I r0 = r3.f6197s
            if (r0 == 0) goto Le7
            q0.E r0 = r0.f6146s
            if (r0 == 0) goto Le7
            boolean r0 = r0.e()
            if (r0 != r2) goto Le7
        L58:
            q0.D r0 = r5.f6221a
            if (r6 != r0) goto L62
            L0.a r4 = r5.f6229i
            D1.i.b(r4)
            goto L63
        L62:
            r4 = 0
        L63:
            if (r7 == 0) goto L85
            boolean r7 = r3.f6185g
            if (r7 == 0) goto L6d
            boolean r1 = b(r6, r4)
        L6d:
            if (r8 == 0) goto Le4
            if (r1 != 0) goto L75
            boolean r7 = r3.f6186h
            if (r7 == 0) goto Le4
        L75:
            java.lang.Boolean r7 = r6.F()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = D1.i.a(r7, r8)
            if (r7 == 0) goto Le4
            r6.G()
            goto Le4
        L85:
            boolean r7 = r3.f6182d
            if (r7 == 0) goto L8e
            boolean r7 = c(r6, r4)
            goto L8f
        L8e:
            r7 = r1
        L8f:
            if (r8 == 0) goto Le3
            boolean r8 = r3.f6183e
            if (r8 == 0) goto Le3
            if (r6 == r0) goto La9
            q0.D r8 = r6.s()
            if (r8 == 0) goto Le3
            boolean r8 = r8.E()
            if (r8 != r2) goto Le3
            q0.J r8 = r3.f6196r
            boolean r8 = r8.f6173u
            if (r8 == 0) goto Le3
        La9:
            if (r6 != r0) goto Ld5
            int r8 = r6.f6097H
            r0 = 3
            if (r8 != r0) goto Lb3
            r6.g()
        Lb3:
            q0.D r8 = r6.s()
            if (r8 == 0) goto Lc5
            G.t r8 = r8.f6120y
            java.lang.Object r8 = r8.f1558c
            q0.t r8 = (q0.C0767t) r8
            if (r8 == 0) goto Lc5
            o0.B r8 = r8.f6209l
            if (r8 != 0) goto Lcf
        Lc5:
            q0.f0 r8 = q0.AbstractC0746G.a(r6)
            r0.w r8 = (r0.C0851w) r8
            o0.L r8 = r8.getPlacementScope()
        Lcf:
            q0.J r0 = r3.f6196r
            o0.AbstractC0536L.f(r8, r0, r1, r1)
            goto Ld8
        Ld5:
            r6.N()
        Ld8:
            y.s r8 = r5.f6225e
            java.lang.Object r8 = r8.f7949e
            I.d r8 = (I.d) r8
            r8.b(r6)
            r6.f6095F = r2
        Le3:
            r1 = r7
        Le4:
            r5.d()
        Le7:
            return r1
    }

    public final void n(q0.C0743D r5) {
            r4 = this;
            I.d r5 = r5.v()
            int r0 = r5.f1755f
            if (r0 <= 0) goto L27
            java.lang.Object[] r5 = r5.f1753d
            r1 = 0
        Lb:
            r2 = r5[r1]
            q0.D r2 = (q0.C0743D) r2
            boolean r3 = i(r2)
            if (r3 == 0) goto L23
            boolean r3 = q0.AbstractC0754f.p(r2)
            if (r3 == 0) goto L20
            r3 = 1
            r4.o(r2, r3)
            goto L23
        L20:
            r4.n(r2)
        L23:
            int r1 = r1 + 1
            if (r1 < r0) goto Lb
        L27:
            return
    }

    public final void o(q0.C0743D r2, boolean r3) {
            r1 = this;
            boolean r0 = r2.f6096G
            if (r0 == 0) goto L5
            return
        L5:
            q0.D r0 = r1.f6221a
            if (r2 != r0) goto Lf
            L0.a r0 = r1.f6229i
            D1.i.b(r0)
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r3 == 0) goto L16
            b(r2, r0)
            goto L19
        L16:
            c(r2, r0)
        L19:
            return
    }

    public final boolean p(q0.C0743D r5, boolean r6) {
            r4 = this;
            q0.K r0 = r5.f6121z
            int r0 = r0.f6181c
            int r0 = m.AbstractC0457g.c(r0)
            r1 = 0
            if (r0 == 0) goto L5b
            r2 = 1
            if (r0 == r2) goto L5b
            r3 = 2
            if (r0 == r3) goto L51
            r3 = 3
            if (r0 == r3) goto L51
            r3 = 4
            if (r0 != r3) goto L4b
            q0.K r0 = r5.f6121z
            boolean r3 = r0.f6182d
            if (r3 == 0) goto L20
            if (r6 != 0) goto L20
            goto L5b
        L20:
            r0.f6182d = r2
            boolean r6 = r5.f6096G
            if (r6 == 0) goto L27
            goto L5b
        L27:
            boolean r6 = r5.E()
            if (r6 != 0) goto L33
            boolean r6 = h(r5)
            if (r6 == 0) goto L5b
        L33:
            q0.D r6 = r5.s()
            if (r6 == 0) goto L40
            q0.K r6 = r6.f6121z
            boolean r6 = r6.f6182d
            if (r6 != r2) goto L40
            goto L45
        L40:
            y.s r6 = r4.f6222b
            r6.o(r5, r1)
        L45:
            boolean r5 = r4.f6224d
            if (r5 != 0) goto L5b
            r1 = r2
            goto L5b
        L4b:
            M1.o r5 = new M1.o
            r5.<init>()
            throw r5
        L51:
            q0.P r0 = new q0.P
            r0.<init>(r5, r1, r6)
            I.d r5 = r4.f6228h
            r5.b(r0)
        L5b:
            return r1
    }

    public final void q(long r5) {
            r4 = this;
            L0.a r0 = r4.f6229i
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Ld
        L7:
            long r2 = r0.f1901a
            boolean r0 = L0.a.b(r2, r5)
        Ld:
            if (r0 != 0) goto L37
            boolean r0 = r4.f6223c
            if (r0 != 0) goto L30
            L0.a r0 = new L0.a
            r0.<init>(r5)
            r4.f6229i = r0
            q0.D r5 = r4.f6221a
            q0.D r6 = r5.f6101f
            r0 = 1
            q0.K r2 = r5.f6121z
            if (r6 == 0) goto L25
            r2.f6185g = r0
        L25:
            r2.f6182d = r0
            if (r6 == 0) goto L2a
            r1 = r0
        L2a:
            y.s r6 = r4.f6222b
            r6.o(r5, r1)
            goto L37
        L30:
            java.lang.String r5 = "updateRootConstraints called while measuring"
            Y.h.H(r5)
            r5 = 0
            throw r5
        L37:
            return
    }
}
