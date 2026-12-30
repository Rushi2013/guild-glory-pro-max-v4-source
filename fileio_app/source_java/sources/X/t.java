package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t extends S.p implements q0.InterfaceC0759k, q0.b0, p0.InterfaceC0687e {

    /* renamed from: q  reason: collision with root package name */
    public boolean f3081q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3082r;

    /* renamed from: s  reason: collision with root package name */
    public X.s f3083s;

    public static final boolean y0(X.t r11) {
            S.p r11 = r11.f2861d
            boolean r0 = r11.f2873p
            r1 = 0
            if (r0 == 0) goto La8
            I.d r0 = new I.d
            r2 = 16
            S.p[] r3 = new S.p[r2]
            r0.<init>(r3)
            S.p r3 = r11.f2866i
            if (r3 != 0) goto L18
            q0.AbstractC0754f.b(r0, r11)
            goto L1b
        L18:
            r0.b(r3)
        L1b:
            boolean r11 = r0.l()
            r3 = 0
            if (r11 == 0) goto La7
            int r11 = r0.f1755f
            r4 = 1
            int r11 = r11 - r4
            java.lang.Object r11 = r0.n(r11)
            S.p r11 = (S.p) r11
            int r5 = r11.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto La2
            r5 = r11
        L33:
            if (r5 == 0) goto La2
            int r6 = r5.f2863f
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L9f
            r7 = r1
            r6 = r5
        L3d:
            if (r6 == 0) goto L9f
            boolean r8 = r6 instanceof X.t
            if (r8 == 0) goto L64
            X.t r6 = (X.t) r6
            X.s r8 = r6.f3083s
            if (r8 == 0) goto L9a
            X.s r11 = r6.x0()
            int r11 = r11.ordinal()
            if (r11 == 0) goto L62
            if (r11 == r4) goto L62
            r0 = 2
            if (r11 == r0) goto L62
            r0 = 3
            if (r11 != r0) goto L5c
            goto L63
        L5c:
            M1.o r11 = new M1.o
            r11.<init>()
            throw r11
        L62:
            r3 = r4
        L63:
            return r3
        L64:
            int r8 = r6.f2863f
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L9a
            boolean r8 = r6 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L9a
            r8 = r6
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r3
        L74:
            if (r8 == 0) goto L97
            int r10 = r8.f2863f
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L94
            int r9 = r9 + 1
            if (r9 != r4) goto L82
            r6 = r8
            goto L94
        L82:
            if (r7 != 0) goto L8b
            I.d r7 = new I.d
            S.p[] r10 = new S.p[r2]
            r7.<init>(r10)
        L8b:
            if (r6 == 0) goto L91
            r7.b(r6)
            r6 = r1
        L91:
            r7.b(r8)
        L94:
            S.p r8 = r8.f2866i
            goto L74
        L97:
            if (r9 != r4) goto L9a
            goto L3d
        L9a:
            S.p r6 = q0.AbstractC0754f.f(r7)
            goto L3d
        L9f:
            S.p r5 = r5.f2866i
            goto L33
        La2:
            q0.AbstractC0754f.b(r0, r11)
            goto L1b
        La7:
            return r3
        La8:
            java.lang.String r11 = "visitSubtreeIf called on an unattached node"
            Y.h.I(r11)
            throw r1
    }

    public static final boolean z0(X.t r9) {
            S.p r0 = r9.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto La2
            S.p r0 = r0.f2865h
            q0.D r9 = q0.AbstractC0754f.t(r9)
        Lc:
            r1 = 0
            if (r9 == 0) goto La1
            G.t r2 = r9.f6120y
            java.lang.Object r2 = r2.f1561f
            S.p r2 = (S.p) r2
            int r2 = r2.f2864g
            r2 = r2 & 1024(0x400, float:1.435E-42)
            r3 = 0
            if (r2 == 0) goto L8e
        L1c:
            if (r0 == 0) goto L8e
            int r2 = r0.f2863f
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L8b
            r2 = r0
            r4 = r3
        L26:
            if (r2 == 0) goto L8b
            boolean r5 = r2 instanceof X.t
            r6 = 1
            if (r5 == 0) goto L4e
            X.t r2 = (X.t) r2
            X.s r5 = r2.f3083s
            if (r5 == 0) goto L86
            X.s r9 = r2.x0()
            int r9 = r9.ordinal()
            if (r9 == 0) goto L4d
            if (r9 == r6) goto L4c
            r0 = 2
            if (r9 == r0) goto L4d
            r0 = 3
            if (r9 != r0) goto L46
            goto L4d
        L46:
            M1.o r9 = new M1.o
            r9.<init>()
            throw r9
        L4c:
            r1 = r6
        L4d:
            return r1
        L4e:
            int r5 = r2.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L86
            boolean r5 = r2 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L86
            r5 = r2
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r7 = r1
        L5e:
            if (r5 == 0) goto L83
            int r8 = r5.f2863f
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L80
            int r7 = r7 + 1
            if (r7 != r6) goto L6c
            r2 = r5
            goto L80
        L6c:
            if (r4 != 0) goto L77
            I.d r4 = new I.d
            r8 = 16
            S.p[] r8 = new S.p[r8]
            r4.<init>(r8)
        L77:
            if (r2 == 0) goto L7d
            r4.b(r2)
            r2 = r3
        L7d:
            r4.b(r5)
        L80:
            S.p r5 = r5.f2866i
            goto L5e
        L83:
            if (r7 != r6) goto L86
            goto L26
        L86:
            S.p r2 = q0.AbstractC0754f.f(r4)
            goto L26
        L8b:
            S.p r0 = r0.f2865h
            goto L1c
        L8e:
            q0.D r9 = r9.s()
            if (r9 == 0) goto L9e
            G.t r0 = r9.f6120y
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto Lc
        L9e:
            r0 = r3
            goto Lc
        La1:
            return r1
        La2:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r9.<init>(r0)
            throw r9
    }

    public final void A0() {
            r4 = this;
            X.s r0 = r4.f3083s
            r1 = 1
            if (r0 != 0) goto L3b
            if (r0 != 0) goto L33
            A.V r0 = X.d.F(r4)
            boolean r2 = r0.f64b     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L15
            A.V.a(r0)     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r1 = move-exception
            goto L2f
        L15:
            r0.f64b = r1     // Catch: java.lang.Throwable -> L13
            boolean r2 = z0(r4)     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L26
            boolean r2 = y0(r4)     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L26
            X.s r2 = X.s.f3078e     // Catch: java.lang.Throwable -> L13
            goto L28
        L26:
            X.s r2 = X.s.f3079f     // Catch: java.lang.Throwable -> L13
        L28:
            r4.B0(r2)     // Catch: java.lang.Throwable -> L13
            A.V.b(r0)
            goto L3b
        L2f:
            A.V.b(r0)
            throw r1
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Re-initializing focus target node."
            r0.<init>(r1)
            throw r0
        L3b:
            X.s r0 = r4.x0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L49
            r2 = 2
            if (r0 == r2) goto L49
            goto L74
        L49:
            D1.t r0 = new D1.t
            r0.<init>()
            A.g0 r2 = new A.g0
            r3 = 3
            r2.<init>(r0, r3, r4)
            q0.AbstractC0754f.q(r4, r2)
            java.lang.Object r0 = r0.f943d
            if (r0 == 0) goto L75
            X.k r0 = (X.k) r0
            boolean r0 = r0.a()
            if (r0 != 0) goto L74
            q0.f0 r0 = q0.AbstractC0754f.u(r4)
            r0.w r0 = (r0.C0851w) r0
            X.h r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r2 = 8
            r0.a(r2, r1, r1)
        L74:
            return
        L75:
            java.lang.String r0 = "focusProperties"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    public final void B0(X.s r2) {
            r1 = this;
            A.V r0 = X.d.F(r1)
            java.lang.Object r0 = r0.f65c
            j.z r0 = (j.z) r0
            r0.i(r1, r2)
            return
    }

    @Override // q0.b0
    public final void g0() {
            r2 = this;
            X.s r0 = r2.x0()
            r2.A0()
            X.s r1 = r2.x0()
            if (r0 == r1) goto L10
            X.d.A(r2)
        L10:
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // S.p
    public final void p0() {
            r4 = this;
            X.s r0 = r4.x0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 == r1) goto L11
            r2 = 2
            if (r0 == r2) goto L2e
            goto L43
        L11:
            A.V r0 = X.d.F(r4)
            boolean r2 = r0.f64b     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L1f
            A.V.a(r0)     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r1 = move-exception
            goto L2a
        L1f:
            r0.f64b = r1     // Catch: java.lang.Throwable -> L1d
            X.s r1 = X.s.f3079f     // Catch: java.lang.Throwable -> L1d
            r4.B0(r1)     // Catch: java.lang.Throwable -> L1d
            A.V.b(r0)
            goto L43
        L2a:
            A.V.b(r0)
            throw r1
        L2e:
            q0.f0 r0 = q0.AbstractC0754f.u(r4)
            r0.w r0 = (r0.C0851w) r0
            X.h r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r2 = 0
            r3 = 8
            r0.a(r3, r1, r2)
            X.d.q(r4)
        L43:
            r0 = 0
            r4.f3083s = r0
            return
    }

    public final X.l w0() {
            r11 = this;
            X.l r0 = new X.l
            r0.<init>()
            r1 = 1
            r0.f3061a = r1
            X.p r2 = X.p.f3073b
            r0.f3062b = r2
            r0.f3063c = r2
            r0.f3064d = r2
            r0.f3065e = r2
            r0.f3066f = r2
            r0.f3067g = r2
            r0.f3068h = r2
            r0.f3069i = r2
            X.i r2 = X.i.f3054g
            r0.f3070j = r2
            X.i r2 = X.i.f3055h
            r0.f3071k = r2
            S.p r2 = r11.f2861d
            boolean r3 = r2.f2873p
            if (r3 == 0) goto Lb1
            q0.D r3 = q0.AbstractC0754f.t(r11)
            r4 = r2
        L2d:
            if (r3 == 0) goto Lb0
            G.t r5 = r3.f6120y
            java.lang.Object r5 = r5.f1561f
            S.p r5 = (S.p) r5
            int r5 = r5.f2864g
            r5 = r5 & 3072(0xc00, float:4.305E-42)
            r6 = 0
            if (r5 == 0) goto L9e
        L3c:
            if (r4 == 0) goto L9e
            int r5 = r4.f2863f
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            if (r7 == 0) goto L9b
            if (r4 == r2) goto L4c
            r7 = r5 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L4c
            goto Lb0
        L4c:
            r5 = r5 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L9b
            r5 = r4
            r7 = r6
        L52:
            if (r5 == 0) goto L9b
            boolean r8 = r5 instanceof X.n
            if (r8 == 0) goto L5e
            X.n r5 = (X.n) r5
            r5.h0(r0)
            goto L96
        L5e:
            int r8 = r5.f2863f
            r8 = r8 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L96
            boolean r8 = r5 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L96
            r8 = r5
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = 0
        L6e:
            if (r8 == 0) goto L93
            int r10 = r8.f2863f
            r10 = r10 & 2048(0x800, float:2.87E-42)
            if (r10 == 0) goto L90
            int r9 = r9 + 1
            if (r9 != r1) goto L7c
            r5 = r8
            goto L90
        L7c:
            if (r7 != 0) goto L87
            I.d r7 = new I.d
            r10 = 16
            S.p[] r10 = new S.p[r10]
            r7.<init>(r10)
        L87:
            if (r5 == 0) goto L8d
            r7.b(r5)
            r5 = r6
        L8d:
            r7.b(r8)
        L90:
            S.p r8 = r8.f2866i
            goto L6e
        L93:
            if (r9 != r1) goto L96
            goto L52
        L96:
            S.p r5 = q0.AbstractC0754f.f(r7)
            goto L52
        L9b:
            S.p r4 = r4.f2865h
            goto L3c
        L9e:
            q0.D r3 = r3.s()
            if (r3 == 0) goto Lad
            G.t r4 = r3.f6120y
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r4.f1560e
            q0.n0 r4 = (q0.n0) r4
            goto L2d
        Lad:
            r4 = r6
            goto L2d
        Lb0:
            return r0
        Lb1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r0.<init>(r1)
            throw r0
    }

    public final X.s x0() {
            r1 = this;
            S.p r0 = r1.f2861d
            q0.Z r0 = r0.f2868k
            if (r0 == 0) goto L19
            q0.D r0 = r0.f6264o
            if (r0 == 0) goto L19
            r0.w r0 = r0.f6107l
            if (r0 == 0) goto L19
            X.h r0 = r0.getFocusOwner()
            if (r0 == 0) goto L19
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            A.V r0 = r0.f3548h
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 == 0) goto L28
            java.lang.Object r0 = r0.f65c
            j.z r0 = (j.z) r0
            java.lang.Object r0 = r0.e(r1)
            X.s r0 = (X.s) r0
            if (r0 != 0) goto L2e
        L28:
            X.s r0 = r1.f3083s
            if (r0 != 0) goto L2e
            X.s r0 = X.s.f3079f
        L2e:
            return r0
    }
}
