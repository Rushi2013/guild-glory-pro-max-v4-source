package o;
/* renamed from: o.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0509a extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5157e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ o.C0523o f5158f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f5159g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ S.q f5160h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ A.C0027y f5161i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f5162j;

    public /* synthetic */ C0509a(o.C0523o r1, kotlin.jvm.functions.Function0 r2, S.q r3, A.C0027y r4, int r5, int r6) {
            r0 = this;
            r0.f5157e = r6
            r0.f5158f = r1
            r0.f5159g = r2
            r0.f5160h = r3
            r0.f5161i = r4
            r0.f5162j = r5
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f5157e
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            r5 = r8
            G.p r5 = (G.C0113p) r5
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f5162j
            r8 = r8 | 1
            int r6 = G.C0089d.T(r8)
            A.y r4 = r7.f5161i
            o.o r1 = r7.f5158f
            kotlin.jvm.functions.Function0 r2 = r7.f5159g
            S.q r3 = r7.f5160h
            Y.d.l(r1, r2, r3, r4, r5, r6)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L23:
            r4 = r8
            G.p r4 = (G.C0113p) r4
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f5162j
            r8 = r8 | 1
            int r5 = G.C0089d.T(r8)
            A.y r3 = r7.f5161i
            o.o r0 = r7.f5158f
            kotlin.jvm.functions.Function0 r1 = r7.f5159g
            S.q r2 = r7.f5160h
            Y.d.l(r0, r1, r2, r3, r4, r5)
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
