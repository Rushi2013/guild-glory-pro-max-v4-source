package androidx.compose.material3;
/* compiled from: Switch.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ThumbNode$measure$2", f = "Switch.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ThumbNode$measure$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ float $offset;
    int label;
    final /* synthetic */ androidx.compose.material3.ThumbNode this$0;

    ThumbNode$measure$2(androidx.compose.material3.ThumbNode r1, float r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.ThumbNode$measure$2> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$offset = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.ThumbNode$measure$2 r3 = new androidx.compose.material3.ThumbNode$measure$2
            androidx.compose.material3.ThumbNode r0 = r2.this$0
            float r1 = r2.$offset
            r3.<init>(r0, r1, r4)
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            return r3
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
            androidx.compose.material3.ThumbNode$measure$2 r1 = (androidx.compose.material3.ThumbNode$measure$2) r1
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
            goto L4f
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.material3.ThumbNode r12 = r11.this$0
            androidx.compose.animation.core.Animatable r3 = androidx.compose.material3.ThumbNode.access$getOffsetAnim$p(r12)
            if (r3 == 0) goto L51
            float r12 = r11.$offset
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            androidx.compose.material3.ThumbNode r12 = r11.this$0
            boolean r12 = androidx.compose.material3.ThumbNode.access$isPressed$p(r12)
            if (r12 == 0) goto L35
            androidx.compose.animation.core.SnapSpec r12 = androidx.compose.material3.SwitchKt.access$getSnapSpec$p()
            goto L39
        L35:
            androidx.compose.animation.core.TweenSpec r12 = androidx.compose.material3.SwitchKt.access$getAnimationSpec$p()
        L39:
            androidx.compose.animation.core.DurationBasedAnimationSpec r12 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r12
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
            if (r12 != r0) goto L4f
            return r0
        L4f:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
        L51:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
