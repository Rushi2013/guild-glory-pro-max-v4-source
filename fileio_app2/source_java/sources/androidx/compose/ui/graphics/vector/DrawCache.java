package androidx.compose.ui.graphics.vector;
/* compiled from: DrawCache.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JI\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001c¢\u0006\u0002\b\u001eø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J$\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&J\f\u0010'\u001a\u00020\u0019*\u00020\u001dH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u00020\u0016X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/ui/graphics/vector/DrawCache;", "", "()V", "cacheScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "cachedCanvas", "Landroidx/compose/ui/graphics/Canvas;", "config", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "I", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "mCachedImage", "Landroidx/compose/ui/graphics/ImageBitmap;", "getMCachedImage$annotations", "getMCachedImage", "()Landroidx/compose/ui/graphics/ImageBitmap;", "setMCachedImage", "(Landroidx/compose/ui/graphics/ImageBitmap;)V", "scopeDensity", "Landroidx/compose/ui/unit/Density;", "size", "Landroidx/compose/ui/unit/IntSize;", "J", "drawCachedImage", "", "density", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "drawCachedImage-FqjB98A", "(IJLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Lkotlin/jvm/functions/Function1;)V", "drawInto", "target", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "clear", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawCache {
    public static final int $stable = 8;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope cacheScope;
    private androidx.compose.ui.graphics.Canvas cachedCanvas;
    private int config;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private androidx.compose.ui.graphics.ImageBitmap mCachedImage;
    private androidx.compose.ui.unit.Density scopeDensity;
    private long size;

    static {
            return
    }

    public DrawCache() {
            r2 = this;
            r2.<init>()
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r2.layoutDirection = r0
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
            r2.size = r0
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4061getArgb8888_sVssgQ()
            r2.config = r0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r0.<init>()
            r2.cacheScope = r0
            return
    }

    private final void clear(androidx.compose.ui.graphics.drawscope.DrawScope r15) {
            r14 = this;
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r0.m3866getBlack0d7_KjU()
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r11 = r0.m3755getClear0nO6VwU()
            r12 = 62
            r13 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r1 = r15
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r1, r2, r4, r6, r8, r9, r10, r11, r12, r13)
            return
    }

    public static /* synthetic */ void drawInto$default(androidx.compose.ui.graphics.vector.DrawCache r0, androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, androidx.compose.ui.graphics.ColorFilter r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L6
            r2 = 1065353216(0x3f800000, float:1.0)
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            r3 = 0
        Lb:
            r0.drawInto(r1, r2, r3)
            return
    }

    public static /* synthetic */ void getMCachedImage$annotations() {
            return
    }

    /* renamed from: drawCachedImage-FqjB98A  reason: not valid java name */
    public final void m4523drawCachedImageFqjB98A(int r15, long r16, androidx.compose.ui.unit.Density r18, androidx.compose.ui.unit.LayoutDirection r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r20) {
            r14 = this;
            r0 = r14
            r8 = r15
            r9 = r18
            r10 = r19
            r0.scopeDensity = r9
            r0.layoutDirection = r10
            androidx.compose.ui.graphics.ImageBitmap r1 = r0.mCachedImage
            androidx.compose.ui.graphics.Canvas r2 = r0.cachedCanvas
            if (r1 == 0) goto L2e
            if (r2 == 0) goto L2e
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r16)
            int r4 = r1.getWidth()
            if (r3 > r4) goto L2e
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r16)
            int r4 = r1.getHeight()
            if (r3 > r4) goto L2e
            int r3 = r0.config
            boolean r3 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r3, r15)
            if (r3 != 0) goto L4a
        L2e:
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r16)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r16)
            r6 = 24
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r15
            androidx.compose.ui.graphics.ImageBitmap r1 = androidx.compose.ui.graphics.ImageBitmapKt.m4066ImageBitmapx__hDU$default(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.graphics.Canvas r2 = androidx.compose.ui.graphics.CanvasKt.Canvas(r1)
            r0.mCachedImage = r1
            r0.cachedCanvas = r2
            r0.config = r8
        L4a:
            r3 = r16
            r0.size = r3
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r5 = r0.cacheScope
            long r3 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r16)
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r6 = r5.getDrawParams()
            androidx.compose.ui.unit.Density r7 = r6.component1()
            androidx.compose.ui.unit.LayoutDirection r8 = r6.component2()
            androidx.compose.ui.graphics.Canvas r11 = r6.component3()
            long r12 = r6.m4313component4NHjbRc()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r6 = r5.getDrawParams()
            r6.setDensity(r9)
            r6.setLayoutDirection(r10)
            r6.setCanvas(r2)
            r6.m4316setSizeuvyYCjk(r3)
            r2.save()
            r3 = r5
            androidx.compose.ui.graphics.drawscope.DrawScope r3 = (androidx.compose.ui.graphics.drawscope.DrawScope) r3
            r14.clear(r3)
            r4 = r20
            r4.invoke(r3)
            r2.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r2 = r5.getDrawParams()
            r2.setDensity(r7)
            r2.setLayoutDirection(r8)
            r2.setCanvas(r11)
            r2.m4316setSizeuvyYCjk(r12)
            r1.prepareToDraw()
            return
    }

    public final void drawInto(androidx.compose.ui.graphics.drawscope.DrawScope r19, float r20, androidx.compose.ui.graphics.ColorFilter r21) {
            r18 = this;
            r0 = r18
            androidx.compose.ui.graphics.ImageBitmap r2 = r0.mCachedImage
            if (r2 == 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r1 != 0) goto L10
            java.lang.String r1 = "drawCachedImage must be invoked first before attempting to draw the result into another destination"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L10:
            long r5 = r0.size
            r16 = 858(0x35a, float:1.202E-42)
            r17 = 0
            r3 = 0
            r7 = 0
            r9 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r1 = r19
            r11 = r20
            r13 = r21
            androidx.compose.ui.graphics.drawscope.DrawScope.m4379drawImageAZ2fEMs$default(r1, r2, r3, r5, r7, r9, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public final androidx.compose.ui.graphics.ImageBitmap getMCachedImage() {
            r1 = this;
            androidx.compose.ui.graphics.ImageBitmap r0 = r1.mCachedImage
            return r0
    }

    public final void setMCachedImage(androidx.compose.ui.graphics.ImageBitmap r1) {
            r0 = this;
            r0.mCachedImage = r1
            return
    }
}
