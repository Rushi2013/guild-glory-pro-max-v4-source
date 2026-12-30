package o1;
/* renamed from: o1.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0606o implements kotlin.jvm.functions.Function0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5489d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5490e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5491f;

    public /* synthetic */ C0606o(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f5489d = r2
            r0.f5490e = r1
            r0.f5491f = r3
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f5489d
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            boolean r0 = p1.AbstractC0718r.j()
            if (r0 == 0) goto L1b
            boolean r0 = p1.AbstractC0711k.v()
            if (r0 == 0) goto L1b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r1 = r2.f5491f
            G.c0 r1 = (G.InterfaceC0088c0) r1
            r1.setValue(r0)
            goto L22
        L1b:
            java.lang.Object r0 = r2.f5490e
            q1.f r0 = (q1.C0779f) r0
            r0.g()
        L22:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L25:
            java.lang.Object r0 = r2.f5490e
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r1 = r2.f5491f
            java.lang.String r1 = (java.lang.String) r1
            r0.invoke(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
