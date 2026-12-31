package androidx.compose.ui.node;
/* compiled from: LookaheadDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b \u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010L\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u0011H\u0000¢\u0006\u0002\bNJ\u0010\u0010O\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u0012H\u0016J\u0010\u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u0012H\u0016J\u0010\u0010S\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u0012H\u0016J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u0012H\u0016J)\u0010U\u001a\u00020V2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070XH\u0086\bø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ=\u0010[\u001a\u00020\\2\u0006\u0010C\u001a\u00020D2\u0006\u0010]\u001a\u00020#2\u0019\u0010^\u001a\u0015\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\\\u0018\u00010_¢\u0006\u0002\baH\u0004ø\u0001\u0000¢\u0006\u0004\bb\u0010cJ\b\u0010d\u001a\u00020\\H\u0014J\u001a\u0010e\u001a\u00020\\2\u0006\u0010C\u001a\u00020DH\u0002ø\u0001\u0000¢\u0006\u0004\bf\u0010GJ\u001a\u0010g\u001a\u00020\\2\u0006\u0010C\u001a\u00020DH\u0000ø\u0001\u0000¢\u0006\u0004\bh\u0010GJ%\u0010i\u001a\u00020D2\u0006\u0010j\u001a\u00020\u00002\u0006\u0010k\u001a\u00020)H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\\H\u0010¢\u0006\u0002\boR\"\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00198@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001c\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010=\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0017R\u0016\u0010?\u001a\u0004\u0018\u00010@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\"\u0010C\u001a\u00020DX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010H\u001a\u0004\bE\u0010\u001b\"\u0004\bF\u0010GR\u001a\u0010I\u001a\u00020J8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bK\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006p"}, d2 = {"Landroidx/compose/ui/node/LookaheadDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "coordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "result", "Landroidx/compose/ui/layout/MeasureResult;", "_measureResult", "set_measureResult", "(Landroidx/compose/ui/layout/MeasureResult;)V", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "getAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "cachedAlignmentLinesMap", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "getCachedAlignmentLinesMap", "()Ljava/util/Map;", "child", "getChild", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "getConstraints-msEJaDk$ui_release", "()J", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinator", "()Landroidx/compose/ui/node/NodeCoordinator;", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "hasMeasureResult", "", "getHasMeasureResult", "()Z", "isLookingAhead", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "lookaheadLayoutCoordinates", "Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "getLookaheadLayoutCoordinates", "()Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "measureResult", "getMeasureResult$ui_release", "()Landroidx/compose/ui/layout/MeasureResult;", "oldAlignmentLines", "parent", "getParent", "parentData", "", "getParentData", "()Ljava/lang/Object;", "position", "Landroidx/compose/ui/unit/IntOffset;", "getPosition-nOcc-ac", "setPosition--gyyYBs", "(J)V", "J", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g$ui_release", "getCachedAlignmentLine", "alignmentLine", "getCachedAlignmentLine$ui_release", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "minIntrinsicHeight", "minIntrinsicWidth", "performingMeasure", "Landroidx/compose/ui/layout/Placeable;", "block", "Lkotlin/Function0;", "performingMeasure-K40F9xA", "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/Placeable;", "placeAt", "", "zIndex", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "placeChildren", "placeSelf", "placeSelf--gyyYBs", "placeSelfApparentToRealOffset", "placeSelfApparentToRealOffset--gyyYBs$ui_release", "positionIn", "ancestor", "excludingAgnosticOffset", "positionIn-iSbpLlY$ui_release", "(Landroidx/compose/ui/node/LookaheadDelegate;Z)J", "replace", "replace$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LookaheadDelegate extends androidx.compose.ui.node.LookaheadCapablePlaceable implements androidx.compose.ui.layout.Measurable {
    public static final int $stable = 0;
    private androidx.compose.ui.layout.MeasureResult _measureResult;
    private final java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> cachedAlignmentLinesMap;
    private final androidx.compose.ui.node.NodeCoordinator coordinator;
    private final androidx.compose.ui.layout.LookaheadLayoutCoordinates lookaheadLayoutCoordinates;
    private java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> oldAlignmentLines;
    private long position;

    static {
            return
    }

    public LookaheadDelegate(androidx.compose.ui.node.NodeCoordinator r3) {
            r2 = this;
            r2.<init>()
            r2.coordinator = r3
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r3.m6437getZeronOccac()
            r2.position = r0
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r3 = new androidx.compose.ui.layout.LookaheadLayoutCoordinates
            r3.<init>(r2)
            r2.lookaheadLayoutCoordinates = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Map r3 = (java.util.Map) r3
            r2.cachedAlignmentLinesMap = r3
            return
    }

    /* renamed from: access$setMeasurementConstraints-BRTryo0  reason: not valid java name */
    public static final /* synthetic */ void m5354access$setMeasurementConstraintsBRTryo0(androidx.compose.ui.node.LookaheadDelegate r0, long r1) {
            r0.m5238setMeasurementConstraintsBRTryo0(r1)
            return
    }

    public static final /* synthetic */ void access$set_measureResult(androidx.compose.ui.node.LookaheadDelegate r0, androidx.compose.ui.layout.MeasureResult r1) {
            r0.set_measureResult(r1)
            return
    }

    /* renamed from: placeSelf--gyyYBs  reason: not valid java name */
    private final void m5355placeSelfgyyYBs(long r3) {
            r2 = this;
            long r0 = r2.mo5353getPositionnOccac()
            boolean r0 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r0, r3)
            if (r0 != 0) goto L23
            r2.m5361setPositiongyyYBs(r3)
            androidx.compose.ui.node.LayoutNode r3 = r2.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r3 = r3.getLookaheadPassDelegate$ui_release()
            if (r3 == 0) goto L1e
            r3.notifyChildrenUsingLookaheadCoordinatesWhilePlacing()
        L1e:
            androidx.compose.ui.node.NodeCoordinator r3 = r2.coordinator
            r2.invalidateAlignmentLinesFromPositionChange(r3)
        L23:
            boolean r3 = r2.isPlacingForAlignment$ui_release()
            if (r3 != 0) goto L30
            androidx.compose.ui.layout.MeasureResult r3 = r2.getMeasureResult$ui_release()
            r2.captureRulers$ui_release(r3)
        L30:
            return
    }

    private final void set_measureResult(androidx.compose.ui.layout.MeasureResult r3) {
            r2 = this;
            if (r3 == 0) goto L14
            int r0 = r3.getWidth()
            int r1 = r3.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            r2.m5237setMeasuredSizeozmzZPI(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L15
        L14:
            r0 = 0
        L15:
            if (r0 != 0) goto L23
            r0 = r2
            androidx.compose.ui.node.LookaheadDelegate r0 = (androidx.compose.ui.node.LookaheadDelegate) r0
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
            r2.m5237setMeasuredSizeozmzZPI(r0)
        L23:
            androidx.compose.ui.layout.MeasureResult r0 = r2._measureResult
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L6f
            if (r3 == 0) goto L6f
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r2.oldAlignmentLines
            if (r0 == 0) goto L37
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L41
        L37:
            java.util.Map r0 = r3.getAlignmentLines()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6f
        L41:
            java.util.Map r0 = r3.getAlignmentLines()
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r1 = r2.oldAlignmentLines
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L6f
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r2.getAlignmentLinesOwner()
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            r0.onAlignmentsChanged()
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r2.oldAlignmentLines
            if (r0 != 0) goto L65
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r2.oldAlignmentLines = r0
        L65:
            r0.clear()
            java.util.Map r1 = r3.getAlignmentLines()
            r0.putAll(r1)
        L6f:
            r2._measureResult = r3
            return
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.node.AlignmentLinesOwner getAlignmentLinesOwner() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getLookaheadAlignmentLinesOwner$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    public final int getCachedAlignmentLine$ui_release(androidx.compose.ui.layout.AlignmentLine r2) {
            r1 = this;
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r1.cachedAlignmentLinesMap
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto Lf
            int r2 = r2.intValue()
            goto L11
        Lf:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
        L11:
            return r2
    }

    protected final java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getCachedAlignmentLinesMap() {
            r1 = this;
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r1.cachedAlignmentLinesMap
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.node.LookaheadCapablePlaceable getChild() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            if (r0 == 0) goto Ld
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            goto Le
        Ld:
            r0 = 0
        Le:
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = (androidx.compose.ui.node.LookaheadCapablePlaceable) r0
            return r0
    }

    /* renamed from: getConstraints-msEJaDk$ui_release  reason: not valid java name */
    public final long m5356getConstraintsmsEJaDk$ui_release() {
            r2 = this;
            long r0 = r2.m5235getMeasurementConstraintsmsEJaDk()
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = r1.lookaheadLayoutCoordinates
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getCoordinator() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public boolean getHasMeasureResult() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1._measureResult
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode
    public androidx.compose.ui.node.LayoutNode getLayoutNode() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            return r0
    }

    public final androidx.compose.ui.layout.LookaheadLayoutCoordinates getLookaheadLayoutCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = r1.lookaheadLayoutCoordinates
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.layout.MeasureResult getMeasureResult$ui_release() {
            r2 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r2._measureResult
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "LookaheadDelegate has not been measured yet when measureResult is requested."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.node.LookaheadCapablePlaceable getParent() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrappedBy$ui_release()
            if (r0 == 0) goto Ld
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            goto Le
        Ld:
            r0 = 0
        Le:
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = (androidx.compose.ui.node.LookaheadCapablePlaceable) r0
            return r0
    }

    @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
    public java.lang.Object getParentData() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            java.lang.Object r0 = r0.getParentData()
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* renamed from: getPosition-nOcc-ac */
    public long mo5353getPositionnOccac() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    /* renamed from: getSize-YbymL2g$ui_release  reason: not valid java name */
    public final long m5357getSizeYbymL2g$ui_release() {
            r2 = this;
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
            r1 = this;
            r0 = 1
            return r0
    }

    public int maxIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.maxIntrinsicHeight(r2)
            return r2
    }

    public int maxIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.maxIntrinsicWidth(r2)
            return r2
    }

    public int minIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.minIntrinsicHeight(r2)
            return r2
    }

    public int minIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.minIntrinsicWidth(r2)
            return r2
    }

    /* renamed from: performingMeasure-K40F9xA  reason: not valid java name */
    public final androidx.compose.ui.layout.Placeable m5358performingMeasureK40F9xA(long r1, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.MeasureResult> r3) {
            r0 = this;
            m5354access$setMeasurementConstraintsBRTryo0(r0, r1)
            java.lang.Object r1 = r3.invoke()
            androidx.compose.ui.layout.MeasureResult r1 = (androidx.compose.ui.layout.MeasureResult) r1
            access$set_measureResult(r0, r1)
            r1 = r0
            androidx.compose.ui.layout.Placeable r1 = (androidx.compose.ui.layout.Placeable) r1
            return r1
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    protected final void mo5176placeAtf8xVGno(long r1, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r4) {
            r0 = this;
            r0.m5355placeSelfgyyYBs(r1)
            boolean r1 = r0.isShallowPlacing$ui_release()
            if (r1 == 0) goto La
            return
        La:
            r0.placeChildren()
            return
    }

    protected void placeChildren() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.getMeasureResult$ui_release()
            r0.placeChildren()
            return
    }

    /* renamed from: placeSelfApparentToRealOffset--gyyYBs$ui_release  reason: not valid java name */
    public final void m5359placeSelfApparentToRealOffsetgyyYBs$ui_release(long r3) {
            r2 = this;
            long r0 = r2.m5233getApparentToRealOffsetnOccac()
            long r3 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r3, r0)
            r2.m5355placeSelfgyyYBs(r3)
            return
    }

    /* renamed from: positionIn-iSbpLlY$ui_release  reason: not valid java name */
    public final long m5360positionIniSbpLlY$ui_release(androidx.compose.ui.node.LookaheadDelegate r6, boolean r7) {
            r5 = this;
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            r2 = r5
        L7:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r3 != 0) goto L2e
            boolean r3 = r2.isPlacedUnderMotionFrameOfReference()
            if (r3 == 0) goto L15
            if (r7 != 0) goto L1d
        L15:
            long r3 = r2.mo5353getPositionnOccac()
            long r0 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r0, r3)
        L1d:
            androidx.compose.ui.node.NodeCoordinator r2 = r2.coordinator
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getWrappedBy$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.node.LookaheadDelegate r2 = r2.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L7
        L2e:
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public void replace$ui_release() {
            r4 = this;
            long r0 = r4.mo5353getPositionnOccac()
            r2 = 0
            r3 = 0
            r4.mo5176placeAtf8xVGno(r0, r2, r3)
            return
    }

    /* renamed from: setPosition--gyyYBs  reason: not valid java name */
    public void m5361setPositiongyyYBs(long r1) {
            r0 = this;
            r0.position = r1
            return
    }
}
