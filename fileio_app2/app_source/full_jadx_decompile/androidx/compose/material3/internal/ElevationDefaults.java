package androidx.compose.material3.internal;
/* compiled from: Elevation.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/material3/internal/ElevationDefaults;", "", "()V", "incomingAnimationSpecForInteraction", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/ui/unit/Dp;", "interaction", "Landroidx/compose/foundation/interaction/Interaction;", "outgoingAnimationSpecForInteraction", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ElevationDefaults {
    public static final androidx.compose.material3.internal.ElevationDefaults INSTANCE = null;

    static {
            androidx.compose.material3.internal.ElevationDefaults r0 = new androidx.compose.material3.internal.ElevationDefaults
            r0.<init>()
            androidx.compose.material3.internal.ElevationDefaults.INSTANCE = r0
            return
    }

    private ElevationDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> incomingAnimationSpecForInteraction(androidx.compose.foundation.interaction.Interaction r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.interaction.PressInteraction.Press
            if (r0 == 0) goto Lb
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultIncomingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        Lb:
            boolean r0 = r2 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r0 == 0) goto L16
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultIncomingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        L16:
            boolean r0 = r2 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r0 == 0) goto L21
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultIncomingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        L21:
            boolean r2 = r2 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r2 == 0) goto L2c
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultIncomingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        L2c:
            r2 = 0
        L2d:
            return r2
    }

    public final androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> outgoingAnimationSpecForInteraction(androidx.compose.foundation.interaction.Interaction r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.interaction.PressInteraction.Press
            if (r0 == 0) goto Lb
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultOutgoingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        Lb:
            boolean r0 = r2 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r0 == 0) goto L16
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultOutgoingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        L16:
            boolean r0 = r2 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r0 == 0) goto L21
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getHoveredOutgoingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        L21:
            boolean r2 = r2 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r2 == 0) goto L2c
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.internal.ElevationKt.access$getDefaultOutgoingSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L2d
        L2c:
            r2 = 0
        L2d:
            return r2
    }
}
