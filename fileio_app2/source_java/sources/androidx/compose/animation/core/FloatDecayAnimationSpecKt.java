package androidx.compose.animation.core;
/* compiled from: FloatDecayAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"ExponentialDecayFriction", "", "createAnimation", "Landroidx/compose/animation/core/Animation;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "startValue", "startVelocity", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatDecayAnimationSpecKt {
    private static final float ExponentialDecayFriction = -4.2f;

    public static final androidx.compose.animation.core.Animation<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> createAnimation(androidx.compose.animation.core.FloatDecayAnimationSpec r0, float r1, float r2) {
            androidx.compose.animation.core.DecayAnimation r0 = androidx.compose.animation.core.AnimationKt.DecayAnimation(r0, r1, r2)
            androidx.compose.animation.core.Animation r0 = (androidx.compose.animation.core.Animation) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.core.Animation createAnimation$default(androidx.compose.animation.core.FloatDecayAnimationSpec r0, float r1, float r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.animation.core.Animation r0 = createAnimation(r0, r1, r2)
            return r0
    }
}
