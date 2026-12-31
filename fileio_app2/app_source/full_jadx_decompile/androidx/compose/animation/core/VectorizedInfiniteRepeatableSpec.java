package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001f\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ%\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J-\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ-\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002J-\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/animation/core/VectorizedInfiniteRepeatableSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "animation", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "repeatMode", "Landroidx/compose/animation/core/RepeatMode;", "(Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;)V", "initialStartOffset", "Landroidx/compose/animation/core/StartOffset;", "(Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "durationNanos", "", "getDurationNanos$animation_core_release", "()J", "initialOffsetNanos", "isInfinite", "", "()Z", "getDurationNanos", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getValueFromNanos", "playTimeNanos", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "repetitionPlayTimeNanos", "repetitionStartVelocity", "start", "startVelocity", "end", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedInfiniteRepeatableSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedAnimationSpec<V> {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> animation;
    private final long durationNanos;
    private final long initialOffsetNanos;
    private final androidx.compose.animation.core.RepeatMode repeatMode;

    static {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the constructor that accepts start offset.")
    public /* synthetic */ VectorizedInfiniteRepeatableSpec(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r10, androidx.compose.animation.core.RepeatMode r11) {
            r9 = this;
            r0 = 2
            r1 = 0
            r2 = 0
            long r6 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r2, r2, r0, r1)
            r8 = 0
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r8)
            return
    }

    public /* synthetic */ VectorizedInfiniteRepeatableSpec(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1, androidx.compose.animation.core.RepeatMode r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r2 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r0.<init>(r1, r2)
            return
    }

    private VectorizedInfiniteRepeatableSpec(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> r3, androidx.compose.animation.core.RepeatMode r4, long r5) {
            r2 = this;
            r2.<init>()
            r2.animation = r3
            r2.repeatMode = r4
            int r4 = r3.getDelayMillis()
            int r3 = r3.getDurationMillis()
            int r4 = r4 + r3
            long r3 = (long) r4
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            r2.durationNanos = r3
            long r5 = r5 * r0
            r2.initialOffsetNanos = r5
            return
    }

    public /* synthetic */ VectorizedInfiniteRepeatableSpec(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r7, androidx.compose.animation.core.RepeatMode r8, long r9, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 2
            if (r12 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r8 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r2 = r8
            r8 = r11 & 4
            if (r8 == 0) goto L12
            r8 = 0
            r9 = 0
            r10 = 2
            long r9 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r9, r9, r10, r8)
        L12:
            r3 = r9
            r5 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r5)
            return
    }

    public /* synthetic */ VectorizedInfiniteRepeatableSpec(androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1, androidx.compose.animation.core.RepeatMode r2, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private final long repetitionPlayTimeNanos(long r7) {
            r6 = this;
            long r0 = r6.initialOffsetNanos
            long r2 = r7 + r0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto Lb
            return r4
        Lb:
            long r7 = r7 + r0
            long r0 = r6.durationNanos
            long r0 = r7 / r0
            androidx.compose.animation.core.RepeatMode r2 = r6.repeatMode
            androidx.compose.animation.core.RepeatMode r3 = androidx.compose.animation.core.RepeatMode.Restart
            if (r2 == r3) goto L27
            r2 = 2
            long r2 = (long) r2
            long r2 = r0 % r2
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1f
            goto L27
        L1f:
            r2 = 1
            long r0 = r0 + r2
            long r2 = r6.durationNanos
            long r0 = r0 * r2
            long r0 = r0 - r7
            return r0
        L27:
            long r2 = r6.durationNanos
            long r0 = r0 * r2
            long r7 = r7 - r0
            return r7
    }

    private final V repetitionStartVelocity(long r11, V r13, V r14, V r15) {
            r10 = this;
            long r0 = r10.initialOffsetNanos
            long r11 = r11 + r0
            long r2 = r10.durationNanos
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto L14
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r4 = r10.animation
            long r5 = r2 - r0
            r7 = r13
            r8 = r15
            r9 = r14
            androidx.compose.animation.core.AnimationVector r14 = r4.getVelocityFromNanos(r5, r7, r8, r9)
        L14:
            return r14
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(V r1, V r2, V r3) {
            r0 = this;
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r1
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

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public boolean isInfinite() {
            r1 = this;
            r0 = 1
            return r0
    }
}
