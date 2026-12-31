package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridDsl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "index", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;ILandroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridDslKt$itemsIndexed$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ kotlin.jvm.functions.Function5<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $itemContent;
    final /* synthetic */ java.util.List<T> $items;

    public LazyStaggeredGridDslKt$itemsIndexed$5(kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1, java.util.List<? extends T> r2) {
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

    public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope r10, int r11, androidx.compose.runtime.Composer r12, int r13) {
            r9 = this;
            java.lang.String r0 = "C385@17315L32:LazyStaggeredGridDsl.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            r0 = r13 & 6
            if (r0 != 0) goto L14
            boolean r0 = r12.changed(r10)
            if (r0 == 0) goto L11
            r0 = 4
            goto L12
        L11:
            r0 = 2
        L12:
            r0 = r0 | r13
            goto L15
        L14:
            r0 = r13
        L15:
            r13 = r13 & 48
            if (r13 != 0) goto L25
            boolean r13 = r12.changed(r11)
            if (r13 == 0) goto L22
            r13 = 32
            goto L24
        L22:
            r13 = 16
        L24:
            r0 = r0 | r13
        L25:
            r13 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r13 != r1) goto L36
            boolean r13 = r12.getSkipping()
            if (r13 != 0) goto L32
            goto L36
        L32:
            r12.skipToGroupEnd()
            goto L65
        L36:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L45
            r13 = -1
            java.lang.String r1 = "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:385)"
            r2 = 284833944(0x10fa3898, float:9.869481E-29)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r13, r1)
        L45:
            kotlin.jvm.functions.Function5<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r3 = r9.$itemContent
            java.lang.Integer r5 = java.lang.Integer.valueOf(r11)
            java.util.List<T> r13 = r9.$items
            java.lang.Object r6 = r13.get(r11)
            r11 = r0 & 126(0x7e, float:1.77E-43)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            r4 = r10
            r7 = r12
            r3.invoke(r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            return
    }
}
