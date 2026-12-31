package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridScrollPosition.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0003J\u0016\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0015\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006#"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", "", "initialIndex", "", "initialScrollOffset", "(II)V", "hadFirstNotEmptyLayout", "", "<set-?>", "index", "getIndex", "()I", "setIndex", "(I)V", "index$delegate", "Landroidx/compose/runtime/MutableIntState;", "lastKnownFirstItemKey", "nearestRangeState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "getNearestRangeState", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "scrollOffset", "getScrollOffset", "setScrollOffset", "scrollOffset$delegate", "requestPositionAndForgetLastKnownKey", "", "update", "updateFromMeasureResult", "measureResult", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "updateScrollOffset", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridScrollPosition {
    public static final int $stable = 8;
    private boolean hadFirstNotEmptyLayout;
    private final androidx.compose.runtime.MutableIntState index$delegate;
    private java.lang.Object lastKnownFirstItemKey;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState nearestRangeState;
    private final androidx.compose.runtime.MutableIntState scrollOffset$delegate;

    static {
            return
    }

    public LazyGridScrollPosition() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public LazyGridScrollPosition(int r3, int r4) {
            r2 = this;
            r2.<init>()
            androidx.compose.runtime.MutableIntState r0 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r3)
            r2.index$delegate = r0
            androidx.compose.runtime.MutableIntState r4 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r4)
            r2.scrollOffset$delegate = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r4 = new androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState
            r0 = 90
            r1 = 200(0xc8, float:2.8E-43)
            r4.<init>(r3, r0, r1)
            r2.nearestRangeState = r4
            return
    }

    public /* synthetic */ LazyGridScrollPosition(int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    private final void setIndex(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.index$delegate
            r0.setIntValue(r2)
            return
    }

    private final void setScrollOffset(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.scrollOffset$delegate
            r0.setIntValue(r2)
            return
    }

    private final void update(int r3, int r4) {
            r2 = this;
            float r0 = (float) r3
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L12
            r2.setIndex(r3)
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r2.nearestRangeState
            r0.update(r3)
            r2.setScrollOffset(r4)
            return
        L12:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Index should be non-negative ("
            r4.<init>(r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final int getIndex() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.index$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState getNearestRangeState() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r1.nearestRangeState
            return r0
    }

    public final int getScrollOffset() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.scrollOffset$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final void requestPositionAndForgetLastKnownKey(int r1, int r2) {
            r0 = this;
            r0.update(r1, r2)
            r1 = 0
            r0.lastKnownFirstItemKey = r1
            return
    }

    public final void updateFromMeasureResult(androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r4) {
            r3 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r0 = r4.getFirstVisibleLine()
            if (r0 == 0) goto L19
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r0 = r0.getItems()
            if (r0 == 0) goto L19
            java.lang.Object r0 = kotlin.collections.ArraysKt.firstOrNull(r0)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r0 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r0
            if (r0 == 0) goto L19
            java.lang.Object r0 = r0.getKey()
            goto L1a
        L19:
            r0 = 0
        L1a:
            r3.lastKnownFirstItemKey = r0
            boolean r0 = r3.hadFirstNotEmptyLayout
            if (r0 != 0) goto L26
            int r0 = r4.getTotalItemsCount()
            if (r0 <= 0) goto L50
        L26:
            r0 = 1
            r3.hadFirstNotEmptyLayout = r0
            int r0 = r4.getFirstVisibleLineScrollOffset()
            float r1 = (float) r0
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L51
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine r4 = r4.getFirstVisibleLine()
            if (r4 == 0) goto L4c
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] r4 = r4.getItems()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = kotlin.collections.ArraysKt.firstOrNull(r4)
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r4 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) r4
            if (r4 == 0) goto L4c
            int r4 = r4.getIndex()
            goto L4d
        L4c:
            r4 = 0
        L4d:
            r3.update(r4, r0)
        L50:
            return
        L51:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "scrollOffset should be non-negative ("
            r4.<init>(r1)
            java.lang.StringBuilder r4 = r4.append(r0)
            r0 = 41
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final void updateScrollOffset(int r3) {
            r2 = this;
            float r0 = (float) r3
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto La
            r2.setScrollOffset(r3)
            return
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "scrollOffset should be non-negative ("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved(androidx.compose.foundation.lazy.grid.LazyGridItemProvider r2, int r3) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r2
            java.lang.Object r0 = r1.lastKnownFirstItemKey
            int r2 = androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt.findIndexByKey(r2, r0, r3)
            if (r3 == r2) goto L12
            r1.setIndex(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r1.nearestRangeState
            r0.update(r3)
        L12:
            return r2
    }
}
