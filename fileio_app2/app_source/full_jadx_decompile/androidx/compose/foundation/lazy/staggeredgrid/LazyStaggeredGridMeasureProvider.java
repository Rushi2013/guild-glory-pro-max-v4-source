package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasure.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ%\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016JR\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u0011H&ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J \u0010#\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020$ø\u0001\u0001¢\u0006\u0004\b%\u0010&J2\u0010#\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0011H\u0016ø\u0001\u0001¢\u0006\u0004\b'\u0010(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "isVertical", "", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "measureScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "(ZLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;)V", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "slot", "", "span", "childConstraints-JhjzzOo", "(II)J", "createItem", "index", "lane", "key", "", "contentType", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "constraints", "createItem-pitSLOA", "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "getAndMeasure", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "getAndMeasure-jy6DScQ", "(IJ)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "getAndMeasure--hBUhpc", "(IIIJ)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LazyStaggeredGridMeasureProvider implements androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> {
    public static final int $stable = 8;
    private final boolean isVertical;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider itemProvider;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope measureScope;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots resolvedSlots;

    static {
            return
    }

    public LazyStaggeredGridMeasureProvider(boolean r1, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r2, androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r3, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r4) {
            r0 = this;
            r0.<init>()
            r0.isVertical = r1
            r0.itemProvider = r2
            r0.measureScope = r3
            r0.resolvedSlots = r4
            return
    }

    /* renamed from: childConstraints-JhjzzOo  reason: not valid java name */
    private final long m895childConstraintsJhjzzOo(int r3, int r4) {
            r2 = this;
            r0 = 1
            if (r4 != r0) goto Lc
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r4 = r2.resolvedSlots
            int[] r4 = r4.getSizes()
            r3 = r4[r3]
            goto L29
        Lc:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r1 = r2.resolvedSlots
            int[] r1 = r1.getPositions()
            r1 = r1[r3]
            int r3 = r3 + r4
            int r3 = r3 - r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r4 = r2.resolvedSlots
            int[] r4 = r4.getPositions()
            r4 = r4[r3]
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r0 = r2.resolvedSlots
            int[] r0 = r0.getSizes()
            r3 = r0[r3]
            int r4 = r4 + r3
            int r3 = r4 - r1
        L29:
            boolean r4 = r2.isVertical
            if (r4 == 0) goto L34
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            long r3 = r4.m6264fixedWidthOenEA2s(r3)
            goto L3a
        L34:
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            long r3 = r4.m6263fixedHeightOenEA2s(r3)
        L3a:
            return r3
    }

    /* renamed from: createItem-pitSLOA */
    public abstract androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem mo889createItempitSLOA(int r1, int r2, int r3, java.lang.Object r4, java.lang.Object r5, java.util.List<? extends androidx.compose.ui.layout.Placeable> r6, long r7);

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* renamed from: getAndMeasure--hBUhpc */
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem mo795getAndMeasurehBUhpc(int r1, int r2, int r3, long r4) {
            r0 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r1 = r0.mo795getAndMeasurehBUhpc(r1, r2, r3, r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r1
            return r1
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* renamed from: getAndMeasure--hBUhpc  reason: avoid collision after fix types in other method */
    public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem mo795getAndMeasurehBUhpc(int r11, int r12, int r13, long r14) {
            r10 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r10.itemProvider
            java.lang.Object r5 = r0.getKey(r11)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r10.itemProvider
            java.lang.Object r6 = r0.getContentType(r11)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r0 = r10.measureScope
            java.util.List r7 = r0.mo852measure0kLqBqw(r11, r14)
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r8 = r14
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r11 = r1.mo889createItempitSLOA(r2, r3, r4, r5, r6, r7, r8)
            return r11
    }

    /* renamed from: getAndMeasure-jy6DScQ  reason: not valid java name */
    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem m896getAndMeasurejy6DScQ(int r11, long r12) {
            r10 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r10.itemProvider
            java.lang.Object r5 = r0.getKey(r11)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r10.itemProvider
            java.lang.Object r6 = r0.getContentType(r11)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r0 = r10.resolvedSlots
            int[] r0 = r0.getSizes()
            int r0 = r0.length
            r1 = 32
            long r1 = r12 >> r1
            int r1 = (int) r1
            int r2 = r0 + (-1)
            int r3 = kotlin.ranges.RangesKt.coerceAtMost(r1, r2)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r7
            int r12 = (int) r12
            int r12 = r12 - r1
            int r0 = r0 - r3
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r12, r0)
            long r8 = r10.m895childConstraintsJhjzzOo(r3, r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r12 = r10.measureScope
            java.util.List r7 = r12.mo852measure0kLqBqw(r11, r8)
            r1 = r10
            r2 = r11
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r11 = r1.mo889createItempitSLOA(r2, r3, r4, r5, r6, r7, r8)
            return r11
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap getKeyIndexMap() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider r0 = r1.itemProvider
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r0.getKeyIndexMap()
            return r0
    }
}
