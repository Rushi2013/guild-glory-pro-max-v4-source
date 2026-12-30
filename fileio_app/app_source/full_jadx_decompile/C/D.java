package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f324h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C.F f325i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ float f326j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ m.m0 f327k;

    public D(C.F r1, float r2, m.m0 r3, v1.d r4) {
            r0 = this;
            r0.f325i = r1
            r0.f326j = r2
            r0.f327k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            C.D r4 = new C.D
            m.m0 r0 = r3.f327k
            C.F r1 = r3.f325i
            float r2 = r3.f326j
            r4.<init>(r1, r2, r0, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f324h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r10)
            goto L35
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L15:
            Y.d.o0(r10)
            C.F r10 = r9.f325i
            java.lang.Object r10 = r10.f333c
            r3 = r10
            m.d r3 = (m.C0454d) r3
            java.lang.Float r4 = new java.lang.Float
            float r10 = r9.f326j
            r4.<init>(r10)
            r9.f324h = r2
            r6 = 0
            r8 = 12
            m.m0 r5 = r9.f327k
            r7 = r9
            java.lang.Object r10 = m.C0454d.c(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L35
            return r0
        L35:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            C.D r1 = (C.D) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
