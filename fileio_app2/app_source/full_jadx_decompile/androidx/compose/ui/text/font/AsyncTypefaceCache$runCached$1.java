package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.AsyncTypefaceCache", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0}, l = {398}, m = "runCached", n = {"this", "key", "forever"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AsyncTypefaceCache$runCached$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    java.lang.Object L$0;
    java.lang.Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.ui.text.font.AsyncTypefaceCache this$0;

    AsyncTypefaceCache$runCached$1(androidx.compose.ui.text.font.AsyncTypefaceCache r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1> r2) {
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
            androidx.compose.ui.text.font.AsyncTypefaceCache r0 = r6.this$0
            r4 = 0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r1 = 0
            r2 = 0
            r3 = 0
            java.lang.Object r7 = r0.runCached(r1, r2, r3, r4, r5)
            return r7
    }
}
