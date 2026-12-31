package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridMeasuredLineProvider.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ%\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0007H&¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0007J\u000e\u0010%\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "", "isVertical", "", "slots", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "gridItemsCount", "", "spaceBetweenLines", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "(ZLandroidx/compose/foundation/lazy/grid/LazyGridSlots;IILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;)V", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "startSlot", "span", "childConstraints-JhjzzOo$foundation_release", "(II)J", "createLine", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "index", "items", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "spans", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "mainAxisSpacing", "(I[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "getAndMeasure", "lineIndex", "spanOf", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LazyGridMeasuredLineProvider {
    public static final int $stable = 8;
    private final int gridItemsCount;
    private final boolean isVertical;
    private final androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider measuredItemProvider;
    private final androidx.compose.foundation.lazy.grid.LazyGridSlots slots;
    private final int spaceBetweenLines;
    private final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider spanLayoutProvider;

    static {
            return
    }

    public LazyGridMeasuredLineProvider(boolean r1, androidx.compose.foundation.lazy.grid.LazyGridSlots r2, int r3, int r4, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider r5, androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider r6) {
            r0 = this;
            r0.<init>()
            r0.isVertical = r1
            r0.slots = r2
            r0.gridItemsCount = r3
            r0.spaceBetweenLines = r4
            r0.measuredItemProvider = r5
            r0.spanLayoutProvider = r6
            return
    }

    /* renamed from: childConstraints-JhjzzOo$foundation_release  reason: not valid java name */
    public final long m826childConstraintsJhjzzOo$foundation_release(int r3, int r4) {
            r2 = this;
            r0 = 1
            if (r4 != r0) goto Lc
            androidx.compose.foundation.lazy.grid.LazyGridSlots r4 = r2.slots
            int[] r4 = r4.getSizes()
            r3 = r4[r3]
            goto L29
        Lc:
            int r4 = r4 + r3
            int r4 = r4 - r0
            androidx.compose.foundation.lazy.grid.LazyGridSlots r0 = r2.slots
            int[] r0 = r0.getPositions()
            r0 = r0[r4]
            androidx.compose.foundation.lazy.grid.LazyGridSlots r1 = r2.slots
            int[] r1 = r1.getSizes()
            r4 = r1[r4]
            int r0 = r0 + r4
            androidx.compose.foundation.lazy.grid.LazyGridSlots r4 = r2.slots
            int[] r4 = r4.getPositions()
            r3 = r4[r3]
            int r3 = r0 - r3
        L29:
            r4 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r4)
            boolean r4 = r2.isVertical
            if (r4 == 0) goto L39
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            long r3 = r4.m6264fixedWidthOenEA2s(r3)
            goto L3f
        L39:
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            long r3 = r4.m6263fixedHeightOenEA2s(r3)
        L3f:
            return r3
    }

    public abstract androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine createLine(int r1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r2, java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r3, int r4);

    public final androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine getAndMeasure(int r15) {
            r14 = this;
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider r0 = r14.spanLayoutProvider
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration r0 = r0.getLineConfiguration(r15)
            java.util.List r1 = r0.getSpans()
            int r1 = r1.size()
            r2 = 0
            if (r1 == 0) goto L1e
            int r3 = r0.getFirstItemIndex()
            int r3 = r3 + r1
            int r4 = r14.gridItemsCount
            if (r3 != r4) goto L1b
            goto L1e
        L1b:
            int r3 = r14.spaceBetweenLines
            goto L1f
        L1e:
            r3 = r2
        L1f:
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r11 = new androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[r1]
            r12 = r2
        L22:
            if (r2 >= r1) goto L50
            java.util.List r4 = r0.getSpans()
            java.lang.Object r4 = r4.get(r2)
            androidx.compose.foundation.lazy.grid.GridItemSpan r4 = (androidx.compose.foundation.lazy.grid.GridItemSpan) r4
            long r4 = r4.m807unboximpl()
            int r13 = androidx.compose.foundation.lazy.grid.GridItemSpan.m804getCurrentLineSpanimpl(r4)
            long r6 = r14.m826childConstraintsJhjzzOo$foundation_release(r12, r13)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider r4 = r14.measuredItemProvider
            int r5 = r0.getFirstItemIndex()
            int r5 = r5 + r2
            r8 = r12
            r9 = r13
            r10 = r3
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r4 = r4.m825getAndMeasurem8Kt_7k(r5, r6, r8, r9, r10)
            int r12 = r12 + r13
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r11[r2] = r4
            int r2 = r2 + 1
            goto L22
        L50:
            java.util.List r0 = r0.getSpans()
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r15 = r14.createLine(r15, r11, r0, r3)
            return r15
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap getKeyIndexMap() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider r0 = r1.measuredItemProvider
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r0.getKeyIndexMap()
            return r0
    }

    public final int spanOf(int r3) {
            r2 = this;
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider r0 = r2.spanLayoutProvider
            int r1 = r0.getSlotsPerLine()
            int r3 = r0.spanOf(r3, r1)
            return r3
    }
}
