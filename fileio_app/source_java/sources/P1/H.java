package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H extends Q1.d {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2504a = null;
    private volatile java.lang.Object _state;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_state"
            java.lang.Class<P1.H> r2 = P1.H.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            P1.H.f2504a = r0
            return
    }

    @Override // Q1.d
    public final boolean a(Q1.b r2) {
            r1 = this;
            P1.G r2 = (P1.G) r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = P1.H.f2504a
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto Lc
            r2 = 0
            goto L12
        Lc:
            R1.u r0 = P1.w.f2576b
            r2.set(r1, r0)
            r2 = 1
        L12:
            return r2
    }

    @Override // Q1.d
    public final v1.d[] b(Q1.b r2) {
            r1 = this;
            P1.G r2 = (P1.G) r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = P1.H.f2504a
            r0 = 0
            r2.set(r1, r0)
            v1.d[] r2 = Q1.c.f2720a
            return r2
    }
}
