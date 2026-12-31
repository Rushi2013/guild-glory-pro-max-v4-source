package androidx.compose.foundation.gestures.snapping;
/* compiled from: SnapFlingBehavior.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {142, 161}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnapFlingBehavior$fling$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>>, java.lang.Object> {
    final /* synthetic */ float $initialVelocity;
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> $onRemainingScrollOffsetUpdate;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollScope $this_fling;
    java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.snapping.SnapFlingBehavior this$0;


    SnapFlingBehavior$fling$result$1(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r1, float r2, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r3, androidx.compose.foundation.gestures.ScrollScope r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1> r5) {
            r0 = this;
            r0.this$0 = r1
            r0.$initialVelocity = r2
            r0.$onRemainingScrollOffsetUpdate = r3
            r0.$this_fling = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1 r7 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r1 = r6.this$0
            float r2 = r6.$initialVelocity
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r3 = r6.$onRemainingScrollOffsetUpdate
            androidx.compose.foundation.gestures.ScrollScope r4 = r6.$this_fling
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1 r1 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2a
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto Le4
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1f:
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.internal.Ref$FloatRef r2 = (kotlin.jvm.internal.Ref.FloatRef) r2
            kotlin.ResultKt.throwOnFailure(r19)
            r5 = r2
            r2 = r19
            goto L89
        L2a:
            kotlin.ResultKt.throwOnFailure(r19)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r2 = r0.this$0
            androidx.compose.animation.core.DecayAnimationSpec r2 = androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.access$getDecayAnimationSpec$p(r2)
            r5 = 0
            float r6 = r0.$initialVelocity
            float r2 = androidx.compose.animation.core.DecayAnimationSpecKt.calculateTargetValue(r2, r5, r6)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r5 = r0.this$0
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r5 = androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.access$getSnapLayoutInfoProvider$p(r5)
            float r6 = r0.$initialVelocity
            float r2 = r5.calculateApproachOffset(r6, r2)
            boolean r5 = java.lang.Float.isNaN(r2)
            if (r5 != 0) goto Lf1
            kotlin.jvm.internal.Ref$FloatRef r5 = new kotlin.jvm.internal.Ref$FloatRef
            r5.<init>()
            float r2 = java.lang.Math.abs(r2)
            float r6 = r0.$initialVelocity
            float r6 = java.lang.Math.signum(r6)
            float r2 = r2 * r6
            r5.element = r2
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r2 = r0.$onRemainingScrollOffsetUpdate
            float r6 = r5.element
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r6)
            r2.invoke(r6)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r7 = r0.this$0
            androidx.compose.foundation.gestures.ScrollScope r8 = r0.$this_fling
            float r9 = r5.element
            float r10 = r0.$initialVelocity
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$animationState$1 r2 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$animationState$1
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r6 = r0.$onRemainingScrollOffsetUpdate
            r2.<init>(r5, r6)
            r11 = r2
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r12 = r0
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r2 = androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.access$tryApproach(r7, r8, r9, r10, r11, r12)
            if (r2 != r1) goto L89
            return r1
        L89:
            r6 = r2
            androidx.compose.animation.core.AnimationState r6 = (androidx.compose.animation.core.AnimationState) r6
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r2 = r0.this$0
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r2 = androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.access$getSnapLayoutInfoProvider$p(r2)
            java.lang.Object r4 = r6.getVelocity()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r2 = r2.calculateSnapOffset(r4)
            boolean r4 = java.lang.Float.isNaN(r2)
            if (r4 != 0) goto Le5
            r5.element = r2
            androidx.compose.foundation.gestures.ScrollScope r2 = r0.$this_fling
            float r4 = r5.element
            float r15 = r5.element
            r14 = 30
            r16 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r17 = r15
            r15 = r16
            androidx.compose.animation.core.AnimationState r10 = androidx.compose.animation.core.AnimationStateKt.copy$default(r6, r7, r8, r9, r11, r13, r14, r15)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r6 = r0.this$0
            androidx.compose.animation.core.AnimationSpec r11 = androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.access$getSnapAnimationSpec$p(r6)
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$4 r6 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$4
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r7 = r0.$onRemainingScrollOffsetUpdate
            r6.<init>(r5, r7)
            r12 = r6
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r13 = r0
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r5 = 0
            r0.L$0 = r5
            r0.label = r3
            r7 = r2
            r8 = r4
            r9 = r17
            java.lang.Object r2 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.access$animateWithTarget(r7, r8, r9, r10, r11, r12, r13)
            if (r2 != r1) goto Le4
            return r1
        Le4:
            return r2
        Le5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "calculateSnapOffset returned NaN. Please use a valid value."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        Lf1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "calculateApproachOffset returned NaN. Please use a valid value."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }
}
