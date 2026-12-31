package androidx.compose.ui.platform;
/* compiled from: GraphicsLayerOwnerLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00128\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\u0010\u0013J\u0010\u0010<\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\b\u0010=\u001a\u00020\u0010H\u0016J\u001a\u0010>\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016J\u0017\u0010?\u001a\u0004\u0018\u00010\u0019H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u0019H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010AJ\b\u0010D\u001a\u00020\u0010H\u0016J\u001a\u0010E\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020KH\u0016ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\u00020\u00102\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0017H\u0016J\"\u0010R\u001a\u00020K2\u0006\u0010S\u001a\u00020K2\u0006\u0010Q\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\bT\u0010UJ\u001a\u0010V\u001a\u00020\u00102\u0006\u0010J\u001a\u00020WH\u0016ø\u0001\u0000¢\u0006\u0004\bX\u0010YJ\u001a\u0010Z\u001a\u00020\u00102\u0006\u00103\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b[\u0010YJP\u0010\\\u001a\u00020\u001028\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0016J\u001a\u0010]\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b^\u0010HJ\b\u0010_\u001a\u00020\u0010H\u0002J\b\u0010`\u001a\u00020\u0010H\u0016J\u0010\u0010a\u001a\u00020\u00102\u0006\u00101\u001a\u00020bH\u0016J\b\u0010c\u001a\u00020\u0010H\u0002J\b\u0010d\u001a\u00020\u0010H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000RB\u0010\t\u001a6\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\u00020\u0019X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010#R\u001f\u0010-\u001a\u0013\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00100.¢\u0006\u0002\b0X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\u000204X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010:\u001a\u00020;X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006e"}, d2 = {"Landroidx/compose/ui/platform/GraphicsLayerOwnerLayer;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "context", "Landroidx/compose/ui/graphics/GraphicsContext;", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "drawBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "parentLayer", "", "invalidateParentLayer", "Lkotlin/Function0;", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "density", "Landroidx/compose/ui/unit/Density;", "drawnWithEnabledZ", "", "inverseMatrixCache", "Landroidx/compose/ui/graphics/Matrix;", "[F", "isDestroyed", "value", "isDirty", "setDirty", "(Z)V", "layerId", "", "getLayerId", "()J", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "matrixCache", "mutatedFields", "", "outline", "Landroidx/compose/ui/graphics/Outline;", "ownerViewId", "getOwnerViewId", "recordLambda", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "scope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "size", "Landroidx/compose/ui/unit/IntSize;", "J", "softwareLayerPaint", "Landroidx/compose/ui/graphics/Paint;", "tmpPath", "Landroidx/compose/ui/graphics/Path;", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "clipManually", "destroy", "drawLayer", "getInverseMatrix", "getInverseMatrix-3i98HWw", "()[F", "getMatrix", "getMatrix-sQKQjiQ", "invalidate", "inverseTransform", "matrix", "inverseTransform-58bKbWc", "([F)V", "isInLayer", "position", "Landroidx/compose/ui/geometry/Offset;", "isInLayer-k-4lQ0M", "(J)Z", "mapBounds", "rect", "Landroidx/compose/ui/geometry/MutableRect;", "inverse", "mapOffset", "point", "mapOffset-8S9VItk", "(JZ)J", "move", "Landroidx/compose/ui/unit/IntOffset;", "move--gyyYBs", "(J)V", "resize", "resize-ozmzZPI", "reuseLayer", "transform", "transform-58bKbWc", "triggerRepaint", "updateDisplayList", "updateLayerProperties", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "updateMatrix", "updateOutline", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayerOwnerLayer implements androidx.compose.ui.node.OwnedLayer, androidx.compose.ui.layout.GraphicLayerInfo {
    public static final int $stable = 8;
    private final androidx.compose.ui.graphics.GraphicsContext context;
    private androidx.compose.ui.unit.Density density;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> drawBlock;
    private boolean drawnWithEnabledZ;
    private androidx.compose.ui.graphics.layer.GraphicsLayer graphicsLayer;
    private kotlin.jvm.functions.Function0<kotlin.Unit> invalidateParentLayer;
    private float[] inverseMatrixCache;
    private boolean isDestroyed;
    private boolean isDirty;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private final float[] matrixCache;
    private int mutatedFields;
    private androidx.compose.ui.graphics.Outline outline;
    private final androidx.compose.ui.platform.AndroidComposeView ownerView;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> recordLambda;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope scope;
    private long size;
    private androidx.compose.ui.graphics.Paint softwareLayerPaint;
    private androidx.compose.ui.graphics.Path tmpPath;
    private long transformOrigin;

    static {
            return
    }

    public GraphicsLayerOwnerLayer(androidx.compose.ui.graphics.layer.GraphicsLayer r1, androidx.compose.ui.graphics.GraphicsContext r2, androidx.compose.ui.platform.AndroidComposeView r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.graphicsLayer = r1
            r0.context = r2
            r0.ownerView = r3
            r0.drawBlock = r4
            r0.invalidateParentLayer = r5
            r1 = 2147483647(0x7fffffff, float:NaN)
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r1)
            r0.size = r1
            r1 = 1
            r2 = 0
            float[] r1 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r2, r1, r2)
            r0.matrixCache = r1
            r1 = 0
            r3 = 2
            r4 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.ui.unit.Density r1 = androidx.compose.ui.unit.DensityKt.Density$default(r4, r1, r3, r2)
            r0.density = r1
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r0.layoutDirection = r1
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r1.<init>()
            r0.scope = r1
            androidx.compose.ui.graphics.TransformOrigin$Companion r1 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r1 = r1.m4231getCenterSzJe1aQ()
            r0.transformOrigin = r1
            androidx.compose.ui.platform.GraphicsLayerOwnerLayer$recordLambda$1 r1 = new androidx.compose.ui.platform.GraphicsLayerOwnerLayer$recordLambda$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.recordLambda = r1
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$getDrawBlock$p(androidx.compose.ui.platform.GraphicsLayerOwnerLayer r0) {
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r0 = r0.drawBlock
            return r0
    }

    private final void clipManually(androidx.compose.ui.graphics.Canvas r6) {
            r5 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r5.graphicsLayer
            boolean r0 = r0.getClip()
            if (r0 == 0) goto L4a
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r5.graphicsLayer
            androidx.compose.ui.graphics.Outline r0 = r0.getOutline()
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            r2 = 0
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L1f
            androidx.compose.ui.graphics.Outline$Rectangle r0 = (androidx.compose.ui.graphics.Outline.Rectangle) r0
            androidx.compose.ui.geometry.Rect r0 = r0.getRect()
            androidx.compose.ui.graphics.Canvas.m3813clipRectmtrdDE$default(r6, r0, r2, r3, r4)
            goto L4a
        L1f:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r1 == 0) goto L3d
            androidx.compose.ui.graphics.Path r1 = r5.tmpPath
            if (r1 != 0) goto L2d
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            r5.tmpPath = r1
        L2d:
            r1.reset()
            androidx.compose.ui.graphics.Outline$Rounded r0 = (androidx.compose.ui.graphics.Outline.Rounded) r0
            androidx.compose.ui.geometry.RoundRect r0 = r0.getRoundRect()
            androidx.compose.ui.graphics.Path.addRoundRect$default(r1, r0, r4, r3, r4)
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r6, r1, r2, r3, r4)
            goto L4a
        L3d:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r1 == 0) goto L4a
            androidx.compose.ui.graphics.Outline$Generic r0 = (androidx.compose.ui.graphics.Outline.Generic) r0
            androidx.compose.ui.graphics.Path r0 = r0.getPath()
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r6, r0, r2, r3, r4)
        L4a:
            return
    }

    /* renamed from: getInverseMatrix-3i98HWw  reason: not valid java name */
    private final float[] m5538getInverseMatrix3i98HWw() {
            r3 = this;
            float[] r0 = r3.m5539getMatrixsQKQjiQ()
            float[] r1 = r3.inverseMatrixCache
            r2 = 0
            if (r1 != 0) goto L10
            r1 = 1
            float[] r1 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r2, r1, r2)
            r3.inverseMatrixCache = r1
        L10:
            boolean r0 = androidx.compose.ui.platform.InvertMatrixKt.m5540invertToJiSxe2E(r0, r1)
            if (r0 == 0) goto L17
            r2 = r1
        L17:
            return r2
    }

    /* renamed from: getMatrix-sQKQjiQ  reason: not valid java name */
    private final float[] m5539getMatrixsQKQjiQ() {
            r1 = this;
            r1.updateMatrix()
            float[] r0 = r1.matrixCache
            return r0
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

    private final void updateMatrix() {
            r13 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r13.graphicsLayer
            long r1 = r0.m4486getPivotOffsetF1C5BW0()
            boolean r1 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r1)
            if (r1 == 0) goto L17
            long r1 = r13.size
            long r1 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r1)
            long r1 = androidx.compose.ui.geometry.SizeKt.m3678getCenteruvyYCjk(r1)
            goto L1b
        L17:
            long r1 = r0.m4486getPivotOffsetF1C5BW0()
        L1b:
            float[] r3 = r13.matrixCache
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r3)
            float[] r3 = r13.matrixCache
            r4 = 0
            r5 = 1
            float[] r12 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r4, r5, r4)
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r7 = -r6
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            float r8 = -r6
            r10 = 4
            r11 = 0
            r9 = 0
            r6 = r12
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r3, r12)
            float[] r3 = r13.matrixCache
            float[] r12 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r4, r5, r4)
            float r7 = r0.getTranslationX()
            float r8 = r0.getTranslationY()
            r6 = r12
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r6, r7, r8, r9, r10, r11)
            float r6 = r0.getRotationX()
            androidx.compose.ui.graphics.Matrix.m4081rotateXimpl(r12, r6)
            float r6 = r0.getRotationY()
            androidx.compose.ui.graphics.Matrix.m4082rotateYimpl(r12, r6)
            float r6 = r0.getRotationZ()
            androidx.compose.ui.graphics.Matrix.m4083rotateZimpl(r12, r6)
            float r7 = r0.getScaleX()
            float r8 = r0.getScaleY()
            r6 = r12
            androidx.compose.ui.graphics.Matrix.m4085scaleimpl$default(r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r3, r12)
            float[] r0 = r13.matrixCache
            float[] r3 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r4, r5, r4)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            r6 = r3
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r0, r3)
            return
    }

    private final void updateOutline() {
            r2 = this;
            androidx.compose.ui.graphics.Outline r0 = r2.outline
            if (r0 != 0) goto L5
            return
        L5:
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r2.graphicsLayer
            androidx.compose.ui.graphics.layer.GraphicsLayerKt.setOutline(r1, r0)
            boolean r0 = r0 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r0 == 0) goto L1b
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto L1b
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.invalidateParentLayer
            if (r0 == 0) goto L1b
            r0.invoke()
        L1b:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void destroy() {
            r2 = this;
            r0 = 0
            r2.drawBlock = r0
            r2.invalidateParentLayer = r0
            r0 = 1
            r2.isDestroyed = r0
            r0 = 0
            r2.setDirty(r0)
            androidx.compose.ui.graphics.GraphicsContext r0 = r2.context
            if (r0 == 0) goto L1d
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r2.graphicsLayer
            r0.releaseGraphicsLayer(r1)
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.ownerView
            r1 = r2
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            r0.recycle$ui_release(r1)
        L1d:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void drawLayer(androidx.compose.ui.graphics.Canvas r8, androidx.compose.ui.graphics.layer.GraphicsLayer r9) {
            r7 = this;
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r8)
            boolean r1 = r0.isHardwareAccelerated()
            if (r1 == 0) goto L34
            r7.updateDisplayList()
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r7.graphicsLayer
            float r0 = r0.getShadowElevation()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r7.drawnWithEnabledZ = r0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r7.scope
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r0.getDrawContext()
            r0.setCanvas(r8)
            r0.setGraphicsLayer(r9)
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r8 = r7.scope
            androidx.compose.ui.graphics.drawscope.DrawScope r8 = (androidx.compose.ui.graphics.drawscope.DrawScope) r8
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = r7.graphicsLayer
            androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r8, r9)
            goto La8
        L34:
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = r7.graphicsLayer
            long r1 = r9.m4489getTopLeftnOccac()
            int r9 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            float r9 = (float) r9
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r7.graphicsLayer
            long r1 = r1.m4489getTopLeftnOccac()
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r6 = (float) r1
            long r1 = r7.size
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            float r1 = (float) r1
            float r3 = r9 + r1
            long r1 = r7.size
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            float r1 = (float) r1
            float r4 = r6 + r1
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r7.graphicsLayer
            float r1 = r1.getAlpha()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L85
            androidx.compose.ui.graphics.Paint r1 = r7.softwareLayerPaint
            if (r1 != 0) goto L72
            androidx.compose.ui.graphics.Paint r1 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            r7.softwareLayerPaint = r1
        L72:
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r7.graphicsLayer
            float r2 = r2.getAlpha()
            r1.setAlpha(r2)
            android.graphics.Paint r5 = r1.asFrameworkPaint()
            r1 = r9
            r2 = r6
            r0.saveLayer(r1, r2, r3, r4, r5)
            goto L88
        L85:
            r8.save()
        L88:
            r8.translate(r9, r6)
            float[] r9 = r7.m5539getMatrixsQKQjiQ()
            r8.mo3695concat58bKbWc(r9)
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = r7.graphicsLayer
            boolean r9 = r9.getClip()
            if (r9 == 0) goto L9d
            r7.clipManually(r8)
        L9d:
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r9 = r7.drawBlock
            if (r9 == 0) goto La5
            r0 = 0
            r9.invoke(r8, r0)
        La5:
            r8.restore()
        La8:
            return
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getLayerId() {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.graphicsLayer
            long r0 = r0.getLayerId()
            return r0
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getOwnerViewId() {
            r2 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.graphicsLayer
            long r0 = r0.getOwnerViewId()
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
    public void mo5457inverseTransform58bKbWc(float[] r2) {
            r1 = this;
            float[] r0 = r1.m5538getInverseMatrix3i98HWw()
            if (r0 == 0) goto L9
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r2, r0)
        L9:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: isInLayer-k-4lQ0M */
    public boolean mo5458isInLayerk4lQ0M(long r8) {
            r7 = this;
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            androidx.compose.ui.graphics.layer.GraphicsLayer r8 = r7.graphicsLayer
            boolean r8 = r8.getClip()
            if (r8 == 0) goto L20
            androidx.compose.ui.graphics.layer.GraphicsLayer r8 = r7.graphicsLayer
            androidx.compose.ui.graphics.Outline r0 = r8.getOutline()
            r5 = 24
            r6 = 0
            r3 = 0
            r4 = 0
            boolean r8 = androidx.compose.ui.platform.ShapeContainingUtilKt.isInOutline$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
        L20:
            r8 = 1
            return r8
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void mapBounds(androidx.compose.ui.geometry.MutableRect r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L11
            float[] r2 = r0.m5538getInverseMatrix3i98HWw()
            if (r2 != 0) goto Ld
            r2 = 0
            r1.set(r2, r2, r2, r2)
            goto L18
        Ld:
            androidx.compose.ui.graphics.Matrix.m4079mapimpl(r2, r1)
            goto L18
        L11:
            float[] r2 = r0.m5539getMatrixsQKQjiQ()
            androidx.compose.ui.graphics.Matrix.m4079mapimpl(r2, r1)
        L18:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: mapOffset-8S9VItk */
    public long mo5459mapOffset8S9VItk(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L14
            float[] r3 = r0.m5538getInverseMatrix3i98HWw()
            if (r3 == 0) goto Ld
            long r1 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r3, r1)
            goto L1c
        Ld:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3613getInfiniteF1C5BW0()
            goto L1c
        L14:
            float[] r3 = r0.m5539getMatrixsQKQjiQ()
            long r1 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r3, r1)
        L1c:
            return r1
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public void mo5460movegyyYBs(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.graphicsLayer
            r0.m4498setTopLeftgyyYBs(r2)
            r1.triggerRepaint()
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public void mo5461resizeozmzZPI(long r3) {
            r2 = this;
            long r0 = r2.size
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r3, r0)
            if (r0 != 0) goto Ld
            r2.size = r3
            r2.invalidate()
        Ld:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void reuseLayer(kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r2 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r2.context
            if (r0 == 0) goto L3e
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r2.graphicsLayer
            boolean r1 = r1.isReleased()
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.createGraphicsLayer()
            r2.graphicsLayer = r0
            r0 = 0
            r2.isDestroyed = r0
            r2.drawBlock = r3
            r2.invalidateParentLayer = r4
            androidx.compose.ui.graphics.TransformOrigin$Companion r3 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r3 = r3.m4231getCenterSzJe1aQ()
            r2.transformOrigin = r3
            r2.drawnWithEnabledZ = r0
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r3)
            r2.size = r3
            r3 = 0
            r2.outline = r3
            r2.mutatedFields = r0
            return
        L32:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "layer should have been released before reuse"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L3e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "currently reuse is only supported when we manage the layer lifecycle"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public void mo5462transform58bKbWc(float[] r2) {
            r1 = this;
            float[] r0 = r1.m5539getMatrixsQKQjiQ()
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r2, r0)
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateDisplayList() {
            r9 = this;
            boolean r0 = r9.isDirty
            if (r0 == 0) goto L56
            long r0 = r9.transformOrigin
            androidx.compose.ui.graphics.TransformOrigin$Companion r2 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r2 = r2.m4231getCenterSzJe1aQ()
            boolean r0 = androidx.compose.ui.graphics.TransformOrigin.m4225equalsimpl0(r0, r2)
            if (r0 != 0) goto L45
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r9.graphicsLayer
            long r0 = r0.m4487getSizeYbymL2g()
            long r2 = r9.size
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r2)
            if (r0 != 0) goto L45
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r9.graphicsLayer
            long r1 = r9.transformOrigin
            float r1 = androidx.compose.ui.graphics.TransformOrigin.m4226getPivotFractionXimpl(r1)
            long r2 = r9.size
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r2 = (float) r2
            float r1 = r1 * r2
            long r2 = r9.transformOrigin
            float r2 = androidx.compose.ui.graphics.TransformOrigin.m4227getPivotFractionYimpl(r2)
            long r3 = r9.size
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            float r3 = (float) r3
            float r2 = r2 * r3
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            r0.m4494setPivotOffsetk4lQ0M(r1)
        L45:
            androidx.compose.ui.graphics.layer.GraphicsLayer r3 = r9.graphicsLayer
            androidx.compose.ui.unit.Density r4 = r9.density
            androidx.compose.ui.unit.LayoutDirection r5 = r9.layoutDirection
            long r6 = r9.size
            kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r8 = r9.recordLambda
            r3.m4490recordmLhObY(r4, r5, r6, r8)
            r0 = 0
            r9.setDirty(r0)
        L56:
            return
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateLayerProperties(androidx.compose.ui.graphics.ReusableGraphicsLayerScope r7) {
            r6 = this;
            int r0 = r7.getMutatedFields$ui_release()
            int r1 = r6.mutatedFields
            r0 = r0 | r1
            androidx.compose.ui.unit.LayoutDirection r1 = r7.getLayoutDirection$ui_release()
            r6.layoutDirection = r1
            androidx.compose.ui.unit.Density r1 = r7.getGraphicsDensity$ui_release()
            r6.density = r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L1d
            long r2 = r7.mo4029getTransformOriginSzJe1aQ()
            r6.transformOrigin = r2
        L1d:
            r2 = r0 & 1
            if (r2 == 0) goto L2a
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getScaleX()
            r2.setScaleX(r3)
        L2a:
            r2 = r0 & 2
            if (r2 == 0) goto L37
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getScaleY()
            r2.setScaleY(r3)
        L37:
            r2 = r0 & 4
            if (r2 == 0) goto L44
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getAlpha()
            r2.setAlpha(r3)
        L44:
            r2 = r0 & 8
            if (r2 == 0) goto L51
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getTranslationX()
            r2.setTranslationX(r3)
        L51:
            r2 = r0 & 16
            if (r2 == 0) goto L5e
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getTranslationY()
            r2.setTranslationY(r3)
        L5e:
            r2 = r0 & 32
            if (r2 == 0) goto L7f
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getShadowElevation()
            r2.setShadowElevation(r3)
            float r2 = r7.getShadowElevation()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L7f
            boolean r2 = r6.drawnWithEnabledZ
            if (r2 != 0) goto L7f
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r6.invalidateParentLayer
            if (r2 == 0) goto L7f
            r2.invoke()
        L7f:
            r2 = r0 & 64
            if (r2 == 0) goto L8c
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            long r3 = r7.mo4025getAmbientShadowColor0d7_KjU()
            r2.m4491setAmbientShadowColor8_81llA(r3)
        L8c:
            r2 = r0 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L99
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            long r3 = r7.mo4028getSpotShadowColor0d7_KjU()
            r2.m4497setSpotShadowColor8_81llA(r3)
        L99:
            r2 = r0 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto La6
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getRotationZ()
            r2.setRotationZ(r3)
        La6:
            r2 = r0 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto Lb3
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getRotationX()
            r2.setRotationX(r3)
        Lb3:
            r2 = r0 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto Lc0
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getRotationY()
            r2.setRotationY(r3)
        Lc0:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto Lcd
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r6.graphicsLayer
            float r3 = r7.getCameraDistance()
            r2.setCameraDistance(r3)
        Lcd:
            if (r1 == 0) goto L10e
            long r1 = r6.transformOrigin
            androidx.compose.ui.graphics.TransformOrigin$Companion r3 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r3 = r3.m4231getCenterSzJe1aQ()
            boolean r1 = androidx.compose.ui.graphics.TransformOrigin.m4225equalsimpl0(r1, r3)
            if (r1 == 0) goto Le9
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r6.graphicsLayer
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3614getUnspecifiedF1C5BW0()
            r1.m4494setPivotOffsetk4lQ0M(r2)
            goto L10e
        Le9:
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r6.graphicsLayer
            long r2 = r6.transformOrigin
            float r2 = androidx.compose.ui.graphics.TransformOrigin.m4226getPivotFractionXimpl(r2)
            long r3 = r6.size
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            float r3 = (float) r3
            float r2 = r2 * r3
            long r3 = r6.transformOrigin
            float r3 = androidx.compose.ui.graphics.TransformOrigin.m4227getPivotFractionYimpl(r3)
            long r4 = r6.size
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            float r4 = (float) r4
            float r3 = r3 * r4
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            r1.m4494setPivotOffsetk4lQ0M(r2)
        L10e:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L11b
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r6.graphicsLayer
            boolean r2 = r7.getClip()
            r1.setClip(r2)
        L11b:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L129
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r6.graphicsLayer
            androidx.compose.ui.graphics.RenderEffect r2 = r7.getRenderEffect()
            r1.setRenderEffect(r2)
        L129:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L179
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r6.graphicsLayer
            int r2 = r7.mo4026getCompositingStrategyNrFUSI()
            androidx.compose.ui.graphics.CompositingStrategy$Companion r3 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r3 = r3.m3929getAutoNrFUSI()
            boolean r3 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r2, r3)
            if (r3 == 0) goto L148
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r2 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r2 = r2.m4476getAutoke2Ky5w()
            goto L16d
        L148:
            androidx.compose.ui.graphics.CompositingStrategy$Companion r3 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r3 = r3.m3931getOffscreenNrFUSI()
            boolean r3 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r2, r3)
            if (r3 == 0) goto L15b
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r2 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r2 = r2.m4478getOffscreenke2Ky5w()
            goto L16d
        L15b:
            androidx.compose.ui.graphics.CompositingStrategy$Companion r3 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r3 = r3.m3930getModulateAlphaNrFUSI()
            boolean r2 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r2, r3)
            if (r2 == 0) goto L171
            androidx.compose.ui.graphics.layer.CompositingStrategy$Companion r2 = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion
            int r2 = r2.m4477getModulateAlphake2Ky5w()
        L16d:
            r1.m4493setCompositingStrategyWpw9cng(r2)
            goto L179
        L171:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not supported composition strategy"
            r7.<init>(r0)
            throw r7
        L179:
            androidx.compose.ui.graphics.Outline r1 = r6.outline
            androidx.compose.ui.graphics.Outline r2 = r7.getOutline$ui_release()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L190
            androidx.compose.ui.graphics.Outline r1 = r7.getOutline$ui_release()
            r6.outline = r1
            r6.updateOutline()
            r1 = 1
            goto L191
        L190:
            r1 = 0
        L191:
            int r7 = r7.getMutatedFields$ui_release()
            r6.mutatedFields = r7
            if (r0 != 0) goto L19b
            if (r1 == 0) goto L19e
        L19b:
            r6.triggerRepaint()
        L19e:
            return
    }
}
