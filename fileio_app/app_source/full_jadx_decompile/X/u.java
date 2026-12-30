package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3084e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ X.t f3085f;

    public /* synthetic */ u(X.t r1, int r2) {
            r0 = this;
            r0.f3084e = r2
            r0.f3085f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f3084e
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            X.t r0 = r2.f3085f
            S.p r1 = r0.f2861d
            boolean r1 = r1.f2873p
            if (r1 == 0) goto L10
            X.d.A(r0)
        L10:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L13:
            X.t r0 = r2.f3085f
            r0.w0()
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
