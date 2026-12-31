package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ%\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J%\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J-\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J-\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\r\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "anim", "Landroidx/compose/animation/core/FloatAnimationSpec;", "(Landroidx/compose/animation/core/FloatAnimationSpec;)V", "anims", "Landroidx/compose/animation/core/Animations;", "(Landroidx/compose/animation/core/Animations;)V", "endVelocityVector", "Landroidx/compose/animation/core/AnimationVector;", "valueVector", "velocityVector", "getDurationNanos", "", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "getEndVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getValueFromNanos", "playTimeNanos", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedFiniteAnimationSpec<V> {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.Animations anims;
    private V endVelocityVector;
    private V valueVector;
    private V velocityVector;


    static {
            return
    }

    public VectorizedFloatAnimationSpec(androidx.compose.animation.core.Animations r1) {
            r0 = this;
            r0.<init>()
            r0.anims = r1
            return
    }

    public VectorizedFloatAnimationSpec(androidx.compose.animation.core.FloatAnimationSpec r2) {
            r1 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec$1 r0 = new androidx.compose.animation.core.VectorizedFloatAnimationSpec$1
            r0.<init>(r2)
            androidx.compose.animation.core.Animations r0 = (androidx.compose.animation.core.Animations) r0
            r1.<init>(r0)
            return
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(V r8, V r9, V r10) {
            r7 = this;
            r0 = 0
            int r1 = r8.getSize$animation_core_release()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L11:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L39
            r3 = r0
            kotlin.collections.IntIterator r3 = (kotlin.collections.IntIterator) r3
            int r3 = r3.nextInt()
            androidx.compose.animation.core.Animations r4 = r7.anims
            androidx.compose.animation.core.FloatAnimationSpec r4 = r4.get(r3)
            float r5 = r8.get$animation_core_release(r3)
            float r6 = r9.get$animation_core_release(r3)
            float r3 = r10.get$animation_core_release(r3)
            long r3 = r4.getDurationNanos(r5, r6, r3)
            long r1 = java.lang.Math.max(r1, r3)
            goto L11
        L39:
            return r1
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getEndVelocity(V r10, V r11, V r12) {
            r9 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r9.endVelocityVector
            if (r0 != 0) goto La
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r12)
            r9.endVelocityVector = r0
        La:
            V extends androidx.compose.animation.core.AnimationVector r0 = r9.endVelocityVector
            r1 = 0
            java.lang.String r2 = "endVelocityVector"
            if (r0 != 0) goto L15
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L15:
            int r0 = r0.getSize$animation_core_release()
            r3 = 0
        L1a:
            if (r3 >= r0) goto L40
            V extends androidx.compose.animation.core.AnimationVector r4 = r9.endVelocityVector
            if (r4 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = r1
        L24:
            androidx.compose.animation.core.Animations r5 = r9.anims
            androidx.compose.animation.core.FloatAnimationSpec r5 = r5.get(r3)
            float r6 = r10.get$animation_core_release(r3)
            float r7 = r11.get$animation_core_release(r3)
            float r8 = r12.get$animation_core_release(r3)
            float r5 = r5.getEndVelocity(r6, r7, r8)
            r4.set$animation_core_release(r3, r5)
            int r3 = r3 + 1
            goto L1a
        L40:
            V extends androidx.compose.animation.core.AnimationVector r10 = r9.endVelocityVector
            if (r10 != 0) goto L48
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L49
        L48:
            r1 = r10
        L49:
            return r1
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long r16, V r18, V r19, V r20) {
            r15 = this;
            r0 = r15
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.valueVector
            if (r1 != 0) goto Lb
            androidx.compose.animation.core.AnimationVector r1 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r18)
            r0.valueVector = r1
        Lb:
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.valueVector
            r2 = 0
            java.lang.String r3 = "valueVector"
            if (r1 != 0) goto L17
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L17:
            int r1 = r1.getSize$animation_core_release()
            r4 = 0
        L1c:
            if (r4 >= r1) goto L4a
            V extends androidx.compose.animation.core.AnimationVector r5 = r0.valueVector
            if (r5 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L26:
            androidx.compose.animation.core.Animations r6 = r0.anims
            androidx.compose.animation.core.FloatAnimationSpec r7 = r6.get(r4)
            r6 = r18
            float r10 = r6.get$animation_core_release(r4)
            r13 = r19
            float r11 = r13.get$animation_core_release(r4)
            r14 = r20
            float r12 = r14.get$animation_core_release(r4)
            r8 = r16
            float r7 = r7.getValueFromNanos(r8, r10, r11, r12)
            r5.set$animation_core_release(r4, r7)
            int r4 = r4 + 1
            goto L1c
        L4a:
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.valueVector
            if (r1 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L53
        L52:
            r2 = r1
        L53:
            return r2
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r16, V r18, V r19, V r20) {
            r15 = this;
            r0 = r15
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.velocityVector
            if (r1 != 0) goto Lb
            androidx.compose.animation.core.AnimationVector r1 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r20)
            r0.velocityVector = r1
        Lb:
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.velocityVector
            r2 = 0
            java.lang.String r3 = "velocityVector"
            if (r1 != 0) goto L17
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L17:
            int r1 = r1.getSize$animation_core_release()
            r4 = 0
        L1c:
            if (r4 >= r1) goto L4a
            V extends androidx.compose.animation.core.AnimationVector r5 = r0.velocityVector
            if (r5 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L26:
            androidx.compose.animation.core.Animations r6 = r0.anims
            androidx.compose.animation.core.FloatAnimationSpec r7 = r6.get(r4)
            r6 = r18
            float r10 = r6.get$animation_core_release(r4)
            r13 = r19
            float r11 = r13.get$animation_core_release(r4)
            r14 = r20
            float r12 = r14.get$animation_core_release(r4)
            r8 = r16
            float r7 = r7.getVelocityFromNanos(r8, r10, r11, r12)
            r5.set$animation_core_release(r4, r7)
            int r4 = r4 + 1
            goto L1c
        L4a:
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.velocityVector
            if (r1 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L53
        L52:
            r2 = r1
        L53:
            return r2
    }
}
