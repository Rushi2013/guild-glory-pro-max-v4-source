package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f59e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ S.q f60f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ O.o f61g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f62h;

    public /* synthetic */ U(S.q r1, O.o r2, int r3, int r4) {
            r0 = this;
            r0.f59e = r4
            r0.f60f = r1
            r0.f61g = r2
            r0.f62h = r3
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f59e
            G.p r3 = (G.C0113p) r3
            java.lang.Number r4 = (java.lang.Number) r4
            r4.intValue()
            switch(r0) {
                case 0: goto L1e;
                default: goto Lc;
            }
        Lc:
            int r4 = r2.f62h
            r4 = r4 | 1
            int r4 = G.C0089d.T(r4)
            O.o r0 = r2.f61g
            S.q r1 = r2.f60f
            a.AbstractC0220a.g(r1, r0, r3, r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L1e:
            int r4 = r2.f62h
            r4 = r4 | 1
            int r4 = G.C0089d.T(r4)
            O.o r0 = r2.f61g
            S.q r1 = r2.f60f
            F1.a.f(r1, r0, r3, r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
