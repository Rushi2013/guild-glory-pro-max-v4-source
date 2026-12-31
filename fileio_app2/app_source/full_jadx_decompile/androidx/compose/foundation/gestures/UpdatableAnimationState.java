package androidx.compose.foundation.gestures;
/* compiled from: UpdatableAnimationState.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005JJ\u0010\u0013\u001a\u00020\u00142!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u001bH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState;", "", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "(Landroidx/compose/animation/core/AnimationSpec;)V", "isRunning", "", "lastFrameTime", "", "lastVelocity", "Landroidx/compose/animation/core/AnimationVector1D;", "value", "getValue", "()F", "setValue", "(F)V", "vectorizedSpec", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "animateToZero", "", "beforeFrame", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "valueDelta", "afterFrame", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class UpdatableAnimationState {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.gestures.UpdatableAnimationState.Companion Companion = null;
    @java.lang.Deprecated
    public static final float VisibilityThreshold = 0.01f;
    private static final androidx.compose.animation.core.AnimationVector1D ZeroVector = null;
    private boolean isRunning;
    private long lastFrameTime;
    private androidx.compose.animation.core.AnimationVector1D lastVelocity;
    private float value;
    private final androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> vectorizedSpec;

    /* compiled from: UpdatableAnimationState.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\t\u001a\u00020\n*\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState$Companion;", "", "()V", "VisibilityThreshold", "", "ZeroVector", "Landroidx/compose/animation/core/AnimationVector1D;", "getZeroVector", "()Landroidx/compose/animation/core/AnimationVector1D;", "isZeroish", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.animation.core.AnimationVector1D getZeroVector() {
                r1 = this;
                androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.foundation.gestures.UpdatableAnimationState.access$getZeroVector$cp()
                return r0
        }

        public final boolean isZeroish(float r2) {
                r1 = this;
                float r2 = java.lang.Math.abs(r2)
                r0 = 1008981770(0x3c23d70a, float:0.01)
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 >= 0) goto Ld
                r2 = 1
                goto Le
            Ld:
                r2 = 0
            Le:
                return r2
        }
    }

    static {
            androidx.compose.foundation.gestures.UpdatableAnimationState$Companion r0 = new androidx.compose.foundation.gestures.UpdatableAnimationState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.gestures.UpdatableAnimationState.Companion = r0
            r0 = 8
            androidx.compose.foundation.gestures.UpdatableAnimationState.$stable = r0
            androidx.compose.animation.core.AnimationVector1D r0 = new androidx.compose.animation.core.AnimationVector1D
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.gestures.UpdatableAnimationState.ZeroVector = r0
            return
    }

    public UpdatableAnimationState(androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3) {
            r2 = this;
            r2.<init>()
            kotlin.jvm.internal.FloatCompanionObject r0 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r0 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            androidx.compose.animation.core.VectorizedAnimationSpec r3 = r3.vectorize(r0)
            r2.vectorizedSpec = r3
            r0 = -9223372036854775808
            r2.lastFrameTime = r0
            androidx.compose.animation.core.AnimationVector1D r3 = androidx.compose.foundation.gestures.UpdatableAnimationState.ZeroVector
            r2.lastVelocity = r3
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.UpdatableAnimationState.Companion access$getCompanion$p() {
            androidx.compose.foundation.gestures.UpdatableAnimationState$Companion r0 = androidx.compose.foundation.gestures.UpdatableAnimationState.Companion
            return r0
    }

    public static final /* synthetic */ long access$getLastFrameTime$p(androidx.compose.foundation.gestures.UpdatableAnimationState r2) {
            long r0 = r2.lastFrameTime
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector1D access$getLastVelocity$p(androidx.compose.foundation.gestures.UpdatableAnimationState r0) {
            androidx.compose.animation.core.AnimationVector1D r0 = r0.lastVelocity
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec access$getVectorizedSpec$p(androidx.compose.foundation.gestures.UpdatableAnimationState r0) {
            androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> r0 = r0.vectorizedSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector1D access$getZeroVector$cp() {
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.foundation.gestures.UpdatableAnimationState.ZeroVector
            return r0
    }

    public static final /* synthetic */ void access$setLastFrameTime$p(androidx.compose.foundation.gestures.UpdatableAnimationState r0, long r1) {
            r0.lastFrameTime = r1
            return
    }

    public static final /* synthetic */ void access$setLastVelocity$p(androidx.compose.foundation.gestures.UpdatableAnimationState r0, androidx.compose.animation.core.AnimationVector1D r1) {
            r0.lastVelocity = r1
            return
    }

    public final java.lang.Object animateToZero(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            r12 = this;
            boolean r0 = r15 instanceof androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1
            if (r0 == 0) goto L14
            r0 = r15
            androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1 r0 = (androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r15 = r0.label
            int r15 = r15 - r2
            r0.label = r15
            goto L19
        L14:
            androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1 r0 = new androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1
            r0.<init>(r12, r15)
        L19:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = -9223372036854775808
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L60
            if (r2 == r8) goto L45
            if (r2 != r7) goto L3d
            java.lang.Object r13 = r0.L$1
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            java.lang.Object r14 = r0.L$0
            androidx.compose.foundation.gestures.UpdatableAnimationState r14 = (androidx.compose.foundation.gestures.UpdatableAnimationState) r14
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L3a
            goto Ld8
        L3a:
            r13 = move-exception
            goto Le6
        L3d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L45:
            float r13 = r0.F$0
            java.lang.Object r14 = r0.L$2
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            java.lang.Object r2 = r0.L$1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.Object r9 = r0.L$0
            androidx.compose.foundation.gestures.UpdatableAnimationState r9 = (androidx.compose.foundation.gestures.UpdatableAnimationState) r9
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L5c
            r15 = r9
            r11 = r0
            r0 = r14
            r14 = r2
            r2 = r11
            goto La7
        L5c:
            r13 = move-exception
            r14 = r9
            goto Le6
        L60:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r15 = r12.isRunning
            if (r15 != 0) goto Lef
            kotlin.coroutines.CoroutineContext r15 = r0.getContext()
            androidx.compose.ui.MotionDurationScale$Key r2 = androidx.compose.ui.MotionDurationScale.Key
            kotlin.coroutines.CoroutineContext$Key r2 = (kotlin.coroutines.CoroutineContext.Key) r2
            kotlin.coroutines.CoroutineContext$Element r15 = r15.get(r2)
            androidx.compose.ui.MotionDurationScale r15 = (androidx.compose.ui.MotionDurationScale) r15
            if (r15 == 0) goto L7c
            float r15 = r15.getScaleFactor()
            goto L7e
        L7c:
            r15 = 1065353216(0x3f800000, float:1.0)
        L7e:
            r12.isRunning = r8
            r2 = r0
            r0 = r14
            r14 = r13
            r13 = r15
            r15 = r12
        L85:
            androidx.compose.foundation.gestures.UpdatableAnimationState$Companion r9 = androidx.compose.foundation.gestures.UpdatableAnimationState.Companion     // Catch: java.lang.Throwable -> Lb3
            float r10 = r15.value     // Catch: java.lang.Throwable -> Lb3
            boolean r9 = r9.isZeroish(r10)     // Catch: java.lang.Throwable -> Lb3
            if (r9 != 0) goto Lae
            androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$4 r9 = new androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$4     // Catch: java.lang.Throwable -> Lb3
            r9.<init>(r15, r13, r14)     // Catch: java.lang.Throwable -> Lb3
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9     // Catch: java.lang.Throwable -> Lb3
            r2.L$0 = r15     // Catch: java.lang.Throwable -> Lb3
            r2.L$1 = r14     // Catch: java.lang.Throwable -> Lb3
            r2.L$2 = r0     // Catch: java.lang.Throwable -> Lb3
            r2.F$0 = r13     // Catch: java.lang.Throwable -> Lb3
            r2.label = r8     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r9 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r9, r2)     // Catch: java.lang.Throwable -> Lb3
            if (r9 != r1) goto La7
            return r1
        La7:
            r0.invoke()     // Catch: java.lang.Throwable -> Lb3
            int r9 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r9 != 0) goto L85
        Lae:
            r13 = r0
            r11 = r15
            r15 = r14
            r14 = r11
            goto Lb6
        Lb3:
            r13 = move-exception
            r14 = r15
            goto Le6
        Lb6:
            float r0 = r14.value     // Catch: java.lang.Throwable -> L3a
            float r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L3a
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto Lc1
            goto Ldb
        Lc1:
            androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$5 r0 = new androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$5     // Catch: java.lang.Throwable -> L3a
            r0.<init>(r14, r15)     // Catch: java.lang.Throwable -> L3a
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Throwable -> L3a
            r2.L$0 = r14     // Catch: java.lang.Throwable -> L3a
            r2.L$1 = r13     // Catch: java.lang.Throwable -> L3a
            r15 = 0
            r2.L$2 = r15     // Catch: java.lang.Throwable -> L3a
            r2.label = r7     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r15 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r0, r2)     // Catch: java.lang.Throwable -> L3a
            if (r15 != r1) goto Ld8
            return r1
        Ld8:
            r13.invoke()     // Catch: java.lang.Throwable -> L3a
        Ldb:
            r14.lastFrameTime = r5
            androidx.compose.animation.core.AnimationVector1D r13 = androidx.compose.foundation.gestures.UpdatableAnimationState.ZeroVector
            r14.lastVelocity = r13
            r14.isRunning = r4
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Le6:
            r14.lastFrameTime = r5
            androidx.compose.animation.core.AnimationVector1D r15 = androidx.compose.foundation.gestures.UpdatableAnimationState.ZeroVector
            r14.lastVelocity = r15
            r14.isRunning = r4
            throw r13
        Lef:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "animateToZero called while previous animation is running"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
    }

    public final float getValue() {
            r1 = this;
            float r0 = r1.value
            return r0
    }

    public final void setValue(float r1) {
            r0 = this;
            r0.value = r1
            return
    }
}
