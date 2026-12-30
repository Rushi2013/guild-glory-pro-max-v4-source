package w;
/* renamed from: w.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0932C extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7364h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7365i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f7366j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7367k;

    public C0932C(w.Z r1, A.b0 r2, v1.d r3) {
            r0 = this;
            r0.f7366j = r1
            r0.f7367k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            w.C r0 = new w.C
            w.Z r1 = r3.f7366j
            A.b0 r2 = r3.f7367k
            r0.<init>(r1, r2, r5)
            r0.f7365i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f7364h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r7)
            goto L2f
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L15:
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f7365i
            k0.C r7 = (k0.C0392C) r7
            w.B r1 = new w.B
            A.b0 r3 = r6.f7367k
            r4 = 0
            w.Z r5 = r6.f7366j
            r1.<init>(r7, r5, r3, r4)
            r6.f7364h = r2
            java.lang.Object r7 = M1.AbstractC0157x.d(r1, r6)
            if (r7 != r0) goto L2f
            return r0
        L2f:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.C r1 = (w.C0932C) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
