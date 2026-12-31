package androidx.compose.animation.core;
/* compiled from: FloatAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J \u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J(\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J(\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J,\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u000e0\u0011H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/FloatAnimationSpec;", "Landroidx/compose/animation/core/AnimationSpec;", "", "getDurationNanos", "", "initialValue", "targetValue", "initialVelocity", "getEndVelocity", "getValueFromNanos", "playTimeNanos", "getVelocityFromNanos", "vectorize", "Landroidx/compose/animation/core/VectorizedFloatAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface FloatAnimationSpec extends androidx.compose.animation.core.AnimationSpec<java.lang.Float> {

    /* compiled from: FloatAnimationSpec.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static float getEndVelocity(androidx.compose.animation.core.FloatAnimationSpec r0, float r1, float r2, float r3) {
                float r0 = androidx.compose.animation.core.FloatAnimationSpec.access$getEndVelocity$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedFloatAnimationSpec<V> vectorize(androidx.compose.animation.core.FloatAnimationSpec r0, androidx.compose.animation.core.TwoWayConverter<java.lang.Float, V> r1) {
                androidx.compose.animation.core.VectorizedFloatAnimationSpec r0 = androidx.compose.animation.core.FloatAnimationSpec.access$vectorize$jd(r0, r1)
                return r0
        }
    }

    static /* synthetic */ float access$getEndVelocity$jd(androidx.compose.animation.core.FloatAnimationSpec r0, float r1, float r2, float r3) {
            float r0 = super.getEndVelocity(r1, r2, r3)
            return r0
    }

    static /* synthetic */ androidx.compose.animation.core.VectorizedFloatAnimationSpec access$vectorize$jd(androidx.compose.animation.core.FloatAnimationSpec r0, androidx.compose.animation.core.TwoWayConverter r1) {
            androidx.compose.animation.core.VectorizedFloatAnimationSpec r0 = super.vectorize(r1)
            return r0
    }

    long getDurationNanos(float r1, float r2, float r3);

    default float getEndVelocity(float r7, float r8, float r9) {
            r6 = this;
            long r1 = r6.getDurationNanos(r7, r8, r9)
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            float r7 = r0.getVelocityFromNanos(r1, r3, r4, r5)
            return r7
    }

    float getValueFromNanos(long r1, float r3, float r4, float r5);

    float getVelocityFromNanos(long r1, float r3, float r4, float r5);

    @Override // androidx.compose.animation.core.AnimationSpec
    /* bridge */ /* synthetic */ default androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    default <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedFloatAnimationSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<java.lang.Float, V> r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec r1 = new androidx.compose.animation.core.VectorizedFloatAnimationSpec
            r1.<init>(r0)
            return r1
    }
}
