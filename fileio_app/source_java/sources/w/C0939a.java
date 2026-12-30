package w;
/* renamed from: w.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0939a extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ S.q f7479e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f7480f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f7481g;

    public C0939a(S.q r1, int r2, int r3) {
            r0 = this;
            r0.f7479e = r1
            r0.f7480f = r2
            r0.f7481g = r3
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            G.p r3 = (G.C0113p) r3
            java.lang.Number r4 = (java.lang.Number) r4
            r4.intValue()
            int r4 = r2.f7480f
            r4 = r4 | 1
            int r4 = G.C0089d.T(r4)
            int r0 = r2.f7481g
            S.q r1 = r2.f7479e
            w.AbstractC0942d.b(r1, r3, r4, r0)
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
