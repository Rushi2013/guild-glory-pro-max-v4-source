package G;
/* renamed from: G.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0083a extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: f  reason: collision with root package name */
    public static final G.C0083a f1433f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final G.C0083a f1434g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1435e;

    static {
            G.a r0 = new G.a
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            G.C0083a.f1433f = r0
            G.a r0 = new G.a
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            G.C0083a.f1434g = r0
            return
    }

    public /* synthetic */ C0083a(int r1, int r2) {
            r0 = this;
            r0.f1435e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f1435e
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "Unexpected call to default provider"
            G.C0089d.v(r0)
            r0 = 0
            throw r0
        Lc:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            if (r0 == 0) goto L15
            G.D r0 = G.D.f1307d
            goto L17
        L15:
            G.D0 r0 = G.D0.f1309d
        L17:
            return r0
    }
}
