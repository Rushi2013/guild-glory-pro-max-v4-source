package androidx.compose.runtime;
/* compiled from: BroadcastFrameClock.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0014\u001a\u00020\u00042\f\b\u0002\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\nH\u0002J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cJ(\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u0002H\u001e0 H\u0096@¢\u0006\u0002\u0010!R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/compose/runtime/BroadcastFrameClock;", "Landroidx/compose/runtime/MonotonicFrameClock;", "onNewAwaiters", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "awaiters", "", "Landroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter;", "failureCause", "", "hasAwaiters", "", "getHasAwaiters", "()Z", "hasAwaitersUnlocked", "Landroidx/compose/runtime/AtomicInt;", "lock", "", "spareList", "cancel", "cancellationException", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "fail", "cause", "sendFrame", "timeNanos", "", "withFrameNanos", "R", "onFrame", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameAwaiter", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BroadcastFrameClock implements androidx.compose.runtime.MonotonicFrameClock {
    public static final int $stable = 8;
    private java.util.List<androidx.compose.runtime.BroadcastFrameClock.FrameAwaiter<?>> awaiters;
    private java.lang.Throwable failureCause;
    private final androidx.compose.runtime.AtomicInt hasAwaitersUnlocked;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onNewAwaiters;
    private java.util.List<androidx.compose.runtime.BroadcastFrameClock.FrameAwaiter<?>> spareList;

    /* compiled from: BroadcastFrameClock.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter;", "R", "", "onFrame", "Lkotlin/Function1;", "", "continuation", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "getContinuation", "()Lkotlin/coroutines/Continuation;", "getOnFrame", "()Lkotlin/jvm/functions/Function1;", "resume", "", "timeNanos", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class FrameAwaiter<R> {
        private final kotlin.coroutines.Continuation<R> continuation;
        private final kotlin.jvm.functions.Function1<java.lang.Long, R> onFrame;

        public FrameAwaiter(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
                r0 = this;
                r0.<init>()
                r0.onFrame = r1
                r0.continuation = r2
                return
        }

        public final kotlin.coroutines.Continuation<R> getContinuation() {
                r1 = this;
                kotlin.coroutines.Continuation<R> r0 = r1.continuation
                return r0
        }

        public final kotlin.jvm.functions.Function1<java.lang.Long, R> getOnFrame() {
                r1 = this;
                kotlin.jvm.functions.Function1<java.lang.Long, R> r0 = r1.onFrame
                return r0
        }

        public final void resume(long r3) {
                r2 = this;
                kotlin.coroutines.Continuation<R> r0 = r2.continuation
                kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L16
                r1 = r2
                androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter r1 = (androidx.compose.runtime.BroadcastFrameClock.FrameAwaiter) r1     // Catch: java.lang.Throwable -> L16
                kotlin.jvm.functions.Function1<java.lang.Long, R> r1 = r2.onFrame     // Catch: java.lang.Throwable -> L16
                java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L16
                java.lang.Object r3 = r1.invoke(r3)     // Catch: java.lang.Throwable -> L16
                java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)     // Catch: java.lang.Throwable -> L16
                goto L21
            L16:
                r3 = move-exception
                kotlin.Result$Companion r4 = kotlin.Result.Companion
                java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
                java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)
            L21:
                r0.resumeWith(r3)
                return
        }
    }

    static {
            return
    }

    public BroadcastFrameClock() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public BroadcastFrameClock(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            r1.onNewAwaiters = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.lock = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r1.awaiters = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r1.spareList = r2
            androidx.compose.runtime.AtomicInt r2 = new androidx.compose.runtime.AtomicInt
            r0 = 0
            r2.<init>(r0)
            r1.hasAwaitersUnlocked = r2
            return
    }

    public /* synthetic */ BroadcastFrameClock(kotlin.jvm.functions.Function0 r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ void access$fail(androidx.compose.runtime.BroadcastFrameClock r0, java.lang.Throwable r1) {
            r0.fail(r1)
            return
    }

    public static final /* synthetic */ java.util.List access$getAwaiters$p(androidx.compose.runtime.BroadcastFrameClock r0) {
            java.util.List<androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter<?>> r0 = r0.awaiters
            return r0
    }

    public static final /* synthetic */ java.lang.Throwable access$getFailureCause$p(androidx.compose.runtime.BroadcastFrameClock r0) {
            java.lang.Throwable r0 = r0.failureCause
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.AtomicInt access$getHasAwaitersUnlocked$p(androidx.compose.runtime.BroadcastFrameClock r0) {
            androidx.compose.runtime.AtomicInt r0 = r0.hasAwaitersUnlocked
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getLock$p(androidx.compose.runtime.BroadcastFrameClock r0) {
            java.lang.Object r0 = r0.lock
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnNewAwaiters$p(androidx.compose.runtime.BroadcastFrameClock r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onNewAwaiters
            return r0
    }

    public static /* synthetic */ void cancel$default(androidx.compose.runtime.BroadcastFrameClock r0, java.util.concurrent.CancellationException r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto Lb
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "clock cancelled"
            r1.<init>(r2)
        Lb:
            r0.cancel(r1)
            return
    }

    private final void fail(java.lang.Throwable r8) {
            r7 = this;
            java.lang.Object r0 = r7.lock
            monitor-enter(r0)
            java.lang.Throwable r1 = r7.failureCause     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto L9
            monitor-exit(r0)
            return
        L9:
            r7.failureCause = r8     // Catch: java.lang.Throwable -> L3d
            java.util.List<androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter<?>> r1 = r7.awaiters     // Catch: java.lang.Throwable -> L3d
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L3d
            r3 = 0
            r4 = r3
        L13:
            if (r4 >= r2) goto L2f
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter r5 = (androidx.compose.runtime.BroadcastFrameClock.FrameAwaiter) r5     // Catch: java.lang.Throwable -> L3d
            kotlin.coroutines.Continuation r5 = r5.getContinuation()     // Catch: java.lang.Throwable -> L3d
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r8)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r6 = kotlin.Result.m6622constructorimpl(r6)     // Catch: java.lang.Throwable -> L3d
            r5.resumeWith(r6)     // Catch: java.lang.Throwable -> L3d
            int r4 = r4 + 1
            goto L13
        L2f:
            java.util.List<androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter<?>> r8 = r7.awaiters     // Catch: java.lang.Throwable -> L3d
            r8.clear()     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.AtomicInt r8 = r7.hasAwaitersUnlocked     // Catch: java.lang.Throwable -> L3d
            r8.set(r3)     // Catch: java.lang.Throwable -> L3d
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r0)
            return
        L3d:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    public final void cancel(java.util.concurrent.CancellationException r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.fail(r1)
            return
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r1, kotlin.jvm.functions.Function2<? super R, ? super kotlin.coroutines.CoroutineContext.Element, ? extends R> r2) {
            r0 = this;
            java.lang.Object r1 = androidx.compose.runtime.MonotonicFrameClock.DefaultImpls.fold(r0, r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends kotlin.coroutines.CoroutineContext.Element> E get(kotlin.coroutines.CoroutineContext.Key<E> r1) {
            r0 = this;
            kotlin.coroutines.CoroutineContext$Element r1 = androidx.compose.runtime.MonotonicFrameClock.DefaultImpls.get(r0, r1)
            return r1
    }

    public final boolean getHasAwaiters() {
            r1 = this;
            androidx.compose.runtime.AtomicInt r0 = r1.hasAwaitersUnlocked
            int r0 = r0.get()
            if (r0 == 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext minusKey(kotlin.coroutines.CoroutineContext.Key<?> r1) {
            r0 = this;
            kotlin.coroutines.CoroutineContext r1 = androidx.compose.runtime.MonotonicFrameClock.DefaultImpls.minusKey(r0, r1)
            return r1
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext plus(kotlin.coroutines.CoroutineContext r1) {
            r0 = this;
            kotlin.coroutines.CoroutineContext r1 = androidx.compose.runtime.MonotonicFrameClock.DefaultImpls.plus(r0, r1)
            return r1
    }

    public final void sendFrame(long r6) {
            r5 = this;
            java.lang.Object r0 = r5.lock
            monitor-enter(r0)
            java.util.List<androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter<?>> r1 = r5.awaiters     // Catch: java.lang.Throwable -> L2a
            java.util.List<androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter<?>> r2 = r5.spareList     // Catch: java.lang.Throwable -> L2a
            r5.awaiters = r2     // Catch: java.lang.Throwable -> L2a
            r5.spareList = r1     // Catch: java.lang.Throwable -> L2a
            androidx.compose.runtime.AtomicInt r2 = r5.hasAwaitersUnlocked     // Catch: java.lang.Throwable -> L2a
            r3 = 0
            r2.set(r3)     // Catch: java.lang.Throwable -> L2a
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L2a
        L15:
            if (r3 >= r2) goto L23
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L2a
            androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter r4 = (androidx.compose.runtime.BroadcastFrameClock.FrameAwaiter) r4     // Catch: java.lang.Throwable -> L2a
            r4.resume(r6)     // Catch: java.lang.Throwable -> L2a
            int r3 = r3 + 1
            goto L15
        L23:
            r1.clear()     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)
            return
        L2a:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public <R> java.lang.Object withFrameNanos(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            r6 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r8)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter r3 = new androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter
            r4 = r1
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r3.<init>(r7, r4)
            java.lang.Object r7 = access$getLock$p(r6)
            monitor-enter(r7)
            java.lang.Throwable r4 = access$getFailureCause$p(r6)     // Catch: java.lang.Throwable -> L7b
            if (r4 == 0) goto L34
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L7b
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)     // Catch: java.lang.Throwable -> L7b
            r1.resumeWith(r2)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r7)
            goto L6d
        L34:
            java.util.List r4 = access$getAwaiters$p(r6)     // Catch: java.lang.Throwable -> L7b
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L7b
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L7b
            java.util.List r5 = access$getAwaiters$p(r6)     // Catch: java.lang.Throwable -> L7b
            r5.add(r3)     // Catch: java.lang.Throwable -> L7b
            if (r4 == 0) goto L4e
            androidx.compose.runtime.AtomicInt r5 = access$getHasAwaitersUnlocked$p(r6)     // Catch: java.lang.Throwable -> L7b
            r5.set(r2)     // Catch: java.lang.Throwable -> L7b
        L4e:
            monitor-exit(r7)
            androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$1 r7 = new androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$1
            r7.<init>(r6, r3)
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r1.invokeOnCancellation(r7)
            if (r4 == 0) goto L6d
            kotlin.jvm.functions.Function0 r7 = access$getOnNewAwaiters$p(r6)
            if (r7 == 0) goto L6d
            kotlin.jvm.functions.Function0 r7 = access$getOnNewAwaiters$p(r6)     // Catch: java.lang.Throwable -> L69
            r7.invoke()     // Catch: java.lang.Throwable -> L69
            goto L6d
        L69:
            r7 = move-exception
            access$fail(r6, r7)
        L6d:
            java.lang.Object r7 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r0) goto L7a
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8)
        L7a:
            return r7
        L7b:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
    }
}
