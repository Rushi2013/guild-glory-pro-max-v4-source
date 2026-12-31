package androidx.compose.foundation.lazy;
/* compiled from: LazyListBeyondBoundsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"rememberLazyListBeyondBoundsState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "beyondBoundsItemCount", "", "(Landroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListBeyondBoundsModifierKt {
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState rememberLazyListBeyondBoundsState(androidx.compose.foundation.lazy.LazyListState r5, int r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberLazyListBeyondBoundsState)P(1)27@980L110:LazyListBeyondBoundsModifier.kt#428nma"
            r1 = -1877443446(0xffffffff90187c8a, float:-3.0072656E-29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:26)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r0 = -1316439780(0xffffffffb188b91c, float:-3.9791654E-9)
            java.lang.String r1 = "CC(remember):LazyListBeyondBoundsModifier.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r0 = r8 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L2b
            boolean r0 = r7.changed(r5)
            if (r0 != 0) goto L2f
        L2b:
            r0 = r8 & 6
            if (r0 != r3) goto L31
        L2f:
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L40
            boolean r3 = r7.changed(r6)
            if (r3 != 0) goto L44
        L40:
            r8 = r8 & 48
            if (r8 != r4) goto L45
        L44:
            r1 = r2
        L45:
            r8 = r0 | r1
            java.lang.Object r0 = r7.rememberedValue()
            if (r8 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r0 != r8) goto L5d
        L55:
            androidx.compose.foundation.lazy.LazyListBeyondBoundsState r0 = new androidx.compose.foundation.lazy.LazyListBeyondBoundsState
            r0.<init>(r5, r6)
            r7.updateRememberedValue(r0)
        L5d:
            androidx.compose.foundation.lazy.LazyListBeyondBoundsState r0 = (androidx.compose.foundation.lazy.LazyListBeyondBoundsState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState) r0
            return r0
    }
}
