package z;
/* renamed from: z.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0993h extends S.p implements q0.InterfaceC0770w, q0.InterfaceC0763o, q0.m0 {

    /* renamed from: A  reason: collision with root package name */
    public A.Z f8047A;
    public kotlin.jvm.functions.Function1 B;

    /* renamed from: C  reason: collision with root package name */
    public java.util.Map f8048C;

    /* renamed from: D  reason: collision with root package name */
    public z.C0989d f8049D;

    /* renamed from: E  reason: collision with root package name */
    public z.C0992g f8050E;

    /* renamed from: F  reason: collision with root package name */
    public z.C0991f f8051F;

    /* renamed from: q  reason: collision with root package name */
    public z0.C1011f f8052q;

    /* renamed from: r  reason: collision with root package name */
    public z0.C1003G f8053r;

    /* renamed from: s  reason: collision with root package name */
    public E0.e f8054s;

    /* renamed from: t  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f8055t;

    /* renamed from: u  reason: collision with root package name */
    public int f8056u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f8057v;

    /* renamed from: w  reason: collision with root package name */
    public int f8058w;

    /* renamed from: x  reason: collision with root package name */
    public int f8059x;

    /* renamed from: y  reason: collision with root package name */
    public java.util.List f8060y;

    /* renamed from: z  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f8061z;

    @Override // q0.m0
    public final void C(x0.i r7) {
            r6 = this;
            z.g r0 = r6.f8050E
            if (r0 != 0) goto Lc
            z.g r0 = new z.g
            r1 = 0
            r0.<init>(r6, r1)
            r6.f8050E = r0
        Lc:
            z0.f r1 = r6.f8052q
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.p.f7879u
            java.util.List r1 = Y.f.v(r1)
            r7.c(r2, r1)
            z.f r1 = r6.f8051F
            if (r1 == 0) goto L39
            z0.f r2 = r1.f8042b
            x0.s r3 = x0.p.f7880v
            J1.d[] r4 = x0.r.f7886a
            r5 = 14
            r5 = r4[r5]
            r3.a(r7, r2)
            boolean r1 = r1.f8043c
            x0.s r2 = x0.p.f7881w
            r3 = 15
            r3 = r4[r3]
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.a(r7, r1)
        L39:
            z.g r1 = new z.g
            r2 = 1
            r1.<init>(r6, r2)
            x0.s r2 = x0.h.f7808j
            x0.a r3 = new x0.a
            r4 = 0
            r3.<init>(r4, r1)
            r7.c(r2, r3)
            z.g r1 = new z.g
            r2 = 2
            r1.<init>(r6, r2)
            x0.s r2 = x0.h.f7809k
            x0.a r3 = new x0.a
            r3.<init>(r4, r1)
            r7.c(r2, r3)
            w.i r1 = new w.i
            r2 = 5
            r1.<init>(r2, r6)
            x0.s r2 = x0.h.f7810l
            x0.a r3 = new x0.a
            r3.<init>(r4, r1)
            r7.c(r2, r3)
            x0.r.c(r7, r0)
            return
    }

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.d r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            int r1 = r2.a(r3, r1)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.d r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            A0.t r1 = r2.d(r1)
            float r1 = r1.c()
            int r1 = w.N.k(r1)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.d r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            int r1 = r2.a(r3, r1)
            return r1
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r14) {
            r13 = this;
            boolean r0 = r13.f2873p
            if (r0 != 0) goto L5
            return
        L5:
            b0.b r0 = r14.f6130d
            F0.n r0 = r0.f3754e
            Z.p r0 = r0.h()
            z.d r1 = r13.x0(r14)
            z0.D r1 = r1.f8020n
            if (r1 == 0) goto L115
            long r2 = r1.f8097c
            r4 = 32
            long r5 = r2 >> r4
            int r5 = (int) r5
            float r5 = (float) r5
            z0.m r1 = r1.f8096b
            float r6 = r1.f8156d
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r8 = 0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 1
            if (r5 >= 0) goto L2d
            goto L3e
        L2d:
            boolean r5 = r1.f8155c
            if (r5 != 0) goto L3e
            long r10 = r2 & r6
            int r5 = (int) r10
            float r5 = (float) r5
            float r10 = r1.f8157e
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 >= 0) goto L3c
            goto L3e
        L3c:
            r5 = r8
            goto L3f
        L3e:
            r5 = r9
        L3f:
            if (r5 == 0) goto L4c
            int r5 = r13.f8056u
            r10 = 3
            boolean r5 = i0.c.p(r5, r10)
            if (r5 != 0) goto L4c
            r10 = r9
            goto L4d
        L4c:
            r10 = r8
        L4d:
            if (r10 == 0) goto L66
            long r4 = r2 >> r4
            int r4 = (int) r4
            float r4 = (float) r4
            long r2 = r2 & r6
            int r2 = (int) r2
            float r2 = (float) r2
            r5 = 0
            long r2 = Y.d.E(r4, r2)
            Y.e r2 = Y.f.d(r5, r2)
            r0.h()
            Z.InterfaceC0215p.l(r0, r2)
        L66:
            z0.G r2 = r13.f8053r     // Catch: java.lang.Throwable -> L80
            z0.z r2 = r2.f8109a     // Catch: java.lang.Throwable -> L80
            K0.h r3 = r2.f8265m     // Catch: java.lang.Throwable -> L80
            if (r3 != 0) goto L70
            K0.h r3 = K0.h.f1830b     // Catch: java.lang.Throwable -> L80
        L70:
            r6 = r3
            Z.N r3 = r2.f8266n     // Catch: java.lang.Throwable -> L80
            if (r3 != 0) goto L77
            Z.N r3 = Z.N.f3230d     // Catch: java.lang.Throwable -> L80
        L77:
            r5 = r3
            b0.c r3 = r2.f8267o     // Catch: java.lang.Throwable -> L80
            if (r3 != 0) goto L7e
            b0.f r3 = b0.C0277f.f3758b     // Catch: java.lang.Throwable -> L80
        L7e:
            r7 = r3
            goto L83
        L80:
            r14 = move-exception
            goto L10f
        L83:
            K0.k r2 = r2.f8253a     // Catch: java.lang.Throwable -> L80
            Z.J r3 = r2.c()     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L9a
            z0.G r2 = r13.f8053r     // Catch: java.lang.Throwable -> L80
            z0.z r2 = r2.f8109a     // Catch: java.lang.Throwable -> L80
            K0.k r2 = r2.f8253a     // Catch: java.lang.Throwable -> L80
            float r4 = r2.a()     // Catch: java.lang.Throwable -> L80
            r2 = r0
            z0.C1018m.h(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L80
            goto Lc5
        L9a:
            A.Z r2 = r13.f8047A     // Catch: java.lang.Throwable -> L80
            if (r2 == 0) goto La3
            long r2 = r2.u()     // Catch: java.lang.Throwable -> L80
            goto La5
        La3:
            long r2 = Z.C0218t.f3288g     // Catch: java.lang.Throwable -> L80
        La5:
            r11 = 16
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 == 0) goto Lad
        Lab:
            r3 = r2
            goto Lc1
        Lad:
            z0.G r2 = r13.f8053r     // Catch: java.lang.Throwable -> L80
            long r2 = r2.b()     // Catch: java.lang.Throwable -> L80
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 == 0) goto Lbe
            z0.G r2 = r13.f8053r     // Catch: java.lang.Throwable -> L80
            long r2 = r2.b()     // Catch: java.lang.Throwable -> L80
            goto Lab
        Lbe:
            long r2 = Z.C0218t.f3283b     // Catch: java.lang.Throwable -> L80
            goto Lab
        Lc1:
            r2 = r0
            z0.C1018m.g(r1, r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L80
        Lc5:
            if (r10 == 0) goto Lca
            r0.b()
        Lca:
            z.f r0 = r13.f8051F
            if (r0 == 0) goto Ld3
            boolean r0 = r0.f8043c
            if (r0 != r9) goto Ld3
            goto L100
        Ld3:
            z0.f r0 = r13.f8052q
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            java.util.List r0 = r0.f8135d
            if (r0 == 0) goto L100
            int r2 = r0.size()
            r3 = r8
        Le4:
            if (r3 >= r2) goto L100
            java.lang.Object r4 = r0.get(r3)
            z0.d r4 = (z0.C1009d) r4
            java.lang.Object r5 = r4.f8128a
            boolean r5 = r5 instanceof z0.AbstractC1016k
            if (r5 == 0) goto Lfd
            int r5 = r4.f8129b
            int r4 = r4.f8130c
            boolean r4 = z0.AbstractC1012g.c(r8, r1, r5, r4)
            if (r4 == 0) goto Lfd
            goto L10b
        Lfd:
            int r3 = r3 + 1
            goto Le4
        L100:
            java.util.List r0 = r13.f8060y
            if (r0 == 0) goto L10e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L10b
            goto L10e
        L10b:
            r14.a()
        L10e:
            return
        L10f:
            if (r10 == 0) goto L114
            r0.b()
        L114:
            throw r14
        L115:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call layoutWithConstraints first"
            r14.<init>(r0)
            throw r14
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.d r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            A0.t r1 = r2.d(r1)
            float r1 = r1.a()
            int r1 = w.N.k(r1)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r8, o0.InterfaceC0528D r9, long r10) {
            r7 = this;
            z.d r0 = r7.x0(r8)
            L0.k r1 = r8.getLayoutDirection()
            int r2 = r0.f8013g
            r3 = 1
            if (r2 <= r3) goto L24
            z.b r2 = r0.f8015i
            z0.G r4 = r0.f8008b
            L0.b r5 = r0.f8017k
            D1.i.b(r5)
            E0.e r6 = r0.f8009c
            z.b r2 = Y.f.s(r2, r1, r4, r5, r6)
            r0.f8015i = r2
            int r4 = r0.f8013g
            long r10 = r2.a(r10, r4)
        L24:
            z0.D r2 = r0.f8020n
            if (r2 != 0) goto L29
            goto L7e
        L29:
            z0.m r4 = r2.f8096b
            A0.t r5 = r4.f8153a
            boolean r5 = r5.b()
            if (r5 == 0) goto L34
            goto L7e
        L34:
            z0.C r2 = r2.f8095a
            L0.k r5 = r2.f8092h
            if (r1 == r5) goto L3b
            goto L7e
        L3b:
            long r5 = r2.f8094j
            boolean r2 = L0.a.b(r10, r5)
            if (r2 == 0) goto L44
            goto L5f
        L44:
            int r2 = L0.a.h(r10)
            int r5 = L0.a.h(r5)
            if (r2 == r5) goto L4f
            goto L7e
        L4f:
            int r2 = L0.a.g(r10)
            float r2 = (float) r2
            float r5 = r4.f8157e
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L7e
            boolean r2 = r4.f8155c
            if (r2 == 0) goto L5f
            goto L7e
        L5f:
            z0.D r2 = r0.f8020n
            D1.i.b(r2)
            z0.C r2 = r2.f8095a
            long r4 = r2.f8094j
            boolean r2 = L0.a.b(r10, r4)
            if (r2 == 0) goto L70
            r3 = 0
            goto L88
        L70:
            z0.D r2 = r0.f8020n
            D1.i.b(r2)
            z0.m r2 = r2.f8096b
            z0.D r10 = r0.e(r1, r10, r2)
            r0.f8020n = r10
            goto L88
        L7e:
            z0.m r2 = r0.b(r10, r1)
            z0.D r10 = r0.e(r1, r10, r2)
            r0.f8020n = r10
        L88:
            z0.D r10 = r0.f8020n
            if (r10 == 0) goto L123
            z0.m r11 = r10.f8096b
            A0.t r11 = r11.f8153a
            r11.b()
            if (r3 == 0) goto Lcd
            r11 = 2
            q0.Z r0 = q0.AbstractC0754f.r(r7, r11)
            r0.O0()
            kotlin.jvm.functions.Function1 r0 = r7.f8055t
            if (r0 == 0) goto La4
            r0.invoke(r10)
        La4:
            java.util.Map r0 = r7.f8048C
            if (r0 != 0) goto Lad
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r11)
        Lad:
            o0.l r11 = o0.AbstractC0551c.f5263a
            float r1 = r10.f8098d
            int r1 = java.lang.Math.round(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r11, r1)
            o0.l r11 = o0.AbstractC0551c.f5264b
            float r1 = r10.f8099e
            int r1 = java.lang.Math.round(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r11, r1)
            r7.f8048C = r0
        Lcd:
            kotlin.jvm.functions.Function1 r11 = r7.f8061z
            if (r11 == 0) goto Ld6
            java.util.ArrayList r0 = r10.f8100f
            r11.invoke(r0)
        Ld6:
            r11 = 32
            long r0 = r10.f8097c
            long r10 = r0 >> r11
            int r10 = (int) r10
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r11 = (int) r0
            r0 = 262142(0x3fffe, float:3.67339E-40)
            int r1 = java.lang.Math.min(r10, r0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r10 != r2) goto Lf2
            r0 = r2
            goto Lf6
        Lf2:
            int r0 = java.lang.Math.min(r10, r0)
        Lf6:
            if (r0 != r2) goto Lfa
            r3 = r1
            goto Lfb
        Lfa:
            r3 = r0
        Lfb:
            int r3 = F1.a.i(r3)
            if (r11 != r2) goto L102
            goto L106
        L102:
            int r2 = java.lang.Math.min(r3, r11)
        L106:
            int r3 = java.lang.Math.min(r3, r11)
            long r0 = F1.a.a(r1, r0, r3, r2)
            o0.M r9 = r9.a(r0)
            java.util.Map r0 = r7.f8048C
            D1.i.b(r0)
            O0.n r1 = new O0.n
            r2 = 10
            r1.<init>(r9, r2)
            o0.F r8 = r8.s(r10, r11, r0, r1)
            return r8
        L123:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "You must call layoutWithConstraints first"
            r8.<init>(r9)
            throw r8
    }

    public final z.C0989d w0() {
            r10 = this;
            z.d r0 = r10.f8049D
            if (r0 != 0) goto L1c
            z.d r0 = new z.d
            z0.f r2 = r10.f8052q
            z0.G r3 = r10.f8053r
            E0.e r4 = r10.f8054s
            int r5 = r10.f8056u
            boolean r6 = r10.f8057v
            int r7 = r10.f8058w
            int r8 = r10.f8059x
            java.util.List r9 = r10.f8060y
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f8049D = r0
        L1c:
            z.d r0 = r10.f8049D
            D1.i.b(r0)
            return r0
    }

    public final z.C0989d x0(L0.b r3) {
            r2 = this;
            z.f r0 = r2.f8051F
            if (r0 == 0) goto L10
            boolean r1 = r0.f8043c
            if (r1 == 0) goto L10
            z.d r0 = r0.f8044d
            if (r0 == 0) goto L10
            r0.c(r3)
            return r0
        L10:
            z.d r0 = r2.w0()
            r0.c(r3)
            return r0
    }
}
