package A;
/* renamed from: A.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0013j extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f160e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f161f;

    public C0013j(kotlin.jvm.functions.Function0 r1, boolean r2) {
            r0 = this;
            r0.f160e = r1
            r0.f161f = r2
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
            r5 = this;
            S.q r6 = (S.q) r6
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            r8.intValue()
            r8 = -196777734(0xfffffffff44568fa, float:-6.2561747E31)
            r7.U(r8)
            G.z r8 = A.m0.f170a
            java.lang.Object r8 = r7.k(r8)
            A.l0 r8 = (A.l0) r8
            long r0 = r8.f168a
            boolean r8 = r7.e(r0)
            kotlin.jvm.functions.Function0 r2 = r5.f160e
            boolean r3 = r7.f(r2)
            r8 = r8 | r3
            boolean r3 = r5.f161f
            boolean r4 = r7.g(r3)
            r8 = r8 | r4
            java.lang.Object r4 = r7.K()
            if (r8 != 0) goto L35
            G.W r8 = G.C0105l.f1474a
            if (r4 != r8) goto L3d
        L35:
            A.i r4 = new A.i
            r4.<init>(r0, r2, r3)
            r7.e0(r4)
        L3d:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            S.q r6 = androidx.compose.ui.draw.a.b(r6, r4)
            r8 = 0
            r7.p(r8)
            return r6
    }
}
