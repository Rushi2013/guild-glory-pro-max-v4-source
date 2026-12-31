package androidx.compose.foundation.text.handwriting;
/* compiled from: StylusHandwriting.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J*\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u000fR\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/handwriting/StylusHandwritingNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "onHandwritingSlopExceeded", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "focused", "getOnHandwritingSlopExceeded", "()Lkotlin/jvm/functions/Function0;", "setOnHandwritingSlopExceeded", "suspendingPointerInputModifierNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "onCancelPointerInput", "", "onFocusEvent", "focusState", "Landroidx/compose/ui/focus/FocusState;", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "resetPointerInputHandler", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class StylusHandwritingNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.focus.FocusEventModifierNode {
    public static final int $stable = 8;
    private boolean focused;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> onHandwritingSlopExceeded;
    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode suspendingPointerInputModifierNode;

    static {
            return
    }

    public StylusHandwritingNode(kotlin.jvm.functions.Function0<java.lang.Boolean> r2) {
            r1 = this;
            r1.<init>()
            r1.onHandwritingSlopExceeded = r2
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1 r2 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1
            r0 = 0
            r2.<init>(r1, r0)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r2)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r1.delegate(r2)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r2
            r1.suspendingPointerInputModifierNode = r2
            return
    }

    public static final /* synthetic */ boolean access$getFocused$p(androidx.compose.foundation.text.handwriting.StylusHandwritingNode r0) {
            boolean r0 = r0.focused
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getOnHandwritingSlopExceeded() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.onHandwritingSlopExceeded
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.suspendingPointerInputModifierNode
            r0.onCancelPointerInput()
            return
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(androidx.compose.ui.focus.FocusState r1) {
            r0 = this;
            boolean r1 = r1.isFocused()
            r0.focused = r1
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r2, androidx.compose.ui.input.pointer.PointerEventPass r3, long r4) {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.suspendingPointerInputModifierNode
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
            return
    }

    public final void resetPointerInputHandler() {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.suspendingPointerInputModifierNode
            r0.resetPointerInputHandler()
            return
    }

    public final void setOnHandwritingSlopExceeded(kotlin.jvm.functions.Function0<java.lang.Boolean> r1) {
            r0 = this;
            r0.onHandwritingSlopExceeded = r1
            return
    }
}
