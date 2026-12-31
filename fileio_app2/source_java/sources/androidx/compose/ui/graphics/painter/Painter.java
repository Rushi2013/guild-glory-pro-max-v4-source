package androidx.compose.ui.graphics.painter;
/* compiled from: Painter.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0004H\u0014J\u0012\u0010\u0017\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0012\u0010\u001a\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J2\u0010\u001e\u001a\u00020\n*\u00020\t2\u0006\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006ø\u0001\u0000¢\u0006\u0004\b \u0010!J\f\u0010\"\u001a\u00020\n*\u00020\tH$R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\u00020\rX¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/ui/graphics/painter/Painter;", "", "()V", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "drawLambda", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "layerPaint", "Landroidx/compose/ui/graphics/Paint;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "useLayer", "", "applyAlpha", "applyColorFilter", "applyLayoutDirection", "configureAlpha", "configureColorFilter", "configureLayoutDirection", "rtl", "obtainPaint", "draw", "size", "draw-x_KDEd0", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/ui/graphics/ColorFilter;)V", "onDraw", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Painter {
    private float alpha;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> drawLambda;
    private androidx.compose.ui.graphics.Paint layerPaint;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private boolean useLayer;

    public Painter() {
            r1 = this;
            r1.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.alpha = r0
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r1.layoutDirection = r0
            androidx.compose.ui.graphics.painter.Painter$drawLambda$1 r0 = new androidx.compose.ui.graphics.painter.Painter$drawLambda$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.drawLambda = r0
            return
    }

    private final void configureAlpha(float r2) {
            r1 = this;
            float r0 = r1.alpha
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto L2b
        L7:
            boolean r0 = r1.applyAlpha(r2)
            if (r0 != 0) goto L29
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L1f
            androidx.compose.ui.graphics.Paint r0 = r1.layerPaint
            if (r0 != 0) goto L18
            goto L1b
        L18:
            r0.setAlpha(r2)
        L1b:
            r0 = 0
            r1.useLayer = r0
            goto L29
        L1f:
            androidx.compose.ui.graphics.Paint r0 = r1.obtainPaint()
            r0.setAlpha(r2)
            r0 = 1
            r1.useLayer = r0
        L29:
            r1.alpha = r2
        L2b:
            return
    }

    private final void configureColorFilter(androidx.compose.ui.graphics.ColorFilter r3) {
            r2 = this;
            androidx.compose.ui.graphics.ColorFilter r0 = r2.colorFilter
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L29
            boolean r0 = r2.applyColorFilter(r3)
            if (r0 != 0) goto L27
            if (r3 != 0) goto L1d
            androidx.compose.ui.graphics.Paint r0 = r2.layerPaint
            if (r0 != 0) goto L15
            goto L19
        L15:
            r1 = 0
            r0.setColorFilter(r1)
        L19:
            r0 = 0
            r2.useLayer = r0
            goto L27
        L1d:
            androidx.compose.ui.graphics.Paint r0 = r2.obtainPaint()
            r0.setColorFilter(r3)
            r0 = 1
            r2.useLayer = r0
        L27:
            r2.colorFilter = r3
        L29:
            return
    }

    private final void configureLayoutDirection(androidx.compose.ui.unit.LayoutDirection r2) {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            if (r0 == r2) goto L9
            r1.applyLayoutDirection(r2)
            r1.layoutDirection = r2
        L9:
            return
    }

    /* renamed from: draw-x_KDEd0$default  reason: not valid java name */
    public static /* synthetic */ void m4521drawx_KDEd0$default(androidx.compose.ui.graphics.painter.Painter r6, androidx.compose.ui.graphics.drawscope.DrawScope r7, long r8, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L16
            r13 = r12 & 2
            if (r13 == 0) goto L8
            r10 = 1065353216(0x3f800000, float:1.0)
        L8:
            r4 = r10
            r10 = r12 & 4
            if (r10 == 0) goto Le
            r11 = 0
        Le:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.m4522drawx_KDEd0(r1, r2, r4, r5)
            return
        L16:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: draw-x_KDEd0"
            r6.<init>(r7)
            throw r6
    }

    private final androidx.compose.ui.graphics.Paint obtainPaint() {
            r1 = this;
            androidx.compose.ui.graphics.Paint r0 = r1.layerPaint
            if (r0 != 0) goto La
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            r1.layerPaint = r0
        La:
            return r0
    }

    protected boolean applyAlpha(float r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    protected boolean applyColorFilter(androidx.compose.ui.graphics.ColorFilter r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    protected boolean applyLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    /* renamed from: draw-x_KDEd0  reason: not valid java name */
    public final void m4522drawx_KDEd0(androidx.compose.ui.graphics.drawscope.DrawScope r5, long r6, float r8, androidx.compose.ui.graphics.ColorFilter r9) {
            r4 = this;
            r4.configureAlpha(r8)
            r4.configureColorFilter(r9)
            androidx.compose.ui.unit.LayoutDirection r9 = r5.getLayoutDirection()
            r4.configureLayoutDirection(r9)
            long r0 = r5.mo4396getSizeNHjbRc()
            float r9 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
            float r9 = r9 - r0
            long r0 = r5.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)
            float r0 = r0 - r1
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r5.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            r2 = 0
            r1.inset(r2, r2, r9, r0)
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 <= 0) goto L91
            float r8 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)     // Catch: java.lang.Throwable -> L82
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 <= 0) goto L91
            float r8 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)     // Catch: java.lang.Throwable -> L82
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 <= 0) goto L91
            boolean r8 = r4.useLayer     // Catch: java.lang.Throwable -> L82
            if (r8 == 0) goto L7e
            androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion     // Catch: java.lang.Throwable -> L82
            long r2 = r8.m3615getZeroF1C5BW0()     // Catch: java.lang.Throwable -> L82
            float r8 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)     // Catch: java.lang.Throwable -> L82
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)     // Catch: java.lang.Throwable -> L82
            long r6 = androidx.compose.ui.geometry.SizeKt.Size(r8, r6)     // Catch: java.lang.Throwable -> L82
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r2, r6)     // Catch: java.lang.Throwable -> L82
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r5.getDrawContext()     // Catch: java.lang.Throwable -> L82
            androidx.compose.ui.graphics.Canvas r7 = r7.getCanvas()     // Catch: java.lang.Throwable -> L82
            androidx.compose.ui.graphics.Paint r8 = r4.obtainPaint()     // Catch: java.lang.Throwable -> L82
            r7.saveLayer(r6, r8)     // Catch: java.lang.Throwable -> L79
            r4.onDraw(r5)     // Catch: java.lang.Throwable -> L79
            r7.restore()     // Catch: java.lang.Throwable -> L82
            goto L91
        L79:
            r6 = move-exception
            r7.restore()     // Catch: java.lang.Throwable -> L82
            throw r6     // Catch: java.lang.Throwable -> L82
        L7e:
            r4.onDraw(r5)     // Catch: java.lang.Throwable -> L82
            goto L91
        L82:
            r6 = move-exception
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r5.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r5.getTransform()
            float r7 = -r9
            float r8 = -r0
            r5.inset(r1, r1, r7, r8)
            throw r6
        L91:
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r5.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r5.getTransform()
            float r6 = -r9
            float r7 = -r0
            r5.inset(r1, r1, r6, r7)
            return
    }

    /* renamed from: getIntrinsicSize-NH-jbRc */
    public abstract long mo4516getIntrinsicSizeNHjbRc();

    protected abstract void onDraw(androidx.compose.ui.graphics.drawscope.DrawScope r1);
}
