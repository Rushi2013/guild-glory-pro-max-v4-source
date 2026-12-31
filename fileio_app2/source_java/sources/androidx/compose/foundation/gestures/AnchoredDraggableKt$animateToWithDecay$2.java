package androidx.compose.foundation.gestures;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "latestTarget"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", i = {}, l = {1059, 1077, 1092}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableKt$animateToWithDecay$2<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $remainingVelocity;
    final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState<T> $this_animateToWithDecay;
    final /* synthetic */ float $velocity;
    private /* synthetic */ java.lang.Object L$0;
    /* synthetic */ java.lang.Object L$1;
    /* synthetic */ java.lang.Object L$2;
    int label;


    AnchoredDraggableKt$animateToWithDecay$2(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1, float r2, kotlin.jvm.internal.Ref.FloatRef r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2> r4) {
            r0 = this;
            r0.$this_animateToWithDecay = r1
            r0.$velocity = r2
            r0.$remainingVelocity = r3
            r1 = 4
            r0.<init>(r1, r4)
            return
    }

    public final java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r5, androidx.compose.foundation.gestures.DraggableAnchors<T> r6, T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r4 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r4.$this_animateToWithDecay
            float r2 = r4.$velocity
            kotlin.jvm.internal.Ref$FloatRef r3 = r4.$remainingVelocity
            r0.<init>(r1, r2, r3, r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            java.lang.Object r5 = r0.invokeSuspend(r5)
            return r5
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r1, java.lang.Object r2, java.lang.Object r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            androidx.compose.foundation.gestures.AnchoredDragScope r1 = (androidx.compose.foundation.gestures.AnchoredDragScope) r1
            androidx.compose.foundation.gestures.DraggableAnchors r2 = (androidx.compose.foundation.gestures.DraggableAnchors) r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = r0.invoke(r1, r2, r3, r4)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            r29 = this;
            r0 = r29
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L2b
            if (r2 == r5) goto L26
            if (r2 == r4) goto L21
            if (r2 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r30)
            goto Le4
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            kotlin.ResultKt.throwOnFailure(r30)
            goto L102
        L26:
            kotlin.ResultKt.throwOnFailure(r30)
            goto Lfe
        L2b:
            kotlin.ResultKt.throwOnFailure(r30)
            java.lang.Object r2 = r0.L$0
            r9 = r2
            androidx.compose.foundation.gestures.AnchoredDragScope r9 = (androidx.compose.foundation.gestures.AnchoredDragScope) r9
            java.lang.Object r2 = r0.L$1
            r10 = r2
            androidx.compose.foundation.gestures.DraggableAnchors r10 = (androidx.compose.foundation.gestures.DraggableAnchors) r10
            java.lang.Object r11 = r0.L$2
            float r2 = r10.positionOf(r11)
            boolean r7 = java.lang.Float.isNaN(r2)
            if (r7 != 0) goto L102
            kotlin.jvm.internal.Ref$FloatRef r7 = new kotlin.jvm.internal.Ref$FloatRef
            r7.<init>()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r8 = r0.$this_animateToWithDecay
            float r8 = r8.getOffset()
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L57
            r8 = r6
            goto L5d
        L57:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r8 = r0.$this_animateToWithDecay
            float r8 = r8.getOffset()
        L5d:
            r7.element = r8
            float r8 = r7.element
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 != 0) goto L67
            goto L102
        L67:
            float r8 = r0.$velocity
            float r12 = r7.element
            float r12 = r2 - r12
            float r8 = r8 * r12
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            r12 = 0
            if (r8 < 0) goto Le9
            float r8 = r0.$velocity
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L7a
            goto Le9
        L7a:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r5 = r0.$this_animateToWithDecay
            androidx.compose.animation.core.DecayAnimationSpec r5 = r5.getDecayAnimationSpec()
            float r8 = r7.element
            float r13 = r0.$velocity
            float r5 = androidx.compose.animation.core.DecayAnimationSpecKt.calculateTargetValue(r5, r8, r13)
            float r8 = r0.$velocity
            int r13 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r13 <= 0) goto L93
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 < 0) goto Ld1
            goto L97
        L93:
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 > 0) goto Ld1
        L97:
            float r13 = r7.element
            float r14 = r0.$velocity
            r20 = 28
            r21 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            androidx.compose.animation.core.AnimationState r22 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r13, r14, r15, r17, r19, r20, r21)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r3 = r0.$this_animateToWithDecay
            androidx.compose.animation.core.DecayAnimationSpec r23 = r3.getDecayAnimationSpec()
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2$3 r3 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2$3
            kotlin.jvm.internal.Ref$FloatRef r5 = r0.$remainingVelocity
            r3.<init>(r2, r9, r5, r7)
            r25 = r3
            kotlin.jvm.functions.Function1 r25 = (kotlin.jvm.functions.Function1) r25
            r26 = r0
            kotlin.coroutines.Continuation r26 = (kotlin.coroutines.Continuation) r26
            r0.L$0 = r12
            r0.L$1 = r12
            r0.label = r4
            r24 = 0
            r27 = 2
            r28 = 0
            java.lang.Object r2 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay$default(r22, r23, r24, r25, r26, r27, r28)
            if (r2 != r1) goto L102
            return r1
        Ld1:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r7 = r0.$this_animateToWithDecay
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.L$0 = r12
            r0.L$1 = r12
            r0.label = r3
            r12 = r2
            java.lang.Object r2 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$animateTo(r7, r8, r9, r10, r11, r12)
            if (r2 != r1) goto Le4
            return r1
        Le4:
            kotlin.jvm.internal.Ref$FloatRef r1 = r0.$remainingVelocity
            r1.element = r6
            goto L102
        Le9:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r7 = r0.$this_animateToWithDecay
            float r8 = r0.$velocity
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.L$0 = r12
            r0.L$1 = r12
            r0.label = r5
            r12 = r2
            java.lang.Object r2 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$animateTo(r7, r8, r9, r10, r11, r12)
            if (r2 != r1) goto Lfe
            return r1
        Lfe:
            kotlin.jvm.internal.Ref$FloatRef r1 = r0.$remainingVelocity
            r1.element = r6
        L102:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
