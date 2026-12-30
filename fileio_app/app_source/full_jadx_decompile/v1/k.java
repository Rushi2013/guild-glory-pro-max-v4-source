package v1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k implements v1.d, x1.d {

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f7355e = null;

    /* renamed from: d  reason: collision with root package name */
    public final v1.d f7356d;
    private volatile java.lang.Object result;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "result"
            java.lang.Class<v1.k> r2 = v1.k.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            v1.k.f7355e = r0
            return
    }

    public k(v1.d r1, w1.a r2) {
            r0 = this;
            r0.<init>()
            r0.f7356d = r1
            r0.result = r2
            return
    }

    public final java.lang.Object a() {
            r4 = this;
            java.lang.Object r0 = r4.result
            w1.a r1 = w1.a.f7764e
            if (r0 != r1) goto L1b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = v1.k.f7355e
            w1.a r3 = w1.a.f7763d
        La:
            boolean r0 = r2.compareAndSet(r4, r1, r3)
            if (r0 == 0) goto L13
            w1.a r0 = w1.a.f7763d
            return r0
        L13:
            java.lang.Object r0 = r2.get(r4)
            if (r0 == r1) goto La
            java.lang.Object r0 = r4.result
        L1b:
            w1.a r1 = w1.a.f7765f
            if (r0 != r1) goto L22
            w1.a r0 = w1.a.f7763d
            goto L26
        L22:
            boolean r1 = r0 instanceof r1.C0867i
            if (r1 != 0) goto L27
        L26:
            return r0
        L27:
            r1.i r0 = (r1.C0867i) r0
            java.lang.Throwable r0 = r0.f7013d
            throw r0
    }

    @Override // x1.d
    public final x1.d h() {
            r2 = this;
            v1.d r0 = r2.f7356d
            boolean r1 = r0 instanceof x1.d
            if (r1 == 0) goto L9
            x1.d r0 = (x1.d) r0
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.d r0 = r1.f7356d
            v1.i r0 = r0.l()
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r5) {
            r4 = this;
        L0:
            java.lang.Object r0 = r4.result
            w1.a r1 = w1.a.f7764e
            if (r0 != r1) goto L16
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = v1.k.f7355e
        L8:
            boolean r0 = r2.compareAndSet(r4, r1, r5)
            if (r0 == 0) goto Lf
            return
        Lf:
            java.lang.Object r0 = r2.get(r4)
            if (r0 == r1) goto L8
            goto L0
        L16:
            w1.a r1 = w1.a.f7763d
            if (r0 != r1) goto L31
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = v1.k.f7355e
            w1.a r2 = w1.a.f7765f
        L1e:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L2a
            v1.d r0 = r4.f7356d
            r0.r(r5)
            return
        L2a:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L1e
            goto L0
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Already resumed"
            r5.<init>(r0)
            throw r5
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SafeContinuation for "
            r0.<init>(r1)
            v1.d r1 = r2.f7356d
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
