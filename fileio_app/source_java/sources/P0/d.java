package P0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends F1.a {

    /* renamed from: j  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2471j;

    /* renamed from: k  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2472k;

    /* renamed from: l  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2473l;

    /* renamed from: m  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2474m;

    /* renamed from: n  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2475n;

    public d(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1, java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5) {
            r0 = this;
            r0.<init>()
            r0.f2471j = r1
            r0.f2472k = r2
            r0.f2473l = r3
            r0.f2474m = r4
            r0.f2475n = r5
            return
    }

    @Override // F1.a
    public final void X(P0.f r2, P0.f r3) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = r1.f2472k
            r0.lazySet(r2, r3)
            return
    }

    @Override // F1.a
    public final void Y(P0.f r2, java.lang.Thread r3) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = r1.f2471j
            r0.lazySet(r2, r3)
            return
    }

    @Override // F1.a
    public final boolean p(P0.g r4, P0.c r5) {
            r3 = this;
            P0.c r0 = P0.c.f2469b
        L2:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = r3.f2474m
            boolean r2 = r1.compareAndSet(r4, r5, r0)
            if (r2 == 0) goto Lc
            r4 = 1
            goto L13
        Lc:
            java.lang.Object r1 = r1.get(r4)
            if (r1 == r5) goto L2
            r4 = 0
        L13:
            return r4
    }

    @Override // F1.a
    public final boolean q(P0.g r3, java.lang.Object r4, java.lang.Object r5) {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = r2.f2475n
            boolean r1 = r0.compareAndSet(r3, r4, r5)
            if (r1 == 0) goto La
            r3 = 1
            goto L11
        La:
            java.lang.Object r0 = r0.get(r3)
            if (r0 == r4) goto L0
            r3 = 0
        L11:
            return r3
    }

    @Override // F1.a
    public final boolean r(P0.g r3, P0.f r4, P0.f r5) {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = r2.f2473l
            boolean r1 = r0.compareAndSet(r3, r4, r5)
            if (r1 == 0) goto La
            r3 = 1
            goto L11
        La:
            java.lang.Object r0 = r0.get(r3)
            if (r0 == r4) goto L0
            r3 = 0
        L11:
            return r3
    }
}
