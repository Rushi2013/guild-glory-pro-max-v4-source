package w;
/* renamed from: w.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0957t extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w.Q f7682e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f7683f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f7684g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ F0.z f7685h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ F0.y f7686i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ F0.m f7687j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D.N f7688k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7689l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ M1.InterfaceC0156w f7690m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ u.C0919c f7691n;

    public C0957t(w.Q r1, boolean r2, boolean r3, F0.z r4, F0.y r5, F0.m r6, D.N r7, A.b0 r8, M1.InterfaceC0156w r9, u.C0919c r10) {
            r0 = this;
            r0.f7682e = r1
            r0.f7683f = r2
            r0.f7684g = r3
            r0.f7685h = r4
            r0.f7686i = r5
            r0.f7687j = r6
            r0.f7688k = r7
            r0.f7689l = r8
            r0.f7690m = r9
            r0.f7691n = r10
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            X.s r10 = (X.s) r10
            w.Q r3 = r9.f7682e
            boolean r0 = r3.b()
            boolean r1 = r10.a()
            if (r0 != r1) goto Lf
            goto L61
        Lf:
            boolean r0 = r10.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            G.j0 r1 = r3.f7409f
            r1.setValue(r0)
            boolean r0 = r3.b()
            D.N r5 = r9.f7688k
            F0.y r2 = r9.f7686i
            if (r0 == 0) goto L36
            boolean r0 = r9.f7683f
            if (r0 == 0) goto L36
            boolean r0 = r9.f7684g
            if (r0 != 0) goto L36
            F0.m r0 = r9.f7687j
            F0.z r1 = r9.f7685h
            w.N.j(r1, r3, r2, r0, r5)
            goto L39
        L36:
            w.N.g(r3)
        L39:
            boolean r0 = r10.a()
            r7 = 0
            if (r0 == 0) goto L56
            w.p0 r4 = r3.d()
            if (r4 == 0) goto L56
            w.s r8 = new w.s
            r6 = 0
            u.c r1 = r9.f7691n
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 3
            r1 = 0
            M1.w r2 = r9.f7690m
            M1.AbstractC0157x.p(r2, r7, r1, r8, r0)
        L56:
            boolean r10 = r10.a()
            if (r10 != 0) goto L61
            A.b0 r10 = r9.f7689l
            r10.e(r7)
        L61:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
