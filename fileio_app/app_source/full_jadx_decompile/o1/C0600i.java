package o1;
/* renamed from: o1.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0600i implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5454d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5455e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5456f;

    public /* synthetic */ C0600i(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f5454d = r2
            r0.f5456f = r3
            r0.f5455e = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f5454d
            G.p r2 = (G.C0113p) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            switch(r0) {
                case 0: goto L1e;
                default: goto Lc;
            }
        Lc:
            int r3 = r1.f5455e
            r3 = r3 | 1
            int r3 = G.C0089d.T(r3)
            java.lang.Object r0 = r1.f5456f
            java.lang.String r0 = (java.lang.String) r0
            Y.d.q(r0, r2, r3)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L1e:
            int r3 = r1.f5455e
            r3 = r3 | 1
            int r3 = G.C0089d.T(r3)
            java.lang.Object r0 = r1.f5456f
            q1.f r0 = (q1.C0779f) r0
            Y.d.n(r0, r2, r3)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
