package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5649h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function3 f5650i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.Q f5651j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ k0.s f5652k;

    public N0(kotlin.jvm.functions.Function3 r1, p.Q r2, k0.s r3, v1.d r4) {
            r0 = this;
            r0.f5650i = r1
            r0.f5651j = r2
            r0.f5652k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.N0 r4 = new p.N0
            p.Q r0 = r3.f5651j
            k0.s r1 = r3.f5652k
            kotlin.jvm.functions.Function3 r2 = r3.f5650i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f5649h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r6)
            goto L2e
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            Y.d.o0(r6)
            k0.s r6 = r5.f5652k
            Y.c r1 = new Y.c
            long r3 = r6.f4461c
            r1.<init>(r3)
            r5.f5649h = r2
            p.Q r6 = r5.f5651j
            kotlin.jvm.functions.Function3 r2 = r5.f5650i
            java.lang.Object r6 = r2.invoke(r6, r1, r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.N0 r1 = (p.N0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
