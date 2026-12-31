package androidx.compose.runtime;
/* compiled from: ActualAndroid.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u0002H\u00070\tH\u0096@¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/DefaultChoreographerFrameClock;", "Landroidx/compose/runtime/MonotonicFrameClock;", "()V", "choreographer", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "withFrameNanos", "R", "onFrame", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeNanos", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultChoreographerFrameClock implements androidx.compose.runtime.MonotonicFrameClock {
    public static final androidx.compose.runtime.DefaultChoreographerFrameClock INSTANCE = null;
    private static final android.view.Choreographer choreographer = null;

    static {
            androidx.compose.runtime.DefaultChoreographerFrameClock r0 = new androidx.compose.runtime.DefaultChoreographerFrameClock
            r0.<init>()
            androidx.compose.runtime.DefaultChoreographerFrameClock.INSTANCE = r0
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            androidx.compose.runtime.DefaultChoreographerFrameClock$choreographer$1 r1 = new androidx.compose.runtime.DefaultChoreographerFrameClock$choreographer$1
            r2 = 0
            r1.<init>(r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.runBlocking(r0, r1)
            android.view.Choreographer r0 = (android.view.Choreographer) r0
            androidx.compose.runtime.DefaultChoreographerFrameClock.choreographer = r0
            return
    }

    private DefaultChoreographerFrameClock() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ android.view.Choreographer access$getChoreographer$p() {
            android.view.Choreographer r0 = androidx.compose.runtime.DefaultChoreographerFrameClock.choreographer
            return r0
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

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public <R> java.lang.Object withFrameNanos(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r4, kotlin.coroutines.Continuation<? super R> r5) {
            r3 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$callback$1 r2 = new androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$callback$1
            r2.<init>(r1, r4)
            android.view.Choreographer$FrameCallback r2 = (android.view.Choreographer.FrameCallback) r2
            android.view.Choreographer r4 = access$getChoreographer$p()
            r4.postFrameCallback(r2)
            androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$1 r4 = new androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$1
            r4.<init>(r2)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r1.invokeOnCancellation(r4)
            java.lang.Object r4 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L35
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L35:
            return r4
    }
}
