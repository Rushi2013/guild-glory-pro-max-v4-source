package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends x1.i implements kotlin.jvm.functions.Function3 {

    /* renamed from: h  reason: collision with root package name */
    public int f2529h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ P1.InterfaceC0171f f2530i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2531j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ P1.o f2532k;

    public j(P1.o r1, v1.d r2) {
            r0 = this;
            r0.f2532k = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f2529h
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            Y.d.o0(r5)
            goto L3e
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            P1.f r1 = r4.f2530i
            Y.d.o0(r5)
            goto L32
        L1e:
            Y.d.o0(r5)
            P1.f r1 = r4.f2530i
            java.lang.Object r5 = r4.f2531j
            r4.f2530i = r1
            r4.f2529h = r3
            P1.o r3 = r4.f2532k
            java.lang.Object r5 = r3.invoke(r5, r4)
            if (r5 != r0) goto L32
            return r0
        L32:
            r3 = 0
            r4.f2530i = r3
            r4.f2529h = r2
            java.lang.Object r5 = r1.a(r5, r4)
            if (r5 != r0) goto L3e
            return r0
        L3e:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r2 = this;
            P1.f r3 = (P1.InterfaceC0171f) r3
            v1.d r5 = (v1.d) r5
            P1.j r0 = new P1.j
            P1.o r1 = r2.f2532k
            r0.<init>(r1, r5)
            r0.f2530i = r3
            r0.f2531j = r4
            r1.m r3 = r1.C0871m.f7018a
            java.lang.Object r3 = r0.d(r3)
            return r3
    }
}
