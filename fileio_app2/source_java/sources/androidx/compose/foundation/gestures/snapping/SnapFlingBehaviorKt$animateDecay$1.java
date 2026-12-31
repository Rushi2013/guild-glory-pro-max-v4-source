package androidx.compose.foundation.gestures.snapping;
/* compiled from: SnapFlingBehavior.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {334}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnapFlingBehaviorKt$animateDecay$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    float F$0;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    /* synthetic */ java.lang.Object result;

    SnapFlingBehaviorKt$animateDecay$1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            r4 = 0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            java.lang.Object r7 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.access$animateDecay(r0, r1, r2, r3, r4, r5)
            return r7
    }
}
