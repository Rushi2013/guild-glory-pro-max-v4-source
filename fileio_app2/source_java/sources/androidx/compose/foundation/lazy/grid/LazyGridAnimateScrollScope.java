package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridAnimateScrollScope.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J7\u0010\u0015\u001a\u00020\u00162'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0018¢\u0006\u0002\b\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u0016*\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)V", "firstVisibleItemIndex", "", "getFirstVisibleItemIndex", "()I", "firstVisibleItemScrollOffset", "getFirstVisibleItemScrollOffset", "itemCount", "getItemCount", "lastVisibleItemIndex", "getLastVisibleItemIndex", "calculateDistanceTo", "", "targetIndex", "calculateLineAverageMainAxisSize", "layoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "scroll", "", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapToItem", "index", "scrollOffset", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridAnimateScrollScope implements androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope {
    public static final int $stable = 0;
    private final androidx.compose.foundation.lazy.grid.LazyGridState state;

    static {
            return
    }

    public LazyGridAnimateScrollScope(androidx.compose.foundation.lazy.grid.LazyGridState r1) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            return
    }

    private final int calculateLineAverageMainAxisSize(androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r12) {
            r11 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r12.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            r2 = 0
            if (r0 != r1) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            java.util.List r1 = r12.getVisibleItemsInfo()
            androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$1 r3 = new androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$1
            r3.<init>(r0, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = r2
            r5 = r4
            r6 = r5
        L1a:
            int r7 = r1.size()
            if (r4 >= r7) goto L75
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.Object r7 = r3.invoke(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r8 = -1
            if (r7 != r8) goto L34
            int r4 = r4 + 1
            goto L1a
        L34:
            r8 = r2
        L35:
            int r9 = r1.size()
            if (r4 >= r9) goto L71
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            java.lang.Object r9 = r3.invoke(r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 != r7) goto L71
            if (r0 == 0) goto L5c
            java.lang.Object r9 = r1.get(r4)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r9 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r9
            long r9 = r9.mo818getSizeYbymL2g()
            int r9 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r9)
            goto L6a
        L5c:
            java.lang.Object r9 = r1.get(r4)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r9 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r9
            long r9 = r9.mo818getSizeYbymL2g()
            int r9 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r9)
        L6a:
            int r8 = java.lang.Math.max(r8, r9)
            int r4 = r4 + 1
            goto L35
        L71:
            int r5 = r5 + r8
            int r6 = r6 + 1
            goto L1a
        L75:
            int r5 = r5 / r6
            int r12 = r12.getMainAxisItemSpacing()
            int r5 = r5 + r12
            return r5
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public float calculateDistanceTo(int r8) {
            r7 = this;
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r7.state
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = r0.getLayoutInfo()
            java.util.List r1 = r0.getVisibleItemsInfo()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L12
            r8 = 0
            return r8
        L12:
            java.util.List r1 = r0.getVisibleItemsInfo()
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L1c:
            if (r4 >= r2) goto L2f
            java.lang.Object r5 = r1.get(r4)
            r6 = r5
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r6 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r6
            int r6 = r6.getIndex()
            if (r6 != r8) goto L2c
            goto L30
        L2c:
            int r4 = r4 + 1
            goto L1c
        L2f:
            r5 = 0
        L30:
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r5 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r5
            if (r5 != 0) goto L5c
            androidx.compose.foundation.lazy.grid.LazyGridState r1 = r7.state
            int r1 = r1.getSlotsPerLine$foundation_release()
            int r0 = r7.calculateLineAverageMainAxisSize(r0)
            int r2 = r7.getFirstVisibleItemIndex()
            r4 = 1
            if (r8 >= r2) goto L46
            r3 = r4
        L46:
            int r2 = r7.getFirstVisibleItemIndex()
            int r8 = r8 - r2
            int r2 = r1 + (-1)
            if (r3 == 0) goto L50
            r4 = -1
        L50:
            int r2 = r2 * r4
            int r8 = r8 + r2
            int r8 = r8 / r1
            int r0 = r0 * r8
            float r8 = (float) r0
            int r0 = r7.getFirstVisibleItemScrollOffset()
            float r0 = (float) r0
            float r8 = r8 - r0
            goto L76
        L5c:
            androidx.compose.foundation.gestures.Orientation r8 = r0.getOrientation()
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r8 != r0) goto L6d
            long r0 = r5.mo817getOffsetnOccac()
            int r8 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            goto L75
        L6d:
            long r0 = r5.mo817getOffsetnOccac()
            int r8 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
        L75:
            float r8 = (float) r8
        L76:
            return r8
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getFirstVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r1.state
            int r0 = r0.getFirstVisibleItemIndex()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getFirstVisibleItemScrollOffset() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r1.state
            int r0 = r0.getFirstVisibleItemScrollOffset()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getItemCount() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r1.state
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = r0.getLayoutInfo()
            int r0 = r0.getTotalItemsCount()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getLastVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r1.state
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = r0.getLayoutInfo()
            java.util.List r0 = r0.getVisibleItemsInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r0 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r0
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
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r7.state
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
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = r1.state
            r0 = 1
            r2.snapToItemIndexInternal$foundation_release(r3, r4, r0)
            return
    }
}
