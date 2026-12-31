package androidx.compose.foundation.gestures;
/* compiled from: ScrollableState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u001a!\u0010\u0005\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"ScrollableState", "Landroidx/compose/foundation/gestures/ScrollableState;", "consumeScrollDelta", "Lkotlin/Function1;", "", "rememberScrollableState", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/ScrollableState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollableStateKt {
    public static final androidx.compose.foundation.gestures.ScrollableState ScrollableState(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r1) {
            androidx.compose.foundation.gestures.DefaultScrollableState r0 = new androidx.compose.foundation.gestures.DefaultScrollableState
            r0.<init>(r1)
            androidx.compose.foundation.gestures.ScrollableState r0 = (androidx.compose.foundation.gestures.ScrollableState) r0
            return r0
    }

    public static final androidx.compose.foundation.gestures.ScrollableState rememberScrollableState(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberScrollableState)162@7610L40,163@7662L61:ScrollableState.kt#8bwon0"
            r1 = -180460798(0xfffffffff53e6302, float:-2.4134388E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:161)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = r5 & 14
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r3, r4, r5)
            r5 = 2119060080(0x7e4e4a70, float:6.8551867E37)
            java.lang.String r0 = "CC(remember):ScrollableState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L3c
            androidx.compose.foundation.gestures.ScrollableStateKt$rememberScrollableState$1$1 r5 = new androidx.compose.foundation.gestures.ScrollableStateKt$rememberScrollableState$1$1
            r5.<init>(r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.gestures.ScrollableState r5 = ScrollableState(r5)
            r4.updateRememberedValue(r5)
        L3c:
            androidx.compose.foundation.gestures.ScrollableState r5 = (androidx.compose.foundation.gestures.ScrollableState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
