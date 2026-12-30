package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B extends R1.r {

    /* renamed from: h  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f1953h = null;
    private volatile int _decision;

    static {
            java.lang.Class<M1.B> r0 = M1.B.class
            java.lang.String r1 = "_decision"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            M1.B.f1953h = r0
            return
    }

    @Override // R1.r, M1.d0
    public final void B(java.lang.Object r1) {
            r0 = this;
            r0.D(r1)
            return
    }

    @Override // R1.r, M1.d0
    public final void D(java.lang.Object r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M1.B.f1953h
            int r1 = r0.get(r3)
            if (r1 == 0) goto L22
            r0 = 1
            if (r1 != r0) goto L1a
            v1.d r0 = r3.f2813g
            v1.d r0 = Y.h.w(r0)
            java.lang.Object r4 = M1.AbstractC0157x.q(r4)
            r1 = 0
            R1.a.h(r0, r4, r1)
            return
        L1a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Already resumed"
            r4.<init>(r0)
            throw r4
        L22:
            r1 = 0
            r2 = 2
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L0
            return
    }
}
