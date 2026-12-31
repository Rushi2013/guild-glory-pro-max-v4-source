package androidx.compose.animation.core;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a1\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\fH\u0000\u001a9\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0004*\u00020\u0005*\b\u0012\u0004\u0012\u0002H\u00040\u00102\u0006\u0010\u0011\u001a\u0002H\u00042\u0006\u0010\u0012\u001a\u0002H\u00042\u0006\u0010\u0013\u001a\u0002H\u0004H\u0000¢\u0006\u0002\u0010\u0014\u001aA\u0010\u0015\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u0005*\b\u0012\u0004\u0012\u0002H\u00040\u00102\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u0002H\u00042\u0006\u0010\u0018\u001a\u0002H\u00042\u0006\u0010\u0019\u001a\u0002H\u0004H\u0000¢\u0006\u0002\u0010\u001a\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"InfiniteIterations", "", "createSpringAnimations", "Landroidx/compose/animation/core/Animations;", "V", "Landroidx/compose/animation/core/AnimationVector;", "visibilityThreshold", "dampingRatio", "", "stiffness", "(Landroidx/compose/animation/core/AnimationVector;FF)Landroidx/compose/animation/core/Animations;", "clampPlayTime", "", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "playTime", "getDurationMillis", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getValueFromMillis", "playTimeMillis", "start", "end", "startVelocity", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedAnimationSpecKt {
    private static final int InfiniteIterations = Integer.MAX_VALUE;

    public static final /* synthetic */ androidx.compose.animation.core.Animations access$createSpringAnimations(androidx.compose.animation.core.AnimationVector r0, float r1, float r2) {
            androidx.compose.animation.core.Animations r0 = createSpringAnimations(r0, r1, r2)
            return r0
    }

    public static final long clampPlayTime(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<?> r8, long r9) {
            int r0 = r8.getDelayMillis()
            long r0 = (long) r0
            long r2 = r9 - r0
            int r8 = r8.getDurationMillis()
            long r6 = (long) r8
            r4 = 0
            long r8 = kotlin.ranges.RangesKt.coerceIn(r2, r4, r6)
            return r8
    }

    private static final <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.Animations createSpringAnimations(V r1, float r2, float r3) {
            if (r1 == 0) goto La
            androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$1 r0 = new androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$1
            r0.<init>(r1, r2, r3)
            androidx.compose.animation.core.Animations r0 = (androidx.compose.animation.core.Animations) r0
            return r0
        La:
            androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$2 r1 = new androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$2
            r1.<init>(r2, r3)
            androidx.compose.animation.core.Animations r1 = (androidx.compose.animation.core.Animations) r1
            return r1
    }

    public static final <V extends androidx.compose.animation.core.AnimationVector> long getDurationMillis(androidx.compose.animation.core.VectorizedAnimationSpec<V> r0, V r1, V r2, V r3) {
            long r0 = r0.getDurationNanos(r1, r2, r3)
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r2
            return r0
    }

    public static final <V extends androidx.compose.animation.core.AnimationVector> V getValueFromMillis(androidx.compose.animation.core.VectorizedAnimationSpec<V> r8, long r9, V r11, V r12, V r13) {
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r9 * r0
            r2 = r8
            r5 = r11
            r6 = r12
            r7 = r13
            androidx.compose.animation.core.AnimationVector r8 = r2.getValueFromNanos(r3, r5, r6, r7)
            return r8
    }
}
