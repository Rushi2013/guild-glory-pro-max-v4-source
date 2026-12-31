package androidx.compose.foundation;
/* compiled from: Border.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u001e\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\u000b\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007\u001a.\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a0\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\u001b*\u00020\u001cH\u0002\u001a>\u0010\u001d\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001e\u0010%\u001a\u00020&*\u00020&2\u0006\u0010'\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"createInsetRoundedRect", "Landroidx/compose/ui/geometry/RoundRect;", "widthPx", "", "roundedRect", "createRoundRectPath", "Landroidx/compose/ui/graphics/Path;", "targetPath", "strokeWidth", "fillArea", "", "border", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/BorderStroke;", "shape", "Landroidx/compose/ui/graphics/Shape;", "width", "Landroidx/compose/ui/unit/Dp;", "brush", "Landroidx/compose/ui/graphics/Brush;", "border-ziNgDLE", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "border-xT4_qwU", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "drawContentWithoutBorder", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "drawRectBorder", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "borderSize", "Landroidx/compose/ui/geometry/Size;", "strokeWidthPx", "drawRectBorder-NsqcLGU", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;JJZF)Landroidx/compose/ui/draw/DrawResult;", "shrink", "Landroidx/compose/ui/geometry/CornerRadius;", "value", "shrink-Kibmq7A", "(JF)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BorderKt {
    public static final /* synthetic */ androidx.compose.ui.graphics.Path access$createRoundRectPath(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.RoundRect r1, float r2, boolean r3) {
            androidx.compose.ui.graphics.Path r0 = createRoundRectPath(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.draw.DrawResult access$drawContentWithoutBorder(androidx.compose.ui.draw.CacheDrawScope r0) {
            androidx.compose.ui.draw.DrawResult r0 = drawContentWithoutBorder(r0)
            return r0
    }

    /* renamed from: access$drawRectBorder-NsqcLGU  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.draw.DrawResult m245access$drawRectBorderNsqcLGU(androidx.compose.ui.draw.CacheDrawScope r0, androidx.compose.ui.graphics.Brush r1, long r2, long r4, boolean r6, float r7) {
            androidx.compose.ui.draw.DrawResult r0 = m250drawRectBorderNsqcLGU(r0, r1, r2, r4, r6, r7)
            return r0
    }

    /* renamed from: access$shrink-Kibmq7A  reason: not valid java name */
    public static final /* synthetic */ long m246access$shrinkKibmq7A(long r0, float r2) {
            long r0 = m251shrinkKibmq7A(r0, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier border(androidx.compose.ui.Modifier r1, androidx.compose.foundation.BorderStroke r2, androidx.compose.ui.graphics.Shape r3) {
            float r0 = r2.m262getWidthD9Ej5fM()
            androidx.compose.ui.graphics.Brush r2 = r2.getBrush()
            androidx.compose.ui.Modifier r1 = m249borderziNgDLE(r1, r0, r2, r3)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier border$default(androidx.compose.ui.Modifier r0, androidx.compose.foundation.BorderStroke r1, androidx.compose.ui.graphics.Shape r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L8
            androidx.compose.ui.graphics.Shape r2 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
        L8:
            androidx.compose.ui.Modifier r0 = border(r0, r1, r2)
            return r0
    }

    /* renamed from: border-xT4_qwU  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m247borderxT4_qwU(androidx.compose.ui.Modifier r2, float r3, long r4, androidx.compose.ui.graphics.Shape r6) {
            androidx.compose.ui.graphics.SolidColor r0 = new androidx.compose.ui.graphics.SolidColor
            r1 = 0
            r0.<init>(r4, r1)
            androidx.compose.ui.graphics.Brush r0 = (androidx.compose.ui.graphics.Brush) r0
            androidx.compose.ui.Modifier r2 = m249borderziNgDLE(r2, r3, r0, r6)
            return r2
    }

    /* renamed from: border-xT4_qwU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m248borderxT4_qwU$default(androidx.compose.ui.Modifier r0, float r1, long r2, androidx.compose.ui.graphics.Shape r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L8
            androidx.compose.ui.graphics.Shape r4 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
        L8:
            androidx.compose.ui.Modifier r0 = m247borderxT4_qwU(r0, r1, r2, r4)
            return r0
    }

    /* renamed from: border-ziNgDLE  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m249borderziNgDLE(androidx.compose.ui.Modifier r2, float r3, androidx.compose.ui.graphics.Brush r4, androidx.compose.ui.graphics.Shape r5) {
            androidx.compose.foundation.BorderModifierNodeElement r0 = new androidx.compose.foundation.BorderModifierNodeElement
            r1 = 0
            r0.<init>(r3, r4, r5, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    private static final androidx.compose.ui.geometry.RoundRect createInsetRoundedRect(float r15, androidx.compose.ui.geometry.RoundRect r16) {
            r2 = r15
            float r0 = r16.getWidth()
            float r3 = r0 - r2
            float r0 = r16.getHeight()
            float r4 = r0 - r2
            long r0 = r16.m3649getTopLeftCornerRadiuskKHJgLs()
            long r5 = m251shrinkKibmq7A(r0, r15)
            long r0 = r16.m3650getTopRightCornerRadiuskKHJgLs()
            long r7 = m251shrinkKibmq7A(r0, r15)
            long r0 = r16.m3647getBottomLeftCornerRadiuskKHJgLs()
            long r11 = m251shrinkKibmq7A(r0, r15)
            long r0 = r16.m3648getBottomRightCornerRadiuskKHJgLs()
            long r9 = m251shrinkKibmq7A(r0, r15)
            androidx.compose.ui.geometry.RoundRect r14 = new androidx.compose.ui.geometry.RoundRect
            r13 = 0
            r0 = r14
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13)
            return r14
    }

    private static final androidx.compose.ui.graphics.Path createRoundRectPath(androidx.compose.ui.graphics.Path r2, androidx.compose.ui.geometry.RoundRect r3, float r4, boolean r5) {
            r2.reset()
            r0 = 0
            r1 = 2
            androidx.compose.ui.graphics.Path.addRoundRect$default(r2, r3, r0, r1, r0)
            if (r5 != 0) goto L1e
            androidx.compose.ui.graphics.Path r5 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.geometry.RoundRect r3 = createInsetRoundedRect(r4, r3)
            androidx.compose.ui.graphics.Path.addRoundRect$default(r5, r3, r0, r1, r0)
            androidx.compose.ui.graphics.PathOperation$Companion r3 = androidx.compose.ui.graphics.PathOperation.Companion
            int r3 = r3.m4132getDifferenceb3I0S0c()
            r2.mo3732opN5in7k0(r2, r5, r3)
        L1e:
            return r2
    }

    private static final androidx.compose.ui.draw.DrawResult drawContentWithoutBorder(androidx.compose.ui.draw.CacheDrawScope r1) {
            androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1 r0 = androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.draw.DrawResult r1 = r1.onDrawWithContent(r0)
            return r1
    }

    /* renamed from: drawRectBorder-NsqcLGU  reason: not valid java name */
    private static final androidx.compose.ui.draw.DrawResult m250drawRectBorderNsqcLGU(androidx.compose.ui.draw.CacheDrawScope r16, androidx.compose.ui.graphics.Brush r17, long r18, long r20, boolean r22, float r23) {
            if (r22 == 0) goto La
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r4 = r0
            goto Lc
        La:
            r4 = r18
        Lc:
            if (r22 == 0) goto L14
            long r0 = r16.m3489getSizeNHjbRc()
            r6 = r0
            goto L16
        L14:
            r6 = r20
        L16:
            if (r22 == 0) goto L1b
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            goto L2a
        L1b:
            androidx.compose.ui.graphics.drawscope.Stroke r0 = new androidx.compose.ui.graphics.drawscope.Stroke
            r14 = 30
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r8 = r0
            r9 = r23
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
        L2a:
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
            r8 = r0
            androidx.compose.foundation.BorderKt$drawRectBorder$1 r0 = new androidx.compose.foundation.BorderKt$drawRectBorder$1
            r2 = r0
            r3 = r17
            r2.<init>(r3, r4, r6, r8)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = r16
            androidx.compose.ui.draw.DrawResult r0 = r1.onDrawWithContent(r0)
            return r0
    }

    /* renamed from: shrink-Kibmq7A  reason: not valid java name */
    private static final long m251shrinkKibmq7A(long r2, float r4) {
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            float r0 = r0 - r4
            r1 = 0
            float r0 = java.lang.Math.max(r1, r0)
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            float r2 = r2 - r4
            float r2 = java.lang.Math.max(r1, r2)
            long r2 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r0, r2)
            return r2
    }
}
