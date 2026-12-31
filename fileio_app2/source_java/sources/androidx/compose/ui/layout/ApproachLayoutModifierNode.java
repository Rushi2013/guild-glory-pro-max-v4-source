package androidx.compose.ui.layout;
/* compiled from: ApproachLayoutModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u001c\u0010\u001a\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0016H\u0016J&\u0010\u001c\u001a\u00020\t*\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010 \u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u001c\u0010!\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0016H\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "isMeasurementApproachInProgress", "", "lookaheadSize", "Landroidx/compose/ui/unit/IntSize;", "isMeasurementApproachInProgress-ozmzZPI", "(J)Z", "approachMeasure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "approachMeasure-3p2s80s", "(Landroidx/compose/ui/layout/ApproachMeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "isPlacementApproachInProgress", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "lookaheadCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "maxApproachIntrinsicHeight", "", "Landroidx/compose/ui/layout/ApproachIntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxApproachIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureScope;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minApproachIntrinsicHeight", "minApproachIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ApproachLayoutModifierNode extends androidx.compose.ui.node.LayoutModifierNode {
    /* renamed from: approachMeasure-3p2s80s */
    androidx.compose.ui.layout.MeasureResult mo103approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope r1, androidx.compose.ui.layout.Measurable r2, long r3);

    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    boolean mo104isMeasurementApproachInProgressozmzZPI(long r1);

    default boolean isPlacementApproachInProgress(androidx.compose.ui.layout.Placeable.PlacementScope r1, androidx.compose.ui.layout.LayoutCoordinates r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    default int maxApproachIntrinsicHeight(androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicHeight$1 r1 = new androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicHeight$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$ApproachMeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock) r1
            int r3 = r0.maxHeight$ui_release(r1, r3, r4, r5)
            return r3
    }

    default int maxApproachIntrinsicWidth(androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicWidth$1 r1 = new androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicWidth$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$ApproachMeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock) r1
            int r3 = r0.maxWidth$ui_release(r1, r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    default androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.ui.layout.ApproachLayoutModifierNode$measure$1$1 r10 = new androidx.compose.ui.layout.ApproachLayoutModifierNode$measure$1$1
            r10.<init>(r9)
            r4 = r10
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    default int minApproachIntrinsicHeight(androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.layout.ApproachLayoutModifierNode$minApproachIntrinsicHeight$1 r1 = new androidx.compose.ui.layout.ApproachLayoutModifierNode$minApproachIntrinsicHeight$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$ApproachMeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock) r1
            int r3 = r0.minHeight$ui_release(r1, r3, r4, r5)
            return r3
    }

    default int minApproachIntrinsicWidth(androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.node.NodeMeasuringIntrinsics r0 = androidx.compose.ui.node.NodeMeasuringIntrinsics.INSTANCE
            androidx.compose.ui.layout.ApproachLayoutModifierNode$minApproachIntrinsicWidth$1 r1 = new androidx.compose.ui.layout.ApproachLayoutModifierNode$minApproachIntrinsicWidth$1
            r1.<init>(r2)
            androidx.compose.ui.node.NodeMeasuringIntrinsics$ApproachMeasureBlock r1 = (androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock) r1
            int r3 = r0.minWidth$ui_release(r1, r3, r4, r5)
            return r3
    }
}
