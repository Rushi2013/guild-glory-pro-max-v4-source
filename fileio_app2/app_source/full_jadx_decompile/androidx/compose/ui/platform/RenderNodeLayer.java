package androidx.compose.ui.platform;
/* compiled from: RenderNodeLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0002UVBU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00128\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0002\u0010\u0010J\u0010\u0010/\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\b\u00100\u001a\u00020\rH\u0016J\u001a\u00101\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u00102\u001a\u00020\rH\u0016J\u001a\u00103\u001a\u00020\r2\u0006\u00104\u001a\u000205H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001a\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020:H\u0016ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0014H\u0016J\"\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020:2\u0006\u0010@\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u001a\u0010E\u001a\u00020\r2\u0006\u00109\u001a\u00020FH\u0016ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020KH\u0016ø\u0001\u0000¢\u0006\u0004\bL\u0010HJP\u0010M\u001a\u00020\r28\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0016J\u001a\u0010N\u001a\u00020\r2\u0006\u00104\u001a\u000205H\u0016ø\u0001\u0000¢\u0006\u0004\bO\u00107J\b\u0010P\u001a\u00020\rH\u0002J\b\u0010Q\u001a\u00020\rH\u0016J\u0010\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020TH\u0016R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u0005\u001a6\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001dR\u000e\u0010)\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010,\u001a\u00020-X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "drawBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "", "invalidateParentLayer", "Lkotlin/Function0;", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "drawnWithZ", "", "isDestroyed", "value", "isDirty", "setDirty", "(Z)V", "layerId", "", "getLayerId", "()J", "matrixCache", "Landroidx/compose/ui/platform/LayerMatrixCache;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "mutatedFields", "", "outlineResolver", "Landroidx/compose/ui/platform/OutlineResolver;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "ownerViewId", "getOwnerViewId", "renderNode", "softwareLayerPaint", "Landroidx/compose/ui/graphics/Paint;", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "J", "clipRenderNode", "destroy", "drawLayer", "invalidate", "inverseTransform", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "inverseTransform-58bKbWc", "([F)V", "isInLayer", "position", "Landroidx/compose/ui/geometry/Offset;", "isInLayer-k-4lQ0M", "(J)Z", "mapBounds", "rect", "Landroidx/compose/ui/geometry/MutableRect;", "inverse", "mapOffset", "point", "mapOffset-8S9VItk", "(JZ)J", "move", "Landroidx/compose/ui/unit/IntOffset;", "move--gyyYBs", "(J)V", "resize", "size", "Landroidx/compose/ui/unit/IntSize;", "resize-ozmzZPI", "reuseLayer", "transform", "transform-58bKbWc", "triggerRepaint", "updateDisplayList", "updateLayerProperties", "scope", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Companion", "UniqueDrawingIdApi29", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderNodeLayer implements androidx.compose.ui.node.OwnedLayer, androidx.compose.ui.layout.GraphicLayerInfo {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.RenderNodeLayer.Companion Companion = null;
    private static final kotlin.jvm.functions.Function2<androidx.compose.ui.platform.DeviceRenderNode, android.graphics.Matrix, kotlin.Unit> getMatrix = null;
    private final androidx.compose.ui.graphics.CanvasHolder canvasHolder;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> drawBlock;
    private boolean drawnWithZ;
    private kotlin.jvm.functions.Function0<kotlin.Unit> invalidateParentLayer;
    private boolean isDestroyed;
    private boolean isDirty;
    private final androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> matrixCache;
    private int mutatedFields;
    private final androidx.compose.ui.platform.OutlineResolver outlineResolver;
    private final androidx.compose.ui.platform.AndroidComposeView ownerView;
    private final androidx.compose.ui.platform.DeviceRenderNode renderNode;
    private androidx.compose.ui.graphics.Paint softwareLayerPaint;
    private long transformOrigin;

    /* compiled from: RenderNodeLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer$Companion;", "", "()V", "getMatrix", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroid/graphics/Matrix;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    /* compiled from: RenderNodeLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer$UniqueDrawingIdApi29;", "", "()V", "getUniqueDrawingId", "", "view", "Landroid/view/View;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class UniqueDrawingIdApi29 {
        public static final androidx.compose.ui.platform.RenderNodeLayer.UniqueDrawingIdApi29 INSTANCE = null;

        static {
                androidx.compose.ui.platform.RenderNodeLayer$UniqueDrawingIdApi29 r0 = new androidx.compose.ui.platform.RenderNodeLayer$UniqueDrawingIdApi29
                r0.<init>()
                androidx.compose.ui.platform.RenderNodeLayer.UniqueDrawingIdApi29.INSTANCE = r0
                return
        }

        private UniqueDrawingIdApi29() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final long getUniqueDrawingId(android.view.View r2) {
                long r0 = r2.getUniqueDrawingId()
                return r0
        }
    }

    static {
            androidx.compose.ui.platform.RenderNodeLayer$Companion r0 = new androidx.compose.ui.platform.RenderNodeLayer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.RenderNodeLayer.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.RenderNodeLayer.$stable = r0
            androidx.compose.ui.platform.RenderNodeLayer$Companion$getMatrix$1 r0 = androidx.compose.ui.platform.RenderNodeLayer$Companion$getMatrix$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.platform.RenderNodeLayer.getMatrix = r0
            return
    }

    public RenderNodeLayer(androidx.compose.ui.platform.AndroidComposeView r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.ownerView = r1
            r0.drawBlock = r2
            r0.invalidateParentLayer = r3
            androidx.compose.ui.platform.OutlineResolver r2 = new androidx.compose.ui.platform.OutlineResolver
            r2.<init>()
            r0.outlineResolver = r2
            androidx.compose.ui.platform.LayerMatrixCache r2 = new androidx.compose.ui.platform.LayerMatrixCache
            kotlin.jvm.functions.Function2<androidx.compose.ui.platform.DeviceRenderNode, android.graphics.Matrix, kotlin.Unit> r3 = androidx.compose.ui.platform.RenderNodeLayer.getMatrix
            r2.<init>(r3)
            r0.matrixCache = r2
            androidx.compose.ui.graphics.CanvasHolder r2 = new androidx.compose.ui.graphics.CanvasHolder
            r2.<init>()
            r0.canvasHolder = r2
            androidx.compose.ui.graphics.TransformOrigin$Companion r2 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r2 = r2.m4231getCenterSzJe1aQ()
            r0.transformOrigin = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 < r3) goto L36
            androidx.compose.ui.platform.RenderNodeApi29 r2 = new androidx.compose.ui.platform.RenderNodeApi29
            r2.<init>(r1)
            androidx.compose.ui.platform.DeviceRenderNode r2 = (androidx.compose.ui.platform.DeviceRenderNode) r2
            goto L3d
        L36:
            androidx.compose.ui.platform.RenderNodeApi23 r2 = new androidx.compose.ui.platform.RenderNodeApi23
            r2.<init>(r1)
            androidx.compose.ui.platform.DeviceRenderNode r2 = (androidx.compose.ui.platform.DeviceRenderNode) r2
        L3d:
            r1 = 1
            r2.setHasOverlappingRendering(r1)
            r1 = 0
            r2.setClipToBounds(r1)
            r0.renderNode = r2
            return
    }

    private final void clipRenderNode(androidx.compose.ui.graphics.Canvas r2) {
            r1 = this;
            androidx.compose.ui.platform.DeviceRenderNode r0 = r1.renderNode
            boolean r0 = r0.getClipToOutline()
            if (r0 != 0) goto L10
            androidx.compose.ui.platform.DeviceRenderNode r0 = r1.renderNode
            boolean r0 = r0.getClipToBounds()
            if (r0 == 0) goto L15
        L10:
            androidx.compose.ui.platform.OutlineResolver r0 = r1.outlineResolver
            r0.clipToOutline(r2)
        L15:
            return
    }

    private final void setDirty(boolean r3) {
            r2 = this;
            boolean r0 = r2.isDirty
            if (r3 == r0) goto Le
            r2.isDirty = r3
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r1 = r2
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            r0.notifyLayerIsDirty$ui_release(r1, r3)
        Le:
            return
    }

    private final void triggerRepaint() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto Le
            androidx.compose.ui.platform.WrapperRenderNodeLayerHelperMethods r0 = androidx.compose.ui.platform.WrapperRenderNodeLayerHelperMethods.INSTANCE
            androidx.compose.ui.platform.AndroidComposeView r1 = r2.ownerView
            r0.onDescendantInvalidated(r1)
            goto L13
        Le:
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r0.invalidate()
        L13:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void destroy() {
            r2 = this;
            androidx.compose.ui.platform.DeviceRenderNode r0 = r2.renderNode
            boolean r0 = r0.getHasDisplayList()
            if (r0 == 0) goto Ld
            androidx.compose.ui.platform.DeviceRenderNode r0 = r2.renderNode
            r0.discardDisplayList()
        Ld:
            r0 = 0
            r2.drawBlock = r0
            r2.invalidateParentLayer = r0
            r0 = 1
            r2.isDestroyed = r0
            r0 = 0
            r2.setDirty(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r0.requestClearInvalidObservations()
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r1 = r2
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            r0.recycle$ui_release(r1)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void drawLayer(androidx.compose.ui.graphics.Canvas r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10) {
            r8 = this;
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r9)
            boolean r10 = r0.isHardwareAccelerated()
            r6 = 0
            if (r10 == 0) goto L2e
            r8.updateDisplayList()
            androidx.compose.ui.platform.DeviceRenderNode r10 = r8.renderNode
            float r10 = r10.getElevation()
            r1 = 0
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 <= 0) goto L1a
            r6 = 1
        L1a:
            r8.drawnWithZ = r6
            if (r6 == 0) goto L21
            r9.enableZ()
        L21:
            androidx.compose.ui.platform.DeviceRenderNode r10 = r8.renderNode
            r10.drawInto(r0)
            boolean r10 = r8.drawnWithZ
            if (r10 == 0) goto L95
            r9.disableZ()
            goto L95
        L2e:
            androidx.compose.ui.platform.DeviceRenderNode r10 = r8.renderNode
            int r10 = r10.getLeft()
            float r10 = (float) r10
            androidx.compose.ui.platform.DeviceRenderNode r1 = r8.renderNode
            int r1 = r1.getTop()
            float r7 = (float) r1
            androidx.compose.ui.platform.DeviceRenderNode r1 = r8.renderNode
            int r1 = r1.getRight()
            float r3 = (float) r1
            androidx.compose.ui.platform.DeviceRenderNode r1 = r8.renderNode
            int r1 = r1.getBottom()
            float r4 = (float) r1
            androidx.compose.ui.platform.DeviceRenderNode r1 = r8.renderNode
            float r1 = r1.getAlpha()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L73
            androidx.compose.ui.graphics.Paint r1 = r8.softwareLayerPaint
            if (r1 != 0) goto L60
            androidx.compose.ui.graphics.Paint r1 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            r8.softwareLayerPaint = r1
        L60:
            androidx.compose.ui.platform.DeviceRenderNode r2 = r8.renderNode
            float r2 = r2.getAlpha()
            r1.setAlpha(r2)
            android.graphics.Paint r5 = r1.asFrameworkPaint()
            r1 = r10
            r2 = r7
            r0.saveLayer(r1, r2, r3, r4, r5)
            goto L76
        L73:
            r9.save()
        L76:
            r9.translate(r10, r7)
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r10 = r8.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r0 = r8.renderNode
            float[] r10 = r10.m5543calculateMatrixGrdbGEg(r0)
            r9.mo3695concat58bKbWc(r10)
            r8.clipRenderNode(r9)
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r10 = r8.drawBlock
            if (r10 == 0) goto L8f
            r0 = 0
            r10.invoke(r9, r0)
        L8f:
            r9.restore()
            r8.setDirty(r6)
        L95:
            return
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getLayerId() {
            r2 = this;
            androidx.compose.ui.platform.DeviceRenderNode r0 = r2.renderNode
            long r0 = r0.getUniqueId()
            return r0
    }

    public final androidx.compose.ui.platform.AndroidComposeView getOwnerView() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.ownerView
            return r0
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getOwnerViewId() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lf
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            android.view.View r0 = (android.view.View) r0
            long r0 = androidx.compose.ui.platform.RenderNodeLayer.UniqueDrawingIdApi29.getUniqueDrawingId(r0)
            goto L11
        Lf:
            r0 = -1
        L11:
            return r0
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void invalidate() {
            r1 = this;
            boolean r0 = r1.isDirty
            if (r0 != 0) goto L11
            boolean r0 = r1.isDestroyed
            if (r0 != 0) goto L11
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.ownerView
            r0.invalidate()
            r0 = 1
            r1.setDirty(r0)
        L11:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: inverseTransform-58bKbWc */
    public void mo5457inverseTransform58bKbWc(float[] r3) {
            r2 = this;
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r0 = r2.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r1 = r2.renderNode
            float[] r0 = r0.m5542calculateInverseMatrixbWbORWo(r1)
            if (r0 == 0) goto Ld
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r3, r0)
        Ld:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: isInLayer-k-4lQ0M */
    public boolean mo5458isInLayerk4lQ0M(long r5) {
            r4 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            androidx.compose.ui.platform.DeviceRenderNode r2 = r4.renderNode
            boolean r2 = r2.getClipToBounds()
            r3 = 1
            if (r2 == 0) goto L33
            r5 = 0
            int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r6 > 0) goto L31
            androidx.compose.ui.platform.DeviceRenderNode r6 = r4.renderNode
            int r6 = r6.getWidth()
            float r6 = (float) r6
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 >= 0) goto L31
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L31
            androidx.compose.ui.platform.DeviceRenderNode r5 = r4.renderNode
            int r5 = r5.getHeight()
            float r5 = (float) r5
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 >= 0) goto L31
            goto L32
        L31:
            r3 = 0
        L32:
            return r3
        L33:
            androidx.compose.ui.platform.DeviceRenderNode r0 = r4.renderNode
            boolean r0 = r0.getClipToOutline()
            if (r0 == 0) goto L42
            androidx.compose.ui.platform.OutlineResolver r0 = r4.outlineResolver
            boolean r5 = r0.m5565isInOutlinek4lQ0M(r5)
            return r5
        L42:
            return r3
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void mapBounds(androidx.compose.ui.geometry.MutableRect r2, boolean r3) {
            r1 = this;
            if (r3 == 0) goto L15
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r3 = r1.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r0 = r1.renderNode
            float[] r3 = r3.m5542calculateInverseMatrixbWbORWo(r0)
            if (r3 != 0) goto L11
            r3 = 0
            r2.set(r3, r3, r3, r3)
            goto L20
        L11:
            androidx.compose.ui.graphics.Matrix.m4079mapimpl(r3, r2)
            goto L20
        L15:
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r3 = r1.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r0 = r1.renderNode
            float[] r3 = r3.m5543calculateMatrixGrdbGEg(r0)
            androidx.compose.ui.graphics.Matrix.m4079mapimpl(r3, r2)
        L20:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: mapOffset-8S9VItk */
    public long mo5459mapOffset8S9VItk(long r2, boolean r4) {
            r1 = this;
            if (r4 == 0) goto L18
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r4 = r1.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r0 = r1.renderNode
            float[] r4 = r4.m5542calculateInverseMatrixbWbORWo(r0)
            if (r4 == 0) goto L11
            long r2 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r4, r2)
            goto L24
        L11:
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3613getInfiniteF1C5BW0()
            goto L24
        L18:
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r4 = r1.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r0 = r1.renderNode
            float[] r4 = r4.m5543calculateMatrixGrdbGEg(r0)
            long r2 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r4, r2)
        L24:
            return r2
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public void mo5460movegyyYBs(long r4) {
            r3 = this;
            androidx.compose.ui.platform.DeviceRenderNode r0 = r3.renderNode
            int r0 = r0.getLeft()
            androidx.compose.ui.platform.DeviceRenderNode r1 = r3.renderNode
            int r1 = r1.getTop()
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            if (r0 != r2) goto L18
            if (r1 == r4) goto L30
        L18:
            if (r0 == r2) goto L20
            androidx.compose.ui.platform.DeviceRenderNode r5 = r3.renderNode
            int r2 = r2 - r0
            r5.offsetLeftAndRight(r2)
        L20:
            if (r1 == r4) goto L28
            androidx.compose.ui.platform.DeviceRenderNode r5 = r3.renderNode
            int r4 = r4 - r1
            r5.offsetTopAndBottom(r4)
        L28:
            r3.triggerRepaint()
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r4 = r3.matrixCache
            r4.invalidate()
        L30:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public void mo5461resizeozmzZPI(long r5) {
            r4 = this;
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            androidx.compose.ui.platform.DeviceRenderNode r6 = r4.renderNode
            long r1 = r4.transformOrigin
            float r1 = androidx.compose.ui.graphics.TransformOrigin.m4226getPivotFractionXimpl(r1)
            float r2 = (float) r0
            float r1 = r1 * r2
            r6.setPivotX(r1)
            androidx.compose.ui.platform.DeviceRenderNode r6 = r4.renderNode
            long r1 = r4.transformOrigin
            float r1 = androidx.compose.ui.graphics.TransformOrigin.m4227getPivotFractionYimpl(r1)
            float r2 = (float) r5
            float r1 = r1 * r2
            r6.setPivotY(r1)
            androidx.compose.ui.platform.DeviceRenderNode r6 = r4.renderNode
            int r1 = r6.getLeft()
            androidx.compose.ui.platform.DeviceRenderNode r2 = r4.renderNode
            int r2 = r2.getTop()
            androidx.compose.ui.platform.DeviceRenderNode r3 = r4.renderNode
            int r3 = r3.getLeft()
            int r3 = r3 + r0
            androidx.compose.ui.platform.DeviceRenderNode r0 = r4.renderNode
            int r0 = r0.getTop()
            int r0 = r0 + r5
            boolean r5 = r6.setPosition(r1, r2, r3, r0)
            if (r5 == 0) goto L55
            androidx.compose.ui.platform.DeviceRenderNode r5 = r4.renderNode
            androidx.compose.ui.platform.OutlineResolver r6 = r4.outlineResolver
            android.graphics.Outline r6 = r6.getAndroidOutline()
            r5.setOutline(r6)
            r4.invalidate()
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r5 = r4.matrixCache
            r5.invalidate()
        L55:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void reuseLayer(kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r2 = this;
            r0 = 0
            r2.setDirty(r0)
            r2.isDestroyed = r0
            r2.drawnWithZ = r0
            androidx.compose.ui.graphics.TransformOrigin$Companion r0 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r0 = r0.m4231getCenterSzJe1aQ()
            r2.transformOrigin = r0
            r2.drawBlock = r3
            r2.invalidateParentLayer = r4
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public void mo5462transform58bKbWc(float[] r3) {
            r2 = this;
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r0 = r2.matrixCache
            androidx.compose.ui.platform.DeviceRenderNode r1 = r2.renderNode
            float[] r0 = r0.m5543calculateMatrixGrdbGEg(r1)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r3, r0)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateDisplayList() {
            r5 = this;
            boolean r0 = r5.isDirty
            if (r0 != 0) goto Lc
            androidx.compose.ui.platform.DeviceRenderNode r0 = r5.renderNode
            boolean r0 = r0.getHasDisplayList()
            if (r0 != 0) goto L3a
        Lc:
            androidx.compose.ui.platform.DeviceRenderNode r0 = r5.renderNode
            boolean r0 = r0.getClipToOutline()
            if (r0 == 0) goto L23
            androidx.compose.ui.platform.OutlineResolver r0 = r5.outlineResolver
            boolean r0 = r0.getOutlineClipSupported()
            if (r0 != 0) goto L23
            androidx.compose.ui.platform.OutlineResolver r0 = r5.outlineResolver
            androidx.compose.ui.graphics.Path r0 = r0.getClipPath()
            goto L24
        L23:
            r0 = 0
        L24:
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r1 = r5.drawBlock
            if (r1 == 0) goto L36
            androidx.compose.ui.platform.DeviceRenderNode r2 = r5.renderNode
            androidx.compose.ui.graphics.CanvasHolder r3 = r5.canvasHolder
            androidx.compose.ui.platform.RenderNodeLayer$updateDisplayList$1$1 r4 = new androidx.compose.ui.platform.RenderNodeLayer$updateDisplayList$1$1
            r4.<init>(r1)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2.record(r3, r0, r4)
        L36:
            r0 = 0
            r5.setDirty(r0)
        L3a:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateLayerProperties(androidx.compose.ui.graphics.ReusableGraphicsLayerScope r14) {
            r13 = this;
            int r0 = r14.getMutatedFields$ui_release()
            int r1 = r13.mutatedFields
            r0 = r0 | r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L11
            long r2 = r14.mo4029getTransformOriginSzJe1aQ()
            r13.transformOrigin = r2
        L11:
            androidx.compose.ui.platform.DeviceRenderNode r2 = r13.renderNode
            boolean r2 = r2.getClipToOutline()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L25
            androidx.compose.ui.platform.OutlineResolver r2 = r13.outlineResolver
            boolean r2 = r2.getOutlineClipSupported()
            if (r2 != 0) goto L25
            r2 = r4
            goto L26
        L25:
            r2 = r3
        L26:
            r5 = r0 & 1
            if (r5 == 0) goto L33
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getScaleX()
            r5.setScaleX(r6)
        L33:
            r5 = r0 & 2
            if (r5 == 0) goto L40
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getScaleY()
            r5.setScaleY(r6)
        L40:
            r5 = r0 & 4
            if (r5 == 0) goto L4d
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getAlpha()
            r5.setAlpha(r6)
        L4d:
            r5 = r0 & 8
            if (r5 == 0) goto L5a
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getTranslationX()
            r5.setTranslationX(r6)
        L5a:
            r5 = r0 & 16
            if (r5 == 0) goto L67
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getTranslationY()
            r5.setTranslationY(r6)
        L67:
            r5 = r0 & 32
            if (r5 == 0) goto L74
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getShadowElevation()
            r5.setElevation(r6)
        L74:
            r5 = r0 & 64
            if (r5 == 0) goto L85
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            long r6 = r14.mo4025getAmbientShadowColor0d7_KjU()
            int r6 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r6)
            r5.setAmbientShadowColor(r6)
        L85:
            r5 = r0 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L96
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            long r6 = r14.mo4028getSpotShadowColor0d7_KjU()
            int r6 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r6)
            r5.setSpotShadowColor(r6)
        L96:
            r5 = r0 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto La3
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getRotationZ()
            r5.setRotationZ(r6)
        La3:
            r5 = r0 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto Lb0
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getRotationX()
            r5.setRotationX(r6)
        Lb0:
            r5 = r0 & 512(0x200, float:7.17E-43)
            if (r5 == 0) goto Lbd
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getRotationY()
            r5.setRotationY(r6)
        Lbd:
            r5 = r0 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto Lca
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            float r6 = r14.getCameraDistance()
            r5.setCameraDistance(r6)
        Lca:
            if (r1 == 0) goto Lf2
            androidx.compose.ui.platform.DeviceRenderNode r1 = r13.renderNode
            long r5 = r13.transformOrigin
            float r5 = androidx.compose.ui.graphics.TransformOrigin.m4226getPivotFractionXimpl(r5)
            androidx.compose.ui.platform.DeviceRenderNode r6 = r13.renderNode
            int r6 = r6.getWidth()
            float r6 = (float) r6
            float r5 = r5 * r6
            r1.setPivotX(r5)
            androidx.compose.ui.platform.DeviceRenderNode r1 = r13.renderNode
            long r5 = r13.transformOrigin
            float r5 = androidx.compose.ui.graphics.TransformOrigin.m4227getPivotFractionYimpl(r5)
            androidx.compose.ui.platform.DeviceRenderNode r6 = r13.renderNode
            int r6 = r6.getHeight()
            float r6 = (float) r6
            float r5 = r5 * r6
            r1.setPivotY(r5)
        Lf2:
            boolean r1 = r14.getClip()
            if (r1 == 0) goto L104
            androidx.compose.ui.graphics.Shape r1 = r14.getShape()
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            if (r1 == r5) goto L104
            r1 = r4
            goto L105
        L104:
            r1 = r3
        L105:
            r5 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r5 == 0) goto L126
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            r5.setClipToOutline(r1)
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            boolean r6 = r14.getClip()
            if (r6 == 0) goto L122
            androidx.compose.ui.graphics.Shape r6 = r14.getShape()
            androidx.compose.ui.graphics.Shape r7 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            if (r6 != r7) goto L122
            r6 = r4
            goto L123
        L122:
            r6 = r3
        L123:
            r5.setClipToBounds(r6)
        L126:
            r5 = 131072(0x20000, float:1.83671E-40)
            r5 = r5 & r0
            if (r5 == 0) goto L134
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            androidx.compose.ui.graphics.RenderEffect r6 = r14.getRenderEffect()
            r5.setRenderEffect(r6)
        L134:
            r5 = 32768(0x8000, float:4.5918E-41)
            r5 = r5 & r0
            if (r5 == 0) goto L143
            androidx.compose.ui.platform.DeviceRenderNode r5 = r13.renderNode
            int r6 = r14.mo4026getCompositingStrategyNrFUSI()
            r5.mo5526setCompositingStrategyaDBOjCE(r6)
        L143:
            androidx.compose.ui.platform.OutlineResolver r6 = r13.outlineResolver
            androidx.compose.ui.graphics.Outline r7 = r14.getOutline$ui_release()
            float r8 = r14.getAlpha()
            float r10 = r14.getShadowElevation()
            long r11 = r14.mo4027getSizeNHjbRc()
            r9 = r1
            boolean r5 = r6.m5566updateS_szKao(r7, r8, r9, r10, r11)
            androidx.compose.ui.platform.OutlineResolver r6 = r13.outlineResolver
            boolean r6 = r6.getCacheIsDirty$ui_release()
            if (r6 == 0) goto L16d
            androidx.compose.ui.platform.DeviceRenderNode r6 = r13.renderNode
            androidx.compose.ui.platform.OutlineResolver r7 = r13.outlineResolver
            android.graphics.Outline r7 = r7.getAndroidOutline()
            r6.setOutline(r7)
        L16d:
            if (r1 == 0) goto L178
            androidx.compose.ui.platform.OutlineResolver r1 = r13.outlineResolver
            boolean r1 = r1.getOutlineClipSupported()
            if (r1 != 0) goto L178
            r3 = r4
        L178:
            if (r2 != r3) goto L183
            if (r3 == 0) goto L17f
            if (r5 == 0) goto L17f
            goto L183
        L17f:
            r13.triggerRepaint()
            goto L186
        L183:
            r13.invalidate()
        L186:
            boolean r1 = r13.drawnWithZ
            if (r1 != 0) goto L19c
            androidx.compose.ui.platform.DeviceRenderNode r1 = r13.renderNode
            float r1 = r1.getElevation()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L19c
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r13.invalidateParentLayer
            if (r1 == 0) goto L19c
            r1.invoke()
        L19c:
            r0 = r0 & 7963(0x1f1b, float:1.1159E-41)
            if (r0 == 0) goto L1a5
            androidx.compose.ui.platform.LayerMatrixCache<androidx.compose.ui.platform.DeviceRenderNode> r0 = r13.matrixCache
            r0.invalidate()
        L1a5:
            int r14 = r14.getMutatedFields$ui_release()
            r13.mutatedFields = r14
            return
    }
}
