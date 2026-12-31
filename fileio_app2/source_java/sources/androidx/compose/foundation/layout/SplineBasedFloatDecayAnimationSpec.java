package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J \u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)V", "absVelocityThreshold", "", "getAbsVelocityThreshold", "()F", "magicPhysicalCoefficient", "flingDistance", "velocity", "getDurationNanos", "", "initialValue", "initialVelocity", "getSplineDeceleration", "", "getTargetValue", "getValueFromNanos", "playTimeNanos", "getVelocityFromNanos", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SplineBasedFloatDecayAnimationSpec implements androidx.compose.animation.core.FloatDecayAnimationSpec {
    private final float magicPhysicalCoefficient;

    public SplineBasedFloatDecayAnimationSpec(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            r1.<init>()
            r0 = 1136724797(0x43c10b3d, float:386.0878)
            float r2 = r2.getDensity()
            float r2 = r2 * r0
            r0 = 1126170624(0x43200000, float:160.0)
            float r2 = r2 * r0
            r0 = 1062668861(0x3f570a3d, float:0.84)
            float r2 = r2 * r0
            r1.magicPhysicalCoefficient = r2
            return
    }

    private final double getSplineDeceleration(float r4) {
            r3 = this;
            androidx.compose.foundation.layout.AndroidFlingSpline r0 = androidx.compose.foundation.layout.AndroidFlingSpline.INSTANCE
            float r1 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.access$getPlatformFlingScrollFriction$p()
            float r2 = r3.magicPhysicalCoefficient
            float r1 = r1 * r2
            double r0 = r0.deceleration(r4, r1)
            return r0
    }

    public final float flingDistance(float r9) {
            r8 = this;
            double r0 = r8.getSplineDeceleration(r9)
            float r2 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.access$getPlatformFlingScrollFriction$p()
            float r3 = r8.magicPhysicalCoefficient
            float r2 = r2 * r3
            double r2 = (double) r2
            double r4 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.access$getDecelerationRate$p()
            double r6 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.access$getDecelMinusOne$p()
            double r4 = r4 / r6
            double r4 = r4 * r0
            double r0 = java.lang.Math.exp(r4)
            double r2 = r2 * r0
            float r0 = (float) r2
            float r9 = java.lang.Math.signum(r9)
            float r0 = r0 * r9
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
            double r3 = r2.getSplineDeceleration(r4)
            double r0 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.access$getDecelMinusOne$p()
            double r3 = r3 / r0
            double r3 = java.lang.Math.exp(r3)
            r0 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r3 = r3 * r0
            long r3 = (long) r3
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
    public float getValueFromNanos(long r5, float r7, float r8) {
            r4 = this;
            r0 = 0
            long r0 = r4.getDurationNanos(r0, r8)
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lf
            float r5 = (float) r5
            float r6 = (float) r0
            float r5 = r5 / r6
            goto L11
        Lf:
            r5 = 1065353216(0x3f800000, float:1.0)
        L11:
            float r6 = r4.flingDistance(r8)
            androidx.compose.foundation.layout.AndroidFlingSpline r8 = androidx.compose.foundation.layout.AndroidFlingSpline.INSTANCE
            long r0 = r8.m551flingPositionLfoxSSI(r5)
            float r5 = androidx.compose.foundation.layout.AndroidFlingSpline.FlingResult.m556getDistanceCoefficientimpl(r0)
            float r6 = r6 * r5
            float r7 = r7 + r6
            return r7
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getVelocityFromNanos(long r5, float r7, float r8) {
            r4 = this;
            r7 = 0
            long r0 = r4.getDurationNanos(r7, r8)
            r2 = 0
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 <= 0) goto Lf
            float r5 = (float) r5
            float r6 = (float) r0
            float r5 = r5 / r6
            goto L11
        Lf:
            r5 = 1065353216(0x3f800000, float:1.0)
        L11:
            float r6 = r4.flingDistance(r8)
            androidx.compose.foundation.layout.AndroidFlingSpline r7 = androidx.compose.foundation.layout.AndroidFlingSpline.INSTANCE
            long r7 = r7.m551flingPositionLfoxSSI(r5)
            float r5 = androidx.compose.foundation.layout.AndroidFlingSpline.FlingResult.m557getVelocityCoefficientimpl(r7)
            float r5 = r5 * r6
            float r6 = (float) r0
            float r5 = r5 / r6
            r6 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r5 = r5 * r6
            return r5
    }
}
