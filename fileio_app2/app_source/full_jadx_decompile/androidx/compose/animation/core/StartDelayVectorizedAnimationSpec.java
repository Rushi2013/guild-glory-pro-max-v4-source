package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J%\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J-\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J-\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Landroidx/compose/animation/core/StartDelayVectorizedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "vectorizedAnimationSpec", "startDelayNanos", "", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;J)V", "isInfinite", "", "()Z", "getStartDelayNanos", "()J", "getVectorizedAnimationSpec", "()Landroidx/compose/animation/core/VectorizedAnimationSpec;", "equals", "other", "", "getDurationNanos", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getValueFromNanos", "playTimeNanos", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "hashCode", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StartDelayVectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedAnimationSpec<V> {
    private final long startDelayNanos;
    private final androidx.compose.animation.core.VectorizedAnimationSpec<V> vectorizedAnimationSpec;

    public StartDelayVectorizedAnimationSpec(androidx.compose.animation.core.VectorizedAnimationSpec<V> r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.vectorizedAnimationSpec = r1
            r0.startDelayNanos = r2
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.animation.core.StartDelayVectorizedAnimationSpec
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.animation.core.StartDelayVectorizedAnimationSpec r7 = (androidx.compose.animation.core.StartDelayVectorizedAnimationSpec) r7
            long r2 = r7.startDelayNanos
            long r4 = r6.startDelayNanos
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L1b
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r7 = r7.vectorizedAnimationSpec
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r6.vectorizedAnimationSpec
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r7 == 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(V r3, V r4, V r5) {
            r2 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r2.vectorizedAnimationSpec
            long r3 = r0.getDurationNanos(r3, r4, r5)
            long r0 = r2.startDelayNanos
            long r3 = r3 + r0
            return r3
    }

    public final long getStartDelayNanos() {
            r2 = this;
            long r0 = r2.startDelayNanos
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long r10, V r12, V r13, V r14) {
            r9 = this;
            long r0 = r9.startDelayNanos
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            goto L12
        L7:
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r3 = r9.vectorizedAnimationSpec
            long r4 = r10 - r0
            r6 = r12
            r7 = r13
            r8 = r14
            androidx.compose.animation.core.AnimationVector r12 = r3.getValueFromNanos(r4, r6, r7, r8)
        L12:
            return r12
    }

    public final androidx.compose.animation.core.VectorizedAnimationSpec<V> getVectorizedAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.vectorizedAnimationSpec
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r10, V r12, V r13, V r14) {
            r9 = this;
            long r0 = r9.startDelayNanos
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            goto L12
        L7:
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r3 = r9.vectorizedAnimationSpec
            long r4 = r10 - r0
            r6 = r12
            r7 = r13
            r8 = r14
            androidx.compose.animation.core.AnimationVector r14 = r3.getVelocityFromNanos(r4, r6, r7, r8)
        L12:
            return r14
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r3.vectorizedAnimationSpec
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.startDelayNanos
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public boolean isInfinite() {
            r1 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.vectorizedAnimationSpec
            boolean r0 = r0.isInfinite()
            return r0
    }
}
