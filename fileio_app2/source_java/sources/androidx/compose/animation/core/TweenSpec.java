package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0016J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\b\b\u0001\u0010\u0015*\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00150\u0018H\u0016R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Landroidx/compose/animation/core/TweenSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "durationMillis", "", "delay", "easing", "Landroidx/compose/animation/core/Easing;", "(IILandroidx/compose/animation/core/Easing;)V", "getDelay", "()I", "getDurationMillis", "getEasing", "()Landroidx/compose/animation/core/Easing;", "equals", "", "other", "", "hashCode", "vectorize", "Landroidx/compose/animation/core/VectorizedTweenSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TweenSpec<T> implements androidx.compose.animation.core.DurationBasedAnimationSpec<T> {
    public static final int $stable = 0;
    private final int delay;
    private final int durationMillis;
    private final androidx.compose.animation.core.Easing easing;

    static {
            return
    }

    public TweenSpec() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public TweenSpec(int r1, int r2, androidx.compose.animation.core.Easing r3) {
            r0 = this;
            r0.<init>()
            r0.durationMillis = r1
            r0.delay = r2
            r0.easing = r3
            return
    }

    public /* synthetic */ TweenSpec(int r1, int r2, androidx.compose.animation.core.Easing r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L6
            r1 = 300(0x12c, float:4.2E-43)
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            r2 = 0
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L13
            androidx.compose.animation.core.Easing r3 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
        L13:
            r0.<init>(r1, r2, r3)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.animation.core.TweenSpec
            r1 = 0
            if (r0 == 0) goto L1e
            androidx.compose.animation.core.TweenSpec r4 = (androidx.compose.animation.core.TweenSpec) r4
            int r0 = r4.durationMillis
            int r2 = r3.durationMillis
            if (r0 != r2) goto L1e
            int r0 = r4.delay
            int r2 = r3.delay
            if (r0 != r2) goto L1e
            androidx.compose.animation.core.Easing r4 = r4.easing
            androidx.compose.animation.core.Easing r0 = r3.easing
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L1e
            r1 = 1
        L1e:
            return r1
    }

    public final int getDelay() {
            r1 = this;
            int r0 = r1.delay
            return r0
    }

    public final int getDurationMillis() {
            r1 = this;
            int r0 = r1.durationMillis
            return r0
    }

    public final androidx.compose.animation.core.Easing getEasing() {
            r1 = this;
            androidx.compose.animation.core.Easing r0 = r1.easing
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.durationMillis
            int r0 = r0 * 31
            androidx.compose.animation.core.Easing r1 = r2.easing
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.delay
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedTweenSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedTweenSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedFiniteAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedTweenSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r1 = (androidx.compose.animation.core.VectorizedFiniteAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedTweenSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r4) {
            r3 = this;
            androidx.compose.animation.core.VectorizedTweenSpec r4 = new androidx.compose.animation.core.VectorizedTweenSpec
            int r0 = r3.durationMillis
            int r1 = r3.delay
            androidx.compose.animation.core.Easing r2 = r3.easing
            r4.<init>(r0, r1, r2)
            return r4
    }
}
