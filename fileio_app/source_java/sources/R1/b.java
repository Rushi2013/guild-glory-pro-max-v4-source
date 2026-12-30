package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b extends R1.o {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2781a = null;
    private volatile java.lang.Object _consensus;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_consensus"
            java.lang.Class<R1.b> r2 = R1.b.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            R1.b.f2781a = r0
            return
    }

    public b() {
            r1 = this;
            r1.<init>()
            R1.u r0 = R1.a.f2775a
            r1._consensus = r0
            return
    }

    @Override // R1.o
    public final java.lang.Object a(java.lang.Object r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.b.f2781a
            java.lang.Object r1 = r0.get(r4)
            R1.u r2 = R1.a.f2775a
            if (r1 != r2) goto L28
            R1.u r3 = r4.c(r5)
            java.lang.Object r1 = r0.get(r4)
            if (r1 == r2) goto L15
            goto L28
        L15:
            boolean r1 = r0.compareAndSet(r4, r2, r3)
            if (r1 == 0) goto L1d
            r1 = r3
            goto L28
        L1d:
            java.lang.Object r1 = r0.get(r4)
            if (r1 == r2) goto L15
            java.lang.Object r0 = r0.get(r4)
            r1 = r0
        L28:
            r4.b(r5, r1)
            return r1
    }

    public abstract void b(java.lang.Object r1, java.lang.Object r2);

    public abstract R1.u c(java.lang.Object r1);
}
