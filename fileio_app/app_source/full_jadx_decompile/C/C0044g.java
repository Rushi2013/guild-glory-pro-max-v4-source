package C;
/* renamed from: C.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0044g extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f364h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f365i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f366j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ C.C0038a f367k;

    public C0044g(q.C0735i r1, C.C0038a r2, v1.d r3) {
            r0 = this;
            r0.f366j = r1
            r0.f367k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            C.g r0 = new C.g
            q.i r1 = r3.f366j
            C.a r2 = r3.f367k
            r0.<init>(r1, r2, r5)
            r0.f365i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f364h
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Y.d.o0(r7)
            r1.m r7 = r1.C0871m.f7018a
            return r7
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f365i
            M1.w r7 = (M1.InterfaceC0156w) r7
            q.i r1 = r6.f366j
            P1.v r1 = r1.f6082a
            A.M r3 = new A.M
            C.a r4 = r6.f367k
            r5 = 1
            r3.<init>(r4, r7, r5)
            r6.f364h = r2
            r1.getClass()
            P1.v.k(r1, r3, r6)
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            C.g r1 = (C.C0044g) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
