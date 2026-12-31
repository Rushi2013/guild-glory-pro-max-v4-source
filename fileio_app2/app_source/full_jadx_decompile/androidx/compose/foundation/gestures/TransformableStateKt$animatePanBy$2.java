package androidx.compose.foundation.gestures;
/* compiled from: TransformableState.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", f = "TransformableState.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TransformableStateKt$animatePanBy$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.TransformScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Offset> $animationSpec;
    final /* synthetic */ long $offset;
    final /* synthetic */ kotlin.jvm.internal.Ref.LongRef $previous;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    TransformableStateKt$animatePanBy$2(kotlin.jvm.internal.Ref.LongRef r1, long r2, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Offset> r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2> r5) {
            r0 = this;
            r0.$previous = r1
            r0.$offset = r2
            r0.$animationSpec = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2 r6 = new androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2
            kotlin.jvm.internal.Ref$LongRef r1 = r7.$previous
            long r2 = r7.$offset
            androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Offset> r4 = r7.$animationSpec
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.TransformScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2 r1 = (androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5d
        Lf:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L17:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.L$0
            androidx.compose.foundation.gestures.TransformScope r15 = (androidx.compose.foundation.gestures.TransformScope) r15
            androidx.compose.animation.core.AnimationState r1 = new androidx.compose.animation.core.AnimationState
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r3)
            kotlin.jvm.internal.Ref$LongRef r3 = r14.$previous
            long r5 = r3.element
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m3588boximpl(r5)
            r12 = 60
            r13 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r9, r11, r12, r13)
            long r3 = r14.$offset
            androidx.compose.ui.geometry.Offset r4 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
            androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Offset> r5 = r14.$animationSpec
            androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2$1 r3 = new androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2$1
            kotlin.jvm.internal.Ref$LongRef r6 = r14.$previous
            r3.<init>(r6, r15)
            r7 = r3
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = r14
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r14.label = r2
            r6 = 0
            r9 = 4
            r10 = 0
            r3 = r1
            java.lang.Object r15 = androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r15 != r0) goto L5d
            return r0
        L5d:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
    }
}
