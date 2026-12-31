package androidx.compose.ui.node;
/* compiled from: LayoutModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0007"}, d2 = {"invalidateLayer", "", "Landroidx/compose/ui/node/LayoutModifierNode;", "invalidateMeasurement", "invalidatePlacement", "remeasureSync", "requestRemeasure", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutModifierNodeKt {
    public static final void invalidateLayer(androidx.compose.ui.node.LayoutModifierNode r1) {
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r0 = 2
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.node.NodeCoordinator r1 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r1, r0)
            r1.invalidateLayer()
            return
    }

    public static final void invalidateMeasurement(androidx.compose.ui.node.LayoutModifierNode r0) {
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            r0.invalidateMeasurements$ui_release()
            return
    }

    public static final void invalidatePlacement(androidx.compose.ui.node.LayoutModifierNode r3) {
            androidx.compose.ui.node.DelegatableNode r3 = (androidx.compose.ui.node.DelegatableNode) r3
            androidx.compose.ui.node.LayoutNode r3 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r3)
            r0 = 1
            r1 = 0
            r2 = 0
            androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r3, r2, r0, r1)
            return
    }

    public static final void remeasureSync(androidx.compose.ui.node.LayoutModifierNode r0) {
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            r0.forceRemeasure()
            return
    }

    public static final void requestRemeasure(androidx.compose.ui.node.LayoutModifierNode r6) {
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r6)
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r0, r1, r2, r3, r4, r5)
            return
    }
}
