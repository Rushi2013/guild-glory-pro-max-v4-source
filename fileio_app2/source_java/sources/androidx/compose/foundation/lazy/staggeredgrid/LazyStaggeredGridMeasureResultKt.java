package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasureResult.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"EmptyArray", "", "EmptyLazyStaggeredGridLayoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "getEmptyLazyStaggeredGridLayoutInfo$annotations", "()V", "getEmptyLazyStaggeredGridLayoutInfo", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "findVisibleItem", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "itemIndex", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridMeasureResultKt {
    private static final int[] EmptyArray = null;
    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult EmptyLazyStaggeredGridLayoutInfo = null;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            r2 = r0
            r3 = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt.EmptyArray = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$EmptyLazyStaggeredGridLayoutInfo$1 r4 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$EmptyLazyStaggeredGridLayoutInfo$1
            r4.<init>()
            java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r14 = r1.m6474getZeroYbymL2g()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots
            r9 = r1
            r1.<init>(r0, r0)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider
            r10 = r0
            androidx.compose.foundation.lazy.layout.MutableIntervalList r1 = new androidx.compose.foundation.lazy.layout.MutableIntervalList
            r1.<init>()
            androidx.compose.foundation.lazy.layout.IntervalList r1 = (androidx.compose.foundation.lazy.layout.IntervalList) r1
            r0.<init>(r1)
            r0 = 2
            r1 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            androidx.compose.ui.unit.Density r11 = androidx.compose.ui.unit.DensityKt.Density$default(r5, r6, r0, r1)
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r21 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult
            r1 = r0
            r5 = r4
            androidx.compose.ui.layout.MeasureResult r5 = (androidx.compose.ui.layout.MeasureResult) r5
            r20 = 0
            r22 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r12 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt.EmptyLazyStaggeredGridLayoutInfo = r0
            return
    }

    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo findVisibleItem(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r9, int r10) {
            java.util.List r0 = r9.getVisibleItemsInfo()
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto Lc
            return r1
        Lc:
            java.util.List r0 = r9.getVisibleItemsInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r0
            int r0 = r0.getIndex()
            java.util.List r2 = r9.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r2
            int r2 = r2.getIndex()
            if (r10 > r2) goto L4b
            if (r0 > r10) goto L4b
            java.util.List r3 = r9.getVisibleItemsInfo()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$findVisibleItem$index$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$findVisibleItem$index$1
            r0.<init>(r10)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            int r10 = kotlin.collections.CollectionsKt.binarySearch$default(r3, r4, r5, r6, r7, r8)
            java.util.List r9 = r9.getVisibleItemsInfo()
            java.lang.Object r9 = kotlin.collections.CollectionsKt.getOrNull(r9, r10)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r9 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r9
            return r9
        L4b:
            return r1
    }

    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult getEmptyLazyStaggeredGridLayoutInfo() {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt.EmptyLazyStaggeredGridLayoutInfo
            return r0
    }

    public static /* synthetic */ void getEmptyLazyStaggeredGridLayoutInfo$annotations() {
            return
    }
}
