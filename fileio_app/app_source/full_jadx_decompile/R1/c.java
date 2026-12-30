package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c {

    /* renamed from: d  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2782d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2783e = null;
    private volatile java.lang.Object _next;
    private volatile java.lang.Object _prev;

    static {
            java.lang.String r0 = "_next"
            java.lang.Class<R1.c> r1 = R1.c.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            R1.c.f2782d = r0
            java.lang.String r0 = "_prev"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            R1.c.f2783e = r0
            return
    }

    public c(R1.s r1) {
            r0 = this;
            r0.<init>()
            r0._prev = r1
            return
    }

    public final void a() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.c.f2783e
            r1 = 0
            r0.lazySet(r2, r1)
            return
    }

    public final R1.c b() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.c.f2782d
            java.lang.Object r0 = r0.get(r2)
            R1.u r1 = R1.a.f2776b
            if (r0 != r1) goto Lc
            r0 = 0
            return r0
        Lc:
            R1.c r0 = (R1.c) r0
            return r0
    }

    public abstract boolean c();

    public final void d() {
            r6 = this;
            R1.c r0 = r6.b()
            if (r0 != 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.c.f2783e
            java.lang.Object r1 = r0.get(r6)
            R1.c r1 = (R1.c) r1
        Lf:
            if (r1 == 0) goto L1e
            boolean r2 = r1.c()
            if (r2 == 0) goto L1e
            java.lang.Object r1 = r0.get(r1)
            R1.c r1 = (R1.c) r1
            goto Lf
        L1e:
            R1.c r2 = r6.b()
            D1.i.b(r2)
        L25:
            boolean r3 = r2.c()
            if (r3 == 0) goto L34
            R1.c r3 = r2.b()
            if (r3 != 0) goto L32
            goto L34
        L32:
            r2 = r3
            goto L25
        L34:
            java.lang.Object r3 = r0.get(r2)
            r4 = r3
            R1.c r4 = (R1.c) r4
            if (r4 != 0) goto L3f
            r4 = 0
            goto L40
        L3f:
            r4 = r1
        L40:
            boolean r5 = r0.compareAndSet(r2, r3, r4)
            if (r5 == 0) goto L62
            if (r1 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.c.f2782d
            r0.set(r1, r2)
        L4d:
            boolean r0 = r2.c()
            if (r0 == 0) goto L59
            R1.c r0 = r2.b()
            if (r0 != 0) goto L7
        L59:
            if (r1 == 0) goto L61
            boolean r0 = r1.c()
            if (r0 != 0) goto L7
        L61:
            return
        L62:
            java.lang.Object r5 = r0.get(r2)
            if (r5 == r3) goto L40
            goto L34
    }
}
