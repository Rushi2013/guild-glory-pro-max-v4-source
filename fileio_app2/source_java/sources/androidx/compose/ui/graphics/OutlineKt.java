package androidx.compose.ui.graphics;
/* compiled from: Outline.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b\u001aN\u0010\u0005\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aN\u0010\u0005\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u009f\u0001\u0010\u001a\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042,\u0010\u001b\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b!2,\u0010\"\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110#¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b!2,\u0010%\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b!H\u0082\b\u001a\f\u0010'\u001a\u00020(*\u00020#H\u0002\u001a\u0011\u0010)\u001a\u00020**\u00020\u001dH\u0002¢\u0006\u0002\u0010+\u001a\u0011\u0010)\u001a\u00020**\u00020#H\u0002¢\u0006\u0002\u0010,\u001a\u0011\u0010-\u001a\u00020.*\u00020\u001dH\u0002¢\u0006\u0002\u0010+\u001a\u0011\u0010-\u001a\u00020.*\u00020#H\u0002¢\u0006\u0002\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, d2 = {"addOutline", "", "Landroidx/compose/ui/graphics/Path;", "outline", "Landroidx/compose/ui/graphics/Outline;", "drawOutline", "Landroidx/compose/ui/graphics/Canvas;", "paint", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "style", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawOutline-hn5TExg", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Outline;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "drawOutline-wDX37Ww", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Outline;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawOutlineHelper", "drawRectBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Rect;", "Lkotlin/ParameterName;", "name", "rect", "Lkotlin/ExtensionFunctionType;", "drawRoundedRectBlock", "Landroidx/compose/ui/geometry/RoundRect;", "rrect", "drawPathBlock", "path", "hasSameCornerRadius", "", "size", "Landroidx/compose/ui/geometry/Size;", "(Landroidx/compose/ui/geometry/Rect;)J", "(Landroidx/compose/ui/geometry/RoundRect;)J", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OutlineKt {
    public static final void addOutline(androidx.compose.ui.graphics.Path r6, androidx.compose.ui.graphics.Outline r7) {
            boolean r0 = r7 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L10
            androidx.compose.ui.graphics.Outline$Rectangle r7 = (androidx.compose.ui.graphics.Outline.Rectangle) r7
            androidx.compose.ui.geometry.Rect r7 = r7.getRect()
            androidx.compose.ui.graphics.Path.addRect$default(r6, r7, r2, r1, r2)
            goto L30
        L10:
            boolean r0 = r7 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r0 == 0) goto L1e
            androidx.compose.ui.graphics.Outline$Rounded r7 = (androidx.compose.ui.graphics.Outline.Rounded) r7
            androidx.compose.ui.geometry.RoundRect r7 = r7.getRoundRect()
            androidx.compose.ui.graphics.Path.addRoundRect$default(r6, r7, r2, r1, r2)
            goto L30
        L1e:
            boolean r0 = r7 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r0 == 0) goto L31
            androidx.compose.ui.graphics.Outline$Generic r7 = (androidx.compose.ui.graphics.Outline.Generic) r7
            androidx.compose.ui.graphics.Path r1 = r7.getPath()
            r4 = 2
            r5 = 0
            r2 = 0
            r0 = r6
            androidx.compose.ui.graphics.Path.m4110addPathUv8p0NA$default(r0, r1, r2, r4, r5)
        L30:
            return
        L31:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
    }

    public static final void drawOutline(androidx.compose.ui.graphics.Canvas r9, androidx.compose.ui.graphics.Outline r10, androidx.compose.ui.graphics.Paint r11) {
            boolean r0 = r10 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r0 == 0) goto Le
            androidx.compose.ui.graphics.Outline$Rectangle r10 = (androidx.compose.ui.graphics.Outline.Rectangle) r10
            androidx.compose.ui.geometry.Rect r10 = r10.getRect()
            r9.drawRect(r10, r11)
            goto L69
        Le:
            boolean r0 = r10 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r0 == 0) goto L5c
            androidx.compose.ui.graphics.Outline$Rounded r10 = (androidx.compose.ui.graphics.Outline.Rounded) r10
            androidx.compose.ui.graphics.Path r0 = r10.getRoundRectPath$ui_graphics_release()
            if (r0 == 0) goto L1e
            r9.drawPath(r0, r11)
            goto L69
        L1e:
            androidx.compose.ui.geometry.RoundRect r0 = r10.getRoundRect()
            float r2 = r0.getLeft()
            androidx.compose.ui.geometry.RoundRect r0 = r10.getRoundRect()
            float r3 = r0.getTop()
            androidx.compose.ui.geometry.RoundRect r0 = r10.getRoundRect()
            float r4 = r0.getRight()
            androidx.compose.ui.geometry.RoundRect r0 = r10.getRoundRect()
            float r5 = r0.getBottom()
            androidx.compose.ui.geometry.RoundRect r0 = r10.getRoundRect()
            long r0 = r0.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r6 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            androidx.compose.ui.geometry.RoundRect r10 = r10.getRoundRect()
            long r0 = r10.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r7 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            r1 = r9
            r8 = r11
            r1.drawRoundRect(r2, r3, r4, r5, r6, r7, r8)
            goto L69
        L5c:
            boolean r0 = r10 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r0 == 0) goto L6a
            androidx.compose.ui.graphics.Outline$Generic r10 = (androidx.compose.ui.graphics.Outline.Generic) r10
            androidx.compose.ui.graphics.Path r10 = r10.getPath()
            r9.drawPath(r10, r11)
        L69:
            return
        L6a:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
    }

    /* renamed from: drawOutline-hn5TExg  reason: not valid java name */
    public static final void m4096drawOutlinehn5TExg(androidx.compose.ui.graphics.drawscope.DrawScope r14, androidx.compose.ui.graphics.Outline r15, androidx.compose.ui.graphics.Brush r16, float r17, androidx.compose.ui.graphics.drawscope.DrawStyle r18, androidx.compose.ui.graphics.ColorFilter r19, int r20) {
            r0 = r15
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r1 == 0) goto L22
            androidx.compose.ui.graphics.Outline$Rectangle r0 = (androidx.compose.ui.graphics.Outline.Rectangle) r0
            androidx.compose.ui.geometry.Rect r0 = r0.getRect()
            long r3 = topLeft(r0)
            long r5 = size(r0)
            r1 = r14
            r2 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.mo4308drawRectAsUm42w(r2, r3, r5, r7, r8, r9, r10)
            goto L71
        L22:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r1 == 0) goto L59
            androidx.compose.ui.graphics.Outline$Rounded r0 = (androidx.compose.ui.graphics.Outline.Rounded) r0
            androidx.compose.ui.graphics.Path r2 = r0.getRoundRectPath$ui_graphics_release()
            if (r2 == 0) goto L2f
            goto L63
        L2f:
            androidx.compose.ui.geometry.RoundRect r0 = r0.getRoundRect()
            long r1 = r0.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            long r4 = topLeft(r0)
            long r6 = size(r0)
            r0 = 2
            r2 = 0
            r3 = 0
            long r8 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r1, r3, r0, r2)
            r2 = r14
            r3 = r16
            r10 = r17
            r11 = r18
            r12 = r19
            r13 = r20
            r2.mo4310drawRoundRectZuiqVtQ(r3, r4, r6, r8, r10, r11, r12, r13)
            goto L71
        L59:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r1 == 0) goto L72
            androidx.compose.ui.graphics.Outline$Generic r0 = (androidx.compose.ui.graphics.Outline.Generic) r0
            androidx.compose.ui.graphics.Path r2 = r0.getPath()
        L63:
            r1 = r14
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r1.mo4304drawPathGBMwjPU(r2, r3, r4, r5, r6, r7)
        L71:
            return
        L72:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
    }

    /* renamed from: drawOutline-hn5TExg$default  reason: not valid java name */
    public static /* synthetic */ void m4097drawOutlinehn5TExg$default(androidx.compose.ui.graphics.drawscope.DrawScope r7, androidx.compose.ui.graphics.Outline r8, androidx.compose.ui.graphics.Brush r9, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14, java.lang.Object r15) {
            r15 = r14 & 4
            if (r15 == 0) goto L6
            r10 = 1065353216(0x3f800000, float:1.0)
        L6:
            r3 = r10
            r10 = r14 & 8
            if (r10 == 0) goto L10
            androidx.compose.ui.graphics.drawscope.Fill r10 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            r11 = r10
            androidx.compose.ui.graphics.drawscope.DrawStyle r11 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r11
        L10:
            r4 = r11
            r10 = r14 & 16
            if (r10 == 0) goto L16
            r12 = 0
        L16:
            r5 = r12
            r10 = r14 & 32
            if (r10 == 0) goto L21
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r10 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r13 = r10.m4398getDefaultBlendMode0nO6VwU()
        L21:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            m4096drawOutlinehn5TExg(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    /* renamed from: drawOutline-wDX37Ww  reason: not valid java name */
    public static final void m4098drawOutlinewDX37Ww(androidx.compose.ui.graphics.drawscope.DrawScope r15, androidx.compose.ui.graphics.Outline r16, long r17, float r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, androidx.compose.ui.graphics.ColorFilter r21, int r22) {
            r0 = r16
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r1 == 0) goto L23
            androidx.compose.ui.graphics.Outline$Rectangle r0 = (androidx.compose.ui.graphics.Outline.Rectangle) r0
            androidx.compose.ui.geometry.Rect r0 = r0.getRect()
            long r4 = topLeft(r0)
            long r6 = size(r0)
            r1 = r15
            r2 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r1.mo4309drawRectnJ9OG0(r2, r4, r6, r8, r9, r10, r11)
            goto L72
        L23:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r1 == 0) goto L5a
            androidx.compose.ui.graphics.Outline$Rounded r0 = (androidx.compose.ui.graphics.Outline.Rounded) r0
            androidx.compose.ui.graphics.Path r2 = r0.getRoundRectPath$ui_graphics_release()
            if (r2 == 0) goto L30
            goto L64
        L30:
            androidx.compose.ui.geometry.RoundRect r0 = r0.getRoundRect()
            long r1 = r0.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            long r5 = topLeft(r0)
            long r7 = size(r0)
            r0 = 2
            r2 = 0
            r3 = 0
            long r9 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r1, r3, r0, r2)
            r2 = r15
            r3 = r17
            r11 = r20
            r12 = r19
            r13 = r21
            r14 = r22
            r2.mo4311drawRoundRectuAw5IA(r3, r5, r7, r9, r11, r12, r13, r14)
            goto L72
        L5a:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r1 == 0) goto L73
            androidx.compose.ui.graphics.Outline$Generic r0 = (androidx.compose.ui.graphics.Outline.Generic) r0
            androidx.compose.ui.graphics.Path r2 = r0.getPath()
        L64:
            r1 = r15
            r3 = r17
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r1.mo4305drawPathLG529CI(r2, r3, r5, r6, r7, r8)
        L72:
            return
        L73:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
    }

    /* renamed from: drawOutline-wDX37Ww$default  reason: not valid java name */
    public static /* synthetic */ void m4099drawOutlinewDX37Ww$default(androidx.compose.ui.graphics.drawscope.DrawScope r9, androidx.compose.ui.graphics.Outline r10, long r11, float r13, androidx.compose.ui.graphics.drawscope.DrawStyle r14, androidx.compose.ui.graphics.ColorFilter r15, int r16, int r17, java.lang.Object r18) {
            r0 = r17 & 4
            if (r0 == 0) goto L8
            r0 = 1065353216(0x3f800000, float:1.0)
            r5 = r0
            goto L9
        L8:
            r5 = r13
        L9:
            r0 = r17 & 8
            if (r0 == 0) goto L13
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
            r6 = r0
            goto L14
        L13:
            r6 = r14
        L14:
            r0 = r17 & 16
            if (r0 == 0) goto L1b
            r0 = 0
            r7 = r0
            goto L1c
        L1b:
            r7 = r15
        L1c:
            r0 = r17 & 32
            if (r0 == 0) goto L28
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r8 = r0
            goto L2a
        L28:
            r8 = r16
        L2a:
            r1 = r9
            r2 = r10
            r3 = r11
            m4098drawOutlinewDX37Ww(r1, r2, r3, r5, r6, r7, r8)
            return
    }

    private static final void drawOutlineHelper(androidx.compose.ui.graphics.drawscope.DrawScope r1, androidx.compose.ui.graphics.Outline r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.Rect, kotlin.Unit> r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.geometry.RoundRect, kotlin.Unit> r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super androidx.compose.ui.graphics.Path, kotlin.Unit> r5) {
            boolean r0 = r2 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r0 == 0) goto Le
            androidx.compose.ui.graphics.Outline$Rectangle r2 = (androidx.compose.ui.graphics.Outline.Rectangle) r2
            androidx.compose.ui.geometry.Rect r2 = r2.getRect()
            r3.invoke(r1, r2)
            goto L33
        Le:
            boolean r3 = r2 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r3 == 0) goto L26
            androidx.compose.ui.graphics.Outline$Rounded r2 = (androidx.compose.ui.graphics.Outline.Rounded) r2
            androidx.compose.ui.graphics.Path r3 = r2.getRoundRectPath$ui_graphics_release()
            if (r3 == 0) goto L1e
            r5.invoke(r1, r3)
            goto L33
        L1e:
            androidx.compose.ui.geometry.RoundRect r2 = r2.getRoundRect()
            r4.invoke(r1, r2)
            goto L33
        L26:
            boolean r3 = r2 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r3 == 0) goto L34
            androidx.compose.ui.graphics.Outline$Generic r2 = (androidx.compose.ui.graphics.Outline.Generic) r2
            androidx.compose.ui.graphics.Path r2 = r2.getPath()
            r5.invoke(r1, r2)
        L33:
            return
        L34:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
    }

    private static final boolean hasSameCornerRadius(androidx.compose.ui.geometry.RoundRect r6) {
            long r0 = r6.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L40
            long r3 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            long r3 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L40
            long r3 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            long r3 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L40
            r0 = r1
            goto L41
        L40:
            r0 = r2
        L41:
            long r3 = r6.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r3)
            long r4 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L7f
            long r3 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r3)
            long r4 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L7f
            long r3 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r3)
            long r4 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r6 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 != 0) goto L7f
            r6 = r1
            goto L80
        L7f:
            r6 = r2
        L80:
            if (r0 == 0) goto L85
            if (r6 == 0) goto L85
            goto L86
        L85:
            r1 = r2
        L86:
            return r1
    }

    private static final long size(androidx.compose.ui.geometry.Rect r2) {
            float r0 = r2.getWidth()
            float r2 = r2.getHeight()
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r2)
            return r0
    }

    private static final long size(androidx.compose.ui.geometry.RoundRect r2) {
            float r0 = r2.getWidth()
            float r2 = r2.getHeight()
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r2)
            return r0
    }

    private static final long topLeft(androidx.compose.ui.geometry.Rect r2) {
            float r0 = r2.getLeft()
            float r2 = r2.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r0
    }

    private static final long topLeft(androidx.compose.ui.geometry.RoundRect r2) {
            float r0 = r2.getLeft()
            float r2 = r2.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r0
    }
}
