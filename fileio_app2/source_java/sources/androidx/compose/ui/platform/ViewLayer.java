package androidx.compose.ui.platform;
/* compiled from: ViewLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 n2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002noB]\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00128\u0010\b\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\u0010\u0013J\b\u0010>\u001a\u00020\u0010H\u0016J\u0010\u0010?\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020@H\u0014J\u001a\u0010A\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010B\u001a\u00020\u0010H\u0016J\b\u0010C\u001a\u00020 H\u0016J\b\u0010D\u001a\u00020\u0010H\u0016J\u001a\u0010E\u001a\u00020\u00102\u0006\u0010F\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u001a\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020LH\u0016ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ\u0018\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020 H\u0016J\"\u0010S\u001a\u00020L2\u0006\u0010T\u001a\u00020L2\u0006\u0010R\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u001a\u0010W\u001a\u00020\u00102\u0006\u0010K\u001a\u00020XH\u0016ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ0\u0010[\u001a\u00020\u00102\u0006\u0010\\\u001a\u00020 2\u0006\u0010]\u001a\u0002072\u0006\u0010^\u001a\u0002072\u0006\u0010_\u001a\u0002072\u0006\u0010`\u001a\u000207H\u0014J\b\u0010a\u001a\u00020\u0010H\u0002J\u001a\u0010b\u001a\u00020\u00102\u0006\u0010c\u001a\u00020dH\u0016ø\u0001\u0000¢\u0006\u0004\be\u0010ZJP\u0010f\u001a\u00020\u001028\u0010\b\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0016J\u001a\u0010g\u001a\u00020\u00102\u0006\u0010F\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bh\u0010IJ\b\u0010i\u001a\u00020\u0010H\u0016J\u0010\u0010j\u001a\u00020\u00102\u0006\u0010k\u001a\u00020lH\u0016J\b\u0010m\u001a\u00020\u0010H\u0002R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"RB\u0010\b\u001a6\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010$\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020 @BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\u00020.X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010/R\u0016\u00100\u001a\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u000105X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006p"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "container", "Landroidx/compose/ui/platform/DrawChildContainer;", "drawBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "", "invalidateParentLayer", "Lkotlin/Function0;", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/DrawChildContainer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "value", "", "cameraDistancePx", "getCameraDistancePx", "()F", "setCameraDistancePx", "(F)V", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "clipBoundsCache", "Landroid/graphics/Rect;", "clipToBounds", "", "getContainer", "()Landroidx/compose/ui/platform/DrawChildContainer;", "drawnWithZ", "isInvalidated", "()Z", "setInvalidated", "(Z)V", "layerId", "", "getLayerId", "()J", "mHasOverlappingRendering", "mTransformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "J", "manualClipPath", "Landroidx/compose/ui/graphics/Path;", "getManualClipPath", "()Landroidx/compose/ui/graphics/Path;", "matrixCache", "Landroidx/compose/ui/platform/LayerMatrixCache;", "mutatedFields", "", "outlineResolver", "Landroidx/compose/ui/platform/OutlineResolver;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "ownerViewId", "getOwnerViewId", "destroy", "dispatchDraw", "Landroid/graphics/Canvas;", "drawLayer", "forceLayout", "hasOverlappingRendering", "invalidate", "inverseTransform", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "inverseTransform-58bKbWc", "([F)V", "isInLayer", "position", "Landroidx/compose/ui/geometry/Offset;", "isInLayer-k-4lQ0M", "(J)Z", "mapBounds", "rect", "Landroidx/compose/ui/geometry/MutableRect;", "inverse", "mapOffset", "point", "mapOffset-8S9VItk", "(JZ)J", "move", "Landroidx/compose/ui/unit/IntOffset;", "move--gyyYBs", "(J)V", "onLayout", "changed", "l", "t", "r", "b", "resetClipBounds", "resize", "size", "Landroidx/compose/ui/unit/IntSize;", "resize-ozmzZPI", "reuseLayer", "transform", "transform-58bKbWc", "updateDisplayList", "updateLayerProperties", "scope", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "updateOutlineResolver", "Companion", "UniqueDrawingIdApi29", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ViewLayer extends android.view.View implements androidx.compose.ui.node.OwnedLayer, androidx.compose.ui.layout.GraphicLayerInfo {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.ViewLayer.Companion Companion = null;
    private static final android.view.ViewOutlineProvider OutlineProvider = null;
    private static final kotlin.jvm.functions.Function2<android.view.View, android.graphics.Matrix, kotlin.Unit> getMatrix = null;
    private static boolean hasRetrievedMethod;
    private static java.lang.reflect.Field recreateDisplayList;
    private static boolean shouldUseDispatchDraw;
    private static java.lang.reflect.Method updateDisplayListIfDirtyMethod;
    private final androidx.compose.ui.graphics.CanvasHolder canvasHolder;
    private android.graphics.Rect clipBoundsCache;
    private boolean clipToBounds;
    private final androidx.compose.ui.platform.DrawChildContainer container;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> drawBlock;
    private boolean drawnWithZ;
    private kotlin.jvm.functions.Function0<kotlin.Unit> invalidateParentLayer;
    private boolean isInvalidated;
    private final long layerId;
    private boolean mHasOverlappingRendering;
    private long mTransformOrigin;
    private final androidx.compose.ui.platform.LayerMatrixCache<android.view.View> matrixCache;
    private int mutatedFields;
    private final androidx.compose.ui.platform.OutlineResolver outlineResolver;
    private final androidx.compose.ui.platform.AndroidComposeView ownerView;

    /* compiled from: ViewLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\tH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer$Companion;", "", "()V", "OutlineProvider", "Landroid/view/ViewOutlineProvider;", "getOutlineProvider", "()Landroid/view/ViewOutlineProvider;", "getMatrix", "Lkotlin/Function2;", "Landroid/view/View;", "Landroid/graphics/Matrix;", "", "<set-?>", "", "hasRetrievedMethod", "getHasRetrievedMethod", "()Z", "recreateDisplayList", "Ljava/lang/reflect/Field;", "shouldUseDispatchDraw", "getShouldUseDispatchDraw", "setShouldUseDispatchDraw$ui_release", "(Z)V", "updateDisplayListIfDirtyMethod", "Ljava/lang/reflect/Method;", "updateDisplayList", "view", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final boolean getHasRetrievedMethod() {
                r1 = this;
                boolean r0 = androidx.compose.ui.platform.ViewLayer.access$getHasRetrievedMethod$cp()
                return r0
        }

        public final android.view.ViewOutlineProvider getOutlineProvider() {
                r1 = this;
                android.view.ViewOutlineProvider r0 = androidx.compose.ui.platform.ViewLayer.access$getOutlineProvider$cp()
                return r0
        }

        public final boolean getShouldUseDispatchDraw() {
                r1 = this;
                boolean r0 = androidx.compose.ui.platform.ViewLayer.access$getShouldUseDispatchDraw$cp()
                return r0
        }

        public final void setShouldUseDispatchDraw$ui_release(boolean r1) {
                r0 = this;
                androidx.compose.ui.platform.ViewLayer.access$setShouldUseDispatchDraw$cp(r1)
                return
        }

        public final void updateDisplayList(android.view.View r9) {
                r8 = this;
                r0 = 1
                boolean r1 = r8.getHasRetrievedMethod()     // Catch: java.lang.Throwable -> L99
                r2 = 0
                if (r1 != 0) goto L84
                androidx.compose.ui.platform.ViewLayer.access$setHasRetrievedMethod$cp(r0)     // Catch: java.lang.Throwable -> L99
                int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L99
                r3 = 28
                java.lang.String r4 = "mRecreateDisplayList"
                java.lang.String r5 = "updateDisplayListIfDirty"
                if (r1 >= r3) goto L2b
                java.lang.Class<android.view.View> r1 = android.view.View.class
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L99
                java.lang.reflect.Method r1 = r1.getDeclaredMethod(r5, r3)     // Catch: java.lang.Throwable -> L99
                androidx.compose.ui.platform.ViewLayer.access$setUpdateDisplayListIfDirtyMethod$cp(r1)     // Catch: java.lang.Throwable -> L99
                java.lang.Class<android.view.View> r1 = android.view.View.class
                java.lang.reflect.Field r1 = r1.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L99
                androidx.compose.ui.platform.ViewLayer.access$setRecreateDisplayList$cp(r1)     // Catch: java.lang.Throwable -> L99
                goto L70
            L2b:
                java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
                java.lang.String r3 = "getDeclaredMethod"
                r6 = 2
                java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L99
                java.lang.Class<java.lang.String> r7 = java.lang.String.class
                r6[r2] = r7     // Catch: java.lang.Throwable -> L99
                java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L99
                java.lang.Class r7 = r7.getClass()     // Catch: java.lang.Throwable -> L99
                r6[r0] = r7     // Catch: java.lang.Throwable -> L99
                java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r6)     // Catch: java.lang.Throwable -> L99
                java.lang.Class<android.view.View> r3 = android.view.View.class
                java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L99
                java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Throwable -> L99
                java.lang.Object r1 = r1.invoke(r3, r5)     // Catch: java.lang.Throwable -> L99
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch: java.lang.Throwable -> L99
                androidx.compose.ui.platform.ViewLayer.access$setUpdateDisplayListIfDirtyMethod$cp(r1)     // Catch: java.lang.Throwable -> L99
                java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
                java.lang.String r3 = "getDeclaredField"
                java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L99
                java.lang.Class<java.lang.String> r6 = java.lang.String.class
                r5[r2] = r6     // Catch: java.lang.Throwable -> L99
                java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r5)     // Catch: java.lang.Throwable -> L99
                java.lang.Class<android.view.View> r3 = android.view.View.class
                java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L99
                java.lang.Object r1 = r1.invoke(r3, r4)     // Catch: java.lang.Throwable -> L99
                java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1     // Catch: java.lang.Throwable -> L99
                androidx.compose.ui.platform.ViewLayer.access$setRecreateDisplayList$cp(r1)     // Catch: java.lang.Throwable -> L99
            L70:
                java.lang.reflect.Method r1 = androidx.compose.ui.platform.ViewLayer.access$getUpdateDisplayListIfDirtyMethod$cp()     // Catch: java.lang.Throwable -> L99
                if (r1 != 0) goto L77
                goto L7a
            L77:
                r1.setAccessible(r0)     // Catch: java.lang.Throwable -> L99
            L7a:
                java.lang.reflect.Field r1 = androidx.compose.ui.platform.ViewLayer.access$getRecreateDisplayList$cp()     // Catch: java.lang.Throwable -> L99
                if (r1 != 0) goto L81
                goto L84
            L81:
                r1.setAccessible(r0)     // Catch: java.lang.Throwable -> L99
            L84:
                java.lang.reflect.Field r1 = androidx.compose.ui.platform.ViewLayer.access$getRecreateDisplayList$cp()     // Catch: java.lang.Throwable -> L99
                if (r1 == 0) goto L8d
                r1.setBoolean(r9, r0)     // Catch: java.lang.Throwable -> L99
            L8d:
                java.lang.reflect.Method r1 = androidx.compose.ui.platform.ViewLayer.access$getUpdateDisplayListIfDirtyMethod$cp()     // Catch: java.lang.Throwable -> L99
                if (r1 == 0) goto L9c
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L99
                r1.invoke(r9, r2)     // Catch: java.lang.Throwable -> L99
                goto L9c
            L99:
                r8.setShouldUseDispatchDraw$ui_release(r0)
            L9c:
                return
        }
    }

    /* compiled from: ViewLayer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer$UniqueDrawingIdApi29;", "", "()V", "getUniqueDrawingId", "", "view", "Landroid/view/View;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class UniqueDrawingIdApi29 {
        public static final androidx.compose.ui.platform.ViewLayer.UniqueDrawingIdApi29 INSTANCE = null;

        static {
                androidx.compose.ui.platform.ViewLayer$UniqueDrawingIdApi29 r0 = new androidx.compose.ui.platform.ViewLayer$UniqueDrawingIdApi29
                r0.<init>()
                androidx.compose.ui.platform.ViewLayer.UniqueDrawingIdApi29.INSTANCE = r0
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
            androidx.compose.ui.platform.ViewLayer$Companion r0 = new androidx.compose.ui.platform.ViewLayer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.ViewLayer.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.ViewLayer.$stable = r0
            androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1 r0 = androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.platform.ViewLayer.getMatrix = r0
            androidx.compose.ui.platform.ViewLayer$Companion$OutlineProvider$1 r0 = new androidx.compose.ui.platform.ViewLayer$Companion$OutlineProvider$1
            r0.<init>()
            android.view.ViewOutlineProvider r0 = (android.view.ViewOutlineProvider) r0
            androidx.compose.ui.platform.ViewLayer.OutlineProvider = r0
            return
    }

    public ViewLayer(androidx.compose.ui.platform.AndroidComposeView r2, androidx.compose.ui.platform.DrawChildContainer r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
            r1 = this;
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0)
            r1.ownerView = r2
            r1.container = r3
            r1.drawBlock = r4
            r1.invalidateParentLayer = r5
            androidx.compose.ui.platform.OutlineResolver r2 = new androidx.compose.ui.platform.OutlineResolver
            r2.<init>()
            r1.outlineResolver = r2
            androidx.compose.ui.graphics.CanvasHolder r2 = new androidx.compose.ui.graphics.CanvasHolder
            r2.<init>()
            r1.canvasHolder = r2
            androidx.compose.ui.platform.LayerMatrixCache r2 = new androidx.compose.ui.platform.LayerMatrixCache
            kotlin.jvm.functions.Function2<android.view.View, android.graphics.Matrix, kotlin.Unit> r4 = androidx.compose.ui.platform.ViewLayer.getMatrix
            r2.<init>(r4)
            r1.matrixCache = r2
            androidx.compose.ui.graphics.TransformOrigin$Companion r2 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r4 = r2.m4231getCenterSzJe1aQ()
            r1.mTransformOrigin = r4
            r2 = 1
            r1.mHasOverlappingRendering = r2
            r2 = 0
            r1.setWillNotDraw(r2)
            r2 = r1
            android.view.View r2 = (android.view.View) r2
            r3.addView(r2)
            int r2 = android.view.View.generateViewId()
            long r2 = (long) r2
            r1.layerId = r2
            return
    }

    public static final /* synthetic */ boolean access$getHasRetrievedMethod$cp() {
            boolean r0 = androidx.compose.ui.platform.ViewLayer.hasRetrievedMethod
            return r0
    }

    public static final /* synthetic */ android.view.ViewOutlineProvider access$getOutlineProvider$cp() {
            android.view.ViewOutlineProvider r0 = androidx.compose.ui.platform.ViewLayer.OutlineProvider
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.OutlineResolver access$getOutlineResolver$p(androidx.compose.ui.platform.ViewLayer r0) {
            androidx.compose.ui.platform.OutlineResolver r0 = r0.outlineResolver
            return r0
    }

    public static final /* synthetic */ java.lang.reflect.Field access$getRecreateDisplayList$cp() {
            java.lang.reflect.Field r0 = androidx.compose.ui.platform.ViewLayer.recreateDisplayList
            return r0
    }

    public static final /* synthetic */ boolean access$getShouldUseDispatchDraw$cp() {
            boolean r0 = androidx.compose.ui.platform.ViewLayer.shouldUseDispatchDraw
            return r0
    }

    public static final /* synthetic */ java.lang.reflect.Method access$getUpdateDisplayListIfDirtyMethod$cp() {
            java.lang.reflect.Method r0 = androidx.compose.ui.platform.ViewLayer.updateDisplayListIfDirtyMethod
            return r0
    }

    public static final /* synthetic */ void access$setHasRetrievedMethod$cp(boolean r0) {
            androidx.compose.ui.platform.ViewLayer.hasRetrievedMethod = r0
            return
    }

    public static final /* synthetic */ void access$setRecreateDisplayList$cp(java.lang.reflect.Field r0) {
            androidx.compose.ui.platform.ViewLayer.recreateDisplayList = r0
            return
    }

    public static final /* synthetic */ void access$setShouldUseDispatchDraw$cp(boolean r0) {
            androidx.compose.ui.platform.ViewLayer.shouldUseDispatchDraw = r0
            return
    }

    public static final /* synthetic */ void access$setUpdateDisplayListIfDirtyMethod$cp(java.lang.reflect.Method r0) {
            androidx.compose.ui.platform.ViewLayer.updateDisplayListIfDirtyMethod = r0
            return
    }

    private final androidx.compose.ui.graphics.Path getManualClipPath() {
            r1 = this;
            boolean r0 = r1.getClipToOutline()
            if (r0 == 0) goto L16
            androidx.compose.ui.platform.OutlineResolver r0 = r1.outlineResolver
            boolean r0 = r0.getOutlineClipSupported()
            if (r0 == 0) goto Lf
            goto L16
        Lf:
            androidx.compose.ui.platform.OutlineResolver r0 = r1.outlineResolver
            androidx.compose.ui.graphics.Path r0 = r0.getClipPath()
            goto L17
        L16:
            r0 = 0
        L17:
            return r0
    }

    private final void resetClipBounds() {
            r4 = this;
            boolean r0 = r4.clipToBounds
            if (r0 == 0) goto L2a
            android.graphics.Rect r0 = r4.clipBoundsCache
            r1 = 0
            if (r0 != 0) goto L19
            android.graphics.Rect r0 = new android.graphics.Rect
            int r2 = r4.getWidth()
            int r3 = r4.getHeight()
            r0.<init>(r1, r1, r2, r3)
            r4.clipBoundsCache = r0
            goto L27
        L19:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r4.getWidth()
            int r3 = r4.getHeight()
            r0.set(r1, r1, r2, r3)
        L27:
            android.graphics.Rect r0 = r4.clipBoundsCache
            goto L2b
        L2a:
            r0 = 0
        L2b:
            r4.setClipBounds(r0)
            return
    }

    private final void setInvalidated(boolean r3) {
            r2 = this;
            boolean r0 = r2.isInvalidated
            if (r3 == r0) goto Le
            r2.isInvalidated = r3
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r1 = r2
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            r0.notifyLayerIsDirty$ui_release(r1, r3)
        Le:
            return
    }

    private final void updateOutlineResolver() {
            r1 = this;
            androidx.compose.ui.platform.OutlineResolver r0 = r1.outlineResolver
            android.graphics.Outline r0 = r0.getAndroidOutline()
            if (r0 == 0) goto Lb
            android.view.ViewOutlineProvider r0 = androidx.compose.ui.platform.ViewLayer.OutlineProvider
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1.setOutlineProvider(r0)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void destroy() {
            r2 = this;
            r0 = 0
            r2.setInvalidated(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r0.requestClearInvalidObservations()
            r0 = 0
            r2.drawBlock = r0
            r2.invalidateParentLayer = r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r1 = r2
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            r0.recycle$ui_release(r1)
            androidx.compose.ui.platform.DrawChildContainer r0 = r2.container
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            r0.removeViewInLayout(r1)
            return
    }

    @Override // android.view.View
    protected void dispatchDraw(android.graphics.Canvas r7) {
            r6 = this;
            androidx.compose.ui.graphics.CanvasHolder r0 = r6.canvasHolder
            androidx.compose.ui.graphics.AndroidCanvas r1 = r0.getAndroidCanvas()
            android.graphics.Canvas r1 = r1.getInternalCanvas()
            androidx.compose.ui.graphics.AndroidCanvas r2 = r0.getAndroidCanvas()
            r2.setInternalCanvas(r7)
            androidx.compose.ui.graphics.AndroidCanvas r2 = r0.getAndroidCanvas()
            androidx.compose.ui.graphics.Canvas r2 = (androidx.compose.ui.graphics.Canvas) r2
            androidx.compose.ui.graphics.Path r3 = r6.getManualClipPath()
            r4 = 0
            if (r3 != 0) goto L27
            boolean r7 = r7.isHardwareAccelerated()
            if (r7 != 0) goto L25
            goto L27
        L25:
            r7 = r4
            goto L30
        L27:
            r2.save()
            androidx.compose.ui.platform.OutlineResolver r7 = r6.outlineResolver
            r7.clipToOutline(r2)
            r7 = 1
        L30:
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r3 = r6.drawBlock
            if (r3 == 0) goto L38
            r5 = 0
            r3.invoke(r2, r5)
        L38:
            if (r7 == 0) goto L3d
            r2.restore()
        L3d:
            androidx.compose.ui.graphics.AndroidCanvas r7 = r0.getAndroidCanvas()
            r7.setInternalCanvas(r1)
            r6.setInvalidated(r4)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void drawLayer(androidx.compose.ui.graphics.Canvas r4, androidx.compose.ui.graphics.layer.GraphicsLayer r5) {
            r3 = this;
            float r5 = r3.getElevation()
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto Lb
            r5 = 1
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r3.drawnWithZ = r5
            if (r5 == 0) goto L13
            r4.enableZ()
        L13:
            androidx.compose.ui.platform.DrawChildContainer r5 = r3.container
            r0 = r3
            android.view.View r0 = (android.view.View) r0
            long r1 = r3.getDrawingTime()
            r5.drawChild$ui_release(r4, r0, r1)
            boolean r5 = r3.drawnWithZ
            if (r5 == 0) goto L26
            r4.disableZ()
        L26:
            return
    }

    @Override // android.view.View
    public void forceLayout() {
            r0 = this;
            return
    }

    public final float getCameraDistancePx() {
            r2 = this;
            float r0 = r2.getCameraDistance()
            android.content.res.Resources r1 = r2.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
    }

    public final androidx.compose.ui.platform.DrawChildContainer getContainer() {
            r1 = this;
            androidx.compose.ui.platform.DrawChildContainer r0 = r1.container
            return r0
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getLayerId() {
            r2 = this;
            long r0 = r2.layerId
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
            long r0 = androidx.compose.ui.platform.ViewLayer.UniqueDrawingIdApi29.getUniqueDrawingId(r0)
            goto L11
        Lf:
            r0 = -1
        L11:
            return r0
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
            r1 = this;
            boolean r0 = r1.mHasOverlappingRendering
            return r0
    }

    @Override // android.view.View, androidx.compose.ui.node.OwnedLayer
    public void invalidate() {
            r1 = this;
            boolean r0 = r1.isInvalidated
            if (r0 != 0) goto L10
            r0 = 1
            r1.setInvalidated(r0)
            super.invalidate()
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.ownerView
            r0.invalidate()
        L10:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: inverseTransform-58bKbWc */
    public void mo5457inverseTransform58bKbWc(float[] r2) {
            r1 = this;
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r0 = r1.matrixCache
            float[] r0 = r0.m5542calculateInverseMatrixbWbORWo(r1)
            if (r0 == 0) goto Lb
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r2, r0)
        Lb:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: isInLayer-k-4lQ0M */
    public boolean mo5458isInLayerk4lQ0M(long r5) {
            r4 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            boolean r2 = r4.clipToBounds
            r3 = 1
            if (r2 == 0) goto L2b
            r5 = 0
            int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r6 > 0) goto L29
            int r6 = r4.getWidth()
            float r6 = (float) r6
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 >= 0) goto L29
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L29
            int r5 = r4.getHeight()
            float r5 = (float) r5
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 >= 0) goto L29
            goto L2a
        L29:
            r3 = 0
        L2a:
            return r3
        L2b:
            boolean r0 = r4.getClipToOutline()
            if (r0 == 0) goto L38
            androidx.compose.ui.platform.OutlineResolver r0 = r4.outlineResolver
            boolean r5 = r0.m5565isInOutlinek4lQ0M(r5)
            return r5
        L38:
            return r3
    }

    public final boolean isInvalidated() {
            r1 = this;
            boolean r0 = r1.isInvalidated
            return r0
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void mapBounds(androidx.compose.ui.geometry.MutableRect r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L13
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r2 = r0.matrixCache
            float[] r2 = r2.m5542calculateInverseMatrixbWbORWo(r0)
            if (r2 == 0) goto Le
            androidx.compose.ui.graphics.Matrix.m4079mapimpl(r2, r1)
            goto L1c
        Le:
            r2 = 0
            r1.set(r2, r2, r2, r2)
            goto L1c
        L13:
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r2 = r0.matrixCache
            float[] r2 = r2.m5543calculateMatrixGrdbGEg(r0)
            androidx.compose.ui.graphics.Matrix.m4079mapimpl(r2, r1)
        L1c:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: mapOffset-8S9VItk */
    public long mo5459mapOffset8S9VItk(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L16
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r3 = r0.matrixCache
            float[] r3 = r3.m5542calculateInverseMatrixbWbORWo(r0)
            if (r3 == 0) goto Lf
            long r1 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r3, r1)
            goto L20
        Lf:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3613getInfiniteF1C5BW0()
            goto L20
        L16:
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r3 = r0.matrixCache
            float[] r3 = r3.m5543calculateMatrixGrdbGEg(r0)
            long r1 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r3, r1)
        L20:
            return r1
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public void mo5460movegyyYBs(long r3) {
            r2 = this;
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            int r1 = r2.getLeft()
            if (r0 == r1) goto L17
            int r1 = r2.getLeft()
            int r0 = r0 - r1
            r2.offsetLeftAndRight(r0)
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r0 = r2.matrixCache
            r0.invalidate()
        L17:
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            int r4 = r2.getTop()
            if (r3 == r4) goto L2e
            int r4 = r2.getTop()
            int r3 = r3 - r4
            r2.offsetTopAndBottom(r3)
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r3 = r2.matrixCache
            r3.invalidate()
        L2e:
            return
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public void mo5461resizeozmzZPI(long r4) {
            r3 = this;
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            int r5 = r3.getWidth()
            if (r0 != r5) goto L14
            int r5 = r3.getHeight()
            if (r4 == r5) goto L4a
        L14:
            long r1 = r3.mTransformOrigin
            float r5 = androidx.compose.ui.graphics.TransformOrigin.m4226getPivotFractionXimpl(r1)
            float r1 = (float) r0
            float r5 = r5 * r1
            r3.setPivotX(r5)
            long r1 = r3.mTransformOrigin
            float r5 = androidx.compose.ui.graphics.TransformOrigin.m4227getPivotFractionYimpl(r1)
            float r1 = (float) r4
            float r5 = r5 * r1
            r3.setPivotY(r5)
            r3.updateOutlineResolver()
            int r5 = r3.getLeft()
            int r1 = r3.getTop()
            int r2 = r3.getLeft()
            int r2 = r2 + r0
            int r0 = r3.getTop()
            int r0 = r0 + r4
            r3.layout(r5, r1, r2, r0)
            r3.resetClipBounds()
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r4 = r3.matrixCache
            r4.invalidate()
        L4a:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void reuseLayer(kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r2 = this;
            androidx.compose.ui.platform.DrawChildContainer r0 = r2.container
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            r0.addView(r1)
            r0 = 0
            r2.clipToBounds = r0
            r2.drawnWithZ = r0
            androidx.compose.ui.graphics.TransformOrigin$Companion r0 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r0 = r0.m4231getCenterSzJe1aQ()
            r2.mTransformOrigin = r0
            r2.drawBlock = r3
            r2.invalidateParentLayer = r4
            return
    }

    public final void setCameraDistancePx(float r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.densityDpi
            float r0 = (float) r0
            float r2 = r2 * r0
            r1.setCameraDistance(r2)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public void mo5462transform58bKbWc(float[] r2) {
            r1 = this;
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r0 = r1.matrixCache
            float[] r0 = r0.m5543calculateMatrixGrdbGEg(r1)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r2, r0)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateDisplayList() {
            r2 = this;
            boolean r0 = r2.isInvalidated
            if (r0 == 0) goto L14
            boolean r0 = androidx.compose.ui.platform.ViewLayer.shouldUseDispatchDraw
            if (r0 != 0) goto L14
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.Companion
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            r0.updateDisplayList(r1)
            r0 = 0
            r2.setInvalidated(r0)
        L14:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateLayerProperties(androidx.compose.ui.graphics.ReusableGraphicsLayerScope r14) {
            r13 = this;
            int r0 = r14.getMutatedFields$ui_release()
            int r1 = r13.mutatedFields
            r0 = r0 | r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L2d
            long r1 = r14.mo4029getTransformOriginSzJe1aQ()
            r13.mTransformOrigin = r1
            float r1 = androidx.compose.ui.graphics.TransformOrigin.m4226getPivotFractionXimpl(r1)
            int r2 = r13.getWidth()
            float r2 = (float) r2
            float r1 = r1 * r2
            r13.setPivotX(r1)
            long r1 = r13.mTransformOrigin
            float r1 = androidx.compose.ui.graphics.TransformOrigin.m4227getPivotFractionYimpl(r1)
            int r2 = r13.getHeight()
            float r2 = (float) r2
            float r1 = r1 * r2
            r13.setPivotY(r1)
        L2d:
            r1 = r0 & 1
            if (r1 == 0) goto L38
            float r1 = r14.getScaleX()
            r13.setScaleX(r1)
        L38:
            r1 = r0 & 2
            if (r1 == 0) goto L43
            float r1 = r14.getScaleY()
            r13.setScaleY(r1)
        L43:
            r1 = r0 & 4
            if (r1 == 0) goto L4e
            float r1 = r14.getAlpha()
            r13.setAlpha(r1)
        L4e:
            r1 = r0 & 8
            if (r1 == 0) goto L59
            float r1 = r14.getTranslationX()
            r13.setTranslationX(r1)
        L59:
            r1 = r0 & 16
            if (r1 == 0) goto L64
            float r1 = r14.getTranslationY()
            r13.setTranslationY(r1)
        L64:
            r1 = r0 & 32
            if (r1 == 0) goto L6f
            float r1 = r14.getShadowElevation()
            r13.setElevation(r1)
        L6f:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L7a
            float r1 = r14.getRotationZ()
            r13.setRotation(r1)
        L7a:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L85
            float r1 = r14.getRotationX()
            r13.setRotationX(r1)
        L85:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L90
            float r1 = r14.getRotationY()
            r13.setRotationY(r1)
        L90:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L9b
            float r1 = r14.getCameraDistance()
            r13.setCameraDistancePx(r1)
        L9b:
            androidx.compose.ui.graphics.Path r1 = r13.getManualClipPath()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto La5
            r1 = r3
            goto La6
        La5:
            r1 = r2
        La6:
            boolean r4 = r14.getClip()
            if (r4 == 0) goto Lb8
            androidx.compose.ui.graphics.Shape r4 = r14.getShape()
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            if (r4 == r5) goto Lb8
            r9 = r3
            goto Lb9
        Lb8:
            r9 = r2
        Lb9:
            r4 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r4 == 0) goto Ld8
            boolean r4 = r14.getClip()
            if (r4 == 0) goto Lcf
            androidx.compose.ui.graphics.Shape r4 = r14.getShape()
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            if (r4 != r5) goto Lcf
            r4 = r3
            goto Ld0
        Lcf:
            r4 = r2
        Ld0:
            r13.clipToBounds = r4
            r13.resetClipBounds()
            r13.setClipToOutline(r9)
        Ld8:
            androidx.compose.ui.platform.OutlineResolver r6 = r13.outlineResolver
            androidx.compose.ui.graphics.Outline r7 = r14.getOutline$ui_release()
            float r8 = r14.getAlpha()
            float r10 = r14.getShadowElevation()
            long r11 = r14.mo4027getSizeNHjbRc()
            boolean r4 = r6.m5566updateS_szKao(r7, r8, r9, r10, r11)
            androidx.compose.ui.platform.OutlineResolver r5 = r13.outlineResolver
            boolean r5 = r5.getCacheIsDirty$ui_release()
            if (r5 == 0) goto Lf9
            r13.updateOutlineResolver()
        Lf9:
            androidx.compose.ui.graphics.Path r5 = r13.getManualClipPath()
            if (r5 == 0) goto L101
            r5 = r3
            goto L102
        L101:
            r5 = r2
        L102:
            if (r1 != r5) goto L108
            if (r5 == 0) goto L10b
            if (r4 == 0) goto L10b
        L108:
            r13.invalidate()
        L10b:
            boolean r1 = r13.drawnWithZ
            if (r1 != 0) goto L11f
            float r1 = r13.getElevation()
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L11f
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r13.invalidateParentLayer
            if (r1 == 0) goto L11f
            r1.invoke()
        L11f:
            r1 = r0 & 7963(0x1f1b, float:1.1159E-41)
            if (r1 == 0) goto L128
            androidx.compose.ui.platform.LayerMatrixCache<android.view.View> r1 = r13.matrixCache
            r1.invalidate()
        L128:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r1 < r4) goto L156
            r1 = r0 & 64
            if (r1 == 0) goto L142
            androidx.compose.ui.platform.ViewLayerVerificationHelper28 r1 = androidx.compose.ui.platform.ViewLayerVerificationHelper28.INSTANCE
            r4 = r13
            android.view.View r4 = (android.view.View) r4
            long r5 = r14.mo4025getAmbientShadowColor0d7_KjU()
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)
            r1.setOutlineAmbientShadowColor(r4, r5)
        L142:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L156
            androidx.compose.ui.platform.ViewLayerVerificationHelper28 r1 = androidx.compose.ui.platform.ViewLayerVerificationHelper28.INSTANCE
            r4 = r13
            android.view.View r4 = (android.view.View) r4
            long r5 = r14.mo4028getSpotShadowColor0d7_KjU()
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)
            r1.setOutlineSpotShadowColor(r4, r5)
        L156:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r1 < r4) goto L16d
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L16d
            androidx.compose.ui.platform.ViewLayerVerificationHelper31 r1 = androidx.compose.ui.platform.ViewLayerVerificationHelper31.INSTANCE
            r4 = r13
            android.view.View r4 = (android.view.View) r4
            androidx.compose.ui.graphics.RenderEffect r5 = r14.getRenderEffect()
            r1.setRenderEffect(r4, r5)
        L16d:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L1a0
            int r0 = r14.mo4026getCompositingStrategyNrFUSI()
            androidx.compose.ui.graphics.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r1 = r1.m3931getOffscreenNrFUSI()
            boolean r1 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r0, r1)
            r4 = 0
            if (r1 == 0) goto L18a
            r0 = 2
            r13.setLayerType(r0, r4)
        L188:
            r2 = r3
            goto L19e
        L18a:
            androidx.compose.ui.graphics.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r1 = r1.m3930getModulateAlphaNrFUSI()
            boolean r0 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r0, r1)
            if (r0 == 0) goto L19a
            r13.setLayerType(r2, r4)
            goto L19e
        L19a:
            r13.setLayerType(r2, r4)
            goto L188
        L19e:
            r13.mHasOverlappingRendering = r2
        L1a0:
            int r14 = r14.getMutatedFields$ui_release()
            r13.mutatedFields = r14
            return
    }
}
