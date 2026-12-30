package O0;
/* renamed from: O0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0164e extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: f  reason: collision with root package name */
    public static final O0.C0164e f2318f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final O0.C0164e f2319g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final O0.C0164e f2320h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2321e;

    static {
            O0.e r0 = new O0.e
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            O0.C0164e.f2318f = r0
            O0.e r0 = new O0.e
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            O0.C0164e.f2319g = r0
            O0.e r0 = new O0.e
            r1 = 0
            r2 = 2
            r0.<init>(r1, r2)
            O0.C0164e.f2320h = r0
            return
    }

    public /* synthetic */ C0164e(int r1, int r2) {
            r0 = this;
            r0.f2321e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f2321e
            switch(r0) {
                case 0: goto Ld;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            return r0
        La:
            java.lang.String r0 = "DEFAULT_TEST_TAG"
            return r0
        Ld:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            return r0
    }
}
