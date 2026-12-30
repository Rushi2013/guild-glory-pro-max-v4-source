package G;
/* renamed from: G.v0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0125v0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f1593h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1594i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ G.y0 f1595j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.X f1596k;

    public C0125v0(G.y0 r1, G.X r2, v1.d r3) {
            r0 = this;
            r0.f1595j = r1
            r0.f1596k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            G.v0 r0 = new G.v0
            G.y0 r1 = r3.f1595j
            G.X r2 = r3.f1596k
            r0.<init>(r1, r2, r5)
            r0.f1594i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f1593h
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Y.d.o0(r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L17:
            Y.d.o0(r4)
            java.lang.Object r4 = r3.f1594i
            M1.w r4 = (M1.InterfaceC0156w) r4
            r3.f1593h = r2
            G.y0 r1 = r3.f1595j
            G.X r2 = r3.f1596k
            r1.invoke(r4, r2, r3)
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            G.v0 r1 = (G.C0125v0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
