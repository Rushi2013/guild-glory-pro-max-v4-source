package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A0 extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f461e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f462f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f463g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f464h;

    public /* synthetic */ A0(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f461e = r2
            r0.f464h = r3
            r0.f462f = r4
            r0.f463g = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    public A0(int r2, java.lang.Object r3, s.C0880h r4) {
            r1 = this;
            r0 = 9
            r1.f461e = r0
            r1.f464h = r4
            r1.f463g = r2
            r1.f462f = r3
            r2 = 2
            r1.<init>(r2)
            return
    }

    public A0(O.o r2, java.lang.Object r3, int r4) {
            r1 = this;
            r0 = 3
            r1.f461e = r0
            r1.f462f = r2
            r1.f464h = r3
            r1.f463g = r4
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f461e
            switch(r0) {
                case 0: goto L134;
                case 1: goto L110;
                case 2: goto Lf3;
                case 3: goto Ld8;
                case 4: goto Lbd;
                case 5: goto La0;
                case 6: goto L83;
                case 7: goto L66;
                case 8: goto L49;
                case 9: goto L22;
                default: goto L5;
            }
        L5:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f464h
            A.b0 r0 = (A.b0) r0
            java.lang.Object r1 = r3.f462f
            O.o r1 = (O.o) r1
            w.N.b(r0, r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L22:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            r0 = 2
            if (r5 != r0) goto L3a
            boolean r5 = r4.B()
            if (r5 != 0) goto L36
            goto L3a
        L36:
            r4.P()
            goto L46
        L3a:
            java.lang.Object r5 = r3.f464h
            s.h r5 = (s.C0880h) r5
            java.lang.Object r0 = r3.f462f
            r1 = 0
            int r2 = r3.f463g
            r5.a(r2, r0, r4, r1)
        L46:
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L49:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f464h
            r0.w r0 = (r0.C0851w) r0
            java.lang.Object r1 = r3.f462f
            O.o r1 = (O.o) r1
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.a(r0, r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L66:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f464h
            S.q r0 = (S.q) r0
            java.lang.Object r1 = r3.f462f
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            o0.AbstractC0542S.b(r0, r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L83:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f464h
            o.j r0 = (o.C0518j) r0
            java.lang.Object r1 = r3.f462f
            o.c r1 = (o.C0511c) r1
            r0.a(r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        La0:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f464h
            S.q r0 = (S.q) r0
            java.lang.Object r1 = r3.f462f
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            Y.f.b(r0, r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        Lbd:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f464h
            m.h0 r0 = (m.h0) r0
            java.lang.Object r1 = r3.f462f
            r0.a(r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        Ld8:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            int r5 = G.C0089d.T(r5)
            r5 = r5 | 1
            java.lang.Object r0 = r3.f462f
            O.o r0 = (O.o) r0
            java.lang.Object r1 = r3.f464h
            r0.a(r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        Lf3:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f462f
            O.o r0 = (O.o) r0
            java.lang.Object r1 = r3.f464h
            G.q0 r1 = (G.C0116q0) r1
            G.C0089d.a(r1, r0, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L110:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            java.lang.Object r5 = r3.f464h
            G.q0[] r5 = (G.C0116q0[]) r5
            int r0 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            G.q0[] r5 = (G.C0116q0[]) r5
            int r0 = r3.f463g
            r0 = r0 | 1
            int r0 = G.C0089d.T(r0)
            java.lang.Object r1 = r3.f462f
            O.o r1 = (O.o) r1
            G.C0089d.b(r5, r1, r4, r0)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L134:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f463g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f462f
            O.o r0 = (O.o) r0
            java.lang.Object r1 = r3.f464h
            z0.G r1 = (z0.C1003G) r1
            D.C0.a(r1, r0, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
