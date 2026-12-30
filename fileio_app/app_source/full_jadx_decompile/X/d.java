package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f3042a = null;

    static {
            r0 = 2
            int[] r0 = new int[r0]
            X.d.f3042a = r0
            return
    }

    public static final void A(X.t r9) {
            S.p r0 = r9.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto L95
            q0.D r9 = q0.AbstractC0754f.t(r9)
            r1 = r0
        Lb:
            if (r9 == 0) goto L94
            G.t r2 = r9.f6120y
            java.lang.Object r2 = r2.f1561f
            S.p r2 = (S.p) r2
            int r2 = r2.f2864g
            r2 = r2 & 5120(0x1400, float:7.175E-42)
            r3 = 0
            if (r2 == 0) goto L81
        L1a:
            if (r1 == 0) goto L81
            int r2 = r1.f2863f
            r4 = r2 & 5120(0x1400, float:7.175E-42)
            if (r4 == 0) goto L7e
            if (r1 == r0) goto L2a
            r4 = r2 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L2a
            goto L94
        L2a:
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L7e
            r2 = r1
            r4 = r3
        L30:
            if (r2 == 0) goto L7e
            boolean r5 = r2 instanceof X.c
            if (r5 == 0) goto L40
            X.c r2 = (X.c) r2
            X.s r5 = o(r2)
            r2.L(r5)
            goto L79
        L40:
            int r5 = r2.f2863f
            r5 = r5 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L79
            boolean r5 = r2 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L79
            r5 = r2
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r6 = 0
        L50:
            r7 = 1
            if (r5 == 0) goto L76
            int r8 = r5.f2863f
            r8 = r8 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L73
            int r6 = r6 + 1
            if (r6 != r7) goto L5f
            r2 = r5
            goto L73
        L5f:
            if (r4 != 0) goto L6a
            I.d r4 = new I.d
            r7 = 16
            S.p[] r7 = new S.p[r7]
            r4.<init>(r7)
        L6a:
            if (r2 == 0) goto L70
            r4.b(r2)
            r2 = r3
        L70:
            r4.b(r5)
        L73:
            S.p r5 = r5.f2866i
            goto L50
        L76:
            if (r6 != r7) goto L79
            goto L30
        L79:
            S.p r2 = q0.AbstractC0754f.f(r4)
            goto L30
        L7e:
            S.p r1 = r1.f2865h
            goto L1a
        L81:
            q0.D r9 = r9.s()
            if (r9 == 0) goto L91
            G.t r1 = r9.f6120y
            if (r1 == 0) goto L91
            java.lang.Object r1 = r1.f1560e
            q0.n0 r1 = (q0.n0) r1
            goto Lb
        L91:
            r1 = r3
            goto Lb
        L94:
            return
        L95:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r9.<init>(r0)
            throw r9
    }

    public static final boolean B(X.t r1) {
            r0 = 7
            java.lang.Boolean r1 = C(r1, r0)
            if (r1 == 0) goto Lc
            boolean r1 = r1.booleanValue()
            goto Ld
        Lc:
            r1 = 0
        Ld:
            return r1
    }

    public static final java.lang.Boolean C(X.t r4, int r5) {
            A.V r0 = F(r4)
            X.u r1 = new X.u
            r2 = 1
            r1.<init>(r4, r2)
            boolean r2 = r0.f64b     // Catch: java.lang.Throwable -> L12
            if (r2 == 0) goto L14
            A.V.a(r0)     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r4 = move-exception
            goto L48
        L14:
            r2 = 1
            r0.f64b = r2     // Catch: java.lang.Throwable -> L12
            java.lang.Object r3 = r0.f66d     // Catch: java.lang.Throwable -> L12
            I.d r3 = (I.d) r3     // Catch: java.lang.Throwable -> L12
            r3.b(r1)     // Catch: java.lang.Throwable -> L12
            int r5 = w(r4, r5)     // Catch: java.lang.Throwable -> L12
            int r5 = m.AbstractC0457g.c(r5)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L3c
            if (r5 == r2) goto L3a
            r4 = 2
            if (r5 == r4) goto L37
            r4 = 3
            if (r5 != r4) goto L31
            goto L3a
        L31:
            M1.o r4 = new M1.o     // Catch: java.lang.Throwable -> L12
            r4.<init>()     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L37:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L12
            goto L44
        L3a:
            r4 = 0
            goto L44
        L3c:
            boolean r4 = x(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L12
        L44:
            A.V.b(r0)
            return r4
        L48:
            A.V.b(r0)
            throw r4
    }

    public static final boolean D(X.t r12, X.t r13) {
            S.p r0 = r13.f2861d
            boolean r1 = r0.f2873p
            java.lang.String r2 = "visitAncestors called on an unattached node"
            if (r1 == 0) goto L199
            S.p r0 = r0.f2865h
            q0.D r1 = q0.AbstractC0754f.t(r13)
        Le:
            r3 = 0
            r4 = 0
            r5 = 1
            r6 = 16
            if (r1 == 0) goto L81
            G.t r7 = r1.f6120y
            java.lang.Object r7 = r7.f1561f
            S.p r7 = (S.p) r7
            int r7 = r7.f2864g
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L70
        L21:
            if (r0 == 0) goto L70
            int r7 = r0.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L6d
            r7 = r0
            r8 = r3
        L2b:
            if (r7 == 0) goto L6d
            boolean r9 = r7 instanceof X.t
            if (r9 == 0) goto L32
            goto L82
        L32:
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L68
            boolean r9 = r7 instanceof q0.AbstractC0761m
            if (r9 == 0) goto L68
            r9 = r7
            q0.m r9 = (q0.AbstractC0761m) r9
            S.p r9 = r9.f6326r
            r10 = r4
        L42:
            if (r9 == 0) goto L65
            int r11 = r9.f2863f
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L62
            int r10 = r10 + 1
            if (r10 != r5) goto L50
            r7 = r9
            goto L62
        L50:
            if (r8 != 0) goto L59
            I.d r8 = new I.d
            S.p[] r11 = new S.p[r6]
            r8.<init>(r11)
        L59:
            if (r7 == 0) goto L5f
            r8.b(r7)
            r7 = r3
        L5f:
            r8.b(r9)
        L62:
            S.p r9 = r9.f2866i
            goto L42
        L65:
            if (r10 != r5) goto L68
            goto L2b
        L68:
            S.p r7 = q0.AbstractC0754f.f(r8)
            goto L2b
        L6d:
            S.p r0 = r0.f2865h
            goto L21
        L70:
            q0.D r1 = r1.s()
            if (r1 == 0) goto L7f
            G.t r0 = r1.f6120y
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto Le
        L7f:
            r0 = r3
            goto Le
        L81:
            r7 = r3
        L82:
            boolean r0 = D1.i.a(r7, r12)
            if (r0 == 0) goto L191
            X.s r0 = r12.x0()
            int r0 = r0.ordinal()
            X.s r1 = X.s.f3078e
            if (r0 == 0) goto L189
            if (r0 == r5) goto L169
            r7 = 2
            if (r0 == r7) goto L190
            r7 = 3
            if (r0 != r7) goto L163
            S.p r0 = r12.f2861d
            boolean r7 = r0.f2873p
            if (r7 == 0) goto L15d
            S.p r0 = r0.f2865h
            q0.D r2 = q0.AbstractC0754f.t(r12)
        La8:
            if (r2 == 0) goto L116
            G.t r7 = r2.f6120y
            java.lang.Object r7 = r7.f1561f
            S.p r7 = (S.p) r7
            int r7 = r7.f2864g
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L105
        Lb6:
            if (r0 == 0) goto L105
            int r7 = r0.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L102
            r7 = r0
            r8 = r3
        Lc0:
            if (r7 == 0) goto L102
            boolean r9 = r7 instanceof X.t
            if (r9 == 0) goto Lc7
            goto L117
        Lc7:
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto Lfd
            boolean r9 = r7 instanceof q0.AbstractC0761m
            if (r9 == 0) goto Lfd
            r9 = r7
            q0.m r9 = (q0.AbstractC0761m) r9
            S.p r9 = r9.f6326r
            r10 = r4
        Ld7:
            if (r9 == 0) goto Lfa
            int r11 = r9.f2863f
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto Lf7
            int r10 = r10 + 1
            if (r10 != r5) goto Le5
            r7 = r9
            goto Lf7
        Le5:
            if (r8 != 0) goto Lee
            I.d r8 = new I.d
            S.p[] r11 = new S.p[r6]
            r8.<init>(r11)
        Lee:
            if (r7 == 0) goto Lf4
            r8.b(r7)
            r7 = r3
        Lf4:
            r8.b(r9)
        Lf7:
            S.p r9 = r9.f2866i
            goto Ld7
        Lfa:
            if (r10 != r5) goto Lfd
            goto Lc0
        Lfd:
            S.p r7 = q0.AbstractC0754f.f(r8)
            goto Lc0
        L102:
            S.p r0 = r0.f2865h
            goto Lb6
        L105:
            q0.D r2 = r2.s()
            if (r2 == 0) goto L114
            G.t r0 = r2.f6120y
            if (r0 == 0) goto L114
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto La8
        L114:
            r0 = r3
            goto La8
        L116:
            r7 = r3
        L117:
            X.t r7 = (X.t) r7
            if (r7 != 0) goto L13d
            q0.f0 r0 = q0.AbstractC0754f.u(r12)
            r0.w r0 = (r0.C0851w) r0
            X.h r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r0.q r0 = r0.f3541a
            java.lang.Object r0 = r0.invoke(r3, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13d
            p(r13)
            r12.B0(r1)
        L13b:
            r4 = r5
            goto L190
        L13d:
            if (r7 == 0) goto L190
            boolean r0 = D(r7, r12)
            if (r0 == 0) goto L190
            boolean r4 = D(r12, r13)
            X.s r12 = r12.x0()
            if (r12 != r1) goto L155
            if (r4 == 0) goto L190
            A(r7)
            goto L190
        L155:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Deactivated node is focused"
            r12.<init>(r13)
            throw r12
        L15d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r2)
            throw r12
        L163:
            M1.o r12 = new M1.o
            r12.<init>()
            throw r12
        L169:
            X.t r0 = n(r12)
            if (r0 == 0) goto L181
            X.t r12 = n(r12)
            if (r12 == 0) goto L17a
            boolean r12 = e(r12, r4, r5)
            goto L17b
        L17a:
            r12 = r5
        L17b:
            if (r12 == 0) goto L190
            p(r13)
            goto L13b
        L181:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "ActiveParent with no focused child"
            r12.<init>(r13)
            throw r12
        L189:
            p(r13)
            r12.B0(r1)
            goto L13b
        L190:
            return r4
        L191:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Non child node cannot request focus."
            r12.<init>(r13)
            throw r12
        L199:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r2)
            throw r12
    }

    public static final boolean E(android.view.View r3, java.lang.Integer r4, android.graphics.Rect r5) {
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 != 0) goto Le
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L89
        Le:
            r0 = r3
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            boolean r1 = r0.isFocused()
            if (r1 == 0) goto L1a
            r3 = 1
            goto L89
        L1a:
            boolean r1 = r0.isFocusable()
            if (r1 == 0) goto L2f
            boolean r1 = r3.hasFocus()
            if (r1 != 0) goto L2f
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L89
        L2f:
            boolean r1 = r3 instanceof r0.C0851w
            if (r1 == 0) goto L3c
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L89
        L3c:
            if (r5 == 0) goto L5e
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            int r2 = r4.intValue()
            android.view.View r0 = r1.findNextFocusFromRect(r0, r5, r2)
            if (r0 == 0) goto L55
            int r3 = r4.intValue()
            boolean r3 = r0.requestFocus(r3, r5)
            goto L89
        L55:
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L89
        L5e:
            boolean r5 = r3.hasFocus()
            if (r5 == 0) goto L69
            android.view.View r5 = r3.findFocus()
            goto L6a
        L69:
            r5 = 0
        L6a:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            int r2 = r4.intValue()
            android.view.View r5 = r1.findNextFocus(r0, r5, r2)
            if (r5 == 0) goto L81
            int r3 = r4.intValue()
            boolean r3 = r5.requestFocus(r3)
            goto L89
        L81:
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4)
        L89:
            return r3
    }

    public static final A.V F(X.t r0) {
            q0.f0 r0 = q0.AbstractC0754f.u(r0)
            r0.w r0 = (r0.C0851w) r0
            X.h r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            A.V r0 = r0.f3548h
            return r0
    }

    public static final java.lang.Object G(X.t r10, int r11, kotlin.jvm.functions.Function1 r12) {
            S.p r0 = r10.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto L198
            S.p r0 = r0.f2865h
            q0.D r1 = q0.AbstractC0754f.t(r10)
        Lc:
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L7f
            G.t r5 = r1.f6120y
            java.lang.Object r5 = r5.f1561f
            S.p r5 = (S.p) r5
            int r5 = r5.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L6e
        L1d:
            if (r0 == 0) goto L6e
            int r5 = r0.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L6b
            r5 = r0
            r6 = r4
        L27:
            if (r5 == 0) goto L6b
            boolean r7 = r5 instanceof X.t
            if (r7 == 0) goto L2e
            goto L80
        L2e:
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L66
            boolean r7 = r5 instanceof q0.AbstractC0761m
            if (r7 == 0) goto L66
            r7 = r5
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = r3
        L3e:
            if (r7 == 0) goto L63
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L60
            int r8 = r8 + 1
            if (r8 != r2) goto L4c
            r5 = r7
            goto L60
        L4c:
            if (r6 != 0) goto L57
            I.d r6 = new I.d
            r9 = 16
            S.p[] r9 = new S.p[r9]
            r6.<init>(r9)
        L57:
            if (r5 == 0) goto L5d
            r6.b(r5)
            r5 = r4
        L5d:
            r6.b(r7)
        L60:
            S.p r7 = r7.f2866i
            goto L3e
        L63:
            if (r8 != r2) goto L66
            goto L27
        L66:
            S.p r5 = q0.AbstractC0754f.f(r6)
            goto L27
        L6b:
            S.p r0 = r0.f2865h
            goto L1d
        L6e:
            q0.D r1 = r1.s()
            if (r1 == 0) goto L7d
            G.t r0 = r1.f6120y
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto Lc
        L7d:
            r0 = r4
            goto Lc
        L7f:
            r5 = r4
        L80:
            X.t r5 = (X.t) r5
            if (r5 == 0) goto L99
            p0.h r0 = o0.AbstractC0554f.f5268a
            java.lang.Object r1 = r5.i(r0)
            t.l r1 = (t.C0910l) r1
            java.lang.Object r0 = r10.i(r0)
            t.l r0 = (t.C0910l) r0
            boolean r0 = D1.i.a(r1, r0)
            if (r0 == 0) goto L99
            return r4
        L99:
            p0.h r0 = o0.AbstractC0554f.f5268a
            java.lang.Object r10 = r10.i(r0)
            t.l r10 = (t.C0910l) r10
            if (r10 == 0) goto L197
            r0 = 5
            boolean r1 = X.b.a(r11, r0)
            if (r1 == 0) goto Lab
            goto Ld3
        Lab:
            r0 = 6
            boolean r1 = X.b.a(r11, r0)
            if (r1 == 0) goto Lb3
            goto Ld3
        Lb3:
            r0 = 3
            boolean r1 = X.b.a(r11, r0)
            if (r1 == 0) goto Lbb
            goto Ld3
        Lbb:
            r0 = 4
            boolean r1 = X.b.a(r11, r0)
            if (r1 == 0) goto Lc3
            goto Ld3
        Lc3:
            boolean r0 = X.b.a(r11, r2)
            r1 = 2
            if (r0 == 0) goto Lcc
            r0 = r1
            goto Ld3
        Lcc:
            boolean r11 = X.b.a(r11, r1)
            if (r11 == 0) goto L18f
            r0 = r2
        Ld3:
            s.e r11 = r10.f7251a
            s.u r1 = r11.f7039a
            s.l r1 = r1.g()
            int r1 = r1.f7092m
            if (r1 <= 0) goto L187
            s.u r1 = r11.f7039a
            s.l r5 = r1.g()
            java.lang.Object r5 = r5.f7089j
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto Lef
            goto L187
        Lef:
            boolean r5 = r10.l(r0)
            int r11 = r11.f7040b
            if (r5 == 0) goto L112
            s.l r3 = r1.g()
            int r3 = r3.f7092m
            int r3 = r3 - r2
            s.l r2 = r1.g()
            java.lang.Object r2 = r2.f7089j
            java.lang.Object r2 = s1.l.V(r2)
            s.m r2 = (s.C0885m) r2
            int r2 = r2.f7097a
            int r2 = r2 + r11
            int r11 = java.lang.Math.min(r3, r2)
            goto L121
        L112:
            C.F r2 = r1.f7133d
            java.lang.Object r2 = r2.f332b
            G.g0 r2 = (G.C0096g0) r2
            int r2 = r2.g()
            int r2 = r2 - r11
            int r11 = java.lang.Math.max(r3, r2)
        L121:
            D1.t r2 = new D1.t
            r2.<init>()
            k0.h r3 = r10.f7252b
            r3.getClass()
            t.i r5 = new t.i
            r5.<init>(r11, r11)
            I.d r11 = r3.f4442a
            r11.b(r5)
            r2.f943d = r5
        L137:
            if (r4 != 0) goto L178
            java.lang.Object r3 = r2.f943d
            t.i r3 = (t.C0907i) r3
            boolean r3 = r10.k(r3, r0)
            if (r3 == 0) goto L178
            java.lang.Object r3 = r2.f943d
            t.i r3 = (t.C0907i) r3
            int r4 = r3.f7245a
            boolean r5 = r10.l(r0)
            int r3 = r3.f7246b
            if (r5 == 0) goto L154
            int r3 = r3 + 1
            goto L156
        L154:
            int r4 = r4 + (-1)
        L156:
            t.i r5 = new t.i
            r5.<init>(r4, r3)
            r11.b(r5)
            java.lang.Object r3 = r2.f943d
            t.i r3 = (t.C0907i) r3
            r11.m(r3)
            r2.f943d = r5
            q0.D r3 = r1.f7139j
            if (r3 == 0) goto L16e
            r3.k()
        L16e:
            t.k r3 = new t.k
            r3.<init>(r10, r2, r0)
            java.lang.Object r4 = r12.invoke(r3)
            goto L137
        L178:
            java.lang.Object r10 = r2.f943d
            t.i r10 = (t.C0907i) r10
            r11.m(r10)
            q0.D r10 = r1.f7139j
            if (r10 == 0) goto L197
            r10.k()
            goto L197
        L187:
            t.j r10 = t.C0910l.f7250f
            java.lang.Object r10 = r12.invoke(r10)
            r4 = r10
            goto L197
        L18f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Unsupported direction for beyond bounds layout"
            r10.<init>(r11)
            throw r10
        L197:
            return r4
        L198:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitAncestors called on an unattached node"
            r10.<init>(r11)
            throw r10
    }

    public static final boolean H(int r10, P.h r11, X.t r12, Y.e r13) {
            I.d r0 = new I.d
            r1 = 16
            X.t[] r2 = new X.t[r1]
            r0.<init>(r2)
            S.p r12 = r12.f2861d
            boolean r2 = r12.f2873p
            if (r2 == 0) goto Lc0
            I.d r2 = new I.d
            S.p[] r3 = new S.p[r1]
            r2.<init>(r3)
            S.p r3 = r12.f2866i
            if (r3 != 0) goto L1e
            q0.AbstractC0754f.b(r2, r12)
            goto L21
        L1e:
            r2.b(r3)
        L21:
            boolean r12 = r2.l()
            r3 = 1
            r4 = 0
            if (r12 == 0) goto L94
            int r12 = r2.f1755f
            int r12 = r12 - r3
            java.lang.Object r12 = r2.n(r12)
            S.p r12 = (S.p) r12
            int r5 = r12.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L3c
            q0.AbstractC0754f.b(r2, r12)
            goto L21
        L3c:
            if (r12 == 0) goto L21
            int r5 = r12.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L91
            r5 = 0
            r6 = r5
        L46:
            if (r12 == 0) goto L21
            boolean r7 = r12 instanceof X.t
            if (r7 == 0) goto L56
            X.t r12 = (X.t) r12
            boolean r7 = r12.f2873p
            if (r7 == 0) goto L8c
            r0.b(r12)
            goto L8c
        L56:
            int r7 = r12.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L8c
            boolean r7 = r12 instanceof q0.AbstractC0761m
            if (r7 == 0) goto L8c
            r7 = r12
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = r4
        L66:
            if (r7 == 0) goto L89
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L86
            int r8 = r8 + 1
            if (r8 != r3) goto L74
            r12 = r7
            goto L86
        L74:
            if (r6 != 0) goto L7d
            I.d r6 = new I.d
            S.p[] r9 = new S.p[r1]
            r6.<init>(r9)
        L7d:
            if (r12 == 0) goto L83
            r6.b(r12)
            r12 = r5
        L83:
            r6.b(r7)
        L86:
            S.p r7 = r7.f2866i
            goto L66
        L89:
            if (r8 != r3) goto L8c
            goto L46
        L8c:
            S.p r12 = q0.AbstractC0754f.f(r6)
            goto L46
        L91:
            S.p r12 = r12.f2866i
            goto L3c
        L94:
            boolean r12 = r0.l()
            if (r12 == 0) goto Lbf
            X.t r12 = h(r0, r13, r10)
            if (r12 != 0) goto La1
            return r4
        La1:
            X.l r1 = r12.w0()
            boolean r1 = r1.f3061a
            if (r1 == 0) goto Lb4
            java.lang.Object r10 = r11.invoke(r12)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            return r10
        Lb4:
            boolean r1 = l(r10, r11, r12, r13)
            if (r1 == 0) goto Lbb
            return r3
        Lbb:
            r0.m(r12)
            goto L94
        Lbf:
            return r4
        Lc0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitChildren called on an unattached node"
            r10.<init>(r11)
            throw r10
    }

    public static final boolean I(X.t r16, X.t r17, int r18, P.h r19) {
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            X.s r4 = r16.x0()
            X.s r5 = X.s.f3078e
            if (r4 != r5) goto L1d1
            r4 = 16
            X.t[] r5 = new X.t[r4]
            S.p r6 = r0.f2861d
            boolean r7 = r6.f2873p
            if (r7 == 0) goto L1c9
            I.d r7 = new I.d
            S.p[] r8 = new S.p[r4]
            r7.<init>(r8)
            S.p r8 = r6.f2866i
            r9 = 0
            if (r8 != 0) goto L2b
            q0.AbstractC0754f.b(r7, r6)
        L29:
            r6 = r9
            goto L2f
        L2b:
            r7.b(r8)
            goto L29
        L2f:
            boolean r8 = r7.l()
            r10 = 1
            r11 = 2
            if (r8 == 0) goto Lb1
            int r8 = r7.f1755f
            int r8 = r8 - r10
            java.lang.Object r8 = r7.n(r8)
            S.p r8 = (S.p) r8
            int r13 = r8.f2864g
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 != 0) goto L4a
            q0.AbstractC0754f.b(r7, r8)
            goto L2f
        L4a:
            if (r8 == 0) goto L2f
            int r13 = r8.f2863f
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto Lae
            r13 = 0
        L53:
            if (r8 == 0) goto L2f
            boolean r14 = r8 instanceof X.t
            if (r14 == 0) goto L73
            X.t r8 = (X.t) r8
            int r14 = r6 + 1
            int r15 = r5.length
            if (r15 >= r14) goto L6f
            int r15 = r5.length
            int r15 = r15 * r11
            int r15 = java.lang.Math.max(r14, r15)
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r15)
            java.lang.String r15 = "copyOf(this, newSize)"
            D1.i.d(r5, r15)
        L6f:
            r5[r6] = r8
            r6 = r14
            goto La9
        L73:
            int r14 = r8.f2863f
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto La9
            boolean r14 = r8 instanceof q0.AbstractC0761m
            if (r14 == 0) goto La9
            r14 = r8
            q0.m r14 = (q0.AbstractC0761m) r14
            S.p r14 = r14.f6326r
            r15 = r9
        L83:
            if (r14 == 0) goto La6
            int r12 = r14.f2863f
            r12 = r12 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto La3
            int r15 = r15 + 1
            if (r15 != r10) goto L91
            r8 = r14
            goto La3
        L91:
            if (r13 != 0) goto L9a
            I.d r13 = new I.d
            S.p[] r12 = new S.p[r4]
            r13.<init>(r12)
        L9a:
            if (r8 == 0) goto La0
            r13.b(r8)
            r8 = 0
        La0:
            r13.b(r14)
        La3:
            S.p r14 = r14.f2866i
            goto L83
        La6:
            if (r15 != r10) goto La9
            goto L53
        La9:
            S.p r8 = q0.AbstractC0754f.f(r13)
            goto L53
        Lae:
            S.p r8 = r8.f2866i
            goto L4a
        Lb1:
            X.v r7 = X.v.f3086a
            java.lang.String r8 = "<this>"
            D1.i.e(r5, r8)
            java.util.Arrays.sort(r5, r9, r6, r7)
            boolean r7 = X.b.a(r2, r10)
            if (r7 == 0) goto Lee
            I1.d r7 = new I1.d
            int r6 = r6 - r10
            r7.<init>(r9, r6, r10)
            int r6 = r7.f1771e
            if (r6 < 0) goto L120
            r7 = r9
            r8 = r7
        Lcd:
            if (r7 == 0) goto Le0
            r11 = r5[r8]
            X.t r11 = (X.t) r11
            boolean r12 = t(r11)
            if (r12 == 0) goto Le0
            boolean r11 = k(r11, r3)
            if (r11 == 0) goto Le0
            return r10
        Le0:
            r11 = r5[r8]
            boolean r11 = D1.i.a(r11, r1)
            if (r11 == 0) goto Le9
            r7 = r10
        Le9:
            if (r8 == r6) goto L120
            int r8 = r8 + 1
            goto Lcd
        Lee:
            boolean r7 = X.b.a(r2, r11)
            if (r7 == 0) goto L1c1
            I1.d r7 = new I1.d
            int r6 = r6 - r10
            r7.<init>(r9, r6, r10)
            int r6 = r7.f1771e
            if (r6 < 0) goto L120
            r7 = r9
        Lff:
            if (r7 == 0) goto L112
            r8 = r5[r6]
            X.t r8 = (X.t) r8
            boolean r11 = t(r8)
            if (r11 == 0) goto L112
            boolean r8 = a(r8, r3)
            if (r8 == 0) goto L112
            return r10
        L112:
            r8 = r5[r6]
            boolean r8 = D1.i.a(r8, r1)
            if (r8 == 0) goto L11b
            r7 = r10
        L11b:
            if (r6 == 0) goto L120
            int r6 = r6 + (-1)
            goto Lff
        L120:
            boolean r1 = X.b.a(r2, r10)
            if (r1 != 0) goto L1c0
            X.l r1 = r16.w0()
            boolean r1 = r1.f3061a
            if (r1 == 0) goto L1c0
            S.p r1 = r0.f2861d
            boolean r2 = r1.f2873p
            if (r2 == 0) goto L1b8
            S.p r1 = r1.f2865h
            q0.D r2 = q0.AbstractC0754f.t(r16)
        L13a:
            if (r2 == 0) goto L1a9
            G.t r5 = r2.f6120y
            java.lang.Object r5 = r5.f1561f
            S.p r5 = (S.p) r5
            int r5 = r5.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L198
        L148:
            if (r1 == 0) goto L198
            int r5 = r1.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L195
            r5 = r1
            r6 = 0
        L152:
            if (r5 == 0) goto L195
            boolean r7 = r5 instanceof X.t
            if (r7 == 0) goto L15a
            r12 = r5
            goto L1aa
        L15a:
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L190
            boolean r7 = r5 instanceof q0.AbstractC0761m
            if (r7 == 0) goto L190
            r7 = r5
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = r9
        L16a:
            if (r7 == 0) goto L18d
            int r11 = r7.f2863f
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L18a
            int r8 = r8 + 1
            if (r8 != r10) goto L178
            r5 = r7
            goto L18a
        L178:
            if (r6 != 0) goto L181
            I.d r6 = new I.d
            S.p[] r11 = new S.p[r4]
            r6.<init>(r11)
        L181:
            if (r5 == 0) goto L187
            r6.b(r5)
            r5 = 0
        L187:
            r6.b(r7)
        L18a:
            S.p r7 = r7.f2866i
            goto L16a
        L18d:
            if (r8 != r10) goto L190
            goto L152
        L190:
            S.p r5 = q0.AbstractC0754f.f(r6)
            goto L152
        L195:
            S.p r1 = r1.f2865h
            goto L148
        L198:
            q0.D r2 = r2.s()
            if (r2 == 0) goto L1a7
            G.t r1 = r2.f6120y
            if (r1 == 0) goto L1a7
            java.lang.Object r1 = r1.f1560e
            q0.n0 r1 = (q0.n0) r1
            goto L13a
        L1a7:
            r1 = 0
            goto L13a
        L1a9:
            r12 = 0
        L1aa:
            if (r12 != 0) goto L1ad
            goto L1c0
        L1ad:
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L1b8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r0.<init>(r1)
            throw r0
        L1c0:
            return r9
        L1c1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This function should only be used for 1-D focus search"
            r0.<init>(r1)
            throw r0
        L1c9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "visitChildren called on an unattached node"
            r0.<init>(r1)
            throw r0
        L1d1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This function should only be used within a parent that has focus."
            r0.<init>(r1)
            throw r0
    }

    public static final java.lang.Integer J(int r3) {
            r0 = 5
            boolean r0 = X.b.a(r3, r0)
            if (r0 == 0) goto Le
            r3 = 33
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L51
        Le:
            r0 = 6
            boolean r0 = X.b.a(r3, r0)
            if (r0 == 0) goto L1c
            r3 = 130(0x82, float:1.82E-43)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L51
        L1c:
            r0 = 3
            boolean r0 = X.b.a(r3, r0)
            if (r0 == 0) goto L2a
            r3 = 17
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L51
        L2a:
            r0 = 4
            boolean r0 = X.b.a(r3, r0)
            if (r0 == 0) goto L38
            r3 = 66
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L51
        L38:
            r0 = 1
            boolean r1 = X.b.a(r3, r0)
            r2 = 2
            if (r1 == 0) goto L45
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            goto L51
        L45:
            boolean r3 = X.b.a(r3, r2)
            if (r3 == 0) goto L50
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L51
        L50:
            r3 = 0
        L51:
            return r3
    }

    public static final X.b K(int r2) {
            r0 = 2
            r1 = 1
            if (r2 == r1) goto L3a
            if (r2 == r0) goto L34
            r0 = 17
            if (r2 == r0) goto L2d
            r0 = 33
            if (r2 == r0) goto L26
            r0 = 66
            if (r2 == r0) goto L1f
            r0 = 130(0x82, float:1.82E-43)
            if (r2 == r0) goto L18
            r2 = 0
            goto L3f
        L18:
            X.b r2 = new X.b
            r0 = 6
            r2.<init>(r0)
            goto L3f
        L1f:
            X.b r2 = new X.b
            r0 = 4
            r2.<init>(r0)
            goto L3f
        L26:
            X.b r2 = new X.b
            r0 = 5
            r2.<init>(r0)
            goto L3f
        L2d:
            X.b r2 = new X.b
            r0 = 3
            r2.<init>(r0)
            goto L3f
        L34:
            X.b r2 = new X.b
            r2.<init>(r1)
            goto L3f
        L3a:
            X.b r2 = new X.b
            r2.<init>(r0)
        L3f:
            return r2
    }

    public static final java.lang.Boolean L(int r6, P.h r7, X.t r8, Y.e r9) {
            X.s r0 = r8.x0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto Lae
            r1 = 3
            r2 = 2
            r3 = 1
            if (r0 == r3) goto L3c
            if (r0 == r2) goto Lae
            if (r0 != r1) goto L36
            X.l r0 = r8.w0()
            boolean r0 = r0.f3061a
            if (r0 == 0) goto L22
            java.lang.Object r6 = r7.invoke(r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto L35
        L22:
            if (r9 != 0) goto L2d
            boolean r6 = i(r8, r6, r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L35
        L2d:
            boolean r6 = H(r6, r7, r8, r9)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
        L35:
            return r6
        L36:
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
        L3c:
            X.t r0 = n(r8)
            java.lang.String r4 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto La8
            X.s r5 = r0.x0()
            int r5 = r5.ordinal()
            if (r5 == 0) goto L99
            if (r5 == r3) goto L60
            if (r5 == r2) goto L99
            if (r5 == r1) goto L5a
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
        L5a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L60:
            java.lang.Boolean r1 = L(r6, r7, r0, r9)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = D1.i.a(r1, r2)
            if (r2 != 0) goto L6d
            return r1
        L6d:
            if (r9 != 0) goto L90
            X.s r9 = r0.x0()
            X.s r1 = X.s.f3078e
            if (r9 != r1) goto L88
            X.t r9 = g(r0)
            if (r9 == 0) goto L82
            Y.e r9 = j(r9)
            goto L90
        L82:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L88:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Searching for active node in inactive hierarchy"
            r6.<init>(r7)
            throw r6
        L90:
            boolean r6 = l(r6, r7, r8, r9)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L99:
            if (r9 != 0) goto L9f
            Y.e r9 = j(r0)
        L9f:
            boolean r6 = l(r6, r7, r8, r9)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        La8:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        Lae:
            boolean r6 = i(r8, r6, r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
    }

    public static final boolean a(X.t r7, P.h r8) {
            X.s r0 = r7.x0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L88
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L38
            if (r0 == r3) goto L88
            if (r0 != r1) goto L32
            boolean r0 = y(r7, r8)
            if (r0 != 0) goto L30
            X.l r0 = r7.w0()
            boolean r0 = r0.f3061a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.invoke(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L8c
        L30:
            r2 = r4
            goto L8c
        L32:
            M1.o r7 = new M1.o
            r7.<init>()
            throw r7
        L38:
            X.t r0 = n(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L82
            X.s r6 = r0.x0()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7d
            if (r6 == r4) goto L5c
            if (r6 == r3) goto L7d
            if (r6 == r1) goto L56
            M1.o r7 = new M1.o
            r7.<init>()
            throw r7
        L56:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L5c:
            boolean r1 = a(r0, r8)
            if (r1 != 0) goto L30
            boolean r7 = m(r7, r0, r3, r8)
            if (r7 != 0) goto L30
            X.l r7 = r0.w0()
            boolean r7 = r7.f3061a
            if (r7 == 0) goto L8c
            java.lang.Object r7 = r8.invoke(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L8c
            goto L30
        L7d:
            boolean r2 = m(r7, r0, r3, r8)
            goto L8c
        L82:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L88:
            boolean r2 = y(r7, r8)
        L8c:
            return r2
    }

    public static final boolean b(Y.e r16, Y.e r17, Y.e r18, int r19) {
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            boolean r4 = c(r3, r2, r0)
            if (r4 != 0) goto Lc0
            boolean r4 = c(r3, r1, r0)
            if (r4 != 0) goto L16
            goto Lc0
        L16:
            r4 = 3
            boolean r6 = X.b.a(r3, r4)
            java.lang.String r8 = "This function should only be used for 2-D focus search"
            r9 = 6
            r10 = 5
            r11 = 4
            float r12 = r2.f3098b
            float r13 = r2.f3100d
            float r14 = r2.f3097a
            float r2 = r2.f3099c
            float r15 = r0.f3100d
            float r5 = r0.f3098b
            float r7 = r0.f3099c
            float r0 = r0.f3097a
            if (r6 == 0) goto L37
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 < 0) goto Lbe
            goto L57
        L37:
            boolean r6 = X.b.a(r3, r11)
            if (r6 == 0) goto L42
            int r6 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r6 > 0) goto Lbe
            goto L57
        L42:
            boolean r6 = X.b.a(r3, r10)
            if (r6 == 0) goto L4d
            int r6 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r6 < 0) goto Lbe
            goto L57
        L4d:
            boolean r6 = X.b.a(r3, r9)
            if (r6 == 0) goto Lce
            int r6 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r6 > 0) goto Lbe
        L57:
            boolean r6 = X.b.a(r3, r4)
            if (r6 != 0) goto Lbe
            boolean r6 = X.b.a(r3, r11)
            if (r6 == 0) goto L64
            goto Lbe
        L64:
            boolean r6 = X.b.a(r3, r4)
            if (r6 == 0) goto L6f
            float r1 = r1.f3099c
            float r1 = r0 - r1
            goto L8d
        L6f:
            boolean r6 = X.b.a(r3, r11)
            if (r6 == 0) goto L79
            float r1 = r1.f3097a
            float r1 = r1 - r7
            goto L8d
        L79:
            boolean r6 = X.b.a(r3, r10)
            if (r6 == 0) goto L84
            float r1 = r1.f3100d
            float r1 = r5 - r1
            goto L8d
        L84:
            boolean r6 = X.b.a(r3, r9)
            if (r6 == 0) goto Lc8
            float r1 = r1.f3098b
            float r1 = r1 - r15
        L8d:
            r6 = 0
            float r1 = java.lang.Math.max(r6, r1)
            boolean r4 = X.b.a(r3, r4)
            if (r4 == 0) goto L9a
            float r0 = r0 - r14
            goto Lb4
        L9a:
            boolean r0 = X.b.a(r3, r11)
            if (r0 == 0) goto La3
            float r0 = r2 - r7
            goto Lb4
        La3:
            boolean r0 = X.b.a(r3, r10)
            if (r0 == 0) goto Lac
            float r0 = r5 - r12
            goto Lb4
        Lac:
            boolean r0 = X.b.a(r3, r9)
            if (r0 == 0) goto Lc2
            float r0 = r13 - r15
        Lb4:
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.max(r2, r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lc0
        Lbe:
            r5 = 1
            goto Ld4
        Lc0:
            r5 = 0
            goto Ld4
        Lc2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r8)
            throw r0
        Lc8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r8)
            throw r0
        Lce:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r8)
            throw r0
        Ld4:
            return r5
    }

    public static final boolean c(int r3, Y.e r4, Y.e r5) {
            r0 = 3
            boolean r0 = X.b.a(r3, r0)
            r1 = 1
            if (r0 == 0) goto La
            r0 = r1
            goto Lf
        La:
            r0 = 4
            boolean r0 = X.b.a(r3, r0)
        Lf:
            r2 = 0
            if (r0 == 0) goto L25
            float r3 = r5.f3098b
            float r0 = r4.f3100d
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L23
            float r3 = r4.f3098b
            float r4 = r5.f3100d
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L23
            goto L45
        L23:
            r1 = r2
            goto L45
        L25:
            r0 = 5
            boolean r0 = X.b.a(r3, r0)
            if (r0 == 0) goto L2e
            r3 = r1
            goto L33
        L2e:
            r0 = 6
            boolean r3 = X.b.a(r3, r0)
        L33:
            if (r3 == 0) goto L46
            float r3 = r5.f3097a
            float r0 = r4.f3099c
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L23
            float r3 = r4.f3097a
            float r4 = r5.f3099c
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L23
        L45:
            return r1
        L46:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r3.<init>(r4)
            throw r3
    }

    public static final Y.e d(android.view.View r6) {
            int[] r0 = X.d.f3042a
            r6.getLocationInWindow(r0)
            Y.e r1 = new Y.e
            r2 = 0
            r2 = r0[r2]
            float r2 = (float) r2
            r3 = 1
            r4 = r0[r3]
            float r4 = (float) r4
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r5 = r5 + r2
            r0 = r0[r3]
            float r0 = (float) r0
            int r6 = r6.getHeight()
            float r6 = (float) r6
            float r0 = r0 + r6
            r1.<init>(r2, r4, r5, r0)
            return r1
    }

    public static final boolean e(X.t r4, boolean r5, boolean r6) {
            X.s r0 = r4.x0()
            int r0 = r0.ordinal()
            X.s r1 = X.s.f3079f
            r2 = 1
            if (r0 == 0) goto L41
            if (r0 == r2) goto L28
            r3 = 2
            if (r0 == r3) goto L1d
            r4 = 3
            if (r0 != r4) goto L17
        L15:
            r5 = r2
            goto L4a
        L17:
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L1d:
            if (r5 == 0) goto L4a
            r4.B0(r1)
            if (r6 == 0) goto L4a
            A(r4)
            goto L4a
        L28:
            X.t r0 = n(r4)
            if (r0 == 0) goto L33
            boolean r5 = e(r0, r5, r6)
            goto L34
        L33:
            r5 = r2
        L34:
            if (r5 == 0) goto L3f
            r4.B0(r1)
            if (r6 == 0) goto L15
            A(r4)
            goto L15
        L3f:
            r5 = 0
            goto L4a
        L41:
            r4.B0(r1)
            if (r6 == 0) goto L15
            A(r4)
            goto L15
        L4a:
            return r5
    }

    public static final void f(X.t r8, I.d r9) {
            S.p r8 = r8.f2861d
            boolean r0 = r8.f2873p
            if (r0 == 0) goto La2
            I.d r0 = new I.d
            r1 = 16
            S.p[] r2 = new S.p[r1]
            r0.<init>(r2)
            S.p r2 = r8.f2866i
            if (r2 != 0) goto L17
            q0.AbstractC0754f.b(r0, r8)
            goto L1a
        L17:
            r0.b(r2)
        L1a:
            boolean r8 = r0.l()
            if (r8 == 0) goto La1
            int r8 = r0.f1755f
            r2 = 1
            int r8 = r8 - r2
            java.lang.Object r8 = r0.n(r8)
            S.p r8 = (S.p) r8
            int r3 = r8.f2864g
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L34
            q0.AbstractC0754f.b(r0, r8)
            goto L1a
        L34:
            if (r8 == 0) goto L1a
            int r3 = r8.f2863f
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L9e
            r3 = 0
            r4 = r3
        L3e:
            if (r8 == 0) goto L1a
            boolean r5 = r8 instanceof X.t
            if (r5 == 0) goto L63
            X.t r8 = (X.t) r8
            boolean r5 = r8.f2873p
            if (r5 == 0) goto L99
            q0.D r5 = q0.AbstractC0754f.t(r8)
            boolean r5 = r5.f6096G
            if (r5 == 0) goto L53
            goto L99
        L53:
            X.l r5 = r8.w0()
            boolean r5 = r5.f3061a
            if (r5 == 0) goto L5f
            r9.b(r8)
            goto L99
        L5f:
            f(r8, r9)
            goto L99
        L63:
            int r5 = r8.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L99
            boolean r5 = r8 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L99
            r5 = r8
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r6 = 0
        L73:
            if (r5 == 0) goto L96
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L93
            int r6 = r6 + 1
            if (r6 != r2) goto L81
            r8 = r5
            goto L93
        L81:
            if (r4 != 0) goto L8a
            I.d r4 = new I.d
            S.p[] r7 = new S.p[r1]
            r4.<init>(r7)
        L8a:
            if (r8 == 0) goto L90
            r4.b(r8)
            r8 = r3
        L90:
            r4.b(r5)
        L93:
            S.p r5 = r5.f2866i
            goto L73
        L96:
            if (r6 != r2) goto L99
            goto L3e
        L99:
            S.p r8 = q0.AbstractC0754f.f(r4)
            goto L3e
        L9e:
            S.p r8 = r8.f2866i
            goto L34
        La1:
            return
        La2:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "visitChildren called on an unattached node"
            r8.<init>(r9)
            throw r8
    }

    public static final X.t g(X.t r8) {
            X.s r0 = r8.x0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto Lad
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L1b
            r1 = 2
            if (r0 == r1) goto Lad
            r8 = 3
            if (r0 != r8) goto L15
            return r2
        L15:
            M1.o r8 = new M1.o
            r8.<init>()
            throw r8
        L1b:
            S.p r8 = r8.f2861d
            boolean r0 = r8.f2873p
            if (r0 == 0) goto La5
            I.d r0 = new I.d
            r3 = 16
            S.p[] r4 = new S.p[r3]
            r0.<init>(r4)
            S.p r4 = r8.f2866i
            if (r4 != 0) goto L32
            q0.AbstractC0754f.b(r0, r8)
            goto L35
        L32:
            r0.b(r4)
        L35:
            boolean r8 = r0.l()
            if (r8 == 0) goto La4
            int r8 = r0.f1755f
            int r8 = r8 - r1
            java.lang.Object r8 = r0.n(r8)
            S.p r8 = (S.p) r8
            int r4 = r8.f2864g
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L4e
            q0.AbstractC0754f.b(r0, r8)
            goto L35
        L4e:
            if (r8 == 0) goto L35
            int r4 = r8.f2863f
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La1
            r4 = r2
        L57:
            if (r8 == 0) goto L35
            boolean r5 = r8 instanceof X.t
            if (r5 == 0) goto L66
            X.t r8 = (X.t) r8
            X.t r8 = g(r8)
            if (r8 == 0) goto L9c
            return r8
        L66:
            int r5 = r8.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L9c
            boolean r5 = r8 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L9c
            r5 = r8
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r6 = 0
        L76:
            if (r5 == 0) goto L99
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L96
            int r6 = r6 + 1
            if (r6 != r1) goto L84
            r8 = r5
            goto L96
        L84:
            if (r4 != 0) goto L8d
            I.d r4 = new I.d
            S.p[] r7 = new S.p[r3]
            r4.<init>(r7)
        L8d:
            if (r8 == 0) goto L93
            r4.b(r8)
            r8 = r2
        L93:
            r4.b(r5)
        L96:
            S.p r5 = r5.f2866i
            goto L76
        L99:
            if (r6 != r1) goto L9c
            goto L57
        L9c:
            S.p r8 = q0.AbstractC0754f.f(r4)
            goto L57
        La1:
            S.p r8 = r8.f2866i
            goto L4e
        La4:
            return r2
        La5:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r8.<init>(r0)
            throw r8
        Lad:
            return r8
    }

    public static final X.t h(I.d r10, Y.e r11, int r12) {
            r0 = 3
            boolean r0 = X.b.a(r12, r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            float r0 = r11.c()
            float r2 = (float) r2
            float r0 = r0 + r2
            Y.e r0 = r11.g(r0, r1)
            goto L4b
        L14:
            r0 = 4
            boolean r0 = X.b.a(r12, r0)
            if (r0 == 0) goto L27
            float r0 = r11.c()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = -r0
            Y.e r0 = r11.g(r0, r1)
            goto L4b
        L27:
            r0 = 5
            boolean r0 = X.b.a(r12, r0)
            if (r0 == 0) goto L39
            float r0 = r11.b()
            float r2 = (float) r2
            float r0 = r0 + r2
            Y.e r0 = r11.g(r1, r0)
            goto L4b
        L39:
            r0 = 6
            boolean r0 = X.b.a(r12, r0)
            if (r0 == 0) goto L90
            float r0 = r11.b()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = -r0
            Y.e r0 = r11.g(r1, r0)
        L4b:
            int r1 = r10.f1755f
            r2 = 0
            if (r1 <= 0) goto L8f
            java.lang.Object[] r10 = r10.f1753d
            r3 = 0
        L53:
            r4 = r10[r3]
            X.t r4 = (X.t) r4
            boolean r5 = t(r4)
            if (r5 == 0) goto L8b
            Y.e r5 = j(r4)
            boolean r6 = r(r12, r5, r11)
            if (r6 != 0) goto L68
            goto L8b
        L68:
            boolean r6 = r(r12, r0, r11)
            if (r6 != 0) goto L6f
            goto L89
        L6f:
            boolean r6 = b(r11, r5, r0, r12)
            if (r6 == 0) goto L76
            goto L89
        L76:
            boolean r6 = b(r11, r0, r5, r12)
            if (r6 == 0) goto L7d
            goto L8b
        L7d:
            long r6 = s(r12, r11, r5)
            long r8 = s(r12, r11, r0)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L8b
        L89:
            r2 = r4
            r0 = r5
        L8b:
            int r3 = r3 + 1
            if (r3 < r1) goto L53
        L8f:
            return r2
        L90:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "This function should only be used for 2-D focus search"
            r10.<init>(r11)
            throw r10
    }

    public static final boolean i(X.t r5, int r6, kotlin.jvm.functions.Function1 r7) {
            I.d r0 = new I.d
            r1 = 16
            X.t[] r1 = new X.t[r1]
            r0.<init>(r1)
            f(r5, r0)
            int r1 = r0.f1755f
            r2 = 0
            r3 = 1
            if (r1 > r3) goto L2d
            boolean r5 = r0.k()
            if (r5 == 0) goto L1a
            r5 = 0
            goto L1e
        L1a:
            java.lang.Object[] r5 = r0.f1753d
            r5 = r5[r2]
        L1e:
            X.t r5 = (X.t) r5
            if (r5 == 0) goto L2c
            java.lang.Object r5 = r7.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r2 = r5.booleanValue()
        L2c:
            return r2
        L2d:
            r1 = 7
            boolean r1 = X.b.a(r6, r1)
            r4 = 4
            if (r1 == 0) goto L36
            r6 = r4
        L36:
            boolean r1 = X.b.a(r6, r4)
            if (r1 == 0) goto L3e
            r1 = r3
            goto L43
        L3e:
            r1 = 6
            boolean r1 = X.b.a(r6, r1)
        L43:
            if (r1 == 0) goto L53
            Y.e r5 = j(r5)
            Y.e r1 = new Y.e
            float r3 = r5.f3098b
            float r5 = r5.f3097a
            r1.<init>(r5, r3, r5, r3)
            goto L6f
        L53:
            r1 = 3
            boolean r1 = X.b.a(r6, r1)
            if (r1 == 0) goto L5b
            goto L60
        L5b:
            r1 = 5
            boolean r3 = X.b.a(r6, r1)
        L60:
            if (r3 == 0) goto L80
            Y.e r5 = j(r5)
            Y.e r1 = new Y.e
            float r3 = r5.f3100d
            float r5 = r5.f3099c
            r1.<init>(r5, r3, r5, r3)
        L6f:
            X.t r5 = h(r0, r1, r6)
            if (r5 == 0) goto L7f
            java.lang.Object r5 = r7.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r2 = r5.booleanValue()
        L7f:
            return r2
        L80:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This function should only be used for 2-D focus search"
            r5.<init>(r6)
            throw r5
    }

    public static final Y.e j(X.t r2) {
            q0.Z r2 = r2.f2868k
            if (r2 == 0) goto Le
            o0.p r0 = o0.AbstractC0542S.g(r2)
            r1 = 0
            Y.e r2 = r0.W(r2, r1)
            goto L10
        Le:
            Y.e r2 = Y.e.f3096e
        L10:
            return r2
    }

    public static final boolean k(X.t r3, P.h r4) {
            X.s r0 = r3.x0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L4e
            r1 = 1
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 == r1) goto L4e
            r1 = 3
            if (r0 != r1) goto L2b
            X.l r0 = r3.w0()
            boolean r0 = r0.f3061a
            if (r0 == 0) goto L26
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r1 = r3.booleanValue()
            goto L52
        L26:
            boolean r1 = z(r3, r4)
            goto L52
        L2b:
            M1.o r3 = new M1.o
            r3.<init>()
            throw r3
        L31:
            X.t r0 = n(r3)
            if (r0 == 0) goto L46
            boolean r2 = k(r0, r4)
            if (r2 != 0) goto L52
            boolean r3 = m(r3, r0, r1, r4)
            if (r3 == 0) goto L44
            goto L52
        L44:
            r1 = 0
            goto L52
        L46:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "ActiveParent must have a focusedChild"
            r3.<init>(r4)
            throw r3
        L4e:
            boolean r1 = z(r3, r4)
        L52:
            return r1
    }

    public static final boolean l(int r7, P.h r8, X.t r9, Y.e r10) {
            boolean r0 = H(r7, r8, r9, r10)
            if (r0 == 0) goto L8
            r7 = 1
            return r7
        L8:
            D.f r6 = new D.f
            r5 = 3
            r0 = r6
            r1 = r9
            r2 = r10
            r3 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r7 = G(r9, r7, r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L20
            boolean r7 = r7.booleanValue()
            goto L21
        L20:
            r7 = 0
        L21:
            return r7
    }

    public static final boolean m(X.t r7, X.t r8, int r9, P.h r10) {
            boolean r0 = I(r7, r8, r9, r10)
            if (r0 == 0) goto L8
            r7 = 1
            return r7
        L8:
            D.f r6 = new D.f
            r5 = 2
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r7 = G(r7, r9, r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L20
            boolean r7 = r7.booleanValue()
            goto L21
        L20:
            r7 = 0
        L21:
            return r7
    }

    public static final X.t n(X.t r8) {
            S.p r8 = r8.f2861d
            boolean r0 = r8.f2873p
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            if (r0 == 0) goto L9f
            I.d r0 = new I.d
            r2 = 16
            S.p[] r3 = new S.p[r2]
            r0.<init>(r3)
            S.p r3 = r8.f2866i
            if (r3 != 0) goto L1b
            q0.AbstractC0754f.b(r0, r8)
            goto L1e
        L1b:
            r0.b(r3)
        L1e:
            boolean r8 = r0.l()
            if (r8 == 0) goto L9e
            int r8 = r0.f1755f
            r3 = 1
            int r8 = r8 - r3
            java.lang.Object r8 = r0.n(r8)
            S.p r8 = (S.p) r8
            int r4 = r8.f2864g
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L38
            q0.AbstractC0754f.b(r0, r8)
            goto L1e
        L38:
            if (r8 == 0) goto L1e
            int r4 = r8.f2863f
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L9b
            r4 = r1
        L41:
            if (r8 == 0) goto L1e
            boolean r5 = r8 instanceof X.t
            if (r5 == 0) goto L60
            X.t r8 = (X.t) r8
            S.p r5 = r8.f2861d
            boolean r5 = r5.f2873p
            if (r5 == 0) goto L96
            X.s r5 = r8.x0()
            int r5 = r5.ordinal()
            if (r5 == 0) goto L5f
            if (r5 == r3) goto L5f
            r6 = 2
            if (r5 == r6) goto L5f
            goto L96
        L5f:
            return r8
        L60:
            int r5 = r8.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L96
            boolean r5 = r8 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L96
            r5 = r8
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r6 = 0
        L70:
            if (r5 == 0) goto L93
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L90
            int r6 = r6 + 1
            if (r6 != r3) goto L7e
            r8 = r5
            goto L90
        L7e:
            if (r4 != 0) goto L87
            I.d r4 = new I.d
            S.p[] r7 = new S.p[r2]
            r4.<init>(r7)
        L87:
            if (r8 == 0) goto L8d
            r4.b(r8)
            r8 = r1
        L8d:
            r4.b(r5)
        L90:
            S.p r5 = r5.f2866i
            goto L70
        L93:
            if (r6 != r3) goto L96
            goto L41
        L96:
            S.p r8 = q0.AbstractC0754f.f(r4)
            goto L41
        L9b:
            S.p r8 = r8.f2866i
            goto L38
        L9e:
            return r1
        L9f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r8.<init>(r0)
            throw r8
    }

    public static final X.s o(X.c r10) {
            S.p r10 = (S.p) r10
            S.p r0 = r10.f2861d
            r1 = 0
            r2 = r1
        L6:
            r3 = 1
            r4 = 2
            r5 = 16
            r6 = 0
            if (r0 == 0) goto L5d
            boolean r7 = r0 instanceof X.t
            if (r7 == 0) goto L23
            X.t r0 = (X.t) r0
            X.s r0 = r0.x0()
            int r5 = r0.ordinal()
            if (r5 == 0) goto L22
            if (r5 == r3) goto L22
            if (r5 == r4) goto L22
            goto L58
        L22:
            return r0
        L23:
            int r4 = r0.f2863f
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L58
            boolean r4 = r0 instanceof q0.AbstractC0761m
            if (r4 == 0) goto L58
            r4 = r0
            q0.m r4 = (q0.AbstractC0761m) r4
            S.p r4 = r4.f6326r
        L32:
            if (r4 == 0) goto L55
            int r7 = r4.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L52
            int r6 = r6 + 1
            if (r6 != r3) goto L40
            r0 = r4
            goto L52
        L40:
            if (r2 != 0) goto L49
            I.d r2 = new I.d
            S.p[] r7 = new S.p[r5]
            r2.<init>(r7)
        L49:
            if (r0 == 0) goto L4f
            r2.b(r0)
            r0 = r1
        L4f:
            r2.b(r4)
        L52:
            S.p r4 = r4.f2866i
            goto L32
        L55:
            if (r6 != r3) goto L58
            goto L6
        L58:
            S.p r0 = q0.AbstractC0754f.f(r2)
            goto L6
        L5d:
            S.p r10 = r10.f2861d
            boolean r0 = r10.f2873p
            if (r0 == 0) goto Lf0
            I.d r0 = new I.d
            S.p[] r2 = new S.p[r5]
            r0.<init>(r2)
            S.p r2 = r10.f2866i
            if (r2 != 0) goto L72
            q0.AbstractC0754f.b(r0, r10)
            goto L75
        L72:
            r0.b(r2)
        L75:
            boolean r10 = r0.l()
            if (r10 == 0) goto Led
            int r10 = r0.f1755f
            int r10 = r10 - r3
            java.lang.Object r10 = r0.n(r10)
            S.p r10 = (S.p) r10
            int r2 = r10.f2864g
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L8e
            q0.AbstractC0754f.b(r0, r10)
            goto L75
        L8e:
            if (r10 == 0) goto L75
            int r2 = r10.f2863f
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Lea
            r2 = r1
        L97:
            if (r10 == 0) goto L75
            boolean r7 = r10 instanceof X.t
            if (r7 == 0) goto Laf
            X.t r10 = (X.t) r10
            X.s r10 = r10.x0()
            int r7 = r10.ordinal()
            if (r7 == 0) goto Lae
            if (r7 == r3) goto Lae
            if (r7 == r4) goto Lae
            goto Le5
        Lae:
            return r10
        Laf:
            int r7 = r10.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto Le5
            boolean r7 = r10 instanceof q0.AbstractC0761m
            if (r7 == 0) goto Le5
            r7 = r10
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = r6
        Lbf:
            if (r7 == 0) goto Le2
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto Ldf
            int r8 = r8 + 1
            if (r8 != r3) goto Lcd
            r10 = r7
            goto Ldf
        Lcd:
            if (r2 != 0) goto Ld6
            I.d r2 = new I.d
            S.p[] r9 = new S.p[r5]
            r2.<init>(r9)
        Ld6:
            if (r10 == 0) goto Ldc
            r2.b(r10)
            r10 = r1
        Ldc:
            r2.b(r7)
        Ldf:
            S.p r7 = r7.f2866i
            goto Lbf
        Le2:
            if (r8 != r3) goto Le5
            goto L97
        Le5:
            S.p r10 = q0.AbstractC0754f.f(r2)
            goto L97
        Lea:
            S.p r10 = r10.f2866i
            goto L8e
        Led:
            X.s r10 = X.s.f3079f
            return r10
        Lf0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r10.<init>(r0)
            throw r10
    }

    public static final void p(X.t r2) {
            X.u r0 = new X.u
            r1 = 0
            r0.<init>(r2, r1)
            q0.AbstractC0754f.q(r2, r0)
            X.s r0 = r2.x0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == r1) goto L18
            r1 = 3
            if (r0 == r1) goto L18
            goto L1d
        L18:
            X.s r0 = X.s.f3077d
            r2.B0(r0)
        L1d:
            return
    }

    public static final void q(X.t r2) {
            q0.f0 r0 = q0.AbstractC0754f.u(r2)
            r0.w r0 = (r0.C0851w) r0
            X.h r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            X.f r0 = r0.f3547g
            j.C r1 = r0.f3046c
            r0.b(r1, r2)
            return
    }

    public static final boolean r(int r5, Y.e r6, Y.e r7) {
            r0 = 3
            boolean r0 = X.b.a(r5, r0)
            float r1 = r6.f3097a
            float r2 = r6.f3099c
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L1f
            float r5 = r7.f3099c
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            float r6 = r7.f3097a
            if (r5 > 0) goto L19
            int r5 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r5 < 0) goto L6b
        L19:
            int r5 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r5 <= 0) goto L6b
        L1d:
            r3 = r4
            goto L6b
        L1f:
            r0 = 4
            boolean r0 = X.b.a(r5, r0)
            if (r0 == 0) goto L37
            float r5 = r7.f3097a
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            float r6 = r7.f3099c
            if (r5 < 0) goto L32
            int r5 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r5 > 0) goto L6b
        L32:
            int r5 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r5 >= 0) goto L6b
            goto L1d
        L37:
            r0 = 5
            boolean r0 = X.b.a(r5, r0)
            float r1 = r6.f3098b
            float r6 = r6.f3100d
            if (r0 == 0) goto L53
            float r5 = r7.f3100d
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            float r7 = r7.f3098b
            if (r5 > 0) goto L4e
            int r5 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r5 < 0) goto L6b
        L4e:
            int r5 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r5 <= 0) goto L6b
            goto L1d
        L53:
            r0 = 6
            boolean r5 = X.b.a(r5, r0)
            if (r5 == 0) goto L6c
            float r5 = r7.f3098b
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            float r7 = r7.f3100d
            if (r5 < 0) goto L66
            int r5 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r5 > 0) goto L6b
        L66:
            int r5 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r5 >= 0) goto L6b
            goto L1d
        L6b:
            return r3
        L6c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This function should only be used for 2-D focus search"
            r5.<init>(r6)
            throw r5
    }

    public static final long s(int r10, Y.e r11, Y.e r12) {
            r0 = 3
            boolean r1 = X.b.a(r10, r0)
            float r2 = r12.f3098b
            float r3 = r12.f3097a
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r5 = 6
            r6 = 5
            r7 = 4
            if (r1 == 0) goto L16
            float r1 = r11.f3097a
            float r8 = r12.f3099c
        L14:
            float r1 = r1 - r8
            goto L36
        L16:
            boolean r1 = X.b.a(r10, r7)
            if (r1 == 0) goto L21
            float r1 = r11.f3099c
            float r1 = r3 - r1
            goto L36
        L21:
            boolean r1 = X.b.a(r10, r6)
            if (r1 == 0) goto L2c
            float r1 = r11.f3098b
            float r8 = r12.f3100d
            goto L14
        L2c:
            boolean r1 = X.b.a(r10, r5)
            if (r1 == 0) goto L91
            float r1 = r11.f3100d
            float r1 = r2 - r1
        L36:
            r8 = 0
            float r1 = java.lang.Math.max(r8, r1)
            float r1 = java.lang.Math.abs(r1)
            long r8 = (long) r1
            boolean r0 = X.b.a(r10, r0)
            r1 = 1
            if (r0 == 0) goto L49
            r0 = r1
            goto L4d
        L49:
            boolean r0 = X.b.a(r10, r7)
        L4d:
            r7 = 2
            if (r0 == 0) goto L61
            float r10 = r11.b()
            float r0 = (float) r7
            float r10 = r10 / r0
            float r11 = r11.f3098b
            float r10 = r10 + r11
            float r11 = r12.b()
            float r11 = r11 / r0
            float r11 = r11 + r2
        L5f:
            float r10 = r10 - r11
            goto L7e
        L61:
            boolean r0 = X.b.a(r10, r6)
            if (r0 == 0) goto L68
            goto L6c
        L68:
            boolean r1 = X.b.a(r10, r5)
        L6c:
            if (r1 == 0) goto L8b
            float r10 = r11.c()
            float r0 = (float) r7
            float r10 = r10 / r0
            float r11 = r11.f3097a
            float r10 = r10 + r11
            float r11 = r12.c()
            float r11 = r11 / r0
            float r11 = r11 + r3
            goto L5f
        L7e:
            float r10 = java.lang.Math.abs(r10)
            long r10 = (long) r10
            r12 = 13
            long r0 = (long) r12
            long r0 = r0 * r8
            long r0 = r0 * r8
            long r10 = r10 * r10
            long r10 = r10 + r0
            return r10
        L8b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r4)
            throw r10
        L91:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r4)
            throw r10
    }

    public static final boolean t(X.t r2) {
            q0.Z r0 = r2.f2868k
            if (r0 == 0) goto L1e
            q0.D r0 = r0.f6264o
            if (r0 == 0) goto L1e
            boolean r0 = r0.E()
            r1 = 1
            if (r0 != r1) goto L1e
            q0.Z r2 = r2.f2868k
            if (r2 == 0) goto L1e
            q0.D r2 = r2.f6264o
            if (r2 == 0) goto L1e
            boolean r2 = r2.D()
            if (r2 != r1) goto L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            return r1
    }

    public static final int u(X.t r2, int r3) {
            X.s r0 = r2.x0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L4e
            if (r0 == r1) goto L1c
            r2 = 2
            if (r0 == r2) goto L1a
            r2 = 3
            if (r0 != r2) goto L14
            goto L4e
        L14:
            M1.o r2 = new M1.o
            r2.<init>()
            throw r2
        L1a:
            r1 = r2
            goto L4e
        L1c:
            X.t r0 = n(r2)
            if (r0 == 0) goto L46
            int r3 = u(r0, r3)
            r0 = 0
            if (r3 != r1) goto L2a
            r3 = r0
        L2a:
            if (r3 != 0) goto L44
            boolean r3 = r2.f3081q
            if (r3 != 0) goto L4e
            r2.f3081q = r1
            X.l r3 = r2.w0()     // Catch: java.lang.Throwable -> L40
            X.i r3 = r3.f3071k     // Catch: java.lang.Throwable -> L40
            r3.getClass()     // Catch: java.lang.Throwable -> L40
            X.p r3 = X.p.f3073b     // Catch: java.lang.Throwable -> L40
            r2.f3081q = r0
            goto L4e
        L40:
            r3 = move-exception
            r2.f3081q = r0
            throw r3
        L44:
            r1 = r3
            goto L4e
        L46:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ActiveParent with no focused child"
            r2.<init>(r3)
            throw r2
        L4e:
            return r1
    }

    public static final void v(X.t r2) {
            boolean r0 = r2.f3082r
            if (r0 != 0) goto L1a
            r0 = 1
            r2.f3082r = r0
            r0 = 0
            X.l r1 = r2.w0()     // Catch: java.lang.Throwable -> L16
            X.i r1 = r1.f3070j     // Catch: java.lang.Throwable -> L16
            r1.getClass()     // Catch: java.lang.Throwable -> L16
            X.p r1 = X.p.f3073b     // Catch: java.lang.Throwable -> L16
            r2.f3082r = r0
            goto L1a
        L16:
            r1 = move-exception
            r2.f3082r = r0
            throw r1
        L1a:
            return
    }

    public static final int w(X.t r11, int r12) {
            X.s r0 = r11.x0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto Le9
            if (r0 == r1) goto Ld6
            r2 = 2
            if (r0 == r2) goto Le9
            r3 = 3
            if (r0 != r3) goto Ld0
            S.p r0 = r11.f2861d
            boolean r4 = r0.f2873p
            if (r4 == 0) goto Lc8
            S.p r0 = r0.f2865h
            q0.D r11 = q0.AbstractC0754f.t(r11)
        L1f:
            r4 = 0
            r5 = 0
            if (r11 == 0) goto L92
            G.t r6 = r11.f6120y
            java.lang.Object r6 = r6.f1561f
            S.p r6 = (S.p) r6
            int r6 = r6.f2864g
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L81
        L2f:
            if (r0 == 0) goto L81
            int r6 = r0.f2863f
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L7e
            r6 = r0
            r7 = r5
        L39:
            if (r6 == 0) goto L7e
            boolean r8 = r6 instanceof X.t
            if (r8 == 0) goto L41
            r5 = r6
            goto L92
        L41:
            int r8 = r6.f2863f
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L79
            boolean r8 = r6 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L79
            r8 = r6
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r4
        L51:
            if (r8 == 0) goto L76
            int r10 = r8.f2863f
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L73
            int r9 = r9 + 1
            if (r9 != r1) goto L5f
            r6 = r8
            goto L73
        L5f:
            if (r7 != 0) goto L6a
            I.d r7 = new I.d
            r10 = 16
            S.p[] r10 = new S.p[r10]
            r7.<init>(r10)
        L6a:
            if (r6 == 0) goto L70
            r7.b(r6)
            r6 = r5
        L70:
            r7.b(r8)
        L73:
            S.p r8 = r8.f2866i
            goto L51
        L76:
            if (r9 != r1) goto L79
            goto L39
        L79:
            S.p r6 = q0.AbstractC0754f.f(r7)
            goto L39
        L7e:
            S.p r0 = r0.f2865h
            goto L2f
        L81:
            q0.D r11 = r11.s()
            if (r11 == 0) goto L90
            G.t r0 = r11.f6120y
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto L1f
        L90:
            r0 = r5
            goto L1f
        L92:
            X.t r5 = (X.t) r5
            if (r5 != 0) goto L97
            return r1
        L97:
            X.s r11 = r5.x0()
            int r11 = r11.ordinal()
            if (r11 == 0) goto Lc4
            if (r11 == r1) goto Lbf
            if (r11 == r2) goto Lbd
            if (r11 != r3) goto Lb7
            int r11 = w(r5, r12)
            if (r11 != r1) goto Lae
            goto Laf
        Lae:
            r4 = r11
        Laf:
            if (r4 != 0) goto Lb5
            v(r5)
            goto Lc7
        Lb5:
            r1 = r4
            goto Lc7
        Lb7:
            M1.o r11 = new M1.o
            r11.<init>()
            throw r11
        Lbd:
            r1 = r2
            goto Lc7
        Lbf:
            int r1 = w(r5, r12)
            goto Lc7
        Lc4:
            v(r5)
        Lc7:
            return r1
        Lc8:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitAncestors called on an unattached node"
            r11.<init>(r12)
            throw r11
        Ld0:
            M1.o r11 = new M1.o
            r11.<init>()
            throw r11
        Ld6:
            X.t r11 = n(r11)
            if (r11 == 0) goto Le1
            int r11 = u(r11, r12)
            return r11
        Le1:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "ActiveParent with no focused child"
            r11.<init>(r12)
            throw r11
        Le9:
            return r1
    }

    public static final boolean x(X.t r10) {
            X.s r0 = r10.x0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto Le9
            r2 = 0
            if (r0 == r1) goto Ld8
            r3 = 2
            if (r0 == r3) goto Le9
            r3 = 3
            if (r0 != r3) goto Ld2
            S.p r0 = r10.f2861d
            boolean r3 = r0.f2873p
            if (r3 == 0) goto Lca
            S.p r0 = r0.f2865h
            q0.D r3 = q0.AbstractC0754f.t(r10)
        L20:
            r4 = 0
            if (r3 == 0) goto L91
            G.t r5 = r3.f6120y
            java.lang.Object r5 = r5.f1561f
            S.p r5 = (S.p) r5
            int r5 = r5.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L80
        L2f:
            if (r0 == 0) goto L80
            int r5 = r0.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L7d
            r5 = r0
            r6 = r4
        L39:
            if (r5 == 0) goto L7d
            boolean r7 = r5 instanceof X.t
            if (r7 == 0) goto L40
            goto L92
        L40:
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L78
            boolean r7 = r5 instanceof q0.AbstractC0761m
            if (r7 == 0) goto L78
            r7 = r5
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = r2
        L50:
            if (r7 == 0) goto L75
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L72
            int r8 = r8 + 1
            if (r8 != r1) goto L5e
            r5 = r7
            goto L72
        L5e:
            if (r6 != 0) goto L69
            I.d r6 = new I.d
            r9 = 16
            S.p[] r9 = new S.p[r9]
            r6.<init>(r9)
        L69:
            if (r5 == 0) goto L6f
            r6.b(r5)
            r5 = r4
        L6f:
            r6.b(r7)
        L72:
            S.p r7 = r7.f2866i
            goto L50
        L75:
            if (r8 != r1) goto L78
            goto L39
        L78:
            S.p r5 = q0.AbstractC0754f.f(r6)
            goto L39
        L7d:
            S.p r0 = r0.f2865h
            goto L2f
        L80:
            q0.D r3 = r3.s()
            if (r3 == 0) goto L8f
            G.t r0 = r3.f6120y
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto L20
        L8f:
            r0 = r4
            goto L20
        L91:
            r5 = r4
        L92:
            X.t r5 = (X.t) r5
            if (r5 == 0) goto Laa
            X.s r0 = r5.x0()
            boolean r1 = D(r5, r10)
            if (r1 == 0) goto Le9
            X.s r2 = r5.x0()
            if (r0 == r2) goto Le9
            A(r5)
            goto Le9
        Laa:
            q0.f0 r0 = q0.AbstractC0754f.u(r10)
            r0.w r0 = (r0.C0851w) r0
            X.h r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r0.q r0 = r0.f3541a
            java.lang.Object r0 = r0.invoke(r4, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc8
            p(r10)
            goto Le9
        Lc8:
            r1 = r2
            goto Le9
        Lca:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r10.<init>(r0)
            throw r10
        Ld2:
            M1.o r10 = new M1.o
            r10.<init>()
            throw r10
        Ld8:
            X.t r0 = n(r10)
            if (r0 == 0) goto Le3
            boolean r0 = e(r0, r2, r1)
            goto Le4
        Le3:
            r0 = r1
        Le4:
            if (r0 == 0) goto Lc8
            p(r10)
        Le9:
            if (r1 == 0) goto Lee
            A(r10)
        Lee:
            return r1
    }

    public static final boolean y(X.t r11, P.h r12) {
            r0 = 16
            X.t[] r1 = new X.t[r0]
            S.p r11 = r11.f2861d
            boolean r2 = r11.f2873p
            if (r2 == 0) goto Lc5
            I.d r2 = new I.d
            S.p[] r3 = new S.p[r0]
            r2.<init>(r3)
            S.p r3 = r11.f2866i
            r4 = 0
            if (r3 != 0) goto L1b
            q0.AbstractC0754f.b(r2, r11)
        L19:
            r11 = r4
            goto L1f
        L1b:
            r2.b(r3)
            goto L19
        L1f:
            boolean r3 = r2.l()
            r5 = 1
            if (r3 == 0) goto La2
            int r3 = r2.f1755f
            int r3 = r3 - r5
            java.lang.Object r3 = r2.n(r3)
            S.p r3 = (S.p) r3
            int r6 = r3.f2864g
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L39
            q0.AbstractC0754f.b(r2, r3)
            goto L1f
        L39:
            if (r3 == 0) goto L1f
            int r6 = r3.f2863f
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L9f
            r6 = 0
            r7 = r6
        L43:
            if (r3 == 0) goto L1f
            boolean r8 = r3 instanceof X.t
            if (r8 == 0) goto L64
            X.t r3 = (X.t) r3
            int r8 = r11 + 1
            int r9 = r1.length
            if (r9 >= r8) goto L60
            int r9 = r1.length
            int r9 = r9 * 2
            int r9 = java.lang.Math.max(r8, r9)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r9)
            java.lang.String r9 = "copyOf(this, newSize)"
            D1.i.d(r1, r9)
        L60:
            r1[r11] = r3
            r11 = r8
            goto L9a
        L64:
            int r8 = r3.f2863f
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L9a
            boolean r8 = r3 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L9a
            r8 = r3
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r4
        L74:
            if (r8 == 0) goto L97
            int r10 = r8.f2863f
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L94
            int r9 = r9 + 1
            if (r9 != r5) goto L82
            r3 = r8
            goto L94
        L82:
            if (r7 != 0) goto L8b
            I.d r7 = new I.d
            S.p[] r10 = new S.p[r0]
            r7.<init>(r10)
        L8b:
            if (r3 == 0) goto L91
            r7.b(r3)
            r3 = r6
        L91:
            r7.b(r8)
        L94:
            S.p r8 = r8.f2866i
            goto L74
        L97:
            if (r9 != r5) goto L9a
            goto L43
        L9a:
            S.p r3 = q0.AbstractC0754f.f(r7)
            goto L43
        L9f:
            S.p r3 = r3.f2866i
            goto L39
        La2:
            X.v r0 = X.v.f3086a
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)
            java.util.Arrays.sort(r1, r4, r11, r0)
            if (r11 <= 0) goto Lc4
            int r11 = r11 - r5
        Laf:
            r0 = r1[r11]
            X.t r0 = (X.t) r0
            boolean r2 = t(r0)
            if (r2 == 0) goto Lc0
            boolean r0 = a(r0, r12)
            if (r0 == 0) goto Lc0
            return r5
        Lc0:
            int r11 = r11 + (-1)
            if (r11 >= 0) goto Laf
        Lc4:
            return r4
        Lc5:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            r11.<init>(r12)
            throw r11
    }

    public static final boolean z(X.t r11, P.h r12) {
            r0 = 16
            X.t[] r1 = new X.t[r0]
            S.p r11 = r11.f2861d
            boolean r2 = r11.f2873p
            if (r2 == 0) goto Lc6
            I.d r2 = new I.d
            S.p[] r3 = new S.p[r0]
            r2.<init>(r3)
            S.p r3 = r11.f2866i
            r4 = 0
            if (r3 != 0) goto L1b
            q0.AbstractC0754f.b(r2, r11)
        L19:
            r11 = r4
            goto L1f
        L1b:
            r2.b(r3)
            goto L19
        L1f:
            boolean r3 = r2.l()
            r5 = 1
            if (r3 == 0) goto La2
            int r3 = r2.f1755f
            int r3 = r3 - r5
            java.lang.Object r3 = r2.n(r3)
            S.p r3 = (S.p) r3
            int r6 = r3.f2864g
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L39
            q0.AbstractC0754f.b(r2, r3)
            goto L1f
        L39:
            if (r3 == 0) goto L1f
            int r6 = r3.f2863f
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L9f
            r6 = 0
            r7 = r6
        L43:
            if (r3 == 0) goto L1f
            boolean r8 = r3 instanceof X.t
            if (r8 == 0) goto L64
            X.t r3 = (X.t) r3
            int r8 = r11 + 1
            int r9 = r1.length
            if (r9 >= r8) goto L60
            int r9 = r1.length
            int r9 = r9 * 2
            int r9 = java.lang.Math.max(r8, r9)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r9)
            java.lang.String r9 = "copyOf(this, newSize)"
            D1.i.d(r1, r9)
        L60:
            r1[r11] = r3
            r11 = r8
            goto L9a
        L64:
            int r8 = r3.f2863f
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L9a
            boolean r8 = r3 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L9a
            r8 = r3
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r4
        L74:
            if (r8 == 0) goto L97
            int r10 = r8.f2863f
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L94
            int r9 = r9 + 1
            if (r9 != r5) goto L82
            r3 = r8
            goto L94
        L82:
            if (r7 != 0) goto L8b
            I.d r7 = new I.d
            S.p[] r10 = new S.p[r0]
            r7.<init>(r10)
        L8b:
            if (r3 == 0) goto L91
            r7.b(r3)
            r3 = r6
        L91:
            r7.b(r8)
        L94:
            S.p r8 = r8.f2866i
            goto L74
        L97:
            if (r9 != r5) goto L9a
            goto L43
        L9a:
            S.p r3 = q0.AbstractC0754f.f(r7)
            goto L43
        L9f:
            S.p r3 = r3.f2866i
            goto L39
        La2:
            X.v r0 = X.v.f3086a
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)
            java.util.Arrays.sort(r1, r4, r11, r0)
            if (r11 <= 0) goto Lc5
            r0 = r4
        Laf:
            r2 = r1[r0]
            X.t r2 = (X.t) r2
            boolean r3 = t(r2)
            if (r3 == 0) goto Lc1
            boolean r2 = k(r2, r12)
            if (r2 == 0) goto Lc1
            r4 = r5
            goto Lc5
        Lc1:
            int r0 = r0 + 1
            if (r0 < r11) goto Laf
        Lc5:
            return r4
        Lc6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            r11.<init>(r12)
            throw r11
    }
}
