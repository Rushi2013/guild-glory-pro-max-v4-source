package p;
/* renamed from: p.J  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0627J extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public D1.t f5624h;

    /* renamed from: i  reason: collision with root package name */
    public int f5625i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5626j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D1.t f5627k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5628l;

    public C0627J(D1.t r1, p.C0656l0 r2, v1.d r3) {
            r0 = this;
            r0.f5627k = r1
            r0.f5628l = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.J r0 = new p.J
            D1.t r1 = r3.f5627k
            p.l0 r2 = r3.f5628l
            r0.<init>(r1, r2, r5)
            r0.f5626j = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f5625i
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            D1.t r1 = r6.f5624h
            java.lang.Object r3 = r6.f5626j
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            Y.d.o0(r7)
            goto L50
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f5626j
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r3 = r7
        L23:
            D1.t r1 = r6.f5627k
            java.lang.Object r7 = r1.f943d
            boolean r4 = r7 instanceof p.C0672u
            if (r4 != 0) goto L56
            boolean r4 = r7 instanceof p.r
            if (r4 != 0) goto L56
            boolean r4 = r7 instanceof p.C0668s
            r5 = 0
            if (r4 == 0) goto L37
            p.s r7 = (p.C0668s) r7
            goto L38
        L37:
            r7 = r5
        L38:
            if (r7 == 0) goto L3d
            r3.invoke(r7)
        L3d:
            p.l0 r7 = r6.f5628l
            O1.b r7 = r7.f5818w
            if (r7 == 0) goto L53
            r6.f5626j = r3
            r6.f5624h = r1
            r6.f5625i = r2
            java.lang.Object r7 = r7.k(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = r7
            p.v r5 = (p.AbstractC0674v) r5
        L53:
            r1.f943d = r5
            goto L23
        L56:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.J r1 = (p.C0627J) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
