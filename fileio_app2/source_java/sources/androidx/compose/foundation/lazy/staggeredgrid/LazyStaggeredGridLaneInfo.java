package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridLaneInfo.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0004J\u0016\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u0016\u0010\u0015\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u000fJ\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u0006\u0010\u001e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "", "()V", "anchor", "", "lanes", "", "spannedItems", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$SpannedItem;", "assignedToLane", "", "itemIndex", "targetLane", "ensureCapacity", "", "capacity", "newOffset", "ensureValidIndex", "requestedIndex", "findNextItemIndex", "findPreviousItemIndex", "getGaps", "getLane", "lowerBound", "reset", "setGaps", "gaps", "setLane", "lane", "upperBound", "Companion", "SpannedItem", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridLaneInfo {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.Companion Companion = null;
    public static final int FullSpan = -2;
    private static final int MaxCapacity = 131072;
    public static final int Unset = -1;
    private int anchor;
    private int[] lanes;
    private final kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.SpannedItem> spannedItems;

    /* compiled from: LazyStaggeredGridLaneInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$Companion;", "", "()V", "FullSpan", "", "MaxCapacity", "Unset", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: LazyStaggeredGridLaneInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$SpannedItem;", "", "index", "", "gaps", "", "(I[I)V", "getGaps", "()[I", "setGaps", "([I)V", "getIndex", "()I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SpannedItem {
        private int[] gaps;
        private final int index;

        public SpannedItem(int r1, int[] r2) {
                r0 = this;
                r0.<init>()
                r0.index = r1
                r0.gaps = r2
                return
        }

        public final int[] getGaps() {
                r1 = this;
                int[] r0 = r1.gaps
                return r0
        }

        public final int getIndex() {
                r1 = this;
                int r0 = r1.index
                return r0
        }

        public final void setGaps(int[] r1) {
                r0 = this;
                r0.gaps = r1
                return
        }
    }

    static {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$Companion r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.Companion = r0
            r0 = 8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.$stable = r0
            return
    }

    public LazyStaggeredGridLaneInfo() {
            r1 = this;
            r1.<init>()
            r0 = 16
            int[] r0 = new int[r0]
            r1.lanes = r0
            kotlin.collections.ArrayDeque r0 = new kotlin.collections.ArrayDeque
            r0.<init>()
            r1.spannedItems = r0
            return
    }

    private final void ensureCapacity(int r9, int r10) {
            r8 = this;
            r0 = 131072(0x20000, float:1.83671E-40)
            if (r9 > r0) goto L20
            int[] r0 = r8.lanes
            int r1 = r0.length
            if (r1 >= r9) goto L1f
            int r0 = r0.length
        La:
            if (r0 >= r9) goto Lf
            int r0 = r0 * 2
            goto La
        Lf:
            int[] r1 = r8.lanes
            int[] r2 = new int[r0]
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r10
            int[] r9 = kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            r8.lanes = r9
        L1f:
            return
        L20:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Requested item capacity "
            r10.<init>(r0)
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.String r10 = " is larger than max supported: 131072!"
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    static /* synthetic */ void ensureCapacity$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0, int r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.ensureCapacity(r1, r2)
            return
    }

    public final boolean assignedToLane(int r1, int r2) {
            r0 = this;
            int r1 = r0.getLane(r1)
            if (r1 == r2) goto Lf
            r2 = -1
            if (r1 == r2) goto Lf
            r2 = -2
            if (r1 != r2) goto Ld
            goto Lf
        Ld:
            r1 = 0
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final void ensureValidIndex(int r6) {
            r5 = this;
            int r0 = r5.anchor
            int r1 = r6 - r0
            r2 = 2
            r3 = 131072(0x20000, float:1.83671E-40)
            r4 = 0
            if (r1 < 0) goto L13
            if (r1 >= r3) goto L13
            int r1 = r1 + 1
            r6 = 0
            ensureCapacity$default(r5, r1, r4, r2, r6)
            goto L5a
        L13:
            int[] r1 = r5.lanes
            int r1 = r1.length
            int r1 = r1 / r2
            int r6 = r6 - r1
            int r6 = java.lang.Math.max(r6, r4)
            r5.anchor = r6
            int r6 = r6 - r0
            if (r6 < 0) goto L39
            int[] r0 = r5.lanes
            int r1 = r0.length
            if (r6 >= r1) goto L2a
            int r1 = r0.length
            kotlin.collections.ArraysKt.copyInto(r0, r0, r4, r6, r1)
        L2a:
            int[] r0 = r5.lanes
            int r1 = r0.length
            int r1 = r1 - r6
            int r6 = java.lang.Math.max(r4, r1)
            int[] r1 = r5.lanes
            int r1 = r1.length
            kotlin.collections.ArraysKt.fill(r0, r4, r6, r1)
            goto L5a
        L39:
            int r6 = -r6
            int[] r0 = r5.lanes
            int r1 = r0.length
            int r1 = r1 + r6
            if (r1 >= r3) goto L48
            int r0 = r0.length
            int r0 = r0 + r6
            int r0 = r0 + 1
            r5.ensureCapacity(r0, r6)
            goto L5a
        L48:
            int r1 = r0.length
            if (r6 >= r1) goto L50
            int r1 = r0.length
            int r1 = r1 - r6
            kotlin.collections.ArraysKt.copyInto(r0, r0, r6, r4, r1)
        L50:
            int[] r0 = r5.lanes
            int r1 = r0.length
            int r6 = java.lang.Math.min(r1, r6)
            kotlin.collections.ArraysKt.fill(r0, r4, r4, r6)
        L5a:
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r6 = r5.spannedItems
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L7c
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r6 = r5.spannedItems
            java.lang.Object r6 = r6.first()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem r6 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.SpannedItem) r6
            int r6 = r6.getIndex()
            int r0 = r5.lowerBound()
            if (r6 >= r0) goto L7c
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r6 = r5.spannedItems
            r6.removeFirst()
            goto L5a
        L7c:
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r6 = r5.spannedItems
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L9e
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r6 = r5.spannedItems
            java.lang.Object r6 = r6.last()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem r6 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.SpannedItem) r6
            int r6 = r6.getIndex()
            int r0 = r5.upperBound()
            if (r6 <= r0) goto L9e
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r6 = r5.spannedItems
            r6.removeLast()
            goto L7c
        L9e:
            return
    }

    public final int findNextItemIndex(int r3, int r4) {
            r2 = this;
            int r3 = r3 + 1
            int r0 = r2.upperBound()
        L6:
            if (r3 >= r0) goto L12
            boolean r1 = r2.assignedToLane(r3, r4)
            if (r1 == 0) goto Lf
            return r3
        Lf:
            int r3 = r3 + 1
            goto L6
        L12:
            int r3 = r2.upperBound()
            return r3
    }

    public final int findPreviousItemIndex(int r2, int r3) {
            r1 = this;
            int r2 = r2 + (-1)
        L2:
            r0 = -1
            if (r0 >= r2) goto Lf
            boolean r0 = r1.assignedToLane(r2, r3)
            if (r0 == 0) goto Lc
            return r2
        Lc:
            int r2 = r2 + (-1)
            goto L2
        Lf:
            return r0
    }

    public final int[] getGaps(int r4) {
            r3 = this;
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r0 = r3.spannedItems
            java.util.List r0 = (java.util.List) r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            int r1 = r0.size()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$1 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$1
            r2.<init>(r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4 = 0
            int r4 = kotlin.collections.CollectionsKt.binarySearch(r0, r4, r1, r2)
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r0 = r3.spannedItems
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem r4 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.SpannedItem) r4
            if (r4 == 0) goto L2b
            int[] r4 = r4.getGaps()
            goto L2c
        L2b:
            r4 = 0
        L2c:
            return r4
    }

    public final int getLane(int r3) {
            r2 = this;
            int r0 = r2.lowerBound()
            if (r3 < r0) goto L17
            int r0 = r2.upperBound()
            if (r3 < r0) goto Ld
            goto L17
        Ld:
            int[] r0 = r2.lanes
            int r1 = r2.anchor
            int r3 = r3 - r1
            r3 = r0[r3]
            int r3 = r3 + (-1)
            return r3
        L17:
            r3 = -1
            return r3
    }

    public final int lowerBound() {
            r1 = this;
            int r0 = r1.anchor
            return r0
    }

    public final void reset() {
            r6 = this;
            int[] r0 = r6.lanes
            r4 = 6
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            kotlin.collections.ArraysKt.fill$default(r0, r1, r2, r3, r4, r5)
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r0 = r6.spannedItems
            r0.clear()
            return
    }

    public final void setGaps(int r5, int[] r6) {
            r4 = this;
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r0 = r4.spannedItems
            java.util.List r0 = (java.util.List) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            int r2 = r0.size()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$setGaps$$inlined$binarySearchBy$default$1 r3 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$setGaps$$inlined$binarySearchBy$default$1
            r3.<init>(r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r1 = 0
            int r0 = kotlin.collections.CollectionsKt.binarySearch(r0, r1, r2, r3)
            if (r0 >= 0) goto L2d
            if (r6 != 0) goto L1f
            return
        L1f:
            int r0 = r0 + 1
            int r0 = -r0
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r1 = r4.spannedItems
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem
            r2.<init>(r5, r6)
            r1.add(r0, r2)
            goto L40
        L2d:
            if (r6 != 0) goto L35
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r5 = r4.spannedItems
            r5.remove(r0)
            goto L40
        L35:
            kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem> r5 = r4.spannedItems
            java.lang.Object r5 = r5.get(r0)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$SpannedItem r5 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.SpannedItem) r5
            r5.setGaps(r6)
        L40:
            return
    }

    public final void setLane(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto Lf
            r2.ensureValidIndex(r3)
            int[] r0 = r2.lanes
            int r1 = r2.anchor
            int r3 = r3 - r1
            int r4 = r4 + 1
            r0[r3] = r4
            return
        Lf:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Negative lanes are not supported"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final int upperBound() {
            r2 = this;
            int r0 = r2.anchor
            int[] r1 = r2.lanes
            int r1 = r1.length
            int r0 = r0 + r1
            return r0
    }
}
