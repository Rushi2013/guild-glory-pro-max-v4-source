package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2729h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2730i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Q1.h f2731j;

    public g(Q1.h r1, v1.d r2) {
            r0 = this;
            r0.f2731j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            Q1.g r0 = new Q1.g
            Q1.h r1 = r2.f2731j
            r0.<init>(r1, r4)
            r0.f2730i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f2729h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            java.lang.Object r4 = r3.f2730i
            P1.f r4 = (P1.InterfaceC0171f) r4
            r3.f2729h = r2
            Q1.h r1 = r3.f2731j
            java.lang.Object r4 = r1.c(r4, r3)
            if (r4 != r0) goto L27
            return r0
        L27:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            P1.f r1 = (P1.InterfaceC0171f) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            Q1.g r1 = (Q1.g) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
