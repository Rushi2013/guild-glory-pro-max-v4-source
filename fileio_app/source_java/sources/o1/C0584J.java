package o1;
/* renamed from: o1.J  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0584J extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5340h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5341i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5342j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5343k;

    public C0584J(q1.C0779f r1, kotlin.jvm.functions.Function1 r2, v1.d r3) {
            r0 = this;
            r0.f5342j = r1
            r0.f5343k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            o1.J r0 = new o1.J
            q1.f r1 = r3.f5342j
            kotlin.jvm.functions.Function1 r2 = r3.f5343k
            r0.<init>(r1, r2, r5)
            r0.f5341i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f5340h
            q1.f r2 = r8.f5342j
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L14
            java.lang.Object r1 = r8.f5341i
            M1.w r1 = (M1.InterfaceC0156w) r1
            Y.d.o0(r9)
            goto L54
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            Y.d.o0(r9)
            java.lang.Object r9 = r8.f5341i
            M1.w r9 = (M1.InterfaceC0156w) r9
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r2.f6372d
            r1.requestHonorRefresh()
            r2.k()
            boolean r1 = r2.f6374f
            if (r1 == 0) goto L30
            goto L40
        L30:
            r2.f6374f = r4
            i1.a r1 = androidx.lifecycle.J.g(r2)
            q1.e r5 = new q1.e
            r5.<init>(r2, r3)
            r6 = 3
            r7 = 0
            M1.AbstractC0157x.p(r1, r3, r7, r5, r6)
        L40:
            r1 = r9
        L41:
            boolean r9 = M1.AbstractC0157x.m(r1)
            if (r9 == 0) goto L6d
            r8.f5341i = r1
            r8.f5340h = r4
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r9 = M1.AbstractC0157x.e(r5, r8)
            if (r9 != r0) goto L54
            return r0
        L54:
            boolean r9 = p1.AbstractC0718r.g()
            if (r9 == 0) goto L60
            boolean r9 = p1.AbstractC0718r.j()
            if (r9 != 0) goto L41
        L60:
            r2.g()
            p1.y r9 = new p1.y
            r9.<init>(r3)
            kotlin.jvm.functions.Function1 r0 = r8.f5343k
            r0.invoke(r9)
        L6d:
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.J r1 = (o1.C0584J) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
