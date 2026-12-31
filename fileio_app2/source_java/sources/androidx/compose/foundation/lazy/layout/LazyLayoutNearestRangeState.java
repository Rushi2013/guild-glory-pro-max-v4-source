package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutNearestRangeState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/runtime/State;", "Lkotlin/ranges/IntRange;", "firstVisibleItem", "", "slidingWindowSize", "extraItemCount", "(III)V", "lastFirstVisibleItem", "<set-?>", "value", "getValue", "()Lkotlin/ranges/IntRange;", "setValue", "(Lkotlin/ranges/IntRange;)V", "value$delegate", "Landroidx/compose/runtime/MutableState;", "update", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutNearestRangeState implements androidx.compose.runtime.State<kotlin.ranges.IntRange> {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion Companion = null;
    private final int extraItemCount;
    private int lastFirstVisibleItem;
    private final int slidingWindowSize;
    private final androidx.compose.runtime.MutableState value$delegate;

    /* compiled from: LazyLayoutNearestRangeState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState$Companion;", "", "()V", "calculateNearestItemsRange", "Lkotlin/ranges/IntRange;", "firstVisibleItem", "", "slidingWindowSize", "extraItemCount", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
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

        public static final /* synthetic */ kotlin.ranges.IntRange access$calculateNearestItemsRange(androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion r0, int r1, int r2, int r3) {
                kotlin.ranges.IntRange r0 = r0.calculateNearestItemsRange(r1, r2, r3)
                return r0
        }

        private final kotlin.ranges.IntRange calculateNearestItemsRange(int r3, int r4, int r5) {
                r2 = this;
                int r3 = r3 / r4
                int r3 = r3 * r4
                int r0 = r3 - r5
                r1 = 0
                int r0 = java.lang.Math.max(r0, r1)
                int r3 = r3 + r4
                int r3 = r3 + r5
                kotlin.ranges.IntRange r3 = kotlin.ranges.RangesKt.until(r0, r3)
                return r3
        }
    }

    static {
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState$Companion r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion = r0
            return
    }

    public LazyLayoutNearestRangeState(int r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            r1.slidingWindowSize = r3
            r1.extraItemCount = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState$Companion r0 = androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion
            kotlin.ranges.IntRange r3 = androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion.access$calculateNearestItemsRange(r0, r2, r3, r4)
            androidx.compose.runtime.SnapshotMutationPolicy r4 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r3, r4)
            r1.value$delegate = r3
            r1.lastFirstVisibleItem = r2
            return
    }

    private void setValue(kotlin.ranges.IntRange r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ kotlin.ranges.IntRange getValue() {
            r1 = this;
            kotlin.ranges.IntRange r0 = r1.getValue2()
            return r0
    }

    @Override // androidx.compose.runtime.State
    /* renamed from: getValue  reason: avoid collision after fix types in other method */
    public kotlin.ranges.IntRange getValue2() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.ranges.IntRange r0 = (kotlin.ranges.IntRange) r0
            return r0
    }

    public final void update(int r4) {
            r3 = this;
            int r0 = r3.lastFirstVisibleItem
            if (r4 == r0) goto L13
            r3.lastFirstVisibleItem = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState$Companion r0 = androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion
            int r1 = r3.slidingWindowSize
            int r2 = r3.extraItemCount
            kotlin.ranges.IntRange r4 = androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState.Companion.access$calculateNearestItemsRange(r0, r4, r1, r2)
            r3.setValue(r4)
        L13:
            return
    }
}
