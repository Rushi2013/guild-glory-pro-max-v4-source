package androidx.compose.foundation.text.selection;
/* compiled from: TextSelectionDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\t\u001a$\u0010\n\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¨\u0006\f"}, d2 = {"getSelectionHandleCoordinates", "Landroidx/compose/ui/geometry/Offset;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "offset", "", "isStart", "", "areHandlesCrossed", "(Landroidx/compose/ui/text/TextLayoutResult;IZZ)J", "getHorizontalPosition", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextSelectionDelegateKt {
    public static final float getHorizontalPosition(androidx.compose.ui.text.TextLayoutResult r1, int r2, boolean r3, boolean r4) {
            r0 = 0
            if (r3 == 0) goto L5
            if (r4 == 0) goto L9
        L5:
            if (r3 != 0) goto Lb
            if (r4 == 0) goto Lb
        L9:
            r3 = r2
            goto L11
        Lb:
            int r3 = r2 + (-1)
            int r3 = java.lang.Math.max(r3, r0)
        L11:
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r1.getBidiRunDirection(r3)
            androidx.compose.ui.text.style.ResolvedTextDirection r4 = r1.getParagraphDirection(r2)
            if (r3 != r4) goto L1c
            r0 = 1
        L1c:
            float r1 = r1.getHorizontalPosition(r2, r0)
            return r1
    }

    public static final long getSelectionHandleCoordinates(androidx.compose.ui.text.TextLayoutResult r2, int r3, boolean r4, boolean r5) {
            int r0 = r2.getLineForOffset(r3)
            int r1 = r2.getLineCount()
            if (r0 < r1) goto L11
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3614getUnspecifiedF1C5BW0()
            return r2
        L11:
            float r3 = getHorizontalPosition(r2, r3, r4, r5)
            long r4 = r2.m5757getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            float r4 = (float) r4
            r5 = 0
            float r3 = kotlin.ranges.RangesKt.coerceIn(r3, r5, r4)
            float r4 = r2.getLineBottom(r0)
            long r0 = r2.m5757getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            float r2 = (float) r2
            float r2 = kotlin.ranges.RangesKt.coerceIn(r4, r5, r2)
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r2)
            return r2
    }
}
