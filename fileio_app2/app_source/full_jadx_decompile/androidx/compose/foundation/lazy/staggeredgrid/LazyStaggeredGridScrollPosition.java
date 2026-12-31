package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridScrollPosition.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00126\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\fJ\u0010\u0010%\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0018\u0010&\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002J\u0016\u0010(\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007J\u0018\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002J\u000e\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020)2\u0006\u0010#\u001a\u00020\u0003J\u0018\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u0010\u0017\u001a\u00020\u0003H\u0007R>\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR+\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001e\u0010#\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019¨\u00062"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "", "initialIndices", "", "initialOffsets", "fillIndices", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "targetIndex", "laneCount", "([I[ILkotlin/jvm/functions/Function2;)V", "hadFirstNotEmptyLayout", "", "<set-?>", "index", "getIndex", "()I", "setIndex", "(I)V", "index$delegate", "Landroidx/compose/runtime/MutableIntState;", "indices", "getIndices", "()[I", "lastKnownFirstItemKey", "nearestRangeState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "getNearestRangeState", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "scrollOffset", "getScrollOffset", "setScrollOffset", "scrollOffset$delegate", "scrollOffsets", "getScrollOffsets", "calculateFirstVisibleIndex", "calculateFirstVisibleScrollOffset", "offsets", "requestPositionAndForgetLastKnownKey", "", "update", "updateFromMeasureResult", "measureResult", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "updateScrollOffset", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridScrollPosition {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, int[]> fillIndices;
    private boolean hadFirstNotEmptyLayout;
    private final androidx.compose.runtime.MutableIntState index$delegate;
    private int[] indices;
    private java.lang.Object lastKnownFirstItemKey;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState nearestRangeState;
    private final androidx.compose.runtime.MutableIntState scrollOffset$delegate;
    private int[] scrollOffsets;

    static {
            return
    }

    public LazyStaggeredGridScrollPosition(int[] r2, int[] r3, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, int[]> r4) {
            r1 = this;
            r1.<init>()
            r1.fillIndices = r4
            r1.indices = r2
            int r4 = r1.calculateFirstVisibleIndex(r2)
            androidx.compose.runtime.MutableIntState r4 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r4)
            r1.index$delegate = r4
            r1.scrollOffsets = r3
            int r3 = r1.calculateFirstVisibleScrollOffset(r2, r3)
            androidx.compose.runtime.MutableIntState r3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r3)
            r1.scrollOffset$delegate = r3
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r3 = new androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState
            java.lang.Integer r2 = kotlin.collections.ArraysKt.minOrNull(r2)
            if (r2 == 0) goto L2a
            int r2 = r2.intValue()
            goto L2b
        L2a:
            r2 = 0
        L2b:
            r4 = 90
            r0 = 200(0xc8, float:2.8E-43)
            r3.<init>(r2, r4, r0)
            r1.nearestRangeState = r3
            return
    }

    private final int calculateFirstVisibleIndex(int[] r7) {
            r6 = this;
            int r0 = r7.length
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            r4 = r1
            r3 = r2
        L7:
            if (r3 >= r0) goto L14
            r5 = r7[r3]
            if (r5 > 0) goto Le
            return r2
        Le:
            if (r4 <= r5) goto L11
            r4 = r5
        L11:
            int r3 = r3 + 1
            goto L7
        L14:
            if (r4 != r1) goto L17
            goto L18
        L17:
            r2 = r4
        L18:
            return r2
    }

    private final int calculateFirstVisibleScrollOffset(int[] r8, int[] r9) {
            r7 = this;
            int r0 = r7.calculateFirstVisibleIndex(r8)
            int r1 = r9.length
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r5 = r2
            r4 = r3
        Lb:
            if (r4 >= r1) goto L1a
            r6 = r8[r4]
            if (r6 != r0) goto L17
            r6 = r9[r4]
            int r5 = java.lang.Math.min(r5, r6)
        L17:
            int r4 = r4 + 1
            goto Lb
        L1a:
            if (r5 != r2) goto L1d
            goto L1e
        L1d:
            r3 = r5
        L1e:
            return r3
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

    private final void update(int[] r2, int[] r3) {
            r1 = this;
            r1.indices = r2
            int r0 = r1.calculateFirstVisibleIndex(r2)
            r1.setIndex(r0)
            r1.scrollOffsets = r3
            int r2 = r1.calculateFirstVisibleScrollOffset(r2, r3)
            r1.setScrollOffset(r2)
            return
    }

    public final int getIndex() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.index$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final int[] getIndices() {
            r1 = this;
            int[] r0 = r1.indices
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

    public final int[] getScrollOffsets() {
            r1 = this;
            int[] r0 = r1.scrollOffsets
            return r0
    }

    public final void requestPositionAndForgetLastKnownKey(int r5, int r6) {
            r4 = this;
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, int[]> r0 = r4.fillIndices
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            int[] r2 = r4.indices
            int r2 = r2.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.invoke(r1, r2)
            int[] r0 = (int[]) r0
            int r1 = r0.length
            int[] r2 = new int[r1]
            r3 = 0
        L17:
            if (r3 >= r1) goto L1e
            r2[r3] = r6
            int r3 = r3 + 1
            goto L17
        L1e:
            r4.update(r0, r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r6 = r4.nearestRangeState
            r6.update(r5)
            r5 = 0
            r4.lastKnownFirstItemKey = r5
            return
    }

    public final void updateFromMeasureResult(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r8) {
            r7 = this;
            int[] r0 = r8.getFirstVisibleItemIndices()
            int r0 = r7.calculateFirstVisibleIndex(r0)
            java.util.List r1 = r8.getVisibleItemsInfo()
            int r2 = r1.size()
            r3 = 0
        L11:
            r4 = 0
            if (r3 >= r2) goto L25
            java.lang.Object r5 = r1.get(r3)
            r6 = r5
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r6 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r6
            int r6 = r6.getIndex()
            if (r6 != r0) goto L22
            goto L26
        L22:
            int r3 = r3 + 1
            goto L11
        L25:
            r5 = r4
        L26:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r5 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r5
            if (r5 == 0) goto L2f
            java.lang.Object r1 = r5.getKey()
            goto L30
        L2f:
            r1 = r4
        L30:
            r7.lastKnownFirstItemKey = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r1 = r7.nearestRangeState
            r1.update(r0)
            boolean r0 = r7.hadFirstNotEmptyLayout
            if (r0 != 0) goto L41
            int r0 = r8.getTotalItemsCount()
            if (r0 <= 0) goto L64
        L41:
            r0 = 1
            r7.hadFirstNotEmptyLayout = r0
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto L50
            kotlin.jvm.functions.Function1 r4 = r1.getReadObserver()
        L50:
            androidx.compose.runtime.snapshots.Snapshot r2 = r0.makeCurrentNonObservable(r1)
            int[] r3 = r8.getFirstVisibleItemIndices()     // Catch: java.lang.Throwable -> L65
            int[] r8 = r8.getFirstVisibleItemScrollOffsets()     // Catch: java.lang.Throwable -> L65
            r7.update(r3, r8)     // Catch: java.lang.Throwable -> L65
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L65
            r0.restoreNonObservable(r1, r2, r4)
        L64:
            return
        L65:
            r8 = move-exception
            r0.restoreNonObservable(r1, r2, r4)
            throw r8
    }

    public final void updateScrollOffset(int[] r2) {
            r1 = this;
            r1.scrollOffsets = r2
            int[] r0 = r1.indices
            int r2 = r1.calculateFirstVisibleScrollOffset(r0, r2)
            r1.setScrollOffset(r2)
            return
    }

    public final int[] updateScrollPositionIfTheFirstItemWasMoved(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r6, int[] r7) {
            r5 = this;
            java.lang.Object r0 = r5.lastKnownFirstItemKey
            r1 = 0
            java.lang.Integer r2 = kotlin.collections.ArraysKt.getOrNull(r7, r1)
            if (r2 == 0) goto Ld
            int r1 = r2.intValue()
        Ld:
            int r6 = androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt.findIndexByKey(r6, r0, r1)
            boolean r0 = kotlin.collections.ArraysKt.contains(r7, r6)
            if (r0 != 0) goto L52
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r5.nearestRangeState
            r0.update(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto L29
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto L2a
        L29:
            r2 = 0
        L2a:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, int[]> r4 = r5.fillIndices     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L4d
            int r7 = r7.length     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r6 = r4.invoke(r6, r7)     // Catch: java.lang.Throwable -> L4d
            r7 = r6
            int[] r7 = (int[]) r7     // Catch: java.lang.Throwable -> L4d
            r0.restoreNonObservable(r1, r3, r2)
            r5.indices = r7
            int r6 = r5.calculateFirstVisibleIndex(r7)
            r5.setIndex(r6)
            goto L52
        L4d:
            r6 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r6
        L52:
            return r7
    }
}
