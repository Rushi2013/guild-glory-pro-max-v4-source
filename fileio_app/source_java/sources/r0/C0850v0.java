package r0;
/* renamed from: r0.v0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0850v0 implements q0.e0 {

    /* renamed from: d  reason: collision with root package name */
    public c0.C0289b f6903d;

    /* renamed from: e  reason: collision with root package name */
    public final Z.A f6904e;

    /* renamed from: f  reason: collision with root package name */
    public final r0.C0851w f6905f;

    /* renamed from: g  reason: collision with root package name */
    public D.C0075z f6906g;

    /* renamed from: h  reason: collision with root package name */
    public A.K f6907h;

    /* renamed from: i  reason: collision with root package name */
    public long f6908i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6909j;

    /* renamed from: k  reason: collision with root package name */
    public final float[] f6910k;

    /* renamed from: l  reason: collision with root package name */
    public float[] f6911l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6912m;

    /* renamed from: n  reason: collision with root package name */
    public L0.b f6913n;

    /* renamed from: o  reason: collision with root package name */
    public L0.k f6914o;

    /* renamed from: p  reason: collision with root package name */
    public final b0.C0273b f6915p;

    /* renamed from: q  reason: collision with root package name */
    public int f6916q;

    /* renamed from: r  reason: collision with root package name */
    public long f6917r;

    /* renamed from: s  reason: collision with root package name */
    public Z.H f6918s;

    /* renamed from: t  reason: collision with root package name */
    public Z.C0208i f6919t;

    /* renamed from: u  reason: collision with root package name */
    public Z.C0206g f6920u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f6921v;

    /* renamed from: w  reason: collision with root package name */
    public final A.h0 f6922w;

    public C0850v0(c0.C0289b r1, Z.A r2, r0.C0851w r3, D.C0075z r4, A.K r5) {
            r0 = this;
            r0.<init>()
            r0.f6903d = r1
            r0.f6904e = r2
            r0.f6905f = r3
            r0.f6906g = r4
            r0.f6907h = r5
            r1 = 2147483647(0x7fffffff, float:NaN)
            long r1 = i0.c.c(r1, r1)
            r0.f6908i = r1
            float[] r1 = Z.D.a()
            r0.f6910k = r1
            L0.c r1 = a.AbstractC0220a.b()
            r0.f6913n = r1
            L0.k r1 = L0.k.f1917d
            r0.f6914o = r1
            b0.b r1 = new b0.b
            r1.<init>()
            r0.f6915p = r1
            long r1 = Z.T.f3252b
            r0.f6917r = r1
            A.h0 r1 = new A.h0
            r2 = 29
            r1.<init>(r2, r0)
            r0.f6922w = r1
            return
    }

    @Override // q0.e0
    public final void a(Z.InterfaceC0215p r24, c0.C0289b r25) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            r8 = 0
            android.graphics.Canvas r9 = Z.AbstractC0203d.a(r24)
            boolean r10 = r9.isHardwareAccelerated()
            if (r10 == 0) goto L1a9
            r23.g()
            c0.b r9 = r0.f6903d
            c0.d r9 = r9.f3784a
            float r9 = r9.A()
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 <= 0) goto L29
            r9 = 1
            goto L2a
        L29:
            r9 = 0
        L2a:
            r0.f6921v = r9
            b0.b r9 = r0.f6915p
            F0.n r10 = r9.f3754e
            r10.w(r1)
            r1 = r25
            r10.f1268a = r1
            c0.b r1 = r0.f6903d
            F0.n r10 = r9.S()
            Z.p r10 = r10.h()
            F0.n r9 = r9.S()
            java.lang.Object r9 = r9.f1268a
            c0.b r9 = (c0.C0289b) r9
            boolean r11 = r1.f3801r
            if (r11 == 0) goto L4f
            goto L241
        L4f:
            r1.a()
            c0.d r11 = r1.f3784a
            boolean r12 = r11.l()
            if (r12 != 0) goto L5d
            r1.e()     // Catch: java.lang.Throwable -> L5d
        L5d:
            float r12 = r11.A()
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 <= 0) goto L67
            r8 = 1
            goto L68
        L67:
            r8 = 0
        L68:
            if (r8 == 0) goto L6d
            r10.o()
        L6d:
            android.graphics.Canvas r12 = Z.AbstractC0203d.a(r10)
            boolean r13 = r12.isHardwareAccelerated()
            if (r13 != 0) goto Le6
            r12.save()
            r24 = r8
            long r7 = r1.f3802s
            long r14 = r7 >> r5
            int r14 = (int) r14
            float r14 = (float) r14
            long r7 = r7 & r3
            int r7 = (int) r7
            float r7 = (float) r7
            r15 = r7
            long r6 = r1.f3803t
            r22 = r9
            long r8 = r6 >> r5
            int r5 = (int) r8
            float r5 = (float) r5
            float r19 = r14 + r5
            long r3 = r3 & r6
            int r3 = (int) r3
            float r3 = (float) r3
            float r20 = r15 + r3
            float r3 = r11.a()
            int r4 = r11.G()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 < 0) goto Lb9
            r2 = 3
            boolean r2 = Z.J.m(r4, r2)
            if (r2 == 0) goto Lb9
            int r2 = r11.L()
            r5 = 1
            boolean r2 = Y.h.n(r2, r5)
            if (r2 == 0) goto Lb4
            goto Lb9
        Lb4:
            r12.save()
        Lb7:
            r2 = r15
            goto Ldb
        Lb9:
            Z.g r2 = r1.f3798o
            if (r2 != 0) goto Lc3
            Z.g r2 = Z.J.g()
            r1.f3798o = r2
        Lc3:
            r2.c(r3)
            r2.d(r4)
            r3 = 0
            r2.f(r3)
            android.graphics.Paint r2 = r2.f3265a
            r16 = r12
            r17 = r14
            r18 = r15
            r21 = r2
            r16.saveLayer(r17, r18, r19, r20, r21)
            goto Lb7
        Ldb:
            r12.translate(r14, r2)
            android.graphics.Matrix r2 = r11.s()
            r12.concat(r2)
            goto Lea
        Le6:
            r24 = r8
            r22 = r9
        Lea:
            if (r13 != 0) goto Lf2
            boolean r2 = r1.f3805v
            if (r2 == 0) goto Lf2
            r2 = 1
            goto Lf3
        Lf2:
            r2 = 0
        Lf3:
            if (r2 == 0) goto L134
            r10.h()
            Z.H r3 = r1.c()
            boolean r4 = r3 instanceof Z.F
            if (r4 == 0) goto L108
            Y.e r3 = r3.a()
            Z.InterfaceC0215p.l(r10, r3)
            goto L134
        L108:
            boolean r4 = r3 instanceof Z.G
            if (r4 == 0) goto L128
            Z.i r4 = r1.f3796m
            if (r4 == 0) goto L116
            android.graphics.Path r5 = r4.f3271a
            r5.rewind()
            goto L11c
        L116:
            Z.i r4 = Z.J.h()
            r1.f3796m = r4
        L11c:
            Z.G r3 = (Z.G) r3
            Y.g r3 = r3.f3201a
            Z.I.a(r4, r3)
            r5 = 1
            r10.k(r4, r5)
            goto L134
        L128:
            r5 = 1
            boolean r4 = r3 instanceof Z.E
            if (r4 == 0) goto L134
            Z.E r3 = (Z.E) r3
            Z.i r3 = r3.f3199a
            r10.k(r3, r5)
        L134:
            if (r22 == 0) goto L195
            r9 = r22
            C.F r3 = r9.f3800q
            boolean r4 = r3.f331a
            if (r4 == 0) goto L18d
            java.lang.Object r4 = r3.f334d
            j.C r4 = (j.C) r4
            if (r4 == 0) goto L148
            r4.a(r1)
            goto L16a
        L148:
            java.lang.Object r4 = r3.f332b
            c0.b r4 = (c0.C0289b) r4
            if (r4 == 0) goto L168
            int r4 = j.G.f4244a
            j.C r4 = new j.C
            r4.<init>()
            java.lang.Object r5 = r3.f332b
            c0.b r5 = (c0.C0289b) r5
            D1.i.b(r5)
            r4.a(r5)
            r4.a(r1)
            r3.f334d = r4
            r4 = 0
            r3.f332b = r4
            goto L16a
        L168:
            r3.f332b = r1
        L16a:
            java.lang.Object r4 = r3.f335e
            j.C r4 = (j.C) r4
            if (r4 == 0) goto L178
            boolean r3 = r4.j(r1)
            r4 = 1
            r7 = r3 ^ 1
            goto L185
        L178:
            r4 = 1
            java.lang.Object r5 = r3.f333c
            c0.b r5 = (c0.C0289b) r5
            if (r5 == r1) goto L181
            r7 = r4
            goto L185
        L181:
            r5 = 0
            r3.f333c = r5
            r7 = 0
        L185:
            if (r7 == 0) goto L195
            int r3 = r1.f3799p
            int r3 = r3 + r4
            r1.f3799p = r3
            goto L195
        L18d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Only add dependencies during a tracking"
            r1.<init>(r2)
            throw r1
        L195:
            r11.v(r10)
            if (r2 == 0) goto L19d
            r10.b()
        L19d:
            if (r24 == 0) goto L1a2
            r10.j()
        L1a2:
            if (r13 != 0) goto L241
            r12.restore()
            goto L241
        L1a9:
            c0.b r6 = r0.f6903d
            long r10 = r6.f3802s
            long r12 = r10 >> r5
            int r7 = (int) r12
            float r7 = (float) r7
            long r10 = r10 & r3
            int r10 = (int) r10
            float r15 = (float) r10
            long r10 = r0.f6908i
            long r12 = r10 >> r5
            int r5 = (int) r12
            float r5 = (float) r5
            float r12 = r7 + r5
            long r3 = r3 & r10
            int r3 = (int) r3
            float r3 = (float) r3
            float r13 = r15 + r3
            c0.d r3 = r6.f3784a
            float r3 = r3.a()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L1e8
            Z.g r2 = r0.f6920u
            if (r2 != 0) goto L1d5
            Z.g r2 = Z.J.g()
            r0.f6920u = r2
        L1d5:
            c0.b r3 = r0.f6903d
            c0.d r3 = r3.f3784a
            float r3 = r3.a()
            r2.c(r3)
            android.graphics.Paint r14 = r2.f3265a
            r10 = r7
            r11 = r15
            r9.saveLayer(r10, r11, r12, r13, r14)
            goto L1eb
        L1e8:
            r24.h()
        L1eb:
            r1.q(r7, r15)
            float[] r2 = r23.n()
            r1.n(r2)
            c0.b r2 = r0.f6903d
            boolean r3 = r2.f3805v
            if (r3 == 0) goto L236
            if (r3 == 0) goto L236
            Z.H r2 = r2.c()
            boolean r3 = r2 instanceof Z.F
            if (r3 == 0) goto L20d
            Z.F r2 = (Z.F) r2
            Y.e r2 = r2.f3200a
            Z.InterfaceC0215p.l(r1, r2)
            goto L236
        L20d:
            boolean r3 = r2 instanceof Z.G
            if (r3 == 0) goto L22a
            Z.i r3 = r0.f6919t
            if (r3 != 0) goto L21b
            Z.i r3 = Z.J.h()
            r0.f6919t = r3
        L21b:
            r3.b()
            Z.G r2 = (Z.G) r2
            Y.g r2 = r2.f3201a
            Z.I.a(r3, r2)
            r4 = 1
            r1.k(r3, r4)
            goto L236
        L22a:
            r4 = 1
            boolean r3 = r2 instanceof Z.E
            if (r3 == 0) goto L236
            Z.E r2 = (Z.E) r2
            Z.i r2 = r2.f3199a
            r1.k(r2, r4)
        L236:
            D.z r2 = r0.f6906g
            if (r2 == 0) goto L23e
            r3 = 0
            r2.invoke(r1, r3)
        L23e:
            r24.b()
        L241:
            return
    }

    @Override // q0.e0
    public final void b(Z.L r15) {
            r14 = this;
            int r0 = r15.f3207d
            int r1 = r14.f6916q
            r0 = r0 | r1
            L0.k r1 = r15.f3226w
            r14.f6914o = r1
            L0.b r1 = r15.f3225v
            r14.f6913n = r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L15
            long r2 = r15.f3220q
            r14.f6917r = r2
        L15:
            r2 = r0 & 1
            if (r2 == 0) goto L2b
            c0.b r2 = r14.f6903d
            float r3 = r15.f3208e
            c0.d r2 = r2.f3784a
            float r4 = r2.r()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L28
            goto L2b
        L28:
            r2.m(r3)
        L2b:
            r2 = r0 & 2
            if (r2 == 0) goto L41
            c0.b r2 = r14.f6903d
            float r3 = r15.f3209f
            c0.d r2 = r2.f3784a
            float r4 = r2.C()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L3e
            goto L41
        L3e:
            r2.e(r3)
        L41:
            r2 = r0 & 4
            if (r2 == 0) goto L57
            c0.b r2 = r14.f6903d
            float r3 = r15.f3210g
            c0.d r2 = r2.f3784a
            float r4 = r2.a()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L54
            goto L57
        L54:
            r2.d(r3)
        L57:
            r2 = r0 & 8
            if (r2 == 0) goto L6d
            c0.b r2 = r14.f6903d
            float r3 = r15.f3211h
            c0.d r2 = r2.f3784a
            float r4 = r2.J()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L6a
            goto L6d
        L6a:
            r2.c(r3)
        L6d:
            r2 = r0 & 16
            if (r2 == 0) goto L83
            c0.b r2 = r14.f6903d
            float r3 = r15.f3212i
            c0.d r2 = r2.f3784a
            float r4 = r2.u()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L80
            goto L83
        L80:
            r2.j(r3)
        L83:
            r2 = r0 & 32
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Lb1
            c0.b r2 = r14.f6903d
            float r5 = r15.f3213j
            c0.d r6 = r2.f3784a
            float r7 = r6.A()
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 != 0) goto L98
            goto La0
        L98:
            r6.t(r5)
            r2.f3790g = r4
            r2.a()
        La0:
            float r2 = r15.f3213j
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto Lb1
            boolean r2 = r14.f6921v
            if (r2 != 0) goto Lb1
            A.K r2 = r14.f6907h
            if (r2 == 0) goto Lb1
            r2.invoke()
        Lb1:
            r2 = r0 & 64
            if (r2 == 0) goto Lc8
            c0.b r2 = r14.f6903d
            long r5 = r15.f3214k
            c0.d r2 = r2.f3784a
            long r7 = r2.I()
            boolean r7 = Z.C0218t.c(r5, r7)
            if (r7 != 0) goto Lc8
            r2.z(r5)
        Lc8:
            r2 = r0 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto Ldf
            c0.b r2 = r14.f6903d
            long r5 = r15.f3215l
            c0.d r2 = r2.f3784a
            long r7 = r2.y()
            boolean r7 = Z.C0218t.c(r5, r7)
            if (r7 != 0) goto Ldf
            r2.q(r5)
        Ldf:
            r2 = r0 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Lf5
            c0.b r2 = r14.f6903d
            float r5 = r15.f3218o
            c0.d r2 = r2.f3784a
            float r6 = r2.E()
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto Lf2
            goto Lf5
        Lf2:
            r2.i(r5)
        Lf5:
            r2 = r0 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L10b
            c0.b r2 = r14.f6903d
            float r5 = r15.f3216m
            c0.d r2 = r2.f3784a
            float r6 = r2.M()
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L108
            goto L10b
        L108:
            r2.n(r5)
        L10b:
            r2 = r0 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L121
            c0.b r2 = r14.f6903d
            float r5 = r15.f3217n
            c0.d r2 = r2.f3784a
            float r6 = r2.x()
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L11e
            goto L121
        L11e:
            r2.b(r5)
        L121:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L137
            c0.b r2 = r14.f6903d
            float r5 = r15.f3219p
            c0.d r2 = r2.f3784a
            float r6 = r2.D()
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L134
            goto L137
        L134:
            r2.k(r5)
        L137:
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            if (r1 == 0) goto L18e
            long r1 = r14.f6917r
            long r7 = Z.T.f3252b
            boolean r1 = Z.T.a(r1, r7)
            if (r1 == 0) goto L15a
            c0.b r1 = r14.f6903d
            long r7 = r1.f3804u
            boolean r2 = Y.c.b(r7, r5)
            if (r2 != 0) goto L18e
            r1.f3804u = r5
            c0.d r1 = r1.f3784a
            r1.H(r5)
            goto L18e
        L15a:
            c0.b r1 = r14.f6903d
            long r7 = r14.f6917r
            float r2 = Z.T.b(r7)
            long r7 = r14.f6908i
            r9 = 32
            long r7 = r7 >> r9
            int r7 = (int) r7
            float r7 = (float) r7
            float r2 = r2 * r7
            long r7 = r14.f6917r
            float r7 = Z.T.c(r7)
            long r8 = r14.f6908i
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r10
            int r8 = (int) r8
            float r8 = (float) r8
            float r7 = r7 * r8
            long r7 = Y.d.z(r2, r7)
            long r9 = r1.f3804u
            boolean r2 = Y.c.b(r9, r7)
            if (r2 != 0) goto L18e
            r1.f3804u = r7
            c0.d r1 = r1.f3784a
            r1.H(r7)
        L18e:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L1a1
            c0.b r1 = r14.f6903d
            boolean r2 = r15.f3222s
            boolean r7 = r1.f3805v
            if (r7 == r2) goto L1a1
            r1.f3805v = r2
            r1.f3790g = r4
            r1.a()
        L1a1:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            r2 = 0
            if (r1 == 0) goto L1b4
            c0.b r1 = r14.f6903d
            c0.d r1 = r1.f3784a
            boolean r7 = D1.i.a(r2, r2)
            if (r7 != 0) goto L1b4
            r1.g()
        L1b4:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            r7 = 0
            if (r1 == 0) goto L1ee
            c0.b r1 = r14.f6903d
            int r8 = r15.f3223t
            boolean r9 = Z.J.n(r8, r7)
            if (r9 == 0) goto L1c7
            r9 = r7
            goto L1d6
        L1c7:
            boolean r9 = Z.J.n(r8, r4)
            if (r9 == 0) goto L1cf
            r9 = r4
            goto L1d6
        L1cf:
            r9 = 2
            boolean r8 = Z.J.n(r8, r9)
            if (r8 == 0) goto L1e6
        L1d6:
            c0.d r1 = r1.f3784a
            int r8 = r1.L()
            boolean r8 = Y.h.n(r8, r9)
            if (r8 != 0) goto L1ee
            r1.p(r9)
            goto L1ee
        L1e6:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not supported composition strategy"
            r15.<init>(r0)
            throw r15
        L1ee:
            Z.H r1 = r14.f6918s
            Z.H r8 = r15.f3227x
            boolean r1 = D1.i.a(r1, r8)
            if (r1 != 0) goto L28f
            Z.H r1 = r15.f3227x
            r14.f6918s = r1
            if (r1 != 0) goto L200
            goto L290
        L200:
            c0.b r8 = r14.f6903d
            boolean r9 = r1 instanceof Z.F
            if (r9 == 0) goto L224
            r2 = r1
            Z.F r2 = (Z.F) r2
            Y.e r2 = r2.f3200a
            float r3 = r2.f3098b
            float r5 = r2.f3097a
            long r9 = Y.d.z(r5, r3)
            float r3 = r2.c()
            float r2 = r2.b()
            long r11 = Y.d.E(r3, r2)
            r13 = 0
            r8.f(r9, r11, r13)
            goto L27d
        L224:
            boolean r9 = r1 instanceof Z.E
            r10 = 0
            if (r9 == 0) goto L241
            r9 = r1
            Z.E r9 = (Z.E) r9
            r8.f3794k = r2
            r8.f3792i = r5
            r8.f3791h = r10
            r8.f3793j = r3
            r8.f3790g = r4
            r8.f3797n = r7
            Z.i r2 = r9.f3199a
            r8.f3795l = r2
            r8.a()
            goto L27d
        L241:
            boolean r9 = r1 instanceof Z.G
            if (r9 == 0) goto L27d
            r9 = r1
            Z.G r9 = (Z.G) r9
            Z.i r12 = r9.f3202b
            if (r12 == 0) goto L25e
            r8.f3794k = r2
            r8.f3792i = r5
            r8.f3791h = r10
            r8.f3793j = r3
            r8.f3790g = r4
            r8.f3797n = r7
            r8.f3795l = r12
            r8.a()
            goto L27d
        L25e:
            Y.g r2 = r9.f3201a
            float r3 = r2.f3104b
            float r5 = r2.f3103a
            long r9 = Y.d.z(r5, r3)
            float r3 = r2.b()
            float r5 = r2.a()
            long r11 = Y.d.E(r3, r5)
            long r2 = r2.f3110h
            float r13 = Y.a.b(r2)
            r8.f(r9, r11, r13)
        L27d:
            boolean r1 = r1 instanceof Z.E
            if (r1 == 0) goto L290
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 >= r2) goto L290
            A.K r1 = r14.f6907h
            if (r1 == 0) goto L290
            r1.invoke()
            goto L290
        L28f:
            r4 = r7
        L290:
            int r15 = r15.f3207d
            r14.f6916q = r15
            if (r0 != 0) goto L298
            if (r4 == 0) goto L2a9
        L298:
            int r15 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            r0.w r1 = r14.f6905f
            if (r15 < r0) goto L2a6
            r0.t1 r15 = r0.t1.f6894a
            r15.a(r1)
            goto L2a9
        L2a6:
            r1.invalidate()
        L2a9:
            return
    }

    @Override // q0.e0
    public final void c(float[] r2) {
            r1 = this;
            float[] r0 = r1.m()
            if (r0 == 0) goto L9
            Z.D.g(r2, r0)
        L9:
            return
    }

    @Override // q0.e0
    public final void d() {
            r3 = this;
            r0 = 0
            r3.f6906g = r0
            r3.f6907h = r0
            r0 = 1
            r3.f6909j = r0
            boolean r0 = r3.f6912m
            r0.w r1 = r3.f6905f
            if (r0 == 0) goto L14
            r0 = 0
            r3.f6912m = r0
            r1.v(r3, r0)
        L14:
            Z.A r0 = r3.f6904e
            if (r0 == 0) goto L20
            c0.b r2 = r3.f6903d
            r0.a(r2)
            r1.D(r3)
        L20:
            return
    }

    @Override // q0.e0
    public final long e(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L13
            float[] r3 = r0.m()
            if (r3 == 0) goto Ld
            long r1 = Z.D.b(r1, r3)
            goto L1b
        Ld:
            r1 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            goto L1b
        L13:
            float[] r3 = r0.n()
            long r1 = Z.D.b(r1, r3)
        L1b:
            return r1
    }

    @Override // q0.e0
    public final void f(long r7) {
            r6 = this;
            c0.b r0 = r6.f6903d
            long r1 = r0.f3802s
            boolean r1 = L0.h.a(r1, r7)
            if (r1 != 0) goto L1f
            r0.f3802s = r7
            long r1 = r0.f3803t
            r3 = 32
            long r3 = r7 >> r3
            int r3 = (int) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            c0.d r8 = r0.f3784a
            r8.w(r3, r7, r1)
        L1f:
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 26
            r0.w r0 = r6.f6905f
            if (r7 < r8) goto L2d
            r0.t1 r7 = r0.t1.f6894a
            r7.a(r0)
            goto L30
        L2d:
            r0.invalidate()
        L30:
            return
    }

    @Override // q0.e0
    public final void g() {
            r12 = this;
            boolean r0 = r12.f6912m
            if (r0 == 0) goto L94
            long r0 = r12.f6917r
            long r2 = Z.T.f3252b
            boolean r0 = Z.T.a(r0, r2)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            if (r0 != 0) goto L4e
            c0.b r0 = r12.f6903d
            long r4 = r0.f3803t
            long r6 = r12.f6908i
            boolean r0 = L0.j.a(r4, r6)
            if (r0 != 0) goto L4e
            c0.b r0 = r12.f6903d
            long r4 = r12.f6917r
            float r4 = Z.T.b(r4)
            long r5 = r12.f6908i
            long r5 = r5 >> r3
            int r5 = (int) r5
            float r5 = (float) r5
            float r4 = r4 * r5
            long r5 = r12.f6917r
            float r5 = Z.T.c(r5)
            long r6 = r12.f6908i
            long r6 = r6 & r1
            int r6 = (int) r6
            float r6 = (float) r6
            float r5 = r5 * r6
            long r4 = Y.d.z(r4, r5)
            long r6 = r0.f3804u
            boolean r6 = Y.c.b(r6, r4)
            if (r6 != 0) goto L4e
            r0.f3804u = r4
            c0.d r0 = r0.f3784a
            r0.H(r4)
        L4e:
            c0.b r0 = r12.f6903d
            L0.b r4 = r12.f6913n
            L0.k r5 = r12.f6914o
            long r6 = r12.f6908i
            long r8 = r0.f3803t
            boolean r8 = L0.j.a(r8, r6)
            if (r8 != 0) goto L7d
            r0.f3803t = r6
            long r8 = r0.f3802s
            long r10 = r8 >> r3
            int r3 = (int) r10
            long r1 = r1 & r8
            int r1 = (int) r1
            c0.d r2 = r0.f3784a
            r2.w(r3, r1, r6)
            long r1 = r0.f3792i
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L7d
            r1 = 1
            r0.f3790g = r1
            r0.a()
        L7d:
            r0.f3785b = r4
            r0.f3786c = r5
            A.h0 r1 = r12.f6922w
            r0.f3787d = r1
            r0.e()
            boolean r0 = r12.f6912m
            if (r0 == 0) goto L94
            r0 = 0
            r12.f6912m = r0
            r0.w r1 = r12.f6905f
            r1.v(r12, r0)
        L94:
            return
    }

    @Override // q0.e0
    public final void h(long r3) {
            r2 = this;
            long r0 = r2.f6908i
            boolean r0 = L0.j.a(r3, r0)
            if (r0 != 0) goto L21
            r2.f6908i = r3
            boolean r3 = r2.f6912m
            if (r3 != 0) goto L21
            boolean r3 = r2.f6909j
            if (r3 != 0) goto L21
            r0.w r3 = r2.f6905f
            r3.invalidate()
            boolean r4 = r2.f6912m
            r0 = 1
            if (r0 == r4) goto L21
            r2.f6912m = r0
            r3.v(r2, r0)
        L21:
            return
    }

    @Override // q0.e0
    public final void i(float[] r2) {
            r1 = this;
            float[] r0 = r1.n()
            Z.D.g(r2, r0)
            return
    }

    @Override // q0.e0
    public final void invalidate() {
            r3 = this;
            boolean r0 = r3.f6912m
            if (r0 != 0) goto L17
            boolean r0 = r3.f6909j
            if (r0 != 0) goto L17
            r0.w r0 = r3.f6905f
            r0.invalidate()
            boolean r1 = r3.f6912m
            r2 = 1
            if (r2 == r1) goto L17
            r3.f6912m = r2
            r0.v(r3, r2)
        L17:
            return
    }

    @Override // q0.e0
    public final boolean j(long r3) {
            r2 = this;
            float r0 = Y.c.d(r3)
            float r3 = Y.c.e(r3)
            c0.b r4 = r2.f6903d
            boolean r1 = r4.f3805v
            if (r1 == 0) goto L18
            Z.H r4 = r4.c()
            r1 = 0
            boolean r3 = r0.Q.j(r4, r0, r3, r1, r1)
            return r3
        L18:
            r3 = 1
            return r3
    }

    @Override // q0.e0
    public final void k(D.C0075z r3, A.K r4) {
            r2 = this;
            Z.A r0 = r2.f6904e
            if (r0 == 0) goto L34
            c0.b r1 = r2.f6903d
            boolean r1 = r1.f3801r
            if (r1 == 0) goto L2c
            c0.b r0 = r0.b()
            r2.f6903d = r0
            r0 = 0
            r2.f6909j = r0
            r2.f6906g = r3
            r2.f6907h = r4
            long r3 = Z.T.f3252b
            r2.f6917r = r3
            r2.f6921v = r0
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = i0.c.c(r3, r3)
            r2.f6908i = r3
            r3 = 0
            r2.f6918s = r3
            r2.f6916q = r0
            return
        L2c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "layer should have been released before reuse"
            r3.<init>(r4)
            throw r3
        L34:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "currently reuse is only supported when we manage the layer lifecycle"
            r3.<init>(r4)
            throw r3
    }

    @Override // q0.e0
    public final void l(Y.b r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L16
            float[] r2 = r0.m()
            if (r2 != 0) goto L12
            r2 = 0
            r1.f3089a = r2
            r1.f3090b = r2
            r1.f3091c = r2
            r1.f3092d = r2
            goto L1d
        L12:
            Z.D.c(r2, r1)
            goto L1d
        L16:
            float[] r2 = r0.n()
            Z.D.c(r2, r1)
        L1d:
            return
    }

    public final float[] m() {
            r2 = this;
            float[] r0 = r2.n()
            float[] r1 = r2.f6911l
            if (r1 != 0) goto Le
            float[] r1 = Z.D.a()
            r2.f6911l = r1
        Le:
            boolean r0 = r0.Q.h(r0, r1)
            if (r0 == 0) goto L15
            goto L16
        L15:
            r1 = 0
        L16:
            return r1
    }

    public final float[] n() {
            r31 = this;
            r0 = r31
            c0.b r1 = r0.f6903d
            long r2 = r1.f3804u
            boolean r2 = Y.d.c0(r2)
            if (r2 == 0) goto L17
            long r2 = r0.f6908i
            long r2 = i0.c.I(r2)
            long r2 = Y.d.T(r2)
            goto L19
        L17:
            long r2 = r1.f3804u
        L19:
            float[] r4 = r0.f6910k
            Z.D.d(r4)
            float[] r5 = Z.D.a()
            float r6 = Y.c.d(r2)
            float r6 = -r6
            float r7 = Y.c.e(r2)
            float r7 = -r7
            r8 = 0
            Z.D.h(r5, r6, r7, r8)
            Z.D.g(r4, r5)
            float[] r5 = Z.D.a()
            c0.d r1 = r1.f3784a
            float r6 = r1.J()
            float r7 = r1.u()
            Z.D.h(r5, r6, r7, r8)
            float r6 = r1.M()
            double r6 = (double) r6
            r9 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r6 = r6 * r9
            r11 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r6 = r6 / r11
            double r13 = java.lang.Math.cos(r6)
            float r13 = (float) r13
            double r6 = java.lang.Math.sin(r6)
            float r6 = (float) r6
            r7 = 1
            r14 = r5[r7]
            r15 = 2
            r16 = r5[r15]
            float r17 = r14 * r13
            float r18 = r16 * r6
            float r17 = r17 - r18
            float r14 = r14 * r6
            float r16 = r16 * r13
            float r16 = r16 + r14
            r14 = 5
            r18 = r5[r14]
            r19 = 6
            r20 = r5[r19]
            float r21 = r18 * r13
            float r22 = r20 * r6
            float r21 = r21 - r22
            float r18 = r18 * r6
            float r20 = r20 * r13
            float r20 = r20 + r18
            r18 = 9
            r22 = r5[r18]
            r23 = 10
            r24 = r5[r23]
            float r25 = r22 * r13
            float r26 = r24 * r6
            float r25 = r25 - r26
            float r22 = r22 * r6
            float r24 = r24 * r13
            float r24 = r24 + r22
            r22 = 13
            r26 = r5[r22]
            r27 = 14
            r28 = r5[r27]
            float r29 = r26 * r13
            float r30 = r28 * r6
            float r29 = r29 - r30
            float r26 = r26 * r6
            float r28 = r28 * r13
            float r28 = r28 + r26
            r5[r7] = r17
            r5[r15] = r16
            r5[r14] = r21
            r5[r19] = r20
            r5[r18] = r25
            r5[r23] = r24
            r5[r22] = r29
            r5[r27] = r28
            float r6 = r1.x()
            double r6 = (double) r6
            double r6 = r6 * r9
            double r6 = r6 / r11
            double r9 = java.lang.Math.cos(r6)
            float r9 = (float) r9
            double r6 = java.lang.Math.sin(r6)
            float r6 = (float) r6
            r7 = 0
            r10 = r5[r7]
            r11 = r5[r15]
            float r12 = r10 * r9
            float r13 = r11 * r6
            float r13 = r13 + r12
            float r10 = -r10
            float r10 = r10 * r6
            float r11 = r11 * r9
            float r11 = r11 + r10
            r10 = 4
            r12 = r5[r10]
            r14 = r5[r19]
            float r16 = r12 * r9
            float r17 = r14 * r6
            float r17 = r17 + r16
            float r12 = -r12
            float r12 = r12 * r6
            float r14 = r14 * r9
            float r14 = r14 + r12
            r12 = 8
            r8 = r5[r12]
            r18 = r5[r23]
            float r20 = r8 * r9
            float r21 = r18 * r6
            float r21 = r21 + r20
            float r8 = -r8
            float r8 = r8 * r6
            float r18 = r18 * r9
            float r18 = r18 + r8
            r8 = 12
            r12 = r5[r8]
            r22 = r5[r27]
            float r24 = r12 * r9
            float r25 = r22 * r6
            float r25 = r25 + r24
            float r12 = -r12
            float r12 = r12 * r6
            float r22 = r22 * r9
            float r22 = r22 + r12
            r5[r7] = r13
            r5[r15] = r11
            r5[r10] = r17
            r5[r19] = r14
            r6 = 8
            r5[r6] = r21
            r5[r23] = r18
            r5[r8] = r25
            r5[r27] = r22
            float r6 = r1.E()
            Z.D.e(r5, r6)
            float r6 = r1.r()
            float r1 = r1.C()
            r7 = 1065353216(0x3f800000, float:1.0)
            Z.D.f(r5, r6, r1, r7)
            Z.D.g(r4, r5)
            float[] r1 = Z.D.a()
            float r5 = Y.c.d(r2)
            float r2 = Y.c.e(r2)
            r3 = 0
            Z.D.h(r1, r5, r2, r3)
            Z.D.g(r4, r1)
            return r4
    }
}
