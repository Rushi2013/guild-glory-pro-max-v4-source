package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollModifier.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {203}, m = "dispatchPreFling-QWom1Mo", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class NestedScrollDispatcher$dispatchPreFling$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher this$0;

    NestedScrollDispatcher$dispatchPreFling$1(androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            r3.result = r4
            int r4 = r3.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.label = r4
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4 = r3.this$0
            r0 = 0
            r2 = r3
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r4 = r4.m4924dispatchPreFlingQWom1Mo(r0, r2)
            return r4
    }
}
