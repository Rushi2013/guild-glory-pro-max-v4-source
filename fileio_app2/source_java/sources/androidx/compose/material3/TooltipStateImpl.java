package androidx.compose.material3;
/* compiled from: Tooltip.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0014\u0010\t\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/TooltipStateImpl;", "Landroidx/compose/material3/TooltipState;", "initialIsVisible", "", "isPersistent", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "(ZZLandroidx/compose/foundation/MutatorMutex;)V", "()Z", "isVisible", "job", "Lkotlinx/coroutines/CancellableContinuation;", "", "transition", "Landroidx/compose/animation/core/MutableTransitionState;", "getTransition", "()Landroidx/compose/animation/core/MutableTransitionState;", "dismiss", "onDispose", "show", "mutatePriority", "Landroidx/compose/foundation/MutatePriority;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TooltipStateImpl implements androidx.compose.material3.TooltipState {
    private final boolean isPersistent;
    private kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> job;
    private final androidx.compose.foundation.MutatorMutex mutatorMutex;
    private final androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> transition;

    public TooltipStateImpl(boolean r1, boolean r2, androidx.compose.foundation.MutatorMutex r3) {
            r0 = this;
            r0.<init>()
            r0.isPersistent = r2
            r0.mutatorMutex = r3
            androidx.compose.animation.core.MutableTransitionState r2 = new androidx.compose.animation.core.MutableTransitionState
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.<init>(r1)
            r0.transition = r2
            return
    }

    public static final /* synthetic */ void access$setJob$p(androidx.compose.material3.TooltipStateImpl r0, kotlinx.coroutines.CancellableContinuation r1) {
            r0.job = r1
            return
    }

    @Override // androidx.compose.material3.TooltipState
    public void dismiss() {
            r2 = this;
            androidx.compose.animation.core.MutableTransitionState r0 = r2.getTransition()
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setTargetState(r1)
            return
    }

    @Override // androidx.compose.material3.TooltipState
    public androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> getTransition() {
            r1 = this;
            androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> r0 = r1.transition
            return r0
    }

    @Override // androidx.compose.material3.TooltipState
    public boolean isPersistent() {
            r1 = this;
            boolean r0 = r1.isPersistent
            return r0
    }

    @Override // androidx.compose.material3.TooltipState
    public boolean isVisible() {
            r1 = this;
            androidx.compose.animation.core.MutableTransitionState r0 = r1.getTransition()
            java.lang.Object r0 = r0.getCurrentState()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L23
            androidx.compose.animation.core.MutableTransitionState r0 = r1.getTransition()
            java.lang.Object r0 = r0.getTargetState()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L21
            goto L23
        L21:
            r0 = 0
            goto L24
        L23:
            r0 = 1
        L24:
            return r0
    }

    @Override // androidx.compose.material3.TooltipState
    public void onDispose() {
            r3 = this;
            kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r0 = r3.job
            if (r0 == 0) goto L9
            r1 = 1
            r2 = 0
            kotlinx.coroutines.CancellableContinuation.DefaultImpls.cancel$default(r0, r2, r1, r2)
        L9:
            return
    }

    @Override // androidx.compose.material3.TooltipState
    public java.lang.Object show(androidx.compose.foundation.MutatePriority r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1 r0 = new androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1
            r1 = 0
            r0.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.MutatorMutex r2 = r4.mutatorMutex
            androidx.compose.material3.TooltipStateImpl$show$2 r3 = new androidx.compose.material3.TooltipStateImpl$show$2
            r3.<init>(r4, r0, r5, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r5 = r2.mutate(r5, r3, r6)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L1c
            return r5
        L1c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }
}
