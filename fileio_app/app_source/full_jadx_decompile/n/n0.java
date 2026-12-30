package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n0 extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5068e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ n.o0 f5069f;

    public /* synthetic */ n0(n.o0 r1, int r2) {
            r0 = this;
            r0.f5068e = r2
            r0.f5069f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f5068e
            switch(r0) {
                case 0: goto L1d;
                default: goto L5;
            }
        L5:
            n.o0 r0 = r2.f5069f
            G.g0 r1 = r0.f5075a
            int r1 = r1.g()
            G.g0 r0 = r0.f5078d
            int r0 = r0.g()
            if (r1 >= r0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1d:
            n.o0 r0 = r2.f5069f
            G.g0 r0 = r0.f5075a
            int r0 = r0.g()
            if (r0 <= 0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
