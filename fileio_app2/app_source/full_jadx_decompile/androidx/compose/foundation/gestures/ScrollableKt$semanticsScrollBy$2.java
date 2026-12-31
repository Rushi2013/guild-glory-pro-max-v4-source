package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", i = {}, l = {967}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollableKt$semanticsScrollBy$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.NestedScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ long $offset;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $previousValue;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic $this_semanticsScrollBy;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    ScrollableKt$semanticsScrollBy$2(androidx.compose.foundation.gestures.ScrollingLogic r1, long r2, kotlin.jvm.internal.Ref.FloatRef r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2> r5) {
            r0 = this;
            r0.$this_semanticsScrollBy = r1
            r0.$offset = r2
            r0.$previousValue = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2 r6 = new androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r7.$this_semanticsScrollBy
            long r2 = r7.$offset
            kotlin.jvm.internal.Ref$FloatRef r4 = r7.$previousValue
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.NestedScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2 r1 = (androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r14)
            goto L44
        Lf:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L17:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            androidx.compose.foundation.gestures.NestedScrollScope r14 = (androidx.compose.foundation.gestures.NestedScrollScope) r14
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r13.$this_semanticsScrollBy
            long r3 = r13.$offset
            float r6 = r1.m498toFloatk4lQ0M(r3)
            androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2$1 r1 = new androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2$1
            kotlin.jvm.internal.Ref$FloatRef r3 = r13.$previousValue
            androidx.compose.foundation.gestures.ScrollingLogic r4 = r13.$this_semanticsScrollBy
            r1.<init>(r3, r4, r14)
            r9 = r1
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r10 = r13
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r13.label = r2
            r5 = 0
            r7 = 0
            r8 = 0
            r11 = 12
            r12 = 0
            java.lang.Object r14 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L44
            return r0
        L44:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
    }
}
