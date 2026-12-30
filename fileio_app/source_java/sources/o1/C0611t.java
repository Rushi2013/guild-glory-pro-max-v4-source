package o1;
/* renamed from: o1.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0611t implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5510d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1.C0782i f5511e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f5512f;

    public /* synthetic */ C0611t(q1.C0782i r1, int r2, int r3) {
            r0 = this;
            r0.f5510d = r3
            r0.f5511e = r1
            r0.f5512f = r2
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f5510d
            G.p r2 = (G.C0113p) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            switch(r0) {
                case 0: goto L2c;
                case 1: goto L1c;
                default: goto Lc;
            }
        Lc:
            int r3 = r1.f5512f
            r3 = r3 | 1
            int r3 = G.C0089d.T(r3)
            q1.i r0 = r1.f5511e
            Y.d.H(r0, r2, r3)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L1c:
            int r3 = r1.f5512f
            r3 = r3 | 1
            int r3 = G.C0089d.T(r3)
            q1.i r0 = r1.f5511e
            Y.d.G(r0, r2, r3)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L2c:
            int r3 = r1.f5512f
            r3 = r3 | 1
            int r3 = G.C0089d.T(r3)
            q1.i r0 = r1.f5511e
            Y.d.s(r0, r2, r3)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
