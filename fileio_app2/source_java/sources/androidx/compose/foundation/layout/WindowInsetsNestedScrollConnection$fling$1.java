package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection", f = "WindowInsetsConnection.android.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {320, 346, 371}, m = "fling-huYlsQE", n = {"this", "available", "flingAmount", "this", "endVelocity", "available", "this", "available"}, s = {"L$0", "J$0", "F$0", "L$0", "L$1", "J$0", "L$0", "J$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WindowInsetsNestedScrollConnection$fling$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    float F$0;
    long J$0;
    java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection this$0;

    WindowInsetsNestedScrollConnection$fling$1(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1> r2) {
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
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0 = r6.this$0
            r4 = 0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r1 = 0
            r3 = 0
            java.lang.Object r7 = androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.m753access$flinghuYlsQE(r0, r1, r3, r4, r5)
            return r7
    }
}
