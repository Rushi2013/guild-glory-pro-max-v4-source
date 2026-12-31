package androidx.compose.animation;
/* compiled from: SharedContentNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020)H\u0016J\b\u0010+\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J&\u0010-\u001a\u00020.*\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00105J\f\u00106\u001a\u00020)*\u000207H\u0016J&\u00108\u001a\u00020.*\u0002092\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0014\u0010<\u001a\u00020.*\u0002092\u0006\u0010=\u001a\u00020>H\u0002J\f\u0010?\u001a\u00020)*\u00020\u0016H\u0002R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006@"}, d2 = {"Landroidx/compose/animation/SharedBoundsNode;", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "state", "Landroidx/compose/animation/SharedElementInternalState;", "(Landroidx/compose/animation/SharedElementInternalState;)V", "boundsAnimation", "Landroidx/compose/animation/BoundsAnimation;", "getBoundsAnimation", "()Landroidx/compose/animation/BoundsAnimation;", "value", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "setLayer", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "providedValues", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "getProvidedValues", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "rootCoords", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getRootCoords", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "rootLookaheadCoords", "getRootLookaheadCoords", "sharedElement", "Landroidx/compose/animation/SharedElement;", "getSharedElement", "()Landroidx/compose/animation/SharedElement;", "getState", "()Landroidx/compose/animation/SharedElementInternalState;", "setState$animation_release", "isMeasurementApproachInProgress", "", "lookaheadSize", "Landroidx/compose/ui/unit/IntSize;", "isMeasurementApproachInProgress-ozmzZPI", "(J)Z", "onAttach", "", "onDetach", "onReset", "requireLookaheadLayoutCoordinates", "approachMeasure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "approachMeasure-3p2s80s", "(Landroidx/compose/ui/layout/ApproachMeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "measure", "Landroidx/compose/ui/layout/MeasureScope;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "place", "placeable", "Landroidx/compose/ui/layout/Placeable;", "updateCurrentBounds", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SharedBoundsNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.modifier.ModifierLocalModifierNode {
    public static final int $stable = 8;
    private androidx.compose.ui.graphics.layer.GraphicsLayer layer;
    private final androidx.compose.ui.modifier.ModifierLocalMap providedValues;
    private androidx.compose.animation.SharedElementInternalState state;

    static {
            return
    }

    public SharedBoundsNode(androidx.compose.animation.SharedElementInternalState r2) {
            r1 = this;
            r1.<init>()
            r1.state = r2
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.getLayer()
            r1.layer = r0
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.animation.SharedContentNodeKt.getModifierLocalSharedElementInternalState()
            kotlin.Pair r2 = kotlin.TuplesKt.to(r0, r2)
            androidx.compose.ui.modifier.ModifierLocalMap r2 = androidx.compose.ui.modifier.ModifierLocalModifierNodeKt.modifierLocalMapOf(r2)
            r1.providedValues = r2
            return
    }

    public static final /* synthetic */ androidx.compose.animation.BoundsAnimation access$getBoundsAnimation(androidx.compose.animation.SharedBoundsNode r0) {
            androidx.compose.animation.BoundsAnimation r0 = r0.getBoundsAnimation()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$getRootCoords(androidx.compose.animation.SharedBoundsNode r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getRootCoords()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$getRootLookaheadCoords(androidx.compose.animation.SharedBoundsNode r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getRootLookaheadCoords()
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.SharedElement access$getSharedElement(androidx.compose.animation.SharedBoundsNode r0) {
            androidx.compose.animation.SharedElement r0 = r0.getSharedElement()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$requireLookaheadLayoutCoordinates(androidx.compose.animation.SharedBoundsNode r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.requireLookaheadLayoutCoordinates()
            return r0
    }

    public static final /* synthetic */ void access$updateCurrentBounds(androidx.compose.animation.SharedBoundsNode r0, androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0.updateCurrentBounds(r1)
            return
    }

    private final androidx.compose.animation.BoundsAnimation getBoundsAnimation() {
            r1 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r1.state
            androidx.compose.animation.BoundsAnimation r0 = r0.getBoundsAnimation()
            return r0
    }

    private final androidx.compose.ui.layout.LayoutCoordinates getRootCoords() {
            r1 = this;
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r0.getScope()
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getRoot$animation_release()
            return r0
    }

    private final androidx.compose.ui.layout.LayoutCoordinates getRootLookaheadCoords() {
            r1 = this;
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r0.getScope()
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getLookaheadRoot$animation_release()
            return r0
    }

    private final androidx.compose.animation.SharedElement getSharedElement() {
            r1 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r1.state
            androidx.compose.animation.SharedElement r0 = r0.getSharedElement()
            return r0
    }

    private final androidx.compose.ui.layout.MeasureResult place(androidx.compose.ui.layout.MeasureScope r10, androidx.compose.ui.layout.Placeable r11) {
            r9 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r9.state
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = r0.getPlaceHolderSize()
            androidx.compose.ui.layout.LayoutCoordinates r1 = r9.requireLookaheadLayoutCoordinates()
            long r1 = r1.mo5183getSizeYbymL2g()
            int r3 = r11.getWidth()
            int r4 = r11.getHeight()
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r4)
            long r0 = r0.mo108calculateSizeJyjRU_E(r1, r3)
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            androidx.compose.animation.SharedBoundsNode$place$1 r0 = new androidx.compose.animation.SharedBoundsNode$place$1
            r0.<init>(r9, r11)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r5 = 0
            r2 = r10
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r10
    }

    private final androidx.compose.ui.layout.LayoutCoordinates requireLookaheadLayoutCoordinates() {
            r2 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r2.state
            androidx.compose.animation.SharedElement r0 = r0.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r0.getScope()
            r1 = r2
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.layout.LayoutCoordinates r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutCoordinates(r1)
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.toLookaheadCoordinates(r1)
            return r0
    }

    private final void setLayer(androidx.compose.ui.graphics.layer.GraphicsLayer r3) {
            r2 = this;
            if (r3 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.layer
            if (r0 == 0) goto L16
            r1 = r2
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.graphics.GraphicsContext r1 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r1)
            r1.releaseGraphicsLayer(r0)
            goto L16
        L11:
            androidx.compose.animation.SharedElementInternalState r0 = r2.state
            r0.setLayer(r3)
        L16:
            r2.layer = r3
            return
    }

    private final void updateCurrentBounds(androidx.compose.ui.layout.LayoutCoordinates r7) {
            r6 = this;
            androidx.compose.animation.SharedElement r0 = r6.getSharedElement()
            androidx.compose.ui.layout.LayoutCoordinates r1 = r6.getRootCoords()
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            long r1 = r1.mo5184localPositionOfR5De75A(r7, r2)
            long r3 = r7.mo5183getSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            float r3 = (float) r3
            long r4 = r7.mo5183getSizeYbymL2g()
            int r7 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            float r7 = (float) r7
            long r3 = androidx.compose.ui.geometry.SizeKt.Size(r3, r7)
            androidx.compose.ui.geometry.Rect r7 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r1, r3)
            r0.setCurrentBounds(r7)
            return
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s  reason: not valid java name */
    public androidx.compose.ui.layout.MeasureResult mo103approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope r3, androidx.compose.ui.layout.Measurable r4, long r5) {
            r2 = this;
            androidx.compose.animation.SharedElement r0 = r2.getSharedElement()
            boolean r0 = r0.getFoundMatch()
            if (r0 != 0) goto Lb
            goto L79
        Lb:
            androidx.compose.animation.BoundsAnimation r0 = r2.getBoundsAnimation()
            androidx.compose.ui.geometry.Rect r0 = r0.getValue()
            if (r0 != 0) goto L1d
            androidx.compose.animation.SharedElement r0 = r2.getSharedElement()
            androidx.compose.ui.geometry.Rect r0 = r0.getCurrentBounds()
        L1d:
            if (r0 == 0) goto L79
            long r5 = r0.m3632getSizeNHjbRc()
            long r5 = androidx.compose.ui.unit.IntSizeKt.m6477roundToIntSizeuvyYCjk(r5)
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r6) goto L46
            if (r5 == r6) goto L46
            androidx.compose.ui.unit.Constraints$Companion r6 = androidx.compose.ui.unit.Constraints.Companion
            r1 = 0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r1)
            long r5 = r6.m6262fixedJhjzzOo(r0, r5)
            goto L79
        L46:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error: Infinite width/height is invalid. animated bounds: "
            r3.<init>(r4)
            androidx.compose.animation.BoundsAnimation r4 = r2.getBoundsAnimation()
            androidx.compose.ui.geometry.Rect r4 = r4.getValue()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = ", current bounds: "
            java.lang.StringBuilder r3 = r3.append(r4)
            androidx.compose.animation.SharedElement r4 = r2.getSharedElement()
            androidx.compose.ui.geometry.Rect r4 = r4.getCurrentBounds()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L79:
            androidx.compose.ui.layout.Placeable r4 = r4.mo5175measureBRTryo0(r5)
            androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
            androidx.compose.ui.layout.MeasureResult r3 = r2.place(r3, r4)
            return r3
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r10) {
            r9 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r9.state
            androidx.compose.animation.SharedTransitionScope$OverlayClip r1 = r0.getOverlayClip()
            androidx.compose.animation.SharedElementInternalState r2 = r9.state
            androidx.compose.animation.SharedTransitionScope$SharedContentState r2 = r2.getUserState()
            androidx.compose.animation.SharedElement r3 = r9.getSharedElement()
            androidx.compose.ui.geometry.Rect r3 = r3.getCurrentBounds()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.ui.unit.LayoutDirection r4 = r10.getLayoutDirection()
            r5 = r9
            androidx.compose.ui.node.DelegatableNode r5 = (androidx.compose.ui.node.DelegatableNode) r5
            androidx.compose.ui.unit.Density r5 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r5)
            androidx.compose.ui.graphics.Path r1 = r1.getClipPath(r2, r3, r4, r5)
            r0.setClipPathInOverlay$animation_release(r1)
            androidx.compose.animation.SharedElementInternalState r0 = r9.state
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.getLayer()
            if (r0 == 0) goto L51
            r8 = r10
            androidx.compose.ui.graphics.drawscope.DrawScope r8 = (androidx.compose.ui.graphics.drawscope.DrawScope) r8
            androidx.compose.animation.SharedBoundsNode$draw$1 r1 = new androidx.compose.animation.SharedBoundsNode$draw$1
            r1.<init>(r10, r9)
            r5 = r1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 1
            r7 = 0
            r3 = 0
            r1 = r8
            r2 = r0
            androidx.compose.ui.graphics.drawscope.DrawScope.m4394recordJVtK1S4$default(r1, r2, r3, r5, r6, r7)
            androidx.compose.animation.SharedElementInternalState r10 = r9.state
            boolean r10 = r10.getShouldRenderInPlace()
            if (r10 == 0) goto L50
            androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r8, r0)
        L50:
            return
        L51:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Error: Layer is null when accessed for shared bounds/element : "
            r10.<init>(r0)
            androidx.compose.animation.SharedElement r0 = r9.getSharedElement()
            java.lang.Object r0 = r0.getKey()
            java.lang.StringBuilder r10 = r10.append(r0)
            java.lang.String r0 = ",target: "
            java.lang.StringBuilder r10 = r10.append(r0)
            androidx.compose.animation.SharedElementInternalState r0 = r9.state
            androidx.compose.animation.BoundsAnimation r0 = r0.getBoundsAnimation()
            boolean r0 = r0.getTarget()
            java.lang.StringBuilder r10 = r10.append(r0)
            java.lang.String r0 = ", is attached: "
            java.lang.StringBuilder r10 = r10.append(r0)
            boolean r0 = r9.isAttached()
            java.lang.StringBuilder r10 = r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r0.<init>(r10)
            throw r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public androidx.compose.ui.modifier.ModifierLocalMap getProvidedValues() {
            r1 = this;
            androidx.compose.ui.modifier.ModifierLocalMap r0 = r1.providedValues
            return r0
    }

    public final androidx.compose.animation.SharedElementInternalState getState() {
            r1 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI  reason: not valid java name */
    public boolean mo104isMeasurementApproachInProgressozmzZPI(long r1) {
            r0 = this;
            androidx.compose.animation.SharedElement r1 = r0.getSharedElement()
            boolean r1 = r1.getFoundMatch()
            if (r1 == 0) goto L1c
            androidx.compose.animation.SharedElementInternalState r1 = r0.state
            androidx.compose.animation.SharedElement r1 = r1.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r1.getScope()
            boolean r1 = r1.isTransitionActive()
            if (r1 == 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            return r1
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r10 = r9.getWidth()
            float r10 = (float) r10
            int r11 = r9.getHeight()
            float r11 = (float) r11
            long r10 = androidx.compose.ui.geometry.SizeKt.Size(r10, r11)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.animation.SharedBoundsNode$measure$1 r0 = new androidx.compose.animation.SharedBoundsNode$measure$1
            r0.<init>(r9, r7, r10)
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            super.onAttach()
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.animation.SharedContentNodeKt.getModifierLocalSharedElementInternalState()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            androidx.compose.animation.SharedElementInternalState r1 = r2.state
            r2.provide(r0, r1)
            androidx.compose.animation.SharedElementInternalState r0 = r2.state
            androidx.compose.ui.modifier.ProvidableModifierLocal r1 = androidx.compose.animation.SharedContentNodeKt.getModifierLocalSharedElementInternalState()
            androidx.compose.ui.modifier.ModifierLocal r1 = (androidx.compose.ui.modifier.ModifierLocal) r1
            java.lang.Object r1 = r2.getCurrent(r1)
            androidx.compose.animation.SharedElementInternalState r1 = (androidx.compose.animation.SharedElementInternalState) r1
            r0.setParentState(r1)
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.graphics.GraphicsContext r0 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r0)
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.createGraphicsLayer()
            r2.setLayer(r0)
            androidx.compose.animation.SharedElementInternalState r0 = r2.state
            androidx.compose.animation.SharedBoundsNode$onAttach$1 r1 = new androidx.compose.animation.SharedBoundsNode$onAttach$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.setLookaheadCoords(r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r2 = this;
            super.onDetach()
            r0 = 0
            r2.setLayer(r0)
            androidx.compose.animation.SharedElementInternalState r1 = r2.state
            r1.setParentState(r0)
            androidx.compose.animation.SharedElementInternalState r0 = r2.state
            androidx.compose.animation.SharedBoundsNode$onDetach$1 r1 = androidx.compose.animation.SharedBoundsNode$onDetach$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.setLookaheadCoords(r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onReset() {
            r2 = this;
            super.onReset()
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.layer
            if (r0 == 0) goto L11
            r1 = r2
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.graphics.GraphicsContext r1 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r1)
            r1.releaseGraphicsLayer(r0)
        L11:
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.graphics.GraphicsContext r0 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r0)
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.createGraphicsLayer()
            r2.setLayer(r0)
            return
    }

    public final void setState$animation_release(androidx.compose.animation.SharedElementInternalState r2) {
            r1 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r1.state
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L3d
            r1.state = r2
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto L3d
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.animation.SharedContentNodeKt.getModifierLocalSharedElementInternalState()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            r1.provide(r0, r2)
            androidx.compose.animation.SharedElementInternalState r2 = r1.state
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.animation.SharedContentNodeKt.getModifierLocalSharedElementInternalState()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            java.lang.Object r0 = r1.getCurrent(r0)
            androidx.compose.animation.SharedElementInternalState r0 = (androidx.compose.animation.SharedElementInternalState) r0
            r2.setParentState(r0)
            androidx.compose.animation.SharedElementInternalState r2 = r1.state
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.layer
            r2.setLayer(r0)
            androidx.compose.animation.SharedElementInternalState r2 = r1.state
            androidx.compose.animation.SharedBoundsNode$state$1 r0 = new androidx.compose.animation.SharedBoundsNode$state$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r2.setLookaheadCoords(r0)
        L3d:
            return
    }
}
