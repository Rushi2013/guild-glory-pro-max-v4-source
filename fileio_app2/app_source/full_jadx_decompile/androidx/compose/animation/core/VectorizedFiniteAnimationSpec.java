package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "isInfinite", "", "()Z", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface VectorizedFiniteAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> extends androidx.compose.animation.core.VectorizedAnimationSpec<V> {

    /* compiled from: VectorizedAnimationSpec.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static <V extends androidx.compose.animation.core.AnimationVector> V getEndVelocity(androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> r0, V r1, V r2, V r3) {
                androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.VectorizedFiniteAnimationSpec.access$getEndVelocity$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static <V extends androidx.compose.animation.core.AnimationVector> boolean isInfinite(androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> r0) {
                boolean r0 = androidx.compose.animation.core.VectorizedFiniteAnimationSpec.access$isInfinite$jd(r0)
                return r0
        }
    }

    static /* synthetic */ androidx.compose.animation.core.AnimationVector access$getEndVelocity$jd(androidx.compose.animation.core.VectorizedFiniteAnimationSpec r0, androidx.compose.animation.core.AnimationVector r1, androidx.compose.animation.core.AnimationVector r2, androidx.compose.animation.core.AnimationVector r3) {
            androidx.compose.animation.core.AnimationVector r0 = super.getEndVelocity(r1, r2, r3)
            return r0
    }

    static /* synthetic */ boolean access$isInfinite$jd(androidx.compose.animation.core.VectorizedFiniteAnimationSpec r0) {
            boolean r0 = super.isInfinite()
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    default boolean isInfinite() {
            r1 = this;
            r0 = 0
            return r0
    }
}
