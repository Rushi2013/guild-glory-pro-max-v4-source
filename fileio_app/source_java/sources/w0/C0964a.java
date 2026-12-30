package w0;
/* renamed from: w0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0964a extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7721h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ w0.f f7722i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f7723j;

    public C0964a(w0.f r1, java.lang.Runnable r2, v1.d r3) {
            r0 = this;
            r0.f7722i = r1
            r0.f7723j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            w0.a r3 = new w0.a
            w0.f r0 = r2.f7722i
            java.lang.Runnable r1 = r2.f7723j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f7721h
            r1.m r2 = r1.C0871m.f7018a
            w0.f r3 = r5.f7722i
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            Y.d.o0(r6)
            goto L2f
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            Y.d.o0(r6)
            A0.q r6 = r3.f7749e
            r5.f7721h = r4
            float r1 = r6.f271b
            r4 = 0
            float r4 = r4 - r1
            java.lang.Object r6 = r6.b(r4, r5)
            if (r6 != r0) goto L2b
            goto L2c
        L2b:
            r6 = r2
        L2c:
            if (r6 != r0) goto L2f
            return r0
        L2f:
            w0.k r6 = r3.f7747c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.j0 r6 = r6.f7758a
            r6.setValue(r0)
            java.lang.Runnable r6 = r5.f7723j
            r6.run()
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w0.a r1 = (w0.C0964a) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
