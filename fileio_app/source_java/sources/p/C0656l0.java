package p;
/* renamed from: p.l0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0656l0 extends q0.AbstractC0761m implements q0.b0, X.n, i0.d, q0.m0, q0.k0, q0.InterfaceC0759k {

    /* renamed from: A  reason: collision with root package name */
    public n.c0 f5804A;
    public p.C0657m B;

    /* renamed from: C  reason: collision with root package name */
    public final F0.n f5805C;

    /* renamed from: D  reason: collision with root package name */
    public final p.V f5806D;

    /* renamed from: E  reason: collision with root package name */
    public final p.C0657m f5807E;

    /* renamed from: F  reason: collision with root package name */
    public final p.C0673u0 f5808F;

    /* renamed from: G  reason: collision with root package name */
    public final p.C0638c0 f5809G;

    /* renamed from: H  reason: collision with root package name */
    public final p.C0653k f5810H;

    /* renamed from: I  reason: collision with root package name */
    public p.C0633a f5811I;

    /* renamed from: J  reason: collision with root package name */
    public D.C0075z f5812J;

    /* renamed from: K  reason: collision with root package name */
    public p.C0654k0 f5813K;

    /* renamed from: s  reason: collision with root package name */
    public p.EnumC0631N f5814s;

    /* renamed from: t  reason: collision with root package name */
    public p.C0641e f5815t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5816u;

    /* renamed from: v  reason: collision with root package name */
    public q.C0735i f5817v;

    /* renamed from: w  reason: collision with root package name */
    public O1.b f5818w;

    /* renamed from: x  reason: collision with root package name */
    public q.C0728b f5819x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f5820y;

    /* renamed from: z  reason: collision with root package name */
    public k0.C0392C f5821z;

    public C0656l0(n.c0 r13, p.InterfaceC0639d r14, p.C0657m r15, p.EnumC0631N r16, p.InterfaceC0658m0 r17, q.C0735i r18, boolean r19, boolean r20) {
            r12 = this;
            r0 = r12
            r8 = r16
            r9 = r19
            p.e r1 = p.C0641e.f5750g
            r12.<init>()
            r0.f5814s = r8
            r0.f5815t = r1
            r0.f5816u = r9
            r1 = r18
            r0.f5817v = r1
            r1 = r13
            r0.f5804A = r1
            r1 = r15
            r0.B = r1
            F0.n r10 = new F0.n
            r1 = 11
            r10.<init>(r1)
            r0.f5805C = r10
            p.V r1 = new p.V
            r1.<init>()
            r1.f5705q = r9
            r12.w0(r1)
            r0.f5806D = r1
            p.m r1 = new p.m
            A.Z r2 = new A.Z
            p.Y r3 = androidx.compose.foundation.gestures.a.f3457c
            r2.<init>(r3)
            m.u r3 = new m.u
            r3.<init>(r2)
            r1.<init>(r3)
            r0.f5807E = r1
            n.c0 r3 = r0.f5804A
            p.m r2 = r0.B
            if (r2 != 0) goto L4a
            r4 = r1
            goto L4b
        L4a:
            r4 = r2
        L4b:
            p.u0 r11 = new p.u0
            r1 = r11
            r2 = r17
            r5 = r16
            r6 = r20
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.f5808F = r11
            p.c0 r1 = new p.c0
            r1.<init>(r11, r9)
            r0.f5809G = r1
            p.k r2 = new p.k
            r3 = r14
            r4 = r20
            r2.<init>(r8, r11, r4, r14)
            r12.w0(r2)
            r0.f5810H = r2
            j0.e r3 = new j0.e
            r3.<init>(r1, r10)
            r12.w0(r3)
            X.t r1 = new X.t
            r1.<init>()
            r12.w0(r1)
            u.i r1 = new u.i
            r1.<init>()
            r1.f7331q = r2
            r12.w0(r1)
            n.H r1 = new n.H
            A.h0 r2 = new A.h0
            r3 = 23
            r2.<init>(r3, r12)
            r1.<init>()
            r1.f4952q = r2
            r12.w0(r1)
            return
    }

    public static final java.lang.Object A0(p.C0656l0 r6, p.C0670t r7, x1.c r8) {
            r6.getClass()
            boolean r0 = r8 instanceof p.C0625H
            if (r0 == 0) goto L16
            r0 = r8
            p.H r0 = (p.C0625H) r0
            int r1 = r0.f5612l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f5612l = r1
            goto L1b
        L16:
            p.H r0 = new p.H
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f5610j
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5612l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            q.b r6 = r0.f5609i
            p.t r7 = r0.f5608h
            p.l0 r0 = r0.f5607g
            Y.d.o0(r8)
            goto L7a
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            p.t r7 = r0.f5608h
            p.l0 r6 = r0.f5607g
            Y.d.o0(r8)
            goto L60
        L43:
            Y.d.o0(r8)
            q.b r8 = r6.f5819x
            if (r8 == 0) goto L60
            q.i r2 = r6.f5817v
            if (r2 == 0) goto L60
            q.a r5 = new q.a
            r5.<init>(r8)
            r0.f5607g = r6
            r0.f5608h = r7
            r0.f5612l = r4
            java.lang.Object r8 = r2.a(r5, r0)
            if (r8 != r1) goto L60
            goto L82
        L60:
            q.b r8 = new q.b
            r8.<init>()
            q.i r2 = r6.f5817v
            if (r2 == 0) goto L7c
            r0.f5607g = r6
            r0.f5608h = r7
            r0.f5609i = r8
            r0.f5612l = r3
            java.lang.Object r0 = r2.a(r8, r0)
            if (r0 != r1) goto L78
            goto L82
        L78:
            r0 = r6
            r6 = r8
        L7a:
            r8 = r6
            r6 = r0
        L7c:
            r6.f5819x = r8
            long r6 = r7.f5862a
            r1.m r1 = r1.C0871m.f7018a
        L82:
            return r1
    }

    public static final java.lang.Object B0(p.C0656l0 r5, p.C0672u r6, x1.c r7) {
            r5.getClass()
            boolean r0 = r7 instanceof p.C0626I
            if (r0 == 0) goto L16
            r0 = r7
            p.I r0 = (p.C0626I) r0
            int r1 = r0.f5621k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f5621k = r1
            goto L1b
        L16:
            p.I r0 = new p.I
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f5619i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5621k
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            p.u r6 = r0.f5618h
            p.l0 r5 = r0.f5617g
            Y.d.o0(r7)
            goto L53
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            Y.d.o0(r7)
            q.b r7 = r5.f5819x
            if (r7 == 0) goto L56
            q.i r2 = r5.f5817v
            if (r2 == 0) goto L53
            q.c r4 = new q.c
            r4.<init>(r7)
            r0.f5617g = r5
            r0.f5618h = r6
            r0.f5621k = r3
            java.lang.Object r7 = r2.a(r4, r0)
            if (r7 != r1) goto L53
            goto L5d
        L53:
            r7 = 0
            r5.f5819x = r7
        L56:
            long r6 = r6.f5867a
            r5.D0(r6)
            r1.m r1 = r1.C0871m.f7018a
        L5d:
            return r1
    }

    public static final java.lang.Object z0(p.C0656l0 r5, x1.c r6) {
            r5.getClass()
            boolean r0 = r6 instanceof p.C0624G
            if (r0 == 0) goto L16
            r0 = r6
            p.G r0 = (p.C0624G) r0
            int r1 = r0.f5604j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f5604j = r1
            goto L1b
        L16:
            p.G r0 = new p.G
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f5602h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5604j
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            p.l0 r5 = r0.f5601g
            Y.d.o0(r6)
            goto L4f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            Y.d.o0(r6)
            q.b r6 = r5.f5819x
            if (r6 == 0) goto L52
            q.i r2 = r5.f5817v
            if (r2 == 0) goto L4f
            q.a r4 = new q.a
            r4.<init>(r6)
            r0.f5601g = r5
            r0.f5604j = r3
            java.lang.Object r6 = r2.a(r4, r0)
            if (r6 != r1) goto L4f
            goto L59
        L4f:
            r6 = 0
            r5.f5819x = r6
        L52:
            r0 = 0
            r5.D0(r0)
            r1.m r1 = r1.C0871m.f7018a
        L59:
            return r1
    }

    @Override // q0.m0
    public final void C(x0.i r5) {
            r4 = this;
            boolean r0 = r4.f5816u
            r1 = 0
            if (r0 == 0) goto L1d
            D.z r0 = r4.f5812J
            if (r0 == 0) goto Ld
            p.k0 r0 = r4.f5813K
            if (r0 != 0) goto L1d
        Ld:
            D.z r0 = new D.z
            r2 = 9
            r0.<init>(r2, r4)
            r4.f5812J = r0
            p.k0 r0 = new p.k0
            r0.<init>(r4, r1)
            r4.f5813K = r0
        L1d:
            D.z r0 = r4.f5812J
            if (r0 == 0) goto L2d
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.h.f7802d
            x0.a r3 = new x0.a
            r3.<init>(r1, r0)
            r5.c(r2, r3)
        L2d:
            p.k0 r0 = r4.f5813K
            if (r0 == 0) goto L38
            J1.d[] r1 = x0.r.f7886a
            x0.s r1 = x0.h.f7803e
            r5.c(r1, r0)
        L38:
            return
    }

    public final void C0() {
            r3 = this;
            q.b r0 = r3.f5819x
            if (r0 == 0) goto L13
            q.i r1 = r3.f5817v
            if (r1 == 0) goto L10
            q.a r2 = new q.a
            r2.<init>(r0)
            r1.b(r2)
        L10:
            r0 = 0
            r3.f5819x = r0
        L13:
            return
    }

    public final void D0(long r4) {
            r3 = this;
            F0.n r0 = r3.f5805C
            java.lang.Object r0 = r0.f1268a
            D1.j r0 = (D1.j) r0
            java.lang.Object r0 = r0.invoke()
            M1.w r0 = (M1.InterfaceC0156w) r0
            if (r0 == 0) goto L1a
            p.e0 r1 = new p.e0
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 3
            r5 = 0
            M1.AbstractC0157x.p(r0, r2, r5, r1, r4)
            return
        L1a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."
            r4.<init>(r5)
            throw r4
    }

    @Override // q0.k0
    public final void N() {
            r1 = this;
            k0.C r0 = r1.f5821z
            if (r0 == 0) goto L7
            r0.N()
        L7:
            return
    }

    @Override // q0.k0
    public final void W(k0.C0401i r10, k0.EnumC0402j r11, long r12) {
            r9 = this;
            java.lang.Object r0 = r10.f4443a
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            r4 = 0
            if (r3 >= r1) goto L43
            java.lang.Object r5 = r0.get(r3)
            k0.s r5 = (k0.s) r5
            p.e r6 = r9.f5815t
            java.lang.Object r5 = r6.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L40
            boolean r0 = r9.f5816u
            if (r0 == 0) goto L38
            k0.C r0 = r9.f5821z
            if (r0 != 0) goto L38
            p.F r0 = new p.F
            r0.<init>(r9, r4)
            k0.i r1 = k0.w.f4487a
            k0.C r1 = new k0.C
            r1.<init>(r4, r4, r4, r0)
            r9.w0(r1)
            r9.f5821z = r1
        L38:
            k0.C r0 = r9.f5821z
            if (r0 == 0) goto L43
            r0.W(r10, r11, r12)
            goto L43
        L40:
            int r3 = r3 + 1
            goto L8
        L43:
            k0.j r12 = k0.EnumC0402j.f4447e
            if (r11 != r12) goto Lc3
            int r11 = r10.f4445c
            r12 = 6
            boolean r11 = k0.q.d(r11, r12)
            if (r11 == 0) goto Lc3
            java.lang.Object r10 = r10.f4443a
            int r11 = r10.size()
            r12 = r2
        L57:
            if (r12 >= r11) goto L69
            java.lang.Object r13 = r10.get(r12)
            k0.s r13 = (k0.s) r13
            boolean r13 = r13.b()
            if (r13 == 0) goto L66
            goto Lc3
        L66:
            int r12 = r12 + 1
            goto L57
        L69:
            p.a r11 = r9.f5811I
            D1.i.b(r11)
            q0.D r11 = q0.AbstractC0754f.t(r9)
            L0.b r11 = r11.f6115t
            Y.c r12 = new Y.c
            r0 = 0
            r12.<init>(r0)
            int r13 = r10.size()
            r0 = r2
        L80:
            long r5 = r12.f3093a
            if (r0 >= r13) goto L98
            java.lang.Object r12 = r10.get(r0)
            k0.s r12 = (k0.s) r12
            long r7 = r12.f4468j
            long r5 = Y.c.h(r5, r7)
            Y.c r12 = new Y.c
            r12.<init>(r5)
            int r0 = r0 + 1
            goto L80
        L98:
            r12 = 64
            float r12 = (float) r12
            float r11 = r11.H(r12)
            float r11 = -r11
            long r11 = Y.c.i(r11, r5)
            M1.w r13 = r9.k0()
            p.i0 r0 = new p.i0
            r0.<init>(r9, r11, r4)
            r11 = 3
            M1.AbstractC0157x.p(r13, r4, r2, r0, r11)
            int r11 = r10.size()
        Lb5:
            if (r2 >= r11) goto Lc3
            java.lang.Object r12 = r10.get(r2)
            k0.s r12 = (k0.s) r12
            r12.a()
            int r2 = r2 + 1
            goto Lb5
        Lc3:
            return
    }

    @Override // q0.b0
    public final void g0() {
            r2 = this;
            p.E r0 = new p.E
            r1 = 2
            r0.<init>(r2, r1)
            q0.AbstractC0754f.q(r2, r0)
            return
    }

    @Override // X.n
    public final void h0(X.k r2) {
            r1 = this;
            r0 = 0
            r2.b(r0)
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // i0.d
    public final boolean n(android.view.KeyEvent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // S.p
    public final void o0() {
            r2 = this;
            p.E r0 = new p.E
            r1 = 2
            r0.<init>(r2, r1)
            q0.AbstractC0754f.q(r2, r0)
            p.a r0 = p.C0633a.f5729a
            r2.f5811I = r0
            return
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            r0 = 0
            r1.f5820y = r0
            r1.C0()
            return
    }

    @Override // i0.d
    public final boolean r(android.view.KeyEvent r9) {
            r8 = this;
            boolean r0 = r8.f5816u
            r1 = 0
            if (r0 == 0) goto L92
            long r2 = i0.c.u(r9)
            long r4 = i0.C0367a.f4202l
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 != 0) goto L21
            int r0 = r9.getKeyCode()
            long r2 = Y.d.u(r0)
            long r4 = i0.C0367a.f4201k
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L92
        L21:
            int r0 = i0.c.A(r9)
            r2 = 2
            boolean r0 = Y.h.o(r0, r2)
            if (r0 == 0) goto L92
            boolean r0 = r9.isCtrlPressed()
            if (r0 != 0) goto L92
            p.u0 r0 = r8.f5808F
            p.N r0 = r0.f5871d
            p.N r2 = p.EnumC0631N.f5646d
            r3 = 1
            if (r0 != r2) goto L3d
            r0 = r3
            goto L3e
        L3d:
            r0 = r1
        L3e:
            r2 = 0
            p.k r4 = r8.f5810H
            if (r0 == 0) goto L65
            long r4 = r4.f5793y
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r0 = (int) r4
            int r9 = r9.getKeyCode()
            long r4 = Y.d.u(r9)
            long r6 = i0.C0367a.f4201k
            boolean r9 = i0.C0367a.a(r4, r6)
            if (r9 == 0) goto L5e
            float r9 = (float) r0
            goto L60
        L5e:
            float r9 = (float) r0
            float r9 = -r9
        L60:
            long r4 = Y.d.z(r2, r9)
            goto L83
        L65:
            long r4 = r4.f5793y
            r0 = 32
            long r4 = r4 >> r0
            int r0 = (int) r4
            int r9 = r9.getKeyCode()
            long r4 = Y.d.u(r9)
            long r6 = i0.C0367a.f4201k
            boolean r9 = i0.C0367a.a(r4, r6)
            if (r9 == 0) goto L7d
            float r9 = (float) r0
            goto L7f
        L7d:
            float r9 = (float) r0
            float r9 = -r9
        L7f:
            long r4 = Y.d.z(r9, r2)
        L83:
            M1.w r9 = r8.k0()
            p.g0 r0 = new p.g0
            r2 = 0
            r0.<init>(r8, r4, r2)
            r4 = 3
            M1.AbstractC0157x.p(r9, r2, r1, r0, r4)
            r1 = r3
        L92:
            return r1
    }
}
