package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: SuspendAnimation.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {239, 278}, m = "animate", n = {"$this$animate", "animation", "block", "lateInitScope", "$this$animate", "animation", "block", "lateInitScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SuspendAnimationKt$animate$4<T, V extends androidx.compose.animation.core.AnimationVector> extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    int label;
    /* synthetic */ java.lang.Object result;

    SuspendAnimationKt$animate$4(kotlin.coroutines.Continuation<? super androidx.compose.animation.core.SuspendAnimationKt$animate$4> r1) {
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
            java.lang.Object r7 = androidx.compose.animation.core.SuspendAnimationKt.animate(r0, r1, r2, r4, r5)
            return r7
    }
}
