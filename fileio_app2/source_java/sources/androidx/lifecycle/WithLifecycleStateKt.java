package androidx.lifecycle;
/* compiled from: WithLifecycleState.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0081@¢\u0006\u0002\u0010\u000b\u001a(\u0010\f\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\r\u001a(\u0010\f\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u000e2\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\u000f\u001a(\u0010\u0010\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\r\u001a(\u0010\u0010\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u000e2\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\u000f\u001a(\u0010\u0011\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\r\u001a(\u0010\u0011\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u000e2\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\u000f\u001a0\u0010\u0012\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\u0013\u001a0\u0010\u0012\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00042\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0086H¢\u0006\u0002\u0010\u0014\u001a0\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0081H¢\u0006\u0002\u0010\u0013¨\u0006\u0016"}, d2 = {"suspendWithStateAtLeastUnchecked", "R", "Landroidx/lifecycle/Lifecycle;", "state", "Landroidx/lifecycle/Lifecycle$State;", "dispatchNeeded", "", "lifecycleDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "block", "Lkotlin/Function0;", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;ZLkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withCreated", "(Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withResumed", "withStarted", "withStateAtLeast", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withStateAtLeastUnchecked", "lifecycle-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class WithLifecycleStateKt {
    public static final <R> java.lang.Object suspendWithStateAtLeastUnchecked(androidx.lifecycle.Lifecycle r3, androidx.lifecycle.Lifecycle.State r4, boolean r5, kotlinx.coroutines.CoroutineDispatcher r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r8)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 r2 = new androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            r2.<init>(r4, r3, r1, r7)
            if (r5 == 0) goto L26
            kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$lambda$2$$inlined$Runnable$1 r5 = new androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$lambda$2$$inlined$Runnable$1
            r5.<init>(r3, r2)
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            r6.mo8183dispatch(r4, r5)
            goto L2c
        L26:
            r4 = r2
            androidx.lifecycle.LifecycleObserver r4 = (androidx.lifecycle.LifecycleObserver) r4
            r3.addObserver(r4)
        L2c:
            androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2 r4 = new androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2
            r4.<init>(r6, r3, r2)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r1.invokeOnCancellation(r4)
            java.lang.Object r3 = r0.getResult()
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L43
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8)
        L43:
            return r3
    }

    public static final <R> java.lang.Object withCreated(androidx.lifecycle.Lifecycle r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.CREATED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r2 = r0.isDispatchNeeded(r2)
            if (r2 != 0) goto L34
            androidx.lifecycle.Lifecycle$State r3 = r6.getCurrentState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r3 == r4) goto L2e
            androidx.lifecycle.Lifecycle$State r3 = r6.getCurrentState()
            r4 = r1
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r3 = r3.compareTo(r4)
            if (r3 < 0) goto L34
            java.lang.Object r6 = r7.invoke()
            goto L45
        L2e:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L34:
            r3 = r0
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r0 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r0.<init>(r7)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r0 = r6
            r5 = r8
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L45:
            return r6
    }

    public static final <R> java.lang.Object withCreated(androidx.lifecycle.LifecycleOwner r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            androidx.lifecycle.Lifecycle r0 = r6.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.CREATED
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r6 = r6.getImmediate()
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r2 = r6.isDispatchNeeded(r2)
            if (r2 != 0) goto L38
            androidx.lifecycle.Lifecycle$State r3 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r3 == r4) goto L32
            androidx.lifecycle.Lifecycle$State r3 = r0.getCurrentState()
            r4 = r1
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r3 = r3.compareTo(r4)
            if (r3 < 0) goto L38
            java.lang.Object r6 = r7.invoke()
            goto L48
        L32:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L38:
            r3 = r6
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r6 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r6.<init>(r7)
            r4 = r6
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r5 = r8
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L48:
            return r6
    }

    private static final <R> java.lang.Object withCreated$$forInline(androidx.lifecycle.Lifecycle r0, kotlin.jvm.functions.Function0<? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.CREATED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }

    private static final <R> java.lang.Object withCreated$$forInline(androidx.lifecycle.LifecycleOwner r0, kotlin.jvm.functions.Function0<? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.CREATED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }

    public static final <R> java.lang.Object withResumed(androidx.lifecycle.Lifecycle r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.RESUMED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r2 = r0.isDispatchNeeded(r2)
            if (r2 != 0) goto L34
            androidx.lifecycle.Lifecycle$State r3 = r6.getCurrentState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r3 == r4) goto L2e
            androidx.lifecycle.Lifecycle$State r3 = r6.getCurrentState()
            r4 = r1
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r3 = r3.compareTo(r4)
            if (r3 < 0) goto L34
            java.lang.Object r6 = r7.invoke()
            goto L45
        L2e:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L34:
            r3 = r0
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r0 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r0.<init>(r7)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r0 = r6
            r5 = r8
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L45:
            return r6
    }

    public static final <R> java.lang.Object withResumed(androidx.lifecycle.LifecycleOwner r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            androidx.lifecycle.Lifecycle r0 = r6.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.RESUMED
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r6 = r6.getImmediate()
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r2 = r6.isDispatchNeeded(r2)
            if (r2 != 0) goto L38
            androidx.lifecycle.Lifecycle$State r3 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r3 == r4) goto L32
            androidx.lifecycle.Lifecycle$State r3 = r0.getCurrentState()
            r4 = r1
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r3 = r3.compareTo(r4)
            if (r3 < 0) goto L38
            java.lang.Object r6 = r7.invoke()
            goto L48
        L32:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L38:
            r3 = r6
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r6 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r6.<init>(r7)
            r4 = r6
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r5 = r8
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L48:
            return r6
    }

    private static final <R> java.lang.Object withResumed$$forInline(androidx.lifecycle.Lifecycle r0, kotlin.jvm.functions.Function0<? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }

    private static final <R> java.lang.Object withResumed$$forInline(androidx.lifecycle.LifecycleOwner r0, kotlin.jvm.functions.Function0<? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }

    public static final <R> java.lang.Object withStarted(androidx.lifecycle.Lifecycle r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.STARTED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r2 = r0.isDispatchNeeded(r2)
            if (r2 != 0) goto L34
            androidx.lifecycle.Lifecycle$State r3 = r6.getCurrentState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r3 == r4) goto L2e
            androidx.lifecycle.Lifecycle$State r3 = r6.getCurrentState()
            r4 = r1
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r3 = r3.compareTo(r4)
            if (r3 < 0) goto L34
            java.lang.Object r6 = r7.invoke()
            goto L45
        L2e:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L34:
            r3 = r0
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r0 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r0.<init>(r7)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r0 = r6
            r5 = r8
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L45:
            return r6
    }

    public static final <R> java.lang.Object withStarted(androidx.lifecycle.LifecycleOwner r6, kotlin.jvm.functions.Function0<? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            androidx.lifecycle.Lifecycle r0 = r6.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.STARTED
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r6 = r6.getImmediate()
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r2 = r6.isDispatchNeeded(r2)
            if (r2 != 0) goto L38
            androidx.lifecycle.Lifecycle$State r3 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r3 == r4) goto L32
            androidx.lifecycle.Lifecycle$State r3 = r0.getCurrentState()
            r4 = r1
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r3 = r3.compareTo(r4)
            if (r3 < 0) goto L38
            java.lang.Object r6 = r7.invoke()
            goto L48
        L32:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L38:
            r3 = r6
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r6 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r6.<init>(r7)
            r4 = r6
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r5 = r8
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L48:
            return r6
    }

    private static final <R> java.lang.Object withStarted$$forInline(androidx.lifecycle.Lifecycle r0, kotlin.jvm.functions.Function0<? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.STARTED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }

    private static final <R> java.lang.Object withStarted$$forInline(androidx.lifecycle.LifecycleOwner r0, kotlin.jvm.functions.Function0<? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.STARTED
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }

    public static final <R> java.lang.Object withStateAtLeast(androidx.lifecycle.Lifecycle r8, androidx.lifecycle.Lifecycle.State r9, kotlin.jvm.functions.Function0<? extends R> r10, kotlin.coroutines.Continuation<? super R> r11) {
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.CREATED
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r0 = r9.compareTo(r0)
            if (r0 < 0) goto L4f
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r1 = r11.getContext()
            boolean r4 = r0.isDispatchNeeded(r1)
            if (r4 != 0) goto L3c
            androidx.lifecycle.Lifecycle$State r1 = r8.getCurrentState()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 == r2) goto L36
            androidx.lifecycle.Lifecycle$State r1 = r8.getCurrentState()
            r2 = r9
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r1 = r1.compareTo(r2)
            if (r1 < 0) goto L3c
            java.lang.Object r8 = r10.invoke()
            goto L4e
        L36:
            androidx.lifecycle.LifecycleDestroyedException r8 = new androidx.lifecycle.LifecycleDestroyedException
            r8.<init>()
            throw r8
        L3c:
            r5 = r0
            kotlinx.coroutines.CoroutineDispatcher r5 = (kotlinx.coroutines.CoroutineDispatcher) r5
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r0 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r0.<init>(r10)
            r6 = r0
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r2 = r8
            r3 = r9
            r7 = r11
            java.lang.Object r8 = suspendWithStateAtLeastUnchecked(r2, r3, r4, r5, r6, r7)
        L4e:
            return r8
        L4f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "target state must be CREATED or greater, found "
            r8.<init>(r10)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    public static final <R> java.lang.Object withStateAtLeast(androidx.lifecycle.LifecycleOwner r6, androidx.lifecycle.Lifecycle.State r7, kotlin.jvm.functions.Function0<? extends R> r8, kotlin.coroutines.Continuation<? super R> r9) {
            androidx.lifecycle.Lifecycle r0 = r6.getLifecycle()
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.CREATED
            java.lang.Enum r6 = (java.lang.Enum) r6
            int r6 = r7.compareTo(r6)
            if (r6 < 0) goto L52
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r6 = r6.getImmediate()
            kotlin.coroutines.CoroutineContext r1 = r9.getContext()
            boolean r2 = r6.isDispatchNeeded(r1)
            if (r2 != 0) goto L40
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r3 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 == r3) goto L3a
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            r3 = r7
            java.lang.Enum r3 = (java.lang.Enum) r3
            int r1 = r1.compareTo(r3)
            if (r1 < 0) goto L40
            java.lang.Object r6 = r8.invoke()
            goto L51
        L3a:
            androidx.lifecycle.LifecycleDestroyedException r6 = new androidx.lifecycle.LifecycleDestroyedException
            r6.<init>()
            throw r6
        L40:
            r3 = r6
            kotlinx.coroutines.CoroutineDispatcher r3 = (kotlinx.coroutines.CoroutineDispatcher) r3
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r6 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r6.<init>(r8)
            r4 = r6
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r1 = r7
            r5 = r9
            java.lang.Object r6 = suspendWithStateAtLeastUnchecked(r0, r1, r2, r3, r4, r5)
        L51:
            return r6
        L52:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "target state must be CREATED or greater, found "
            r6.<init>(r8)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    private static final <R> java.lang.Object withStateAtLeast$$forInline(androidx.lifecycle.Lifecycle r0, androidx.lifecycle.Lifecycle.State r1, kotlin.jvm.functions.Function0<? extends R> r2, kotlin.coroutines.Continuation<? super R> r3) {
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.CREATED
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r0 = r1.compareTo(r0)
            if (r0 < 0) goto L1a
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
        L1a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "target state must be CREATED or greater, found "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    private static final <R> java.lang.Object withStateAtLeast$$forInline(androidx.lifecycle.LifecycleOwner r0, androidx.lifecycle.Lifecycle.State r1, kotlin.jvm.functions.Function0<? extends R> r2, kotlin.coroutines.Continuation<? super R> r3) {
            r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.CREATED
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r0 = r1.compareTo(r0)
            if (r0 < 0) goto L1d
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
        L1d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "target state must be CREATED or greater, found "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final <R> java.lang.Object withStateAtLeastUnchecked(androidx.lifecycle.Lifecycle r8, androidx.lifecycle.Lifecycle.State r9, kotlin.jvm.functions.Function0<? extends R> r10, kotlin.coroutines.Continuation<? super R> r11) {
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r1 = r11.getContext()
            boolean r4 = r0.isDispatchNeeded(r1)
            if (r4 != 0) goto L32
            androidx.lifecycle.Lifecycle$State r1 = r8.getCurrentState()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 == r2) goto L2c
            androidx.lifecycle.Lifecycle$State r1 = r8.getCurrentState()
            r2 = r9
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r1 = r1.compareTo(r2)
            if (r1 < 0) goto L32
            java.lang.Object r8 = r10.invoke()
            return r8
        L2c:
            androidx.lifecycle.LifecycleDestroyedException r8 = new androidx.lifecycle.LifecycleDestroyedException
            r8.<init>()
            throw r8
        L32:
            r5 = r0
            kotlinx.coroutines.CoroutineDispatcher r5 = (kotlinx.coroutines.CoroutineDispatcher) r5
            androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 r0 = new androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2
            r0.<init>(r10)
            r6 = r0
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r2 = r8
            r3 = r9
            r7 = r11
            java.lang.Object r8 = suspendWithStateAtLeastUnchecked(r2, r3, r4, r5, r6, r7)
            return r8
    }

    private static final <R> java.lang.Object withStateAtLeastUnchecked$$forInline(androidx.lifecycle.Lifecycle r0, androidx.lifecycle.Lifecycle.State r1, kotlin.jvm.functions.Function0<? extends R> r2, kotlin.coroutines.Continuation<? super R> r3) {
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            r0.getImmediate()
            r0 = 3
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = 0
            r0.getContext()
            throw r0
    }
}
