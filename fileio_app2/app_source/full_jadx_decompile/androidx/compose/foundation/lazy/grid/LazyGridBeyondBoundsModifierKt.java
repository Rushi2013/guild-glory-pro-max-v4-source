package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridBeyondBoundsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"rememberLazyGridBeyondBoundsState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridBeyondBoundsModifierKt {
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState rememberLazyGridBeyondBoundsState(androidx.compose.foundation.lazy.grid.LazyGridState r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberLazyGridBeyondBoundsState)24@947L64:LazyGridBeyondBoundsModifier.kt#7791vq"
            r1 = 2004349821(0x7777f37d, float:5.0290463E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.grid.rememberLazyGridBeyondBoundsState (LazyGridBeyondBoundsModifier.kt:23)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r0 = -242332290(0xfffffffff18e4d7e, float:-1.4092977E30)
            java.lang.String r1 = "CC(remember):LazyGridBeyondBoundsModifier.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            r0 = r5 & 14
            r0 = r0 ^ 6
            r1 = 4
            if (r0 <= r1) goto L29
            boolean r0 = r4.changed(r3)
            if (r0 != 0) goto L2d
        L29:
            r5 = r5 & 6
            if (r5 != r1) goto L2f
        L2d:
            r5 = 1
            goto L30
        L2f:
            r5 = 0
        L30:
            java.lang.Object r0 = r4.rememberedValue()
            if (r5 != 0) goto L3e
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L46
        L3e:
            androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState r0 = new androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState
            r0.<init>(r3)
            r4.updateRememberedValue(r0)
        L46:
            androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState r0 = (androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L54
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L54:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState) r0
            return r0
    }
}
