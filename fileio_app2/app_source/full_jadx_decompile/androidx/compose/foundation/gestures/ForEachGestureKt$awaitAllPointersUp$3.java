package androidx.compose.foundation.gestures;
/* compiled from: ForEachGesture.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt", f = "ForEachGesture.kt", i = {0}, l = {86}, m = "awaitAllPointersUp", n = {"$this$awaitAllPointersUp"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ForEachGestureKt$awaitAllPointersUp$3 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;

    ForEachGestureKt$awaitAllPointersUp$3(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            r2 = 0
            r0 = r1
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r2 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitAllPointersUp(r2, r0)
            return r2
    }
}
