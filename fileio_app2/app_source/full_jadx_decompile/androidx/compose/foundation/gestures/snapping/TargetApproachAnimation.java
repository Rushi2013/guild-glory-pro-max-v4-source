package androidx.compose.foundation.gestures.snapping;
/* compiled from: SnapFlingBehavior.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006JU\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000eH\u0096@¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/TargetApproachAnimation;", "Landroidx/compose/foundation/gestures/snapping/ApproachAnimation;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(Landroidx/compose/animation/core/AnimationSpec;)V", "approachAnimation", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "scope", "Landroidx/compose/foundation/gestures/ScrollScope;", "offset", "velocity", "onAnimationStep", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TargetApproachAnimation implements androidx.compose.foundation.gestures.snapping.ApproachAnimation<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> {
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec;

    public TargetApproachAnimation(androidx.compose.animation.core.AnimationSpec<java.lang.Float> r1) {
            r0 = this;
            r0.<init>()
            r0.animationSpec = r1
            return
    }

    public java.lang.Object approachAnimation(androidx.compose.foundation.gestures.ScrollScope r17, float r18, float r19, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r21) {
            r16 = this;
            r7 = 28
            r8 = 0
            r0 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r1 = r19
            androidx.compose.animation.core.AnimationState r12 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r0, r1, r2, r4, r6, r7, r8)
            float r0 = java.lang.Math.abs(r18)
            float r1 = java.lang.Math.signum(r19)
            float r10 = r0 * r1
            r0 = r16
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r13 = r0.animationSpec
            r9 = r17
            r11 = r18
            r14 = r20
            r15 = r21
            java.lang.Object r1 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.access$animateWithTarget(r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r2) goto L30
            return r1
        L30:
            androidx.compose.foundation.gestures.snapping.AnimationResult r1 = (androidx.compose.foundation.gestures.snapping.AnimationResult) r1
            return r1
    }

    @Override // androidx.compose.foundation.gestures.snapping.ApproachAnimation
    public /* bridge */ /* synthetic */ java.lang.Object approachAnimation(androidx.compose.foundation.gestures.ScrollScope r7, java.lang.Float r8, java.lang.Float r9, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r10, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r11) {
            r6 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            float r2 = r8.floatValue()
            java.lang.Number r9 = (java.lang.Number) r9
            float r3 = r9.floatValue()
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            java.lang.Object r7 = r0.approachAnimation(r1, r2, r3, r4, r5)
            return r7
    }
}
