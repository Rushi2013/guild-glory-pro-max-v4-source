package androidx.compose.foundation;
/* compiled from: BasicTooltip.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR+\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/BasicTooltipStateImpl;", "Landroidx/compose/foundation/BasicTooltipState;", "initialIsVisible", "", "isPersistent", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "(ZZLandroidx/compose/foundation/MutatorMutex;)V", "()Z", "<set-?>", "isVisible", "setVisible", "(Z)V", "isVisible$delegate", "Landroidx/compose/runtime/MutableState;", "job", "Lkotlinx/coroutines/CancellableContinuation;", "", "dismiss", "onDispose", "show", "mutatePriority", "Landroidx/compose/foundation/MutatePriority;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicTooltipStateImpl implements androidx.compose.foundation.BasicTooltipState {
    private final boolean isPersistent;
    private final androidx.compose.runtime.MutableState isVisible$delegate;
    private kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> job;
    private final androidx.compose.foundation.MutatorMutex mutatorMutex;

    public BasicTooltipStateImpl(boolean r1, boolean r2, androidx.compose.foundation.MutatorMutex r3) {
            r0 = this;
            r0.<init>()
            r0.isPersistent = r2
            r0.mutatorMutex = r3
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.isVisible$delegate = r1
            return
    }

    public static final /* synthetic */ void access$setJob$p(androidx.compose.foundation.BasicTooltipStateImpl r0, kotlinx.coroutines.CancellableContinuation r1) {
            r0.job = r1
            return
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public void dismiss() {
            r1 = this;
            r0 = 0
            r1.setVisible(r0)
            return
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public boolean isPersistent() {
            r1 = this;
            boolean r0 = r1.isPersistent
            return r0
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public boolean isVisible() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isVisible$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.BasicTooltipState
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

    public void setVisible(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isVisible$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public java.lang.Object show(androidx.compose.foundation.MutatePriority r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            androidx.compose.foundation.BasicTooltipStateImpl$show$cancellableShow$1 r0 = new androidx.compose.foundation.BasicTooltipStateImpl$show$cancellableShow$1
            r1 = 0
            r0.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.MutatorMutex r2 = r4.mutatorMutex
            androidx.compose.foundation.BasicTooltipStateImpl$show$2 r3 = new androidx.compose.foundation.BasicTooltipStateImpl$show$2
            r3.<init>(r4, r0, r1)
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
