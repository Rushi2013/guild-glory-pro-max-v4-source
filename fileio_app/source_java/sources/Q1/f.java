package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2726h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2727i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Q1.h f2728j;

    public f(Q1.h r1, v1.d r2) {
            r0 = this;
            r0.f2728j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            Q1.f r0 = new Q1.f
            Q1.h r1 = r2.f2728j
            r0.<init>(r1, r4)
            r0.f2727i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f2726h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r5)
            goto L35
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            Y.d.o0(r5)
            java.lang.Object r5 = r4.f2727i
            O1.o r5 = (O1.o) r5
            r4.f2726h = r3
            Q1.h r1 = r4.f2728j
            r1.getClass()
            Q1.w r3 = new Q1.w
            r3.<init>(r5)
            java.lang.Object r5 = r1.c(r3, r4)
            if (r5 != r0) goto L31
            goto L32
        L31:
            r5 = r2
        L32:
            if (r5 != r0) goto L35
            return r0
        L35:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            O1.o r1 = (O1.o) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            Q1.f r1 = (Q1.f) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
