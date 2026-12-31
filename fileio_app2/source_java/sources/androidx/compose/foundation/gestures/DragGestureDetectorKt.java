package androidx.compose.foundation.gestures;
/* compiled from: DragGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\r\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0082Hø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\f\u001aa\u0010\u0015\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u001726\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001aY\u0010!\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a!\u0010%\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010\f\u001aM\u0010'\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010)2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0\u0019H\u0082Hø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001aY\u0010-\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b.\u0010$\u001a!\u0010/\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b0\u0010\f\u001aa\u00101\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u001726\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019H\u0080@ø\u0001\u0000¢\u0006\u0004\b2\u0010 \u001aY\u00103\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b4\u0010$\u001a\u0080\u0001\u00105\u001a\u00020\u001e*\u0002062\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0\u000f2\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e092\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0926\u0010;\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@¢\u0006\u0002\u0010=\u001aà\u0001\u00105\u001a\u00020\u001e*\u0002062K\u00107\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(@\u0012\u0013\u0012\u00110*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(A\u0012\u0004\u0012\u00020\u001e0>2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001e0\u000f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e092\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u0010092\b\u0010C\u001a\u0004\u0018\u00010)26\u0010;\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001e0\u0019H\u0080@¢\u0006\u0002\u0010D\u001a\u0080\u0001\u0010E\u001a\u00020\u001e*\u0002062\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0\u000f2\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e092\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0926\u0010;\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@¢\u0006\u0002\u0010=\u001a\u0080\u0001\u0010F\u001a\u00020\u001e*\u0002062\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0\u000f2\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e092\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0926\u0010G\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@¢\u0006\u0002\u0010=\u001a\u0080\u0001\u0010H\u001a\u00020\u001e*\u0002062\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0\u000f2\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e092\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0926\u0010I\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@¢\u0006\u0002\u0010=\u001a3\u0010J\u001a\u00020\u0010*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001e0\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\bK\u0010\u0012\u001aS\u0010J\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001e0\u000f2\b\u0010(\u001a\u0004\u0018\u00010)2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0080Hø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001a3\u0010O\u001a\u00020\u0010*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001e0\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\bP\u0010\u0012\u001a\u001e\u0010Q\u001a\u00020\u0010*\u00020R2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\bS\u0010T\u001a\u001e\u0010U\u001a\u00020\u0005*\u00020V2\u0006\u0010\u0016\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a3\u0010Y\u001a\u00020\u0010*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001e0\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\bZ\u0010\u0012\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006["}, d2 = {"defaultTouchSlop", "Landroidx/compose/ui/unit/Dp;", "F", "mouseSlop", "mouseToTouchSlopRatio", "", "awaitDragOrCancellation", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "awaitDragOrCancellation-rnUCldI", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDragOrUp", "hasDragged", "Lkotlin/Function1;", "", "awaitDragOrUp-jO51t88", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitHorizontalDragOrCancellation", "awaitHorizontalDragOrCancellation-rnUCldI", "awaitHorizontalPointerSlopOrCancellation", "pointerType", "Landroidx/compose/ui/input/pointer/PointerType;", "onPointerSlopReached", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "change", "overSlop", "", "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitHorizontalTouchSlopOrCancellation", "onTouchSlopReached", "awaitHorizontalTouchSlopOrCancellation-jO51t88", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLongPressOrCancellation", "awaitLongPressOrCancellation-rnUCldI", "awaitPointerSlopOrCancellation", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "Landroidx/compose/ui/geometry/Offset;", "awaitPointerSlopOrCancellation-pn7EDYM", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILandroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitTouchSlopOrCancellation", "awaitTouchSlopOrCancellation-jO51t88", "awaitVerticalDragOrCancellation", "awaitVerticalDragOrCancellation-rnUCldI", "awaitVerticalPointerSlopOrCancellation", "awaitVerticalPointerSlopOrCancellation-gDDlDlE", "awaitVerticalTouchSlopOrCancellation", "awaitVerticalTouchSlopOrCancellation-jO51t88", "detectDragGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onDragStart", "onDragEnd", "Lkotlin/Function0;", "onDragCancel", "onDrag", "dragAmount", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "down", "slopTriggerChange", "overSlopOffset", "shouldAwaitTouchSlop", "orientationLock", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDragGesturesAfterLongPress", "detectHorizontalDragGestures", "onHorizontalDrag", "detectVerticalDragGestures", "onVerticalDrag", "drag", "drag-jO51t88", "motionConsumed", "drag-VnAYq1g", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "horizontalDrag", "horizontalDrag-jO51t88", "isPointerUp", "Landroidx/compose/ui/input/pointer/PointerEvent;", "isPointerUp-DmW0f2w", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z", "pointerSlop", "Landroidx/compose/ui/platform/ViewConfiguration;", "pointerSlop-E8SPZFQ", "(Landroidx/compose/ui/platform/ViewConfiguration;I)F", "verticalDrag", "verticalDrag-jO51t88", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragGestureDetectorKt {
    private static final float defaultTouchSlop = 0.0f;
    private static final float mouseSlop = 0.0f;
    private static final float mouseToTouchSlopRatio = 0.0f;

    static {
            r0 = 4593671619917905920(0x3fc0000000000000, double:0.125)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.gestures.DragGestureDetectorKt.mouseSlop = r0
            r1 = 18
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.gestures.DragGestureDetectorKt.defaultTouchSlop = r1
            float r0 = r0 / r1
            androidx.compose.foundation.gestures.DragGestureDetectorKt.mouseToTouchSlopRatio = r0
            return
    }

    /* renamed from: access$isPointerUp-DmW0f2w  reason: not valid java name */
    public static final /* synthetic */ boolean m408access$isPointerUpDmW0f2w(androidx.compose.ui.input.pointer.PointerEvent r0, long r1) {
            boolean r0 = m424isPointerUpDmW0f2w(r0, r1)
            return r0
    }

    /* renamed from: awaitDragOrCancellation-rnUCldI  reason: not valid java name */
    public static final java.lang.Object m409awaitDragOrCancellationrnUCldI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r17, long r18, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r20) {
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L44
            if (r5 != r6) goto L3c
            java.lang.Object r0 = r3.L$1
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            java.lang.Object r1 = r3.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto L6d
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L44:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerEvent r2 = r17.getCurrentEvent()
            boolean r2 = m424isPointerUpDmW0f2w(r2, r0)
            if (r2 == 0) goto L52
            return r7
        L52:
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            r2.element = r0
            r0 = r17
        L5b:
            r3.L$0 = r0
            r3.L$1 = r2
            r3.label = r6
            java.lang.Object r1 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r7, r3, r6, r7)
            if (r1 != r4) goto L68
            return r4
        L68:
            r16 = r2
            r2 = r1
            r1 = r16
        L6d:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r5 = r2.getChanges()
            int r8 = r5.size()
            r9 = 0
            r10 = r9
        L79:
            if (r10 >= r8) goto L92
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            long r12 = r12.m5044getIdJ3iCeTQ()
            long r14 = r1.element
            boolean r12 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r12, r14)
            if (r12 == 0) goto L8f
            goto L93
        L8f:
            int r10 = r10 + 1
            goto L79
        L92:
            r11 = r7
        L93:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            if (r11 != 0) goto L99
            r11 = r7
            goto Lcd
        L99:
            boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r11)
            if (r5 == 0) goto Lc7
            java.util.List r2 = r2.getChanges()
            int r5 = r2.size()
        La7:
            if (r9 >= r5) goto Lba
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r10 = r10.getPressed()
            if (r10 == 0) goto Lb7
            goto Lbb
        Lb7:
            int r9 = r9 + 1
            goto La7
        Lba:
            r8 = r7
        Lbb:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto Lc0
            goto Lcd
        Lc0:
            long r8 = r8.m5044getIdJ3iCeTQ()
            r1.element = r8
            goto Ld7
        Lc7:
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangedIgnoreConsumed(r11)
            if (r2 == 0) goto Ld7
        Lcd:
            if (r11 == 0) goto Ld6
            boolean r0 = r11.isConsumed()
            if (r0 != 0) goto Ld6
            r7 = r11
        Ld6:
            return r7
        Ld7:
            r2 = r1
            goto L5b
    }

    /* renamed from: awaitDragOrUp-jO51t88  reason: not valid java name */
    private static final java.lang.Object m410awaitDragOrUpjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r10, long r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r13, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r14) {
            kotlin.jvm.internal.Ref$LongRef r0 = new kotlin.jvm.internal.Ref$LongRef
            r0.<init>()
            r0.element = r11
        L7:
            r11 = 0
            kotlin.jvm.internal.InlineMarker.mark(r11)
            r12 = 0
            r1 = 1
            java.lang.Object r2 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r10, r12, r14, r1, r12)
            kotlin.jvm.internal.InlineMarker.mark(r1)
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r1 = r2.getChanges()
            int r3 = r1.size()
            r4 = r11
        L1f:
            if (r4 >= r3) goto L43
            java.lang.Object r5 = r1.get(r4)
            r6 = r5
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            long r6 = r6.m5044getIdJ3iCeTQ()
            long r8 = r0.element
            boolean r6 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r6, r8)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r7 = r6
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L40
            goto L44
        L40:
            int r4 = r4 + 1
            goto L1f
        L43:
            r5 = r12
        L44:
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            if (r5 == 0) goto L8e
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r5)
            if (r1 == 0) goto L81
            java.util.List r1 = r2.getChanges()
            int r2 = r1.size()
        L56:
            if (r11 >= r2) goto L75
            java.lang.Object r3 = r1.get(r11)
            r4 = r3
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            boolean r4 = r4.getPressed()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r6 = r4
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L72
            r12 = r3
            goto L75
        L72:
            int r11 = r11 + 1
            goto L56
        L75:
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            if (r12 != 0) goto L7a
            return r5
        L7a:
            long r11 = r12.m5044getIdJ3iCeTQ()
            r0.element = r11
            goto L7
        L81:
            java.lang.Object r11 = r13.invoke(r5)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L7
            return r5
        L8e:
            return r12
    }

    /* renamed from: awaitHorizontalDragOrCancellation-rnUCldI  reason: not valid java name */
    public static final java.lang.Object m411awaitHorizontalDragOrCancellationrnUCldI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r17, long r18, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r20) {
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L44
            if (r5 != r6) goto L3c
            java.lang.Object r0 = r3.L$1
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            java.lang.Object r1 = r3.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto L6d
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L44:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerEvent r2 = r17.getCurrentEvent()
            boolean r2 = m424isPointerUpDmW0f2w(r2, r0)
            if (r2 == 0) goto L52
            return r7
        L52:
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            r2.element = r0
            r0 = r17
        L5b:
            r3.L$0 = r0
            r3.L$1 = r2
            r3.label = r6
            java.lang.Object r1 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r7, r3, r6, r7)
            if (r1 != r4) goto L68
            return r4
        L68:
            r16 = r2
            r2 = r1
            r1 = r16
        L6d:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r5 = r2.getChanges()
            int r8 = r5.size()
            r9 = 0
            r10 = r9
        L79:
            if (r10 >= r8) goto L92
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            long r12 = r12.m5044getIdJ3iCeTQ()
            long r14 = r1.element
            boolean r12 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r12, r14)
            if (r12 == 0) goto L8f
            goto L93
        L8f:
            int r10 = r10 + 1
            goto L79
        L92:
            r11 = r7
        L93:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            if (r11 != 0) goto L99
            r11 = r7
            goto Ld7
        L99:
            boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r11)
            if (r5 == 0) goto Lc7
            java.util.List r2 = r2.getChanges()
            int r5 = r2.size()
        La7:
            if (r9 >= r5) goto Lba
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r10 = r10.getPressed()
            if (r10 == 0) goto Lb7
            goto Lbb
        Lb7:
            int r9 = r9 + 1
            goto La7
        Lba:
            r8 = r7
        Lbb:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto Lc0
            goto Ld7
        Lc0:
            long r8 = r8.m5044getIdJ3iCeTQ()
            r1.element = r8
            goto Le1
        Lc7:
            long r12 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r11)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r12)
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto Ld5
            r9 = r6
        Ld5:
            if (r9 != 0) goto Le1
        Ld7:
            if (r11 == 0) goto Le0
            boolean r0 = r11.isConsumed()
            if (r0 != 0) goto Le0
            r7 = r11
        Le0:
            return r7
        Le1:
            r2 = r1
            goto L5b
    }

    /* renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE  reason: not valid java name */
    public static final java.lang.Object m412awaitHorizontalPointerSlopOrCancellationgDDlDlE(androidx.compose.ui.input.pointer.AwaitPointerEventScope r19, long r20, int r22, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r23, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r24) {
            r0 = r20
            r2 = r24
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L76
            if (r5 == r7) goto L54
            if (r5 != r6) goto L4c
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$4
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            java.lang.Object r5 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r5 = (androidx.compose.foundation.gestures.TouchSlopDetector) r5
            java.lang.Object r9 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref.LongRef) r9
            java.lang.Object r10 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r5
            r5 = r0
            r0 = r10
            goto L169
        L4c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L54:
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r1 = (androidx.compose.foundation.gestures.TouchSlopDetector) r1
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            java.lang.Object r9 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r3.L$0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.ResultKt.throwOnFailure(r2)
            r17 = r9
            r9 = r0
            r0 = r17
            r18 = r3
            r3 = r1
            r1 = r10
            r10 = r5
            r5 = r18
            goto Lbf
        L76:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            androidx.compose.ui.input.pointer.PointerEvent r5 = r19.getCurrentEvent()
            boolean r5 = m408access$isPointerUpDmW0f2w(r5, r0)
            if (r5 == 0) goto L87
            goto L170
        L87:
            androidx.compose.ui.platform.ViewConfiguration r5 = r19.getViewConfiguration()
            r9 = r22
            float r5 = m425pointerSlopE8SPZFQ(r5, r9)
            kotlin.jvm.internal.Ref$LongRef r9 = new kotlin.jvm.internal.Ref$LongRef
            r9.<init>()
            r9.element = r0
            androidx.compose.foundation.gestures.TouchSlopDetector r0 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r0.<init>(r2)
            r1 = r23
            r2 = r0
            r0 = r19
        La2:
            r3.L$0 = r1
            r3.L$1 = r0
            r3.L$2 = r9
            r3.L$3 = r2
            r3.L$4 = r8
            r3.F$0 = r5
            r3.label = r7
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r8, r3, r7, r8)
            if (r10 != r4) goto Lb7
            return r4
        Lb7:
            r17 = r3
            r3 = r2
            r2 = r10
            r10 = r9
            r9 = r5
            r5 = r17
        Lbf:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r11 = r2.getChanges()
            int r12 = r11.size()
            r14 = 0
        Lca:
            if (r14 >= r12) goto Le8
            java.lang.Object r15 = r11.get(r14)
            r16 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r16 = (androidx.compose.ui.input.pointer.PointerInputChange) r16
            long r7 = r16.m5044getIdJ3iCeTQ()
            r16 = r14
            long r13 = r10.element
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r13)
            if (r7 == 0) goto Le3
            goto Le9
        Le3:
            int r14 = r16 + 1
            r7 = 1
            r8 = 0
            goto Lca
        Le8:
            r15 = 0
        Le9:
            r7 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto Lf0
            goto L16f
        Lf0:
            boolean r8 = r7.isConsumed()
            if (r8 == 0) goto Lf8
            goto L16f
        Lf8:
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r8 == 0) goto L127
            java.util.List r2 = r2.getChanges()
            int r7 = r2.size()
            r13 = 0
        L107:
            if (r13 >= r7) goto L11a
            java.lang.Object r8 = r2.get(r13)
            r11 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.getPressed()
            if (r11 == 0) goto L117
            goto L11b
        L117:
            int r13 = r13 + 1
            goto L107
        L11a:
            r8 = 0
        L11b:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L120
            goto L16f
        L120:
            long r7 = r8.m5044getIdJ3iCeTQ()
            r10.element = r7
            goto L147
        L127:
            androidx.compose.ui.geometry.Offset r2 = r3.m504addPointerInputChangeGcwITfU(r7, r9)
            if (r2 == 0) goto L14c
            long r11 = r2.m3609unboximpl()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r1.invoke(r7, r2)
            boolean r2 = r7.isConsumed()
            if (r2 == 0) goto L144
            r8 = r7
            goto L170
        L144:
            r3.reset()
        L147:
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            goto L172
        L14c:
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r10
            r5.L$3 = r3
            r5.L$4 = r7
            r5.F$0 = r9
            r5.label = r6
            java.lang.Object r2 = r0.awaitPointerEvent(r2, r5)
            if (r2 != r4) goto L163
            return r4
        L163:
            r11 = r1
            r2 = r3
            r3 = r5
            r1 = r7
            r5 = r9
            r9 = r10
        L169:
            boolean r1 = r1.isConsumed()
            if (r1 == 0) goto L171
        L16f:
            r8 = 0
        L170:
            return r8
        L171:
            r1 = r11
        L172:
            r7 = 1
            r8 = 0
            goto La2
    }

    /* renamed from: awaitHorizontalTouchSlopOrCancellation-jO51t88  reason: not valid java name */
    public static final java.lang.Object m413awaitHorizontalTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, long r19, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r22) {
            r0 = r19
            r2 = r22
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L74
            if (r5 == r7) goto L55
            if (r5 != r6) goto L4d
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$4
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            java.lang.Object r5 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r5 = (androidx.compose.foundation.gestures.TouchSlopDetector) r5
            java.lang.Object r9 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref.LongRef) r9
            java.lang.Object r10 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r5
            r5 = r3
            r3 = r0
            r0 = r10
            goto L16d
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r1 = (androidx.compose.foundation.gestures.TouchSlopDetector) r1
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            java.lang.Object r9 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r3.L$0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.ResultKt.throwOnFailure(r2)
            r17 = r5
            r5 = r0
            r0 = r9
            r9 = r3
            r3 = r1
            r1 = r10
            r10 = r17
            goto Lc3
        L74:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerType$Companion r2 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r2 = r2.m5125getTouchT8wyACA()
            androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.Orientation.Horizontal
            androidx.compose.ui.input.pointer.PointerEvent r9 = r18.getCurrentEvent()
            boolean r9 = m408access$isPointerUpDmW0f2w(r9, r0)
            if (r9 == 0) goto L8b
            goto L174
        L8b:
            androidx.compose.ui.platform.ViewConfiguration r9 = r18.getViewConfiguration()
            float r2 = m425pointerSlopE8SPZFQ(r9, r2)
            kotlin.jvm.internal.Ref$LongRef r9 = new kotlin.jvm.internal.Ref$LongRef
            r9.<init>()
            r9.element = r0
            androidx.compose.foundation.gestures.TouchSlopDetector r0 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r0.<init>(r5)
            r1 = r21
            r5 = r3
            r3 = r2
            r2 = r0
            r0 = r18
        La6:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r9
            r5.L$3 = r2
            r5.L$4 = r8
            r5.F$0 = r3
            r5.label = r7
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r8, r5, r7, r8)
            if (r10 != r4) goto Lbb
            return r4
        Lbb:
            r17 = r3
            r3 = r2
            r2 = r10
            r10 = r9
            r9 = r5
            r5 = r17
        Lc3:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r11 = r2.getChanges()
            int r12 = r11.size()
            r14 = 0
        Lce:
            if (r14 >= r12) goto Lec
            java.lang.Object r15 = r11.get(r14)
            r16 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r16 = (androidx.compose.ui.input.pointer.PointerInputChange) r16
            long r7 = r16.m5044getIdJ3iCeTQ()
            r16 = r14
            long r13 = r10.element
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r13)
            if (r7 == 0) goto Le7
            goto Led
        Le7:
            int r14 = r16 + 1
            r7 = 1
            r8 = 0
            goto Lce
        Lec:
            r15 = 0
        Led:
            r7 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto Lf4
            goto L173
        Lf4:
            boolean r8 = r7.isConsumed()
            if (r8 == 0) goto Lfc
            goto L173
        Lfc:
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r8 == 0) goto L12b
            java.util.List r2 = r2.getChanges()
            int r7 = r2.size()
            r13 = 0
        L10b:
            if (r13 >= r7) goto L11e
            java.lang.Object r8 = r2.get(r13)
            r11 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.getPressed()
            if (r11 == 0) goto L11b
            goto L11f
        L11b:
            int r13 = r13 + 1
            goto L10b
        L11e:
            r8 = 0
        L11f:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L124
            goto L173
        L124:
            long r7 = r8.m5044getIdJ3iCeTQ()
            r10.element = r7
            goto L14b
        L12b:
            androidx.compose.ui.geometry.Offset r2 = r3.m504addPointerInputChangeGcwITfU(r7, r5)
            if (r2 == 0) goto L150
            long r11 = r2.m3609unboximpl()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r1.invoke(r7, r2)
            boolean r2 = r7.isConsumed()
            if (r2 == 0) goto L148
            r8 = r7
            goto L174
        L148:
            r3.reset()
        L14b:
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            goto L176
        L150:
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r9.L$0 = r1
            r9.L$1 = r0
            r9.L$2 = r10
            r9.L$3 = r3
            r9.L$4 = r7
            r9.F$0 = r5
            r9.label = r6
            java.lang.Object r2 = r0.awaitPointerEvent(r2, r9)
            if (r2 != r4) goto L167
            return r4
        L167:
            r11 = r1
            r2 = r3
            r3 = r5
            r1 = r7
            r5 = r9
            r9 = r10
        L16d:
            boolean r1 = r1.isConsumed()
            if (r1 == 0) goto L175
        L173:
            r8 = 0
        L174:
            return r8
        L175:
            r1 = r11
        L176:
            r7 = 1
            r8 = 0
            goto La6
    }

    /* renamed from: awaitLongPressOrCancellation-rnUCldI  reason: not valid java name */
    public static final java.lang.Object m414awaitLongPressOrCancellationrnUCldI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r9, long r10, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r12) {
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            r0.<init>(r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r10 = r0.L$0
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9e
            goto La7
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.ui.input.pointer.PointerEvent r12 = r9.getCurrentEvent()
            boolean r12 = m424isPointerUpDmW0f2w(r12, r10)
            if (r12 == 0) goto L4a
            return r4
        L4a:
            androidx.compose.ui.input.pointer.PointerEvent r12 = r9.getCurrentEvent()
            java.util.List r12 = r12.getChanges()
            int r2 = r12.size()
            r5 = 0
        L57:
            if (r5 >= r2) goto L6e
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            long r7 = r7.m5044getIdJ3iCeTQ()
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r10)
            if (r7 == 0) goto L6b
            goto L6f
        L6b:
            int r5 = r5 + 1
            goto L57
        L6e:
            r6 = r4
        L6f:
            r10 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            if (r10 != 0) goto L75
            return r4
        L75:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            r12.element = r10
            androidx.compose.ui.platform.ViewConfiguration r2 = r9.getViewConfiguration()
            long r5 = r2.getLongPressTimeoutMillis()
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2 r2 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            r2.<init>(r12, r11, r4)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            r0.L$0 = r10     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            r0.L$1 = r11     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            r0.label = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            java.lang.Object r9 = r9.withTimeout(r5, r2, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L9d
            if (r9 != r1) goto La7
            return r1
        L9d:
            r9 = r11
        L9e:
            T r9 = r9.element
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            if (r9 != 0) goto La6
            r4 = r10
            goto La7
        La6:
            r4 = r9
        La7:
            return r4
    }

    /* renamed from: awaitPointerSlopOrCancellation-pn7EDYM  reason: not valid java name */
    private static final java.lang.Object m415awaitPointerSlopOrCancellationpn7EDYM(androidx.compose.ui.input.pointer.AwaitPointerEventScope r15, long r16, int r18, androidx.compose.foundation.gestures.Orientation r19, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r21) {
            r0 = r15
            r1 = r16
            r3 = r21
            androidx.compose.ui.input.pointer.PointerEvent r4 = r15.getCurrentEvent()
            boolean r4 = m408access$isPointerUpDmW0f2w(r4, r1)
            r5 = 0
            if (r4 == 0) goto L11
            return r5
        L11:
            androidx.compose.ui.platform.ViewConfiguration r4 = r15.getViewConfiguration()
            r6 = r18
            float r4 = m425pointerSlopE8SPZFQ(r4, r6)
            kotlin.jvm.internal.Ref$LongRef r6 = new kotlin.jvm.internal.Ref$LongRef
            r6.<init>()
            r6.element = r1
            androidx.compose.foundation.gestures.TouchSlopDetector r1 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r2 = r19
            r1.<init>(r2)
        L29:
            r2 = 0
            kotlin.jvm.internal.InlineMarker.mark(r2)
            r7 = 1
            java.lang.Object r8 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r15, r5, r3, r7, r5)
            kotlin.jvm.internal.InlineMarker.mark(r7)
            androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
            java.util.List r9 = r8.getChanges()
            int r10 = r9.size()
            r11 = r2
        L40:
            if (r11 >= r10) goto L67
            java.lang.Object r12 = r9.get(r11)
            r13 = r12
            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
            long r13 = r13.m5044getIdJ3iCeTQ()
            long r2 = r6.element
            boolean r2 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r13, r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L61
            goto L68
        L61:
            int r11 = r11 + 1
            r3 = r21
            r2 = 0
            goto L40
        L67:
            r12 = r5
        L68:
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            if (r12 == 0) goto Le1
            boolean r2 = r12.isConsumed()
            if (r2 == 0) goto L73
            return r5
        L73:
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r12)
            if (r2 == 0) goto Laf
            java.util.List r2 = r8.getChanges()
            int r3 = r2.size()
            r7 = 0
        L82:
            if (r7 >= r3) goto La0
            java.lang.Object r8 = r2.get(r7)
            r9 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            boolean r9 = r9.getPressed()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r10 = r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L9d
            goto La1
        L9d:
            int r7 = r7 + 1
            goto L82
        La0:
            r8 = r5
        La1:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto La6
            return r5
        La6:
            long r2 = r8.m5044getIdJ3iCeTQ()
            r6.element = r2
            r3 = r20
            goto Lc4
        Laf:
            androidx.compose.ui.geometry.Offset r2 = r1.m504addPointerInputChangeGcwITfU(r12, r4)
            if (r2 == 0) goto Lc7
            r3 = r20
            r3.invoke(r12, r2)
            boolean r2 = r12.isConsumed()
            if (r2 == 0) goto Lc1
            return r12
        Lc1:
            r1.reset()
        Lc4:
            r8 = r21
            goto Lde
        Lc7:
            r3 = r20
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r8 = 0
            kotlin.jvm.internal.InlineMarker.mark(r8)
            r8 = r21
            r15.awaitPointerEvent(r2, r8)
            kotlin.jvm.internal.InlineMarker.mark(r7)
            boolean r2 = r12.isConsumed()
            if (r2 == 0) goto Lde
            return r5
        Lde:
            r3 = r8
            goto L29
        Le1:
            return r5
    }

    /* renamed from: awaitTouchSlopOrCancellation-jO51t88  reason: not valid java name */
    public static final java.lang.Object m416awaitTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, long r19, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r22) {
            r0 = r19
            r2 = r22
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitTouchSlopOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitTouchSlopOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L74
            if (r5 == r7) goto L55
            if (r5 != r6) goto L4d
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$4
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            java.lang.Object r5 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r5 = (androidx.compose.foundation.gestures.TouchSlopDetector) r5
            java.lang.Object r9 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref.LongRef) r9
            java.lang.Object r10 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r5
            r5 = r3
            r3 = r0
            r0 = r10
            goto L160
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r1 = (androidx.compose.foundation.gestures.TouchSlopDetector) r1
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            java.lang.Object r9 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r3.L$0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.ResultKt.throwOnFailure(r2)
            r17 = r5
            r5 = r0
            r0 = r9
            r9 = r3
            r3 = r1
            r1 = r10
            r10 = r17
            goto Lc2
        L74:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerType$Companion r2 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r2 = r2.m5125getTouchT8wyACA()
            androidx.compose.ui.input.pointer.PointerEvent r5 = r18.getCurrentEvent()
            boolean r5 = m408access$isPointerUpDmW0f2w(r5, r0)
            if (r5 == 0) goto L89
            goto L167
        L89:
            androidx.compose.ui.platform.ViewConfiguration r5 = r18.getViewConfiguration()
            float r2 = m425pointerSlopE8SPZFQ(r5, r2)
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r0
            androidx.compose.foundation.gestures.TouchSlopDetector r0 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r0.<init>(r8)
            r1 = r21
            r9 = r5
            r5 = r3
            r3 = r2
            r2 = r0
            r0 = r18
        La5:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r9
            r5.L$3 = r2
            r5.L$4 = r8
            r5.F$0 = r3
            r5.label = r7
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r8, r5, r7, r8)
            if (r10 != r4) goto Lba
            return r4
        Lba:
            r17 = r3
            r3 = r2
            r2 = r10
            r10 = r9
            r9 = r5
            r5 = r17
        Lc2:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r11 = r2.getChanges()
            int r12 = r11.size()
            r14 = 0
        Lcd:
            if (r14 >= r12) goto Leb
            java.lang.Object r15 = r11.get(r14)
            r16 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r16 = (androidx.compose.ui.input.pointer.PointerInputChange) r16
            long r7 = r16.m5044getIdJ3iCeTQ()
            r16 = r14
            long r13 = r10.element
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r13)
            if (r7 == 0) goto Le6
            goto Lec
        Le6:
            int r14 = r16 + 1
            r7 = 1
            r8 = 0
            goto Lcd
        Leb:
            r15 = 0
        Lec:
            r7 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto Lf3
            goto L166
        Lf3:
            boolean r8 = r7.isConsumed()
            if (r8 == 0) goto Lfb
            goto L166
        Lfb:
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r8 == 0) goto L12a
            java.util.List r2 = r2.getChanges()
            int r7 = r2.size()
            r13 = 0
        L10a:
            if (r13 >= r7) goto L11d
            java.lang.Object r8 = r2.get(r13)
            r11 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.getPressed()
            if (r11 == 0) goto L11a
            goto L11e
        L11a:
            int r13 = r13 + 1
            goto L10a
        L11d:
            r8 = 0
        L11e:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L123
            goto L166
        L123:
            long r7 = r8.m5044getIdJ3iCeTQ()
            r10.element = r7
            goto L13e
        L12a:
            androidx.compose.ui.geometry.Offset r2 = r3.m504addPointerInputChangeGcwITfU(r7, r5)
            if (r2 == 0) goto L143
            r1.invoke(r7, r2)
            boolean r2 = r7.isConsumed()
            if (r2 == 0) goto L13b
            r8 = r7
            goto L167
        L13b:
            r3.reset()
        L13e:
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            goto L169
        L143:
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r9.L$0 = r1
            r9.L$1 = r0
            r9.L$2 = r10
            r9.L$3 = r3
            r9.L$4 = r7
            r9.F$0 = r5
            r9.label = r6
            java.lang.Object r2 = r0.awaitPointerEvent(r2, r9)
            if (r2 != r4) goto L15a
            return r4
        L15a:
            r11 = r1
            r2 = r3
            r3 = r5
            r1 = r7
            r5 = r9
            r9 = r10
        L160:
            boolean r1 = r1.isConsumed()
            if (r1 == 0) goto L168
        L166:
            r8 = 0
        L167:
            return r8
        L168:
            r1 = r11
        L169:
            r7 = 1
            r8 = 0
            goto La5
    }

    /* renamed from: awaitVerticalDragOrCancellation-rnUCldI  reason: not valid java name */
    public static final java.lang.Object m417awaitVerticalDragOrCancellationrnUCldI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r17, long r18, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r20) {
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalDragOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalDragOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalDragOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalDragOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalDragOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L44
            if (r5 != r6) goto L3c
            java.lang.Object r0 = r3.L$1
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            java.lang.Object r1 = r3.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto L6d
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L44:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerEvent r2 = r17.getCurrentEvent()
            boolean r2 = m424isPointerUpDmW0f2w(r2, r0)
            if (r2 == 0) goto L52
            return r7
        L52:
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            r2.element = r0
            r0 = r17
        L5b:
            r3.L$0 = r0
            r3.L$1 = r2
            r3.label = r6
            java.lang.Object r1 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r7, r3, r6, r7)
            if (r1 != r4) goto L68
            return r4
        L68:
            r16 = r2
            r2 = r1
            r1 = r16
        L6d:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r5 = r2.getChanges()
            int r8 = r5.size()
            r9 = 0
            r10 = r9
        L79:
            if (r10 >= r8) goto L92
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            long r12 = r12.m5044getIdJ3iCeTQ()
            long r14 = r1.element
            boolean r12 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r12, r14)
            if (r12 == 0) goto L8f
            goto L93
        L8f:
            int r10 = r10 + 1
            goto L79
        L92:
            r11 = r7
        L93:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            if (r11 != 0) goto L99
            r11 = r7
            goto Ld7
        L99:
            boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r11)
            if (r5 == 0) goto Lc7
            java.util.List r2 = r2.getChanges()
            int r5 = r2.size()
        La7:
            if (r9 >= r5) goto Lba
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r10 = r10.getPressed()
            if (r10 == 0) goto Lb7
            goto Lbb
        Lb7:
            int r9 = r9 + 1
            goto La7
        Lba:
            r8 = r7
        Lbb:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto Lc0
            goto Ld7
        Lc0:
            long r8 = r8.m5044getIdJ3iCeTQ()
            r1.element = r8
            goto Le1
        Lc7:
            long r12 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r11)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r12)
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto Ld5
            r9 = r6
        Ld5:
            if (r9 != 0) goto Le1
        Ld7:
            if (r11 == 0) goto Le0
            boolean r0 = r11.isConsumed()
            if (r0 != 0) goto Le0
            r7 = r11
        Le0:
            return r7
        Le1:
            r2 = r1
            goto L5b
    }

    /* renamed from: awaitVerticalPointerSlopOrCancellation-gDDlDlE  reason: not valid java name */
    public static final java.lang.Object m418awaitVerticalPointerSlopOrCancellationgDDlDlE(androidx.compose.ui.input.pointer.AwaitPointerEventScope r19, long r20, int r22, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r23, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r24) {
            r0 = r20
            r2 = r24
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L76
            if (r5 == r7) goto L54
            if (r5 != r6) goto L4c
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$4
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            java.lang.Object r5 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r5 = (androidx.compose.foundation.gestures.TouchSlopDetector) r5
            java.lang.Object r9 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref.LongRef) r9
            java.lang.Object r10 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r5
            r5 = r0
            r0 = r10
            goto L169
        L4c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L54:
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r1 = (androidx.compose.foundation.gestures.TouchSlopDetector) r1
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            java.lang.Object r9 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r3.L$0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.ResultKt.throwOnFailure(r2)
            r17 = r9
            r9 = r0
            r0 = r17
            r18 = r3
            r3 = r1
            r1 = r10
            r10 = r5
            r5 = r18
            goto Lbf
        L76:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.ui.input.pointer.PointerEvent r5 = r19.getCurrentEvent()
            boolean r5 = m408access$isPointerUpDmW0f2w(r5, r0)
            if (r5 == 0) goto L87
            goto L170
        L87:
            androidx.compose.ui.platform.ViewConfiguration r5 = r19.getViewConfiguration()
            r9 = r22
            float r5 = m425pointerSlopE8SPZFQ(r5, r9)
            kotlin.jvm.internal.Ref$LongRef r9 = new kotlin.jvm.internal.Ref$LongRef
            r9.<init>()
            r9.element = r0
            androidx.compose.foundation.gestures.TouchSlopDetector r0 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r0.<init>(r2)
            r1 = r23
            r2 = r0
            r0 = r19
        La2:
            r3.L$0 = r1
            r3.L$1 = r0
            r3.L$2 = r9
            r3.L$3 = r2
            r3.L$4 = r8
            r3.F$0 = r5
            r3.label = r7
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r8, r3, r7, r8)
            if (r10 != r4) goto Lb7
            return r4
        Lb7:
            r17 = r3
            r3 = r2
            r2 = r10
            r10 = r9
            r9 = r5
            r5 = r17
        Lbf:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r11 = r2.getChanges()
            int r12 = r11.size()
            r14 = 0
        Lca:
            if (r14 >= r12) goto Le8
            java.lang.Object r15 = r11.get(r14)
            r16 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r16 = (androidx.compose.ui.input.pointer.PointerInputChange) r16
            long r7 = r16.m5044getIdJ3iCeTQ()
            r16 = r14
            long r13 = r10.element
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r13)
            if (r7 == 0) goto Le3
            goto Le9
        Le3:
            int r14 = r16 + 1
            r7 = 1
            r8 = 0
            goto Lca
        Le8:
            r15 = 0
        Le9:
            r7 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto Lf0
            goto L16f
        Lf0:
            boolean r8 = r7.isConsumed()
            if (r8 == 0) goto Lf8
            goto L16f
        Lf8:
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r8 == 0) goto L127
            java.util.List r2 = r2.getChanges()
            int r7 = r2.size()
            r13 = 0
        L107:
            if (r13 >= r7) goto L11a
            java.lang.Object r8 = r2.get(r13)
            r11 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.getPressed()
            if (r11 == 0) goto L117
            goto L11b
        L117:
            int r13 = r13 + 1
            goto L107
        L11a:
            r8 = 0
        L11b:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L120
            goto L16f
        L120:
            long r7 = r8.m5044getIdJ3iCeTQ()
            r10.element = r7
            goto L147
        L127:
            androidx.compose.ui.geometry.Offset r2 = r3.m504addPointerInputChangeGcwITfU(r7, r9)
            if (r2 == 0) goto L14c
            long r11 = r2.m3609unboximpl()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r1.invoke(r7, r2)
            boolean r2 = r7.isConsumed()
            if (r2 == 0) goto L144
            r8 = r7
            goto L170
        L144:
            r3.reset()
        L147:
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            goto L172
        L14c:
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r10
            r5.L$3 = r3
            r5.L$4 = r7
            r5.F$0 = r9
            r5.label = r6
            java.lang.Object r2 = r0.awaitPointerEvent(r2, r5)
            if (r2 != r4) goto L163
            return r4
        L163:
            r11 = r1
            r2 = r3
            r3 = r5
            r1 = r7
            r5 = r9
            r9 = r10
        L169:
            boolean r1 = r1.isConsumed()
            if (r1 == 0) goto L171
        L16f:
            r8 = 0
        L170:
            return r8
        L171:
            r1 = r11
        L172:
            r7 = 1
            r8 = 0
            goto La2
    }

    /* renamed from: awaitVerticalTouchSlopOrCancellation-jO51t88  reason: not valid java name */
    public static final java.lang.Object m419awaitVerticalTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, long r19, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r22) {
            r0 = r19
            r2 = r22
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L74
            if (r5 == r7) goto L55
            if (r5 != r6) goto L4d
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$4
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            java.lang.Object r5 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r5 = (androidx.compose.foundation.gestures.TouchSlopDetector) r5
            java.lang.Object r9 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref.LongRef) r9
            java.lang.Object r10 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r5
            r5 = r3
            r3 = r0
            r0 = r10
            goto L16d
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            float r0 = r3.F$0
            java.lang.Object r1 = r3.L$3
            androidx.compose.foundation.gestures.TouchSlopDetector r1 = (androidx.compose.foundation.gestures.TouchSlopDetector) r1
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            java.lang.Object r9 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r3.L$0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.ResultKt.throwOnFailure(r2)
            r17 = r5
            r5 = r0
            r0 = r9
            r9 = r3
            r3 = r1
            r1 = r10
            r10 = r17
            goto Lc3
        L74:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerType$Companion r2 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r2 = r2.m5125getTouchT8wyACA()
            androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.ui.input.pointer.PointerEvent r9 = r18.getCurrentEvent()
            boolean r9 = m408access$isPointerUpDmW0f2w(r9, r0)
            if (r9 == 0) goto L8b
            goto L174
        L8b:
            androidx.compose.ui.platform.ViewConfiguration r9 = r18.getViewConfiguration()
            float r2 = m425pointerSlopE8SPZFQ(r9, r2)
            kotlin.jvm.internal.Ref$LongRef r9 = new kotlin.jvm.internal.Ref$LongRef
            r9.<init>()
            r9.element = r0
            androidx.compose.foundation.gestures.TouchSlopDetector r0 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r0.<init>(r5)
            r1 = r21
            r5 = r3
            r3 = r2
            r2 = r0
            r0 = r18
        La6:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r9
            r5.L$3 = r2
            r5.L$4 = r8
            r5.F$0 = r3
            r5.label = r7
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r8, r5, r7, r8)
            if (r10 != r4) goto Lbb
            return r4
        Lbb:
            r17 = r3
            r3 = r2
            r2 = r10
            r10 = r9
            r9 = r5
            r5 = r17
        Lc3:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r11 = r2.getChanges()
            int r12 = r11.size()
            r14 = 0
        Lce:
            if (r14 >= r12) goto Lec
            java.lang.Object r15 = r11.get(r14)
            r16 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r16 = (androidx.compose.ui.input.pointer.PointerInputChange) r16
            long r7 = r16.m5044getIdJ3iCeTQ()
            r16 = r14
            long r13 = r10.element
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r13)
            if (r7 == 0) goto Le7
            goto Led
        Le7:
            int r14 = r16 + 1
            r7 = 1
            r8 = 0
            goto Lce
        Lec:
            r15 = 0
        Led:
            r7 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto Lf4
            goto L173
        Lf4:
            boolean r8 = r7.isConsumed()
            if (r8 == 0) goto Lfc
            goto L173
        Lfc:
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r8 == 0) goto L12b
            java.util.List r2 = r2.getChanges()
            int r7 = r2.size()
            r13 = 0
        L10b:
            if (r13 >= r7) goto L11e
            java.lang.Object r8 = r2.get(r13)
            r11 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.getPressed()
            if (r11 == 0) goto L11b
            goto L11f
        L11b:
            int r13 = r13 + 1
            goto L10b
        L11e:
            r8 = 0
        L11f:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L124
            goto L173
        L124:
            long r7 = r8.m5044getIdJ3iCeTQ()
            r10.element = r7
            goto L14b
        L12b:
            androidx.compose.ui.geometry.Offset r2 = r3.m504addPointerInputChangeGcwITfU(r7, r5)
            if (r2 == 0) goto L150
            long r11 = r2.m3609unboximpl()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r1.invoke(r7, r2)
            boolean r2 = r7.isConsumed()
            if (r2 == 0) goto L148
            r8 = r7
            goto L174
        L148:
            r3.reset()
        L14b:
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            goto L176
        L150:
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r9.L$0 = r1
            r9.L$1 = r0
            r9.L$2 = r10
            r9.L$3 = r3
            r9.L$4 = r7
            r9.F$0 = r5
            r9.label = r6
            java.lang.Object r2 = r0.awaitPointerEvent(r2, r9)
            if (r2 != r4) goto L167
            return r4
        L167:
            r11 = r1
            r2 = r3
            r3 = r5
            r1 = r7
            r5 = r9
            r9 = r10
        L16d:
            boolean r1 = r1.isConsumed()
            if (r1 == 0) goto L175
        L173:
            r8 = 0
        L174:
            return r8
        L175:
            r1 = r11
        L176:
            r7 = 1
            r8 = 0
            goto La6
    }

    public static final java.lang.Object detectDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5
            r0.<init>(r10)
            r2 = r0
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$6 r10 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$6
            r10.<init>(r11)
            r3 = r10
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$7 r10 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$7.INSTANCE
            r5 = r10
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r6 = 0
            r1 = r9
            r4 = r12
            r7 = r13
            r8 = r14
            java.lang.Object r9 = detectDragGestures(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L25
            return r9
        L25:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    public static final java.lang.Object detectDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r10, kotlin.jvm.functions.Function3<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, kotlin.jvm.functions.Function0<java.lang.Boolean> r14, androidx.compose.foundation.gestures.Orientation r15, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9 r9 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9
            r8 = 0
            r0 = r9
            r1 = r14
            r3 = r15
            r4 = r11
            r5 = r16
            r6 = r13
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r0 = r10
            r1 = r17
            java.lang.Object r0 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r10, r9, r1)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L23
            return r0
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static /* synthetic */ java.lang.Object detectDragGestures$default(androidx.compose.ui.input.pointer.PointerInputScope r6, kotlin.jvm.functions.Function1 r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function2 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$2 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$2.INSTANCE
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
        L8:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto L12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$3 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$3.INSTANCE
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
        L12:
            r2 = r8
            r7 = r12 & 4
            if (r7 == 0) goto L1c
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$4 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$4.INSTANCE
            r9 = r7
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
        L1c:
            r3 = r9
            r0 = r6
            r4 = r10
            r5 = r11
            java.lang.Object r6 = detectDragGestures(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final java.lang.Object detectDragGesturesAfterLongPress(androidx.compose.ui.input.pointer.PointerInputScope r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 r6 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r7 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r7, r6, r12)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L18
            return r7
        L18:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public static /* synthetic */ java.lang.Object detectDragGesturesAfterLongPress$default(androidx.compose.ui.input.pointer.PointerInputScope r6, kotlin.jvm.functions.Function1 r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function2 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$2 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$2.INSTANCE
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
        L8:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto L12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$3 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$3.INSTANCE
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
        L12:
            r2 = r8
            r7 = r12 & 4
            if (r7 == 0) goto L1c
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$4 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$4.INSTANCE
            r9 = r7
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
        L1c:
            r3 = r9
            r0 = r6
            r4 = r10
            r5 = r11
            java.lang.Object r6 = detectDragGesturesAfterLongPress(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final java.lang.Object detectHorizontalDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5 r6 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r11
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r7 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r7, r6, r12)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L18
            return r7
        L18:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public static /* synthetic */ java.lang.Object detectHorizontalDragGestures$default(androidx.compose.ui.input.pointer.PointerInputScope r6, kotlin.jvm.functions.Function1 r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function2 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$2 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$2.INSTANCE
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
        L8:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto L12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$3 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$3.INSTANCE
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
        L12:
            r2 = r8
            r7 = r12 & 4
            if (r7 == 0) goto L1c
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$4 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$4.INSTANCE
            r9 = r7
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
        L1c:
            r3 = r9
            r0 = r6
            r4 = r10
            r5 = r11
            java.lang.Object r6 = detectHorizontalDragGestures(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final java.lang.Object detectVerticalDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5 r6 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r11
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r7 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r7, r6, r12)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L18
            return r7
        L18:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public static /* synthetic */ java.lang.Object detectVerticalDragGestures$default(androidx.compose.ui.input.pointer.PointerInputScope r6, kotlin.jvm.functions.Function1 r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function2 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$2 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$2.INSTANCE
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
        L8:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto L12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$3 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$3.INSTANCE
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
        L12:
            r2 = r8
            r7 = r12 & 4
            if (r7 == 0) goto L1c
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$4 r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$4.INSTANCE
            r9 = r7
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
        L1c:
            r3 = r9
            r0 = r6
            r4 = r10
            r5 = r11
            java.lang.Object r6 = detectVerticalDragGestures(r0, r1, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: drag-VnAYq1g  reason: not valid java name */
    public static final java.lang.Object m420dragVnAYq1g(androidx.compose.ui.input.pointer.AwaitPointerEventScope r19, long r20, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r22, androidx.compose.foundation.gestures.Orientation r23, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r24, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r25) {
            r0 = r25
            boolean r1 = r0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$2
            if (r1 == 0) goto L16
            r1 = r0
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$2 r1 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$2) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$2 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$2
            r1.<init>(r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L58
            if (r3 != r4) goto L50
            java.lang.Object r3 = r1.L$5
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref.LongRef) r3
            java.lang.Object r6 = r1.L$4
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r6 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r6
            java.lang.Object r7 = r1.L$3
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r8 = r1.L$2
            androidx.compose.foundation.gestures.Orientation r8 = (androidx.compose.foundation.gestures.Orientation) r8
            java.lang.Object r9 = r1.L$1
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r10 = r1.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            kotlin.ResultKt.throwOnFailure(r0)
            r17 = r9
            r9 = r1
            r1 = r17
            r18 = r7
            r7 = r3
            r3 = r8
            r8 = r18
            goto L94
        L50:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L58:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.compose.ui.input.pointer.PointerEvent r0 = r19.getCurrentEvent()
            r6 = r20
            boolean r0 = m408access$isPointerUpDmW0f2w(r0, r6)
            if (r0 == 0) goto L68
            return r5
        L68:
            r0 = r19
            r3 = r23
            r8 = r24
            r9 = r1
            r1 = r22
        L71:
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            r10.element = r6
            r6 = r0
        L79:
            r9.L$0 = r0
            r9.L$1 = r1
            r9.L$2 = r3
            r9.L$3 = r8
            r9.L$4 = r6
            r9.L$5 = r10
            r9.label = r4
            java.lang.Object r7 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r6, r5, r9, r4, r5)
            if (r7 != r2) goto L8e
            return r2
        L8e:
            r17 = r10
            r10 = r0
            r0 = r7
            r7 = r17
        L94:
            androidx.compose.ui.input.pointer.PointerEvent r0 = (androidx.compose.ui.input.pointer.PointerEvent) r0
            java.util.List r11 = r0.getChanges()
            int r12 = r11.size()
            r14 = 0
        L9f:
            if (r14 >= r12) goto Lbd
            java.lang.Object r15 = r11.get(r14)
            r16 = r15
            androidx.compose.ui.input.pointer.PointerInputChange r16 = (androidx.compose.ui.input.pointer.PointerInputChange) r16
            long r4 = r16.m5044getIdJ3iCeTQ()
            r16 = r14
            long r13 = r7.element
            boolean r4 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r4, r13)
            if (r4 == 0) goto Lb8
            goto Lbe
        Lb8:
            int r14 = r16 + 1
            r4 = 1
            r5 = 0
            goto L9f
        Lbd:
            r15 = 0
        Lbe:
            androidx.compose.ui.input.pointer.PointerInputChange r15 = (androidx.compose.ui.input.pointer.PointerInputChange) r15
            if (r15 != 0) goto Lc4
            r15 = 0
            goto L116
        Lc4:
            boolean r4 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r15)
            if (r4 == 0) goto Lf4
            java.util.List r0 = r0.getChanges()
            int r4 = r0.size()
            r13 = 0
        Ld3:
            if (r13 >= r4) goto Le6
            java.lang.Object r5 = r0.get(r13)
            r11 = r5
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            boolean r11 = r11.getPressed()
            if (r11 == 0) goto Le3
            goto Le7
        Le3:
            int r13 = r13 + 1
            goto Ld3
        Le6:
            r5 = 0
        Le7:
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            if (r5 != 0) goto Lec
            goto L116
        Lec:
            long r4 = r5.m5044getIdJ3iCeTQ()
            r7.element = r4
        Lf2:
            r0 = 0
            goto L13b
        Lf4:
            long r4 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r15)
            if (r3 != 0) goto Lff
            float r0 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r4)
            goto L10c
        Lff:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r3 != r0) goto L108
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            goto L10c
        L108:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
        L10c:
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L113
            r13 = 1
            goto L114
        L113:
            r13 = 0
        L114:
            if (r13 != 0) goto Lf2
        L116:
            if (r15 != 0) goto L11a
            r0 = 0
            return r0
        L11a:
            r0 = 0
            java.lang.Object r4 = r8.invoke(r15)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L128
            return r0
        L128:
            boolean r4 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r15)
            if (r4 == 0) goto L12f
            return r15
        L12f:
            r1.invoke(r15)
            long r6 = r15.m5044getIdJ3iCeTQ()
            r5 = r0
            r0 = r10
            r4 = 1
            goto L71
        L13b:
            r5 = r0
            r0 = r10
            r4 = 1
            r10 = r7
            goto L79
    }

    /* renamed from: drag-VnAYq1g$$forInline  reason: not valid java name */
    private static final java.lang.Object m421dragVnAYq1g$$forInline(androidx.compose.ui.input.pointer.AwaitPointerEventScope r16, long r17, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r19, androidx.compose.foundation.gestures.Orientation r20, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r21, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r22) {
            r0 = r20
            androidx.compose.ui.input.pointer.PointerEvent r1 = r16.getCurrentEvent()
            r2 = r17
            boolean r1 = m408access$isPointerUpDmW0f2w(r1, r2)
            r4 = 0
            if (r1 == 0) goto L10
            return r4
        L10:
            kotlin.jvm.internal.Ref$LongRef r1 = new kotlin.jvm.internal.Ref$LongRef
            r1.<init>()
            r1.element = r2
        L17:
            r2 = 0
            kotlin.jvm.internal.InlineMarker.mark(r2)
            r3 = 1
            r5 = r16
            r6 = r22
            java.lang.Object r7 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r5, r4, r6, r3, r4)
            kotlin.jvm.internal.InlineMarker.mark(r3)
            androidx.compose.ui.input.pointer.PointerEvent r7 = (androidx.compose.ui.input.pointer.PointerEvent) r7
            java.util.List r8 = r7.getChanges()
            int r9 = r8.size()
            r10 = r2
        L32:
            if (r10 >= r9) goto L56
            java.lang.Object r11 = r8.get(r10)
            r12 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            long r12 = r12.m5044getIdJ3iCeTQ()
            long r14 = r1.element
            boolean r12 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r12, r14)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            r13 = r12
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L53
            goto L57
        L53:
            int r10 = r10 + 1
            goto L32
        L56:
            r11 = r4
        L57:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            if (r11 == 0) goto Lc4
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r11)
            if (r8 == 0) goto L94
            java.util.List r3 = r7.getChanges()
            int r7 = r3.size()
        L69:
            if (r2 >= r7) goto L87
            java.lang.Object r8 = r3.get(r2)
            r9 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            boolean r9 = r9.getPressed()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r10 = r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L84
            goto L88
        L84:
            int r2 = r2 + 1
            goto L69
        L87:
            r8 = r4
        L88:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L8d
            goto Lc5
        L8d:
            long r2 = r8.m5044getIdJ3iCeTQ()
            r1.element = r2
            goto L17
        L94:
            r7 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            long r7 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r11)
            if (r0 != 0) goto La2
            float r7 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r7)
            goto Laf
        La2:
            androidx.compose.foundation.gestures.Orientation r9 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r9) goto Lab
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            goto Laf
        Lab:
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
        Laf:
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto Lb5
            r2 = r3
        Lb5:
            r2 = r2 ^ r3
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L17
            goto Lc5
        Lc4:
            r11 = r4
        Lc5:
            r1 = r11
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            if (r11 == 0) goto Lec
            r1 = r21
            java.lang.Object r2 = r1.invoke(r11)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Ld9
            return r4
        Ld9:
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r11)
            if (r2 == 0) goto Le0
            return r11
        Le0:
            r2 = r19
            r2.invoke(r11)
            long r7 = r11.m5044getIdJ3iCeTQ()
            r2 = r7
            goto L10
        Lec:
            return r4
    }

    /* renamed from: drag-jO51t88  reason: not valid java name */
    public static final java.lang.Object m422dragjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r4, long r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r7 = r4
            r4 = r5
            goto L4c
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
        L3f:
            r0.L$0 = r4
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = m409awaitDragOrCancellationrnUCldI(r4, r5, r0)
            if (r8 != r1) goto L4c
            return r1
        L4c:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L56
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        L56:
            boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r8)
            if (r5 == 0) goto L61
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        L61:
            r7.invoke(r8)
            long r5 = r8.m5044getIdJ3iCeTQ()
            goto L3f
    }

    /* renamed from: horizontalDrag-jO51t88  reason: not valid java name */
    public static final java.lang.Object m423horizontalDragjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, long r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) {
            r0 = r22
            boolean r1 = r0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1
            if (r1 == 0) goto L16
            r1 = r0
            androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1 r1 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1
            r1.<init>(r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L4e
            if (r3 != r5) goto L46
            java.lang.Object r3 = r1.L$4
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref.LongRef) r3
            java.lang.Object r7 = r1.L$3
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            java.lang.Object r8 = r1.L$2
            androidx.compose.foundation.gestures.Orientation r8 = (androidx.compose.foundation.gestures.Orientation) r8
            java.lang.Object r9 = r1.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r1.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.throwOnFailure(r0)
            r16 = r10
            r10 = r1
            r1 = r16
            goto L8a
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
            androidx.compose.ui.input.pointer.PointerEvent r3 = r18.getCurrentEvent()
            r7 = r19
            boolean r3 = m408access$isPointerUpDmW0f2w(r3, r7)
            if (r3 == 0) goto L61
            goto L120
        L61:
            r3 = r0
            r9 = r1
            r0 = r18
            r1 = r21
        L67:
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            r10.element = r7
            r7 = r0
            r8 = r3
            r3 = r10
        L71:
            r9.L$0 = r1
            r9.L$1 = r0
            r9.L$2 = r8
            r9.L$3 = r7
            r9.L$4 = r3
            r9.label = r5
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r7, r6, r9, r5, r6)
            if (r10 != r2) goto L84
            return r2
        L84:
            r16 = r9
            r9 = r0
            r0 = r10
            r10 = r16
        L8a:
            androidx.compose.ui.input.pointer.PointerEvent r0 = (androidx.compose.ui.input.pointer.PointerEvent) r0
            java.util.List r11 = r0.getChanges()
            int r12 = r11.size()
            r13 = 0
        L95:
            if (r13 >= r12) goto Lb4
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r15 = (androidx.compose.ui.input.pointer.PointerInputChange) r15
            long r4 = r15.m5044getIdJ3iCeTQ()
            r18 = r7
            long r6 = r3.element
            boolean r4 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r4, r6)
            if (r4 == 0) goto Lad
            goto Lb7
        Lad:
            int r13 = r13 + 1
            r5 = 1
            r6 = 0
            r7 = r18
            goto L95
        Lb4:
            r18 = r7
            r14 = 0
        Lb7:
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            if (r14 != 0) goto Lbd
            r14 = 0
            goto L10e
        Lbd:
            boolean r4 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r4 == 0) goto Lec
            java.util.List r0 = r0.getChanges()
            int r4 = r0.size()
            r5 = 0
        Lcc:
            if (r5 >= r4) goto Ldf
            java.lang.Object r6 = r0.get(r5)
            r7 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            boolean r7 = r7.getPressed()
            if (r7 == 0) goto Ldc
            goto Le0
        Ldc:
            int r5 = r5 + 1
            goto Lcc
        Ldf:
            r6 = 0
        Le0:
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            if (r6 != 0) goto Le5
            goto L10e
        Le5:
            long r4 = r6.m5044getIdJ3iCeTQ()
            r3.element = r4
            goto L13c
        Lec:
            long r4 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r14)
            if (r8 != 0) goto Lf7
            float r0 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r4)
            goto L104
        Lf7:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r8 != r0) goto L100
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            goto L104
        L100:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
        L104:
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L10b
            r0 = 1
            goto L10c
        L10b:
            r0 = 0
        L10c:
            if (r0 != 0) goto L13c
        L10e:
            if (r14 != 0) goto L112
        L110:
            r6 = 0
            goto L120
        L112:
            boolean r0 = r14.isConsumed()
            if (r0 == 0) goto L119
            goto L110
        L119:
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r0 == 0) goto L12a
            r6 = r14
        L120:
            if (r6 == 0) goto L124
            r4 = 1
            goto L125
        L124:
            r4 = 0
        L125:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r0
        L12a:
            r1.invoke(r14)
            long r3 = r14.m5044getIdJ3iCeTQ()
            r0 = r9
            r9 = r10
            r5 = 1
            r6 = 0
            r16 = r3
            r3 = r8
            r7 = r16
            goto L67
        L13c:
            r7 = r18
            r0 = r9
            r9 = r10
            r5 = 1
            r6 = 0
            goto L71
    }

    /* renamed from: isPointerUp-DmW0f2w  reason: not valid java name */
    private static final boolean m424isPointerUpDmW0f2w(androidx.compose.ui.input.pointer.PointerEvent r6, long r7) {
            java.util.List r6 = r6.getChanges()
            int r0 = r6.size()
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L21
            java.lang.Object r3 = r6.get(r2)
            r4 = r3
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            long r4 = r4.m5044getIdJ3iCeTQ()
            boolean r4 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r4, r7)
            if (r4 == 0) goto L1e
            goto L22
        L1e:
            int r2 = r2 + 1
            goto La
        L21:
            r3 = 0
        L22:
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            r6 = 1
            if (r3 == 0) goto L2e
            boolean r7 = r3.getPressed()
            if (r7 != r6) goto L2e
            r1 = r6
        L2e:
            r6 = r6 ^ r1
            return r6
    }

    /* renamed from: pointerSlop-E8SPZFQ  reason: not valid java name */
    public static final float m425pointerSlopE8SPZFQ(androidx.compose.ui.platform.ViewConfiguration r1, int r2) {
            androidx.compose.ui.input.pointer.PointerType$Companion r0 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r0 = r0.m5123getMouseT8wyACA()
            boolean r2 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r2, r0)
            if (r2 == 0) goto L14
            float r1 = r1.getTouchSlop()
            float r2 = androidx.compose.foundation.gestures.DragGestureDetectorKt.mouseToTouchSlopRatio
            float r1 = r1 * r2
            goto L18
        L14:
            float r1 = r1.getTouchSlop()
        L18:
            return r1
    }

    /* renamed from: verticalDrag-jO51t88  reason: not valid java name */
    public static final java.lang.Object m426verticalDragjO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, long r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) {
            r0 = r22
            boolean r1 = r0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1
            if (r1 == 0) goto L16
            r1 = r0
            androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1 r1 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1
            r1.<init>(r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L4e
            if (r3 != r5) goto L46
            java.lang.Object r3 = r1.L$4
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref.LongRef) r3
            java.lang.Object r7 = r1.L$3
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
            java.lang.Object r8 = r1.L$2
            androidx.compose.foundation.gestures.Orientation r8 = (androidx.compose.foundation.gestures.Orientation) r8
            java.lang.Object r9 = r1.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            java.lang.Object r10 = r1.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.throwOnFailure(r0)
            r16 = r10
            r10 = r1
            r1 = r16
            goto L8a
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.ui.input.pointer.PointerEvent r3 = r18.getCurrentEvent()
            r7 = r19
            boolean r3 = m408access$isPointerUpDmW0f2w(r3, r7)
            if (r3 == 0) goto L61
            goto L120
        L61:
            r3 = r0
            r9 = r1
            r0 = r18
            r1 = r21
        L67:
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            r10.element = r7
            r7 = r0
            r8 = r3
            r3 = r10
        L71:
            r9.L$0 = r1
            r9.L$1 = r0
            r9.L$2 = r8
            r9.L$3 = r7
            r9.L$4 = r3
            r9.label = r5
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r7, r6, r9, r5, r6)
            if (r10 != r2) goto L84
            return r2
        L84:
            r16 = r9
            r9 = r0
            r0 = r10
            r10 = r16
        L8a:
            androidx.compose.ui.input.pointer.PointerEvent r0 = (androidx.compose.ui.input.pointer.PointerEvent) r0
            java.util.List r11 = r0.getChanges()
            int r12 = r11.size()
            r13 = 0
        L95:
            if (r13 >= r12) goto Lb4
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r15 = (androidx.compose.ui.input.pointer.PointerInputChange) r15
            long r4 = r15.m5044getIdJ3iCeTQ()
            r18 = r7
            long r6 = r3.element
            boolean r4 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r4, r6)
            if (r4 == 0) goto Lad
            goto Lb7
        Lad:
            int r13 = r13 + 1
            r5 = 1
            r6 = 0
            r7 = r18
            goto L95
        Lb4:
            r18 = r7
            r14 = 0
        Lb7:
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            if (r14 != 0) goto Lbd
            r14 = 0
            goto L10e
        Lbd:
            boolean r4 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r4 == 0) goto Lec
            java.util.List r0 = r0.getChanges()
            int r4 = r0.size()
            r5 = 0
        Lcc:
            if (r5 >= r4) goto Ldf
            java.lang.Object r6 = r0.get(r5)
            r7 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            boolean r7 = r7.getPressed()
            if (r7 == 0) goto Ldc
            goto Le0
        Ldc:
            int r5 = r5 + 1
            goto Lcc
        Ldf:
            r6 = 0
        Le0:
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            if (r6 != 0) goto Le5
            goto L10e
        Le5:
            long r4 = r6.m5044getIdJ3iCeTQ()
            r3.element = r4
            goto L13c
        Lec:
            long r4 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r14)
            if (r8 != 0) goto Lf7
            float r0 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r4)
            goto L104
        Lf7:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r8 != r0) goto L100
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            goto L104
        L100:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
        L104:
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L10b
            r0 = 1
            goto L10c
        L10b:
            r0 = 0
        L10c:
            if (r0 != 0) goto L13c
        L10e:
            if (r14 != 0) goto L112
        L110:
            r6 = 0
            goto L120
        L112:
            boolean r0 = r14.isConsumed()
            if (r0 == 0) goto L119
            goto L110
        L119:
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r0 == 0) goto L12a
            r6 = r14
        L120:
            if (r6 == 0) goto L124
            r4 = 1
            goto L125
        L124:
            r4 = 0
        L125:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r0
        L12a:
            r1.invoke(r14)
            long r3 = r14.m5044getIdJ3iCeTQ()
            r0 = r9
            r9 = r10
            r5 = 1
            r6 = 0
            r16 = r3
            r3 = r8
            r7 = r16
            goto L67
        L13c:
            r7 = r18
            r0 = r9
            r9 = r10
            r5 = 1
            r6 = 0
            goto L71
    }
}
