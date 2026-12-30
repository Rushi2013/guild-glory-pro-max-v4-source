package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7941h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ y.m f7942i;

    public l(y.m r1, v1.d r2) {
            r0 = this;
            r0.f7942i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            y.l r0 = new y.l
            y.m r1 = r2.f7942i
            r0.<init>(r1, r4)
            r0.f7941h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f7941h
            M1.w r6 = (M1.InterfaceC0156w) r6
            y.m r0 = r5.f7942i
            java.util.concurrent.atomic.AtomicReference r1 = r0.f7943a
            r2 = 0
            java.lang.Object r1 = r1.getAndSet(r2)
            M1.U r1 = (M1.U) r1
            java.util.concurrent.atomic.AtomicReference r3 = r0.f7943a
            y.k r4 = new y.k
            r4.<init>(r1, r0, r2)
            r0 = 3
            r1 = 0
            M1.k0 r6 = M1.AbstractC0157x.p(r6, r2, r1, r4, r0)
        L1f:
            boolean r0 = r3.compareAndSet(r2, r6)
            if (r0 == 0) goto L27
            r1 = 1
            goto L2d
        L27:
            java.lang.Object r0 = r3.get()
            if (r0 == 0) goto L1f
        L2d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            y.l r1 = (y.l) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
