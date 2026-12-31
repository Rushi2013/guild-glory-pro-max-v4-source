package androidx.compose.ui.node;
/* compiled from: LayoutModifierNode.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J&\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\u0013\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DelegatableNode;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LayoutModifierNode extends androidx.compose.ui.node.DelegatableNode {
    default int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.node.LayoutModifierNode$maxIntrinsicHeight$1 r1 = new androidx.compose.ui.node.LayoutModifierNode$maxIntrinsicHeight$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$MeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock) r1
            int r3 = r0.maxHeight$ui_release(r1, r3, r4, r5)
            return r3
    }

    default int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.node.LayoutModifierNode$maxIntrinsicWidth$1 r1 = new androidx.compose.ui.node.LayoutModifierNode$maxIntrinsicWidth$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$MeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock) r1
            int r3 = r0.maxWidth$ui_release(r1, r3, r4, r5)
            return r3
    }

    /* renamed from: measure-3p2s80s */
    androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r1, androidx.compose.ui.layout.Measurable r2, long r3);

    default int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.node.LayoutModifierNode$minIntrinsicHeight$1 r1 = new androidx.compose.ui.node.LayoutModifierNode$minIntrinsicHeight$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$MeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock) r1
            int r3 = r0.minHeight$ui_release(r1, r3, r4, r5)
            return r3
    }

    default int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.node.LayoutModifierNode$minIntrinsicWidth$1 r1 = new androidx.compose.ui.node.LayoutModifierNode$minIntrinsicWidth$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$MeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock) r1
            int r3 = r0.minWidth$ui_release(r1, r3, r4, r5)
            return r3
    }
}
