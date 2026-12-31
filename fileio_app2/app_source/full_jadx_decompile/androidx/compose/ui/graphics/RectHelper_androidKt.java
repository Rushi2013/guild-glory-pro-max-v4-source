package androidx.compose.ui.graphics;
/* compiled from: RectHelper.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0003*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0002*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0002*\u00020\u0005¨\u0006\b"}, d2 = {"toAndroidRect", "Landroid/graphics/Rect;", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/IntRect;", "toAndroidRectF", "Landroid/graphics/RectF;", "toComposeIntRect", "toComposeRect", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RectHelper_androidKt {
    @kotlin.Deprecated(message = "Converting Rect to android.graphics.Rect is lossy, and requires rounding. The behavior of toAndroidRect() truncates to an integral Rect, but you should choose the method of rounding most suitable for your use case.", replaceWith = @kotlin.ReplaceWith(expression = "android.graphics.Rect(left.toInt(), top.toInt(), right.toInt(), bottom.toInt())", imports = {}))
    public static final android.graphics.Rect toAndroidRect(androidx.compose.ui.geometry.Rect r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r4.getLeft()
            int r1 = (int) r1
            float r2 = r4.getTop()
            int r2 = (int) r2
            float r3 = r4.getRight()
            int r3 = (int) r3
            float r4 = r4.getBottom()
            int r4 = (int) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final android.graphics.Rect toAndroidRect(androidx.compose.ui.unit.IntRect r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r4.getLeft()
            int r2 = r4.getTop()
            int r3 = r4.getRight()
            int r4 = r4.getBottom()
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final android.graphics.RectF toAndroidRectF(androidx.compose.ui.geometry.Rect r4) {
            android.graphics.RectF r0 = new android.graphics.RectF
            float r1 = r4.getLeft()
            float r2 = r4.getTop()
            float r3 = r4.getRight()
            float r4 = r4.getBottom()
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.unit.IntRect toComposeIntRect(android.graphics.Rect r4) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r4.left
            int r2 = r4.top
            int r3 = r4.right
            int r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.geometry.Rect toComposeRect(android.graphics.Rect r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            int r1 = r4.left
            float r1 = (float) r1
            int r2 = r4.top
            float r2 = (float) r2
            int r3 = r4.right
            float r3 = (float) r3
            int r4 = r4.bottom
            float r4 = (float) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.geometry.Rect toComposeRect(android.graphics.RectF r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r4.left
            float r2 = r4.top
            float r3 = r4.right
            float r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
