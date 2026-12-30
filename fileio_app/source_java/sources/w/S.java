package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7429h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f7430i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f7431j;

    public S(k0.C0392C r1, w.Z r2, v1.d r3) {
            r0 = this;
            r0.f7430i = r1
            r0.f7431j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            w.S r3 = new w.S
            k0.C r0 = r2.f7430i
            w.Z r1 = r2.f7431j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f7429h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r5)
            goto L31
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            Y.d.o0(r5)
            r4.f7429h = r3
            w.W r5 = new w.W
            r1 = 0
            w.Z r3 = r4.f7431j
            r5.<init>(r3, r1)
            k0.C r1 = r4.f7430i
            java.lang.Object r5 = Y.f.k(r1, r5, r4)
            if (r5 != r0) goto L2d
            goto L2e
        L2d:
            r5 = r2
        L2e:
            if (r5 != r0) goto L31
            return r0
        L31:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.S r1 = (w.S) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
