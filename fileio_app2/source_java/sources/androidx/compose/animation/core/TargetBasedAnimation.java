package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: Animation.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004BE\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010\fBE\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010\u000eJ\u0015\u0010.\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0002\u00100J\u0015\u00101\u001a\u00028\u00012\u0006\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0002\u00102J\b\u00103\u001a\u000204H\u0016R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00028\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00028\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u000b\u001a\u00028\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R&\u0010\"\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u0000@@X\u0080\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010%R&\u0010'\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u0000@@X\u0080\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010%R\u0014\u0010\n\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u001cR\u0010\u0010+\u001a\u00028\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u00065"}, d2 = {"Landroidx/compose/animation/core/TargetBasedAnimation;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/Animation;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialValue", "targetValue", "initialVelocityVector", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "_durationNanos", "", "_endVelocity", "Landroidx/compose/animation/core/AnimationVector;", "getAnimationSpec$animation_core_release", "()Landroidx/compose/animation/core/VectorizedAnimationSpec;", "durationNanos", "getDurationNanos", "()J", "endVelocity", "getEndVelocity", "()Landroidx/compose/animation/core/AnimationVector;", "getInitialValue", "()Ljava/lang/Object;", "initialValueVector", "isInfinite", "", "()Z", "value", "mutableInitialValue", "getMutableInitialValue$animation_core_release", "setMutableInitialValue$animation_core_release", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "mutableTargetValue", "getMutableTargetValue$animation_core_release", "setMutableTargetValue$animation_core_release", "getTargetValue", "targetValueVector", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "getValueFromNanos", "playTimeNanos", "(J)Ljava/lang/Object;", "getVelocityVectorFromNanos", "(J)Landroidx/compose/animation/core/AnimationVector;", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.Animation<T, V> {
    public static final int $stable = 8;
    private long _durationNanos;
    private V _endVelocity;
    private final androidx.compose.animation.core.VectorizedAnimationSpec<V> animationSpec;
    private V initialValueVector;
    private final V initialVelocityVector;
    private T mutableInitialValue;
    private T mutableTargetValue;
    private V targetValueVector;
    private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;

    static {
            return
    }

    public TargetBasedAnimation(androidx.compose.animation.core.AnimationSpec<T> r7, androidx.compose.animation.core.TwoWayConverter<T, V> r8, T r9, T r10, V r11) {
            r6 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = r7.vectorize(r8)
            r0 = r6
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ TargetBasedAnimation(androidx.compose.animation.core.AnimationSpec r7, androidx.compose.animation.core.TwoWayConverter r8, java.lang.Object r9, java.lang.Object r10, androidx.compose.animation.core.AnimationVector r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto L5
            r11 = 0
        L5:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public TargetBasedAnimation(androidx.compose.animation.core.VectorizedAnimationSpec<V> r1, androidx.compose.animation.core.TwoWayConverter<T, V> r2, T r3, T r4, V r5) {
            r0 = this;
            r0.<init>()
            r0.animationSpec = r1
            r0.typeConverter = r2
            r0.mutableTargetValue = r4
            r0.mutableInitialValue = r3
            androidx.compose.animation.core.TwoWayConverter r1 = r0.getTypeConverter()
            kotlin.jvm.functions.Function1 r1 = r1.getConvertToVector()
            java.lang.Object r1 = r1.invoke(r3)
            androidx.compose.animation.core.AnimationVector r1 = (androidx.compose.animation.core.AnimationVector) r1
            r0.initialValueVector = r1
            androidx.compose.animation.core.TwoWayConverter r1 = r0.getTypeConverter()
            kotlin.jvm.functions.Function1 r1 = r1.getConvertToVector()
            java.lang.Object r1 = r1.invoke(r4)
            androidx.compose.animation.core.AnimationVector r1 = (androidx.compose.animation.core.AnimationVector) r1
            r0.targetValueVector = r1
            if (r5 == 0) goto L33
            androidx.compose.animation.core.AnimationVector r1 = androidx.compose.animation.core.AnimationVectorsKt.copy(r5)
            if (r1 != 0) goto L45
        L33:
            androidx.compose.animation.core.TwoWayConverter r1 = r0.getTypeConverter()
            kotlin.jvm.functions.Function1 r1 = r1.getConvertToVector()
            java.lang.Object r1 = r1.invoke(r3)
            androidx.compose.animation.core.AnimationVector r1 = (androidx.compose.animation.core.AnimationVector) r1
            androidx.compose.animation.core.AnimationVector r1 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r1)
        L45:
            r0.initialVelocityVector = r1
            r1 = -1
            r0._durationNanos = r1
            return
    }

    public /* synthetic */ TargetBasedAnimation(androidx.compose.animation.core.VectorizedAnimationSpec r7, androidx.compose.animation.core.TwoWayConverter r8, java.lang.Object r9, java.lang.Object r10, androidx.compose.animation.core.AnimationVector r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto L5
            r11 = 0
        L5:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private final V getEndVelocity() {
            r4 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r4._endVelocity
            if (r0 != 0) goto L12
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r4.animationSpec
            V extends androidx.compose.animation.core.AnimationVector r1 = r4.initialValueVector
            V extends androidx.compose.animation.core.AnimationVector r2 = r4.targetValueVector
            V extends androidx.compose.animation.core.AnimationVector r3 = r4.initialVelocityVector
            androidx.compose.animation.core.AnimationVector r0 = r0.getEndVelocity(r1, r2, r3)
            r4._endVelocity = r0
        L12:
            return r0
    }

    public final androidx.compose.animation.core.VectorizedAnimationSpec<V> getAnimationSpec$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animationSpec
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public long getDurationNanos() {
            r4 = this;
            long r0 = r4._durationNanos
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L16
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r4.animationSpec
            V extends androidx.compose.animation.core.AnimationVector r1 = r4.initialValueVector
            V extends androidx.compose.animation.core.AnimationVector r2 = r4.targetValueVector
            V extends androidx.compose.animation.core.AnimationVector r3 = r4.initialVelocityVector
            long r0 = r0.getDurationNanos(r1, r2, r3)
            r4._durationNanos = r0
        L16:
            long r0 = r4._durationNanos
            return r0
    }

    public final T getInitialValue() {
            r1 = this;
            T r0 = r1.mutableInitialValue
            return r0
    }

    public final T getMutableInitialValue$animation_core_release() {
            r1 = this;
            T r0 = r1.mutableInitialValue
            return r0
    }

    public final T getMutableTargetValue$animation_core_release() {
            r1 = this;
            T r0 = r1.mutableTargetValue
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public T getTargetValue() {
            r1 = this;
            T r0 = r1.mutableTargetValue
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
            r1 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public T getValueFromNanos(long r8) {
            r7 = this;
            boolean r0 = r7.isFinishedFromNanos(r8)
            if (r0 != 0) goto L5a
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r1 = r7.animationSpec
            V extends androidx.compose.animation.core.AnimationVector r4 = r7.initialValueVector
            V extends androidx.compose.animation.core.AnimationVector r5 = r7.targetValueVector
            V extends androidx.compose.animation.core.AnimationVector r6 = r7.initialVelocityVector
            r2 = r8
            androidx.compose.animation.core.AnimationVector r0 = r1.getValueFromNanos(r2, r4, r5, r6)
            int r1 = r0.getSize$animation_core_release()
            r2 = 0
        L18:
            if (r2 >= r1) goto L4d
            float r3 = r0.get$animation_core_release(r2)
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L4a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "AnimationVector cannot contain a NaN. "
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r4 = ". Animation: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r4 = ", playTimeNanos: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.String r3 = r3.toString()
            androidx.compose.animation.core.PreconditionsKt.throwIllegalStateException(r3)
        L4a:
            int r2 = r2 + 1
            goto L18
        L4d:
            androidx.compose.animation.core.TwoWayConverter r8 = r7.getTypeConverter()
            kotlin.jvm.functions.Function1 r8 = r8.getConvertFromVector()
            java.lang.Object r8 = r8.invoke(r0)
            goto L5e
        L5a:
            java.lang.Object r8 = r7.getTargetValue()
        L5e:
            return r8
    }

    @Override // androidx.compose.animation.core.Animation
    public V getVelocityVectorFromNanos(long r8) {
            r7 = this;
            boolean r0 = r7.isFinishedFromNanos(r8)
            if (r0 != 0) goto L14
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r1 = r7.animationSpec
            V extends androidx.compose.animation.core.AnimationVector r4 = r7.initialValueVector
            V extends androidx.compose.animation.core.AnimationVector r5 = r7.targetValueVector
            V extends androidx.compose.animation.core.AnimationVector r6 = r7.initialVelocityVector
            r2 = r8
            androidx.compose.animation.core.AnimationVector r8 = r1.getVelocityFromNanos(r2, r4, r5, r6)
            goto L18
        L14:
            androidx.compose.animation.core.AnimationVector r8 = r7.getEndVelocity()
        L18:
            return r8
    }

    @Override // androidx.compose.animation.core.Animation
    public boolean isInfinite() {
            r1 = this;
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animationSpec
            boolean r0 = r0.isInfinite()
            return r0
    }

    public final void setMutableInitialValue$animation_core_release(T r3) {
            r2 = this;
            T r0 = r2.mutableInitialValue
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L21
            r2.mutableInitialValue = r3
            androidx.compose.animation.core.TwoWayConverter r0 = r2.getTypeConverter()
            kotlin.jvm.functions.Function1 r0 = r0.getConvertToVector()
            java.lang.Object r3 = r0.invoke(r3)
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            r2.initialValueVector = r3
            r3 = 0
            r2._endVelocity = r3
            r0 = -1
            r2._durationNanos = r0
        L21:
            return
    }

    public final void setMutableTargetValue$animation_core_release(T r3) {
            r2 = this;
            T r0 = r2.mutableTargetValue
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L21
            r2.mutableTargetValue = r3
            androidx.compose.animation.core.TwoWayConverter r0 = r2.getTypeConverter()
            kotlin.jvm.functions.Function1 r0 = r0.getConvertToVector()
            java.lang.Object r3 = r0.invoke(r3)
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            r2.targetValueVector = r3
            r3 = 0
            r2._endVelocity = r3
            r0 = -1
            r2._durationNanos = r0
        L21:
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TargetBasedAnimation: "
            r0.<init>(r1)
            java.lang.Object r1 = r3.getInitialValue()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " -> "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Object r1 = r3.getTargetValue()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ",initial velocity: "
            java.lang.StringBuilder r0 = r0.append(r1)
            V extends androidx.compose.animation.core.AnimationVector r1 = r3.initialVelocityVector
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", duration: "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r3
            androidx.compose.animation.core.Animation r1 = (androidx.compose.animation.core.Animation) r1
            long r1 = androidx.compose.animation.core.AnimationKt.getDurationMillis(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " ms,animationSpec: "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r1 = r3.animationSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
