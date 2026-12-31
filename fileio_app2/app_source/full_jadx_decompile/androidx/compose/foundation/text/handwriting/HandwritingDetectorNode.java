package androidx.compose.foundation.text.handwriting;
/* compiled from: HandwritingDetector.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0005H\u0016J*\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/handwriting/HandwritingDetectorNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "callback", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "setCallback", "composeImm", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "getComposeImm", "()Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "composeImm$delegate", "Lkotlin/Lazy;", "pointerInputNode", "Landroidx/compose/foundation/text/handwriting/StylusHandwritingNodeWithNegativePadding;", "getPointerInputNode", "()Landroidx/compose/foundation/text/handwriting/StylusHandwritingNodeWithNegativePadding;", "onCancelPointerInput", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class HandwritingDetectorNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.PointerInputModifierNode {
    private kotlin.jvm.functions.Function0<kotlin.Unit> callback;
    private final kotlin.Lazy composeImm$delegate;
    private final androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding pointerInputNode;

    public HandwritingDetectorNode(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            r1.callback = r2
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.foundation.text.handwriting.HandwritingDetectorNode$composeImm$2 r0 = new androidx.compose.foundation.text.handwriting.HandwritingDetectorNode$composeImm$2
            r0.<init>(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2, r0)
            r1.composeImm$delegate = r2
            androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding r2 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding
            androidx.compose.foundation.text.handwriting.HandwritingDetectorNode$pointerInputNode$1 r0 = new androidx.compose.foundation.text.handwriting.HandwritingDetectorNode$pointerInputNode$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r2.<init>(r0)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r1.delegate(r2)
            androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding r2 = (androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding) r2
            r1.pointerInputNode = r2
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.ComposeInputMethodManager access$getComposeImm(androidx.compose.foundation.text.handwriting.HandwritingDetectorNode r0) {
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r0 = r0.getComposeImm()
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.ComposeInputMethodManager getComposeImm() {
            r1 = this;
            kotlin.Lazy r0 = r1.composeImm$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r0 = (androidx.compose.foundation.text.input.internal.ComposeInputMethodManager) r0
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getCallback() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.callback
            return r0
    }

    public final androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding getPointerInputNode() {
            r1 = this;
            androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding r0 = r1.pointerInputNode
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r1 = this;
            androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding r0 = r1.pointerInputNode
            r0.onCancelPointerInput()
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r2, androidx.compose.ui.input.pointer.PointerEventPass r3, long r4) {
            r1 = this;
            androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding r0 = r1.pointerInputNode
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
            return
    }

    public final void setCallback(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.callback = r1
            return
    }
}
