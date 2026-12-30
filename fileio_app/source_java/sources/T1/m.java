package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: b  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2944b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2945c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2946d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2947e = null;

    /* renamed from: a  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceArray f2948a;
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile java.lang.Object lastScheduledTask;
    private volatile int producerIndex;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "lastScheduledTask"
            java.lang.Class<T1.m> r2 = T1.m.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            T1.m.f2944b = r0
            java.lang.String r0 = "producerIndex"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            T1.m.f2945c = r0
            java.lang.String r0 = "consumerIndex"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            T1.m.f2946d = r0
            java.lang.String r0 = "blockingTasksInBuffer"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            T1.m.f2947e = r0
            return
    }

    public m() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReferenceArray r0 = new java.util.concurrent.atomic.AtomicReferenceArray
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            r2.f2948a = r0
            return
    }

    public final T1.h a(T1.h r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = T1.m.f2945c
            int r1 = r0.get(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = T1.m.f2946d
            int r2 = r2.get(r4)
            int r1 = r1 - r2
            r2 = 127(0x7f, float:1.78E-43)
            if (r1 != r2) goto L12
            return r5
        L12:
            T1.i r1 = r5.f2932e
            int r1 = r1.f2933a
            r3 = 1
            if (r1 != r3) goto L1e
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = T1.m.f2947e
            r1.incrementAndGet(r4)
        L1e:
            int r1 = r0.get(r4)
            r1 = r1 & r2
        L23:
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r4.f2948a
            java.lang.Object r3 = r2.get(r1)
            if (r3 == 0) goto L2f
            java.lang.Thread.yield()
            goto L23
        L2f:
            r2.lazySet(r1, r5)
            r0.incrementAndGet(r4)
            r5 = 0
            return r5
    }

    public final T1.h b() {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = T1.m.f2946d
            int r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = T1.m.f2945c
            int r2 = r2.get(r5)
            int r2 = r1 - r2
            r3 = 0
            if (r2 != 0) goto L12
            return r3
        L12:
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r4 = r1 + 1
            boolean r0 = r0.compareAndSet(r5, r1, r4)
            if (r0 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r5.f2948a
            java.lang.Object r0 = r0.getAndSet(r2, r3)
            T1.h r0 = (T1.h) r0
            if (r0 != 0) goto L27
            goto L0
        L27:
            T1.i r1 = r0.f2932e
            int r1 = r1.f2933a
            r2 = 1
            if (r1 != r2) goto L33
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = T1.m.f2947e
            r1.decrementAndGet(r5)
        L33:
            return r0
    }

    public final T1.h c(int r6, boolean r7) {
            r5 = this;
            r6 = r6 & 127(0x7f, float:1.78E-43)
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r5.f2948a
            java.lang.Object r1 = r0.get(r6)
            T1.h r1 = (T1.h) r1
            r2 = 0
            if (r1 == 0) goto L2c
            T1.i r3 = r1.f2932e
            int r3 = r3.f2933a
            r4 = 1
            if (r3 != r4) goto L15
            goto L16
        L15:
            r4 = 0
        L16:
            if (r4 != r7) goto L2c
        L18:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L26
            if (r7 == 0) goto L25
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = T1.m.f2947e
            r6.decrementAndGet(r5)
        L25:
            return r1
        L26:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L18
        L2c:
            return r2
    }
}
