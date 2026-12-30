package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class J extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f33e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35g;

    public /* synthetic */ J(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f33e = r2
            r0.f34f = r1
            r0.f35g = r3
            r1 = 3
            r0.<init>(r1)
            return
    }

    public J(kotlin.jvm.functions.Function1 r2, q.C0735i r3) {
            r1 = this;
            r0 = 5
            r1.f33e = r0
            r1.f35g = r2
            r1.f34f = r3
            r2 = 3
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
            r7 = this;
            int r0 = r7.f33e
            switch(r0) {
                case 0: goto L1d5;
                case 1: goto L16f;
                case 2: goto L137;
                case 3: goto Lf3;
                case 4: goto L99;
                default: goto L5;
            }
        L5:
            S.q r8 = (S.q) r8
            G.p r9 = (G.C0113p) r9
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            r8 = -102778667(0xfffffffff9dfb8d5, float:-1.4520388E35)
            r9.U(r8)
            java.lang.Object r8 = r9.K()
            G.W r10 = G.C0105l.f1474a
            if (r8 != r10) goto L29
            R1.d r8 = G.C0089d.x(r9)
            G.y r0 = new G.y
            r0.<init>(r8)
            r9.e0(r0)
            r8 = r0
        L29:
            G.y r8 = (G.C0129y) r8
            R1.d r1 = r8.f1614d
            java.lang.Object r8 = r9.K()
            if (r8 != r10) goto L3d
            G.W r8 = G.W.f1429i
            r0 = 0
            G.j0 r8 = G.C0089d.J(r0, r8)
            r9.e0(r8)
        L3d:
            r2 = r8
            G.c0 r2 = (G.InterfaceC0088c0) r2
            java.lang.Object r8 = r7.f35g
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            G.c0 r4 = G.C0089d.M(r8, r9)
            java.lang.Object r8 = r7.f34f
            q.i r8 = (q.C0735i) r8
            boolean r0 = r9.f(r8)
            java.lang.Object r3 = r9.K()
            if (r0 != 0) goto L58
            if (r3 != r10) goto L61
        L58:
            r0.c0 r3 = new r0.c0
            r0 = 6
            r3.<init>(r2, r0, r8)
            r9.e0(r3)
        L61:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            G.C0089d.d(r8, r3, r9)
            S.n r6 = S.n.f2860a
            boolean r0 = r9.h(r1)
            boolean r3 = r9.f(r8)
            r0 = r0 | r3
            boolean r3 = r9.f(r4)
            r0 = r0 | r3
            java.lang.Object r3 = r9.K()
            if (r0 != 0) goto L7e
            if (r3 != r10) goto L8e
        L7e:
            w.i0 r10 = new w.i0
            r5 = 0
            java.lang.Object r0 = r7.f34f
            r3 = r0
            q.i r3 = (q.C0735i) r3
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r9.e0(r10)
            r3 = r10
        L8e:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            S.q r8 = k0.w.a(r6, r8, r3)
            r10 = 0
            r9.p(r10)
            return r8
        L99:
            k0.s r8 = (k0.s) r8
            k0.s r9 = (k0.s) r9
            Y.c r10 = (Y.c) r10
            long r0 = r10.f3093a
            java.lang.Object r10 = r7.f34f
            p.l0 r10 = (p.C0656l0) r10
            p.e r2 = r10.f5815t
            java.lang.Object r2 = r2.invoke(r8)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Lf0
            boolean r2 = r10.f5820y
            if (r2 != 0) goto Ld7
            O1.b r2 = r10.f5818w
            r3 = 0
            if (r2 != 0) goto Lc6
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4 = 6
            O1.b r2 = O1.i.a(r2, r3, r4)
            r10.f5818w = r2
        Lc6:
            r2 = 1
            r10.f5820y = r2
            M1.w r2 = r10.k0()
            p.K r4 = new p.K
            r5 = 0
            r4.<init>(r10, r5)
            r6 = 3
            M1.AbstractC0157x.p(r2, r5, r3, r4, r6)
        Ld7:
            java.lang.Object r2 = r7.f35g
            l0.c r2 = (l0.C0446c) r2
            Y.h.g(r2, r8)
            long r8 = r9.f4461c
            long r8 = Y.c.g(r8, r0)
            O1.b r10 = r10.f5818w
            if (r10 == 0) goto Lf0
            p.t r0 = new p.t
            r0.<init>(r8)
            r10.m(r0)
        Lf0:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        Lf3:
            r.u r8 = (r.C0804u) r8
            G.p r9 = (G.C0113p) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r8 = r10.intValue()
            r8 = r8 & 17
            r10 = 16
            if (r8 != r10) goto L10e
            boolean r8 = r9.B()
            if (r8 != 0) goto L10a
            goto L10e
        L10a:
            r9.P()
            goto L134
        L10e:
            java.lang.Object r8 = r9.K()
            G.W r10 = G.C0105l.f1474a
            if (r8 != r10) goto L11e
            o.j r8 = new o.j
            r8.<init>()
            r9.e0(r8)
        L11e:
            o.j r8 = (o.C0518j) r8
            Q.s r10 = r8.f5193a
            r10.clear()
            java.lang.Object r10 = r7.f34f
            A.y r10 = (A.C0027y) r10
            r10.invoke(r8)
            r10 = 0
            java.lang.Object r0 = r7.f35g
            o.c r0 = (o.C0511c) r0
            r8.a(r0, r9, r10)
        L134:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L137:
            S.q r8 = (S.q) r8
            G.p r9 = (G.C0113p) r9
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            r8 = -353972293(0xffffffffeae6cfbb, float:-1.3951696E26)
            r9.U(r8)
            java.lang.Object r8 = r7.f34f
            n.J r8 = (n.J) r8
            java.lang.Object r10 = r7.f35g
            q.i r10 = (q.C0735i) r10
            n.K r8 = r8.b(r10, r9)
            boolean r10 = r9.f(r8)
            java.lang.Object r0 = r9.K()
            if (r10 != 0) goto L160
            G.W r10 = G.C0105l.f1474a
            if (r0 != r10) goto L168
        L160:
            n.M r0 = new n.M
            r0.<init>(r8)
            r9.e0(r0)
        L168:
            n.M r0 = (n.M) r0
            r8 = 0
            r9.p(r8)
            return r0
        L16f:
            z0.z r8 = (z0.z) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            C0.b r0 = new C0.b
            E0.r r1 = r8.f8258f
            E0.l r2 = r8.f8255c
            if (r2 != 0) goto L187
            E0.l r2 = E0.l.f990f
        L187:
            E0.j r3 = r8.f8256d
            if (r3 == 0) goto L18e
            int r3 = r3.f987a
            goto L18f
        L18e:
            r3 = 0
        L18f:
            E0.k r8 = r8.f8257e
            if (r8 == 0) goto L196
            int r8 = r8.f988a
            goto L197
        L196:
            r8 = 1
        L197:
            java.lang.Object r4 = r7.f35g
            H0.c r4 = (H0.c) r4
            java.lang.Object r4 = r4.f1716f
            H0.d r4 = (H0.d) r4
            E0.e r5 = r4.f1721e
            E0.f r5 = (E0.f) r5
            E0.t r8 = r5.b(r1, r2, r3, r8)
            boolean r1 = r8 instanceof E0.t
            java.lang.String r2 = "null cannot be cast to non-null type android.graphics.Typeface"
            if (r1 != 0) goto L1be
            F0.n r1 = new F0.n
            F0.n r3 = r4.f1726j
            r1.<init>(r8, r3)
            r4.f1726j = r1
            java.lang.Object r8 = r1.f1268a
            D1.i.c(r8, r2)
            android.graphics.Typeface r8 = (android.graphics.Typeface) r8
            goto L1c5
        L1be:
            java.lang.Object r8 = r8.f1009d
            D1.i.c(r8, r2)
            android.graphics.Typeface r8 = (android.graphics.Typeface) r8
        L1c5:
            r1 = 1
            r0.<init>(r1, r8)
            r8 = 33
            java.lang.Object r1 = r7.f34f
            android.text.Spannable r1 = (android.text.Spannable) r1
            r1.setSpan(r0, r9, r10, r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L1d5:
            S.q r8 = (S.q) r8
            G.p r9 = (G.C0113p) r9
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            r8 = 759876635(0x2d4acc1b, float:1.1527691E-11)
            r9.U(r8)
            java.lang.Object r8 = r9.K()
            G.W r10 = G.C0105l.f1474a
            if (r8 != r10) goto L1f7
            java.lang.Object r8 = r7.f34f
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            G.F r8 = G.C0089d.B(r8)
            r9.e0(r8)
        L1f7:
            G.S0 r8 = (G.S0) r8
            java.lang.Object r0 = r9.K()
            if (r0 != r10) goto L21f
            m.d r0 = new m.d
            java.lang.Object r1 = r8.getValue()
            Y.c r1 = (Y.c) r1
            long r1 = r1.f3093a
            Y.c r3 = new Y.c
            r3.<init>(r1)
            Y.c r1 = new Y.c
            long r4 = A.O.f50c
            r1.<init>(r4)
            y.s r2 = A.O.f49b
            r4 = 8
            r0.<init>(r3, r2, r1, r4)
            r9.e0(r0)
        L21f:
            m.d r0 = (m.C0454d) r0
            r1.m r1 = r1.C0871m.f7018a
            boolean r2 = r9.h(r0)
            java.lang.Object r3 = r9.K()
            if (r2 != 0) goto L22f
            if (r3 != r10) goto L238
        L22f:
            A.N r3 = new A.N
            r2 = 0
            r3.<init>(r8, r0, r2)
            r9.e0(r3)
        L238:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            G.C0089d.e(r9, r1, r3)
            m.j r8 = r0.f4781c
            boolean r0 = r9.f(r8)
            java.lang.Object r1 = r9.K()
            if (r0 != 0) goto L24b
            if (r1 != r10) goto L254
        L24b:
            A.I r1 = new A.I
            r10 = 0
            r1.<init>(r8, r10)
            r9.e0(r1)
        L254:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r8 = r7.f35g
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r8 = r8.invoke(r1)
            S.q r8 = (S.q) r8
            r10 = 0
            r9.p(r10)
            return r8
    }
}
