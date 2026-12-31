package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollModifier.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {218}, m = "dispatchPostFling-RZ2iAVY", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class NestedScrollDispatcher$dispatchPostFling$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher this$0;

    NestedScrollDispatcher$dispatchPostFling$1(androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1> r2) {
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
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r6.this$0
            r3 = 0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r1 = 0
            java.lang.Object r7 = r0.m4922dispatchPostFlingRZ2iAVY(r1, r3, r5)
            return r7
    }
}
