package androidx.compose.foundation.gestures;
/* compiled from: TargetedFlingBehavior.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0006J.\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0002\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "performFling", "", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialVelocity", "(Landroidx/compose/foundation/gestures/ScrollScope;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRemainingDistanceUpdated", "Lkotlin/Function1;", "", "(Landroidx/compose/foundation/gestures/ScrollScope;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TargetedFlingBehavior extends androidx.compose.foundation.gestures.FlingBehavior {
    static /* synthetic */ java.lang.Object performFling$suspendImpl(androidx.compose.foundation.gestures.TargetedFlingBehavior r1, androidx.compose.foundation.gestures.ScrollScope r2, float r3, kotlin.coroutines.Continuation<? super java.lang.Float> r4) {
            kotlin.jvm.functions.Function1 r0 = androidx.compose.foundation.gestures.TargetedFlingBehaviorKt.access$getNoOnReport$p()
            java.lang.Object r1 = r1.performFling(r2, r3, r0, r4)
            return r1
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    default java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope r1, float r2, kotlin.coroutines.Continuation<? super java.lang.Float> r3) {
            r0 = this;
            java.lang.Object r1 = performFling$suspendImpl(r0, r1, r2, r3)
            return r1
    }

    java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope r1, float r2, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r3, kotlin.coroutines.Continuation<? super java.lang.Float> r4);
}
