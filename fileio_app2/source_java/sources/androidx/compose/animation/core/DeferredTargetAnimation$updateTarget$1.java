package androidx.compose.animation.core;
/* compiled from: DeferredTargetAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1", f = "DeferredTargetAnimation.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DeferredTargetAnimation$updateTarget$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.Animatable<T, V> $anim;
    final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<T> $animationSpec;
    final /* synthetic */ T $target;
    int label;
    final /* synthetic */ androidx.compose.animation.core.DeferredTargetAnimation<T, V> this$0;

    DeferredTargetAnimation$updateTarget$1(androidx.compose.animation.core.Animatable<T, V> r1, androidx.compose.animation.core.DeferredTargetAnimation<T, V> r2, T r3, androidx.compose.animation.core.FiniteAnimationSpec<T> r4, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1> r5) {
            r0 = this;
            r0.$anim = r1
            r0.this$0 = r2
            r0.$target = r3
            r0.$animationSpec = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1 r7 = new androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1
            androidx.compose.animation.core.Animatable<T, V> r1 = r6.$anim
            androidx.compose.animation.core.DeferredTargetAnimation<T, V> r2 = r6.this$0
            T r3 = r6.$target
            androidx.compose.animation.core.FiniteAnimationSpec<T> r4 = r6.$animationSpec
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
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
            androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1 r1 = (androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L46
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.animation.core.Animatable<T, V> r12 = r11.$anim
            java.lang.Object r12 = r12.getTargetValue()
            androidx.compose.animation.core.DeferredTargetAnimation<T, V> r1 = r11.this$0
            java.lang.Object r1 = androidx.compose.animation.core.DeferredTargetAnimation.access$get_pendingTarget(r1)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            if (r12 != 0) goto L46
            androidx.compose.animation.core.Animatable<T, V> r3 = r11.$anim
            T r4 = r11.$target
            androidx.compose.animation.core.FiniteAnimationSpec<T> r12 = r11.$animationSpec
            r5 = r12
            androidx.compose.animation.core.AnimationSpec r5 = (androidx.compose.animation.core.AnimationSpec) r5
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r6 = 0
            r7 = 0
            r9 = 12
            r10 = 0
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L46
            return r0
        L46:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
