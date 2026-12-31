package androidx.compose.animation.core;
/* compiled from: FloatAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J(\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J(\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/core/FloatSpringSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "dampingRatio", "", "stiffness", "visibilityThreshold", "(FFF)V", "getDampingRatio", "()F", "spring", "Landroidx/compose/animation/core/SpringSimulation;", "getStiffness", "getDurationNanos", "", "initialValue", "targetValue", "initialVelocity", "getEndVelocity", "getValueFromNanos", "playTimeNanos", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatSpringSpec implements androidx.compose.animation.core.FloatAnimationSpec {
    public static final int $stable = 8;
    private final float dampingRatio;
    private final androidx.compose.animation.core.SpringSimulation spring;
    private final float stiffness;
    private final float visibilityThreshold;

    static {
            return
    }

    public FloatSpringSpec() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public FloatSpringSpec(float r2, float r3, float r4) {
            r1 = this;
            r1.<init>()
            r1.dampingRatio = r2
            r1.stiffness = r3
            r1.visibilityThreshold = r4
            androidx.compose.animation.core.SpringSimulation r4 = new androidx.compose.animation.core.SpringSimulation
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r0)
            r4.setDampingRatio(r2)
            r4.setStiffness(r3)
            r1.spring = r4
            return
    }

    public /* synthetic */ FloatSpringSpec(float r1, float r2, float r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            r2 = 1153138688(0x44bb8000, float:1500.0)
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L14
            r3 = 1008981770(0x3c23d70a, float:0.01)
        L14:
            r0.<init>(r1, r2, r3)
            return
    }

    public final float getDampingRatio() {
            r1 = this;
            float r0 = r1.dampingRatio
            return r0
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public long getDurationNanos(float r3, float r4, float r5) {
            r2 = this;
            androidx.compose.animation.core.SpringSimulation r0 = r2.spring
            float r0 = r0.getStiffness()
            androidx.compose.animation.core.SpringSimulation r1 = r2.spring
            float r1 = r1.getDampingRatio()
            float r3 = r3 - r4
            float r4 = r2.visibilityThreshold
            float r3 = r3 / r4
            float r5 = r5 / r4
            r4 = 1065353216(0x3f800000, float:1.0)
            long r3 = androidx.compose.animation.core.SpringEstimationKt.estimateAnimationDurationMillis(r0, r1, r5, r3, r4)
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            return r3
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getEndVelocity(float r1, float r2, float r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    public final float getStiffness() {
            r1 = this;
            float r0 = r1.stiffness
            return r0
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getValueFromNanos(long r3, float r5, float r6, float r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            androidx.compose.animation.core.SpringSimulation r0 = r2.spring
            r0.setFinalPosition(r6)
            androidx.compose.animation.core.SpringSimulation r6 = r2.spring
            long r3 = r6.m170updateValuesIJZedt4$animation_core_release(r5, r7, r3)
            float r3 = androidx.compose.animation.core.Motion.m164getValueimpl(r3)
            return r3
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getVelocityFromNanos(long r3, float r5, float r6, float r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            androidx.compose.animation.core.SpringSimulation r0 = r2.spring
            r0.setFinalPosition(r6)
            androidx.compose.animation.core.SpringSimulation r6 = r2.spring
            long r3 = r6.m170updateValuesIJZedt4$animation_core_release(r5, r7, r3)
            float r3 = androidx.compose.animation.core.Motion.m165getVelocityimpl(r3)
            return r3
    }
}
