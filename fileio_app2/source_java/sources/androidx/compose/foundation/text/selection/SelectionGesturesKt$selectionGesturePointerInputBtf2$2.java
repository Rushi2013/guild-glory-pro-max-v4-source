package androidx.compose.foundation.text.selection;
/* compiled from: SelectionGestures.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2", f = "SelectionGestures.kt", i = {0}, l = {209, 217, 220, 221}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectionGesturesKt$selectionGesturePointerInputBtf2$2 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.text.selection.ClicksCounter $clicksCounter;
    final /* synthetic */ androidx.compose.foundation.text.selection.MouseSelectionObserver $mouseSelectionObserver;
    final /* synthetic */ androidx.compose.foundation.text.TextDragObserver $textDragObserver;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    SelectionGesturesKt$selectionGesturePointerInputBtf2$2(androidx.compose.foundation.text.selection.ClicksCounter r1, androidx.compose.foundation.text.selection.MouseSelectionObserver r2, androidx.compose.foundation.text.TextDragObserver r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2> r4) {
            r0 = this;
            r0.$clicksCounter = r1
            r0.$mouseSelectionObserver = r2
            r0.$textDragObserver = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2
            androidx.compose.foundation.text.selection.ClicksCounter r1 = r4.$clicksCounter
            androidx.compose.foundation.text.selection.MouseSelectionObserver r2 = r4.$mouseSelectionObserver
            androidx.compose.foundation.text.TextDragObserver r3 = r4.$textDragObserver
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2 r1 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            goto L1d
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1d:
            kotlin.ResultKt.throwOnFailure(r13)
            goto Laf
        L22:
            java.lang.Object r1 = r12.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L40
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r1 = r13
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r1
            r12.label = r5
            java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$awaitDown(r1, r13)
            if (r13 != r0) goto L40
            return r0
        L40:
            androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
            androidx.compose.foundation.text.selection.ClicksCounter r6 = r12.$clicksCounter
            r6.update(r13)
            boolean r6 = androidx.compose.foundation.text.selection.SelectionGesturesKt.isPrecisePointer(r13)
            r7 = 0
            if (r6 == 0) goto L85
            int r8 = r13.m4986getButtonsry648PA()
            boolean r8 = androidx.compose.ui.input.pointer.PointerEvent_androidKt.m5019isPrimaryPressedaHzCxE(r8)
            if (r8 == 0) goto L85
            java.util.List r8 = r13.getChanges()
            int r9 = r8.size()
            r10 = 0
        L61:
            if (r10 >= r9) goto L73
            java.lang.Object r11 = r8.get(r10)
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.isConsumed()
            if (r11 == 0) goto L70
            goto L85
        L70:
            int r10 = r10 + 1
            goto L61
        L73:
            androidx.compose.foundation.text.selection.MouseSelectionObserver r2 = r12.$mouseSelectionObserver
            androidx.compose.foundation.text.selection.ClicksCounter r3 = r12.$clicksCounter
            r5 = r12
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r12.L$0 = r7
            r12.label = r4
            java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$mouseSelectionBtf2(r1, r2, r3, r13, r5)
            if (r13 != r0) goto Laf
            return r0
        L85:
            if (r6 != 0) goto Laf
            androidx.compose.foundation.text.selection.ClicksCounter r4 = r12.$clicksCounter
            int r4 = r4.getClicks()
            if (r4 != r5) goto L9f
            androidx.compose.foundation.text.TextDragObserver r2 = r12.$textDragObserver
            r4 = r12
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r12.L$0 = r7
            r12.label = r3
            java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$touchSelectionFirstPress(r1, r2, r13, r4)
            if (r13 != r0) goto Laf
            return r0
        L9f:
            androidx.compose.foundation.text.TextDragObserver r3 = r12.$textDragObserver
            r4 = r12
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r12.L$0 = r7
            r12.label = r2
            java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$touchSelectionSubsequentPress(r1, r3, r13, r4)
            if (r13 != r0) goto Laf
            return r0
        Laf:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }
}
