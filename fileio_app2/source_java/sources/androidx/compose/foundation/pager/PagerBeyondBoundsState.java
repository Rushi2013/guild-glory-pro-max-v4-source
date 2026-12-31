package androidx.compose.foundation.pager;
/* compiled from: PagerBeyondBoundsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/pager/PagerBeyondBoundsState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/pager/PagerState;", "beyondViewportPageCount", "", "(Landroidx/compose/foundation/pager/PagerState;I)V", "firstPlacedIndex", "getFirstPlacedIndex", "()I", "hasVisibleItems", "", "getHasVisibleItems", "()Z", "itemCount", "getItemCount", "lastPlacedIndex", "getLastPlacedIndex", "remeasure", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerBeyondBoundsState implements androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState {
    public static final int $stable = 0;
    private final int beyondViewportPageCount;
    private final androidx.compose.foundation.pager.PagerState state;

    static {
            return
    }

    public PagerBeyondBoundsState(androidx.compose.foundation.pager.PagerState r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.beyondViewportPageCount = r2
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public int getFirstPlacedIndex() {
            r2 = this;
            androidx.compose.foundation.pager.PagerState r0 = r2.state
            int r0 = r0.getFirstVisiblePage$foundation_release()
            int r1 = r2.beyondViewportPageCount
            int r0 = r0 - r1
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public boolean getHasVisibleItems() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r0.getLayoutInfo()
            java.util.List r0 = r0.getVisiblePagesInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public int getItemCount() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            int r0 = r0.getPageCount()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public int getLastPlacedIndex() {
            r3 = this;
            int r0 = r3.getItemCount()
            int r0 = r0 + (-1)
            androidx.compose.foundation.pager.PagerState r1 = r3.state
            androidx.compose.foundation.pager.PagerLayoutInfo r1 = r1.getLayoutInfo()
            java.util.List r1 = r1.getVisiblePagesInfo()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            androidx.compose.foundation.pager.PageInfo r1 = (androidx.compose.foundation.pager.PageInfo) r1
            int r1 = r1.getIndex()
            int r2 = r3.beyondViewportPageCount
            int r1 = r1 + r2
            int r0 = java.lang.Math.min(r0, r1)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public void remeasure() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            androidx.compose.ui.layout.Remeasurement r0 = r0.getRemeasurement$foundation_release()
            if (r0 == 0) goto Lb
            r0.forceRemeasure()
        Lb:
            return
    }
}
