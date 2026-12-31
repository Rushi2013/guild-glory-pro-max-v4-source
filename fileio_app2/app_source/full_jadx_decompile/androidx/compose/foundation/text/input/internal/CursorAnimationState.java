package androidx.compose.foundation.text.input.internal;
/* compiled from: CursorAnimationState.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0013R\"\u0010\u0003\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "", "()V", "animationJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/Job;", "Landroidx/compose/foundation/AtomicReference;", "<set-?>", "", "cursorAlpha", "getCursorAlpha", "()F", "setCursorAlpha", "(F)V", "cursorAlpha$delegate", "Landroidx/compose/runtime/MutableFloatState;", "cancelAndHide", "", "snapToVisibleAndAnimate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnimationState {
    public static final int $stable = 8;
    private java.util.concurrent.atomic.AtomicReference<kotlinx.coroutines.Job> animationJob;
    private final androidx.compose.runtime.MutableFloatState cursorAlpha$delegate;

    static {
            return
    }

    public CursorAnimationState() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r2.animationJob = r0
            r0 = 0
            androidx.compose.runtime.MutableFloatState r0 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r2.cursorAlpha$delegate = r0
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReference access$getAnimationJob$p(androidx.compose.foundation.text.input.internal.CursorAnimationState r0) {
            java.util.concurrent.atomic.AtomicReference<kotlinx.coroutines.Job> r0 = r0.animationJob
            return r0
    }

    public static final /* synthetic */ void access$setCursorAlpha(androidx.compose.foundation.text.input.internal.CursorAnimationState r0, float r1) {
            r0.setCursorAlpha(r1)
            return
    }

    private final void setCursorAlpha(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.cursorAlpha$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void cancelAndHide() {
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<kotlinx.coroutines.Job> r0 = r3.animationJob
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            if (r0 == 0) goto Lf
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        Lf:
            return
    }

    public final float getCursorAlpha() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.cursorAlpha$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final java.lang.Object snapToVisibleAndAnimate(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2 r0 = new androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }
}
