package l;
/* renamed from: l.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0430d extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4560e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4561f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4562g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4563h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4564i;

    public /* synthetic */ C0430d(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f4560e = r5
            r0.f4561f = r1
            r0.f4562g = r2
            r0.f4563h = r3
            r0.f4564i = r4
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
            r9 = this;
            int r0 = r9.f4560e
            switch(r0) {
                case 0: goto Ldb;
                default: goto L5;
            }
        L5:
            S.q r10 = (S.q) r10
            G.p r11 = (G.C0113p) r11
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            r12 = -84507373(0xfffffffffaf68513, float:-6.4000205E35)
            r11.U(r12)
            java.lang.Object r12 = r11.K()
            G.W r0 = G.C0105l.f1474a
            if (r12 != r0) goto L24
            y.m r12 = new y.m
            r12.<init>()
            r11.e0(r12)
        L24:
            r2 = r12
            y.m r2 = (y.m) r2
            java.lang.Object r12 = r9.f4561f
            Z.J r12 = (Z.J) r12
            boolean r1 = r12 instanceof Z.Q
            r8 = 0
            if (r1 == 0) goto L3d
            r1 = r12
            Z.Q r1 = (Z.Q) r1
            long r3 = r1.f3250e
            r5 = 16
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L3d
            r1 = r8
            goto L3e
        L3d:
            r1 = 1
        L3e:
            G.T0 r3 = r0.AbstractC0833m0.f6843r
            java.lang.Object r3 = r11.k(r3)
            r0.c1 r3 = (r0.c1) r3
            r0.d1 r3 = (r0.d1) r3
            boolean r3 = r3.a()
            if (r3 == 0) goto Lcc
            java.lang.Object r3 = r9.f4562g
            r5 = r3
            w.Q r5 = (w.Q) r5
            boolean r3 = r5.b()
            if (r3 == 0) goto Lcc
            java.lang.Object r3 = r9.f4563h
            r4 = r3
            F0.y r4 = (F0.y) r4
            long r6 = r4.f1290b
            boolean r3 = z0.C1002F.b(r6)
            if (r3 == 0) goto Lcc
            if (r1 == 0) goto Lcc
            r1 = 808320157(0x302dfc9d, float:6.329602E-10)
            r11.U(r1)
            z0.F r1 = new z0.F
            r1.<init>(r6)
            boolean r3 = r11.h(r2)
            java.lang.Object r6 = r11.K()
            if (r3 != 0) goto L7f
            if (r6 != r0) goto L88
        L7f:
            w.a0 r6 = new w.a0
            r3 = 0
            r6.<init>(r2, r3)
            r11.e0(r6)
        L88:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            z0.f r3 = r4.f1289a
            G.C0089d.f(r3, r1, r6, r11)
            boolean r1 = r11.h(r2)
            java.lang.Object r3 = r9.f4564i
            D.N r3 = (D.N) r3
            boolean r6 = r11.h(r3)
            r1 = r1 | r6
            boolean r6 = r11.f(r4)
            r1 = r1 | r6
            boolean r6 = r11.h(r5)
            r1 = r1 | r6
            boolean r12 = r11.f(r12)
            r12 = r12 | r1
            java.lang.Object r1 = r11.K()
            if (r12 != 0) goto Lb3
            if (r1 != r0) goto Lc2
        Lb3:
            O0.g r12 = new O0.g
            java.lang.Object r0 = r9.f4561f
            r6 = r0
            Z.J r6 = (Z.J) r6
            r7 = 2
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r11.e0(r12)
        Lc2:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            S.q r10 = androidx.compose.ui.draw.a.c(r10, r1)
            r11.p(r8)
            goto Ld7
        Lcc:
            r10 = 809534830(0x3040856e, float:7.003881E-10)
            r11.U(r10)
            r11.p(r8)
            S.n r10 = S.n.f2860a
        Ld7:
            r11.p(r8)
            return r10
        Ldb:
            l.q r10 = (l.InterfaceC0443q) r10
            G.p r11 = (G.C0113p) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            r0 = r12 & 6
            if (r0 != 0) goto Lfc
            r0 = r12 & 8
            if (r0 != 0) goto Lf2
            boolean r0 = r11.f(r10)
            goto Lf6
        Lf2:
            boolean r0 = r11.h(r10)
        Lf6:
            if (r0 == 0) goto Lfa
            r0 = 4
            goto Lfb
        Lfa:
            r0 = 2
        Lfb:
            r12 = r12 | r0
        Lfc:
            r12 = r12 & 19
            r0 = 18
            if (r12 != r0) goto L10d
            boolean r12 = r11.B()
            if (r12 != 0) goto L109
            goto L10d
        L109:
            r11.P()
            goto L167
        L10d:
            java.lang.Object r12 = r9.f4561f
            Q.s r12 = (Q.s) r12
            boolean r0 = r11.f(r12)
            java.lang.Object r1 = r9.f4562g
            boolean r2 = r11.h(r1)
            r0 = r0 | r2
            java.lang.Object r2 = r9.f4563h
            l.m r2 = (l.C0439m) r2
            boolean r3 = r11.h(r2)
            r0 = r0 | r3
            java.lang.Object r3 = r11.K()
            G.W r4 = G.C0105l.f1474a
            if (r0 != 0) goto L12f
            if (r3 != r4) goto L138
        L12f:
            P.h r3 = new P.h
            r0 = 5
            r3.<init>(r12, r1, r2, r0)
            r11.e0(r3)
        L138:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            G.C0089d.d(r10, r3, r11)
            j.z r12 = r2.f4587d
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"
            D1.i.c(r10, r0)
            l.r r10 = (l.r) r10
            G.j0 r10 = r10.f4596a
            r12.i(r1, r10)
            java.lang.Object r10 = r11.K()
            if (r10 != r4) goto L159
            l.i r10 = new l.i
            r10.<init>()
            r11.e0(r10)
        L159:
            l.i r10 = (l.C0435i) r10
            r12 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object r0 = r9.f4564i
            O.o r0 = (O.o) r0
            r0.invoke(r10, r1, r11, r12)
        L167:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
