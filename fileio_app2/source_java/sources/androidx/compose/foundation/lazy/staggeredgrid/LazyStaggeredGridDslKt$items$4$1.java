package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridDsl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "T", "index", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyStaggeredGridDslKt$items$4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Integer, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> {
    final /* synthetic */ java.util.List<T> $items;
    final /* synthetic */ kotlin.jvm.functions.Function1<T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> $span;

    public LazyStaggeredGridDslKt$items$4$1(kotlin.jvm.functions.Function1<? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> r1, java.util.List<? extends T> r2) {
            r0 = this;
            r0.$span = r1
            r0.$items = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan invoke(int r3) {
            r2 = this;
            kotlin.jvm.functions.Function1<T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> r0 = r2.$span
            java.util.List<T> r1 = r2.$items
            java.lang.Object r3 = r1.get(r3)
            java.lang.Object r3 = r0.invoke(r3)
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r3 = (androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan) r3
            return r3
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan invoke(java.lang.Integer r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r1 = r0.invoke(r1)
            return r1
    }
}
