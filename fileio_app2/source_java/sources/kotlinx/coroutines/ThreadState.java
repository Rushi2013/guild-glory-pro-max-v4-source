package kotlinx.coroutines;
/* compiled from: Interruptible.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002#\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u0007B\r\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0006\u0010\u0018\u001a\u00020\u0006R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/ThreadState;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "job", "Lkotlinx/coroutines/Job;", "(Lkotlinx/coroutines/Job;)V", "_state", "Lkotlinx/atomicfu/AtomicInt;", "cancelHandle", "Lkotlinx/coroutines/DisposableHandle;", "targetThread", "Ljava/lang/Thread;", "kotlin.jvm.PlatformType", "clearInterrupt", "invalidState", "", "state", "", "invoke", "setup", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class ThreadState implements kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> {
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater _state$FU = null;
    @kotlin.jvm.Volatile
    private volatile int _state;
    private kotlinx.coroutines.DisposableHandle cancelHandle;
    private final kotlinx.coroutines.Job job;
    private final java.lang.Thread targetThread;

    static {
            java.lang.Class<kotlinx.coroutines.ThreadState> r0 = kotlinx.coroutines.ThreadState.class
            java.lang.String r1 = "_state"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            kotlinx.coroutines.ThreadState._state$FU = r0
            return
    }

    public ThreadState(kotlinx.coroutines.Job r1) {
            r0 = this;
            r0.<init>()
            r0.job = r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r0.targetThread = r1
            return
    }

    private final java.lang.Void invalidState(int r4) {
            r3 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal state "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    private final void loop$atomicfu(java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r3, java.lang.Object r4) {
            r1 = this;
        L0:
            int r0 = r2.get(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.invoke(r0)
            goto L0
    }

    public final void clearInterrupt() {
            r4 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.ThreadState._state$FU
        L2:
            int r1 = r0.get(r4)
            if (r1 == 0) goto L1b
            r2 = 2
            if (r1 == r2) goto L2
            r0 = 3
            if (r1 != r0) goto L12
            java.lang.Thread.interrupted()
            return
        L12:
            r4.invalidState(r1)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L1b:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.ThreadState._state$FU
            r3 = 1
            boolean r1 = r2.compareAndSet(r4, r1, r3)
            if (r1 == 0) goto L2
            kotlinx.coroutines.DisposableHandle r0 = r4.cancelHandle
            if (r0 == 0) goto L2b
            r0.dispose()
        L2b:
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.invoke2(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public void invoke2(java.lang.Throwable r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = kotlinx.coroutines.ThreadState._state$FU
        L2:
            int r0 = r5.get(r4)
            r1 = 3
            r2 = 2
            if (r0 == 0) goto L1c
            r5 = 1
            if (r0 == r5) goto L1b
            if (r0 == r2) goto L1b
            if (r0 != r1) goto L12
            goto L1b
        L12:
            r4.invalidState(r0)
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        L1b:
            return
        L1c:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.ThreadState._state$FU
            boolean r0 = r3.compareAndSet(r4, r0, r2)
            if (r0 == 0) goto L2
            java.lang.Thread r5 = r4.targetThread
            r5.interrupt()
            r3.set(r4, r1)
            return
    }

    public final void setup() {
            r4 = this;
            kotlinx.coroutines.Job r0 = r4.job
            r1 = 1
            r2 = r4
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlinx.coroutines.DisposableHandle r0 = r0.invokeOnCompletion(r1, r1, r2)
            r4.cancelHandle = r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.ThreadState._state$FU
        Le:
            int r1 = r0.get(r4)
            if (r1 == 0) goto L25
            r0 = 2
            if (r1 == r0) goto L24
            r0 = 3
            if (r1 != r0) goto L1b
            goto L24
        L1b:
            r4.invalidState(r1)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L24:
            return
        L25:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.ThreadState._state$FU
            r3 = 0
            boolean r1 = r2.compareAndSet(r4, r1, r3)
            if (r1 == 0) goto Le
            return
    }
}
