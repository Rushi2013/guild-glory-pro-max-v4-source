package androidx.compose.animation;
/* compiled from: BoundsAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bR\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\tJ,\u00106\u001a\u0002032\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bR\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\fRW\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bR\b\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bR\b\u0012\u0004\u0012\u00020\u00060\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR;\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0014\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010/\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00067"}, d2 = {"Landroidx/compose/animation/BoundsAnimation;", "", "transitionScope", "Landroidx/compose/animation/SharedTransitionScope;", "transition", "Landroidx/compose/animation/core/Transition;", "", "animation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/animation/core/AnimationVector4D;", "boundsTransform", "Landroidx/compose/animation/BoundsTransform;", "(Landroidx/compose/animation/SharedTransitionScope;Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/BoundsTransform;)V", "<set-?>", "getAnimation", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "setAnimation", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;)V", "animation$delegate", "Landroidx/compose/runtime/MutableState;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "getAnimationSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "setAnimationSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "Landroidx/compose/runtime/State;", "animationState", "getAnimationState", "()Landroidx/compose/runtime/State;", "setAnimationState", "(Landroidx/compose/runtime/State;)V", "animationState$delegate", "getBoundsTransform", "()Landroidx/compose/animation/BoundsTransform;", "setBoundsTransform", "(Landroidx/compose/animation/BoundsTransform;)V", "boundsTransform$delegate", "isRunning", "()Z", "target", "getTarget", "getTransition", "()Landroidx/compose/animation/core/Transition;", "getTransitionScope", "()Landroidx/compose/animation/SharedTransitionScope;", "value", "getValue", "()Landroidx/compose/ui/geometry/Rect;", "animate", "", "currentBounds", "targetBounds", "updateAnimation", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BoundsAnimation {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState animation$delegate;
    private androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Rect> animationSpec;
    private final androidx.compose.runtime.MutableState animationState$delegate;
    private final androidx.compose.runtime.MutableState boundsTransform$delegate;
    private final androidx.compose.animation.core.Transition<java.lang.Boolean> transition;
    private final androidx.compose.animation.SharedTransitionScope transitionScope;

    static {
            return
    }

    public BoundsAnimation(androidx.compose.animation.SharedTransitionScope r1, androidx.compose.animation.core.Transition<java.lang.Boolean> r2, androidx.compose.animation.core.Transition<java.lang.Boolean>.DeferredAnimation<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> r3, androidx.compose.animation.BoundsTransform r4) {
            r0 = this;
            r0.<init>()
            r0.transitionScope = r1
            r0.transition = r2
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r1, r2, r1)
            r0.animation$delegate = r3
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r1, r2, r1)
            r0.boundsTransform$delegate = r3
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.BoundsAnimationKt.access$getDefaultBoundsAnimation$p()
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r0.animationSpec = r3
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r1, r2, r1)
            r0.animationState$delegate = r1
            return
    }

    private final androidx.compose.animation.BoundsTransform getBoundsTransform() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.boundsTransform$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.BoundsTransform r0 = (androidx.compose.animation.BoundsTransform) r0
            return r0
    }

    private final void setAnimation(androidx.compose.animation.core.Transition<java.lang.Boolean>.DeferredAnimation<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animation$delegate
            r0.setValue(r2)
            return
    }

    private final void setBoundsTransform(androidx.compose.animation.BoundsTransform r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.boundsTransform$delegate
            r0.setValue(r2)
            return
    }

    public final void animate(androidx.compose.ui.geometry.Rect r4, androidx.compose.ui.geometry.Rect r5) {
            r3 = this;
            androidx.compose.animation.SharedTransitionScope r0 = r3.transitionScope
            boolean r0 = r0.isTransitionActive()
            if (r0 == 0) goto L31
            androidx.compose.runtime.State r0 = r3.getAnimationState()
            if (r0 != 0) goto L18
            androidx.compose.animation.BoundsTransform r0 = r3.getBoundsTransform()
            androidx.compose.animation.core.FiniteAnimationSpec r0 = r0.transform(r4, r5)
            r3.animationSpec = r0
        L18:
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = r3.getAnimation()
            androidx.compose.animation.BoundsAnimation$animate$1 r1 = new androidx.compose.animation.BoundsAnimation$animate$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.BoundsAnimation$animate$2 r2 = new androidx.compose.animation.BoundsAnimation$animate$2
            r2.<init>(r3, r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.State r4 = r0.animate(r1, r2)
            r3.setAnimationState(r4)
        L31:
            return
    }

    public final androidx.compose.animation.core.Transition<java.lang.Boolean>.DeferredAnimation<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> getAnimation() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animation$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = (androidx.compose.animation.core.Transition.DeferredAnimation) r0
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Rect> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Rect> r0 = r1.animationSpec
            return r0
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.geometry.Rect> getAnimationState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animationState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    public final boolean getTarget() {
            r1 = this;
            androidx.compose.animation.core.Transition<java.lang.Boolean> r0 = r1.transition
            java.lang.Object r0 = r0.getTargetState()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.animation.core.Transition<java.lang.Boolean> getTransition() {
            r1 = this;
            androidx.compose.animation.core.Transition<java.lang.Boolean> r0 = r1.transition
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScope getTransitionScope() {
            r1 = this;
            androidx.compose.animation.SharedTransitionScope r0 = r1.transitionScope
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getValue() {
            r2 = this;
            androidx.compose.animation.SharedTransitionScope r0 = r2.transitionScope
            boolean r0 = r0.isTransitionActive()
            r1 = 0
            if (r0 == 0) goto L16
            androidx.compose.runtime.State r0 = r2.getAnimationState()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r0.getValue()
            r1 = r0
            androidx.compose.ui.geometry.Rect r1 = (androidx.compose.ui.geometry.Rect) r1
        L16:
            return r1
    }

    public final boolean isRunning() {
            r2 = this;
            androidx.compose.animation.core.Transition<java.lang.Boolean> r0 = r2.transition
        L2:
            androidx.compose.animation.core.Transition r1 = r0.getParentTransition()
            if (r1 == 0) goto L10
            androidx.compose.animation.core.Transition r0 = r0.getParentTransition()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L2
        L10:
            java.lang.Object r1 = r0.getCurrentState()
            java.lang.Object r0 = r0.getTargetState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            return r0
    }

    public final void setAnimationSpec(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Rect> r1) {
            r0 = this;
            r0.animationSpec = r1
            return
    }

    public final void setAnimationState(androidx.compose.runtime.State<androidx.compose.ui.geometry.Rect> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animationState$delegate
            r0.setValue(r2)
            return
    }

    public final void updateAnimation(androidx.compose.animation.core.Transition<java.lang.Boolean>.DeferredAnimation<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> r2, androidx.compose.animation.BoundsTransform r3) {
            r1 = this;
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = r1.getAnimation()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L19
            r1.setAnimation(r2)
            r2 = 0
            r1.setAnimationState(r2)
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.BoundsAnimationKt.access$getDefaultBoundsAnimation$p()
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
            r1.animationSpec = r2
        L19:
            r1.setBoundsTransform(r3)
            return
    }
}
