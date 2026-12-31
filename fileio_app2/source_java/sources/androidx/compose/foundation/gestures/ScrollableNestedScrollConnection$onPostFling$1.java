package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", i = {0}, l = {865}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollableNestedScrollConnection$onPostFling$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollableNestedScrollConnection this$0;

    ScrollableNestedScrollConnection$onPostFling$1(androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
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
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r0 = r6.this$0
            r3 = 0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r1 = 0
            java.lang.Object r7 = r0.mo482onPostFlingRZ2iAVY(r1, r3, r5)
            return r7
    }
}
