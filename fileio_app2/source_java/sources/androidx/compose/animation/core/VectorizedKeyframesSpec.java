package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B9\b\u0016\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bBC\b\u0000\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010&\u001a\u00020\u0006H\u0002J \u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010+\u001a\u00020,H\u0002J-\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00103J-\u00104\u001a\u00028\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00103J%\u00105\u001a\u0002062\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00107R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0011\u001a\u00020\u0012X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010$\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, d2 = {"Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "keyframes", "", "", "Lkotlin/Pair;", "Landroidx/compose/animation/core/Easing;", "durationMillis", "delayMillis", "(Ljava/util/Map;II)V", "timestamps", "Landroidx/collection/IntList;", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/animation/core/VectorizedKeyframeSpecElementInfo;", "defaultEasing", "initialArcMode", "Landroidx/compose/animation/core/ArcMode;", "(Landroidx/collection/IntList;Landroidx/collection/IntObjectMap;IILandroidx/compose/animation/core/Easing;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "arcSpline", "Landroidx/compose/animation/core/ArcSpline;", "getDelayMillis", "()I", "getDurationMillis", "I", "lastInitialValue", "Landroidx/compose/animation/core/AnimationVector;", "lastTargetValue", "modes", "", "posArray", "", "slopeArray", "times", "valueVector", "velocityVector", "findEntryForTimeMillis", "timeMillis", "getEasedTime", "", "getEasedTimeFromIndex", "index", "asFraction", "", "getValueFromNanos", "playTimeNanos", "", "initialValue", "targetValue", "initialVelocity", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "init", "", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedKeyframesSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> {
    public static final int $stable = 8;
    private androidx.compose.animation.core.ArcSpline arcSpline;
    private final androidx.compose.animation.core.Easing defaultEasing;
    private final int delayMillis;
    private final int durationMillis;
    private final int initialArcMode;
    private final androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V>> keyframes;
    private V lastInitialValue;
    private V lastTargetValue;
    private int[] modes;
    private float[] posArray;
    private float[] slopeArray;
    private float[] times;
    private final androidx.collection.IntList timestamps;
    private V valueVector;
    private V velocityVector;

    static {
            return
    }

    private VectorizedKeyframesSpec(androidx.collection.IntList r1, androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V>> r2, int r3, int r4, androidx.compose.animation.core.Easing r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.timestamps = r1
            r0.keyframes = r2
            r0.durationMillis = r3
            r0.delayMillis = r4
            r0.defaultEasing = r5
            r0.initialArcMode = r6
            return
    }

    public /* synthetic */ VectorizedKeyframesSpec(androidx.collection.IntList r1, androidx.collection.IntObjectMap r2, int r3, int r4, androidx.compose.animation.core.Easing r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public VectorizedKeyframesSpec(java.util.Map<java.lang.Integer, ? extends kotlin.Pair<? extends V, ? extends androidx.compose.animation.core.Easing>> r12, int r13, int r14) {
            r11 = this;
            androidx.collection.MutableIntList r0 = new androidx.collection.MutableIntList
            int r1 = r12.size()
            int r1 = r1 + 2
            r0.<init>(r1)
            java.util.Set r1 = r12.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.add(r2)
            goto L13
        L2d:
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r2 = r12.containsKey(r2)
            if (r2 != 0) goto L3b
            r0.add(r1, r1)
        L3b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            boolean r2 = r12.containsKey(r2)
            if (r2 != 0) goto L48
            r0.add(r13)
        L48:
            r0.sort()
            r4 = r0
            androidx.collection.IntList r4 = (androidx.collection.IntList) r4
            androidx.collection.MutableIntObjectMap r0 = new androidx.collection.MutableIntObjectMap
            r2 = 1
            r3 = 0
            r0.<init>(r1, r2, r3)
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L5d:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L94
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.getValue()
            kotlin.Pair r1 = (kotlin.Pair) r1
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r5 = new androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo
            java.lang.Object r6 = r1.getFirst()
            androidx.compose.animation.core.AnimationVector r6 = (androidx.compose.animation.core.AnimationVector) r6
            java.lang.Object r1 = r1.getSecond()
            androidx.compose.animation.core.Easing r1 = (androidx.compose.animation.core.Easing) r1
            androidx.compose.animation.core.ArcMode$Companion r7 = androidx.compose.animation.core.ArcMode.Companion
            int r7 = r7.m152getArcLinear9TMq4()
            r5.<init>(r6, r1, r7, r3)
            r0.set(r2, r5)
            goto L5d
        L94:
            r5 = r0
            androidx.collection.IntObjectMap r5 = (androidx.collection.IntObjectMap) r5
            androidx.compose.animation.core.Easing r8 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            androidx.compose.animation.core.ArcMode$Companion r12 = androidx.compose.animation.core.ArcMode.Companion
            int r9 = r12.m152getArcLinear9TMq4()
            r10 = 0
            r3 = r11
            r6 = r13
            r7 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public /* synthetic */ VectorizedKeyframesSpec(java.util.Map r1, int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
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

    private final float getEasedTime(int r3) {
            r2 = this;
            int r0 = r2.findEntryForTimeMillis(r3)
            r1 = 0
            float r3 = r2.getEasedTimeFromIndex(r0, r3, r1)
            return r3
    }

    private final float getEasedTimeFromIndex(int r5, int r6, boolean r7) {
            r4 = this;
            androidx.collection.IntList r0 = r4.timestamps
            int r0 = r0._size
            int r0 = r0 + (-1)
            r1 = 1000(0x3e8, double:4.94E-321)
            if (r5 < r0) goto Le
            float r5 = (float) r6
        Lb:
            float r6 = (float) r1
            float r5 = r5 / r6
            return r5
        Le:
            androidx.collection.IntList r0 = r4.timestamps
            int r0 = r0.get(r5)
            androidx.collection.IntList r3 = r4.timestamps
            int r5 = r5 + 1
            int r5 = r3.get(r5)
            if (r6 != r0) goto L20
            float r5 = (float) r0
            goto Lb
        L20:
            int r5 = r5 - r0
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r3 = r4.keyframes
            java.lang.Object r3 = r3.get(r0)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r3 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r3
            if (r3 == 0) goto L31
            androidx.compose.animation.core.Easing r3 = r3.getEasing()
            if (r3 != 0) goto L33
        L31:
            androidx.compose.animation.core.Easing r3 = r4.defaultEasing
        L33:
            int r6 = r6 - r0
            float r6 = (float) r6
            float r5 = (float) r5
            float r6 = r6 / r5
            float r6 = r3.transform(r6)
            if (r7 == 0) goto L3e
            return r6
        L3e:
            float r5 = r5 * r6
            float r6 = (float) r0
            float r5 = r5 + r6
            goto Lb
    }

    private final void init(V r10, V r11, V r12) {
            r9 = this;
            androidx.compose.animation.core.ArcSpline r0 = r9.arcSpline
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            V extends androidx.compose.animation.core.AnimationVector r3 = r9.valueVector
            if (r3 != 0) goto L6c
            androidx.compose.animation.core.AnimationVector r3 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r10)
            r9.valueVector = r3
            androidx.compose.animation.core.AnimationVector r12 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r12)
            r9.velocityVector = r12
            androidx.collection.IntList r12 = r9.timestamps
            int r12 = r12.getSize()
            float[] r3 = new float[r12]
            r4 = r1
        L22:
            if (r4 >= r12) goto L34
            androidx.collection.IntList r5 = r9.timestamps
            int r5 = r5.get(r4)
            float r5 = (float) r5
            r6 = 1000(0x3e8, double:4.94E-321)
            float r6 = (float) r6
            float r5 = r5 / r6
            r3[r4] = r5
            int r4 = r4 + 1
            goto L22
        L34:
            r9.times = r3
            androidx.collection.IntList r12 = r9.timestamps
            int r12 = r12.getSize()
            int[] r3 = new int[r12]
            r4 = r1
        L3f:
            if (r4 >= r12) goto L6a
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r5 = r9.keyframes
            androidx.collection.IntList r6 = r9.timestamps
            int r6 = r6.get(r4)
            java.lang.Object r5 = r5.get(r6)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r5 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r5
            if (r5 == 0) goto L56
            int r5 = r5.m206getArcMode9TMq4()
            goto L58
        L56:
            int r5 = r9.initialArcMode
        L58:
            androidx.compose.animation.core.ArcMode$Companion r6 = androidx.compose.animation.core.ArcMode.Companion
            int r6 = r6.m152getArcLinear9TMq4()
            boolean r6 = androidx.compose.animation.core.ArcMode.m146equalsimpl0(r5, r6)
            if (r6 != 0) goto L65
            r0 = r2
        L65:
            r3[r4] = r5
            int r4 = r4 + 1
            goto L3f
        L6a:
            r9.modes = r3
        L6c:
            if (r0 != 0) goto L6f
            return
        L6f:
            androidx.compose.animation.core.ArcSpline r12 = r9.arcSpline
            r0 = 0
            if (r12 == 0) goto L94
            V extends androidx.compose.animation.core.AnimationVector r12 = r9.lastInitialValue
            if (r12 != 0) goto L7e
            java.lang.String r12 = "lastInitialValue"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            r12 = r0
        L7e:
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r10)
            if (r12 == 0) goto L94
            V extends androidx.compose.animation.core.AnimationVector r12 = r9.lastTargetValue
            if (r12 != 0) goto L8e
            java.lang.String r12 = "lastTargetValue"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            r12 = r0
        L8e:
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r11)
            if (r12 != 0) goto L16b
        L94:
            r9.lastInitialValue = r10
            r9.lastTargetValue = r11
            int r12 = r10.getSize$animation_core_release()
            int r12 = r12 % 2
            int r2 = r10.getSize$animation_core_release()
            int r12 = r12 + r2
            float[] r2 = new float[r12]
            r9.posArray = r2
            float[] r2 = new float[r12]
            r9.slopeArray = r2
            androidx.collection.IntList r2 = r9.timestamps
            int r2 = r2.getSize()
            float[][] r3 = new float[r2]
            r4 = r1
        Lb4:
            if (r4 >= r2) goto L14e
            androidx.collection.IntList r5 = r9.timestamps
            int r5 = r5.get(r4)
            if (r5 != 0) goto Lf1
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r6 = r9.keyframes
            boolean r6 = r6.contains(r5)
            if (r6 != 0) goto Ld4
            float[] r5 = new float[r12]
            r6 = r1
        Lc9:
            if (r6 >= r12) goto L148
            float r7 = r10.get$animation_core_release(r6)
            r5[r6] = r7
            int r6 = r6 + 1
            goto Lc9
        Ld4:
            float[] r6 = new float[r12]
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r7 = r9.keyframes
            java.lang.Object r5 = r7.get(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r5 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r5
            androidx.compose.animation.core.AnimationVector r5 = r5.getVectorValue()
            r7 = r1
        Le6:
            if (r7 >= r12) goto L147
            float r8 = r5.get$animation_core_release(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto Le6
        Lf1:
            int r6 = r9.getDurationMillis()
            if (r5 != r6) goto L12a
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r6 = r9.keyframes
            boolean r6 = r6.contains(r5)
            if (r6 != 0) goto L10d
            float[] r5 = new float[r12]
            r6 = r1
        L102:
            if (r6 >= r12) goto L148
            float r7 = r11.get$animation_core_release(r6)
            r5[r6] = r7
            int r6 = r6 + 1
            goto L102
        L10d:
            float[] r6 = new float[r12]
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r7 = r9.keyframes
            java.lang.Object r5 = r7.get(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r5 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r5
            androidx.compose.animation.core.AnimationVector r5 = r5.getVectorValue()
            r7 = r1
        L11f:
            if (r7 >= r12) goto L147
            float r8 = r5.get$animation_core_release(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto L11f
        L12a:
            float[] r6 = new float[r12]
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r7 = r9.keyframes
            java.lang.Object r5 = r7.get(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r5 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r5
            androidx.compose.animation.core.AnimationVector r5 = r5.getVectorValue()
            r7 = r1
        L13c:
            if (r7 >= r12) goto L147
            float r8 = r5.get$animation_core_release(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto L13c
        L147:
            r5 = r6
        L148:
            r3[r4] = r5
            int r4 = r4 + 1
            goto Lb4
        L14e:
            androidx.compose.animation.core.ArcSpline r10 = new androidx.compose.animation.core.ArcSpline
            int[] r11 = r9.modes
            if (r11 != 0) goto L15a
            java.lang.String r11 = "modes"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r11)
            r11 = r0
        L15a:
            float[] r12 = r9.times
            if (r12 != 0) goto L165
            java.lang.String r12 = "times"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            goto L166
        L165:
            r0 = r12
        L166:
            r10.<init>(r11, r0, r3)
            r9.arcSpline = r10
        L16b:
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
    public V getValueFromNanos(long r6, V r8, V r9, V r10) {
            r5 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r6 / r0
            r0 = r5
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r0 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r0
            long r6 = androidx.compose.animation.core.VectorizedAnimationSpecKt.clampPlayTime(r0, r6)
            int r6 = (int) r6
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r7 = r5.keyframes
            boolean r7 = r7.contains(r6)
            if (r7 == 0) goto L24
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r7 = r5.keyframes
            java.lang.Object r6 = r7.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r6 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r6
            androidx.compose.animation.core.AnimationVector r6 = r6.getVectorValue()
            return r6
        L24:
            int r7 = r5.getDurationMillis()
            if (r6 < r7) goto L2b
            return r9
        L2b:
            if (r6 > 0) goto L2e
            return r8
        L2e:
            r5.init(r8, r9, r10)
            androidx.compose.animation.core.ArcSpline r7 = r5.arcSpline
            r10 = 0
            java.lang.String r0 = "valueVector"
            r1 = 0
            if (r7 == 0) goto L82
            float r6 = r5.getEasedTime(r6)
            androidx.compose.animation.core.ArcSpline r7 = r5.arcSpline
            if (r7 != 0) goto L48
            java.lang.String r7 = "arcSpline"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r7 = r1
        L48:
            float[] r8 = r5.posArray
            java.lang.String r9 = "posArray"
            if (r8 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r8 = r1
        L52:
            r7.getPos(r6, r8)
            float[] r6 = r5.posArray
            if (r6 != 0) goto L5d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r6 = r1
        L5d:
            int r6 = r6.length
        L5e:
            if (r10 >= r6) goto L78
            V extends androidx.compose.animation.core.AnimationVector r7 = r5.valueVector
            if (r7 != 0) goto L68
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r7 = r1
        L68:
            float[] r8 = r5.posArray
            if (r8 != 0) goto L70
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r8 = r1
        L70:
            r8 = r8[r10]
            r7.set$animation_core_release(r10, r8)
            int r10 = r10 + 1
            goto L5e
        L78:
            V extends androidx.compose.animation.core.AnimationVector r6 = r5.valueVector
            if (r6 != 0) goto L80
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L81
        L80:
            r1 = r6
        L81:
            return r1
        L82:
            int r7 = r5.findEntryForTimeMillis(r6)
            r2 = 1
            float r6 = r5.getEasedTimeFromIndex(r7, r6, r2)
            androidx.collection.IntList r3 = r5.timestamps
            int r3 = r3.get(r7)
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r4 = r5.keyframes
            boolean r4 = r4.contains(r3)
            if (r4 == 0) goto La8
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r8 = r5.keyframes
            java.lang.Object r8 = r8.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r8 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r8
            androidx.compose.animation.core.AnimationVector r8 = r8.getVectorValue()
        La8:
            androidx.collection.IntList r3 = r5.timestamps
            int r7 = r7 + r2
            int r7 = r3.get(r7)
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r2 = r5.keyframes
            boolean r2 = r2.contains(r7)
            if (r2 == 0) goto Lc6
            androidx.collection.IntObjectMap<androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector>> r9 = r5.keyframes
            java.lang.Object r7 = r9.get(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r7 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r7
            androidx.compose.animation.core.AnimationVector r9 = r7.getVectorValue()
        Lc6:
            V extends androidx.compose.animation.core.AnimationVector r7 = r5.valueVector
            if (r7 != 0) goto Lce
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r7 = r1
        Lce:
            int r7 = r7.getSize$animation_core_release()
        Ld2:
            if (r10 >= r7) goto Lee
            V extends androidx.compose.animation.core.AnimationVector r2 = r5.valueVector
            if (r2 != 0) goto Ldc
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r1
        Ldc:
            float r3 = r8.get$animation_core_release(r10)
            float r4 = r9.get$animation_core_release(r10)
            float r3 = androidx.compose.animation.core.VectorConvertersKt.lerp(r3, r4, r6)
            r2.set$animation_core_release(r10, r3)
            int r10 = r10 + 1
            goto Ld2
        Lee:
            V extends androidx.compose.animation.core.AnimationVector r6 = r5.valueVector
            if (r6 != 0) goto Lf6
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto Lf7
        Lf6:
            r1 = r6
        Lf7:
            return r1
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r17, V r19, V r20, V r21) {
            r16 = this;
            r0 = r16
            r7 = r21
            r1 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r17 / r1
            r3 = r0
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r3 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r3
            long r8 = androidx.compose.animation.core.VectorizedAnimationSpecKt.clampPlayTime(r3, r1)
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto L17
            return r7
        L17:
            r10 = r19
            r11 = r20
            r0.init(r10, r11, r7)
            androidx.compose.animation.core.ArcSpline r1 = r0.arcSpline
            r12 = 0
            java.lang.String r13 = "velocityVector"
            r14 = 0
            if (r1 == 0) goto L71
            int r1 = (int) r8
            float r1 = r0.getEasedTime(r1)
            androidx.compose.animation.core.ArcSpline r2 = r0.arcSpline
            if (r2 != 0) goto L36
            java.lang.String r2 = "arcSpline"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r2 = r14
        L36:
            float[] r3 = r0.slopeArray
            java.lang.String r4 = "slopeArray"
            if (r3 != 0) goto L41
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r3 = r14
        L41:
            r2.getSlope(r1, r3)
            float[] r1 = r0.slopeArray
            if (r1 != 0) goto L4c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r14
        L4c:
            int r1 = r1.length
        L4d:
            if (r12 >= r1) goto L67
            V extends androidx.compose.animation.core.AnimationVector r2 = r0.velocityVector
            if (r2 != 0) goto L57
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r13)
            r2 = r14
        L57:
            float[] r3 = r0.slopeArray
            if (r3 != 0) goto L5f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r3 = r14
        L5f:
            r3 = r3[r12]
            r2.set$animation_core_release(r12, r3)
            int r12 = r12 + 1
            goto L4d
        L67:
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.velocityVector
            if (r1 != 0) goto L6f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r13)
            goto L70
        L6f:
            r14 = r1
        L70:
            return r14
        L71:
            r15 = r0
            androidx.compose.animation.core.VectorizedAnimationSpec r15 = (androidx.compose.animation.core.VectorizedAnimationSpec) r15
            r1 = 1
            long r2 = r8 - r1
            r1 = r15
            r4 = r19
            r5 = r20
            r6 = r21
            androidx.compose.animation.core.AnimationVector r6 = androidx.compose.animation.core.VectorizedAnimationSpecKt.getValueFromMillis(r1, r2, r4, r5, r6)
            r2 = r8
            r8 = r6
            r6 = r21
            androidx.compose.animation.core.AnimationVector r1 = androidx.compose.animation.core.VectorizedAnimationSpecKt.getValueFromMillis(r1, r2, r4, r5, r6)
            int r2 = r8.getSize$animation_core_release()
        L8f:
            if (r12 >= r2) goto Lab
            V extends androidx.compose.animation.core.AnimationVector r3 = r0.velocityVector
            if (r3 != 0) goto L99
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r13)
            r3 = r14
        L99:
            float r4 = r8.get$animation_core_release(r12)
            float r5 = r1.get$animation_core_release(r12)
            float r4 = r4 - r5
            r5 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r5
            r3.set$animation_core_release(r12, r4)
            int r12 = r12 + 1
            goto L8f
        Lab:
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.velocityVector
            if (r1 != 0) goto Lb3
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r13)
            goto Lb4
        Lb3:
            r14 = r1
        Lb4:
            return r14
    }
}
