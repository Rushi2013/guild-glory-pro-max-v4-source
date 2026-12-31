package androidx.compose.ui.geometry;
/* compiled from: MutableRect.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/MutableRect;", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableRectKt {
    public static final androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.geometry.MutableRect r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r4.getLeft()
            float r2 = r4.getTop()
            float r3 = r4.getRight()
            float r4 = r4.getBottom()
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
