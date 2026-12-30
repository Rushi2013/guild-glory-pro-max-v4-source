package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2359e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f2360f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2361g;

    public /* synthetic */ u(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2359e = r2
            r0.f2361g = r3
            r0.f2360f = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f2359e
            switch(r0) {
                case 0: goto Lc2;
                case 1: goto La9;
                case 2: goto L90;
                case 3: goto L77;
                case 4: goto L5e;
                case 5: goto L1e;
                default: goto L5;
            }
        L5:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f2360f
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f2361g
            A.b0 r0 = (A.b0) r0
            w.N.e(r0, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L1e:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            r0 = 2
            if (r5 != r0) goto L36
            boolean r5 = r4.B()
            if (r5 != 0) goto L32
            goto L36
        L32:
            r4.P()
            goto L5b
        L36:
            java.lang.Object r5 = r3.f2361g
            s.h r5 = (s.C0880h) r5
            s.f r0 = r5.f7047b
            A.l r0 = r0.f7041a
            int r1 = r3.f2360f
            t.h r0 = r0.c(r1)
            int r2 = r0.f7242a
            int r1 = r1 - r2
            F0.n r0 = r0.f7244c
            java.lang.Object r0 = r0.f1270c
            O.o r0 = (O.o) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            s.c r5 = r5.f7048c
            r0.invoke(r5, r1, r4, r2)
        L5b:
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L5e:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f2360f
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f2361g
            r0.l0 r0 = (r0.C0831l0) r0
            r0.a(r5, r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L77:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f2360f
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f2361g
            S.q r0 = (S.q) r0
            r.AbstractC0798n.a(r0, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L90:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f2360f
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f2361g
            m.G r0 = (m.G) r0
            r0.a(r5, r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        La9:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f2360f
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f2361g
            O0.B r0 = (O0.B) r0
            r0.a(r5, r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        Lc2:
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r3.f2360f
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f2361g
            O0.v r0 = (O0.v) r0
            r0.a(r5, r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
