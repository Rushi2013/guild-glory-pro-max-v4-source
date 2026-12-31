package androidx.compose.material3.pulltorefresh;
/* compiled from: PullToRefresh.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {0, 0, 1, 1}, l = {359, 362}, m = "onRelease", n = {"this", "velocity", "this", "velocity"}, s = {"L$0", "F$0", "L$0", "F$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PullToRefreshModifierNode$onRelease$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    float F$0;
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode this$0;

    PullToRefreshModifierNode$onRelease$1(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onRelease$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.result = r3
            int r3 = r2.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.label = r3
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r3 = r2.this$0
            r0 = 0
            r1 = r2
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r3 = androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode.access$onRelease(r3, r0, r1)
            return r3
    }
}
