package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsLayerV29.android.kt */
@kotlin.Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010h\u001a\u00020iH\u0002J\b\u0010j\u001a\u00020<H\u0016J\b\u0010k\u001a\u00020iH\u0016J\u0010\u0010l\u001a\u00020i2\u0006\u0010m\u001a\u00020nH\u0016J\b\u0010o\u001a\u00020:H\u0002J9\u0010p\u001a\u00020i2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020v2\u0017\u0010w\u001a\u0013\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020i0x¢\u0006\u0002\bzH\u0016J\b\u0010{\u001a\u00020!H\u0002J\b\u0010|\u001a\u00020!H\u0002J\u0012\u0010}\u001a\u00020i2\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0016J2\u0010\u0080\u0001\u001a\u00020i2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0007\u0010]\u001a\u00030\u0084\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\t\u0010\u0087\u0001\u001a\u00020iH\u0002J!\u0010\u0088\u0001\u001a\u00020i*\u00020J2\u0006\u00100\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR,\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R,\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0017@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\"\u001a\u00020!2\u0006\u0010\t\u001a\u00020!@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\t\u001a\u0004\u0018\u00010)@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R,\u00100\u001a\u00020/2\u0006\u0010\t\u001a\u00020/@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u0014\u00103\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010$R\u001a\u00105\u001a\u00020!X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010$\"\u0004\b6\u0010&R\u0014\u00107\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0013R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0013R,\u0010@\u001a\u00020?2\u0006\u0010\t\u001a\u00020?@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\bA\u0010\u0013\"\u0004\bB\u0010\u0015R(\u0010D\u001a\u0004\u0018\u00010C2\b\u0010\t\u001a\u0004\u0018\u00010C@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u000e\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010K\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\r\"\u0004\bM\u0010\u000fR$\u0010N\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\r\"\u0004\bP\u0010\u000fR$\u0010Q\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\r\"\u0004\bS\u0010\u000fR$\u0010T\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\r\"\u0004\bV\u0010\u000fR$\u0010W\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\r\"\u0004\bY\u0010\u000fR$\u0010Z\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\r\"\u0004\b\\\u0010\u000fR\u0016\u0010]\u001a\u00020^X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0016R,\u0010_\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b`\u0010\u0013\"\u0004\ba\u0010\u0015R$\u0010b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\r\"\u0004\bd\u0010\u000fR$\u0010e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\r\"\u0004\bg\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008b\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerV29;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "ownerId", "", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasDrawScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "(JLandroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "J", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "getBlendMode-0nO6VwU", "()I", "setBlendMode-s9anfk8", "(I)V", "I", "cameraDistance", "getCameraDistance", "setCameraDistance", "", "clip", "getClip", "()Z", "setClip", "(Z)V", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy-ke2Ky5w", "setCompositingStrategy-Wpw9cng", "hasDisplayList", "getHasDisplayList", "isInvalidated", "setInvalidated", "layerId", "getLayerId", "layerPaint", "Landroid/graphics/Paint;", "matrix", "Landroid/graphics/Matrix;", "outlineIsProvided", "getOwnerId", "Landroidx/compose/ui/geometry/Offset;", "pivotOffset", "getPivotOffset-F1C5BW0", "setPivotOffset-k-4lQ0M", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderNode", "Landroid/graphics/RenderNode;", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "size", "Landroidx/compose/ui/geometry/Size;", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "applyClip", "", "calculateMatrix", "discardDisplayList", "draw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "obtainLayerPaint", "record", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "requiresCompositingLayer", "requiresLayerPaint", "setOutline", "outline", "Landroid/graphics/Outline;", "setPosition", "x", "", "y", "Landroidx/compose/ui/unit/IntSize;", "setPosition-H0pRuoY", "(IIJ)V", "updateLayerProperties", "applyCompositingStrategy", "applyCompositingStrategy-Z1X6vPc", "(Landroid/graphics/RenderNode;I)V", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayerV29 implements androidx.compose.ui.graphics.layer.GraphicsLayerImpl {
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
    private android.graphics.Paint layerPaint;
    private android.graphics.Matrix matrix;
    private boolean outlineIsProvided;
    private final long ownerId;
    private long pivotOffset;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private final android.graphics.RenderNode renderNode;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private float shadowElevation;
    private long size;
    private long spotShadowColor;
    private float translationX;
    private float translationY;

    public GraphicsLayerV29(long r1, androidx.compose.ui.graphics.CanvasHolder r3, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4) {
            r0 = this;
            r0.<init>()
            r0.ownerId = r1
            r0.canvasHolder = r3
            r0.canvasDrawScope = r4
            android.graphics.RenderNode r1 = new android.graphics.RenderNode
            java.lang.String r2 = "graphicsLayer"
            r1.<init>(r2)
            r0.renderNode = r1
            androidx.compose.ui.geometry.Size$Companion r2 = androidx.compose.ui.geometry.Size.Companion
            long r2 = r2.m3677getZeroNHjbRc()
            r0.size = r2
            r2 = 0
            r1.setClipToBounds(r2)
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r2 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r2 = r2.m4476getAutoke2Ky5w()
            r0.m4511applyCompositingStrategyZ1X6vPc(r1, r2)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.alpha = r1
            androidx.compose.ui.graphics.BlendMode$Companion r2 = androidx.compose.ui.graphics.BlendMode.Companion
            int r2 = r2.m3782getSrcOver0nO6VwU()
            r0.blendMode = r2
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
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4476getAutoke2Ky5w()
            r0.compositingStrategy = r1
            r1 = 1
            r0.isInvalidated = r1
            return
    }

    public /* synthetic */ GraphicsLayerV29(long r1, androidx.compose.ui.graphics.CanvasHolder r3, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 2
            if (r6 == 0) goto L9
            androidx.compose.ui.graphics.CanvasHolder r3 = new androidx.compose.ui.graphics.CanvasHolder
            r3.<init>()
        L9:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r4.<init>()
        L12:
            r0.<init>(r1, r3, r4)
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
            android.graphics.RenderNode r2 = r4.renderNode
            r2.setClipToBounds(r0)
        L26:
            boolean r0 = r4.clipToOutline
            if (r1 == r0) goto L31
            r4.clipToOutline = r1
            android.graphics.RenderNode r0 = r4.renderNode
            r0.setClipToOutline(r1)
        L31:
            return
    }

    /* renamed from: applyCompositingStrategy-Z1X6vPc  reason: not valid java name */
    private final void m4511applyCompositingStrategyZ1X6vPc(android.graphics.RenderNode r3, int r4) {
            r2 = this;
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r0 = r0.m4478getOffscreenke2Ky5w()
            boolean r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r4, r0)
            r1 = 1
            if (r0 == 0) goto L16
            android.graphics.Paint r4 = r2.layerPaint
            r3.setUseCompositingLayer(r1, r4)
            r3.setHasOverlappingRendering(r1)
            goto L34
        L16:
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r0 = r0.m4477getModulateAlphake2Ky5w()
            boolean r4 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r4, r0)
            r0 = 0
            if (r4 == 0) goto L2c
            android.graphics.Paint r4 = r2.layerPaint
            r3.setUseCompositingLayer(r0, r4)
            r3.setHasOverlappingRendering(r0)
            goto L34
        L2c:
            android.graphics.Paint r4 = r2.layerPaint
            r3.setUseCompositingLayer(r0, r4)
            r3.setHasOverlappingRendering(r1)
        L34:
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
            if (r0 != 0) goto L1f
            boolean r0 = r2.requiresLayerPaint()
            if (r0 != 0) goto L1f
            androidx.compose.ui.graphics.RenderEffect r0 = r2.getRenderEffect()
            if (r0 == 0) goto L1d
            goto L1f
        L1d:
            r0 = 0
            goto L20
        L1f:
            r0 = 1
        L20:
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

    private final void updateLayerProperties() {
            r2 = this;
            boolean r0 = r2.requiresCompositingLayer()
            if (r0 == 0) goto L12
            android.graphics.RenderNode r0 = r2.renderNode
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r1 = r1.m4478getOffscreenke2Ky5w()
            r2.m4511applyCompositingStrategyZ1X6vPc(r0, r1)
            goto L1b
        L12:
            android.graphics.RenderNode r0 = r2.renderNode
            int r1 = r2.mo4501getCompositingStrategyke2Ky5w()
            r2.m4511applyCompositingStrategyZ1X6vPc(r0, r1)
        L1b:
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
            android.graphics.RenderNode r1 = r2.renderNode
            r1.getMatrix(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void discardDisplayList() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.discardDisplayList()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void draw(androidx.compose.ui.graphics.Canvas r2) {
            r1 = this;
            android.graphics.Canvas r2 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r2)
            android.graphics.RenderNode r0 = r1.renderNode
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
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r0 = r0.hasDisplayList()
            return r0
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public long getLayerId() {
            r2 = this;
            android.graphics.RenderNode r0 = r2.renderNode
            long r0 = r0.getUniqueId()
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
    public void record(androidx.compose.ui.unit.Density r5, androidx.compose.ui.unit.LayoutDirection r6, androidx.compose.ui.graphics.layer.GraphicsLayer r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r8) {
            r4 = this;
            android.graphics.RenderNode r0 = r4.renderNode
            android.graphics.RecordingCanvas r0 = r0.beginRecording()
            androidx.compose.ui.graphics.CanvasHolder r1 = r4.canvasHolder     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.AndroidCanvas r2 = r1.getAndroidCanvas()     // Catch: java.lang.Throwable -> L4c
            android.graphics.Canvas r2 = r2.getInternalCanvas()     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.AndroidCanvas r3 = r1.getAndroidCanvas()     // Catch: java.lang.Throwable -> L4c
            android.graphics.Canvas r0 = (android.graphics.Canvas) r0     // Catch: java.lang.Throwable -> L4c
            r3.setInternalCanvas(r0)     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.AndroidCanvas r0 = r1.getAndroidCanvas()     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.Canvas r0 = (androidx.compose.ui.graphics.Canvas) r0     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = r4.canvasDrawScope     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.drawscope.DrawContext r3 = r3.getDrawContext()     // Catch: java.lang.Throwable -> L4c
            r3.setDensity(r5)     // Catch: java.lang.Throwable -> L4c
            r3.setLayoutDirection(r6)     // Catch: java.lang.Throwable -> L4c
            r3.setGraphicsLayer(r7)     // Catch: java.lang.Throwable -> L4c
            long r5 = r4.size     // Catch: java.lang.Throwable -> L4c
            r3.mo4318setSizeuvyYCjk(r5)     // Catch: java.lang.Throwable -> L4c
            r3.setCanvas(r0)     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5 = r4.canvasDrawScope     // Catch: java.lang.Throwable -> L4c
            r8.invoke(r5)     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.graphics.AndroidCanvas r5 = r1.getAndroidCanvas()     // Catch: java.lang.Throwable -> L4c
            r5.setInternalCanvas(r2)     // Catch: java.lang.Throwable -> L4c
            android.graphics.RenderNode r5 = r4.renderNode
            r5.endRecording()
            r5 = 0
            r4.setInvalidated(r5)
            return
        L4c:
            r5 = move-exception
            android.graphics.RenderNode r6 = r4.renderNode
            r6.endRecording()
            throw r5
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setAlpha(float r2) {
            r1 = this;
            r1.alpha = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setAlpha(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setAmbientShadowColor-8_81llA */
    public void mo4504setAmbientShadowColor8_81llA(long r2) {
            r1 = this;
            r1.ambientShadowColor = r2
            android.graphics.RenderNode r0 = r1.renderNode
            int r2 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r2)
            r0.setAmbientShadowColor(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setBlendMode-s9anfk8 */
    public void mo4505setBlendModes9anfk8(int r2) {
            r1 = this;
            r1.blendMode = r2
            android.graphics.Paint r0 = r1.obtainLayerPaint()
            android.graphics.BlendMode r2 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.m3691toAndroidBlendModes9anfk8(r2)
            r0.setBlendMode(r2)
            r1.updateLayerProperties()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setCameraDistance(float r2) {
            r1 = this;
            r1.cameraDistance = r2
            android.graphics.RenderNode r0 = r1.renderNode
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
    public void setOutline(android.graphics.Outline r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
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
    public void mo4507setPivotOffsetk4lQ0M(long r3) {
            r2 = this;
            r2.pivotOffset = r3
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r3)
            if (r0 == 0) goto Le
            android.graphics.RenderNode r3 = r2.renderNode
            r3.resetPivot()
            goto L20
        Le:
            android.graphics.RenderNode r0 = r2.renderNode
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            r0.setPivotX(r1)
            android.graphics.RenderNode r0 = r2.renderNode
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r0.setPivotY(r3)
        L20:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setPosition-H0pRuoY */
    public void mo4508setPositionH0pRuoY(int r4, int r5, long r6) {
            r3 = this;
            android.graphics.RenderNode r0 = r3.renderNode
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            int r1 = r1 + r4
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
            int r2 = r2 + r5
            r0.setPosition(r4, r5, r1, r2)
            long r4 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r6)
            r3.size = r4
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r3) {
            r2 = this;
            r2.renderEffect = r3
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Lf
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper r0 = androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper.INSTANCE
            android.graphics.RenderNode r1 = r2.renderNode
            r0.setRenderEffect(r1, r3)
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationX(float r2) {
            r1 = this;
            r1.rotationX = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setRotationX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationY(float r2) {
            r1 = this;
            r1.rotationY = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setRotationY(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setRotationZ(float r2) {
            r1 = this;
            r1.rotationZ = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setRotationZ(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setScaleX(float r2) {
            r1 = this;
            r1.scaleX = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setScaleX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setScaleY(float r2) {
            r1 = this;
            r1.scaleY = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setScaleY(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setShadowElevation(float r2) {
            r1 = this;
            r1.shadowElevation = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setElevation(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    /* renamed from: setSpotShadowColor-8_81llA */
    public void mo4509setSpotShadowColor8_81llA(long r2) {
            r1 = this;
            r1.spotShadowColor = r2
            android.graphics.RenderNode r0 = r1.renderNode
            int r2 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r2)
            r0.setSpotShadowColor(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setTranslationX(float r2) {
            r1 = this;
            r1.translationX = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setTranslationX(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.layer.GraphicsLayerImpl
    public void setTranslationY(float r2) {
            r1 = this;
            r1.translationY = r2
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setTranslationY(r2)
            return
    }
}
