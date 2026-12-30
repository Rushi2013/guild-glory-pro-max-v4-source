package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7951h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ y.u f7952i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ y.C0980e f7953j;

    public t(y.u r1, y.C0980e r2, v1.d r3) {
            r0 = this;
            r0.f7952i = r1
            r0.f7953j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            y.t r3 = new y.t
            y.e r0 = r2.f7953j
            y.u r1 = r2.f7952i
            r3.<init>(r1, r0, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f7951h
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L11:
            Y.d.o0(r4)
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L1a:
            Y.d.o0(r4)
            r3.f7951h = r2
            y.e r4 = r3.f7953j
            y.u r1 = r3.f7952i
            r0.H0.a(r1, r4, r3)
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            y.t r1 = (y.t) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
