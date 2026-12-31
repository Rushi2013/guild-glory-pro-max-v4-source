package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridCells.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¨\u0006\u0006"}, d2 = {"calculateCellsCrossAxisSizeImpl", "", "gridSize", "", "slotCount", "spacing", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridCellsKt {
    public static final /* synthetic */ int[] access$calculateCellsCrossAxisSizeImpl(int r0, int r1, int r2) {
            int[] r0 = calculateCellsCrossAxisSizeImpl(r0, r1, r2)
            return r0
    }

    private static final int[] calculateCellsCrossAxisSizeImpl(int r4, int r5, int r6) {
            int r0 = r5 + (-1)
            int r6 = r6 * r0
            int r4 = r4 - r6
            int r6 = r4 / r5
            int r4 = r4 % r5
            int[] r0 = new int[r5]
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r5) goto L1c
            if (r6 >= 0) goto L11
            r3 = r1
            goto L17
        L11:
            if (r2 >= r4) goto L15
            r3 = 1
            goto L16
        L15:
            r3 = r1
        L16:
            int r3 = r3 + r6
        L17:
            r0[r2] = r3
            int r2 = r2 + 1
            goto Lb
        L1c:
            return r0
    }
}
