package D;
/* renamed from: D.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0050c extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f643e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f644f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f645g;

    public /* synthetic */ C0050c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f643e = r2
            r0.f644f = r1
            r0.f645g = r3
            r1 = 2
            r0.<init>(r1)
            return
    }

    public /* synthetic */ C0050c(java.lang.Object r1, kotlin.jvm.functions.Function2 r2, int r3) {
            r0 = this;
            r0.f643e = r3
            r0.f645g = r1
            r0.f644f = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            int r0 = r9.f643e
            switch(r0) {
                case 0: goto L343;
                case 1: goto L282;
                case 2: goto L1be;
                case 3: goto L121;
                case 4: goto L101;
                case 5: goto L77;
                case 6: goto L58;
                default: goto L5;
            }
        L5:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L1d
            boolean r11 = r10.B()
            if (r11 != 0) goto L19
            goto L1d
        L19:
            r10.P()
            goto L55
        L1d:
            r11 = -796080049(0xffffffffd08cc84f, float:-1.8895501E10)
            r10.U(r11)
            r11 = 0
            java.lang.Object[] r1 = new java.lang.Object[r11]
            y.s r2 = P.i.f2454d
            P.j r3 = P.j.f2458f
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 4
            r4 = r10
            java.lang.Object r0 = i0.c.G(r1, r2, r3, r4, r5, r6)
            P.i r0 = (P.i) r0
            G.T0 r1 = P.m.f2464a
            java.lang.Object r1 = r10.k(r1)
            P.k r1 = (P.k) r1
            r0.f2457c = r1
            r10.p(r11)
            java.lang.Object r1 = r9.f644f
            t.I r1 = (t.I) r1
            G.j0 r2 = r1.f7209b
            r2.setValue(r0)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object r0 = r9.f645g
            O.o r0 = (O.o) r0
            r0.invoke(r1, r10, r11)
        L55:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L58:
            o0.W r10 = (o0.InterfaceC0546W) r10
            L0.a r11 = (L0.a) r11
            long r0 = r11.f1901a
            t.u r11 = new t.u
            java.lang.Object r2 = r9.f645g
            t.r r2 = (t.r) r2
            r11.<init>(r2, r10)
            L0.a r10 = new L0.a
            r10.<init>(r0)
            java.lang.Object r0 = r9.f644f
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r10 = r0.invoke(r11, r10)
            o0.F r10 = (o0.InterfaceC0530F) r10
            return r10
        L77:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L90
            boolean r11 = r10.B()
            if (r11 != 0) goto L8b
            goto L90
        L8b:
            r10.P()
            goto Lfe
        L90:
            java.lang.Object r11 = r9.f644f
            t.r r11 = (t.r) r11
            C.v r0 = r11.f7267b
            java.lang.Object r0 = r0.invoke()
            s.h r0 = (s.C0880h) r0
            java.lang.Object r1 = r9.f645g
            r6 = r1
            t.q r6 = (t.q) r6
            int r1 = r6.f7263c
            int r2 = r0.c()
            java.lang.Object r7 = r6.f7261a
            r3 = -1
            if (r1 >= r2) goto Lb9
            java.lang.Object r2 = r0.d(r1)
            boolean r2 = r2.equals(r7)
            if (r2 != 0) goto Lb7
            goto Lb9
        Lb7:
            r2 = r1
            goto Lc4
        Lb9:
            A.l r1 = r0.f7049d
            int r1 = r1.b(r7)
            if (r1 == r3) goto Lb7
            r6.f7263c = r1
            goto Lb7
        Lc4:
            r8 = 0
            if (r2 == r3) goto Ld9
            r1 = -660479623(0xffffffffd8a1e179, float:-1.4239182E15)
            r10.U(r1)
            P.c r1 = r11.f7266a
            r5 = 0
            r3 = r7
            r4 = r10
            Y.d.J(r0, r1, r2, r3, r4, r5)
            r10.p(r8)
            goto Le2
        Ld9:
            r11 = -660272047(0xffffffffd8a50c51, float:-1.4517785E15)
            r10.U(r11)
            r10.p(r8)
        Le2:
            boolean r11 = r10.h(r6)
            java.lang.Object r0 = r10.K()
            if (r11 != 0) goto Lf0
            G.W r11 = G.C0105l.f1474a
            if (r0 != r11) goto Lf9
        Lf0:
            r0.x0 r0 = new r0.x0
            r11 = 5
            r0.<init>(r11, r6)
            r10.e0(r0)
        Lf9:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            G.C0089d.d(r7, r0, r10)
        Lfe:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L101:
            k0.s r10 = (k0.s) r10
            Y.c r11 = (Y.c) r11
            long r0 = r11.f3093a
            java.lang.Object r11 = r9.f644f
            l0.c r11 = (l0.C0446c) r11
            Y.h.g(r11, r10)
            java.lang.Object r10 = r9.f645g
            p.l0 r10 = (p.C0656l0) r10
            O1.b r10 = r10.f5818w
            if (r10 == 0) goto L11e
            p.s r11 = new p.s
            r11.<init>(r0)
            r10.m(r11)
        L11e:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L121:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L13a
            boolean r11 = r10.B()
            if (r11 != 0) goto L135
            goto L13a
        L135:
            r10.P()
            goto L1b4
        L13a:
            java.lang.Object r11 = r9.f645g
            o0.s r11 = (o0.C0567s) r11
            G.j0 r11 = r11.f5289f
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r0 = r11.booleanValue()
            r10.X(r11)
            boolean r11 = r10.g(r0)
            r1 = -869707859(0xffffffffcc294fad, float:-4.4383924E7)
            r10.U(r1)
            r1 = 0
            if (r0 == 0) goto L166
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r9.f644f
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r0.invoke(r10, r11)
            goto L19d
        L166:
            int r0 = r10.f1521k
            if (r0 != 0) goto L16c
            r0 = 1
            goto L16d
        L16c:
            r0 = r1
        L16d:
            if (r0 == 0) goto L1b7
            boolean r0 = r10.f1509O
            if (r0 != 0) goto L19d
            if (r11 != 0) goto L179
            r10.O()
            goto L19d
        L179:
            G.E0 r11 = r10.f1500F
            int r0 = r11.f1322g
            int r11 = r11.f1323h
            H.b r2 = r10.f1506L
            r2.getClass()
            r2.d(r1)
            H.a r2 = r2.f1674b
            r2.getClass()
            H.f r3 = H.f.f1689c
            H.D r2 = r2.f1672i
            r2.V(r3)
            java.util.ArrayList r2 = r10.f1528r
            G.C0089d.q(r2, r0, r11)
            G.E0 r11 = r10.f1500F
            r11.m()
        L19d:
            r10.p(r1)
            boolean r11 = r10.f1534x
            if (r11 == 0) goto L1b1
            G.E0 r11 = r10.f1500F
            int r11 = r11.f1324i
            int r0 = r10.f1535y
            if (r11 != r0) goto L1b1
            r11 = -1
            r10.f1535y = r11
            r10.f1534x = r1
        L1b1:
            r10.p(r1)
        L1b4:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L1b7:
            java.lang.String r10 = "No nodes can be emitted before calling dactivateToEndGroup"
            G.C0089d.u(r10)
            r10 = 0
            throw r10
        L1be:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L1d7
            boolean r11 = r10.B()
            if (r11 != 0) goto L1d2
            goto L1d7
        L1d2:
            r10.P()
            goto L27f
        L1d7:
            S.n r11 = S.n.f2860a
            O0.d r0 = O0.C0163d.f2314i
            S.q r11 = x0.j.a(r11, r0)
            java.lang.Object r0 = r9.f644f
            O0.B r0 = (O0.B) r0
            boolean r1 = r10.h(r0)
            java.lang.Object r2 = r10.K()
            if (r1 != 0) goto L1f1
            G.W r1 = G.C0105l.f1474a
            if (r2 != r1) goto L1fa
        L1f1:
            O0.k r2 = new O0.k
            r1 = 1
            r2.<init>(r0, r1)
            r10.e0(r2)
        L1fa:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            S.q r3 = androidx.compose.ui.layout.a.c(r11, r2)
            boolean r11 = r0.getCanCalculatePosition()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r11 == 0) goto L20a
            r4 = r0
            goto L20c
        L20a:
            r11 = 0
            r4 = r11
        L20c:
            int r11 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r11 != 0) goto L211
            goto L21b
        L211:
            r6 = 0
            r7 = 1
            r5 = 0
            r8 = 126971(0x1effb, float:1.77924E-40)
            S.q r3 = androidx.compose.ui.graphics.a.b(r3, r4, r5, r6, r7, r8)
        L21b:
            D.q r11 = new D.q
            java.lang.Object r0 = r9.f645g
            G.c0 r0 = (G.InterfaceC0088c0) r0
            r1 = 3
            r11.<init>(r0, r1)
            r0 = 606497925(0x24266c85, float:3.6087432E-17)
            O.o r11 = O.t.b(r0, r11, r10)
            O0.f r0 = O0.C0165f.f2323c
            int r1 = r10.f1510P
            G.n0 r2 = r10.m()
            S.q r3 = S.a.d(r10, r3)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r10.Y()
            boolean r5 = r10.f1509O
            if (r5 == 0) goto L24a
            r10.l(r4)
            goto L24d
        L24a:
            r10.h0()
        L24d:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r10, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r10, r2, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r2 = r10.f1509O
            if (r2 != 0) goto L26b
            java.lang.Object r2 = r10.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r2 = D1.i.a(r2, r4)
            if (r2 != 0) goto L26e
        L26b:
            A.AbstractC0016m.k(r1, r10, r1, r0)
        L26e:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r10, r3, r0)
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r10, r0)
            r11 = 1
            r10.p(r11)
        L27f:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L282:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L29b
            boolean r11 = r10.B()
            if (r11 != 0) goto L296
            goto L29b
        L296:
            r10.P()
            goto L340
        L29b:
            G.z r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3578a
            r10.k(r11)
            G.T0 r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            java.lang.Object r11 = r10.k(r11)
            android.content.Context r11 = (android.content.Context) r11
            android.content.res.Resources r11 = r11.getResources()
            r0 = 2131361844(0x7f0a0034, float:1.8343452E38)
            java.lang.String r11 = r11.getString(r0)
            float r0 = D.AbstractC0064n.f765a
            float r1 = D.AbstractC0064n.f766b
            java.lang.Object r2 = r9.f644f
            S.q r2 = (S.q) r2
            r3 = 10
            r4 = 0
            S.q r0 = androidx.compose.foundation.layout.b.r(r2, r0, r4, r1, r3)
            S.n r1 = S.n.f2860a
            boolean r2 = r10.f(r11)
            java.lang.Object r3 = r10.K()
            if (r2 != 0) goto L2d2
            G.W r2 = G.C0105l.f1474a
            if (r3 != r2) goto L2db
        L2d2:
            D.l r3 = new D.l
            r2 = 0
            r3.<init>(r11, r2)
            r10.e0(r3)
        L2db:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            S.q r11 = x0.j.a(r1, r3)
            S.q r11 = r0.i(r11)
            S.i r0 = S.b.f2833d
            r1 = 1
            o0.E r0 = r.AbstractC0798n.e(r0, r1)
            int r2 = r10.f1510P
            G.n0 r3 = r10.m()
            S.q r11 = S.a.d(r10, r11)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r10.Y()
            boolean r5 = r10.f1509O
            if (r5 == 0) goto L308
            r10.l(r4)
            goto L30b
        L308:
            r10.h0()
        L30b:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r10, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r10, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r10.f1509O
            if (r3 != 0) goto L329
            java.lang.Object r3 = r10.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L32c
        L329:
            A.AbstractC0016m.k(r2, r10, r2, r0)
        L32c:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r10, r11, r0)
            r11 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object r0 = r9.f645g
            O.o r0 = (O.o) r0
            r0.invoke(r10, r11)
            r10.p(r1)
        L340:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L343:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L35c
            boolean r11 = r10.B()
            if (r11 != 0) goto L357
            goto L35c
        L357:
            r10.P()
            goto L3d3
        L35c:
            S.n r11 = S.n.f2860a
            r.H r0 = D.AbstractC0064n.f771g
            S.q r11 = androidx.compose.foundation.layout.b.h(r11, r0)
            java.lang.Object r0 = r9.f644f
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            if (r0 != 0) goto L36d
            S.g r0 = S.b.f2845p
            goto L36f
        L36d:
            S.g r0 = S.b.f2846q
        L36f:
            androidx.compose.foundation.layout.HorizontalAlignElement r1 = new androidx.compose.foundation.layout.HorizontalAlignElement
            r1.<init>(r0)
            S.q r11 = r11.i(r1)
            S.i r0 = S.b.f2833d
            r1 = 0
            o0.E r0 = r.AbstractC0798n.e(r0, r1)
            int r2 = r10.f1510P
            G.n0 r3 = r10.m()
            S.q r11 = S.a.d(r10, r11)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r10.Y()
            boolean r5 = r10.f1509O
            if (r5 == 0) goto L39b
            r10.l(r4)
            goto L39e
        L39b:
            r10.h0()
        L39e:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r10, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r10, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r10.f1509O
            if (r3 != 0) goto L3bc
            java.lang.Object r3 = r10.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L3bf
        L3bc:
            A.AbstractC0016m.k(r2, r10, r2, r0)
        L3bf:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r10, r11, r0)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r9.f645g
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r0.invoke(r10, r11)
            r11 = 1
            r10.p(r11)
        L3d3:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
