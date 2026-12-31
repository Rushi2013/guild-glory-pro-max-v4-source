package androidx.compose.animation.core;
/* compiled from: Animatable.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a$\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"negativeInfinityBounds1D", "Landroidx/compose/animation/core/AnimationVector1D;", "negativeInfinityBounds2D", "Landroidx/compose/animation/core/AnimationVector2D;", "negativeInfinityBounds3D", "Landroidx/compose/animation/core/AnimationVector3D;", "negativeInfinityBounds4D", "Landroidx/compose/animation/core/AnimationVector4D;", "positiveInfinityBounds1D", "positiveInfinityBounds2D", "positiveInfinityBounds3D", "positiveInfinityBounds4D", "Animatable", "Landroidx/compose/animation/core/Animatable;", "", "initialValue", "visibilityThreshold", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimatableKt {
    private static final androidx.compose.animation.core.AnimationVector1D negativeInfinityBounds1D = null;
    private static final androidx.compose.animation.core.AnimationVector2D negativeInfinityBounds2D = null;
    private static final androidx.compose.animation.core.AnimationVector3D negativeInfinityBounds3D = null;
    private static final androidx.compose.animation.core.AnimationVector4D negativeInfinityBounds4D = null;
    private static final androidx.compose.animation.core.AnimationVector1D positiveInfinityBounds1D = null;
    private static final androidx.compose.animation.core.AnimationVector2D positiveInfinityBounds2D = null;
    private static final androidx.compose.animation.core.AnimationVector3D positiveInfinityBounds3D = null;
    private static final androidx.compose.animation.core.AnimationVector4D positiveInfinityBounds4D = null;

    static {
            r0 = 2139095040(0x7f800000, float:Infinity)
            androidx.compose.animation.core.AnimationVector1D r1 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0)
            androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds1D = r1
            androidx.compose.animation.core.AnimationVector2D r1 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0, r0)
            androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds2D = r1
            androidx.compose.animation.core.AnimationVector3D r1 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0, r0, r0)
            androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds3D = r1
            androidx.compose.animation.core.AnimationVector4D r0 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0, r0, r0, r0)
            androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds4D = r0
            r0 = -8388608(0xffffffffff800000, float:-Infinity)
            androidx.compose.animation.core.AnimationVector1D r1 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0)
            androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds1D = r1
            androidx.compose.animation.core.AnimationVector2D r1 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0, r0)
            androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds2D = r1
            androidx.compose.animation.core.AnimationVector3D r1 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0, r0, r0)
            androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds3D = r1
            androidx.compose.animation.core.AnimationVector4D r0 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r0, r0, r0, r0)
            androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds4D = r0
            return
    }

    public static final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> Animatable(float r8, float r9) {
            androidx.compose.animation.core.Animatable r7 = new androidx.compose.animation.core.Animatable
            java.lang.Float r1 = java.lang.Float.valueOf(r8)
            kotlin.jvm.internal.FloatCompanionObject r8 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r2 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r8)
            java.lang.Float r3 = java.lang.Float.valueOf(r9)
            r5 = 8
            r6 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static /* synthetic */ androidx.compose.animation.core.Animatable Animatable$default(float r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L7
            r1 = 1008981770(0x3c23d70a, float:0.01)
        L7:
            androidx.compose.animation.core.Animatable r0 = Animatable(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector1D access$getNegativeInfinityBounds1D$p() {
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds1D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector2D access$getNegativeInfinityBounds2D$p() {
            androidx.compose.animation.core.AnimationVector2D r0 = androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds2D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector3D access$getNegativeInfinityBounds3D$p() {
            androidx.compose.animation.core.AnimationVector3D r0 = androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds3D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector4D access$getNegativeInfinityBounds4D$p() {
            androidx.compose.animation.core.AnimationVector4D r0 = androidx.compose.animation.core.AnimatableKt.negativeInfinityBounds4D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector1D access$getPositiveInfinityBounds1D$p() {
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds1D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector2D access$getPositiveInfinityBounds2D$p() {
            androidx.compose.animation.core.AnimationVector2D r0 = androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds2D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector3D access$getPositiveInfinityBounds3D$p() {
            androidx.compose.animation.core.AnimationVector3D r0 = androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds3D
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector4D access$getPositiveInfinityBounds4D$p() {
            androidx.compose.animation.core.AnimationVector4D r0 = androidx.compose.animation.core.AnimatableKt.positiveInfinityBounds4D
            return r0
    }
}
