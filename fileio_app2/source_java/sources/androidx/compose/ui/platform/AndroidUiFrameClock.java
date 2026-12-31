package androidx.compose.ui.platform;
/* compiled from: AndroidUiFrameClock.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J(\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H\u000b0\rH\u0096@¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/AndroidUiFrameClock;", "Landroidx/compose/runtime/MonotonicFrameClock;", "choreographer", "Landroid/view/Choreographer;", "(Landroid/view/Choreographer;)V", "dispatcher", "Landroidx/compose/ui/platform/AndroidUiDispatcher;", "(Landroid/view/Choreographer;Landroidx/compose/ui/platform/AndroidUiDispatcher;)V", "getChoreographer", "()Landroid/view/Choreographer;", "withFrameNanos", "R", "onFrame", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidUiFrameClock implements androidx.compose.runtime.MonotonicFrameClock {
    public static final int $stable = 8;
    private final android.view.Choreographer choreographer;
    private final androidx.compose.ui.platform.AndroidUiDispatcher dispatcher;

    static {
            return
    }

    public AndroidUiFrameClock(android.view.Choreographer r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public AndroidUiFrameClock(android.view.Choreographer r1, androidx.compose.ui.platform.AndroidUiDispatcher r2) {
            r0 = this;
            r0.<init>()
            r0.choreographer = r1
            r0.dispatcher = r2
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

    public final android.view.Choreographer getChoreographer() {
            r1 = this;
            android.view.Choreographer r0 = r1.choreographer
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

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public <R> java.lang.Object withFrameNanos(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r6, kotlin.coroutines.Continuation<? super R> r7) {
            r5 = this;
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = r5.dispatcher
            if (r0 != 0) goto L18
            kotlin.coroutines.CoroutineContext r0 = r7.getContext()
            kotlin.coroutines.ContinuationInterceptor$Key r1 = kotlin.coroutines.ContinuationInterceptor.Key
            kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
            boolean r1 = r0 instanceof androidx.compose.ui.platform.AndroidUiDispatcher
            if (r1 == 0) goto L17
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = (androidx.compose.ui.platform.AndroidUiDispatcher) r0
            goto L18
        L17:
            r0 = 0
        L18:
            kotlinx.coroutines.CancellableContinuationImpl r1 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r7)
            r3 = 1
            r1.<init>(r2, r3)
            r1.initCancellability()
            r2 = r1
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2
            androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$callback$1 r3 = new androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$callback$1
            r3.<init>(r2, r5, r6)
            android.view.Choreographer$FrameCallback r3 = (android.view.Choreographer.FrameCallback) r3
            if (r0 == 0) goto L4d
            android.view.Choreographer r6 = r0.getChoreographer()
            android.view.Choreographer r4 = r5.getChoreographer()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r6 == 0) goto L4d
            r0.postFrameCallback$ui_release(r3)
            androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$1 r6 = new androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$1
            r6.<init>(r0, r3)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r2.invokeOnCancellation(r6)
            goto L5e
        L4d:
            android.view.Choreographer r6 = r5.getChoreographer()
            r6.postFrameCallback(r3)
            androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$2 r6 = new androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$2
            r6.<init>(r5, r3)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r2.invokeOnCancellation(r6)
        L5e:
            java.lang.Object r6 = r1.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r0) goto L6b
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L6b:
            return r6
    }
}
