package M1;
/* renamed from: M1.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0142h extends M1.W {

    /* renamed from: h  reason: collision with root package name */
    public final M1.C0140f f2010h;

    public C0142h(M1.C0140f r1) {
            r0 = this;
            r0.<init>()
            r0.f2010h = r1
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.k(r1)
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // M1.Y
    public final void k(java.lang.Throwable r7) {
            r6 = this;
            M1.d0 r7 = r6.j()
            M1.f r0 = r6.f2010h
            java.lang.Throwable r7 = r0.o(r7)
            boolean r1 = r0.v()
            if (r1 != 0) goto L11
            goto L42
        L11:
            v1.d r1 = r0.f2006g
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            D1.i.c(r1, r2)
            R1.g r1 = (R1.g) r1
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = R1.g.f2787k
            java.lang.Object r3 = r2.get(r1)
            R1.u r4 = R1.a.f2778d
            boolean r5 = D1.i.a(r3, r4)
            if (r5 == 0) goto L36
        L28:
            boolean r3 = r2.compareAndSet(r1, r4, r7)
            if (r3 == 0) goto L2f
            goto L4e
        L2f:
            java.lang.Object r3 = r2.get(r1)
            if (r3 == r4) goto L28
            goto L1a
        L36:
            boolean r4 = r3 instanceof java.lang.Throwable
            if (r4 == 0) goto L3b
            goto L4e
        L3b:
            r4 = 0
            boolean r4 = r2.compareAndSet(r1, r3, r4)
            if (r4 == 0) goto L4f
        L42:
            r0.C(r7)
            boolean r7 = r0.v()
            if (r7 != 0) goto L4e
            r0.m()
        L4e:
            return
        L4f:
            java.lang.Object r4 = r2.get(r1)
            if (r4 == r3) goto L3b
            goto L1a
    }
}
