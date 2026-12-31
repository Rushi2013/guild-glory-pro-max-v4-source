package androidx.compose.foundation.text.selection;
/* compiled from: SelectionGestures.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/text/selection/DownResolution;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", i = {0}, l = {277}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.DownResolution>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.internal.Ref.LongRef $overSlop;
    final /* synthetic */ long $pointerId;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1(long r1, kotlin.jvm.internal.Ref.LongRef r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1> r4) {
            r0 = this;
            r0.$pointerId = r1
            r0.$overSlop = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1
            long r1 = r4.$pointerId
            kotlin.jvm.internal.Ref$LongRef r3 = r4.$overSlop
            r0.<init>(r1, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.DownResolution> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 r1 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.DownResolution> r2) {
            r0 = this;
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r6.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3d
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            long r3 = r6.$pointerId
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$1 r1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$1
            kotlin.jvm.internal.Ref$LongRef r5 = r6.$overSlop
            r1.<init>(r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r1 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m416awaitTouchSlopOrCancellationjO51t88(r7, r3, r1, r5)
            if (r1 != r0) goto L3b
            return r0
        L3b:
            r0 = r7
            r7 = r1
        L3d:
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 == 0) goto L4e
            kotlin.jvm.internal.Ref$LongRef r7 = r6.$overSlop
            long r1 = r7.element
            boolean r7 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r1)
            if (r7 == 0) goto L4e
            androidx.compose.foundation.text.selection.DownResolution r7 = androidx.compose.foundation.text.selection.DownResolution.Drag
            return r7
        L4e:
            androidx.compose.ui.input.pointer.PointerEvent r7 = r0.getCurrentEvent()
            java.util.List r7 = r7.getChanges()
            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r7)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r0 == 0) goto L68
            r7.consume()
            androidx.compose.foundation.text.selection.DownResolution r7 = androidx.compose.foundation.text.selection.DownResolution.Up
            goto L6a
        L68:
            androidx.compose.foundation.text.selection.DownResolution r7 = androidx.compose.foundation.text.selection.DownResolution.Cancel
        L6a:
            return r7
    }
}
