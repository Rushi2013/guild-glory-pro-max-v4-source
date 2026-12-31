package kotlinx.coroutines.scheduling;
/* compiled from: CoroutineScheduler.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0003IJKB)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0011\u0010\r\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0086\bJ\u0011\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0082\bJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0004H\u0002J\u001a\u0010&\u001a\u00020 2\n\u0010'\u001a\u00060(j\u0002`)2\u0006\u0010*\u001a\u00020+J\u0011\u0010\u0012\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0082\bJ\u000e\u0010,\u001a\b\u0018\u00010\u001dR\u00020\u0000H\u0002J\t\u0010-\u001a\u00020$H\u0082\bJ\t\u0010.\u001a\u00020\u0004H\u0082\bJ&\u0010/\u001a\u00020$2\n\u0010'\u001a\u00060(j\u0002`)2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00100\u001a\u00020\u0018J\u0014\u00101\u001a\u00020$2\n\u00102\u001a\u00060(j\u0002`)H\u0016J\t\u00103\u001a\u00020\u0007H\u0082\bJ\t\u00104\u001a\u00020\u0004H\u0082\bJ\u0014\u00105\u001a\u00020\u00042\n\u00106\u001a\u00060\u001dR\u00020\u0000H\u0002J\u000e\u00107\u001a\b\u0018\u00010\u001dR\u00020\u0000H\u0002J\u0012\u00108\u001a\u00020\u00182\n\u00106\u001a\u00060\u001dR\u00020\u0000J\"\u00109\u001a\u00020$2\n\u00106\u001a\u00060\u001dR\u00020\u00002\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0004J\t\u0010<\u001a\u00020\u0007H\u0082\bJ\u000e\u0010=\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u0007J\u0018\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0018H\u0002J\u0006\u0010C\u001a\u00020$J\b\u0010D\u001a\u00020\tH\u0016J\t\u0010E\u001a\u00020\u0018H\u0082\bJ\u0012\u0010F\u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u0007H\u0002J\b\u0010G\u001a\u00020\u0018H\u0002J$\u0010H\u001a\u0004\u0018\u00010 *\b\u0018\u00010\u001dR\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u00100\u001a\u00020\u0018H\u0002R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\u0015\u0010\r\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\t\u0010\u0010\u001a\u00020\u0011X\u0082\u0004R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0012\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0010\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\t\u0010\u001a\u001a\u00020\u0011X\u0082\u0004R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\f\u0012\b\u0012\u00060\u001dR\u00020\u00000\u001c8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "corePoolSize", "", "maxPoolSize", "idleWorkerKeepAliveNs", "", "schedulerName", "", "(IIJLjava/lang/String;)V", "_isTerminated", "Lkotlinx/atomicfu/AtomicBoolean;", "availableCpuPermits", "getAvailableCpuPermits", "()I", "controlState", "Lkotlinx/atomicfu/AtomicLong;", "createdWorkers", "getCreatedWorkers", "globalBlockingQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalCpuQueue", "isTerminated", "", "()Z", "parkedWorkersStack", "workers", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "addToGlobalQueue", "task", "Lkotlinx/coroutines/scheduling/Task;", "state", "blockingTasks", "close", "", "createNewWorker", "createTask", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "taskContext", "Lkotlinx/coroutines/scheduling/TaskContext;", "currentWorker", "decrementBlockingTasks", "decrementCreatedWorkers", "dispatch", "tailDispatch", "execute", "command", "incrementBlockingTasks", "incrementCreatedWorkers", "parkedWorkersStackNextIndex", "worker", "parkedWorkersStackPop", "parkedWorkersStackPush", "parkedWorkersStackTopUpdate", "oldIndex", "newIndex", "releaseCpuPermit", "runSafely", "shutdown", "timeout", "signalBlockingWork", "stateSnapshot", "skipUnpark", "signalCpuWork", "toString", "tryAcquireCpuPermit", "tryCreateWorker", "tryUnpark", "submitToLocalQueue", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class CoroutineScheduler implements java.util.concurrent.Executor, java.io.Closeable {
    private static final long BLOCKING_MASK = 4398044413952L;
    private static final int BLOCKING_SHIFT = 21;
    private static final int CLAIMED = 0;
    private static final long CPU_PERMITS_MASK = 9223367638808264704L;
    private static final int CPU_PERMITS_SHIFT = 42;
    private static final long CREATED_MASK = 2097151;
    public static final kotlinx.coroutines.scheduling.CoroutineScheduler.Companion Companion = null;
    public static final int MAX_SUPPORTED_POOL_SIZE = 2097150;
    public static final int MIN_SUPPORTED_POOL_SIZE = 1;
    public static final kotlinx.coroutines.internal.Symbol NOT_IN_STACK = null;
    private static final int PARKED = -1;
    private static final long PARKED_INDEX_MASK = 2097151;
    private static final long PARKED_VERSION_INC = 2097152;
    private static final long PARKED_VERSION_MASK = -2097152;
    private static final int TERMINATED = 1;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater _isTerminated$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater controlState$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater parkedWorkersStack$FU = null;
    @kotlin.jvm.Volatile
    private volatile int _isTerminated;
    @kotlin.jvm.Volatile
    private volatile long controlState;
    public final int corePoolSize;
    public final kotlinx.coroutines.scheduling.GlobalQueue globalBlockingQueue;
    public final kotlinx.coroutines.scheduling.GlobalQueue globalCpuQueue;
    public final long idleWorkerKeepAliveNs;
    public final int maxPoolSize;
    @kotlin.jvm.Volatile
    private volatile long parkedWorkersStack;
    public final java.lang.String schedulerName;
    public final kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler.Worker> workers;

    /* compiled from: CoroutineScheduler.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "()V", "BLOCKING_MASK", "", "BLOCKING_SHIFT", "", "CLAIMED", "CPU_PERMITS_MASK", "CPU_PERMITS_SHIFT", "CREATED_MASK", "MAX_SUPPORTED_POOL_SIZE", "MIN_SUPPORTED_POOL_SIZE", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/Symbol;", "PARKED", "PARKED_INDEX_MASK", "PARKED_VERSION_INC", "PARKED_VERSION_MASK", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState[] r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.PARKING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.DORMANT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                kotlinx.coroutines.scheduling.CoroutineScheduler.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020 H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010 2\u0006\u0010+\u001a\u00020\u000eH\u0002J\n\u0010,\u001a\u0004\u0018\u00010 H\u0002J\n\u0010-\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010.\u001a\u0004\u0018\u00010 2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020\u0003H\u0002J\b\u00101\u001a\u00020\u000eH\u0002J\u0006\u00102\u001a\u00020\u000eJ\u000e\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0003J\b\u00105\u001a\u00020%H\u0002J\n\u00106\u001a\u0004\u0018\u00010 H\u0002J\b\u00107\u001a\u00020%H\u0016J\u0006\u00108\u001a\u00020\u0010J\b\u00109\u001a\u00020%H\u0002J\b\u0010:\u001a\u00020\u000eH\u0002J\b\u0010;\u001a\u00020%H\u0002J\u000e\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u001dJ\u0016\u0010>\u001a\u0004\u0018\u00010 2\n\u0010?\u001a\u00060\u0003j\u0002`@H\u0002J\b\u0010A\u001a\u00020%H\u0002R$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00198Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0006\u0010\"\u001a\u00020#¨\u0006B"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", "index", "", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "indexInArray", "getIndexInArray", "()I", "setIndexInArray", "(I)V", "localQueue", "Lkotlinx/coroutines/scheduling/WorkQueue;", "mayHaveLocalTasks", "", "minDelayUntilStealableTaskNs", "", "nextParkedWorker", "", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "rngState", "scheduler", "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "state", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "stolenTask", "Lkotlin/jvm/internal/Ref$ObjectRef;", "Lkotlinx/coroutines/scheduling/Task;", "terminationDeadline", "workerCtl", "Lkotlinx/atomicfu/AtomicInt;", "afterTask", "", "taskMode", "beforeTask", "executeTask", "task", "findAnyTask", "scanLocalQueue", "findBlockingTask", "findCpuTask", "findTask", "idleReset", "mode", "inStack", "isIo", "nextInt", "upperBound", "park", "pollGlobalQueues", "run", "runSingleTask", "runWorker", "tryAcquireCpuPermit", "tryPark", "tryReleaseCpu", "newState", "trySteal", "stealingMode", "Lkotlinx/coroutines/scheduling/StealingMode;", "tryTerminateWorker", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public final class Worker extends java.lang.Thread {
        private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater workerCtl$FU = null;
        private volatile int indexInArray;
        public final kotlinx.coroutines.scheduling.WorkQueue localQueue;
        public boolean mayHaveLocalTasks;
        private long minDelayUntilStealableTaskNs;
        private volatile java.lang.Object nextParkedWorker;
        private int rngState;
        public kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState state;
        private final kotlin.jvm.internal.Ref.ObjectRef<kotlinx.coroutines.scheduling.Task> stolenTask;
        private long terminationDeadline;
        final /* synthetic */ kotlinx.coroutines.scheduling.CoroutineScheduler this$0;
        @kotlin.jvm.Volatile
        private volatile int workerCtl;

        static {
                java.lang.Class<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.class
                java.lang.String r1 = "workerCtl"
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
                kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.workerCtl$FU = r0
                return
        }

        private Worker(kotlinx.coroutines.scheduling.CoroutineScheduler r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r1 = 1
                r0.setDaemon(r1)
                kotlinx.coroutines.scheduling.WorkQueue r1 = new kotlinx.coroutines.scheduling.WorkQueue
                r1.<init>()
                r0.localQueue = r1
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                r0.stolenTask = r1
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.DORMANT
                r0.state = r1
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.NOT_IN_STACK
                r0.nextParkedWorker = r1
                kotlin.random.Random$Default r1 = kotlin.random.Random.Default
                int r1 = r1.nextInt()
                r0.rngState = r1
                return
        }

        public Worker(kotlinx.coroutines.scheduling.CoroutineScheduler r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                r0.setIndexInArray(r2)
                return
        }

        public static final /* synthetic */ kotlinx.coroutines.scheduling.CoroutineScheduler access$getThis$0$p(kotlinx.coroutines.scheduling.CoroutineScheduler.Worker r0) {
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r0.this$0
                return r0
        }

        private final void afterTask(int r4) {
                r3 = this;
                if (r4 != 0) goto L3
                return
            L3:
                kotlinx.coroutines.scheduling.CoroutineScheduler r4 = r3.this$0
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()
                r1 = -2097152(0xffffffffffe00000, double:NaN)
                r0.addAndGet(r4, r1)
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r4 = r3.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
                if (r4 == r0) goto L2a
                boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r0 == 0) goto L26
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING
                if (r4 != r0) goto L20
                goto L26
            L20:
                java.lang.AssertionError r4 = new java.lang.AssertionError
                r4.<init>()
                throw r4
            L26:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r4 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.DORMANT
                r3.state = r4
            L2a:
                return
        }

        private final void beforeTask(int r1) {
                r0 = this;
                if (r1 != 0) goto L3
                return
            L3:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING
                boolean r1 = r0.tryReleaseCpu(r1)
                if (r1 == 0) goto L10
                kotlinx.coroutines.scheduling.CoroutineScheduler r1 = r0.this$0
                r1.signalCpuWork()
            L10:
                return
        }

        private final void executeTask(kotlinx.coroutines.scheduling.Task r3) {
                r2 = this;
                kotlinx.coroutines.scheduling.TaskContext r0 = r3.taskContext
                int r0 = r0.getTaskMode()
                r2.idleReset(r0)
                r2.beforeTask(r0)
                kotlinx.coroutines.scheduling.CoroutineScheduler r1 = r2.this$0
                r1.runSafely(r3)
                r2.afterTask(r0)
                return
        }

        private final kotlinx.coroutines.scheduling.Task findAnyTask(boolean r2) {
                r1 = this;
                if (r2 == 0) goto L2c
                kotlinx.coroutines.scheduling.CoroutineScheduler r2 = r1.this$0
                int r2 = r2.corePoolSize
                int r2 = r2 * 2
                int r2 = r1.nextInt(r2)
                if (r2 != 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                if (r2 == 0) goto L1a
                kotlinx.coroutines.scheduling.Task r0 = r1.pollGlobalQueues()
                if (r0 == 0) goto L1a
                return r0
            L1a:
                kotlinx.coroutines.scheduling.WorkQueue r0 = r1.localQueue
                kotlinx.coroutines.scheduling.Task r0 = r0.poll()
                if (r0 == 0) goto L23
                return r0
            L23:
                if (r2 != 0) goto L33
                kotlinx.coroutines.scheduling.Task r2 = r1.pollGlobalQueues()
                if (r2 == 0) goto L33
                return r2
            L2c:
                kotlinx.coroutines.scheduling.Task r2 = r1.pollGlobalQueues()
                if (r2 == 0) goto L33
                return r2
            L33:
                r2 = 3
                kotlinx.coroutines.scheduling.Task r2 = r1.trySteal(r2)
                return r2
        }

        private final kotlinx.coroutines.scheduling.Task findBlockingTask() {
                r1 = this;
                kotlinx.coroutines.scheduling.WorkQueue r0 = r1.localQueue
                kotlinx.coroutines.scheduling.Task r0 = r0.pollBlocking()
                if (r0 != 0) goto L19
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r1.this$0
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.globalBlockingQueue
                java.lang.Object r0 = r0.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                if (r0 != 0) goto L19
                r0 = 1
                kotlinx.coroutines.scheduling.Task r0 = r1.trySteal(r0)
            L19:
                return r0
        }

        private final kotlinx.coroutines.scheduling.Task findCpuTask() {
                r1 = this;
                kotlinx.coroutines.scheduling.WorkQueue r0 = r1.localQueue
                kotlinx.coroutines.scheduling.Task r0 = r0.pollCpu()
                if (r0 != 0) goto L19
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r1.this$0
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.globalBlockingQueue
                java.lang.Object r0 = r0.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                if (r0 != 0) goto L19
                r0 = 2
                kotlinx.coroutines.scheduling.Task r0 = r1.trySteal(r0)
            L19:
                return r0
        }

        public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater getWorkerCtl$FU() {
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.workerCtl$FU
                return r0
        }

        private final void idleReset(int r3) {
                r2 = this;
                r0 = 0
                r2.terminationDeadline = r0
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r2.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.PARKING
                if (r0 != r1) goto L1e
                boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r0 == 0) goto L1a
                r0 = 1
                if (r3 != r0) goto L14
                goto L1a
            L14:
                java.lang.AssertionError r3 = new java.lang.AssertionError
                r3.<init>()
                throw r3
            L1a:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r3 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING
                r2.state = r3
            L1e:
                return
        }

        private final boolean inStack() {
                r2 = this;
                java.lang.Object r0 = r2.nextParkedWorker
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.NOT_IN_STACK
                if (r0 == r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        private final void park() {
                r6 = this;
                long r0 = r6.terminationDeadline
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L13
                long r0 = java.lang.System.nanoTime()
                kotlinx.coroutines.scheduling.CoroutineScheduler r4 = r6.this$0
                long r4 = r4.idleWorkerKeepAliveNs
                long r0 = r0 + r4
                r6.terminationDeadline = r0
            L13:
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r6.this$0
                long r0 = r0.idleWorkerKeepAliveNs
                java.util.concurrent.locks.LockSupport.parkNanos(r0)
                long r0 = java.lang.System.nanoTime()
                long r4 = r6.terminationDeadline
                long r0 = r0 - r4
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 < 0) goto L2a
                r6.terminationDeadline = r2
                r6.tryTerminateWorker()
            L2a:
                return
        }

        private final kotlinx.coroutines.scheduling.Task pollGlobalQueues() {
                r1 = this;
                r0 = 2
                int r0 = r1.nextInt(r0)
                if (r0 != 0) goto L1f
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r1.this$0
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.globalCpuQueue
                java.lang.Object r0 = r0.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                if (r0 == 0) goto L14
                return r0
            L14:
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r1.this$0
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.globalBlockingQueue
                java.lang.Object r0 = r0.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                return r0
            L1f:
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r1.this$0
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.globalBlockingQueue
                java.lang.Object r0 = r0.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                if (r0 == 0) goto L2c
                return r0
            L2c:
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r1.this$0
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.globalCpuQueue
                java.lang.Object r0 = r0.removeFirstOrNull()
                kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
                return r0
        }

        private final void runWorker() {
                r7 = this;
                r0 = 0
            L1:
                r1 = r0
            L2:
                kotlinx.coroutines.scheduling.CoroutineScheduler r2 = r7.this$0
                boolean r2 = r2.isTerminated()
                if (r2 != 0) goto L40
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r2 = r7.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r3 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
                if (r2 == r3) goto L40
                boolean r2 = r7.mayHaveLocalTasks
                kotlinx.coroutines.scheduling.Task r2 = r7.findTask(r2)
                r3 = 0
                if (r2 == 0) goto L20
                r7.minDelayUntilStealableTaskNs = r3
                r7.executeTask(r2)
                goto L1
            L20:
                r7.mayHaveLocalTasks = r0
                long r5 = r7.minDelayUntilStealableTaskNs
                int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r2 == 0) goto L3c
                if (r1 != 0) goto L2c
                r1 = 1
                goto L2
            L2c:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.PARKING
                r7.tryReleaseCpu(r1)
                java.lang.Thread.interrupted()
                long r1 = r7.minDelayUntilStealableTaskNs
                java.util.concurrent.locks.LockSupport.parkNanos(r1)
                r7.minDelayUntilStealableTaskNs = r3
                goto L1
            L3c:
                r7.tryPark()
                goto L2
            L40:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
                r7.tryReleaseCpu(r0)
                return
        }

        private final boolean tryAcquireCpuPermit() {
                r9 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r9.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                r2 = 1
                if (r0 != r1) goto L8
                goto L36
            L8:
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r9.this$0
                java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()
            Le:
                long r5 = r1.get(r0)
                r3 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
                long r3 = r3 & r5
                r7 = 42
                long r3 = r3 >> r7
                int r3 = (int) r3
                if (r3 != 0) goto L20
                r2 = 0
                goto L36
            L20:
                r3 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                long r7 = r5 - r3
                java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()
                r4 = r0
                boolean r3 = r3.compareAndSet(r4, r5, r7)
                if (r3 == 0) goto Le
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                r9.state = r0
            L36:
                return r2
        }

        private final void tryPark() {
                r3 = this;
                boolean r0 = r3.inStack()
                if (r0 != 0) goto Lc
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r3.this$0
                r0.parkedWorkersStackPush(r3)
                return
            Lc:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.workerCtl$FU
                r1 = -1
                r0.set(r3, r1)
            L12:
                boolean r0 = r3.inStack()
                if (r0 == 0) goto L3b
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.workerCtl$FU
                int r0 = r0.get(r3)
                if (r0 != r1) goto L3b
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r3.this$0
                boolean r0 = r0.isTerminated()
                if (r0 != 0) goto L3b
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r3.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
                if (r0 != r2) goto L2f
                goto L3b
            L2f:
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.PARKING
                r3.tryReleaseCpu(r0)
                java.lang.Thread.interrupted()
                r3.park()
                goto L12
            L3b:
                return
        }

        private final kotlinx.coroutines.scheduling.Task trySteal(int r18) {
                r17 = this;
                r0 = r17
                kotlinx.coroutines.scheduling.CoroutineScheduler r1 = r0.this$0
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()
                long r1 = r2.get(r1)
                r3 = 2097151(0x1fffff, double:1.0361303E-317)
                long r1 = r1 & r3
                int r1 = (int) r1
                r2 = 2
                r3 = 0
                if (r1 >= r2) goto L16
                return r3
            L16:
                int r2 = r0.nextInt(r1)
                kotlinx.coroutines.scheduling.CoroutineScheduler r4 = r0.this$0
                r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r7 = 0
                r8 = r5
            L23:
                r10 = 0
                if (r7 >= r1) goto L61
                r12 = 1
                int r2 = r2 + r12
                if (r2 <= r1) goto L2c
                r2 = r12
            L2c:
                kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r12 = r4.workers
                java.lang.Object r12 = r12.get(r2)
                kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r12 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r12
                if (r12 == 0) goto L5c
                if (r12 == r0) goto L5c
                kotlinx.coroutines.scheduling.WorkQueue r12 = r12.localQueue
                kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.scheduling.Task> r13 = r0.stolenTask
                r14 = r18
                long r12 = r12.trySteal(r14, r13)
                r15 = -1
                int r15 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
                if (r15 != 0) goto L53
                kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.scheduling.Task> r1 = r0.stolenTask
                T r1 = r1.element
                kotlinx.coroutines.scheduling.Task r1 = (kotlinx.coroutines.scheduling.Task) r1
                kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.scheduling.Task> r2 = r0.stolenTask
                r2.element = r3
                return r1
            L53:
                int r10 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
                if (r10 <= 0) goto L5e
                long r8 = java.lang.Math.min(r8, r12)
                goto L5e
            L5c:
                r14 = r18
            L5e:
                int r7 = r7 + 1
                goto L23
            L61:
                int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r1 == 0) goto L66
                goto L67
            L66:
                r8 = r10
            L67:
                r0.minDelayUntilStealableTaskNs = r8
                return r3
        }

        private final void tryTerminateWorker() {
                r8 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = r8.this$0
                kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r0 = r0.workers
                kotlinx.coroutines.scheduling.CoroutineScheduler r1 = r8.this$0
                monitor-enter(r0)
                boolean r2 = r1.isTerminated()     // Catch: java.lang.Throwable -> L68
                if (r2 == 0) goto Lf
                monitor-exit(r0)
                return
            Lf:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()     // Catch: java.lang.Throwable -> L68
                long r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L68
                r4 = 2097151(0x1fffff, double:1.0361303E-317)
                long r2 = r2 & r4
                int r2 = (int) r2     // Catch: java.lang.Throwable -> L68
                int r3 = r1.corePoolSize     // Catch: java.lang.Throwable -> L68
                if (r2 > r3) goto L22
                monitor-exit(r0)
                return
            L22:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.workerCtl$FU     // Catch: java.lang.Throwable -> L68
                r3 = -1
                r6 = 1
                boolean r2 = r2.compareAndSet(r8, r3, r6)     // Catch: java.lang.Throwable -> L68
                if (r2 != 0) goto L2e
                monitor-exit(r0)
                return
            L2e:
                int r2 = r8.indexInArray     // Catch: java.lang.Throwable -> L68
                r3 = 0
                r8.setIndexInArray(r3)     // Catch: java.lang.Throwable -> L68
                r1.parkedWorkersStackTopUpdate(r8, r2, r3)     // Catch: java.lang.Throwable -> L68
                java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()     // Catch: java.lang.Throwable -> L68
                long r6 = r3.getAndDecrement(r1)     // Catch: java.lang.Throwable -> L68
                long r3 = r6 & r4
                int r3 = (int) r3     // Catch: java.lang.Throwable -> L68
                if (r3 == r2) goto L5a
                kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r4 = r1.workers     // Catch: java.lang.Throwable -> L68
                java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L68
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> L68
                kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r4 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r4     // Catch: java.lang.Throwable -> L68
                kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r5 = r1.workers     // Catch: java.lang.Throwable -> L68
                r5.setSynchronized(r2, r4)     // Catch: java.lang.Throwable -> L68
                r4.setIndexInArray(r2)     // Catch: java.lang.Throwable -> L68
                r1.parkedWorkersStackTopUpdate(r4, r3, r2)     // Catch: java.lang.Throwable -> L68
            L5a:
                kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r1 = r1.workers     // Catch: java.lang.Throwable -> L68
                r2 = 0
                r1.setSynchronized(r3, r2)     // Catch: java.lang.Throwable -> L68
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L68
                monitor-exit(r0)
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
                r8.state = r0
                return
            L68:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }

        public final kotlinx.coroutines.scheduling.Task findTask(boolean r2) {
                r1 = this;
                boolean r0 = r1.tryAcquireCpuPermit()
                if (r0 == 0) goto Lb
                kotlinx.coroutines.scheduling.Task r2 = r1.findAnyTask(r2)
                return r2
            Lb:
                kotlinx.coroutines.scheduling.Task r2 = r1.findBlockingTask()
                return r2
        }

        public final int getIndexInArray() {
                r1 = this;
                int r0 = r1.indexInArray
                return r0
        }

        public final java.lang.Object getNextParkedWorker() {
                r1 = this;
                java.lang.Object r0 = r1.nextParkedWorker
                return r0
        }

        public final kotlinx.coroutines.scheduling.CoroutineScheduler getScheduler() {
                r1 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = access$getThis$0$p(r1)
                return r0
        }

        public final int getWorkerCtl() {
                r1 = this;
                int r0 = r1.workerCtl
                return r0
        }

        public final boolean isIo() {
                r2 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r2.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING
                if (r0 != r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        public final int nextInt(int r4) {
                r3 = this;
                int r0 = r3.rngState
                int r1 = r0 << 13
                r0 = r0 ^ r1
                int r1 = r0 >> 17
                r0 = r0 ^ r1
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r3.rngState = r0
                int r1 = r4 + (-1)
                r2 = r1 & r4
                if (r2 != 0) goto L16
                r4 = r0 & r1
                return r4
            L16:
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                int r0 = r0 % r4
                return r0
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
                r0 = this;
                r0.runWorker()
                return
        }

        public final long runSingleTask() {
                r7 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r7.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                if (r0 != r1) goto L8
                r1 = 1
                goto L9
            L8:
                r1 = 0
            L9:
                if (r1 == 0) goto L10
                kotlinx.coroutines.scheduling.Task r2 = r7.findCpuTask()
                goto L14
            L10:
                kotlinx.coroutines.scheduling.Task r2 = r7.findBlockingTask()
            L14:
                r3 = 0
                if (r2 != 0) goto L21
                long r0 = r7.minDelayUntilStealableTaskNs
                int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r2 != 0) goto L20
                r0 = -1
            L20:
                return r0
            L21:
                kotlinx.coroutines.scheduling.CoroutineScheduler r5 = r7.this$0
                r5.runSafely(r2)
                if (r1 != 0) goto L34
                kotlinx.coroutines.scheduling.CoroutineScheduler r1 = r7.this$0
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()
                r5 = -2097152(0xffffffffffe00000, double:NaN)
                r2.addAndGet(r1, r5)
            L34:
                boolean r1 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r1 == 0) goto L45
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = r7.state
                if (r1 != r0) goto L3f
                goto L45
            L3f:
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>()
                throw r0
            L45:
                return r3
        }

        public final void setIndexInArray(int r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                kotlinx.coroutines.scheduling.CoroutineScheduler r1 = r2.this$0
                java.lang.String r1 = r1.schedulerName
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "-worker-"
                java.lang.StringBuilder r0 = r0.append(r1)
                if (r3 != 0) goto L18
                java.lang.String r1 = "TERMINATED"
                goto L1c
            L18:
                java.lang.String r1 = java.lang.String.valueOf(r3)
            L1c:
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.setName(r0)
                r2.indexInArray = r3
                return
        }

        public final void setNextParkedWorker(java.lang.Object r1) {
                r0 = this;
                r0.nextParkedWorker = r1
                return
        }

        public final boolean tryReleaseCpu(kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState r7) {
                r6 = this;
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r6.state
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                if (r0 != r1) goto L8
                r1 = 1
                goto L9
            L8:
                r1 = 0
            L9:
                if (r1 == 0) goto L19
                kotlinx.coroutines.scheduling.CoroutineScheduler r2 = r6.this$0
                java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = kotlinx.coroutines.scheduling.CoroutineScheduler.access$getControlState$FU$p()
                r4 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                r3.addAndGet(r2, r4)
            L19:
                if (r0 == r7) goto L1d
                r6.state = r7
            L1d:
                return r1
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public enum WorkerState extends java.lang.Enum<kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState> {
        private static final /* synthetic */ kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState[] $VALUES = null;
        public static final kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState BLOCKING = null;
        public static final kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState CPU_ACQUIRED = null;
        public static final kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState DORMANT = null;
        public static final kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState PARKING = null;
        public static final kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState TERMINATED = null;

        private static final /* synthetic */ kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState[] $values() {
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.PARKING
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r3 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.DORMANT
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r4 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState[] r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState
                java.lang.String r1 = "CPU_ACQUIRED"
                r2 = 0
                r0.<init>(r1, r2)
                kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.CPU_ACQUIRED = r0
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState
                java.lang.String r1 = "BLOCKING"
                r2 = 1
                r0.<init>(r1, r2)
                kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING = r0
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState
                java.lang.String r1 = "PARKING"
                r2 = 2
                r0.<init>(r1, r2)
                kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.PARKING = r0
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState
                java.lang.String r1 = "DORMANT"
                r2 = 3
                r0.<init>(r1, r2)
                kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.DORMANT = r0
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState
                java.lang.String r1 = "TERMINATED"
                r2 = 4
                r0.<init>(r1, r2)
                kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED = r0
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState[] r0 = $values()
                kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.$VALUES = r0
                return
        }

        WorkerState(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState valueOf(java.lang.String r1) {
                java.lang.Class<kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState> r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = (kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState) r1
                return r1
        }

        public static kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState[] values() {
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState[] r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.$VALUES
                java.lang.Object r0 = r0.clone()
                kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState[] r0 = (kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState[]) r0
                return r0
        }
    }

    static {
            kotlinx.coroutines.scheduling.CoroutineScheduler$Companion r0 = new kotlinx.coroutines.scheduling.CoroutineScheduler$Companion
            r1 = 0
            r0.<init>(r1)
            kotlinx.coroutines.scheduling.CoroutineScheduler.Companion = r0
            java.lang.String r0 = "parkedWorkersStack"
            java.lang.Class<kotlinx.coroutines.scheduling.CoroutineScheduler> r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.class
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU = r0
            java.lang.String r0 = "controlState"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU = r0
            java.lang.String r0 = "_isTerminated"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.scheduling.CoroutineScheduler._isTerminated$FU = r0
            kotlinx.coroutines.internal.Symbol r0 = new kotlinx.coroutines.internal.Symbol
            java.lang.String r1 = "NOT_IN_STACK"
            r0.<init>(r1)
            kotlinx.coroutines.scheduling.CoroutineScheduler.NOT_IN_STACK = r0
            return
    }

    public CoroutineScheduler(int r3, int r4, long r5, java.lang.String r7) {
            r2 = this;
            r2.<init>()
            r2.corePoolSize = r3
            r2.maxPoolSize = r4
            r2.idleWorkerKeepAliveNs = r5
            r2.schedulerName = r7
            r7 = 1
            if (r3 < r7) goto L9d
            java.lang.String r7 = "Max pool size "
            if (r4 < r3) goto L7c
            r0 = 2097150(0x1ffffe, float:2.938733E-39)
            if (r4 > r0) goto L5f
            r0 = 0
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 <= 0) goto L40
            kotlinx.coroutines.scheduling.GlobalQueue r4 = new kotlinx.coroutines.scheduling.GlobalQueue
            r4.<init>()
            r2.globalCpuQueue = r4
            kotlinx.coroutines.scheduling.GlobalQueue r4 = new kotlinx.coroutines.scheduling.GlobalQueue
            r4.<init>()
            r2.globalBlockingQueue = r4
            kotlinx.coroutines.internal.ResizableAtomicArray r4 = new kotlinx.coroutines.internal.ResizableAtomicArray
            int r5 = r3 + 1
            int r5 = r5 * 2
            r4.<init>(r5)
            r2.workers = r4
            long r3 = (long) r3
            r5 = 42
            long r3 = r3 << r5
            r2.controlState = r3
            r3 = 0
            r2._isTerminated = r3
            return
        L40:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Idle worker keep alive time "
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r4 = " must be positive"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L5f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " should not exceed maximal supported number of threads 2097150"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L7c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r7)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r5 = " should be greater than or equals to core pool size "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L9d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Core pool size "
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = " should be at least 1"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public /* synthetic */ CoroutineScheduler(int r7, int r8, long r9, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L6
            long r9 = kotlinx.coroutines.scheduling.TasksKt.IDLE_WORKER_KEEP_ALIVE_NS
        L6:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto Ld
            java.lang.String r11 = kotlinx.coroutines.scheduling.TasksKt.DEFAULT_SCHEDULER_NAME
        Ld:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r5)
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater access$getControlState$FU$p() {
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            return r0
    }

    private final boolean addToGlobalQueue(kotlinx.coroutines.scheduling.Task r3) {
            r2 = this;
            kotlinx.coroutines.scheduling.TaskContext r0 = r3.taskContext
            int r0 = r0.getTaskMode()
            r1 = 1
            if (r0 != r1) goto L10
            kotlinx.coroutines.scheduling.GlobalQueue r0 = r2.globalBlockingQueue
            boolean r3 = r0.addLast(r3)
            goto L16
        L10:
            kotlinx.coroutines.scheduling.GlobalQueue r0 = r2.globalCpuQueue
            boolean r3 = r0.addLast(r3)
        L16:
            return r3
    }

    private final int blockingTasks(long r3) {
            r2 = this;
            r0 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r3 = r3 & r0
            r0 = 21
            long r3 = r3 >> r0
            int r3 = (int) r3
            return r3
    }

    private final int createNewWorker() {
            r9 = this;
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r0 = r9.workers
            monitor-enter(r0)
            boolean r1 = r9.isTerminated()     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto Lc
            monitor-exit(r0)
            r0 = -1
            return r0
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU     // Catch: java.lang.Throwable -> L7c
            long r2 = r1.get(r9)     // Catch: java.lang.Throwable -> L7c
            r4 = 2097151(0x1fffff, double:1.0361303E-317)
            long r6 = r2 & r4
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L7c
            r7 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r2 = r2 & r7
            r7 = 21
            long r2 = r2 >> r7
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L7c
            int r2 = r6 - r2
            r3 = 0
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r3)     // Catch: java.lang.Throwable -> L7c
            int r7 = r9.corePoolSize     // Catch: java.lang.Throwable -> L7c
            if (r2 < r7) goto L2f
            monitor-exit(r0)
            return r3
        L2f:
            int r7 = r9.maxPoolSize     // Catch: java.lang.Throwable -> L7c
            if (r6 < r7) goto L35
            monitor-exit(r0)
            return r3
        L35:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = access$getControlState$FU$p()     // Catch: java.lang.Throwable -> L7c
            long r6 = r3.get(r9)     // Catch: java.lang.Throwable -> L7c
            long r6 = r6 & r4
            int r3 = (int) r6     // Catch: java.lang.Throwable -> L7c
            int r3 = r3 + 1
            if (r3 <= 0) goto L70
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r6 = r9.workers     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r6 = r6.get(r3)     // Catch: java.lang.Throwable -> L7c
            if (r6 != 0) goto L70
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r6 = new kotlinx.coroutines.scheduling.CoroutineScheduler$Worker     // Catch: java.lang.Throwable -> L7c
            r6.<init>(r9, r3)     // Catch: java.lang.Throwable -> L7c
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r7 = r9.workers     // Catch: java.lang.Throwable -> L7c
            r7.setSynchronized(r3, r6)     // Catch: java.lang.Throwable -> L7c
            long r7 = r1.incrementAndGet(r9)     // Catch: java.lang.Throwable -> L7c
            long r4 = r4 & r7
            int r1 = (int) r4
            if (r3 != r1) goto L64
            int r2 = r2 + 1
            monitor-exit(r0)
            r6.start()
            return r2
        L64:
            java.lang.String r1 = "Failed requirement."
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7c
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L7c
            throw r2     // Catch: java.lang.Throwable -> L7c
        L70:
            java.lang.String r1 = "Failed requirement."
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7c
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L7c
            throw r2     // Catch: java.lang.Throwable -> L7c
        L7c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final int createdWorkers(long r3) {
            r2 = this;
            r0 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r0
            int r3 = (int) r3
            return r3
    }

    private final kotlinx.coroutines.scheduling.CoroutineScheduler.Worker currentWorker() {
            r3 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof kotlinx.coroutines.scheduling.CoroutineScheduler.Worker
            r2 = 0
            if (r1 == 0) goto Lc
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r0 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L1a
            kotlinx.coroutines.scheduling.CoroutineScheduler r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.access$getThis$0$p(r0)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L1a
            r2 = r0
        L1a:
            return r2
    }

    private final void decrementBlockingTasks() {
            r3 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = access$getControlState$FU$p()
            r1 = -2097152(0xffffffffffe00000, double:NaN)
            r0.addAndGet(r3, r1)
            return
    }

    private final int decrementCreatedWorkers() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = access$getControlState$FU$p()
            long r0 = r0.getAndDecrement(r4)
            r2 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r2
            int r0 = (int) r0
            return r0
    }

    public static /* synthetic */ void dispatch$default(kotlinx.coroutines.scheduling.CoroutineScheduler r0, java.lang.Runnable r1, kotlinx.coroutines.scheduling.TaskContext r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L6
            kotlinx.coroutines.scheduling.TaskContext r2 = kotlinx.coroutines.scheduling.TasksKt.NonBlockingContext
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            r3 = 0
        Lb:
            r0.dispatch(r1, r2, r3)
            return
    }

    private final int getAvailableCpuPermits() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            long r0 = r0.get(r4)
            r2 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r0 = r0 & r2
            r2 = 42
            long r0 = r0 >> r2
            int r0 = (int) r0
            return r0
    }

    private final int getCreatedWorkers() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = access$getControlState$FU$p()
            long r0 = r0.get(r4)
            r2 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r2
            int r0 = (int) r0
            return r0
    }

    private final long incrementBlockingTasks() {
            r3 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            r1 = 2097152(0x200000, double:1.036131E-317)
            long r0 = r0.addAndGet(r3, r1)
            return r0
    }

    private final int incrementCreatedWorkers() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            long r0 = r0.incrementAndGet(r4)
            r2 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r2
            int r0 = (int) r0
            return r0
    }

    private final void loop$atomicfu(java.util.concurrent.atomic.AtomicLongFieldUpdater r3, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r4, java.lang.Object r5) {
            r2 = this;
        L0:
            long r0 = r3.get(r5)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.invoke(r0)
            goto L0
    }

    private final int parkedWorkersStackNextIndex(kotlinx.coroutines.scheduling.CoroutineScheduler.Worker r2) {
            r1 = this;
            java.lang.Object r2 = r2.getNextParkedWorker()
        L4:
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.NOT_IN_STACK
            if (r2 != r0) goto La
            r2 = -1
            return r2
        La:
            if (r2 != 0) goto Le
            r2 = 0
            return r2
        Le:
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r2 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r2
            int r0 = r2.getIndexInArray()
            if (r0 == 0) goto L17
            return r0
        L17:
            java.lang.Object r2 = r2.getNextParkedWorker()
            goto L4
    }

    private final kotlinx.coroutines.scheduling.CoroutineScheduler.Worker parkedWorkersStackPop() {
            r10 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
        L2:
            long r3 = r0.get(r10)
            r1 = 2097151(0x1fffff, double:1.0361303E-317)
            long r1 = r1 & r3
            int r1 = (int) r1
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r2 = r10.workers
            java.lang.Object r1 = r2.get(r1)
            r7 = r1
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r7 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r7
            if (r7 != 0) goto L18
            r0 = 0
            return r0
        L18:
            r1 = 2097152(0x200000, double:1.036131E-317)
            long r1 = r1 + r3
            r5 = -2097152(0xffffffffffe00000, double:NaN)
            long r1 = r1 & r5
            int r5 = r10.parkedWorkersStackNextIndex(r7)
            if (r5 < 0) goto L2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
            long r8 = (long) r5
            long r8 = r8 | r1
            r1 = r6
            r2 = r10
            r5 = r8
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L2
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.NOT_IN_STACK
            r7.setNextParkedWorker(r0)
            return r7
    }

    private final long releaseCpuPermit() {
            r3 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = access$getControlState$FU$p()
            r1 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r0 = r0.addAndGet(r3, r1)
            return r0
    }

    private final void signalBlockingWork(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L3
            return
        L3:
            boolean r3 = r0.tryUnpark()
            if (r3 == 0) goto La
            return
        La:
            boolean r1 = r0.tryCreateWorker(r1)
            if (r1 == 0) goto L11
            return
        L11:
            r0.tryUnpark()
            return
    }

    private final kotlinx.coroutines.scheduling.Task submitToLocalQueue(kotlinx.coroutines.scheduling.CoroutineScheduler.Worker r3, kotlinx.coroutines.scheduling.Task r4, boolean r5) {
            r2 = this;
            if (r3 != 0) goto L3
            return r4
        L3:
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r3.state
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            if (r0 != r1) goto La
            return r4
        La:
            kotlinx.coroutines.scheduling.TaskContext r0 = r4.taskContext
            int r0 = r0.getTaskMode()
            if (r0 != 0) goto L19
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = r3.state
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.BLOCKING
            if (r0 != r1) goto L19
            return r4
        L19:
            r0 = 1
            r3.mayHaveLocalTasks = r0
            kotlinx.coroutines.scheduling.WorkQueue r3 = r3.localQueue
            kotlinx.coroutines.scheduling.Task r3 = r3.add(r4, r5)
            return r3
    }

    private final boolean tryAcquireCpuPermit() {
            r7 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = access$getControlState$FU$p()
        L4:
            long r3 = r0.get(r7)
            r1 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r1 = r1 & r3
            r5 = 42
            long r1 = r1 >> r5
            int r1 = (int) r1
            if (r1 != 0) goto L16
            r0 = 0
            return r0
        L16:
            r1 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r5 = r3 - r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getControlState$FU$p()
            r2 = r7
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L4
            r0 = 1
            return r0
    }

    private final boolean tryCreateWorker(long r4) {
            r3 = this;
            r0 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r4
            int r0 = (int) r0
            r1 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r4 = r4 & r1
            r1 = 21
            long r4 = r4 >> r1
            int r4 = (int) r4
            int r0 = r0 - r4
            r4 = 0
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r4)
            int r0 = r3.corePoolSize
            if (r5 >= r0) goto L2a
            int r5 = r3.createNewWorker()
            r0 = 1
            if (r5 != r0) goto L27
            int r1 = r3.corePoolSize
            if (r1 <= r0) goto L27
            r3.createNewWorker()
        L27:
            if (r5 <= 0) goto L2a
            return r0
        L2a:
            return r4
    }

    static /* synthetic */ boolean tryCreateWorker$default(kotlinx.coroutines.scheduling.CoroutineScheduler r0, long r1, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            long r1 = r1.get(r0)
        La:
            boolean r0 = r0.tryCreateWorker(r1)
            return r0
    }

    private final boolean tryUnpark() {
            r4 = this;
        L0:
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r0 = r4.parkedWorkersStackPop()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.getWorkerCtl$FU()
            r3 = -1
            boolean r1 = r2.compareAndSet(r0, r3, r1)
            if (r1 == 0) goto L0
            java.lang.Thread r0 = (java.lang.Thread) r0
            java.util.concurrent.locks.LockSupport.unpark(r0)
            r0 = 1
            return r0
    }

    public final int availableCpuPermits(long r3) {
            r2 = this;
            r0 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r3 = r3 & r0
            r0 = 42
            long r3 = r3 >> r0
            int r3 = (int) r3
            return r3
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
            r2 = this;
            r0 = 10000(0x2710, double:4.9407E-320)
            r2.shutdown(r0)
            return
    }

    public final kotlinx.coroutines.scheduling.Task createTask(java.lang.Runnable r4, kotlinx.coroutines.scheduling.TaskContext r5) {
            r3 = this;
            kotlinx.coroutines.scheduling.SchedulerTimeSource r0 = kotlinx.coroutines.scheduling.TasksKt.schedulerTimeSource
            long r0 = r0.nanoTime()
            boolean r2 = r4 instanceof kotlinx.coroutines.scheduling.Task
            if (r2 == 0) goto L11
            kotlinx.coroutines.scheduling.Task r4 = (kotlinx.coroutines.scheduling.Task) r4
            r4.submissionTime = r0
            r4.taskContext = r5
            return r4
        L11:
            kotlinx.coroutines.scheduling.TaskImpl r2 = new kotlinx.coroutines.scheduling.TaskImpl
            r2.<init>(r4, r0, r5)
            kotlinx.coroutines.scheduling.Task r2 = (kotlinx.coroutines.scheduling.Task) r2
            return r2
    }

    public final void dispatch(java.lang.Runnable r6, kotlinx.coroutines.scheduling.TaskContext r7, boolean r8) {
            r5 = this;
            kotlinx.coroutines.AbstractTimeSource r0 = kotlinx.coroutines.AbstractTimeSourceKt.getTimeSource()
            if (r0 == 0) goto L9
            r0.trackTask()
        L9:
            kotlinx.coroutines.scheduling.Task r6 = r5.createTask(r6, r7)
            kotlinx.coroutines.scheduling.TaskContext r7 = r6.taskContext
            int r7 = r7.getTaskMode()
            r0 = 0
            r1 = 1
            if (r7 != r1) goto L19
            r7 = r1
            goto L1a
        L19:
            r7 = r0
        L1a:
            if (r7 == 0) goto L26
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            r3 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2.addAndGet(r5, r3)
            goto L28
        L26:
            r2 = 0
        L28:
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r4 = r5.currentWorker()
            kotlinx.coroutines.scheduling.Task r6 = r5.submitToLocalQueue(r4, r6, r8)
            if (r6 == 0) goto L54
            boolean r6 = r5.addToGlobalQueue(r6)
            if (r6 == 0) goto L39
            goto L54
        L39:
            java.util.concurrent.RejectedExecutionException r6 = new java.util.concurrent.RejectedExecutionException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = r5.schedulerName
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = " was terminated"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L54:
            if (r8 == 0) goto L59
            if (r4 == 0) goto L59
            r0 = r1
        L59:
            if (r7 == 0) goto L5f
            r5.signalBlockingWork(r2, r0)
            goto L65
        L5f:
            if (r0 == 0) goto L62
            return
        L62:
            r5.signalCpuWork()
        L65:
            return
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable r7) {
            r6 = this;
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            dispatch$default(r0, r1, r2, r3, r4, r5)
            return
    }

    public final boolean isTerminated() {
            r1 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler._isTerminated$FU
            int r0 = r0.get(r1)
            if (r0 == 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    public final boolean parkedWorkersStackPush(kotlinx.coroutines.scheduling.CoroutineScheduler.Worker r10) {
            r9 = this;
            java.lang.Object r0 = r10.getNextParkedWorker()
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.NOT_IN_STACK
            if (r0 == r1) goto La
            r10 = 0
            return r10
        La:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
        Lc:
            long r3 = r0.get(r9)
            r1 = 2097151(0x1fffff, double:1.0361303E-317)
            long r1 = r1 & r3
            int r1 = (int) r1
            r5 = 2097152(0x200000, double:1.036131E-317)
            long r5 = r5 + r3
            r7 = -2097152(0xffffffffffe00000, double:NaN)
            long r5 = r5 & r7
            int r2 = r10.getIndexInArray()
            boolean r7 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r7 == 0) goto L30
            if (r2 == 0) goto L2a
            goto L30
        L2a:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            throw r10
        L30:
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r7 = r9.workers
            java.lang.Object r1 = r7.get(r1)
            r10.setNextParkedWorker(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
            long r7 = (long) r2
            long r5 = r5 | r7
            r2 = r9
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto Lc
            r10 = 1
            return r10
    }

    public final void parkedWorkersStackTopUpdate(kotlinx.coroutines.scheduling.CoroutineScheduler.Worker r10, int r11, int r12) {
            r9 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
        L2:
            long r3 = r0.get(r9)
            r1 = 2097151(0x1fffff, double:1.0361303E-317)
            long r1 = r1 & r3
            int r1 = (int) r1
            r5 = 2097152(0x200000, double:1.036131E-317)
            long r5 = r5 + r3
            r7 = -2097152(0xffffffffffe00000, double:NaN)
            long r5 = r5 & r7
            if (r1 != r11) goto L1d
            if (r12 != 0) goto L1c
            int r1 = r9.parkedWorkersStackNextIndex(r10)
            goto L1d
        L1c:
            r1 = r12
        L1d:
            if (r1 < 0) goto L2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
            long r7 = (long) r1
            long r5 = r5 | r7
            r1 = r2
            r2 = r9
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L2
            return
    }

    public final void runSafely(kotlinx.coroutines.scheduling.Task r3) {
            r2 = this;
            r3.run()     // Catch: java.lang.Throwable -> Ld
            kotlinx.coroutines.AbstractTimeSource r3 = kotlinx.coroutines.AbstractTimeSourceKt.getTimeSource()
            if (r3 == 0) goto L20
        L9:
            r3.unTrackTask()
            goto L20
        Ld:
            r3 = move-exception
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L21
            java.lang.Thread$UncaughtExceptionHandler r1 = r0.getUncaughtExceptionHandler()     // Catch: java.lang.Throwable -> L21
            r1.uncaughtException(r0, r3)     // Catch: java.lang.Throwable -> L21
            kotlinx.coroutines.AbstractTimeSource r3 = kotlinx.coroutines.AbstractTimeSourceKt.getTimeSource()
            if (r3 == 0) goto L20
            goto L9
        L20:
            return
        L21:
            r3 = move-exception
            kotlinx.coroutines.AbstractTimeSource r0 = kotlinx.coroutines.AbstractTimeSourceKt.getTimeSource()
            if (r0 == 0) goto L2b
            r0.unTrackTask()
        L2b:
            throw r3
    }

    public final void shutdown(long r8) {
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler._isTerminated$FU
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r0 = r7.currentWorker()
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r1 = r7.workers
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = access$getControlState$FU$p()     // Catch: java.lang.Throwable -> Lbe
            long r3 = r3.get(r7)     // Catch: java.lang.Throwable -> Lbe
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r3 = (int) r3
            monitor-exit(r1)
            if (r2 > r3) goto L5f
            r1 = r2
        L23:
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r4 = r7.workers
            java.lang.Object r4 = r4.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r4 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r4
            if (r4 == r0) goto L5a
        L30:
            boolean r5 = r4.isAlive()
            if (r5 == 0) goto L40
            r5 = r4
            java.lang.Thread r5 = (java.lang.Thread) r5
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r4.join(r8)
            goto L30
        L40:
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r5 = r4.state
            boolean r6 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r6 == 0) goto L53
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r6 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            if (r5 != r6) goto L4d
            goto L53
        L4d:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L53:
            kotlinx.coroutines.scheduling.WorkQueue r4 = r4.localQueue
            kotlinx.coroutines.scheduling.GlobalQueue r5 = r7.globalBlockingQueue
            r4.offloadAllWorkTo(r5)
        L5a:
            if (r1 == r3) goto L5f
            int r1 = r1 + 1
            goto L23
        L5f:
            kotlinx.coroutines.scheduling.GlobalQueue r8 = r7.globalBlockingQueue
            r8.close()
            kotlinx.coroutines.scheduling.GlobalQueue r8 = r7.globalCpuQueue
            r8.close()
        L69:
            if (r0 == 0) goto L71
            kotlinx.coroutines.scheduling.Task r8 = r0.findTask(r2)
            if (r8 != 0) goto Lba
        L71:
            kotlinx.coroutines.scheduling.GlobalQueue r8 = r7.globalCpuQueue
            java.lang.Object r8 = r8.removeFirstOrNull()
            kotlinx.coroutines.scheduling.Task r8 = (kotlinx.coroutines.scheduling.Task) r8
            if (r8 != 0) goto Lba
            kotlinx.coroutines.scheduling.GlobalQueue r8 = r7.globalBlockingQueue
            java.lang.Object r8 = r8.removeFirstOrNull()
            kotlinx.coroutines.scheduling.Task r8 = (kotlinx.coroutines.scheduling.Task) r8
            if (r8 != 0) goto Lba
            if (r0 == 0) goto L8c
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            r0.tryReleaseCpu(r8)
        L8c:
            boolean r8 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r8 == 0) goto Lad
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            long r8 = r8.get(r7)
            r0 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r8 = r8 & r0
            r0 = 42
            long r8 = r8 >> r0
            int r8 = (int) r8
            int r9 = r7.corePoolSize
            if (r8 != r9) goto La7
            goto Lad
        La7:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        Lad:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.parkedWorkersStack$FU
            r0 = 0
            r8.set(r7, r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            r8.set(r7, r0)
            return
        Lba:
            r7.runSafely(r8)
            goto L69
        Lbe:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
    }

    public final void signalCpuWork() {
            r4 = this;
            boolean r0 = r4.tryUnpark()
            if (r0 == 0) goto L7
            return
        L7:
            r0 = 1
            r1 = 0
            r2 = 0
            boolean r0 = tryCreateWorker$default(r4, r2, r0, r1)
            if (r0 == 0) goto L12
            return
        L12:
            r4.tryUnpark()
            return
    }

    public java.lang.String toString() {
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r1 = r12.workers
            int r1 = r1.currentLength()
            r2 = 0
            r3 = 1
            r4 = r2
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r3
        L12:
            if (r8 >= r1) goto L9e
            kotlinx.coroutines.internal.ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler$Worker> r9 = r12.workers
            java.lang.Object r9 = r9.get(r8)
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r9 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r9
            if (r9 != 0) goto L20
            goto L9a
        L20:
            kotlinx.coroutines.scheduling.WorkQueue r10 = r9.localQueue
            int r10 = r10.getSize$kotlinx_coroutines_core()
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r9 = r9.state
            int[] r11 = kotlinx.coroutines.scheduling.CoroutineScheduler.WhenMappings.$EnumSwitchMapping$0
            int r9 = r9.ordinal()
            r9 = r11[r9]
            if (r9 == r3) goto L98
            r11 = 2
            if (r9 == r11) goto L7c
            r11 = 3
            if (r9 == r11) goto L60
            r11 = 4
            if (r9 == r11) goto L42
            r10 = 5
            if (r9 == r10) goto L3f
            goto L9a
        L3f:
            int r7 = r7 + 1
            goto L9a
        L42:
            int r6 = r6 + 1
            if (r10 <= 0) goto L9a
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r10 = r11.append(r10)
            r11 = 100
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.add(r10)
            goto L9a
        L60:
            int r2 = r2 + 1
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r10 = r11.append(r10)
            r11 = 99
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.add(r10)
            goto L9a
        L7c:
            int r4 = r4 + 1
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r10 = r11.append(r10)
            r11 = 98
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.add(r10)
            goto L9a
        L98:
            int r5 = r5 + 1
        L9a:
            int r8 = r8 + 1
            goto L12
        L9e:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.controlState$FU
            long r8 = r1.get(r12)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r12.schedulerName
            java.lang.StringBuilder r3 = r1.append(r3)
            r10 = 64
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.String r10 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r12)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.String r10 = "[Pool Size {core = "
            java.lang.StringBuilder r3 = r3.append(r10)
            int r10 = r12.corePoolSize
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.String r10 = ", max = "
            java.lang.StringBuilder r3 = r3.append(r10)
            int r10 = r12.maxPoolSize
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.String r10 = "}, Worker States {CPU = "
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = ", blocking = "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r3 = ", parked = "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r3 = ", dormant = "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r3 = ", terminated = "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r3 = "}, running workers queues = "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = ", global CPU queue size = "
            java.lang.StringBuilder r0 = r0.append(r2)
            kotlinx.coroutines.scheduling.GlobalQueue r2 = r12.globalCpuQueue
            int r2 = r2.getSize()
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = ", global blocking queue size = "
            java.lang.StringBuilder r0 = r0.append(r2)
            kotlinx.coroutines.scheduling.GlobalQueue r2 = r12.globalBlockingQueue
            int r2 = r2.getSize()
            r0.append(r2)
            java.lang.String r0 = ", Control State {created workers= "
            java.lang.StringBuilder r0 = r1.append(r0)
            r2 = 2097151(0x1fffff, double:1.0361303E-317)
            long r2 = r2 & r8
            int r2 = (int) r2
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = ", blocking tasks = "
            java.lang.StringBuilder r0 = r0.append(r2)
            r2 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r2 = r2 & r8
            r4 = 21
            long r2 = r2 >> r4
            int r2 = (int) r2
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = ", CPUs acquired = "
            java.lang.StringBuilder r0 = r0.append(r2)
            int r2 = r12.corePoolSize
            r3 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r3 = r3 & r8
            r5 = 42
            long r3 = r3 >> r5
            int r3 = (int) r3
            int r2 = r2 - r3
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = "}]"
            r0.append(r2)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
