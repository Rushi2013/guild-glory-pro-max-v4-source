package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\b\u0017\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J,\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\b\b\u0001\u0010\u001a*\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u001a0\u001dH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "T", "Landroidx/compose/animation/core/AnimationSpec;", "animation", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "repeatMode", "Landroidx/compose/animation/core/RepeatMode;", "(Landroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;)V", "initialStartOffset", "Landroidx/compose/animation/core/StartOffset;", "(Landroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnimation", "()Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "getInitialStartOffset-Rmkjzm4", "()J", "J", "getRepeatMode", "()Landroidx/compose/animation/core/RepeatMode;", "equals", "", "other", "", "hashCode", "", "vectorize", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InfiniteRepeatableSpec<T> implements androidx.compose.animation.core.AnimationSpec<T> {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.DurationBasedAnimationSpec<T> animation;
    private final long initialStartOffset;
    private final androidx.compose.animation.core.RepeatMode repeatMode;

    static {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "This constructor has been deprecated")
    public /* synthetic */ InfiniteRepeatableSpec(androidx.compose.animation.core.DurationBasedAnimationSpec r10, androidx.compose.animation.core.RepeatMode r11) {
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

    public /* synthetic */ InfiniteRepeatableSpec(androidx.compose.animation.core.DurationBasedAnimationSpec r1, androidx.compose.animation.core.RepeatMode r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r2 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r0.<init>(r1, r2)
            return
    }

    private InfiniteRepeatableSpec(androidx.compose.animation.core.DurationBasedAnimationSpec<T> r1, androidx.compose.animation.core.RepeatMode r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.animation = r1
            r0.repeatMode = r2
            r0.initialStartOffset = r3
            return
    }

    public /* synthetic */ InfiniteRepeatableSpec(androidx.compose.animation.core.DurationBasedAnimationSpec r7, androidx.compose.animation.core.RepeatMode r8, long r9, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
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

    public /* synthetic */ InfiniteRepeatableSpec(androidx.compose.animation.core.DurationBasedAnimationSpec r1, androidx.compose.animation.core.RepeatMode r2, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.animation.core.InfiniteRepeatableSpec
            r1 = 0
            if (r0 == 0) goto L22
            androidx.compose.animation.core.InfiniteRepeatableSpec r7 = (androidx.compose.animation.core.InfiniteRepeatableSpec) r7
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r7.animation
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r2 = r6.animation
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L22
            androidx.compose.animation.core.RepeatMode r0 = r7.repeatMode
            androidx.compose.animation.core.RepeatMode r2 = r6.repeatMode
            if (r0 != r2) goto L22
            long r2 = r7.initialStartOffset
            long r4 = r6.initialStartOffset
            boolean r7 = androidx.compose.animation.core.StartOffset.m176equalsimpl0(r2, r4)
            if (r7 == 0) goto L22
            r1 = 1
        L22:
            return r1
    }

    public final androidx.compose.animation.core.DurationBasedAnimationSpec<T> getAnimation() {
            r1 = this;
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r1.animation
            return r0
    }

    /* renamed from: getInitialStartOffset-Rmkjzm4  reason: not valid java name */
    public final long m154getInitialStartOffsetRmkjzm4() {
            r2 = this;
            long r0 = r2.initialStartOffset
            return r0
    }

    public final androidx.compose.animation.core.RepeatMode getRepeatMode() {
            r1 = this;
            androidx.compose.animation.core.RepeatMode r0 = r1.repeatMode
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r3.animation
            int r0 = r0.hashCode()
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
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedAnimationSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r8) {
            r7 = this;
            androidx.compose.animation.core.VectorizedInfiniteRepeatableSpec r6 = new androidx.compose.animation.core.VectorizedInfiniteRepeatableSpec
            androidx.compose.animation.core.DurationBasedAnimationSpec<T> r0 = r7.animation
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = r0.vectorize(r8)
            androidx.compose.animation.core.RepeatMode r2 = r7.repeatMode
            long r3 = r7.initialStartOffset
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r5)
            androidx.compose.animation.core.VectorizedAnimationSpec r6 = (androidx.compose.animation.core.VectorizedAnimationSpec) r6
            return r6
    }
}
