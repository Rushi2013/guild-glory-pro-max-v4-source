package androidx.compose.ui.layout;
/* compiled from: ApproachMeasureScope.kt */
@kotlin.Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ`\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020/022\u0019\u00104\u001a\u0015\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207\u0018\u000105¢\u0006\u0002\b82\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020705¢\u0006\u0002\b8H\u0016JH\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0014\b\u0002\u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020/022\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020705¢\u0006\u0002\b8H\u0096\u0001J\u0017\u0010:\u001a\u00020/*\u00020;H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u0017\u0010:\u001a\u00020/*\u00020>H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020;*\u00020>H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u001a\u0010A\u001a\u00020;*\u00020\u0016H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001a\u0010A\u001a\u00020;*\u00020/H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010FJ\u0017\u0010G\u001a\u00020H*\u00020IH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\f\u0010L\u001a\u00020(*\u00020(H\u0016J\u0017\u0010M\u001a\u00020\u0016*\u00020;H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bN\u0010EJ\u0017\u0010M\u001a\u00020\u0016*\u00020>H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bO\u0010CJ\r\u0010P\u001a\u00020Q*\u00020RH\u0097\u0001J\u0017\u0010S\u001a\u00020I*\u00020HH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bT\u0010KJ\u0017\u0010U\u001a\u00020>*\u00020;H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\u001a\u0010U\u001a\u00020>*\u00020\u0016H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bX\u0010WJ\u001a\u0010U\u001a\u00020>*\u00020/H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bX\u0010YR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\fR\u0012\u0010\u001c\u001a\u00020\u001dX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010#R\u0018\u0010'\u001a\u00020(*\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, d2 = {"Landroidx/compose/ui/layout/ApproachMeasureScopeImpl;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/LookaheadScope;", "coordinator", "Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "approachNode", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "(Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;Landroidx/compose/ui/layout/ApproachLayoutModifierNode;)V", "approachMeasureRequired", "", "getApproachMeasureRequired$ui_release", "()Z", "setApproachMeasureRequired$ui_release", "(Z)V", "getApproachNode", "()Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "setApproachNode", "(Landroidx/compose/ui/layout/ApproachLayoutModifierNode;)V", "getCoordinator", "()Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "isLookingAhead", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "lookaheadConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLookaheadConstraints-msEJaDk", "()J", "lookaheadSize", "Landroidx/compose/ui/unit/IntSize;", "getLookaheadSize-YbymL2g", "lookaheadScopeCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getLookaheadScopeCoordinates", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;)Landroidx/compose/ui/layout/LayoutCoordinates;", "layout", "Landroidx/compose/ui/layout/MeasureResult;", "width", "", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "roundToPx", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toLookaheadCoordinates", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ApproachMeasureScopeImpl implements androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.LookaheadScope {
    public static final int $stable = 0;
    private boolean approachMeasureRequired;
    private androidx.compose.ui.layout.ApproachLayoutModifierNode approachNode;
    private final androidx.compose.ui.node.LayoutModifierNodeCoordinator coordinator;

    static {
            return
    }

    public ApproachMeasureScopeImpl(androidx.compose.ui.node.LayoutModifierNodeCoordinator r1, androidx.compose.ui.layout.ApproachLayoutModifierNode r2) {
            r0 = this;
            r0.<init>()
            r0.coordinator = r1
            r0.approachNode = r2
            return
    }

    public final boolean getApproachMeasureRequired$ui_release() {
            r1 = this;
            boolean r0 = r1.approachMeasureRequired
            return r0
    }

    public final androidx.compose.ui.layout.ApproachLayoutModifierNode getApproachNode() {
            r1 = this;
            androidx.compose.ui.layout.ApproachLayoutModifierNode r0 = r1.approachNode
            return r0
    }

    public final androidx.compose.ui.node.LayoutModifierNodeCoordinator getCoordinator() {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.layout.ApproachIntrinsicMeasureScope
    /* renamed from: getLookaheadConstraints-msEJaDk */
    public long mo5149getLookaheadConstraintsmsEJaDk() {
            r2 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r2.coordinator
            androidx.compose.ui.unit.Constraints r0 = r0.m5321getLookaheadConstraintsDWUhwKw$ui_release()
            if (r0 == 0) goto Ld
            long r0 = r0.m6258unboximpl()
            return r0
        Ld:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Error: Lookahead constraints requested before lookahead measure."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    public androidx.compose.ui.layout.LayoutCoordinates getLookaheadScopeCoordinates(androidx.compose.ui.layout.Placeable.PlacementScope r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r2 = r1.coordinator
            androidx.compose.ui.node.LayoutNode r2 = r2.getLayoutNode()
            androidx.compose.ui.node.LayoutNode r2 = r2.getLookaheadRoot$ui_release()
            if (r2 == 0) goto L38
            boolean r0 = r2.isVirtualLookaheadRoot$ui_release()
            if (r0 == 0) goto L30
            androidx.compose.ui.node.LayoutNode r0 = r2.getParent$ui_release()
            if (r0 == 0) goto L1e
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getInnerCoordinator$ui_release()
            if (r0 != 0) goto L2d
        L1e:
            java.util.List r2 = r2.getChildren$ui_release()
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getOuterCoordinator$ui_release()
        L2d:
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            goto L37
        L30:
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getOuterCoordinator$ui_release()
            r0 = r2
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
        L37:
            return r0
        L38:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Error: Requesting LookaheadScopeCoordinates is not permitted from outside of a LookaheadScope."
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    @Override // androidx.compose.ui.layout.ApproachIntrinsicMeasureScope
    /* renamed from: getLookaheadSize-YbymL2g */
    public long mo5150getLookaheadSizeYbymL2g() {
            r2 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r2.coordinator
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.layout.MeasureResult r0 = r0.getMeasureResult$ui_release()
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r0)
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public androidx.compose.ui.layout.MeasureResult layout(int r2, int r3, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r5) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.layout.MeasureResult r2 = r0.layout(r2, r3, r4, r5)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public androidx.compose.ui.layout.MeasureResult layout(int r9, int r10, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r13) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto Lb
            r0 = r0 & r10
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r1 = " x "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L30:
            androidx.compose.ui.layout.ApproachMeasureScopeImpl$layout$1 r0 = new androidx.compose.ui.layout.ApproachMeasureScopeImpl$layout$1
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.layout.MeasureResult r0 = (androidx.compose.ui.layout.MeasureResult) r0
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public int mo366roundToPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            int r2 = r0.mo366roundToPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public int mo367roundToPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            int r2 = r0.mo367roundToPx0680j_4(r2)
            return r2
    }

    public final void setApproachMeasureRequired$ui_release(boolean r1) {
            r0 = this;
            r0.approachMeasureRequired = r1
            return
    }

    public final void setApproachNode(androidx.compose.ui.layout.ApproachLayoutModifierNode r1) {
            r0 = this;
            r0.approachNode = r1
            return
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public float mo368toDpGaN1DYA(long r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r2 = r0.mo368toDpGaN1DYA(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo369toDpu2uoSUM(float r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r2 = r0.mo369toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo370toDpu2uoSUM(int r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r2 = r0.mo370toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public long mo371toDpSizekrfVVM(long r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            long r2 = r0.mo371toDpSizekrfVVM(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    public androidx.compose.ui.layout.LayoutCoordinates toLookaheadCoordinates(androidx.compose.ui.layout.LayoutCoordinates r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r0 == 0) goto L5
            return r4
        L5:
            boolean r0 = r4 instanceof androidx.compose.ui.node.NodeCoordinator
            if (r0 == 0) goto L1c
            r0 = r4
            androidx.compose.ui.node.NodeCoordinator r0 = (androidx.compose.ui.node.NodeCoordinator) r0
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L1b
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = r0.getLookaheadLayoutCoordinates()
            if (r0 == 0) goto L1b
            r4 = r0
            androidx.compose.ui.layout.LayoutCoordinates r4 = (androidx.compose.ui.layout.LayoutCoordinates) r4
        L1b:
            return r4
        L1c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported LayoutCoordinates: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public float mo372toPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r2 = r0.mo372toPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public float mo373toPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            float r2 = r0.mo373toPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public long mo374toSizeXkaWNTQ(long r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r1.coordinator
            long r2 = r0.mo374toSizeXkaWNTQ(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public long mo375toSp0xMU5do(float r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r2.coordinator
            long r0 = r0.mo375toSp0xMU5do(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo376toSpkPz2Gy4(float r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r2.coordinator
            long r0 = r0.mo376toSpkPz2Gy4(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo377toSpkPz2Gy4(int r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r2.coordinator
            long r0 = r0.mo377toSpkPz2Gy4(r3)
            return r0
    }
}
