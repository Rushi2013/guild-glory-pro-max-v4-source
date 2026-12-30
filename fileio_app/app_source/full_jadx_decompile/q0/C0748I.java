package q0;
/* renamed from: q0.I  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0748I extends o0.AbstractC0537M implements o0.InterfaceC0528D, q0.InterfaceC0749a, q0.T {

    /* renamed from: i  reason: collision with root package name */
    public boolean f6136i;

    /* renamed from: j  reason: collision with root package name */
    public int f6137j;

    /* renamed from: k  reason: collision with root package name */
    public int f6138k;

    /* renamed from: l  reason: collision with root package name */
    public int f6139l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6140m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6141n;

    /* renamed from: o  reason: collision with root package name */
    public L0.a f6142o;

    /* renamed from: p  reason: collision with root package name */
    public long f6143p;

    /* renamed from: q  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f6144q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6145r;

    /* renamed from: s  reason: collision with root package name */
    public final q0.C0744E f6146s;

    /* renamed from: t  reason: collision with root package name */
    public final I.d f6147t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f6148u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f6149v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f6150w;

    /* renamed from: x  reason: collision with root package name */
    public java.lang.Object f6151x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f6152y;

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ q0.K f6153z;

    public C0748I(q0.K r3) {
            r2 = this;
            r2.f6153z = r3
            r2.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.f6137j = r0
            r2.f6138k = r0
            r0 = 3
            r2.f6139l = r0
            r0 = 0
            r2.f6143p = r0
            q0.E r0 = new q0.E
            r1 = 1
            r0.<init>(r2, r1)
            r2.f6146s = r0
            I.d r0 = new I.d
            r1 = 16
            q0.I[] r1 = new q0.C0748I[r1]
            r0.<init>(r1)
            r2.f6147t = r0
            r0 = 1
            r2.f6148u = r0
            r2.f6150w = r0
            q0.J r3 = r3.f6196r
            java.lang.Object r3 = r3.f6171s
            r2.f6151x = r3
            return
    }

    @Override // q0.T
    public final void C(boolean r4) {
            r3 = this;
            q0.K r0 = r3.f6153z
            q0.Z r1 = r0.a()
            q0.O r1 = r1.G0()
            if (r1 == 0) goto L13
            boolean r1 = r1.f6206i
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L14
        L13:
            r1 = 0
        L14:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L2b
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            if (r0 != 0) goto L29
            goto L2b
        L29:
            r0.f6206i = r4
        L2b:
            return
    }

    @Override // q0.InterfaceC0749a
    public final void G(A.h0 r5) {
            r4 = this;
            q0.K r0 = r4.f6153z
            q0.D r0 = r0.f6179a
            I.d r0 = r0.v()
            int r1 = r0.f1755f
            if (r1 <= 0) goto L21
            java.lang.Object[] r0 = r0.f1753d
            r2 = 0
        Lf:
            r3 = r0[r2]
            q0.D r3 = (q0.C0743D) r3
            q0.K r3 = r3.f6121z
            q0.I r3 = r3.f6197s
            D1.i.b(r3)
            r5.invoke(r3)
            int r2 = r2 + 1
            if (r2 < r1) goto Lf
        L21:
            return
    }

    @Override // o0.InterfaceC0528D
    public final int N(int r2) {
            r1 = this;
            r1.n0()
            q0.K r0 = r1.f6153z
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            D1.i.b(r0)
            int r2 = r0.N(r2)
            return r2
    }

    @Override // q0.InterfaceC0749a
    public final q0.C0767t O() {
            r1 = this;
            q0.K r0 = r1.f6153z
            q0.D r0 = r0.f6179a
            G.t r0 = r0.f6120y
            java.lang.Object r0 = r0.f1558c
            q0.t r0 = (q0.C0767t) r0
            return r0
    }

    @Override // q0.InterfaceC0749a
    public final void P() {
            r3 = this;
            q0.K r0 = r3.f6153z
            q0.D r0 = r0.f6179a
            r1 = 7
            r2 = 0
            q0.C0743D.P(r0, r2, r1)
            return
    }

    @Override // o0.InterfaceC0528D
    public final int Q(int r2) {
            r1 = this;
            r1.n0()
            q0.K r0 = r1.f6153z
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            D1.i.b(r0)
            int r2 = r0.Q(r2)
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final int R(int r2) {
            r1 = this;
            r1.n0()
            q0.K r0 = r1.f6153z
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            D1.i.b(r0)
            int r2 = r0.R(r2)
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final o0.AbstractC0537M a(long r7) {
            r6 = this;
            q0.K r0 = r6.f6153z
            q0.D r1 = r0.f6179a
            q0.D r1 = r1.s()
            r2 = 0
            if (r1 == 0) goto L10
            q0.K r1 = r1.f6121z
            int r1 = r1.f6181c
            goto L11
        L10:
            r1 = r2
        L11:
            r3 = 2
            q0.D r4 = r0.f6179a
            if (r1 == r3) goto L25
            q0.D r1 = r4.s()
            if (r1 == 0) goto L21
            q0.K r1 = r1.f6121z
            int r1 = r1.f6181c
            goto L22
        L21:
            r1 = r2
        L22:
            r5 = 4
            if (r1 != r5) goto L27
        L25:
            r0.f6180b = r2
        L27:
            q0.D r0 = r4.s()
            r1 = 3
            if (r0 == 0) goto L66
            int r2 = r6.f6139l
            if (r2 == r1) goto L3e
            boolean r2 = r4.f6119x
            if (r2 == 0) goto L37
            goto L3e
        L37:
            java.lang.String r7 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            Y.h.I(r7)
            r7 = 0
            throw r7
        L3e:
            q0.K r0 = r0.f6121z
            int r2 = r0.f6181c
            int r2 = m.AbstractC0457g.c(r2)
            r5 = 1
            if (r2 == 0) goto L62
            if (r2 == r5) goto L62
            if (r2 == r3) goto L63
            if (r2 != r1) goto L50
            goto L63
        L50:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            int r8 = r0.f6181c
            java.lang.String r8 = A.AbstractC0016m.q(r8)
            java.lang.String r0 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            java.lang.String r8 = r0.concat(r8)
            r7.<init>(r8)
            throw r7
        L62:
            r3 = r5
        L63:
            r6.f6139l = r3
            goto L68
        L66:
            r6.f6139l = r1
        L68:
            int r0 = r4.f6097H
            if (r0 != r1) goto L6f
            r4.f()
        L6f:
            r6.q0(r7)
            return r6
    }

    @Override // o0.InterfaceC0528D
    public final int c(int r2) {
            r1 = this;
            r1.n0()
            q0.K r0 = r1.f6153z
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            D1.i.b(r0)
            int r2 = r0.c(r2)
            return r2
    }

    @Override // o0.AbstractC0537M
    public final void c0(long r1, float r3, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.p0(r1, r4)
            return
    }

    @Override // q0.InterfaceC0749a
    public final q0.InterfaceC0749a f() {
            r1 = this;
            q0.K r0 = r1.f6153z
            q0.D r0 = r0.f6179a
            q0.D r0 = r0.s()
            if (r0 == 0) goto L11
            q0.K r0 = r0.f6121z
            if (r0 == 0) goto L11
            q0.I r0 = r0.f6197s
            goto L12
        L11:
            r0 = 0
        L12:
            return r0
    }

    @Override // q0.InterfaceC0749a
    public final void h() {
            r12 = this;
            r0 = 1
            r12.f6149v = r0
            q0.E r1 = r12.f6146s
            r1.h()
            q0.K r2 = r12.f6153z
            boolean r3 = r2.f6186h
            r4 = 0
            q0.D r5 = r2.f6179a
            if (r3 == 0) goto L4e
            I.d r3 = r5.v()
            int r6 = r3.f1755f
            if (r6 <= 0) goto L4e
            java.lang.Object[] r3 = r3.f1753d
            r7 = r4
        L1c:
            r8 = r3[r7]
            q0.D r8 = (q0.C0743D) r8
            q0.K r9 = r8.f6121z
            boolean r9 = r9.f6185g
            if (r9 == 0) goto L4a
            int r9 = r8.q()
            if (r9 != r0) goto L4a
            q0.K r8 = r8.f6121z
            q0.I r9 = r8.f6197s
            D1.i.b(r9)
            q0.I r8 = r8.f6197s
            if (r8 == 0) goto L3a
            L0.a r8 = r8.f6142o
            goto L3b
        L3a:
            r8 = 0
        L3b:
            D1.i.b(r8)
            long r10 = r8.f1901a
            boolean r8 = r9.q0(r10)
            if (r8 == 0) goto L4a
            r8 = 7
            q0.C0743D.P(r5, r4, r8)
        L4a:
            int r7 = r7 + 1
            if (r7 < r6) goto L1c
        L4e:
            q0.t r0 = r12.O()
            q0.s r0 = r0.f6345N
            D1.i.b(r0)
            boolean r3 = r2.f6187i
            if (r3 != 0) goto L63
            boolean r3 = r0.f6208k
            if (r3 != 0) goto L9e
            boolean r3 = r2.f6186h
            if (r3 == 0) goto L9e
        L63:
            r2.f6186h = r4
            int r3 = r2.f6181c
            r6 = 4
            r2.f6181c = r6
            q0.f0 r6 = q0.AbstractC0746G.a(r5)
            r2.g(r4)
            r0.w r6 = (r0.C0851w) r6
            q0.h0 r6 = r6.getSnapshotObserver()
            n.o r7 = new n.o
            r8 = 2
            r7.<init>(r12, r0, r2, r8)
            r6.getClass()
            q0.D r8 = r5.f6101f
            if (r8 == 0) goto L8a
            q0.e r8 = r6.f6315h
            r6.a(r5, r8, r7)
            goto L8f
        L8a:
            q0.e r8 = r6.f6312e
            r6.a(r5, r8, r7)
        L8f:
            r2.f6181c = r3
            boolean r3 = r2.f6193o
            if (r3 == 0) goto L9c
            boolean r0 = r0.f6208k
            if (r0 == 0) goto L9c
            r12.requestLayout()
        L9c:
            r2.f6187i = r4
        L9e:
            boolean r0 = r1.f6123b
            if (r0 == 0) goto Lab
            boolean r0 = r1.e()
            if (r0 == 0) goto Lab
            r1.g()
        Lab:
            r12.f6149v = r4
            return
    }

    @Override // q0.InterfaceC0749a
    public final q0.C0744E i() {
            r1 = this;
            q0.E r0 = r1.f6146s
            return r0
    }

    public final void k0() {
            r7 = this;
            boolean r0 = r7.f6145r
            r1 = 1
            r7.f6145r = r1
            q0.K r2 = r7.f6153z
            if (r0 != 0) goto L13
            boolean r0 = r2.f6185g
            if (r0 == 0) goto L13
            r0 = 6
            q0.D r3 = r2.f6179a
            q0.C0743D.P(r3, r1, r0)
        L13:
            q0.D r0 = r2.f6179a
            I.d r0 = r0.v()
            int r1 = r0.f1755f
            if (r1 <= 0) goto L44
            java.lang.Object[] r0 = r0.f1753d
            r2 = 0
        L20:
            r3 = r0[r2]
            q0.D r3 = (q0.C0743D) r3
            q0.K r4 = r3.f6121z
            q0.I r4 = r4.f6197s
            if (r4 == 0) goto L3c
            int r5 = r4.f6138k
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L37
            r4.k0()
            q0.C0743D.S(r3)
        L37:
            int r2 = r2 + 1
            if (r2 < r1) goto L20
            goto L44
        L3c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope."
            r0.<init>(r1)
            throw r0
        L44:
            return
    }

    @Override // q0.InterfaceC0749a
    public final boolean l() {
            r1 = this;
            boolean r0 = r1.f6145r
            return r0
    }

    public final void l0() {
            r4 = this;
            boolean r0 = r4.f6145r
            if (r0 == 0) goto L27
            r0 = 0
            r4.f6145r = r0
            q0.K r1 = r4.f6153z
            q0.D r1 = r1.f6179a
            I.d r1 = r1.v()
            int r2 = r1.f1755f
            if (r2 <= 0) goto L27
            java.lang.Object[] r1 = r1.f1753d
        L15:
            r3 = r1[r0]
            q0.D r3 = (q0.C0743D) r3
            q0.K r3 = r3.f6121z
            q0.I r3 = r3.f6197s
            D1.i.b(r3)
            r3.l0()
            int r0 = r0 + 1
            if (r0 < r2) goto L15
        L27:
            return
    }

    public final void m0() {
            r7 = this;
            q0.K r0 = r7.f6153z
            int r1 = r0.f6195q
            if (r1 <= 0) goto L34
            q0.D r0 = r0.f6179a
            I.d r0 = r0.v()
            int r1 = r0.f1755f
            if (r1 <= 0) goto L34
            java.lang.Object[] r0 = r0.f1753d
            r2 = 0
            r3 = r2
        L14:
            r4 = r0[r3]
            q0.D r4 = (q0.C0743D) r4
            q0.K r5 = r4.f6121z
            boolean r6 = r5.f6193o
            if (r6 != 0) goto L22
            boolean r6 = r5.f6194p
            if (r6 == 0) goto L29
        L22:
            boolean r6 = r5.f6186h
            if (r6 != 0) goto L29
            r4.O(r2)
        L29:
            q0.I r4 = r5.f6197s
            if (r4 == 0) goto L30
            r4.m0()
        L30:
            int r3 = r3 + 1
            if (r3 < r1) goto L14
        L34:
            return
    }

    public final void n0() {
            r4 = this;
            q0.K r0 = r4.f6153z
            q0.D r1 = r0.f6179a
            r2 = 7
            r3 = 0
            q0.C0743D.P(r1, r3, r2)
            q0.D r0 = r0.f6179a
            q0.D r1 = r0.s()
            if (r1 == 0) goto L29
            int r2 = r0.f6097H
            r3 = 3
            if (r2 != r3) goto L29
            q0.K r2 = r1.f6121z
            int r2 = r2.f6181c
            int r2 = m.AbstractC0457g.c(r2)
            if (r2 == 0) goto L26
            r3 = 2
            if (r2 == r3) goto L27
            int r3 = r1.f6097H
            goto L27
        L26:
            r3 = 1
        L27:
            r0.f6097H = r3
        L29:
            return
    }

    public final void o0() {
            r4 = this;
            r0 = 1
            r4.f6152y = r0
            q0.K r1 = r4.f6153z
            q0.D r1 = r1.f6179a
            q0.D r1 = r1.s()
            boolean r2 = r4.f6145r
            r3 = 0
            if (r2 != 0) goto L1c
            r4.k0()
            boolean r2 = r4.f6136i
            if (r2 == 0) goto L1c
            if (r1 == 0) goto L1c
            r1.O(r3)
        L1c:
            if (r1 == 0) goto L42
            boolean r2 = r4.f6136i
            if (r2 != 0) goto L44
            q0.K r1 = r1.f6121z
            int r2 = r1.f6181c
            r3 = 3
            if (r2 == r3) goto L2c
            r3 = 4
            if (r2 != r3) goto L44
        L2c:
            int r2 = r4.f6138k
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L3b
            int r2 = r1.f6188j
            r4.f6138k = r2
            int r2 = r2 + r0
            r1.f6188j = r2
            goto L44
        L3b:
            java.lang.String r0 = "Place was called on a node which was placed already"
            Y.h.I(r0)
            r0 = 0
            throw r0
        L42:
            r4.f6138k = r3
        L44:
            r4.h()
            return
    }

    public final void p0(long r6, kotlin.jvm.functions.Function1 r8) {
            r5 = this;
            q0.K r0 = r5.f6153z
            q0.D r1 = r0.f6179a
            boolean r1 = r1.f6096G
            if (r1 != 0) goto L79
            r1 = 4
            r0.f6181c = r1
            r1 = 1
            r5.f6140m = r1
            r2 = 0
            r5.f6152y = r2
            long r3 = r5.f6143p
            boolean r3 = L0.h.a(r6, r3)
            if (r3 != 0) goto L26
            boolean r3 = r0.f6194p
            if (r3 != 0) goto L21
            boolean r3 = r0.f6193o
            if (r3 == 0) goto L23
        L21:
            r0.f6186h = r1
        L23:
            r5.m0()
        L26:
            q0.D r1 = r0.f6179a
            q0.f0 r3 = q0.AbstractC0746G.a(r1)
            boolean r4 = r0.f6186h
            if (r4 != 0) goto L4c
            boolean r4 = r5.f6145r
            if (r4 == 0) goto L4c
            q0.Z r1 = r0.a()
            q0.O r1 = r1.G0()
            D1.i.b(r1)
            long r2 = r1.f5243h
            long r2 = L0.h.c(r6, r2)
            r1.y0(r2)
            r5.o0()
            goto L71
        L4c:
            r0.f(r2)
            q0.E r4 = r5.f6146s
            r4.f6126e = r2
            r2 = r3
            r0.w r2 = (r0.C0851w) r2
            q0.h0 r2 = r2.getSnapshotObserver()
            q0.H r4 = new q0.H
            r4.<init>(r0, r3, r6)
            r2.getClass()
            q0.D r3 = r1.f6101f
            if (r3 == 0) goto L6c
            q0.e r3 = r2.f6314g
            r2.a(r1, r3, r4)
            goto L71
        L6c:
            q0.e r3 = r2.f6313f
            r2.a(r1, r3, r4)
        L71:
            r5.f6143p = r6
            r5.f6144q = r8
            r6 = 5
            r0.f6181c = r6
            return
        L79:
            java.lang.String r6 = "place is called on a deactivated node"
            Y.h.H(r6)
            r6 = 0
            throw r6
    }

    public final boolean q0(long r11) {
            r10 = this;
            q0.K r0 = r10.f6153z
            q0.D r1 = r0.f6179a
            boolean r2 = r1.f6096G
            r3 = 0
            if (r2 != 0) goto Lef
            q0.D r1 = r1.s()
            q0.D r2 = r0.f6179a
            boolean r4 = r2.f6119x
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L1e
            if (r1 == 0) goto L1c
            boolean r1 = r1.f6119x
            if (r1 == 0) goto L1c
            goto L1e
        L1c:
            r1 = r6
            goto L1f
        L1e:
            r1 = r5
        L1f:
            r2.f6119x = r1
            q0.K r1 = r2.f6121z
            boolean r1 = r1.f6185g
            if (r1 != 0) goto L41
            L0.a r1 = r10.f6142o
            if (r1 != 0) goto L2d
            r1 = r6
            goto L33
        L2d:
            long r7 = r1.f1901a
            boolean r1 = L0.a.b(r7, r11)
        L33:
            if (r1 != 0) goto L36
            goto L41
        L36:
            r0.w r11 = r2.f6107l
            if (r11 == 0) goto L3d
            r11.l(r2, r5)
        L3d:
            r2.T()
            return r6
        L41:
            L0.a r1 = new L0.a
            r1.<init>(r11)
            r10.f6142o = r1
            r10.h0(r11)
            q0.E r1 = r10.f6146s
            r1.f6125d = r6
            I.d r1 = r2.v()
            int r4 = r1.f1755f
            if (r4 <= 0) goto L6e
            java.lang.Object[] r1 = r1.f1753d
            r7 = r6
        L5a:
            r8 = r1[r7]
            q0.D r8 = (q0.C0743D) r8
            q0.K r8 = r8.f6121z
            q0.I r8 = r8.f6197s
            D1.i.b(r8)
            q0.E r8 = r8.f6146s
            r8.getClass()
            int r7 = r7 + 1
            if (r7 < r4) goto L5a
        L6e:
            boolean r1 = r10.f6141n
            if (r1 == 0) goto L75
            long r7 = r10.f5241f
            goto L7b
        L75:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            long r7 = i0.c.c(r1, r1)
        L7b:
            r10.f6141n = r5
            q0.Z r1 = r0.a()
            q0.O r1 = r1.G0()
            if (r1 == 0) goto L89
            r4 = r5
            goto L8a
        L89:
            r4 = r6
        L8a:
            if (r4 == 0) goto Le9
            r3 = 2
            r0.f6181c = r3
            r0.f6185g = r6
            q0.f0 r3 = q0.AbstractC0746G.a(r2)
            r0.w r3 = (r0.C0851w) r3
            q0.h0 r3 = r3.getSnapshotObserver()
            H0.e r4 = new H0.e
            r9 = 1
            r4.<init>(r0, r11, r9)
            r3.getClass()
            q0.D r11 = r2.f6101f
            if (r11 == 0) goto Lae
            q0.e r11 = r3.f6309b
            r3.a(r2, r11, r4)
            goto Lb3
        Lae:
            q0.e r11 = r3.f6310c
            r3.a(r2, r11, r4)
        Lb3:
            r0.f6186h = r5
            r0.f6187i = r5
            boolean r11 = q0.AbstractC0754f.p(r2)
            if (r11 == 0) goto Lc2
            r0.f6183e = r5
            r0.f6184f = r5
            goto Lc4
        Lc2:
            r0.f6182d = r5
        Lc4:
            r11 = 5
            r0.f6181c = r11
            int r11 = r1.f5239d
            int r12 = r1.f5240e
            long r11 = i0.c.c(r11, r12)
            r10.g0(r11)
            r11 = 32
            long r11 = r7 >> r11
            int r11 = (int) r11
            int r12 = r1.f5239d
            if (r11 != r12) goto Le8
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r7
            int r11 = (int) r11
            int r12 = r1.f5240e
            if (r11 == r12) goto Le7
            goto Le8
        Le7:
            r5 = r6
        Le8:
            return r5
        Le9:
            java.lang.String r11 = "Lookahead result from lookaheadRemeasure cannot be null"
            Y.h.I(r11)
            throw r3
        Lef:
            java.lang.String r11 = "measure is called on a deactivated node"
            Y.h.H(r11)
            throw r3
    }

    @Override // q0.InterfaceC0749a
    public final void requestLayout() {
            r2 = this;
            q0.K r0 = r2.f6153z
            q0.D r0 = r0.f6179a
            r1 = 0
            r0.O(r1)
            return
    }

    @Override // o0.AbstractC0537M, o0.InterfaceC0528D
    public final java.lang.Object t() {
            r1 = this;
            java.lang.Object r0 = r1.f6151x
            return r0
    }
}
