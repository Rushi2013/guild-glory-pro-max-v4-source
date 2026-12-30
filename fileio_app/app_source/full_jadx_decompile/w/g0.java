package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public G.InterfaceC0088c0 f7549h;

    /* renamed from: i  reason: collision with root package name */
    public int f7550i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f7551j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ boolean f7552k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f7553l;

    public g0(G.InterfaceC0088c0 r1, boolean r2, q.C0735i r3, v1.d r4) {
            r0 = this;
            r0.f7551j = r1
            r0.f7552k = r2
            r0.f7553l = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            w.g0 r4 = new w.g0
            boolean r0 = r3.f7552k
            q.i r1 = r3.f7553l
            G.c0 r2 = r3.f7551j
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f7550i
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            G.c0 r0 = r4.f7549h
            Y.d.o0(r5)
            goto L43
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            Y.d.o0(r5)
            G.c0 r5 = r4.f7551j
            java.lang.Object r1 = r5.getValue()
            q.k r1 = (q.C0737k) r1
            if (r1 == 0) goto L48
            boolean r3 = r4.f7552k
            if (r3 == 0) goto L2e
            q.l r3 = new q.l
            r3.<init>(r1)
            goto L33
        L2e:
            q.j r3 = new q.j
            r3.<init>(r1)
        L33:
            q.i r1 = r4.f7553l
            if (r1 == 0) goto L44
            r4.f7549h = r5
            r4.f7550i = r2
            java.lang.Object r1 = r1.a(r3, r4)
            if (r1 != r0) goto L42
            return r0
        L42:
            r0 = r5
        L43:
            r5 = r0
        L44:
            r0 = 0
            r5.setValue(r0)
        L48:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.g0 r1 = (w.g0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
