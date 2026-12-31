package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1", f = "AppBar.kt", i = {0, 0}, l = {2467, 2469}, m = "onPostFling-RZ2iAVY", n = {"this", "available"}, s = {"L$0", "J$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 this$0;

    ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1(androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1> r2) {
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
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 r0 = r6.this$0
            r3 = 0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r1 = 0
            java.lang.Object r7 = r0.mo482onPostFlingRZ2iAVY(r1, r3, r5)
            return r7
    }
}
