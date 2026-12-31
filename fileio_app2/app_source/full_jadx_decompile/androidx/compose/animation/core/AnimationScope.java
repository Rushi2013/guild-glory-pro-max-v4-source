package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: AnimationState.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004BY\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\u0010\u0012J\u0006\u00103\u001a\u00020\u0011J\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000105R&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n8F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\r\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n8F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000b\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R+\u0010&\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u001d\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010)R\u0011\u0010+\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b,\u0010\"R&\u0010-\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00028\u0001@@X\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00066"}, d2 = {"Landroidx/compose/animation/core/AnimationScope;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "initialValue", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialVelocityVector", "lastFrameTimeNanos", "", "targetValue", "startTimeNanos", "isRunning", "", "onCancel", "Lkotlin/Function0;", "", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationVector;JLjava/lang/Object;JZLkotlin/jvm/functions/Function0;)V", "<set-?>", "finishedTimeNanos", "getFinishedTimeNanos", "()J", "setFinishedTimeNanos$animation_core_release", "(J)V", "()Z", "setRunning$animation_core_release", "(Z)V", "isRunning$delegate", "Landroidx/compose/runtime/MutableState;", "getLastFrameTimeNanos", "setLastFrameTimeNanos$animation_core_release", "getStartTimeNanos", "getTargetValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "value", "getValue", "setValue$animation_core_release", "(Ljava/lang/Object;)V", "value$delegate", "velocity", "getVelocity", "velocityVector", "getVelocityVector", "()Landroidx/compose/animation/core/AnimationVector;", "setVelocityVector$animation_core_release", "(Landroidx/compose/animation/core/AnimationVector;)V", "Landroidx/compose/animation/core/AnimationVector;", "cancelAnimation", "toAnimationState", "Landroidx/compose/animation/core/AnimationState;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationScope<T, V extends androidx.compose.animation.core.AnimationVector> {
    public static final int $stable = 8;
    private long finishedTimeNanos;
    private final androidx.compose.runtime.MutableState isRunning$delegate;
    private long lastFrameTimeNanos;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onCancel;
    private final long startTimeNanos;
    private final T targetValue;
    private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;
    private final androidx.compose.runtime.MutableState value$delegate;
    private V velocityVector;

    static {
            return
    }

    public AnimationScope(T r1, androidx.compose.animation.core.TwoWayConverter<T, V> r2, V r3, long r4, T r6, long r7, boolean r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10) {
            r0 = this;
            r0.<init>()
            r0.typeConverter = r2
            r0.targetValue = r6
            r0.startTimeNanos = r7
            r0.onCancel = r10
            r2 = 0
            r6 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r6, r2)
            r0.value$delegate = r1
            androidx.compose.animation.core.AnimationVector r1 = androidx.compose.animation.core.AnimationVectorsKt.copy(r3)
            r0.velocityVector = r1
            r0.lastFrameTimeNanos = r4
            r3 = -9223372036854775808
            r0.finishedTimeNanos = r3
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r6, r2)
            r0.isRunning$delegate = r1
            return
    }

    public final void cancelAnimation() {
            r1 = this;
            r0 = 0
            r1.setRunning$animation_core_release(r0)
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onCancel
            r0.invoke()
            return
    }

    public final long getFinishedTimeNanos() {
            r2 = this;
            long r0 = r2.finishedTimeNanos
            return r0
    }

    public final long getLastFrameTimeNanos() {
            r2 = this;
            long r0 = r2.lastFrameTimeNanos
            return r0
    }

    public final long getStartTimeNanos() {
            r2 = this;
            long r0 = r2.startTimeNanos
            return r0
    }

    public final T getTargetValue() {
            r1 = this;
            T r0 = r1.targetValue
            return r0
    }

    public final androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
            r1 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
            return r0
    }

    public final T getValue() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final T getVelocity() {
            r2 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r2.typeConverter
            kotlin.jvm.functions.Function1 r0 = r0.getConvertFromVector()
            V extends androidx.compose.animation.core.AnimationVector r1 = r2.velocityVector
            java.lang.Object r0 = r0.invoke(r1)
            return r0
    }

    public final V getVelocityVector() {
            r1 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r1.velocityVector
            return r0
    }

    public final boolean isRunning() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRunning$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void setFinishedTimeNanos$animation_core_release(long r1) {
            r0 = this;
            r0.finishedTimeNanos = r1
            return
    }

    public final void setLastFrameTimeNanos$animation_core_release(long r1) {
            r0 = this;
            r0.lastFrameTimeNanos = r1
            return
    }

    public final void setRunning$animation_core_release(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRunning$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setValue$animation_core_release(T r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            r0.setValue(r2)
            return
    }

    public final void setVelocityVector$animation_core_release(V r1) {
            r0 = this;
            r0.velocityVector = r1
            return
    }

    public final androidx.compose.animation.core.AnimationState<T, V> toAnimationState() {
            r10 = this;
            androidx.compose.animation.core.AnimationState r9 = new androidx.compose.animation.core.AnimationState
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r10.typeConverter
            java.lang.Object r2 = r10.getValue()
            V extends androidx.compose.animation.core.AnimationVector r3 = r10.velocityVector
            long r4 = r10.lastFrameTimeNanos
            long r6 = r10.finishedTimeNanos
            boolean r8 = r10.isRunning()
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r9
    }
}
