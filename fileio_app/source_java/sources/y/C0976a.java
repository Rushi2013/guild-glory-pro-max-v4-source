package y;
/* renamed from: y.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0976a extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final y.C0976a f7913f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final y.C0976a f7914g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final y.C0976a f7915h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7916e;

    static {
            y.a r0 = new y.a
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            y.C0976a.f7913f = r0
            y.a r0 = new y.a
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            y.C0976a.f7914g = r0
            y.a r0 = new y.a
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            y.C0976a.f7915h = r0
            return
    }

    public /* synthetic */ C0976a(int r1, int r2) {
            r0 = this;
            r0.f7916e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7916e
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            F0.l r2 = (F0.l) r2
            int r2 = r2.f1260a
            r1.m r2 = r1.C0871m.f7018a
            return r2
        Lc:
            java.util.List r2 = (java.util.List) r2
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L11:
            java.lang.Number r2 = (java.lang.Number) r2
            r2.longValue()
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
