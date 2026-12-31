package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutBeyondBoundsState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"calculateLazyLayoutPinnedIndices", "", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "pinnedItemList", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutBeyondBoundsStateKt {
    public static final java.util.List<java.lang.Integer> calculateLazyLayoutPinnedIndices(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r6, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r7, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r8) {
            boolean r0 = r8.hasIntervals()
            if (r0 != 0) goto L11
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L11
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            return r6
        L11:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r8.hasIntervals()
            if (r1 == 0) goto L36
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r2 = r8.getStart()
            int r8 = r8.getEnd()
            int r3 = r6.getItemCount()
            int r3 = r3 + (-1)
            int r8 = java.lang.Math.min(r8, r3)
            r1.<init>(r2, r8)
            goto L3c
        L36:
            kotlin.ranges.IntRange$Companion r8 = kotlin.ranges.IntRange.Companion
            kotlin.ranges.IntRange r1 = r8.getEMPTY()
        L3c:
            java.util.List r7 = (java.util.List) r7
            int r8 = r7.size()
            r2 = 0
        L43:
            if (r2 >= r8) goto L76
            java.lang.Object r3 = r7.get(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r3
            java.lang.Object r4 = r3.getKey()
            int r3 = r3.getIndex()
            int r3 = androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt.findIndexByKey(r6, r4, r3)
            int r4 = r1.getFirst()
            int r5 = r1.getLast()
            if (r3 > r5) goto L64
            if (r4 > r3) goto L64
            goto L73
        L64:
            if (r3 < 0) goto L73
            int r4 = r6.getItemCount()
            if (r3 >= r4) goto L73
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
        L73:
            int r2 = r2 + 1
            goto L43
        L76:
            int r6 = r1.getFirst()
            int r7 = r1.getLast()
            if (r6 > r7) goto L8c
        L80:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r0.add(r8)
            if (r6 == r7) goto L8c
            int r6 = r6 + 1
            goto L80
        L8c:
            return r0
    }
}
