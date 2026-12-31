package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridPrefetchStrategy.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u001c\u0010\u000f\u001a\u00020\f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0014\u0010\u0015\u001a\u00020\f*\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy;", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "nestedPrefetchItemCount", "", "(I)V", "currentLinePrefetchHandles", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "lineToPrefetch", "wasScrollingForward", "", "onNestedPrefetch", "", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "firstVisibleItemIndex", "onScroll", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "delta", "", "layoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "onVisibleItemsUpdated", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultLazyGridPrefetchStrategy implements androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy {
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle> currentLinePrefetchHandles;
    private int lineToPrefetch;
    private final int nestedPrefetchItemCount;
    private boolean wasScrollingForward;

    public DefaultLazyGridPrefetchStrategy() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public DefaultLazyGridPrefetchStrategy(int r3) {
            r2 = this;
            r2.<init>()
            r2.nestedPrefetchItemCount = r3
            r3 = -1
            r2.lineToPrefetch = r3
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r0 = 16
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle[] r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle[r0]
            r1 = 0
            r3.<init>(r0, r1)
            r2.currentLinePrefetchHandles = r3
            return
    }

    public /* synthetic */ DefaultLazyGridPrefetchStrategy(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 2
        L5:
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onNestedPrefetch(androidx.compose.foundation.lazy.layout.NestedPrefetchScope r4, int r5) {
            r3 = this;
            int r0 = r3.nestedPrefetchItemCount
            r1 = 0
        L3:
            if (r1 >= r0) goto Ld
            int r2 = r5 + r1
            r4.schedulePrefetch(r2)
            int r1 = r1 + 1
            goto L3
        Ld:
            return
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onScroll(androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope r9, float r10, androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r11) {
            r8 = this;
            java.util.List r0 = r11.getVisibleItemsInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L123
            r0 = 0
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 >= 0) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 == 0) goto L44
            java.util.List r3 = r11.getVisibleItemsInfo()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.last(r3)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            androidx.compose.foundation.gestures.Orientation r4 = r11.getOrientation()
            androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r5) goto L2f
            int r3 = r3.getRow()
            goto L33
        L2f:
            int r3 = r3.getColumn()
        L33:
            int r3 = r3 + r2
            java.util.List r4 = r11.getVisibleItemsInfo()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r4)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r4 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r4
            int r4 = r4.getIndex()
            int r4 = r4 + r2
            goto L70
        L44:
            java.util.List r3 = r11.getVisibleItemsInfo()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r3)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            androidx.compose.foundation.gestures.Orientation r4 = r11.getOrientation()
            androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r5) goto L5b
            int r3 = r3.getRow()
            goto L5f
        L5b:
            int r3 = r3.getColumn()
        L5f:
            int r3 = r3 + (-1)
            java.util.List r4 = r11.getVisibleItemsInfo()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r4)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r4 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r4
            int r4 = r4.getIndex()
            int r4 = r4 - r2
        L70:
            if (r4 < 0) goto L123
            int r5 = r11.getTotalItemsCount()
            if (r4 >= r5) goto L123
            int r4 = r8.lineToPrefetch
            if (r3 == r4) goto Lad
            boolean r4 = r8.wasScrollingForward
            if (r4 == r0) goto L97
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r4 = r8.currentLinePrefetchHandles
            int r5 = r4.getSize()
            if (r5 <= 0) goto L97
            java.lang.Object[] r4 = r4.getContent()
            r6 = r1
        L8d:
            r7 = r4[r6]
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r7 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r7
            r7.cancel()
            int r6 = r6 + r2
            if (r6 < r5) goto L8d
        L97:
            r8.wasScrollingForward = r0
            r8.lineToPrefetch = r3
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r4 = r8.currentLinePrefetchHandles
            r4.clear()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r4 = r8.currentLinePrefetchHandles
            java.util.List r9 = r9.scheduleLinePrefetch(r3)
            int r3 = r4.getSize()
            r4.addAll(r3, r9)
        Lad:
            if (r0 == 0) goto Lf1
            java.util.List r9 = r11.getVisibleItemsInfo()
            java.lang.Object r9 = kotlin.collections.CollectionsKt.last(r9)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r9 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r9
            androidx.compose.foundation.gestures.Orientation r0 = r11.getOrientation()
            int r0 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(r9, r0)
            int r3 = r11.getMainAxisItemSpacing()
            androidx.compose.foundation.gestures.Orientation r4 = r11.getOrientation()
            int r9 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r9, r4)
            int r9 = r9 + r0
            int r9 = r9 + r3
            int r11 = r11.getViewportEndOffset()
            int r9 = r9 - r11
            float r9 = (float) r9
            float r10 = -r10
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto L123
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r9 = r8.currentLinePrefetchHandles
            int r10 = r9.getSize()
            if (r10 <= 0) goto L123
            java.lang.Object[] r9 = r9.getContent()
        Le6:
            r11 = r9[r1]
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r11 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r11
            r11.markAsUrgent()
            int r1 = r1 + r2
            if (r1 < r10) goto Le6
            goto L123
        Lf1:
            java.util.List r9 = r11.getVisibleItemsInfo()
            java.lang.Object r9 = kotlin.collections.CollectionsKt.first(r9)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r9 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r9
            int r0 = r11.getViewportStartOffset()
            androidx.compose.foundation.gestures.Orientation r11 = r11.getOrientation()
            int r9 = androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(r9, r11)
            int r0 = r0 - r9
            float r9 = (float) r0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto L123
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r9 = r8.currentLinePrefetchHandles
            int r10 = r9.getSize()
            if (r10 <= 0) goto L123
            java.lang.Object[] r9 = r9.getContent()
        L119:
            r11 = r9[r1]
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r11 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r11
            r11.markAsUrgent()
            int r1 = r1 + r2
            if (r1 < r10) goto L119
        L123:
            return
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onVisibleItemsUpdated(androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope r3, androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r4) {
            r2 = this;
            int r3 = r2.lineToPrefetch
            r0 = -1
            if (r3 == r0) goto L73
            java.util.List r3 = r4.getVisibleItemsInfo()
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L73
            boolean r3 = r2.wasScrollingForward
            if (r3 == 0) goto L33
            java.util.List r3 = r4.getVisibleItemsInfo()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.last(r3)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            androidx.compose.foundation.gestures.Orientation r4 = r4.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r1) goto L2c
            int r3 = r3.getRow()
            goto L30
        L2c:
            int r3 = r3.getColumn()
        L30:
            int r3 = r3 + 1
            goto L50
        L33:
            java.util.List r3 = r4.getVisibleItemsInfo()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r3)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            androidx.compose.foundation.gestures.Orientation r4 = r4.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r1) goto L4a
            int r3 = r3.getRow()
            goto L4e
        L4a:
            int r3 = r3.getColumn()
        L4e:
            int r3 = r3 + (-1)
        L50:
            int r4 = r2.lineToPrefetch
            if (r4 == r3) goto L73
            r2.lineToPrefetch = r0
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r3 = r2.currentLinePrefetchHandles
            int r4 = r3.getSize()
            if (r4 <= 0) goto L6e
            java.lang.Object[] r3 = r3.getContent()
            r0 = 0
        L63:
            r1 = r3[r0]
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r1
            r1.cancel()
            int r0 = r0 + 1
            if (r0 < r4) goto L63
        L6e:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r3 = r2.currentLinePrefetchHandles
            r3.clear()
        L73:
            return
    }
}
