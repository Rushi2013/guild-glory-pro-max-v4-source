package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f14f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f16h;

    public D(kotlin.jvm.functions.Function1 r1, v1.d r2) {
            r0 = this;
            r0.f16h = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            A.D r0 = new A.D
            kotlin.jvm.functions.Function1 r1 = r2.f16h
            r0.<init>(r1, r4)
            r0.f15g = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f14f
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f15g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            Y.d.o0(r5)
            java.lang.Object r5 = r4.f15g
            k0.A r5 = (k0.C0390A) r5
            r1 = r5
        L21:
            k0.j r5 = k0.EnumC0402j.f4446d
            r4.f15g = r1
            r4.f14f = r2
            java.lang.Object r5 = r1.a(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            k0.i r5 = (k0.C0401i) r5
            boolean r5 = F1.a.P(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            kotlin.jvm.functions.Function1 r3 = r4.f16h
            r3.invoke(r5)
            goto L21
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            A.D r1 = (A.D) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
