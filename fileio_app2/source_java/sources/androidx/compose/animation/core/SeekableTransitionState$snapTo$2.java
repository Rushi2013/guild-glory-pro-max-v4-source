package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "S"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SeekableTransitionState$snapTo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ S $targetState;
    final /* synthetic */ androidx.compose.animation.core.Transition<S> $transition;
    int label;
    final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState<S> this$0;

    SeekableTransitionState$snapTo$2(androidx.compose.animation.core.SeekableTransitionState<S> r1, S r2, androidx.compose.animation.core.Transition<S> r3, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SeekableTransitionState$snapTo$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$targetState = r2
            r0.$transition = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r5) {
            r4 = this;
            androidx.compose.animation.core.SeekableTransitionState$snapTo$2 r0 = new androidx.compose.animation.core.SeekableTransitionState$snapTo$2
            androidx.compose.animation.core.SeekableTransitionState<S> r1 = r4.this$0
            S r2 = r4.$targetState
            androidx.compose.animation.core.Transition<S> r3 = r4.$transition
            r0.<init>(r1, r2, r3, r5)
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.animation.core.SeekableTransitionState$snapTo$2 r2 = (androidx.compose.animation.core.SeekableTransitionState$snapTo$2) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r8)
            goto L88
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.animation.core.SeekableTransitionState<S> r8 = r7.this$0
            androidx.compose.animation.core.SeekableTransitionState.access$endAllAnimations(r8)
            androidx.compose.animation.core.SeekableTransitionState<S> r8 = r7.this$0
            r3 = -9223372036854775808
            androidx.compose.animation.core.SeekableTransitionState.access$setLastFrameTimeNanos$p(r8, r3)
            androidx.compose.animation.core.SeekableTransitionState<S> r8 = r7.this$0
            r1 = 0
            androidx.compose.animation.core.SeekableTransitionState.access$setFraction(r8, r1)
            S r8 = r7.$targetState
            androidx.compose.animation.core.SeekableTransitionState<S> r3 = r7.this$0
            java.lang.Object r3 = r3.getCurrentState()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
            r4 = -1069547520(0xffffffffc0400000, float:-3.0)
            if (r3 == 0) goto L40
            r8 = -1065353216(0xffffffffc0800000, float:-4.0)
            goto L50
        L40:
            androidx.compose.animation.core.SeekableTransitionState<S> r3 = r7.this$0
            java.lang.Object r3 = r3.getTargetState()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
            if (r8 == 0) goto L4f
            r8 = -1063256064(0xffffffffc0a00000, float:-5.0)
            goto L50
        L4f:
            r8 = r4
        L50:
            androidx.compose.animation.core.Transition<S> r3 = r7.$transition
            S r5 = r7.$targetState
            r3.updateTarget$animation_core_release(r5)
            androidx.compose.animation.core.Transition<S> r3 = r7.$transition
            r5 = 0
            r3.setPlayTimeNanos(r5)
            androidx.compose.animation.core.SeekableTransitionState<S> r3 = r7.this$0
            S r5 = r7.$targetState
            r3.setTargetState$animation_core_release(r5)
            androidx.compose.animation.core.SeekableTransitionState<S> r3 = r7.this$0
            androidx.compose.animation.core.SeekableTransitionState.access$setFraction(r3, r1)
            androidx.compose.animation.core.SeekableTransitionState<S> r1 = r7.this$0
            S r3 = r7.$targetState
            r1.setCurrentState$animation_core_release(r3)
            androidx.compose.animation.core.Transition<S> r1 = r7.$transition
            r1.resetAnimationFraction$animation_core_release(r8)
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L88
            androidx.compose.animation.core.SeekableTransitionState<S> r8 = r7.this$0
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r2
            java.lang.Object r8 = androidx.compose.animation.core.SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(r8, r1)
            if (r8 != r0) goto L88
            return r0
        L88:
            androidx.compose.animation.core.Transition<S> r8 = r7.$transition
            r8.onTransitionEnd$animation_core_release()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
