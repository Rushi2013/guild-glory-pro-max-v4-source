package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ P.b f2424e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ P.n f2425f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ P.k f2426g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f2427h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2428i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object[] f2429j;

    public a(P.b r1, P.n r2, P.k r3, java.lang.String r4, java.lang.Object r5, java.lang.Object[] r6) {
            r0 = this;
            r0.f2424e = r1
            r0.f2425f = r2
            r0.f2426g = r3
            r0.f2427h = r4
            r0.f2428i = r5
            r0.f2429j = r6
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r5 = this;
            P.b r0 = r5.f2424e
            P.k r1 = r0.f2431e
            P.k r2 = r5.f2426g
            r3 = 1
            if (r1 == r2) goto Ld
            r0.f2431e = r2
            r1 = r3
            goto Le
        Ld:
            r1 = 0
        Le:
            java.lang.String r2 = r0.f2432f
            java.lang.String r4 = r5.f2427h
            boolean r2 = D1.i.a(r2, r4)
            if (r2 != 0) goto L1b
            r0.f2432f = r4
            goto L1c
        L1b:
            r3 = r1
        L1c:
            P.n r1 = r5.f2425f
            r0.f2430d = r1
            java.lang.Object r1 = r5.f2428i
            r0.f2433g = r1
            java.lang.Object[] r1 = r5.f2429j
            r0.f2434h = r1
            F0.n r1 = r0.f2435i
            if (r1 == 0) goto L37
            if (r3 == 0) goto L37
            r1.B()
            r1 = 0
            r0.f2435i = r1
            r0.d()
        L37:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
