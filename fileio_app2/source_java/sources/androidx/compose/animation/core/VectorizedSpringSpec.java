package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B'\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\bB\u001f\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0019J.\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u001cJ.\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Landroidx/compose/animation/core/VectorizedSpringSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "dampingRatio", "", "stiffness", "visibilityThreshold", "(FFLandroidx/compose/animation/core/AnimationVector;)V", "anims", "Landroidx/compose/animation/core/Animations;", "(FFLandroidx/compose/animation/core/Animations;)V", "getDampingRatio", "()F", "isInfinite", "", "()Z", "getStiffness", "getDurationNanos", "", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getEndVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getValueFromNanos", "playTimeNanos", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedSpringSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> {
    public static final int $stable = 8;
    private final /* synthetic */ androidx.compose.animation.core.VectorizedFloatAnimationSpec<V> $$delegate_0;
    private final float dampingRatio;
    private final float stiffness;

    static {
            return
    }

    public VectorizedSpringSpec(float r1, float r2, V r3) {
            r0 = this;
            androidx.compose.animation.core.Animations r3 = androidx.compose.animation.core.VectorizedAnimationSpecKt.access$createSpringAnimations(r3, r1, r2)
            r0.<init>(r1, r2, r3)
            return
    }

    public /* synthetic */ VectorizedSpringSpec(float r1, float r2, androidx.compose.animation.core.AnimationVector r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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
            if (r4 == 0) goto L12
            r3 = 0
        L12:
            r0.<init>(r1, r2, r3)
            return
    }

    private VectorizedSpringSpec(float r1, float r2, androidx.compose.animation.core.Animations r3) {
            r0 = this;
            r0.<init>()
            r0.dampingRatio = r1
            r0.stiffness = r2
            androidx.compose.animation.core.VectorizedFloatAnimationSpec r1 = new androidx.compose.animation.core.VectorizedFloatAnimationSpec
            r1.<init>(r3)
            r0.$$delegate_0 = r1
            return
    }

    public final float getDampingRatio() {
            r1 = this;
            float r0 = r1.dampingRatio
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(V r2, V r3, V r4) {
            r1 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.$$delegate_0
            long r2 = r0.getDurationNanos(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getEndVelocity(V r2, V r3, V r4) {
            r1 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.$$delegate_0
            androidx.compose.animation.core.AnimationVector r2 = r0.getEndVelocity(r2, r3, r4)
            return r2
    }

    public final float getStiffness() {
            r1 = this;
            float r0 = r1.stiffness
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long r7, V r9, V r10, V r11) {
            r6 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r6.$$delegate_0
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.animation.core.AnimationVector r7 = r0.getValueFromNanos(r1, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r7, V r9, V r10, V r11) {
            r6 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r6.$$delegate_0
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.animation.core.AnimationVector r7 = r0.getVelocityFromNanos(r1, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public boolean isInfinite() {
            r1 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.$$delegate_0
            boolean r0 = r0.isInfinite()
            return r0
    }
}
