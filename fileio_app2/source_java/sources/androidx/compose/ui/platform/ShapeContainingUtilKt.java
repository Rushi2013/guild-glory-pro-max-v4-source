package androidx.compose.ui.platform;
/* compiled from: ShapeContainingUtil.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000\u001a4\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002\u001a \u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a4\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002\u001a:\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\u0001*\u00020\u001bH\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"isInOutline", "", "outline", "Landroidx/compose/ui/graphics/Outline;", "x", "", "y", "tmpTouchPointPath", "Landroidx/compose/ui/graphics/Path;", "tmpOpPath", "isInPath", "path", "isInRectangle", "rect", "Landroidx/compose/ui/geometry/Rect;", "isInRoundedRect", "Landroidx/compose/ui/graphics/Outline$Rounded;", "touchPointPath", "opPath", "isWithinEllipse", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "centerX", "centerY", "isWithinEllipse-VE1yxkc", "(FFJFF)Z", "cornersFit", "Landroidx/compose/ui/geometry/RoundRect;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShapeContainingUtilKt {
    private static final boolean cornersFit(androidx.compose.ui.geometry.RoundRect r3) {
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            float r0 = r0 + r1
            float r1 = r3.getWidth()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L66
            long r0 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            float r0 = r0 + r1
            float r1 = r3.getWidth()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L66
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            long r1 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            float r0 = r0 + r1
            float r1 = r3.getHeight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L66
            long r0 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            long r1 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            float r0 = r0 + r1
            float r3 = r3.getHeight()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L66
            r3 = 1
            goto L67
        L66:
            r3 = 0
        L67:
            return r3
    }

    public static final boolean isInOutline(androidx.compose.ui.graphics.Outline r1, float r2, float r3, androidx.compose.ui.graphics.Path r4, androidx.compose.ui.graphics.Path r5) {
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r0 == 0) goto Lf
            androidx.compose.ui.graphics.Outline$Rectangle r1 = (androidx.compose.ui.graphics.Outline.Rectangle) r1
            androidx.compose.ui.geometry.Rect r1 = r1.getRect()
            boolean r1 = isInRectangle(r1, r2, r3)
            goto L28
        Lf:
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r0 == 0) goto L1a
            androidx.compose.ui.graphics.Outline$Rounded r1 = (androidx.compose.ui.graphics.Outline.Rounded) r1
            boolean r1 = isInRoundedRect(r1, r2, r3, r4, r5)
            goto L28
        L1a:
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r0 == 0) goto L29
            androidx.compose.ui.graphics.Outline$Generic r1 = (androidx.compose.ui.graphics.Outline.Generic) r1
            androidx.compose.ui.graphics.Path r1 = r1.getPath()
            boolean r1 = isInPath(r1, r2, r3, r4, r5)
        L28:
            return r1
        L29:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
    }

    public static /* synthetic */ boolean isInOutline$default(androidx.compose.ui.graphics.Outline r1, float r2, float r3, androidx.compose.ui.graphics.Path r4, androidx.compose.ui.graphics.Path r5, int r6, java.lang.Object r7) {
            r7 = r6 & 8
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 16
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            boolean r1 = isInOutline(r1, r2, r3, r4, r5)
            return r1
    }

    private static final boolean isInPath(androidx.compose.ui.graphics.Path r4, float r5, float r6, androidx.compose.ui.graphics.Path r7, androidx.compose.ui.graphics.Path r8) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r1 = 1000593162(0x3ba3d70a, float:0.005)
            float r2 = r5 - r1
            float r3 = r6 - r1
            float r5 = r5 + r1
            float r6 = r6 + r1
            r0.<init>(r2, r3, r5, r6)
            if (r7 != 0) goto L14
            androidx.compose.ui.graphics.Path r7 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L14:
            r5 = 2
            r6 = 0
            androidx.compose.ui.graphics.Path.addRect$default(r7, r0, r6, r5, r6)
            if (r8 != 0) goto L1f
            androidx.compose.ui.graphics.Path r8 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L1f:
            androidx.compose.ui.graphics.PathOperation$Companion r5 = androidx.compose.ui.graphics.PathOperation.Companion
            int r5 = r5.m4133getIntersectb3I0S0c()
            r8.mo3732opN5in7k0(r4, r7, r5)
            boolean r4 = r8.isEmpty()
            r8.reset()
            r7.reset()
            r4 = r4 ^ 1
            return r4
    }

    private static final boolean isInRectangle(androidx.compose.ui.geometry.Rect r1, float r2, float r3) {
            float r0 = r1.getLeft()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L22
            float r0 = r1.getRight()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L22
            float r2 = r1.getTop()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 > 0) goto L22
            float r1 = r1.getBottom()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L22
            r1 = 1
            goto L23
        L22:
            r1 = 0
        L23:
            return r1
    }

    private static final boolean isInRoundedRect(androidx.compose.ui.graphics.Outline.Rounded r13, float r14, float r15, androidx.compose.ui.graphics.Path r16, androidx.compose.ui.graphics.Path r17) {
            r0 = r14
            r1 = r15
            r2 = r17
            androidx.compose.ui.geometry.RoundRect r3 = r13.getRoundRect()
            float r4 = r3.getLeft()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 < 0) goto L104
            float r4 = r3.getRight()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L104
            float r4 = r3.getTop()
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 < 0) goto L104
            float r4 = r3.getBottom()
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 < 0) goto L2a
            goto L104
        L2a:
            boolean r4 = cornersFit(r3)
            if (r4 != 0) goto L44
            if (r2 != 0) goto L37
            androidx.compose.ui.graphics.Path r4 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            goto L38
        L37:
            r4 = r2
        L38:
            r5 = 2
            r6 = 0
            androidx.compose.ui.graphics.Path.addRoundRect$default(r4, r3, r6, r5, r6)
            r3 = r16
            boolean r0 = isInPath(r4, r14, r15, r3, r2)
            return r0
        L44:
            float r2 = r3.getLeft()
            long r4 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r4 = r4 + r2
            float r2 = r3.getTop()
            long r5 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r5)
            float r5 = r5 + r2
            float r2 = r3.getRight()
            long r6 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            float r6 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r6)
            float r6 = r2 - r6
            float r2 = r3.getTop()
            long r7 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            float r7 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r7)
            float r7 = r7 + r2
            float r2 = r3.getRight()
            long r8 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            float r8 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r8)
            float r8 = r2 - r8
            float r2 = r3.getBottom()
            long r9 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r9)
            float r9 = r2 - r9
            float r2 = r3.getBottom()
            long r10 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r10 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r10)
            float r10 = r2 - r10
            float r2 = r3.getLeft()
            long r11 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r11 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r11)
            float r11 = r11 + r2
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 >= 0) goto Lc3
            int r2 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r2 >= 0) goto Lc3
            long r2 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            r0 = r14
            r1 = r15
            boolean r0 = m5568isWithinEllipseVE1yxkc(r0, r1, r2, r4, r5)
            goto L103
        Lc3:
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 >= 0) goto Ld8
            int r2 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r2 <= 0) goto Ld8
            long r2 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            r0 = r14
            r1 = r15
            r4 = r11
            r5 = r10
            boolean r0 = m5568isWithinEllipseVE1yxkc(r0, r1, r2, r4, r5)
            goto L103
        Ld8:
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 <= 0) goto Led
            int r2 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r2 >= 0) goto Led
            long r2 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            r0 = r14
            r1 = r15
            r4 = r6
            r5 = r7
            boolean r0 = m5568isWithinEllipseVE1yxkc(r0, r1, r2, r4, r5)
            goto L103
        Led:
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r2 <= 0) goto L102
            int r2 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r2 <= 0) goto L102
            long r2 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            r0 = r14
            r1 = r15
            r4 = r8
            r5 = r9
            boolean r0 = m5568isWithinEllipseVE1yxkc(r0, r1, r2, r4, r5)
            goto L103
        L102:
            r0 = 1
        L103:
            return r0
        L104:
            r0 = 0
            return r0
    }

    /* renamed from: isWithinEllipse-VE1yxkc  reason: not valid java name */
    private static final boolean m5568isWithinEllipseVE1yxkc(float r0, float r1, long r2, float r4, float r5) {
            float r0 = r0 - r4
            float r1 = r1 - r5
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            float r0 = r0 * r0
            float r4 = r4 * r4
            float r0 = r0 / r4
            float r1 = r1 * r1
            float r2 = r2 * r2
            float r1 = r1 / r2
            float r0 = r0 + r1
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            return r0
    }
}
