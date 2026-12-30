package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7205e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ P.k f7206f;

    public /* synthetic */ G(P.k r1, int r2) {
            r0 = this;
            r0.f7205e = r2
            r0.f7206f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f7205e
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.util.Map r3 = (java.util.Map) r3
            t.I r0 = new t.I
            P.k r1 = r2.f7206f
            r0.<init>(r1, r3)
            return r0
        Lf:
            P.k r0 = r2.f7206f
            if (r0 == 0) goto L18
            boolean r3 = r0.b(r3)
            goto L19
        L18:
            r3 = 1
        L19:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
