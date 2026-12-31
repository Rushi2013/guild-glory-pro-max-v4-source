package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0010¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\u0014H\u0010¢\u0006\u0002\b\u0019R+\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0004R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR+\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00008V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\u0004¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/MutableTransitionState;", "S", "Landroidx/compose/animation/core/TransitionState;", "initialState", "(Ljava/lang/Object;)V", "<set-?>", "currentState", "getCurrentState", "()Ljava/lang/Object;", "setCurrentState$animation_core_release", "currentState$delegate", "Landroidx/compose/runtime/MutableState;", "isIdle", "", "()Z", "targetState", "getTargetState", "setTargetState", "targetState$delegate", "transitionConfigured", "", "transition", "Landroidx/compose/animation/core/Transition;", "transitionConfigured$animation_core_release", "transitionRemoved", "transitionRemoved$animation_core_release", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableTransitionState<S> extends androidx.compose.animation.core.TransitionState<S> {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState currentState$delegate;
    private final androidx.compose.runtime.MutableState targetState$delegate;

    static {
            return
    }

    public MutableTransitionState(S r4) {
            r3 = this;
            r0 = 0
            r3.<init>(r0)
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.currentState$delegate = r2
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.targetState$delegate = r4
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public S getCurrentState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.animation.core.TransitionState
    public S getTargetState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final boolean isIdle() {
            r2 = this;
            java.lang.Object r0 = r2.getCurrentState()
            java.lang.Object r1 = r2.getTargetState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L16
            boolean r0 = r2.isRunning$animation_core_release()
            if (r0 != 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            return r0
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void setCurrentState$animation_core_release(S r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentState$delegate
            r0.setValue(r2)
            return
    }

    public void setTargetState(S r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetState$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public /* bridge */ /* synthetic */ void setTargetState$animation_core_release(java.lang.Object r1) {
            r0 = this;
            r0.setTargetState(r1)
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionConfigured$animation_core_release(androidx.compose.animation.core.Transition<S> r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionRemoved$animation_core_release() {
            r0 = this;
            return
    }
}
