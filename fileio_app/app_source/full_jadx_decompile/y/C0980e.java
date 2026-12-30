package y;
/* renamed from: y.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0980e extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7927h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7928i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ O0.g f7929j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ y.C0981f f7930k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ y.u f7931l;

    public C0980e(O0.g r1, y.C0981f r2, y.u r3, v1.d r4) {
            r0 = this;
            r0.f7929j = r1
            r0.f7930k = r2
            r0.f7931l = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            y.e r0 = new y.e
            y.u r1 = r4.f7931l
            O0.g r2 = r4.f7929j
            y.f r3 = r4.f7930k
            r0.<init>(r2, r3, r1, r6)
            r0.f7928i = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f7927h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L11:
            Y.d.o0(r10)
            goto L33
        L15:
            Y.d.o0(r10)
            java.lang.Object r10 = r9.f7928i
            r4 = r10
            r0.X r4 = (r0.X) r4
            y.d r10 = new y.d
            O0.g r5 = r9.f7929j
            y.f r6 = r9.f7930k
            y.u r7 = r9.f7931l
            r8 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f7927h = r2
            java.lang.Object r10 = M1.AbstractC0157x.d(r10, r9)
            if (r10 != r0) goto L33
            return r0
        L33:
            M1.o r10 = new M1.o
            r10.<init>()
            throw r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.X r1 = (r0.X) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            y.e r1 = (y.C0980e) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
