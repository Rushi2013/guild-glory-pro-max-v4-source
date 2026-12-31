package androidx.compose.material.ripple;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002\u001a0\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"DefaultTweenSpec", "Landroidx/compose/animation/core/TweenSpec;", "", "createRippleModifierNode", "Landroidx/compose/ui/node/DelegatableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "rippleAlpha", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "createRippleModifierNode-TDGSqEk", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/DelegatableNode;", "incomingStateLayerAnimationSpecFor", "Landroidx/compose/animation/core/AnimationSpec;", "interaction", "Landroidx/compose/foundation/interaction/Interaction;", "outgoingStateLayerAnimationSpecFor", "rememberRipple", "Landroidx/compose/foundation/Indication;", "Landroidx/compose/ui/graphics/Color;", "rememberRipple-9IZ8Weo", "(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;", "material-ripple_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleKt {
    private static final androidx.compose.animation.core.TweenSpec<java.lang.Float> DefaultTweenSpec = null;

    static {
            androidx.compose.animation.core.TweenSpec r6 = new androidx.compose.animation.core.TweenSpec
            androidx.compose.animation.core.Easing r3 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r4 = 2
            r5 = 0
            r1 = 15
            r2 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.material.ripple.RippleKt.DefaultTweenSpec = r6
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$incomingStateLayerAnimationSpecFor(androidx.compose.foundation.interaction.Interaction r0) {
            androidx.compose.animation.core.AnimationSpec r0 = incomingStateLayerAnimationSpecFor(r0)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$outgoingStateLayerAnimationSpecFor(androidx.compose.foundation.interaction.Interaction r0) {
            androidx.compose.animation.core.AnimationSpec r0 = outgoingStateLayerAnimationSpecFor(r0)
            return r0
    }

    /* renamed from: createRippleModifierNode-TDGSqEk  reason: not valid java name */
    public static final androidx.compose.ui.node.DelegatableNode m1424createRippleModifierNodeTDGSqEk(androidx.compose.foundation.interaction.InteractionSource r0, boolean r1, float r2, androidx.compose.ui.graphics.ColorProducer r3, kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r4) {
            androidx.compose.ui.node.DelegatableNode r0 = androidx.compose.material.ripple.Ripple_androidKt.m1430createPlatformRippleNodeTDGSqEk(r0, r1, r2, r3, r4)
            return r0
    }

    private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> incomingStateLayerAnimationSpecFor(androidx.compose.foundation.interaction.Interaction r7) {
            boolean r0 = r7 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r0 == 0) goto L9
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r7 = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
            goto L39
        L9:
            boolean r0 = r7 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r0 == 0) goto L1f
            androidx.compose.animation.core.TweenSpec r7 = new androidx.compose.animation.core.TweenSpec
            androidx.compose.animation.core.Easing r4 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r5 = 2
            r6 = 0
            r2 = 45
            r3 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
            goto L39
        L1f:
            boolean r7 = r7 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r7 == 0) goto L35
            androidx.compose.animation.core.TweenSpec r7 = new androidx.compose.animation.core.TweenSpec
            androidx.compose.animation.core.Easing r3 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r4 = 2
            r5 = 0
            r1 = 45
            r2 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
            goto L39
        L35:
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r7 = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
        L39:
            return r7
    }

    private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> outgoingStateLayerAnimationSpecFor(androidx.compose.foundation.interaction.Interaction r6) {
            boolean r0 = r6 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r0 == 0) goto L9
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r6 = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6
            goto L2c
        L9:
            boolean r0 = r6 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r0 == 0) goto L12
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r6 = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6
            goto L2c
        L12:
            boolean r6 = r6 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r6 == 0) goto L28
            androidx.compose.animation.core.TweenSpec r6 = new androidx.compose.animation.core.TweenSpec
            androidx.compose.animation.core.Easing r3 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r4 = 2
            r5 = 0
            r1 = 150(0x96, float:2.1E-43)
            r2 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6
            goto L2c
        L28:
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r6 = androidx.compose.material.ripple.RippleKt.DefaultTweenSpec
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6
        L2c:
            return r6
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "rememberRipple has been deprecated - it returns an old Indication implementation that is not compatible with the new Indication APIs that provide notable performance improvements. Instead, use the new ripple APIs provided by design system libraries, such as material and material3. If you are implementing your own design system library, use createRippleNode to create your own custom ripple implementation that queries your own theme values. For a migration guide and background information, please visit developer.android.com")
    /* renamed from: rememberRipple-9IZ8Weo  reason: not valid java name */
    public static final androidx.compose.foundation.Indication m1425rememberRipple9IZ8Weo(boolean r4, float r5, long r6, androidx.compose.runtime.Composer r8, int r9, int r10) {
            java.lang.String r0 = "C(rememberRipple)P(!1,2:c#ui.unit.Dp,1:c#ui.graphics.Color)147@7571L27,148@7610L85:Ripple.kt#vhb33q"
            r1 = 1635163520(0x61769d80, float:2.84328E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            r0 = r10 & 1
            r2 = 1
            if (r0 == 0) goto Le
            r4 = r2
        Le:
            r0 = r10 & 2
            if (r0 == 0) goto L18
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
        L18:
            r0 = 4
            r10 = r10 & r0
            if (r10 == 0) goto L22
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r6 = r6.m3876getUnspecified0d7_KjU()
        L22:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2e
            r10 = -1
            java.lang.String r3 = "androidx.compose.material.ripple.rememberRipple (Ripple.kt:146)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r10, r3)
        L2e:
            androidx.compose.ui.graphics.Color r6 = androidx.compose.ui.graphics.Color.m3830boximpl(r6)
            int r7 = r9 >> 6
            r7 = r7 & 14
            androidx.compose.runtime.State r6 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r6, r8, r7)
            r7 = 487972074(0x1d15dcea, float:1.9834196E-21)
            java.lang.String r10 = "CC(remember):Ripple.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r10)
            r7 = r9 & 14
            r7 = r7 ^ 6
            r10 = 0
            if (r7 <= r0) goto L4f
            boolean r7 = r8.changed(r4)
            if (r7 != 0) goto L53
        L4f:
            r7 = r9 & 6
            if (r7 != r0) goto L55
        L53:
            r7 = r2
            goto L56
        L55:
            r7 = r10
        L56:
            r0 = r9 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r1 = 32
            if (r0 <= r1) goto L64
            boolean r0 = r8.changed(r5)
            if (r0 != 0) goto L6a
        L64:
            r9 = r9 & 48
            if (r9 != r1) goto L69
            goto L6a
        L69:
            r2 = r10
        L6a:
            r7 = r7 | r2
            java.lang.Object r9 = r8.rememberedValue()
            if (r7 != 0) goto L79
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r9 != r7) goto L82
        L79:
            androidx.compose.material.ripple.PlatformRipple r9 = new androidx.compose.material.ripple.PlatformRipple
            r7 = 0
            r9.<init>(r4, r5, r6, r7)
            r8.updateRememberedValue(r9)
        L82:
            androidx.compose.material.ripple.PlatformRipple r9 = (androidx.compose.material.ripple.PlatformRipple) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L90:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.foundation.Indication r9 = (androidx.compose.foundation.Indication) r9
            return r9
    }
}
