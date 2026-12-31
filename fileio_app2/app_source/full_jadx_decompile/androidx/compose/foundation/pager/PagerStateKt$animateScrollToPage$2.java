package androidx.compose.foundation.pager;
/* compiled from: PagerState.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2", f = "PagerState.kt", i = {}, l = {953}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PagerStateKt$animateScrollToPage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.AnimationSpec<java.lang.Float> $animationSpec;
    final /* synthetic */ int $targetPage;
    final /* synthetic */ float $targetPageOffsetToSnappedPosition;
    final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope $this_animateScrollToPage;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, java.lang.Integer, kotlin.Unit> $updateTargetPage;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    PagerStateKt$animateScrollToPage$2(kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super java.lang.Integer, kotlin.Unit> r1, int r2, androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3, float r4, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2> r6) {
            r0 = this;
            r0.$updateTargetPage = r1
            r0.$targetPage = r2
            r0.$this_animateScrollToPage = r3
            r0.$targetPageOffsetToSnappedPosition = r4
            r0.$animationSpec = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2 r7 = new androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2
            kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, java.lang.Integer, kotlin.Unit> r1 = r8.$updateTargetPage
            int r2 = r8.$targetPage
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r8.$this_animateScrollToPage
            float r4 = r8.$targetPageOffsetToSnappedPosition
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r5 = r8.$animationSpec
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.L$0 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2 r1 = (androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lbb
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            androidx.compose.foundation.gestures.ScrollScope r13 = (androidx.compose.foundation.gestures.ScrollScope) r13
            kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, java.lang.Integer, kotlin.Unit> r1 = r12.$updateTargetPage
            int r3 = r12.$targetPage
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r1.invoke(r13, r3)
            int r1 = r12.$targetPage
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
            int r3 = r3.getFirstVisibleItemIndex()
            r4 = 0
            if (r1 <= r3) goto L37
            r1 = r2
            goto L38
        L37:
            r1 = r4
        L38:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
            int r3 = r3.getLastVisibleItemIndex()
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r5 = r12.$this_animateScrollToPage
            int r5 = r5.getFirstVisibleItemIndex()
            int r3 = r3 - r5
            int r3 = r3 + r2
            if (r1 == 0) goto L52
            int r5 = r12.$targetPage
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r6 = r12.$this_animateScrollToPage
            int r6 = r6.getLastVisibleItemIndex()
            if (r5 > r6) goto L5e
        L52:
            if (r1 != 0) goto L90
            int r5 = r12.$targetPage
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r6 = r12.$this_animateScrollToPage
            int r6 = r6.getFirstVisibleItemIndex()
            if (r5 >= r6) goto L90
        L5e:
            int r5 = r12.$targetPage
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r6 = r12.$this_animateScrollToPage
            int r6 = r6.getFirstVisibleItemIndex()
            int r5 = r5 - r6
            int r5 = java.lang.Math.abs(r5)
            r6 = 3
            if (r5 < r6) goto L90
            if (r1 == 0) goto L7e
            int r1 = r12.$targetPage
            int r1 = r1 - r3
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
            int r3 = r3.getFirstVisibleItemIndex()
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
            goto L8b
        L7e:
            int r1 = r12.$targetPage
            int r1 = r1 + r3
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
            int r3 = r3.getFirstVisibleItemIndex()
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r3)
        L8b:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
            r3.snapToItem(r13, r1, r4)
        L90:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r1 = r12.$this_animateScrollToPage
            int r3 = r12.$targetPage
            float r1 = r1.calculateDistanceTo(r3)
            float r3 = r12.$targetPageOffsetToSnappedPosition
            float r5 = r1 + r3
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r7 = r12.$animationSpec
            androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2$3 r3 = new androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2$3
            r3.<init>(r1, r13)
            r8 = r3
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.label = r2
            r4 = 0
            r6 = 0
            r10 = 4
            r11 = 0
            java.lang.Object r13 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto Lbb
            return r0
        Lbb:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }
}
