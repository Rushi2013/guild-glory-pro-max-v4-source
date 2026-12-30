package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j0 extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f162e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f163f;

    public /* synthetic */ j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f162e = r1
            r0.f163f = r2
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
            r12 = this;
            s1.u r0 = s1.u.f7170d
            r1 = 1
            G.W r2 = G.C0105l.f1474a
            r3 = 0
            java.lang.Object r4 = r12.f163f
            int r5 = r12.f162e
            switch(r5) {
                case 0: goto L1a9;
                case 1: goto L18b;
                case 2: goto L177;
                case 3: goto L14c;
                case 4: goto L100;
                default: goto Ld;
            }
        Ld:
            S.q r13 = (S.q) r13
            G.p r14 = (G.C0113p) r14
            java.lang.Number r15 = (java.lang.Number) r15
            r15.intValue()
            r13 = 1582736677(0x5e56a525, float:3.8667023E18)
            r14.U(r13)
            G.T0 r13 = r0.AbstractC0833m0.f6831f
            java.lang.Object r13 = r14.k(r13)
            L0.b r13 = (L0.b) r13
            G.T0 r15 = r0.AbstractC0833m0.f6834i
            java.lang.Object r15 = r14.k(r15)
            E0.e r15 = (E0.e) r15
            G.T0 r0 = r0.AbstractC0833m0.f6837l
            java.lang.Object r0 = r14.k(r0)
            L0.k r0 = (L0.k) r0
            z0.G r4 = (z0.C1003G) r4
            boolean r5 = r14.f(r4)
            boolean r6 = r14.f(r0)
            r5 = r5 | r6
            java.lang.Object r6 = r14.K()
            if (r5 != 0) goto L47
            if (r6 != r2) goto L4e
        L47:
            z0.G r6 = Y.h.E(r4, r0)
            r14.e0(r6)
        L4e:
            z0.G r6 = (z0.C1003G) r6
            boolean r5 = r14.f(r15)
            boolean r7 = r14.f(r6)
            r5 = r5 | r7
            java.lang.Object r7 = r14.K()
            if (r5 != 0) goto L61
            if (r7 != r2) goto L83
        L61:
            z0.z r5 = r6.f8109a
            E0.r r7 = r5.f8258f
            E0.l r8 = r5.f8255c
            if (r8 != 0) goto L6b
            E0.l r8 = E0.l.f990f
        L6b:
            E0.j r9 = r5.f8256d
            if (r9 == 0) goto L72
            int r9 = r9.f987a
            goto L73
        L72:
            r9 = r3
        L73:
            E0.k r5 = r5.f8257e
            if (r5 == 0) goto L79
            int r1 = r5.f988a
        L79:
            r5 = r15
            E0.f r5 = (E0.f) r5
            E0.t r7 = r5.b(r7, r8, r9, r1)
            r14.e0(r7)
        L83:
            G.S0 r7 = (G.S0) r7
            java.lang.Object r1 = r14.K()
            if (r1 != r2) goto La7
            w.o0 r1 = new w.o0
            java.lang.Object r5 = r7.getValue()
            r1.<init>()
            r1.f7618a = r0
            r1.f7619b = r13
            r1.f7620c = r15
            r1.f7621d = r4
            r1.f7622e = r5
            long r4 = w.c0.b(r4, r13, r15)
            r1.f7623f = r4
            r14.e0(r1)
        La7:
            w.o0 r1 = (w.o0) r1
            java.lang.Object r4 = r7.getValue()
            L0.k r5 = r1.f7618a
            if (r0 != r5) goto Ld1
            L0.b r5 = r1.f7619b
            boolean r5 = D1.i.a(r13, r5)
            if (r5 == 0) goto Ld1
            E0.e r5 = r1.f7620c
            boolean r5 = D1.i.a(r15, r5)
            if (r5 == 0) goto Ld1
            z0.G r5 = r1.f7621d
            boolean r5 = D1.i.a(r6, r5)
            if (r5 == 0) goto Ld1
            java.lang.Object r5 = r1.f7622e
            boolean r5 = D1.i.a(r4, r5)
            if (r5 != 0) goto Le1
        Ld1:
            r1.f7618a = r0
            r1.f7619b = r13
            r1.f7620c = r15
            r1.f7621d = r6
            r1.f7622e = r4
            long r4 = w.c0.b(r6, r13, r15)
            r1.f7623f = r4
        Le1:
            boolean r13 = r14.h(r1)
            java.lang.Object r15 = r14.K()
            if (r13 != 0) goto Led
            if (r15 != r2) goto Lf6
        Led:
            A.j0 r15 = new A.j0
            r13 = 4
            r15.<init>(r13, r1)
            r14.e0(r15)
        Lf6:
            kotlin.jvm.functions.Function3 r15 = (kotlin.jvm.functions.Function3) r15
            S.q r13 = androidx.compose.ui.layout.a.a(r15)
            r14.p(r3)
            return r13
        L100:
            o0.G r13 = (o0.InterfaceC0531G) r13
            o0.D r14 = (o0.InterfaceC0528D) r14
            L0.a r15 = (L0.a) r15
            long r5 = r15.f1901a
            w.o0 r4 = (w.o0) r4
            long r1 = r4.f7623f
            r15 = 32
            long r3 = r1 >> r15
            int r15 = (int) r3
            int r3 = L0.a.j(r5)
            int r4 = L0.a.h(r5)
            int r7 = a.AbstractC0220a.u(r15, r3, r4)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r15 = (int) r1
            int r1 = L0.a.i(r5)
            int r2 = L0.a.g(r5)
            int r9 = a.AbstractC0220a.u(r15, r1, r2)
            r10 = 0
            r11 = 10
            r8 = 0
            long r1 = L0.a.a(r5, r7, r8, r9, r10, r11)
            o0.M r14 = r14.a(r1)
            int r15 = r14.f5239d
            int r1 = r14.f5240e
            O0.n r2 = new O0.n
            r3 = 9
            r2.<init>(r14, r3)
            o0.F r13 = r13.s(r15, r1, r0, r2)
            return r13
        L14c:
            S.q r13 = (S.q) r13
            G.p r14 = (G.C0113p) r14
            java.lang.Number r15 = (java.lang.Number) r15
            r15.intValue()
            r13 = -1608161351(0xffffffffa02567b9, float:-1.4010363E-19)
            r14.U(r13)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            boolean r13 = r14.f(r4)
            java.lang.Object r15 = r14.K()
            if (r13 != 0) goto L169
            if (r15 != r2) goto L171
        L169:
            r.v r15 = new r.v
            r15.<init>(r4)
            r14.e0(r15)
        L171:
            r.v r15 = (r.C0805v) r15
            r14.p(r3)
            return r15
        L177:
            k0.s r13 = (k0.s) r13
            k0.s r14 = (k0.s) r14
            Y.c r15 = (Y.c) r15
            long r0 = r15.f3093a
            long r13 = r14.f4461c
            A.C r4 = (A.C) r4
            w.Z r15 = r4.f13f
            r15.c(r13)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L18b:
            o0.G r13 = (o0.InterfaceC0531G) r13
            o0.D r14 = (o0.InterfaceC0528D) r14
            L0.a r15 = (L0.a) r15
            long r1 = r15.f1901a
            o0.M r14 = r14.a(r1)
            int r15 = r14.f5239d
            int r1 = r14.f5240e
            A.y r2 = new A.y
            l.t r4 = (l.t) r4
            r3 = 12
            r2.<init>(r14, r3, r4)
            o0.F r13 = r13.s(r15, r1, r0, r2)
            return r13
        L1a9:
            S.q r13 = (S.q) r13
            G.p r14 = (G.C0113p) r14
            java.lang.Number r15 = (java.lang.Number) r15
            r15.intValue()
            r15 = 1980580247(0x760d4197, float:7.162541E32)
            r14.U(r15)
            G.T0 r15 = r0.AbstractC0833m0.f6831f
            java.lang.Object r15 = r14.k(r15)
            L0.b r15 = (L0.b) r15
            java.lang.Object r0 = r14.K()
            if (r0 != r2) goto L1d6
            L0.j r0 = new L0.j
            r5 = 0
            r0.<init>(r5)
            G.W r5 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r5)
            r14.e0(r0)
        L1d6:
            G.c0 r0 = (G.InterfaceC0088c0) r0
            A.b0 r4 = (A.b0) r4
            boolean r5 = r14.h(r4)
            java.lang.Object r6 = r14.K()
            if (r5 != 0) goto L1e6
            if (r6 != r2) goto L1ee
        L1e6:
            A.g0 r6 = new A.g0
            r6.<init>(r4, r3, r0)
            r14.e0(r6)
        L1ee:
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            boolean r4 = r14.f(r15)
            java.lang.Object r5 = r14.K()
            if (r4 != 0) goto L1fc
            if (r5 != r2) goto L204
        L1fc:
            A.i0 r5 = new A.i0
            r5.<init>(r15, r0, r1)
            r14.e0(r5)
        L204:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            m.l r15 = A.O.f48a
            A.J r15 = new A.J
            r15.<init>(r6, r3, r5)
            r0.n r0 = r0.C0834n.f6859k
            S.q r13 = S.a.b(r13, r0, r15)
            r14.p(r3)
            return r13
    }
}
