package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridDsl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "T", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "it", "", "invoke-_-orMbw", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;I)J"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridDslKt$items$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> {
    final /* synthetic */ java.util.List<T> $items;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, T, androidx.compose.foundation.lazy.grid.GridItemSpan> $span;

    public LazyGridDslKt$items$3(kotlin.jvm.functions.Function2<? super androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, ? super T, androidx.compose.foundation.lazy.grid.GridItemSpan> r1, java.util.List<? extends T> r2) {
            r0 = this;
            r0.$span = r1
            r0.$items = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.GridItemSpan invoke(androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope r1, java.lang.Integer r2) {
            r0 = this;
            androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope r1 = (androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            long r1 = r0.m809invoke_orMbw(r1, r2)
            androidx.compose.foundation.lazy.grid.GridItemSpan r1 = androidx.compose.foundation.lazy.grid.GridItemSpan.m800boximpl(r1)
            return r1
    }

    /* renamed from: invoke-_-orMbw  reason: not valid java name */
    public final long m809invoke_orMbw(androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope r3, int r4) {
            r2 = this;
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, T, androidx.compose.foundation.lazy.grid.GridItemSpan> r0 = r2.$span
            java.util.List<T> r1 = r2.$items
            java.lang.Object r4 = r1.get(r4)
            java.lang.Object r3 = r0.invoke(r3, r4)
            androidx.compose.foundation.lazy.grid.GridItemSpan r3 = (androidx.compose.foundation.lazy.grid.GridItemSpan) r3
            long r3 = r3.m807unboximpl()
            return r3
    }
}
