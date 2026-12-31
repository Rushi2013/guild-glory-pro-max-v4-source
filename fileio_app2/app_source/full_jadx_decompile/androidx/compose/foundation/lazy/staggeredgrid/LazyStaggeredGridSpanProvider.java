package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridSpan.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "", "intervals", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridInterval;", "(Landroidx/compose/foundation/lazy/layout/IntervalList;)V", "getIntervals", "()Landroidx/compose/foundation/lazy/layout/IntervalList;", "isFullSpan", "", "itemIndex", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridSpanProvider {
    public static final int $stable = 8;
    private final androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval> intervals;

    static {
            return
    }

    public LazyStaggeredGridSpanProvider(androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval> r1) {
            r0 = this;
            r0.<init>()
            r0.intervals = r1
            return
    }

    public final androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval> getIntervals() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval> r0 = r1.intervals
            return r0
    }

    public final boolean isFullSpan(int r4) {
            r3 = this;
            r0 = 0
            if (r4 < 0) goto L33
            androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval> r1 = r3.intervals
            int r1 = r1.getSize()
            if (r4 >= r1) goto L33
            androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval> r1 = r3.intervals
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r1 = r1.get(r4)
            java.lang.Object r2 = r1.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridInterval) r2
            kotlin.jvm.functions.Function1 r2 = r2.getSpan()
            int r1 = r1.getStartIndex()
            int r4 = r4 - r1
            if (r2 == 0) goto L33
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r2.invoke(r4)
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan$Companion r1 = androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.Companion
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r1 = r1.getFullLine()
            if (r4 != r1) goto L33
            r0 = 1
        L33:
            return r0
    }
}
