package androidx.compose.ui.node;
/* compiled from: InnerNodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 C2\u00020\u0001:\u0002CDB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J:\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0016J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0016J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0016J\u0010\u0010/\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0016J\b\u00100\u001a\u00020\u0017H\u0002J\u001a\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J=\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0019\u0010;\u001a\u0015\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u0017\u0018\u00010<¢\u0006\u0002\b>H\u0014ø\u0001\u0000¢\u0006\u0004\b?\u0010@J*\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010A\u001a\u000205H\u0014ø\u0001\u0000¢\u0006\u0004\b?\u0010BR(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@TX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "<set-?>", "Landroidx/compose/ui/node/LookaheadDelegate;", "lookaheadDelegate", "getLookaheadDelegate", "()Landroidx/compose/ui/node/LookaheadDelegate;", "setLookaheadDelegate", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "tail", "Landroidx/compose/ui/node/TailModifierNode;", "getTail$annotations", "()V", "getTail", "()Landroidx/compose/ui/node/TailModifierNode;", "calculateAlignmentLine", "", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "ensureLookaheadDelegateCreated", "", "hitTestChild", "hitTestSource", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "hitTestResult", "Landroidx/compose/ui/node/HitTestResult;", "isTouchEvent", "", "isInLayer", "hitTestChild-YqVAtuI", "(Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "onAfterPlaceAt", "performDraw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "placeAt", "position", "Landroidx/compose/ui/unit/IntOffset;", "zIndex", "", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Companion", "LookaheadDelegateImpl", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InnerNodeCoordinator extends androidx.compose.ui.node.NodeCoordinator {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.InnerNodeCoordinator.Companion Companion = null;
    private static final androidx.compose.ui.graphics.Paint innerBoundsPaint = null;
    private androidx.compose.ui.node.LookaheadDelegate lookaheadDelegate;
    private final androidx.compose.ui.node.TailModifierNode tail;

    /* compiled from: InnerNodeCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator$Companion;", "", "()V", "innerBoundsPaint", "Landroidx/compose/ui/graphics/Paint;", "getInnerBoundsPaint", "()Landroidx/compose/ui/graphics/Paint;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.graphics.Paint getInnerBoundsPaint() {
                r1 = this;
                androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.node.InnerNodeCoordinator.access$getInnerBoundsPaint$cp()
                return r0
        }
    }

    /* compiled from: InnerNodeCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl;", "Landroidx/compose/ui/node/LookaheadDelegate;", "(Landroidx/compose/ui/node/InnerNodeCoordinator;)V", "calculateAlignmentLine", "", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "placeChildren", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class LookaheadDelegateImpl extends androidx.compose.ui.node.LookaheadDelegate {
        final /* synthetic */ androidx.compose.ui.node.InnerNodeCoordinator this$0;

        public LookaheadDelegateImpl(androidx.compose.ui.node.InnerNodeCoordinator r1) {
                r0 = this;
                r0.this$0 = r1
                androidx.compose.ui.node.NodeCoordinator r1 = (androidx.compose.ui.node.NodeCoordinator) r1
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public int calculateAlignmentLine(androidx.compose.ui.layout.AlignmentLine r4) {
                r3 = this;
                androidx.compose.ui.node.AlignmentLinesOwner r0 = r3.getAlignmentLinesOwner()
                java.util.Map r0 = r0.calculateAlignmentLines()
                java.lang.Object r0 = r0.get(r4)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L15
                int r0 = r0.intValue()
                goto L17
            L15:
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
            L17:
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.util.Map r2 = r3.getCachedAlignmentLinesMap()
                r2.put(r4, r1)
                return r0
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicHeight(int r2) {
                r1 = this;
                androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
                int r2 = r0.maxLookaheadIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicWidth(int r2) {
                r1 = this;
                androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
                int r2 = r0.maxLookaheadIntrinsicWidth(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* renamed from: measure-BRTryo0 */
        public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r7) {
                r6 = this;
                r0 = r6
                androidx.compose.ui.node.LookaheadDelegate r0 = (androidx.compose.ui.node.LookaheadDelegate) r0
                androidx.compose.ui.node.LookaheadDelegate.m5354access$setMeasurementConstraintsBRTryo0(r0, r7)
                androidx.compose.ui.node.LayoutNode r1 = r6.getLayoutNode()
                androidx.compose.runtime.collection.MutableVector r1 = r1.get_children$ui_release()
                int r2 = r1.getSize()
                if (r2 <= 0) goto L2d
                java.lang.Object[] r1 = r1.getContent()
                r3 = 0
            L19:
                r4 = r1[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r4 = r4.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r4.setMeasuredByParent$ui_release(r5)
                int r3 = r3 + 1
                if (r3 < r2) goto L19
            L2d:
                androidx.compose.ui.node.LayoutNode r1 = r6.getLayoutNode()
                androidx.compose.ui.layout.MeasurePolicy r1 = r1.getMeasurePolicy()
                r2 = r6
                androidx.compose.ui.layout.MeasureScope r2 = (androidx.compose.ui.layout.MeasureScope) r2
                androidx.compose.ui.node.LayoutNode r3 = r6.getLayoutNode()
                java.util.List r3 = r3.getChildLookaheadMeasurables$ui_release()
                androidx.compose.ui.layout.MeasureResult r7 = r1.mo38measure3p2s80s(r2, r3, r7)
                androidx.compose.ui.node.LookaheadDelegate.access$set_measureResult(r0, r7)
                androidx.compose.ui.layout.Placeable r0 = (androidx.compose.ui.layout.Placeable) r0
                return r0
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicHeight(int r2) {
                r1 = this;
                androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
                int r2 = r0.minLookaheadIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicWidth(int r2) {
                r1 = this;
                androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
                int r2 = r0.minLookaheadIntrinsicWidth(r2)
                return r2
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate
        protected void placeChildren() {
                r1 = this;
                androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r0.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r0.onNodePlaced$ui_release()
                return
        }
    }

    static {
            androidx.compose.ui.node.InnerNodeCoordinator$Companion r0 = new androidx.compose.ui.node.InnerNodeCoordinator$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.InnerNodeCoordinator.Companion = r0
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3874getRed0d7_KjU()
            r0.mo3719setColor8_81llA(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setStrokeWidth(r1)
            androidx.compose.ui.graphics.PaintingStyle$Companion r1 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r1 = r1.m4108getStrokeTiuSbCo()
            r0.mo3723setStylek9PVt8s(r1)
            androidx.compose.ui.node.InnerNodeCoordinator.innerBoundsPaint = r0
            return
    }

    public InnerNodeCoordinator(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            r2.<init>(r3)
            androidx.compose.ui.node.TailModifierNode r0 = new androidx.compose.ui.node.TailModifierNode
            r0.<init>()
            r2.tail = r0
            androidx.compose.ui.node.TailModifierNode r0 = r2.getTail()
            r1 = r2
            androidx.compose.ui.node.NodeCoordinator r1 = (androidx.compose.ui.node.NodeCoordinator) r1
            r0.updateCoordinator$ui_release(r1)
            androidx.compose.ui.node.LayoutNode r3 = r3.getLookaheadRoot$ui_release()
            if (r3 == 0) goto L22
            androidx.compose.ui.node.InnerNodeCoordinator$LookaheadDelegateImpl r3 = new androidx.compose.ui.node.InnerNodeCoordinator$LookaheadDelegateImpl
            r3.<init>(r2)
            androidx.compose.ui.node.LookaheadDelegate r3 = (androidx.compose.ui.node.LookaheadDelegate) r3
            goto L23
        L22:
            r3 = 0
        L23:
            r2.lookaheadDelegate = r3
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Paint access$getInnerBoundsPaint$cp() {
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.node.InnerNodeCoordinator.innerBoundsPaint
            return r0
    }

    public static /* synthetic */ void getTail$annotations() {
            return
    }

    private final void onAfterPlaceAt() {
            r1 = this;
            boolean r0 = r1.isShallowPlacing$ui_release()
            if (r0 == 0) goto L7
            return
        L7:
            r1.onPlaced()
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r0.getMeasurePassDelegate$ui_release()
            r0.onNodePlaced$ui_release()
            return
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public int calculateAlignmentLine(androidx.compose.ui.layout.AlignmentLine r2) {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.getLookaheadDelegate()
            if (r0 == 0) goto Lb
            int r2 = r0.calculateAlignmentLine(r2)
            goto L22
        Lb:
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r1.getAlignmentLinesOwner()
            java.util.Map r0 = r0.calculateAlignmentLines()
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L20
            int r2 = r2.intValue()
            goto L22
        L20:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
        L22:
            return r2
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public void ensureLookaheadDelegateCreated() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.getLookaheadDelegate()
            if (r0 != 0) goto L10
            androidx.compose.ui.node.InnerNodeCoordinator$LookaheadDelegateImpl r0 = new androidx.compose.ui.node.InnerNodeCoordinator$LookaheadDelegateImpl
            r0.<init>(r1)
            androidx.compose.ui.node.LookaheadDelegate r0 = (androidx.compose.ui.node.LookaheadDelegate) r0
            r1.setLookaheadDelegate(r0)
        L10:
            return
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public androidx.compose.ui.node.LookaheadDelegate getLookaheadDelegate() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.lookaheadDelegate
            return r0
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node getTail() {
            r1 = this;
            androidx.compose.ui.node.TailModifierNode r0 = r1.getTail()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public androidx.compose.ui.node.TailModifierNode getTail() {
            r1 = this;
            androidx.compose.ui.node.TailModifierNode r0 = r1.tail
            return r0
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* renamed from: hitTestChild-YqVAtuI  reason: not valid java name */
    public void mo5319hitTestChildYqVAtuI(androidx.compose.ui.node.NodeCoordinator.HitTestSource r16, long r17, androidx.compose.ui.node.HitTestResult r19, boolean r20, boolean r21) {
            r15 = this;
            r0 = r15
            r8 = r17
            androidx.compose.ui.node.LayoutNode r1 = r15.getLayoutNode()
            r10 = r16
            boolean r1 = r10.shouldHitTestChildren(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            boolean r1 = r15.m5404withinLayerBoundsk4lQ0M(r8)
            if (r1 == 0) goto L1b
            r11 = r21
        L19:
            r3 = r2
            goto L35
        L1b:
            if (r20 == 0) goto L33
            long r4 = r15.m5395getMinimumTouchTargetSizeNHjbRc()
            float r1 = r15.m5392distanceInMinimumTouchTargettz77jQw(r8, r4)
            boolean r4 = java.lang.Float.isInfinite(r1)
            if (r4 != 0) goto L33
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L33
            r11 = r3
            goto L19
        L33:
            r11 = r21
        L35:
            if (r3 == 0) goto L7f
            int r12 = androidx.compose.ui.node.HitTestResult.access$getHitDepth$p(r19)
            androidx.compose.ui.node.LayoutNode r1 = r15.getLayoutNode()
            androidx.compose.runtime.collection.MutableVector r1 = r1.getZSortedChildren()
            int r3 = r1.getSize()
            if (r3 <= 0) goto L7a
            int r3 = r3 - r2
            java.lang.Object[] r13 = r1.getContent()
            r14 = r3
        L4f:
            r1 = r13[r14]
            r2 = r1
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            boolean r1 = r2.isPlaced()
            if (r1 == 0) goto L76
            r1 = r16
            r3 = r17
            r5 = r19
            r6 = r20
            r7 = r11
            r1.mo5405childHitTestYqVAtuI(r2, r3, r5, r6, r7)
            boolean r1 = r19.hasHit()
            if (r1 != 0) goto L6d
            goto L76
        L6d:
            boolean r1 = r19.getShouldSharePointerInputWithSibling()
            if (r1 == 0) goto L7a
            r19.acceptHits()
        L76:
            int r14 = r14 + (-1)
            if (r14 >= 0) goto L4f
        L7a:
            r1 = r19
            androidx.compose.ui.node.HitTestResult.access$setHitDepth$p(r1, r12)
        L7f:
            return
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            int r2 = r0.maxIntrinsicHeight(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            int r2 = r0.maxIntrinsicWidth(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* renamed from: measure-BRTryo0 */
    public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r6) {
            r5 = this;
            boolean r0 = r5.getForceMeasureWithLookaheadConstraints$ui_release()
            if (r0 == 0) goto L11
            androidx.compose.ui.node.LookaheadDelegate r6 = r5.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            long r6 = r6.m5356getConstraintsmsEJaDk$ui_release()
        L11:
            r0 = r5
            androidx.compose.ui.node.NodeCoordinator r0 = (androidx.compose.ui.node.NodeCoordinator) r0
            androidx.compose.ui.node.NodeCoordinator.m5378access$setMeasurementConstraintsBRTryo0(r0, r6)
            androidx.compose.ui.node.LayoutNode r0 = r5.getLayoutNode()
            androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L3b
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        L2a:
            r3 = r0[r2]
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r3 = r3.getMeasurePassDelegate$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r3.setMeasuredByParent$ui_release(r4)
            int r2 = r2 + 1
            if (r2 < r1) goto L2a
        L3b:
            androidx.compose.ui.node.LayoutNode r0 = r5.getLayoutNode()
            androidx.compose.ui.layout.MeasurePolicy r0 = r0.getMeasurePolicy()
            r1 = r5
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.node.LayoutNode r2 = r5.getLayoutNode()
            java.util.List r2 = r2.getChildMeasurables$ui_release()
            androidx.compose.ui.layout.MeasureResult r6 = r0.mo38measure3p2s80s(r1, r2, r6)
            r5.setMeasureResult$ui_release(r6)
            r5.onMeasured()
            r6 = r5
            androidx.compose.ui.layout.Placeable r6 = (androidx.compose.ui.layout.Placeable) r6
            return r6
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            int r2 = r0.minIntrinsicHeight(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            int r2 = r0.minIntrinsicWidth(r2)
            return r2
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public void performDraw(androidx.compose.ui.graphics.Canvas r7, androidx.compose.ui.graphics.layer.GraphicsLayer r8) {
            r6 = this;
            androidx.compose.ui.node.LayoutNode r0 = r6.getLayoutNode()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            androidx.compose.ui.node.LayoutNode r1 = r6.getLayoutNode()
            androidx.compose.runtime.collection.MutableVector r1 = r1.getZSortedChildren()
            int r2 = r1.getSize()
            if (r2 <= 0) goto L2c
            java.lang.Object[] r1 = r1.getContent()
            r3 = 0
        L1b:
            r4 = r1[r3]
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            boolean r5 = r4.isPlaced()
            if (r5 == 0) goto L28
            r4.draw$ui_release(r7, r8)
        L28:
            int r3 = r3 + 1
            if (r3 < r2) goto L1b
        L2c:
            boolean r8 = r0.getShowLayoutBounds()
            if (r8 == 0) goto L37
            androidx.compose.ui.graphics.Paint r8 = androidx.compose.ui.node.InnerNodeCoordinator.innerBoundsPaint
            r6.drawBorder(r7, r8)
        L37:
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

    @Override // androidx.compose.ui.node.NodeCoordinator
    protected void setLookaheadDelegate(androidx.compose.ui.node.LookaheadDelegate r1) {
            r0 = this;
            r0.lookaheadDelegate = r1
            return
    }
}
