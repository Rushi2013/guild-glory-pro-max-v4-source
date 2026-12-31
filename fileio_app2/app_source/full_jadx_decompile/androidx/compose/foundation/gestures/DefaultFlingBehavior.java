package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\u0012\u001a\u00020\u0004*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010\u0015R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingDecay", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "motionDurationScale", "Landroidx/compose/ui/MotionDurationScale;", "(Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/ui/MotionDurationScale;)V", "getFlingDecay", "()Landroidx/compose/animation/core/DecayAnimationSpec;", "setFlingDecay", "(Landroidx/compose/animation/core/DecayAnimationSpec;)V", "lastAnimationCycleCount", "", "getLastAnimationCycleCount", "()I", "setLastAnimationCycleCount", "(I)V", "performFling", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialVelocity", "(Landroidx/compose/foundation/gestures/ScrollScope;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DefaultFlingBehavior implements androidx.compose.foundation.gestures.FlingBehavior {
    public static final int $stable = 0;
    private androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> flingDecay;
    private int lastAnimationCycleCount;
    private final androidx.compose.ui.MotionDurationScale motionDurationScale;

    static {
            return
    }

    public DefaultFlingBehavior(androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r1, androidx.compose.ui.MotionDurationScale r2) {
            r0 = this;
            r0.<init>()
            r0.flingDecay = r1
            r0.motionDurationScale = r2
            return
    }

    public /* synthetic */ DefaultFlingBehavior(androidx.compose.animation.core.DecayAnimationSpec r1, androidx.compose.ui.MotionDurationScale r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L8
            androidx.compose.ui.MotionDurationScale r2 = androidx.compose.foundation.gestures.ScrollableKt.getDefaultScrollMotionDurationScale()
        L8:
            r0.<init>(r1, r2)
            return
    }

    public final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> getFlingDecay() {
            r1 = this;
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r0 = r1.flingDecay
            return r0
    }

    public final int getLastAnimationCycleCount() {
            r1 = this;
            int r0 = r1.lastAnimationCycleCount
            return r0
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    public java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope r4, float r5, kotlin.coroutines.Continuation<? super java.lang.Float> r6) {
            r3 = this;
            r0 = 0
            r3.lastAnimationCycleCount = r0
            androidx.compose.ui.MotionDurationScale r0 = r3.motionDurationScale
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2 r1 = new androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2
            r2 = 0
            r1.<init>(r5, r3, r4, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r0, r1, r6)
            return r4
    }

    public final void setFlingDecay(androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r1) {
            r0 = this;
            r0.flingDecay = r1
            return
    }

    public final void setLastAnimationCycleCount(int r1) {
            r0 = this;
            r0.lastAnimationCycleCount = r1
            return
    }
}
