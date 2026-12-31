package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridAnimateScrollScope.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J7\u0010\u0015\u001a\u00020\u00162'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0018¢\u0006\u0002\b\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u0016*\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)V", "firstVisibleItemIndex", "", "getFirstVisibleItemIndex", "()I", "firstVisibleItemScrollOffset", "getFirstVisibleItemScrollOffset", "itemCount", "getItemCount", "lastVisibleItemIndex", "getLastVisibleItemIndex", "calculateDistanceTo", "", "targetIndex", "calculateVisibleItemsAverageSize", "layoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "scroll", "", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapToItem", "index", "scrollOffset", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridAnimateScrollScope implements androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope {
    public static final int $stable = 8;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState state;

    static {
            return
    }

    public LazyStaggeredGridAnimateScrollScope(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r1) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            return
    }

    private final int calculateVisibleItemsAverageSize(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r8) {
            r7 = this;
            java.util.List r0 = r8.getVisibleItemsInfo()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r2 >= r1) goto L2f
            java.lang.Object r4 = r0.get(r2)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r4 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r4
            androidx.compose.foundation.gestures.Orientation r5 = r8.getOrientation()
            androidx.compose.foundation.gestures.Orientation r6 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r5 != r6) goto L23
            long r4 = r4.mo881getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            goto L2b
        L23:
            long r4 = r4.mo881getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
        L2b:
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto La
        L2f:
            int r0 = r0.size()
            int r3 = r3 / r0
            int r8 = r8.getMainAxisItemSpacing()
            int r3 = r3 + r8
            return r3
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public float calculateDistanceTo(int r7) {
            r6 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r6.state
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r0 = r0.getLayoutInfo()
            java.util.List r1 = r0.getVisibleItemsInfo()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L12
            r7 = 0
            return r7
        L12:
            java.util.List r1 = r0.getVisibleItemsInfo()
            int r2 = r1.size()
            r3 = 0
        L1b:
            if (r3 >= r2) goto L2e
            java.lang.Object r4 = r1.get(r3)
            r5 = r4
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r5 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r5
            int r5 = r5.getIndex()
            if (r5 != r7) goto L2b
            goto L2f
        L2b:
            int r3 = r3 + 1
            goto L1b
        L2e:
            r4 = 0
        L2f:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r4 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r4
            if (r4 != 0) goto L4e
            int r0 = r6.calculateVisibleItemsAverageSize(r0)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r1 = r6.state
            int r1 = r1.getLaneCount$foundation_release()
            int r7 = r7 / r1
            int r2 = r6.getFirstVisibleItemIndex()
            int r2 = r2 / r1
            int r7 = r7 - r2
            float r0 = (float) r0
            float r7 = (float) r7
            float r0 = r0 * r7
            int r7 = r6.getFirstVisibleItemScrollOffset()
            float r7 = (float) r7
            float r0 = r0 - r7
            goto L68
        L4e:
            androidx.compose.foundation.gestures.Orientation r7 = r0.getOrientation()
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r7 != r0) goto L5f
            long r0 = r4.mo880getOffsetnOccac()
            int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            goto L67
        L5f:
            long r0 = r4.mo880getOffsetnOccac()
            int r7 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
        L67:
            float r0 = (float) r7
        L68:
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getFirstVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r1.state
            int r0 = r0.getFirstVisibleItemIndex()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getFirstVisibleItemScrollOffset() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r1.state
            int r0 = r0.getFirstVisibleItemScrollOffset()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getItemCount() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r1.state
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r0 = r0.getLayoutInfo()
            int r0 = r0.getTotalItemsCount()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getLastVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r1.state
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r0 = r0.getLayoutInfo()
            java.util.List r0 = r0.getVisibleItemsInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r0
            if (r0 == 0) goto L17
            int r0 = r0.getIndex()
            goto L18
        L17:
            r0 = 0
        L18:
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public java.lang.Object scroll(kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r7.state
            r1 = r0
            androidx.compose.foundation.gestures.ScrollableState r1 = (androidx.compose.foundation.gestures.ScrollableState) r1
            r5 = 1
            r6 = 0
            r2 = 0
            r3 = r8
            r4 = r9
            java.lang.Object r8 = androidx.compose.foundation.gestures.ScrollableState.scroll$default(r1, r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L15
            return r8
        L15:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public void snapToItem(androidx.compose.foundation.gestures.ScrollScope r2, int r3, int r4) {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = r1.state
            r0 = 1
            r2.snapToItemInternal$foundation_release(r3, r4, r0)
            return
    }
}
