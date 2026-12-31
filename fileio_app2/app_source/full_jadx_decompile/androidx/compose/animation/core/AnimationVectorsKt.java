package androidx.compose.animation.core;
/* compiled from: AnimationVectors.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003\u001a&\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003\u001a\u001b\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f*\u0002H\u000bH\u0000¢\u0006\u0002\u0010\r\u001a#\u0010\u000e\u001a\u00020\u000f\"\b\b\u0000\u0010\u000b*\u00020\f*\u0002H\u000b2\u0006\u0010\u0010\u001a\u0002H\u000bH\u0000¢\u0006\u0002\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f*\u0002H\u000bH\u0000¢\u0006\u0002\u0010\r¨\u0006\u0013"}, d2 = {"AnimationVector", "Landroidx/compose/animation/core/AnimationVector1D;", "v1", "", "Landroidx/compose/animation/core/AnimationVector2D;", "v2", "Landroidx/compose/animation/core/AnimationVector3D;", "v3", "Landroidx/compose/animation/core/AnimationVector4D;", "v4", "copy", "T", "Landroidx/compose/animation/core/AnimationVector;", "(Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "copyFrom", "", "source", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "newInstance", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationVectorsKt {
    public static final androidx.compose.animation.core.AnimationVector1D AnimationVector(float r1) {
            androidx.compose.animation.core.AnimationVector1D r0 = new androidx.compose.animation.core.AnimationVector1D
            r0.<init>(r1)
            return r0
    }

    public static final androidx.compose.animation.core.AnimationVector2D AnimationVector(float r1, float r2) {
            androidx.compose.animation.core.AnimationVector2D r0 = new androidx.compose.animation.core.AnimationVector2D
            r0.<init>(r1, r2)
            return r0
    }

    public static final androidx.compose.animation.core.AnimationVector3D AnimationVector(float r1, float r2, float r3) {
            androidx.compose.animation.core.AnimationVector3D r0 = new androidx.compose.animation.core.AnimationVector3D
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static final androidx.compose.animation.core.AnimationVector4D AnimationVector(float r1, float r2, float r3, float r4) {
            androidx.compose.animation.core.AnimationVector4D r0 = new androidx.compose.animation.core.AnimationVector4D
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final <T extends androidx.compose.animation.core.AnimationVector> T copy(T r4) {
            androidx.compose.animation.core.AnimationVector r0 = newInstance(r4)
            int r1 = r0.getSize$animation_core_release()
            r2 = 0
        L9:
            if (r2 >= r1) goto L15
            float r3 = r4.get$animation_core_release(r2)
            r0.set$animation_core_release(r2, r3)
            int r2 = r2 + 1
            goto L9
        L15:
            return r0
    }

    public static final <T extends androidx.compose.animation.core.AnimationVector> void copyFrom(T r3, T r4) {
            int r0 = r3.getSize$animation_core_release()
            r1 = 0
        L5:
            if (r1 >= r0) goto L11
            float r2 = r4.get$animation_core_release(r1)
            r3.set$animation_core_release(r1, r2)
            int r1 = r1 + 1
            goto L5
        L11:
            return
    }

    public static final <T extends androidx.compose.animation.core.AnimationVector> T newInstance(T r1) {
            androidx.compose.animation.core.AnimationVector r1 = r1.newVector$animation_core_release()
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            return r1
    }
}
