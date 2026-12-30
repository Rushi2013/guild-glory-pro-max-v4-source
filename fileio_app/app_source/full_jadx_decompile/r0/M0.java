package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class M0 implements q0.e0 {

    /* renamed from: d  reason: collision with root package name */
    public final r0.C0851w f6651d;

    /* renamed from: e  reason: collision with root package name */
    public D.C0075z f6652e;

    /* renamed from: f  reason: collision with root package name */
    public A.K f6653f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6654g;

    /* renamed from: h  reason: collision with root package name */
    public final r0.E0 f6655h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6656i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6657j;

    /* renamed from: k  reason: collision with root package name */
    public Z.C0206g f6658k;

    /* renamed from: l  reason: collision with root package name */
    public final r0.B0 f6659l;

    /* renamed from: m  reason: collision with root package name */
    public final Z.C0216q f6660m;

    /* renamed from: n  reason: collision with root package name */
    public long f6661n;

    /* renamed from: o  reason: collision with root package name */
    public final r0.InterfaceC0837o0 f6662o;

    /* renamed from: p  reason: collision with root package name */
    public int f6663p;

    public M0(r0.C0851w r1, D.C0075z r2, A.K r3) {
            r0 = this;
            r0.<init>()
            r0.f6651d = r1
            r0.f6652e = r2
            r0.f6653f = r3
            r0.E0 r2 = new r0.E0
            r2.<init>()
            r0.f6655h = r2
            r0.B0 r2 = new r0.B0
            r0.H r3 = r0.H.f6598h
            r2.<init>(r3)
            r0.f6659l = r2
            Z.q r2 = new Z.q
            r2.<init>()
            r0.f6660m = r2
            long r2 = Z.T.f3252b
            r0.f6661n = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 < r3) goto L30
            r0.K0 r1 = new r0.K0
            r1.<init>()
            goto L36
        L30:
            r0.I0 r2 = new r0.I0
            r2.<init>(r1)
            r1 = r2
        L36:
            r1.I()
            r2 = 0
            r1.E(r2)
            r0.f6662o = r1
            return
    }

    @Override // q0.e0
    public final void a(Z.InterfaceC0215p r10, c0.C0289b r11) {
            r9 = this;
            android.graphics.Canvas r0 = Z.AbstractC0203d.a(r10)
            boolean r11 = r0.isHardwareAccelerated()
            r6 = 0
            r0.o0 r7 = r9.f6662o
            if (r11 == 0) goto L2c
            r9.g()
            float r11 = r7.K()
            r1 = 0
            int r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r11 <= 0) goto L1a
            r6 = 1
        L1a:
            r9.f6657j = r6
            if (r6 == 0) goto L21
            r10.o()
        L21:
            r7.y(r0)
            boolean r11 = r9.f6657j
            if (r11 == 0) goto L91
            r10.j()
            goto L91
        L2c:
            int r11 = r7.A()
            float r11 = (float) r11
            int r1 = r7.z()
            float r8 = (float) r1
            int r1 = r7.u()
            float r3 = (float) r1
            int r1 = r7.t()
            float r4 = (float) r1
            float r1 = r7.a()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L63
            Z.g r1 = r9.f6658k
            if (r1 != 0) goto L54
            Z.g r1 = Z.J.g()
            r9.f6658k = r1
        L54:
            float r2 = r7.a()
            r1.c(r2)
            android.graphics.Paint r5 = r1.f3265a
            r1 = r11
            r2 = r8
            r0.saveLayer(r1, r2, r3, r4, r5)
            goto L66
        L63:
            r10.h()
        L66:
            r10.q(r11, r8)
            r0.B0 r11 = r9.f6659l
            float[] r11 = r11.b(r7)
            r10.n(r11)
            boolean r11 = r7.v()
            if (r11 != 0) goto L7e
            boolean r11 = r7.x()
            if (r11 == 0) goto L83
        L7e:
            r0.E0 r11 = r9.f6655h
            r11.a(r10)
        L83:
            D.z r11 = r9.f6652e
            if (r11 == 0) goto L8b
            r0 = 0
            r11.invoke(r10, r0)
        L8b:
            r10.b()
            r9.m(r6)
        L91:
            return
    }

    @Override // q0.e0
    public final void b(Z.L r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.f3207d
            int r3 = r0.f6663p
            r2 = r2 | r3
            r3 = r2 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L11
            long r4 = r1.f3220q
            r0.f6661n = r4
        L11:
            r0.o0 r4 = r0.f6662o
            boolean r5 = r4.v()
            r6 = 1
            r0.E0 r7 = r0.f6655h
            r8 = 0
            if (r5 == 0) goto L23
            boolean r5 = r7.f6581g
            if (r5 == 0) goto L23
            r5 = r6
            goto L24
        L23:
            r5 = r8
        L24:
            r9 = r2 & 1
            if (r9 == 0) goto L2d
            float r9 = r1.f3208e
            r4.m(r9)
        L2d:
            r9 = r2 & 2
            if (r9 == 0) goto L36
            float r9 = r1.f3209f
            r4.e(r9)
        L36:
            r9 = r2 & 4
            if (r9 == 0) goto L3f
            float r9 = r1.f3210g
            r4.d(r9)
        L3f:
            r9 = r2 & 8
            if (r9 == 0) goto L48
            float r9 = r1.f3211h
            r4.c(r9)
        L48:
            r9 = r2 & 16
            if (r9 == 0) goto L51
            float r9 = r1.f3212i
            r4.j(r9)
        L51:
            r9 = r2 & 32
            if (r9 == 0) goto L5a
            float r9 = r1.f3213j
            r4.r(r9)
        L5a:
            r9 = r2 & 64
            if (r9 == 0) goto L67
            long r9 = r1.f3214k
            int r9 = Z.J.B(r9)
            r4.L(r9)
        L67:
            r9 = r2 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L74
            long r9 = r1.f3215l
            int r9 = Z.J.B(r9)
            r4.G(r9)
        L74:
            r9 = r2 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L7d
            float r9 = r1.f3218o
            r4.i(r9)
        L7d:
            r9 = r2 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L86
            float r9 = r1.f3216m
            r4.n(r9)
        L86:
            r9 = r2 & 512(0x200, float:7.17E-43)
            if (r9 == 0) goto L8f
            float r9 = r1.f3217n
            r4.b(r9)
        L8f:
            r9 = r2 & 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L98
            float r9 = r1.f3219p
            r4.k(r9)
        L98:
            if (r3 == 0) goto Lb8
            long r9 = r0.f6661n
            float r3 = Z.T.b(r9)
            int r9 = r4.f()
            float r9 = (float) r9
            float r3 = r3 * r9
            r4.D(r3)
            long r9 = r0.f6661n
            float r3 = Z.T.c(r9)
            int r9 = r4.h()
            float r9 = (float) r9
            float r3 = r3 * r9
            r4.q(r3)
        Lb8:
            boolean r3 = r1.f3222s
            E0.a r9 = Z.J.f3203a
            if (r3 == 0) goto Lc4
            Z.O r3 = r1.f3221r
            if (r3 == r9) goto Lc4
            r3 = r6
            goto Lc5
        Lc4:
            r3 = r8
        Lc5:
            r10 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r10 == 0) goto Lda
            r4.B(r3)
            boolean r10 = r1.f3222s
            if (r10 == 0) goto Ld6
            Z.O r10 = r1.f3221r
            if (r10 != r9) goto Ld6
            r9 = r6
            goto Ld7
        Ld6:
            r9 = r8
        Ld7:
            r4.E(r9)
        Lda:
            r9 = 131072(0x20000, float:1.83671E-40)
            r9 = r9 & r2
            if (r9 == 0) goto Le2
            r4.g()
        Le2:
            r9 = 32768(0x8000, float:4.5918E-41)
            r9 = r9 & r2
            if (r9 == 0) goto Led
            int r9 = r1.f3223t
            r4.C(r9)
        Led:
            Z.H r11 = r1.f3227x
            float r12 = r1.f3210g
            float r14 = r1.f3213j
            long r9 = r1.f3224u
            r0.E0 r13 = r0.f6655h
            r15 = r9
            r10 = r13
            r13 = r3
            boolean r9 = r10.c(r11, r12, r13, r14, r15)
            boolean r10 = r7.f6580f
            if (r10 == 0) goto L109
            android.graphics.Outline r10 = r7.b()
            r4.F(r10)
        L109:
            if (r3 == 0) goto L110
            boolean r3 = r7.f6581g
            if (r3 == 0) goto L110
            r8 = r6
        L110:
            r0.w r3 = r0.f6651d
            if (r5 != r8) goto L129
            if (r8 == 0) goto L119
            if (r9 == 0) goto L119
            goto L129
        L119:
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 26
            if (r5 < r6) goto L125
            r0.t1 r5 = r0.t1.f6894a
            r5.a(r3)
            goto L137
        L125:
            r3.invalidate()
            goto L137
        L129:
            boolean r5 = r0.f6654g
            if (r5 != 0) goto L137
            boolean r5 = r0.f6656i
            if (r5 != 0) goto L137
            r3.invalidate()
            r0.m(r6)
        L137:
            boolean r3 = r0.f6657j
            if (r3 != 0) goto L14b
            float r3 = r4.K()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L14b
            A.K r3 = r0.f6653f
            if (r3 == 0) goto L14b
            r3.invoke()
        L14b:
            r2 = r2 & 7963(0x1f1b, float:1.1159E-41)
            if (r2 == 0) goto L154
            r0.B0 r2 = r0.f6659l
            r2.c()
        L154:
            int r1 = r1.f3207d
            r0.f6663p = r1
            return
    }

    @Override // q0.e0
    public final void c(float[] r3) {
            r2 = this;
            r0.B0 r0 = r2.f6659l
            r0.o0 r1 = r2.f6662o
            float[] r0 = r0.a(r1)
            if (r0 == 0) goto Ld
            Z.D.g(r3, r0)
        Ld:
            return
    }

    @Override // q0.e0
    public final void d() {
            r2 = this;
            r0.o0 r0 = r2.f6662o
            boolean r1 = r0.l()
            if (r1 == 0) goto Lb
            r0.o()
        Lb:
            r0 = 0
            r2.f6652e = r0
            r2.f6653f = r0
            r0 = 1
            r2.f6656i = r0
            r1 = 0
            r2.m(r1)
            r0.w r1 = r2.f6651d
            r1.B = r0
            r1.D(r2)
            return
    }

    @Override // q0.e0
    public final long e(long r3, boolean r5) {
            r2 = this;
            r0.o0 r0 = r2.f6662o
            r0.B0 r1 = r2.f6659l
            if (r5 == 0) goto L17
            float[] r5 = r1.a(r0)
            if (r5 == 0) goto L11
            long r3 = Z.D.b(r3, r5)
            goto L1f
        L11:
            r3 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            goto L1f
        L17:
            float[] r5 = r1.b(r0)
            long r3 = Z.D.b(r3, r5)
        L1f:
            return r3
    }

    @Override // q0.e0
    public final void f(long r7) {
            r6 = this;
            r0.o0 r0 = r6.f6662o
            int r1 = r0.A()
            int r2 = r0.z()
            r3 = 32
            long r3 = r7 >> r3
            int r3 = (int) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            if (r1 != r3) goto L1a
            if (r2 == r7) goto L3c
        L1a:
            if (r1 == r3) goto L20
            int r3 = r3 - r1
            r0.s(r3)
        L20:
            if (r2 == r7) goto L26
            int r7 = r7 - r2
            r0.w(r7)
        L26:
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 26
            r0.w r0 = r6.f6651d
            if (r7 < r8) goto L34
            r0.t1 r7 = r0.t1.f6894a
            r7.a(r0)
            goto L37
        L34:
            r0.invalidate()
        L37:
            r0.B0 r7 = r6.f6659l
            r7.c()
        L3c:
            return
    }

    @Override // q0.e0
    public final void g() {
            r5 = this;
            boolean r0 = r5.f6654g
            r0.o0 r1 = r5.f6662o
            if (r0 != 0) goto Lc
            boolean r0 = r1.l()
            if (r0 != 0) goto L32
        Lc:
            boolean r0 = r1.v()
            if (r0 == 0) goto L1e
            r0.E0 r0 = r5.f6655h
            boolean r2 = r0.f6581g
            if (r2 == 0) goto L1e
            r0.d()
            Z.I r0 = r0.f6579e
            goto L1f
        L1e:
            r0 = 0
        L1f:
            D.z r2 = r5.f6652e
            if (r2 == 0) goto L2e
            r0.x0 r3 = new r0.x0
            r4 = 1
            r3.<init>(r4, r2)
            Z.q r2 = r5.f6660m
            r1.p(r2, r0, r3)
        L2e:
            r0 = 0
            r5.m(r0)
        L32:
            return
    }

    @Override // q0.e0
    public final void h(long r5) {
            r4 = this;
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            long r1 = r4.f6661n
            float r6 = Z.T.b(r1)
            float r1 = (float) r0
            float r6 = r6 * r1
            r0.o0 r1 = r4.f6662o
            r1.D(r6)
            long r2 = r4.f6661n
            float r6 = Z.T.c(r2)
            float r2 = (float) r5
            float r6 = r6 * r2
            r1.q(r6)
            int r6 = r1.A()
            int r2 = r1.z()
            int r3 = r1.A()
            int r3 = r3 + r0
            int r0 = r1.z()
            int r0 = r0 + r5
            boolean r5 = r1.H(r6, r2, r3, r0)
            if (r5 == 0) goto L5b
            r0.E0 r5 = r4.f6655h
            android.graphics.Outline r5 = r5.b()
            r1.F(r5)
            boolean r5 = r4.f6654g
            if (r5 != 0) goto L56
            boolean r5 = r4.f6656i
            if (r5 != 0) goto L56
            r0.w r5 = r4.f6651d
            r5.invalidate()
            r5 = 1
            r4.m(r5)
        L56:
            r0.B0 r5 = r4.f6659l
            r5.c()
        L5b:
            return
    }

    @Override // q0.e0
    public final void i(float[] r3) {
            r2 = this;
            r0.B0 r0 = r2.f6659l
            r0.o0 r1 = r2.f6662o
            float[] r0 = r0.b(r1)
            Z.D.g(r3, r0)
            return
    }

    @Override // q0.e0
    public final void invalidate() {
            r1 = this;
            boolean r0 = r1.f6654g
            if (r0 != 0) goto L11
            boolean r0 = r1.f6656i
            if (r0 != 0) goto L11
            r0.w r0 = r1.f6651d
            r0.invalidate()
            r0 = 1
            r1.m(r0)
        L11:
            return
    }

    @Override // q0.e0
    public final boolean j(long r6) {
            r5 = this;
            float r0 = Y.c.d(r6)
            float r1 = Y.c.e(r6)
            r0.o0 r2 = r5.f6662o
            boolean r3 = r2.x()
            r4 = 1
            if (r3 == 0) goto L2f
            r6 = 0
            int r7 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r7 > 0) goto L2d
            int r7 = r2.f()
            float r7 = (float) r7
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L2d
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 > 0) goto L2d
            int r6 = r2.h()
            float r6 = (float) r6
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L2d
            goto L2e
        L2d:
            r4 = 0
        L2e:
            return r4
        L2f:
            boolean r0 = r2.v()
            if (r0 == 0) goto L4e
            r0.E0 r0 = r5.f6655h
            boolean r1 = r0.f6587m
            if (r1 != 0) goto L3c
            goto L4e
        L3c:
            Z.H r0 = r0.f6577c
            if (r0 != 0) goto L41
            goto L4e
        L41:
            float r1 = Y.c.d(r6)
            float r6 = Y.c.e(r6)
            r7 = 0
            boolean r4 = r0.Q.j(r0, r1, r6, r7, r7)
        L4e:
            return r4
    }

    @Override // q0.e0
    public final void k(D.C0075z r3, A.K r4) {
            r2 = this;
            r0 = 0
            r2.m(r0)
            r2.f6656i = r0
            r2.f6657j = r0
            long r0 = Z.T.f3252b
            r2.f6661n = r0
            r2.f6652e = r3
            r2.f6653f = r4
            return
    }

    @Override // q0.e0
    public final void l(Y.b r3, boolean r4) {
            r2 = this;
            r0.o0 r0 = r2.f6662o
            r0.B0 r1 = r2.f6659l
            if (r4 == 0) goto L1a
            float[] r4 = r1.a(r0)
            if (r4 != 0) goto L16
            r4 = 0
            r3.f3089a = r4
            r3.f3090b = r4
            r3.f3091c = r4
            r3.f3092d = r4
            goto L21
        L16:
            Z.D.c(r4, r3)
            goto L21
        L1a:
            float[] r4 = r1.b(r0)
            Z.D.c(r4, r3)
        L21:
            return
    }

    public final void m(boolean r2) {
            r1 = this;
            boolean r0 = r1.f6654g
            if (r2 == r0) goto Lb
            r1.f6654g = r2
            r0.w r0 = r1.f6651d
            r0.v(r1, r2)
        Lb:
            return
    }
}
