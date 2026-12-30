package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5591h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5592i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f5593j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ x1.i f5594k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ D1.j f5595l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ p.Q f5596m;

    public E0(k0.C0392C r1, kotlin.jvm.functions.Function3 r2, kotlin.jvm.functions.Function1 r3, p.Q r4, v1.d r5) {
            r0 = this;
            r0.f5593j = r1
            x1.i r2 = (x1.i) r2
            r0.f5594k = r2
            D1.j r3 = (D1.j) r3
            r0.f5595l = r3
            r0.f5596m = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            p.E0 r6 = new p.E0
            D1.j r3 = r7.f5595l
            p.Q r4 = r7.f5596m
            x1.i r2 = r7.f5594k
            k0.C r1 = r7.f5593j
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f5592i = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f5591h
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
            java.lang.Object r10 = r9.f5592i
            r4 = r10
            M1.w r4 = (M1.InterfaceC0156w) r4
            p.D0 r10 = new p.D0
            p.Q r7 = r9.f5596m
            x1.i r5 = r9.f5594k
            D1.j r6 = r9.f5595l
            r8 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f5591h = r2
            k0.C r1 = r9.f5593j
            java.lang.Object r10 = Y.f.k(r1, r10, r9)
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
            p.E0 r1 = (p.E0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
