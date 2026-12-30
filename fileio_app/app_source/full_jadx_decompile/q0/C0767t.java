package q0;
/* renamed from: q0.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0767t extends q0.Z {

    /* renamed from: O  reason: collision with root package name */
    public static final Z.C0206g f6343O = null;

    /* renamed from: M  reason: collision with root package name */
    public final q0.n0 f6344M;

    /* renamed from: N  reason: collision with root package name */
    public q0.C0766s f6345N;

    static {
            Z.g r0 = Z.J.g()
            int r1 = Z.C0218t.f3289h
            long r1 = Z.C0218t.f3285d
            r0.e(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.k(r1)
            r1 = 1
            r0.l(r1)
            q0.C0767t.f6343O = r0
            return
    }

    public C0767t(q0.C0743D r3) {
            r2 = this;
            r2.<init>(r3)
            q0.n0 r0 = new q0.n0
            r0.<init>()
            r1 = 0
            r0.f2864g = r1
            r2.f6344M = r0
            r0.f2868k = r2
            q0.D r3 = r3.f6101f
            if (r3 == 0) goto L19
            q0.s r3 = new q0.s
            r3.<init>(r2)
            goto L1a
        L19:
            r3 = 0
        L1a:
            r2.f6345N = r3
            return
    }

    @Override // q0.Z
    public final void D0() {
            r1 = this;
            q0.s r0 = r1.f6345N
            if (r0 != 0) goto Lb
            q0.s r0 = new q0.s
            r0.<init>(r1)
            r1.f6345N = r0
        Lb:
            return
    }

    @Override // q0.Z
    public final q0.O G0() {
            r1 = this;
            q0.s r0 = r1.f6345N
            return r0
    }

    @Override // q0.Z
    public final S.p I0() {
            r1 = this;
            q0.n0 r0 = r1.f6344M
            return r0
    }

    @Override // o0.InterfaceC0528D
    public final int N(int r4) {
            r3 = this;
            q0.D r0 = r3.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.m()
            int r4 = r1.a(r2, r0, r4)
            return r4
    }

    @Override // q0.Z
    public final void N0(q0.C0752d r20, long r21, q0.r r23, boolean r24, boolean r25) {
            r19 = this;
            r0 = r19
            r1 = r20
            r8 = r21
            r7 = r23
            r2 = 0
            r6 = 1
            q0.D r3 = r0.f6264o
            int r4 = r1.f6283d
            switch(r4) {
                case 1: goto L20;
                default: goto L11;
            }
        L11:
            x0.i r4 = r3.o()
            if (r4 == 0) goto L1d
            boolean r4 = r4.f7827f
            if (r4 != r6) goto L1d
            r4 = r6
            goto L1e
        L1d:
            r4 = r2
        L1e:
            r4 = r4 ^ r6
            goto L21
        L20:
            r4 = r6
        L21:
            if (r4 == 0) goto L56
            boolean r4 = Y.d.Z(r21)
            if (r4 != 0) goto L2a
            goto L39
        L2a:
            q0.e0 r4 = r0.f6263G
            if (r4 == 0) goto L53
            boolean r5 = r0.f6268s
            if (r5 == 0) goto L53
            boolean r4 = r4.j(r8)
            if (r4 == 0) goto L39
            goto L53
        L39:
            if (r24 == 0) goto L56
            long r4 = r19.H0()
            float r4 = r0.z0(r8, r4)
            boolean r5 = java.lang.Float.isInfinite(r4)
            if (r5 != 0) goto L56
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L56
            r17 = r2
        L51:
            r2 = r6
            goto L58
        L53:
            r17 = r25
            goto L51
        L56:
            r17 = r25
        L58:
            if (r2 == 0) goto Ldc
            int r5 = r7.f6340f
            I.d r2 = r3.u()
            int r3 = r2.f1755f
            if (r3 <= 0) goto Ld8
            int r3 = r3 - r6
            java.lang.Object[] r4 = r2.f1753d
            r18 = r3
        L69:
            r2 = r4[r18]
            q0.D r2 = (q0.C0743D) r2
            boolean r3 = r2.E()
            if (r3 == 0) goto Lca
            int r3 = r1.f6283d
            switch(r3) {
                case 1: goto L96;
                default: goto L78;
            }
        L78:
            G.t r2 = r2.f6120y
            java.lang.Object r3 = r2.f1559d
            q0.Z r3 = (q0.Z) r3
            long r12 = r3.F0(r8, r6)
            java.lang.Object r2 = r2.f1559d
            r10 = r2
            q0.Z r10 = (q0.Z) r10
            q0.d r11 = q0.Z.f6257L
            r15 = 1
            r14 = r23
            r16 = r17
            r10.M0(r11, r12, r14, r15, r16)
            r10 = r4
            r11 = r5
            r12 = r6
            r13 = r7
            goto La5
        L96:
            r10 = r4
            r3 = r21
            r11 = r5
            r5 = r23
            r12 = r6
            r6 = r24
            r13 = r7
            r7 = r17
            r2.w(r3, r5, r6, r7)
        La5:
            long r2 = r23.a()
            r4 = 32
            long r4 = r2 >> r4
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto Lce
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            if (r2 == 0) goto Lce
            boolean r2 = r13.f6342h
            if (r2 == 0) goto Lda
            int r2 = r13.f6341g
            int r2 = r2 - r12
            r13.f6340f = r2
            goto Lce
        Lca:
            r10 = r4
            r11 = r5
            r12 = r6
            r13 = r7
        Lce:
            int r18 = r18 + (-1)
            if (r18 >= 0) goto Ld3
            goto Lda
        Ld3:
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            goto L69
        Ld8:
            r11 = r5
            r13 = r7
        Lda:
            r13.f6340f = r11
        Ldc:
            return
    }

    @Override // o0.InterfaceC0528D
    public final int Q(int r4) {
            r3 = this;
            q0.D r0 = r3.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.m()
            int r4 = r1.h(r2, r0, r4)
            return r4
    }

    @Override // o0.InterfaceC0528D
    public final int R(int r4) {
            r3 = this;
            q0.D r0 = r3.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.m()
            int r4 = r1.g(r2, r0, r4)
            return r4
    }

    @Override // q0.Z
    public final void U0(Z.InterfaceC0215p r7, c0.C0289b r8) {
            r6 = this;
            q0.D r0 = r6.f6264o
            q0.f0 r1 = q0.AbstractC0746G.a(r0)
            I.d r0 = r0.u()
            int r2 = r0.f1755f
            if (r2 <= 0) goto L22
            java.lang.Object[] r0 = r0.f1753d
            r3 = 0
        L11:
            r4 = r0[r3]
            q0.D r4 = (q0.C0743D) r4
            boolean r5 = r4.E()
            if (r5 == 0) goto L1e
            r4.j(r7, r8)
        L1e:
            int r3 = r3 + 1
            if (r3 < r2) goto L11
        L22:
            r0.w r1 = (r0.C0851w) r1
            boolean r8 = r1.getShowLayoutBounds()
            if (r8 == 0) goto L2f
            Z.g r8 = q0.C0767t.f6343O
            r6.B0(r7, r8)
        L2f:
            return
    }

    @Override // o0.InterfaceC0528D
    public final o0.AbstractC0537M a(long r7) {
            r6 = this;
            r6.h0(r7)
            q0.D r0 = r6.f6264o
            I.d r1 = r0.v()
            int r2 = r1.f1755f
            if (r2 <= 0) goto L1f
            java.lang.Object[] r1 = r1.f1753d
            r3 = 0
        L10:
            r4 = r1[r3]
            q0.D r4 = (q0.C0743D) r4
            q0.K r4 = r4.f6121z
            q0.J r4 = r4.f6196r
            r5 = 3
            r4.f6166n = r5
            int r3 = r3 + 1
            if (r3 < r2) goto L10
        L1f:
            o0.E r1 = r0.f6113r
            java.util.List r0 = r0.m()
            o0.F r7 = r1.c(r6, r0, r7)
            r6.X0(r7)
            r6.S0()
            return r6
    }

    @Override // o0.InterfaceC0528D
    public final int c(int r4) {
            r3 = this;
            q0.D r0 = r3.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.m()
            int r4 = r1.f(r2, r0, r4)
            return r4
    }

    @Override // o0.AbstractC0537M
    public final void c0(long r1, float r3, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.V0(r1, r3, r4)
            boolean r1 = r0.f6207j
            if (r1 == 0) goto L8
            goto L14
        L8:
            r0.T0()
            q0.D r1 = r0.f6264o
            q0.K r1 = r1.f6121z
            q0.J r1 = r1.f6196r
            r1.p0()
        L14:
            return
    }

    @Override // q0.N
    public final int k0(o0.C0560l r6) {
            r5 = this;
            q0.s r0 = r5.f6345N
            if (r0 == 0) goto L9
            int r6 = r0.k0(r6)
            goto L46
        L9:
            q0.D r0 = r5.f6264o
            q0.K r0 = r0.f6121z
            q0.J r0 = r0.f6196r
            q0.K r1 = r0.f6160H
            int r2 = r1.f6181c
            r3 = 1
            q0.E r4 = r0.f6174v
            if (r2 != r3) goto L23
            r4.f6125d = r3
            boolean r2 = r4.f6123b
            if (r2 == 0) goto L25
            r1.f6183e = r3
            r1.f6184f = r3
            goto L25
        L23:
            r4.f6126e = r3
        L25:
            q0.t r1 = r0.O()
            r1.f6208k = r3
            r0.h()
            q0.t r0 = r0.O()
            r1 = 0
            r0.f6208k = r1
            java.util.HashMap r0 = r4.f6128g
            java.lang.Object r6 = r0.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L44
            int r6 = r6.intValue()
            goto L46
        L44:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
        L46:
            return r6
    }
}
