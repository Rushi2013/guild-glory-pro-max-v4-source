package androidx.compose.foundation.gestures.snapping;
/* compiled from: SnapFlingBehavior.kt */
@kotlin.Deprecated(message = "Please use the snapFlingBehavior function", replaceWith = @kotlin.ReplaceWith(expression = "androidx.compose.foundation.gestures.snapping.snapFlingBehavior", imports = {}))
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J:\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u001a*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00062\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001fH\u0082@¢\u0006\u0002\u0010!J.\u0010\"\u001a\u00020\u0006*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00062\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001fH\u0096@¢\u0006\u0002\u0010!JQ\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u001a*\u00020\u001c2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020 0\u001fH\u0082@¢\u0006\u0002\u0010*JB\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0,*\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001fH\u0082@¢\u0006\u0002\u0010*R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "snapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;)V", "motionScaleDuration", "Landroidx/compose/ui/MotionDurationScale;", "getMotionScaleDuration$foundation_release", "()Landroidx/compose/ui/MotionDurationScale;", "setMotionScaleDuration$foundation_release", "(Landroidx/compose/ui/MotionDurationScale;)V", "equals", "", "other", "", "hashCode", "", "isDecayApproachPossible", "offset", "velocity", "fling", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialVelocity", "onRemainingScrollOffsetUpdate", "Lkotlin/Function1;", "", "(Landroidx/compose/foundation/gestures/ScrollScope;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performFling", "onRemainingDistanceUpdated", "runApproach", "initialTargetOffset", "onAnimationStep", "Lkotlin/ParameterName;", "name", "delta", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryApproach", "Landroidx/compose/animation/core/AnimationState;", "updateRemainingScrollOffset", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapFlingBehavior implements androidx.compose.foundation.gestures.TargetedFlingBehavior {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec;
    private androidx.compose.ui.MotionDurationScale motionScaleDuration;
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> snapAnimationSpec;
    private final androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider snapLayoutInfoProvider;

    static {
            return
    }

    public SnapFlingBehavior(androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r1, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r2, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3) {
            r0 = this;
            r0.<init>()
            r0.snapLayoutInfoProvider = r1
            r0.decayAnimationSpec = r2
            r0.snapAnimationSpec = r3
            androidx.compose.ui.MotionDurationScale r1 = androidx.compose.foundation.gestures.ScrollableKt.getDefaultScrollMotionDurationScale()
            r0.motionScaleDuration = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$fling(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r0, androidx.compose.foundation.gestures.ScrollScope r1, float r2, kotlin.jvm.functions.Function1 r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.fling(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.DecayAnimationSpec access$getDecayAnimationSpec$p(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r0) {
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r0 = r0.decayAnimationSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$getSnapAnimationSpec$p(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r0) {
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r0.snapAnimationSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider access$getSnapLayoutInfoProvider$p(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r0) {
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r0 = r0.snapLayoutInfoProvider
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$runApproach(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r0, androidx.compose.foundation.gestures.ScrollScope r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.runApproach(r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$tryApproach(androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r0, androidx.compose.foundation.gestures.ScrollScope r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.tryApproach(r1, r2, r3, r4, r5)
            return r0
    }

    private final java.lang.Object fling(androidx.compose.foundation.gestures.ScrollScope r11, float r12, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r14) {
            r10 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1 r0 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1 r0 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1
            r0.<init>(r10, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r11 = r0.L$0
            r13 = r11
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.throwOnFailure(r14)
            androidx.compose.ui.MotionDurationScale r14 = r10.motionScaleDuration
            kotlin.coroutines.CoroutineContext r14 = (kotlin.coroutines.CoroutineContext) r14
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1 r2 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1
            r9 = 0
            r4 = r2
            r5 = r10
            r6 = r12
            r7 = r13
            r8 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r2, r0)
            if (r14 != r1) goto L56
            return r1
        L56:
            androidx.compose.foundation.gestures.snapping.AnimationResult r14 = (androidx.compose.foundation.gestures.snapping.AnimationResult) r14
            r11 = 0
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            r13.invoke(r11)
            return r14
    }

    private final boolean isDecayApproachPossible(float r3, float r4) {
            r2 = this;
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r0 = r2.decayAnimationSpec
            r1 = 0
            float r4 = androidx.compose.animation.core.DecayAnimationSpecKt.calculateTargetValue(r0, r1, r4)
            float r4 = java.lang.Math.abs(r4)
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 < 0) goto L15
            r3 = 1
            goto L16
        L15:
            r3 = 0
        L16:
            return r3
    }

    private final java.lang.Object runApproach(androidx.compose.foundation.gestures.ScrollScope r8, float r9, float r10, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r12) {
            r7 = this;
            boolean r0 = r7.isDecayApproachPossible(r9, r10)
            if (r0 == 0) goto L10
            androidx.compose.foundation.gestures.snapping.DecayApproachAnimation r0 = new androidx.compose.foundation.gestures.snapping.DecayApproachAnimation
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r1 = r7.decayAnimationSpec
            r0.<init>(r1)
            androidx.compose.foundation.gestures.snapping.ApproachAnimation r0 = (androidx.compose.foundation.gestures.snapping.ApproachAnimation) r0
            goto L19
        L10:
            androidx.compose.foundation.gestures.snapping.TargetApproachAnimation r0 = new androidx.compose.foundation.gestures.snapping.TargetApproachAnimation
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r1 = r7.snapAnimationSpec
            r0.<init>(r1)
            androidx.compose.foundation.gestures.snapping.ApproachAnimation r0 = (androidx.compose.foundation.gestures.snapping.ApproachAnimation) r0
        L19:
            r4 = r0
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r11
            r6 = r12
            java.lang.Object r8 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.access$approach(r1, r2, r3, r4, r5, r6)
            return r8
    }

    private final java.lang.Object tryApproach(androidx.compose.foundation.gestures.ScrollScope r19, float r20, float r21, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r22, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> r23) {
            r18 = this;
            r0 = r23
            boolean r1 = r0 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1
            if (r1 == 0) goto L18
            r1 = r0
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1 r1 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L18
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            r8 = r18
            goto L1f
        L18:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1 r1 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1
            r8 = r18
            r1.<init>(r8, r0)
        L1f:
            r7 = r1
            java.lang.Object r0 = r7.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r0)
            goto L73
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            kotlin.ResultKt.throwOnFailure(r0)
            float r0 = java.lang.Math.abs(r20)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L46
            goto L4e
        L46:
            float r0 = java.lang.Math.abs(r21)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L60
        L4e:
            r16 = 28
            r17 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r9 = r20
            r10 = r21
            androidx.compose.animation.core.AnimationState r0 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r9, r10, r11, r13, r15, r16, r17)
            goto L79
        L60:
            r7.label = r3
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            java.lang.Object r0 = r2.runApproach(r3, r4, r5, r6, r7)
            if (r0 != r1) goto L73
            return r1
        L73:
            androidx.compose.foundation.gestures.snapping.AnimationResult r0 = (androidx.compose.foundation.gestures.snapping.AnimationResult) r0
            androidx.compose.animation.core.AnimationState r0 = r0.getCurrentAnimationState()
        L79:
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior
            r1 = 0
            if (r0 == 0) goto L26
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior r4 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior) r4
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r4.snapAnimationSpec
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r2 = r3.snapAnimationSpec
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L26
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r0 = r4.decayAnimationSpec
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r2 = r3.decayAnimationSpec
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L26
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r4 = r4.snapLayoutInfoProvider
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r0 = r3.snapLayoutInfoProvider
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L26
            r1 = 1
        L26:
            return r1
    }

    public final androidx.compose.ui.MotionDurationScale getMotionScaleDuration$foundation_release() {
            r1 = this;
            androidx.compose.ui.MotionDurationScale r0 = r1.motionScaleDuration
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r2.snapAnimationSpec
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r1 = r2.decayAnimationSpec
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r1 = r2.snapLayoutInfoProvider
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.foundation.gestures.TargetedFlingBehavior
    public java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope r5, float r6, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super java.lang.Float> r8) {
            r4 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$1 r0 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$1 r0 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$1
            r0.<init>(r4, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3e
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.label = r3
            java.lang.Object r8 = r4.fling(r5, r6, r7, r0)
            if (r8 != r1) goto L3e
            return r1
        L3e:
            androidx.compose.foundation.gestures.snapping.AnimationResult r8 = (androidx.compose.foundation.gestures.snapping.AnimationResult) r8
            java.lang.Object r5 = r8.component1()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            androidx.compose.animation.core.AnimationState r6 = r8.component2()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L54
            goto L5e
        L54:
            java.lang.Object r5 = r6.getVelocity()
            java.lang.Number r5 = (java.lang.Number) r5
            float r7 = r5.floatValue()
        L5e:
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            return r5
    }

    public final void setMotionScaleDuration$foundation_release(androidx.compose.ui.MotionDurationScale r1) {
            r0 = this;
            r0.motionScaleDuration = r1
            return
    }
}
