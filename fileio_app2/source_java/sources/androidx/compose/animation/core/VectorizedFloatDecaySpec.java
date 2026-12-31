package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: DecayAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J%\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ%\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u0010\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatDecaySpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;", "floatDecaySpec", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "(Landroidx/compose/animation/core/FloatDecayAnimationSpec;)V", "absVelocityThreshold", "", "getAbsVelocityThreshold", "()F", "getFloatDecaySpec", "()Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "targetVector", "Landroidx/compose/animation/core/AnimationVector;", "valueVector", "velocityVector", "getDurationNanos", "", "initialValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getTargetValue", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getValueFromNanos", "playTimeNanos", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class VectorizedFloatDecaySpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedDecayAnimationSpec<V> {
    private final float absVelocityThreshold;
    private final androidx.compose.animation.core.FloatDecayAnimationSpec floatDecaySpec;
    private V targetVector;
    private V valueVector;
    private V velocityVector;

    public VectorizedFloatDecaySpec(androidx.compose.animation.core.FloatDecayAnimationSpec r1) {
            r0 = this;
            r0.<init>()
            r0.floatDecaySpec = r1
            float r1 = r1.getAbsVelocityThreshold()
            r0.absVelocityThreshold = r1
            return
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public float getAbsVelocityThreshold() {
            r1 = this;
            float r0 = r1.absVelocityThreshold
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public long getDurationNanos(V r8, V r9) {
            r7 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r7.velocityVector
            if (r0 != 0) goto La
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r8)
            r7.velocityVector = r0
        La:
            V extends androidx.compose.animation.core.AnimationVector r0 = r7.velocityVector
            if (r0 != 0) goto L15
            java.lang.String r0 = "velocityVector"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L15:
            int r0 = r0.getSize$animation_core_release()
            r1 = 0
            r3 = 0
        L1c:
            if (r3 >= r0) goto L33
            androidx.compose.animation.core.FloatDecayAnimationSpec r4 = r7.floatDecaySpec
            float r5 = r8.get$animation_core_release(r3)
            float r6 = r9.get$animation_core_release(r3)
            long r4 = r4.getDurationNanos(r5, r6)
            long r1 = java.lang.Math.max(r1, r4)
            int r3 = r3 + 1
            goto L1c
        L33:
            return r1
    }

    public final androidx.compose.animation.core.FloatDecayAnimationSpec getFloatDecaySpec() {
            r1 = this;
            androidx.compose.animation.core.FloatDecayAnimationSpec r0 = r1.floatDecaySpec
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public V getTargetValue(V r9, V r10) {
            r8 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r8.targetVector
            if (r0 != 0) goto La
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r9)
            r8.targetVector = r0
        La:
            V extends androidx.compose.animation.core.AnimationVector r0 = r8.targetVector
            r1 = 0
            java.lang.String r2 = "targetVector"
            if (r0 != 0) goto L16
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L16:
            int r0 = r0.getSize$animation_core_release()
            r3 = 0
        L1b:
            if (r3 >= r0) goto L39
            V extends androidx.compose.animation.core.AnimationVector r4 = r8.targetVector
            if (r4 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = r1
        L25:
            androidx.compose.animation.core.FloatDecayAnimationSpec r5 = r8.floatDecaySpec
            float r6 = r9.get$animation_core_release(r3)
            float r7 = r10.get$animation_core_release(r3)
            float r5 = r5.getTargetValue(r6, r7)
            r4.set$animation_core_release(r3, r5)
            int r3 = r3 + 1
            goto L1b
        L39:
            V extends androidx.compose.animation.core.AnimationVector r9 = r8.targetVector
            if (r9 != 0) goto L41
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L42
        L41:
            r1 = r9
        L42:
            return r1
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public V getValueFromNanos(long r9, V r11, V r12) {
            r8 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r8.valueVector
            if (r0 != 0) goto La
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r11)
            r8.valueVector = r0
        La:
            V extends androidx.compose.animation.core.AnimationVector r0 = r8.valueVector
            r1 = 0
            java.lang.String r2 = "valueVector"
            if (r0 != 0) goto L16
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L16:
            int r0 = r0.getSize$animation_core_release()
            r3 = 0
        L1b:
            if (r3 >= r0) goto L39
            V extends androidx.compose.animation.core.AnimationVector r4 = r8.valueVector
            if (r4 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = r1
        L25:
            androidx.compose.animation.core.FloatDecayAnimationSpec r5 = r8.floatDecaySpec
            float r6 = r11.get$animation_core_release(r3)
            float r7 = r12.get$animation_core_release(r3)
            float r5 = r5.getValueFromNanos(r9, r6, r7)
            r4.set$animation_core_release(r3, r5)
            int r3 = r3 + 1
            goto L1b
        L39:
            V extends androidx.compose.animation.core.AnimationVector r9 = r8.valueVector
            if (r9 != 0) goto L41
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L42
        L41:
            r1 = r9
        L42:
            return r1
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public V getVelocityFromNanos(long r9, V r11, V r12) {
            r8 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r8.velocityVector
            if (r0 != 0) goto La
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r11)
            r8.velocityVector = r0
        La:
            V extends androidx.compose.animation.core.AnimationVector r0 = r8.velocityVector
            r1 = 0
            java.lang.String r2 = "velocityVector"
            if (r0 != 0) goto L16
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L16:
            int r0 = r0.getSize$animation_core_release()
            r3 = 0
        L1b:
            if (r3 >= r0) goto L39
            V extends androidx.compose.animation.core.AnimationVector r4 = r8.velocityVector
            if (r4 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = r1
        L25:
            androidx.compose.animation.core.FloatDecayAnimationSpec r5 = r8.floatDecaySpec
            float r6 = r11.get$animation_core_release(r3)
            float r7 = r12.get$animation_core_release(r3)
            float r5 = r5.getVelocityFromNanos(r9, r6, r7)
            r4.set$animation_core_release(r3, r5)
            int r3 = r3 + 1
            goto L1b
        L39:
            V extends androidx.compose.animation.core.AnimationVector r9 = r8.velocityVector
            if (r9 != 0) goto L41
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L42
        L41:
            r1 = r9
        L42:
            return r1
    }
}
