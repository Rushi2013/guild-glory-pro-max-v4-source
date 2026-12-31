package androidx.compose.ui.node;
/* compiled from: LayoutModifierNodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 G2\u00020\u0001:\u0002GHB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020$H\u0016J\u0010\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020$H\u0016J\u001a\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020$2\u0006\u0010*\u001a\u00020$H\u0016J\u0010\u00103\u001a\u00020$2\u0006\u0010,\u001a\u00020$H\u0016J\b\u00104\u001a\u00020(H\u0002J\u001a\u00105\u001a\u00020(2\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109H\u0016J=\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0019\u0010?\u001a\u0015\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020(\u0018\u00010@¢\u0006\u0002\bBH\u0014ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ*\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010E\u001a\u000209H\u0014ø\u0001\u0000¢\u0006\u0004\bC\u0010FR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@TX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006I"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "measureNode", "Landroidx/compose/ui/node/LayoutModifierNode;", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/LayoutModifierNode;)V", "approachMeasureScope", "Landroidx/compose/ui/layout/ApproachMeasureScopeImpl;", "value", "layoutModifierNode", "getLayoutModifierNode", "()Landroidx/compose/ui/node/LayoutModifierNode;", "setLayoutModifierNode$ui_release", "(Landroidx/compose/ui/node/LayoutModifierNode;)V", "lookaheadConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLookaheadConstraints-DWUhwKw$ui_release", "()Landroidx/compose/ui/unit/Constraints;", "setLookaheadConstraints-_Sx5XlM$ui_release", "(Landroidx/compose/ui/unit/Constraints;)V", "<set-?>", "Landroidx/compose/ui/node/LookaheadDelegate;", "lookaheadDelegate", "getLookaheadDelegate", "()Landroidx/compose/ui/node/LookaheadDelegate;", "setLookaheadDelegate", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "tail", "Landroidx/compose/ui/Modifier$Node;", "getTail", "()Landroidx/compose/ui/Modifier$Node;", "wrappedNonNull", "getWrappedNonNull", "()Landroidx/compose/ui/node/NodeCoordinator;", "calculateAlignmentLine", "", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "ensureLookaheadDelegateCreated", "", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "onAfterPlaceAt", "performDraw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "placeAt", "position", "Landroidx/compose/ui/unit/IntOffset;", "zIndex", "", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Companion", "LookaheadDelegateForLayoutModifierNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutModifierNodeCoordinator extends androidx.compose.ui.node.NodeCoordinator {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.LayoutModifierNodeCoordinator.Companion Companion = null;
    private static final androidx.compose.ui.graphics.Paint modifierBoundsPaint = null;
    private androidx.compose.ui.layout.ApproachMeasureScopeImpl approachMeasureScope;
    private androidx.compose.ui.node.LayoutModifierNode layoutModifierNode;
    private androidx.compose.ui.unit.Constraints lookaheadConstraints;
    private androidx.compose.ui.node.LookaheadDelegate lookaheadDelegate;

    /* compiled from: LayoutModifierNodeCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator$Companion;", "", "()V", "modifierBoundsPaint", "Landroidx/compose/ui/graphics/Paint;", "getModifierBoundsPaint", "()Landroidx/compose/ui/graphics/Paint;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.graphics.Paint getModifierBoundsPaint() {
                r1 = this;
                androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.node.LayoutModifierNodeCoordinator.access$getModifierBoundsPaint$cp()
                return r0
        }
    }

    /* compiled from: LayoutModifierNodeCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode;", "Landroidx/compose/ui/node/LookaheadDelegate;", "(Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;)V", "calculateAlignmentLine", "", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class LookaheadDelegateForLayoutModifierNode extends androidx.compose.ui.node.LookaheadDelegate {
        final /* synthetic */ androidx.compose.ui.node.LayoutModifierNodeCoordinator this$0;

        public LookaheadDelegateForLayoutModifierNode(androidx.compose.ui.node.LayoutModifierNodeCoordinator r1) {
                r0 = this;
                r0.this$0 = r1
                androidx.compose.ui.node.NodeCoordinator r1 = (androidx.compose.ui.node.NodeCoordinator) r1
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public int calculateAlignmentLine(androidx.compose.ui.layout.AlignmentLine r4) {
                r3 = this;
                r0 = r3
                androidx.compose.ui.node.LookaheadCapablePlaceable r0 = (androidx.compose.ui.node.LookaheadCapablePlaceable) r0
                int r0 = androidx.compose.ui.node.LayoutModifierNodeCoordinatorKt.access$calculateAlignmentAndPlaceChildAsNeeded(r0, r4)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.util.Map r2 = r3.getCachedAlignmentLinesMap()
                r2.put(r4, r1)
                return r0
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicHeight(int r4) {
                r3 = this;
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r3.this$0
                androidx.compose.ui.node.LayoutModifierNode r0 = r0.getLayoutModifierNode()
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r1 = r3.this$0
                r2 = r3
                androidx.compose.ui.layout.IntrinsicMeasureScope r2 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r2
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedNonNull()
                androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
                int r4 = r0.maxIntrinsicHeight(r2, r1, r4)
                return r4
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicWidth(int r4) {
                r3 = this;
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r3.this$0
                androidx.compose.ui.node.LayoutModifierNode r0 = r0.getLayoutModifierNode()
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r1 = r3.this$0
                r2 = r3
                androidx.compose.ui.layout.IntrinsicMeasureScope r2 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r2
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedNonNull()
                androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
                int r4 = r0.maxIntrinsicWidth(r2, r1, r4)
                return r4
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* renamed from: measure-BRTryo0 */
        public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r5) {
                r4 = this;
                r0 = r4
                androidx.compose.ui.node.LookaheadDelegate r0 = (androidx.compose.ui.node.LookaheadDelegate) r0
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r1 = r4.this$0
                androidx.compose.ui.node.LookaheadDelegate.m5354access$setMeasurementConstraintsBRTryo0(r0, r5)
                androidx.compose.ui.unit.Constraints r2 = androidx.compose.ui.unit.Constraints.m6240boximpl(r5)
                r1.m5322setLookaheadConstraints_Sx5XlM$ui_release(r2)
                androidx.compose.ui.node.LayoutModifierNode r2 = r1.getLayoutModifierNode()
                r3 = r4
                androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedNonNull()
                androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                androidx.compose.ui.layout.Measurable r1 = (androidx.compose.ui.layout.Measurable) r1
                androidx.compose.ui.layout.MeasureResult r5 = r2.mo91measure3p2s80s(r3, r1, r5)
                androidx.compose.ui.node.LookaheadDelegate.access$set_measureResult(r0, r5)
                androidx.compose.ui.layout.Placeable r0 = (androidx.compose.ui.layout.Placeable) r0
                return r0
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicHeight(int r4) {
                r3 = this;
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r3.this$0
                androidx.compose.ui.node.LayoutModifierNode r0 = r0.getLayoutModifierNode()
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r1 = r3.this$0
                r2 = r3
                androidx.compose.ui.layout.IntrinsicMeasureScope r2 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r2
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedNonNull()
                androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
                int r4 = r0.minIntrinsicHeight(r2, r1, r4)
                return r4
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicWidth(int r4) {
                r3 = this;
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = r3.this$0
                androidx.compose.ui.node.LayoutModifierNode r0 = r0.getLayoutModifierNode()
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r1 = r3.this$0
                r2 = r3
                androidx.compose.ui.layout.IntrinsicMeasureScope r2 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r2
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedNonNull()
                androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
                int r4 = r0.minIntrinsicWidth(r2, r1, r4)
                return r4
        }
    }

    static {
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$Companion r0 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.LayoutModifierNodeCoordinator.Companion = r0
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3867getBlue0d7_KjU()
            r0.mo3719setColor8_81llA(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setStrokeWidth(r1)
            androidx.compose.ui.graphics.PaintingStyle$Companion r1 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r1 = r1.m4108getStrokeTiuSbCo()
            r0.mo3723setStylek9PVt8s(r1)
            androidx.compose.ui.node.LayoutModifierNodeCoordinator.modifierBoundsPaint = r0
            return
    }

    public LayoutModifierNodeCoordinator(androidx.compose.ui.node.LayoutNode r3, androidx.compose.ui.node.LayoutModifierNode r4) {
            r2 = this;
            r2.<init>(r3)
            r2.layoutModifierNode = r4
            androidx.compose.ui.node.LayoutNode r3 = r3.getLookaheadRoot$ui_release()
            r0 = 0
            if (r3 == 0) goto L14
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r3 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode
            r3.<init>(r2)
            androidx.compose.ui.node.LookaheadDelegate r3 = (androidx.compose.ui.node.LookaheadDelegate) r3
            goto L15
        L14:
            r3 = r0
        L15:
            r2.lookaheadDelegate = r3
            androidx.compose.ui.Modifier$Node r3 = r4.getNode()
            r1 = 512(0x200, float:7.17E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r3 = r3.getKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto L34
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = new androidx.compose.ui.layout.ApproachMeasureScopeImpl
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            androidx.compose.ui.layout.ApproachLayoutModifierNode r4 = (androidx.compose.ui.layout.ApproachLayoutModifierNode) r4
            r0.<init>(r2, r4)
        L34:
            r2.approachMeasureScope = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.layout.ApproachMeasureScopeImpl access$getApproachMeasureScope$p(androidx.compose.ui.node.LayoutModifierNodeCoordinator r0) {
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r0.approachMeasureScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Paint access$getModifierBoundsPaint$cp() {
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.node.LayoutModifierNodeCoordinator.modifierBoundsPaint
            return r0
    }

    private final void onAfterPlaceAt() {
            r7 = this;
            boolean r0 = r7.isShallowPlacing$ui_release()
            if (r0 == 0) goto L7
            return
        L7:
            r7.onPlaced()
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r7.approachMeasureScope
            r1 = 0
            if (r0 == 0) goto L75
            androidx.compose.ui.layout.ApproachLayoutModifierNode r2 = r0.getApproachNode()
            androidx.compose.ui.layout.Placeable$PlacementScope r3 = r7.getPlacementScope()
            androidx.compose.ui.node.LookaheadDelegate r4 = r7.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r4 = r4.getLookaheadLayoutCoordinates()
            androidx.compose.ui.layout.LayoutCoordinates r4 = (androidx.compose.ui.layout.LayoutCoordinates) r4
            boolean r2 = r2.isPlacementApproachInProgress(r3, r4)
            if (r2 != 0) goto L6d
            boolean r0 = r0.getApproachMeasureRequired$ui_release()
            if (r0 != 0) goto L6d
            long r2 = r7.mo5183getSizeYbymL2g()
            androidx.compose.ui.node.LookaheadDelegate r0 = r7.getLookaheadDelegate()
            r4 = 0
            if (r0 == 0) goto L44
            long r5 = r0.m5357getSizeYbymL2g$ui_release()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r5)
            goto L45
        L44:
            r0 = r4
        L45:
            boolean r0 = androidx.compose.ui.unit.IntSize.m6466equalsimpl(r2, r0)
            if (r0 == 0) goto L6d
            androidx.compose.ui.node.NodeCoordinator r0 = r7.getWrappedNonNull()
            long r2 = r0.mo5183getSizeYbymL2g()
            androidx.compose.ui.node.NodeCoordinator r0 = r7.getWrappedNonNull()
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L65
            long r4 = r0.m5357getSizeYbymL2g$ui_release()
            androidx.compose.ui.unit.IntSize r4 = androidx.compose.ui.unit.IntSize.m6461boximpl(r4)
        L65:
            boolean r0 = androidx.compose.ui.unit.IntSize.m6466equalsimpl(r2, r4)
            if (r0 == 0) goto L6d
            r0 = 1
            goto L6e
        L6d:
            r0 = r1
        L6e:
            androidx.compose.ui.node.NodeCoordinator r2 = r7.getWrappedNonNull()
            r2.setForcePlaceWithLookaheadOffset$ui_release(r0)
        L75:
            androidx.compose.ui.layout.MeasureResult r0 = r7.getMeasureResult$ui_release()
            r0.placeChildren()
            androidx.compose.ui.node.NodeCoordinator r0 = r7.getWrappedNonNull()
            r0.setForcePlaceWithLookaheadOffset$ui_release(r1)
            return
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public int calculateAlignmentLine(androidx.compose.ui.layout.AlignmentLine r2) {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.getLookaheadDelegate()
            if (r0 == 0) goto Lb
            int r2 = r0.getCachedAlignmentLine$ui_release(r2)
            goto L12
        Lb:
            r0 = r1
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = (androidx.compose.ui.node.LookaheadCapablePlaceable) r0
            int r2 = androidx.compose.ui.node.LayoutModifierNodeCoordinatorKt.access$calculateAlignmentAndPlaceChildAsNeeded(r0, r2)
        L12:
            return r2
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public void ensureLookaheadDelegateCreated() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.getLookaheadDelegate()
            if (r0 != 0) goto L10
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r0 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode
            r0.<init>(r1)
            androidx.compose.ui.node.LookaheadDelegate r0 = (androidx.compose.ui.node.LookaheadDelegate) r0
            r1.setLookaheadDelegate(r0)
        L10:
            return
    }

    public final androidx.compose.ui.node.LayoutModifierNode getLayoutModifierNode() {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNode r0 = r1.layoutModifierNode
            return r0
    }

    /* renamed from: getLookaheadConstraints-DWUhwKw$ui_release  reason: not valid java name */
    public final androidx.compose.ui.unit.Constraints m5321getLookaheadConstraintsDWUhwKw$ui_release() {
            r1 = this;
            androidx.compose.ui.unit.Constraints r0 = r1.lookaheadConstraints
            return r0
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public androidx.compose.ui.node.LookaheadDelegate getLookaheadDelegate() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.lookaheadDelegate
            return r0
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public androidx.compose.ui.Modifier.Node getTail() {
            r1 = this;
            androidx.compose.ui.node.LayoutModifierNode r0 = r1.layoutModifierNode
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getWrappedNonNull() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicHeight(int r4) {
            r3 = this;
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r3.approachMeasureScope
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.ApproachLayoutModifierNode r1 = r0.getApproachNode()
            androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r0 = (androidx.compose.ui.layout.ApproachIntrinsicMeasureScope) r0
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r1.maxApproachIntrinsicHeight(r0, r2, r4)
            goto L24
        L15:
            androidx.compose.ui.node.LayoutModifierNode r0 = r3.layoutModifierNode
            r1 = r3
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r0.maxIntrinsicHeight(r1, r2, r4)
        L24:
            return r4
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicWidth(int r4) {
            r3 = this;
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r3.approachMeasureScope
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.ApproachLayoutModifierNode r1 = r0.getApproachNode()
            androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r0 = (androidx.compose.ui.layout.ApproachIntrinsicMeasureScope) r0
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r1.maxApproachIntrinsicWidth(r0, r2, r4)
            goto L24
        L15:
            androidx.compose.ui.node.LayoutModifierNode r0 = r3.layoutModifierNode
            r1 = r3
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r0.maxIntrinsicWidth(r1, r2, r4)
        L24:
            return r4
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* renamed from: measure-BRTryo0 */
    public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r9) {
            r8 = this;
            boolean r0 = r8.getForceMeasureWithLookaheadConstraints$ui_release()
            if (r0 == 0) goto L1b
            androidx.compose.ui.unit.Constraints r9 = r8.lookaheadConstraints
            if (r9 == 0) goto Lf
            long r9 = r9.m6258unboximpl()
            goto L1b
        Lf:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Lookahead constraints cannot be null in approach pass."
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L1b:
            r0 = r8
            androidx.compose.ui.node.NodeCoordinator r0 = (androidx.compose.ui.node.NodeCoordinator) r0
            androidx.compose.ui.node.NodeCoordinator.m5378access$setMeasurementConstraintsBRTryo0(r0, r9)
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = access$getApproachMeasureScope$p(r8)
            if (r0 == 0) goto Lc0
            androidx.compose.ui.layout.ApproachLayoutModifierNode r1 = r0.getApproachNode()
            long r2 = r0.mo5150getLookaheadSizeYbymL2g()
            boolean r2 = r1.mo104isMeasurementApproachInProgressozmzZPI(r2)
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L44
            androidx.compose.ui.unit.Constraints r2 = r8.m5321getLookaheadConstraintsDWUhwKw$ui_release()
            boolean r2 = androidx.compose.ui.unit.Constraints.m6244equalsimpl(r9, r2)
            if (r2 != 0) goto L42
            goto L44
        L42:
            r2 = r3
            goto L45
        L44:
            r2 = r4
        L45:
            r0.setApproachMeasureRequired$ui_release(r2)
            boolean r2 = r0.getApproachMeasureRequired$ui_release()
            if (r2 != 0) goto L55
            androidx.compose.ui.node.NodeCoordinator r2 = r8.getWrappedNonNull()
            r2.setForceMeasureWithLookaheadConstraints$ui_release(r4)
        L55:
            r2 = r0
            androidx.compose.ui.layout.ApproachMeasureScope r2 = (androidx.compose.ui.layout.ApproachMeasureScope) r2
            androidx.compose.ui.node.NodeCoordinator r5 = r8.getWrappedNonNull()
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            androidx.compose.ui.layout.MeasureResult r1 = r1.mo103approachMeasure3p2s80s(r2, r5, r9)
            androidx.compose.ui.node.NodeCoordinator r2 = r8.getWrappedNonNull()
            r2.setForceMeasureWithLookaheadConstraints$ui_release(r3)
            int r2 = r1.getWidth()
            androidx.compose.ui.node.LookaheadDelegate r5 = r8.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getWidth()
            if (r2 != r5) goto L8c
            int r2 = r1.getHeight()
            androidx.compose.ui.node.LookaheadDelegate r5 = r8.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getHeight()
            if (r2 != r5) goto L8c
            r3 = r4
        L8c:
            boolean r0 = r0.getApproachMeasureRequired$ui_release()
            if (r0 != 0) goto Lbe
            androidx.compose.ui.node.NodeCoordinator r0 = r8.getWrappedNonNull()
            long r4 = r0.mo5183getSizeYbymL2g()
            androidx.compose.ui.node.NodeCoordinator r0 = r8.getWrappedNonNull()
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto Lad
            long r6 = r0.m5357getSizeYbymL2g$ui_release()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r6)
            goto Lae
        Lad:
            r0 = 0
        Lae:
            boolean r0 = androidx.compose.ui.unit.IntSize.m6466equalsimpl(r4, r0)
            if (r0 == 0) goto Lbe
            if (r3 != 0) goto Lbe
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1 r0 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1
            r0.<init>(r1, r8)
            r1 = r0
            androidx.compose.ui.layout.MeasureResult r1 = (androidx.compose.ui.layout.MeasureResult) r1
        Lbe:
            if (r1 != 0) goto Ld1
        Lc0:
            androidx.compose.ui.node.LayoutModifierNode r0 = r8.getLayoutModifierNode()
            r1 = r8
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.node.NodeCoordinator r2 = r8.getWrappedNonNull()
            androidx.compose.ui.layout.Measurable r2 = (androidx.compose.ui.layout.Measurable) r2
            androidx.compose.ui.layout.MeasureResult r1 = r0.mo91measure3p2s80s(r1, r2, r9)
        Ld1:
            r8.setMeasureResult$ui_release(r1)
            r9 = r8
            androidx.compose.ui.layout.Placeable r9 = (androidx.compose.ui.layout.Placeable) r9
            r8.onMeasured()
            return r9
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicHeight(int r4) {
            r3 = this;
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r3.approachMeasureScope
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.ApproachLayoutModifierNode r1 = r0.getApproachNode()
            androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r0 = (androidx.compose.ui.layout.ApproachIntrinsicMeasureScope) r0
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r1.minApproachIntrinsicHeight(r0, r2, r4)
            goto L24
        L15:
            androidx.compose.ui.node.LayoutModifierNode r0 = r3.layoutModifierNode
            r1 = r3
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r0.minIntrinsicHeight(r1, r2, r4)
        L24:
            return r4
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicWidth(int r4) {
            r3 = this;
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r3.approachMeasureScope
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.ApproachLayoutModifierNode r1 = r0.getApproachNode()
            androidx.compose.ui.layout.ApproachIntrinsicMeasureScope r0 = (androidx.compose.ui.layout.ApproachIntrinsicMeasureScope) r0
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r1.minApproachIntrinsicWidth(r0, r2, r4)
            goto L24
        L15:
            androidx.compose.ui.node.LayoutModifierNode r0 = r3.layoutModifierNode
            r1 = r3
            androidx.compose.ui.layout.IntrinsicMeasureScope r1 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r1
            androidx.compose.ui.node.NodeCoordinator r2 = r3.getWrappedNonNull()
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
            int r4 = r0.minIntrinsicWidth(r1, r2, r4)
        L24:
            return r4
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public void performDraw(androidx.compose.ui.graphics.Canvas r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getWrappedNonNull()
            r0.draw(r2, r3)
            androidx.compose.ui.node.LayoutNode r3 = r1.getLayoutNode()
            androidx.compose.ui.node.Owner r3 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r3)
            boolean r3 = r3.getShowLayoutBounds()
            if (r3 == 0) goto L1a
            androidx.compose.ui.graphics.Paint r3 = androidx.compose.ui.node.LayoutModifierNodeCoordinator.modifierBoundsPaint
            r1.drawBorder(r2, r3)
        L1a:
            return
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    protected void mo5236placeAtf8xVGno(long r1, float r3, androidx.compose.ui.graphics.layer.GraphicsLayer r4) {
            r0 = this;
            super.mo5236placeAtf8xVGno(r1, r3, r4)
            r0.onAfterPlaceAt()
            return
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    protected void mo5176placeAtf8xVGno(long r1, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r4) {
            r0 = this;
            super.mo5176placeAtf8xVGno(r1, r3, r4)
            r0.onAfterPlaceAt()
            return
    }

    public final void setLayoutModifierNode$ui_release(androidx.compose.ui.node.LayoutModifierNode r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutModifierNode r0 = r2.layoutModifierNode
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L34
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            r1 = 512(0x200, float:7.17E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r0 = r0.getKindSet$ui_release()
            r0 = r0 & r1
            if (r0 == 0) goto L31
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            r0 = r3
            androidx.compose.ui.layout.ApproachLayoutModifierNode r0 = (androidx.compose.ui.layout.ApproachLayoutModifierNode) r0
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r1 = r2.approachMeasureScope
            if (r1 == 0) goto L29
            r1.setApproachNode(r0)
            goto L2e
        L29:
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r1 = new androidx.compose.ui.layout.ApproachMeasureScopeImpl
            r1.<init>(r2, r0)
        L2e:
            r2.approachMeasureScope = r1
            goto L34
        L31:
            r0 = 0
            r2.approachMeasureScope = r0
        L34:
            r2.layoutModifierNode = r3
            return
    }

    /* renamed from: setLookaheadConstraints-_Sx5XlM$ui_release  reason: not valid java name */
    public final void m5322setLookaheadConstraints_Sx5XlM$ui_release(androidx.compose.ui.unit.Constraints r1) {
            r0 = this;
            r0.lookaheadConstraints = r1
            return
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    protected void setLookaheadDelegate(androidx.compose.ui.node.LookaheadDelegate r1) {
            r0 = this;
            r0.lookaheadDelegate = r1
            return
    }
}
