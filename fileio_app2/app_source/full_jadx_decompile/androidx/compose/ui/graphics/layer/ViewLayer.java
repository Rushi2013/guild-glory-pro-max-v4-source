package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsViewLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$H\u0014J\b\u0010%\u001a\u00020\u0016H\u0016J\b\u0010&\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\u0016H\u0016J0\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+H\u0014J9\u0010/\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010!2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017J\u0010\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u001bR$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Landroidx/compose/ui/graphics/layer/ViewLayer;", "Landroid/view/View;", "ownerView", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasDrawScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "(Landroid/view/View;Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "value", "", "canUseCompositingLayer", "getCanUseCompositingLayer$ui_graphics_release", "()Z", "setCanUseCompositingLayer$ui_graphics_release", "(Z)V", "getCanvasHolder", "()Landroidx/compose/ui/graphics/CanvasHolder;", "density", "Landroidx/compose/ui/unit/Density;", "drawBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "isInvalidated", "setInvalidated", "layerOutline", "Landroid/graphics/Outline;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getOwnerView", "()Landroid/view/View;", "parentLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "forceLayout", "hasOverlappingRendering", "invalidate", "onLayout", "changed", "l", "", "t", "r", "b", "setDrawParams", "setLayerOutline", "outline", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ViewLayer extends android.view.View {
    public static final androidx.compose.ui.graphics.layer.ViewLayer.Companion Companion = null;
    private static final android.view.ViewOutlineProvider LayerOutlineProvider = null;
    private boolean canUseCompositingLayer;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope;
    private final androidx.compose.ui.graphics.CanvasHolder canvasHolder;
    private androidx.compose.ui.unit.Density density;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> drawBlock;
    private boolean isInvalidated;
    private android.graphics.Outline layerOutline;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private final android.view.View ownerView;
    private androidx.compose.ui.graphics.layer.GraphicsLayer parentLayer;

    /* compiled from: GraphicsViewLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/graphics/layer/ViewLayer$Companion;", "", "()V", "LayerOutlineProvider", "Landroid/view/ViewOutlineProvider;", "getLayerOutlineProvider$ui_graphics_release", "()Landroid/view/ViewOutlineProvider;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final android.view.ViewOutlineProvider getLayerOutlineProvider$ui_graphics_release() {
                r1 = this;
                android.view.ViewOutlineProvider r0 = androidx.compose.ui.graphics.layer.ViewLayer.access$getLayerOutlineProvider$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.layer.ViewLayer$Companion r0 = new androidx.compose.ui.graphics.layer.ViewLayer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.layer.ViewLayer.Companion = r0
            androidx.compose.ui.graphics.layer.ViewLayer$Companion$LayerOutlineProvider$1 r0 = new androidx.compose.ui.graphics.layer.ViewLayer$Companion$LayerOutlineProvider$1
            r0.<init>()
            android.view.ViewOutlineProvider r0 = (android.view.ViewOutlineProvider) r0
            androidx.compose.ui.graphics.layer.ViewLayer.LayerOutlineProvider = r0
            return
    }

    public ViewLayer(android.view.View r2, androidx.compose.ui.graphics.CanvasHolder r3, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4) {
            r1 = this;
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0)
            r1.ownerView = r2
            r1.canvasHolder = r3
            r1.canvasDrawScope = r4
            android.view.ViewOutlineProvider r2 = androidx.compose.ui.graphics.layer.ViewLayer.LayerOutlineProvider
            r1.setOutlineProvider(r2)
            r2 = 1
            r1.canUseCompositingLayer = r2
            androidx.compose.ui.unit.Density r2 = androidx.compose.ui.graphics.drawscope.DrawContextKt.getDefaultDensity()
            r1.density = r2
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r1.layoutDirection = r2
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl$Companion r2 = androidx.compose.ui.graphics.layer.GraphicsLayerImpl.Companion
            kotlin.jvm.functions.Function1 r2 = r2.getDefaultDrawBlock()
            r1.drawBlock = r2
            r2 = 0
            r1.setWillNotDraw(r2)
            r2 = 0
            r1.setClipBounds(r2)
            return
    }

    public /* synthetic */ ViewLayer(android.view.View r1, androidx.compose.ui.graphics.CanvasHolder r2, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L9
            androidx.compose.ui.graphics.CanvasHolder r2 = new androidx.compose.ui.graphics.CanvasHolder
            r2.<init>()
        L9:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r3.<init>()
        L12:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ android.graphics.Outline access$getLayerOutline$p(androidx.compose.ui.graphics.layer.ViewLayer r0) {
            android.graphics.Outline r0 = r0.layerOutline
            return r0
    }

    public static final /* synthetic */ android.view.ViewOutlineProvider access$getLayerOutlineProvider$cp() {
            android.view.ViewOutlineProvider r0 = androidx.compose.ui.graphics.layer.ViewLayer.LayerOutlineProvider
            return r0
    }

    @Override // android.view.View
    protected void dispatchDraw(android.graphics.Canvas r18) {
            r17 = this;
            r1 = r17
            androidx.compose.ui.graphics.CanvasHolder r0 = r1.canvasHolder
            androidx.compose.ui.graphics.AndroidCanvas r2 = r0.getAndroidCanvas()
            android.graphics.Canvas r2 = r2.getInternalCanvas()
            androidx.compose.ui.graphics.AndroidCanvas r3 = r0.getAndroidCanvas()
            r4 = r18
            r3.setInternalCanvas(r4)
            androidx.compose.ui.graphics.AndroidCanvas r3 = r0.getAndroidCanvas()
            androidx.compose.ui.graphics.Canvas r3 = (androidx.compose.ui.graphics.Canvas) r3
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4 = r1.canvasDrawScope
            androidx.compose.ui.graphics.drawscope.DrawScope r4 = (androidx.compose.ui.graphics.drawscope.DrawScope) r4
            androidx.compose.ui.unit.Density r5 = r1.density
            androidx.compose.ui.unit.LayoutDirection r6 = r1.layoutDirection
            int r7 = r17.getWidth()
            float r7 = (float) r7
            int r8 = r17.getHeight()
            float r8 = (float) r8
            long r7 = androidx.compose.ui.geometry.SizeKt.Size(r7, r8)
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = r1.parentLayer
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r10 = r1.drawBlock
            androidx.compose.ui.graphics.drawscope.DrawContext r11 = r4.getDrawContext()
            androidx.compose.ui.unit.Density r11 = r11.getDensity()
            androidx.compose.ui.graphics.drawscope.DrawContext r12 = r4.getDrawContext()
            androidx.compose.ui.unit.LayoutDirection r12 = r12.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r13 = r4.getDrawContext()
            androidx.compose.ui.graphics.Canvas r13 = r13.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r14 = r4.getDrawContext()
            long r14 = r14.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r16 = r4.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r16.getGraphicsLayer()
            r16 = r2
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r4.getDrawContext()
            r2.setDensity(r5)
            r2.setLayoutDirection(r6)
            r2.setCanvas(r3)
            r2.mo4318setSizeuvyYCjk(r7)
            r2.setGraphicsLayer(r9)
            r3.save()
            r10.invoke(r4)     // Catch: java.lang.Throwable -> L9d
            r3.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r4.getDrawContext()
            r2.setDensity(r11)
            r2.setLayoutDirection(r12)
            r2.setCanvas(r13)
            r2.mo4318setSizeuvyYCjk(r14)
            r2.setGraphicsLayer(r1)
            androidx.compose.ui.graphics.AndroidCanvas r0 = r0.getAndroidCanvas()
            r1 = r16
            r0.setInternalCanvas(r1)
            r0 = 0
            r1 = r17
            r1.isInvalidated = r0
            return
        L9d:
            r0 = move-exception
            r2 = r1
            r1 = r17
            r5 = r0
            r3.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r4.getDrawContext()
            r0.setDensity(r11)
            r0.setLayoutDirection(r12)
            r0.setCanvas(r13)
            r0.mo4318setSizeuvyYCjk(r14)
            r0.setGraphicsLayer(r2)
            throw r5
    }

    @Override // android.view.View
    public void forceLayout() {
            r0 = this;
            return
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
            r1 = this;
            boolean r0 = r1.canUseCompositingLayer
            return r0
    }

    public final androidx.compose.ui.graphics.CanvasHolder getCanvasHolder() {
            r1 = this;
            androidx.compose.ui.graphics.CanvasHolder r0 = r1.canvasHolder
            return r0
    }

    public final android.view.View getOwnerView() {
            r1 = this;
            android.view.View r0 = r1.ownerView
            return r0
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
            r1 = this;
            boolean r0 = r1.canUseCompositingLayer
            return r0
    }

    @Override // android.view.View
    public void invalidate() {
            r1 = this;
            boolean r0 = r1.isInvalidated
            if (r0 != 0) goto La
            r0 = 1
            r1.isInvalidated = r0
            super.invalidate()
        La:
            return
    }

    public final boolean isInvalidated() {
            r1 = this;
            boolean r0 = r1.isInvalidated
            return r0
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean r2) {
            r1 = this;
            boolean r0 = r1.canUseCompositingLayer
            if (r0 == r2) goto L9
            r1.canUseCompositingLayer = r2
            r1.invalidate()
        L9:
            return
    }

    public final void setDrawParams(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r4) {
            r0 = this;
            r0.density = r1
            r0.layoutDirection = r2
            r0.drawBlock = r4
            r0.parentLayer = r3
            return
    }

    public final void setInvalidated(boolean r1) {
            r0 = this;
            r0.isInvalidated = r1
            return
    }

    public final boolean setLayerOutline(android.graphics.Outline r2) {
            r1 = this;
            r1.layerOutline = r2
            androidx.compose.ui.graphics.layer.OutlineUtils r2 = androidx.compose.ui.graphics.layer.OutlineUtils.INSTANCE
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r2.rebuildOutline(r0)
            return r2
    }
}
