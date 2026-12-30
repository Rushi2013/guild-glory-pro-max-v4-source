package o1;
/* renamed from: o1.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0577C implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5317d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5318e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5319f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5320g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5321h;

    public /* synthetic */ C0577C(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f5317d = r5
            r0.f5319f = r1
            r0.f5320g = r2
            r0.f5321h = r3
            r0.f5318e = r4
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f5317d
            G.p r4 = (G.C0113p) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            switch(r0) {
                case 0: goto L26;
                default: goto L9;
            }
        L9:
            r5.intValue()
            int r5 = r3.f5318e
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f5319f
            q1.f r0 = (q1.C0779f) r0
            java.lang.Object r1 = r3.f5320g
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r2 = r3.f5321h
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            Y.d.f(r0, r1, r2, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L26:
            r5.getClass()
            int r5 = r3.f5318e
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f5319f
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r3.f5320g
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r3.f5321h
            S.q r2 = (S.q) r2
            Y.d.c(r0, r1, r2, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
