package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J,\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\b\b\u0001\u0010\u0016*\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00160\u0019H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/SpringSpec;", "T", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "dampingRatio", "", "stiffness", "visibilityThreshold", "(FFLjava/lang/Object;)V", "getDampingRatio", "()F", "getStiffness", "getVisibilityThreshold", "()Ljava/lang/Object;", "Ljava/lang/Object;", "equals", "", "other", "", "hashCode", "", "vectorize", "Landroidx/compose/animation/core/VectorizedSpringSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SpringSpec<T> implements androidx.compose.animation.core.FiniteAnimationSpec<T> {
    public static final int $stable = 0;
    private final float dampingRatio;
    private final float stiffness;
    private final T visibilityThreshold;

    static {
            return
    }

    public SpringSpec() {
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

    public SpringSpec(float r1, float r2, T r3) {
            r0 = this;
            r0.<init>()
            r0.dampingRatio = r1
            r0.stiffness = r2
            r0.visibilityThreshold = r3
            return
    }

    public /* synthetic */ SpringSpec(float r1, float r2, java.lang.Object r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.animation.core.SpringSpec
            r1 = 0
            if (r0 == 0) goto L22
            androidx.compose.animation.core.SpringSpec r4 = (androidx.compose.animation.core.SpringSpec) r4
            float r0 = r4.dampingRatio
            float r2 = r3.dampingRatio
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L22
            float r0 = r4.stiffness
            float r2 = r3.stiffness
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L22
            T r4 = r4.visibilityThreshold
            T r0 = r3.visibilityThreshold
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L22
            r1 = 1
        L22:
            return r1
    }

    public final float getDampingRatio() {
            r1 = this;
            float r0 = r1.dampingRatio
            return r0
    }

    public final float getStiffness() {
            r1 = this;
            float r0 = r1.stiffness
            return r0
    }

    public final T getVisibilityThreshold() {
            r1 = this;
            T r0 = r1.visibilityThreshold
            return r0
    }

    public int hashCode() {
            r2 = this;
            T r0 = r2.visibilityThreshold
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            int r0 = r0 * 31
            float r1 = r2.dampingRatio
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.stiffness
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedSpringSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedFiniteAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedSpringSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r1 = (androidx.compose.animation.core.VectorizedFiniteAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedSpringSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r5) {
            r4 = this;
            androidx.compose.animation.core.VectorizedSpringSpec r0 = new androidx.compose.animation.core.VectorizedSpringSpec
            float r1 = r4.dampingRatio
            float r2 = r4.stiffness
            T r3 = r4.visibilityThreshold
            androidx.compose.animation.core.AnimationVector r5 = androidx.compose.animation.core.AnimationSpecKt.access$convert(r5, r3)
            r0.<init>(r1, r2, r5)
            return r0
    }
}
