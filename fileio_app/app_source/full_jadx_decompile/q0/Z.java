package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class Z extends q0.N implements o0.InterfaceC0528D, o0.InterfaceC0564p, q0.g0 {

    /* renamed from: H  reason: collision with root package name */
    public static final Z.L f6253H = null;

    /* renamed from: I  reason: collision with root package name */
    public static final q0.C0768u f6254I = null;

    /* renamed from: J  reason: collision with root package name */
    public static final float[] f6255J = null;

    /* renamed from: K  reason: collision with root package name */
    public static final q0.C0752d f6256K = null;

    /* renamed from: L  reason: collision with root package name */
    public static final q0.C0752d f6257L = null;

    /* renamed from: A  reason: collision with root package name */
    public float f6258A;
    public Y.b B;

    /* renamed from: C  reason: collision with root package name */
    public q0.C0768u f6259C;

    /* renamed from: D  reason: collision with root package name */
    public final D.C0075z f6260D;

    /* renamed from: E  reason: collision with root package name */
    public final A.K f6261E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f6262F;

    /* renamed from: G  reason: collision with root package name */
    public q0.e0 f6263G;

    /* renamed from: o  reason: collision with root package name */
    public final q0.C0743D f6264o;

    /* renamed from: p  reason: collision with root package name */
    public q0.Z f6265p;

    /* renamed from: q  reason: collision with root package name */
    public q0.Z f6266q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6267r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f6268s;

    /* renamed from: t  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f6269t;

    /* renamed from: u  reason: collision with root package name */
    public L0.b f6270u;

    /* renamed from: v  reason: collision with root package name */
    public L0.k f6271v;

    /* renamed from: w  reason: collision with root package name */
    public float f6272w;

    /* renamed from: x  reason: collision with root package name */
    public o0.InterfaceC0530F f6273x;

    /* renamed from: y  reason: collision with root package name */
    public java.util.LinkedHashMap f6274y;

    /* renamed from: z  reason: collision with root package name */
    public long f6275z;

    static {
            Z.L r0 = new Z.L
            r0.<init>()
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f3208e = r1
            r0.f3209f = r1
            r0.f3210g = r1
            long r1 = Z.B.f3192a
            r0.f3214k = r1
            r0.f3215l = r1
            r1 = 1090519040(0x41000000, float:8.0)
            r0.f3219p = r1
            long r1 = Z.T.f3252b
            r0.f3220q = r1
            E0.a r1 = Z.J.f3203a
            r0.f3221r = r1
            r1 = 0
            r0.f3223t = r1
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.f3224u = r1
            L0.c r1 = a.AbstractC0220a.b()
            r0.f3225v = r1
            L0.k r1 = L0.k.f1917d
            r0.f3226w = r1
            q0.Z.f6253H = r0
            q0.u r0 = new q0.u
            r0.<init>()
            q0.Z.f6254I = r0
            float[] r0 = Z.D.a()
            q0.Z.f6255J = r0
            q0.d r0 = new q0.d
            r1 = 1
            r0.<init>(r1)
            q0.Z.f6256K = r0
            q0.d r0 = new q0.d
            r1 = 2
            r0.<init>(r1)
            q0.Z.f6257L = r0
            return
    }

    public Z(q0.C0743D r3) {
            r2 = this;
            r2.<init>()
            r2.f6264o = r3
            L0.b r0 = r3.f6115t
            r2.f6270u = r0
            L0.k r3 = r3.f6116u
            r2.f6271v = r3
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            r2.f6272w = r3
            r0 = 0
            r2.f6275z = r0
            D.z r3 = new D.z
            r0 = 10
            r3.<init>(r0, r2)
            r2.f6260D = r3
            A.K r3 = new A.K
            r0 = 25
            r3.<init>(r0, r2)
            r2.f6261E = r3
            return
    }

    public static q0.Z Z0(o0.InterfaceC0564p r1) {
            boolean r0 = r1 instanceof o0.C0527C
            if (r0 == 0) goto L8
            r0 = r1
            o0.C r0 = (o0.C0527C) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L11
            q0.O r0 = r0.f5231d
            q0.Z r0 = r0.f6212o
            if (r0 != 0) goto L19
        L11:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"
            D1.i.c(r1, r0)
            r0 = r1
            q0.Z r0 = (q0.Z) r0
        L19:
            return r0
    }

    public final void A0(Z.InterfaceC0215p r6, c0.C0289b r7) {
            r5 = this;
            q0.e0 r0 = r5.f6263G
            if (r0 == 0) goto L8
            r0.a(r6, r7)
            goto L23
        L8:
            long r0 = r5.f6275z
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = (float) r0
            r6.q(r2, r0)
            r5.C0(r6, r7)
            float r7 = -r2
            float r0 = -r0
            r6.q(r7, r0)
        L23:
            return
    }

    public final void B0(Z.InterfaceC0215p r11, Z.C0206g r12) {
            r10 = this;
            long r0 = r10.f5241f
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            r3 = 1056964608(0x3f000000, float:0.5)
            float r7 = r2 - r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = (float) r0
            float r8 = r0 - r3
            r11.getClass()
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1056964608(0x3f000000, float:0.5)
            r4 = r11
            r9 = r12
            r4.m(r5, r6, r7, r8, r9)
            return
    }

    public final void C0(Z.InterfaceC0215p r15, c0.C0289b r16) {
            r14 = this;
            r7 = r14
            r8 = 4
            S.p r0 = r14.J0(r8)
            if (r0 != 0) goto Ld
            r14.U0(r15, r16)
            goto L76
        Ld:
            q0.D r1 = r7.f6264o
            r1.getClass()
            q0.f0 r1 = q0.AbstractC0746G.a(r1)
            r0.w r1 = (r0.C0851w) r1
            q0.F r9 = r1.getSharedDrawScope()
            long r1 = r7.f5241f
            long r10 = i0.c.I(r1)
            r9.getClass()
            r12 = 0
            r13 = r12
        L27:
            if (r0 == 0) goto L76
            boolean r1 = r0 instanceof q0.InterfaceC0763o
            if (r1 == 0) goto L3a
            r5 = r0
            q0.o r5 = (q0.InterfaceC0763o) r5
            r0 = r9
            r1 = r15
            r2 = r10
            r4 = r14
            r6 = r16
            r0.c(r1, r2, r4, r5, r6)
            goto L71
        L3a:
            int r1 = r0.f2863f
            r1 = r1 & r8
            if (r1 == 0) goto L71
            boolean r1 = r0 instanceof q0.AbstractC0761m
            if (r1 == 0) goto L71
            r1 = r0
            q0.m r1 = (q0.AbstractC0761m) r1
            S.p r1 = r1.f6326r
            r2 = 0
        L49:
            r3 = 1
            if (r1 == 0) goto L6e
            int r4 = r1.f2863f
            r4 = r4 & r8
            if (r4 == 0) goto L6b
            int r2 = r2 + 1
            if (r2 != r3) goto L57
            r0 = r1
            goto L6b
        L57:
            if (r13 != 0) goto L62
            I.d r13 = new I.d
            r3 = 16
            S.p[] r3 = new S.p[r3]
            r13.<init>(r3)
        L62:
            if (r0 == 0) goto L68
            r13.b(r0)
            r0 = r12
        L68:
            r13.b(r1)
        L6b:
            S.p r1 = r1.f2866i
            goto L49
        L6e:
            if (r2 != r3) goto L71
            goto L27
        L71:
            S.p r0 = q0.AbstractC0754f.f(r13)
            goto L27
        L76:
            return
    }

    public abstract void D0();

    public final q0.Z E0(q0.Z r6) {
            r5 = this;
            q0.D r0 = r6.f6264o
            q0.D r1 = r5.f6264o
            if (r0 != r1) goto L2c
            S.p r0 = r6.I0()
            S.p r1 = r5.I0()
            S.p r1 = r1.f2861d
            boolean r2 = r1.f2873p
            if (r2 == 0) goto L25
            S.p r1 = r1.f2865h
        L16:
            if (r1 == 0) goto L24
            int r2 = r1.f2863f
            r2 = r2 & 2
            if (r2 == 0) goto L21
            if (r1 != r0) goto L21
            return r6
        L21:
            S.p r1 = r1.f2865h
            goto L16
        L24:
            return r5
        L25:
            java.lang.String r6 = "visitLocalAncestors called on an unattached node"
            Y.h.I(r6)
            r6 = 0
            throw r6
        L2c:
            int r2 = r0.f6108m
            int r3 = r1.f6108m
            if (r2 <= r3) goto L3a
            q0.D r0 = r0.s()
            D1.i.b(r0)
            goto L2c
        L3a:
            r2 = r1
        L3b:
            int r3 = r2.f6108m
            int r4 = r0.f6108m
            if (r3 <= r4) goto L49
            q0.D r2 = r2.s()
            D1.i.b(r2)
            goto L3b
        L49:
            if (r0 == r2) goto L60
            q0.D r0 = r0.s()
            q0.D r2 = r2.s()
            if (r0 == 0) goto L58
            if (r2 == 0) goto L58
            goto L49
        L58:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "layouts are not part of the same hierarchy"
            r6.<init>(r0)
            throw r6
        L60:
            if (r2 != r1) goto L64
            r6 = r5
            goto L6f
        L64:
            q0.D r1 = r6.f6264o
            if (r0 != r1) goto L69
            goto L6f
        L69:
            G.t r6 = r0.f6120y
            java.lang.Object r6 = r6.f1558c
            q0.t r6 = (q0.C0767t) r6
        L6f:
            return r6
    }

    public final long F0(long r5, boolean r7) {
            r4 = this;
            if (r7 != 0) goto L7
            boolean r7 = r4.f6206i
            if (r7 == 0) goto L7
            goto L25
        L7:
            long r0 = r4.f6275z
            float r7 = Y.c.d(r5)
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            float r7 = r7 - r2
            float r5 = Y.c.e(r5)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r6 = (int) r0
            float r6 = (float) r6
            float r5 = r5 - r6
            long r5 = Y.d.z(r7, r5)
        L25:
            q0.e0 r7 = r4.f6263G
            if (r7 == 0) goto L2e
            r0 = 1
            long r5 = r7.e(r5, r0)
        L2e:
            return r5
    }

    public abstract q0.O G0();

    public final long H0() {
            r3 = this;
            L0.b r0 = r3.f6270u
            q0.D r1 = r3.f6264o
            r0.W0 r1 = r1.f6117v
            long r1 = r1.g()
            long r0 = r0.B(r1)
            return r0
    }

    public abstract S.p I0();

    @Override // q0.g0
    public final boolean J() {
            r1 = this;
            q0.e0 r0 = r1.f6263G
            if (r0 == 0) goto L12
            boolean r0 = r1.f6267r
            if (r0 != 0) goto L12
            q0.D r0 = r1.f6264o
            boolean r0 = r0.D()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    public final S.p J0(int r4) {
            r3 = this;
            boolean r0 = q0.a0.h(r4)
            S.p r1 = r3.I0()
            if (r0 == 0) goto Lb
            goto L10
        Lb:
            S.p r1 = r1.f2865h
            if (r1 != 0) goto L10
            goto L26
        L10:
            S.p r0 = r3.K0(r0)
        L14:
            if (r0 == 0) goto L26
            int r2 = r0.f2864g
            r2 = r2 & r4
            if (r2 == 0) goto L26
            int r2 = r0.f2863f
            r2 = r2 & r4
            if (r2 == 0) goto L21
            return r0
        L21:
            if (r0 == r1) goto L26
            S.p r0 = r0.f2866i
            goto L14
        L26:
            r4 = 0
            return r4
    }

    public final S.p K0(boolean r3) {
            r2 = this;
            q0.D r0 = r2.f6264o
            G.t r0 = r0.f6120y
            java.lang.Object r1 = r0.f1559d
            q0.Z r1 = (q0.Z) r1
            if (r1 != r2) goto Lf
            java.lang.Object r3 = r0.f1561f
            S.p r3 = (S.p) r3
            goto L29
        Lf:
            r0 = 0
            if (r3 == 0) goto L21
            q0.Z r3 = r2.f6266q
            if (r3 == 0) goto L1f
            S.p r3 = r3.I0()
            if (r3 == 0) goto L1f
            S.p r3 = r3.f2866i
            goto L29
        L1f:
            r3 = r0
            goto L29
        L21:
            q0.Z r3 = r2.f6266q
            if (r3 == 0) goto L1f
            S.p r3 = r3.I0()
        L29:
            return r3
    }

    @Override // o0.InterfaceC0564p
    public final long L() {
            r2 = this;
            long r0 = r2.f5241f
            return r0
    }

    public final void L0(S.p r13, q0.C0752d r14, long r15, q0.r r17, boolean r18, boolean r19) {
            r12 = this;
            r9 = r13
            r10 = r17
            if (r9 != 0) goto L13
            r0 = r12
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r0.N0(r1, r2, r4, r5, r6)
            goto Laa
        L13:
            q0.X r11 = new q0.X
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r8 = r19
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = r19
            r10.b(r13, r0, r1, r11)
            q0.Z r0 = r9.f2868k
            if (r0 == 0) goto Laa
            r1 = 16
            boolean r2 = q0.a0.h(r1)
            S.p r0 = r0.K0(r2)
            r2 = 0
            if (r0 != 0) goto L3d
            goto La8
        L3d:
            boolean r3 = r0.f2873p
            if (r3 == 0) goto La8
            S.p r0 = r0.f2861d
            boolean r3 = r0.f2873p
            r4 = 0
            if (r3 == 0) goto La2
            int r3 = r0.f2864g
            r3 = r3 & r1
            if (r3 == 0) goto La8
        L4d:
            if (r0 == 0) goto La8
            int r3 = r0.f2863f
            r3 = r3 & r1
            if (r3 == 0) goto L9f
            r3 = r0
            r5 = r4
        L56:
            if (r3 == 0) goto L9f
            boolean r6 = r3 instanceof q0.k0
            if (r6 == 0) goto L65
            q0.k0 r3 = (q0.k0) r3
            boolean r3 = r3.w()
            if (r3 == 0) goto L9a
            goto Laa
        L65:
            int r6 = r3.f2863f
            r6 = r6 & r1
            if (r6 == 0) goto L9a
            boolean r6 = r3 instanceof q0.AbstractC0761m
            if (r6 == 0) goto L9a
            r6 = r3
            q0.m r6 = (q0.AbstractC0761m) r6
            S.p r6 = r6.f6326r
            r7 = r2
        L74:
            r8 = 1
            if (r6 == 0) goto L97
            int r9 = r6.f2863f
            r9 = r9 & r1
            if (r9 == 0) goto L94
            int r7 = r7 + 1
            if (r7 != r8) goto L82
            r3 = r6
            goto L94
        L82:
            if (r5 != 0) goto L8b
            I.d r5 = new I.d
            S.p[] r8 = new S.p[r1]
            r5.<init>(r8)
        L8b:
            if (r3 == 0) goto L91
            r5.b(r3)
            r3 = r4
        L91:
            r5.b(r6)
        L94:
            S.p r6 = r6.f2866i
            goto L74
        L97:
            if (r7 != r8) goto L9a
            goto L56
        L9a:
            S.p r3 = q0.AbstractC0754f.f(r5)
            goto L56
        L9f:
            S.p r0 = r0.f2866i
            goto L4d
        La2:
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            Y.h.I(r0)
            throw r4
        La8:
            r10.f6342h = r2
        Laa:
            return
    }

    @Override // o0.InterfaceC0564p
    public final long M(long r3) {
            r2 = this;
            S.p r0 = r2.I0()
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L17
            r2.R0()
            r0 = r2
        Lc:
            if (r0 == 0) goto L16
            r1 = 1
            long r3 = r0.a1(r3, r1)
            q0.Z r0 = r0.f6266q
            goto Lc
        L16:
            return r3
        L17:
            java.lang.String r3 = "LayoutCoordinate operations are only valid when isAttached is true"
            Y.h.I(r3)
            r3 = 0
            throw r3
    }

    public final void M0(q0.C0752d r18, long r19, q0.r r21, boolean r22, boolean r23) {
            r17 = this;
            r11 = r17
            r4 = r19
            r12 = r21
            r13 = r23
            int r0 = r18.a()
            S.p r14 = r11.J0(r0)
            boolean r0 = Y.d.Z(r19)
            if (r0 != 0) goto L17
            goto L27
        L17:
            q0.e0 r0 = r11.f6263G
            if (r0 == 0) goto L85
            boolean r1 = r11.f6268s
            if (r1 == 0) goto L85
            boolean r0 = r0.j(r4)
            if (r0 == 0) goto L27
            goto L85
        L27:
            if (r22 == 0) goto L12a
            long r0 = r17.H0()
            float r13 = r11.z0(r4, r0)
            boolean r0 = java.lang.Float.isInfinite(r13)
            if (r0 != 0) goto L12a
            boolean r0 = java.lang.Float.isNaN(r13)
            if (r0 != 0) goto L12a
            int r0 = r12.f6340f
            int r1 = s1.m.G(r21)
            if (r0 != r1) goto L46
            goto L55
        L46:
            r0 = 0
            long r0 = q0.AbstractC0754f.a(r13, r0)
            long r2 = r21.a()
            int r0 = q0.AbstractC0754f.h(r2, r0)
            if (r0 <= 0) goto L12a
        L55:
            r15 = 0
            if (r14 != 0) goto L68
            r0 = r17
            r1 = r18
            r2 = r19
            r4 = r21
            r5 = r22
            r6 = r15
            r0.N0(r1, r2, r4, r5, r6)
            goto L12a
        L68:
            q0.Y r10 = new q0.Y
            r16 = 0
            r0 = r10
            r1 = r17
            r2 = r14
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r15
            r9 = r13
            r11 = r10
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r12.b(r14, r13, r15, r11)
            goto L12a
        L85:
            if (r14 != 0) goto L8c
            r17.N0(r18, r19, r21, r22, r23)
            goto L12a
        L8c:
            float r0 = Y.c.d(r19)
            float r1 = Y.c.e(r19)
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 < 0) goto Lc8
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto Lc8
            int r2 = r17.Z()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto Lc8
            r11 = r17
            long r2 = r11.f5241f
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r0 = (int) r2
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lca
            r0 = r17
            r1 = r14
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r23
            r0.L0(r1, r2, r3, r5, r6, r7)
            goto L12a
        Lc8:
            r11 = r17
        Lca:
            if (r22 != 0) goto Ld0
            r0 = 2139095040(0x7f800000, float:Infinity)
        Lce:
            r15 = r0
            goto Ld9
        Ld0:
            long r0 = r17.H0()
            float r0 = r11.z0(r4, r0)
            goto Lce
        Ld9:
            boolean r0 = java.lang.Float.isInfinite(r15)
            if (r0 != 0) goto L119
            boolean r0 = java.lang.Float.isNaN(r15)
            if (r0 != 0) goto L119
            int r0 = r12.f6340f
            int r1 = s1.m.G(r21)
            if (r0 != r1) goto Lee
            goto Lfc
        Lee:
            long r0 = q0.AbstractC0754f.a(r15, r13)
            long r2 = r21.a()
            int r0 = q0.AbstractC0754f.h(r2, r0)
            if (r0 <= 0) goto L119
        Lfc:
            q0.Y r10 = new q0.Y
            r16 = 0
            r0 = r10
            r1 = r17
            r2 = r14
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r15
            r11 = r10
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r12.b(r14, r15, r13, r11)
            goto L12a
        L119:
            r0 = r17
            r1 = r14
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r15
            r0.Y0(r1, r2, r3, r5, r6, r7, r8)
        L12a:
            return
    }

    public void N0(q0.C0752d r8, long r9, q0.r r11, boolean r12, boolean r13) {
            r7 = this;
            q0.Z r0 = r7.f6265p
            if (r0 == 0) goto L10
            r1 = 1
            long r2 = r0.F0(r9, r1)
            r1 = r8
            r4 = r11
            r5 = r12
            r6 = r13
            r0.M0(r1, r2, r4, r5, r6)
        L10:
            return
    }

    public final void O0() {
            r1 = this;
            q0.e0 r0 = r1.f6263G
            if (r0 == 0) goto L8
            r0.invalidate()
            goto Lf
        L8:
            q0.Z r0 = r1.f6266q
            if (r0 == 0) goto Lf
            r0.O0()
        Lf:
            return
    }

    public final boolean P0() {
            r2 = this;
            q0.e0 r0 = r2.f6263G
            if (r0 == 0) goto Ld
            float r0 = r2.f6272w
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Ld
            r0 = 1
            return r0
        Ld:
            q0.Z r0 = r2.f6266q
            if (r0 == 0) goto L16
            boolean r0 = r0.P0()
            return r0
        L16:
            r0 = 0
            return r0
    }

    public final long Q0(o0.InterfaceC0564p r3, long r4) {
            r2 = this;
            boolean r0 = r3 instanceof o0.C0527C
            if (r0 == 0) goto L1c
            r0 = r3
            o0.C r0 = (o0.C0527C) r0
            q0.O r0 = r0.f5231d
            q0.Z r0 = r0.f6212o
            r0.R0()
            r0 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r4 = r4 ^ r0
            o0.C r3 = (o0.C0527C) r3
            long r3 = r3.b(r2, r4)
            long r3 = r3 ^ r0
            return r3
        L1c:
            q0.Z r3 = Z0(r3)
            r3.R0()
            q0.Z r0 = r2.E0(r3)
        L27:
            if (r3 == r0) goto L34
            r1 = 1
            long r4 = r3.a1(r4, r1)
            q0.Z r3 = r3.f6266q
            D1.i.b(r3)
            goto L27
        L34:
            long r3 = r2.x0(r0, r4)
            return r3
    }

    public final void R0() {
            r5 = this;
            q0.D r0 = r5.f6264o
            q0.K r0 = r0.f6121z
            q0.D r1 = r0.f6179a
            q0.K r1 = r1.f6121z
            int r1 = r1.f6181c
            r2 = 3
            r3 = 4
            r4 = 1
            if (r1 == r2) goto L11
            if (r1 != r3) goto L1e
        L11:
            q0.J r2 = r0.f6196r
            boolean r2 = r2.f6177y
            if (r2 == 0) goto L1b
            r0.e(r4)
            goto L1e
        L1b:
            r0.d(r4)
        L1e:
            if (r1 != r3) goto L2f
            q0.I r1 = r0.f6197s
            if (r1 == 0) goto L2c
            boolean r1 = r1.f6149v
            if (r1 != r4) goto L2c
            r0.g(r4)
            goto L2f
        L2c:
            r0.f(r4)
        L2f:
            return
    }

    public final void S0() {
            r13 = this;
            r0 = 128(0x80, float:1.8E-43)
            boolean r1 = q0.a0.h(r0)
            S.p r1 = r13.K0(r1)
            if (r1 == 0) goto La5
            S.p r1 = r1.f2861d
            int r1 = r1.f2864g
            r1 = r1 & r0
            if (r1 == 0) goto La5
            Q.i r1 = Q.t.c()
            r2 = 0
            if (r1 == 0) goto L1f
            kotlin.jvm.functions.Function1 r3 = r1.f()
            goto L20
        L1f:
            r3 = r2
        L20:
            Q.i r4 = Q.t.d(r1)
            boolean r5 = q0.a0.h(r0)     // Catch: java.lang.Throwable -> L2f
            if (r5 == 0) goto L32
            S.p r6 = r13.I0()     // Catch: java.lang.Throwable -> L2f
            goto L3c
        L2f:
            r0 = move-exception
            goto La1
        L32:
            S.p r6 = r13.I0()     // Catch: java.lang.Throwable -> L2f
            S.p r6 = r6.f2865h     // Catch: java.lang.Throwable -> L2f
            if (r6 != 0) goto L3c
            goto L9d
        L3c:
            S.p r5 = r13.K0(r5)     // Catch: java.lang.Throwable -> L2f
        L40:
            if (r5 == 0) goto L9d
            int r7 = r5.f2864g     // Catch: java.lang.Throwable -> L2f
            r7 = r7 & r0
            if (r7 == 0) goto L9d
            int r7 = r5.f2863f     // Catch: java.lang.Throwable -> L2f
            r7 = r7 & r0
            if (r7 == 0) goto L98
            r8 = r2
            r7 = r5
        L4e:
            if (r7 == 0) goto L98
            boolean r9 = r7 instanceof q0.InterfaceC0769v     // Catch: java.lang.Throwable -> L2f
            if (r9 == 0) goto L5c
            q0.v r7 = (q0.InterfaceC0769v) r7     // Catch: java.lang.Throwable -> L2f
            long r9 = r13.f5241f     // Catch: java.lang.Throwable -> L2f
            r7.z(r9)     // Catch: java.lang.Throwable -> L2f
            goto L93
        L5c:
            int r9 = r7.f2863f     // Catch: java.lang.Throwable -> L2f
            r9 = r9 & r0
            if (r9 == 0) goto L93
            boolean r9 = r7 instanceof q0.AbstractC0761m     // Catch: java.lang.Throwable -> L2f
            if (r9 == 0) goto L93
            r9 = r7
            q0.m r9 = (q0.AbstractC0761m) r9     // Catch: java.lang.Throwable -> L2f
            S.p r9 = r9.f6326r     // Catch: java.lang.Throwable -> L2f
            r10 = 0
        L6b:
            r11 = 1
            if (r9 == 0) goto L90
            int r12 = r9.f2863f     // Catch: java.lang.Throwable -> L2f
            r12 = r12 & r0
            if (r12 == 0) goto L8d
            int r10 = r10 + 1
            if (r10 != r11) goto L79
            r7 = r9
            goto L8d
        L79:
            if (r8 != 0) goto L84
            I.d r8 = new I.d     // Catch: java.lang.Throwable -> L2f
            r11 = 16
            S.p[] r11 = new S.p[r11]     // Catch: java.lang.Throwable -> L2f
            r8.<init>(r11)     // Catch: java.lang.Throwable -> L2f
        L84:
            if (r7 == 0) goto L8a
            r8.b(r7)     // Catch: java.lang.Throwable -> L2f
            r7 = r2
        L8a:
            r8.b(r9)     // Catch: java.lang.Throwable -> L2f
        L8d:
            S.p r9 = r9.f2866i     // Catch: java.lang.Throwable -> L2f
            goto L6b
        L90:
            if (r10 != r11) goto L93
            goto L4e
        L93:
            S.p r7 = q0.AbstractC0754f.f(r8)     // Catch: java.lang.Throwable -> L2f
            goto L4e
        L98:
            if (r5 == r6) goto L9d
            S.p r5 = r5.f2866i     // Catch: java.lang.Throwable -> L2f
            goto L40
        L9d:
            Q.t.f(r1, r4, r3)
            goto La5
        La1:
            Q.t.f(r1, r4, r3)
            throw r0
        La5:
            return
    }

    public final void T0() {
            r10 = this;
            r0 = 128(0x80, float:1.8E-43)
            boolean r1 = q0.a0.h(r0)
            S.p r2 = r10.I0()
            if (r1 == 0) goto Ld
            goto L13
        Ld:
            S.p r2 = r2.f2865h
            if (r2 != 0) goto L13
            goto L73
        L13:
            S.p r1 = r10.K0(r1)
        L17:
            if (r1 == 0) goto L73
            int r3 = r1.f2864g
            r3 = r3 & r0
            if (r3 == 0) goto L73
            int r3 = r1.f2863f
            r3 = r3 & r0
            if (r3 == 0) goto L6e
            r3 = 0
            r4 = r1
            r5 = r3
        L26:
            if (r4 == 0) goto L6e
            boolean r6 = r4 instanceof q0.InterfaceC0769v
            if (r6 == 0) goto L32
            q0.v r4 = (q0.InterfaceC0769v) r4
            r4.x(r10)
            goto L69
        L32:
            int r6 = r4.f2863f
            r6 = r6 & r0
            if (r6 == 0) goto L69
            boolean r6 = r4 instanceof q0.AbstractC0761m
            if (r6 == 0) goto L69
            r6 = r4
            q0.m r6 = (q0.AbstractC0761m) r6
            S.p r6 = r6.f6326r
            r7 = 0
        L41:
            r8 = 1
            if (r6 == 0) goto L66
            int r9 = r6.f2863f
            r9 = r9 & r0
            if (r9 == 0) goto L63
            int r7 = r7 + 1
            if (r7 != r8) goto L4f
            r4 = r6
            goto L63
        L4f:
            if (r5 != 0) goto L5a
            I.d r5 = new I.d
            r8 = 16
            S.p[] r8 = new S.p[r8]
            r5.<init>(r8)
        L5a:
            if (r4 == 0) goto L60
            r5.b(r4)
            r4 = r3
        L60:
            r5.b(r6)
        L63:
            S.p r6 = r6.f2866i
            goto L41
        L66:
            if (r7 != r8) goto L69
            goto L26
        L69:
            S.p r4 = q0.AbstractC0754f.f(r5)
            goto L26
        L6e:
            if (r1 == r2) goto L73
            S.p r1 = r1.f2866i
            goto L17
        L73:
            return
    }

    public abstract void U0(Z.InterfaceC0215p r1, c0.C0289b r2);

    public final void V0(long r3, float r5, kotlin.jvm.functions.Function1 r6) {
            r2 = this;
            r0 = 0
            r2.d1(r6, r0)
            long r0 = r2.f6275z
            boolean r6 = L0.h.a(r0, r3)
            if (r6 != 0) goto L30
            r2.f6275z = r3
            q0.D r6 = r2.f6264o
            q0.K r0 = r6.f6121z
            q0.J r0 = r0.f6196r
            r0.n0()
            q0.e0 r0 = r2.f6263G
            if (r0 == 0) goto L1f
            r0.f(r3)
            goto L26
        L1f:
            q0.Z r3 = r2.f6266q
            if (r3 == 0) goto L26
            r3.O0()
        L26:
            q0.N.u0(r2)
            r0.w r3 = r6.f6107l
            if (r3 == 0) goto L30
            r3.y(r6)
        L30:
            r2.f6258A = r5
            boolean r3 = r2.f6208k
            if (r3 != 0) goto L42
            o0.F r3 = r2.r0()
            q0.j0 r4 = new q0.j0
            r4.<init>(r3, r2)
            r2.l0(r4)
        L42:
            return
    }

    @Override // o0.InterfaceC0564p
    public final Y.e W(o0.InterfaceC0564p r8, boolean r9) {
            r7 = this;
            S.p r0 = r7.I0()
            boolean r0 = r0.f2873p
            r1 = 0
            if (r0 == 0) goto L88
            boolean r0 = r8.r()
            if (r0 == 0) goto L71
            q0.Z r0 = Z0(r8)
            r0.R0()
            q0.Z r1 = r7.E0(r0)
            Y.b r2 = r7.B
            r3 = 0
            if (r2 != 0) goto L2e
            Y.b r2 = new Y.b
            r2.<init>()
            r2.f3089a = r3
            r2.f3090b = r3
            r2.f3091c = r3
            r2.f3092d = r3
            r7.B = r2
        L2e:
            r2.f3089a = r3
            r2.f3090b = r3
            long r3 = r8.L()
            r5 = 32
            long r3 = r3 >> r5
            int r3 = (int) r3
            float r3 = (float) r3
            r2.f3091c = r3
            long r3 = r8.L()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r8 = (int) r3
            float r8 = (float) r8
            r2.f3092d = r8
        L4b:
            if (r0 == r1) goto L60
            r8 = 0
            r0.W0(r2, r9, r8)
            boolean r8 = r2.b()
            if (r8 == 0) goto L5a
            Y.e r8 = Y.e.f3096e
            return r8
        L5a:
            q0.Z r0 = r0.f6266q
            D1.i.b(r0)
            goto L4b
        L60:
            r7.w0(r1, r2, r9)
            Y.e r8 = new Y.e
            float r9 = r2.f3089a
            float r0 = r2.f3090b
            float r1 = r2.f3091c
            float r2 = r2.f3092d
            r8.<init>(r9, r0, r1, r2)
            return r8
        L71:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "LayoutCoordinates "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r8 = " is not attached!"
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            Y.h.I(r8)
            throw r1
        L88:
            java.lang.String r8 = "LayoutCoordinate operations are only valid when isAttached is true"
            Y.h.I(r8)
            throw r1
    }

    public final void W0(Y.b r11, boolean r12, boolean r13) {
            r10 = this;
            q0.e0 r0 = r10.f6263G
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            if (r0 == 0) goto L4c
            boolean r4 = r10.f6268s
            if (r4 == 0) goto L48
            if (r13 == 0) goto L32
            long r12 = r10.H0()
            float r4 = Y.i.d(r12)
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            float r12 = Y.i.b(r12)
            float r12 = r12 / r5
            float r13 = -r4
            float r5 = -r12
            long r6 = r10.f5241f
            long r8 = r6 >> r3
            int r8 = (int) r8
            float r8 = (float) r8
            float r8 = r8 + r4
            long r6 = r6 & r1
            int r4 = (int) r6
            float r4 = (float) r4
            float r4 = r4 + r12
            r11.a(r13, r5, r8, r4)
            goto L41
        L32:
            if (r12 == 0) goto L41
            long r12 = r10.f5241f
            long r4 = r12 >> r3
            int r4 = (int) r4
            float r4 = (float) r4
            long r12 = r12 & r1
            int r12 = (int) r12
            float r12 = (float) r12
            r13 = 0
            r11.a(r13, r13, r4, r12)
        L41:
            boolean r12 = r11.b()
            if (r12 == 0) goto L48
            return
        L48:
            r12 = 0
            r0.l(r11, r12)
        L4c:
            long r12 = r10.f6275z
            long r3 = r12 >> r3
            int r0 = (int) r3
            float r3 = r11.f3089a
            float r0 = (float) r0
            float r3 = r3 + r0
            r11.f3089a = r3
            float r3 = r11.f3091c
            float r3 = r3 + r0
            r11.f3091c = r3
            long r12 = r12 & r1
            int r12 = (int) r12
            float r13 = r11.f3090b
            float r12 = (float) r12
            float r13 = r13 + r12
            r11.f3090b = r13
            float r13 = r11.f3092d
            float r13 = r13 + r12
            r11.f3092d = r13
            return
    }

    public final void X0(o0.InterfaceC0530F r13) {
            r12 = this;
            o0.F r0 = r12.f6273x
            if (r13 == r0) goto L105
            r12.f6273x = r13
            q0.D r1 = r12.f6264o
            if (r0 == 0) goto L1e
            int r2 = r13.f()
            int r3 = r0.f()
            if (r2 != r3) goto L1e
            int r2 = r13.h()
            int r0 = r0.h()
            if (r2 == r0) goto Lc7
        L1e:
            int r0 = r13.f()
            int r2 = r13.h()
            q0.e0 r3 = r12.f6263G
            if (r3 == 0) goto L32
            long r4 = i0.c.c(r0, r2)
            r3.h(r4)
            goto L3f
        L32:
            boolean r3 = r1.E()
            if (r3 == 0) goto L3f
            q0.Z r3 = r12.f6266q
            if (r3 == 0) goto L3f
            r3.O0()
        L3f:
            long r2 = i0.c.c(r0, r2)
            r12.g0(r2)
            kotlin.jvm.functions.Function1 r0 = r12.f6269t
            r2 = 0
            if (r0 == 0) goto L4e
            r12.e1(r2)
        L4e:
            r0 = 4
            boolean r3 = q0.a0.h(r0)
            S.p r4 = r12.I0()
            if (r3 == 0) goto L5a
            goto L60
        L5a:
            S.p r4 = r4.f2865h
            if (r4 != 0) goto L60
            goto Lc0
        L60:
            S.p r3 = r12.K0(r3)
        L64:
            if (r3 == 0) goto Lc0
            int r5 = r3.f2864g
            r5 = r5 & r0
            if (r5 == 0) goto Lc0
            int r5 = r3.f2863f
            r5 = r5 & r0
            if (r5 == 0) goto Lbb
            r5 = 0
            r6 = r3
            r7 = r5
        L73:
            if (r6 == 0) goto Lbb
            boolean r8 = r6 instanceof q0.InterfaceC0763o
            if (r8 == 0) goto L7f
            q0.o r6 = (q0.InterfaceC0763o) r6
            r6.a0()
            goto Lb6
        L7f:
            int r8 = r6.f2863f
            r8 = r8 & r0
            if (r8 == 0) goto Lb6
            boolean r8 = r6 instanceof q0.AbstractC0761m
            if (r8 == 0) goto Lb6
            r8 = r6
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r2
        L8e:
            r10 = 1
            if (r8 == 0) goto Lb3
            int r11 = r8.f2863f
            r11 = r11 & r0
            if (r11 == 0) goto Lb0
            int r9 = r9 + 1
            if (r9 != r10) goto L9c
            r6 = r8
            goto Lb0
        L9c:
            if (r7 != 0) goto La7
            I.d r7 = new I.d
            r10 = 16
            S.p[] r10 = new S.p[r10]
            r7.<init>(r10)
        La7:
            if (r6 == 0) goto Lad
            r7.b(r6)
            r6 = r5
        Lad:
            r7.b(r8)
        Lb0:
            S.p r8 = r8.f2866i
            goto L8e
        Lb3:
            if (r9 != r10) goto Lb6
            goto L73
        Lb6:
            S.p r6 = q0.AbstractC0754f.f(r7)
            goto L73
        Lbb:
            if (r3 == r4) goto Lc0
            S.p r3 = r3.f2866i
            goto L64
        Lc0:
            r0.w r0 = r1.f6107l
            if (r0 == 0) goto Lc7
            r0.y(r1)
        Lc7:
            java.util.LinkedHashMap r0 = r12.f6274y
            if (r0 == 0) goto Ld1
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ldb
        Ld1:
            java.util.Map r0 = r13.i()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L105
        Ldb:
            java.util.Map r0 = r13.i()
            java.util.LinkedHashMap r2 = r12.f6274y
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto L105
            q0.K r0 = r1.f6121z
            q0.J r0 = r0.f6196r
            q0.E r0 = r0.f6174v
            r0.f()
            java.util.LinkedHashMap r0 = r12.f6274y
            if (r0 != 0) goto Lfb
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r12.f6274y = r0
        Lfb:
            r0.clear()
            java.util.Map r13 = r13.i()
            r0.putAll(r13)
        L105:
            return
    }

    public final void Y0(S.p r17, q0.C0752d r18, long r19, q0.r r21, boolean r22, boolean r23, float r24) {
            r16 = this;
            r11 = r17
            r12 = r21
            r13 = r23
            r14 = r24
            if (r11 != 0) goto L1b
            r0 = r16
            r1 = r18
            r2 = r19
            r4 = r21
            r5 = r22
            r6 = r23
            r0.N0(r1, r2, r4, r5, r6)
            goto L107
        L1b:
            r3 = r18
            int r0 = r3.f6283d
            switch(r0) {
                case 1: goto L24;
                default: goto L22;
            }
        L22:
            r0 = 0
            goto L74
        L24:
            r0 = 0
            r2 = r0
            r1 = r11
        L27:
            r4 = 0
            if (r1 == 0) goto L73
            boolean r5 = r1 instanceof q0.k0
            r6 = 1
            if (r5 == 0) goto L39
            q0.k0 r1 = (q0.k0) r1
            boolean r1 = r1.c0()
            if (r1 == 0) goto L6e
            r0 = r6
            goto L74
        L39:
            int r5 = r1.f2863f
            r7 = 16
            r5 = r5 & r7
            if (r5 == 0) goto L6e
            boolean r5 = r1 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L6e
            r5 = r1
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
        L49:
            if (r5 == 0) goto L6b
            int r8 = r5.f2863f
            r8 = r8 & r7
            if (r8 == 0) goto L68
            int r4 = r4 + 1
            if (r4 != r6) goto L56
            r1 = r5
            goto L68
        L56:
            if (r2 != 0) goto L5f
            I.d r2 = new I.d
            S.p[] r8 = new S.p[r7]
            r2.<init>(r8)
        L5f:
            if (r1 == 0) goto L65
            r2.b(r1)
            r1 = r0
        L65:
            r2.b(r5)
        L68:
            S.p r5 = r5.f2866i
            goto L49
        L6b:
            if (r4 != r6) goto L6e
            goto L27
        L6e:
            S.p r1 = q0.AbstractC0754f.f(r2)
            goto L27
        L73:
            r0 = r4
        L74:
            if (r0 == 0) goto Lee
            q0.Y r15 = new q0.Y
            r10 = 1
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            int r0 = r12.f6340f
            int r1 = s1.m.G(r21)
            if (r0 != r1) goto La6
            r12.b(r11, r14, r13, r15)
            int r0 = r12.f6340f
            int r0 = r0 + 1
            int r1 = s1.m.G(r21)
            if (r0 != r1) goto L107
            r21.c()
            goto L107
        La6:
            long r0 = r21.a()
            int r2 = r12.f6340f
            int r3 = s1.m.G(r21)
            r12.f6340f = r3
            r12.b(r11, r14, r13, r15)
            int r3 = r12.f6340f
            int r3 = r3 + 1
            int r4 = s1.m.G(r21)
            if (r3 >= r4) goto Le8
            long r3 = r21.a()
            int r0 = q0.AbstractC0754f.h(r0, r3)
            if (r0 <= 0) goto Le8
            int r0 = r12.f6340f
            int r0 = r0 + 1
            int r1 = r2 + 1
            java.lang.Object[] r3 = r12.f6338d
            int r4 = r12.f6341g
            s1.k.t0(r3, r3, r1, r0, r4)
            long[] r3 = r12.f6339e
            int r4 = r12.f6341g
            int r4 = r4 - r0
            java.lang.System.arraycopy(r3, r0, r3, r1, r4)
            int r0 = r12.f6341g
            int r0 = r0 + r2
            int r1 = r12.f6340f
            int r0 = r0 - r1
            int r0 = r0 + (-1)
            r12.f6340f = r0
        Le8:
            r21.c()
            r12.f6340f = r2
            goto L107
        Lee:
            int r0 = r18.a()
            S.p r1 = q0.AbstractC0754f.e(r11, r0)
            r0 = r16
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r0.Y0(r1, r2, r3, r5, r6, r7, r8)
        L107:
            return
    }

    public final long a1(long r5, boolean r7) {
            r4 = this;
            q0.e0 r0 = r4.f6263G
            if (r0 == 0) goto L9
            r1 = 0
            long r5 = r0.e(r5, r1)
        L9:
            if (r7 != 0) goto L10
            boolean r7 = r4.f6206i
            if (r7 == 0) goto L10
            goto L2e
        L10:
            long r0 = r4.f6275z
            float r7 = Y.c.d(r5)
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            float r7 = r7 + r2
            float r5 = Y.c.e(r5)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r6 = (int) r0
            float r6 = (float) r6
            float r5 = r5 + r6
            long r5 = Y.d.z(r7, r5)
        L2e:
            return r5
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            q0.D r0 = r1.f6264o
            L0.b r0 = r0.f6115t
            float r0 = r0.b()
            return r0
    }

    public final void b1(q0.Z r6, float[] r7) {
            r5 = this;
            boolean r0 = D1.i.a(r6, r5)
            if (r0 != 0) goto L3c
            q0.Z r0 = r5.f6266q
            D1.i.b(r0)
            r0.b1(r6, r7)
            long r0 = r5.f6275z
            r2 = 0
            boolean r6 = L0.h.a(r0, r2)
            if (r6 != 0) goto L35
            float[] r6 = q0.Z.f6255J
            Z.D.d(r6)
            long r0 = r5.f6275z
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            float r2 = -r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = -r0
            Z.D.i(r6, r2, r0)
            Z.D.g(r7, r6)
        L35:
            q0.e0 r6 = r5.f6263G
            if (r6 == 0) goto L3c
            r6.c(r7)
        L3c:
            return
    }

    public final void c1(q0.Z r8, float[] r9) {
            r7 = this;
            r0 = r7
        L1:
            boolean r1 = r0.equals(r8)
            if (r1 != 0) goto L37
            q0.e0 r1 = r0.f6263G
            if (r1 == 0) goto Le
            r1.i(r9)
        Le:
            long r1 = r0.f6275z
            r3 = 0
            boolean r3 = L0.h.a(r1, r3)
            if (r3 != 0) goto L31
            float[] r3 = q0.Z.f6255J
            Z.D.d(r3)
            r4 = 32
            long r4 = r1 >> r4
            int r4 = (int) r4
            float r4 = (float) r4
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r1 = (int) r1
            float r1 = (float) r1
            Z.D.i(r3, r4, r1)
            Z.D.g(r9, r3)
        L31:
            q0.Z r0 = r0.f6266q
            D1.i.b(r0)
            goto L1
        L37:
            return
    }

    @Override // o0.InterfaceC0564p
    public final long d(long r4) {
            r3 = this;
            S.p r0 = r3.I0()
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L2c
            o0.p r0 = o0.AbstractC0542S.g(r3)
            q0.D r1 = r3.f6264o
            q0.f0 r1 = q0.AbstractC0746G.a(r1)
            r0.w r1 = (r0.C0851w) r1
            r1.C()
            float[] r1 = r1.f6940P
            long r4 = Z.D.b(r4, r1)
            r1 = 0
            long r1 = r0.M(r1)
            long r4 = Y.c.g(r4, r1)
            long r4 = r3.Q0(r0, r4)
            return r4
        L2c:
            java.lang.String r4 = "LayoutCoordinate operations are only valid when isAttached is true"
            Y.h.I(r4)
            r4 = 0
            throw r4
    }

    public final void d1(kotlin.jvm.functions.Function1 r13, boolean r14) {
            r12 = this;
            r0 = 0
            r1 = 1
            q0.D r2 = r12.f6264o
            if (r14 != 0) goto L1d
            kotlin.jvm.functions.Function1 r14 = r12.f6269t
            if (r14 != r13) goto L1d
            L0.b r14 = r12.f6270u
            L0.b r3 = r2.f6115t
            boolean r14 = D1.i.a(r14, r3)
            if (r14 == 0) goto L1d
            L0.k r14 = r12.f6271v
            L0.k r3 = r2.f6116u
            if (r14 == r3) goto L1b
            goto L1d
        L1b:
            r14 = r0
            goto L1e
        L1d:
            r14 = r1
        L1e:
            L0.b r3 = r2.f6115t
            r12.f6270u = r3
            L0.k r3 = r2.f6116u
            r12.f6271v = r3
            boolean r3 = r2.D()
            r4 = 0
            A.K r11 = r12.f6261E
            if (r3 == 0) goto Lff
            if (r13 == 0) goto Lff
            r12.f6269t = r13
            q0.e0 r13 = r12.f6263G
            if (r13 != 0) goto Lf9
            q0.f0 r13 = q0.AbstractC0746G.a(r2)
            r8 = r13
            r0.w r8 = (r0.C0851w) r8
            D.z r9 = r12.f6260D
        L40:
            y.s r13 = r8.f6978r0
            java.lang.Object r14 = r13.f7950f
            java.lang.ref.ReferenceQueue r14 = (java.lang.ref.ReferenceQueue) r14
            java.lang.ref.Reference r14 = r14.poll()
            java.lang.Object r13 = r13.f7949e
            I.d r13 = (I.d) r13
            if (r14 == 0) goto L53
            r13.m(r14)
        L53:
            if (r14 != 0) goto L40
        L55:
            boolean r14 = r13.l()
            if (r14 == 0) goto L6c
            int r14 = r13.f1755f
            int r14 = r14 + (-1)
            java.lang.Object r14 = r13.n(r14)
            java.lang.ref.Reference r14 = (java.lang.ref.Reference) r14
            java.lang.Object r14 = r14.get()
            if (r14 == 0) goto L55
            goto L6d
        L6c:
            r14 = 0
        L6d:
            q0.e0 r14 = (q0.e0) r14
            if (r14 == 0) goto L76
            r14.k(r9, r11)
            goto Le4
        L76:
            boolean r13 = r8.isHardwareAccelerated()
            if (r13 == 0) goto L96
            int r13 = android.os.Build.VERSION.SDK_INT
            r14 = 28
            if (r13 == r14) goto L96
            r0.v0 r14 = new r0.v0
            Z.A r13 = r8.getGraphicsContext()
            c0.b r6 = r13.b()
            Z.A r7 = r8.getGraphicsContext()
            r5 = r14
            r10 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            goto Le4
        L96:
            boolean r13 = r8.isHardwareAccelerated()
            if (r13 == 0) goto La9
            boolean r13 = r8.f6944T
            if (r13 == 0) goto La9
            r0.M0 r14 = new r0.M0     // Catch: java.lang.Throwable -> La6
            r14.<init>(r8, r9, r11)     // Catch: java.lang.Throwable -> La6
            goto Le4
        La6:
            r13 = 0
            r8.f6944T = r13
        La9:
            r0.s0 r13 = r8.f6931G
            if (r13 != 0) goto Lda
            boolean r13 = r0.Y0.f6731v
            if (r13 != 0) goto Lbd
            android.view.View r13 = new android.view.View
            android.content.Context r14 = r8.getContext()
            r13.<init>(r14)
            r0.Q.r(r13)
        Lbd:
            boolean r13 = r0.Y0.f6732w
            if (r13 == 0) goto Lcb
            r0.s0 r13 = new r0.s0
            android.content.Context r14 = r8.getContext()
            r13.<init>(r14)
            goto Ld4
        Lcb:
            r0.Z0 r13 = new r0.Z0
            android.content.Context r14 = r8.getContext()
            r13.<init>(r14)
        Ld4:
            r8.f6931G = r13
            r14 = -1
            r8.addView(r13, r14)
        Lda:
            r0.Y0 r14 = new r0.Y0
            r0.s0 r13 = r8.f6931G
            D1.i.b(r13)
            r14.<init>(r8, r13, r9, r11)
        Le4:
            long r3 = r12.f5241f
            r14.h(r3)
            long r3 = r12.f6275z
            r14.f(r3)
            r12.f6263G = r14
            r12.e1(r1)
            r2.f6092C = r1
            r11.invoke()
            goto L120
        Lf9:
            if (r14 == 0) goto L120
            r12.e1(r1)
            goto L120
        Lff:
            r12.f6269t = r4
            q0.e0 r13 = r12.f6263G
            if (r13 == 0) goto L11c
            r13.d()
            r2.f6092C = r1
            r11.invoke()
            S.p r13 = r12.I0()
            boolean r13 = r13.f2873p
            if (r13 == 0) goto L11c
            r0.w r13 = r2.f6107l
            if (r13 == 0) goto L11c
            r13.y(r2)
        L11c:
            r12.f6263G = r4
            r12.f6262F = r0
        L120:
            return
    }

    @Override // o0.InterfaceC0564p
    public final void e(o0.InterfaceC0564p r2, float[] r3) {
            r1 = this;
            q0.Z r2 = Z0(r2)
            r2.R0()
            q0.Z r0 = r1.E0(r2)
            Z.D.d(r3)
            r2.c1(r0, r3)
            r1.b1(r0, r3)
            return
    }

    public final void e1(boolean r9) {
            r8 = this;
            q0.e0 r0 = r8.f6263G
            r1 = 0
            if (r0 == 0) goto L128
            kotlin.jvm.functions.Function1 r2 = r8.f6269t
            if (r2 == 0) goto L122
            Z.L r3 = q0.Z.f6253H
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.e(r4)
            r3.f(r4)
            r3.a(r4)
            float r4 = r3.f3211h
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L1e
            goto L26
        L1e:
            int r4 = r3.f3207d
            r4 = r4 | 8
            r3.f3207d = r4
            r3.f3211h = r5
        L26:
            float r4 = r3.f3212i
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L2d
            goto L35
        L2d:
            int r4 = r3.f3207d
            r4 = r4 | 16
            r3.f3207d = r4
            r3.f3212i = r5
        L35:
            r3.h(r5)
            long r6 = Z.B.f3192a
            r3.c(r6)
            r3.l(r6)
            float r4 = r3.f3216m
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L47
            goto L4f
        L47:
            int r4 = r3.f3207d
            r4 = r4 | 256(0x100, float:3.59E-43)
            r3.f3207d = r4
            r3.f3216m = r5
        L4f:
            float r4 = r3.f3217n
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L56
            goto L5e
        L56:
            int r4 = r3.f3207d
            r4 = r4 | 512(0x200, float:7.17E-43)
            r3.f3207d = r4
            r3.f3217n = r5
        L5e:
            float r4 = r3.f3218o
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L65
            goto L6d
        L65:
            int r4 = r3.f3207d
            r4 = r4 | 1024(0x400, float:1.435E-42)
            r3.f3207d = r4
            r3.f3218o = r5
        L6d:
            float r4 = r3.f3219p
            r5 = 1090519040(0x41000000, float:8.0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L76
            goto L7e
        L76:
            int r4 = r3.f3207d
            r4 = r4 | 2048(0x800, float:2.87E-42)
            r3.f3207d = r4
            r3.f3219p = r5
        L7e:
            long r4 = Z.T.f3252b
            r3.m(r4)
            E0.a r4 = Z.J.f3203a
            r3.i(r4)
            r4 = 0
            r3.d(r4)
            boolean r5 = D1.i.a(r1, r1)
            if (r5 != 0) goto L99
            int r5 = r3.f3207d
            r6 = 131072(0x20000, float:1.83671E-40)
            r5 = r5 | r6
            r3.f3207d = r5
        L99:
            int r5 = r3.f3223t
            boolean r5 = Z.J.n(r5, r4)
            if (r5 != 0) goto Lab
            int r5 = r3.f3207d
            r6 = 32768(0x8000, float:4.5918E-41)
            r5 = r5 | r6
            r3.f3207d = r5
            r3.f3223t = r4
        Lab:
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r3.f3224u = r5
            r3.f3227x = r1
            r3.f3207d = r4
            q0.D r1 = r8.f6264o
            L0.b r4 = r1.f6115t
            r3.f3225v = r4
            L0.k r4 = r1.f6116u
            r3.f3226w = r4
            long r4 = r8.f5241f
            long r4 = i0.c.I(r4)
            r3.f3224u = r4
            q0.f0 r4 = q0.AbstractC0746G.a(r1)
            r0.w r4 = (r0.C0851w) r4
            q0.h0 r4 = r4.getSnapshotObserver()
            q0.e r5 = q0.C0753e.f6289i
            A.K r6 = new A.K
            r7 = 26
            r6.<init>(r7, r2)
            r4.a(r8, r5, r6)
            q0.u r2 = r8.f6259C
            if (r2 != 0) goto Le9
            q0.u r2 = new q0.u
            r2.<init>()
            r8.f6259C = r2
        Le9:
            float r4 = r3.f3208e
            r2.f6346a = r4
            float r4 = r3.f3209f
            r2.f6347b = r4
            float r4 = r3.f3211h
            r2.f6348c = r4
            float r4 = r3.f3212i
            r2.f6349d = r4
            float r4 = r3.f3216m
            r2.f6350e = r4
            float r4 = r3.f3217n
            r2.f6351f = r4
            float r4 = r3.f3218o
            r2.f6352g = r4
            float r4 = r3.f3219p
            r2.f6353h = r4
            long r4 = r3.f3220q
            r2.f6354i = r4
            r0.b(r3)
            boolean r0 = r3.f3222s
            r8.f6268s = r0
            float r0 = r3.f3210g
            r8.f6272w = r0
            if (r9 == 0) goto L12c
            r0.w r9 = r1.f6107l
            if (r9 == 0) goto L12c
            r9.y(r1)
            goto L12c
        L122:
            java.lang.String r9 = "updateLayerParameters requires a non-null layerBlock"
            Y.h.J(r9)
            throw r1
        L128:
            kotlin.jvm.functions.Function1 r9 = r8.f6269t
            if (r9 != 0) goto L12d
        L12c:
            return
        L12d:
            java.lang.String r9 = "null layer with a non-null layerBlock"
            Y.h.I(r9)
            throw r1
    }

    @Override // o0.InterfaceC0561m
    public final L0.k getLayoutDirection() {
            r1 = this;
            q0.D r0 = r1.f6264o
            L0.k r0 = r0.f6116u
            return r0
    }

    @Override // o0.InterfaceC0564p
    public final long m(long r2) {
            r1 = this;
            long r2 = r1.M(r2)
            q0.D r0 = r1.f6264o
            q0.f0 r0 = q0.AbstractC0746G.a(r0)
            r0.w r0 = (r0.C0851w) r0
            r0.C()
            float[] r0 = r0.f6939O
            long r2 = Z.D.b(r2, r0)
            return r2
    }

    @Override // o0.InterfaceC0564p
    public final long n(long r2) {
            r1 = this;
            S.p r0 = r1.I0()
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L1d
            q0.D r0 = r1.f6264o
            q0.f0 r0 = q0.AbstractC0746G.a(r0)
            r0.w r0 = (r0.C0851w) r0
            long r2 = r0.F(r2)
            o0.p r0 = o0.AbstractC0542S.g(r1)
            long r2 = r1.Q0(r0, r2)
            return r2
        L1d:
            java.lang.String r2 = "LayoutCoordinate operations are only valid when isAttached is true"
            Y.h.I(r2)
            r2 = 0
            throw r2
    }

    @Override // q0.N
    public final q0.N n0() {
            r1 = this;
            q0.Z r0 = r1.f6265p
            return r0
    }

    @Override // q0.N
    public final o0.InterfaceC0564p o0() {
            r0 = this;
            return r0
    }

    @Override // q0.N
    public final boolean p0() {
            r1 = this;
            o0.F r0 = r1.f6273x
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            q0.D r0 = r1.f6264o
            L0.b r0 = r0.f6115t
            float r0 = r0.q()
            return r0
    }

    @Override // q0.N
    public final q0.C0743D q0() {
            r1 = this;
            q0.D r0 = r1.f6264o
            return r0
    }

    @Override // o0.InterfaceC0564p
    public final boolean r() {
            r1 = this;
            S.p r0 = r1.I0()
            boolean r0 = r0.f2873p
            return r0
    }

    @Override // q0.N
    public final o0.InterfaceC0530F r0() {
            r2 = this;
            o0.F r0 = r2.f6273x
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Asking for measurement result of unmeasured layout modifier"
            r0.<init>(r1)
            throw r0
    }

    @Override // q0.N
    public final q0.N s0() {
            r1 = this;
            q0.Z r0 = r1.f6266q
            return r0
    }

    @Override // o0.AbstractC0537M, o0.InterfaceC0528D
    public final java.lang.Object t() {
            r10 = this;
            q0.D r0 = r10.f6264o
            G.t r1 = r0.f6120y
            r2 = 64
            boolean r1 = r1.f(r2)
            r3 = 0
            if (r1 == 0) goto L6d
            r10.I0()
            G.t r0 = r0.f6120y
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            r1 = r3
        L17:
            if (r0 == 0) goto L6c
            int r4 = r0.f2863f
            r4 = r4 & r2
            if (r4 == 0) goto L69
            r4 = r0
            r5 = r3
        L20:
            if (r4 == 0) goto L69
            boolean r6 = r4 instanceof q0.i0
            if (r6 == 0) goto L2d
            q0.i0 r4 = (q0.i0) r4
            java.lang.Object r1 = r4.Z(r1)
            goto L64
        L2d:
            int r6 = r4.f2863f
            r6 = r6 & r2
            if (r6 == 0) goto L64
            boolean r6 = r4 instanceof q0.AbstractC0761m
            if (r6 == 0) goto L64
            r6 = r4
            q0.m r6 = (q0.AbstractC0761m) r6
            S.p r6 = r6.f6326r
            r7 = 0
        L3c:
            r8 = 1
            if (r6 == 0) goto L61
            int r9 = r6.f2863f
            r9 = r9 & r2
            if (r9 == 0) goto L5e
            int r7 = r7 + 1
            if (r7 != r8) goto L4a
            r4 = r6
            goto L5e
        L4a:
            if (r5 != 0) goto L55
            I.d r5 = new I.d
            r8 = 16
            S.p[] r8 = new S.p[r8]
            r5.<init>(r8)
        L55:
            if (r4 == 0) goto L5b
            r5.b(r4)
            r4 = r3
        L5b:
            r5.b(r6)
        L5e:
            S.p r6 = r6.f2866i
            goto L3c
        L61:
            if (r7 != r8) goto L64
            goto L20
        L64:
            S.p r4 = q0.AbstractC0754f.f(r5)
            goto L20
        L69:
            S.p r0 = r0.f2865h
            goto L17
        L6c:
            return r1
        L6d:
            return r3
    }

    @Override // q0.N
    public final long t0() {
            r2 = this;
            long r0 = r2.f6275z
            return r0
    }

    @Override // q0.N
    public final void v0() {
            r4 = this;
            long r0 = r4.f6275z
            float r2 = r4.f6258A
            kotlin.jvm.functions.Function1 r3 = r4.f6269t
            r4.c0(r0, r2, r3)
            return
    }

    @Override // o0.InterfaceC0564p
    public final void w(float[] r5) {
            r4 = this;
            q0.D r0 = r4.f6264o
            q0.f0 r0 = q0.AbstractC0746G.a(r0)
            o0.p r1 = o0.AbstractC0542S.g(r4)
            q0.Z r1 = Z0(r1)
            r4.c1(r1, r5)
            r0.w r0 = (r0.C0851w) r0
            r0.C()
            float[] r1 = r0.f6939O
            Z.D.g(r5, r1)
            long r1 = r0.f6943S
            float r1 = Y.c.d(r1)
            long r2 = r0.f6943S
            float r2 = Y.c.e(r2)
            float[] r0 = r0.f6938N
            Z.D.d(r0)
            Z.D.i(r0, r1, r2)
            r0.Q.n(r5, r0)
            return
    }

    public final void w0(q0.Z r7, Y.b r8, boolean r9) {
            r6 = this;
            if (r7 != r6) goto L3
            return
        L3:
            q0.Z r0 = r6.f6266q
            if (r0 == 0) goto La
            r0.w0(r7, r8, r9)
        La:
            long r0 = r6.f6275z
            r7 = 32
            long r2 = r0 >> r7
            int r2 = (int) r2
            float r3 = r8.f3089a
            float r2 = (float) r2
            float r3 = r3 - r2
            r8.f3089a = r3
            float r3 = r8.f3091c
            float r3 = r3 - r2
            r8.f3091c = r3
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r1 = r8.f3090b
            float r0 = (float) r0
            float r1 = r1 - r0
            r8.f3090b = r1
            float r1 = r8.f3092d
            float r1 = r1 - r0
            r8.f3092d = r1
            q0.e0 r0 = r6.f6263G
            if (r0 == 0) goto L49
            r1 = 1
            r0.l(r8, r1)
            boolean r0 = r6.f6268s
            if (r0 == 0) goto L49
            if (r9 == 0) goto L49
            long r0 = r6.f5241f
            long r4 = r0 >> r7
            int r7 = (int) r4
            float r7 = (float) r7
            long r0 = r0 & r2
            int r9 = (int) r0
            float r9 = (float) r9
            r0 = 0
            r8.a(r0, r0, r7, r9)
        L49:
            return
    }

    @Override // o0.InterfaceC0564p
    public final o0.InterfaceC0564p x() {
            r1 = this;
            S.p r0 = r1.I0()
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L16
            r1.R0()
            q0.D r0 = r1.f6264o
            G.t r0 = r0.f6120y
            java.lang.Object r0 = r0.f1559d
            q0.Z r0 = (q0.Z) r0
            q0.Z r0 = r0.f6266q
            return r0
        L16:
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            Y.h.I(r0)
            r0 = 0
            throw r0
    }

    public final long x0(q0.Z r4, long r5) {
            r3 = this;
            if (r4 != r3) goto L3
            return r5
        L3:
            q0.Z r0 = r3.f6266q
            r1 = 1
            if (r0 == 0) goto L18
            boolean r2 = D1.i.a(r4, r0)
            if (r2 == 0) goto Lf
            goto L18
        Lf:
            long r4 = r0.x0(r4, r5)
            long r4 = r3.F0(r4, r1)
            return r4
        L18:
            long r4 = r3.F0(r5, r1)
            return r4
    }

    public final long y0(long r6) {
            r5 = this;
            float r0 = Y.i.d(r6)
            int r1 = r5.Z()
            float r1 = (float) r1
            float r0 = r0 - r1
            float r6 = Y.i.b(r6)
            long r1 = r5.f5241f
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r7 = (int) r1
            float r7 = (float) r7
            float r6 = r6 - r7
            r7 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r7
            r1 = 0
            float r0 = java.lang.Math.max(r1, r0)
            float r6 = r6 / r7
            float r6 = java.lang.Math.max(r1, r6)
            long r6 = Y.d.E(r0, r6)
            return r6
    }

    @Override // o0.InterfaceC0564p
    public final long z(o0.InterfaceC0564p r1, long r2) {
            r0 = this;
            long r1 = r0.Q0(r1, r2)
            return r1
    }

    public final float z0(long r8, long r10) {
            r7 = this;
            int r0 = r7.Z()
            float r0 = (float) r0
            float r1 = Y.i.d(r10)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 2139095040(0x7f800000, float:Infinity)
            if (r0 < 0) goto L22
            long r4 = r7.f5241f
            long r4 = r4 & r1
            int r0 = (int) r4
            float r0 = (float) r0
            float r4 = Y.i.b(r10)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L22
            return r3
        L22:
            long r10 = r7.y0(r10)
            float r0 = Y.i.d(r10)
            float r10 = Y.i.b(r10)
            float r11 = Y.c.d(r8)
            r4 = 0
            int r5 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r5 >= 0) goto L39
            float r11 = -r11
            goto L3f
        L39:
            int r5 = r7.Z()
            float r5 = (float) r5
            float r11 = r11 - r5
        L3f:
            float r11 = java.lang.Math.max(r4, r11)
            float r8 = Y.c.e(r8)
            int r9 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r9 >= 0) goto L4d
            float r8 = -r8
            goto L53
        L4d:
            long r5 = r7.f5241f
            long r5 = r5 & r1
            int r9 = (int) r5
            float r9 = (float) r9
            float r8 = r8 - r9
        L53:
            float r8 = java.lang.Math.max(r4, r8)
            long r8 = Y.d.z(r11, r8)
            int r11 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r11 > 0) goto L63
            int r11 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r11 <= 0) goto L86
        L63:
            float r11 = Y.c.d(r8)
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 > 0) goto L86
            float r11 = Y.c.e(r8)
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 > 0) goto L86
            r10 = 32
            long r10 = r8 >> r10
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            long r8 = r8 & r1
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r10 = r10 * r10
            float r8 = r8 * r8
            float r3 = r8 + r10
        L86:
            return r3
    }
}
