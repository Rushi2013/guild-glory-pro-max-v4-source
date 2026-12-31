package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridPrefetchStrategy.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0004"}, d2 = {"LazyGridPrefetchStrategy", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "nestedPrefetchItemCount", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridPrefetchStrategyKt {
    public static final androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy LazyGridPrefetchStrategy(int r1) {
            androidx.compose.foundation.lazy.grid.DefaultLazyGridPrefetchStrategy r0 = new androidx.compose.foundation.lazy.grid.DefaultLazyGridPrefetchStrategy
            r0.<init>(r1)
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r0 = (androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy LazyGridPrefetchStrategy$default(int r0, int r1, java.lang.Object r2) {
            r1 = r1 & 1
            if (r1 == 0) goto L5
            r0 = 2
        L5:
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r0 = LazyGridPrefetchStrategy(r0)
            return r0
    }
}
