package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J,\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0012\"\b\b\u0001\u0010\u0013*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00130\u0016H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/core/StartDelayAnimationSpec;", "T", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "startDelayNanos", "", "(Landroidx/compose/animation/core/AnimationSpec;J)V", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "getStartDelayNanos", "()J", "equals", "", "other", "", "hashCode", "", "vectorize", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StartDelayAnimationSpec<T> implements androidx.compose.animation.core.AnimationSpec<T> {
    private final androidx.compose.animation.core.AnimationSpec<T> animationSpec;
    private final long startDelayNanos;

    public StartDelayAnimationSpec(androidx.compose.animation.core.AnimationSpec<T> r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.animationSpec = r1
            r0.startDelayNanos = r2
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.animation.core.StartDelayAnimationSpec
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.animation.core.StartDelayAnimationSpec r7 = (androidx.compose.animation.core.StartDelayAnimationSpec) r7
            long r2 = r7.startDelayNanos
            long r4 = r6.startDelayNanos
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L1b
            androidx.compose.animation.core.AnimationSpec<T> r7 = r7.animationSpec
            androidx.compose.animation.core.AnimationSpec<T> r0 = r6.animationSpec
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r7 == 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }

    public final androidx.compose.animation.core.AnimationSpec<T> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.AnimationSpec<T> r0 = r1.animationSpec
            return r0
    }

    public final long getStartDelayNanos() {
            r2 = this;
            long r0 = r2.startDelayNanos
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.animation.core.AnimationSpec<T> r0 = r3.animationSpec
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.startDelayNanos
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedAnimationSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r4) {
            r3 = this;
            androidx.compose.animation.core.AnimationSpec<T> r0 = r3.animationSpec
            androidx.compose.animation.core.VectorizedAnimationSpec r4 = r0.vectorize(r4)
            androidx.compose.animation.core.StartDelayVectorizedAnimationSpec r0 = new androidx.compose.animation.core.StartDelayVectorizedAnimationSpec
            long r1 = r3.startDelayNanos
            r0.<init>(r4, r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r0 = (androidx.compose.animation.core.VectorizedAnimationSpec) r0
            return r0
    }
}
