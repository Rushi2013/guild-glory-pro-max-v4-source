package z;
/* renamed from: z.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0996k extends S.p implements q0.InterfaceC0770w, q0.InterfaceC0763o, q0.m0 {

    /* renamed from: A  reason: collision with root package name */
    public z.C0995j f8068A;
    public z.C0994i B;

    /* renamed from: q  reason: collision with root package name */
    public java.lang.String f8069q;

    /* renamed from: r  reason: collision with root package name */
    public z0.C1003G f8070r;

    /* renamed from: s  reason: collision with root package name */
    public E0.e f8071s;

    /* renamed from: t  reason: collision with root package name */
    public int f8072t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f8073u;

    /* renamed from: v  reason: collision with root package name */
    public int f8074v;

    /* renamed from: w  reason: collision with root package name */
    public int f8075w;

    /* renamed from: x  reason: collision with root package name */
    public A.Z f8076x;

    /* renamed from: y  reason: collision with root package name */
    public java.util.Map f8077y;

    /* renamed from: z  reason: collision with root package name */
    public z.C0990e f8078z;

    @Override // q0.m0
    public final void C(x0.i r9) {
            r8 = this;
            r0 = 6
            z.j r1 = r8.f8068A
            if (r1 != 0) goto Ld
            z.j r1 = new z.j
            r2 = 0
            r1.<init>(r8, r2)
            r8.f8068A = r1
        Ld:
            z0.f r2 = new z0.f
            java.lang.String r3 = r8.f8069q
            r4 = 0
            r2.<init>(r3, r4, r0)
            J1.d[] r3 = x0.r.f7886a
            x0.s r3 = x0.p.f7879u
            java.util.List r2 = Y.f.v(r2)
            r9.c(r3, r2)
            z.i r2 = r8.B
            if (r2 == 0) goto L45
            boolean r3 = r2.f8064c
            x0.s r5 = x0.p.f7881w
            J1.d[] r6 = x0.r.f7886a
            r7 = 15
            r7 = r6[r7]
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r5.a(r9, r3)
            z0.f r3 = new z0.f
            java.lang.String r2 = r2.f8063b
            r3.<init>(r2, r4, r0)
            x0.s r2 = x0.p.f7880v
            r5 = 14
            r5 = r6[r5]
            r2.a(r9, r3)
        L45:
            z.j r2 = new z.j
            r3 = 1
            r2.<init>(r8, r3)
            x0.s r3 = x0.h.f7808j
            x0.a r5 = new x0.a
            r5.<init>(r4, r2)
            r9.c(r3, r5)
            z.j r2 = new z.j
            r3 = 2
            r2.<init>(r8, r3)
            x0.s r3 = x0.h.f7809k
            x0.a r5 = new x0.a
            r5.<init>(r4, r2)
            r9.c(r3, r5)
            w.i r2 = new w.i
            r2.<init>(r0, r8)
            x0.s r0 = x0.h.f7810l
            x0.a r3 = new x0.a
            r3.<init>(r4, r2)
            r9.c(r0, r3)
            x0.r.c(r9, r1)
            return
    }

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.e r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            int r1 = r2.a(r3, r1)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.e r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            z0.q r1 = r2.d(r1)
            float r1 = r1.c()
            int r1 = w.N.k(r1)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.e r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            int r1 = r2.a(r3, r1)
            return r1
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r13) {
            r12 = this;
            boolean r0 = r12.f2873p
            if (r0 != 0) goto L5
            return
        L5:
            z.e r0 = r12.x0(r13)
            z0.a r1 = r0.f8032j
            if (r1 == 0) goto L9f
            b0.b r13 = r13.f6130d
            F0.n r13 = r13.f3754e
            Z.p r13 = r13.h()
            boolean r9 = r0.f8033k
            if (r9 == 0) goto L33
            long r2 = r0.f8034l
            r0 = 32
            long r4 = r2 >> r0
            int r0 = (int) r4
            float r5 = (float) r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r0 = (int) r2
            float r6 = (float) r0
            r13.h()
            r7 = 1
            r3 = 0
            r4 = 0
            r2 = r13
            r2.p(r3, r4, r5, r6, r7)
        L33:
            z0.G r0 = r12.f8070r     // Catch: java.lang.Throwable -> L4d
            z0.z r0 = r0.f8109a     // Catch: java.lang.Throwable -> L4d
            K0.h r2 = r0.f8265m     // Catch: java.lang.Throwable -> L4d
            if (r2 != 0) goto L3d
            K0.h r2 = K0.h.f1830b     // Catch: java.lang.Throwable -> L4d
        L3d:
            r6 = r2
            Z.N r2 = r0.f8266n     // Catch: java.lang.Throwable -> L4d
            if (r2 != 0) goto L44
            Z.N r2 = Z.N.f3230d     // Catch: java.lang.Throwable -> L4d
        L44:
            r5 = r2
            b0.c r2 = r0.f8267o     // Catch: java.lang.Throwable -> L4d
            if (r2 != 0) goto L4b
            b0.f r2 = b0.C0277f.f3758b     // Catch: java.lang.Throwable -> L4d
        L4b:
            r7 = r2
            goto L4f
        L4d:
            r0 = move-exception
            goto L99
        L4f:
            K0.k r0 = r0.f8253a     // Catch: java.lang.Throwable -> L4d
            Z.J r3 = r0.c()     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L67
            z0.G r0 = r12.f8070r     // Catch: java.lang.Throwable -> L4d
            z0.z r0 = r0.f8109a     // Catch: java.lang.Throwable -> L4d
            K0.k r0 = r0.f8253a     // Catch: java.lang.Throwable -> L4d
            float r4 = r0.a()     // Catch: java.lang.Throwable -> L4d
            r8 = 3
            r2 = r13
            r1.g(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L4d
            goto L93
        L67:
            A.Z r0 = r12.f8076x     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L70
            long r2 = r0.u()     // Catch: java.lang.Throwable -> L4d
            goto L72
        L70:
            long r2 = Z.C0218t.f3288g     // Catch: java.lang.Throwable -> L4d
        L72:
            r10 = 16
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 == 0) goto L7a
        L78:
            r3 = r2
            goto L8e
        L7a:
            z0.G r0 = r12.f8070r     // Catch: java.lang.Throwable -> L4d
            long r2 = r0.b()     // Catch: java.lang.Throwable -> L4d
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 == 0) goto L8b
            z0.G r0 = r12.f8070r     // Catch: java.lang.Throwable -> L4d
            long r2 = r0.b()     // Catch: java.lang.Throwable -> L4d
            goto L78
        L8b:
            long r2 = Z.C0218t.f3283b     // Catch: java.lang.Throwable -> L4d
            goto L78
        L8e:
            r8 = 3
            r2 = r13
            r1.f(r2, r3, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L4d
        L93:
            if (r9 == 0) goto L98
            r13.b()
        L98:
            return
        L99:
            if (r9 == 0) goto L9e
            r13.b()
        L9e:
            throw r0
        L9f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "no paragraph (layoutCache="
            r13.<init>(r0)
            z.e r0 = r12.f8078z
            r13.append(r0)
            java.lang.String r0 = ", textSubstitution="
            r13.append(r0)
            z.i r0 = r12.B
            r13.append(r0)
            r0 = 41
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            z.e r2 = r0.x0(r1)
            L0.k r1 = r1.getLayoutDirection()
            z0.q r1 = r2.d(r1)
            float r1 = r1.a()
            int r1 = w.N.k(r1)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r17, o0.InterfaceC0528D r18, long r19) {
            r16 = this;
            r0 = r16
            z.e r1 = r16.x0(r17)
            L0.k r2 = r17.getLayoutDirection()
            int r3 = r1.f8029g
            r4 = 1
            if (r3 <= r4) goto L29
            z.b r3 = r1.f8035m
            z0.G r5 = r1.f8024b
            L0.b r6 = r1.f8031i
            D1.i.b(r6)
            E0.e r7 = r1.f8025c
            z.b r3 = Y.f.s(r3, r2, r5, r6, r7)
            r1.f8035m = r3
            int r5 = r1.f8029g
            r6 = r19
            long r5 = r3.a(r6, r5)
            goto L2c
        L29:
            r6 = r19
            r5 = r6
        L2c:
            z0.a r3 = r1.f8032j
            r7 = 0
            r8 = 32
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r11 = 3
            if (r3 != 0) goto L3b
            goto Ld6
        L3b:
            z0.q r12 = r1.f8036n
            if (r12 != 0) goto L41
            goto Ld6
        L41:
            boolean r12 = r12.b()
            if (r12 == 0) goto L49
            goto Ld6
        L49:
            L0.k r12 = r1.f8037o
            if (r2 == r12) goto L4f
            goto Ld6
        L4f:
            long r12 = r1.f8038p
            boolean r12 = L0.a.b(r5, r12)
            if (r12 == 0) goto L58
            goto L7a
        L58:
            int r12 = L0.a.h(r5)
            long r13 = r1.f8038p
            int r13 = L0.a.h(r13)
            if (r12 == r13) goto L66
            goto Ld6
        L66:
            int r12 = L0.a.g(r5)
            float r12 = (float) r12
            float r13 = r3.b()
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 < 0) goto Ld6
            A0.H r3 = r3.f8117d
            boolean r3 = r3.f244d
            if (r3 == 0) goto L7a
            goto Ld6
        L7a:
            long r2 = r1.f8038p
            boolean r2 = L0.a.b(r5, r2)
            if (r2 != 0) goto Ld4
            z0.a r2 = r1.f8032j
            D1.i.b(r2)
            H0.d r3 = r2.f8114a
            A0.u r3 = r3.f1725i
            float r3 = r3.b()
            float r12 = r2.d()
            float r3 = java.lang.Math.min(r3, r12)
            int r3 = w.N.k(r3)
            float r12 = r2.b()
            int r12 = w.N.k(r12)
            long r12 = i0.c.c(r3, r12)
            long r12 = F1.a.v(r5, r12)
            r1.f8034l = r12
            int r3 = r1.f8026d
            boolean r3 = i0.c.p(r3, r11)
            if (r3 != 0) goto Lcf
            long r14 = r12 >> r8
            int r3 = (int) r14
            float r3 = (float) r3
            float r11 = r2.d()
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r3 < 0) goto Lcd
            long r11 = r12 & r9
            int r3 = (int) r11
            float r3 = (float) r3
            float r2 = r2.b()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lcf
        Lcd:
            r2 = r4
            goto Ld0
        Lcf:
            r2 = r7
        Ld0:
            r1.f8033k = r2
            r1.f8038p = r5
        Ld4:
            r2 = r7
            goto L11d
        Ld6:
            z0.a r2 = r1.b(r5, r2)
            r1.f8038p = r5
            float r3 = r2.d()
            int r3 = w.N.k(r3)
            float r12 = r2.b()
            int r12 = w.N.k(r12)
            long r12 = i0.c.c(r3, r12)
            long r5 = F1.a.v(r5, r12)
            r1.f8034l = r5
            int r3 = r1.f8026d
            boolean r3 = i0.c.p(r3, r11)
            if (r3 != 0) goto L117
            long r11 = r5 >> r8
            int r3 = (int) r11
            float r3 = (float) r3
            float r11 = r2.d()
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r3 < 0) goto L115
            long r5 = r5 & r9
            int r3 = (int) r5
            float r3 = (float) r3
            float r5 = r2.b()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L117
        L115:
            r3 = r4
            goto L118
        L117:
            r3 = r7
        L118:
            r1.f8033k = r3
            r1.f8032j = r2
            r2 = r4
        L11d:
            z0.q r3 = r1.f8036n
            if (r3 == 0) goto L124
            r3.b()
        L124:
            z0.a r3 = r1.f8032j
            D1.i.b(r3)
            long r5 = r1.f8034l
            if (r2 == 0) goto L167
            r1 = 2
            q0.Z r2 = q0.AbstractC0754f.r(r0, r1)
            r2.O0()
            java.util.Map r2 = r0.f8077y
            if (r2 != 0) goto L13e
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r1)
        L13e:
            o0.l r1 = o0.AbstractC0551c.f5263a
            A0.H r3 = r3.f8117d
            float r7 = r3.d(r7)
            int r7 = java.lang.Math.round(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.put(r1, r7)
            o0.l r1 = o0.AbstractC0551c.f5264b
            int r7 = r3.f247g
            int r7 = r7 - r4
            float r3 = r3.d(r7)
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r3)
            r0.f8077y = r2
        L167:
            long r1 = r5 >> r8
            int r1 = (int) r1
            long r2 = r5 & r9
            int r2 = (int) r2
            r3 = 262142(0x3fffe, float:3.67339E-40)
            int r4 = java.lang.Math.min(r1, r3)
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r5) goto L17b
            r3 = r5
            goto L17f
        L17b:
            int r3 = java.lang.Math.min(r1, r3)
        L17f:
            if (r3 != r5) goto L183
            r6 = r4
            goto L184
        L183:
            r6 = r3
        L184:
            int r6 = F1.a.i(r6)
            if (r2 != r5) goto L18b
            goto L18f
        L18b:
            int r5 = java.lang.Math.min(r6, r2)
        L18f:
            int r6 = java.lang.Math.min(r6, r2)
            long r3 = F1.a.a(r4, r3, r6, r5)
            r5 = r18
            o0.M r3 = r5.a(r3)
            java.util.Map r4 = r0.f8077y
            D1.i.b(r4)
            O0.n r5 = new O0.n
            r6 = 11
            r5.<init>(r3, r6)
            r3 = r17
            o0.F r1 = r3.s(r1, r2, r4, r5)
            return r1
    }

    public final z.C0990e w0() {
            r9 = this;
            z.e r0 = r9.f8078z
            if (r0 != 0) goto L1a
            z.e r0 = new z.e
            java.lang.String r2 = r9.f8069q
            z0.G r3 = r9.f8070r
            E0.e r4 = r9.f8071s
            int r5 = r9.f8072t
            boolean r6 = r9.f8073u
            int r7 = r9.f8074v
            int r8 = r9.f8075w
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.f8078z = r0
        L1a:
            z.e r0 = r9.f8078z
            D1.i.b(r0)
            return r0
    }

    public final z.C0990e x0(L0.b r3) {
            r2 = this;
            z.i r0 = r2.B
            if (r0 == 0) goto L10
            boolean r1 = r0.f8064c
            if (r1 == 0) goto L10
            z.e r0 = r0.f8065d
            if (r0 == 0) goto L10
            r0.c(r3)
            return r0
        L10:
            z.e r0 = r2.w0()
            r0.c(r3)
            return r0
    }
}
