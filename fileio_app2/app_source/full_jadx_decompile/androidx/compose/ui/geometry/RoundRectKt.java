package androidx.compose.ui.geometry;
/* compiled from: RoundRect.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\u001a \u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a@\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012\u001a8\u0010\u0019\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a6\u0010\u0019\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012\u001a\u001e\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0012\u001a\u001c\u00101\u001a\u00020\u0002*\u00020\u00022\u0006\u00102\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b3\u00104\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b\"\u0015\u0010\f\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000b\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b\"\u0015\u0010\u000f\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u0015\u0010\u0010\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000b\"\u0015\u0010\u0011\u001a\u00020\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u0015\u001a\u00020\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\"\u0015\u0010\u0017\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"boundingRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/RoundRect;", "getBoundingRect", "(Landroidx/compose/ui/geometry/RoundRect;)Landroidx/compose/ui/geometry/Rect;", "center", "Landroidx/compose/ui/geometry/Offset;", "getCenter", "(Landroidx/compose/ui/geometry/RoundRect;)J", "isCircle", "", "(Landroidx/compose/ui/geometry/RoundRect;)Z", "isEllipse", "isEmpty", "isFinite", "isRect", "isSimple", "maxDimension", "", "getMaxDimension", "(Landroidx/compose/ui/geometry/RoundRect;)F", "minDimension", "getMinDimension", "safeInnerRect", "getSafeInnerRect", "RoundRect", "rect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "RoundRect-sniSvfs", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/RoundRect;", "topLeft", "topRight", "bottomRight", "bottomLeft", "RoundRect-ZAM2FJo", "(Landroidx/compose/ui/geometry/Rect;JJJJ)Landroidx/compose/ui/geometry/RoundRect;", "radiusX", "radiusY", "left", "top", "right", "bottom", "RoundRect-gG7oq9Y", "(FFFFJ)Landroidx/compose/ui/geometry/RoundRect;", "lerp", "start", "stop", "fraction", "translate", "offset", "translate-Uv8p0NA", "(Landroidx/compose/ui/geometry/RoundRect;J)Landroidx/compose/ui/geometry/RoundRect;", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RoundRectKt {
    public static final androidx.compose.ui.geometry.RoundRect RoundRect(float r15, float r16, float r17, float r18, float r19, float r20) {
            long r11 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r19, r20)
            androidx.compose.ui.geometry.RoundRect r14 = new androidx.compose.ui.geometry.RoundRect
            r13 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r11
            r7 = r11
            r9 = r11
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13)
            return r14
    }

    public static final androidx.compose.ui.geometry.RoundRect RoundRect(androidx.compose.ui.geometry.Rect r6, float r7, float r8) {
            float r0 = r6.getLeft()
            float r1 = r6.getTop()
            float r2 = r6.getRight()
            float r3 = r6.getBottom()
            r4 = r7
            r5 = r8
            androidx.compose.ui.geometry.RoundRect r6 = RoundRect(r0, r1, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: RoundRect-ZAM2FJo  reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3651RoundRectZAM2FJo(androidx.compose.ui.geometry.Rect r15, long r16, long r18, long r20, long r22) {
            androidx.compose.ui.geometry.RoundRect r14 = new androidx.compose.ui.geometry.RoundRect
            float r1 = r15.getLeft()
            float r2 = r15.getTop()
            float r3 = r15.getRight()
            float r4 = r15.getBottom()
            r13 = 0
            r0 = r14
            r5 = r16
            r7 = r18
            r9 = r20
            r11 = r22
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13)
            return r14
    }

    /* renamed from: RoundRect-ZAM2FJo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.geometry.RoundRect m3652RoundRectZAM2FJo$default(androidx.compose.ui.geometry.Rect r8, long r9, long r11, long r13, long r15, int r17, java.lang.Object r18) {
            r0 = r17 & 2
            if (r0 == 0) goto Lb
            androidx.compose.ui.geometry.CornerRadius$Companion r0 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r0 = r0.m3584getZerokKHJgLs()
            goto Lc
        Lb:
            r0 = r9
        Lc:
            r2 = r17 & 4
            if (r2 == 0) goto L17
            androidx.compose.ui.geometry.CornerRadius$Companion r2 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r2 = r2.m3584getZerokKHJgLs()
            goto L18
        L17:
            r2 = r11
        L18:
            r4 = r17 & 8
            if (r4 == 0) goto L23
            androidx.compose.ui.geometry.CornerRadius$Companion r4 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r4 = r4.m3584getZerokKHJgLs()
            goto L24
        L23:
            r4 = r13
        L24:
            r6 = r17 & 16
            if (r6 == 0) goto L2f
            androidx.compose.ui.geometry.CornerRadius$Companion r6 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r6 = r6.m3584getZerokKHJgLs()
            goto L30
        L2f:
            r6 = r15
        L30:
            r9 = r0
            r11 = r2
            r13 = r4
            r15 = r6
            androidx.compose.ui.geometry.RoundRect r0 = m3651RoundRectZAM2FJo(r8, r9, r11, r13, r15)
            return r0
    }

    /* renamed from: RoundRect-gG7oq9Y  reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3653RoundRectgG7oq9Y(float r6, float r7, float r8, float r9, long r10) {
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r10)
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            androidx.compose.ui.geometry.RoundRect r6 = RoundRect(r0, r1, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: RoundRect-sniSvfs  reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3654RoundRectsniSvfs(androidx.compose.ui.geometry.Rect r1, long r2) {
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            androidx.compose.ui.geometry.RoundRect r1 = RoundRect(r1, r0, r2)
            return r1
    }

    public static final androidx.compose.ui.geometry.Rect getBoundingRect(androidx.compose.ui.geometry.RoundRect r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r4.getLeft()
            float r2 = r4.getTop()
            float r3 = r4.getRight()
            float r4 = r4.getBottom()
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final long getCenter(androidx.compose.ui.geometry.RoundRect r3) {
            float r0 = r3.getLeft()
            float r1 = r3.getWidth()
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r0 = r0 + r1
            float r1 = r3.getTop()
            float r3 = r3.getHeight()
            float r3 = r3 / r2
            float r1 = r1 + r3
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    public static final float getMaxDimension(androidx.compose.ui.geometry.RoundRect r1) {
            float r0 = r1.getWidth()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r1.getHeight()
            float r1 = java.lang.Math.abs(r1)
            float r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    public static final float getMinDimension(androidx.compose.ui.geometry.RoundRect r1) {
            float r0 = r1.getWidth()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r1.getHeight()
            float r1 = java.lang.Math.abs(r1)
            float r1 = java.lang.Math.min(r0, r1)
            return r1
    }

    public static final androidx.compose.ui.geometry.Rect getSafeInnerRect(androidx.compose.ui.geometry.RoundRect r7) {
            long r0 = r7.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r7.m3649getTopLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            float r0 = java.lang.Math.max(r0, r1)
            long r1 = r7.m3649getTopLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            long r2 = r7.m3650getTopRightCornerRadiuskKHJgLs()
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            float r1 = java.lang.Math.max(r1, r2)
            long r2 = r7.m3650getTopRightCornerRadiuskKHJgLs()
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            long r3 = r7.m3648getBottomRightCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            float r2 = java.lang.Math.max(r2, r3)
            long r3 = r7.m3648getBottomRightCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r3)
            long r4 = r7.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            float r3 = java.lang.Math.max(r3, r4)
            androidx.compose.ui.geometry.Rect r4 = new androidx.compose.ui.geometry.Rect
            float r5 = r7.getLeft()
            r6 = 1050015258(0x3e95f61a, float:0.29289323)
            float r0 = r0 * r6
            float r5 = r5 + r0
            float r0 = r7.getTop()
            float r1 = r1 * r6
            float r0 = r0 + r1
            float r1 = r7.getRight()
            float r2 = r2 * r6
            float r1 = r1 - r2
            float r7 = r7.getBottom()
            float r3 = r3 * r6
            float r7 = r7 - r3
            r4.<init>(r5, r0, r1, r7)
            return r4
    }

    public static final boolean isCircle(androidx.compose.ui.geometry.RoundRect r2) {
            float r0 = r2.getWidth()
            float r1 = r2.getHeight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L14
            boolean r2 = isEllipse(r2)
            if (r2 == 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public static final boolean isEllipse(androidx.compose.ui.geometry.RoundRect r6) {
            long r0 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La2
            long r0 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            long r1 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La2
            long r0 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La2
            long r0 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            long r1 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La2
            long r0 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r6.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La2
            long r0 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            long r1 = r6.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La2
            float r0 = r6.getWidth()
            double r0 = (double) r0
            long r2 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            double r2 = (double) r2
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = r2 * r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto La2
            float r0 = r6.getHeight()
            double r0 = (double) r0
            long r2 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r6 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            double r2 = (double) r6
            double r2 = r2 * r4
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 > 0) goto La2
            r6 = 1
            goto La3
        La2:
            r6 = 0
        La3:
            return r6
    }

    public static final boolean isEmpty(androidx.compose.ui.geometry.RoundRect r2) {
            float r0 = r2.getLeft()
            float r1 = r2.getRight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1b
            float r0 = r2.getTop()
            float r2 = r2.getBottom()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L19
            goto L1b
        L19:
            r2 = 0
            goto L1c
        L1b:
            r2 = 1
        L1c:
            return r2
    }

    public static final boolean isFinite(androidx.compose.ui.geometry.RoundRect r2) {
            float r0 = r2.getLeft()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L42
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L42
            float r0 = r2.getTop()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L42
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L42
            float r0 = r2.getRight()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L42
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L42
            float r2 = r2.getBottom()
            boolean r0 = java.lang.Float.isInfinite(r2)
            if (r0 != 0) goto L42
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L42
            r2 = 1
            goto L43
        L42:
            r2 = 0
        L43:
            return r2
    }

    public static final boolean isRect(androidx.compose.ui.geometry.RoundRect r4) {
            long r0 = r4.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Le
            goto L1a
        Le:
            long r2 = r4.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L67
        L1a:
            long r2 = r4.m3650getTopRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L27
            goto L33
        L27:
            long r2 = r4.m3650getTopRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L67
        L33:
            long r2 = r4.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L40
            goto L4c
        L40:
            long r2 = r4.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L67
        L4c:
            long r2 = r4.m3648getBottomRightCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L59
            goto L65
        L59:
            long r2 = r4.m3648getBottomRightCornerRadiuskKHJgLs()
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L67
        L65:
            r4 = 1
            goto L68
        L67:
            r4 = 0
        L68:
            return r4
    }

    public static final boolean isSimple(androidx.compose.ui.geometry.RoundRect r3) {
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8e
            long r0 = r3.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            long r1 = r3.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L8e
            r3 = 1
            goto L8f
        L8e:
            r3 = 0
        L8f:
            return r3
    }

    public static final androidx.compose.ui.geometry.RoundRect lerp(androidx.compose.ui.geometry.RoundRect r17, androidx.compose.ui.geometry.RoundRect r18, float r19) {
            r0 = r19
            androidx.compose.ui.geometry.RoundRect r14 = new androidx.compose.ui.geometry.RoundRect
            float r1 = r17.getLeft()
            float r2 = r18.getLeft()
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r2, r0)
            float r2 = r17.getTop()
            float r3 = r18.getTop()
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r0)
            float r3 = r17.getRight()
            float r4 = r18.getRight()
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r0)
            float r4 = r17.getBottom()
            float r5 = r18.getBottom()
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r4, r5, r0)
            long r5 = r17.m3649getTopLeftCornerRadiuskKHJgLs()
            long r7 = r18.m3649getTopLeftCornerRadiuskKHJgLs()
            long r5 = androidx.compose.ui.geometry.CornerRadiusKt.m3585lerp3Ry4LBc(r5, r7, r0)
            long r7 = r17.m3650getTopRightCornerRadiuskKHJgLs()
            long r9 = r18.m3650getTopRightCornerRadiuskKHJgLs()
            long r7 = androidx.compose.ui.geometry.CornerRadiusKt.m3585lerp3Ry4LBc(r7, r9, r0)
            long r9 = r17.m3648getBottomRightCornerRadiuskKHJgLs()
            long r11 = r18.m3648getBottomRightCornerRadiuskKHJgLs()
            long r9 = androidx.compose.ui.geometry.CornerRadiusKt.m3585lerp3Ry4LBc(r9, r11, r0)
            long r11 = r17.m3647getBottomLeftCornerRadiuskKHJgLs()
            r15 = r9
            long r9 = r18.m3647getBottomLeftCornerRadiuskKHJgLs()
            long r11 = androidx.compose.ui.geometry.CornerRadiusKt.m3585lerp3Ry4LBc(r11, r9, r0)
            r13 = 0
            r0 = r14
            r9 = r15
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13)
            return r14
    }

    /* renamed from: translate-Uv8p0NA  reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3655translateUv8p0NA(androidx.compose.ui.geometry.RoundRect r15, long r16) {
            androidx.compose.ui.geometry.RoundRect r14 = new androidx.compose.ui.geometry.RoundRect
            float r0 = r15.getLeft()
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            float r1 = r1 + r0
            float r0 = r15.getTop()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r16)
            float r2 = r2 + r0
            float r0 = r15.getRight()
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r16)
            float r3 = r3 + r0
            float r0 = r15.getBottom()
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r16)
            float r4 = r4 + r0
            long r5 = r15.m3649getTopLeftCornerRadiuskKHJgLs()
            long r7 = r15.m3650getTopRightCornerRadiuskKHJgLs()
            long r9 = r15.m3648getBottomRightCornerRadiuskKHJgLs()
            long r11 = r15.m3647getBottomLeftCornerRadiuskKHJgLs()
            r13 = 0
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13)
            return r14
    }
}
