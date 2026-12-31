package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0016J,\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001c\"\b\b\u0001\u0010\u001d*\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u001d0 H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\n\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/animation/core/RepeatableSpec;", "T", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "iterations", "", "animation", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "repeatMode", "Landroidx/compose/animation/core/RepeatMode;", "(ILandroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;)V", "initialStartOffset", "Landroidx/compose/animation/core/StartOffset;", "(ILandroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnimation", "()Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "getInitialStartOffset-Rmkjzm4", "()J", "J", "getIterations", "()I", "getRepeatMode", "()Landroidx/compose/animation/core/RepeatMode;", "equals", "", "other", "", "hashCode", "vectorize", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RepeatableSpec<T> implements androidx.compose.animation.core.FiniteAnimationSpec<T> {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.DurationBasedAnimationSpec<T> animation;
    private final long initialStartOffset;
    private final int iterations;
    private final androidx.compose.animation.core.RepeatMode repeatMode;

    static {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "This constructor has been deprecated")
    public /* synthetic */ RepeatableSpec(int r11, androidx.compose.animation.core.DurationBasedAnimationSpec r12, androidx.compose.animation.core.RepeatMode r13) {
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

    public /* synthetic */ RepeatableSpec(int r1, androidx.compose.animation.core.DurationBasedAnimationSpec r2, androidx.compose.animation.core.RepeatMode r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r3 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r0.<init>(r1, r2, r3)
            return
    }

    private RepeatableSpec(int r1, androidx.compose.animation.core.DurationBasedAnimationSpec<T> r2, androidx.compose.animation.core.RepeatMode r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.iterations = r1
            r0.animation = r2
            r0.repeatMode = r3
            r0.initialStartOffset = r4
            return
    }

    public /* synthetic */ RepeatableSpec(int r8, androidx.compose.animation.core.DurationBasedAnimationSpec r9, androidx.compose.animation.core.RepeatMode r10, long r11, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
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

    public /* synthetic */ RepeatableSpec(int r1, androidx.compose.animation.core.DurationBasedAnimationSpec r2, androidx.compose.animation.core.RepeatMode r3, long r4, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.animation.core.RepeatableSpec
            r1 = 0
            if (r0 == 0) goto L28
            androidx.compose.animation.core.RepeatableSpec r7 = (androidx.compose.animation.core.RepeatableSpec) r7
            int r0 = r7.iterations
            int r2 = r6.iterations
            if (r0 != r2) goto L28
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r7.animation
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r2 = r6.animation
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L28
            androidx.compose.animation.core.RepeatMode r0 = r7.repeatMode
            androidx.compose.animation.core.RepeatMode r2 = r6.repeatMode
            if (r0 != r2) goto L28
            long r2 = r7.initialStartOffset
            long r4 = r6.initialStartOffset
            boolean r7 = androidx.compose.animation.core.StartOffset.m176equalsimpl0(r2, r4)
            if (r7 == 0) goto L28
            r1 = 1
        L28:
            return r1
    }

    public final androidx.compose.animation.core.DurationBasedAnimationSpec<T> getAnimation() {
            r1 = this;
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r1.animation
            return r0
    }

    /* renamed from: getInitialStartOffset-Rmkjzm4  reason: not valid java name */
    public final long m169getInitialStartOffsetRmkjzm4() {
            r2 = this;
            long r0 = r2.initialStartOffset
            return r0
    }

    public final int getIterations() {
            r1 = this;
            int r0 = r1.iterations
            return r0
    }

    public final androidx.compose.animation.core.RepeatMode getRepeatMode() {
            r1 = this;
            androidx.compose.animation.core.RepeatMode r0 = r1.repeatMode
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.iterations
            int r0 = r0 * 31
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r1 = r3.animation
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.core.RepeatMode r1 = r3.repeatMode
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.initialStartOffset
            int r1 = androidx.compose.animation.core.StartOffset.m179hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r9) {
            r8 = this;
            androidx.compose.animation.core.VectorizedRepeatableSpec r7 = new androidx.compose.animation.core.VectorizedRepeatableSpec
            int r1 = r8.iterations
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r8.animation
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r2 = r0.vectorize(r9)
            androidx.compose.animation.core.RepeatMode r3 = r8.repeatMode
            long r4 = r8.initialStartOffset
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r6)
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r7 = (androidx.compose.animation.core.VectorizedFiniteAnimationSpec) r7
            return r7
    }
}
