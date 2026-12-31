package kotlinx.coroutines.internal;
/* compiled from: LimitedDispatcher.kt */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0097Aø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\n\u0010\u0018\u001a\u00060\tj\u0002`\nH\u0016J-\u0010\u0019\u001a\u00020\u00112\n\u0010\u0018\u001a\u00060\tj\u0002`\n2\u0016\u0010\u001a\u001a\u0012\u0012\b\u0012\u00060\u001cR\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u001bH\u0082\bJ\u001c\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\n\u0010\u0018\u001a\u00060\tj\u0002`\nH\u0017J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\n\u0010\u0018\u001a\u00060\tj\u0002`\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096\u0001J\u0010\u0010!\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\"\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002J\u001f\u0010#\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110%H\u0096\u0001J\b\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\u0012\u0010\r\u001a\u00060\u000ej\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "dispatcher", "parallelism", "", "(Lkotlinx/coroutines/CoroutineDispatcher;I)V", "queue", "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runningWorkers", "Lkotlinx/atomicfu/AtomicInt;", "workerAllocationLock", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "delay", "", "time", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "dispatchInternal", "startWorker", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/LimitedDispatcher$Worker;", "dispatchYield", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "limitedParallelism", "obtainTaskOrDeallocateWorker", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "tryAllocateWorker", "", "Worker", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class LimitedDispatcher extends kotlinx.coroutines.CoroutineDispatcher implements kotlinx.coroutines.Delay {
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater runningWorkers$FU = null;
    private final /* synthetic */ kotlinx.coroutines.Delay $$delegate_0;
    private final kotlinx.coroutines.CoroutineDispatcher dispatcher;
    private final int parallelism;
    private final kotlinx.coroutines.internal.LockFreeTaskQueue<java.lang.Runnable> queue;
    @kotlin.jvm.Volatile
    private volatile int runningWorkers;
    private final java.lang.Object workerAllocationLock;

    /* compiled from: LimitedDispatcher.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher$Worker;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "(Lkotlinx/coroutines/internal/LimitedDispatcher;Ljava/lang/Runnable;)V", "run", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private final class Worker implements java.lang.Runnable {
        private java.lang.Runnable currentTask;
        final /* synthetic */ kotlinx.coroutines.internal.LimitedDispatcher this$0;

        public Worker(kotlinx.coroutines.internal.LimitedDispatcher r1, java.lang.Runnable r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.currentTask = r2
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r3 = this;
                r0 = 0
            L1:
                java.lang.Runnable r1 = r3.currentTask     // Catch: java.lang.Throwable -> L7
                r1.run()     // Catch: java.lang.Throwable -> L7
                goto Lf
            L7:
                r1 = move-exception
                kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
                kotlinx.coroutines.CoroutineExceptionHandlerKt.handleCoroutineException(r2, r1)
            Lf:
                kotlinx.coroutines.internal.LimitedDispatcher r1 = r3.this$0
                java.lang.Runnable r1 = kotlinx.coroutines.internal.LimitedDispatcher.access$obtainTaskOrDeallocateWorker(r1)
                if (r1 != 0) goto L18
                return
            L18:
                r3.currentTask = r1
                int r0 = r0 + 1
                r1 = 16
                if (r0 < r1) goto L1
                kotlinx.coroutines.internal.LimitedDispatcher r1 = r3.this$0
                kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.internal.LimitedDispatcher.access$getDispatcher$p(r1)
                kotlinx.coroutines.internal.LimitedDispatcher r2 = r3.this$0
                kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
                boolean r1 = r1.isDispatchNeeded(r2)
                if (r1 == 0) goto L1
                kotlinx.coroutines.internal.LimitedDispatcher r0 = r3.this$0
                kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.internal.LimitedDispatcher.access$getDispatcher$p(r0)
                kotlinx.coroutines.internal.LimitedDispatcher r1 = r3.this$0
                kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
                r2 = r3
                java.lang.Runnable r2 = (java.lang.Runnable) r2
                r0.mo8183dispatch(r1, r2)
                return
        }
    }

    static {
            java.lang.Class<kotlinx.coroutines.internal.LimitedDispatcher> r0 = kotlinx.coroutines.internal.LimitedDispatcher.class
            java.lang.String r1 = "runningWorkers"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            kotlinx.coroutines.internal.LimitedDispatcher.runningWorkers$FU = r0
            return
    }

    public LimitedDispatcher(kotlinx.coroutines.CoroutineDispatcher r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.dispatcher = r1
            r0.parallelism = r2
            boolean r2 = r1 instanceof kotlinx.coroutines.Delay
            if (r2 == 0) goto Le
            kotlinx.coroutines.Delay r1 = (kotlinx.coroutines.Delay) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r1 != 0) goto L15
            kotlinx.coroutines.Delay r1 = kotlinx.coroutines.DefaultExecutorKt.getDefaultDelay()
        L15:
            r0.$$delegate_0 = r1
            kotlinx.coroutines.internal.LockFreeTaskQueue r1 = new kotlinx.coroutines.internal.LockFreeTaskQueue
            r2 = 0
            r1.<init>(r2)
            r0.queue = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.workerAllocationLock = r1
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.CoroutineDispatcher access$getDispatcher$p(kotlinx.coroutines.internal.LimitedDispatcher r0) {
            kotlinx.coroutines.CoroutineDispatcher r0 = r0.dispatcher
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$obtainTaskOrDeallocateWorker(kotlinx.coroutines.internal.LimitedDispatcher r0) {
            java.lang.Runnable r0 = r0.obtainTaskOrDeallocateWorker()
            return r0
    }

    private final void dispatchInternal(java.lang.Runnable r2, kotlin.jvm.functions.Function1<? super kotlinx.coroutines.internal.LimitedDispatcher.Worker, kotlin.Unit> r3) {
            r1 = this;
            kotlinx.coroutines.internal.LockFreeTaskQueue<java.lang.Runnable> r0 = r1.queue
            r0.addLast(r2)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.internal.LimitedDispatcher.runningWorkers$FU
            int r2 = r2.get(r1)
            int r0 = r1.parallelism
            if (r2 < r0) goto L10
            return
        L10:
            boolean r2 = r1.tryAllocateWorker()
            if (r2 != 0) goto L17
            return
        L17:
            java.lang.Runnable r2 = r1.obtainTaskOrDeallocateWorker()
            if (r2 != 0) goto L1e
            return
        L1e:
            kotlinx.coroutines.internal.LimitedDispatcher$Worker r0 = new kotlinx.coroutines.internal.LimitedDispatcher$Worker
            r0.<init>(r1, r2)
            r3.invoke(r0)
            return
    }

    private final java.lang.Runnable obtainTaskOrDeallocateWorker() {
            r3 = this;
        L0:
            kotlinx.coroutines.internal.LockFreeTaskQueue<java.lang.Runnable> r0 = r3.queue
            java.lang.Object r0 = r0.removeFirstOrNull()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != 0) goto L25
            java.lang.Object r0 = r3.workerAllocationLock
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.internal.LimitedDispatcher.runningWorkers$FU     // Catch: java.lang.Throwable -> L22
            r1.decrementAndGet(r3)     // Catch: java.lang.Throwable -> L22
            kotlinx.coroutines.internal.LockFreeTaskQueue<java.lang.Runnable> r2 = r3.queue     // Catch: java.lang.Throwable -> L22
            int r2 = r2.getSize()     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L1d
            monitor-exit(r0)
            r0 = 0
            return r0
        L1d:
            r1.incrementAndGet(r3)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            goto L0
        L22:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L25:
            return r0
    }

    private final boolean tryAllocateWorker() {
            r4 = this;
            java.lang.Object r0 = r4.workerAllocationLock
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.internal.LimitedDispatcher.runningWorkers$FU     // Catch: java.lang.Throwable -> L16
            int r2 = r1.get(r4)     // Catch: java.lang.Throwable -> L16
            int r3 = r4.parallelism     // Catch: java.lang.Throwable -> L16
            if (r2 < r3) goto L10
            monitor-exit(r0)
            r0 = 0
            return r0
        L10:
            r1.incrementAndGet(r4)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            r0 = 1
            return r0
        L16:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // kotlinx.coroutines.Delay
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    public java.lang.Object delay(long r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            kotlinx.coroutines.Delay r0 = r1.$$delegate_0
            java.lang.Object r2 = r0.delay(r2, r4)
            return r2
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public void mo8183dispatch(kotlin.coroutines.CoroutineContext r2, java.lang.Runnable r3) {
            r1 = this;
            kotlinx.coroutines.internal.LockFreeTaskQueue<java.lang.Runnable> r2 = r1.queue
            r2.addLast(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.internal.LimitedDispatcher.runningWorkers$FU
            int r2 = r2.get(r1)
            int r3 = r1.parallelism
            if (r2 >= r3) goto L2b
            boolean r2 = r1.tryAllocateWorker()
            if (r2 == 0) goto L2b
            java.lang.Runnable r2 = r1.obtainTaskOrDeallocateWorker()
            if (r2 != 0) goto L1c
            goto L2b
        L1c:
            kotlinx.coroutines.internal.LimitedDispatcher$Worker r3 = new kotlinx.coroutines.internal.LimitedDispatcher$Worker
            r3.<init>(r1, r2)
            kotlinx.coroutines.CoroutineDispatcher r2 = r1.dispatcher
            r0 = r1
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.mo8183dispatch(r0, r3)
        L2b:
            return
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(kotlin.coroutines.CoroutineContext r2, java.lang.Runnable r3) {
            r1 = this;
            kotlinx.coroutines.internal.LockFreeTaskQueue<java.lang.Runnable> r2 = r1.queue
            r2.addLast(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.internal.LimitedDispatcher.runningWorkers$FU
            int r2 = r2.get(r1)
            int r3 = r1.parallelism
            if (r2 >= r3) goto L2b
            boolean r2 = r1.tryAllocateWorker()
            if (r2 == 0) goto L2b
            java.lang.Runnable r2 = r1.obtainTaskOrDeallocateWorker()
            if (r2 != 0) goto L1c
            goto L2b
        L1c:
            kotlinx.coroutines.internal.LimitedDispatcher$Worker r3 = new kotlinx.coroutines.internal.LimitedDispatcher$Worker
            r3.<init>(r1, r2)
            kotlinx.coroutines.CoroutineDispatcher r2 = r1.dispatcher
            r0 = r1
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.dispatchYield(r0, r3)
        L2b:
            return
    }

    @Override // kotlinx.coroutines.Delay
    public kotlinx.coroutines.DisposableHandle invokeOnTimeout(long r2, java.lang.Runnable r4, kotlin.coroutines.CoroutineContext r5) {
            r1 = this;
            kotlinx.coroutines.Delay r0 = r1.$$delegate_0
            kotlinx.coroutines.DisposableHandle r2 = r0.invokeOnTimeout(r2, r4, r5)
            return r2
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public kotlinx.coroutines.CoroutineDispatcher limitedParallelism(int r2) {
            r1 = this;
            kotlinx.coroutines.internal.LimitedDispatcherKt.checkParallelism(r2)
            int r0 = r1.parallelism
            if (r2 < r0) goto Lb
            r2 = r1
            kotlinx.coroutines.CoroutineDispatcher r2 = (kotlinx.coroutines.CoroutineDispatcher) r2
            return r2
        Lb:
            kotlinx.coroutines.CoroutineDispatcher r2 = super.limitedParallelism(r2)
            return r2
    }

    @Override // kotlinx.coroutines.Delay
    /* renamed from: scheduleResumeAfterDelay */
    public void mo8184scheduleResumeAfterDelay(long r2, kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r4) {
            r1 = this;
            kotlinx.coroutines.Delay r0 = r1.$$delegate_0
            r0.mo8184scheduleResumeAfterDelay(r2, r4)
            return
    }
}
