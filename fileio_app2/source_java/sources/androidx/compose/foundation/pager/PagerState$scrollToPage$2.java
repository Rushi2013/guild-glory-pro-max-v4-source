package androidx.compose.foundation.pager;
/* compiled from: PagerState.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PagerState$scrollToPage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ int $page;
    final /* synthetic */ float $pageOffsetFraction;
    int label;
    final /* synthetic */ androidx.compose.foundation.pager.PagerState this$0;

    PagerState$scrollToPage$2(androidx.compose.foundation.pager.PagerState r1, float r2, int r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.pager.PagerState$scrollToPage$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$pageOffsetFraction = r2
            r0.$page = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.pager.PagerState$scrollToPage$2 r4 = new androidx.compose.foundation.pager.PagerState$scrollToPage$2
            androidx.compose.foundation.pager.PagerState r0 = r3.this$0
            float r1 = r3.$pageOffsetFraction
            int r2 = r3.$page
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.pager.PagerState$scrollToPage$2 r1 = (androidx.compose.foundation.pager.PagerState$scrollToPage$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.foundation.gestures.ScrollScope r1 = (androidx.compose.foundation.gestures.ScrollScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L28
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.pager.PagerState r8 = r7.this$0
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r2
            java.lang.Object r8 = androidx.compose.foundation.pager.PagerState.access$awaitScrollDependencies(r8, r1)
            if (r8 != r0) goto L28
            return r0
        L28:
            float r8 = r7.$pageOffsetFraction
            double r0 = (double) r8
            r3 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 0
            if (r3 > 0) goto L39
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 > 0) goto L39
            r4 = r2
        L39:
            if (r4 == 0) goto L4d
            androidx.compose.foundation.pager.PagerState r8 = r7.this$0
            int r0 = r7.$page
            int r8 = androidx.compose.foundation.pager.PagerState.access$coerceInPageRange(r8, r0)
            androidx.compose.foundation.pager.PagerState r0 = r7.this$0
            float r1 = r7.$pageOffsetFraction
            r0.snapToItem$foundation_release(r8, r1, r2)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L4d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "pageOffsetFraction "
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r0 = " is not within the range -0.5 to 0.5"
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
    }
}
