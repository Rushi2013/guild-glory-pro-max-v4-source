package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridState.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", f = "LazyStaggeredGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyStaggeredGridState$scrollToItem$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $scrollOffset;
    int label;
    final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState this$0;

    LazyStaggeredGridState$scrollToItem$2(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r1, int r2, int r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$index = r2
            r0.$scrollOffset = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2 r4 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r3.this$0
            int r1 = r3.$index
            int r2 = r3.$scrollOffset
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2 r1 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            if (r0 != 0) goto L17
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r4 = r3.this$0
            int r0 = r3.$index
            int r1 = r3.$scrollOffset
            r2 = 1
            r4.snapToItemInternal$foundation_release(r0, r1, r2)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L17:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
    }
}
