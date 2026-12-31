package androidx.compose.foundation.lazy;
/* compiled from: LazyListBeyondBoundsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListBeyondBoundsState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "beyondBoundsItemCount", "", "(Landroidx/compose/foundation/lazy/LazyListState;I)V", "getBeyondBoundsItemCount", "()I", "firstPlacedIndex", "getFirstPlacedIndex", "hasVisibleItems", "", "getHasVisibleItems", "()Z", "itemCount", "getItemCount", "lastPlacedIndex", "getLastPlacedIndex", "getState", "()Landroidx/compose/foundation/lazy/LazyListState;", "remeasure", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListBeyondBoundsState implements androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState {
    public static final int $stable = 0;
    private final int beyondBoundsItemCount;
    private final androidx.compose.foundation.lazy.LazyListState state;

    static {
            return
    }

    public LazyListBeyondBoundsState(androidx.compose.foundation.lazy.LazyListState r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.beyondBoundsItemCount = r2
            return
    }

    public final int getBeyondBoundsItemCount() {
            r1 = this;
            int r0 = r1.beyondBoundsItemCount
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public int getFirstPlacedIndex() {
            r2 = this;
            androidx.compose.foundation.lazy.LazyListState r0 = r2.state
            int r0 = r0.getFirstVisibleItemIndex()
            int r1 = r2.beyondBoundsItemCount
            int r0 = r0 - r1
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public boolean getHasVisibleItems() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListState r0 = r1.state
            androidx.compose.foundation.lazy.LazyListLayoutInfo r0 = r0.getLayoutInfo()
            java.util.List r0 = r0.getVisibleItemsInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public int getItemCount() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListState r0 = r1.state
            androidx.compose.foundation.lazy.LazyListLayoutInfo r0 = r0.getLayoutInfo()
            int r0 = r0.getTotalItemsCount()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public int getLastPlacedIndex() {
            r3 = this;
            int r0 = r3.getItemCount()
            int r0 = r0 + (-1)
            androidx.compose.foundation.lazy.LazyListState r1 = r3.state
            androidx.compose.foundation.lazy.LazyListLayoutInfo r1 = r1.getLayoutInfo()
            java.util.List r1 = r1.getVisibleItemsInfo()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            androidx.compose.foundation.lazy.LazyListItemInfo r1 = (androidx.compose.foundation.lazy.LazyListItemInfo) r1
            int r1 = r1.getIndex()
            int r2 = r3.beyondBoundsItemCount
            int r1 = r1 + r2
            int r0 = java.lang.Math.min(r0, r1)
            return r0
    }

    public final androidx.compose.foundation.lazy.LazyListState getState() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public void remeasure() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListState r0 = r1.state
            androidx.compose.ui.layout.Remeasurement r0 = r0.getRemeasurement$foundation_release()
            if (r0 == 0) goto Lb
            r0.forceRemeasure()
        Lb:
            return
    }
}
