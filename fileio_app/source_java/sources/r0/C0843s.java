package r0;
/* renamed from: r0.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0843s extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6881e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ X.b f6882f;

    public /* synthetic */ C0843s(X.b r1, int r2) {
            r0 = this;
            r0.f6881e = r2
            r0.f6882f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f6881e
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            X.t r2 = (X.t) r2
            X.b r0 = r1.f6882f
            int r0 = r0.f3041a
            java.lang.Boolean r2 = X.d.C(r2, r0)
            if (r2 == 0) goto L16
            boolean r2 = r2.booleanValue()
            goto L17
        L16:
            r2 = 1
        L17:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L1c:
            X.t r2 = (X.t) r2
            X.b r0 = r1.f6882f
            int r0 = r0.f3041a
            java.lang.Boolean r2 = X.d.C(r2, r0)
            if (r2 == 0) goto L2d
            boolean r2 = r2.booleanValue()
            goto L2e
        L2d:
            r2 = 1
        L2e:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
