package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridMeasuredLine.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0019\u001a\u00020\rJ)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003¢\u0006\u0002\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "", "index", "", "items", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "slots", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "spans", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "isVertical", "", "mainAxisSpacing", "(I[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;Landroidx/compose/foundation/lazy/grid/LazyGridSlots;Ljava/util/List;ZI)V", "getIndex", "()I", "getItems", "()[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "mainAxisSize", "getMainAxisSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "isEmpty", "position", "offset", "layoutWidth", "layoutHeight", "(III)[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridMeasuredLine {
    public static final int $stable = 8;
    private final int index;
    private final boolean isVertical;
    private final androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] items;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private final int mainAxisSpacing;
    private final androidx.compose.foundation.lazy.grid.LazyGridSlots slots;
    private final java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> spans;

    static {
            return
    }

    public LazyGridMeasuredLine(int r1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r2, androidx.compose.foundation.lazy.grid.LazyGridSlots r3, java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r4, boolean r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.index = r1
            r0.items = r2
            r0.slots = r3
            r0.spans = r4
            r0.isVertical = r5
            r0.mainAxisSpacing = r6
            int r1 = r2.length
            r3 = 0
            r4 = r3
            r5 = r4
        L13:
            if (r4 >= r1) goto L22
            r6 = r2[r4]
            int r6 = r6.getMainAxisSize()
            int r5 = java.lang.Math.max(r5, r6)
            int r4 = r4 + 1
            goto L13
        L22:
            r0.mainAxisSize = r5
            int r1 = r0.mainAxisSpacing
            int r5 = r5 + r1
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r3)
            r0.mainAxisSizeWithSpacings = r1
            return
    }

    public final int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public final androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] getItems() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r0 = r1.items
            return r0
    }

    public final int getMainAxisSize() {
            r1 = this;
            int r0 = r1.mainAxisSize
            return r0
    }

    public final int getMainAxisSizeWithSpacings() {
            r1 = this;
            int r0 = r1.mainAxisSizeWithSpacings
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r0 = r1.items
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public final androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] position(int r15, int r16, int r17) {
            r14 = this;
            r0 = r14
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r1 = r0.items
            int r2 = r1.length
            r3 = 0
            r4 = r3
            r5 = r4
        L7:
            if (r3 >= r2) goto L44
            r6 = r1[r3]
            int r13 = r4 + 1
            java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r7 = r0.spans
            java.lang.Object r4 = r7.get(r4)
            androidx.compose.foundation.lazy.grid.GridItemSpan r4 = (androidx.compose.foundation.lazy.grid.GridItemSpan) r4
            long r7 = r4.m807unboximpl()
            int r4 = androidx.compose.foundation.lazy.grid.GridItemSpan.m804getCurrentLineSpanimpl(r7)
            androidx.compose.foundation.lazy.grid.LazyGridSlots r7 = r0.slots
            int[] r7 = r7.getPositions()
            r8 = r7[r5]
            boolean r7 = r0.isVertical
            if (r7 == 0) goto L2d
            int r9 = r0.index
            r11 = r9
            goto L2e
        L2d:
            r11 = r5
        L2e:
            if (r7 == 0) goto L32
            r12 = r5
            goto L35
        L32:
            int r7 = r0.index
            r12 = r7
        L35:
            r7 = r15
            r9 = r16
            r10 = r17
            r6.position(r7, r8, r9, r10, r11, r12)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            int r5 = r5 + r4
            int r3 = r3 + 1
            r4 = r13
            goto L7
        L44:
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r1 = r0.items
            return r1
    }
}
