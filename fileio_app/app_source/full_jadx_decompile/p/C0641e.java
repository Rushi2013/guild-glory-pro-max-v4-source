package p;
/* renamed from: p.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0641e extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final p.C0641e f5749f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final p.C0641e f5750g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5751e;

    static {
            p.e r0 = new p.e
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            p.C0641e.f5749f = r0
            p.e r0 = new p.e
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            p.C0641e.f5750g = r0
            return
    }

    public /* synthetic */ C0641e(int r1, int r2) {
            r0 = this;
            r0.f5751e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5751e
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            k0.s r2 = (k0.s) r2
            int r2 = r2.f4467i
            r0 = 2
            boolean r2 = k0.q.e(r2, r0)
            r2 = r2 ^ 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L15:
            G.n0 r2 = (G.InterfaceC0110n0) r2
            G.T0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            r2.getClass()
            java.lang.Object r2 = G.C0089d.K(r2, r0)
            android.content.Context r2 = (android.content.Context) r2
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "android.software.leanback"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 != 0) goto L36
            p.c r2 = p.InterfaceC0639d.f5744a
            r2.getClass()
            p.b r2 = p.C0637c.f5741c
            goto L38
        L36:
            p.f r2 = p.AbstractC0645g.f5759b
        L38:
            return r2
    }
}
