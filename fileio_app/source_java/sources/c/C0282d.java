package c;
/* renamed from: c.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0282d extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3772e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f3773f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f3774g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3775h;

    public C0282d(A.b0 r2, boolean r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f3772e = r0
            r1.f3775h = r2
            r1.f3773f = r3
            r1.f3774g = r4
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0282d(boolean r2, kotlin.jvm.functions.Function0 r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f3772e = r0
            r1.f3773f = r2
            r1.f3775h = r3
            r1.f3774g = r4
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f3772e
            G.p r3 = (G.C0113p) r3
            java.lang.Number r4 = (java.lang.Number) r4
            r4.intValue()
            switch(r0) {
                case 0: goto L20;
                default: goto Lc;
            }
        Lc:
            int r4 = r2.f3774g
            r4 = r4 | 1
            int r4 = G.C0089d.T(r4)
            java.lang.Object r0 = r2.f3775h
            A.b0 r0 = (A.b0) r0
            boolean r1 = r2.f3773f
            w.N.f(r0, r1, r3, r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L20:
            int r4 = r2.f3774g
            r4 = r4 | 1
            boolean r0 = r2.f3773f
            java.lang.Object r1 = r2.f3775h
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            Y.f.a(r0, r1, r3, r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
