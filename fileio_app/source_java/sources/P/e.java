package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final P.e f2440f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final P.e f2441g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2442e;

    static {
            P.e r0 = new P.e
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            P.e.f2440f = r0
            P.e r0 = new P.e
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            P.e.f2441g = r0
            return
    }

    public /* synthetic */ e(int r1, int r2) {
            r0 = this;
            r0.f2442e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f2442e
            switch(r0) {
                case 0: goto L6;
                default: goto L5;
            }
        L5:
            return r2
        L6:
            java.util.Map r2 = (java.util.Map) r2
            P.i r0 = new P.i
            r0.<init>(r2)
            return r0
    }
}
