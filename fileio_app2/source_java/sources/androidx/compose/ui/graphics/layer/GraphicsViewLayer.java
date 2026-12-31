package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsViewLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010u\u001a\u00020v2\u0006\u00106\u001a\u000205H\u0002ø\u0001\u0000¢\u0006\u0004\bw\u0010\u001eJ\b\u0010x\u001a\u00020yH\u0016J\b\u0010z\u001a\u00020vH\u0016J\u0010\u0010{\u001a\u00020v2\u0006\u0010|\u001a\u00020}H\u0016J\b\u0010~\u001a\u00020>H\u0002JC\u0010\u007f\u001a\u00020v2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u001b\u0010\u0086\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020v0\u0087\u0001¢\u0006\u0003\b\u0089\u0001H\u0016J\t\u0010\u008a\u0001\u001a\u00020vH\u0002J\t\u0010\u008b\u0001\u001a\u00020%H\u0002J\t\u0010\u008c\u0001\u001a\u00020%H\u0002J\u0015\u0010\u008d\u0001\u001a\u00020v2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016J-\u0010\u0090\u0001\u001a\u00020v2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020s2\u0006\u0010e\u001a\u00020fH\u0016ø\u0001\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\t\u0010\u0093\u0001\u001a\u00020vH\u0002J\t\u0010\u0094\u0001\u001a\u00020vH\u0002R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R,\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u0019@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R$\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R(\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u000b\u001a\u0004\u0018\u00010/@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R,\u00106\u001a\u0002052\u0006\u0010\u000b\u001a\u000205@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR\u001a\u00109\u001a\u00020%X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010(\"\u0004\b:\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0015R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0015R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010F\u001a\u00020E2\u0006\u0010\u000b\u001a\u00020E@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010\u0017R(\u0010J\u001a\u0004\u0018\u00010I2\b\u0010\u000b\u001a\u0004\u0018\u00010I@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010O\u001a\n Q*\u0004\u0018\u00010P0PX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010R\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u000f\"\u0004\bT\u0010\u0011R$\u0010U\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u000f\"\u0004\bW\u0010\u0011R$\u0010X\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u000f\"\u0004\bZ\u0010\u0011R$\u0010[\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u000f\"\u0004\b]\u0010\u0011R$\u0010^\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u000f\"\u0004\b`\u0010\u0011R$\u0010a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u000f\"\u0004\bc\u0010\u0011R\u000e\u0010d\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010e\u001a\u00020fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R,\u0010g\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\bh\u0010\u0015\"\u0004\bi\u0010\u0017R$\u0010j\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u000f\"\u0004\bl\u0010\u0011R$\u0010m\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u000f\"\u0004\bo\u0010\u0011R\u000e\u0010p\u001a\u00020qX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020sX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0096\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsViewLayer;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "layerContainer", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "ownerId", "", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasDrawScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "J", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "getBlendMode-0nO6VwU", "()I", "setBlendMode-s9anfk8", "(I)V", "I", "cameraDistance", "getCameraDistance", "setCameraDistance", "getCanvasHolder", "()Landroidx/compose/ui/graphics/CanvasHolder;", "", "clip", "getClip", "()Z", "setClip", "(Z)V", "clipBoundsInvalidated", "clipRect", "Landroid/graphics/Rect;", "clipToBounds", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy-ke2Ky5w", "setCompositingStrategy-Wpw9cng", "isInvalidated", "setInvalidated", "layerId", "getLayerId", "layerPaint", "Landroid/graphics/Paint;", "outlineIsProvided", "getOwnerId", "picture", "Landroid/graphics/Picture;", "pictureCanvasHolder", "pictureDrawScope", "Landroidx/compose/ui/geometry/Offset;", "pivotOffset", "getPivotOffset-F1C5BW0", "setPivotOffset-k-4lQ0M", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "shouldManuallySetCenterPivot", "size", "Landroidx/compose/ui/unit/IntSize;", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "viewLayer", "Landroidx/compose/ui/graphics/layer/ViewLayer;", "x", "", "y", "applyCompositingLayer", "", "applyCompositingLayer-Wpw9cng", "calculateMatrix", "Landroid/graphics/Matrix;", "discardDisplayList", "draw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "obtainLayerPaint", "record", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "recordDrawingOperations", "requiresCompositingLayer", "requiresLayerPaint", "setOutline", "outline", "Landroid/graphics/Outline;", "setPosition", "setPosition-H0pRuoY", "(IIJ)V", "updateClipBounds", "updateLayerProperties", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsViewLayer implements androidx.compose.ui.graphics.layer.GraphicsLayerImpl {
    public static final androidx.compose.ui.graphics.layer.GraphicsViewLayer.Companion Companion = null;
    private static final android.graphics.Canvas PlaceholderCanvas = null;
    private static final boolean mayRenderInSoftware = false;
    private float alpha;
    private long ambientShadowColor;
    private int blendMode;
    private final androidx.compose.ui.graphics.CanvasHolder canvasHolder;
    private boolean clipBoundsInvalidated;
    private final android.graphics.Rect clipRect;
    private boolean clipToBounds;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private int compositingStrategy;
    private boolean isInvalidated;
    private final androidx.compose.ui.graphics.layer.view.DrawChildContainer layerContainer;
    private final long layerId;
    private android.graphics.Paint layerPaint;
    private boolean outlineIsProvided;
    private final long ownerId;
    private final android.graphics.Picture picture;
    private final androidx.compose.ui.graphics.CanvasHolder pictureCanvasHolder;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope pictureDrawScope;
    private long pivotOffset;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private final android.content.res.Resources resources;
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
    private final androidx.compose.ui.graphics.layer.ViewLayer viewLayer;
    private int x;
    private int y;

    /* compiled from: GraphicsViewLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsViewLayer$Companion;", "", "()V", "PlaceholderCanvas", "Landroid/graphics/Canvas;", "getPlaceholderCanvas", "()Landroid/graphics/Canvas;", "mayRenderInSoftware", "", "getMayRenderInSoftware", "()Z", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final boolean getMayRenderInSoftware() {
                r1 = this;
                boolean r0 = androidx.compose.ui.graphics.layer.GraphicsViewLayer.access$getMayRenderInSoftware$cp()
                return r0
        }

        public final android.graphics.Canvas getPlaceholderCanvas() {
                r1 = this;
                android.graphics.Canvas r0 = androidx.compose.ui.graphics.layer.GraphicsViewLayer.access$getPlaceholderCanvas$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.layer.GraphicsViewLayer$Companion r0 = new androidx.compose.ui.graphics.layer.GraphicsViewLayer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.layer.GraphicsViewLayer.Companion = r0
            androidx.compose.ui.graphics.layer.SurfaceUtils r0 = androidx.compose.ui.graphics.layer.SurfaceUtils.INSTANCE
            boolean r0 = r0.isLockHardwareCanvasAvailable()
            r0 = r0 ^ 1
            androidx.compose.ui.graphics.layer.GraphicsViewLayer.mayRenderInSoftware = r0
            androidx.compose.ui.graphics.layer.GraphicsViewLayer$Companion$PlaceholderCanvas$1 r0 = new androidx.compose.ui.graphics.layer.GraphicsViewLayer$Companion$PlaceholderCanvas$1
            r0.<init>()
            android.graphics.Canvas r0 = (android.graphics.Canvas) r0
            androidx.compose.ui.graphics.layer.GraphicsViewLayer.PlaceholderCanvas = r0
            return
    }

    public GraphicsViewLayer(androidx.compose.ui.graphics.layer.view.DrawChildContainer r1, long r2, androidx.compose.ui.graphics.CanvasHolder r4, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5) {
            r0 = this;
            r0.<init>()
            r0.layerContainer = r1
            r0.ownerId = r2
            r0.canvasHolder = r4
            androidx.compose.ui.graphics.layer.ViewLayer r2 = new androidx.compose.ui.graphics.layer.ViewLayer
            r3 = r1
            android.view.View r3 = (android.view.View) r3
            r2.<init>(r3, r4, r5)
            r0.viewLayer = r2
            android.content.res.Resources r3 = r1.getResources()
            r0.resources = r3
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r0.clipRect = r3
            boolean r3 = androidx.compose.ui.graphics.layer.GraphicsViewLayer.mayRenderInSoftware
            r4 = 0
            if (r3 == 0) goto L2b
            android.graphics.Picture r5 = new android.graphics.Picture
            r5.<init>()
            goto L2c
        L2b:
            r5 = r4
        L2c:
            r0.picture = r5
            if (r3 == 0) goto L36
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r5.<init>()
            goto L37
        L36:
            r5 = r4
        L37:
            r0.pictureDrawScope = r5
            if (r3 == 0) goto L41
            androidx.compose.ui.graphics.CanvasHolder r3 = new androidx.compose.ui.graphics.CanvasHolder
            r3.<init>()
            goto L42
        L41:
            r3 = r4
        L42:
            r0.pictureCanvasHolder = r3
            r3 = r2
            android.view.View r3 = (android.view.View) r3
            r1.addView(r3)
            r2.setClipBounds(r4)
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            r0.size = r1
            r1 = 1
            r0.isInvalidated = r1
            int r1 = android.view.View.generateViewId()
            long r1 = (long) r1
            r0.layerId = r1
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            r0.blendMode = r1
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4476getAutoke2Ky5w()
            r0.compositingStrategy = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha = r1
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            r0.pivotOffset = r2
            r0.scaleX = r1
            r0.scaleY = r1
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3866getBlack0d7_KjU()
            r0.ambientShadowColor = r1
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3866getBlack0d7_KjU()
            r0.spotShadowColor = r1
            return
    }

    public /* synthetic */ GraphicsViewLayer(androidx.compose.ui.graphics.layer.view.DrawChildContainer r7, long r8, androidx.compose.ui.graphics.CanvasHolder r10, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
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

    public static final /* synthetic */ boolean access$getMayRenderInSoftware$cp() {
            boolean r0 = androidx.compose.ui.graphics.layer.GraphicsViewLayer.mayRenderInSoftware
            return r0
    }

    public static final /* synthetic */ android.graphics.Canvas access$getPlaceholderCanvas$cp() {
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.layer.GraphicsViewLayer.PlaceholderCanvas
            return r0
    }

    /* renamed from: applyCompositingLayer-Wpw9cng  reason: not valid java name */
    private final void m4512applyCompositingLayerWpw9cng(int r5) {
            r4 = this;
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r4.viewLayer
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4478getOffscreenke2Ky5w()
            boolean r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r5, r1)
            r2 = 1
            if (r1 == 0) goto L18
            androidx.compose.ui.graphics.layer.ViewLayer r5 = r4.viewLayer
            r1 = 2
            android.graphics.Paint r3 = r4.layerPaint
            r5.setLayerType(r1, r3)
            goto L35
        L18:
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4477getModulateAlphake2Ky5w()
            boolean r5 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r5, r1)
            r1 = 0
            if (r5 == 0) goto L2e
            androidx.compose.ui.graphics.layer.ViewLayer r5 = r4.viewLayer
            android.graphics.Paint r2 = r4.layerPaint
            r5.setLayerType(r1, r2)
            r2 = r1
            goto L35
        L2e:
            androidx.compose.ui.graphics.layer.ViewLayer r5 = r4.viewLayer
            android.graphics.Paint r3 = r4.layerPaint
            r5.setLayerType(r1, r3)
        L35:
            r0.setCanUseCompositingLayer$ui_graphics_release(r2)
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

    private final void recordDrawingOperations() {
            r8 = this;
            androidx.compose.ui.graphics.CanvasHolder r0 = r8.canvasHolder     // Catch: java.lang.Throwable -> L2e
            android.graphics.Canvas r1 = androidx.compose.ui.graphics.layer.GraphicsViewLayer.PlaceholderCanvas     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.AndroidCanvas r2 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> L2e
            android.graphics.Canvas r2 = r2.getInternalCanvas()     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.AndroidCanvas r3 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> L2e
            r3.setInternalCanvas(r1)     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.AndroidCanvas r1 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.Canvas r1 = (androidx.compose.ui.graphics.Canvas) r1     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r3 = r8.layerContainer     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r8.viewLayer     // Catch: java.lang.Throwable -> L2e
            r5 = r4
            android.view.View r5 = (android.view.View) r5     // Catch: java.lang.Throwable -> L2e
            long r6 = r4.getDrawingTime()     // Catch: java.lang.Throwable -> L2e
            r3.drawChild$ui_graphics_release(r1, r5, r6)     // Catch: java.lang.Throwable -> L2e
            androidx.compose.ui.graphics.AndroidCanvas r0 = r0.getAndroidCanvas()     // Catch: java.lang.Throwable -> L2e
            r0.setInternalCanvas(r2)     // Catch: java.lang.Throwable -> L2e
        L2e:
            return
    }

    private final boolean requiresCompositingLayer() {
            r2 = this;
            int r0 = r2.mo4501getCompositingStrategyke2Ky5w()
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4478getOffscreenke2Ky5w()
            boolean r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r0, r1)
            if (r0 != 0) goto L19
            boolean r0 = r2.requiresLayerPaint()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            return r0
    }

    private final boolean requiresLayerPaint() {
            r2 = this;
            int r0 = r2.mo4500getBlendMode0nO6VwU()
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r0, r1)
            if (r0 == 0) goto L19
            androidx.compose.ui.graphics.ColorFilter r0 = r2.getColorFilter()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            return r0
    }

    private final void updateClipBounds() {
            r3 = this;
            boolean r0 = r3.clipBoundsInvalidated
            if (r0 == 0) goto L2c
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r3.viewLayer
            boolean r1 = r3.getClip()
            if (r1 == 0) goto L28
            boolean r1 = r3.outlineIsProvided
            if (r1 != 0) goto L28
            android.graphics.Rect r1 = r3.clipRect
            r2 = 0
            r1.left = r2
            r1.top = r2
            androidx.compose.ui.graphics.layer.ViewLayer r2 = r3.viewLayer
            int r2 = r2.getWidth()
            r1.right = r2
            androidx.compose.ui.graphics.layer.ViewLayer r2 = r3.viewLayer
            int r2 = r2.getHeight()
            r1.bottom = r2
            goto L29
        L28:
            r1 = 0
        L29:
            r0.setClipBounds(r1)
        L2c:
            return
    }

    private final void updateLayerProperties() {
            r1 = this;
            boolean r0 = r1.requiresCompositingLayer()
            if (r0 == 0) goto L10
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r0 = r0.m4478getOffscreenke2Ky5w()
            r1.m4512applyCompositingLayerWpw9cng(r0)
            goto L17
        L10:
            int r0 = r1.mo4501getCompositingStrategyke2Ky5w()
            r1.m4512applyCompositingLayerWpw9cng(r0)
        L17:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public android.graphics.Matrix calculateMatrix() {
            r1 = this;
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            android.graphics.Matrix r0 = r0.getMatrix()
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void discardDisplayList() {
            r2 = this;
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r0 = r2.layerContainer
            androidx.compose.ui.graphics.layer.ViewLayer r1 = r2.viewLayer
            android.view.View r1 = (android.view.View) r1
            r0.removeViewInLayout(r1)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void draw(androidx.compose.ui.graphics.Canvas r6) {
            r5 = this;
            r5.updateClipBounds()
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r6)
            boolean r1 = r0.isHardwareAccelerated()
            if (r1 == 0) goto L1c
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r0 = r5.layerContainer
            androidx.compose.ui.graphics.layer.ViewLayer r1 = r5.viewLayer
            r2 = r1
            android.view.View r2 = (android.view.View) r2
            long r3 = r1.getDrawingTime()
            r0.drawChild$ui_graphics_release(r6, r2, r3)
            goto L23
        L1c:
            android.graphics.Picture r6 = r5.picture
            if (r6 == 0) goto L23
            r0.drawPicture(r6)
        L23:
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
            r2 = this;
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r2.viewLayer
            float r0 = r0.getCameraDistance()
            android.content.res.Resources r1 = r2.resources
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
    }

    public final androidx.compose.ui.graphics.CanvasHolder getCanvasHolder() {
            r1 = this;
            androidx.compose.ui.graphics.CanvasHolder r0 = r1.canvasHolder
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public boolean getClip() {
            r1 = this;
            boolean r0 = r1.clipToBounds
            if (r0 != 0) goto Lf
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            boolean r0 = r0.getClipToOutline()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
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
            r0 = r17
            r2 = r18
            r3 = r20
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r1.viewLayer
            android.view.ViewParent r4 = r4.getParent()
            if (r4 != 0) goto L19
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r4 = r1.layerContainer
            androidx.compose.ui.graphics.layer.ViewLayer r5 = r1.viewLayer
            android.view.View r5 = (android.view.View) r5
            r4.addView(r5)
        L19:
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r1.viewLayer
            r5 = r19
            r4.setDrawParams(r0, r2, r5, r3)
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r1.viewLayer
            boolean r4 = r4.isAttachedToWindow()
            if (r4 == 0) goto Lc5
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r1.viewLayer
            r5 = 4
            r4.setVisibility(r5)
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r1.viewLayer
            r5 = 0
            r4.setVisibility(r5)
            r16.recordDrawingOperations()
            android.graphics.Picture r4 = r1.picture
            if (r4 == 0) goto Lc5
            long r5 = r1.size
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            long r6 = r1.size
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
            android.graphics.Canvas r5 = r4.beginRecording(r5, r6)
            androidx.compose.ui.graphics.CanvasHolder r6 = r1.pictureCanvasHolder     // Catch: java.lang.Throwable -> Lc0
            if (r6 == 0) goto Lbc
            androidx.compose.ui.graphics.AndroidCanvas r7 = r6.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc0
            android.graphics.Canvas r7 = r7.getInternalCanvas()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.AndroidCanvas r8 = r6.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc0
            r8.setInternalCanvas(r5)     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.AndroidCanvas r5 = r6.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.Canvas r5 = (androidx.compose.ui.graphics.Canvas) r5     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r8 = r1.pictureDrawScope     // Catch: java.lang.Throwable -> Lc0
            if (r8 == 0) goto Laf
            long r9 = r1.size     // Catch: java.lang.Throwable -> Lc0
            long r9 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r9)     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r11 = r8.getDrawParams()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.unit.Density r12 = r11.component1()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.unit.LayoutDirection r13 = r11.component2()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.Canvas r14 = r11.component3()     // Catch: java.lang.Throwable -> Lc0
            r19 = r6
            r15 = r7
            long r6 = r11.m4313component4NHjbRc()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r11 = r8.getDrawParams()     // Catch: java.lang.Throwable -> Lc0
            r11.setDensity(r0)     // Catch: java.lang.Throwable -> Lc0
            r11.setLayoutDirection(r2)     // Catch: java.lang.Throwable -> Lc0
            r11.setCanvas(r5)     // Catch: java.lang.Throwable -> Lc0
            r11.m4316setSizeuvyYCjk(r9)     // Catch: java.lang.Throwable -> Lc0
            r5.save()     // Catch: java.lang.Throwable -> Lc0
            r3.invoke(r8)     // Catch: java.lang.Throwable -> Lc0
            r5.restore()     // Catch: java.lang.Throwable -> Lc0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r8.getDrawParams()     // Catch: java.lang.Throwable -> Lc0
            r0.setDensity(r12)     // Catch: java.lang.Throwable -> Lc0
            r0.setLayoutDirection(r13)     // Catch: java.lang.Throwable -> Lc0
            r0.setCanvas(r14)     // Catch: java.lang.Throwable -> Lc0
            r0.m4316setSizeuvyYCjk(r6)     // Catch: java.lang.Throwable -> Lc0
            goto Lb2
        Laf:
            r19 = r6
            r15 = r7
        Lb2:
            androidx.compose.ui.graphics.AndroidCanvas r0 = r19.getAndroidCanvas()     // Catch: java.lang.Throwable -> Lc0
            r2 = r15
            r0.setInternalCanvas(r2)     // Catch: java.lang.Throwable -> Lc0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc0
        Lbc:
            r4.endRecording()
            goto Lc5
        Lc0:
            r0 = move-exception
            r4.endRecording()
            throw r0
        Lc5:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setAlpha(float r2) {
            r1 = this;
            r1.alpha = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setAlpha(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setAmbientShadowColor-8_81llA */
    public void mo4504setAmbientShadowColor8_81llA(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L15
            r2.ambientShadowColor = r3
            androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper28 r0 = androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper28.INSTANCE
            androidx.compose.ui.graphics.layer.ViewLayer r1 = r2.viewLayer
            android.view.View r1 = (android.view.View) r1
            int r3 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r0.setOutlineAmbientShadowColor(r1, r3)
        L15:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setBlendMode-s9anfk8 */
    public void mo4505setBlendModes9anfk8(int r3) {
            r2 = this;
            r2.blendMode = r3
            android.graphics.Paint r0 = r2.obtainLayerPaint()
            android.graphics.PorterDuffXfermode r1 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r3 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.m3692toPorterDuffModes9anfk8(r3)
            r1.<init>(r3)
            android.graphics.Xfermode r1 = (android.graphics.Xfermode) r1
            r0.setXfermode(r1)
            r2.updateLayerProperties()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setCameraDistance(float r3) {
            r2 = this;
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r2.viewLayer
            android.content.res.Resources r1 = r2.resources
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            float r1 = (float) r1
            float r3 = r3 * r1
            r0.setCameraDistance(r3)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setClip(boolean r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == 0) goto La
            boolean r2 = r3.outlineIsProvided
            if (r2 != 0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            r3.clipToBounds = r2
            r3.clipBoundsInvalidated = r1
            androidx.compose.ui.graphics.layer.ViewLayer r2 = r3.viewLayer
            if (r4 == 0) goto L18
            boolean r4 = r3.outlineIsProvided
            if (r4 == 0) goto L18
            r0 = r1
        L18:
            r2.setClipToOutline(r0)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setColorFilter(androidx.compose.ui.graphics.ColorFilter r2) {
            r1 = this;
            r1.colorFilter = r2
            android.graphics.Paint r0 = r1.obtainLayerPaint()
            if (r2 == 0) goto Ld
            android.graphics.ColorFilter r2 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.asAndroidColorFilter(r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            r0.setColorFilter(r2)
            r1.updateLayerProperties()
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
    public void setOutline(android.graphics.Outline r5) {
            r4 = this;
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r4.viewLayer
            boolean r0 = r0.setLayerOutline(r5)
            boolean r1 = r4.getClip()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1d
            if (r5 == 0) goto L1d
            androidx.compose.ui.graphics.layer.ViewLayer r1 = r4.viewLayer
            r1.setClipToOutline(r3)
            boolean r1 = r4.clipToBounds
            if (r1 == 0) goto L1d
            r4.clipToBounds = r2
            r4.clipBoundsInvalidated = r3
        L1d:
            if (r5 == 0) goto L20
            r2 = r3
        L20:
            r4.outlineIsProvided = r2
            if (r0 != 0) goto L2c
            androidx.compose.ui.graphics.layer.ViewLayer r5 = r4.viewLayer
            r5.invalidate()
            r4.recordDrawingOperations()
        L2c:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setPivotOffset-k-4lQ0M */
    public void mo4507setPivotOffsetk4lQ0M(long r4) {
            r3 = this;
            r3.pivotOffset = r4
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r4)
            if (r0 == 0) goto L38
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r4 < r5) goto L18
            androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper28 r4 = androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper28.INSTANCE
            androidx.compose.ui.graphics.layer.ViewLayer r5 = r3.viewLayer
            android.view.View r5 = (android.view.View) r5
            r4.resetPivot(r5)
            goto L4d
        L18:
            r4 = 1
            r3.shouldManuallySetCenterPivot = r4
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r3.viewLayer
            long r0 = r3.size
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            r4.setPivotX(r5)
            androidx.compose.ui.graphics.layer.ViewLayer r4 = r3.viewLayer
            long r1 = r3.size
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            float r5 = (float) r5
            float r5 = r5 / r0
            r4.setPivotY(r5)
            goto L4d
        L38:
            r0 = 0
            r3.shouldManuallySetCenterPivot = r0
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r3.viewLayer
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            r0.setPivotX(r1)
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r3.viewLayer
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            r0.setPivotY(r4)
        L4d:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setPosition-H0pRuoY */
    public void mo4508setPositionH0pRuoY(int r4, int r5, long r6) {
            r3 = this;
            long r0 = r3.size
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r6)
            if (r0 != 0) goto L3f
            boolean r0 = r3.getClip()
            if (r0 == 0) goto L11
            r0 = 1
            r3.clipBoundsInvalidated = r0
        L11:
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r3.viewLayer
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            int r1 = r1 + r4
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
            int r2 = r2 + r5
            r0.layout(r4, r5, r1, r2)
            r3.size = r6
            boolean r0 = r3.shouldManuallySetCenterPivot
            if (r0 == 0) goto L55
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r3.viewLayer
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.setPivotX(r1)
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r3.viewLayer
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
            float r6 = (float) r6
            float r6 = r6 / r2
            r0.setPivotY(r6)
            goto L55
        L3f:
            int r6 = r3.x
            if (r6 == r4) goto L4a
            androidx.compose.ui.graphics.layer.ViewLayer r7 = r3.viewLayer
            int r6 = r4 - r6
            r7.offsetLeftAndRight(r6)
        L4a:
            int r6 = r3.y
            if (r6 == r5) goto L55
            androidx.compose.ui.graphics.layer.ViewLayer r7 = r3.viewLayer
            int r6 = r5 - r6
            r7.offsetTopAndBottom(r6)
        L55:
            r3.x = r4
            r3.y = r5
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r3) {
            r2 = this;
            r2.renderEffect = r3
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L11
            androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper31 r0 = androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper31.INSTANCE
            androidx.compose.ui.graphics.layer.ViewLayer r1 = r2.viewLayer
            android.view.View r1 = (android.view.View) r1
            r0.setRenderEffect(r1, r3)
        L11:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationX(float r2) {
            r1 = this;
            r1.rotationX = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setRotationX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationY(float r2) {
            r1 = this;
            r1.rotationY = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setRotationY(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationZ(float r2) {
            r1 = this;
            r1.rotationZ = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setRotation(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setScaleX(float r2) {
            r1 = this;
            r1.scaleX = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setScaleX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setScaleY(float r2) {
            r1 = this;
            r1.scaleY = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setScaleY(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setShadowElevation(float r2) {
            r1 = this;
            r1.shadowElevation = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setElevation(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setSpotShadowColor-8_81llA */
    public void mo4509setSpotShadowColor8_81llA(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L15
            r2.spotShadowColor = r3
            androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper28 r0 = androidx.compose.ui.graphics.layer.ViewLayerVerificationHelper28.INSTANCE
            androidx.compose.ui.graphics.layer.ViewLayer r1 = r2.viewLayer
            android.view.View r1 = (android.view.View) r1
            int r3 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r0.setOutlineSpotShadowColor(r1, r3)
        L15:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setTranslationX(float r2) {
            r1 = this;
            r1.translationX = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setTranslationX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setTranslationY(float r2) {
            r1 = this;
            r1.translationY = r2
            androidx.compose.ui.graphics.layer.ViewLayer r0 = r1.viewLayer
            r0.setTranslationY(r2)
            return
    }
}
