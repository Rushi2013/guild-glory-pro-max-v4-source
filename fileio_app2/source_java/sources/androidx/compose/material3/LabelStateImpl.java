package androidx.compose.material3;
/* compiled from: Label.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/LabelStateImpl;", "Landroidx/compose/material3/TooltipState;", "isVisible", "", "isPersistent", "(ZZ)V", "()Z", "transition", "Landroidx/compose/animation/core/MutableTransitionState;", "getTransition", "()Landroidx/compose/animation/core/MutableTransitionState;", "dismiss", "", "onDispose", "show", "mutatePriority", "Landroidx/compose/foundation/MutatePriority;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LabelStateImpl implements androidx.compose.material3.TooltipState {
    private final boolean isPersistent;
    private final boolean isVisible;
    private final androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> transition;

    public LabelStateImpl() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public LabelStateImpl(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.isVisible = r1
            r0.isPersistent = r2
            androidx.compose.animation.core.MutableTransitionState r1 = new androidx.compose.animation.core.MutableTransitionState
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.<init>(r2)
            r0.transition = r1
            return
    }

    public /* synthetic */ LabelStateImpl(boolean r2, boolean r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 1
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    @Override // androidx.compose.material3.TooltipState
    public void dismiss() {
            r0 = this;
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
            boolean r0 = r1.isVisible
            return r0
    }

    @Override // androidx.compose.material3.TooltipState
    public void onDispose() {
            r0 = this;
            return
    }

    @Override // androidx.compose.material3.TooltipState
    public java.lang.Object show(androidx.compose.foundation.MutatePriority r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
