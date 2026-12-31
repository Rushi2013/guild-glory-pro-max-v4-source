package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedMonoSplineKeyframesSpec.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0002J\u0018\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0002J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u000bH\u0002J-\u0010$\u001a\u00028\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00028\u00002\u0006\u0010(\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J-\u0010+\u001a\u00028\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00028\u00002\u0006\u0010(\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J%\u0010,\u001a\u00020-2\u0006\u0010'\u001a\u00028\u00002\u0006\u0010(\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010.R\u0014\u0010\f\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0012\u0010\u0015\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u0014R\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u001cX\u0082.¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006/"}, d2 = {"Landroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "timestamps", "Landroidx/collection/IntList;", "keyframes", "Landroidx/collection/IntObjectMap;", "Lkotlin/Pair;", "Landroidx/compose/animation/core/Easing;", "durationMillis", "", "delayMillis", "periodicBias", "", "(Landroidx/collection/IntList;Landroidx/collection/IntObjectMap;IIF)V", "getDelayMillis", "()I", "getDurationMillis", "lastInitialValue", "Landroidx/compose/animation/core/AnimationVector;", "lastTargetValue", "monoSpline", "Landroidx/compose/animation/core/MonoSpline;", "times", "", "valueVector", "values", "", "[[F", "velocityVector", "findEntryForTimeMillis", "timeMillis", "getEasedTimeFromIndex", "index", "getEasing", "getValueFromNanos", "playTimeNanos", "", "initialValue", "targetValue", "initialVelocity", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "init", "", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedMonoSplineKeyframesSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> {
    public static final int $stable = 8;
    private final int delayMillis;
    private final int durationMillis;
    private final androidx.collection.IntObjectMap<kotlin.Pair<V, androidx.compose.animation.core.Easing>> keyframes;
    private V lastInitialValue;
    private V lastTargetValue;
    private androidx.compose.animation.core.MonoSpline monoSpline;
    private final float periodicBias;
    private float[] times;
    private final androidx.collection.IntList timestamps;
    private V valueVector;
    private float[][] values;
    private V velocityVector;

    static {
            return
    }

    public VectorizedMonoSplineKeyframesSpec(androidx.collection.IntList r1, androidx.collection.IntObjectMap<kotlin.Pair<V, androidx.compose.animation.core.Easing>> r2, int r3, int r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.timestamps = r1
            r0.keyframes = r2
            r0.durationMillis = r3
            r0.delayMillis = r4
            r0.periodicBias = r5
            return
    }

    private final int findEntryForTimeMillis(int r7) {
            r6 = this;
            androidx.collection.IntList r0 = r6.timestamps
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r1 = r7
            int r7 = androidx.compose.animation.core.IntListExtensionKt.binarySearch$default(r0, r1, r2, r3, r4, r5)
            r0 = -1
            if (r7 >= r0) goto L11
            int r7 = r7 + 2
            int r7 = -r7
        L11:
            return r7
    }

    private final float getEasedTimeFromIndex(int r6, int r7) {
            r5 = this;
            androidx.collection.IntList r0 = r5.timestamps
            int r0 = r0._size
            int r0 = r0 + (-1)
            r1 = 1000(0x3e8, double:4.94E-321)
            if (r6 < r0) goto Le
            float r6 = (float) r7
        Lb:
            float r7 = (float) r1
            float r6 = r6 / r7
            return r6
        Le:
            androidx.collection.IntList r0 = r5.timestamps
            int r0 = r0.get(r6)
            androidx.collection.IntList r3 = r5.timestamps
            int r4 = r6 + 1
            int r3 = r3.get(r4)
            if (r7 != r0) goto L20
            float r6 = (float) r0
            goto Lb
        L20:
            int r3 = r3 - r0
            androidx.compose.animation.core.Easing r6 = r5.getEasing(r6)
            int r7 = r7 - r0
            float r7 = (float) r7
            float r3 = (float) r3
            float r7 = r7 / r3
            float r6 = r6.transform(r7)
            float r3 = r3 * r6
            float r6 = (float) r0
            float r3 = r3 + r6
            float r6 = (float) r1
            float r3 = r3 / r6
            return r3
    }

    private final androidx.compose.animation.core.Easing getEasing(int r2) {
            r1 = this;
            androidx.collection.IntList r0 = r1.timestamps
            int r2 = r0.get(r2)
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r0 = r1.keyframes
            java.lang.Object r2 = r0.get(r2)
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L18
            java.lang.Object r2 = r2.getSecond()
            androidx.compose.animation.core.Easing r2 = (androidx.compose.animation.core.Easing) r2
            if (r2 != 0) goto L1c
        L18:
            androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingKt.getLinearEasing()
        L1c:
            return r2
    }

    private final void init(V r13, V r14, V r15) {
            r12 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r12.valueVector
            r1 = 0
            if (r0 != 0) goto L2e
            androidx.compose.animation.core.AnimationVector r0 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r13)
            r12.valueVector = r0
            androidx.compose.animation.core.AnimationVector r15 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r15)
            r12.velocityVector = r15
            androidx.collection.IntList r15 = r12.timestamps
            int r15 = r15.getSize()
            float[] r0 = new float[r15]
            r2 = r1
        L1a:
            if (r2 >= r15) goto L2c
            androidx.collection.IntList r3 = r12.timestamps
            int r3 = r3.get(r2)
            float r3 = (float) r3
            r4 = 1000(0x3e8, double:4.94E-321)
            float r4 = (float) r4
            float r3 = r3 / r4
            r0[r2] = r3
            int r2 = r2 + 1
            goto L1a
        L2c:
            r12.times = r0
        L2e:
            androidx.compose.animation.core.MonoSpline r15 = r12.monoSpline
            if (r15 == 0) goto L42
            V extends androidx.compose.animation.core.AnimationVector r15 = r12.lastInitialValue
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r13)
            if (r15 == 0) goto L42
            V extends androidx.compose.animation.core.AnimationVector r15 = r12.lastTargetValue
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r14)
            if (r15 != 0) goto L187
        L42:
            V extends androidx.compose.animation.core.AnimationVector r15 = r12.lastInitialValue
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r13)
            V extends androidx.compose.animation.core.AnimationVector r0 = r12.lastTargetValue
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            r12.lastInitialValue = r13
            r12.lastTargetValue = r14
            int r2 = r13.getSize$animation_core_release()
            float[][] r3 = r12.values
            java.lang.String r4 = "values"
            r5 = 0
            if (r3 != 0) goto L10a
            androidx.collection.IntList r15 = r12.timestamps
            int r15 = r15.getSize()
            float[][] r0 = new float[r15]
            r3 = r1
        L67:
            if (r3 >= r15) goto L107
            androidx.collection.IntList r6 = r12.timestamps
            int r6 = r6.get(r3)
            if (r6 != 0) goto La6
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r7 = r12.keyframes
            boolean r7 = r7.contains(r6)
            if (r7 != 0) goto L87
            float[] r6 = new float[r2]
            r7 = r1
        L7c:
            if (r7 >= r2) goto L101
            float r8 = r13.get$animation_core_release(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto L7c
        L87:
            float[] r7 = new float[r2]
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r8 = r12.keyframes
            java.lang.Object r6 = r8.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.getFirst()
            androidx.compose.animation.core.AnimationVector r6 = (androidx.compose.animation.core.AnimationVector) r6
            r8 = r1
        L9b:
            if (r8 >= r2) goto L100
            float r9 = r6.get$animation_core_release(r8)
            r7[r8] = r9
            int r8 = r8 + 1
            goto L9b
        La6:
            int r7 = r12.getDurationMillis()
            if (r6 != r7) goto Le1
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r7 = r12.keyframes
            boolean r7 = r7.contains(r6)
            if (r7 != 0) goto Lc2
            float[] r6 = new float[r2]
            r7 = r1
        Lb7:
            if (r7 >= r2) goto L101
            float r8 = r14.get$animation_core_release(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto Lb7
        Lc2:
            float[] r7 = new float[r2]
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r8 = r12.keyframes
            java.lang.Object r6 = r8.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.getFirst()
            androidx.compose.animation.core.AnimationVector r6 = (androidx.compose.animation.core.AnimationVector) r6
            r8 = r1
        Ld6:
            if (r8 >= r2) goto L100
            float r9 = r6.get$animation_core_release(r8)
            r7[r8] = r9
            int r8 = r8 + 1
            goto Ld6
        Le1:
            float[] r7 = new float[r2]
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r8 = r12.keyframes
            java.lang.Object r6 = r8.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.getFirst()
            androidx.compose.animation.core.AnimationVector r6 = (androidx.compose.animation.core.AnimationVector) r6
            r8 = r1
        Lf5:
            if (r8 >= r2) goto L100
            float r9 = r6.get$animation_core_release(r8)
            r7[r8] = r9
            int r8 = r8 + 1
            goto Lf5
        L100:
            r6 = r7
        L101:
            r0[r3] = r6
            int r3 = r3 + 1
            goto L67
        L107:
            r12.values = r0
            goto L16a
        L10a:
            if (r15 != 0) goto L137
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r15 = r12.keyframes
            boolean r15 = r15.contains(r1)
            if (r15 != 0) goto L137
            float[][] r15 = r12.values
            if (r15 != 0) goto L11c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r15 = r5
        L11c:
            androidx.collection.IntList r6 = r12.timestamps
            r10 = 6
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            int r3 = androidx.compose.animation.core.IntListExtensionKt.binarySearch$default(r6, r7, r8, r9, r10, r11)
            float[] r6 = new float[r2]
            r7 = r1
        L12a:
            if (r7 >= r2) goto L135
            float r8 = r13.get$animation_core_release(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto L12a
        L135:
            r15[r3] = r6
        L137:
            if (r0 != 0) goto L16a
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r13 = r12.keyframes
            int r15 = r12.getDurationMillis()
            boolean r13 = r13.contains(r15)
            if (r13 != 0) goto L16a
            float[][] r13 = r12.values
            if (r13 != 0) goto L14d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r13 = r5
        L14d:
            androidx.collection.IntList r6 = r12.timestamps
            int r7 = r12.getDurationMillis()
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            int r15 = androidx.compose.animation.core.IntListExtensionKt.binarySearch$default(r6, r7, r8, r9, r10, r11)
            float[] r0 = new float[r2]
        L15d:
            if (r1 >= r2) goto L168
            float r3 = r14.get$animation_core_release(r1)
            r0[r1] = r3
            int r1 = r1 + 1
            goto L15d
        L168:
            r13[r15] = r0
        L16a:
            androidx.compose.animation.core.MonoSpline r13 = new androidx.compose.animation.core.MonoSpline
            float[] r14 = r12.times
            if (r14 != 0) goto L177
            java.lang.String r14 = "times"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r14)
            r14 = r5
        L177:
            float[][] r15 = r12.values
            if (r15 != 0) goto L17f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L180
        L17f:
            r5 = r15
        L180:
            float r15 = r12.periodicBias
            r13.<init>(r14, r5, r15)
            r12.monoSpline = r13
        L187:
            return
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDelayMillis() {
            r1 = this;
            int r0 = r1.delayMillis
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDurationMillis() {
            r1 = this;
            int r0 = r1.durationMillis
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long r3, V r5, V r6, V r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            r0 = r2
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r0 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r0
            long r3 = androidx.compose.animation.core.VectorizedAnimationSpecKt.clampPlayTime(r0, r3)
            int r3 = (int) r3
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r4 = r2.keyframes
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L26
            androidx.collection.IntObjectMap<kotlin.Pair<V extends androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.Easing>> r4 = r2.keyframes
            java.lang.Object r3 = r4.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r3.getFirst()
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            return r3
        L26:
            int r4 = r2.getDurationMillis()
            if (r3 < r4) goto L2d
            return r6
        L2d:
            if (r3 > 0) goto L30
            return r5
        L30:
            r2.init(r5, r6, r7)
            int r4 = r2.findEntryForTimeMillis(r3)
            androidx.compose.animation.core.MonoSpline r5 = r2.monoSpline
            r6 = 0
            if (r5 != 0) goto L42
            java.lang.String r5 = "monoSpline"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r5 = r6
        L42:
            float r3 = r2.getEasedTimeFromIndex(r4, r3)
            V extends androidx.compose.animation.core.AnimationVector r7 = r2.valueVector
            java.lang.String r0 = "valueVector"
            if (r7 != 0) goto L51
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r7 = r6
        L51:
            r5.getPos(r3, r7, r4)
            V extends androidx.compose.animation.core.AnimationVector r3 = r2.valueVector
            if (r3 != 0) goto L5c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L5d
        L5c:
            r6 = r3
        L5d:
            return r6
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r3, V r5, V r6, V r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            r0 = r2
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r0 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r0
            long r3 = androidx.compose.animation.core.VectorizedAnimationSpecKt.clampPlayTime(r0, r3)
            int r3 = (int) r3
            if (r3 >= 0) goto Lf
            return r7
        Lf:
            r2.init(r5, r6, r7)
            int r4 = r2.findEntryForTimeMillis(r3)
            androidx.compose.animation.core.MonoSpline r5 = r2.monoSpline
            r6 = 0
            if (r5 != 0) goto L21
            java.lang.String r5 = "monoSpline"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r5 = r6
        L21:
            float r3 = r2.getEasedTimeFromIndex(r4, r3)
            V extends androidx.compose.animation.core.AnimationVector r7 = r2.velocityVector
            java.lang.String r0 = "velocityVector"
            if (r7 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r7 = r6
        L30:
            r5.getSlope(r3, r7, r4)
            V extends androidx.compose.animation.core.AnimationVector r3 = r2.velocityVector
            if (r3 != 0) goto L3b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L3c
        L3b:
            r6 = r3
        L3c:
            return r6
    }
}
