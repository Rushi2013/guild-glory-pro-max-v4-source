package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7938h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ M1.U f7939i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ y.m f7940j;

    public k(M1.U r1, y.m r2, v1.d r3) {
            r0 = this;
            r0.f7939i = r1
            r0.f7940j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            y.k r3 = new y.k
            M1.U r0 = r2.f7939i
            y.m r1 = r2.f7940j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f7938h
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            y.m r8 = r9.f7940j
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r10 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            Y.d.o0(r10)
            goto L3a
        L2a:
            Y.d.o0(r10)
            M1.U r10 = r9.f7939i
            if (r10 == 0) goto L3a
            r9.f7938h = r7
            java.lang.Object r10 = M1.AbstractC0157x.c(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            G.f0 r10 = r8.f7944b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.h(r1)     // Catch: java.lang.Throwable -> L18
            r9.f7938h = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = M1.AbstractC0157x.e(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            G.f0 r10 = r8.f7944b     // Catch: java.lang.Throwable -> L18
            r10.h(r2)     // Catch: java.lang.Throwable -> L18
            r9.f7938h = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = M1.AbstractC0157x.e(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            G.f0 r0 = r8.f7944b
            r0.h(r2)
            throw r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            y.k r1 = (y.k) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
