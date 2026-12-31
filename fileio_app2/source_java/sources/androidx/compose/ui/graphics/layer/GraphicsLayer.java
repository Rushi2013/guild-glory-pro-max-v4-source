package androidx.compose.ui.graphics.layer;
/* compiled from: AndroidGraphicsLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ¶\u00012\u00020\u0001:\u0002¶\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0085\u0001\u001a\u0002082\u0007\u0010\u0086\u0001\u001a\u00020\u0000H\u0002J\t\u0010\u0087\u0001\u001a\u000208H\u0002J\t\u0010\u0088\u0001\u001a\u000208H\u0002J\u000f\u0010\u0089\u0001\u001a\u000208H\u0000¢\u0006\u0003\b\u008a\u0001J$\u0010\u008b\u0001\u001a\u0002082\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0003\b\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u0002082\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0000¢\u0006\u0003\b\u0091\u0001J\u000f\u0010\u0092\u0001\u001a\u000208H\u0001¢\u0006\u0003\b\u0093\u0001J\t\u0010\u0094\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0095\u0001\u001a\u000208H\u0002J\t\u0010\u0096\u0001\u001a\u000208H\u0002JE\u0010\u0097\u0001\u001a\u0002082\u0006\u00103\u001a\u0002042\u0006\u0010C\u001a\u00020D2\u0006\u0010r\u001a\u00020q2\u0018\u0010\u0098\u0001\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020806¢\u0006\u0002\b9ø\u0001\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\t\u0010\u009b\u0001\u001a\u000208H\u0002J\t\u0010\u009c\u0001\u001a\u000208H\u0002J\u000f\u0010\u009d\u0001\u001a\u000208H\u0000¢\u0006\u0003\b\u009e\u0001J\t\u0010\u009f\u0001\u001a\u000208H\u0002J5\u0010 \u0001\u001a\u0003H¡\u0001\"\u0005\b\u0000\u0010¡\u00012\u001b\u0010\u0098\u0001\u001a\u0016\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020f\u0012\u0005\u0012\u0003H¡\u00010¢\u0001H\u0082\b¢\u0006\u0003\u0010£\u0001J\u0010\u0010¤\u0001\u001a\u0002082\u0007\u0010¥\u0001\u001a\u00020JJ%\u0010¦\u0001\u001a\u0002082\u0006\u0010{\u001a\u00020z2\u0006\u0010r\u001a\u00020qH\u0002ø\u0001\u0000¢\u0006\u0006\b§\u0001\u0010¨\u0001J'\u0010©\u0001\u001a\u0002082\b\b\u0002\u0010{\u001a\u00020O2\b\b\u0002\u0010r\u001a\u00020fø\u0001\u0000¢\u0006\u0006\bª\u0001\u0010¨\u0001J2\u0010«\u0001\u001a\u0002082\b\b\u0002\u0010{\u001a\u00020O2\b\b\u0002\u0010r\u001a\u00020f2\t\b\u0002\u0010¬\u0001\u001a\u00020\bø\u0001\u0000¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0011\u0010¯\u0001\u001a\u00030°\u0001H\u0086@¢\u0006\u0003\u0010±\u0001J\u0013\u0010²\u0001\u001a\u0002082\b\u0010³\u0001\u001a\u00030´\u0001H\u0002J\u0014\u0010µ\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010¥\u0001\u001a\u00020JH\u0002R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00168F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\rR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\"\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u0012\u0012\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u0007\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00100\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020/8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u00105\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020806¢\u0006\u0002\b9X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010?\u001a\u00020!2\u0006\u0010>\u001a\u00020!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010&R\u0011\u0010@\u001a\u00020A8F¢\u0006\u0006\u001a\u0004\bB\u0010\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010E\u001a\u00020=8F¢\u0006\u0006\u001a\u0004\bF\u0010GR\u000e\u0010H\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010K\u001a\u00020A8F¢\u0006\u0006\u001a\u0004\bL\u0010\u0011R\u000e\u0010M\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010P\u001a\u00020O2\u0006\u0010\u0007\u001a\u00020O@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010S\u001a\u0004\bQ\u0010\u0011\"\u0004\bR\u0010\u0013R(\u0010U\u001a\u0004\u0018\u00010T2\b\u0010\u0007\u001a\u0004\u0018\u00010T8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010Z\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010\u000b\"\u0004\b\\\u0010\rR$\u0010]\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010\u000b\"\u0004\b_\u0010\rR$\u0010`\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010\u000b\"\u0004\bb\u0010\rR\u0010\u0010c\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010e\u001a\u00020fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010SR\u0016\u0010g\u001a\u00020OX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010SR$\u0010h\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010\u000b\"\u0004\bj\u0010\rR$\u0010k\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010\u000b\"\u0004\bm\u0010\rR$\u0010n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010\u000b\"\u0004\bp\u0010\rR,\u0010r\u001a\u00020q2\u0006\u0010\u0007\u001a\u00020q@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010S\u001a\u0004\bs\u0010\u0011\"\u0004\bt\u0010\u0013R\u0010\u0010u\u001a\u0004\u0018\u00010vX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010w\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bx\u0010\u0011\"\u0004\by\u0010\u0013R,\u0010{\u001a\u00020z2\u0006\u0010\u0007\u001a\u00020z@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010S\u001a\u0004\b|\u0010\u0011\"\u0004\b}\u0010\u0013R%\u0010~\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010\u000b\"\u0005\b\u0080\u0001\u0010\rR'\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010\u000b\"\u0005\b\u0083\u0001\u0010\rR\u000f\u0010\u0084\u0001\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006·\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "", "impl", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "layerManager", "Landroidx/compose/ui/graphics/layer/LayerManager;", "(Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;Landroidx/compose/ui/graphics/layer/LayerManager;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "androidOutline", "Landroid/graphics/Outline;", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "getBlendMode-0nO6VwU", "()I", "setBlendMode-s9anfk8", "(I)V", "cameraDistance", "getCameraDistance", "setCameraDistance", "childDependenciesTracker", "Landroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker;", "", "clip", "getClip$annotations", "()V", "getClip", "()Z", "setClip", "(Z)V", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy-ke2Ky5w", "setCompositingStrategy-Wpw9cng", "density", "Landroidx/compose/ui/unit/Density;", "drawBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "getImpl$ui_graphics_release", "()Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "internalOutline", "Landroidx/compose/ui/graphics/Outline;", "<set-?>", "isReleased", "layerId", "", "getLayerId", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "outline", "getOutline", "()Landroidx/compose/ui/graphics/Outline;", "outlineDirty", "outlinePath", "Landroidx/compose/ui/graphics/Path;", "ownerViewId", "getOwnerViewId", "parentLayerUsages", "", "Landroidx/compose/ui/geometry/Offset;", "pivotOffset", "getPivotOffset-F1C5BW0", "setPivotOffset-k-4lQ0M", "J", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "roundRectClipPath", "roundRectCornerRadius", "roundRectOutlineSize", "Landroidx/compose/ui/geometry/Size;", "roundRectOutlineTopLeft", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "Landroidx/compose/ui/unit/IntSize;", "size", "getSize-YbymL2g", "setSize-ozmzZPI", "softwareLayerPaint", "Landroidx/compose/ui/graphics/Paint;", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "Landroidx/compose/ui/unit/IntOffset;", "topLeft", "getTopLeft-nOcc-ac", "setTopLeft--gyyYBs", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "usePathForClip", "addSubLayer", "graphicsLayer", "configureOutline", "discardContentIfReleasedAndHaveNoParentLayerUsages", "discardDisplayList", "discardDisplayList$ui_graphics_release", "draw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "parentLayer", "draw$ui_graphics_release", "drawForPersistence", "drawForPersistence$ui_graphics_release", "emulateTrimMemory", "emulateTrimMemory$ui_graphics_release", "obtainAndroidOutline", "onAddedToParentLayer", "onRemovedFromParentLayer", "record", "block", "record-mL-hObY", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;JLkotlin/jvm/functions/Function1;)V", "recordInternal", "recreateDisplayListIfNeeded", "release", "release$ui_graphics_release", "resetOutlineParams", "resolveOutlinePosition", "T", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "setPathOutline", "path", "setPosition", "setPosition-VbeCjmY", "(JJ)V", "setRectOutline", "setRectOutline-tz77jQw", "setRoundRectOutline", "cornerRadius", "setRoundRectOutline-TNW_H78", "(JJF)V", "toImageBitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transformCanvas", "androidCanvas", "Landroid/graphics/Canvas;", "updatePathOutline", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayer {
    public static final androidx.compose.ui.graphics.layer.GraphicsLayer.Companion Companion = null;
    private static final androidx.compose.ui.graphics.layer.LayerSnapshotImpl SnapshotImpl = null;
    private android.graphics.Outline androidOutline;
    private final androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker childDependenciesTracker;
    private androidx.compose.ui.unit.Density density;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> drawBlock;
    private final androidx.compose.ui.graphics.layer.GraphicsLayerImpl impl;
    private androidx.compose.ui.graphics.Outline internalOutline;
    private boolean isReleased;
    private final androidx.compose.ui.graphics.layer.LayerManager layerManager;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private boolean outlineDirty;
    private androidx.compose.ui.graphics.Path outlinePath;
    private int parentLayerUsages;
    private long pivotOffset;
    private androidx.compose.ui.graphics.Path roundRectClipPath;
    private float roundRectCornerRadius;
    private long roundRectOutlineSize;
    private long roundRectOutlineTopLeft;
    private long size;
    private androidx.compose.ui.graphics.Paint softwareLayerPaint;
    private long topLeft;
    private boolean usePathForClip;

    /* compiled from: AndroidGraphicsLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayer$Companion;", "", "()V", "SnapshotImpl", "Landroidx/compose/ui/graphics/layer/LayerSnapshotImpl;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

    static {
            androidx.compose.ui.graphics.layer.GraphicsLayer$Companion r0 = new androidx.compose.ui.graphics.layer.GraphicsLayer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayer.Companion = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L13
            androidx.compose.ui.graphics.layer.LayerSnapshotV28 r0 = androidx.compose.ui.graphics.layer.LayerSnapshotV28.INSTANCE
            androidx.compose.ui.graphics.layer.LayerSnapshotImpl r0 = (androidx.compose.ui.graphics.layer.LayerSnapshotImpl) r0
            goto L24
        L13:
            androidx.compose.ui.graphics.layer.SurfaceUtils r0 = androidx.compose.ui.graphics.layer.SurfaceUtils.INSTANCE
            boolean r0 = r0.isLockHardwareCanvasAvailable()
            if (r0 == 0) goto L20
            androidx.compose.ui.graphics.layer.LayerSnapshotV22 r0 = androidx.compose.ui.graphics.layer.LayerSnapshotV22.INSTANCE
            androidx.compose.ui.graphics.layer.LayerSnapshotImpl r0 = (androidx.compose.ui.graphics.layer.LayerSnapshotImpl) r0
            goto L24
        L20:
            androidx.compose.ui.graphics.layer.LayerSnapshotV21 r0 = androidx.compose.ui.graphics.layer.LayerSnapshotV21.INSTANCE
            androidx.compose.ui.graphics.layer.LayerSnapshotImpl r0 = (androidx.compose.ui.graphics.layer.LayerSnapshotImpl) r0
        L24:
            androidx.compose.ui.graphics.layer.GraphicsLayer.SnapshotImpl = r0
            return
    }

    public GraphicsLayer(androidx.compose.ui.graphics.layer.GraphicsLayerImpl r3, androidx.compose.ui.graphics.layer.LayerManager r4) {
            r2 = this;
            r2.<init>()
            r2.impl = r3
            r2.layerManager = r4
            androidx.compose.ui.unit.Density r4 = androidx.compose.ui.graphics.drawscope.DrawContextKt.getDefaultDensity()
            r2.density = r4
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r2.layoutDirection = r4
            androidx.compose.ui.graphics.layer.GraphicsLayer$drawBlock$1 r4 = androidx.compose.ui.graphics.layer.GraphicsLayer$drawBlock$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2.drawBlock = r4
            r4 = 1
            r2.outlineDirty = r4
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r4.m3615getZeroF1C5BW0()
            r2.roundRectOutlineTopLeft = r0
            androidx.compose.ui.geometry.Size$Companion r4 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r4.m3676getUnspecifiedNHjbRc()
            r2.roundRectOutlineSize = r0
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r4 = new androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker
            r4.<init>()
            r2.childDependenciesTracker = r4
            r4 = 0
            r3.setClip(r4)
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r3 = r3.m6437getZeronOccac()
            r2.topLeft = r3
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r3 = r3.m6474getZeroYbymL2g()
            r2.size = r3
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3614getUnspecifiedF1C5BW0()
            r2.pivotOffset = r3
            return
    }

    private final void addSubLayer(androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r1.childDependenciesTracker
            boolean r0 = r0.onDependencyAdded(r2)
            if (r0 == 0) goto Lb
            r2.onAddedToParentLayer()
        Lb:
            return
    }

    private final void configureOutline() {
            r9 = this;
            boolean r0 = r9.outlineDirty
            if (r0 == 0) goto L8b
            boolean r0 = r9.getClip()
            if (r0 != 0) goto L1c
            float r0 = r9.getShadowElevation()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L14
            goto L1c
        L14:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r9.impl
            r1 = 0
            r0.setOutline(r1)
            goto L8b
        L1c:
            androidx.compose.ui.graphics.Path r0 = r9.outlinePath
            if (r0 == 0) goto L31
            android.graphics.Outline r0 = r9.updatePathOutline(r0)
            float r1 = r9.getAlpha()
            r9.setAlpha(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = r9.impl
            r1.setOutline(r0)
            goto L8b
        L31:
            android.graphics.Outline r0 = r9.obtainAndroidOutline()
            long r1 = r9.size
            long r1 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r1)
            long r3 = r9.roundRectOutlineTopLeft
            long r5 = r9.roundRectOutlineSize
            r7 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 != 0) goto L49
            goto L4a
        L49:
            r1 = r5
        L4a:
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            int r5 = java.lang.Math.round(r5)
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r6 = java.lang.Math.round(r6)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r8 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r7 = r7 + r8
            int r7 = java.lang.Math.round(r7)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r3 = r3 + r1
            int r1 = java.lang.Math.round(r3)
            float r8 = r9.roundRectCornerRadius
            r2 = r0
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r1
            r7 = r8
            r2.setRoundRect(r3, r4, r5, r6, r7)
            float r1 = r9.getAlpha()
            r0.setAlpha(r1)
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = r9.impl
            r1.setOutline(r0)
        L8b:
            r0 = 0
            r9.outlineDirty = r0
            return
    }

    private final void discardContentIfReleasedAndHaveNoParentLayerUsages() {
            r1 = this;
            boolean r0 = r1.isReleased
            if (r0 == 0) goto L13
            int r0 = r1.parentLayerUsages
            if (r0 != 0) goto L13
            androidx.compose.ui.graphics.layer.LayerManager r0 = r1.layerManager
            if (r0 == 0) goto L10
            r0.release(r1)
            goto L13
        L10:
            r1.discardDisplayList$ui_graphics_release()
        L13:
            return
    }

    public static /* synthetic */ void getClip$annotations() {
            return
    }

    private final android.graphics.Outline obtainAndroidOutline() {
            r1 = this;
            android.graphics.Outline r0 = r1.androidOutline
            if (r0 != 0) goto Lb
            android.graphics.Outline r0 = new android.graphics.Outline
            r0.<init>()
            r1.androidOutline = r0
        Lb:
            return r0
    }

    private final void onAddedToParentLayer() {
            r1 = this;
            int r0 = r1.parentLayerUsages
            int r0 = r0 + 1
            r1.parentLayerUsages = r0
            return
    }

    private final void onRemovedFromParentLayer() {
            r1 = this;
            int r0 = r1.parentLayerUsages
            int r0 = r0 + (-1)
            r1.parentLayerUsages = r0
            r1.discardContentIfReleasedAndHaveNoParentLayerUsages()
            return
    }

    private final void recordInternal() {
            r15 = this;
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r15.childDependenciesTracker
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependency$p(r0)
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setOldDependency$p(r0, r1)
            androidx.collection.MutableScatterSet r1 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependenciesSet$p(r0)
            if (r1 == 0) goto L2b
            boolean r2 = r1.isNotEmpty()
            if (r2 == 0) goto L2b
            androidx.collection.MutableScatterSet r2 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getOldDependenciesSet$p(r0)
            if (r2 != 0) goto L22
            androidx.collection.MutableScatterSet r2 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setOldDependenciesSet$p(r0, r2)
        L22:
            r3 = r1
            androidx.collection.ScatterSet r3 = (androidx.collection.ScatterSet) r3
            r2.addAll(r3)
            r1.clear()
        L2b:
            r1 = 1
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setTrackingInProgress$p(r0, r1)
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = r15.impl
            androidx.compose.ui.unit.Density r2 = r15.density
            androidx.compose.ui.unit.LayoutDirection r3 = r15.layoutDirection
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r4 = r15.drawBlock
            r1.record(r2, r3, r15, r4)
            r1 = 0
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setTrackingInProgress$p(r0, r1)
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getOldDependency$p(r0)
            if (r2 == 0) goto L47
            r2.onRemovedFromParentLayer()
        L47:
            androidx.collection.MutableScatterSet r0 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getOldDependenciesSet$p(r0)
            if (r0 == 0) goto L9d
            boolean r2 = r0.isNotEmpty()
            if (r2 == 0) goto L9d
            r2 = r0
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            java.lang.Object[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r4 = r2.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L9a
            r5 = r1
        L60:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L95
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L7a:
            if (r10 >= r8) goto L93
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L8f
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            androidx.compose.ui.graphics.layer.GraphicsLayer r11 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r11
            r11.onRemovedFromParentLayer()
        L8f:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L7a
        L93:
            if (r8 != r9) goto L9a
        L95:
            if (r5 == r4) goto L9a
            int r5 = r5 + 1
            goto L60
        L9a:
            r0.clear()
        L9d:
            return
    }

    private final void recreateDisplayListIfNeeded() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            boolean r0 = r0.getHasDisplayList()
            if (r0 != 0) goto Lb
            r1.recordInternal()     // Catch: java.lang.Throwable -> Lb
        Lb:
            return
    }

    private final void resetOutlineParams() {
            r2 = this;
            r0 = 0
            r2.internalOutline = r0
            r2.outlinePath = r0
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            r2.roundRectOutlineSize = r0
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r2.roundRectOutlineTopLeft = r0
            r0 = 0
            r2.roundRectCornerRadius = r0
            r0 = 1
            r2.outlineDirty = r0
            r0 = 0
            r2.usePathForClip = r0
            return
    }

    private final <T> T resolveOutlinePosition(kotlin.jvm.functions.Function2<? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Size, ? extends T> r9) {
            r8 = this;
            long r0 = r8.size
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            long r2 = r8.roundRectOutlineTopLeft
            long r4 = r8.roundRectOutlineSize
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L14
            goto L15
        L14:
            r0 = r4
        L15:
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            androidx.compose.ui.geometry.Size r0 = androidx.compose.ui.geometry.Size.m3656boximpl(r0)
            java.lang.Object r9 = r9.invoke(r2, r0)
            return r9
    }

    /* renamed from: setPosition-VbeCjmY  reason: not valid java name */
    private final void m4479setPositionVbeCjmY(long r3, long r5) {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            r0.mo4508setPositionH0pRuoY(r1, r3, r5)
            return
    }

    /* renamed from: setRectOutline-tz77jQw$default  reason: not valid java name */
    public static /* synthetic */ void m4480setRectOutlinetz77jQw$default(androidx.compose.ui.graphics.layer.GraphicsLayer r0, long r1, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto La
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
        La:
            r5 = r5 & 2
            if (r5 == 0) goto L14
            androidx.compose.ui.geometry.Size$Companion r3 = androidx.compose.ui.geometry.Size.Companion
            long r3 = r3.m3676getUnspecifiedNHjbRc()
        L14:
            r0.m4495setRectOutlinetz77jQw(r1, r3)
            return
    }

    /* renamed from: setRoundRectOutline-TNW_H78$default  reason: not valid java name */
    public static /* synthetic */ void m4481setRoundRectOutlineTNW_H78$default(androidx.compose.ui.graphics.layer.GraphicsLayer r6, long r7, long r9, float r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto La
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3615getZeroF1C5BW0()
        La:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto L15
            androidx.compose.ui.geometry.Size$Companion r7 = androidx.compose.ui.geometry.Size.Companion
            long r9 = r7.m3676getUnspecifiedNHjbRc()
        L15:
            r3 = r9
            r7 = r12 & 4
            if (r7 == 0) goto L1b
            r11 = 0
        L1b:
            r5 = r11
            r0 = r6
            r0.m4496setRoundRectOutlineTNW_H78(r1, r3, r5)
            return
    }

    /* renamed from: setSize-ozmzZPI  reason: not valid java name */
    private final void m4482setSizeozmzZPI(long r3) {
            r2 = this;
            long r0 = r2.size
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r3)
            if (r0 != 0) goto L20
            r2.size = r3
            long r0 = r2.topLeft
            r2.m4479setPositionVbeCjmY(r0, r3)
            long r3 = r2.roundRectOutlineSize
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L20
            r3 = 1
            r2.outlineDirty = r3
            r2.configureOutline()
        L20:
            return
    }

    private final void transformCanvas(android.graphics.Canvas r10) {
            r9 = this;
            long r0 = r9.topLeft
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r0 = (float) r0
            long r1 = r9.topLeft
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r7 = (float) r1
            long r1 = r9.topLeft
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            float r1 = (float) r1
            long r2 = r9.size
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r2 = (float) r2
            float r4 = r1 + r2
            long r1 = r9.topLeft
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r1 = (float) r1
            long r2 = r9.size
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r2 = (float) r2
            float r5 = r1 + r2
            float r1 = r9.getAlpha()
            androidx.compose.ui.graphics.ColorFilter r2 = r9.getColorFilter()
            int r3 = r9.m4484getBlendMode0nO6VwU()
            r6 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 < 0) goto L63
            androidx.compose.ui.graphics.BlendMode$Companion r6 = androidx.compose.ui.graphics.BlendMode.Companion
            int r6 = r6.m3782getSrcOver0nO6VwU()
            boolean r6 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r3, r6)
            if (r6 == 0) goto L63
            if (r2 != 0) goto L63
            int r6 = r9.m4485getCompositingStrategyke2Ky5w()
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r8 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r8 = r8.m4478getOffscreenke2Ky5w()
            boolean r6 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r6, r8)
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            r10.save()
            goto L80
        L63:
            androidx.compose.ui.graphics.Paint r6 = r9.softwareLayerPaint
            if (r6 != 0) goto L6d
            androidx.compose.ui.graphics.Paint r6 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            r9.softwareLayerPaint = r6
        L6d:
            r6.setAlpha(r1)
            r6.mo3718setBlendModes9anfk8(r3)
            r6.setColorFilter(r2)
            android.graphics.Paint r6 = r6.asFrameworkPaint()
            r1 = r10
            r2 = r0
            r3 = r7
            r1.saveLayer(r2, r3, r4, r5, r6)
        L80:
            r10.translate(r0, r7)
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r9.impl
            android.graphics.Matrix r0 = r0.calculateMatrix()
            r10.concat(r0)
            return
    }

    private final android.graphics.Outline updatePathOutline(androidx.compose.ui.graphics.Path r5) {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 1
            if (r0 > r1) goto L1e
            boolean r0 = r5.isConvex()
            if (r0 == 0) goto Le
            goto L1e
        Le:
            android.graphics.Outline r0 = r4.androidOutline
            if (r0 == 0) goto L15
            r0.setEmpty()
        L15:
            r4.usePathForClip = r2
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r4.impl
            r0.setInvalidated(r2)
            r0 = 0
            goto L43
        L1e:
            android.graphics.Outline r0 = r4.obtainAndroidOutline()
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r1 < r3) goto L2e
            androidx.compose.ui.graphics.layer.OutlineVerificationHelper r1 = androidx.compose.ui.graphics.layer.OutlineVerificationHelper.INSTANCE
            r1.setPath(r0, r5)
            goto L3c
        L2e:
            boolean r1 = r5 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L46
            r1 = r5
            androidx.compose.ui.graphics.AndroidPath r1 = (androidx.compose.ui.graphics.AndroidPath) r1
            android.graphics.Path r1 = r1.getInternalPath()
            r0.setConvexPath(r1)
        L3c:
            boolean r1 = r0.canClip()
            r1 = r1 ^ r2
            r4.usePathForClip = r1
        L43:
            r4.outlinePath = r5
            return r0
        L46:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unable to obtain android.graphics.Path"
            r5.<init>(r0)
            throw r5
    }

    public final void discardDisplayList$ui_graphics_release() {
            r15 = this;
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r15.childDependenciesTracker
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependency$p(r0)
            if (r1 == 0) goto Lf
            r1.onRemovedFromParentLayer()
            r1 = 0
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$setDependency$p(r0, r1)
        Lf:
            androidx.collection.MutableScatterSet r0 = androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.access$getDependenciesSet$p(r0)
            if (r0 == 0) goto L60
            r1 = r0
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            java.lang.Object[] r2 = r1.elements
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5d
            r4 = 0
            r5 = r4
        L23:
            r6 = r1[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L58
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3d:
            if (r10 >= r8) goto L56
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L52
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            androidx.compose.ui.graphics.layer.GraphicsLayer r11 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r11
            r11.onRemovedFromParentLayer()
        L52:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3d
        L56:
            if (r8 != r9) goto L5d
        L58:
            if (r5 == r3) goto L5d
            int r5 = r5 + 1
            goto L23
        L5d:
            r0.clear()
        L60:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r15.impl
            r0.discardDisplayList()
            return
    }

    public final void draw$ui_graphics_release(androidx.compose.ui.graphics.Canvas r10, androidx.compose.ui.graphics.layer.GraphicsLayer r11) {
            r9 = this;
            boolean r0 = r9.isReleased
            if (r0 == 0) goto L5
            return
        L5:
            r9.recreateDisplayListIfNeeded()
            r9.configureOutline()
            float r0 = r9.getShadowElevation()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L18
            r0 = r1
            goto L19
        L18:
            r0 = r2
        L19:
            if (r0 == 0) goto L1e
            r10.enableZ()
        L1e:
            android.graphics.Canvas r3 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r10)
            boolean r4 = r3.isHardwareAccelerated()
            if (r4 != 0) goto L2e
            r3.save()
            r9.transformCanvas(r3)
        L2e:
            boolean r5 = r9.usePathForClip
            if (r5 != 0) goto L3c
            if (r4 != 0) goto L3b
            boolean r5 = r9.getClip()
            if (r5 == 0) goto L3b
            goto L3c
        L3b:
            r1 = r2
        L3c:
            if (r1 == 0) goto L7f
            r10.save()
            androidx.compose.ui.graphics.Outline r5 = r9.getOutline()
            boolean r6 = r5 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            r7 = 2
            r8 = 0
            if (r6 == 0) goto L53
            androidx.compose.ui.geometry.Rect r5 = r5.getBounds()
            androidx.compose.ui.graphics.Canvas.m3813clipRectmtrdDE$default(r10, r5, r2, r7, r8)
            goto L7f
        L53:
            boolean r6 = r5 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r6 == 0) goto L72
            androidx.compose.ui.graphics.Path r6 = r9.roundRectClipPath
            if (r6 == 0) goto L5f
            r6.rewind()
            goto L65
        L5f:
            androidx.compose.ui.graphics.Path r6 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            r9.roundRectClipPath = r6
        L65:
            androidx.compose.ui.graphics.Outline$Rounded r5 = (androidx.compose.ui.graphics.Outline.Rounded) r5
            androidx.compose.ui.geometry.RoundRect r5 = r5.getRoundRect()
            androidx.compose.ui.graphics.Path.addRoundRect$default(r6, r5, r8, r7, r8)
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r10, r6, r2, r7, r8)
            goto L7f
        L72:
            boolean r6 = r5 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r6 == 0) goto L7f
            androidx.compose.ui.graphics.Outline$Generic r5 = (androidx.compose.ui.graphics.Outline.Generic) r5
            androidx.compose.ui.graphics.Path r5 = r5.getPath()
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r10, r5, r2, r7, r8)
        L7f:
            if (r11 == 0) goto L84
            r11.addSubLayer(r9)
        L84:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r11 = r9.impl
            r11.draw(r10)
            if (r1 == 0) goto L8e
            r10.restore()
        L8e:
            if (r0 == 0) goto L93
            r10.disableZ()
        L93:
            if (r4 != 0) goto L98
            r3.restore()
        L98:
            return
    }

    public final void drawForPersistence$ui_graphics_release(androidx.compose.ui.graphics.Canvas r2) {
            r1 = this;
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r2)
            boolean r0 = r0.isHardwareAccelerated()
            if (r0 == 0) goto L12
            r1.recreateDisplayListIfNeeded()
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.draw(r2)
        L12:
            return
    }

    public final void emulateTrimMemory$ui_graphics_release() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.discardDisplayList()
            return
    }

    public final float getAlpha() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getAlpha()
            return r0
    }

    /* renamed from: getAmbientShadowColor-0d7_KjU  reason: not valid java name */
    public final long m4483getAmbientShadowColor0d7_KjU() {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            long r0 = r0.mo4499getAmbientShadowColor0d7_KjU()
            return r0
    }

    /* renamed from: getBlendMode-0nO6VwU  reason: not valid java name */
    public final int m4484getBlendMode0nO6VwU() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            int r0 = r0.mo4500getBlendMode0nO6VwU()
            return r0
    }

    public final float getCameraDistance() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getCameraDistance()
            return r0
    }

    public final boolean getClip() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            boolean r0 = r0.getClip()
            return r0
    }

    public final androidx.compose.ui.graphics.ColorFilter getColorFilter() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            androidx.compose.ui.graphics.ColorFilter r0 = r0.getColorFilter()
            return r0
    }

    /* renamed from: getCompositingStrategy-ke2Ky5w  reason: not valid java name */
    public final int m4485getCompositingStrategyke2Ky5w() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            int r0 = r0.mo4501getCompositingStrategyke2Ky5w()
            return r0
    }

    public final androidx.compose.ui.graphics.layer.GraphicsLayerImpl getImpl$ui_graphics_release() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            return r0
    }

    public final long getLayerId() {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            long r0 = r0.getLayerId()
            return r0
    }

    public final androidx.compose.ui.graphics.Outline getOutline() {
            r10 = this;
            androidx.compose.ui.graphics.Outline r0 = r10.internalOutline
            androidx.compose.ui.graphics.Path r1 = r10.outlinePath
            if (r0 == 0) goto L7
            goto L64
        L7:
            if (r1 == 0) goto L13
            androidx.compose.ui.graphics.Outline$Generic r0 = new androidx.compose.ui.graphics.Outline$Generic
            r0.<init>(r1)
            androidx.compose.ui.graphics.Outline r0 = (androidx.compose.ui.graphics.Outline) r0
            r10.internalOutline = r0
            goto L64
        L13:
            long r0 = r10.size
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            long r2 = r10.roundRectOutlineTopLeft
            long r4 = r10.roundRectOutlineSize
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L27
            goto L28
        L27:
            r0 = r4
        L28:
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            float r6 = r4 + r2
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            float r7 = r5 + r0
            float r0 = r10.roundRectCornerRadius
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L56
            androidx.compose.ui.graphics.Outline$Rounded r2 = new androidx.compose.ui.graphics.Outline$Rounded
            r3 = 2
            r8 = 0
            long r8 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r0, r1, r3, r8)
            androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRectKt.m3653RoundRectgG7oq9Y(r4, r5, r6, r7, r8)
            r2.<init>(r0)
            androidx.compose.ui.graphics.Outline r2 = (androidx.compose.ui.graphics.Outline) r2
            r0 = r2
            goto L62
        L56:
            androidx.compose.ui.graphics.Outline$Rectangle r0 = new androidx.compose.ui.graphics.Outline$Rectangle
            androidx.compose.ui.geometry.Rect r1 = new androidx.compose.ui.geometry.Rect
            r1.<init>(r4, r5, r6, r7)
            r0.<init>(r1)
            androidx.compose.ui.graphics.Outline r0 = (androidx.compose.ui.graphics.Outline) r0
        L62:
            r10.internalOutline = r0
        L64:
            return r0
    }

    public final long getOwnerViewId() {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            long r0 = r0.getOwnerId()
            return r0
    }

    /* renamed from: getPivotOffset-F1C5BW0  reason: not valid java name */
    public final long m4486getPivotOffsetF1C5BW0() {
            r2 = this;
            long r0 = r2.pivotOffset
            return r0
    }

    public final androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            androidx.compose.ui.graphics.RenderEffect r0 = r0.getRenderEffect()
            return r0
    }

    public final float getRotationX() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getRotationX()
            return r0
    }

    public final float getRotationY() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getRotationY()
            return r0
    }

    public final float getRotationZ() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getRotationZ()
            return r0
    }

    public final float getScaleX() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getScaleX()
            return r0
    }

    public final float getScaleY() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getScaleY()
            return r0
    }

    public final float getShadowElevation() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getShadowElevation()
            return r0
    }

    /* renamed from: getSize-YbymL2g  reason: not valid java name */
    public final long m4487getSizeYbymL2g() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    /* renamed from: getSpotShadowColor-0d7_KjU  reason: not valid java name */
    public final long m4488getSpotShadowColor0d7_KjU() {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            long r0 = r0.mo4503getSpotShadowColor0d7_KjU()
            return r0
    }

    /* renamed from: getTopLeft-nOcc-ac  reason: not valid java name */
    public final long m4489getTopLeftnOccac() {
            r2 = this;
            long r0 = r2.topLeft
            return r0
    }

    public final float getTranslationX() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getTranslationX()
            return r0
    }

    public final float getTranslationY() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getTranslationY()
            return r0
    }

    public final boolean isReleased() {
            r1 = this;
            boolean r0 = r1.isReleased
            return r0
    }

    /* renamed from: record-mL-hObY  reason: not valid java name */
    public final void m4490recordmLhObY(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2, long r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5) {
            r0 = this;
            r0.m4482setSizeozmzZPI(r3)
            r0.density = r1
            r0.layoutDirection = r2
            r0.drawBlock = r5
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = r0.impl
            r2 = 1
            r1.setInvalidated(r2)
            r0.recordInternal()
            return
    }

    public final void release$ui_graphics_release() {
            r1 = this;
            boolean r0 = r1.isReleased
            if (r0 != 0) goto La
            r0 = 1
            r1.isReleased = r0
            r1.discardContentIfReleasedAndHaveNoParentLayerUsages()
        La:
            return
    }

    public final void setAlpha(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getAlpha()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setAlpha(r2)
        L10:
            return
    }

    /* renamed from: setAmbientShadowColor-8_81llA  reason: not valid java name */
    public final void m4491setAmbientShadowColor8_81llA(long r3) {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            long r0 = r0.mo4499getAmbientShadowColor0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            r0.mo4504setAmbientShadowColor8_81llA(r3)
        L11:
            return
    }

    /* renamed from: setBlendMode-s9anfk8  reason: not valid java name */
    public final void m4492setBlendModes9anfk8(int r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            int r0 = r0.mo4500getBlendMode0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r0, r2)
            if (r0 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.mo4505setBlendModes9anfk8(r2)
        L11:
            return
    }

    public final void setCameraDistance(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getCameraDistance()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setCameraDistance(r2)
        L10:
            return
    }

    public final void setClip(boolean r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            boolean r0 = r0.getClip()
            if (r0 == r2) goto L13
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setClip(r2)
            r2 = 1
            r1.outlineDirty = r2
            r1.configureOutline()
        L13:
            return
    }

    public final void setColorFilter(androidx.compose.ui.graphics.ColorFilter r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            androidx.compose.ui.graphics.ColorFilter r0 = r0.getColorFilter()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setColorFilter(r2)
        L11:
            return
    }

    /* renamed from: setCompositingStrategy-Wpw9cng  reason: not valid java name */
    public final void m4493setCompositingStrategyWpw9cng(int r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            int r0 = r0.mo4501getCompositingStrategyke2Ky5w()
            boolean r0 = androidx.compose.ui.graphics.layer.CompositingStrategy.m4472equalsimpl0(r0, r2)
            if (r0 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.mo4506setCompositingStrategyWpw9cng(r2)
        L11:
            return
    }

    public final void setPathOutline(androidx.compose.ui.graphics.Path r1) {
            r0 = this;
            r0.resetOutlineParams()
            r0.outlinePath = r1
            r0.configureOutline()
            return
    }

    /* renamed from: setPivotOffset-k-4lQ0M  reason: not valid java name */
    public final void m4494setPivotOffsetk4lQ0M(long r3) {
            r2 = this;
            long r0 = r2.pivotOffset
            boolean r0 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r3)
            if (r0 != 0) goto Lf
            r2.pivotOffset = r3
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            r0.mo4507setPivotOffsetk4lQ0M(r3)
        Lf:
            return
    }

    /* renamed from: setRectOutline-tz77jQw  reason: not valid java name */
    public final void m4495setRectOutlinetz77jQw(long r7, long r9) {
            r6 = this;
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            r0.m4496setRoundRectOutlineTNW_H78(r1, r3, r5)
            return
    }

    public final void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            androidx.compose.ui.graphics.RenderEffect r0 = r0.getRenderEffect()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setRenderEffect(r2)
        L11:
            return
    }

    public final void setRotationX(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getRotationX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setRotationX(r2)
        L10:
            return
    }

    public final void setRotationY(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getRotationY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setRotationY(r2)
        L10:
            return
    }

    public final void setRotationZ(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getRotationZ()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setRotationZ(r2)
        L10:
            return
    }

    /* renamed from: setRoundRectOutline-TNW_H78  reason: not valid java name */
    public final void m4496setRoundRectOutlineTNW_H78(long r3, long r5, float r7) {
            r2 = this;
            long r0 = r2.roundRectOutlineTopLeft
            boolean r0 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r3)
            if (r0 == 0) goto L1a
            long r0 = r2.roundRectOutlineSize
            boolean r0 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r0, r5)
            if (r0 == 0) goto L1a
            float r0 = r2.roundRectCornerRadius
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto L1a
            androidx.compose.ui.graphics.Path r0 = r2.outlinePath
            if (r0 == 0) goto L26
        L1a:
            r2.resetOutlineParams()
            r2.roundRectOutlineTopLeft = r3
            r2.roundRectOutlineSize = r5
            r2.roundRectCornerRadius = r7
            r2.configureOutline()
        L26:
            return
    }

    public final void setScaleX(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getScaleX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setScaleX(r2)
        L10:
            return
    }

    public final void setScaleY(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getScaleY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setScaleY(r2)
        L10:
            return
    }

    public final void setShadowElevation(float r4) {
            r3 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r3.impl
            float r0 = r0.getShadowElevation()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L2a
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r3.impl
            r0.setShadowElevation(r4)
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r3.impl
            boolean r1 = r3.getClip()
            r2 = 1
            if (r1 != 0) goto L21
            r1 = 0
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L1f
            goto L21
        L1f:
            r4 = 0
            goto L22
        L21:
            r4 = r2
        L22:
            r0.setClip(r4)
            r3.outlineDirty = r2
            r3.configureOutline()
        L2a:
            return
    }

    /* renamed from: setSpotShadowColor-8_81llA  reason: not valid java name */
    public final void m4497setSpotShadowColor8_81llA(long r3) {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            long r0 = r0.mo4503getSpotShadowColor0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 != 0) goto L11
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r2.impl
            r0.mo4509setSpotShadowColor8_81llA(r3)
        L11:
            return
    }

    /* renamed from: setTopLeft--gyyYBs  reason: not valid java name */
    public final void m4498setTopLeftgyyYBs(long r3) {
            r2 = this;
            long r0 = r2.topLeft
            boolean r0 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r0, r3)
            if (r0 != 0) goto Lf
            r2.topLeft = r3
            long r0 = r2.size
            r2.m4479setPositionVbeCjmY(r3, r0)
        Lf:
            return
    }

    public final void setTranslationX(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getTranslationX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setTranslationX(r2)
        L10:
            return
    }

    public final void setTranslationY(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            float r0 = r0.getTranslationY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L10
        Lb:
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r0 = r1.impl
            r0.setTranslationY(r2)
        L10:
            return
    }

    public final java.lang.Object toImageBitmap(kotlin.coroutines.Continuation<? super androidx.compose.ui.graphics.ImageBitmap> r5) {
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1 r0 = (androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1 r0 = new androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.ui.graphics.layer.LayerSnapshotImpl r5 = androidx.compose.ui.graphics.layer.GraphicsLayer.SnapshotImpl
            r0.label = r3
            java.lang.Object r5 = r5.toBitmap(r4, r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            androidx.compose.ui.graphics.ImageBitmap r5 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asImageBitmap(r5)
            return r5
    }
}
