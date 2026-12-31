package androidx.compose.ui.node;
/* compiled from: LayoutNodeAlignmentLines.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020'H\u0002J\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0&J\u0006\u00100\u001a\u00020+J\u0006\u00101\u001a\u00020+J\u0006\u00102\u001a\u00020+J\r\u00103\u001a\u00020+H\u0000¢\u0006\u0002\b4J\u001e\u00105\u001a\u000206*\u00020'2\u0006\u00107\u001a\u000206H$ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0014\u0010:\u001a\u00020\b*\u00020'2\u0006\u0010,\u001a\u00020\u0007H$R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001a\u0010\u001c\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010R\u001a\u0010\u001f\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u0010R\u001a\u0010\"\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\u0010R\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0&*\u00020'X¤\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\u0082\u0001\u0002;<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"Landroidx/compose/ui/node/AlignmentLines;", "", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "(Landroidx/compose/ui/node/AlignmentLinesOwner;)V", "alignmentLineMap", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "getAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "dirty", "", "getDirty$ui_release", "()Z", "setDirty$ui_release", "(Z)V", "previousUsedDuringParentLayout", "getPreviousUsedDuringParentLayout$ui_release", "setPreviousUsedDuringParentLayout$ui_release", "queried", "getQueried$ui_release", "queryOwner", "required", "getRequired$ui_release", "usedByModifierLayout", "getUsedByModifierLayout$ui_release", "setUsedByModifierLayout$ui_release", "usedByModifierMeasurement", "getUsedByModifierMeasurement$ui_release", "setUsedByModifierMeasurement$ui_release", "usedDuringParentLayout", "getUsedDuringParentLayout$ui_release", "setUsedDuringParentLayout$ui_release", "usedDuringParentMeasurement", "getUsedDuringParentMeasurement$ui_release", "setUsedDuringParentMeasurement$ui_release", "alignmentLinesMap", "", "Landroidx/compose/ui/node/NodeCoordinator;", "getAlignmentLinesMap", "(Landroidx/compose/ui/node/NodeCoordinator;)Ljava/util/Map;", "addAlignmentLine", "", "alignmentLine", "initialPosition", "initialCoordinator", "getLastCalculation", "onAlignmentsChanged", "recalculate", "recalculateQueryOwner", "reset", "reset$ui_release", "calculatePositionInParent", "Landroidx/compose/ui/geometry/Offset;", "position", "calculatePositionInParent-R5De75A", "(Landroidx/compose/ui/node/NodeCoordinator;J)J", "getPositionFor", "Landroidx/compose/ui/node/LayoutNodeAlignmentLines;", "Landroidx/compose/ui/node/LookaheadAlignmentLines;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AlignmentLines {
    public static final int $stable = 8;
    private final java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> alignmentLineMap;
    private final androidx.compose.ui.node.AlignmentLinesOwner alignmentLinesOwner;
    private boolean dirty;
    private boolean previousUsedDuringParentLayout;
    private androidx.compose.ui.node.AlignmentLinesOwner queryOwner;
    private boolean usedByModifierLayout;
    private boolean usedByModifierMeasurement;
    private boolean usedDuringParentLayout;
    private boolean usedDuringParentMeasurement;

    static {
            return
    }

    private AlignmentLines(androidx.compose.ui.node.AlignmentLinesOwner r1) {
            r0 = this;
            r0.<init>()
            r0.alignmentLinesOwner = r1
            r1 = 1
            r0.dirty = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.alignmentLineMap = r1
            return
    }

    public /* synthetic */ AlignmentLines(androidx.compose.ui.node.AlignmentLinesOwner r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ void access$addAlignmentLine(androidx.compose.ui.node.AlignmentLines r0, androidx.compose.ui.layout.AlignmentLine r1, int r2, androidx.compose.ui.node.NodeCoordinator r3) {
            r0.addAlignmentLine(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.util.Map access$getAlignmentLineMap$p(androidx.compose.ui.node.AlignmentLines r0) {
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r0.alignmentLineMap
            return r0
    }

    private final void addAlignmentLine(androidx.compose.ui.layout.AlignmentLine r3, int r4, androidx.compose.ui.node.NodeCoordinator r5) {
            r2 = this;
            float r4 = (float) r4
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r4)
        L5:
            long r0 = r2.mo5282calculatePositionInParentR5De75A(r5, r0)
            androidx.compose.ui.node.NodeCoordinator r5 = r5.getWrappedBy$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.ui.node.AlignmentLinesOwner r4 = r2.alignmentLinesOwner
            androidx.compose.ui.node.NodeCoordinator r4 = r4.getInnerCoordinator()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 != 0) goto L30
            java.util.Map r4 = r2.getAlignmentLinesMap(r5)
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L5
            int r4 = r2.getPositionFor(r5, r3)
            float r4 = (float) r4
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r4)
            goto L5
        L30:
            boolean r4 = r3 instanceof androidx.compose.ui.layout.HorizontalAlignmentLine
            if (r4 == 0) goto L39
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            goto L3d
        L39:
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
        L3d:
            int r4 = java.lang.Math.round(r4)
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r5 = r2.alignmentLineMap
            boolean r0 = r5.containsKey(r3)
            if (r0 == 0) goto L59
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r2.alignmentLineMap
            java.lang.Object r0 = kotlin.collections.MapsKt.getValue(r0, r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r4 = androidx.compose.ui.layout.AlignmentLineKt.merge(r3, r0, r4)
        L59:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.put(r3, r4)
            return
    }

    /* renamed from: calculatePositionInParent-R5De75A  reason: not valid java name */
    protected abstract long mo5282calculatePositionInParentR5De75A(androidx.compose.ui.node.NodeCoordinator r1, long r2);

    protected abstract java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getAlignmentLinesMap(androidx.compose.ui.node.NodeCoordinator r1);

    public final androidx.compose.ui.node.AlignmentLinesOwner getAlignmentLinesOwner() {
            r1 = this;
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r1.alignmentLinesOwner
            return r0
    }

    public final boolean getDirty$ui_release() {
            r1 = this;
            boolean r0 = r1.dirty
            return r0
    }

    public final java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getLastCalculation() {
            r1 = this;
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r1.alignmentLineMap
            return r0
    }

    protected abstract int getPositionFor(androidx.compose.ui.node.NodeCoordinator r1, androidx.compose.ui.layout.AlignmentLine r2);

    public final boolean getPreviousUsedDuringParentLayout$ui_release() {
            r1 = this;
            boolean r0 = r1.previousUsedDuringParentLayout
            return r0
    }

    public final boolean getQueried$ui_release() {
            r1 = this;
            boolean r0 = r1.usedDuringParentMeasurement
            if (r0 != 0) goto L13
            boolean r0 = r1.previousUsedDuringParentLayout
            if (r0 != 0) goto L13
            boolean r0 = r1.usedByModifierMeasurement
            if (r0 != 0) goto L13
            boolean r0 = r1.usedByModifierLayout
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    public final boolean getRequired$ui_release() {
            r1 = this;
            r1.recalculateQueryOwner()
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r1.queryOwner
            if (r0 == 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final boolean getUsedByModifierLayout$ui_release() {
            r1 = this;
            boolean r0 = r1.usedByModifierLayout
            return r0
    }

    public final boolean getUsedByModifierMeasurement$ui_release() {
            r1 = this;
            boolean r0 = r1.usedByModifierMeasurement
            return r0
    }

    public final boolean getUsedDuringParentLayout$ui_release() {
            r1 = this;
            boolean r0 = r1.usedDuringParentLayout
            return r0
    }

    public final boolean getUsedDuringParentMeasurement$ui_release() {
            r1 = this;
            boolean r0 = r1.usedDuringParentMeasurement
            return r0
    }

    public final void onAlignmentsChanged() {
            r2 = this;
            r0 = 1
            r2.dirty = r0
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r2.alignmentLinesOwner
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getParentAlignmentLinesOwner()
            if (r0 != 0) goto Lc
            return
        Lc:
            boolean r1 = r2.usedDuringParentMeasurement
            if (r1 == 0) goto L14
            r0.requestMeasure()
            goto L1f
        L14:
            boolean r1 = r2.previousUsedDuringParentLayout
            if (r1 != 0) goto L1c
            boolean r1 = r2.usedDuringParentLayout
            if (r1 == 0) goto L1f
        L1c:
            r0.requestLayout()
        L1f:
            boolean r1 = r2.usedByModifierMeasurement
            if (r1 == 0) goto L28
            androidx.compose.ui.node.AlignmentLinesOwner r1 = r2.alignmentLinesOwner
            r1.requestMeasure()
        L28:
            boolean r1 = r2.usedByModifierLayout
            if (r1 == 0) goto L31
            androidx.compose.ui.node.AlignmentLinesOwner r1 = r2.alignmentLinesOwner
            r1.requestLayout()
        L31:
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            r0.onAlignmentsChanged()
            return
    }

    public final void recalculate() {
            r2 = this;
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r2.alignmentLineMap
            r0.clear()
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r2.alignmentLinesOwner
            androidx.compose.ui.node.AlignmentLines$recalculate$1 r1 = new androidx.compose.ui.node.AlignmentLines$recalculate$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.forEachChildAlignmentLinesOwner(r1)
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r2.alignmentLineMap
            androidx.compose.ui.node.AlignmentLinesOwner r1 = r2.alignmentLinesOwner
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getInnerCoordinator()
            java.util.Map r1 = r2.getAlignmentLinesMap(r1)
            r0.putAll(r1)
            r0 = 0
            r2.dirty = r0
            return
    }

    public final void recalculateQueryOwner() {
            r2 = this;
            boolean r0 = r2.getQueried$ui_release()
            if (r0 == 0) goto L9
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r2.alignmentLinesOwner
            goto L53
        L9:
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r2.alignmentLinesOwner
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getParentAlignmentLinesOwner()
            if (r0 != 0) goto L12
            return
        L12:
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.queryOwner
            if (r0 == 0) goto L25
            androidx.compose.ui.node.AlignmentLines r1 = r0.getAlignmentLines()
            boolean r1 = r1.getQueried$ui_release()
            if (r1 == 0) goto L25
            goto L53
        L25:
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r2.queryOwner
            if (r0 == 0) goto L55
            androidx.compose.ui.node.AlignmentLines r1 = r0.getAlignmentLines()
            boolean r1 = r1.getQueried$ui_release()
            if (r1 == 0) goto L34
            goto L55
        L34:
            androidx.compose.ui.node.AlignmentLinesOwner r1 = r0.getParentAlignmentLinesOwner()
            if (r1 == 0) goto L43
            androidx.compose.ui.node.AlignmentLines r1 = r1.getAlignmentLines()
            if (r1 == 0) goto L43
            r1.recalculateQueryOwner()
        L43:
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getParentAlignmentLinesOwner()
            if (r0 == 0) goto L52
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            if (r0 == 0) goto L52
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.queryOwner
            goto L53
        L52:
            r0 = 0
        L53:
            r2.queryOwner = r0
        L55:
            return
    }

    public final void reset$ui_release() {
            r1 = this;
            r0 = 1
            r1.dirty = r0
            r0 = 0
            r1.usedDuringParentMeasurement = r0
            r1.previousUsedDuringParentLayout = r0
            r1.usedDuringParentLayout = r0
            r1.usedByModifierMeasurement = r0
            r1.usedByModifierLayout = r0
            r0 = 0
            r1.queryOwner = r0
            return
    }

    public final void setDirty$ui_release(boolean r1) {
            r0 = this;
            r0.dirty = r1
            return
    }

    public final void setPreviousUsedDuringParentLayout$ui_release(boolean r1) {
            r0 = this;
            r0.previousUsedDuringParentLayout = r1
            return
    }

    public final void setUsedByModifierLayout$ui_release(boolean r1) {
            r0 = this;
            r0.usedByModifierLayout = r1
            return
    }

    public final void setUsedByModifierMeasurement$ui_release(boolean r1) {
            r0 = this;
            r0.usedByModifierMeasurement = r1
            return
    }

    public final void setUsedDuringParentLayout$ui_release(boolean r1) {
            r0 = this;
            r0.usedDuringParentLayout = r1
            return
    }

    public final void setUsedDuringParentMeasurement$ui_release(boolean r1) {
            r0 = this;
            r0.usedDuringParentMeasurement = r1
            return
    }
}
