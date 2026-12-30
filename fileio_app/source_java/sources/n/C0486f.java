package n;
/* renamed from: n.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0486f extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5030h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5031i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q.C0737k f5032j;

    public C0486f(n.C0498s r1, q.C0737k r2, v1.d r3) {
            r0 = this;
            r0.f5031i = r1
            r0.f5032j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            n.f r3 = new n.f
            n.s r0 = r2.f5031i
            q.k r1 = r2.f5032j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f5030h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r5)
            goto L2e
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            Y.d.o0(r5)
            n.s r5 = r4.f5031i
            q.i r5 = r5.f5111s
            if (r5 == 0) goto L2e
            q.l r1 = new q.l
            q.k r3 = r4.f5032j
            r1.<init>(r3)
            r4.f5030h = r2
            java.lang.Object r5 = r5.a(r1, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.f r1 = (n.C0486f) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
