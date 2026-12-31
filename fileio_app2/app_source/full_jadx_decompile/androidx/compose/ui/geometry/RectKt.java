package androidx.compose.ui.geometry;
/* compiled from: Rect.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a \u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\rH\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Rect", "Landroidx/compose/ui/geometry/Rect;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "bottomRight", "Rect-0a9Yr6o", "(JJ)Landroidx/compose/ui/geometry/Rect;", "offset", "size", "Landroidx/compose/ui/geometry/Size;", "Rect-tz77jQw", "center", "radius", "", "Rect-3MmeM6k", "(JF)Landroidx/compose/ui/geometry/Rect;", "lerp", "start", "stop", "fraction", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RectKt {
    /* renamed from: Rect-0a9Yr6o  reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3637Rect0a9Yr6o(long r2, long r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: Rect-3MmeM6k  reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3638Rect3MmeM6k(long r4, float r6) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r1 = r1 - r6
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r2 = r2 - r6
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r3 = r3 + r6
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: Rect-tz77jQw  reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3639Recttz77jQw(long r5, long r7) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r4 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r7)
            float r3 = r3 + r4
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r7)
            float r5 = r5 + r6
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public static final androidx.compose.ui.geometry.Rect lerp(androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.geometry.Rect r6, float r7) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r5.getLeft()
            float r2 = r6.getLeft()
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r2, r7)
            float r2 = r5.getTop()
            float r3 = r6.getTop()
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r7)
            float r3 = r5.getRight()
            float r4 = r6.getRight()
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r7)
            float r5 = r5.getBottom()
            float r6 = r6.getBottom()
            float r5 = androidx.compose.ui.util.MathHelpersKt.lerp(r5, r6, r7)
            r0.<init>(r1, r2, r3, r5)
            return r0
    }
}
