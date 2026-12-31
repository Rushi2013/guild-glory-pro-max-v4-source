package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007J\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableDefaults;", "", "()V", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/FlingBehavior;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/OverscrollEffect;", "reverseDirection", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseScrolling", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollableDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.gestures.ScrollableDefaults INSTANCE = null;

    static {
            androidx.compose.foundation.gestures.ScrollableDefaults r0 = new androidx.compose.foundation.gestures.ScrollableDefaults
            r0.<init>()
            androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE = r0
            return
    }

    private ScrollableDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.Deprecated(message = "This has been replaced by composition locals LocalBringIntoViewSpec", replaceWith = @kotlin.ReplaceWith(expression = "LocalBringIntoView.current", imports = {"androidx.compose.foundation.gestures.LocalBringIntoViewSpec"}))
    public final androidx.compose.foundation.gestures.BringIntoViewSpec bringIntoViewSpec() {
            r1 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec$Companion r0 = androidx.compose.foundation.gestures.BringIntoViewSpec.Companion
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r0.getDefaultBringIntoViewSpec$foundation_release()
            return r0
    }

    public final androidx.compose.foundation.gestures.FlingBehavior flingBehavior(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(flingBehavior)571@22168L33,572@22217L75:Scrollable.kt#8bwon0"
            r1 = 1107739818(0x4206c4aa, float:33.692055)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:570)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = 0
            androidx.compose.animation.core.DecayAnimationSpec r5 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r4, r5)
            r0 = -480380690(0xffffffffe35df8ee, float:-4.0946677E21)
            java.lang.String r1 = "CC(remember):Scrollable.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            boolean r0 = r4.changed(r5)
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L3d
        L33:
            androidx.compose.foundation.gestures.DefaultFlingBehavior r1 = new androidx.compose.foundation.gestures.DefaultFlingBehavior
            r0 = 2
            r2 = 0
            r1.<init>(r5, r2, r0, r2)
            r4.updateRememberedValue(r1)
        L3d:
            androidx.compose.foundation.gestures.DefaultFlingBehavior r1 = (androidx.compose.foundation.gestures.DefaultFlingBehavior) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L4b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.gestures.FlingBehavior r1 = (androidx.compose.foundation.gestures.FlingBehavior) r1
            return r1
    }

    public final androidx.compose.foundation.OverscrollEffect overscrollEffect(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(overscrollEffect)584@22537L26:Scrollable.kt#8bwon0"
            r1 = 1809802212(0x6bdf63e4, float:5.4012436E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.gestures.ScrollableDefaults.overscrollEffect (Scrollable.kt:583)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = 0
            androidx.compose.foundation.OverscrollEffect r5 = androidx.compose.foundation.AndroidOverscroll_androidKt.rememberOverscrollEffect(r4, r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L22
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final boolean reverseDirection(androidx.compose.ui.unit.LayoutDirection r3, androidx.compose.foundation.gestures.Orientation r4, boolean r5) {
            r2 = this;
            r0 = r5 ^ 1
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r3 != r1) goto Lb
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 == r3) goto Lb
            goto Lc
        Lb:
            r5 = r0
        Lc:
            return r5
    }
}
