package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridSemantics.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"rememberLazyStaggeredGridSemanticState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "reverseScrolling", "", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridSemanticsKt {
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState rememberLazyStaggeredGridSemanticState(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r3, boolean r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(rememberLazyStaggeredGridSemanticState)P(1)33@1351L1223:LazyStaggeredGridSemantics.kt#fzvcnm"
            r1 = 1629354903(0x611dfb97, float:1.8214174E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridSemanticState (LazyStaggeredGridSemantics.kt:33)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r0 = 518757981(0x1eeb9e5d, float:2.494709E-20)
            java.lang.String r1 = "CC(remember):LazyStaggeredGridSemantics.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r1)
            boolean r0 = r5.changed(r3)
            r1 = r6 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 32
            if (r1 <= r2) goto L2e
            boolean r4 = r5.changed(r4)
            if (r4 != 0) goto L32
        L2e:
            r4 = r6 & 48
            if (r4 != r2) goto L34
        L32:
            r4 = 1
            goto L35
        L34:
            r4 = 0
        L35:
            r4 = r4 | r0
            java.lang.Object r6 = r5.rememberedValue()
            if (r4 != 0) goto L44
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r6 != r4) goto L4c
        L44:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1 r6 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1
            r6.<init>(r3)
            r5.updateRememberedValue(r6)
        L4c:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1 r6 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L5a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r6 = (androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState) r6
            return r6
    }
}
