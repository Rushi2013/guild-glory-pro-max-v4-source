package androidx.compose.animation.core;
/* compiled from: DecayAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u001aI\u0010\u0006\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0007*\u00020\b*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00070\n2\u0006\u0010\u000b\u001a\u0002H\u00022\u0006\u0010\f\u001a\u0002H\u0002¢\u0006\u0002\u0010\r\u001a \u0010\u0006\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004\u001a\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u000f¨\u0006\u0010"}, d2 = {"exponentialDecay", "Landroidx/compose/animation/core/DecayAnimationSpec;", "T", "frictionMultiplier", "", "absVelocityThreshold", "calculateTargetValue", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialValue", "initialVelocity", "(Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "generateDecayAnimationSpec", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DecayAnimationSpecKt {
    public static final float calculateTargetValue(androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r1, float r2, float r3) {
            kotlin.jvm.internal.FloatCompanionObject r0 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r0 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            androidx.compose.animation.core.VectorizedDecayAnimationSpec r1 = r1.vectorize(r0)
            androidx.compose.animation.core.AnimationVector1D r2 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r2)
            androidx.compose.animation.core.AnimationVector r2 = (androidx.compose.animation.core.AnimationVector) r2
            androidx.compose.animation.core.AnimationVector1D r3 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r3)
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            androidx.compose.animation.core.AnimationVector r1 = r1.getTargetValue(r2, r3)
            androidx.compose.animation.core.AnimationVector1D r1 = (androidx.compose.animation.core.AnimationVector1D) r1
            float r1 = r1.getValue()
            return r1
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> T calculateTargetValue(androidx.compose.animation.core.DecayAnimationSpec<T> r1, androidx.compose.animation.core.TwoWayConverter<T, V> r2, T r3, T r4) {
            androidx.compose.animation.core.VectorizedDecayAnimationSpec r1 = r1.vectorize(r2)
            kotlin.jvm.functions.Function1 r0 = r2.getConvertToVector()
            java.lang.Object r3 = r0.invoke(r3)
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            kotlin.jvm.functions.Function1 r0 = r2.getConvertToVector()
            java.lang.Object r4 = r0.invoke(r4)
            androidx.compose.animation.core.AnimationVector r4 = (androidx.compose.animation.core.AnimationVector) r4
            androidx.compose.animation.core.AnimationVector r1 = r1.getTargetValue(r3, r4)
            kotlin.jvm.functions.Function1 r2 = r2.getConvertFromVector()
            java.lang.Object r1 = r2.invoke(r1)
            return r1
    }

    public static final <T> androidx.compose.animation.core.DecayAnimationSpec<T> exponentialDecay(float r1, float r2) {
            androidx.compose.animation.core.FloatExponentialDecaySpec r0 = new androidx.compose.animation.core.FloatExponentialDecaySpec
            r0.<init>(r1, r2)
            androidx.compose.animation.core.FloatDecayAnimationSpec r0 = (androidx.compose.animation.core.FloatDecayAnimationSpec) r0
            androidx.compose.animation.core.DecayAnimationSpec r1 = generateDecayAnimationSpec(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.core.DecayAnimationSpec exponentialDecay$default(float r0, float r1, int r2, java.lang.Object r3) {
            r3 = r2 & 1
            if (r3 == 0) goto L6
            r0 = 1065353216(0x3f800000, float:1.0)
        L6:
            r2 = r2 & 2
            if (r2 == 0) goto Ld
            r1 = 1036831949(0x3dcccccd, float:0.1)
        Ld:
            androidx.compose.animation.core.DecayAnimationSpec r0 = exponentialDecay(r0, r1)
            return r0
    }

    public static final <T> androidx.compose.animation.core.DecayAnimationSpec<T> generateDecayAnimationSpec(androidx.compose.animation.core.FloatDecayAnimationSpec r1) {
            androidx.compose.animation.core.DecayAnimationSpecImpl r0 = new androidx.compose.animation.core.DecayAnimationSpecImpl
            r0.<init>(r1)
            androidx.compose.animation.core.DecayAnimationSpec r0 = (androidx.compose.animation.core.DecayAnimationSpec) r0
            return r0
    }
}
