package o1;
/* renamed from: o1.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0597f implements kotlin.jvm.functions.Function1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5434d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f5435e;

    public /* synthetic */ C0597f(G.InterfaceC0088c0 r1, int r2) {
            r0 = this;
            r0.f5434d = r2
            r0.f5435e = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5434d
            switch(r0) {
                case 0: goto L21;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            G.c0 r0 = r1.f5435e
            r0.setValue(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L12:
            p1.A r2 = (p1.AbstractC0691A) r2
            java.lang.String r0 = "next"
            D1.i.e(r2, r0)
            G.c0 r0 = r1.f5435e
            r0.setValue(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L21:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "it"
            D1.i.e(r2, r0)
            java.lang.String r2 = q1.AbstractC0780g.c(r2)
            G.c0 r0 = r1.f5435e
            r0.setValue(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
