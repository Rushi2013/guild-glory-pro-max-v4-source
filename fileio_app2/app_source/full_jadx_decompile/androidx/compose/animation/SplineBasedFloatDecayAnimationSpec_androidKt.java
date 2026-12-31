package androidx.compose.animation;
/* compiled from: SplineBasedFloatDecayAnimationSpec.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a!\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\b\u000b\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\f"}, d2 = {"platformFlingScrollFriction", "", "getPlatformFlingScrollFriction", "()F", "rememberSplineBasedDecay", "Landroidx/compose/animation/core/DecayAnimationSpec;", "T", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/DecayAnimationSpec;", "splineBasedDecayDeprecated", "density", "Landroidx/compose/ui/unit/Density;", "splineBasedDecay", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SplineBasedFloatDecayAnimationSpec_androidKt {
    private static final float platformFlingScrollFriction = 0.0f;

    static {
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.platformFlingScrollFriction = r0
            return
    }

    public static final float getPlatformFlingScrollFriction() {
            float r0 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.platformFlingScrollFriction
            return r0
    }

    public static final <T> androidx.compose.animation.core.DecayAnimationSpec<T> rememberSplineBasedDecay(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberSplineBasedDecay)43@1746L7,44@1765L114:SplineBasedFloatDecayAnimationSpec.android.kt#xbi5r1"
            r1 = 904445851(0x35e8bf9b, float:1.7341112E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            float r0 = r4.getDensity()
            r1 = 2068418658(0x7b499062, float:1.0465801E36)
            java.lang.String r2 = "CC(remember):SplineBasedFloatDecayAnimationSpec.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r2)
            boolean r0 = r3.changed(r0)
            java.lang.Object r1 = r3.rememberedValue()
            if (r0 != 0) goto L49
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L57
        L49:
            androidx.compose.animation.SplineBasedFloatDecayAnimationSpec r0 = new androidx.compose.animation.SplineBasedFloatDecayAnimationSpec
            r0.<init>(r4)
            androidx.compose.animation.core.FloatDecayAnimationSpec r0 = (androidx.compose.animation.core.FloatDecayAnimationSpec) r0
            androidx.compose.animation.core.DecayAnimationSpec r1 = androidx.compose.animation.core.DecayAnimationSpecKt.generateDecayAnimationSpec(r0)
            r3.updateRememberedValue(r1)
        L57:
            androidx.compose.animation.core.DecayAnimationSpec r1 = (androidx.compose.animation.core.DecayAnimationSpec) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Moved to common code")
    public static final /* synthetic */ androidx.compose.animation.core.DecayAnimationSpec splineBasedDecay(androidx.compose.ui.unit.Density r0) {
            androidx.compose.animation.core.DecayAnimationSpec r0 = androidx.compose.animation.SplineBasedDecayKt.splineBasedDecay(r0)
            return r0
    }
}
