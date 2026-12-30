package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j0 extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7580e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w.n0 f7581f;

    public /* synthetic */ j0(w.n0 r1, int r2) {
            r0 = this;
            r0.f7580e = r2
            r0.f7581f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f7580e
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            w.n0 r0 = r2.f7581f
            G.f0 r1 = r0.f7604a
            float r1 = r1.g()
            G.f0 r0 = r0.f7605b
            float r0 = r0.g()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1f:
            w.n0 r0 = r2.f7581f
            G.f0 r0 = r0.f7604a
            float r0 = r0.g()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2e
            r0 = 1
            goto L2f
        L2e:
            r0 = 0
        L2f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
