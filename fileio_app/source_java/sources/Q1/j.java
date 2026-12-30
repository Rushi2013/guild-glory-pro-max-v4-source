package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2736h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Q1.n f2737i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ P1.InterfaceC0171f f2738j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2739k;

    public j(Q1.n r1, P1.InterfaceC0171f r2, java.lang.Object r3, v1.d r4) {
            r0 = this;
            r0.f2737i = r1
            r0.f2738j = r2
            r0.f2739k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            Q1.j r4 = new Q1.j
            P1.f r0 = r3.f2738j
            java.lang.Object r1 = r3.f2739k
            Q1.n r2 = r3.f2737i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f2736h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L29
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            Q1.n r4 = r3.f2737i
            x1.i r4 = r4.f2754h
            r3.f2736h = r2
            P1.f r1 = r3.f2738j
            java.lang.Object r2 = r3.f2739k
            java.lang.Object r4 = r4.invoke(r1, r2, r3)
            if (r4 != r0) goto L29
            return r0
        L29:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            Q1.j r1 = (Q1.j) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
