package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f123h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f124i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f125j;

    public d0(w.Z r1, v1.d r2) {
            r0 = this;
            r0.f125j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            A.d0 r0 = new A.d0
            w.Z r1 = r2.f125j
            r0.<init>(r1, r4)
            r0.f124i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f123h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r6)
            goto L33
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f124i
            k0.C r6 = (k0.C0392C) r6
            r5.f123h = r3
            w.U r1 = new w.U
            r3 = 0
            w.Z r4 = r5.f125j
            r1.<init>(r6, r4, r3)
            java.lang.Object r6 = M1.AbstractC0157x.d(r1, r5)
            if (r6 != r0) goto L2f
            goto L30
        L2f:
            r6 = r2
        L30:
            if (r6 != r0) goto L33
            return r0
        L33:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            A.d0 r1 = (A.d0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
