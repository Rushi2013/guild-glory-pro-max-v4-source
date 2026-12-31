package androidx.compose.animation;
/* compiled from: AnimationModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SizeAnimationModifierNode$animateTo$data$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ long $targetSize;
    final /* synthetic */ androidx.compose.animation.SizeAnimationModifierNode.AnimData $this_apply;
    int label;
    final /* synthetic */ androidx.compose.animation.SizeAnimationModifierNode this$0;

    SizeAnimationModifierNode$animateTo$data$1$1(androidx.compose.animation.SizeAnimationModifierNode.AnimData r1, long r2, androidx.compose.animation.SizeAnimationModifierNode r4, kotlin.coroutines.Continuation<? super androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1> r5) {
            r0 = this;
            r0.$this_apply = r1
            r0.$targetSize = r2
            r0.this$0 = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1 r7 = new androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1
            androidx.compose.animation.SizeAnimationModifierNode$AnimData r1 = r6.$this_apply
            long r2 = r6.$targetSize
            androidx.compose.animation.SizeAnimationModifierNode r4 = r6.this$0
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r4, r5)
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
            androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1 r1 = (androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1) r1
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
            goto L3d
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.animation.SizeAnimationModifierNode$AnimData r12 = r11.$this_apply
            androidx.compose.animation.core.Animatable r3 = r12.getAnim()
            long r4 = r11.$targetSize
            androidx.compose.ui.unit.IntSize r4 = androidx.compose.ui.unit.IntSize.m6461boximpl(r4)
            androidx.compose.animation.SizeAnimationModifierNode r12 = r11.this$0
            androidx.compose.animation.core.AnimationSpec r5 = r12.getAnimationSpec()
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r6 = 0
            r7 = 0
            r9 = 12
            r10 = 0
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L3d
            return r0
        L3d:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
            androidx.compose.animation.core.AnimationEndReason r0 = r12.getEndReason()
            androidx.compose.animation.core.AnimationEndReason r1 = androidx.compose.animation.core.AnimationEndReason.Finished
            if (r0 != r1) goto L64
            androidx.compose.animation.SizeAnimationModifierNode r0 = r11.this$0
            kotlin.jvm.functions.Function2 r0 = r0.getListener()
            if (r0 == 0) goto L64
            androidx.compose.animation.SizeAnimationModifierNode$AnimData r1 = r11.$this_apply
            long r1 = r1.m121getStartSizeYbymL2g()
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            androidx.compose.animation.core.AnimationState r12 = r12.getEndState()
            java.lang.Object r12 = r12.getValue()
            r0.invoke(r1, r12)
        L64:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
