package androidx.compose.ui.unit;
/* compiled from: IntRect.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a \u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\f\u0010\u0015\u001a\u00020\u0001*\u00020\u0016H\u0007\u001a\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0001H\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"IntRect", "Landroidx/compose/ui/unit/IntRect;", "topLeft", "Landroidx/compose/ui/unit/IntOffset;", "bottomRight", "IntRect-E1MhUcY", "(JJ)Landroidx/compose/ui/unit/IntRect;", "offset", "size", "Landroidx/compose/ui/unit/IntSize;", "IntRect-VbeCjmY", "center", "radius", "", "IntRect-ar5cAso", "(JI)Landroidx/compose/ui/unit/IntRect;", "lerp", "start", "stop", "fraction", "", "roundToIntRect", "Landroidx/compose/ui/geometry/Rect;", "toRect", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntRectKt {
    /* renamed from: IntRect-E1MhUcY  reason: not valid java name */
    public static final androidx.compose.ui.unit.IntRect m6458IntRectE1MhUcY(long r2, long r4) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: IntRect-VbeCjmY  reason: not valid java name */
    public static final androidx.compose.ui.unit.IntRect m6459IntRectVbeCjmY(long r5, long r7) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r7)
            int r3 = r3 + r4
            int r5 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r7)
            int r5 = r5 + r6
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    /* renamed from: IntRect-ar5cAso  reason: not valid java name */
    public static final androidx.compose.ui.unit.IntRect m6460IntRectar5cAso(long r4, int r6) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            int r1 = r1 - r6
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            int r2 = r2 - r6
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            int r3 = r3 + r6
            int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            int r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.unit.IntRect lerp(androidx.compose.ui.unit.IntRect r5, androidx.compose.ui.unit.IntRect r6, float r7) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r5.getLeft()
            int r2 = r6.getLeft()
            int r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r2, r7)
            int r2 = r5.getTop()
            int r3 = r6.getTop()
            int r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r7)
            int r3 = r5.getRight()
            int r4 = r6.getRight()
            int r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r7)
            int r5 = r5.getBottom()
            int r6 = r6.getBottom()
            int r5 = androidx.compose.ui.util.MathHelpersKt.lerp(r5, r6, r7)
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public static final androidx.compose.ui.unit.IntRect roundToIntRect(androidx.compose.ui.geometry.Rect r4) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            float r1 = r4.getLeft()
            int r1 = java.lang.Math.round(r1)
            float r2 = r4.getTop()
            int r2 = java.lang.Math.round(r2)
            float r3 = r4.getRight()
            int r3 = java.lang.Math.round(r3)
            float r4 = r4.getBottom()
            int r4 = java.lang.Math.round(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.IntRect r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            int r1 = r4.getLeft()
            float r1 = (float) r1
            int r2 = r4.getTop()
            float r2 = (float) r2
            int r3 = r4.getRight()
            float r3 = (float) r3
            int r4 = r4.getBottom()
            float r4 = (float) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
