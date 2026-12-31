package androidx.compose.animation.core;
/* compiled from: AnimationState.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u001ai\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0002\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0006*\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\t2\u0006\u0010\n\u001a\u0002H\u00052\u0006\u0010\u000b\u001a\u0002H\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0001¢\u0006\u0002\u0010\u0010\u001aB\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00022\u0006\u0010\n\u001a\u00020\u00112\b\b\u0002\u0010\u000b\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0001\u001ak\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0002\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0006*\u00020\u0007*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u00022\b\b\u0002\u0010\u0014\u001a\u0002H\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u0001H\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0001¢\u0006\u0002\u0010\u0016\u001aT\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0002*\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0001\u001a3\u0010\u0018\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0006*\u00020\u0007*\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\t2\u0006\u0010\u0014\u001a\u0002H\u0005¢\u0006\u0002\u0010\u0019\"\u001d\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u001a"}, d2 = {"isFinished", "", "Landroidx/compose/animation/core/AnimationState;", "(Landroidx/compose/animation/core/AnimationState;)Z", "AnimationState", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "initialValue", "initialVelocity", "lastFrameTimeNanos", "", "finishedTimeNanos", "isRunning", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;JJZ)Landroidx/compose/animation/core/AnimationState;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "copy", "value", "velocityVector", "(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;JJZ)Landroidx/compose/animation/core/AnimationState;", "velocity", "createZeroVectorFrom", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;)Landroidx/compose/animation/core/AnimationVector;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationStateKt {
    public static final androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> AnimationState(float r10, float r11, long r12, long r14, boolean r16) {
            androidx.compose.animation.core.AnimationState r9 = new androidx.compose.animation.core.AnimationState
            kotlin.jvm.internal.FloatCompanionObject r0 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            java.lang.Float r2 = java.lang.Float.valueOf(r10)
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r11)
            r3 = r0
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            r0 = r9
            r4 = r12
            r6 = r14
            r8 = r16
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r9
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.AnimationState<T, V> AnimationState(androidx.compose.animation.core.TwoWayConverter<T, V> r10, T r11, T r12, long r13, long r15, boolean r17) {
            androidx.compose.animation.core.AnimationState r9 = new androidx.compose.animation.core.AnimationState
            kotlin.jvm.functions.Function1 r0 = r10.getConvertToVector()
            r1 = r12
            java.lang.Object r0 = r0.invoke(r12)
            r3 = r0
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            r0 = r9
            r1 = r10
            r2 = r11
            r4 = r13
            r6 = r15
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r9
    }

    public static /* synthetic */ androidx.compose.animation.core.AnimationState AnimationState$default(float r4, float r5, long r6, long r8, boolean r10, int r11, java.lang.Object r12) {
            r12 = r11 & 2
            if (r12 == 0) goto L5
            r5 = 0
        L5:
            r12 = r11 & 4
            r0 = -9223372036854775808
            if (r12 == 0) goto Ld
            r2 = r0
            goto Le
        Ld:
            r2 = r6
        Le:
            r6 = r11 & 8
            if (r6 == 0) goto L13
            goto L14
        L13:
            r0 = r8
        L14:
            r6 = r11 & 16
            if (r6 == 0) goto L19
            r10 = 0
        L19:
            r12 = r10
            r6 = r4
            r7 = r5
            r8 = r2
            r10 = r0
            androidx.compose.animation.core.AnimationState r4 = AnimationState(r6, r7, r8, r10, r12)
            return r4
    }

    public static /* synthetic */ androidx.compose.animation.core.AnimationState AnimationState$default(androidx.compose.animation.core.TwoWayConverter r11, java.lang.Object r12, java.lang.Object r13, long r14, long r16, boolean r18, int r19, java.lang.Object r20) {
            r0 = r19 & 8
            r1 = -9223372036854775808
            if (r0 == 0) goto L8
            r6 = r1
            goto L9
        L8:
            r6 = r14
        L9:
            r0 = r19 & 16
            if (r0 == 0) goto Lf
            r8 = r1
            goto L11
        Lf:
            r8 = r16
        L11:
            r0 = r19 & 32
            if (r0 == 0) goto L18
            r0 = 0
            r10 = r0
            goto L1a
        L18:
            r10 = r18
        L1a:
            r3 = r11
            r4 = r12
            r5 = r13
            androidx.compose.animation.core.AnimationState r0 = AnimationState(r3, r4, r5, r6, r8, r10)
            return r0
    }

    public static final androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> copy(androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r10, float r11, float r12, long r13, long r15, boolean r17) {
            androidx.compose.animation.core.AnimationState r9 = new androidx.compose.animation.core.AnimationState
            androidx.compose.animation.core.TwoWayConverter r1 = r10.getTypeConverter()
            java.lang.Float r2 = java.lang.Float.valueOf(r11)
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r12)
            r3 = r0
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            r0 = r9
            r4 = r13
            r6 = r15
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r9
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.AnimationState<T, V> copy(androidx.compose.animation.core.AnimationState<T, V> r10, T r11, V r12, long r13, long r15, boolean r17) {
            androidx.compose.animation.core.AnimationState r9 = new androidx.compose.animation.core.AnimationState
            androidx.compose.animation.core.TwoWayConverter r1 = r10.getTypeConverter()
            r0 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r15
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r9
    }

    public static /* synthetic */ androidx.compose.animation.core.AnimationState copy$default(androidx.compose.animation.core.AnimationState r5, float r6, float r7, long r8, long r10, boolean r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto Le
            java.lang.Object r6 = r5.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
        Le:
            r14 = r13 & 2
            if (r14 == 0) goto L1c
            androidx.compose.animation.core.AnimationVector r7 = r5.getVelocityVector()
            androidx.compose.animation.core.AnimationVector1D r7 = (androidx.compose.animation.core.AnimationVector1D) r7
            float r7 = r7.getValue()
        L1c:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L25
            long r8 = r5.getLastFrameTimeNanos()
        L25:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L2e
            long r10 = r5.getFinishedTimeNanos()
        L2e:
            r2 = r10
            r7 = r13 & 16
            if (r7 == 0) goto L37
            boolean r12 = r5.isRunning()
        L37:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r12 = r2
            r14 = r4
            androidx.compose.animation.core.AnimationState r5 = copy(r7, r8, r9, r10, r12, r14)
            return r5
    }

    public static /* synthetic */ androidx.compose.animation.core.AnimationState copy$default(androidx.compose.animation.core.AnimationState r5, java.lang.Object r6, androidx.compose.animation.core.AnimationVector r7, long r8, long r10, boolean r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L8
            java.lang.Object r6 = r5.getValue()
        L8:
            r14 = r13 & 2
            if (r14 == 0) goto L14
            androidx.compose.animation.core.AnimationVector r7 = r5.getVelocityVector()
            androidx.compose.animation.core.AnimationVector r7 = androidx.compose.animation.core.AnimationVectorsKt.copy(r7)
        L14:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L1d
            long r8 = r5.getLastFrameTimeNanos()
        L1d:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L26
            long r10 = r5.getFinishedTimeNanos()
        L26:
            r2 = r10
            r7 = r13 & 16
            if (r7 == 0) goto L2f
            boolean r12 = r5.isRunning()
        L2f:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r12 = r2
            r14 = r4
            androidx.compose.animation.core.AnimationState r5 = copy(r7, r8, r9, r10, r12, r14)
            return r5
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> V createZeroVectorFrom(androidx.compose.animation.core.TwoWayConverter<T, V> r0, T r1) {
            kotlin.jvm.functions.Function1 r0 = r0.getConvertToVector()
            java.lang.Object r0 = r0.invoke(r1)
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            r0.reset$animation_core_release()
            return r0
    }

    public static final boolean isFinished(androidx.compose.animation.core.AnimationState<?, ?> r4) {
            long r0 = r4.getFinishedTimeNanos()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lc
            r4 = 1
            goto Ld
        Lc:
            r4 = 0
        Ld:
            return r4
    }
}
