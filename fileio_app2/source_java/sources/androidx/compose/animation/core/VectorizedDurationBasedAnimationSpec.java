package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J%\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "delayMillis", "", "getDelayMillis", "()I", "durationMillis", "getDurationMillis", "getDurationNanos", "", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface VectorizedDurationBasedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> extends androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> {

    /* compiled from: VectorizedAnimationSpec.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static <V extends androidx.compose.animation.core.AnimationVector> long getDurationNanos(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> r0, V r1, V r2, V r3) {
                long r0 = androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec.access$getDurationNanos$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static <V extends androidx.compose.animation.core.AnimationVector> V getEndVelocity(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> r0, V r1, V r2, V r3) {
                androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec.access$getEndVelocity$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static <V extends androidx.compose.animation.core.AnimationVector> boolean isInfinite(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> r0) {
                boolean r0 = androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec.access$isInfinite$jd(r0)
                return r0
        }
    }

    static /* synthetic */ long access$getDurationNanos$jd(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r0, androidx.compose.animation.core.AnimationVector r1, androidx.compose.animation.core.AnimationVector r2, androidx.compose.animation.core.AnimationVector r3) {
            long r0 = super.getDurationNanos(r1, r2, r3)
            return r0
    }

    static /* synthetic */ androidx.compose.animation.core.AnimationVector access$getEndVelocity$jd(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r0, androidx.compose.animation.core.AnimationVector r1, androidx.compose.animation.core.AnimationVector r2, androidx.compose.animation.core.AnimationVector r3) {
            androidx.compose.animation.core.AnimationVector r0 = super.getEndVelocity(r1, r2, r3)
            return r0
    }

    static /* synthetic */ boolean access$isInfinite$jd(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r0) {
            boolean r0 = super.isInfinite()
            return r0
    }

    int getDelayMillis();

    int getDurationMillis();

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    default long getDurationNanos(V r3, V r4, V r5) {
            r2 = this;
            int r3 = r2.getDelayMillis()
            int r4 = r2.getDurationMillis()
            int r3 = r3 + r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            return r3
    }
}
