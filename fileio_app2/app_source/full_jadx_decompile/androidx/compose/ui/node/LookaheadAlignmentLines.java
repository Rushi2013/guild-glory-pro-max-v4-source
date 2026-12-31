package androidx.compose.ui.node;
/* compiled from: LayoutNodeAlignmentLines.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\f\u001a\u00020\r*\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0014ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\b*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007H\u0014R$\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006*\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/node/LookaheadAlignmentLines;", "Landroidx/compose/ui/node/AlignmentLines;", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "(Landroidx/compose/ui/node/AlignmentLinesOwner;)V", "alignmentLinesMap", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "Landroidx/compose/ui/node/NodeCoordinator;", "getAlignmentLinesMap", "(Landroidx/compose/ui/node/NodeCoordinator;)Ljava/util/Map;", "calculatePositionInParent", "Landroidx/compose/ui/geometry/Offset;", "position", "calculatePositionInParent-R5De75A", "(Landroidx/compose/ui/node/NodeCoordinator;J)J", "getPositionFor", "alignmentLine", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LookaheadAlignmentLines extends androidx.compose.ui.node.AlignmentLines {
    public static final int $stable = 0;

    static {
            return
    }

    public LookaheadAlignmentLines(androidx.compose.ui.node.AlignmentLinesOwner r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    /* renamed from: calculatePositionInParent-R5De75A */
    protected long mo5282calculatePositionInParentR5De75A(androidx.compose.ui.node.NodeCoordinator r3, long r4) {
            r2 = this;
            androidx.compose.ui.node.LookaheadDelegate r3 = r3.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            long r0 = r3.mo5353getPositionnOccac()
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r3 = (float) r3
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            float r0 = (float) r0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r0)
            long r3 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r0, r4)
            return r3
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    protected java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getAlignmentLinesMap(androidx.compose.ui.node.NodeCoordinator r1) {
            r0 = this;
            androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.ui.layout.MeasureResult r1 = r1.getMeasureResult$ui_release()
            java.util.Map r1 = r1.getAlignmentLines()
            return r1
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    protected int getPositionFor(androidx.compose.ui.node.NodeCoordinator r1, androidx.compose.ui.layout.AlignmentLine r2) {
            r0 = this;
            androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r1 = r1.get(r2)
            return r1
    }
}
