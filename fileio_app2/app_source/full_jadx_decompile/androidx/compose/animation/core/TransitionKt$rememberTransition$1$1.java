package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", i = {0}, l = {2191}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TransitionKt$rememberTransition$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.TransitionState<T> $transitionState;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;

    TransitionKt$rememberTransition$1$1(androidx.compose.animation.core.TransitionState<T> r1, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.TransitionKt$rememberTransition$1$1> r2) {
            r0 = this;
            r0.$transitionState = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.compose.animation.core.TransitionKt$rememberTransition$1$1 r2 = new androidx.compose.animation.core.TransitionKt$rememberTransition$1$1
            androidx.compose.animation.core.TransitionState<T> r0 = r1.$transitionState
            r2.<init>(r0, r3)
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.animation.core.TransitionKt$rememberTransition$1$1 r1 = (androidx.compose.animation.core.TransitionKt$rememberTransition$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r5.L$1
            androidx.compose.animation.core.TransitionState r0 = (androidx.compose.animation.core.TransitionState) r0
            java.lang.Object r1 = r5.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.animation.core.TransitionState<T> r6 = r5.$transitionState
            androidx.compose.animation.core.SeekableTransitionState r6 = (androidx.compose.animation.core.SeekableTransitionState) r6
            r6.observeTotalDuration$animation_core_release()
            androidx.compose.animation.core.TransitionState<T> r6 = r5.$transitionState
            androidx.compose.animation.core.SeekableTransitionState r6 = (androidx.compose.animation.core.SeekableTransitionState) r6
            kotlinx.coroutines.sync.Mutex r1 = r6.getCompositionContinuationMutex$animation_core_release()
            androidx.compose.animation.core.TransitionState<T> r6 = r5.$transitionState
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.L$0 = r1
            r5.L$1 = r6
            r5.label = r2
            java.lang.Object r2 = r1.lock(r3, r4)
            if (r2 != r0) goto L44
            return r0
        L44:
            r0 = r6
        L45:
            r6 = r0
            androidx.compose.animation.core.SeekableTransitionState r6 = (androidx.compose.animation.core.SeekableTransitionState) r6     // Catch: java.lang.Throwable -> L74
            java.lang.Object r2 = r0.getTargetState()     // Catch: java.lang.Throwable -> L74
            r6.setComposedTargetState$animation_core_release(r2)     // Catch: java.lang.Throwable -> L74
            r6 = r0
            androidx.compose.animation.core.SeekableTransitionState r6 = (androidx.compose.animation.core.SeekableTransitionState) r6     // Catch: java.lang.Throwable -> L74
            kotlinx.coroutines.CancellableContinuation r6 = r6.getCompositionContinuation$animation_core_release()     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto L67
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> L74
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L74
            java.lang.Object r2 = r0.getTargetState()     // Catch: java.lang.Throwable -> L74
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)     // Catch: java.lang.Throwable -> L74
            r6.resumeWith(r2)     // Catch: java.lang.Throwable -> L74
        L67:
            androidx.compose.animation.core.SeekableTransitionState r0 = (androidx.compose.animation.core.SeekableTransitionState) r0     // Catch: java.lang.Throwable -> L74
            r0.setCompositionContinuation$animation_core_release(r3)     // Catch: java.lang.Throwable -> L74
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L74
            r1.unlock(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L74:
            r6 = move-exception
            r1.unlock(r3)
            throw r6
    }
}
