package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridDsl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "index", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;ILandroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridDslKt$items$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $itemContent;
    final /* synthetic */ java.util.List<T> $items;

    public LazyStaggeredGridDslKt$items$5(kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1, java.util.List<? extends T> r2) {
            r0 = this;
            r0.$itemContent = r1
            r0.$items = r2
            r1 = 4
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope r1, java.lang.Integer r2, androidx.compose.runtime.Composer r3, java.lang.Integer r4) {
            r0 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope r1 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            androidx.compose.runtime.Composer r3 = (androidx.compose.runtime.Composer) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r0.invoke(r1, r2, r3, r4)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope r4, int r5, androidx.compose.runtime.Composer r6, int r7) {
            r3 = this;
            java.lang.String r0 = "C345@15356L25:LazyStaggeredGridDsl.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r0)
            r0 = r7 & 6
            if (r0 != 0) goto L14
            boolean r0 = r6.changed(r4)
            if (r0 == 0) goto L11
            r0 = 4
            goto L12
        L11:
            r0 = 2
        L12:
            r0 = r0 | r7
            goto L15
        L14:
            r0 = r7
        L15:
            r7 = r7 & 48
            if (r7 != 0) goto L25
            boolean r7 = r6.changed(r5)
            if (r7 == 0) goto L22
            r7 = 32
            goto L24
        L22:
            r7 = 16
        L24:
            r0 = r0 | r7
        L25:
            r7 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r7 != r1) goto L36
            boolean r7 = r6.getSkipping()
            if (r7 != 0) goto L32
            goto L36
        L32:
            r6.skipToGroupEnd()
            goto L5f
        L36:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L45
            r7 = -1
            java.lang.String r1 = "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:345)"
            r2 = -886456479(0xffffffffcb29bf61, float:-1.1124577E7)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r7, r1)
        L45:
            kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r7 = r3.$itemContent
            java.util.List<T> r1 = r3.$items
            java.lang.Object r5 = r1.get(r5)
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.invoke(r4, r5, r6, r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L5f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5f:
            return
    }
}
