package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2545h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2546i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ P1.InterfaceC0170e f2547j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ P1.G f2548k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ java.lang.Float f2549l;

    public o(P1.InterfaceC0170e r1, P1.G r2, java.lang.Float r3, v1.d r4) {
            r0 = this;
            r0.f2547j = r1
            r0.f2548k = r2
            r0.f2549l = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            P1.o r0 = new P1.o
            P1.G r1 = r4.f2548k
            java.lang.Float r2 = r4.f2549l
            P1.e r3 = r4.f2547j
            r0.<init>(r3, r1, r2, r6)
            r0.f2546i = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f2545h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L49
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            java.lang.Object r4 = r3.f2546i
            P1.y r4 = (P1.y) r4
            int r4 = r4.ordinal()
            P1.G r1 = r3.f2548k
            if (r4 == 0) goto L3e
            r0 = 2
            if (r4 == r0) goto L28
            goto L49
        L28:
            R1.u r4 = P1.w.f2575a
            java.lang.Float r0 = r3.f2549l
            if (r0 == r4) goto L33
            r4 = 0
            r1.g(r4, r0)
            goto L49
        L33:
            r1.getClass()
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "MutableStateFlow.resetReplayCache is not supported"
            r4.<init>(r0)
            throw r4
        L3e:
            r3.f2545h = r2
            P1.e r4 = r3.f2547j
            java.lang.Object r4 = r4.i(r1, r3)
            if (r4 != r0) goto L49
            return r0
        L49:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            P1.y r1 = (P1.y) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            P1.o r1 = (P1.o) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
