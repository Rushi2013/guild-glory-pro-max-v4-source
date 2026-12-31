package androidx.compose.foundation;
/* compiled from: AndroidOverscroll.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", f = "AndroidOverscroll.android.kt", i = {1, 1}, l = {533, 559}, m = "applyToFling-BMRW4eQ", n = {"this", "remainingVelocity"}, s = {"L$0", "J$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidEdgeEffectOverscrollEffect$applyToFling$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect this$0;

    AndroidEdgeEffectOverscrollEffect$applyToFling$1(androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1> r2) {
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
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r5 = r4.this$0
            r0 = 0
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r2 = 0
            java.lang.Object r5 = r5.mo217applyToFlingBMRW4eQ(r2, r0, r1)
            return r5
    }
}
