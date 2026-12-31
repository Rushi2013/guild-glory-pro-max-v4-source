package androidx.compose.foundation.gestures;
/* compiled from: TransformableState.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2", f = "TransformableState.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TransformableStateKt$animateRotateBy$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.TransformScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.AnimationSpec<java.lang.Float> $animationSpec;
    final /* synthetic */ float $degrees;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $previous;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    TransformableStateKt$animateRotateBy$2(kotlin.jvm.internal.Ref.FloatRef r1, float r2, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2> r4) {
            r0 = this;
            r0.$previous = r1
            r0.$degrees = r2
            r0.$animationSpec = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2 r0 = new androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2
            kotlin.jvm.internal.Ref$FloatRef r1 = r4.$previous
            float r2 = r4.$degrees
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3 = r4.$animationSpec
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.TransformScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2 r1 = (androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.TransformScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.foundation.gestures.TransformScope r1 = (androidx.compose.foundation.gestures.TransformScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            r22 = this;
            r0 = r22
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L19
            if (r2 != r3) goto L11
            kotlin.ResultKt.throwOnFailure(r23)
            goto L59
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r23)
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.TransformScope r2 = (androidx.compose.foundation.gestures.TransformScope) r2
            kotlin.jvm.internal.Ref$FloatRef r4 = r0.$previous
            float r5 = r4.element
            r12 = 30
            r13 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            androidx.compose.animation.core.AnimationState r14 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r5, r6, r7, r9, r11, r12, r13)
            float r4 = r0.$degrees
            java.lang.Float r15 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r4 = r0.$animationSpec
            androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2$1 r5 = new androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2$1
            kotlin.jvm.internal.Ref$FloatRef r6 = r0.$previous
            r5.<init>(r6, r2)
            r18 = r5
            kotlin.jvm.functions.Function1 r18 = (kotlin.jvm.functions.Function1) r18
            r19 = r0
            kotlin.coroutines.Continuation r19 = (kotlin.coroutines.Continuation) r19
            r0.label = r3
            r17 = 0
            r20 = 4
            r21 = 0
            r16 = r4
            java.lang.Object r2 = androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(r14, r15, r16, r17, r18, r19, r20, r21)
            if (r2 != r1) goto L59
            return r1
        L59:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
