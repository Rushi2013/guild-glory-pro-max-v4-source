package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J*\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J(\u0010(\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b)\u0010*R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00020\rX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u00020\nX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/material3/ClockDialNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "state", "Landroidx/compose/material3/AnalogTimePickerState;", "autoSwitchToMinute", "", "selection", "Landroidx/compose/material3/TimePickerSelectionMode;", "(Landroidx/compose/material3/AnalogTimePickerState;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "center", "Landroidx/compose/ui/unit/IntOffset;", "J", "maxDist", "", "getMaxDist", "()F", "offsetX", "offsetY", "pointerInputDragNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "pointerInputTapNode", "I", "onCancelPointerInput", "", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onRemeasured", "size", "onRemeasured-ozmzZPI", "(J)V", "updateNode", "updateNode-e8ubxrI", "(Landroidx/compose/material3/AnalogTimePickerState;ZI)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClockDialNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.LayoutAwareModifierNode {
    public static final int $stable = 8;
    private boolean autoSwitchToMinute;
    private long center;
    private float offsetX;
    private float offsetY;
    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputDragNode;
    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputTapNode;
    private int selection;
    private androidx.compose.material3.AnalogTimePickerState state;

    static {
            return
    }

    private ClockDialNode(androidx.compose.material3.AnalogTimePickerState r1, boolean r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.autoSwitchToMinute = r2
            r0.selection = r3
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            long r1 = r1.m6437getZeronOccac()
            r0.center = r1
            androidx.compose.material3.ClockDialNode$pointerInputTapNode$1 r1 = new androidx.compose.material3.ClockDialNode$pointerInputTapNode$1
            r2 = 0
            r1.<init>(r0, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r1)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r1
            r0.pointerInputTapNode = r1
            androidx.compose.material3.ClockDialNode$pointerInputDragNode$1 r1 = new androidx.compose.material3.ClockDialNode$pointerInputDragNode$1
            r1.<init>(r0, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r1)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r1
            r0.pointerInputDragNode = r1
            return
    }

    public /* synthetic */ ClockDialNode(androidx.compose.material3.AnalogTimePickerState r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ boolean access$getAutoSwitchToMinute$p(androidx.compose.material3.ClockDialNode r0) {
            boolean r0 = r0.autoSwitchToMinute
            return r0
    }

    public static final /* synthetic */ long access$getCenter$p(androidx.compose.material3.ClockDialNode r2) {
            long r0 = r2.center
            return r0
    }

    public static final /* synthetic */ float access$getMaxDist(androidx.compose.material3.ClockDialNode r0) {
            float r0 = r0.getMaxDist()
            return r0
    }

    public static final /* synthetic */ float access$getOffsetX$p(androidx.compose.material3.ClockDialNode r0) {
            float r0 = r0.offsetX
            return r0
    }

    public static final /* synthetic */ float access$getOffsetY$p(androidx.compose.material3.ClockDialNode r0) {
            float r0 = r0.offsetY
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.AnalogTimePickerState access$getState$p(androidx.compose.material3.ClockDialNode r0) {
            androidx.compose.material3.AnalogTimePickerState r0 = r0.state
            return r0
    }

    public static final /* synthetic */ void access$setOffsetX$p(androidx.compose.material3.ClockDialNode r0, float r1) {
            r0.offsetX = r1
            return
    }

    public static final /* synthetic */ void access$setOffsetY$p(androidx.compose.material3.ClockDialNode r0, float r1) {
            r0.offsetY = r1
            return
    }

    private final float getMaxDist() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r0)
            float r1 = androidx.compose.material3.TimePickerKt.access$getMaxDistance$p()
            float r0 = r0.mo373toPx0680j_4(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputTapNode
            r0.onCancelPointerInput()
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputDragNode
            r0.onCancelPointerInput()
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r2, androidx.compose.ui.input.pointer.PointerEventPass r3, long r4) {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputTapNode
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputDragNode
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
            return
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo363onRemeasuredozmzZPI(long r1) {
            r0 = this;
            long r1 = androidx.compose.ui.unit.IntSizeKt.m6475getCenterozmzZPI(r1)
            r0.center = r1
            return
    }

    /* renamed from: updateNode-e8ubxrI  reason: not valid java name */
    public final void m1562updateNodee8ubxrI(androidx.compose.material3.AnalogTimePickerState r7, boolean r8, int r9) {
            r6 = this;
            r6.state = r7
            r6.autoSwitchToMinute = r8
            int r8 = r6.selection
            boolean r8 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r8, r9)
            if (r8 != 0) goto L22
            r6.selection = r9
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.material3.ClockDialNode$updateNode$1 r8 = new androidx.compose.material3.ClockDialNode$updateNode$1
            r9 = 0
            r8.<init>(r7, r9)
            r3 = r8
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L22:
            return
    }
}
