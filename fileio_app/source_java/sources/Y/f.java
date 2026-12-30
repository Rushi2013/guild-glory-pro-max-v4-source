package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f3101a = false;

    /* renamed from: b  reason: collision with root package name */
    public static java.lang.reflect.Method f3102b;

    public static final void A(Z0.e r12, x0.m r13) {
            x0.i r0 = r13.i()
            x0.s r1 = x0.p.f7865g
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 != 0) goto L10
            r0 = r1
        L10:
            if (r0 != 0) goto Lcb
            x0.m r0 = r13.j()
            if (r0 != 0) goto L19
            return
        L19:
            x0.i r2 = r0.i()
            x0.s r3 = x0.p.f7863e
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r2 = r2.get(r3)
            if (r2 != 0) goto L28
            r2 = r1
        L28:
            if (r2 == 0) goto Lca
            x0.i r2 = r0.i()
            x0.s r3 = x0.p.f7864f
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r2 = r2.get(r3)
            if (r2 != 0) goto L39
            goto L3a
        L39:
            r1 = r2
        L3a:
            x0.b r1 = (x0.b) r1
            if (r1 == 0) goto L47
            int r2 = r1.f7787a
            if (r2 < 0) goto L46
            int r1 = r1.f7788b
            if (r1 >= 0) goto L47
        L46:
            return
        L47:
            x0.i r1 = r13.i()
            x0.s r2 = x0.p.f7853A
            java.util.LinkedHashMap r1 = r1.f7825d
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L56
            return
        L56:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 4
            r3 = 1
            java.util.List r0 = x0.m.h(r0, r3, r2)
            int r2 = r0.size()
            r3 = 0
            r4 = r3
            r5 = r4
        L68:
            if (r4 >= r2) goto L94
            java.lang.Object r6 = r0.get(r4)
            x0.m r6 = (x0.m) r6
            x0.i r7 = r6.i()
            x0.s r8 = x0.p.f7853A
            java.util.LinkedHashMap r7 = r7.f7825d
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto L91
            r1.add(r6)
            q0.D r6 = r6.f7833c
            int r6 = r6.t()
            q0.D r7 = r13.f7833c
            int r7 = r7.t()
            if (r6 >= r7) goto L91
            int r5 = r5 + 1
        L91:
            int r4 = r4 + 1
            goto L68
        L94:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lca
            boolean r0 = l(r1)
            if (r0 == 0) goto La2
            r6 = r3
            goto La3
        La2:
            r6 = r5
        La3:
            if (r0 == 0) goto La7
            r8 = r5
            goto La8
        La7:
            r8 = r3
        La8:
            x0.i r13 = r13.i()
            x0.s r0 = x0.p.f7853A
            java.util.LinkedHashMap r13 = r13.f7825d
            java.lang.Object r13 = r13.get(r0)
            if (r13 != 0) goto Lb8
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
        Lb8:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r11 = r13.booleanValue()
            r9 = 1
            r10 = 0
            r7 = 1
            android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo r13 = android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.obtain(r6, r7, r8, r9, r10, r11)
            android.view.accessibility.AccessibilityNodeInfo r12 = r12.f3310a
            r12.setCollectionItemInfo(r13)
        Lca:
            return
        Lcb:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException
            r12.<init>()
            throw r12
    }

    public static void C(int r1, java.lang.Object[] r2) {
            java.lang.String r0 = "array"
            D1.i.e(r2, r0)
            int r0 = r2.length
            if (r1 >= r0) goto Lb
            r0 = 0
            r2[r1] = r0
        Lb:
            return
    }

    public static final double D(long r4) {
            r0 = 11
            long r0 = r4 >>> r0
            double r0 = (double) r0
            r2 = 2048(0x800, float:2.87E-42)
            double r2 = (double) r2
            double r0 = r0 * r2
            r2 = 2047(0x7ff, double:1.0114E-320)
            long r4 = r4 & r2
            double r4 = (double) r4
            double r0 = r0 + r4
            return r0
    }

    public static final void E(x0.m r11, int r12, w0.j r13) {
            I.d r0 = new I.d
            r1 = 16
            x0.m[] r1 = new x0.m[r1]
            r0.<init>(r1)
            r1 = 0
            java.util.List r11 = r11.g(r1, r1, r1)
        Le:
            int r2 = r0.f1755f
            r0.d(r2, r11)
        L13:
            boolean r11 = r0.l()
            if (r11 == 0) goto Lac
            int r11 = r0.f1755f
            int r11 = r11 + (-1)
            java.lang.Object r11 = r0.n(r11)
            x0.m r11 = (x0.m) r11
            boolean r2 = r0.Q.l(r11)
            if (r2 == 0) goto L13
            x0.s r2 = x0.p.f7867i
            x0.i r3 = r11.f7834d
            java.util.LinkedHashMap r4 = r3.f7825d
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L36
            goto L13
        L36:
            q0.Z r2 = r11.c()
            r5 = 0
            if (r2 == 0) goto La6
            Y.e r6 = o0.AbstractC0542S.e(r2)
            L0.i r7 = new L0.i
            float r8 = r6.f3097a
            int r8 = java.lang.Math.round(r8)
            float r9 = r6.f3098b
            int r9 = java.lang.Math.round(r9)
            float r10 = r6.f3099c
            int r10 = java.lang.Math.round(r10)
            float r6 = r6.f3100d
            int r6 = java.lang.Math.round(r6)
            r7.<init>(r8, r9, r10, r6)
            if (r8 >= r10) goto L13
            if (r9 < r6) goto L63
            goto L13
        L63:
            x0.s r6 = x0.h.f7803e
            java.util.LinkedHashMap r3 = r3.f7825d
            java.lang.Object r3 = r3.get(r6)
            if (r3 != 0) goto L6e
            r3 = r5
        L6e:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            x0.s r6 = x0.p.f7874p
            java.lang.Object r4 = r4.get(r6)
            if (r4 != 0) goto L79
            goto L7a
        L79:
            r5 = r4
        L7a:
            x0.g r5 = (x0.g) r5
            if (r3 == 0) goto La0
            if (r5 == 0) goto La0
            D1.j r3 = r5.f7796b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto La0
            int r3 = r12 + 1
            w0.l r4 = new w0.l
            r4.<init>(r11, r3, r7, r2)
            r13.invoke(r4)
            E(r11, r3, r13)
            goto L13
        La0:
            java.util.List r11 = r11.g(r1, r1, r1)
            goto Le
        La6:
            java.lang.String r11 = "Expected semantics node to have a coordinator."
            Y.h.J(r11)
            throw r5
        Lac:
            return
    }

    public static final void a(boolean r7, kotlin.jvm.functions.Function0 r8, G.C0113p r9, int r10) {
            r0 = -361453782(0xffffffffea74a72a, float:-7.3941827E25)
            r9.W(r0)
            r0 = r10 | 6
            r1 = r10 & 48
            if (r1 != 0) goto L18
            boolean r1 = r9.f(r8)
            if (r1 == 0) goto L15
            r1 = 32
            goto L17
        L15:
            r1 = 16
        L17:
            r0 = r0 | r1
        L18:
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L2a
            boolean r0 = r9.B()
            if (r0 != 0) goto L25
            goto L2a
        L25:
            r9.P()
            goto L10a
        L2a:
            G.c0 r7 = G.C0089d.M(r8, r9)
            r0 = -971159753(0xffffffffc61d4737, float:-10065.804)
            r9.V(r0)
            java.lang.Object r0 = r9.K()
            G.W r1 = G.C0105l.f1474a
            r2 = 1
            if (r0 != r1) goto L45
            c.e r0 = new c.e
            r0.<init>(r2, r7)
            r9.e0(r0)
        L45:
            c.e r0 = (c.C0283e) r0
            r7 = 0
            r9.p(r7)
            r3 = -971159481(0xffffffffc61d4847, float:-10066.069)
            r9.V(r3)
            boolean r3 = r9.f(r0)
            boolean r4 = r9.g(r2)
            r3 = r3 | r4
            java.lang.Object r4 = r9.K()
            if (r3 != 0) goto L62
            if (r4 != r1) goto L6a
        L62:
            c.c r4 = new c.c
            r4.<init>(r0, r2)
            r9.e0(r4)
        L6a:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r9.p(r7)
            G.C0089d.g(r4, r9)
            G.z r3 = c.AbstractC0286h.f3779a
            r3 = -2068013981(0xffffffff84bc9c63, float:-4.4342206E-36)
            r9.V(r3)
            G.z r3 = c.AbstractC0286h.f3779a
            java.lang.Object r3 = r9.k(r3)
            b.H r3 = (b.H) r3
            r4 = 1680121597(0x64249efd, float:1.2146889E22)
            r9.V(r4)
            if (r3 != 0) goto La9
            G.T0 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            java.lang.Object r3 = r9.k(r3)
            android.view.View r3 = (android.view.View) r3
            java.lang.String r4 = "<this>"
            D1.i.e(r3, r4)
            b.J r4 = b.J.f3708f
            K1.f r3 = K1.h.l0(r3, r4)
            b.J r4 = b.J.f3709g
            K1.d r3 = K1.h.m0(r3, r4)
            java.lang.Object r3 = K1.h.k0(r3)
            b.H r3 = (b.H) r3
        La9:
            r9.p(r7)
            if (r3 != 0) goto Lc9
            G.T0 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            java.lang.Object r3 = r9.k(r3)
            android.content.Context r3 = (android.content.Context) r3
        Lb6:
            boolean r4 = r3 instanceof android.content.ContextWrapper
            if (r4 == 0) goto Lc6
            boolean r4 = r3 instanceof b.H
            if (r4 == 0) goto Lbf
            goto Lc7
        Lbf:
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            android.content.Context r3 = r3.getBaseContext()
            goto Lb6
        Lc6:
            r3 = 0
        Lc7:
            b.H r3 = (b.H) r3
        Lc9:
            r9.p(r7)
            if (r3 == 0) goto L118
            b.F r3 = r3.getOnBackPressedDispatcher()
            G.p0 r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            java.lang.Object r4 = r9.k(r4)
            androidx.lifecycle.u r4 = (androidx.lifecycle.InterfaceC0260u) r4
            r5 = -971159120(0xffffffffc61d49b0, float:-10066.422)
            r9.V(r5)
            boolean r5 = r9.f(r3)
            boolean r6 = r9.f(r4)
            r5 = r5 | r6
            boolean r6 = r9.f(r0)
            r5 = r5 | r6
            java.lang.Object r6 = r9.K()
            if (r5 != 0) goto Lf8
            if (r6 != r1) goto L101
        Lf8:
            P.h r6 = new P.h
            r1 = 4
            r6.<init>(r3, r4, r0, r1)
            r9.e0(r6)
        L101:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r9.p(r7)
            G.C0089d.c(r4, r3, r6, r9)
            r7 = r2
        L10a:
            G.s0 r9 = r9.t()
            if (r9 == 0) goto L117
            c.d r0 = new c.d
            r0.<init>(r7, r8, r10)
            r9.f1552d = r0
        L117:
            return
        L118:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"
            r7.<init>(r8)
            throw r7
    }

    public static final void b(S.q r2, kotlin.jvm.functions.Function1 r3, G.C0113p r4, int r5) {
            r0 = -932836462(0xffffffffc8660b92, float:-235566.28)
            r4.W(r0)
            r0 = r5 & 6
            if (r0 != 0) goto L15
            boolean r0 = r4.f(r2)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r5
            goto L16
        L15:
            r0 = r5
        L16:
            r1 = r5 & 48
            if (r1 != 0) goto L26
            boolean r1 = r4.h(r3)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L37
            boolean r0 = r4.B()
            if (r0 != 0) goto L33
            goto L37
        L33:
            r4.P()
            goto L3e
        L37:
            S.q r0 = androidx.compose.ui.draw.a.a(r2, r3)
            r.AbstractC0787c.a(r4, r0)
        L3e:
            G.s0 r4 = r4.t()
            if (r4 == 0) goto L4c
            D.A0 r0 = new D.A0
            r1 = 5
            r0.<init>(r5, r1, r2, r3)
            r4.f1552d = r0
        L4c:
            return
    }

    public static final void c(O.o r9, G.C0113p r10, int r11) {
            r0 = 1
            r1 = 674185128(0x282f3fa8, float:9.728255E-15)
            r10.W(r1)
            r1 = r11 & 6
            r2 = 2
            if (r1 != 0) goto L17
            boolean r1 = r10.h(r9)
            if (r1 == 0) goto L14
            r1 = 4
            goto L15
        L14:
            r1 = r2
        L15:
            r1 = r1 | r11
            goto L18
        L17:
            r1 = r11
        L18:
            r1 = r1 & 3
            if (r1 != r2) goto L27
            boolean r1 = r10.B()
            if (r1 != 0) goto L23
            goto L27
        L23:
            r10.P()
            goto L7c
        L27:
            G.T0 r1 = P.m.f2464a
            java.lang.Object r2 = r10.k(r1)
            P.k r2 = (P.k) r2
            java.lang.Object[] r3 = new java.lang.Object[]{r2}
            t.H r4 = t.H.f7207e
            t.G r5 = new t.G
            r5.<init>(r2, r0)
            y.s r6 = P.o.f2465a
            y.s r6 = new y.s
            r7 = 5
            r6.<init>(r4, r7, r5)
            boolean r4 = r10.h(r2)
            java.lang.Object r5 = r10.K()
            if (r4 != 0) goto L50
            G.W r4 = G.C0105l.f1474a
            if (r5 != r4) goto L5a
        L50:
            A.K r5 = new A.K
            r4 = 29
            r5.<init>(r4, r2)
            r10.e0(r5)
        L5a:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r7 = 0
            r8 = 4
            r4 = r6
            r6 = r10
            java.lang.Object r2 = i0.c.G(r3, r4, r5, r6, r7, r8)
            t.I r2 = (t.I) r2
            G.q0 r1 = r1.a(r2)
            D.c r3 = new D.c
            r4 = 7
            r3.<init>(r2, r4, r9)
            r2 = 1863926504(0x6f1942e8, float:4.743209E28)
            O.o r2 = O.t.b(r2, r3, r10)
            r3 = 56
            G.C0089d.a(r1, r2, r10, r3)
        L7c:
            G.s0 r10 = r10.t()
            if (r10 == 0) goto L89
            D.h r1 = new D.h
            r1.<init>(r9, r11, r0)
            r10.f1552d = r1
        L89:
            return
    }

    public static final Y.e d(long r5, long r7) {
            Y.e r0 = new Y.e
            float r1 = Y.c.d(r5)
            float r2 = Y.c.e(r5)
            float r3 = Y.c.d(r5)
            float r4 = Y.i.d(r7)
            float r4 = r4 + r3
            float r5 = Y.c.e(r5)
            float r6 = Y.i.b(r7)
            float r6 = r6 + r5
            r0.<init>(r1, r2, r4, r6)
            return r0
    }

    public static final long e(int r4, int r5) {
            r0 = 93
            java.lang.String r1 = ", end: "
            if (r4 < 0) goto L38
            if (r5 < 0) goto L17
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = z0.C1002F.f8106c
            return r4
        L17:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "end cannot be negative. [start: "
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r1)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "start cannot be negative. [start: "
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r1)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public static final java.lang.Object f(k0.C0390A r8, x1.a r9) {
            boolean r0 = r9 instanceof o.C0512d
            if (r0 == 0) goto L13
            r0 = r9
            o.d r0 = (o.C0512d) r0
            int r1 = r0.f5178i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5178i = r1
            goto L18
        L13:
            o.d r0 = new o.d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f5177h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5178i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            k0.A r8 = r0.f5176g
            Y.d.o0(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            Y.d.o0(r9)
        L34:
            r0.f5176g = r8
            r0.f5178i = r3
            k0.j r9 = k0.EnumC0402j.f4447e
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            k0.i r9 = (k0.C0401i) r9
            int r2 = r9.f4444b
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r9 = r9.f4443a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            k0.s r6 = (k0.s) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f4466h
            if (r7 != 0) goto L34
            boolean r6 = r6.f4462d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
    }

    public static final int g(int r5, I.d r6) {
            int r0 = r6.f1755f
            int r0 = r0 + (-1)
            r1 = 0
        L5:
            if (r1 >= r0) goto L28
            int r2 = r0 - r1
            int r2 = r2 / 2
            int r2 = r2 + r1
            java.lang.Object[] r3 = r6.f1753d
            r4 = r3[r2]
            t.h r4 = (t.C0906h) r4
            int r4 = r4.f7242a
            if (r4 != r5) goto L18
        L16:
            r1 = r2
            goto L28
        L18:
            if (r4 >= r5) goto L25
            int r1 = r2 + 1
            r3 = r3[r1]
            t.h r3 = (t.C0906h) r3
            int r3 = r3.f7242a
            if (r5 >= r3) goto L5
            goto L16
        L25:
            int r0 = r2 + (-1)
            goto L5
        L28:
            return r1
    }

    public static void h(java.lang.Throwable r2, java.lang.Throwable r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            java.lang.String r0 = "exception"
            D1.i.e(r3, r0)
            if (r2 == r3) goto L28
            java.lang.Integer r0 = z1.a.f8268a
            if (r0 == 0) goto L25
            int r0 = r0.intValue()
            r1 = 19
            if (r0 < r1) goto L19
            goto L25
        L19:
            java.lang.reflect.Method r0 = y1.a.f7994a
            if (r0 == 0) goto L28
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r0.invoke(r2, r3)
            goto L28
        L25:
            r2.addSuppressed(r3)
        L28:
            return
    }

    public static final java.lang.Object j(k0.C0390A r7, x1.a r8) {
            boolean r0 = r8 instanceof p.C0629L
            if (r0 == 0) goto L13
            r0 = r8
            p.L r0 = (p.C0629L) r0
            int r1 = r0.f5638i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5638i = r1
            goto L18
        L13:
            p.L r0 = new p.L
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f5637h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5638i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            k0.A r7 = r0.f5636g
            Y.d.o0(r8)
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            Y.d.o0(r8)
            k0.C r8 = r7.f4407h
            k0.i r8 = r8.f4415v
            java.lang.Object r8 = r8.f4443a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            k0.s r6 = (k0.s) r6
            boolean r6 = r6.f4462d
            if (r6 == 0) goto L72
        L4c:
            k0.j r8 = k0.EnumC0402j.f4448f
            r0.f5636g = r7
            r0.f5638i = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            k0.i r8 = (k0.C0401i) r8
            java.lang.Object r8 = r8.f4443a
            int r2 = r8.size()
            r5 = r4
        L62:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            k0.s r6 = (k0.s) r6
            boolean r6 = r6.f4462d
            if (r6 == 0) goto L6f
            goto L4c
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            int r5 = r5 + 1
            goto L40
        L75:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    public static final java.lang.Object k(k0.C0392C r3, kotlin.jvm.functions.Function2 r4, v1.d r5) {
            v1.i r0 = r5.l()
            p.M r1 = new p.M
            r2 = 0
            r1.<init>(r0, r4, r2)
            java.lang.Object r3 = r3.w0(r1, r5)
            w1.a r4 = w1.a.f7763d
            if (r3 != r4) goto L13
            return r3
        L13:
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }

    public static final boolean l(java.util.ArrayList r11) {
            int r0 = r11.size()
            r1 = 2
            r2 = 1
            if (r0 >= r1) goto L9
            return r2
        L9:
            int r0 = r11.size()
            r1 = 0
            if (r0 == 0) goto L7a
            int r0 = r11.size()
            if (r0 != r2) goto L17
            goto L7a
        L17:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r3 = r11.get(r1)
            int r4 = s1.m.G(r11)
            r5 = r1
        L25:
            if (r5 >= r4) goto L7c
            int r5 = r5 + 1
            java.lang.Object r6 = r11.get(r5)
            r7 = r6
            x0.m r7 = (x0.m) r7
            x0.m r3 = (x0.m) r3
            Y.e r8 = r3.e()
            long r8 = r8.a()
            float r8 = Y.c.d(r8)
            Y.e r9 = r7.e()
            long r9 = r9.a()
            float r9 = Y.c.d(r9)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            Y.e r3 = r3.e()
            long r9 = r3.a()
            float r3 = Y.c.e(r9)
            Y.e r7 = r7.e()
            long r9 = r7.a()
            float r7 = Y.c.e(r9)
            float r3 = r3 - r7
            float r3 = java.lang.Math.abs(r3)
            long r7 = Y.d.z(r8, r3)
            Y.c r3 = new Y.c
            r3.<init>(r7)
            r0.add(r3)
            r3 = r6
            goto L25
        L7a:
            s1.t r0 = s1.t.f7169d
        L7c:
            int r11 = r0.size()
            if (r11 != r2) goto L8b
            java.lang.Object r11 = s1.l.P(r0)
            Y.c r11 = (Y.c) r11
            long r3 = r11.f3093a
            goto Lba
        L8b:
            boolean r11 = r0.isEmpty()
            if (r11 != 0) goto Lc9
            java.lang.Object r11 = s1.l.P(r0)
            int r3 = s1.m.G(r0)
            if (r2 > r3) goto Lb6
            r4 = r2
        L9c:
            java.lang.Object r5 = r0.get(r4)
            Y.c r5 = (Y.c) r5
            long r5 = r5.f3093a
            Y.c r11 = (Y.c) r11
            long r7 = r11.f3093a
            long r5 = Y.c.h(r7, r5)
            Y.c r11 = new Y.c
            r11.<init>(r5)
            if (r4 == r3) goto Lb6
            int r4 = r4 + 1
            goto L9c
        Lb6:
            Y.c r11 = (Y.c) r11
            long r3 = r11.f3093a
        Lba:
            float r11 = Y.c.d(r3)
            float r0 = Y.c.e(r3)
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto Lc7
            goto Lc8
        Lc7:
            r2 = r1
        Lc8:
            return r2
        Lc9:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Empty collection can't be reduced."
            r11.<init>(r0)
            throw r11
    }

    public static final long m(long r5, int r7) {
            int r0 = z0.C1002F.f8106c
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            r1 = 0
            int r2 = a.AbstractC0220a.u(r0, r1, r7)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            int r7 = a.AbstractC0220a.u(r3, r1, r7)
            if (r2 != r0) goto L1d
            if (r7 == r3) goto L1c
            goto L1d
        L1c:
            return r5
        L1d:
            long r5 = e(r2, r7)
            return r5
    }

    public static final boolean n(Y.e r2, float r3, float r4) {
            float r0 = r2.f3097a
            float r1 = r2.f3099c
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L1a
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L1a
            float r3 = r2.f3100d
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L1a
            float r2 = r2.f3098b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L1a
            r2 = 1
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
    }

    public static c1.r o(android.content.Context r8) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Le
            c1.c r0 = new c1.c
            r1 = 13
            r0.<init>(r1)
            goto L15
        Le:
            E0.a r0 = new E0.a
            r1 = 13
            r0.<init>(r1)
        L15:
            android.content.pm.PackageManager r1 = r8.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            F1.a.s(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L2e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L2e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L2e
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 != 0) goto L4f
        L4d:
            r1 = r5
            goto L7e
        L4f:
            java.lang.String r2 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.lang.String r4 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            android.content.pm.Signature[] r0 = r0.i(r1, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            int r6 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
        L5d:
            if (r3 >= r6) goto L6b
            r7 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            byte[] r7 = r7.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            r1.add(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            int r3 = r3 + 1
            goto L5d
        L6b:
            java.util.List r0 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            W0.c r1 = new W0.c     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.lang.String r3 = "emojicompat-emoji-font"
            r1.<init>(r2, r4, r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            goto L7e
        L77:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L4d
        L7e:
            if (r1 != 0) goto L81
            goto L8b
        L81:
            c1.r r5 = new c1.r
            c1.q r0 = new c1.q
            r0.<init>(r8, r1)
            r5.<init>(r0)
        L8b:
            return r5
    }

    public static androidx.lifecycle.O p(java.lang.Class r4) {
            java.lang.String r0 = "Cannot create an instance of "
            r1 = 0
            java.lang.reflect.Constructor r2 = r4.getDeclaredConstructor(r1)     // Catch: java.lang.IllegalAccessException -> L13 java.lang.InstantiationException -> L15 java.lang.NoSuchMethodException -> L17
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.IllegalAccessException -> L13 java.lang.InstantiationException -> L15 java.lang.NoSuchMethodException -> L17
            java.lang.String r2 = "{\n            modelClass…).newInstance()\n        }"
            D1.i.d(r1, r2)     // Catch: java.lang.IllegalAccessException -> L13 java.lang.InstantiationException -> L15 java.lang.NoSuchMethodException -> L17
            androidx.lifecycle.O r1 = (androidx.lifecycle.O) r1     // Catch: java.lang.IllegalAccessException -> L13 java.lang.InstantiationException -> L15 java.lang.NoSuchMethodException -> L17
            return r1
        L13:
            r1 = move-exception
            goto L19
        L15:
            r1 = move-exception
            goto L2b
        L17:
            r1 = move-exception
            goto L3d
        L19:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            r2.<init>(r4, r1)
            throw r2
        L2b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            r2.<init>(r4, r1)
            throw r2
        L3d:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            r2.<init>(r4, r1)
            throw r2
    }

    public static boolean q(android.view.View r4, android.view.KeyEvent r5) {
            int r0 = Y0.AbstractC0197u.f3180a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            if (r0 < r1) goto Lb
            goto L9e
        Lb:
            java.util.ArrayList r0 = Y0.C0196t.f3176d
            r0 = 2131034188(0x7f05004c, float:1.7678886E38)
            java.lang.Object r1 = r4.getTag(r0)
            Y0.t r1 = (Y0.C0196t) r1
            r3 = 0
            if (r1 != 0) goto L27
            Y0.t r1 = new Y0.t
            r1.<init>()
            r1.f3177a = r3
            r1.f3178b = r3
            r1.f3179c = r3
            r4.setTag(r0, r1)
        L27:
            java.lang.ref.WeakReference r4 = r1.f3179c
            if (r4 == 0) goto L32
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L32
            goto L9e
        L32:
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r5)
            r1.f3179c = r4
            android.util.SparseArray r4 = r1.f3178b
            if (r4 != 0) goto L44
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>()
            r1.f3178b = r4
        L44:
            android.util.SparseArray r4 = r1.f3178b
            int r0 = r5.getAction()
            r1 = 1
            if (r0 != r1) goto L60
            int r0 = r5.getKeyCode()
            int r0 = r4.indexOfKey(r0)
            if (r0 < 0) goto L60
            java.lang.Object r3 = r4.valueAt(r0)
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            r4.removeAt(r0)
        L60:
            if (r3 != 0) goto L6d
            int r5 = r5.getKeyCode()
            java.lang.Object r4 = r4.get(r5)
            r3 = r4
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
        L6d:
            if (r3 == 0) goto L9e
            java.lang.Object r4 = r3.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L9d
            boolean r5 = r4.isAttachedToWindow()
            if (r5 == 0) goto L9d
            r5 = 2131034189(0x7f05004d, float:1.7678889E38)
            java.lang.Object r4 = r4.getTag(r5)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L9d
            int r5 = r4.size()
            int r5 = r5 - r1
            if (r5 >= 0) goto L90
            goto L9d
        L90:
            java.lang.Object r4 = r4.get(r5)
            r4.getClass()
            java.lang.ClassCastException r4 = new java.lang.ClassCastException
            r4.<init>()
            throw r4
        L9d:
            r2 = r1
        L9e:
            return r2
    }

    public static final int r(int r1, java.lang.Object r2, s.C0880h r3) {
            if (r2 == 0) goto L24
            int r0 = r3.c()
            if (r0 != 0) goto L9
            goto L24
        L9:
            int r0 = r3.c()
            if (r1 >= r0) goto L1a
            java.lang.Object r0 = r3.d(r1)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1a
            return r1
        L1a:
            A.l r3 = r3.f7049d
            int r2 = r3.b(r2)
            r3 = -1
            if (r2 == r3) goto L24
            return r2
        L24:
            return r1
    }

    public static z.C0987b s(z.C0987b r2, L0.k r3, z0.C1003G r4, L0.b r5, E0.e r6) {
            if (r2 == 0) goto L1f
            L0.k r0 = r2.f7998a
            if (r3 != r0) goto L1f
            z0.G r0 = r2.f7999b
            boolean r0 = D1.i.a(r4, r0)
            if (r0 == 0) goto L1f
            float r0 = r5.b()
            L0.c r1 = r2.f8000c
            float r1 = r1.f1902d
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1f
            E0.e r0 = r2.f8001d
            if (r6 != r0) goto L1f
            return r2
        L1f:
            z.b r2 = z.C0987b.f7997h
            if (r2 == 0) goto L40
            L0.k r0 = r2.f7998a
            if (r3 != r0) goto L40
            z0.G r0 = r2.f7999b
            boolean r0 = D1.i.a(r4, r0)
            if (r0 == 0) goto L40
            float r0 = r5.b()
            L0.c r1 = r2.f8000c
            float r1 = r1.f1902d
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L40
            E0.e r0 = r2.f8001d
            if (r6 != r0) goto L40
            return r2
        L40:
            z.b r2 = new z.b
            z0.G r4 = Y.h.E(r4, r3)
            float r0 = r5.b()
            float r5 = r5.q()
            L0.c r1 = new L0.c
            r1.<init>(r0, r5)
            r2.<init>(r3, r4, r1, r6)
            z.C0987b.f7997h = r2
            return r2
    }

    public static K.e t(android.view.View r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L10
            android.view.autofill.AutofillId r2 = u0.e.a(r2)
            K.e r0 = new K.e
            r0.<init>(r2)
            return r0
        L10:
            r2 = 0
            return r2
    }

    public static final java.lang.Object u(x0.i r0, x0.s r1) {
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            r0 = 0
        L9:
            return r0
    }

    public static java.util.List v(java.lang.Object r1) {
            java.util.List r1 = java.util.Collections.singletonList(r1)
            java.lang.String r0 = "singletonList(...)"
            D1.i.d(r1, r0)
            return r1
    }

    public static d1.C0304b w(java.nio.MappedByteBuffer r13) {
            java.nio.ByteBuffer r13 = r13.duplicate()
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r13.order(r0)
            int r0 = r13.position()
            int r0 = r0 + 4
            r13.position(r0)
            short r0 = r13.getShort()
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            r1 = 100
            java.lang.String r2 = "Cannot read metadata."
            if (r0 > r1) goto Ld3
            int r1 = r13.position()
            int r1 = r1 + 6
            r13.position(r1)
            r1 = 0
            r3 = r1
        L2b:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = -1
            if (r3 >= r0) goto L59
            int r8 = r13.getInt()
            int r9 = r13.position()
            int r9 = r9 + 4
            r13.position(r9)
            int r9 = r13.getInt()
            long r9 = (long) r9
            long r9 = r9 & r4
            int r11 = r13.position()
            int r11 = r11 + 4
            r13.position(r11)
            r11 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r11 != r8) goto L56
            goto L5a
        L56:
            int r3 = r3 + 1
            goto L2b
        L59:
            r9 = r6
        L5a:
            int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r0 == 0) goto Lcd
            int r0 = r13.position()
            long r6 = (long) r0
            long r6 = r9 - r6
            int r0 = (int) r6
            int r3 = r13.position()
            int r3 = r3 + r0
            r13.position(r3)
            int r0 = r13.position()
            int r0 = r0 + 12
            r13.position(r0)
            int r0 = r13.getInt()
            long r6 = (long) r0
            long r6 = r6 & r4
        L7d:
            long r11 = (long) r1
            int r0 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lcd
            int r0 = r13.getInt()
            int r3 = r13.getInt()
            long r11 = (long) r3
            long r11 = r11 & r4
            r13.getInt()
            r3 = 1164798569(0x456d6a69, float:3798.6506)
            if (r3 == r0) goto L9d
            r3 = 1701669481(0x656d6a69, float:7.0072736E22)
            if (r3 != r0) goto L9a
            goto L9d
        L9a:
            int r1 = r1 + 1
            goto L7d
        L9d:
            long r11 = r11 + r9
            int r0 = (int) r11
            r13.position(r0)
            d1.b r0 = new d1.b
            r0.<init>()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r13.order(r1)
            int r1 = r13.position()
            int r1 = r13.getInt(r1)
            int r2 = r13.position()
            int r2 = r2 + r1
            r0.f3972b = r13
            r0.f3971a = r2
            int r13 = r13.getInt(r2)
            int r2 = r2 - r13
            r0.f3973c = r2
            java.nio.ByteBuffer r13 = r0.f3972b
            short r13 = r13.getShort(r2)
            r0.f3974d = r13
            return r0
        Lcd:
            java.io.IOException r13 = new java.io.IOException
            r13.<init>(r2)
            throw r13
        Ld3:
            java.io.IOException r13 = new java.io.IOException
            r13.<init>(r2)
            throw r13
    }

    public static final S.q x(S.q r9, p.InterfaceC0658m0 r10, p.EnumC0631N r11, boolean r12, boolean r13, p.C0657m r14, q.C0735i r15, G.C0113p r16) {
            r2 = r11
            r0 = r16
            G.T0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            java.lang.Object r1 = r0.k(r1)
            android.content.Context r1 = (android.content.Context) r1
            G.z r3 = n.b0.f5014a
            java.lang.Object r3 = r0.k(r3)
            n.a0 r3 = (n.a0) r3
            r4 = 0
            if (r3 == 0) goto L3e
            r5 = 1586021609(0x5e88c4e9, float:4.927629E18)
            r0.U(r5)
            boolean r5 = r0.f(r1)
            boolean r6 = r0.f(r3)
            r5 = r5 | r6
            java.lang.Object r6 = r16.K()
            if (r5 != 0) goto L2f
            G.W r5 = G.C0105l.f1474a
            if (r6 != r5) goto L37
        L2f:
            n.m r6 = new n.m
            r6.<init>(r1, r3)
            r0.e0(r6)
        L37:
            n.m r6 = (n.C0493m) r6
            r0.p(r4)
            r3 = r6
            goto L4a
        L3e:
            r1 = 1586120933(0x5e8a48e5, float:4.982233E18)
            r0.U(r1)
            r0.p(r4)
            n.Z r1 = n.Z.f5004f
            r3 = r1
        L4a:
            p.N r1 = p.EnumC0631N.f5646d
            if (r2 != r1) goto L52
            S.q r4 = n.AbstractC0500u.f5123c
        L50:
            r5 = r9
            goto L55
        L52:
            S.q r4 = n.AbstractC0500u.f5122b
            goto L50
        L55:
            S.q r4 = r9.i(r4)
            S.q r5 = r3.a()
            S.q r4 = r4.i(r5)
            G.T0 r5 = r0.AbstractC0833m0.f6837l
            java.lang.Object r0 = r0.k(r5)
            L0.k r0 = (L0.k) r0
            r5 = r13 ^ 1
            L0.k r6 = L0.k.f1918e
            if (r0 != r6) goto L72
            if (r2 == r1) goto L72
            r5 = r13
        L72:
            r8 = 0
            r0 = r4
            r1 = r10
            r2 = r11
            r4 = r12
            r6 = r14
            r7 = r15
            S.q r0 = androidx.compose.foundation.gestures.a.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public abstract void B(b.I r1, b.I r2, android.view.Window r3, android.view.View r4, boolean r5, boolean r6);

    public void i(android.view.Window r1) {
            r0 = this;
            return
    }

    public void y(boolean r1) {
            r0 = this;
            return
    }

    public abstract void z(boolean r1);
}
