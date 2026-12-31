package androidx.compose.animation;
/* compiled from: RenderInTransitionOverlayNodeElement.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00013B?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f¢\u0006\u0002\u0010\u0010J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020/H\u0016J\f\u00101\u001a\u00020/*\u000202H\u0016R.\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0018\u00010\u001aR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010\t\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00064"}, d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "sharedScope", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "renderInOverlay", "Lkotlin/Function0;", "", "zIndexInOverlay", "", "clipInOverlay", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "(Landroidx/compose/animation/SharedTransitionScopeImpl;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;)V", "getClipInOverlay", "()Lkotlin/jvm/functions/Function2;", "setClipInOverlay", "(Lkotlin/jvm/functions/Function2;)V", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "getLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layerWithRenderer", "Landroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer;", "parentState", "Landroidx/compose/animation/SharedElementInternalState;", "getParentState", "()Landroidx/compose/animation/SharedElementInternalState;", "getRenderInOverlay", "()Lkotlin/jvm/functions/Function0;", "setRenderInOverlay", "(Lkotlin/jvm/functions/Function0;)V", "getSharedScope", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "setSharedScope", "(Landroidx/compose/animation/SharedTransitionScopeImpl;)V", "<set-?>", "getZIndexInOverlay", "()F", "setZIndexInOverlay", "(F)V", "zIndexInOverlay$delegate", "Landroidx/compose/runtime/MutableFloatState;", "onAttach", "", "onDetach", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "LayerWithRenderer", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderInTransitionOverlayNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.modifier.ModifierLocalModifierNode {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> clipInOverlay;
    private androidx.compose.animation.RenderInTransitionOverlayNode.LayerWithRenderer layerWithRenderer;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> renderInOverlay;
    private androidx.compose.animation.SharedTransitionScopeImpl sharedScope;
    private final androidx.compose.runtime.MutableFloatState zIndexInOverlay$delegate;

    /* compiled from: RenderInTransitionOverlayNodeElement.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer;", "Landroidx/compose/animation/LayerRenderer;", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/animation/RenderInTransitionOverlayNode;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "getLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentState", "Landroidx/compose/animation/SharedElementInternalState;", "getParentState", "()Landroidx/compose/animation/SharedElementInternalState;", "zIndex", "", "getZIndex", "()F", "drawInOverlay", "", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class LayerWithRenderer implements androidx.compose.animation.LayerRenderer {
        private final androidx.compose.ui.graphics.layer.GraphicsLayer layer;
        final /* synthetic */ androidx.compose.animation.RenderInTransitionOverlayNode this$0;

        public LayerWithRenderer(androidx.compose.animation.RenderInTransitionOverlayNode r1, androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.layer = r2
                return
        }

        @Override // androidx.compose.animation.LayerRenderer
        public void drawInOverlay(androidx.compose.ui.graphics.drawscope.DrawScope r9) {
                r8 = this;
                androidx.compose.animation.RenderInTransitionOverlayNode r0 = r8.this$0
                kotlin.jvm.functions.Function0 r0 = r0.getRenderInOverlay()
                java.lang.Object r0 = r0.invoke()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto Ld5
                androidx.compose.animation.RenderInTransitionOverlayNode r0 = r8.this$0
                androidx.compose.animation.SharedTransitionScopeImpl r1 = r0.getSharedScope()
                androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getRoot$animation_release()
                r2 = r0
                androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
                androidx.compose.ui.layout.LayoutCoordinates r3 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutCoordinates(r2)
                androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
                long r4 = r4.m3615getZeroF1C5BW0()
                long r3 = r1.mo5184localPositionOfR5De75A(r3, r4)
                float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
                float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
                kotlin.jvm.functions.Function2 r0 = r0.getClipInOverlay()
                androidx.compose.ui.unit.LayoutDirection r4 = r9.getLayoutDirection()
                androidx.compose.ui.unit.Density r2 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r2)
                java.lang.Object r0 = r0.invoke(r4, r2)
                androidx.compose.ui.graphics.Path r0 = (androidx.compose.ui.graphics.Path) r0
                if (r0 == 0) goto La8
                androidx.compose.ui.graphics.ClipOp$Companion r2 = androidx.compose.ui.graphics.ClipOp.Companion
                int r2 = r2.m3829getIntersectrtfAjoo()
                androidx.compose.ui.graphics.drawscope.DrawContext r4 = r9.getDrawContext()
                long r5 = r4.mo4317getSizeNHjbRc()
                androidx.compose.ui.graphics.Canvas r7 = r4.getCanvas()
                r7.save()
                androidx.compose.ui.graphics.drawscope.DrawTransform r7 = r4.getTransform()     // Catch: java.lang.Throwable -> L9c
                r7.mo4319clipPathmtrdDE(r0, r2)     // Catch: java.lang.Throwable -> L9c
                androidx.compose.ui.graphics.drawscope.DrawContext r0 = r9.getDrawContext()     // Catch: java.lang.Throwable -> L9c
                androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()     // Catch: java.lang.Throwable -> L9c
                r0.translate(r1, r3)     // Catch: java.lang.Throwable -> L9c
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r8.layer     // Catch: java.lang.Throwable -> L8d
                androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r9, r0)     // Catch: java.lang.Throwable -> L8d
                androidx.compose.ui.graphics.drawscope.DrawContext r9 = r9.getDrawContext()     // Catch: java.lang.Throwable -> L9c
                androidx.compose.ui.graphics.drawscope.DrawTransform r9 = r9.getTransform()     // Catch: java.lang.Throwable -> L9c
                float r0 = -r1
                float r1 = -r3
                r9.translate(r0, r1)     // Catch: java.lang.Throwable -> L9c
                androidx.compose.ui.graphics.Canvas r9 = r4.getCanvas()
                r9.restore()
                r4.mo4318setSizeuvyYCjk(r5)
                goto Ld5
            L8d:
                r0 = move-exception
                androidx.compose.ui.graphics.drawscope.DrawContext r9 = r9.getDrawContext()     // Catch: java.lang.Throwable -> L9c
                androidx.compose.ui.graphics.drawscope.DrawTransform r9 = r9.getTransform()     // Catch: java.lang.Throwable -> L9c
                float r1 = -r1
                float r2 = -r3
                r9.translate(r1, r2)     // Catch: java.lang.Throwable -> L9c
                throw r0     // Catch: java.lang.Throwable -> L9c
            L9c:
                r9 = move-exception
                androidx.compose.ui.graphics.Canvas r0 = r4.getCanvas()
                r0.restore()
                r4.mo4318setSizeuvyYCjk(r5)
                throw r9
            La8:
                androidx.compose.ui.graphics.drawscope.DrawContext r0 = r9.getDrawContext()
                androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()
                r0.translate(r1, r3)
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r8.layer     // Catch: java.lang.Throwable -> Lc6
                androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r9, r0)     // Catch: java.lang.Throwable -> Lc6
                androidx.compose.ui.graphics.drawscope.DrawContext r9 = r9.getDrawContext()
                androidx.compose.ui.graphics.drawscope.DrawTransform r9 = r9.getTransform()
                float r0 = -r1
                float r1 = -r3
                r9.translate(r0, r1)
                goto Ld5
            Lc6:
                r0 = move-exception
                androidx.compose.ui.graphics.drawscope.DrawContext r9 = r9.getDrawContext()
                androidx.compose.ui.graphics.drawscope.DrawTransform r9 = r9.getTransform()
                float r1 = -r1
                float r2 = -r3
                r9.translate(r1, r2)
                throw r0
            Ld5:
                return
        }

        public final androidx.compose.ui.graphics.layer.GraphicsLayer getLayer() {
                r1 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.layer
                return r0
        }

        @Override // androidx.compose.animation.LayerRenderer
        public androidx.compose.animation.SharedElementInternalState getParentState() {
                r1 = this;
                androidx.compose.animation.RenderInTransitionOverlayNode r0 = r1.this$0
                androidx.compose.animation.SharedElementInternalState r0 = r0.getParentState()
                return r0
        }

        @Override // androidx.compose.animation.LayerRenderer
        public float getZIndex() {
                r1 = this;
                androidx.compose.animation.RenderInTransitionOverlayNode r0 = r1.this$0
                float r0 = r0.getZIndexInOverlay()
                return r0
        }
    }

    static {
            return
    }

    public RenderInTransitionOverlayNode(androidx.compose.animation.SharedTransitionScopeImpl r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2, float r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r4) {
            r0 = this;
            r0.<init>()
            r0.sharedScope = r1
            r0.renderInOverlay = r2
            r0.clipInOverlay = r4
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r3)
            r0.zIndexInOverlay$delegate = r1
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r10) {
            r9 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r7 = r9.getLayer()
            if (r7 == 0) goto L2c
            r8 = r10
            androidx.compose.ui.graphics.drawscope.DrawScope r8 = (androidx.compose.ui.graphics.drawscope.DrawScope) r8
            androidx.compose.animation.RenderInTransitionOverlayNode$draw$1 r0 = new androidx.compose.animation.RenderInTransitionOverlayNode$draw$1
            r0.<init>(r10)
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 1
            r6 = 0
            r2 = 0
            r0 = r8
            r1 = r7
            androidx.compose.ui.graphics.drawscope.DrawScope.m4394recordJVtK1S4$default(r0, r1, r2, r4, r5, r6)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r10 = r9.renderInOverlay
            java.lang.Object r10 = r10.invoke()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L2b
            androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r8, r7)
        L2b:
            return
        L2c:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Error: layer never initialized"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> getClipInOverlay() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r0 = r1.clipInOverlay
            return r0
    }

    public final androidx.compose.ui.graphics.layer.GraphicsLayer getLayer() {
            r1 = this;
            androidx.compose.animation.RenderInTransitionOverlayNode$LayerWithRenderer r0 = r1.layerWithRenderer
            if (r0 == 0) goto L9
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.getLayer()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final androidx.compose.animation.SharedElementInternalState getParentState() {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.animation.SharedContentNodeKt.getModifierLocalSharedElementInternalState()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            java.lang.Object r0 = r1.getCurrent(r0)
            androidx.compose.animation.SharedElementInternalState r0 = (androidx.compose.animation.SharedElementInternalState) r0
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getRenderInOverlay() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.renderInOverlay
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScopeImpl getSharedScope() {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r1.sharedScope
            return r0
    }

    public final float getZIndexInOverlay() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.zIndexInOverlay$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r3 = this;
            androidx.compose.animation.RenderInTransitionOverlayNode$LayerWithRenderer r0 = new androidx.compose.animation.RenderInTransitionOverlayNode$LayerWithRenderer
            r1 = r3
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.graphics.GraphicsContext r1 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r1.createGraphicsLayer()
            r0.<init>(r3, r1)
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r3.sharedScope
            r2 = r0
            androidx.compose.animation.LayerRenderer r2 = (androidx.compose.animation.LayerRenderer) r2
            r1.onLayerRendererCreated$animation_release(r2)
            r3.layerWithRenderer = r0
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r3 = this;
            androidx.compose.animation.RenderInTransitionOverlayNode$LayerWithRenderer r0 = r3.layerWithRenderer
            if (r0 == 0) goto L1a
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r3.sharedScope
            r2 = r0
            androidx.compose.animation.LayerRenderer r2 = (androidx.compose.animation.LayerRenderer) r2
            r1.onLayerRendererRemoved$animation_release(r2)
            r1 = r3
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.graphics.GraphicsContext r1 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.getLayer()
            r1.releaseGraphicsLayer(r0)
        L1a:
            return
    }

    public final void setClipInOverlay(kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r1) {
            r0 = this;
            r0.clipInOverlay = r1
            return
    }

    public final void setRenderInOverlay(kotlin.jvm.functions.Function0<java.lang.Boolean> r1) {
            r0 = this;
            r0.renderInOverlay = r1
            return
    }

    public final void setSharedScope(androidx.compose.animation.SharedTransitionScopeImpl r1) {
            r0 = this;
            r0.sharedScope = r1
            return
    }

    public final void setZIndexInOverlay(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.zIndexInOverlay$delegate
            r0.setFloatValue(r2)
            return
    }
}
