package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f414e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f415f;

    public /* synthetic */ v(G.InterfaceC0088c0 r1, int r2) {
            r0 = this;
            r0.f414e = r2
            r0.f415f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f414e
            switch(r0) {
                case 0: goto L2e;
                case 1: goto L20;
                case 2: goto L11;
                default: goto L5;
            }
        L5:
            G.c0 r0 = r2.f415f
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
            return r0
        L11:
            G.c0 r0 = r2.f415f
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            s.h r0 = (s.C0880h) r0
            return r0
        L20:
            s.f r0 = new s.f
            G.c0 r1 = r2.f415f
            java.lang.Object r1 = r1.getValue()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.<init>(r1)
            return r0
        L2e:
            G.c0 r0 = r2.f415f
            java.lang.Object r0 = r0.getValue()
            C.h r0 = (C.C0045h) r0
            return r0
    }
}
