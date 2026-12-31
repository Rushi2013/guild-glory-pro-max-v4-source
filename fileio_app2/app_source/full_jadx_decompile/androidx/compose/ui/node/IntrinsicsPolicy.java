package androidx.compose.ui.node;
/* compiled from: IntrinsicsPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR+\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/node/IntrinsicsPolicy;", "", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "policy", "Landroidx/compose/ui/layout/MeasurePolicy;", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/MeasurePolicy;)V", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "<set-?>", "measurePolicyState", "getMeasurePolicyState", "()Landroidx/compose/ui/layout/MeasurePolicy;", "setMeasurePolicyState", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "measurePolicyState$delegate", "Landroidx/compose/runtime/MutableState;", "maxIntrinsicHeight", "", "width", "maxIntrinsicWidth", "height", "maxLookaheadIntrinsicHeight", "maxLookaheadIntrinsicWidth", "minIntrinsicHeight", "minIntrinsicWidth", "minLookaheadIntrinsicHeight", "minLookaheadIntrinsicWidth", "updateFrom", "", "measurePolicy", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntrinsicsPolicy {
    public static final int $stable = 8;
    private final androidx.compose.ui.node.LayoutNode layoutNode;
    private final androidx.compose.runtime.MutableState measurePolicyState$delegate;

    static {
            return
    }

    public IntrinsicsPolicy(androidx.compose.ui.node.LayoutNode r2, androidx.compose.ui.layout.MeasurePolicy r3) {
            r1 = this;
            r1.<init>()
            r1.layoutNode = r2
            r2 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r2, r0, r2)
            r1.measurePolicyState$delegate = r2
            return
    }

    private final androidx.compose.ui.layout.MeasurePolicy getMeasurePolicyState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.measurePolicyState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            return r0
    }

    private final void setMeasurePolicyState(androidx.compose.ui.layout.MeasurePolicy r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.measurePolicyState$delegate
            r0.setValue(r2)
            return
    }

    public final androidx.compose.ui.node.LayoutNode getLayoutNode() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            return r0
    }

    public final int maxIntrinsicHeight(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildMeasurables$ui_release()
            int r4 = r0.maxIntrinsicHeight(r1, r2, r4)
            return r4
    }

    public final int maxIntrinsicWidth(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildMeasurables$ui_release()
            int r4 = r0.maxIntrinsicWidth(r1, r2, r4)
            return r4
    }

    public final int maxLookaheadIntrinsicHeight(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildLookaheadMeasurables$ui_release()
            int r4 = r0.maxIntrinsicHeight(r1, r2, r4)
            return r4
    }

    public final int maxLookaheadIntrinsicWidth(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildLookaheadMeasurables$ui_release()
            int r4 = r0.maxIntrinsicWidth(r1, r2, r4)
            return r4
    }

    public final int minIntrinsicHeight(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildMeasurables$ui_release()
            int r4 = r0.minIntrinsicHeight(r1, r2, r4)
            return r4
    }

    public final int minIntrinsicWidth(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildMeasurables$ui_release()
            int r4 = r0.minIntrinsicWidth(r1, r2, r4)
            return r4
    }

    public final int minLookaheadIntrinsicHeight(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildLookaheadMeasurables$ui_release()
            int r4 = r0.minIntrinsicHeight(r1, r2, r4)
            return r4
    }

    public final int minLookaheadIntrinsicWidth(int r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r3.getMeasurePolicyState()
            androidx.compose.ui.node.LayoutNode r1 = r3.layoutNode
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r3.layoutNode
            java.util.List r2 = r2.getChildLookaheadMeasurables$ui_release()
            int r4 = r0.minIntrinsicWidth(r1, r2, r4)
            return r4
    }

    public final void updateFrom(androidx.compose.ui.layout.MeasurePolicy r1) {
            r0 = this;
            r0.setMeasurePolicyState(r1)
            return
    }
}
