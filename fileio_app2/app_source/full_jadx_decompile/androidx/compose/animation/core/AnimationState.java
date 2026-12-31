package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: AnimationState.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004BK\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u0010*\u001a\u00020+H\u0016R&\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n8F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n8F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR+\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\"\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010\u001dR&\u0010$\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00028\u0001@@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Landroidx/compose/animation/core/AnimationState;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/runtime/State;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialValue", "initialVelocityVector", "lastFrameTimeNanos", "", "finishedTimeNanos", "isRunning", "", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;JJZ)V", "<set-?>", "getFinishedTimeNanos", "()J", "setFinishedTimeNanos$animation_core_release", "(J)V", "()Z", "setRunning$animation_core_release", "(Z)V", "getLastFrameTimeNanos", "setLastFrameTimeNanos$animation_core_release", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "value", "getValue", "()Ljava/lang/Object;", "setValue$animation_core_release", "(Ljava/lang/Object;)V", "value$delegate", "Landroidx/compose/runtime/MutableState;", "velocity", "getVelocity", "velocityVector", "getVelocityVector", "()Landroidx/compose/animation/core/AnimationVector;", "setVelocityVector$animation_core_release", "(Landroidx/compose/animation/core/AnimationVector;)V", "Landroidx/compose/animation/core/AnimationVector;", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.runtime.State<T> {
    public static final int $stable = 0;
    private long finishedTimeNanos;
    private boolean isRunning;
    private long lastFrameTimeNanos;
    private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;
    private final androidx.compose.runtime.MutableState value$delegate;
    private V velocityVector;

    static {
            return
    }

    public AnimationState(androidx.compose.animation.core.TwoWayConverter<T, V> r3, T r4, V r5, long r6, long r8, boolean r10) {
            r2 = this;
            r2.<init>()
            r2.typeConverter = r3
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r2.value$delegate = r0
            if (r5 == 0) goto L15
            androidx.compose.animation.core.AnimationVector r5 = androidx.compose.animation.core.AnimationVectorsKt.copy(r5)
            if (r5 != 0) goto L19
        L15:
            androidx.compose.animation.core.AnimationVector r5 = androidx.compose.animation.core.AnimationStateKt.createZeroVectorFrom(r3, r4)
        L19:
            r2.velocityVector = r5
            r2.lastFrameTimeNanos = r6
            r2.finishedTimeNanos = r8
            r2.isRunning = r10
            return
    }

    public /* synthetic */ AnimationState(androidx.compose.animation.core.TwoWayConverter r11, java.lang.Object r12, androidx.compose.animation.core.AnimationVector r13, long r14, long r16, boolean r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            r10 = this;
            r0 = r19 & 4
            if (r0 == 0) goto L7
            r0 = 0
            r4 = r0
            goto L8
        L7:
            r4 = r13
        L8:
            r0 = r19 & 8
            r1 = -9223372036854775808
            if (r0 == 0) goto L10
            r5 = r1
            goto L11
        L10:
            r5 = r14
        L11:
            r0 = r19 & 16
            if (r0 == 0) goto L17
            r7 = r1
            goto L19
        L17:
            r7 = r16
        L19:
            r0 = r19 & 32
            if (r0 == 0) goto L20
            r0 = 0
            r9 = r0
            goto L22
        L20:
            r9 = r18
        L22:
            r1 = r10
            r2 = r11
            r3 = r12
            r1.<init>(r2, r3, r4, r5, r7, r9)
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

    public final androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
            r1 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
            return r0
    }

    @Override // androidx.compose.runtime.State
    public T getValue() {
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
            boolean r0 = r1.isRunning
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

    public final void setRunning$animation_core_release(boolean r1) {
            r0 = this;
            r0.isRunning = r1
            return
    }

    public void setValue$animation_core_release(T r2) {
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

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationState(value="
            r0.<init>(r1)
            java.lang.Object r1 = r3.getValue()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", velocity="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Object r1 = r3.getVelocity()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isRunning="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.isRunning
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lastFrameTimeNanos="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.lastFrameTimeNanos
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", finishedTimeNanos="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.finishedTimeNanos
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
