package androidx.compose.foundation.lazy;
/* compiled from: LazyListPrefetchStrategy.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u001c\u0010\u000e\u001a\u00020\u000b*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0014\u001a\u00020\u000b*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/DefaultLazyListPrefetchStrategy;", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "nestedPrefetchItemCount", "", "(I)V", "currentPrefetchHandle", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "indexToPrefetch", "wasScrollingForward", "", "onNestedPrefetch", "", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "firstVisibleItemIndex", "onScroll", "Landroidx/compose/foundation/lazy/LazyListPrefetchScope;", "delta", "", "layoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "onVisibleItemsUpdated", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultLazyListPrefetchStrategy implements androidx.compose.foundation.lazy.LazyListPrefetchStrategy {
    private androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;
    private int indexToPrefetch;
    private final int nestedPrefetchItemCount;
    private boolean wasScrollingForward;

    public DefaultLazyListPrefetchStrategy() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public DefaultLazyListPrefetchStrategy(int r1) {
            r0 = this;
            r0.<init>()
            r0.nestedPrefetchItemCount = r1
            r1 = -1
            r0.indexToPrefetch = r1
            return
    }

    public /* synthetic */ DefaultLazyListPrefetchStrategy(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 2
        L5:
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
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

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onScroll(androidx.compose.foundation.lazy.LazyListPrefetchScope r4, float r5, androidx.compose.foundation.lazy.LazyListLayoutInfo r6) {
            r3 = this;
            java.util.List r0 = r6.getVisibleItemsInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La3
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 1
            if (r0 >= 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L27
            java.util.List r2 = r6.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.lazy.LazyListItemInfo r2 = (androidx.compose.foundation.lazy.LazyListItemInfo) r2
            int r2 = r2.getIndex()
            int r2 = r2 + r1
            goto L36
        L27:
            java.util.List r2 = r6.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r2)
            androidx.compose.foundation.lazy.LazyListItemInfo r2 = (androidx.compose.foundation.lazy.LazyListItemInfo) r2
            int r2 = r2.getIndex()
            int r2 = r2 - r1
        L36:
            if (r2 < 0) goto La3
            int r1 = r6.getTotalItemsCount()
            if (r2 >= r1) goto La3
            int r1 = r3.indexToPrefetch
            if (r2 == r1) goto L57
            boolean r1 = r3.wasScrollingForward
            if (r1 == r0) goto L4d
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r1 = r3.currentPrefetchHandle
            if (r1 == 0) goto L4d
            r1.cancel()
        L4d:
            r3.wasScrollingForward = r0
            r3.indexToPrefetch = r2
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r4 = r4.schedulePrefetch(r2)
            r3.currentPrefetchHandle = r4
        L57:
            if (r0 == 0) goto L84
            java.util.List r4 = r6.getVisibleItemsInfo()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r4)
            androidx.compose.foundation.lazy.LazyListItemInfo r4 = (androidx.compose.foundation.lazy.LazyListItemInfo) r4
            int r0 = r6.getMainAxisItemSpacing()
            int r1 = r4.getOffset()
            int r4 = r4.getSize()
            int r1 = r1 + r4
            int r1 = r1 + r0
            int r4 = r6.getViewportEndOffset()
            int r1 = r1 - r4
            float r4 = (float) r1
            float r5 = -r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto La3
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r4 = r3.currentPrefetchHandle
            if (r4 == 0) goto La3
            r4.markAsUrgent()
            goto La3
        L84:
            java.util.List r4 = r6.getVisibleItemsInfo()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r4)
            androidx.compose.foundation.lazy.LazyListItemInfo r4 = (androidx.compose.foundation.lazy.LazyListItemInfo) r4
            int r6 = r6.getViewportStartOffset()
            int r4 = r4.getOffset()
            int r6 = r6 - r4
            float r4 = (float) r6
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto La3
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r4 = r3.currentPrefetchHandle
            if (r4 == 0) goto La3
            r4.markAsUrgent()
        La3:
            return
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onVisibleItemsUpdated(androidx.compose.foundation.lazy.LazyListPrefetchScope r2, androidx.compose.foundation.lazy.LazyListLayoutInfo r3) {
            r1 = this;
            int r2 = r1.indexToPrefetch
            r0 = -1
            if (r2 == r0) goto L46
            java.util.List r2 = r3.getVisibleItemsInfo()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L46
            boolean r2 = r1.wasScrollingForward
            if (r2 == 0) goto L26
            java.util.List r2 = r3.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.lazy.LazyListItemInfo r2 = (androidx.compose.foundation.lazy.LazyListItemInfo) r2
            int r2 = r2.getIndex()
            int r2 = r2 + 1
            goto L36
        L26:
            java.util.List r2 = r3.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r2)
            androidx.compose.foundation.lazy.LazyListItemInfo r2 = (androidx.compose.foundation.lazy.LazyListItemInfo) r2
            int r2 = r2.getIndex()
            int r2 = r2 + (-1)
        L36:
            int r3 = r1.indexToPrefetch
            if (r3 == r2) goto L46
            r1.indexToPrefetch = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r2 = r1.currentPrefetchHandle
            if (r2 == 0) goto L43
            r2.cancel()
        L43:
            r2 = 0
            r1.currentPrefetchHandle = r2
        L46:
            return
    }
}
