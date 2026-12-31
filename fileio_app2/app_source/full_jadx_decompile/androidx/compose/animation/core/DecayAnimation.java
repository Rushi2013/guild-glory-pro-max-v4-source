package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: Animation.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B9\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0002\u0010\u000bB9\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0002\u0010\rB7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0002\u0010\u000fJ\u0015\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u00028\u00012\u0006\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010'R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u00028\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0013\u0010\t\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0019\u001a\u00028\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0013\u0010\n\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001eR\u0016\u0010\u001f\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b \u0010\u0017R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Landroidx/compose/animation/core/DecayAnimation;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/Animation;", "animationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialValue", "initialVelocityVector", "(Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "initialVelocity", "(Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;)V", "Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;", "(Landroidx/compose/animation/core/VectorizedDecayAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;)V", "durationNanos", "", "getDurationNanos", "()J", "endVelocity", "Landroidx/compose/animation/core/AnimationVector;", "getInitialValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "initialValueVector", "getInitialVelocityVector", "()Landroidx/compose/animation/core/AnimationVector;", "isInfinite", "", "()Z", "targetValue", "getTargetValue", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "getValueFromNanos", "playTimeNanos", "(J)Ljava/lang/Object;", "getVelocityVectorFromNanos", "(J)Landroidx/compose/animation/core/AnimationVector;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DecayAnimation<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.Animation<T, V> {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.VectorizedDecayAnimationSpec<V> animationSpec;
    private final long durationNanos;
    private final V endVelocity;
    private final T initialValue;
    private final V initialValueVector;
    private final V initialVelocityVector;
    private final boolean isInfinite;
    private final T targetValue;
    private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;

    static {
            return
    }

    public DecayAnimation(androidx.compose.animation.core.DecayAnimationSpec<T> r1, androidx.compose.animation.core.TwoWayConverter<T, V> r2, T r3, V r4) {
            r0 = this;
            androidx.compose.animation.core.VectorizedDecayAnimationSpec r1 = r1.vectorize(r2)
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public DecayAnimation(androidx.compose.animation.core.DecayAnimationSpec<T> r2, androidx.compose.animation.core.TwoWayConverter<T, V> r3, T r4, T r5) {
            r1 = this;
            androidx.compose.animation.core.VectorizedDecayAnimationSpec r2 = r2.vectorize(r3)
            kotlin.jvm.functions.Function1 r0 = r3.getConvertToVector()
            java.lang.Object r5 = r0.invoke(r5)
            androidx.compose.animation.core.AnimationVector r5 = (androidx.compose.animation.core.AnimationVector) r5
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public DecayAnimation(androidx.compose.animation.core.VectorizedDecayAnimationSpec<V> r3, androidx.compose.animation.core.TwoWayConverter<T, V> r4, T r5, V r6) {
            r2 = this;
            r2.<init>()
            r2.animationSpec = r3
            r2.typeConverter = r4
            r2.initialValue = r5
            androidx.compose.animation.core.TwoWayConverter r4 = r2.getTypeConverter()
            kotlin.jvm.functions.Function1 r4 = r4.getConvertToVector()
            java.lang.Object r4 = r4.invoke(r5)
            androidx.compose.animation.core.AnimationVector r4 = (androidx.compose.animation.core.AnimationVector) r4
            r2.initialValueVector = r4
            androidx.compose.animation.core.AnimationVector r5 = androidx.compose.animation.core.AnimationVectorsKt.copy(r6)
            r2.initialVelocityVector = r5
            androidx.compose.animation.core.TwoWayConverter r5 = r2.getTypeConverter()
            kotlin.jvm.functions.Function1 r5 = r5.getConvertFromVector()
            androidx.compose.animation.core.AnimationVector r0 = r3.getTargetValue(r4, r6)
            java.lang.Object r5 = r5.invoke(r0)
            r2.targetValue = r5
            long r0 = r3.getDurationNanos(r4, r6)
            r2.durationNanos = r0
            long r0 = r2.getDurationNanos()
            androidx.compose.animation.core.AnimationVector r3 = r3.getVelocityFromNanos(r0, r4, r6)
            androidx.compose.animation.core.AnimationVector r3 = androidx.compose.animation.core.AnimationVectorsKt.copy(r3)
            r2.endVelocity = r3
            int r3 = r3.getSize$animation_core_release()
            r4 = 0
        L4a:
            if (r4 >= r3) goto L69
            V extends androidx.compose.animation.core.AnimationVector r5 = r2.endVelocity
            float r6 = r5.get$animation_core_release(r4)
            androidx.compose.animation.core.VectorizedDecayAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r2.animationSpec
            float r0 = r0.getAbsVelocityThreshold()
            float r0 = -r0
            androidx.compose.animation.core.VectorizedDecayAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r1 = r2.animationSpec
            float r1 = r1.getAbsVelocityThreshold()
            float r6 = kotlin.ranges.RangesKt.coerceIn(r6, r0, r1)
            r5.set$animation_core_release(r4, r6)
            int r4 = r4 + 1
            goto L4a
        L69:
            return
    }

    @Override // androidx.compose.animation.core.Animation
    public long getDurationNanos() {
            r2 = this;
            long r0 = r2.durationNanos
            return r0
    }

    public final T getInitialValue() {
            r1 = this;
            T r0 = r1.initialValue
            return r0
    }

    public final V getInitialVelocityVector() {
            r1 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r1.initialVelocityVector
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public T getTargetValue() {
            r1 = this;
            T r0 = r1.targetValue
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
            r1 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
            return r0
    }

    @Override // androidx.compose.animation.core.Animation
    public T getValueFromNanos(long r5) {
            r4 = this;
            boolean r0 = r4.isFinishedFromNanos(r5)
            if (r0 != 0) goto L1d
            androidx.compose.animation.core.TwoWayConverter r0 = r4.getTypeConverter()
            kotlin.jvm.functions.Function1 r0 = r0.getConvertFromVector()
            androidx.compose.animation.core.VectorizedDecayAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r1 = r4.animationSpec
            V extends androidx.compose.animation.core.AnimationVector r2 = r4.initialValueVector
            V extends androidx.compose.animation.core.AnimationVector r3 = r4.initialVelocityVector
            androidx.compose.animation.core.AnimationVector r5 = r1.getValueFromNanos(r5, r2, r3)
            java.lang.Object r5 = r0.invoke(r5)
            return r5
        L1d:
            java.lang.Object r5 = r4.getTargetValue()
            return r5
    }

    @Override // androidx.compose.animation.core.Animation
    public V getVelocityVectorFromNanos(long r4) {
            r3 = this;
            boolean r0 = r3.isFinishedFromNanos(r4)
            if (r0 != 0) goto L11
            androidx.compose.animation.core.VectorizedDecayAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r3.animationSpec
            V extends androidx.compose.animation.core.AnimationVector r1 = r3.initialValueVector
            V extends androidx.compose.animation.core.AnimationVector r2 = r3.initialVelocityVector
            androidx.compose.animation.core.AnimationVector r4 = r0.getVelocityFromNanos(r4, r1, r2)
            return r4
        L11:
            V extends androidx.compose.animation.core.AnimationVector r4 = r3.endVelocity
            return r4
    }

    @Override // androidx.compose.animation.core.Animation
    public boolean isInfinite() {
            r1 = this;
            boolean r0 = r1.isInfinite
            return r0
    }
}
