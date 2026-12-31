package androidx.compose.foundation.text.selection;
/* compiled from: SelectionGestures.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", f = "SelectionGestures.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectionGesturesKt$selectionGestureInput$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.text.selection.MouseSelectionObserver $mouseSelectionObserver;
    final /* synthetic */ androidx.compose.foundation.text.TextDragObserver $textDragObserver;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: SelectionGestures.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", f = "SelectionGestures.kt", i = {0}, l = {105, 111, 113}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
    /* renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.foundation.text.selection.ClicksCounter $clicksCounter;
        final /* synthetic */ androidx.compose.foundation.text.selection.MouseSelectionObserver $mouseSelectionObserver;
        final /* synthetic */ androidx.compose.foundation.text.TextDragObserver $textDragObserver;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        AnonymousClass1(androidx.compose.foundation.text.selection.MouseSelectionObserver r1, androidx.compose.foundation.text.selection.ClicksCounter r2, androidx.compose.foundation.text.TextDragObserver r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1.AnonymousClass1> r4) {
                r0 = this;
                r0.$mouseSelectionObserver = r1
                r0.$clicksCounter = r2
                r0.$textDragObserver = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
                r4 = this;
                androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1
                androidx.compose.foundation.text.selection.MouseSelectionObserver r1 = r4.$mouseSelectionObserver
                androidx.compose.foundation.text.selection.ClicksCounter r2 = r4.$clicksCounter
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
                androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1 r1 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1.AnonymousClass1) r1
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
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1a:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L93
            L1f:
                java.lang.Object r1 = r9.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3d
            L27:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                r10 = r9
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r9.L$0 = r1
                r9.label = r4
                java.lang.Object r10 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$awaitDown(r1, r10)
                if (r10 != r0) goto L3d
                return r0
            L3d:
                androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
                boolean r4 = androidx.compose.foundation.text.selection.SelectionGesturesKt.isPrecisePointer(r10)
                r5 = 0
                if (r4 == 0) goto L7d
                int r4 = r10.m4986getButtonsry648PA()
                boolean r4 = androidx.compose.ui.input.pointer.PointerEvent_androidKt.m5019isPrimaryPressedaHzCxE(r4)
                if (r4 == 0) goto L7d
                java.util.List r4 = r10.getChanges()
                int r6 = r4.size()
                r7 = 0
            L59:
                if (r7 >= r6) goto L6b
                java.lang.Object r8 = r4.get(r7)
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                boolean r8 = r8.isConsumed()
                if (r8 == 0) goto L68
                goto L7d
            L68:
                int r7 = r7 + 1
                goto L59
            L6b:
                androidx.compose.foundation.text.selection.MouseSelectionObserver r2 = r9.$mouseSelectionObserver
                androidx.compose.foundation.text.selection.ClicksCounter r4 = r9.$clicksCounter
                r6 = r9
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r9.L$0 = r5
                r9.label = r3
                java.lang.Object r10 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$mouseSelection(r1, r2, r4, r10, r6)
                if (r10 != r0) goto L93
                return r0
            L7d:
                boolean r3 = androidx.compose.foundation.text.selection.SelectionGesturesKt.isPrecisePointer(r10)
                if (r3 != 0) goto L93
                androidx.compose.foundation.text.TextDragObserver r3 = r9.$textDragObserver
                r4 = r9
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r9.L$0 = r5
                r9.label = r2
                java.lang.Object r10 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$touchSelection(r1, r3, r10, r4)
                if (r10 != r0) goto L93
                return r0
            L93:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
        }
    }

    SelectionGesturesKt$selectionGestureInput$1(androidx.compose.foundation.text.selection.MouseSelectionObserver r1, androidx.compose.foundation.text.TextDragObserver r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1> r3) {
            r0 = this;
            r0.$mouseSelectionObserver = r1
            r0.$textDragObserver = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1
            androidx.compose.foundation.text.selection.MouseSelectionObserver r1 = r3.$mouseSelectionObserver
            androidx.compose.foundation.text.TextDragObserver r2 = r3.$textDragObserver
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1 r1 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.ui.input.pointer.PointerInputScope r1 = (androidx.compose.ui.input.pointer.PointerInputScope) r1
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
            goto L3f
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r8 = (androidx.compose.ui.input.pointer.PointerInputScope) r8
            androidx.compose.foundation.text.selection.ClicksCounter r1 = new androidx.compose.foundation.text.selection.ClicksCounter
            androidx.compose.ui.platform.ViewConfiguration r3 = r8.getViewConfiguration()
            r1.<init>(r3)
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1 r3 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1
            androidx.compose.foundation.text.selection.MouseSelectionObserver r4 = r7.$mouseSelectionObserver
            androidx.compose.foundation.text.TextDragObserver r5 = r7.$textDragObserver
            r6 = 0
            r3.<init>(r4, r1, r5, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r2
            java.lang.Object r8 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r8, r3, r1)
            if (r8 != r0) goto L3f
            return r0
        L3f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
