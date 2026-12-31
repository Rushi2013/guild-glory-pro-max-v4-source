package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 X*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002XYB\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u000e\u0010<\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010=J*\u0010>\u001a\u00020\b2\b\b\u0002\u00101\u001a\u00028\u00002\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010@H\u0086@¢\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010=J\b\u0010C\u001a\u00020\bH\u0002J\b\u0010D\u001a\u00020\bH\u0002J\r\u0010E\u001a\u00020\bH\u0000¢\u0006\u0002\bFJ\r\u0010G\u001a\u00020\bH\u0000¢\u0006\u0002\bHJ\u0018\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u0007H\u0002J\u000e\u0010L\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010=J\"\u0010M\u001a\u00020\b2\b\b\u0001\u0010#\u001a\u00020!2\b\b\u0002\u00101\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010NJ\b\u0010O\u001a\u00020\bH\u0002J\u0016\u0010P\u001a\u00020\b2\u0006\u00101\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010QJ\u001b\u0010R\u001a\u00020\b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000;H\u0010¢\u0006\u0002\bSJ\r\u0010T\u001a\u00020\bH\u0010¢\u0006\u0002\bUJ\u000e\u0010V\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010=J\u000e\u0010W\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010=R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u00028\u0000X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0004R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0004R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010#\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\b00X\u0082\u0004¢\u0006\u0002\n\u0000R+\u00101\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u001f\u001a\u0004\b2\u0010\u000b\"\u0004\b3\u0010\u0004R\u001a\u00105\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010:\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState;", "S", "Landroidx/compose/animation/core/TransitionState;", "initialState", "(Ljava/lang/Object;)V", "animateOneFrameLambda", "Lkotlin/Function1;", "", "", "composedTargetState", "getComposedTargetState$animation_core_release", "()Ljava/lang/Object;", "setComposedTargetState$animation_core_release", "Ljava/lang/Object;", "compositionContinuation", "Lkotlinx/coroutines/CancellableContinuation;", "getCompositionContinuation$animation_core_release", "()Lkotlinx/coroutines/CancellableContinuation;", "setCompositionContinuation$animation_core_release", "(Lkotlinx/coroutines/CancellableContinuation;)V", "compositionContinuationMutex", "Lkotlinx/coroutines/sync/Mutex;", "getCompositionContinuationMutex$animation_core_release", "()Lkotlinx/coroutines/sync/Mutex;", "currentAnimation", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "<set-?>", "currentState", "getCurrentState", "setCurrentState$animation_core_release", "currentState$delegate", "Landroidx/compose/runtime/MutableState;", "durationScale", "", "firstFrameLambda", "fraction", "getFraction", "()F", "setFraction", "(F)V", "fraction$delegate", "Landroidx/compose/runtime/MutableFloatState;", "initialValueAnimations", "Landroidx/collection/MutableObjectList;", "lastFrameTimeNanos", "mutatorMutex", "Landroidx/compose/animation/core/MutatorMutex;", "recalculateTotalDurationNanos", "Lkotlin/Function0;", "targetState", "getTargetState", "setTargetState$animation_core_release", "targetState$delegate", "totalDurationNanos", "getTotalDurationNanos$animation_core_release", "()J", "setTotalDurationNanos$animation_core_release", "(J)V", "transition", "Landroidx/compose/animation/core/Transition;", "animateOneFrame", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateTo", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "(Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doOneFrame", "endAllAnimations", "moveAnimationToInitialState", "observeTotalDuration", "observeTotalDuration$animation_core_release", "onTotalDurationChanged", "onTotalDurationChanged$animation_core_release", "recalculateAnimationValue", "animation", "deltaPlayTimeNanos", "runAnimations", "seekTo", "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seekToFraction", "snapTo", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transitionConfigured", "transitionConfigured$animation_core_release", "transitionRemoved", "transitionRemoved$animation_core_release", "waitForComposition", "waitForCompositionAfterTargetStateChange", "Companion", "SeekingAnimationState", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SeekableTransitionState<S> extends androidx.compose.animation.core.TransitionState<S> {
    public static final int $stable = 0;
    private static final androidx.compose.animation.core.SeekableTransitionState.Companion Companion = null;
    private static final androidx.compose.animation.core.AnimationVector1D Target1 = null;
    private static final androidx.compose.animation.core.AnimationVector1D ZeroVelocity = null;
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> animateOneFrameLambda;
    private S composedTargetState;
    private kotlinx.coroutines.CancellableContinuation<? super S> compositionContinuation;
    private final kotlinx.coroutines.sync.Mutex compositionContinuationMutex;
    private androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState currentAnimation;
    private final androidx.compose.runtime.MutableState currentState$delegate;
    private float durationScale;
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> firstFrameLambda;
    private final androidx.compose.runtime.MutableFloatState fraction$delegate;
    private final androidx.collection.MutableObjectList<androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState> initialValueAnimations;
    private long lastFrameTimeNanos;
    private final androidx.compose.animation.core.MutatorMutex mutatorMutex;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> recalculateTotalDurationNanos;
    private final androidx.compose.runtime.MutableState targetState$delegate;
    private long totalDurationNanos;
    private androidx.compose.animation.core.Transition<S> transition;

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState$Companion;", "", "()V", "Target1", "Landroidx/compose/animation/core/AnimationVector1D;", "getTarget1", "()Landroidx/compose/animation/core/AnimationVector1D;", "ZeroVelocity", "getZeroVelocity", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.animation.core.AnimationVector1D getTarget1() {
                r1 = this;
                androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.SeekableTransitionState.access$getTarget1$cp()
                return r0
        }

        public final androidx.compose.animation.core.AnimationVector1D getZeroVelocity() {
                r1 = this;
                androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.SeekableTransitionState.access$getZeroVelocity$cp()
                return r0
        }
    }

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020*H\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u000fR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "", "()V", "animationSpec", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector1D;", "getAnimationSpec", "()Landroidx/compose/animation/core/VectorizedAnimationSpec;", "setAnimationSpec", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;)V", "animationSpecDuration", "", "getAnimationSpecDuration", "()J", "setAnimationSpecDuration", "(J)V", "durationNanos", "getDurationNanos", "setDurationNanos", "initialVelocity", "getInitialVelocity", "()Landroidx/compose/animation/core/AnimationVector1D;", "setInitialVelocity", "(Landroidx/compose/animation/core/AnimationVector1D;)V", "isComplete", "", "()Z", "setComplete", "(Z)V", "progressNanos", "getProgressNanos", "setProgressNanos", "start", "getStart", "setStart", "value", "", "getValue", "()F", "setValue", "(F)V", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SeekingAnimationState {
        public static final int $stable = 8;
        private androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> animationSpec;
        private long animationSpecDuration;
        private long durationNanos;
        private androidx.compose.animation.core.AnimationVector1D initialVelocity;
        private boolean isComplete;
        private long progressNanos;
        private androidx.compose.animation.core.AnimationVector1D start;
        private float value;

        static {
                return
        }

        public SeekingAnimationState() {
                r2 = this;
                r2.<init>()
                androidx.compose.animation.core.AnimationVector1D r0 = new androidx.compose.animation.core.AnimationVector1D
                r1 = 0
                r0.<init>(r1)
                r2.start = r0
                return
        }

        public final androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> getAnimationSpec() {
                r1 = this;
                androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> r0 = r1.animationSpec
                return r0
        }

        public final long getAnimationSpecDuration() {
                r2 = this;
                long r0 = r2.animationSpecDuration
                return r0
        }

        public final long getDurationNanos() {
                r2 = this;
                long r0 = r2.durationNanos
                return r0
        }

        public final androidx.compose.animation.core.AnimationVector1D getInitialVelocity() {
                r1 = this;
                androidx.compose.animation.core.AnimationVector1D r0 = r1.initialVelocity
                return r0
        }

        public final long getProgressNanos() {
                r2 = this;
                long r0 = r2.progressNanos
                return r0
        }

        public final androidx.compose.animation.core.AnimationVector1D getStart() {
                r1 = this;
                androidx.compose.animation.core.AnimationVector1D r0 = r1.start
                return r0
        }

        public final float getValue() {
                r1 = this;
                float r0 = r1.value
                return r0
        }

        public final boolean isComplete() {
                r1 = this;
                boolean r0 = r1.isComplete
                return r0
        }

        public final void setAnimationSpec(androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> r1) {
                r0 = this;
                r0.animationSpec = r1
                return
        }

        public final void setAnimationSpecDuration(long r1) {
                r0 = this;
                r0.animationSpecDuration = r1
                return
        }

        public final void setComplete(boolean r1) {
                r0 = this;
                r0.isComplete = r1
                return
        }

        public final void setDurationNanos(long r1) {
                r0 = this;
                r0.durationNanos = r1
                return
        }

        public final void setInitialVelocity(androidx.compose.animation.core.AnimationVector1D r1) {
                r0 = this;
                r0.initialVelocity = r1
                return
        }

        public final void setProgressNanos(long r1) {
                r0 = this;
                r0.progressNanos = r1
                return
        }

        public final void setStart(androidx.compose.animation.core.AnimationVector1D r1) {
                r0 = this;
                r0.start = r1
                return
        }

        public final void setValue(float r1) {
                r0 = this;
                r0.value = r1
                return
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "progress nanos: "
                r0.<init>(r1)
                long r1 = r3.progressNanos
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", animationSpec: "
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.animation.core.VectorizedAnimationSpec<androidx.compose.animation.core.AnimationVector1D> r1 = r3.animationSpec
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isComplete: "
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r3.isComplete
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", value: "
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r3.value
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", start: "
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.animation.core.AnimationVector1D r1 = r3.start
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", initialVelocity: "
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.animation.core.AnimationVector1D r1 = r3.initialVelocity
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", durationNanos: "
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.durationNanos
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", animationSpecDuration: "
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.animationSpecDuration
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            androidx.compose.animation.core.SeekableTransitionState$Companion r0 = new androidx.compose.animation.core.SeekableTransitionState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.animation.core.SeekableTransitionState.Companion = r0
            r0 = 8
            androidx.compose.animation.core.SeekableTransitionState.$stable = r0
            androidx.compose.animation.core.AnimationVector1D r0 = new androidx.compose.animation.core.AnimationVector1D
            r1 = 0
            r0.<init>(r1)
            androidx.compose.animation.core.SeekableTransitionState.ZeroVelocity = r0
            androidx.compose.animation.core.AnimationVector1D r0 = new androidx.compose.animation.core.AnimationVector1D
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1)
            androidx.compose.animation.core.SeekableTransitionState.Target1 = r0
            return
    }

    public SeekableTransitionState(S r5) {
            r4 = this;
            r0 = 0
            r4.<init>(r0)
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r4.targetState$delegate = r2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r4.currentState$delegate = r1
            r4.composedTargetState = r5
            androidx.compose.animation.core.SeekableTransitionState$recalculateTotalDurationNanos$1 r5 = new androidx.compose.animation.core.SeekableTransitionState$recalculateTotalDurationNanos$1
            r5.<init>(r4)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r4.recalculateTotalDurationNanos = r5
            r5 = 0
            androidx.compose.runtime.MutableFloatState r5 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r5)
            r4.fraction$delegate = r5
            r5 = 0
            r1 = 1
            kotlinx.coroutines.sync.Mutex r2 = kotlinx.coroutines.sync.MutexKt.Mutex$default(r5, r1, r0)
            r4.compositionContinuationMutex = r2
            androidx.compose.animation.core.MutatorMutex r2 = new androidx.compose.animation.core.MutatorMutex
            r2.<init>()
            r4.mutatorMutex = r2
            r2 = -9223372036854775808
            r4.lastFrameTimeNanos = r2
            androidx.collection.MutableObjectList r2 = new androidx.collection.MutableObjectList
            r2.<init>(r5, r1, r0)
            r4.initialValueAnimations = r2
            androidx.compose.animation.core.SeekableTransitionState$firstFrameLambda$1 r5 = new androidx.compose.animation.core.SeekableTransitionState$firstFrameLambda$1
            r5.<init>(r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r4.firstFrameLambda = r5
            androidx.compose.animation.core.SeekableTransitionState$animateOneFrameLambda$1 r5 = new androidx.compose.animation.core.SeekableTransitionState$animateOneFrameLambda$1
            r5.<init>(r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r4.animateOneFrameLambda = r5
            return
    }

    public static final /* synthetic */ java.lang.Object access$animateOneFrame(androidx.compose.animation.core.SeekableTransitionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.animateOneFrame(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$doOneFrame(androidx.compose.animation.core.SeekableTransitionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.doOneFrame(r1)
            return r0
    }

    public static final /* synthetic */ void access$endAllAnimations(androidx.compose.animation.core.SeekableTransitionState r0) {
            r0.endAllAnimations()
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState.Companion access$getCompanion$p() {
            androidx.compose.animation.core.SeekableTransitionState$Companion r0 = androidx.compose.animation.core.SeekableTransitionState.Companion
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState access$getCurrentAnimation$p(androidx.compose.animation.core.SeekableTransitionState r0) {
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r0 = r0.currentAnimation
            return r0
    }

    public static final /* synthetic */ float access$getDurationScale$p(androidx.compose.animation.core.SeekableTransitionState r0) {
            float r0 = r0.durationScale
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableObjectList access$getInitialValueAnimations$p(androidx.compose.animation.core.SeekableTransitionState r0) {
            androidx.collection.MutableObjectList<androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState> r0 = r0.initialValueAnimations
            return r0
    }

    public static final /* synthetic */ long access$getLastFrameTimeNanos$p(androidx.compose.animation.core.SeekableTransitionState r2) {
            long r0 = r2.lastFrameTimeNanos
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector1D access$getTarget1$cp() {
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.SeekableTransitionState.Target1
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Transition access$getTransition$p(androidx.compose.animation.core.SeekableTransitionState r0) {
            androidx.compose.animation.core.Transition<S> r0 = r0.transition
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector1D access$getZeroVelocity$cp() {
            androidx.compose.animation.core.AnimationVector1D r0 = androidx.compose.animation.core.SeekableTransitionState.ZeroVelocity
            return r0
    }

    public static final /* synthetic */ void access$moveAnimationToInitialState(androidx.compose.animation.core.SeekableTransitionState r0) {
            r0.moveAnimationToInitialState()
            return
    }

    public static final /* synthetic */ void access$recalculateAnimationValue(androidx.compose.animation.core.SeekableTransitionState r0, androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState r1, long r2) {
            r0.recalculateAnimationValue(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$runAnimations(androidx.compose.animation.core.SeekableTransitionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.runAnimations(r1)
            return r0
    }

    public static final /* synthetic */ void access$seekToFraction(androidx.compose.animation.core.SeekableTransitionState r0) {
            r0.seekToFraction()
            return
    }

    public static final /* synthetic */ void access$setCurrentAnimation$p(androidx.compose.animation.core.SeekableTransitionState r0, androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState r1) {
            r0.currentAnimation = r1
            return
    }

    public static final /* synthetic */ void access$setFraction(androidx.compose.animation.core.SeekableTransitionState r0, float r1) {
            r0.setFraction(r1)
            return
    }

    public static final /* synthetic */ void access$setLastFrameTimeNanos$p(androidx.compose.animation.core.SeekableTransitionState r0, long r1) {
            r0.lastFrameTimeNanos = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$waitForComposition(androidx.compose.animation.core.SeekableTransitionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.waitForComposition(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$waitForCompositionAfterTargetStateChange(androidx.compose.animation.core.SeekableTransitionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.waitForCompositionAfterTargetStateChange(r1)
            return r0
    }

    private final java.lang.Object animateOneFrame(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            kotlin.coroutines.CoroutineContext r0 = r3.getContext()
            float r0 = androidx.compose.animation.core.SuspendAnimationKt.getDurationScale(r0)
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L13
            r2.endAllAnimations()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L13:
            r2.durationScale = r0
            kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> r0 = r2.animateOneFrameLambda
            java.lang.Object r3 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r0, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L22
            return r3
        L22:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public static /* synthetic */ java.lang.Object animateTo$default(androidx.compose.animation.core.SeekableTransitionState r0, java.lang.Object r1, androidx.compose.animation.core.FiniteAnimationSpec r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            java.lang.Object r1 = r0.getTargetState()
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto Ld
            r2 = 0
        Ld:
            java.lang.Object r0 = r0.animateTo(r1, r2, r3)
            return r0
    }

    private final java.lang.Object doOneFrame(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            long r0 = r4.lastFrameTimeNanos
            r2 = -9223372036854775808
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> r0 = r4.firstFrameLambda
            java.lang.Object r5 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r0, r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r0) goto L15
            return r5
        L15:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L18:
            java.lang.Object r5 = r4.animateOneFrame(r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r0) goto L23
            return r5
        L23:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private final void endAllAnimations() {
            r1 = this;
            androidx.compose.animation.core.Transition<S> r0 = r1.transition
            if (r0 == 0) goto L7
            r0.clearInitialAnimations$animation_core_release()
        L7:
            androidx.collection.MutableObjectList<androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState> r0 = r1.initialValueAnimations
            r0.clear()
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r0 = r1.currentAnimation
            if (r0 == 0) goto L1b
            r0 = 0
            r1.currentAnimation = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setFraction(r0)
            r1.seekToFraction()
        L1b:
            return
    }

    private final void moveAnimationToInitialState() {
            r9 = this;
            androidx.compose.animation.core.Transition<S> r0 = r9.transition
            if (r0 != 0) goto L5
            return
        L5:
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r1 = r9.currentAnimation
            r2 = 0
            if (r1 != 0) goto L5c
            long r3 = r9.totalDurationNanos
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L5b
            float r1 = r9.getFraction()
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L1d
            goto L5b
        L1d:
            java.lang.Object r1 = r9.getCurrentState()
            java.lang.Object r3 = r9.getTargetState()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L2c
            goto L5b
        L2c:
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r1 = new androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState
            r1.<init>()
            float r3 = r9.getFraction()
            r1.setValue(r3)
            long r3 = r9.totalDurationNanos
            r1.setDurationNanos(r3)
            double r3 = (double) r3
            float r5 = r9.getFraction()
            double r5 = (double) r5
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r7 - r5
            double r3 = r3 * r7
            long r3 = kotlin.math.MathKt.roundToLong(r3)
            r1.setAnimationSpecDuration(r3)
            androidx.compose.animation.core.AnimationVector1D r3 = r1.getStart()
            r4 = 0
            float r5 = r9.getFraction()
            r3.set$animation_core_release(r4, r5)
            goto L5c
        L5b:
            r1 = r2
        L5c:
            if (r1 == 0) goto L6b
            long r3 = r9.totalDurationNanos
            r1.setDurationNanos(r3)
            androidx.collection.MutableObjectList<androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState> r3 = r9.initialValueAnimations
            r3.add(r1)
            r0.setInitialAnimations$animation_core_release(r1)
        L6b:
            r9.currentAnimation = r2
            return
    }

    private final void recalculateAnimationValue(androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState r9, long r10) {
            r8 = this;
            long r0 = r9.getProgressNanos()
            long r3 = r0 + r10
            r9.setProgressNanos(r3)
            long r10 = r9.getAnimationSpecDuration()
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 < 0) goto L17
            r9.setValue(r1)
            goto L5a
        L17:
            androidx.compose.animation.core.VectorizedAnimationSpec r2 = r9.getAnimationSpec()
            r0 = 0
            if (r2 == 0) goto L48
            androidx.compose.animation.core.AnimationVector1D r10 = r9.getStart()
            r5 = r10
            androidx.compose.animation.core.AnimationVector r5 = (androidx.compose.animation.core.AnimationVector) r5
            androidx.compose.animation.core.AnimationVector1D r10 = androidx.compose.animation.core.SeekableTransitionState.Target1
            r6 = r10
            androidx.compose.animation.core.AnimationVector r6 = (androidx.compose.animation.core.AnimationVector) r6
            androidx.compose.animation.core.AnimationVector1D r10 = r9.getInitialVelocity()
            if (r10 != 0) goto L32
            androidx.compose.animation.core.AnimationVector1D r10 = androidx.compose.animation.core.SeekableTransitionState.ZeroVelocity
        L32:
            r7 = r10
            androidx.compose.animation.core.AnimationVector r7 = (androidx.compose.animation.core.AnimationVector) r7
            androidx.compose.animation.core.AnimationVector r10 = r2.getValueFromNanos(r3, r5, r6, r7)
            androidx.compose.animation.core.AnimationVector1D r10 = (androidx.compose.animation.core.AnimationVector1D) r10
            float r10 = r10.get$animation_core_release(r0)
            r11 = 0
            float r10 = kotlin.ranges.RangesKt.coerceIn(r10, r11, r1)
            r9.setValue(r10)
            goto L5a
        L48:
            androidx.compose.animation.core.AnimationVector1D r2 = r9.getStart()
            float r0 = r2.get$animation_core_release(r0)
            float r2 = (float) r3
            float r10 = (float) r10
            float r2 = r2 / r10
            float r10 = androidx.compose.animation.core.VectorConvertersKt.lerp(r0, r1, r2)
            r9.setValue(r10)
        L5a:
            return
    }

    private final java.lang.Object runAnimations(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.animation.core.SeekableTransitionState$runAnimations$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.animation.core.SeekableTransitionState$runAnimations$1 r0 = (androidx.compose.animation.core.SeekableTransitionState$runAnimations$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.animation.core.SeekableTransitionState$runAnimations$1 r0 = new androidx.compose.animation.core.SeekableTransitionState$runAnimations$1
            r0.<init>(r9, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = -9223372036854775808
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            goto L34
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L34:
            java.lang.Object r2 = r0.L$0
            androidx.compose.animation.core.SeekableTransitionState r2 = (androidx.compose.animation.core.SeekableTransitionState) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L77
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.collection.MutableObjectList<androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState> r10 = r9.initialValueAnimations
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L4e
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r10 = r9.currentAnimation
            if (r10 != 0) goto L4e
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L4e:
            kotlin.coroutines.CoroutineContext r10 = r0.getContext()
            float r10 = androidx.compose.animation.core.SuspendAnimationKt.getDurationScale(r10)
            r2 = 0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 != 0) goto L63
            r9.endAllAnimations()
            r9.lastFrameTimeNanos = r5
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L63:
            long r7 = r9.lastFrameTimeNanos
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 != 0) goto L76
            kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> r10 = r9.firstFrameLambda
            r0.L$0 = r9
            r0.label = r4
            java.lang.Object r10 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r10, r0)
            if (r10 != r1) goto L76
            return r1
        L76:
            r2 = r9
        L77:
            androidx.collection.MutableObjectList<androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState> r10 = r2.initialValueAnimations
            boolean r10 = r10.isNotEmpty()
            if (r10 != 0) goto L89
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r10 = r2.currentAnimation
            if (r10 == 0) goto L84
            goto L89
        L84:
            r2.lastFrameTimeNanos = r5
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L89:
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r10 = r2.animateOneFrame(r0)
            if (r10 != r1) goto L77
            return r1
    }

    public static /* synthetic */ java.lang.Object seekTo$default(androidx.compose.animation.core.SeekableTransitionState r0, float r1, java.lang.Object r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            java.lang.Object r2 = r0.getTargetState()
        L8:
            java.lang.Object r0 = r0.seekTo(r1, r2, r3)
            return r0
    }

    private final void seekToFraction() {
            r5 = this;
            androidx.compose.animation.core.Transition<S> r0 = r5.transition
            if (r0 != 0) goto L5
            return
        L5:
            float r1 = r5.getFraction()
            double r1 = (double) r1
            long r3 = r0.getTotalDurationNanos()
            double r3 = (double) r3
            double r1 = r1 * r3
            long r1 = kotlin.math.MathKt.roundToLong(r1)
            r0.seekAnimations$animation_core_release(r1)
            return
    }

    private final void setFraction(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.fraction$delegate
            r0.setFloatValue(r2)
            return
    }

    private final java.lang.Object waitForComposition(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.animation.core.SeekableTransitionState$waitForComposition$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.animation.core.SeekableTransitionState$waitForComposition$1 r0 = (androidx.compose.animation.core.SeekableTransitionState$waitForComposition$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.animation.core.SeekableTransitionState$waitForComposition$1 r0 = new androidx.compose.animation.core.SeekableTransitionState$waitForComposition$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r1 = r0.L$1
            java.lang.Object r0 = r0.L$0
            androidx.compose.animation.core.SeekableTransitionState r0 = (androidx.compose.animation.core.SeekableTransitionState) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L92
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3c:
            java.lang.Object r2 = r0.L$1
            java.lang.Object r6 = r0.L$0
            androidx.compose.animation.core.SeekableTransitionState r6 = (androidx.compose.animation.core.SeekableTransitionState) r6
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L5e
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.getTargetState()
            kotlinx.coroutines.sync.Mutex r2 = r7.compositionContinuationMutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r2 = kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r2, r4, r0, r5, r4)
            if (r2 != r1) goto L5d
            return r1
        L5d:
            r6 = r7
        L5e:
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r2.<init>(r3, r5)
            r2.initCancellability()
            r3 = r2
            kotlinx.coroutines.CancellableContinuation r3 = (kotlinx.coroutines.CancellableContinuation) r3
            r6.setCompositionContinuation$animation_core_release(r3)
            kotlinx.coroutines.sync.Mutex r3 = r6.getCompositionContinuationMutex$animation_core_release()
            kotlinx.coroutines.sync.Mutex.DefaultImpls.unlock$default(r3, r4, r5, r4)
            java.lang.Object r2 = r2.getResult()
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L8c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L8c:
            if (r2 != r1) goto L8f
            return r1
        L8f:
            r1 = r8
            r8 = r2
            r0 = r6
        L92:
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r8 == 0) goto L9b
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L9b:
            r1 = -9223372036854775808
            r0.lastFrameTimeNanos = r1
            java.util.concurrent.CancellationException r8 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "targetState while waiting for composition"
            r8.<init>(r0)
            throw r8
    }

    private final java.lang.Object waitForCompositionAfterTargetStateChange(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1 r0 = (androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1 r0 = new androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r1 = r0.L$1
            java.lang.Object r0 = r0.L$0
            androidx.compose.animation.core.SeekableTransitionState r0 = (androidx.compose.animation.core.SeekableTransitionState) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto La1
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3d:
            java.lang.Object r2 = r0.L$1
            java.lang.Object r6 = r0.L$0
            androidx.compose.animation.core.SeekableTransitionState r6 = (androidx.compose.animation.core.SeekableTransitionState) r6
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L5f
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.getTargetState()
            kotlinx.coroutines.sync.Mutex r2 = r7.compositionContinuationMutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r2 = kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r2, r4, r0, r5, r4)
            if (r2 != r1) goto L5e
            return r1
        L5e:
            r6 = r7
        L5f:
            S r2 = r6.composedTargetState
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r2)
            if (r2 == 0) goto L6d
            kotlinx.coroutines.sync.Mutex r8 = r6.compositionContinuationMutex
            kotlinx.coroutines.sync.Mutex.DefaultImpls.unlock$default(r8, r4, r5, r4)
            goto La7
        L6d:
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r2.<init>(r3, r5)
            r2.initCancellability()
            r3 = r2
            kotlinx.coroutines.CancellableContinuation r3 = (kotlinx.coroutines.CancellableContinuation) r3
            r6.setCompositionContinuation$animation_core_release(r3)
            kotlinx.coroutines.sync.Mutex r3 = r6.getCompositionContinuationMutex$animation_core_release()
            kotlinx.coroutines.sync.Mutex.DefaultImpls.unlock$default(r3, r4, r5, r4)
            java.lang.Object r2 = r2.getResult()
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L9b
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L9b:
            if (r2 != r1) goto L9e
            return r1
        L9e:
            r1 = r8
            r8 = r2
            r0 = r6
        La1:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r2 == 0) goto Laa
        La7:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Laa:
            r2 = -9223372036854775808
            r0.lastFrameTimeNanos = r2
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "snapTo() was canceled because state was changed to "
            r2.<init>(r3)
            java.lang.StringBuilder r8 = r2.append(r8)
            java.lang.String r2 = " instead of "
            java.lang.StringBuilder r8 = r8.append(r2)
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
    }

    public final java.lang.Object animateTo(S r9, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r8 = this;
            androidx.compose.animation.core.Transition<S> r1 = r8.transition
            if (r1 != 0) goto L7
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L7:
            androidx.compose.animation.core.MutatorMutex r6 = r8.mutatorMutex
            androidx.compose.animation.core.SeekableTransitionState$animateTo$2 r7 = new androidx.compose.animation.core.SeekableTransitionState$animateTo$2
            r5 = 0
            r0 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r7
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4 = 1
            r1 = 0
            r0 = r6
            r3 = r11
            java.lang.Object r9 = androidx.compose.animation.core.MutatorMutex.mutate$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L25
            return r9
        L25:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    public final S getComposedTargetState$animation_core_release() {
            r1 = this;
            S r0 = r1.composedTargetState
            return r0
    }

    public final kotlinx.coroutines.CancellableContinuation<S> getCompositionContinuation$animation_core_release() {
            r1 = this;
            kotlinx.coroutines.CancellableContinuation<? super S> r0 = r1.compositionContinuation
            return r0
    }

    public final kotlinx.coroutines.sync.Mutex getCompositionContinuationMutex$animation_core_release() {
            r1 = this;
            kotlinx.coroutines.sync.Mutex r0 = r1.compositionContinuationMutex
            return r0
    }

    @Override // androidx.compose.animation.core.TransitionState
    public S getCurrentState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final float getFraction() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.fraction$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.animation.core.TransitionState
    public S getTargetState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final long getTotalDurationNanos$animation_core_release() {
            r2 = this;
            long r0 = r2.totalDurationNanos
            return r0
    }

    public final void observeTotalDuration$animation_core_release() {
            r3 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = androidx.compose.animation.core.TransitionKt.getSeekableStateObserver()
            kotlin.jvm.functions.Function1 r1 = androidx.compose.animation.core.TransitionKt.access$getSeekableTransitionStateTotalDurationChanged$p()
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.recalculateTotalDurationNanos
            r0.observeReads(r3, r1, r2)
            return
    }

    public final void onTotalDurationChanged$animation_core_release() {
            r5 = this;
            long r0 = r5.totalDurationNanos
            r5.observeTotalDuration$animation_core_release()
            long r2 = r5.totalDurationNanos
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3a
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r0 = r5.currentAnimation
            if (r0 == 0) goto L31
            r0.setDurationNanos(r2)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = r0.getAnimationSpec()
            if (r1 != 0) goto L3a
            androidx.compose.animation.core.AnimationVector1D r1 = r0.getStart()
            r2 = 0
            float r1 = r1.get$animation_core_release(r2)
            double r1 = (double) r1
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 - r1
            long r1 = r5.totalDurationNanos
            double r1 = (double) r1
            double r3 = r3 * r1
            long r1 = kotlin.math.MathKt.roundToLong(r3)
            r0.setAnimationSpecDuration(r1)
            goto L3a
        L31:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L3a
            r5.seekToFraction()
        L3a:
            return
    }

    public final java.lang.Object seekTo(float r13, S r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            r12 = this;
            r0 = 0
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            r1 = 0
            if (r0 > 0) goto Ld
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 > 0) goto Ld
            r1 = 1
        Ld:
            if (r1 != 0) goto L21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expecting fraction between 0 and 1. Got "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r0 = r0.toString()
            androidx.compose.animation.core.PreconditionsKt.throwIllegalArgumentException(r0)
        L21:
            androidx.compose.animation.core.Transition<S> r5 = r12.transition
            if (r5 != 0) goto L28
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L28:
            java.lang.Object r3 = r12.getTargetState()
            androidx.compose.animation.core.MutatorMutex r0 = r12.mutatorMutex
            androidx.compose.animation.core.SeekableTransitionState$seekTo$3 r8 = new androidx.compose.animation.core.SeekableTransitionState$seekTo$3
            r7 = 0
            r1 = r8
            r2 = r14
            r4 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r10 = 1
            r11 = 0
            r6 = r0
            r9 = r15
            java.lang.Object r13 = androidx.compose.animation.core.MutatorMutex.mutate$default(r6, r7, r8, r9, r10, r11)
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r13 != r14) goto L49
            return r13
        L49:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }

    public final void setComposedTargetState$animation_core_release(S r1) {
            r0 = this;
            r0.composedTargetState = r1
            return
    }

    public final void setCompositionContinuation$animation_core_release(kotlinx.coroutines.CancellableContinuation<? super S> r1) {
            r0 = this;
            r0.compositionContinuation = r1
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void setCurrentState$animation_core_release(S r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentState$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void setTargetState$animation_core_release(S r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetState$delegate
            r0.setValue(r2)
            return
    }

    public final void setTotalDurationNanos$animation_core_release(long r1) {
            r0 = this;
            r0.totalDurationNanos = r1
            return
    }

    public final java.lang.Object snapTo(S r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            androidx.compose.animation.core.Transition<S> r0 = r6.transition
            if (r0 != 0) goto L7
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7:
            java.lang.Object r1 = r6.getCurrentState()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r6.getTargetState()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 == 0) goto L1e
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L1e:
            androidx.compose.animation.core.MutatorMutex r1 = r6.mutatorMutex
            androidx.compose.animation.core.SeekableTransitionState$snapTo$2 r2 = new androidx.compose.animation.core.SeekableTransitionState$snapTo$2
            r3 = 0
            r2.<init>(r6, r7, r0, r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4 = 1
            r5 = 0
            r7 = 0
            r0 = r1
            r1 = r7
            r3 = r8
            java.lang.Object r7 = androidx.compose.animation.core.MutatorMutex.mutate$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L39
            return r7
        L39:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionConfigured$animation_core_release(androidx.compose.animation.core.Transition<S> r3) {
            r2 = this;
            androidx.compose.animation.core.Transition<S> r0 = r2.transition
            if (r0 == 0) goto Ld
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            if (r0 != 0) goto L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "An instance of SeekableTransitionState has been used in different Transitions. Previous instance: "
            r0.<init>(r1)
            androidx.compose.animation.core.Transition<S> r1 = r2.transition
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", new instance: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            androidx.compose.animation.core.PreconditionsKt.throwIllegalStateException(r0)
        L2e:
            r2.transition = r3
            return
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionRemoved$animation_core_release() {
            r1 = this;
            r0 = 0
            r1.transition = r0
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = androidx.compose.animation.core.TransitionKt.getSeekableStateObserver()
            r0.clear(r1)
            return
    }
}
