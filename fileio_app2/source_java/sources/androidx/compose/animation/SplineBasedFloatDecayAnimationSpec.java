package androidx.compose.animation;
/* compiled from: SplineBasedFloatDecayAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)V", "absVelocityThreshold", "", "getAbsVelocityThreshold", "()F", "flingCalculator", "Landroidx/compose/animation/FlingCalculator;", "flingDistance", "startVelocity", "getDurationNanos", "", "initialValue", "initialVelocity", "getTargetValue", "getValueFromNanos", "playTimeNanos", "getVelocityFromNanos", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SplineBasedFloatDecayAnimationSpec implements androidx.compose.animation.core.FloatDecayAnimationSpec {
    public static final int $stable = 0;
    private final androidx.compose.animation.FlingCalculator flingCalculator;

    static {
            return
    }

    public SplineBasedFloatDecayAnimationSpec(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            r2.<init>()
            androidx.compose.animation.FlingCalculator r0 = new androidx.compose.animation.FlingCalculator
            float r1 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.getPlatformFlingScrollFriction()
            r0.<init>(r1, r3)
            r2.flingCalculator = r0
            return
    }

    private final float flingDistance(float r2) {
            r1 = this;
            androidx.compose.animation.FlingCalculator r0 = r1.flingCalculator
            float r0 = r0.flingDistance(r2)
            float r2 = java.lang.Math.signum(r2)
            float r0 = r0 * r2
            return r0
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getAbsVelocityThreshold() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public long getDurationNanos(float r3, float r4) {
            r2 = this;
            androidx.compose.animation.FlingCalculator r3 = r2.flingCalculator
            long r3 = r3.flingDuration(r4)
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            return r3
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getTargetValue(float r1, float r2) {
            r0 = this;
            float r2 = r0.flingDistance(r2)
            float r1 = r1 + r2
            return r1
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getValueFromNanos(long r3, float r5, float r6) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            androidx.compose.animation.FlingCalculator r0 = r2.flingCalculator
            androidx.compose.animation.FlingCalculator$FlingInfo r6 = r0.flingInfo(r6)
            float r3 = r6.position(r3)
            float r5 = r5 + r3
            return r5
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getVelocityFromNanos(long r3, float r5, float r6) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            androidx.compose.animation.FlingCalculator r5 = r2.flingCalculator
            androidx.compose.animation.FlingCalculator$FlingInfo r5 = r5.flingInfo(r6)
            float r3 = r5.velocity(r3)
            return r3
    }
}
