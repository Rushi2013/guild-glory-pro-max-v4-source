package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewRequester.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", i = {0, 0, 0, 0}, l = {116}, m = "bringIntoView", n = {"rect", "content$iv", "size$iv", "i$iv"}, s = {"L$0", "L$1", "I$0", "I$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BringIntoViewRequesterImpl$bringIntoView$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewRequesterImpl this$0;

    BringIntoViewRequesterImpl$bringIntoView$1(androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1> r2) {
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
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r3 = r2.this$0
            r0 = 0
            r1 = r2
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r3 = r3.bringIntoView(r0, r1)
            return r3
    }
}
