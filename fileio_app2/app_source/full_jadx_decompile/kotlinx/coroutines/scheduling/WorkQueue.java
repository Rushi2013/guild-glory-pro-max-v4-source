package kotlinx.coroutines.scheduling;
/* compiled from: WorkQueue.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001aH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u0015H\u0002J\u0016\u0010#\u001a\u0004\u0018\u00010\u00072\n\u0010$\u001a\u00060\tj\u0002`%H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0015H\u0002J\"\u0010(\u001a\u00020)2\n\u0010$\u001a\u00060\tj\u0002`%2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070+J$\u0010,\u001a\u00020)2\n\u0010$\u001a\u00060\tj\u0002`%2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070+H\u0002J\u000e\u0010-\u001a\u00020\u0018*\u0004\u0018\u00010\u0007H\u0002R\t\u0010\u0003\u001a\u00020\u0004X\u0082\u0004R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\t\u0010\f\u001a\u00020\u0004X\u0082\u0004R\u0011\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000eX\u0082\u0004R\t\u0010\u000f\u001a\u00020\u0004X\u0082\u0004R\u0014\u0010\u0010\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006."}, d2 = {"Lkotlinx/coroutines/scheduling/WorkQueue;", "", "()V", "blockingTasksInBuffer", "Lkotlinx/atomicfu/AtomicInt;", "buffer", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Lkotlinx/coroutines/scheduling/Task;", "bufferSize", "", "getBufferSize", "()I", "consumerIndex", "lastScheduledTask", "Lkotlinx/atomicfu/AtomicRef;", "producerIndex", "size", "getSize$kotlinx_coroutines_core", "add", "task", "fair", "", "addLast", "offloadAllWorkTo", "", "globalQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "poll", "pollBlocking", "pollBuffer", "pollCpu", "pollTo", "queue", "pollWithExclusiveMode", "onlyBlocking", "stealWithExclusiveMode", "stealingMode", "Lkotlinx/coroutines/scheduling/StealingMode;", "tryExtractFromTheMiddle", "index", "trySteal", "", "stolenTaskRef", "Lkotlin/jvm/internal/Ref$ObjectRef;", "tryStealLastScheduled", "decrementIfBlocking", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class WorkQueue {
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater blockingTasksInBuffer$FU = null;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater consumerIndex$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater lastScheduledTask$FU = null;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater producerIndex$FU = null;
    @kotlin.jvm.Volatile
    private volatile int blockingTasksInBuffer;
    private final java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.Task> buffer;
    @kotlin.jvm.Volatile
    private volatile int consumerIndex;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object lastScheduledTask;
    @kotlin.jvm.Volatile
    private volatile int producerIndex;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "lastScheduledTask"
            java.lang.Class<kotlinx.coroutines.scheduling.WorkQueue> r2 = kotlinx.coroutines.scheduling.WorkQueue.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU = r0
            java.lang.String r0 = "producerIndex"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU = r0
            java.lang.String r0 = "consumerIndex"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            kotlinx.coroutines.scheduling.WorkQueue.consumerIndex$FU = r0
            java.lang.String r0 = "blockingTasksInBuffer"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$FU = r0
            return
    }

    public WorkQueue() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReferenceArray r0 = new java.util.concurrent.atomic.AtomicReferenceArray
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            r2.buffer = r0
            return
    }

    public static /* synthetic */ kotlinx.coroutines.scheduling.Task add$default(kotlinx.coroutines.scheduling.WorkQueue r0, kotlinx.coroutines.scheduling.Task r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            kotlinx.coroutines.scheduling.Task r0 = r0.add(r1, r2)
            return r0
    }

    private final kotlinx.coroutines.scheduling.Task addLast(kotlinx.coroutines.scheduling.Task r4) {
            r3 = this;
            int r0 = r3.getBufferSize()
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 != r1) goto L9
            return r4
        L9:
            kotlinx.coroutines.scheduling.TaskContext r0 = r4.taskContext
            int r0 = r0.getTaskMode()
            r2 = 1
            if (r0 != r2) goto L17
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$FU
            r0.incrementAndGet(r3)
        L17:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU
            int r0 = r0.get(r3)
            r0 = r0 & r1
        L1e:
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.Task> r1 = r3.buffer
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L2a
            java.lang.Thread.yield()
            goto L1e
        L2a:
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.Task> r1 = r3.buffer
            r1.lazySet(r0, r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU
            r4.incrementAndGet(r3)
            r4 = 0
            return r4
    }

    private final void decrementIfBlocking(kotlinx.coroutines.scheduling.Task r2) {
            r1 = this;
            if (r2 == 0) goto L20
            kotlinx.coroutines.scheduling.TaskContext r2 = r2.taskContext
            int r2 = r2.getTaskMode()
            r0 = 1
            if (r2 != r0) goto L20
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$FU
            int r2 = r2.decrementAndGet(r1)
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L20
            if (r2 < 0) goto L1a
            goto L20
        L1a:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L20:
            return
    }

    private final int getBufferSize() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU
            int r0 = r0.get(r2)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.scheduling.WorkQueue.consumerIndex$FU
            int r1 = r1.get(r2)
            int r0 = r0 - r1
            return r0
    }

    private final kotlinx.coroutines.scheduling.Task pollBuffer() {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.consumerIndex$FU
            int r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU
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
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.Task> r0 = r5.buffer
            java.lang.Object r0 = r0.getAndSet(r2, r3)
            kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
            if (r0 != 0) goto L27
            goto L0
        L27:
            r5.decrementIfBlocking(r0)
            return r0
    }

    private final boolean pollTo(kotlinx.coroutines.scheduling.GlobalQueue r2) {
            r1 = this;
            kotlinx.coroutines.scheduling.Task r0 = r1.pollBuffer()
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            r2.addLast(r0)
            r2 = 1
            return r2
    }

    private final kotlinx.coroutines.scheduling.Task pollWithExclusiveMode(boolean r6) {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU
            java.lang.Object r1 = r0.get(r5)
            kotlinx.coroutines.scheduling.Task r1 = (kotlinx.coroutines.scheduling.Task) r1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L20
        Lc:
            kotlinx.coroutines.scheduling.TaskContext r3 = r1.taskContext
            int r3 = r3.getTaskMode()
            r4 = 1
            if (r3 != r4) goto L16
            goto L17
        L16:
            r4 = 0
        L17:
            if (r4 != r6) goto L20
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r5, r1, r2)
            if (r0 == 0) goto L0
            return r1
        L20:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.consumerIndex$FU
            int r0 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU
            int r1 = r1.get(r5)
        L2c:
            if (r0 == r1) goto L42
            if (r6 == 0) goto L39
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$FU
            int r3 = r3.get(r5)
            if (r3 != 0) goto L39
            return r2
        L39:
            int r1 = r1 + (-1)
            kotlinx.coroutines.scheduling.Task r3 = r5.tryExtractFromTheMiddle(r1, r6)
            if (r3 == 0) goto L2c
            return r3
        L42:
            return r2
    }

    private final kotlinx.coroutines.scheduling.Task stealWithExclusiveMode(int r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.consumerIndex$FU
            int r0 = r0.get(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.scheduling.WorkQueue.producerIndex$FU
            int r1 = r1.get(r4)
            r2 = 1
            if (r5 != r2) goto L10
            goto L11
        L10:
            r2 = 0
        L11:
            r5 = 0
            if (r0 == r1) goto L2a
            if (r2 == 0) goto L1f
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$FU
            int r3 = r3.get(r4)
            if (r3 != 0) goto L1f
            return r5
        L1f:
            int r5 = r0 + 1
            kotlinx.coroutines.scheduling.Task r0 = r4.tryExtractFromTheMiddle(r0, r2)
            if (r0 != 0) goto L29
            r0 = r5
            goto L11
        L29:
            return r0
        L2a:
            return r5
    }

    private final kotlinx.coroutines.scheduling.Task tryExtractFromTheMiddle(int r5, boolean r6) {
            r4 = this;
            r5 = r5 & 127(0x7f, float:1.78E-43)
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.Task> r0 = r4.buffer
            java.lang.Object r0 = r0.get(r5)
            kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
            r1 = 0
            if (r0 == 0) goto L2a
            kotlinx.coroutines.scheduling.TaskContext r2 = r0.taskContext
            int r2 = r2.getTaskMode()
            r3 = 1
            if (r2 != r3) goto L17
            goto L18
        L17:
            r3 = 0
        L18:
            if (r3 != r6) goto L2a
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.Task> r2 = r4.buffer
            boolean r5 = kotlinx.coroutines.channels.ChannelSegment$$ExternalSyntheticBackportWithForwarding0.m(r2, r5, r0, r1)
            if (r5 == 0) goto L2a
            if (r6 == 0) goto L29
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = kotlinx.coroutines.scheduling.WorkQueue.blockingTasksInBuffer$FU
            r5.decrementAndGet(r4)
        L29:
            return r0
        L2a:
            return r1
    }

    private final long tryStealLastScheduled(int r7, kotlin.jvm.internal.Ref.ObjectRef<kotlinx.coroutines.scheduling.Task> r8) {
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU
            java.lang.Object r1 = r0.get(r6)
            kotlinx.coroutines.scheduling.Task r1 = (kotlinx.coroutines.scheduling.Task) r1
            r2 = -2
            if (r1 != 0) goto Ld
            return r2
        Ld:
            kotlinx.coroutines.scheduling.TaskContext r4 = r1.taskContext
            int r4 = r4.getTaskMode()
            r5 = 1
            if (r4 != r5) goto L17
            goto L18
        L17:
            r5 = 2
        L18:
            r4 = r5 & r7
            if (r4 != 0) goto L1d
            return r2
        L1d:
            kotlinx.coroutines.scheduling.SchedulerTimeSource r2 = kotlinx.coroutines.scheduling.TasksKt.schedulerTimeSource
            long r2 = r2.nanoTime()
            long r4 = r1.submissionTime
            long r2 = r2 - r4
            long r4 = kotlinx.coroutines.scheduling.TasksKt.WORK_STEALING_TIME_RESOLUTION_NS
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto L30
            long r7 = kotlinx.coroutines.scheduling.TasksKt.WORK_STEALING_TIME_RESOLUTION_NS
            long r7 = r7 - r2
            return r7
        L30:
            r2 = 0
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r6, r1, r2)
            if (r0 == 0) goto L0
            r8.element = r1
            r7 = -1
            return r7
    }

    public final kotlinx.coroutines.scheduling.Task add(kotlinx.coroutines.scheduling.Task r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L7
            kotlinx.coroutines.scheduling.Task r1 = r0.addLast(r1)
            return r1
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU
            java.lang.Object r1 = r2.getAndSet(r0, r1)
            kotlinx.coroutines.scheduling.Task r1 = (kotlinx.coroutines.scheduling.Task) r1
            if (r1 != 0) goto L13
            r1 = 0
            return r1
        L13:
            kotlinx.coroutines.scheduling.Task r1 = r0.addLast(r1)
            return r1
    }

    public final int getSize$kotlinx_coroutines_core() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto Lf
            int r0 = r1.getBufferSize()
            int r0 = r0 + 1
            goto L13
        Lf:
            int r0 = r1.getBufferSize()
        L13:
            return r0
    }

    public final void offloadAllWorkTo(kotlinx.coroutines.scheduling.GlobalQueue r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r2, r1)
            kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
            if (r0 == 0) goto Le
            r3.addLast(r0)
        Le:
            boolean r0 = r2.pollTo(r3)
            if (r0 != 0) goto Le
            return
    }

    public final kotlinx.coroutines.scheduling.Task poll() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.scheduling.WorkQueue.lastScheduledTask$FU
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r2, r1)
            kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
            if (r0 != 0) goto Lf
            kotlinx.coroutines.scheduling.Task r0 = r2.pollBuffer()
        Lf:
            return r0
    }

    public final kotlinx.coroutines.scheduling.Task pollBlocking() {
            r1 = this;
            r0 = 1
            kotlinx.coroutines.scheduling.Task r0 = r1.pollWithExclusiveMode(r0)
            return r0
    }

    public final kotlinx.coroutines.scheduling.Task pollCpu() {
            r1 = this;
            r0 = 0
            kotlinx.coroutines.scheduling.Task r0 = r1.pollWithExclusiveMode(r0)
            return r0
    }

    public final long trySteal(int r2, kotlin.jvm.internal.Ref.ObjectRef<kotlinx.coroutines.scheduling.Task> r3) {
            r1 = this;
            r0 = 3
            if (r2 != r0) goto L8
            kotlinx.coroutines.scheduling.Task r0 = r1.pollBuffer()
            goto Lc
        L8:
            kotlinx.coroutines.scheduling.Task r0 = r1.stealWithExclusiveMode(r2)
        Lc:
            if (r0 == 0) goto L13
            r3.element = r0
            r2 = -1
            return r2
        L13:
            long r2 = r1.tryStealLastScheduled(r2, r3)
            return r2
    }
}
