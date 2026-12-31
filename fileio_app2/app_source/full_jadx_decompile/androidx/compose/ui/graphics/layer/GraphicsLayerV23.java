package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsLayerV23.android.kt */
@kotlin.Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008e\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010k\u001a\u00020lH\u0002J\u001a\u0010m\u001a\u00020l2\u0006\u00102\u001a\u000201H\u0002ø\u0001\u0000¢\u0006\u0004\bn\u0010\u001eJ\b\u0010o\u001a\u00020>H\u0016J\b\u0010p\u001a\u00020lH\u0016J\r\u0010q\u001a\u00020lH\u0000¢\u0006\u0002\brJ\u0010\u0010s\u001a\u00020l2\u0006\u0010t\u001a\u00020uH\u0016J\b\u0010v\u001a\u00020<H\u0002J;\u0010w\u001a\u00020l2\u0006\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020}2\u0019\u0010~\u001a\u0015\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020l0\u007f¢\u0006\u0003\b\u0081\u0001H\u0016J\t\u0010\u0082\u0001\u001a\u00020#H\u0002J\u0015\u0010\u0083\u0001\u001a\u00020l2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0016J1\u0010\u0086\u0001\u001a\u00020l2\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010`\u001a\u00020aH\u0016ø\u0001\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\t\u0010\u008c\u0001\u001a\u00020lH\u0002J\u0011\u0010\u008d\u0001\u001a\u00020l2\u0006\u0010K\u001a\u00020LH\u0002R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R,\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u0019@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010$\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020#@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u000b\u001a\u0004\u0018\u00010+@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R,\u00102\u001a\u0002012\u0006\u0010\u000b\u001a\u000201@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\u001eR\u0014\u00105\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010&R\u001a\u00107\u001a\u00020#X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010&\"\u0004\b8\u0010(R\u0014\u00109\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0015R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0015R,\u0010B\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020A@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u0010\u0017R\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010M\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u000f\"\u0004\bO\u0010\u0011R$\u0010P\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u000f\"\u0004\bR\u0010\u0011R$\u0010S\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u000f\"\u0004\bU\u0010\u0011R$\u0010V\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u000f\"\u0004\bX\u0010\u0011R$\u0010Y\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u000f\"\u0004\b[\u0010\u0011R$\u0010\\\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u000f\"\u0004\b^\u0010\u0011R\u000e\u0010_\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010`\u001a\u00020aX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R,\u0010b\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\bc\u0010\u0015\"\u0004\bd\u0010\u0017R$\u0010e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u000f\"\u0004\bg\u0010\u0011R$\u0010h\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u000f\"\u0004\bj\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008f\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerV23;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "ownerView", "Landroid/view/View;", "ownerId", "", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasDrawScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "(Landroid/view/View;JLandroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "J", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "getBlendMode-0nO6VwU", "()I", "setBlendMode-s9anfk8", "(I)V", "I", "cameraDistance", "getCameraDistance", "setCameraDistance", "", "clip", "getClip", "()Z", "setClip", "(Z)V", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy-ke2Ky5w", "setCompositingStrategy-Wpw9cng", "hasDisplayList", "getHasDisplayList", "isInvalidated", "setInvalidated", "layerId", "getLayerId", "layerPaint", "Landroid/graphics/Paint;", "matrix", "Landroid/graphics/Matrix;", "outlineIsProvided", "getOwnerId", "Landroidx/compose/ui/geometry/Offset;", "pivotOffset", "getPivotOffset-F1C5BW0", "setPivotOffset-k-4lQ0M", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderNode", "Landroid/view/RenderNode;", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "shouldManuallySetCenterPivot", "size", "Landroidx/compose/ui/unit/IntSize;", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "applyClip", "", "applyCompositingStrategy", "applyCompositingStrategy-Wpw9cng", "calculateMatrix", "discardDisplayList", "discardDisplayListInternal", "discardDisplayListInternal$ui_graphics_release", "draw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "obtainLayerPaint", "record", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "requiresCompositingLayer", "setOutline", "outline", "Landroid/graphics/Outline;", "setPosition", "x", "", "y", "setPosition-H0pRuoY", "(IIJ)V", "updateLayerProperties", "verifyShadowColorProperties", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayerV23 implements androidx.compose.ui.graphics.layer.GraphicsLayerImpl {
    public static final androidx.compose.ui.graphics.layer.GraphicsLayerV23.Companion Companion = null;
    private static final java.util.concurrent.atomic.AtomicBoolean needToValidateAccess = null;
    private static boolean testFailCreateRenderNode;
    private float alpha;
    private long ambientShadowColor;
    private int blendMode;
    private float cameraDistance;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope;
    private final androidx.compose.ui.graphics.CanvasHolder canvasHolder;
    private boolean clip;
    private boolean clipToBounds;
    private boolean clipToOutline;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private int compositingStrategy;
    private boolean isInvalidated;
    private final long layerId;
    private android.graphics.Paint layerPaint;
    private android.graphics.Matrix matrix;
    private boolean outlineIsProvided;
    private final long ownerId;
    private long pivotOffset;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private final android.view.RenderNode renderNode;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private float shadowElevation;
    private boolean shouldManuallySetCenterPivot;
    private long size;
    private long spotShadowColor;
    private float translationX;
    private float translationY;

    /* compiled from: GraphicsLayerV23.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerV23$Companion;", "", "()V", "needToValidateAccess", "Ljava/util/concurrent/atomic/AtomicBoolean;", "testFailCreateRenderNode", "", "getTestFailCreateRenderNode$ui_graphics_release", "()Z", "setTestFailCreateRenderNode$ui_graphics_release", "(Z)V", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final boolean getTestFailCreateRenderNode$ui_graphics_release() {
                r1 = this;
                boolean r0 = androidx.compose.ui.graphics.layer.GraphicsLayerV23.access$getTestFailCreateRenderNode$cp()
                return r0
        }

        public final void setTestFailCreateRenderNode$ui_graphics_release(boolean r1) {
                r0 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayerV23.access$setTestFailCreateRenderNode$cp(r1)
                return
        }
    }

    static {
            androidx.compose.ui.graphics.layer.GraphicsLayerV23$Companion r0 = new androidx.compose.ui.graphics.layer.GraphicsLayerV23$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayerV23.Companion = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 1
            r0.<init>(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayerV23.needToValidateAccess = r0
            return
    }

    public GraphicsLayerV23(android.view.View r1, long r2, androidx.compose.ui.graphics.CanvasHolder r4, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5) {
            r0 = this;
            r0.<init>()
            r0.ownerId = r2
            r0.canvasHolder = r4
            r0.canvasDrawScope = r5
            java.lang.String r2 = "Compose"
            android.view.RenderNode r1 = android.view.RenderNode.create(r2, r1)
            r0.renderNode = r1
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            r0.size = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = androidx.compose.ui.graphics.layer.GraphicsLayerV23.needToValidateAccess
            r3 = 0
            boolean r2 = r2.getAndSet(r3)
            if (r2 == 0) goto L9c
            float r2 = r1.getScaleX()
            r1.setScaleX(r2)
            float r2 = r1.getScaleY()
            r1.setScaleY(r2)
            float r2 = r1.getTranslationX()
            r1.setTranslationX(r2)
            float r2 = r1.getTranslationY()
            r1.setTranslationY(r2)
            float r2 = r1.getElevation()
            r1.setElevation(r2)
            float r2 = r1.getRotation()
            r1.setRotation(r2)
            float r2 = r1.getRotationX()
            r1.setRotationX(r2)
            float r2 = r1.getRotationY()
            r1.setRotationY(r2)
            float r2 = r1.getCameraDistance()
            r1.setCameraDistance(r2)
            float r2 = r1.getPivotX()
            r1.setPivotX(r2)
            float r2 = r1.getPivotY()
            r1.setPivotY(r2)
            boolean r2 = r1.getClipToOutline()
            r1.setClipToOutline(r2)
            r1.setClipToBounds(r3)
            float r2 = r1.getAlpha()
            r1.setAlpha(r2)
            r1.isValid()
            r1.setLeftTopRightBottom(r3, r3, r3, r3)
            r1.offsetLeftAndRight(r3)
            r1.offsetTopAndBottom(r3)
            r0.verifyShadowColorProperties(r1)
            r0.discardDisplayListInternal$ui_graphics_release()
            r1.setLayerType(r3)
            boolean r2 = r1.hasOverlappingRendering()
            r1.setHasOverlappingRendering(r2)
        L9c:
            boolean r2 = androidx.compose.ui.graphics.layer.GraphicsLayerV23.testFailCreateRenderNode
            if (r2 != 0) goto Le4
            r1.setClipToBounds(r3)
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4476getAutoke2Ky5w()
            r0.m4510applyCompositingStrategyWpw9cng(r1)
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4476getAutoke2Ky5w()
            r0.compositingStrategy = r1
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            r0.blendMode = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha = r1
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3614getUnspecifiedF1C5BW0()
            r0.pivotOffset = r2
            r0.scaleX = r1
            r0.scaleY = r1
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3866getBlack0d7_KjU()
            r0.ambientShadowColor = r1
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3866getBlack0d7_KjU()
            r0.spotShadowColor = r1
            r1 = 1090519040(0x41000000, float:8.0)
            r0.cameraDistance = r1
            r1 = 1
            r0.isInvalidated = r1
            return
        Le4:
            java.lang.NoClassDefFoundError r1 = new java.lang.NoClassDefFoundError
            r1.<init>()
            throw r1
    }

    public /* synthetic */ GraphicsLayerV23(android.view.View r7, long r8, androidx.compose.ui.graphics.CanvasHolder r10, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L9
            androidx.compose.ui.graphics.CanvasHolder r10 = new androidx.compose.ui.graphics.CanvasHolder
            r10.<init>()
        L9:
            r4 = r10
            r10 = r12 & 8
            if (r10 == 0) goto L13
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r11 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r11.<init>()
        L13:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public static final /* synthetic */ boolean access$getTestFailCreateRenderNode$cp() {
            boolean r0 = androidx.compose.ui.graphics.layer.GraphicsLayerV23.testFailCreateRenderNode
            return r0
    }

    public static final /* synthetic */ void access$setTestFailCreateRenderNode$cp(boolean r0) {
            androidx.compose.ui.graphics.layer.GraphicsLayerV23.testFailCreateRenderNode = r0
            return
    }

    private final void applyClip() {
            r4 = this;
            boolean r0 = r4.getClip()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Le
            boolean r0 = r4.outlineIsProvided
            if (r0 != 0) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = r2
        Lf:
            boolean r3 = r4.getClip()
            if (r3 == 0) goto L1a
            boolean r3 = r4.outlineIsProvided
            if (r3 == 0) goto L1a
            goto L1b
        L1a:
            r1 = r2
        L1b:
            boolean r2 = r4.clipToBounds
            if (r0 == r2) goto L26
            r4.clipToBounds = r0
            android.view.RenderNode r2 = r4.renderNode
            r2.setClipToBounds(r0)
        L26:
            boolean r0 = r4.clipToOutline
            if (r1 == r0) goto L31
            r4.clipToOutline = r1
            android.view.RenderNode r0 = r4.renderNode
            r0.setClipToOutline(r1)
        L31:
            return
    }

    /* renamed from: applyCompositingStrategy-Wpw9cng  reason: not valid java name */
    private final void m4510applyCompositingStrategyWpw9cng(int r4) {
            r3 = this;
            android.view.RenderNode r0 = r3.renderNode
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4478getOffscreenke2Ky5w()
            boolean r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r4, r1)
            r2 = 1
            if (r1 == 0) goto L1c
            r4 = 2
            r0.setLayerType(r4)
            android.graphics.Paint r4 = r3.layerPaint
            r0.setLayerPaint(r4)
            r0.setHasOverlappingRendering(r2)
            goto L40
        L1c:
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4477getModulateAlphake2Ky5w()
            boolean r4 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r4, r1)
            r1 = 0
            if (r4 == 0) goto L35
            r0.setLayerType(r1)
            android.graphics.Paint r4 = r3.layerPaint
            r0.setLayerPaint(r4)
            r0.setHasOverlappingRendering(r1)
            goto L40
        L35:
            r0.setLayerType(r1)
            android.graphics.Paint r4 = r3.layerPaint
            r0.setLayerPaint(r4)
            r0.setHasOverlappingRendering(r2)
        L40:
            return
    }

    private final android.graphics.Paint obtainLayerPaint() {
            r1 = this;
            android.graphics.Paint r0 = r1.layerPaint
            if (r0 != 0) goto Lb
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1.layerPaint = r0
        Lb:
            return r0
    }

    private final boolean requiresCompositingLayer() {
            r2 = this;
            int r0 = r2.mo4501getCompositingStrategyke2Ky5w()
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4478getOffscreenke2Ky5w()
            boolean r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r0, r1)
            if (r0 != 0) goto L29
            int r0 = r2.mo4500getBlendMode0nO6VwU()
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r0, r1)
            if (r0 == 0) goto L29
            androidx.compose.ui.graphics.ColorFilter r0 = r2.getColorFilter()
            if (r0 == 0) goto L27
            goto L29
        L27:
            r0 = 0
            goto L2a
        L29:
            r0 = 1
        L2a:
            return r0
    }

    private final void updateLayerProperties() {
            r1 = this;
            boolean r0 = r1.requiresCompositingLayer()
            if (r0 == 0) goto L10
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r0 = r0.m4478getOffscreenke2Ky5w()
            r1.m4510applyCompositingStrategyWpw9cng(r0)
            goto L17
        L10:
            int r0 = r1.mo4501getCompositingStrategyke2Ky5w()
            r1.m4510applyCompositingStrategyWpw9cng(r0)
        L17:
            return
    }

    private final void verifyShadowColorProperties(android.view.RenderNode r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L1c
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r1 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE
            int r1 = r1.getAmbientShadowColor(r3)
            r0.setAmbientShadowColor(r3, r1)
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r1 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE
            int r1 = r1.getSpotShadowColor(r3)
            r0.setSpotShadowColor(r3, r1)
        L1c:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public android.graphics.Matrix calculateMatrix() {
            r2 = this;
            android.graphics.Matrix r0 = r2.matrix
            if (r0 != 0) goto Lb
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.matrix = r0
        Lb:
            android.view.RenderNode r1 = r2.renderNode
            r1.getMatrix(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void discardDisplayList() {
            r0 = this;
            r0.discardDisplayListInternal$ui_graphics_release()
            return
    }

    public final void discardDisplayListInternal$ui_graphics_release() {
            r2 = this;
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper24 r0 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper24.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            r0.discardDisplayList(r1)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void draw(androidx.compose.ui.graphics.Canvas r2) {
            r1 = this;
            android.graphics.Canvas r2 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r2)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.DisplayListCanvas"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.view.DisplayListCanvas r2 = (android.view.DisplayListCanvas) r2
            android.view.RenderNode r0 = r1.renderNode
            r2.drawRenderNode(r0)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo4499getAmbientShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.ambientShadowColor
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: getBlendMode-0nO6VwU */
    public int mo4500getBlendMode0nO6VwU() {
            r1 = this;
            int r0 = r1.blendMode
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getCameraDistance() {
            r1 = this;
            float r0 = r1.cameraDistance
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public boolean getClip() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public androidx.compose.ui.graphics.ColorFilter getColorFilter() {
            r1 = this;
            androidx.compose.ui.graphics.ColorFilter r0 = r1.colorFilter
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: getCompositingStrategy-ke2Ky5w */
    public int mo4501getCompositingStrategyke2Ky5w() {
            r1 = this;
            int r0 = r1.compositingStrategy
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public boolean getHasDisplayList() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            boolean r0 = r0.isValid()
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public long getLayerId() {
            r2 = this;
            long r0 = r2.layerId
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public long getOwnerId() {
            r2 = this;
            long r0 = r2.ownerId
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: getPivotOffset-F1C5BW0 */
    public long mo4502getPivotOffsetF1C5BW0() {
            r2 = this;
            long r0 = r2.pivotOffset
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getRotationX() {
            r1 = this;
            float r0 = r1.rotationX
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getRotationY() {
            r1 = this;
            float r0 = r1.rotationY
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getRotationZ() {
            r1 = this;
            float r0 = r1.rotationZ
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getScaleX() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getScaleY() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getShadowElevation() {
            r1 = this;
            float r0 = r1.shadowElevation
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: getSpotShadowColor-0d7_KjU */
    public long mo4503getSpotShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.spotShadowColor
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getTranslationX() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public float getTranslationY() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public boolean isInvalidated() {
            r1 = this;
            boolean r0 = r1.isInvalidated
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void record(androidx.compose.ui.unit.Density r17, androidx.compose.ui.unit.LayoutDirection r18, androidx.compose.ui.graphics.layer.GraphicsLayer r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r20) {
            r16 = this;
            r1 = r16
            android.view.RenderNode r0 = r1.renderNode
            long r2 = r1.size
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            long r3 = r1.size
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            android.view.DisplayListCanvas r2 = r0.start(r2, r3)
            androidx.compose.ui.graphics.CanvasHolder r0 = r1.canvasHolder     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.AndroidCanvas r3 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc1
            android.graphics.Canvas r3 = r3.getInternalCanvas()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.AndroidCanvas r4 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc1
            r5 = r2
            android.graphics.Canvas r5 = (android.graphics.Canvas) r5     // Catch: java.lang.Throwable -> Lc1
            r4.setInternalCanvas(r5)     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.AndroidCanvas r4 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.Canvas r4 = (androidx.compose.ui.graphics.Canvas) r4     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5 = r1.canvasDrawScope     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawScope r5 = (androidx.compose.ui.graphics.drawscope.DrawScope) r5     // Catch: java.lang.Throwable -> Lc1
            long r6 = r1.size     // Catch: java.lang.Throwable -> Lc1
            long r6 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r6)     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.unit.Density r8 = r8.getDensity()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r9 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.unit.LayoutDirection r9 = r9.getLayoutDirection()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.Canvas r10 = r10.getCanvas()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r11 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            long r11 = r11.mo4317getSizeNHjbRc()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r13 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.layer.GraphicsLayer r13 = r13.getGraphicsLayer()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r14 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            r15 = r17
            r14.setDensity(r15)     // Catch: java.lang.Throwable -> Lc1
            r15 = r18
            r14.setLayoutDirection(r15)     // Catch: java.lang.Throwable -> Lc1
            r14.setCanvas(r4)     // Catch: java.lang.Throwable -> Lc1
            r14.mo4318setSizeuvyYCjk(r6)     // Catch: java.lang.Throwable -> Lc1
            r6 = r19
            r14.setGraphicsLayer(r6)     // Catch: java.lang.Throwable -> Lc1
            r4.save()     // Catch: java.lang.Throwable -> Lc1
            r6 = r20
            r6.invoke(r5)     // Catch: java.lang.Throwable -> La8
            r4.restore()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r4 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            r4.setDensity(r8)     // Catch: java.lang.Throwable -> Lc1
            r4.setLayoutDirection(r9)     // Catch: java.lang.Throwable -> Lc1
            r4.setCanvas(r10)     // Catch: java.lang.Throwable -> Lc1
            r4.mo4318setSizeuvyYCjk(r11)     // Catch: java.lang.Throwable -> Lc1
            r4.setGraphicsLayer(r13)     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.AndroidCanvas r0 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc1
            r0.setInternalCanvas(r3)     // Catch: java.lang.Throwable -> Lc1
            android.view.RenderNode r0 = r1.renderNode
            r0.end(r2)
            r0 = 0
            r1.setInvalidated(r0)
            return
        La8:
            r0 = move-exception
            r3 = r0
            r4.restore()     // Catch: java.lang.Throwable -> Lc1
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()     // Catch: java.lang.Throwable -> Lc1
            r0.setDensity(r8)     // Catch: java.lang.Throwable -> Lc1
            r0.setLayoutDirection(r9)     // Catch: java.lang.Throwable -> Lc1
            r0.setCanvas(r10)     // Catch: java.lang.Throwable -> Lc1
            r0.mo4318setSizeuvyYCjk(r11)     // Catch: java.lang.Throwable -> Lc1
            r0.setGraphicsLayer(r13)     // Catch: java.lang.Throwable -> Lc1
            throw r3     // Catch: java.lang.Throwable -> Lc1
        Lc1:
            r0 = move-exception
            android.view.RenderNode r3 = r1.renderNode
            r3.end(r2)
            throw r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setAlpha(float r2) {
            r1 = this;
            r1.alpha = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setAlpha(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setAmbientShadowColor-8_81llA */
    public void mo4504setAmbientShadowColor8_81llA(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L13
            r2.ambientShadowColor = r3
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            int r3 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r0.setAmbientShadowColor(r1, r3)
        L13:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setBlendMode-s9anfk8 */
    public void mo4505setBlendModes9anfk8(int r3) {
            r2 = this;
            int r0 = r2.blendMode
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r0, r3)
            if (r0 != 0) goto L1f
            r2.blendMode = r3
            android.graphics.Paint r0 = r2.obtainLayerPaint()
            android.graphics.PorterDuffXfermode r1 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r3 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.m3692toPorterDuffModes9anfk8(r3)
            r1.<init>(r3)
            android.graphics.Xfermode r1 = (android.graphics.Xfermode) r1
            r0.setXfermode(r1)
            r2.updateLayerProperties()
        L1f:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setCameraDistance(float r2) {
            r1 = this;
            r1.cameraDistance = r2
            android.view.RenderNode r0 = r1.renderNode
            float r2 = -r2
            r0.setCameraDistance(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setClip(boolean r1) {
            r0 = this;
            r0.clip = r1
            r0.applyClip()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setColorFilter(androidx.compose.ui.graphics.ColorFilter r3) {
            r2 = this;
            r2.colorFilter = r3
            if (r3 == 0) goto L1e
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r0 = r0.m4478getOffscreenke2Ky5w()
            r2.m4510applyCompositingStrategyWpw9cng(r0)
            android.view.RenderNode r0 = r2.renderNode
            android.graphics.Paint r1 = r2.obtainLayerPaint()
            android.graphics.ColorFilter r3 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.asAndroidColorFilter(r3)
            r1.setColorFilter(r3)
            r0.setLayerPaint(r1)
            goto L21
        L1e:
            r2.updateLayerProperties()
        L21:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setCompositingStrategy-Wpw9cng */
    public void mo4506setCompositingStrategyWpw9cng(int r1) {
            r0 = this;
            r0.compositingStrategy = r1
            r0.updateLayerProperties()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setInvalidated(boolean r1) {
            r0 = this;
            r0.isInvalidated = r1
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setOutline(android.graphics.Outline r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setOutline(r2)
            if (r2 == 0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            r1.outlineIsProvided = r2
            r1.applyClip()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setPivotOffset-k-4lQ0M */
    public void mo4507setPivotOffsetk4lQ0M(long r4) {
            r3 = this;
            r3.pivotOffset = r4
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r4)
            if (r0 == 0) goto L28
            r4 = 1
            r3.shouldManuallySetCenterPivot = r4
            android.view.RenderNode r4 = r3.renderNode
            long r0 = r3.size
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            r4.setPivotX(r5)
            android.view.RenderNode r4 = r3.renderNode
            long r1 = r3.size
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            float r5 = (float) r5
            float r5 = r5 / r0
            r4.setPivotY(r5)
            goto L3d
        L28:
            r0 = 0
            r3.shouldManuallySetCenterPivot = r0
            android.view.RenderNode r0 = r3.renderNode
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            r0.setPivotX(r1)
            android.view.RenderNode r0 = r3.renderNode
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            r0.setPivotY(r4)
        L3d:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setPosition-H0pRuoY */
    public void mo4508setPositionH0pRuoY(int r4, int r5, long r6) {
            r3 = this;
            android.view.RenderNode r0 = r3.renderNode
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            int r1 = r1 + r4
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
            int r2 = r2 + r5
            r0.setLeftTopRightBottom(r4, r5, r1, r2)
            long r4 = r3.size
            boolean r4 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r4, r6)
            if (r4 != 0) goto L35
            boolean r4 = r3.shouldManuallySetCenterPivot
            if (r4 == 0) goto L33
            android.view.RenderNode r4 = r3.renderNode
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            r4.setPivotX(r5)
            android.view.RenderNode r4 = r3.renderNode
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
            float r5 = (float) r5
            float r5 = r5 / r0
            r4.setPivotY(r5)
        L33:
            r3.size = r6
        L35:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r1) {
            r0 = this;
            r0.renderEffect = r1
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationX(float r2) {
            r1 = this;
            r1.rotationX = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setRotationX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationY(float r2) {
            r1 = this;
            r1.rotationY = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setRotationY(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationZ(float r2) {
            r1 = this;
            r1.rotationZ = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setRotation(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setScaleX(float r2) {
            r1 = this;
            r1.scaleX = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setScaleX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setScaleY(float r2) {
            r1 = this;
            r1.scaleY = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setScaleY(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setShadowElevation(float r2) {
            r1 = this;
            r1.shadowElevation = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setElevation(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setSpotShadowColor-8_81llA */
    public void mo4509setSpotShadowColor8_81llA(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L13
            r2.spotShadowColor = r3
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            int r3 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r0.setSpotShadowColor(r1, r3)
        L13:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setTranslationX(float r2) {
            r1 = this;
            r1.translationX = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setTranslationX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setTranslationY(float r2) {
            r1 = this;
            r1.translationY = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setTranslationY(r2)
            return
    }
}
