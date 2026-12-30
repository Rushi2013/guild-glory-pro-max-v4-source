package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f3h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ A.Z f5j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ w.Z f6k;

    public A(A.Z r1, w.Z r2, v1.d r3) {
            r0 = this;
            r0.f5j = r1
            r0.f6k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            A.A r0 = new A.A
            A.Z r1 = r3.f5j
            w.Z r2 = r3.f6k
            r0.<init>(r1, r2, r5)
            r0.f4i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f3h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r8)
            goto L3f
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            Y.d.o0(r8)
            java.lang.Object r8 = r7.f4i
            k0.C r8 = (k0.C0392C) r8
            A.l r1 = new A.l
            r8.getClass()
            q0.D r3 = q0.AbstractC0754f.t(r8)
            r0.W0 r3 = r3.f6117v
            r1.<init>()
            r1.f166e = r3
            A.z r3 = new A.z
            r4 = 0
            A.Z r5 = r7.f5j
            w.Z r6 = r7.f6k
            r3.<init>(r5, r1, r6, r4)
            r7.f3h = r2
            java.lang.Object r8 = Y.f.k(r8, r3, r7)
            if (r8 != r0) goto L3f
            return r0
        L3f:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            A.A r1 = (A.A) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
