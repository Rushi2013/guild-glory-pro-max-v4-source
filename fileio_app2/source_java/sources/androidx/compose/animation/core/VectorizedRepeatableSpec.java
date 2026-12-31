package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B'\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ%\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J-\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ-\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J-\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/animation/core/VectorizedRepeatableSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "iterations", "", "animation", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "repeatMode", "Landroidx/compose/animation/core/RepeatMode;", "(ILandroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;)V", "initialStartOffset", "Landroidx/compose/animation/core/StartOffset;", "(ILandroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "durationNanos", "", "getDurationNanos$animation_core_release", "()J", "initialOffsetNanos", "getDurationNanos", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getValueFromNanos", "playTimeNanos", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "repetitionPlayTimeNanos", "repetitionStartVelocity", "start", "startVelocity", "end", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedRepeatableSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> animation;
    private final long durationNanos;
    private final long initialOffsetNanos;
    private final int iterations;
    private final androidx.compose.animation.core.RepeatMode repeatMode;

    static {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the constructor that accepts start offset.")
    public /* synthetic */ VectorizedRepeatableSpec(int r11, androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r12, androidx.compose.animation.core.RepeatMode r13) {
            r10 = this;
            r0 = 2
            r1 = 0
            r2 = 0
            long r7 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r2, r2, r0, r1)
            r9 = 0
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r3.<init>(r4, r5, r6, r7, r9)
            return
    }

    public /* synthetic */ VectorizedRepeatableSpec(int r1, androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r2, androidx.compose.animation.core.RepeatMode r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r3 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r0.<init>(r1, r2, r3)
            return
    }

    private VectorizedRepeatableSpec(int r3, androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> r4, androidx.compose.animation.core.RepeatMode r5, long r6) {
            r2 = this;
            r2.<init>()
            r2.iterations = r3
            r2.animation = r4
            r2.repeatMode = r5
            r5 = 1
            if (r3 < r5) goto L20
            int r3 = r4.getDelayMillis()
            int r4 = r4.getDurationMillis()
            int r3 = r3 + r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            r2.durationNanos = r3
            long r6 = r6 * r0
            r2.initialOffsetNanos = r6
            return
        L20:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Iterations count can't be less than 1"
            r3.<init>(r4)
            throw r3
    }

    public /* synthetic */ VectorizedRepeatableSpec(int r8, androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r9, androidx.compose.animation.core.RepeatMode r10, long r11, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 4
            if (r14 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r10 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r3 = r10
            r10 = r13 & 8
            if (r10 == 0) goto L12
            r10 = 2
            r11 = 0
            r12 = 0
            long r11 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r12, r12, r10, r11)
        L12:
            r4 = r11
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r6)
            return
    }

    public /* synthetic */ VectorizedRepeatableSpec(int r1, androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r2, androidx.compose.animation.core.RepeatMode r3, long r4, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    private final long repetitionPlayTimeNanos(long r9) {
            r8 = this;
            long r0 = r8.initialOffsetNanos
            long r2 = r9 + r0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto Lb
            return r4
        Lb:
            long r9 = r9 + r0
            long r0 = r8.durationNanos
            long r0 = r9 / r0
            int r2 = r8.iterations
            long r2 = (long) r2
            r6 = 1
            long r2 = r2 - r6
            long r0 = java.lang.Math.min(r0, r2)
            androidx.compose.animation.core.RepeatMode r2 = r8.repeatMode
            androidx.compose.animation.core.RepeatMode r3 = androidx.compose.animation.core.RepeatMode.Restart
            if (r2 == r3) goto L2f
            r2 = 2
            long r2 = (long) r2
            long r2 = r0 % r2
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L29
            goto L2f
        L29:
            long r0 = r0 + r6
            long r2 = r8.durationNanos
            long r0 = r0 * r2
            long r0 = r0 - r9
            return r0
        L2f:
            long r2 = r8.durationNanos
            long r0 = r0 * r2
            long r9 = r9 - r0
            return r9
    }

    private final V repetitionStartVelocity(long r11, V r13, V r14, V r15) {
            r10 = this;
            long r0 = r10.initialOffsetNanos
            long r11 = r11 + r0
            long r2 = r10.durationNanos
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto L13
            long r5 = r2 - r0
            r4 = r10
            r7 = r13
            r8 = r14
            r9 = r15
            androidx.compose.animation.core.AnimationVector r14 = r4.getVelocityFromNanos(r5, r7, r8, r9)
        L13:
            return r14
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(V r3, V r4, V r5) {
            r2 = this;
            int r3 = r2.iterations
            long r3 = (long) r3
            long r0 = r2.durationNanos
            long r3 = r3 * r0
            long r0 = r2.initialOffsetNanos
            long r3 = r3 - r0
            return r3
    }

    public final long getDurationNanos$animation_core_release() {
            r2 = this;
            long r0 = r2.durationNanos
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long r10, V r12, V r13, V r14) {
            r9 = this;
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r9.animation
            long r1 = r9.repetitionPlayTimeNanos(r10)
            r3 = r9
            r4 = r10
            r6 = r12
            r7 = r14
            r8 = r13
            androidx.compose.animation.core.AnimationVector r5 = r3.repetitionStartVelocity(r4, r6, r7, r8)
            r3 = r12
            r4 = r13
            androidx.compose.animation.core.AnimationVector r10 = r0.getValueFromNanos(r1, r3, r4, r5)
            return r10
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r10, V r12, V r13, V r14) {
            r9 = this;
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r9.animation
            long r1 = r9.repetitionPlayTimeNanos(r10)
            r3 = r9
            r4 = r10
            r6 = r12
            r7 = r14
            r8 = r13
            androidx.compose.animation.core.AnimationVector r5 = r3.repetitionStartVelocity(r4, r6, r7, r8)
            r3 = r12
            r4 = r13
            androidx.compose.animation.core.AnimationVector r10 = r0.getVelocityFromNanos(r1, r3, r4, r5)
            return r10
    }
}
