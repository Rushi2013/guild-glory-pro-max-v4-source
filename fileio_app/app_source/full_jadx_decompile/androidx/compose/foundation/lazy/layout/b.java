package androidx.compose.foundation.lazy.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ t.C0893A f3494e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ S.q f3495f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f3496g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f3497h;

    public b(t.C0893A r1, S.q r2, kotlin.jvm.functions.Function2 r3, G.InterfaceC0088c0 r4) {
            r0 = this;
            r0.f3494e = r1
            r0.f3495f = r2
            r0.f3496g = r3
            r0.f3497h = r4
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) {
            r11 = this;
            P.c r12 = (P.c) r12
            G.p r13 = (G.C0113p) r13
            java.lang.Number r14 = (java.lang.Number) r14
            r14.intValue()
            java.lang.Object r14 = r13.K()
            G.W r0 = G.C0105l.f1474a
            if (r14 != r0) goto L21
            t.r r14 = new t.r
            C.v r1 = new C.v
            G.c0 r2 = r11.f3497h
            r3 = 2
            r1.<init>(r2, r3)
            r14.<init>(r12, r1)
            r13.e0(r14)
        L21:
            t.r r14 = (t.r) r14
            java.lang.Object r12 = r13.K()
            if (r12 != r0) goto L36
            o0.V r12 = new o0.V
            y.s r1 = new y.s
            r1.<init>(r14)
            r12.<init>(r1)
            r13.e0(r12)
        L36:
            o0.V r12 = (o0.C0545V) r12
            r7 = 0
            t.A r8 = r11.f3494e
            if (r8 == 0) goto Lda
            r1 = 205264983(0xc3c1857, float:1.4490318E-31)
            r13.U(r1)
            r1 = 6622915(0x650ec3, float:9.28068E-39)
            r13.U(r1)
            t.g r1 = t.M.f7223a
            if (r1 == 0) goto L58
            r2 = 1213893039(0x485a89af, float:223782.73)
            r13.U(r2)
            r13.p(r7)
            r5 = r1
            goto L80
        L58:
            r1 = 1213931944(0x485b21a8, float:224390.62)
            r13.U(r1)
            G.T0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            java.lang.Object r1 = r13.k(r1)
            android.view.View r1 = (android.view.View) r1
            boolean r2 = r13.f(r1)
            java.lang.Object r3 = r13.K()
            if (r2 != 0) goto L72
            if (r3 != r0) goto L7a
        L72:
            t.b r3 = new t.b
            r3.<init>(r1)
            r13.e0(r3)
        L7a:
            t.b r3 = (t.RunnableC0900b) r3
            r13.p(r7)
            r5 = r3
        L80:
            r13.p(r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r8, r14, r12, r5}
            boolean r1 = r13.f(r8)
            boolean r2 = r13.h(r14)
            r1 = r1 | r2
            boolean r2 = r13.h(r12)
            r1 = r1 | r2
            boolean r2 = r13.h(r5)
            r1 = r1 | r2
            java.lang.Object r2 = r13.K()
            if (r1 != 0) goto La2
            if (r2 != r0) goto Lb0
        La2:
            m.a r10 = new m.a
            r6 = 3
            r1 = r10
            r2 = r8
            r3 = r14
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r13.e0(r10)
            r2 = r10
        Lb0:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1 = 4
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r9, r1)
            int r3 = r1.length
            r4 = r7
            r5 = r4
        Lba:
            if (r4 >= r3) goto Lc6
            r6 = r1[r4]
            boolean r6 = r13.f(r6)
            r5 = r5 | r6
            int r4 = r4 + 1
            goto Lba
        Lc6:
            java.lang.Object r1 = r13.K()
            if (r5 != 0) goto Lce
            if (r1 != r0) goto Ld6
        Lce:
            G.G r1 = new G.G
            r1.<init>(r2)
            r13.e0(r1)
        Ld6:
            r13.p(r7)
            goto Le3
        Lda:
            r1 = 205858881(0xc452841, float:1.5188441E-31)
            r13.U(r1)
            r13.p(r7)
        Le3:
            int r1 = t.AbstractC0894B.f7189b
            S.q r1 = r11.f3495f
            if (r8 == 0) goto Lf6
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r2 = new androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement
            r2.<init>(r8)
            S.q r2 = r1.i(r2)
            if (r2 != 0) goto Lf5
            goto Lf6
        Lf5:
            r1 = r2
        Lf6:
            boolean r2 = r13.f(r14)
            kotlin.jvm.functions.Function2 r3 = r11.f3496g
            boolean r4 = r13.f(r3)
            r2 = r2 | r4
            java.lang.Object r4 = r13.K()
            if (r2 != 0) goto L109
            if (r4 != r0) goto L112
        L109:
            D.c r4 = new D.c
            r0 = 6
            r4.<init>(r14, r3, r0)
            r13.e0(r4)
        L112:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r14 = 8
            o0.AbstractC0542S.c(r12, r1, r4, r13, r14)
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
