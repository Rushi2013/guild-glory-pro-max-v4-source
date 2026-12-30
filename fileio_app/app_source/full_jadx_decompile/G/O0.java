package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class O0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f1393h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1394i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f1395j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f1396k;

    public O0(kotlin.jvm.functions.Function2 r1, G.InterfaceC0088c0 r2, v1.d r3) {
            r0 = this;
            r0.f1395j = r1
            r0.f1396k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            G.O0 r0 = new G.O0
            kotlin.jvm.functions.Function2 r1 = r3.f1395j
            G.c0 r2 = r3.f1396k
            r0.<init>(r1, r2, r5)
            r0.f1394i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f1393h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r5)
            goto L32
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            Y.d.o0(r5)
            java.lang.Object r5 = r4.f1394i
            M1.w r5 = (M1.InterfaceC0156w) r5
            G.o0 r1 = new G.o0
            G.c0 r3 = r4.f1396k
            v1.i r5 = r5.n()
            r1.<init>(r3, r5)
            r4.f1393h = r2
            kotlin.jvm.functions.Function2 r5 = r4.f1395j
            java.lang.Object r5 = r5.invoke(r1, r4)
            if (r5 != r0) goto L32
            return r0
        L32:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            G.O0 r1 = (G.O0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
