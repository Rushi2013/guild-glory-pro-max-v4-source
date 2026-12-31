package androidx.compose.foundation.text.selection;
/* compiled from: SelectionGestures.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u001a\u0012\u0010\f\u001a\u00020\u0004*\u00020\rH\u0082@¢\u0006\u0002\u0010\u000e\u001a*\u0010\u000f\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0016\u001a*\u0010\u0017\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0000\u001a\"\u0010\u001d\u001a\u00020\u0010*\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0080@¢\u0006\u0002\u0010\u001f\u001a\"\u0010 \u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010!\u001a\"\u0010\"\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010!\u001a\"\u0010$\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010!\u001a \u0010%\u001a\u00020\u0019*\u00020\u00192\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100'H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006("}, d2 = {"STATIC_KEY", "", "isPrecisePointer", "", "Landroidx/compose/ui/input/pointer/PointerEvent;", "(Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "distanceIsTolerable", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "change1", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "change2", "awaitDown", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseSelection", "", "observer", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "clicksCounter", "Landroidx/compose/foundation/text/selection/ClicksCounter;", "down", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/selection/ClicksCounter;Landroidx/compose/ui/input/pointer/PointerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseSelectionBtf2", "selectionGestureInput", "Landroidx/compose/ui/Modifier;", "mouseSelectionObserver", "textDragObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "selectionGesturePointerInputBtf2", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/TextDragObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchSelection", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/text/TextDragObserver;Landroidx/compose/ui/input/pointer/PointerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchSelectionFirstPress", "downEvent", "touchSelectionSubsequentPress", "updateSelectionTouchMode", "updateTouchMode", "Lkotlin/Function1;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionGesturesKt {
    private static final int STATIC_KEY = 8675309;

    public static final /* synthetic */ java.lang.Object access$awaitDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = awaitDown(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$distanceIsTolerable(androidx.compose.ui.platform.ViewConfiguration r0, androidx.compose.ui.input.pointer.PointerInputChange r1, androidx.compose.ui.input.pointer.PointerInputChange r2) {
            boolean r0 = distanceIsTolerable(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$mouseSelection(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.foundation.text.selection.MouseSelectionObserver r1, androidx.compose.foundation.text.selection.ClicksCounter r2, androidx.compose.ui.input.pointer.PointerEvent r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = mouseSelection(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$mouseSelectionBtf2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.foundation.text.selection.MouseSelectionObserver r1, androidx.compose.foundation.text.selection.ClicksCounter r2, androidx.compose.ui.input.pointer.PointerEvent r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = mouseSelectionBtf2(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$touchSelection(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.foundation.text.TextDragObserver r1, androidx.compose.ui.input.pointer.PointerEvent r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = touchSelection(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$touchSelectionFirstPress(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.foundation.text.TextDragObserver r1, androidx.compose.ui.input.pointer.PointerEvent r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = touchSelectionFirstPress(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$touchSelectionSubsequentPress(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.foundation.text.TextDragObserver r1, androidx.compose.ui.input.pointer.PointerEvent r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = touchSelectionSubsequentPress(r0, r1, r2, r3)
            return r0
    }

    private static final java.lang.Object awaitDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope r7, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerEvent> r8) {
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L46
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
        L39:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r7.awaitPointerEvent(r8, r0)
            if (r8 != r1) goto L46
            return r1
        L46:
            androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
            java.util.List r2 = r8.getChanges()
            int r4 = r2.size()
            r5 = 0
        L51:
            if (r5 >= r4) goto L63
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r6)
            if (r6 != 0) goto L60
            goto L39
        L60:
            int r5 = r5 + 1
            goto L51
        L63:
            return r8
    }

    private static final boolean distanceIsTolerable(androidx.compose.ui.platform.ViewConfiguration r2, androidx.compose.ui.input.pointer.PointerInputChange r3, androidx.compose.ui.input.pointer.PointerInputChange r4) {
            int r0 = r3.m5049getTypeT8wyACA()
            float r2 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m425pointerSlopE8SPZFQ(r2, r0)
            long r0 = r3.m5046getPositionF1C5BW0()
            long r3 = r4.m5046getPositionF1C5BW0()
            long r3 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r0, r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r3)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L1e
            r2 = 1
            goto L1f
        L1e:
            r2 = 0
        L1f:
            return r2
    }

    public static final boolean isPrecisePointer(androidx.compose.ui.input.pointer.PointerEvent r5) {
            java.util.List r5 = r5.getChanges()
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L26
            java.lang.Object r3 = r5.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            int r3 = r3.m5049getTypeT8wyACA()
            androidx.compose.ui.input.pointer.PointerType$Companion r4 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r4 = r4.m5123getMouseT8wyACA()
            boolean r3 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r3, r4)
            if (r3 != 0) goto L23
            goto L27
        L23:
            int r2 = r2 + 1
            goto La
        L26:
            r1 = 1
        L27:
            return r1
    }

    private static final java.lang.Object mouseSelection(androidx.compose.ui.input.pointer.AwaitPointerEventScope r7, androidx.compose.foundation.text.selection.MouseSelectionObserver r8, androidx.compose.foundation.text.selection.ClicksCounter r9, androidx.compose.ui.input.pointer.PointerEvent r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            java.lang.Object r7 = r0.L$1
            r8 = r7
            androidx.compose.foundation.text.selection.MouseSelectionObserver r8 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r8
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lef
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            androidx.compose.foundation.text.selection.MouseSelectionObserver r8 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r8
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto L85
        L4d:
            kotlin.ResultKt.throwOnFailure(r11)
            r9.update(r10)
            java.util.List r11 = r10.getChanges()
            java.lang.Object r11 = r11.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r10 = androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.isShiftPressed(r10)
            if (r10 == 0) goto Lb1
            long r9 = r11.m5046getPositionF1C5BW0()
            boolean r9 = r8.mo1273onExtendk4lQ0M(r9)
            if (r9 == 0) goto L11a
            long r9 = r11.m5044getIdJ3iCeTQ()
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$1 r11 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$1
            r11.<init>(r8)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r7, r9, r11, r0)
            if (r11 != r1) goto L85
            return r1
        L85:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r9 = r11.booleanValue()
            if (r9 == 0) goto Lad
            androidx.compose.ui.input.pointer.PointerEvent r7 = r7.getCurrentEvent()
            java.util.List r7 = r7.getChanges()
            int r9 = r7.size()
        L99:
            if (r3 >= r9) goto Lad
            java.lang.Object r10 = r7.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r11 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r10)
            if (r11 == 0) goto Laa
            r10.consume()
        Laa:
            int r3 = r3 + 1
            goto L99
        Lad:
            r8.onDragDone()
            goto L11a
        Lb1:
            int r9 = r9.getClicks()
            if (r9 == r5) goto Lc7
            if (r9 == r4) goto Lc0
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r9 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r9 = r9.getParagraph()
            goto Lcd
        Lc0:
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r9 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r9 = r9.getWord()
            goto Lcd
        Lc7:
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r9 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r9 = r9.getNone()
        Lcd:
            long r5 = r11.m5046getPositionF1C5BW0()
            boolean r10 = r8.mo1275onStart3MmeM6k(r5, r9)
            if (r10 == 0) goto L11a
            long r10 = r11.m5044getIdJ3iCeTQ()
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$2 r2 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$2
            r2.<init>(r8, r9)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r7, r10, r2, r0)
            if (r11 != r1) goto Lef
            return r1
        Lef:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r9 = r11.booleanValue()
            if (r9 == 0) goto L117
            androidx.compose.ui.input.pointer.PointerEvent r7 = r7.getCurrentEvent()
            java.util.List r7 = r7.getChanges()
            int r9 = r7.size()
        L103:
            if (r3 >= r9) goto L117
            java.lang.Object r10 = r7.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r11 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r10)
            if (r11 == 0) goto L114
            r10.consume()
        L114:
            int r3 = r3 + 1
            goto L103
        L117:
            r8.onDragDone()
        L11a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    private static final java.lang.Object mouseSelectionBtf2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r7, androidx.compose.foundation.text.selection.MouseSelectionObserver r8, androidx.compose.foundation.text.selection.ClicksCounter r9, androidx.compose.ui.input.pointer.PointerEvent r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L52
            if (r2 == r5) goto L43
            if (r2 != r4) goto L3b
            java.lang.Object r7 = r0.L$1
            r8 = r7
            androidx.compose.foundation.text.selection.MouseSelectionObserver r8 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r8
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L38
            goto Lfc
        L38:
            r7 = move-exception
            goto L128
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L43:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            androidx.compose.foundation.text.selection.MouseSelectionObserver r8 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r8
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L50
            goto L8a
        L50:
            r7 = move-exception
            goto Lb7
        L52:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List r11 = r10.getChanges()
            java.lang.Object r11 = r11.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r10 = androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.isShiftPressed(r10)
            if (r10 == 0) goto Lbb
            long r9 = r11.m5046getPositionF1C5BW0()
            boolean r9 = r8.mo1273onExtendk4lQ0M(r9)
            if (r9 == 0) goto L12c
            r11.consume()     // Catch: java.lang.Throwable -> L50
            long r9 = r11.m5044getIdJ3iCeTQ()     // Catch: java.lang.Throwable -> L50
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$1 r11 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$1     // Catch: java.lang.Throwable -> L50
            r11.<init>(r8)     // Catch: java.lang.Throwable -> L50
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11     // Catch: java.lang.Throwable -> L50
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L50
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L50
            r0.label = r5     // Catch: java.lang.Throwable -> L50
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r7, r9, r11, r0)     // Catch: java.lang.Throwable -> L50
            if (r11 != r1) goto L8a
            return r1
        L8a:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L50
            boolean r9 = r11.booleanValue()     // Catch: java.lang.Throwable -> L50
            if (r9 == 0) goto Lb2
            androidx.compose.ui.input.pointer.PointerEvent r7 = r7.getCurrentEvent()     // Catch: java.lang.Throwable -> L50
            java.util.List r7 = r7.getChanges()     // Catch: java.lang.Throwable -> L50
            int r9 = r7.size()     // Catch: java.lang.Throwable -> L50
        L9e:
            if (r3 >= r9) goto Lb2
            java.lang.Object r10 = r7.get(r3)     // Catch: java.lang.Throwable -> L50
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.lang.Throwable -> L50
            boolean r11 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r10)     // Catch: java.lang.Throwable -> L50
            if (r11 == 0) goto Laf
            r10.consume()     // Catch: java.lang.Throwable -> L50
        Laf:
            int r3 = r3 + 1
            goto L9e
        Lb2:
            r8.onDragDone()
            goto L12c
        Lb7:
            r8.onDragDone()
            throw r7
        Lbb:
            int r9 = r9.getClicks()
            if (r9 == r5) goto Ld1
            if (r9 == r4) goto Lca
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r9 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r9 = r9.getParagraph()
            goto Ld7
        Lca:
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r9 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r9 = r9.getWord()
            goto Ld7
        Ld1:
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r9 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r9 = r9.getNone()
        Ld7:
            long r5 = r11.m5046getPositionF1C5BW0()
            boolean r10 = r8.mo1275onStart3MmeM6k(r5, r9)
            if (r10 == 0) goto L12c
            r11.consume()     // Catch: java.lang.Throwable -> L38
            long r10 = r11.m5044getIdJ3iCeTQ()     // Catch: java.lang.Throwable -> L38
            androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$2 r2 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$2     // Catch: java.lang.Throwable -> L38
            r2.<init>(r8, r9)     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L38
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L38
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L38
            r0.label = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r7, r10, r2, r0)     // Catch: java.lang.Throwable -> L38
            if (r11 != r1) goto Lfc
            return r1
        Lfc:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L38
            boolean r9 = r11.booleanValue()     // Catch: java.lang.Throwable -> L38
            if (r9 == 0) goto L124
            androidx.compose.ui.input.pointer.PointerEvent r7 = r7.getCurrentEvent()     // Catch: java.lang.Throwable -> L38
            java.util.List r7 = r7.getChanges()     // Catch: java.lang.Throwable -> L38
            int r9 = r7.size()     // Catch: java.lang.Throwable -> L38
        L110:
            if (r3 >= r9) goto L124
            java.lang.Object r10 = r7.get(r3)     // Catch: java.lang.Throwable -> L38
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.lang.Throwable -> L38
            boolean r11 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r10)     // Catch: java.lang.Throwable -> L38
            if (r11 == 0) goto L121
            r10.consume()     // Catch: java.lang.Throwable -> L38
        L121:
            int r3 = r3 + 1
            goto L110
        L124:
            r8.onDragDone()
            goto L12c
        L128:
            r8.onDragDone()
            throw r7
        L12c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public static final androidx.compose.ui.Modifier selectionGestureInput(androidx.compose.ui.Modifier r2, androidx.compose.foundation.text.selection.MouseSelectionObserver r3, androidx.compose.foundation.text.TextDragObserver r4) {
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1
            r1 = 0
            r0.<init>(r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r3, r4, r0)
            return r2
    }

    public static final java.lang.Object selectionGesturePointerInputBtf2(androidx.compose.ui.input.pointer.PointerInputScope r3, androidx.compose.foundation.text.selection.MouseSelectionObserver r4, androidx.compose.foundation.text.TextDragObserver r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            androidx.compose.foundation.text.selection.ClicksCounter r0 = new androidx.compose.foundation.text.selection.ClicksCounter
            androidx.compose.ui.platform.ViewConfiguration r1 = r3.getViewConfiguration()
            r0.<init>(r1)
            androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2 r1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2
            r2 = 0
            r1.<init>(r0, r4, r5, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r3 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r3, r1, r6)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L1c
            return r3
        L1c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    private static final java.lang.Object touchSelection(androidx.compose.ui.input.pointer.AwaitPointerEventScope r8, androidx.compose.foundation.text.TextDragObserver r9, androidx.compose.ui.input.pointer.PointerEvent r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L51
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r8 = r0.L$1
            r9 = r8
            androidx.compose.foundation.text.TextDragObserver r9 = (androidx.compose.foundation.text.TextDragObserver) r9
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            goto La1
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            java.lang.Object r8 = r0.L$2
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            java.lang.Object r9 = r0.L$1
            androidx.compose.foundation.text.TextDragObserver r9 = (androidx.compose.foundation.text.TextDragObserver) r9
            java.lang.Object r10 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            r7 = r10
            r10 = r8
            r8 = r7
            goto L71
        L51:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List r10 = r10.getChanges()     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r10 = kotlin.collections.CollectionsKt.first(r10)     // Catch: java.util.concurrent.CancellationException -> Ld4
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            long r5 = r10.m5044getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$0 = r8     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$1 = r9     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$2 = r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m414awaitLongPressOrCancellationrnUCldI(r8, r5, r0)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r11 != r1) goto L71
            return r1
        L71:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r11 == 0) goto Ld1
            androidx.compose.ui.platform.ViewConfiguration r2 = r8.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r10 = distanceIsTolerable(r2, r10, r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 == 0) goto Ld1
            long r4 = r11.m5046getPositionF1C5BW0()     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.mo1060onStartk4lQ0M(r4)     // Catch: java.util.concurrent.CancellationException -> Ld4
            long r10 = r11.m5044getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> Ld4
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$2 r2 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$2     // Catch: java.util.concurrent.CancellationException -> Ld4
            r2.<init>(r9)     // Catch: java.util.concurrent.CancellationException -> Ld4
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$0 = r8     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$1 = r9     // Catch: java.util.concurrent.CancellationException -> Ld4
            r4 = 0
            r0.L$2 = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r8, r10, r2, r0)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r11 != r1) goto La1
            return r1
        La1:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r10 = r11.booleanValue()     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 == 0) goto Lce
            androidx.compose.ui.input.pointer.PointerEvent r8 = r8.getCurrentEvent()     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.util.List r8 = r8.getChanges()     // Catch: java.util.concurrent.CancellationException -> Ld4
            int r10 = r8.size()     // Catch: java.util.concurrent.CancellationException -> Ld4
            r11 = 0
        Lb6:
            if (r11 >= r10) goto Lca
            java.lang.Object r0 = r8.get(r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            androidx.compose.ui.input.pointer.PointerInputChange r0 = (androidx.compose.ui.input.pointer.PointerInputChange) r0     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r0)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r1 == 0) goto Lc7
            r0.consume()     // Catch: java.util.concurrent.CancellationException -> Ld4
        Lc7:
            int r11 = r11 + 1
            goto Lb6
        Lca:
            r9.onStop()     // Catch: java.util.concurrent.CancellationException -> Ld4
            goto Ld1
        Lce:
            r9.onCancel()     // Catch: java.util.concurrent.CancellationException -> Ld4
        Ld1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Ld4:
            r8 = move-exception
            r9.onCancel()
            throw r8
    }

    private static final java.lang.Object touchSelectionFirstPress(androidx.compose.ui.input.pointer.AwaitPointerEventScope r8, androidx.compose.foundation.text.TextDragObserver r9, androidx.compose.ui.input.pointer.PointerEvent r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L51
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r8 = r0.L$1
            r9 = r8
            androidx.compose.foundation.text.TextDragObserver r9 = (androidx.compose.foundation.text.TextDragObserver) r9
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            goto La1
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            java.lang.Object r8 = r0.L$2
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            java.lang.Object r9 = r0.L$1
            androidx.compose.foundation.text.TextDragObserver r9 = (androidx.compose.foundation.text.TextDragObserver) r9
            java.lang.Object r10 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            r7 = r10
            r10 = r8
            r8 = r7
            goto L71
        L51:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List r10 = r10.getChanges()     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r10 = kotlin.collections.CollectionsKt.first(r10)     // Catch: java.util.concurrent.CancellationException -> Ld4
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            long r5 = r10.m5044getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$0 = r8     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$1 = r9     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$2 = r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m414awaitLongPressOrCancellationrnUCldI(r8, r5, r0)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r11 != r1) goto L71
            return r1
        L71:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r11 == 0) goto Ld1
            androidx.compose.ui.platform.ViewConfiguration r2 = r8.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r10 = distanceIsTolerable(r2, r10, r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 == 0) goto Ld1
            long r4 = r11.m5046getPositionF1C5BW0()     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.mo1060onStartk4lQ0M(r4)     // Catch: java.util.concurrent.CancellationException -> Ld4
            long r10 = r11.m5044getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> Ld4
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$1 r2 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$1     // Catch: java.util.concurrent.CancellationException -> Ld4
            r2.<init>(r9)     // Catch: java.util.concurrent.CancellationException -> Ld4
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$0 = r8     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.L$1 = r9     // Catch: java.util.concurrent.CancellationException -> Ld4
            r4 = 0
            r0.L$2 = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r8, r10, r2, r0)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r11 != r1) goto La1
            return r1
        La1:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r10 = r11.booleanValue()     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 == 0) goto Lce
            androidx.compose.ui.input.pointer.PointerEvent r8 = r8.getCurrentEvent()     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.util.List r8 = r8.getChanges()     // Catch: java.util.concurrent.CancellationException -> Ld4
            int r10 = r8.size()     // Catch: java.util.concurrent.CancellationException -> Ld4
            r11 = 0
        Lb6:
            if (r11 >= r10) goto Lca
            java.lang.Object r0 = r8.get(r11)     // Catch: java.util.concurrent.CancellationException -> Ld4
            androidx.compose.ui.input.pointer.PointerInputChange r0 = (androidx.compose.ui.input.pointer.PointerInputChange) r0     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r0)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r1 == 0) goto Lc7
            r0.consume()     // Catch: java.util.concurrent.CancellationException -> Ld4
        Lc7:
            int r11 = r11 + 1
            goto Lb6
        Lca:
            r9.onStop()     // Catch: java.util.concurrent.CancellationException -> Ld4
            goto Ld1
        Lce:
            r9.onCancel()     // Catch: java.util.concurrent.CancellationException -> Ld4
        Ld1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Ld4:
            r8 = move-exception
            r9.onCancel()
            throw r8
    }

    private static final java.lang.Object touchSelectionSubsequentPress(androidx.compose.ui.input.pointer.AwaitPointerEventScope r12, androidx.compose.foundation.text.TextDragObserver r13, androidx.compose.ui.input.pointer.PointerEvent r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            boolean r0 = r15 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$1
            if (r0 == 0) goto L14
            r0 = r15
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r15 = r0.label
            int r15 = r15 - r2
            r0.label = r15
            goto L19
        L14:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$1
            r0.<init>(r15)
        L19:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L61
            if (r2 == r5) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r12 = r0.L$1
            r13 = r12
            androidx.compose.foundation.text.TextDragObserver r13 = (androidx.compose.foundation.text.TextDragObserver) r13
            java.lang.Object r12 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r12 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r12
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.util.concurrent.CancellationException -> L114
            goto Le1
        L38:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L40:
            long r12 = r0.J$0
            java.lang.Object r14 = r0.L$3
            kotlin.jvm.internal.Ref$LongRef r14 = (kotlin.jvm.internal.Ref.LongRef) r14
            java.lang.Object r2 = r0.L$2
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            java.lang.Object r5 = r0.L$1
            androidx.compose.foundation.text.TextDragObserver r5 = (androidx.compose.foundation.text.TextDragObserver) r5
            java.lang.Object r6 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r6 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r6
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.util.concurrent.CancellationException -> L5d
            r10 = r6
            r6 = r14
            r11 = r5
            r5 = r15
            r14 = r12
            r13 = r11
            r12 = r10
            goto La2
        L5d:
            r12 = move-exception
            r13 = r5
            goto L115
        L61:
            kotlin.ResultKt.throwOnFailure(r15)
            java.util.List r14 = r14.getChanges()     // Catch: java.util.concurrent.CancellationException -> L114
            java.lang.Object r14 = kotlin.collections.CollectionsKt.first(r14)     // Catch: java.util.concurrent.CancellationException -> L114
            r2 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2     // Catch: java.util.concurrent.CancellationException -> L114
            long r14 = r2.m5044getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> L114
            kotlin.jvm.internal.Ref$LongRef r6 = new kotlin.jvm.internal.Ref$LongRef     // Catch: java.util.concurrent.CancellationException -> L114
            r6.<init>()     // Catch: java.util.concurrent.CancellationException -> L114
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion     // Catch: java.util.concurrent.CancellationException -> L114
            long r7 = r7.m3614getUnspecifiedF1C5BW0()     // Catch: java.util.concurrent.CancellationException -> L114
            r6.element = r7     // Catch: java.util.concurrent.CancellationException -> L114
            androidx.compose.ui.platform.ViewConfiguration r7 = r12.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> L114
            long r7 = r7.getLongPressTimeoutMillis()     // Catch: java.util.concurrent.CancellationException -> L114
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 r9 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1     // Catch: java.util.concurrent.CancellationException -> L114
            r9.<init>(r14, r6, r4)     // Catch: java.util.concurrent.CancellationException -> L114
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$0 = r12     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$1 = r13     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$2 = r2     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$3 = r6     // Catch: java.util.concurrent.CancellationException -> L114
            r0.J$0 = r14     // Catch: java.util.concurrent.CancellationException -> L114
            r0.label = r5     // Catch: java.util.concurrent.CancellationException -> L114
            java.lang.Object r5 = r12.withTimeoutOrNull(r7, r9, r0)     // Catch: java.util.concurrent.CancellationException -> L114
            if (r5 != r1) goto La2
            return r1
        La2:
            androidx.compose.foundation.text.selection.DownResolution r5 = (androidx.compose.foundation.text.selection.DownResolution) r5     // Catch: java.util.concurrent.CancellationException -> L114
            if (r5 != 0) goto La8
            androidx.compose.foundation.text.selection.DownResolution r5 = androidx.compose.foundation.text.selection.DownResolution.Timeout     // Catch: java.util.concurrent.CancellationException -> L114
        La8:
            androidx.compose.foundation.text.selection.DownResolution r7 = androidx.compose.foundation.text.selection.DownResolution.Cancel     // Catch: java.util.concurrent.CancellationException -> L114
            if (r5 != r7) goto Laf
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.util.concurrent.CancellationException -> L114
            return r12
        Laf:
            long r7 = r2.m5046getPositionF1C5BW0()     // Catch: java.util.concurrent.CancellationException -> L114
            r13.mo1060onStartk4lQ0M(r7)     // Catch: java.util.concurrent.CancellationException -> L114
            androidx.compose.foundation.text.selection.DownResolution r2 = androidx.compose.foundation.text.selection.DownResolution.Up     // Catch: java.util.concurrent.CancellationException -> L114
            if (r5 != r2) goto Lc0
            r13.onStop()     // Catch: java.util.concurrent.CancellationException -> L114
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.util.concurrent.CancellationException -> L114
            return r12
        Lc0:
            androidx.compose.foundation.text.selection.DownResolution r2 = androidx.compose.foundation.text.selection.DownResolution.Drag     // Catch: java.util.concurrent.CancellationException -> L114
            if (r5 != r2) goto Lc9
            long r5 = r6.element     // Catch: java.util.concurrent.CancellationException -> L114
            r13.mo1059onDragk4lQ0M(r5)     // Catch: java.util.concurrent.CancellationException -> L114
        Lc9:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$1 r2 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$1     // Catch: java.util.concurrent.CancellationException -> L114
            r2.<init>(r13)     // Catch: java.util.concurrent.CancellationException -> L114
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$0 = r12     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$1 = r13     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$2 = r4     // Catch: java.util.concurrent.CancellationException -> L114
            r0.L$3 = r4     // Catch: java.util.concurrent.CancellationException -> L114
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L114
            java.lang.Object r15 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m422dragjO51t88(r12, r14, r2, r0)     // Catch: java.util.concurrent.CancellationException -> L114
            if (r15 != r1) goto Le1
            return r1
        Le1:
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch: java.util.concurrent.CancellationException -> L114
            boolean r14 = r15.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L114
            if (r14 == 0) goto L10e
            androidx.compose.ui.input.pointer.PointerEvent r12 = r12.getCurrentEvent()     // Catch: java.util.concurrent.CancellationException -> L114
            java.util.List r12 = r12.getChanges()     // Catch: java.util.concurrent.CancellationException -> L114
            int r14 = r12.size()     // Catch: java.util.concurrent.CancellationException -> L114
            r15 = 0
        Lf6:
            if (r15 >= r14) goto L10a
            java.lang.Object r0 = r12.get(r15)     // Catch: java.util.concurrent.CancellationException -> L114
            androidx.compose.ui.input.pointer.PointerInputChange r0 = (androidx.compose.ui.input.pointer.PointerInputChange) r0     // Catch: java.util.concurrent.CancellationException -> L114
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r0)     // Catch: java.util.concurrent.CancellationException -> L114
            if (r1 == 0) goto L107
            r0.consume()     // Catch: java.util.concurrent.CancellationException -> L114
        L107:
            int r15 = r15 + 1
            goto Lf6
        L10a:
            r13.onStop()     // Catch: java.util.concurrent.CancellationException -> L114
            goto L111
        L10e:
            r13.onCancel()     // Catch: java.util.concurrent.CancellationException -> L114
        L111:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L114:
            r12 = move-exception
        L115:
            r13.onCancel()
            throw r12
    }

    public static final androidx.compose.ui.Modifier updateSelectionTouchMode(androidx.compose.ui.Modifier r3, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r4) {
            r0 = 8675309(0x845fed, float:1.2156697E-38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1 r1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1
            r2 = 0
            r1.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r3, r0, r1)
            return r3
    }
}
