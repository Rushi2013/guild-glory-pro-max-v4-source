package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridBeyondBoundsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"rememberLazyStaggeredGridBeyondBoundsState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridBeyondBoundsModifierKt {
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState rememberLazyStaggeredGridBeyondBoundsState(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberLazyStaggeredGridBeyondBoundsState)26@980L73:LazyStaggeredGridBeyondBoundsModifier.kt#fzvcnm"
            r1 = -363070453(0xffffffffea5bfc0b, float:-6.648625E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridBeyondBoundsState (LazyStaggeredGridBeyondBoundsModifier.kt:25)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = -1392793503(0xffffffffacfba861, float:-7.152543E-12)
            java.lang.String r0 = "CC(remember):LazyStaggeredGridBeyondBoundsModifier.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            boolean r5 = r4.changed(r3)
            java.lang.Object r0 = r4.rememberedValue()
            if (r5 != 0) goto L2e
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L36
        L2e:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState
            r0.<init>(r3)
            r4.updateRememberedValue(r0)
        L36:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L44
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L44:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState) r0
            return r0
    }
}
