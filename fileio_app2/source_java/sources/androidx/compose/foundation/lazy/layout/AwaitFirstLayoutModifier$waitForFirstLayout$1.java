package androidx.compose.foundation.lazy.layout;
/* compiled from: AwaitFirstLayoutModifier.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier", f = "AwaitFirstLayoutModifier.kt", i = {0, 0}, l = {35}, m = "waitForFirstLayout", n = {"this", "oldContinuation"}, s = {"L$0", "L$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AwaitFirstLayoutModifier$waitForFirstLayout$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier this$0;

    AwaitFirstLayoutModifier$waitForFirstLayout$1(androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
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
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r2 = r1.this$0
            r0 = r1
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r2 = r2.waitForFirstLayout(r0)
            return r2
    }
}
