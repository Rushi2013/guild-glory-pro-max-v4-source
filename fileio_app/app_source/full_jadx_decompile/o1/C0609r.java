package o1;
/* renamed from: o1.r  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0609r implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5503d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5504e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f5505f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5506g;

    public /* synthetic */ C0609r(java.lang.Object r1, int r2, int r3, int r4) {
            r0 = this;
            r0.f5503d = r4
            r0.f5504e = r2
            r0.f5506g = r1
            r0.f5505f = r3
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f5503d
            G.p r3 = (G.C0113p) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.intValue()
            switch(r0) {
                case 0: goto L20;
                default: goto Lc;
            }
        Lc:
            int r4 = r2.f5505f
            r4 = r4 | 1
            int r4 = G.C0089d.T(r4)
            int r0 = r2.f5504e
            java.lang.Object r1 = r2.f5506g
            p1.a r1 = (p1.C0701a) r1
            Y.d.d(r0, r1, r3, r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L20:
            int r4 = r2.f5505f
            r4 = r4 | 1
            int r4 = G.C0089d.T(r4)
            int r0 = r2.f5504e
            java.lang.Object r1 = r2.f5506g
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            Y.d.p(r0, r1, r3, r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
