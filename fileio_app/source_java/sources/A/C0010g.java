package A;
/* renamed from: A.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0010g extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f140e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f141f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f142g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f143h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f144i;

    public C0010g(S.q r2, kotlin.jvm.functions.Function0 r3, boolean r4, int r5) {
            r1 = this;
            r0 = 0
            r1.f140e = r0
            r1.f143h = r2
            r1.f144i = r3
            r1.f141f = r4
            r1.f142g = r5
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0010g(boolean r2, K0.f r3, A.b0 r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f140e = r0
            r1.f141f = r2
            r1.f143h = r3
            r1.f144i = r4
            r1.f142g = r5
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f140e
            G.p r4 = (G.C0113p) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            switch(r0) {
                case 0: goto L24;
                default: goto Lc;
            }
        Lc:
            int r5 = r3.f142g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f143h
            K0.f r0 = (K0.f) r0
            java.lang.Object r1 = r3.f144i
            A.b0 r1 = (A.b0) r1
            boolean r2 = r3.f141f
            a.AbstractC0220a.e(r2, r0, r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L24:
            int r5 = r3.f142g
            r5 = r5 | 1
            int r5 = G.C0089d.T(r5)
            java.lang.Object r0 = r3.f144i
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            boolean r1 = r3.f141f
            java.lang.Object r2 = r3.f143h
            S.q r2 = (S.q) r2
            F1.a.e(r2, r0, r1, r4, r5)
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
