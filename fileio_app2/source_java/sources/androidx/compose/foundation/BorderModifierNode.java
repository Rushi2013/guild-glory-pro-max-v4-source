package androidx.compose.foundation;
/* compiled from: Border.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\u001e\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002JF\u0010'\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "widthParameter", "Landroidx/compose/ui/unit/Dp;", "brushParameter", "Landroidx/compose/ui/graphics/Brush;", "shapeParameter", "Landroidx/compose/ui/graphics/Shape;", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "borderCache", "Landroidx/compose/foundation/BorderCache;", "value", "brush", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "setBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "drawWithCacheModifierNode", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "shape", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "width", "getWidth-D9Ej5fM", "()F", "setWidth-0680j_4", "(F)V", "F", "drawGenericBorder", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "outline", "Landroidx/compose/ui/graphics/Outline$Generic;", "fillArea", "", "strokeWidth", "", "drawRoundRectBorder", "Landroidx/compose/ui/graphics/Outline$Rounded;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "borderSize", "Landroidx/compose/ui/geometry/Size;", "drawRoundRectBorder-JqoCqck", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Rounded;JJZF)Landroidx/compose/ui/draw/DrawResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BorderModifierNode extends androidx.compose.ui.node.DelegatingNode {
    public static final int $stable = 8;
    private androidx.compose.foundation.BorderCache borderCache;
    private androidx.compose.ui.graphics.Brush brush;
    private final androidx.compose.ui.draw.CacheDrawModifierNode drawWithCacheModifierNode;
    private androidx.compose.ui.graphics.Shape shape;
    private float width;

    static {
            return
    }

    private BorderModifierNode(float r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Shape r3) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.brush = r2
            r0.shape = r3
            androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1 r1 = new androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.draw.CacheDrawModifierNode r1 = androidx.compose.ui.draw.DrawModifierKt.CacheDrawModifierNode(r1)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.ui.draw.CacheDrawModifierNode r1 = (androidx.compose.ui.draw.CacheDrawModifierNode) r1
            r0.drawWithCacheModifierNode = r1
            return
    }

    public /* synthetic */ BorderModifierNode(float r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Shape r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.draw.DrawResult access$drawGenericBorder(androidx.compose.foundation.BorderModifierNode r0, androidx.compose.ui.draw.CacheDrawScope r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Outline.Generic r3, boolean r4, float r5) {
            androidx.compose.ui.draw.DrawResult r0 = r0.drawGenericBorder(r1, r2, r3, r4, r5)
            return r0
    }

    /* renamed from: access$drawRoundRectBorder-JqoCqck  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.draw.DrawResult m252access$drawRoundRectBorderJqoCqck(androidx.compose.foundation.BorderModifierNode r0, androidx.compose.ui.draw.CacheDrawScope r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Outline.Rounded r3, long r4, long r6, boolean r8, float r9) {
            androidx.compose.ui.draw.DrawResult r0 = r0.m253drawRoundRectBorderJqoCqck(r1, r2, r3, r4, r6, r8, r9)
            return r0
    }

    private final androidx.compose.ui.draw.DrawResult drawGenericBorder(androidx.compose.ui.draw.CacheDrawScope r48, androidx.compose.ui.graphics.Brush r49, androidx.compose.ui.graphics.Outline.Generic r50, boolean r51, float r52) {
            r47 = this;
            r1 = r47
            r0 = r48
            r11 = r49
            if (r51 == 0) goto L17
            androidx.compose.foundation.BorderModifierNode$drawGenericBorder$1 r2 = new androidx.compose.foundation.BorderModifierNode$drawGenericBorder$1
            r3 = r50
            r2.<init>(r3, r11)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.draw.DrawResult r0 = r0.onDrawWithContent(r2)
            goto L2ac
        L17:
            r3 = r50
            boolean r2 = r11 instanceof androidx.compose.ui.graphics.SolidColor
            r4 = 0
            if (r2 == 0) goto L38
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4060getAlpha8_sVssgQ()
            androidx.compose.ui.graphics.ColorFilter$Companion r5 = androidx.compose.ui.graphics.ColorFilter.Companion
            r6 = r11
            androidx.compose.ui.graphics.SolidColor r6 = (androidx.compose.ui.graphics.SolidColor) r6
            long r6 = r6.m4175getValue0d7_KjU()
            r9 = 2
            r10 = 0
            r8 = 0
            androidx.compose.ui.graphics.ColorFilter r5 = androidx.compose.ui.graphics.ColorFilter.Companion.m3881tintxETnrds$default(r5, r6, r8, r9, r10)
            r14 = r2
            r19 = r5
            goto L41
        L38:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4061getArgb8888_sVssgQ()
            r14 = r2
            r19 = r4
        L41:
            androidx.compose.ui.graphics.Path r2 = r50.getPath()
            androidx.compose.ui.geometry.Rect r10 = r2.getBounds()
            androidx.compose.foundation.BorderCache r2 = r1.borderCache
            if (r2 != 0) goto L62
            androidx.compose.foundation.BorderCache r2 = new androidx.compose.foundation.BorderCache
            r25 = 15
            r26 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r20 = r2
            r20.<init>(r21, r22, r23, r24, r25, r26)
            r1.borderCache = r2
        L62:
            androidx.compose.foundation.BorderCache r2 = r1.borderCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.graphics.Path r9 = r2.obtainPath()
            r9.reset()
            r2 = 2
            androidx.compose.ui.graphics.Path.addRect$default(r9, r10, r4, r2, r4)
            androidx.compose.ui.graphics.Path r5 = r50.getPath()
            androidx.compose.ui.graphics.PathOperation$Companion r6 = androidx.compose.ui.graphics.PathOperation.Companion
            int r6 = r6.m4132getDifferenceb3I0S0c()
            r9.mo3732opN5in7k0(r9, r5, r6)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            float r5 = r10.getWidth()
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            float r5 = (float) r5
            int r5 = (int) r5
            float r6 = r10.getHeight()
            double r6 = (double) r6
            double r6 = java.lang.Math.ceil(r6)
            float r6 = (float) r6
            int r6 = (int) r6
            long r20 = androidx.compose.ui.unit.IntSizeKt.IntSize(r5, r6)
            androidx.compose.foundation.BorderCache r5 = r1.borderCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.ui.graphics.ImageBitmap r6 = androidx.compose.foundation.BorderCache.access$getImageBitmap$p(r5)
            androidx.compose.ui.graphics.Canvas r7 = androidx.compose.foundation.BorderCache.access$getCanvas$p(r5)
            if (r6 == 0) goto Lb6
            int r12 = r6.mo3707getConfig_sVssgQ()
            androidx.compose.ui.graphics.ImageBitmapConfig r12 = androidx.compose.ui.graphics.ImageBitmapConfig.m4053boximpl(r12)
            goto Lb7
        Lb6:
            r12 = r4
        Lb7:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r13 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r13 = r13.m4061getArgb8888_sVssgQ()
            r15 = 0
            if (r12 != 0) goto Lc2
            r12 = r15
            goto Lca
        Lc2:
            int r12 = r12.m4059unboximpl()
            boolean r12 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r12, r13)
        Lca:
            r13 = 1
            if (r12 != 0) goto Ldd
            if (r6 == 0) goto Ld7
            int r4 = r6.mo3707getConfig_sVssgQ()
            androidx.compose.ui.graphics.ImageBitmapConfig r4 = androidx.compose.ui.graphics.ImageBitmapConfig.m4053boximpl(r4)
        Ld7:
            boolean r4 = androidx.compose.ui.graphics.ImageBitmapConfig.m4055equalsimpl(r14, r4)
            if (r4 == 0) goto Lde
        Ldd:
            r15 = r13
        Lde:
            if (r6 == 0) goto L10e
            if (r7 == 0) goto L10e
            long r16 = r48.m3489getSizeNHjbRc()
            float r4 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r16)
            int r12 = r6.getWidth()
            float r12 = (float) r12
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 > 0) goto L10e
            long r16 = r48.m3489getSizeNHjbRc()
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r16)
            int r12 = r6.getHeight()
            float r12 = (float) r12
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 > 0) goto L10e
            if (r15 != 0) goto L107
            goto L10e
        L107:
            r12 = r6
            r46 = r13
            r13 = r7
            r7 = r46
            goto L12f
        L10e:
            int r12 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r20)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r20)
            r17 = 24
            r18 = 0
            r15 = 0
            r16 = 0
            r7 = r13
            r13 = r4
            androidx.compose.ui.graphics.ImageBitmap r6 = androidx.compose.ui.graphics.ImageBitmapKt.m4066ImageBitmapx__hDU$default(r12, r13, r14, r15, r16, r17, r18)
            androidx.compose.foundation.BorderCache.access$setImageBitmap$p(r5, r6)
            androidx.compose.ui.graphics.Canvas r4 = androidx.compose.ui.graphics.CanvasKt.Canvas(r6)
            androidx.compose.foundation.BorderCache.access$setCanvas$p(r5, r4)
            r13 = r4
            r12 = r6
        L12f:
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4 = androidx.compose.foundation.BorderCache.access$getCanvasDrawScope$p(r5)
            if (r4 != 0) goto L13d
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r4.<init>()
            androidx.compose.foundation.BorderCache.access$setCanvasDrawScope$p(r5, r4)
        L13d:
            r14 = r4
            long r4 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r20)
            androidx.compose.ui.unit.LayoutDirection r6 = r48.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r15 = r14.getDrawParams()
            r51 = r9
            androidx.compose.ui.unit.Density r9 = r15.component1()
            r16 = r9
            androidx.compose.ui.unit.LayoutDirection r9 = r15.component2()
            r17 = r9
            androidx.compose.ui.graphics.Canvas r9 = r15.component3()
            r18 = r8
            r35 = r9
            long r8 = r15.m4313component4NHjbRc()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r15 = r14.getDrawParams()
            r7 = r0
            androidx.compose.ui.unit.Density r7 = (androidx.compose.ui.unit.Density) r7
            r15.setDensity(r7)
            r15.setLayoutDirection(r6)
            r15.setCanvas(r13)
            r15.m4316setSizeuvyYCjk(r4)
            r13.save()
            r15 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope r15 = (androidx.compose.ui.graphics.drawscope.DrawScope) r15
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r23 = r6.m3866getBlack0d7_KjU()
            androidx.compose.ui.graphics.BlendMode$Companion r6 = androidx.compose.ui.graphics.BlendMode.Companion
            int r32 = r6.m3755getClear0nO6VwU()
            r33 = 58
            r34 = 0
            r25 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r22 = r15
            r27 = r4
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r22, r23, r25, r27, r29, r30, r31, r32, r33, r34)
            float r4 = r10.getLeft()
            float r7 = -r4
            float r4 = r10.getTop()
            float r6 = -r4
            androidx.compose.ui.graphics.drawscope.DrawContext r4 = r15.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r4.getTransform()
            r4.translate(r7, r6)
            androidx.compose.ui.graphics.Path r3 = r50.getPath()     // Catch: java.lang.Throwable -> L2cf
            androidx.compose.ui.graphics.drawscope.Stroke r4 = new androidx.compose.ui.graphics.drawscope.Stroke     // Catch: java.lang.Throwable -> L2cf
            float r2 = (float) r2     // Catch: java.lang.Throwable -> L2cf
            float r23 = r52 * r2
            r28 = 30
            r29 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r22 = r4
            r22.<init>(r23, r24, r25, r26, r27, r28, r29)     // Catch: java.lang.Throwable -> L2cf
            r22 = r4
            androidx.compose.ui.graphics.drawscope.DrawStyle r22 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r22     // Catch: java.lang.Throwable -> L2cf
            r23 = 52
            r24 = 0
            r5 = 0
            r25 = 0
            r26 = 0
            r2 = r15
            r4 = r49
            r36 = r6
            r6 = r22
            r37 = r7
            r7 = r25
            r38 = r8
            r9 = r18
            r8 = r26
            r40 = r9
            r41 = r16
            r42 = r17
            r43 = r35
            r16 = r51
            r9 = r23
            r17 = r10
            r10 = r24
            androidx.compose.ui.graphics.drawscope.DrawScope.m4385drawPathGBMwjPU$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2c9
            long r2 = r15.mo4396getSizeNHjbRc()     // Catch: java.lang.Throwable -> L2c9
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)     // Catch: java.lang.Throwable -> L2c9
            r3 = 1
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L2c9
            float r2 = r2 + r3
            long r4 = r15.mo4396getSizeNHjbRc()     // Catch: java.lang.Throwable -> L2c9
            float r4 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)     // Catch: java.lang.Throwable -> L2c9
            float r2 = r2 / r4
            long r4 = r15.mo4396getSizeNHjbRc()     // Catch: java.lang.Throwable -> L2c9
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)     // Catch: java.lang.Throwable -> L2c9
            float r4 = r4 + r3
            long r5 = r15.mo4396getSizeNHjbRc()     // Catch: java.lang.Throwable -> L2c9
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)     // Catch: java.lang.Throwable -> L2c9
            float r4 = r4 / r3
            long r5 = r15.mo4395getCenterF1C5BW0()     // Catch: java.lang.Throwable -> L2c9
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r15.getDrawContext()     // Catch: java.lang.Throwable -> L2c9
            long r8 = r10.mo4317getSizeNHjbRc()     // Catch: java.lang.Throwable -> L2c9
            androidx.compose.ui.graphics.Canvas r3 = r10.getCanvas()     // Catch: java.lang.Throwable -> L2c9
            r3.save()     // Catch: java.lang.Throwable -> L2c9
            androidx.compose.ui.graphics.drawscope.DrawTransform r3 = r10.getTransform()     // Catch: java.lang.Throwable -> L2b5
            r3.mo4324scale0AR0LA0(r2, r4, r5)     // Catch: java.lang.Throwable -> L2b5
            androidx.compose.ui.graphics.BlendMode$Companion r2 = androidx.compose.ui.graphics.BlendMode.Companion     // Catch: java.lang.Throwable -> L2b5
            int r18 = r2.m3755getClear0nO6VwU()     // Catch: java.lang.Throwable -> L2b5
            r22 = 28
            r23 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r15
            r3 = r16
            r4 = r49
            r44 = r8
            r8 = r18
            r9 = r22
            r11 = r10
            r10 = r23
            androidx.compose.ui.graphics.drawscope.DrawScope.m4385drawPathGBMwjPU$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2ad
            androidx.compose.ui.graphics.Canvas r2 = r11.getCanvas()     // Catch: java.lang.Throwable -> L2c9
            r2.restore()     // Catch: java.lang.Throwable -> L2c9
            r2 = r44
            r11.mo4318setSizeuvyYCjk(r2)     // Catch: java.lang.Throwable -> L2c9
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r15.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()
            r4 = r37
            float r3 = -r4
            r5 = r36
            float r4 = -r5
            r2.translate(r3, r4)
            r13.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r2 = r14.getDrawParams()
            r3 = r41
            r2.setDensity(r3)
            r3 = r42
            r2.setLayoutDirection(r3)
            r3 = r43
            r2.setCanvas(r3)
            r3 = r38
            r2.m4316setSizeuvyYCjk(r3)
            r12.prepareToDraw()
            r2 = r40
            r2.element = r12
            androidx.compose.foundation.BorderModifierNode$drawGenericBorder$3 r3 = new androidx.compose.foundation.BorderModifierNode$drawGenericBorder$3
            r5 = r3
            r6 = r17
            r7 = r2
            r8 = r20
            r10 = r19
            r5.<init>(r6, r7, r8, r10)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.draw.DrawResult r0 = r0.onDrawWithContent(r3)
        L2ac:
            return r0
        L2ad:
            r0 = move-exception
            r5 = r36
            r4 = r37
            r2 = r44
            goto L2bc
        L2b5:
            r0 = move-exception
            r2 = r8
            r11 = r10
            r5 = r36
            r4 = r37
        L2bc:
            androidx.compose.ui.graphics.Canvas r6 = r11.getCanvas()     // Catch: java.lang.Throwable -> L2c7
            r6.restore()     // Catch: java.lang.Throwable -> L2c7
            r11.mo4318setSizeuvyYCjk(r2)     // Catch: java.lang.Throwable -> L2c7
            throw r0     // Catch: java.lang.Throwable -> L2c7
        L2c7:
            r0 = move-exception
            goto L2d2
        L2c9:
            r0 = move-exception
            r5 = r36
            r4 = r37
            goto L2d2
        L2cf:
            r0 = move-exception
            r5 = r6
            r4 = r7
        L2d2:
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r15.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()
            float r3 = -r4
            float r4 = -r5
            r2.translate(r3, r4)
            throw r0
    }

    /* renamed from: drawRoundRectBorder-JqoCqck  reason: not valid java name */
    private final androidx.compose.ui.draw.DrawResult m253drawRoundRectBorderJqoCqck(androidx.compose.ui.draw.CacheDrawScope r17, androidx.compose.ui.graphics.Brush r18, androidx.compose.ui.graphics.Outline.Rounded r19, long r20, long r22, boolean r24, float r25) {
            r16 = this;
            r0 = r16
            r1 = r17
            r10 = r25
            androidx.compose.ui.geometry.RoundRect r2 = r19.getRoundRect()
            boolean r2 = androidx.compose.ui.geometry.RoundRectKt.isSimple(r2)
            if (r2 == 0) goto L45
            androidx.compose.ui.geometry.RoundRect r2 = r19.getRoundRect()
            long r11 = r2.m3649getTopLeftCornerRadiuskKHJgLs()
            r2 = 2
            float r2 = (float) r2
            float r13 = r10 / r2
            androidx.compose.ui.graphics.drawscope.Stroke r14 = new androidx.compose.ui.graphics.drawscope.Stroke
            r8 = 30
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r14
            r3 = r25
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1 r15 = new androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
            r2 = r15
            r3 = r24
            r4 = r18
            r5 = r11
            r7 = r13
            r8 = r25
            r9 = r20
            r11 = r22
            r13 = r14
            r2.<init>(r3, r4, r5, r7, r8, r9, r11, r13)
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.ui.draw.DrawResult r1 = r1.onDrawWithContent(r15)
            goto L78
        L45:
            androidx.compose.foundation.BorderCache r2 = r0.borderCache
            if (r2 != 0) goto L58
            androidx.compose.foundation.BorderCache r2 = new androidx.compose.foundation.BorderCache
            r8 = 15
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r0.borderCache = r2
        L58:
            androidx.compose.foundation.BorderCache r2 = r0.borderCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.graphics.Path r2 = r2.obtainPath()
            androidx.compose.ui.geometry.RoundRect r3 = r19.getRoundRect()
            r4 = r24
            androidx.compose.ui.graphics.Path r2 = androidx.compose.foundation.BorderKt.access$createRoundRectPath(r2, r3, r10, r4)
            androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2 r3 = new androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
            r4 = r18
            r3.<init>(r2, r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.draw.DrawResult r1 = r1.onDrawWithContent(r3)
        L78:
            return r1
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    /* renamed from: getWidth-D9Ej5fM  reason: not valid java name */
    public final float m254getWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    public final void setBrush(androidx.compose.ui.graphics.Brush r2) {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lf
            r1.brush = r2
            androidx.compose.ui.draw.CacheDrawModifierNode r2 = r1.drawWithCacheModifierNode
            r2.invalidateDrawCache()
        Lf:
            return
    }

    public final void setShape(androidx.compose.ui.graphics.Shape r2) {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lf
            r1.shape = r2
            androidx.compose.ui.draw.CacheDrawModifierNode r2 = r1.drawWithCacheModifierNode
            r2.invalidateDrawCache()
        Lf:
            return
    }

    /* renamed from: setWidth-0680j_4  reason: not valid java name */
    public final void m255setWidth0680j_4(float r2) {
            r1 = this;
            float r0 = r1.width
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
            if (r0 != 0) goto Lf
            r1.width = r2
            androidx.compose.ui.draw.CacheDrawModifierNode r2 = r1.drawWithCacheModifierNode
            r2.invalidateDrawCache()
        Lf:
            return
    }
}
