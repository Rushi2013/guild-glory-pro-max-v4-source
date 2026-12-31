package androidx.compose.material3.carousel;
/* compiled from: KeylineSnapPosition.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¨\u0006\n"}, d2 = {"KeylineSnapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageSize", "Landroidx/compose/material3/carousel/CarouselPageSize;", "getSnapPositionOffset", "", "strategy", "Landroidx/compose/material3/carousel/Strategy;", "itemIndex", "itemCount", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeylineSnapPositionKt {
    public static final androidx.compose.foundation.gestures.snapping.SnapPosition KeylineSnapPosition(androidx.compose.material3.carousel.CarouselPageSize r1) {
            androidx.compose.material3.carousel.KeylineSnapPositionKt$KeylineSnapPosition$1 r0 = new androidx.compose.material3.carousel.KeylineSnapPositionKt$KeylineSnapPosition$1
            r0.<init>(r1)
            androidx.compose.foundation.gestures.snapping.SnapPosition r0 = (androidx.compose.foundation.gestures.snapping.SnapPosition) r0
            return r0
    }

    public static final int getSnapPositionOffset(androidx.compose.material3.carousel.Strategy r7, int r8, int r9) {
            boolean r0 = r7.isValid()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.material3.carousel.KeylineList r0 = r7.getDefaultKeylines()
            int r0 = r0.getLastFocalIndex()
            androidx.compose.material3.carousel.KeylineList r2 = r7.getDefaultKeylines()
            int r2 = r2.getFirstFocalIndex()
            int r0 = r0 - r2
            java.util.List r2 = r7.getStartKeylineSteps()
            int r2 = r2.size()
            int r2 = r2 + r0
            java.util.List r3 = r7.getEndKeylineSteps()
            int r3 = r3.size()
            int r3 = r3 + r0
            androidx.compose.material3.carousel.KeylineList r4 = r7.getDefaultKeylines()
            androidx.compose.material3.carousel.Keyline r4 = r4.getFirstFocal()
            float r4 = r4.getUnadjustedOffset()
            float r5 = r7.getItemMainAxisSize()
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r4 = r4 - r5
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            if (r8 >= r2) goto L76
            int r2 = r2 + (-1)
            int r2 = r2 - r8
            int r2 = java.lang.Math.max(r1, r2)
            java.util.List r4 = r7.getStartKeylineSteps()
            int r4 = r4.size()
            int r4 = r4 + (-1)
            int r2 = java.lang.Math.min(r4, r2)
            java.util.List r4 = r7.getStartKeylineSteps()
            java.lang.Object r2 = r4.get(r2)
            androidx.compose.material3.carousel.KeylineList r2 = (androidx.compose.material3.carousel.KeylineList) r2
            androidx.compose.material3.carousel.Keyline r2 = r2.getFirstFocal()
            float r2 = r2.getUnadjustedOffset()
            float r4 = r7.getItemMainAxisSize()
            float r4 = r4 / r6
            float r2 = r2 - r4
            int r4 = kotlin.math.MathKt.roundToInt(r2)
        L76:
            int r0 = r0 + 1
            if (r9 <= r0) goto Lae
            int r0 = r9 - r3
            if (r8 < r0) goto Lae
            int r8 = r8 - r9
            int r8 = r8 + r3
            int r8 = java.lang.Math.max(r1, r8)
            java.util.List r9 = r7.getEndKeylineSteps()
            int r9 = r9.size()
            int r9 = r9 + (-1)
            int r8 = java.lang.Math.min(r9, r8)
            java.util.List r9 = r7.getEndKeylineSteps()
            java.lang.Object r8 = r9.get(r8)
            androidx.compose.material3.carousel.KeylineList r8 = (androidx.compose.material3.carousel.KeylineList) r8
            androidx.compose.material3.carousel.Keyline r8 = r8.getFirstFocal()
            float r8 = r8.getUnadjustedOffset()
            float r7 = r7.getItemMainAxisSize()
            float r7 = r7 / r6
            float r8 = r8 - r7
            int r4 = kotlin.math.MathKt.roundToInt(r8)
        Lae:
            return r4
    }
}
