package androidx.compose.foundation.pager;
/* compiled from: PagerState.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 0}, l = {605, 613}, m = "animateScrollToPage", n = {"this", "animationSpec", "page", "pageOffsetFraction"}, s = {"L$0", "L$1", "I$0", "F$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PagerState$animateScrollToPage$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    float F$0;
    int I$0;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.foundation.pager.PagerState this$0;

    PagerState$animateScrollToPage$1(androidx.compose.foundation.pager.PagerState r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.pager.PagerState$animateScrollToPage$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            r4.result = r5
            int r5 = r4.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 | r0
            r4.label = r5
            androidx.compose.foundation.pager.PagerState r5 = r4.this$0
            r0 = 0
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r2 = 0
            r3 = 0
            java.lang.Object r5 = r5.animateScrollToPage(r2, r3, r0, r1)
            return r5
    }
}
