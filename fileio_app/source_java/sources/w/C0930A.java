package w;
/* renamed from: w.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0930A extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7357h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f7358i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7359j;

    public C0930A(k0.C0392C r1, A.b0 r2, v1.d r3) {
            r0 = this;
            r0.f7358i = r1
            r0.f7359j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            w.A r3 = new w.A
            k0.C r0 = r2.f7358i
            A.b0 r1 = r2.f7359j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f7357h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r5)
            goto L2b
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            Y.d.o0(r5)
            w.l r5 = new w.l
            A.b0 r1 = r4.f7359j
            r3 = 1
            r5.<init>(r1, r3)
            r4.f7357h = r2
            k0.C r1 = r4.f7358i
            java.lang.Object r5 = p.U0.d(r1, r5, r4)
            if (r5 != r0) goto L2b
            return r0
        L2b:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.A r1 = (w.C0930A) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
