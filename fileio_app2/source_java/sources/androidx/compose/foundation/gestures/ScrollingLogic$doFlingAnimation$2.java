package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", i = {}, l = {782}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollingLogic$doFlingAnimation$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.NestedScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ long $available;
    final /* synthetic */ kotlin.jvm.internal.Ref.LongRef $result;
    long J$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic this$0;

    ScrollingLogic$doFlingAnimation$2(androidx.compose.foundation.gestures.ScrollingLogic r1, kotlin.jvm.internal.Ref.LongRef r2, long r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2> r5) {
            r0 = this;
            r0.this$0 = r1
            r0.$result = r2
            r0.$available = r3
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r6 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r7.this$0
            kotlin.jvm.internal.Ref$LongRef r2 = r7.$result
            long r3 = r7.$available
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.NestedScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r1 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.NestedScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.foundation.gestures.NestedScrollScope r1 = (androidx.compose.foundation.gestures.NestedScrollScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L25
            if (r1 != r2) goto L1d
            long r0 = r9.J$0
            java.lang.Object r2 = r9.L$2
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
            java.lang.Object r3 = r9.L$1
            androidx.compose.foundation.gestures.ScrollingLogic r3 = (androidx.compose.foundation.gestures.ScrollingLogic) r3
            java.lang.Object r4 = r9.L$0
            androidx.compose.foundation.gestures.ScrollingLogic r4 = (androidx.compose.foundation.gestures.ScrollingLogic) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5e
        L1d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L25:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            androidx.compose.foundation.gestures.NestedScrollScope r10 = (androidx.compose.foundation.gestures.NestedScrollScope) r10
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$reverseScope$1 r1 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$reverseScope$1
            androidx.compose.foundation.gestures.ScrollingLogic r3 = r9.this$0
            r1.<init>(r3, r10)
            androidx.compose.foundation.gestures.ScrollingLogic r3 = r9.this$0
            kotlin.jvm.internal.Ref$LongRef r10 = r9.$result
            long r4 = r9.$available
            androidx.compose.foundation.gestures.FlingBehavior r6 = androidx.compose.foundation.gestures.ScrollingLogic.access$getFlingBehavior$p(r3)
            long r7 = r10.element
            androidx.compose.foundation.gestures.ScrollScope r1 = (androidx.compose.foundation.gestures.ScrollScope) r1
            float r4 = androidx.compose.foundation.gestures.ScrollingLogic.m487access$toFloatTH1AsA0(r3, r4)
            float r4 = r3.reverseIfNeeded(r4)
            r9.L$0 = r3
            r9.L$1 = r3
            r9.L$2 = r10
            r9.J$0 = r7
            r9.label = r2
            java.lang.Object r1 = r6.performFling(r1, r4, r9)
            if (r1 != r0) goto L5a
            return r0
        L5a:
            r2 = r10
            r10 = r1
            r4 = r3
            r0 = r7
        L5e:
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r10 = r4.reverseIfNeeded(r10)
            long r0 = androidx.compose.foundation.gestures.ScrollingLogic.m488access$updateQWom1Mo(r3, r0, r10)
            r2.element = r0
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
    }
}
