package kotlinx.coroutines.sync;
/* compiled from: Semaphore.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\u0016\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017Jb\u0010\u0016\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0019\u001a\u0002H\u00182!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u0011H\u0018¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001d0\u00122!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u0011H\u0018¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0012H\u0083\b¢\u0006\u0002\u0010\u001fJ\u0016\u0010\u0016\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140 H\u0005J\u0011\u0010!\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u0014H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\u001e\u0010&\u001a\u00020\u00142\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0004J\b\u0010+\u001a\u00020\u0014H\u0016J\b\u0010,\u001a\u00020\u001dH\u0016J\b\u0010-\u001a\u00020\u001dH\u0002J\f\u0010.\u001a\u00020\u001d*\u00020*H\u0002R\t\u0010\u0006\u001a\u00020\u0007X\u0082\u0004R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\t\u0010\r\u001a\u00020\fX\u0082\u0004R\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "permits", "", "acquiredPermits", "(II)V", "_availablePermits", "Lkotlinx/atomicfu/AtomicInt;", "availablePermits", "getAvailablePermits", "()I", "deqIdx", "Lkotlinx/atomicfu/AtomicLong;", "enqIdx", "head", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "onCancellationRelease", "Lkotlin/Function1;", "", "", "tail", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "waiter", "suspend", "Lkotlin/ParameterName;", "name", "", "onAcquired", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancellableContinuation;", "acquireSlowPath", "addAcquireToQueue", "Lkotlinx/coroutines/Waiter;", "coerceAvailablePermitsAtMaximum", "decPermits", "onAcquireRegFunction", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "ignoredParam", "", "release", "tryAcquire", "tryResumeNextFromQueue", "tryResumeAcquire", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class SemaphoreImpl implements kotlinx.coroutines.sync.Semaphore {
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater _availablePermits$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater deqIdx$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater enqIdx$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater head$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater tail$FU = null;
    @kotlin.jvm.Volatile
    private volatile int _availablePermits;
    @kotlin.jvm.Volatile
    private volatile long deqIdx;
    @kotlin.jvm.Volatile
    private volatile long enqIdx;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object head;
    private final kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> onCancellationRelease;
    private final int permits;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object tail;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "head"
            java.lang.Class<kotlinx.coroutines.sync.SemaphoreImpl> r2 = kotlinx.coroutines.sync.SemaphoreImpl.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            kotlinx.coroutines.sync.SemaphoreImpl.head$FU = r0
            java.lang.String r0 = "deqIdx"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r2, r0)
            kotlinx.coroutines.sync.SemaphoreImpl.deqIdx$FU = r0
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "tail"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            kotlinx.coroutines.sync.SemaphoreImpl.tail$FU = r0
            java.lang.String r0 = "enqIdx"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r2, r0)
            kotlinx.coroutines.sync.SemaphoreImpl.enqIdx$FU = r0
            java.lang.String r0 = "_availablePermits"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r2, r0)
            kotlinx.coroutines.sync.SemaphoreImpl._availablePermits$FU = r0
            return
    }

    public SemaphoreImpl(int r6, int r7) {
            r5 = this;
            r5.<init>()
            r5.permits = r6
            if (r6 <= 0) goto L3e
            if (r7 < 0) goto L25
            if (r7 > r6) goto L25
            kotlinx.coroutines.sync.SemaphoreSegment r0 = new kotlinx.coroutines.sync.SemaphoreSegment
            r1 = 0
            r2 = 2
            r3 = 0
            r0.<init>(r3, r1, r2)
            r5.head = r0
            r5.tail = r0
            int r6 = r6 - r7
            r5._availablePermits = r6
            kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1 r6 = new kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
            r6.<init>(r5)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r5.onCancellationRelease = r6
            return
        L25:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "The number of acquired permits should be in 0.."
            r7.<init>(r0)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L3e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Semaphore should have at least 1 permit, but had "
            r7.<init>(r0)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public static final /* synthetic */ java.lang.Object access$acquireSlowPath(kotlinx.coroutines.sync.SemaphoreImpl r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.acquireSlowPath(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$addAcquireToQueue(kotlinx.coroutines.sync.SemaphoreImpl r0, kotlinx.coroutines.Waiter r1) {
            boolean r0 = r0.addAcquireToQueue(r1)
            return r0
    }

    private final <W> void acquire(W r2, kotlin.jvm.functions.Function1<? super W, java.lang.Boolean> r3, kotlin.jvm.functions.Function1<? super W, kotlin.Unit> r4) {
            r1 = this;
        L0:
            int r0 = r1.decPermits()
            if (r0 <= 0) goto La
            r4.invoke(r2)
            return
        La:
            java.lang.Object r0 = r3.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L0
            return
    }

    static /* synthetic */ java.lang.Object acquire$suspendImpl(kotlinx.coroutines.sync.SemaphoreImpl r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            int r0 = r1.decPermits()
            if (r0 <= 0) goto L9
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L9:
            java.lang.Object r1 = r1.acquireSlowPath(r2)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r2) goto L14
            return r1
        L14:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private final java.lang.Object acquireSlowPath(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r3)
            kotlinx.coroutines.CancellableContinuationImpl r0 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r0)
            r1 = r0
            kotlinx.coroutines.Waiter r1 = (kotlinx.coroutines.Waiter) r1     // Catch: java.lang.Throwable -> L2e
            boolean r1 = access$addAcquireToQueue(r2, r1)     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L17
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1     // Catch: java.lang.Throwable -> L2e
            r2.acquire(r1)     // Catch: java.lang.Throwable -> L2e
        L17:
            java.lang.Object r0 = r0.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L24
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r3)
        L24:
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r3) goto L2b
            return r0
        L2b:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L2e:
            r3 = move-exception
            r0.releaseClaimedReusableContinuation$kotlinx_coroutines_core()
            throw r3
    }

    private final boolean addAcquireToQueue(kotlinx.coroutines.Waiter r15) {
            r14 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl.tail$FU
            java.lang.Object r1 = r0.get(r14)
            kotlinx.coroutines.sync.SemaphoreSegment r1 = (kotlinx.coroutines.sync.SemaphoreSegment) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.sync.SemaphoreImpl.enqIdx$FU
            long r2 = r2.getAndIncrement(r14)
            kotlinx.coroutines.sync.SemaphoreImpl$addAcquireToQueue$createNewSegment$1 r4 = kotlinx.coroutines.sync.SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE
            kotlin.reflect.KFunction r4 = (kotlin.reflect.KFunction) r4
            int r5 = kotlinx.coroutines.sync.SemaphoreKt.access$getSEGMENT_SIZE$p()
            long r5 = (long) r5
            long r5 = r2 / r5
        L19:
            r7 = r1
            kotlinx.coroutines.internal.Segment r7 = (kotlinx.coroutines.internal.Segment) r7
            r8 = r4
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r7 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.findSegmentInternal(r7, r5, r8)
            boolean r8 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r7)
            if (r8 != 0) goto L5d
            kotlinx.coroutines.internal.Segment r8 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r7)
        L2d:
            java.lang.Object r9 = r0.get(r14)
            kotlinx.coroutines.internal.Segment r9 = (kotlinx.coroutines.internal.Segment) r9
            long r10 = r9.id
            long r12 = r8.id
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L3c
            goto L5d
        L3c:
            boolean r10 = r8.tryIncPointers$kotlinx_coroutines_core()
            if (r10 != 0) goto L43
            goto L19
        L43:
            boolean r10 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r14, r9, r8)
            if (r10 == 0) goto L53
            boolean r0 = r9.decPointers$kotlinx_coroutines_core()
            if (r0 == 0) goto L5d
            r9.remove()
            goto L5d
        L53:
            boolean r9 = r8.decPointers$kotlinx_coroutines_core()
            if (r9 == 0) goto L2d
            r8.remove()
            goto L2d
        L5d:
            kotlinx.coroutines.internal.Segment r0 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r7)
            kotlinx.coroutines.sync.SemaphoreSegment r0 = (kotlinx.coroutines.sync.SemaphoreSegment) r0
            int r1 = kotlinx.coroutines.sync.SemaphoreKt.access$getSEGMENT_SIZE$p()
            long r4 = (long) r1
            long r2 = r2 % r4
            int r1 = (int) r2
            r2 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r0.getAcquirers()
            boolean r2 = kotlinx.coroutines.channels.ChannelSegment$$ExternalSyntheticBackportWithForwarding0.m(r3, r1, r2, r15)
            r3 = 1
            if (r2 == 0) goto L7c
            kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
            r15.invokeOnCancellation(r0, r1)
            return r3
        L7c:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.sync.SemaphoreKt.access$getPERMIT$p()
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.sync.SemaphoreKt.access$getTAKEN$p()
            java.util.concurrent.atomic.AtomicReferenceArray r5 = r0.getAcquirers()
            boolean r2 = kotlinx.coroutines.channels.ChannelSegment$$ExternalSyntheticBackportWithForwarding0.m(r5, r1, r2, r4)
            if (r2 == 0) goto Lc6
            boolean r0 = r15 instanceof kotlinx.coroutines.CancellableContinuation
            if (r0 == 0) goto La1
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15, r0)
            kotlinx.coroutines.CancellableContinuation r15 = (kotlinx.coroutines.CancellableContinuation) r15
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r1 = r14.onCancellationRelease
            r15.resume(r0, r1)
            goto Lac
        La1:
            boolean r0 = r15 instanceof kotlinx.coroutines.selects.SelectInstance
            if (r0 == 0) goto Lad
            kotlinx.coroutines.selects.SelectInstance r15 = (kotlinx.coroutines.selects.SelectInstance) r15
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r15.selectInRegistrationPhase(r0)
        Lac:
            return r3
        Lad:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unexpected: "
            r1.<init>(r2)
            java.lang.StringBuilder r15 = r1.append(r15)
            java.lang.String r15 = r15.toString()
            java.lang.String r15 = r15.toString()
            r0.<init>(r15)
            throw r0
        Lc6:
            boolean r15 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r15 == 0) goto Le1
            java.util.concurrent.atomic.AtomicReferenceArray r15 = r0.getAcquirers()
            java.lang.Object r15 = r15.get(r1)
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.sync.SemaphoreKt.access$getBROKEN$p()
            if (r15 != r0) goto Ldb
            goto Le1
        Ldb:
            java.lang.AssertionError r15 = new java.lang.AssertionError
            r15.<init>()
            throw r15
        Le1:
            r15 = 0
            return r15
    }

    private final void coerceAvailablePermitsAtMaximum() {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl._availablePermits$FU
            int r1 = r0.get(r3)
            int r2 = r3.permits
            if (r1 <= r2) goto L10
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L0
        L10:
            return
    }

    private final int decPermits() {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl._availablePermits$FU
            int r0 = r0.getAndDecrement(r2)
            int r1 = r2.permits
            if (r0 > r1) goto L0
            return r0
    }

    private final boolean tryResumeAcquire(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof kotlinx.coroutines.CancellableContinuation
            if (r0 == 0) goto L1d
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            kotlinx.coroutines.CancellableContinuation r4 = (kotlinx.coroutines.CancellableContinuation) r4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1 = 0
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r2 = r3.onCancellationRelease
            java.lang.Object r0 = r4.tryResume(r0, r1, r2)
            if (r0 == 0) goto L1b
            r4.completeResume(r0)
            r4 = 1
            goto L29
        L1b:
            r4 = 0
            goto L29
        L1d:
            boolean r0 = r4 instanceof kotlinx.coroutines.selects.SelectInstance
            if (r0 == 0) goto L2a
            kotlinx.coroutines.selects.SelectInstance r4 = (kotlinx.coroutines.selects.SelectInstance) r4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            boolean r4 = r4.trySelect(r3, r0)
        L29:
            return r4
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unexpected: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    private final boolean tryResumeNextFromQueue() {
            r14 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl.head$FU
            java.lang.Object r1 = r0.get(r14)
            kotlinx.coroutines.sync.SemaphoreSegment r1 = (kotlinx.coroutines.sync.SemaphoreSegment) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.sync.SemaphoreImpl.deqIdx$FU
            long r2 = r2.getAndIncrement(r14)
            int r4 = kotlinx.coroutines.sync.SemaphoreKt.access$getSEGMENT_SIZE$p()
            long r4 = (long) r4
            long r4 = r2 / r4
            kotlinx.coroutines.sync.SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 r6 = kotlinx.coroutines.sync.SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE
            kotlin.reflect.KFunction r6 = (kotlin.reflect.KFunction) r6
        L19:
            r7 = r1
            kotlinx.coroutines.internal.Segment r7 = (kotlinx.coroutines.internal.Segment) r7
            r8 = r6
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r7 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.findSegmentInternal(r7, r4, r8)
            boolean r8 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r7)
            if (r8 != 0) goto L5d
            kotlinx.coroutines.internal.Segment r8 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r7)
        L2d:
            java.lang.Object r9 = r0.get(r14)
            kotlinx.coroutines.internal.Segment r9 = (kotlinx.coroutines.internal.Segment) r9
            long r10 = r9.id
            long r12 = r8.id
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L3c
            goto L5d
        L3c:
            boolean r10 = r8.tryIncPointers$kotlinx_coroutines_core()
            if (r10 != 0) goto L43
            goto L19
        L43:
            boolean r10 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r14, r9, r8)
            if (r10 == 0) goto L53
            boolean r0 = r9.decPointers$kotlinx_coroutines_core()
            if (r0 == 0) goto L5d
            r9.remove()
            goto L5d
        L53:
            boolean r9 = r8.decPointers$kotlinx_coroutines_core()
            if (r9 == 0) goto L2d
            r8.remove()
            goto L2d
        L5d:
            kotlinx.coroutines.internal.Segment r0 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r7)
            kotlinx.coroutines.sync.SemaphoreSegment r0 = (kotlinx.coroutines.sync.SemaphoreSegment) r0
            r0.cleanPrev()
            long r6 = r0.id
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r4 = 0
            if (r1 <= 0) goto L6e
            return r4
        L6e:
            int r1 = kotlinx.coroutines.sync.SemaphoreKt.access$getSEGMENT_SIZE$p()
            long r5 = (long) r1
            long r2 = r2 % r5
            int r1 = (int) r2
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.sync.SemaphoreKt.access$getPERMIT$p()
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r0.getAcquirers()
            java.lang.Object r2 = r3.getAndSet(r1, r2)
            if (r2 != 0) goto Lae
            int r2 = kotlinx.coroutines.sync.SemaphoreKt.access$getMAX_SPIN_CYCLES$p()
        L87:
            r3 = 1
            if (r4 >= r2) goto L9c
            java.util.concurrent.atomic.AtomicReferenceArray r5 = r0.getAcquirers()
            java.lang.Object r5 = r5.get(r1)
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.sync.SemaphoreKt.access$getTAKEN$p()
            if (r5 != r6) goto L99
            return r3
        L99:
            int r4 = r4 + 1
            goto L87
        L9c:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.sync.SemaphoreKt.access$getPERMIT$p()
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.sync.SemaphoreKt.access$getBROKEN$p()
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r0.getAcquirers()
            boolean r0 = kotlinx.coroutines.channels.ChannelSegment$$ExternalSyntheticBackportWithForwarding0.m(r0, r1, r2, r4)
            r0 = r0 ^ r3
            return r0
        Lae:
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.sync.SemaphoreKt.access$getCANCELLED$p()
            if (r2 != r0) goto Lb5
            return r4
        Lb5:
            boolean r0 = r14.tryResumeAcquire(r2)
            return r0
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public java.lang.Object acquire(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            java.lang.Object r1 = acquire$suspendImpl(r0, r1)
            return r1
    }

    protected final void acquire(kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r3) {
            r2 = this;
        L0:
            int r0 = r2.decPermits()
            if (r0 <= 0) goto Le
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r1 = r2.onCancellationRelease
            r3.resume(r0, r1)
            goto L1c
        Le:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.Waiter"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            r0 = r3
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            boolean r0 = r2.addAcquireToQueue(r0)
            if (r0 == 0) goto L0
        L1c:
            return
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public int getAvailablePermits() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl._availablePermits$FU
            int r0 = r0.get(r2)
            r1 = 0
            int r0 = java.lang.Math.max(r0, r1)
            return r0
    }

    protected final void onAcquireRegFunction(kotlinx.coroutines.selects.SelectInstance<?> r1, java.lang.Object r2) {
            r0 = this;
        L0:
            int r2 = r0.decPermits()
            if (r2 <= 0) goto Lc
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r1.selectInRegistrationPhase(r2)
            goto L1a
        Lc:
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.Waiter"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            r2 = r1
            kotlinx.coroutines.Waiter r2 = (kotlinx.coroutines.Waiter) r2
            boolean r2 = r0.addAcquireToQueue(r2)
            if (r2 == 0) goto L0
        L1a:
            return
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public void release() {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl._availablePermits$FU
            int r0 = r0.getAndIncrement(r3)
            int r1 = r3.permits
            if (r0 >= r1) goto L14
            if (r0 < 0) goto Ld
            return
        Ld:
            boolean r0 = r3.tryResumeNextFromQueue()
            if (r0 == 0) goto L0
            return
        L14:
            r3.coerceAvailablePermitsAtMaximum()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The number of released permits cannot be greater than "
            r1.<init>(r2)
            int r2 = r3.permits
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public boolean tryAcquire() {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.sync.SemaphoreImpl._availablePermits$FU
            int r1 = r0.get(r3)
            int r2 = r3.permits
            if (r1 <= r2) goto Le
            r3.coerceAvailablePermitsAtMaximum()
            goto L0
        Le:
            if (r1 > 0) goto L12
            r0 = 0
            return r0
        L12:
            int r2 = r1 + (-1)
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L0
            r0 = 1
            return r0
    }
}
