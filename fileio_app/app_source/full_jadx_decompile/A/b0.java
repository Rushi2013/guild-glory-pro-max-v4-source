package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final w.q0 f91a;

    /* renamed from: b  reason: collision with root package name */
    public D.N f92b;

    /* renamed from: c  reason: collision with root package name */
    public D1.j f93c;

    /* renamed from: d  reason: collision with root package name */
    public w.Q f94d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f95e;

    /* renamed from: f  reason: collision with root package name */
    public r0.InterfaceC0827j0 f96f;

    /* renamed from: g  reason: collision with root package name */
    public r0.T0 f97g;

    /* renamed from: h  reason: collision with root package name */
    public g0.InterfaceC0350a f98h;

    /* renamed from: i  reason: collision with root package name */
    public X.p f99i;

    /* renamed from: j  reason: collision with root package name */
    public final G.C0102j0 f100j;

    /* renamed from: k  reason: collision with root package name */
    public final G.C0102j0 f101k;

    /* renamed from: l  reason: collision with root package name */
    public long f102l;

    /* renamed from: m  reason: collision with root package name */
    public java.lang.Integer f103m;

    /* renamed from: n  reason: collision with root package name */
    public long f104n;

    /* renamed from: o  reason: collision with root package name */
    public final G.C0102j0 f105o;

    /* renamed from: p  reason: collision with root package name */
    public final G.C0102j0 f106p;

    /* renamed from: q  reason: collision with root package name */
    public int f107q;

    /* renamed from: r  reason: collision with root package name */
    public F0.y f108r;

    /* renamed from: s  reason: collision with root package name */
    public A.V f109s;

    /* renamed from: t  reason: collision with root package name */
    public final A.X f110t;

    /* renamed from: u  reason: collision with root package name */
    public final A.Z f111u;

    public b0(w.q0 r7) {
            r6 = this;
            r6.<init>()
            r6.f91a = r7
            D.N r7 = w.N.f7390c
            r6.f92b = r7
            A.H r7 = A.H.f29h
            r6.f93c = r7
            F0.y r7 = new F0.y
            r0 = 0
            r1 = 0
            r3 = 7
            r7.<init>(r0, r1, r3)
            G.W r4 = G.W.f1429i
            G.j0 r7 = G.C0089d.J(r7, r4)
            r6.f95e = r7
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            G.j0 r5 = G.C0089d.J(r7, r4)
            r6.f100j = r5
            G.j0 r7 = G.C0089d.J(r7, r4)
            r6.f101k = r7
            r6.f102l = r1
            r6.f104n = r1
            G.j0 r7 = G.C0089d.J(r0, r4)
            r6.f105o = r7
            G.j0 r7 = G.C0089d.J(r0, r4)
            r6.f106p = r7
            r7 = -1
            r6.f107q = r7
            F0.y r7 = new F0.y
            r7.<init>(r0, r1, r3)
            r6.f108r = r7
            A.X r7 = new A.X
            r0 = 1
            r7.<init>(r6, r0)
            r6.f110t = r7
            A.Z r7 = new A.Z
            r0 = 0
            r7.<init>(r0, r6)
            r6.f111u = r7
            return
    }

    public static final long a(A.b0 r23, F0.y r24, long r25, boolean r27, boolean r28, A.C0021s r29, boolean r30) {
            r0 = r23
            r1 = r24
            r2 = r28
            r5 = 0
            w.Q r6 = r0.f94d
            if (r6 == 0) goto L30a
            w.p0 r6 = r6.d()
            if (r6 != 0) goto L13
            goto L30a
        L13:
            D.N r7 = r0.f92b
            long r8 = r1.f1290b
            int r10 = z0.C1002F.f8106c
            r10 = 32
            long r8 = r8 >> r10
            int r8 = (int) r8
            r7.a(r8)
            D.N r7 = r0.f92b
            long r11 = r1.f1290b
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r11 & r13
            int r3 = (int) r3
            r7.a(r3)
            long r3 = Y.f.e(r8, r3)
            r7 = r25
            int r7 = r6.b(r7, r5)
            if (r2 != 0) goto L3d
            if (r27 == 0) goto L40
        L3d:
            r16 = r6
            goto L46
        L40:
            r16 = r6
            long r5 = r3 >> r10
            int r5 = (int) r5
            goto L47
        L46:
            r5 = r7
        L47:
            if (r2 == 0) goto L50
            if (r27 == 0) goto L4c
            goto L50
        L4c:
            long r8 = r3 & r13
            int r8 = (int) r8
            goto L51
        L50:
            r8 = r7
        L51:
            A.V r9 = r0.f109s
            r6 = -1
            if (r27 != 0) goto L5e
            if (r9 == 0) goto L5e
            int r15 = r0.f107q
            if (r15 != r6) goto L5d
            goto L5e
        L5d:
            r6 = r15
        L5e:
            A.V r15 = new A.V
            r13 = r16
            z0.D r13 = r13.f7642a
            if (r27 == 0) goto L6f
            r22 = r6
            r21 = r9
            r19 = r11
            r9 = 0
            r12 = r5
            goto La1
        L6f:
            A.r r14 = new A.r
            A.q r1 = new A.q
            r19 = r11
            long r11 = r3 >> r10
            int r11 = (int) r11
            K0.f r12 = a.AbstractC0220a.F(r13, r11)
            r21 = r9
            r9 = 1
            r1.<init>(r12, r11, r9)
            A.q r11 = new A.q
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r3 & r17
            int r9 = (int) r9
            K0.f r10 = a.AbstractC0220a.F(r13, r9)
            r12 = r5
            r22 = r6
            r5 = 1
            r11.<init>(r10, r9, r5)
            boolean r3 = z0.C1002F.f(r3)
            r14.<init>(r1, r11, r3)
            r9 = r14
        La1:
            A.p r1 = new A.p
            r5 = r12
            r6 = r22
            r1.<init>(r5, r8, r6, r13)
            r15.<init>(r2, r9, r1)
            java.lang.Object r1 = r15.f65c
            java.lang.Object r3 = r15.f66d
            if (r9 == 0) goto Lcb
            if (r21 == 0) goto Lcb
            r4 = r21
            boolean r6 = r4.f64b
            if (r2 != r6) goto Lcb
            java.lang.Object r2 = r4.f66d
            A.p r2 = (A.C0019p) r2
            int r4 = r2.f176b
            if (r5 != r4) goto Lcb
            int r2 = r2.f177c
            if (r8 == r2) goto Lc7
            goto Lcb
        Lc7:
            r11 = r19
            goto L30c
        Lcb:
            r0.f109s = r15
            r0.f107q = r7
            r2 = r29
            int r2 = r2.f186a
            switch(r2) {
                case 0: goto L1fe;
                case 1: goto L1f6;
                case 2: goto L1ee;
                default: goto Ld6;
            }
        Ld6:
            r2 = r1
            A.r r2 = (A.r) r2
            if (r2 != 0) goto Le3
            A.t r1 = A.C0022t.f188c
            A.r r1 = i0.c.d(r15, r1)
            goto L21c
        Le3:
            r4 = r3
            A.p r4 = (A.C0019p) r4
            boolean r5 = r15.f64b
            A.q r6 = r2.f184b
            A.q r7 = r2.f183a
            if (r5 == 0) goto Lf6
            A.q r4 = i0.c.g(r15, r4, r7)
            r5 = r6
            r6 = r7
            r7 = r4
            goto Lfb
        Lf6:
            A.q r4 = i0.c.g(r15, r4, r6)
            r5 = r4
        Lfb:
            boolean r4 = D1.i.a(r4, r6)
            if (r4 == 0) goto L103
            goto L1ec
        L103:
            int r2 = r15.c()
            r4 = 1
            if (r2 == r4) goto L11b
            r2 = r15
            int r4 = r2.c()
            r6 = 3
            if (r4 != r6) goto L119
            int r4 = r7.f181b
            int r6 = r5.f181b
            if (r4 <= r6) goto L119
            goto L11c
        L119:
            r4 = 0
            goto L11d
        L11b:
            r2 = r15
        L11c:
            r4 = 1
        L11d:
            A.r r6 = new A.r
            r6.<init>(r7, r5, r4)
            A.q r4 = r6.f184b
            A.q r5 = r6.f183a
            A.p r3 = (A.C0019p) r3
            long r7 = r5.f182c
            long r9 = r4.f182c
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L137
            int r7 = r5.f181b
            int r8 = r4.f181b
            if (r7 != r8) goto L15a
            goto L15d
        L137:
            boolean r7 = r6.f185c
            if (r7 == 0) goto L13d
            r8 = r5
            goto L13e
        L13d:
            r8 = r4
        L13e:
            int r8 = r8.f181b
            if (r8 == 0) goto L143
            goto L15a
        L143:
            if (r7 == 0) goto L147
            r7 = r4
            goto L148
        L147:
            r7 = r5
        L148:
            java.lang.Object r8 = r3.f179e
            z0.D r8 = (z0.C1000D) r8
            z0.C r8 = r8.f8095a
            z0.f r8 = r8.f8085a
            java.lang.String r8 = r8.f8132a
            int r8 = r8.length()
            int r7 = r7.f181b
            if (r8 == r7) goto L15d
        L15a:
            r2 = r6
            goto L1ec
        L15d:
            java.lang.Object r7 = r3.f179e
            z0.D r7 = (z0.C1000D) r7
            z0.C r7 = r7.f8095a
            z0.f r7 = r7.f8085a
            java.lang.String r7 = r7.f8132a
            A.r r1 = (A.r) r1
            if (r1 == 0) goto L15a
            int r7 = r7.length()
            if (r7 != 0) goto L172
            goto L15a
        L172:
            java.lang.Object r7 = r3.f179e
            z0.D r7 = (z0.C1000D) r7
            z0.C r7 = r7.f8095a
            z0.f r7 = r7.f8085a
            java.lang.String r7 = r7.f8132a
            int r8 = r7.length()
            r10 = 2
            boolean r2 = r2.f64b
            int r11 = r3.f176b
            if (r11 != 0) goto L1a4
            r9 = 0
            int r1 = w.N.m(r7, r9)
            if (r2 == 0) goto L199
            A.q r1 = i0.c.i(r5, r3, r1)
            r12 = 1
            r13 = 0
            A.r r1 = A.r.a(r6, r1, r13, r12, r10)
            goto L1eb
        L199:
            r12 = 1
            r13 = 0
            A.q r1 = i0.c.i(r4, r3, r1)
            A.r r1 = A.r.a(r6, r13, r1, r9, r12)
            goto L1eb
        L1a4:
            r9 = 0
            r12 = 1
            r13 = 0
            if (r11 != r8) goto L1c1
            int r1 = w.N.p(r7, r8)
            if (r2 == 0) goto L1b8
            A.q r1 = i0.c.i(r5, r3, r1)
            A.r r1 = A.r.a(r6, r1, r13, r9, r10)
            goto L1eb
        L1b8:
            A.q r1 = i0.c.i(r4, r3, r1)
            A.r r1 = A.r.a(r6, r13, r1, r12, r12)
            goto L1eb
        L1c1:
            boolean r1 = r1.f185c
            if (r1 != r12) goto L1c7
            r1 = 1
            goto L1c8
        L1c7:
            r1 = 0
        L1c8:
            r12 = r2 ^ r1
            if (r12 == 0) goto L1d1
            int r7 = w.N.p(r7, r11)
            goto L1d5
        L1d1:
            int r7 = w.N.m(r7, r11)
        L1d5:
            if (r2 == 0) goto L1e1
            A.q r2 = i0.c.i(r5, r3, r7)
            r5 = 0
            A.r r1 = A.r.a(r6, r2, r5, r1, r10)
            goto L1eb
        L1e1:
            r5 = 0
            A.q r2 = i0.c.i(r4, r3, r7)
            r3 = 1
            A.r r1 = A.r.a(r6, r5, r2, r1, r3)
        L1eb:
            r2 = r1
        L1ec:
            r1 = r2
            goto L21c
        L1ee:
            r2 = r15
            A.t r1 = A.C0022t.f187b
            A.r r1 = i0.c.d(r2, r1)
            goto L21c
        L1f6:
            r2 = r15
            A.t r1 = A.C0022t.f188c
            A.r r1 = i0.c.d(r2, r1)
            goto L21c
        L1fe:
            r2 = r15
            A.r r1 = new A.r
            A.p r3 = (A.C0019p) r3
            int r4 = r3.f176b
            A.q r4 = r3.a(r4)
            int r5 = r3.f177c
            A.q r3 = r3.a(r5)
            int r2 = r2.c()
            r5 = 1
            if (r2 != r5) goto L218
            r2 = 1
            goto L219
        L218:
            r2 = 0
        L219:
            r1.<init>(r4, r3, r2)
        L21c:
            D.N r2 = r0.f92b
            A.q r3 = r1.f183a
            int r3 = r3.f181b
            r2.b(r3)
            D.N r2 = r0.f92b
            A.q r1 = r1.f184b
            int r1 = r1.f181b
            r2.b(r1)
            long r1 = Y.f.e(r3, r1)
            r3 = r19
            boolean r5 = z0.C1002F.a(r1, r3)
            if (r5 == 0) goto L23d
            r11 = r3
            goto L30c
        L23d:
            boolean r5 = z0.C1002F.f(r1)
            boolean r6 = z0.C1002F.f(r3)
            if (r5 == r6) goto L25f
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            r6 = 32
            long r6 = r1 >> r6
            int r6 = (int) r6
            long r5 = Y.f.e(r5, r6)
            boolean r5 = z0.C1002F.a(r5, r3)
            if (r5 == 0) goto L25f
            r5 = 1
            goto L260
        L25f:
            r5 = 0
        L260:
            boolean r6 = z0.C1002F.b(r1)
            if (r6 == 0) goto L270
            boolean r3 = z0.C1002F.b(r3)
            if (r3 == 0) goto L270
            r4 = r24
            r3 = 1
            goto L273
        L270:
            r4 = r24
            r3 = 0
        L273:
            z0.f r4 = r4.f1289a
            if (r30 == 0) goto L28c
            java.lang.String r6 = r4.f8132a
            int r6 = r6.length()
            if (r6 <= 0) goto L28c
            if (r5 != 0) goto L28c
            if (r3 != 0) goto L28c
            g0.a r3 = r0.f98h
            if (r3 == 0) goto L28c
            g0.b r3 = (g0.C0351b) r3
            r3.a()
        L28c:
            F0.y r3 = c(r4, r1)
            D1.j r4 = r0.f93c
            r4.invoke(r3)
            if (r30 != 0) goto L2a0
            boolean r3 = z0.C1002F.b(r1)
            r4 = 1
            r3 = r3 ^ r4
            r0.p(r3)
        L2a0:
            w.Q r3 = r0.f94d
            if (r3 != 0) goto L2a5
            goto L2ae
        L2a5:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r30)
            G.j0 r3 = r3.f7420q
            r3.setValue(r4)
        L2ae:
            w.Q r3 = r0.f94d
            if (r3 != 0) goto L2b3
            goto L2cc
        L2b3:
            boolean r4 = z0.C1002F.b(r1)
            if (r4 != 0) goto L2c2
            r4 = 1
            boolean r5 = a.AbstractC0220a.I(r0, r4)
            if (r5 == 0) goto L2c2
            r4 = 1
            goto L2c3
        L2c2:
            r4 = 0
        L2c3:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            G.j0 r3 = r3.f7416m
            r3.setValue(r4)
        L2cc:
            w.Q r3 = r0.f94d
            if (r3 != 0) goto L2d2
            r4 = 0
            goto L2ec
        L2d2:
            boolean r4 = z0.C1002F.b(r1)
            if (r4 != 0) goto L2e1
            r4 = 0
            boolean r5 = a.AbstractC0220a.I(r0, r4)
            if (r5 == 0) goto L2e2
            r5 = 1
            goto L2e3
        L2e1:
            r4 = 0
        L2e2:
            r5 = r4
        L2e3:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            G.j0 r3 = r3.f7417n
            r3.setValue(r5)
        L2ec:
            w.Q r3 = r0.f94d
            if (r3 != 0) goto L2f1
            goto L308
        L2f1:
            boolean r5 = z0.C1002F.b(r1)
            if (r5 == 0) goto L2ff
            r5 = 1
            boolean r0 = a.AbstractC0220a.I(r0, r5)
            if (r0 == 0) goto L2ff
            r4 = r5
        L2ff:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            G.j0 r3 = r3.f7418o
            r3.setValue(r0)
        L308:
            r11 = r1
            goto L30c
        L30a:
            long r11 = z0.C1002F.f8105b
        L30c:
            return r11
    }

    public static F0.y c(z0.C1011f r2, long r3) {
            F0.y r0 = new F0.y
            r1 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public final void b(boolean r4) {
            r3 = this;
            F0.y r0 = r3.j()
            long r0 = r0.f1290b
            boolean r0 = z0.C1002F.b(r0)
            if (r0 == 0) goto Ld
            return
        Ld:
            r0.j0 r0 = r3.f96f
            if (r0 == 0) goto L1e
            F0.y r1 = r3.j()
            z0.f r1 = i0.c.x(r1)
            r0.h r0 = (r0.C0822h) r0
            r0.a(r1)
        L1e:
            if (r4 != 0) goto L21
            return
        L21:
            F0.y r4 = r3.j()
            long r0 = r4.f1290b
            int r4 = z0.C1002F.d(r0)
            F0.y r0 = r3.j()
            z0.f r0 = r0.f1289a
            long r1 = Y.f.e(r4, r4)
            F0.y r4 = c(r0, r1)
            D1.j r0 = r3.f93c
            r0.invoke(r4)
            w.G r4 = w.EnumC0936G.f7374d
            r3.n(r4)
            return
    }

    public final void d() {
            r3 = this;
            F0.y r0 = r3.j()
            long r0 = r0.f1290b
            boolean r0 = z0.C1002F.b(r0)
            if (r0 == 0) goto Ld
            return
        Ld:
            r0.j0 r0 = r3.f96f
            if (r0 == 0) goto L1e
            F0.y r1 = r3.j()
            z0.f r1 = i0.c.x(r1)
            r0.h r0 = (r0.C0822h) r0
            r0.a(r1)
        L1e:
            F0.y r0 = r3.j()
            F0.y r1 = r3.j()
            z0.f r1 = r1.f1289a
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            z0.f r0 = i0.c.z(r0, r1)
            F0.y r1 = r3.j()
            F0.y r2 = r3.j()
            z0.f r2 = r2.f1289a
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            z0.f r1 = i0.c.y(r1, r2)
            z0.c r2 = new z0.c
            r2.<init>(r0)
            r2.b(r1)
            z0.f r0 = r2.c()
            F0.y r1 = r3.j()
            long r1 = r1.f1290b
            int r1 = z0.C1002F.e(r1)
            long r1 = Y.f.e(r1, r1)
            F0.y r0 = c(r0, r1)
            D1.j r1 = r3.f93c
            r1.invoke(r0)
            w.G r0 = w.EnumC0936G.f7374d
            r3.n(r0)
            w.q0 r0 = r3.f91a
            r1 = 1
            r0.f7669f = r1
            return
    }

    public final void e(Y.c r7) {
            r6 = this;
            F0.y r0 = r6.j()
            long r0 = r0.f1290b
            boolean r0 = z0.C1002F.b(r0)
            if (r0 != 0) goto L44
            w.Q r0 = r6.f94d
            r1 = 0
            if (r0 == 0) goto L16
            w.p0 r0 = r0.d()
            goto L17
        L16:
            r0 = r1
        L17:
            if (r7 == 0) goto L28
            if (r0 == 0) goto L28
            D.N r2 = r6.f92b
            r3 = 1
            long r4 = r7.f3093a
            int r0 = r0.b(r4, r3)
            r2.b(r0)
            goto L32
        L28:
            F0.y r0 = r6.j()
            long r2 = r0.f1290b
            int r0 = z0.C1002F.d(r2)
        L32:
            F0.y r2 = r6.j()
            long r3 = Y.f.e(r0, r0)
            r0 = 5
            F0.y r0 = F0.y.a(r2, r1, r3, r0)
            D1.j r1 = r6.f93c
            r1.invoke(r0)
        L44:
            if (r7 == 0) goto L57
            F0.y r7 = r6.j()
            z0.f r7 = r7.f1289a
            java.lang.String r7 = r7.f8132a
            int r7 = r7.length()
            if (r7 <= 0) goto L57
            w.G r7 = w.EnumC0936G.f7376f
            goto L59
        L57:
            w.G r7 = w.EnumC0936G.f7374d
        L59:
            r6.n(r7)
            r7 = 0
            r6.p(r7)
            return
    }

    public final void f(boolean r3) {
            r2 = this;
            w.Q r0 = r2.f94d
            if (r0 == 0) goto L13
            boolean r0 = r0.b()
            if (r0 != 0) goto L13
            X.p r0 = r2.f99i
            if (r0 == 0) goto L13
            X.i r1 = X.i.f3056i
            r0.a(r1)
        L13:
            F0.y r0 = r2.j()
            r2.f108r = r0
            r2.p(r3)
            w.G r3 = w.EnumC0936G.f7375e
            r2.n(r3)
            return
    }

    public final Y.c g() {
            r1 = this;
            G.j0 r0 = r1.f106p
            java.lang.Object r0 = r0.getValue()
            Y.c r0 = (Y.c) r0
            return r0
    }

    public final boolean h() {
            r1 = this;
            G.j0 r0 = r1.f101k
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final long i(boolean r13) {
            r12 = this;
            r0 = 1
            w.Q r1 = r12.f94d
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            if (r1 == 0) goto Lcf
            w.p0 r1 = r1.d()
            if (r1 == 0) goto Lcf
            z0.D r1 = r1.f7642a
            w.Q r4 = r12.f94d
            if (r4 == 0) goto L1b
            w.Y r4 = r4.f7404a
            z0.f r4 = r4.f7468a
            goto L1c
        L1b:
            r4 = 0
        L1c:
            if (r4 != 0) goto L1f
            return r2
        L1f:
            z0.C r5 = r1.f8095a
            z0.f r5 = r5.f8085a
            java.lang.String r5 = r5.f8132a
            java.lang.String r4 = r4.f8132a
            boolean r4 = D1.i.a(r4, r5)
            if (r4 != 0) goto L2e
            return r2
        L2e:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = 32
            F0.y r7 = r12.j()
            if (r13 == 0) goto L42
            long r7 = r7.f1290b
            int r9 = z0.C1002F.f8106c
            long r7 = r7 >> r6
        L40:
            int r7 = (int) r7
            goto L48
        L42:
            long r7 = r7.f1290b
            int r9 = z0.C1002F.f8106c
            long r7 = r7 & r4
            goto L40
        L48:
            D.N r8 = r12.f92b
            r8.a(r7)
            F0.y r8 = r12.j()
            long r8 = r8.f1290b
            boolean r8 = z0.C1002F.f(r8)
            int r9 = r1.e(r7)
            z0.m r10 = r1.f8096b
            int r11 = r10.f8158f
            if (r9 < r11) goto L63
            goto Lcf
        L63:
            r2 = 0
            if (r13 == 0) goto L68
            if (r8 == 0) goto L6c
        L68:
            if (r13 != 0) goto L6e
            if (r8 == 0) goto L6e
        L6c:
            r13 = r7
            goto L74
        L6e:
            int r13 = r7 + (-1)
            int r13 = java.lang.Math.max(r13, r2)
        L74:
            K0.f r13 = r1.a(r13)
            K0.f r3 = r1.i(r7)
            if (r13 != r3) goto L7f
            goto L80
        L7f:
            r0 = r2
        L80:
            r10.j(r7)
            A0.t r13 = r10.f8153a
            java.lang.Object r13 = r13.f278b
            z0.f r13 = (z0.C1011f) r13
            java.lang.String r13 = r13.f8132a
            int r13 = r13.length()
            java.util.ArrayList r3 = r10.f8160h
            if (r7 != r13) goto L98
            int r13 = s1.m.G(r3)
            goto L9c
        L98:
            int r13 = Y.h.p(r7, r3)
        L9c:
            java.lang.Object r13 = r3.get(r13)
            z0.o r13 = (z0.o) r13
            z0.a r3 = r13.f8163a
            int r13 = r13.b(r7)
            A0.H r3 = r3.f8117d
            if (r0 == 0) goto Lb1
            float r13 = r3.h(r13, r2)
            goto Lb5
        Lb1:
            float r13 = r3.i(r13, r2)
        Lb5:
            long r0 = r1.f8097c
            long r2 = r0 >> r6
            int r2 = (int) r2
            float r2 = (float) r2
            r3 = 0
            float r13 = a.AbstractC0220a.t(r13, r3, r2)
            float r2 = r10.b(r9)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = a.AbstractC0220a.t(r2, r3, r0)
            long r2 = Y.d.z(r13, r0)
        Lcf:
            return r2
    }

    public final F0.y j() {
            r1 = this;
            G.j0 r0 = r1.f95e
            java.lang.Object r0 = r0.getValue()
            F0.y r0 = (F0.y) r0
            return r0
    }

    public final void k() {
            r3 = this;
            r0.T0 r0 = r3.f97g
            if (r0 == 0) goto La
            r1 = r0
            r0.Y r1 = (r0.Y) r1
            int r1 = r1.f6727d
            goto Lb
        La:
            r1 = 0
        Lb:
            r2 = 1
            if (r1 != r2) goto L1f
            if (r0 == 0) goto L1f
            r0.Y r0 = (r0.Y) r0
            r1 = 2
            r0.f6727d = r1
            android.view.ActionMode r1 = r0.f6725b
            if (r1 == 0) goto L1c
            r1.finish()
        L1c:
            r1 = 0
            r0.f6725b = r1
        L1f:
            return
    }

    public final void l() {
            r47 = this;
            r0 = r47
            r1 = 2
            r2 = 1
            r0.j0 r3 = r0.f96f
            if (r3 == 0) goto L315
            r0.h r3 = (r0.C0822h) r3
            android.content.ClipboardManager r3 = r3.f6795a
            android.content.ClipData r3 = r3.getPrimaryClip()
            r4 = 0
            if (r3 == 0) goto L2a9
            int r5 = r3.getItemCount()
            if (r5 <= 0) goto L2a9
            r5 = 0
            android.content.ClipData$Item r3 = r3.getItemAt(r5)
            if (r3 == 0) goto L25
            java.lang.CharSequence r3 = r3.getText()
            goto L26
        L25:
            r3 = r4
        L26:
            if (r3 != 0) goto L2a
            goto L2aa
        L2a:
            boolean r6 = r3 instanceof android.text.Spanned
            r7 = 6
            if (r6 != 0) goto L3b
            z0.f r1 = new z0.f
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r4, r7)
            r4 = r1
            goto L2aa
        L3b:
            r6 = r3
            android.text.Spanned r6 = (android.text.Spanned) r6
            int r8 = r3.length()
            java.lang.Class<android.text.Annotation> r9 = android.text.Annotation.class
            java.lang.Object[] r8 = r6.getSpans(r5, r8, r9)
            android.text.Annotation[] r8 = (android.text.Annotation[]) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r10 = "<this>"
            D1.i.e(r8, r10)
            int r10 = r8.length
            int r10 = r10 - r2
            r11 = 4
            if (r10 < 0) goto L29f
            r12 = r5
        L5a:
            r13 = r8[r12]
            java.lang.String r14 = r13.getKey()
            java.lang.String r15 = "androidx.compose.text.SpanStyle"
            boolean r14 = D1.i.a(r14, r15)
            if (r14 != 0) goto L6d
            r13 = r5
            r40 = r6
            goto L292
        L6d:
            int r14 = r6.getSpanStart(r13)
            int r15 = r6.getSpanEnd(r13)
            java.lang.String r13 = r13.getValue()
            android.os.Parcel r4 = android.os.Parcel.obtain()
            byte[] r13 = android.util.Base64.decode(r13, r5)
            int r7 = r13.length
            r4.unmarshall(r13, r5, r7)
            r4.setDataPosition(r5)
            long r16 = Z.C0218t.f3288g
            long r18 = L0.m.f1922c
            r21 = r16
            r35 = r21
            r23 = r18
            r30 = r23
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r32 = 0
            r33 = 0
            r37 = 0
            r38 = 0
        La4:
            int r7 = r4.dataAvail()
            if (r7 <= r2) goto Lbf
            byte r7 = r4.readByte()
            r13 = 8
            if (r7 != r2) goto Lc4
            int r7 = r4.dataAvail()
            if (r7 < r13) goto Lbf
            long r21 = r4.readLong()
            int r7 = Z.C0218t.f3289h
            goto La4
        Lbf:
            r13 = r5
            r40 = r6
            goto L27c
        Lc4:
            r16 = 8589934592(0x200000000, double:4.243991582E-314)
            r18 = 4294967296(0x100000000, double:2.121995791E-314)
            r40 = r6
            r5 = 0
            r13 = 5
            if (r7 != r1) goto L107
            int r7 = r4.dataAvail()
            if (r7 < r13) goto L104
            byte r7 = r4.readByte()
            if (r7 != r2) goto Le4
            r1 = r18
            goto Lea
        Le4:
            if (r7 != r1) goto Le9
            r1 = r16
            goto Lea
        Le9:
            r1 = r5
        Lea:
            boolean r5 = L0.n.a(r1, r5)
            if (r5 == 0) goto Lf5
            long r1 = L0.m.f1922c
        Lf2:
            r23 = r1
            goto Lfe
        Lf5:
            float r5 = r4.readFloat()
            long r1 = F1.a.V(r5, r1)
            goto Lf2
        Lfe:
            r6 = r40
            r1 = 2
            r2 = 1
        L102:
            r5 = 0
            goto La4
        L104:
            r13 = 0
            goto L27c
        L107:
            r1 = 3
            if (r7 != r1) goto L11c
            int r1 = r4.dataAvail()
            if (r1 < r11) goto L104
            E0.l r1 = new E0.l
            int r2 = r4.readInt()
            r1.<init>(r2)
            r25 = r1
            goto Lfe
        L11c:
            if (r7 != r11) goto L13b
            int r1 = r4.dataAvail()
            r2 = 1
            if (r1 < r2) goto L104
            byte r1 = r4.readByte()
            if (r1 != 0) goto L12d
        L12b:
            r1 = 0
            goto L130
        L12d:
            if (r1 != r2) goto L12b
            r1 = r2
        L130:
            E0.j r5 = new E0.j
            r5.<init>(r1)
            r26 = r5
            r6 = r40
            r1 = 2
            goto L102
        L13b:
            r2 = 1
            if (r7 != r13) goto L15f
            int r5 = r4.dataAvail()
            if (r5 < r2) goto L104
            byte r5 = r4.readByte()
            if (r5 != 0) goto L14c
        L14a:
            r1 = 0
            goto L157
        L14c:
            if (r5 != r2) goto L150
            r1 = 1
            goto L157
        L150:
            if (r5 != r1) goto L153
            goto L157
        L153:
            r1 = 2
            if (r5 != r1) goto L14a
            r1 = 2
        L157:
            E0.k r2 = new E0.k
            r2.<init>(r1)
            r27 = r2
            goto Lfe
        L15f:
            r1 = 6
            if (r7 != r1) goto L167
            java.lang.String r29 = r4.readString()
            goto Lfe
        L167:
            r2 = 7
            if (r7 != r2) goto L196
            int r2 = r4.dataAvail()
            if (r2 < r13) goto L104
            byte r2 = r4.readByte()
            r7 = 1
            if (r2 != r7) goto L17a
            r1 = r18
            goto L181
        L17a:
            r7 = 2
            if (r2 != r7) goto L180
            r1 = r16
            goto L181
        L180:
            r1 = r5
        L181:
            boolean r5 = L0.n.a(r1, r5)
            if (r5 == 0) goto L18d
            long r1 = L0.m.f1922c
        L189:
            r30 = r1
            goto Lfe
        L18d:
            float r5 = r4.readFloat()
            long r1 = F1.a.V(r5, r1)
            goto L189
        L196:
            r1 = 8
            if (r7 != r1) goto L1ad
            int r1 = r4.dataAvail()
            if (r1 < r11) goto L104
            float r1 = r4.readFloat()
            K0.a r2 = new K0.a
            r2.<init>(r1)
            r32 = r2
            goto Lfe
        L1ad:
            r1 = 9
            if (r7 != r1) goto L1ca
            int r1 = r4.dataAvail()
            r2 = 8
            if (r1 < r2) goto L104
            K0.l r1 = new K0.l
            float r2 = r4.readFloat()
            float r5 = r4.readFloat()
            r1.<init>(r2, r5)
            r33 = r1
            goto Lfe
        L1ca:
            r1 = 10
            if (r7 != r1) goto L1de
            int r1 = r4.dataAvail()
            r2 = 8
            if (r1 < r2) goto L104
            long r35 = r4.readLong()
            int r1 = Z.C0218t.f3289h
            goto Lfe
        L1de:
            r1 = 11
            if (r7 != r1) goto L251
            int r1 = r4.dataAvail()
            if (r1 < r11) goto L104
            int r1 = r4.readInt()
            r2 = 2
            r5 = r1 & 2
            if (r5 == 0) goto L1f4
            r5 = 1
        L1f2:
            r6 = 1
            goto L1f6
        L1f4:
            r5 = 0
            goto L1f2
        L1f6:
            r1 = r1 & r6
            if (r1 == 0) goto L1fb
            r1 = 1
            goto L1fc
        L1fb:
            r1 = 0
        L1fc:
            K0.h r6 = K0.h.f1832d
            K0.h r7 = K0.h.f1831c
            if (r5 == 0) goto L23b
            if (r1 == 0) goto L23b
            K0.h[] r1 = new K0.h[]{r6, r7}
            java.util.List r1 = s1.m.H(r1)
            r13 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r13)
            int r6 = r1.size()
            r7 = r13
        L216:
            if (r7 >= r6) goto L22f
            java.lang.Object r16 = r1.get(r7)
            r2 = r16
            K0.h r2 = (K0.h) r2
            int r5 = r5.intValue()
            int r2 = r2.f1833a
            r2 = r2 | r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r2 = 1
            int r7 = r7 + r2
            r2 = 2
            goto L216
        L22f:
            int r1 = r5.intValue()
            K0.h r2 = new K0.h
            r2.<init>(r1)
            r37 = r2
            goto L24a
        L23b:
            r13 = 0
            if (r5 == 0) goto L241
            r37 = r6
            goto L24a
        L241:
            if (r1 == 0) goto L246
            r37 = r7
            goto L24a
        L246:
            K0.h r1 = K0.h.f1830b
            r37 = r1
        L24a:
            r5 = r13
            r6 = r40
            r1 = 2
            r2 = 1
            goto La4
        L251:
            r13 = 0
            r1 = 12
            if (r7 != r1) goto L24a
            int r1 = r4.dataAvail()
            r2 = 20
            if (r1 < r2) goto L27c
            Z.N r38 = new Z.N
            long r42 = r4.readLong()
            int r1 = Z.C0218t.f3289h
            float r1 = r4.readFloat()
            float r2 = r4.readFloat()
            long r44 = Y.d.z(r1, r2)
            float r46 = r4.readFloat()
            r41 = r38
            r41.<init>(r42, r44, r46)
            goto L24a
        L27c:
            z0.z r1 = new z0.z
            r20 = r1
            r28 = 0
            r34 = 0
            r39 = 49152(0xc000, float:6.8877E-41)
            r20.<init>(r21, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37, r38, r39)
            z0.d r2 = new z0.d
            r2.<init>(r14, r15, r1)
            r9.add(r2)
        L292:
            if (r12 == r10) goto L29f
            r1 = 1
            int r12 = r12 + r1
            r2 = r1
            r5 = r13
            r6 = r40
            r1 = 2
            r4 = 0
            r7 = 6
            goto L5a
        L29f:
            z0.f r4 = new z0.f
            java.lang.String r1 = r3.toString()
            r4.<init>(r1, r9, r11)
            goto L2aa
        L2a9:
            r4 = 0
        L2aa:
            if (r4 != 0) goto L2ad
            goto L315
        L2ad:
            F0.y r1 = r47.j()
            F0.y r2 = r47.j()
            z0.f r2 = r2.f1289a
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            z0.f r1 = i0.c.z(r1, r2)
            z0.c r2 = new z0.c
            r2.<init>(r1)
            r2.b(r4)
            z0.f r1 = r2.c()
            F0.y r2 = r47.j()
            F0.y r3 = r47.j()
            z0.f r3 = r3.f1289a
            java.lang.String r3 = r3.f8132a
            int r3 = r3.length()
            z0.f r2 = i0.c.y(r2, r3)
            z0.c r3 = new z0.c
            r3.<init>(r1)
            r3.b(r2)
            z0.f r1 = r3.c()
            F0.y r2 = r47.j()
            long r2 = r2.f1290b
            int r2 = z0.C1002F.e(r2)
            java.lang.String r3 = r4.f8132a
            int r3 = r3.length()
            int r3 = r3 + r2
            long r2 = Y.f.e(r3, r3)
            F0.y r1 = c(r1, r2)
            D1.j r2 = r0.f93c
            r2.invoke(r1)
            w.G r1 = w.EnumC0936G.f7374d
            r0.n(r1)
            w.q0 r1 = r0.f91a
            r2 = 1
            r1.f7669f = r2
        L315:
            return
    }

    public final void m() {
            r5 = this;
            F0.y r0 = r5.j()
            z0.f r0 = r0.f1289a
            F0.y r1 = r5.j()
            z0.f r1 = r1.f1289a
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            r2 = 0
            long r1 = Y.f.e(r2, r1)
            F0.y r0 = c(r0, r1)
            D1.j r1 = r5.f93c
            r1.invoke(r0)
            F0.y r1 = r5.f108r
            r2 = 0
            long r3 = r0.f1290b
            r0 = 5
            F0.y r0 = F0.y.a(r1, r2, r3, r0)
            r5.f108r = r0
            r0 = 1
            r5.f(r0)
            return
    }

    public final void n(w.EnumC0936G r3) {
            r2 = this;
            w.Q r0 = r2.f94d
            if (r0 == 0) goto L12
            w.G r1 = r0.a()
            if (r1 != r3) goto Lb
            r0 = 0
        Lb:
            if (r0 == 0) goto L12
            G.j0 r0 = r0.f7414k
            r0.setValue(r3)
        L12:
            return
    }

    public final void o() {
            r16 = this;
            r0 = r16
            boolean r1 = r16.h()
            if (r1 == 0) goto L1b5
            w.Q r1 = r0.f94d
            if (r1 == 0) goto L1c
            G.j0 r1 = r1.f7420q
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L1c
            goto L1b5
        L1c:
            F0.y r1 = r16.j()
            long r1 = r1.f1290b
            boolean r1 = z0.C1002F.b(r1)
            r2 = 0
            if (r1 != 0) goto L30
            A.a0 r1 = new A.a0
            r3 = 0
            r1.<init>(r0, r3)
            goto L31
        L30:
            r1 = r2
        L31:
            F0.y r3 = r16.j()
            long r3 = r3.f1290b
            boolean r3 = z0.C1002F.b(r3)
            G.j0 r4 = r0.f100j
            if (r3 != 0) goto L52
            java.lang.Object r3 = r4.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L52
            A.a0 r3 = new A.a0
            r5 = 1
            r3.<init>(r0, r5)
            goto L53
        L52:
            r3 = r2
        L53:
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L80
            r0.j0 r4 = r0.f96f
            if (r4 == 0) goto L80
            r0.h r4 = (r0.C0822h) r4
            android.content.ClipboardManager r4 = r4.f6795a
            android.content.ClipDescription r4 = r4.getPrimaryClipDescription()
            if (r4 == 0) goto L76
            java.lang.String r7 = "text/*"
            boolean r4 = r4.hasMimeType(r7)
            goto L77
        L76:
            r4 = r5
        L77:
            if (r4 != r6) goto L80
            A.a0 r4 = new A.a0
            r7 = 2
            r4.<init>(r0, r7)
            goto L81
        L80:
            r4 = r2
        L81:
            F0.y r7 = r16.j()
            long r7 = r7.f1290b
            int r7 = z0.C1002F.c(r7)
            F0.y r8 = r16.j()
            z0.f r8 = r8.f1289a
            java.lang.String r8 = r8.f8132a
            int r8 = r8.length()
            if (r7 == r8) goto La0
            A.a0 r7 = new A.a0
            r8 = 3
            r7.<init>(r0, r8)
            goto La1
        La0:
            r7 = r2
        La1:
            r0.T0 r8 = r0.f97g
            if (r8 == 0) goto L1b5
            w.Q r9 = r0.f94d
            if (r9 == 0) goto L18a
            boolean r10 = r9.f7419p
            if (r10 != 0) goto Lae
            r2 = r9
        Lae:
            if (r2 == 0) goto L18a
            D.N r9 = r0.f92b
            F0.y r10 = r16.j()
            long r10 = r10.f1290b
            r12 = 32
            long r10 = r10 >> r12
            int r10 = (int) r10
            r9.a(r10)
            D.N r9 = r0.f92b
            F0.y r11 = r16.j()
            long r11 = r11.f1290b
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r13
            int r11 = (int) r11
            r9.a(r11)
            w.Q r9 = r0.f94d
            r12 = 0
            if (r9 == 0) goto Le6
            o0.p r9 = r9.c()
            if (r9 == 0) goto Le6
            long r14 = r0.i(r6)
            long r14 = r9.M(r14)
            goto Le7
        Le6:
            r14 = r12
        Le7:
            w.Q r9 = r0.f94d
            if (r9 == 0) goto Lf9
            o0.p r9 = r9.c()
            if (r9 == 0) goto Lf9
            long r12 = r0.i(r5)
            long r12 = r9.M(r12)
        Lf9:
            w.Q r5 = r0.f94d
            r9 = 0
            if (r5 == 0) goto L123
            o0.p r5 = r5.c()
            if (r5 == 0) goto L123
            w.p0 r6 = r2.d()
            if (r6 == 0) goto L114
            z0.D r6 = r6.f7642a
            Y.e r6 = r6.c(r10)
            float r6 = r6.f3098b
            r10 = r7
            goto L116
        L114:
            r10 = r7
            r6 = r9
        L116:
            long r6 = Y.d.z(r9, r6)
            long r5 = r5.M(r6)
            float r5 = Y.c.e(r5)
            goto L125
        L123:
            r10 = r7
            r5 = r9
        L125:
            w.Q r6 = r0.f94d
            if (r6 == 0) goto L14e
            o0.p r6 = r6.c()
            if (r6 == 0) goto L14e
            w.p0 r7 = r2.d()
            if (r7 == 0) goto L13f
            z0.D r7 = r7.f7642a
            Y.e r7 = r7.c(r11)
            float r7 = r7.f3098b
        L13d:
            r11 = r10
            goto L141
        L13f:
            r7 = r9
            goto L13d
        L141:
            long r9 = Y.d.z(r9, r7)
            long r6 = r6.M(r9)
            float r9 = Y.c.e(r6)
            goto L14f
        L14e:
            r11 = r10
        L14f:
            float r6 = Y.c.d(r14)
            float r7 = Y.c.d(r12)
            float r6 = java.lang.Math.min(r6, r7)
            float r7 = Y.c.d(r14)
            float r10 = Y.c.d(r12)
            float r7 = java.lang.Math.max(r7, r10)
            float r5 = java.lang.Math.min(r5, r9)
            float r9 = Y.c.e(r14)
            float r10 = Y.c.e(r12)
            float r9 = java.lang.Math.max(r9, r10)
            r10 = 25
            float r10 = (float) r10
            w.Y r2 = r2.f7404a
            L0.b r2 = r2.f7474g
            float r2 = r2.b()
            float r2 = r2 * r10
            float r2 = r2 + r9
            Y.e r9 = new Y.e
            r9.<init>(r6, r5, r7, r2)
            goto L18d
        L18a:
            r11 = r7
            Y.e r9 = Y.e.f3096e
        L18d:
            r0.Y r8 = (r0.Y) r8
            t0.b r2 = r8.f6726c
            r2.f7292b = r9
            r2.f7293c = r1
            r2.f7295e = r3
            r2.f7294d = r4
            r2.f7296f = r11
            android.view.ActionMode r1 = r8.f6725b
            if (r1 != 0) goto L1b2
            r3 = 1
            r8.f6727d = r3
            r0.U0 r1 = r0.U0.f6713a
            t0.a r4 = new t0.a
            r4.<init>(r2)
            r0.w r2 = r8.f6724a
            android.view.ActionMode r1 = r1.b(r2, r4, r3)
            r8.f6725b = r1
            goto L1b5
        L1b2:
            r1.invalidate()
        L1b5:
            return
    }

    public final void p(boolean r3) {
            r2 = this;
            w.Q r0 = r2.f94d
            if (r0 != 0) goto L5
            goto Le
        L5:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            G.j0 r0 = r0.f7415l
            r0.setValue(r1)
        Le:
            if (r3 == 0) goto L14
            r2.o()
            goto L17
        L14:
            r2.k()
        L17:
            return
    }
}
