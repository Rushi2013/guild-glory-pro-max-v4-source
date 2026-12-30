package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class W extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6717h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f6718i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ r0.X f6719j;

    public W(r0.X r1, v1.d r2) {
            r0 = this;
            r0.f6719j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            r0.W r0 = new r0.W
            r0.X r1 = r2.f6719j
            r0.<init>(r1, r4)
            r0.f6718i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f6717h
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L11:
            java.lang.Object r0 = r6.f6718i
            r0.y0 r0 = (r0.C0856y0) r0
            Y.d.o0(r7)
            goto L54
        L19:
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f6718i
            r0.y0 r7 = (r0.C0856y0) r7
            r6.f6718i = r7
            r0.X r1 = r6.f6719j
            r6.f6717h = r2
            M1.f r3 = new M1.f
            v1.d r4 = Y.h.w(r6)
            r3.<init>(r2, r4)
            r3.q()
            F0.z r2 = r1.f6721e
            F0.t r4 = r2.f1292a
            r4.h()
            F0.E r5 = new F0.E
            r5.<init>(r2, r4)
            java.util.concurrent.atomic.AtomicReference r2 = r2.f1293b
            r2.set(r5)
            A.y r2 = new A.y
            r4 = 29
            r2.<init>(r7, r4, r1)
            r3.t(r2)
            java.lang.Object r7 = r3.p()
            if (r7 != r0) goto L54
            return r0
        L54:
            M1.o r7 = new M1.o
            r7.<init>()
            throw r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.y0 r1 = (r0.C0856y0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            r0.W r1 = (r0.W) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
