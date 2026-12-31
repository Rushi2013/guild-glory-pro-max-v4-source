package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/geometry/Offset;", "offset"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {527}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollableNode$setScrollSemanticsActions$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset>, java.lang.Object> {
    /* synthetic */ long J$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollableNode this$0;

    ScrollableNode$setScrollSemanticsActions$2(androidx.compose.foundation.gestures.ScrollableNode r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2 r0 = new androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2
            androidx.compose.foundation.gestures.ScrollableNode r1 = r2.this$0
            r0.<init>(r1, r4)
            androidx.compose.ui.geometry.Offset r3 = (androidx.compose.ui.geometry.Offset) r3
            long r3 = r3.m3609unboximpl()
            r0.J$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.geometry.Offset r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset> r4) {
            r2 = this;
            androidx.compose.ui.geometry.Offset r3 = (androidx.compose.ui.geometry.Offset) r3
            long r0 = r3.m3609unboximpl()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r3 = r2.m485invoke3MmeM6k(r0, r4)
            return r3
    }

    /* renamed from: invoke-3MmeM6k  reason: not valid java name */
    public final java.lang.Object m485invoke3MmeM6k(long r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset> r3) {
            r0 = this;
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            kotlin.coroutines.Continuation r1 = r0.create(r1, r3)
            androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2 r1 = (androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2e
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            long r3 = r5.J$0
            androidx.compose.foundation.gestures.ScrollableNode r6 = r5.this$0
            androidx.compose.foundation.gestures.ScrollingLogic r6 = androidx.compose.foundation.gestures.ScrollableNode.access$getScrollingLogic$p(r6)
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            java.lang.Object r6 = androidx.compose.foundation.gestures.ScrollableKt.m480access$semanticsScrollByd4ec7I(r6, r3, r1)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            return r6
    }
}
