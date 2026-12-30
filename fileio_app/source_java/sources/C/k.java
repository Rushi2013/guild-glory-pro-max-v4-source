package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f378h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C.p f379i;

    public k(C.p r1, v1.d r2) {
            r0 = this;
            r0.f379i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            C.k r2 = new C.k
            C.p r0 = r1.f379i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f378h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r10)
            goto L3a
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L15:
            Y.d.o0(r10)
            C.p r10 = r9.f379i
            m.d r3 = r10.f394g
            java.lang.Float r4 = new java.lang.Float
            r10 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r10)
            m.s r10 = m.AbstractC0473x.f4930a
            r1 = 225(0xe1, float:3.15E-43)
            r5 = 0
            r6 = 2
            m.m0 r5 = m.AbstractC0455e.l(r1, r5, r10, r6)
            r9.f378h = r2
            r6 = 0
            r8 = 12
            r7 = r9
            java.lang.Object r10 = m.C0454d.c(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            C.k r1 = (C.k) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
