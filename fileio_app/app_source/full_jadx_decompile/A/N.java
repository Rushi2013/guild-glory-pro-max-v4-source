package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f44h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f45i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ G.S0 f46j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ m.C0454d f47k;

    public N(G.S0 r1, m.C0454d r2, v1.d r3) {
            r0 = this;
            r0.f46j = r1
            r0.f47k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            A.N r0 = new A.N
            G.S0 r1 = r3.f46j
            m.d r2 = r3.f47k
            r0.<init>(r1, r2, r5)
            r0.f45i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f44h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r7)
            goto L40
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L15:
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f45i
            M1.w r7 = (M1.InterfaceC0156w) r7
            A.K r1 = new A.K
            G.S0 r3 = r6.f46j
            r4 = 0
            r1.<init>(r4, r3)
            G.P0 r3 = new G.P0
            r4 = 0
            r3.<init>(r1, r4)
            A.Z r1 = new A.Z
            r1.<init>(r3)
            A.M r3 = new A.M
            m.d r4 = r6.f47k
            r5 = 0
            r3.<init>(r4, r7, r5)
            r6.f44h = r2
            java.lang.Object r7 = r1.i(r3, r6)
            if (r7 != r0) goto L40
            return r0
        L40:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            A.N r1 = (A.N) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
