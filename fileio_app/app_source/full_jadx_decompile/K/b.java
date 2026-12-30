package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1788e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.util.Collection f1789f;

    public /* synthetic */ b(int r1, java.util.Collection r2) {
            r0 = this;
            r0.f1788e = r1
            r0.f1789f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1788e
            switch(r0) {
                case 0: goto L1d;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            java.util.List r2 = (java.util.List) r2
            java.util.Collection r0 = r1.f1789f
            boolean r2 = r2.retainAll(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L12:
            java.util.Collection r0 = r1.f1789f
            boolean r2 = r0.contains(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L1d:
            java.util.Collection r0 = r1.f1789f
            boolean r2 = r0.contains(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
