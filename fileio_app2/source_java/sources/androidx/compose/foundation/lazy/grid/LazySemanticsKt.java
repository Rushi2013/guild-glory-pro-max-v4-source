package androidx.compose.foundation.lazy.grid;
/* compiled from: LazySemantics.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"rememberLazyGridSemanticState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "reverseScrolling", "", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazySemanticsKt {
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState rememberLazyGridSemanticState(androidx.compose.foundation.lazy.grid.LazyGridState r5, boolean r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberLazyGridSemanticState)P(1)33@1324L1347:LazySemantics.kt#7791vq"
            r1 = -1247008005(0xffffffffb5ac2afb, float:-1.2827508E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.grid.rememberLazyGridSemanticState (LazySemantics.kt:33)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r0 = 488757183(0x1d21d7bf, float:2.141971E-21)
            java.lang.String r1 = "CC(remember):LazySemantics.kt#9igjgp"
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
            boolean r6 = r7.changed(r6)
            if (r6 != 0) goto L44
        L40:
            r6 = r8 & 48
            if (r6 != r4) goto L45
        L44:
            r1 = r2
        L45:
            r6 = r0 | r1
            java.lang.Object r8 = r7.rememberedValue()
            if (r6 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r8 != r6) goto L5d
        L55:
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1 r8 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1
            r8.<init>(r5)
            r7.updateRememberedValue(r8)
        L5d:
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1 r8 = (androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r8 = (androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState) r8
            return r8
    }
}
