package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutSemantics.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a?\u0010\b\u001a\u00020\t*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"estimatedLazyMaxScrollOffset", "", "firstVisibleItemIndex", "", "firstVisibleItemScrollOffset", "canScrollForward", "", "estimatedLazyScrollOffset", "lazyLayoutSemantics", "Landroidx/compose/ui/Modifier;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "userScrollEnabled", "reverseScrolling", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutSemanticsKt {
    public static final float estimatedLazyMaxScrollOffset(int r0, int r1, boolean r2) {
            if (r2 == 0) goto Lb
            float r0 = estimatedLazyScrollOffset(r0, r1)
            r1 = 100
            float r1 = (float) r1
            float r0 = r0 + r1
            goto Lf
        Lb:
            float r0 = estimatedLazyScrollOffset(r0, r1)
        Lf:
            return r0
    }

    public static final float estimatedLazyScrollOffset(int r0, int r1) {
            int r0 = r0 * 500
            int r1 = r1 + r0
            float r0 = (float) r1
            return r0
    }

    public static final androidx.compose.ui.Modifier lazyLayoutSemantics(androidx.compose.ui.Modifier r10, kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r11, androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r12, androidx.compose.foundation.gestures.Orientation r13, boolean r14, boolean r15, androidx.compose.runtime.Composer r16, int r17) {
            java.lang.String r0 = "C(lazyLayoutSemantics)P(!1,3!1,4):LazyLayoutSemantics.kt#wow0x6"
            r1 = 1070136913(0x3fc8fe51, float:1.5702611)
            r2 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L18
            r0 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.lazyLayoutSemantics (LazyLayoutSemantics.kt:46)"
            r4 = r17
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r3)
        L18:
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier
            r4 = r0
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            r4.<init>(r5, r6, r7, r8, r9)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r10
            androidx.compose.ui.Modifier r0 = r10.then(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L33
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L33:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }
}
