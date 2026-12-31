package androidx.compose.foundation.pager;
/* compiled from: PagerScrollPosition.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003J\u0016\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003J\u0016\u0010&\u001a\u00020 2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0005J\u0018\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0005H\u0002J\u000e\u0010*\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020-R+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Landroidx/compose/foundation/pager/PagerScrollPosition;", "", "currentPage", "", "currentPageOffsetFraction", "", "state", "Landroidx/compose/foundation/pager/PagerState;", "(IFLandroidx/compose/foundation/pager/PagerState;)V", "<set-?>", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "currentPage$delegate", "Landroidx/compose/runtime/MutableIntState;", "getCurrentPageOffsetFraction", "()F", "setCurrentPageOffsetFraction", "(F)V", "currentPageOffsetFraction$delegate", "Landroidx/compose/runtime/MutableFloatState;", "hadFirstNotEmptyLayout", "", "lastKnownCurrentPageKey", "nearestRangeState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "getNearestRangeState", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "applyScrollDelta", "", "delta", "matchPageWithKey", "itemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "index", "requestPositionAndForgetLastKnownKey", "offsetFraction", "update", "page", "updateCurrentPageOffsetFraction", "updateFromMeasureResult", "measureResult", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerScrollPosition {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableIntState currentPage$delegate;
    private final androidx.compose.runtime.MutableFloatState currentPageOffsetFraction$delegate;
    private boolean hadFirstNotEmptyLayout;
    private java.lang.Object lastKnownCurrentPageKey;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState nearestRangeState;
    private final androidx.compose.foundation.pager.PagerState state;

    static {
            return
    }

    public PagerScrollPosition(int r2, float r3, androidx.compose.foundation.pager.PagerState r4) {
            r1 = this;
            r1.<init>()
            r1.state = r4
            androidx.compose.runtime.MutableIntState r4 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r2)
            r1.currentPage$delegate = r4
            androidx.compose.runtime.MutableFloatState r3 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r3)
            r1.currentPageOffsetFraction$delegate = r3
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r3 = new androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState
            r4 = 30
            r0 = 100
            r3.<init>(r2, r4, r0)
            r1.nearestRangeState = r3
            return
    }

    public /* synthetic */ PagerScrollPosition(int r1, float r2, androidx.compose.foundation.pager.PagerState r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r4 = r4 & 2
            if (r4 == 0) goto La
            r2 = 0
        La:
            r0.<init>(r1, r2, r3)
            return
    }

    private final void setCurrentPage(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.currentPage$delegate
            r0.setIntValue(r2)
            return
    }

    private final void setCurrentPageOffsetFraction(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.currentPageOffsetFraction$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void update(int r2, float r3) {
            r1 = this;
            r1.setCurrentPage(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r1.nearestRangeState
            r0.update(r2)
            r1.setCurrentPageOffsetFraction(r3)
            return
    }

    public final void applyScrollDelta(int r2) {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            int r0 = r0.getPageSizeWithSpacing$foundation_release()
            if (r0 != 0) goto La
            r2 = 0
            goto L13
        La:
            float r2 = (float) r2
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            int r0 = r0.getPageSizeWithSpacing$foundation_release()
            float r0 = (float) r0
            float r2 = r2 / r0
        L13:
            float r0 = r1.getCurrentPageOffsetFraction()
            float r0 = r0 + r2
            r1.setCurrentPageOffsetFraction(r0)
            return
    }

    public final int getCurrentPage() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.currentPage$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final float getCurrentPageOffsetFraction() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.currentPageOffsetFraction$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState getNearestRangeState() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r1.nearestRangeState
            return r0
    }

    public final androidx.compose.foundation.pager.PagerState getState() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            return r0
    }

    public final int matchPageWithKey(androidx.compose.foundation.pager.PagerLazyLayoutItemProvider r2, int r3) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r2
            java.lang.Object r0 = r1.lastKnownCurrentPageKey
            int r2 = androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt.findIndexByKey(r2, r0, r3)
            if (r3 == r2) goto L12
            r1.setCurrentPage(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r1.nearestRangeState
            r0.update(r3)
        L12:
            return r2
    }

    public final void requestPositionAndForgetLastKnownKey(int r1, float r2) {
            r0 = this;
            r0.update(r1, r2)
            r1 = 0
            r0.lastKnownCurrentPageKey = r1
            return
    }

    public final void updateCurrentPageOffsetFraction(float r1) {
            r0 = this;
            r0.setCurrentPageOffsetFraction(r1)
            return
    }

    public final void updateFromMeasureResult(androidx.compose.foundation.pager.PagerMeasureResult r2) {
            r1 = this;
            androidx.compose.foundation.pager.MeasuredPage r0 = r2.getCurrentPage()
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.getKey()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1.lastKnownCurrentPageKey = r0
            boolean r0 = r1.hadFirstNotEmptyLayout
            if (r0 != 0) goto L1e
            java.util.List r0 = r2.getVisiblePagesInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L34
        L1e:
            r0 = 1
            r1.hadFirstNotEmptyLayout = r0
            androidx.compose.foundation.pager.MeasuredPage r0 = r2.getCurrentPage()
            if (r0 == 0) goto L2c
            int r0 = r0.getIndex()
            goto L2d
        L2c:
            r0 = 0
        L2d:
            float r2 = r2.getCurrentPageOffsetFraction()
            r1.update(r0, r2)
        L34:
            return
    }
}
