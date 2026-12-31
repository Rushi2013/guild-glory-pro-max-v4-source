package androidx.compose.animation.core;
/* compiled from: FloatDecayAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/animation/core/FloatExponentialDecaySpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "frictionMultiplier", "", "absVelocityThreshold", "(FF)V", "getAbsVelocityThreshold", "()F", "friction", "getDurationNanos", "", "initialValue", "initialVelocity", "getTargetValue", "getValueFromNanos", "playTimeNanos", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatExponentialDecaySpec implements androidx.compose.animation.core.FloatDecayAnimationSpec {
    public static final int $stable = 0;
    private final float absVelocityThreshold;
    private final float friction;

    static {
            return
    }

    public FloatExponentialDecaySpec() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public FloatExponentialDecaySpec(float r2, float r3) {
            r1 = this;
            r1.<init>()
            r0 = 869711765(0x33d6bf95, float:1.0E-7)
            float r3 = java.lang.Math.abs(r3)
            float r3 = java.lang.Math.max(r0, r3)
            r1.absVelocityThreshold = r3
            r3 = 953267991(0x38d1b717, float:1.0E-4)
            float r2 = java.lang.Math.max(r3, r2)
            r3 = -1064933786(0xffffffffc0866666, float:-4.2)
            float r2 = r2 * r3
            r1.friction = r2
            return
    }

    public /* synthetic */ FloatExponentialDecaySpec(float r1, float r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            r2 = 1036831949(0x3dcccccd, float:0.1)
        Ld:
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getAbsVelocityThreshold() {
            r1 = this;
            float r0 = r1.absVelocityThreshold
            return r0
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public long getDurationNanos(float r3, float r4) {
            r2 = this;
            float r3 = r2.getAbsVelocityThreshold()
            float r4 = java.lang.Math.abs(r4)
            float r3 = r3 / r4
            double r3 = (double) r3
            double r3 = java.lang.Math.log(r3)
            float r3 = (float) r3
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r3 = r3 * r4
            float r4 = r2.friction
            float r3 = r3 / r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            return r3
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getTargetValue(float r6, float r7) {
            r5 = this;
            float r0 = java.lang.Math.abs(r7)
            float r1 = r5.getAbsVelocityThreshold()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Ld
            return r6
        Ld:
            float r0 = r5.getAbsVelocityThreshold()
            float r0 = r0 / r7
            float r0 = java.lang.Math.abs(r0)
            double r0 = (double) r0
            double r0 = java.lang.Math.log(r0)
            float r2 = r5.friction
            double r3 = (double) r2
            double r0 = r0 / r3
            r3 = 1000(0x3e8, float:1.401E-42)
            double r3 = (double) r3
            double r0 = r0 * r3
            float r3 = r7 / r2
            float r6 = r6 - r3
            float r7 = r7 / r2
            double r2 = (double) r2
            double r2 = r2 * r0
            r0 = 1148846080(0x447a0000, float:1000.0)
            double r0 = (double) r0
            double r2 = r2 / r0
            double r0 = java.lang.Math.exp(r2)
            float r0 = (float) r0
            float r7 = r7 * r0
            float r6 = r6 + r7
            return r6
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getValueFromNanos(long r3, float r5, float r6) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            float r0 = r2.friction
            float r1 = r6 / r0
            float r5 = r5 - r1
            float r6 = r6 / r0
            float r3 = (float) r3
            float r0 = r0 * r3
            r3 = 1148846080(0x447a0000, float:1000.0)
            float r0 = r0 / r3
            double r3 = (double) r0
            double r3 = java.lang.Math.exp(r3)
            float r3 = (float) r3
            float r6 = r6 * r3
            float r5 = r5 + r6
            return r5
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getVelocityFromNanos(long r3, float r5, float r6) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            float r3 = (float) r3
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r3 = r3 / r4
            float r4 = r2.friction
            float r3 = r3 * r4
            double r3 = (double) r3
            double r3 = java.lang.Math.exp(r3)
            float r3 = (float) r3
            float r6 = r6 * r3
            return r6
    }
}
