package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2750h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2751i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Q1.n f2752j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ P1.InterfaceC0171f f2753k;

    public m(Q1.n r1, P1.InterfaceC0171f r2, v1.d r3) {
            r0 = this;
            r0.f2752j = r1
            r0.f2753k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            Q1.m r0 = new Q1.m
            Q1.n r1 = r3.f2752j
            P1.f r2 = r3.f2753k
            r0.<init>(r1, r2, r5)
            r0.f2751i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f2750h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r10)
            goto L38
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L15:
            Y.d.o0(r10)
            java.lang.Object r10 = r9.f2751i
            r5 = r10
            M1.w r5 = (M1.InterfaceC0156w) r5
            D1.t r4 = new D1.t
            r4.<init>()
            Q1.n r6 = r9.f2752j
            P1.e r10 = r6.f2735g
            Q1.l r1 = new Q1.l
            P1.f r7 = r9.f2753k
            r8 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f2750h = r2
            java.lang.Object r10 = r10.i(r1, r9)
            if (r10 != r0) goto L38
            return r0
        L38:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            Q1.m r1 = (Q1.m) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
