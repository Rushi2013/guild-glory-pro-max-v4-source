package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012<\u0010\u000e\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\u0002\b\u0018\u0012<\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\u0002\b\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0002\u0010\u001dJM\u0010\u001f\u001a\u00020\u00162=\u0010 \u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00160\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170!H\u0096@¢\u0006\u0002\u0010$J\u001a\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u001a\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010&J\b\u0010\r\u001a\u00020\u0007H\u0016JÍ\u0001\u0010)\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00072<\u0010\u000e\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\u0002\b\u00182<\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\u0002\b\u00182\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0002\u0010\u001dJ\u0016\u0010*\u001a\u00020\u0011*\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0016\u0010*\u001a\u00020'*\u00020'H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010,RF\u0010\u000e\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\u0002\b\u0018X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eRF\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\u0002\b\u0018X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"Landroidx/compose/foundation/gestures/DraggableNode;", "Landroidx/compose/foundation/gestures/DragGestureNode;", "state", "Landroidx/compose/foundation/gestures/DraggableState;", "canDrag", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "startDragImmediately", "onDragStarted", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStopped", "", "velocity", "reverseDirection", "(Landroidx/compose/foundation/gestures/DraggableState;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "Lkotlin/jvm/functions/Function3;", "drag", "forEachDelta", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "dragDelta", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStarted-k-4lQ0M", "(J)V", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "update", "reverseIfNeeded", "reverseIfNeeded-MK-Hz9U", "(J)J", "reverseIfNeeded-AH228Gc", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DraggableNode extends androidx.compose.foundation.gestures.DragGestureNode {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> onDragStarted;
    private kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> onDragStopped;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private boolean reverseDirection;
    private boolean startDragImmediately;
    private androidx.compose.foundation.gestures.DraggableState state;

    static {
            return
    }

    public DraggableNode(androidx.compose.foundation.gestures.DraggableState r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r2, androidx.compose.foundation.gestures.Orientation r3, boolean r4, androidx.compose.foundation.interaction.MutableInteractionSource r5, boolean r6, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, boolean r9) {
            r0 = this;
            r0.<init>(r2, r4, r5, r3)
            r0.state = r1
            r0.orientation = r3
            r0.startDragImmediately = r6
            r0.onDragStarted = r7
            r0.onDragStopped = r8
            r0.reverseDirection = r9
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function3 access$getOnDragStarted$p(androidx.compose.foundation.gestures.DraggableNode r0) {
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r0.onDragStarted
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function3 access$getOnDragStopped$p(androidx.compose.foundation.gestures.DraggableNode r0) {
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r0.onDragStopped
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.Orientation access$getOrientation$p(androidx.compose.foundation.gestures.DraggableNode r0) {
            androidx.compose.foundation.gestures.Orientation r0 = r0.orientation
            return r0
    }

    /* renamed from: access$reverseIfNeeded-AH228Gc  reason: not valid java name */
    public static final /* synthetic */ long m450access$reverseIfNeededAH228Gc(androidx.compose.foundation.gestures.DraggableNode r0, long r1) {
            long r0 = r0.m452reverseIfNeededAH228Gc(r1)
            return r0
    }

    /* renamed from: access$reverseIfNeeded-MK-Hz9U  reason: not valid java name */
    public static final /* synthetic */ long m451access$reverseIfNeededMKHz9U(androidx.compose.foundation.gestures.DraggableNode r0, long r1) {
            long r0 = r0.m453reverseIfNeededMKHz9U(r1)
            return r0
    }

    /* renamed from: reverseIfNeeded-AH228Gc  reason: not valid java name */
    private final long m452reverseIfNeededAH228Gc(long r2) {
            r1 = this;
            boolean r0 = r1.reverseDirection
            if (r0 == 0) goto L7
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L9
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
        L9:
            long r2 = androidx.compose.ui.unit.Velocity.m6542timesadjELrA(r2, r0)
            return r2
    }

    /* renamed from: reverseIfNeeded-MK-Hz9U  reason: not valid java name */
    private final long m453reverseIfNeededMKHz9U(long r2) {
            r1 = this;
            boolean r0 = r1.reverseDirection
            if (r0 == 0) goto L7
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L9
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
        L9:
            long r2 = androidx.compose.ui.geometry.Offset.m3606timestuRUvjQ(r2, r0)
            return r2
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public java.lang.Object drag(kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            androidx.compose.foundation.gestures.DraggableState r0 = r4.state
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput
            androidx.compose.foundation.gestures.DraggableNode$drag$2 r2 = new androidx.compose.foundation.gestures.DraggableNode$drag$2
            r3 = 0
            r2.<init>(r5, r4, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r5 = r0.drag(r1, r2, r6)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L17
            return r5
        L17:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStarted-k-4lQ0M */
    public void mo390onDragStartedk4lQ0M(long r8) {
            r7 = this;
            boolean r0 = r7.isAttached()
            if (r0 == 0) goto L26
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r7.onDragStarted
            kotlin.jvm.functions.Function3 r1 = androidx.compose.foundation.gestures.DraggableKt.access$getNoOpOnDragStarted$p()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L13
            goto L26
        L13:
            kotlinx.coroutines.CoroutineScope r1 = r7.getCoroutineScope()
            androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1 r0 = new androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1
            r2 = 0
            r0.<init>(r7, r8, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
        L26:
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStopped-TH1AsA0 */
    public void mo391onDragStoppedTH1AsA0(long r8) {
            r7 = this;
            boolean r0 = r7.isAttached()
            if (r0 == 0) goto L26
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r7.onDragStopped
            kotlin.jvm.functions.Function3 r1 = androidx.compose.foundation.gestures.DraggableKt.access$getNoOpOnDragStopped$p()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L13
            goto L26
        L13:
            kotlinx.coroutines.CoroutineScope r1 = r7.getCoroutineScope()
            androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1
            r2 = 0
            r0.<init>(r7, r8, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
        L26:
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
            r1 = this;
            boolean r0 = r1.startDragImmediately
            return r0
    }

    public final void update(androidx.compose.foundation.gestures.DraggableState r8, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r9, androidx.compose.foundation.gestures.Orientation r10, boolean r11, androidx.compose.foundation.interaction.MutableInteractionSource r12, boolean r13, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r14, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r15, boolean r16) {
            r7 = this;
            r6 = r7
            r0 = r8
            r4 = r10
            r1 = r16
            androidx.compose.foundation.gestures.DraggableState r2 = r6.state
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r8)
            r3 = 1
            if (r2 != 0) goto L12
            r6.state = r0
            r0 = r3
            goto L13
        L12:
            r0 = 0
        L13:
            androidx.compose.foundation.gestures.Orientation r2 = r6.orientation
            if (r2 == r4) goto L1a
            r6.orientation = r4
            r0 = r3
        L1a:
            boolean r2 = r6.reverseDirection
            if (r2 == r1) goto L23
            r6.reverseDirection = r1
            r0 = r14
            r5 = r3
            goto L25
        L23:
            r5 = r0
            r0 = r14
        L25:
            r6.onDragStarted = r0
            r0 = r15
            r6.onDragStopped = r0
            r0 = r13
            r6.startDragImmediately = r0
            r0 = r7
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r10
            r0.update(r1, r2, r3, r4, r5)
            return
    }
}
