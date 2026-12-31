package androidx.compose.animation;
/* compiled from: AnimatedVisibility.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005¨\u0006\u000e"}, d2 = {"Landroidx/compose/animation/AnimatedVisibilityScopeImpl;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "transition", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "(Landroidx/compose/animation/core/Transition;)V", "targetSize", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/unit/IntSize;", "getTargetSize$animation_release", "()Landroidx/compose/runtime/MutableState;", "getTransition", "()Landroidx/compose/animation/core/Transition;", "setTransition", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimatedVisibilityScopeImpl implements androidx.compose.animation.AnimatedVisibilityScope {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> targetSize;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> transition;

    static {
            return
    }

    public AnimatedVisibilityScopeImpl(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r3) {
            r2 = this;
            r2.<init>()
            r2.transition = r3
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r3.m6474getZeroYbymL2g()
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r0)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.targetSize = r3
            return
    }

    public final androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> getTargetSize$animation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> r0 = r1.targetSize
            return r0
    }

    @Override // androidx.compose.animation.AnimatedVisibilityScope
    public androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> getTransition() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r1.transition
            return r0
    }

    public void setTransition(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1) {
            r0 = this;
            r0.transition = r1
            return
    }
}
