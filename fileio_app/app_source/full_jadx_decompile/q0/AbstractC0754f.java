package q0;
/* renamed from: q0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0754f {

    /* renamed from: a  reason: collision with root package name */
    public static final q0.C0752d f6300a = null;

    static {
            q0.d r0 = new q0.d
            r1 = 0
            r0.<init>(r1)
            q0.AbstractC0754f.f6300a = r0
            return
    }

    public static final long a(float r4, boolean r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            if (r5 == 0) goto La
            r4 = 1
            goto Lc
        La:
            r4 = 0
        Lc:
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final void b(I.d r2, S.p r3) {
            q0.D r3 = t(r3)
            I.d r3 = r3.v()
            int r0 = r3.f1755f
            if (r0 <= 0) goto L21
            int r0 = r0 + (-1)
            java.lang.Object[] r3 = r3.f1753d
        L10:
            r1 = r3[r0]
            q0.D r1 = (q0.C0743D) r1
            G.t r1 = r1.f6120y
            java.lang.Object r1 = r1.f1561f
            S.p r1 = (S.p) r1
            r2.b(r1)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L10
        L21:
            return
    }

    public static final int c(q0.N r4, o0.C0560l r5) {
            q0.N r0 = r4.n0()
            if (r0 == 0) goto L5a
            o0.F r1 = r4.r0()
            java.util.Map r1 = r1.i()
            boolean r1 = r1.containsKey(r5)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L2b
            o0.F r4 = r4.r0()
            java.util.Map r4 = r4.i()
            java.lang.Object r4 = r4.get(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L59
            int r2 = r4.intValue()
            goto L59
        L2b:
            int r1 = r0.m0(r5)
            if (r1 != r2) goto L32
            goto L59
        L32:
            r2 = 1
            r0.f6207j = r2
            r4.f6208k = r2
            r4.v0()
            r2 = 0
            r0.f6207j = r2
            r4.f6208k = r2
            boolean r4 = r5 instanceof o0.C0560l
            if (r4 == 0) goto L51
            long r4 = r0.t0()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
        L4d:
            int r4 = (int) r4
            int r1 = r1 + r4
            r2 = r1
            goto L59
        L51:
            long r4 = r0.t0()
            r0 = 32
            long r4 = r4 >> r0
            goto L4d
        L59:
            return r2
        L5a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Child of "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = " cannot be null when calculating alignment line"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            Y.h.I(r4)
            r4 = 0
            throw r4
    }

    public static final boolean d(q0.C0751c r1) {
            q0.D r1 = t(r1)
            G.t r1 = r1.f6120y
            java.lang.Object r1 = r1.f1560e
            q0.n0 r1 = (q0.n0) r1
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode"
            D1.i.c(r1, r0)
            boolean r1 = r1.f6330q
            return r1
    }

    public static final S.p e(q0.InterfaceC0760l r3, int r4) {
            S.p r3 = (S.p) r3
            S.p r3 = r3.f2861d
            S.p r3 = r3.f2866i
            r0 = 0
            if (r3 != 0) goto La
            goto L21
        La:
            int r1 = r3.f2864g
            r1 = r1 & r4
            if (r1 != 0) goto L10
            goto L21
        L10:
            if (r3 == 0) goto L21
            int r1 = r3.f2863f
            r2 = r1 & 2
            if (r2 == 0) goto L19
            goto L21
        L19:
            r1 = r1 & r4
            if (r1 == 0) goto L1e
            r0 = r3
            goto L21
        L1e:
            S.p r3 = r3.f2866i
            goto L10
        L21:
            return r0
    }

    public static final S.p f(I.d r1) {
            if (r1 == 0) goto L14
            boolean r0 = r1.k()
            if (r0 == 0) goto L9
            goto L14
        L9:
            int r0 = r1.f1755f
            int r0 = r0 + (-1)
            java.lang.Object r1 = r1.n(r0)
            S.p r1 = (S.p) r1
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
    }

    public static final q0.InterfaceC0770w g(S.p r2) {
            int r0 = r2.f2863f
            r0 = r0 & 2
            r1 = 0
            if (r0 == 0) goto L31
            boolean r0 = r2 instanceof q0.InterfaceC0770w
            if (r0 == 0) goto Le
            q0.w r2 = (q0.InterfaceC0770w) r2
            return r2
        Le:
            boolean r0 = r2 instanceof q0.AbstractC0761m
            if (r0 == 0) goto L31
            q0.m r2 = (q0.AbstractC0761m) r2
            S.p r2 = r2.f6326r
        L16:
            if (r2 == 0) goto L31
            boolean r0 = r2 instanceof q0.InterfaceC0770w
            if (r0 == 0) goto L1f
            q0.w r2 = (q0.InterfaceC0770w) r2
            return r2
        L1f:
            boolean r0 = r2 instanceof q0.AbstractC0761m
            if (r0 == 0) goto L2e
            int r0 = r2.f2863f
            r0 = r0 & 2
            if (r0 == 0) goto L2e
            q0.m r2 = (q0.AbstractC0761m) r2
            S.p r2 = r2.f6326r
            goto L16
        L2e:
            S.p r2 = r2.f2866i
            goto L16
        L31:
            return r1
    }

    public static final int h(long r5, long r7) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r5 & r0
            int r2 = (int) r2
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Le
            r2 = r4
            goto Lf
        Le:
            r2 = r3
        Lf:
            long r0 = r0 & r7
            int r0 = (int) r0
            if (r0 == 0) goto L14
            r3 = r4
        L14:
            if (r2 == r3) goto L1a
            if (r2 == 0) goto L19
            r4 = -1
        L19:
            return r4
        L1a:
            r0 = 32
            long r5 = r5 >> r0
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r6 = r7 >> r0
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r5 = r5 - r6
            float r5 = java.lang.Math.signum(r5)
            int r5 = (int) r5
            return r5
    }

    public static final java.lang.Object i(q0.InterfaceC0759k r1, G.AbstractC0114p0 r2) {
            r0 = r1
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L19
            q0.D r1 = t(r1)
            G.w r1 = r1.f6118w
            O.r r1 = (O.r) r1
            r1.getClass()
            java.lang.Object r1 = G.C0089d.K(r1, r2)
            return r1
        L19:
            java.lang.String r1 = "Cannot read CompositionLocal because the Modifier node is not currently attached."
            Y.h.I(r1)
            r1 = 0
            throw r1
    }

    public static final q0.p0 j(q0.InterfaceC0760l r9, java.lang.Object r10) {
            r0 = r9
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto L8c
            S.p r0 = r0.f2865h
            q0.D r9 = t(r9)
        Lf:
            r1 = 0
            if (r9 == 0) goto L8b
            G.t r2 = r9.f6120y
            java.lang.Object r2 = r2.f1561f
            S.p r2 = (S.p) r2
            int r2 = r2.f2864g
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r3
            if (r2 == 0) goto L7a
        L1f:
            if (r0 == 0) goto L7a
            int r2 = r0.f2863f
            r2 = r2 & r3
            if (r2 == 0) goto L77
            r2 = r0
            r4 = r1
        L28:
            if (r2 == 0) goto L77
            boolean r5 = r2 instanceof q0.p0
            if (r5 == 0) goto L3b
            q0.p0 r2 = (q0.p0) r2
            java.lang.Object r5 = r2.t()
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto L72
            return r2
        L3b:
            int r5 = r2.f2863f
            r5 = r5 & r3
            if (r5 == 0) goto L72
            boolean r5 = r2 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L72
            r5 = r2
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r6 = 0
        L4a:
            r7 = 1
            if (r5 == 0) goto L6f
            int r8 = r5.f2863f
            r8 = r8 & r3
            if (r8 == 0) goto L6c
            int r6 = r6 + 1
            if (r6 != r7) goto L58
            r2 = r5
            goto L6c
        L58:
            if (r4 != 0) goto L63
            I.d r4 = new I.d
            r7 = 16
            S.p[] r7 = new S.p[r7]
            r4.<init>(r7)
        L63:
            if (r2 == 0) goto L69
            r4.b(r2)
            r2 = r1
        L69:
            r4.b(r5)
        L6c:
            S.p r5 = r5.f2866i
            goto L4a
        L6f:
            if (r6 != r7) goto L72
            goto L28
        L72:
            S.p r2 = f(r4)
            goto L28
        L77:
            S.p r0 = r0.f2865h
            goto L1f
        L7a:
            q0.D r9 = r9.s()
            if (r9 == 0) goto L89
            G.t r0 = r9.f6120y
            if (r0 == 0) goto L89
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto Lf
        L89:
            r0 = r1
            goto Lf
        L8b:
            return r1
        L8c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "visitAncestors called on an unattached node"
            r9.<init>(r10)
            throw r9
    }

    public static final q0.p0 k(q0.p0 r10) {
            r0 = r10
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto L98
            S.p r0 = r0.f2865h
            q0.D r1 = t(r10)
        Lf:
            r2 = 0
            if (r1 == 0) goto L97
            G.t r3 = r1.f6120y
            java.lang.Object r3 = r3.f1561f
            S.p r3 = (S.p) r3
            int r3 = r3.f2864g
            r4 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 & r4
            if (r3 == 0) goto L84
        L1f:
            if (r0 == 0) goto L84
            int r3 = r0.f2863f
            r3 = r3 & r4
            if (r3 == 0) goto L81
            r3 = r0
            r5 = r2
        L28:
            if (r3 == 0) goto L81
            boolean r6 = r3 instanceof q0.p0
            if (r6 == 0) goto L45
            q0.p0 r3 = (q0.p0) r3
            java.lang.Object r6 = r10.t()
            java.lang.Object r7 = r3.t()
            boolean r6 = D1.i.a(r6, r7)
            if (r6 == 0) goto L7c
            boolean r6 = S.a.a(r10, r3)
            if (r6 == 0) goto L7c
            return r3
        L45:
            int r6 = r3.f2863f
            r6 = r6 & r4
            if (r6 == 0) goto L7c
            boolean r6 = r3 instanceof q0.AbstractC0761m
            if (r6 == 0) goto L7c
            r6 = r3
            q0.m r6 = (q0.AbstractC0761m) r6
            S.p r6 = r6.f6326r
            r7 = 0
        L54:
            r8 = 1
            if (r6 == 0) goto L79
            int r9 = r6.f2863f
            r9 = r9 & r4
            if (r9 == 0) goto L76
            int r7 = r7 + 1
            if (r7 != r8) goto L62
            r3 = r6
            goto L76
        L62:
            if (r5 != 0) goto L6d
            I.d r5 = new I.d
            r8 = 16
            S.p[] r8 = new S.p[r8]
            r5.<init>(r8)
        L6d:
            if (r3 == 0) goto L73
            r5.b(r3)
            r3 = r2
        L73:
            r5.b(r6)
        L76:
            S.p r6 = r6.f2866i
            goto L54
        L79:
            if (r7 != r8) goto L7c
            goto L28
        L7c:
            S.p r3 = f(r5)
            goto L28
        L81:
            S.p r0 = r0.f2865h
            goto L1f
        L84:
            q0.D r1 = r1.s()
            if (r1 == 0) goto L94
            G.t r0 = r1.f6120y
            if (r0 == 0) goto L94
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto Lf
        L94:
            r0 = r2
            goto Lf
        L97:
            return r2
        L98:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r10.<init>(r0)
            throw r10
    }

    public static final int l(int[] r3) {
            r0 = 2
            r0 = r3[r0]
            r1 = 0
            r1 = r3[r1]
            int r0 = r0 - r1
            r1 = 3
            r1 = r3[r1]
            r2 = 1
            r3 = r3[r2]
            int r1 = r1 - r3
            int r3 = java.lang.Math.min(r0, r1)
            return r3
    }

    public static final void m(q0.InterfaceC0763o r1) {
            r0 = r1
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L11
            r0 = 1
            q0.Z r1 = r(r1, r0)
            r1.O0()
        L11:
            return
    }

    public static final void n(q0.InterfaceC0770w r0) {
            q0.D r0 = t(r0)
            r0.A()
            return
    }

    public static final void o(q0.m0 r0) {
            q0.D r0 = t(r0)
            r0.B()
            return
    }

    public static final boolean p(q0.C0743D r1) {
            q0.D r0 = r1.f6101f
            if (r0 == 0) goto L18
            q0.D r0 = r1.s()
            if (r0 == 0) goto Ld
            q0.D r0 = r0.f6101f
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L16
            q0.K r1 = r1.f6121z
            boolean r1 = r1.f6180b
            if (r1 == 0) goto L18
        L16:
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            return r1
    }

    public static final void q(S.p r2, kotlin.jvm.functions.Function0 r3) {
            q0.c0 r0 = r2.f2867j
            if (r0 != 0) goto Le
            q0.c0 r0 = new q0.c0
            r1 = r2
            q0.b0 r1 = (q0.b0) r1
            r0.<init>(r1)
            r2.f2867j = r0
        Le:
            q0.f0 r2 = u(r2)
            r0.w r2 = (r0.C0851w) r2
            q0.h0 r2 = r2.getSnapshotObserver()
            q0.e r1 = q0.C0753e.f6290j
            r2.a(r0, r1, r3)
            return
    }

    public static final q0.Z r(q0.InterfaceC0760l r2, int r3) {
            r0 = r2
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            q0.Z r0 = r0.f2868k
            D1.i.b(r0)
            S.p r1 = r0.I0()
            if (r1 == r2) goto L11
            goto L1c
        L11:
            boolean r2 = q0.a0.h(r3)
            if (r2 == 0) goto L1c
            q0.Z r0 = r0.f6265p
            D1.i.b(r0)
        L1c:
            return r0
    }

    public static final q0.Z s(q0.InterfaceC0760l r2) {
            r0 = r2
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r0 = r0.f2873p
            r1 = 0
            if (r0 == 0) goto L1e
            r0 = 2
            q0.Z r2 = r(r2, r0)
            S.p r0 = r2.I0()
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L18
            return r2
        L18:
            java.lang.String r2 = "LayoutCoordinates is not attached."
            Y.h.I(r2)
            throw r1
        L1e:
            java.lang.String r2 = "Cannot get LayoutCoordinates, Modifier.Node is not attached."
            Y.h.I(r2)
            throw r1
    }

    public static final q0.C0743D t(q0.InterfaceC0760l r0) {
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            q0.Z r0 = r0.f2868k
            if (r0 == 0) goto Lb
            q0.D r0 = r0.f6264o
            return r0
        Lb:
            java.lang.String r0 = "Cannot obtain node coordinator. Is the Modifier.Node attached?"
            Y.h.J(r0)
            r0 = 0
            throw r0
    }

    public static final q0.f0 u(q0.InterfaceC0760l r0) {
            q0.D r0 = t(r0)
            r0.w r0 = r0.f6107l
            if (r0 == 0) goto L9
            return r0
        L9:
            java.lang.String r0 = "This node does not have an owner."
            Y.h.J(r0)
            r0 = 0
            throw r0
    }

    public static final android.view.View v(q0.InterfaceC0760l r1) {
            r0 = r1
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L14
            q0.D r1 = t(r1)
            q0.f0 r1 = q0.AbstractC0746G.a(r1)
            android.view.View r1 = (android.view.View) r1
            return r1
        L14:
            java.lang.String r1 = "Cannot get View because the Modifier node is not currently attached."
            Y.h.I(r1)
            r1 = 0
            throw r1
    }

    public static final void w(k0.C0405m r11, kotlin.jvm.functions.Function1 r12) {
            S.p r0 = r11.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto Laa
            S.p r0 = r0.f2865h
            q0.D r1 = t(r11)
        Lc:
            if (r1 == 0) goto La9
            G.t r2 = r1.f6120y
            java.lang.Object r2 = r2.f1561f
            S.p r2 = (S.p) r2
            int r2 = r2.f2864g
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r3
            r4 = 0
            if (r2 == 0) goto L96
        L1c:
            if (r0 == 0) goto L96
            int r2 = r0.f2863f
            r2 = r2 & r3
            if (r2 == 0) goto L93
            r2 = r0
            r5 = r4
        L25:
            if (r2 == 0) goto L93
            boolean r6 = r2 instanceof q0.p0
            r7 = 1
            if (r6 == 0) goto L4d
            q0.p0 r2 = (q0.p0) r2
            java.lang.Object r6 = r2.t()
            java.lang.String r8 = "androidx.compose.ui.input.pointer.PointerHoverIcon"
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L4a
            boolean r6 = S.a.a(r11, r2)
            if (r6 == 0) goto L4a
            java.lang.Object r2 = r12.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r7 = r2.booleanValue()
        L4a:
            if (r7 != 0) goto L8e
            return
        L4d:
            int r6 = r2.f2863f
            r6 = r6 & r3
            r8 = 0
            if (r6 == 0) goto L55
            r6 = r7
            goto L56
        L55:
            r6 = r8
        L56:
            if (r6 == 0) goto L8e
            boolean r6 = r2 instanceof q0.AbstractC0761m
            if (r6 == 0) goto L8e
            r6 = r2
            q0.m r6 = (q0.AbstractC0761m) r6
            S.p r6 = r6.f6326r
            r9 = r8
        L62:
            if (r6 == 0) goto L8b
            int r10 = r6.f2863f
            r10 = r10 & r3
            if (r10 == 0) goto L6b
            r10 = r7
            goto L6c
        L6b:
            r10 = r8
        L6c:
            if (r10 == 0) goto L88
            int r9 = r9 + 1
            if (r9 != r7) goto L74
            r2 = r6
            goto L88
        L74:
            if (r5 != 0) goto L7f
            I.d r5 = new I.d
            r10 = 16
            S.p[] r10 = new S.p[r10]
            r5.<init>(r10)
        L7f:
            if (r2 == 0) goto L85
            r5.b(r2)
            r2 = r4
        L85:
            r5.b(r6)
        L88:
            S.p r6 = r6.f2866i
            goto L62
        L8b:
            if (r9 != r7) goto L8e
            goto L25
        L8e:
            S.p r2 = f(r5)
            goto L25
        L93:
            S.p r0 = r0.f2865h
            goto L1c
        L96:
            q0.D r1 = r1.s()
            if (r1 == 0) goto La6
            G.t r0 = r1.f6120y
            if (r0 == 0) goto La6
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto Lc
        La6:
            r0 = r4
            goto Lc
        La9:
            return
        Laa:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitAncestors called on an unattached node"
            r11.<init>(r12)
            throw r11
    }

    public static final void x(q0.p0 r12, kotlin.jvm.functions.Function1 r13) {
            r0 = r12
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r1 = r0.f2873p
            r2 = 0
            if (r1 == 0) goto Lb0
            I.d r1 = new I.d
            r3 = 16
            S.p[] r4 = new S.p[r3]
            r1.<init>(r4)
            S.p r4 = r0.f2866i
            if (r4 != 0) goto L1b
            b(r1, r0)
            goto L1e
        L1b:
            r1.b(r4)
        L1e:
            boolean r0 = r1.l()
            if (r0 == 0) goto Laf
            int r0 = r1.f1755f
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r1.n(r0)
            S.p r0 = (S.p) r0
            int r5 = r0.f2864g
            r6 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r6
            if (r5 == 0) goto Laa
            r5 = r0
        L36:
            if (r5 == 0) goto Laa
            int r7 = r5.f2863f
            r7 = r7 & r6
            if (r7 == 0) goto La7
            r8 = r2
            r7 = r5
        L3f:
            if (r7 == 0) goto La7
            boolean r9 = r7 instanceof q0.p0
            if (r9 == 0) goto L6e
            q0.p0 r7 = (q0.p0) r7
            java.lang.Object r9 = r12.t()
            java.lang.Object r10 = r7.t()
            boolean r9 = D1.i.a(r9, r10)
            if (r9 == 0) goto L62
            boolean r9 = S.a.a(r12, r7)
            if (r9 == 0) goto L62
            java.lang.Object r7 = r13.invoke(r7)
            q0.o0 r7 = (q0.o0) r7
            goto L64
        L62:
            q0.o0 r7 = q0.o0.f6331d
        L64:
            q0.o0 r9 = q0.o0.f6333f
            if (r7 != r9) goto L69
            return
        L69:
            q0.o0 r9 = q0.o0.f6332e
            if (r7 == r9) goto L1e
            goto La2
        L6e:
            int r9 = r7.f2863f
            r9 = r9 & r6
            if (r9 == 0) goto La2
            boolean r9 = r7 instanceof q0.AbstractC0761m
            if (r9 == 0) goto La2
            r9 = r7
            q0.m r9 = (q0.AbstractC0761m) r9
            S.p r9 = r9.f6326r
            r10 = 0
        L7d:
            if (r9 == 0) goto L9f
            int r11 = r9.f2863f
            r11 = r11 & r6
            if (r11 == 0) goto L9c
            int r10 = r10 + 1
            if (r10 != r4) goto L8a
            r7 = r9
            goto L9c
        L8a:
            if (r8 != 0) goto L93
            I.d r8 = new I.d
            S.p[] r11 = new S.p[r3]
            r8.<init>(r11)
        L93:
            if (r7 == 0) goto L99
            r8.b(r7)
            r7 = r2
        L99:
            r8.b(r9)
        L9c:
            S.p r9 = r9.f2866i
            goto L7d
        L9f:
            if (r10 != r4) goto La2
            goto L3f
        La2:
            S.p r7 = f(r8)
            goto L3f
        La7:
            S.p r5 = r5.f2866i
            goto L36
        Laa:
            b(r1, r0)
            goto L1e
        Laf:
            return
        Lb0:
            java.lang.String r12 = "visitSubtreeIf called on an unattached node"
            Y.h.I(r12)
            throw r2
    }
}
