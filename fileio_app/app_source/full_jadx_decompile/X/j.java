package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3059e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f3060f;

    public /* synthetic */ j(int r1, int r2) {
            r0 = this;
            r0.f3059e = r2
            r0.f3060f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f3059e
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            X.t r2 = (X.t) r2
            int r0 = r1.f3060f
            java.lang.Boolean r2 = X.d.C(r2, r0)
            if (r2 == 0) goto L14
            boolean r2 = r2.booleanValue()
            goto L15
        L14:
            r2 = 0
        L15:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L1a:
            X.t r2 = (X.t) r2
            int r0 = r1.f3060f
            java.lang.Boolean r2 = X.d.C(r2, r0)
            if (r2 == 0) goto L29
            boolean r2 = r2.booleanValue()
            goto L2a
        L29:
            r2 = 0
        L2a:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
