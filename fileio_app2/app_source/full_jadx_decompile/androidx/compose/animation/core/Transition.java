package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\b\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001B!\b\u0011\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u0019\b\u0010\u0012\u0006\u0010\b\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tB!\b\u0011\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bB/\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ'\u0010S\u001a\u00020#2\u0018\u0010T\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0002\bUJ\u0019\u0010V\u001a\u00020#2\n\u0010W\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0002\bXJ\u0017\u0010Y\u001a\u00020Z2\u0006\u0010D\u001a\u00028\u0000H\u0001¢\u0006\u0004\b[\u0010\\J\b\u0010]\u001a\u00020\u0012H\u0002J\r\u0010^\u001a\u00020ZH\u0000¢\u0006\u0002\b_J\b\u0010`\u001a\u00020ZH\u0002J\r\u0010a\u001a\u00020ZH\u0000¢\u0006\u0002\bbJ\u001d\u0010c\u001a\u00020Z2\u0006\u0010d\u001a\u00020\u00122\u0006\u0010e\u001a\u00020#H\u0000¢\u0006\u0002\bfJ\u001d\u0010c\u001a\u00020Z2\u0006\u0010g\u001a\u00020\u00122\u0006\u0010h\u001a\u00020iH\u0000¢\u0006\u0002\bfJ\r\u0010j\u001a\u00020ZH\u0000¢\u0006\u0002\bkJ\u0015\u0010l\u001a\u00020Z2\u0006\u0010g\u001a\u00020\u0012H\u0000¢\u0006\u0002\bmJ'\u0010n\u001a\u00020Z2\u0018\u0010o\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030pR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0002\bqJ'\u0010n\u001a\u00020Z2\u0018\u0010T\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0002\bqJ\u0019\u0010r\u001a\u00020#2\n\u0010W\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0002\bsJ\u0015\u0010t\u001a\u00020Z2\u0006\u0010u\u001a\u00020iH\u0000¢\u0006\u0002\bvJ\b\u0010w\u001a\u00020ZH\u0002J\u0015\u0010x\u001a\u00020Z2\u0006\u00106\u001a\u00020\u0012H\u0000¢\u0006\u0002\byJ\u0015\u0010z\u001a\u00020Z2\u0006\u0010{\u001a\u00020|H\u0000¢\u0006\u0002\b}J(\u0010~\u001a\u00020Z2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010D\u001a\u00028\u00002\u0006\u00106\u001a\u00020\u0012H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\t\u0010\u0081\u0001\u001a\u00020\u0006H\u0016J\u000f\u0010\u0082\u0001\u001a\u00020ZH\u0000¢\u0006\u0003\b\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020Z2\u0006\u0010D\u001a\u00028\u0000H\u0000¢\u0006\u0005\b\u0085\u0001\u0010GR&\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010R\b\u0012\u0004\u0012\u00028\u00000\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010R\b\u0012\u0004\u0012\u00028\u00000\u00000\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#8GX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b(\u0010'R+\u0010)\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b)\u0010'\"\u0004\b*\u0010+R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017R\u0019\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R$\u00106\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010\u0017R7\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000092\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u0000098F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010-\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010@\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010\u0019\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010\u0017R+\u0010D\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010-\u001a\u0004\bE\u0010!\"\u0004\bF\u0010GR\u001b\u0010I\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bJ\u0010\u0015R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010M\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\u001c8F¢\u0006\u0006\u001a\u0004\bN\u0010\u001eR+\u0010O\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010-\u001a\u0004\bP\u0010'\"\u0004\bQ\u0010+¨\u0006\u008a\u0001"}, d2 = {"Landroidx/compose/animation/core/Transition;", "S", "", "transitionState", "Landroidx/compose/animation/core/TransitionState;", "label", "", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "Landroidx/compose/animation/core/MutableTransitionState;", "(Landroidx/compose/animation/core/MutableTransitionState;Ljava/lang/String;)V", "parentTransition", "(Landroidx/compose/animation/core/TransitionState;Landroidx/compose/animation/core/Transition;Ljava/lang/String;)V", "_animations", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "<set-?>", "", "_playTimeNanos", "get_playTimeNanos", "()J", "set_playTimeNanos", "(J)V", "_playTimeNanos$delegate", "Landroidx/compose/runtime/MutableLongState;", "_transitions", "animations", "", "getAnimations", "()Ljava/util/List;", "currentState", "getCurrentState", "()Ljava/lang/Object;", "hasInitialValueAnimations", "", "getHasInitialValueAnimations$annotations", "()V", "getHasInitialValueAnimations", "()Z", "isRunning", "isSeeking", "setSeeking$animation_core_release", "(Z)V", "isSeeking$delegate", "Landroidx/compose/runtime/MutableState;", "getLabel", "()Ljava/lang/String;", "lastSeekedTimeNanos", "getLastSeekedTimeNanos$animation_core_release", "setLastSeekedTimeNanos$animation_core_release", "getParentTransition", "()Landroidx/compose/animation/core/Transition;", "value", "playTimeNanos", "getPlayTimeNanos", "setPlayTimeNanos", "Landroidx/compose/animation/core/Transition$Segment;", "segment", "getSegment", "()Landroidx/compose/animation/core/Transition$Segment;", "setSegment", "(Landroidx/compose/animation/core/Transition$Segment;)V", "segment$delegate", "startTimeNanos", "getStartTimeNanos$animation_core_release", "setStartTimeNanos$animation_core_release", "startTimeNanos$delegate", "targetState", "getTargetState", "setTargetState$animation_core_release", "(Ljava/lang/Object;)V", "targetState$delegate", "totalDurationNanos", "getTotalDurationNanos", "totalDurationNanos$delegate", "Landroidx/compose/runtime/State;", "transitions", "getTransitions", "updateChildrenNeeded", "getUpdateChildrenNeeded", "setUpdateChildrenNeeded", "updateChildrenNeeded$delegate", "addAnimation", "animation", "addAnimation$animation_core_release", "addTransition", "transition", "addTransition$animation_core_release", "animateTo", "", "animateTo$animation_core_release", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "calculateTotalDurationNanos", "clearInitialAnimations", "clearInitialAnimations$animation_core_release", "onChildAnimationUpdated", "onDisposed", "onDisposed$animation_core_release", "onFrame", "scaledPlayTimeNanos", "scaleToEnd", "onFrame$animation_core_release", "frameTimeNanos", "durationScale", "", "onTransitionEnd", "onTransitionEnd$animation_core_release", "onTransitionStart", "onTransitionStart$animation_core_release", "removeAnimation", "deferredAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "removeAnimation$animation_core_release", "removeTransition", "removeTransition$animation_core_release", "resetAnimationFraction", "fraction", "resetAnimationFraction$animation_core_release", "resetAnimations", "seekAnimations", "seekAnimations$animation_core_release", "setInitialAnimations", "animationState", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "setInitialAnimations$animation_core_release", "setPlaytimeAfterInitialAndTargetStateEstablished", "seek", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "toString", "updateInitialValues", "updateInitialValues$animation_core_release", "updateTarget", "updateTarget$animation_core_release", "DeferredAnimation", "Segment", "SegmentImpl", "TransitionAnimationState", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Transition<S> {
    public static final int $stable = 0;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>.TransitionAnimationState<?, ?>> _animations;
    private final androidx.compose.runtime.MutableLongState _playTimeNanos$delegate;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> _transitions;
    private final androidx.compose.runtime.MutableState isSeeking$delegate;
    private final java.lang.String label;
    private long lastSeekedTimeNanos;
    private final androidx.compose.animation.core.Transition<?> parentTransition;
    private final androidx.compose.runtime.MutableState segment$delegate;
    private final androidx.compose.runtime.MutableLongState startTimeNanos$delegate;
    private final androidx.compose.runtime.MutableState targetState$delegate;
    private final androidx.compose.runtime.State totalDurationNanos$delegate;
    private final androidx.compose.animation.core.TransitionState<S> transitionState;
    private final androidx.compose.runtime.MutableState updateChildrenNeeded$delegate;

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0002*\u00020\u00032\u00020\u0004:\u0001&B#\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJT\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00192#\u0010\u001a\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001d0\u001b¢\u0006\u0002\b\u001e2!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00028\u00010\u001bJ\r\u0010#\u001a\u00020$H\u0000¢\u0006\u0002\b%R{\u0010\r\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000bR\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\f2.\u0010\n\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000bR\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "label", "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;)V", "<set-?>", "Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "Landroidx/compose/animation/core/Transition;", "data", "getData$animation_core_release", "()Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "setData$animation_core_release", "(Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;)V", "data$delegate", "Landroidx/compose/runtime/MutableState;", "getLabel", "()Ljava/lang/String;", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "animate", "Landroidx/compose/runtime/State;", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "targetValueByState", "Lkotlin/ParameterName;", "name", "state", "setupSeeking", "", "setupSeeking$animation_core_release", "DeferredAnimationData", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class DeferredAnimation<T, V extends androidx.compose.animation.core.AnimationVector> {
        private final androidx.compose.runtime.MutableState data$delegate;
        private final java.lang.String label;
        final /* synthetic */ androidx.compose.animation.core.Transition<S> this$0;
        private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;

        /* compiled from: Transition.kt */
        @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004Bk\u0012\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0006R\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012#\u0010\b\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u000b0\t¢\u0006\u0002\b\f\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u00030\t¢\u0006\u0002\u0010\u0011J\u0014\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\nR'\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0006R\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R5\u0010\r\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R7\u0010\b\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u000b0\t¢\u0006\u0002\b\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/runtime/State;", "animation", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "Landroidx/compose/animation/core/Transition;", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "targetValueByState", "Lkotlin/ParameterName;", "name", "state", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$TransitionAnimationState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getAnimation", "()Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "getTargetValueByState", "()Lkotlin/jvm/functions/Function1;", "setTargetValueByState", "(Lkotlin/jvm/functions/Function1;)V", "getTransitionSpec", "setTransitionSpec", "value", "getValue", "()Ljava/lang/Object;", "updateAnimationStates", "", "segment", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public final class DeferredAnimationData<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.runtime.State<T> {
            private final androidx.compose.animation.core.Transition<S>.TransitionAnimationState<T, V> animation;
            private kotlin.jvm.functions.Function1<? super S, ? extends T> targetValueByState;
            final /* synthetic */ androidx.compose.animation.core.Transition<S>.DeferredAnimation<T, V> this$0;
            private kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition.Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> transitionSpec;

            public DeferredAnimationData(androidx.compose.animation.core.Transition.DeferredAnimation r1, androidx.compose.animation.core.Transition<S>.TransitionAnimationState<T, V> r2, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition.Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r3, kotlin.jvm.functions.Function1<? super S, ? extends T> r4) {
                    r0 = this;
                    r0.this$0 = r1
                    r0.<init>()
                    r0.animation = r2
                    r0.transitionSpec = r3
                    r0.targetValueByState = r4
                    return
            }

            public final androidx.compose.animation.core.Transition<S>.TransitionAnimationState<T, V> getAnimation() {
                    r1 = this;
                    androidx.compose.animation.core.Transition<S>$TransitionAnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animation
                    return r0
            }

            public final kotlin.jvm.functions.Function1<S, T> getTargetValueByState() {
                    r1 = this;
                    kotlin.jvm.functions.Function1<? super S, ? extends T> r0 = r1.targetValueByState
                    return r0
            }

            public final kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition.Segment<S>, androidx.compose.animation.core.FiniteAnimationSpec<T>> getTransitionSpec() {
                    r1 = this;
                    kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition$Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r0 = r1.transitionSpec
                    return r0
            }

            @Override // androidx.compose.runtime.State
            public T getValue() {
                    r1 = this;
                    androidx.compose.animation.core.Transition<S>$DeferredAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.this$0
                    androidx.compose.animation.core.Transition<S> r0 = r0.this$0
                    androidx.compose.animation.core.Transition$Segment r0 = r0.getSegment()
                    r1.updateAnimationStates(r0)
                    androidx.compose.animation.core.Transition<S>$TransitionAnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animation
                    java.lang.Object r0 = r0.getValue()
                    return r0
            }

            public final void setTargetValueByState(kotlin.jvm.functions.Function1<? super S, ? extends T> r1) {
                    r0 = this;
                    r0.targetValueByState = r1
                    return
            }

            public final void setTransitionSpec(kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition.Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r1) {
                    r0 = this;
                    r0.transitionSpec = r1
                    return
            }

            public final void updateAnimationStates(androidx.compose.animation.core.Transition.Segment<S> r5) {
                    r4 = this;
                    kotlin.jvm.functions.Function1<? super S, ? extends T> r0 = r4.targetValueByState
                    java.lang.Object r1 = r5.getTargetState()
                    java.lang.Object r0 = r0.invoke(r1)
                    androidx.compose.animation.core.Transition<S>$DeferredAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r4.this$0
                    androidx.compose.animation.core.Transition<S> r1 = r1.this$0
                    boolean r1 = r1.isSeeking()
                    if (r1 == 0) goto L2c
                    kotlin.jvm.functions.Function1<? super S, ? extends T> r1 = r4.targetValueByState
                    java.lang.Object r2 = r5.getInitialState()
                    java.lang.Object r1 = r1.invoke(r2)
                    androidx.compose.animation.core.Transition<S>$TransitionAnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r2 = r4.animation
                    kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition$Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r3 = r4.transitionSpec
                    java.lang.Object r5 = r3.invoke(r5)
                    androidx.compose.animation.core.FiniteAnimationSpec r5 = (androidx.compose.animation.core.FiniteAnimationSpec) r5
                    r2.updateInitialAndTargetValue$animation_core_release(r1, r0, r5)
                    goto L39
                L2c:
                    androidx.compose.animation.core.Transition<S>$TransitionAnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r4.animation
                    kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition$Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r2 = r4.transitionSpec
                    java.lang.Object r5 = r2.invoke(r5)
                    androidx.compose.animation.core.FiniteAnimationSpec r5 = (androidx.compose.animation.core.FiniteAnimationSpec) r5
                    r1.updateTargetValue$animation_core_release(r0, r5)
                L39:
                    return
            }
        }

        public DeferredAnimation(androidx.compose.animation.core.Transition r1, androidx.compose.animation.core.TwoWayConverter<T, V> r2, java.lang.String r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.typeConverter = r2
                r0.label = r3
                r1 = 0
                r2 = 2
                androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r1, r2, r1)
                r0.data$delegate = r1
                return
        }

        public final androidx.compose.runtime.State<T> animate(kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Transition.Segment<S>, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r9, kotlin.jvm.functions.Function1<? super S, ? extends T> r10) {
                r8 = this;
                androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData r0 = r8.getData$animation_core_release()
                if (r0 != 0) goto L3b
                androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData r0 = new androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData
                androidx.compose.animation.core.Transition$TransitionAnimationState r7 = new androidx.compose.animation.core.Transition$TransitionAnimationState
                androidx.compose.animation.core.Transition<S> r2 = r8.this$0
                java.lang.Object r1 = r2.getCurrentState()
                java.lang.Object r3 = r10.invoke(r1)
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r8.typeConverter
                androidx.compose.animation.core.Transition<S> r4 = r8.this$0
                java.lang.Object r4 = r4.getCurrentState()
                java.lang.Object r4 = r10.invoke(r4)
                androidx.compose.animation.core.AnimationVector r4 = androidx.compose.animation.core.AnimationStateKt.createZeroVectorFrom(r1, r4)
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r5 = r8.typeConverter
                java.lang.String r6 = r8.label
                r1 = r7
                r1.<init>(r2, r3, r4, r5, r6)
                r0.<init>(r8, r7, r9, r10)
                androidx.compose.animation.core.Transition<S> r1 = r8.this$0
                r8.setData$animation_core_release(r0)
                androidx.compose.animation.core.Transition$TransitionAnimationState r2 = r0.getAnimation()
                r1.addAnimation$animation_core_release(r2)
            L3b:
                androidx.compose.animation.core.Transition<S> r1 = r8.this$0
                r0.setTargetValueByState(r10)
                r0.setTransitionSpec(r9)
                androidx.compose.animation.core.Transition$Segment r9 = r1.getSegment()
                r0.updateAnimationStates(r9)
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                return r0
        }

        public final androidx.compose.animation.core.Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> getData$animation_core_release() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.data$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData r0 = (androidx.compose.animation.core.Transition.DeferredAnimation.DeferredAnimationData) r0
                return r0
        }

        public final java.lang.String getLabel() {
                r1 = this;
                java.lang.String r0 = r1.label
                return r0
        }

        public final androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
                r1 = this;
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
                return r0
        }

        public final void setData$animation_core_release(androidx.compose.animation.core.Transition<S>.DeferredAnimationData<T, V>.DeferredAnimationData<T, V> r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.data$delegate
                r0.setValue(r2)
                return
        }

        public final void setupSeeking$animation_core_release() {
                r6 = this;
                androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData r0 = r6.getData$animation_core_release()
                if (r0 == 0) goto L3d
                androidx.compose.animation.core.Transition<S> r1 = r6.this$0
                androidx.compose.animation.core.Transition$TransitionAnimationState r2 = r0.getAnimation()
                kotlin.jvm.functions.Function1 r3 = r0.getTargetValueByState()
                androidx.compose.animation.core.Transition$Segment r4 = r1.getSegment()
                java.lang.Object r4 = r4.getInitialState()
                java.lang.Object r3 = r3.invoke(r4)
                kotlin.jvm.functions.Function1 r4 = r0.getTargetValueByState()
                androidx.compose.animation.core.Transition$Segment r5 = r1.getSegment()
                java.lang.Object r5 = r5.getTargetState()
                java.lang.Object r4 = r4.invoke(r5)
                kotlin.jvm.functions.Function1 r0 = r0.getTransitionSpec()
                androidx.compose.animation.core.Transition$Segment r1 = r1.getSegment()
                java.lang.Object r0 = r0.invoke(r1)
                androidx.compose.animation.core.FiniteAnimationSpec r0 = (androidx.compose.animation.core.FiniteAnimationSpec) r0
                r2.updateInitialAndTargetValue$animation_core_release(r3, r4, r0)
            L3d:
                return
        }
    }

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001a\u0010\b\u001a\u00020\t*\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0002\u0010\nR\u0012\u0010\u0003\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/Transition$Segment;", "S", "", "initialState", "getInitialState", "()Ljava/lang/Object;", "targetState", "getTargetState", "isTransitioningTo", "", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Segment<S> {

        /* compiled from: Transition.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class DefaultImpls {
            @java.lang.Deprecated
            public static <S> boolean isTransitioningTo(androidx.compose.animation.core.Transition.Segment<S> r0, S r1, S r2) {
                    boolean r0 = androidx.compose.animation.core.Transition.Segment.access$isTransitioningTo$jd(r0, r1, r2)
                    return r0
            }
        }

        static /* synthetic */ boolean access$isTransitioningTo$jd(androidx.compose.animation.core.Transition.Segment r0, java.lang.Object r1, java.lang.Object r2) {
                boolean r0 = super.isTransitioningTo(r1, r2)
                return r0
        }

        S getInitialState();

        S getTargetState();

        default boolean isTransitioningTo(S r2, S r3) {
                r1 = this;
                java.lang.Object r0 = r1.getInitialState()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                if (r2 == 0) goto L16
                java.lang.Object r2 = r1.getTargetState()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                if (r2 == 0) goto L16
                r2 = 1
                goto L17
            L16:
                r2 = 0
            L17:
                return r2
        }
    }

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0010"}, d2 = {"Landroidx/compose/animation/core/Transition$SegmentImpl;", "S", "Landroidx/compose/animation/core/Transition$Segment;", "initialState", "targetState", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getInitialState", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getTargetState", "equals", "", "other", "", "hashCode", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SegmentImpl<S> implements androidx.compose.animation.core.Transition.Segment<S> {
        private final S initialState;
        private final S targetState;

        public SegmentImpl(S r1, S r2) {
                r0 = this;
                r0.<init>()
                r0.initialState = r1
                r0.targetState = r2
                return
        }

        public boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.compose.animation.core.Transition.Segment
                if (r0 == 0) goto L24
                java.lang.Object r0 = r2.getInitialState()
                androidx.compose.animation.core.Transition$Segment r3 = (androidx.compose.animation.core.Transition.Segment) r3
                java.lang.Object r1 = r3.getInitialState()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L24
                java.lang.Object r0 = r2.getTargetState()
                java.lang.Object r3 = r3.getTargetState()
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                if (r3 == 0) goto L24
                r3 = 1
                goto L25
            L24:
                r3 = 0
            L25:
                return r3
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public S getInitialState() {
                r1 = this;
                S r0 = r1.initialState
                return r0
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public S getTargetState() {
                r1 = this;
                S r0 = r1.targetState
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.Object r0 = r3.getInitialState()
                r1 = 0
                if (r0 == 0) goto Lc
                int r0 = r0.hashCode()
                goto Ld
            Lc:
                r0 = r1
            Ld:
                int r0 = r0 * 31
                java.lang.Object r2 = r3.getTargetState()
                if (r2 == 0) goto L19
                int r1 = r2.hashCode()
            L19:
                int r0 = r0 + r1
                return r0
        }
    }

    /* compiled from: Transition.kt */
    @kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B3\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\r\u0010O\u001a\u00020PH\u0000¢\u0006\u0002\bQJ\u001d\u0010R\u001a\u00020P2\u0006\u0010S\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020.H\u0000¢\u0006\u0002\bUJ\r\u0010V\u001a\u00020PH\u0000¢\u0006\u0002\bWJ\u0015\u0010X\u001a\u00020P2\u0006\u0010Y\u001a\u000208H\u0000¢\u0006\u0002\bZJ\u0015\u0010[\u001a\u00020P2\u0006\u0010S\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\\J\u0015\u0010]\u001a\u00020P2\u0006\u0010^\u001a\u00020(H\u0000¢\u0006\u0002\b_J\b\u0010`\u001a\u00020\nH\u0016J!\u0010a\u001a\u00020P2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010b\u001a\u00020.H\u0002¢\u0006\u0002\u0010cJ-\u0010d\u001a\u00020P2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010@\u001a\u00028\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015H\u0000¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020PH\u0000¢\u0006\u0002\bhJ%\u0010i\u001a\u00020P2\u0006\u0010@\u001a\u00028\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015H\u0000¢\u0006\u0004\bj\u0010kRC\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00152\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010&\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010/\u001a\u00020.2\u0006\u0010\f\u001a\u00020.8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u0014\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u000e\u00105\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R+\u00109\u001a\u0002082\u0006\u0010\f\u001a\u0002088@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010@\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010\u0014\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u000e\u0010H\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010I\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010\u0014\u001a\u0004\bJ\u0010B\"\u0004\bK\u0010DR\u0010\u0010M\u001a\u00028\u0002X\u0082\u000e¢\u0006\u0004\n\u0002\u0010N¨\u0006l"}, d2 = {"Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/runtime/State;", "initialValue", "initialVelocityVector", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "label", "", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;)V", "<set-?>", "Landroidx/compose/animation/core/TargetBasedAnimation;", "animation", "getAnimation", "()Landroidx/compose/animation/core/TargetBasedAnimation;", "setAnimation", "(Landroidx/compose/animation/core/TargetBasedAnimation;)V", "animation$delegate", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "animationSpec", "getAnimationSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "setAnimationSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "animationSpec$delegate", "defaultSpring", "Landroidx/compose/animation/core/SpringSpec;", "", "durationNanos", "getDurationNanos$animation_core_release", "()J", "setDurationNanos$animation_core_release", "(J)V", "durationNanos$delegate", "Landroidx/compose/runtime/MutableLongState;", "initialValueAnimation", "initialValueState", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "getInitialValueState$animation_core_release", "()Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "setInitialValueState$animation_core_release", "(Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;)V", "interruptionSpec", "", "isFinished", "isFinished$animation_core_release", "()Z", "setFinished$animation_core_release", "(Z)V", "isFinished$delegate", "isSeeking", "getLabel", "()Ljava/lang/String;", "", "resetSnapValue", "getResetSnapValue$animation_core_release", "()F", "setResetSnapValue$animation_core_release", "(F)V", "resetSnapValue$delegate", "Landroidx/compose/runtime/MutableFloatState;", "targetValue", "getTargetValue", "()Ljava/lang/Object;", "setTargetValue", "(Ljava/lang/Object;)V", "targetValue$delegate", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "useOnlyInitialValue", "value", "getValue", "setValue$animation_core_release", "value$delegate", "velocityVector", "Landroidx/compose/animation/core/AnimationVector;", "clearInitialAnimation", "", "clearInitialAnimation$animation_core_release", "onPlayTimeChanged", "playTimeNanos", "scaleToEnd", "onPlayTimeChanged$animation_core_release", "resetAnimation", "resetAnimation$animation_core_release", "resetAnimationValue", "fraction", "resetAnimationValue$animation_core_release", "seekTo", "seekTo$animation_core_release", "setInitialValueAnimation", "animationState", "setInitialValueAnimation$animation_core_release", "toString", "updateAnimation", "isInterrupted", "(Ljava/lang/Object;Z)V", "updateInitialAndTargetValue", "updateInitialAndTargetValue$animation_core_release", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "updateInitialValue", "updateInitialValue$animation_core_release", "updateTargetValue", "updateTargetValue$animation_core_release", "(Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class TransitionAnimationState<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.runtime.State<T> {
        private final androidx.compose.runtime.MutableState animation$delegate;
        private final androidx.compose.runtime.MutableState animationSpec$delegate;
        private final androidx.compose.animation.core.SpringSpec<T> defaultSpring;
        private final androidx.compose.runtime.MutableLongState durationNanos$delegate;
        private androidx.compose.animation.core.TargetBasedAnimation<T, V> initialValueAnimation;
        private androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState initialValueState;
        private final androidx.compose.animation.core.FiniteAnimationSpec<T> interruptionSpec;
        private final androidx.compose.runtime.MutableState isFinished$delegate;
        private boolean isSeeking;
        private final java.lang.String label;
        private final androidx.compose.runtime.MutableFloatState resetSnapValue$delegate;
        private final androidx.compose.runtime.MutableState targetValue$delegate;
        final /* synthetic */ androidx.compose.animation.core.Transition<S> this$0;
        private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;
        private boolean useOnlyInitialValue;
        private final androidx.compose.runtime.MutableState value$delegate;
        private V velocityVector;

        public TransitionAnimationState(androidx.compose.animation.core.Transition r9, T r10, V r11, androidx.compose.animation.core.TwoWayConverter<T, V> r12, java.lang.String r13) {
                r8 = this;
                r8.this$0 = r9
                r8.<init>()
                r8.typeConverter = r12
                r8.label = r13
                r9 = 0
                r13 = 2
                androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r10, r9, r13, r9)
                r8.targetValue$delegate = r0
                r0 = 7
                r1 = 0
                androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r9, r0, r9)
                r8.defaultSpring = r0
                androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r9, r13, r9)
                r8.animationSpec$delegate = r0
                androidx.compose.animation.core.TargetBasedAnimation r0 = new androidx.compose.animation.core.TargetBasedAnimation
                androidx.compose.animation.core.FiniteAnimationSpec r2 = r8.getAnimationSpec()
                r3 = r2
                androidx.compose.animation.core.AnimationSpec r3 = (androidx.compose.animation.core.AnimationSpec) r3
                java.lang.Object r6 = r8.getTargetValue()
                r2 = r0
                r4 = r12
                r5 = r10
                r7 = r11
                r2.<init>(r3, r4, r5, r6, r7)
                androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r9, r13, r9)
                r8.animation$delegate = r0
                r0 = 1
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r9, r13, r9)
                r8.isFinished$delegate = r0
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                androidx.compose.runtime.MutableFloatState r0 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
                r8.resetSnapValue$delegate = r0
                androidx.compose.runtime.MutableState r13 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r10, r9, r13, r9)
                r8.value$delegate = r13
                r8.velocityVector = r11
                androidx.compose.animation.core.TargetBasedAnimation r11 = r8.getAnimation()
                long r2 = r11.getDurationNanos()
                androidx.compose.runtime.MutableLongState r11 = androidx.compose.runtime.SnapshotLongStateKt.mutableLongStateOf(r2)
                r8.durationNanos$delegate = r11
                java.util.Map r11 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThresholdMap()
                java.lang.Object r11 = r11.get(r12)
                java.lang.Float r11 = (java.lang.Float) r11
                if (r11 == 0) goto L96
                java.lang.Number r11 = (java.lang.Number) r11
                float r11 = r11.floatValue()
                kotlin.jvm.functions.Function1 r12 = r12.getConvertToVector()
                java.lang.Object r10 = r12.invoke(r10)
                androidx.compose.animation.core.AnimationVector r10 = (androidx.compose.animation.core.AnimationVector) r10
                int r12 = r10.getSize$animation_core_release()
                r13 = 0
            L83:
                if (r13 >= r12) goto L8b
                r10.set$animation_core_release(r13, r11)
                int r13 = r13 + 1
                goto L83
            L8b:
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r11 = r8.typeConverter
                kotlin.jvm.functions.Function1 r11 = r11.getConvertFromVector()
                java.lang.Object r10 = r11.invoke(r10)
                goto L97
            L96:
                r10 = r9
            L97:
                r11 = 3
                androidx.compose.animation.core.SpringSpec r9 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r10, r11, r9)
                androidx.compose.animation.core.FiniteAnimationSpec r9 = (androidx.compose.animation.core.FiniteAnimationSpec) r9
                r8.interruptionSpec = r9
                return
        }

        private final T getTargetValue() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.targetValue$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                return r0
        }

        private final void setAnimation(androidx.compose.animation.core.TargetBasedAnimation<T, V> r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.animation$delegate
                r0.setValue(r2)
                return
        }

        private final void setAnimationSpec(androidx.compose.animation.core.FiniteAnimationSpec<T> r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.animationSpec$delegate
                r0.setValue(r2)
                return
        }

        private final void setTargetValue(T r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.targetValue$delegate
                r0.setValue(r2)
                return
        }

        private final void updateAnimation(T r8, boolean r9) {
                r7 = this;
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r7.initialValueAnimation
                if (r0 == 0) goto L9
                java.lang.Object r0 = r0.getTargetValue()
                goto La
            L9:
                r0 = 0
            La:
                java.lang.Object r1 = r7.getTargetValue()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L3b
                androidx.compose.animation.core.TargetBasedAnimation r9 = new androidx.compose.animation.core.TargetBasedAnimation
                androidx.compose.animation.core.FiniteAnimationSpec<T> r0 = r7.interruptionSpec
                r2 = r0
                androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r3 = r7.typeConverter
                V extends androidx.compose.animation.core.AnimationVector r0 = r7.velocityVector
                androidx.compose.animation.core.AnimationVector r6 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r0)
                r1 = r9
                r4 = r8
                r5 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                r7.setAnimation(r9)
                r8 = 1
                r7.useOnlyInitialValue = r8
                androidx.compose.animation.core.TargetBasedAnimation r8 = r7.getAnimation()
                long r8 = r8.getDurationNanos()
                r7.setDurationNanos$animation_core_release(r8)
                return
            L3b:
                if (r9 == 0) goto L51
                boolean r9 = r7.isSeeking
                if (r9 != 0) goto L51
                androidx.compose.animation.core.FiniteAnimationSpec r9 = r7.getAnimationSpec()
                boolean r9 = r9 instanceof androidx.compose.animation.core.SpringSpec
                if (r9 == 0) goto L4e
                androidx.compose.animation.core.FiniteAnimationSpec r9 = r7.getAnimationSpec()
                goto L55
            L4e:
                androidx.compose.animation.core.FiniteAnimationSpec<T> r9 = r7.interruptionSpec
                goto L55
            L51:
                androidx.compose.animation.core.FiniteAnimationSpec r9 = r7.getAnimationSpec()
            L55:
                androidx.compose.animation.core.Transition<S> r0 = r7.this$0
                long r0 = r0.getPlayTimeNanos()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 > 0) goto L64
                androidx.compose.animation.core.AnimationSpec r9 = (androidx.compose.animation.core.AnimationSpec) r9
                goto L70
            L64:
                androidx.compose.animation.core.AnimationSpec r9 = (androidx.compose.animation.core.AnimationSpec) r9
                androidx.compose.animation.core.Transition<S> r0 = r7.this$0
                long r0 = r0.getPlayTimeNanos()
                androidx.compose.animation.core.AnimationSpec r9 = androidx.compose.animation.core.AnimationSpecKt.delayed(r9, r0)
            L70:
                r1 = r9
                androidx.compose.animation.core.TargetBasedAnimation r9 = new androidx.compose.animation.core.TargetBasedAnimation
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r2 = r7.typeConverter
                java.lang.Object r4 = r7.getTargetValue()
                V extends androidx.compose.animation.core.AnimationVector r5 = r7.velocityVector
                r0 = r9
                r3 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r7.setAnimation(r9)
                androidx.compose.animation.core.TargetBasedAnimation r8 = r7.getAnimation()
                long r8 = r8.getDurationNanos()
                r7.setDurationNanos$animation_core_release(r8)
                r8 = 0
                r7.useOnlyInitialValue = r8
                androidx.compose.animation.core.Transition<S> r8 = r7.this$0
                androidx.compose.animation.core.Transition.access$onChildAnimationUpdated(r8)
                return
        }

        static /* synthetic */ void updateAnimation$default(androidx.compose.animation.core.Transition.TransitionAnimationState r0, java.lang.Object r1, boolean r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L8
                java.lang.Object r1 = r0.getValue()
            L8:
                r3 = r3 & 2
                if (r3 == 0) goto Ld
                r2 = 0
            Ld:
                r0.updateAnimation(r1, r2)
                return
        }

        public final void clearInitialAnimation$animation_core_release() {
                r1 = this;
                r0 = 0
                r1.initialValueAnimation = r0
                r1.initialValueState = r0
                r0 = 0
                r1.useOnlyInitialValue = r0
                return
        }

        public final androidx.compose.animation.core.TargetBasedAnimation<T, V> getAnimation() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.animation$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                androidx.compose.animation.core.TargetBasedAnimation r0 = (androidx.compose.animation.core.TargetBasedAnimation) r0
                return r0
        }

        public final androidx.compose.animation.core.FiniteAnimationSpec<T> getAnimationSpec() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.animationSpec$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                androidx.compose.animation.core.FiniteAnimationSpec r0 = (androidx.compose.animation.core.FiniteAnimationSpec) r0
                return r0
        }

        public final long getDurationNanos$animation_core_release() {
                r2 = this;
                androidx.compose.runtime.MutableLongState r0 = r2.durationNanos$delegate
                androidx.compose.runtime.LongState r0 = (androidx.compose.runtime.LongState) r0
                long r0 = r0.getLongValue()
                return r0
        }

        public final androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState getInitialValueState$animation_core_release() {
                r1 = this;
                androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r0 = r1.initialValueState
                return r0
        }

        public final java.lang.String getLabel() {
                r1 = this;
                java.lang.String r0 = r1.label
                return r0
        }

        public final float getResetSnapValue$animation_core_release() {
                r1 = this;
                androidx.compose.runtime.MutableFloatState r0 = r1.resetSnapValue$delegate
                androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
                float r0 = r0.getFloatValue()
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

        public final boolean isFinished$animation_core_release() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.isFinished$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        public final void onPlayTimeChanged$animation_core_release(long r1, boolean r3) {
                r0 = this;
                if (r3 == 0) goto La
                androidx.compose.animation.core.TargetBasedAnimation r1 = r0.getAnimation()
                long r1 = r1.getDurationNanos()
            La:
                androidx.compose.animation.core.TargetBasedAnimation r3 = r0.getAnimation()
                java.lang.Object r3 = r3.getValueFromNanos(r1)
                r0.setValue$animation_core_release(r3)
                androidx.compose.animation.core.TargetBasedAnimation r3 = r0.getAnimation()
                androidx.compose.animation.core.AnimationVector r3 = r3.getVelocityVectorFromNanos(r1)
                r0.velocityVector = r3
                androidx.compose.animation.core.TargetBasedAnimation r3 = r0.getAnimation()
                boolean r1 = r3.isFinishedFromNanos(r1)
                if (r1 == 0) goto L2d
                r1 = 1
                r0.setFinished$animation_core_release(r1)
            L2d:
                return
        }

        public final void resetAnimation$animation_core_release() {
                r1 = this;
                r0 = -1073741824(0xffffffffc0000000, float:-2.0)
                r1.setResetSnapValue$animation_core_release(r0)
                return
        }

        public final void resetAnimationValue$animation_core_release(float r3) {
                r2 = this;
                r0 = -1065353216(0xffffffffc0800000, float:-4.0)
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 != 0) goto L7
                goto Ld
            L7:
                r1 = -1063256064(0xffffffffc0a00000, float:-5.0)
                int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r1 != 0) goto L51
            Ld:
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r3 = r2.initialValueAnimation
                if (r3 == 0) goto L21
                androidx.compose.animation.core.TargetBasedAnimation r1 = r2.getAnimation()
                java.lang.Object r3 = r3.getTargetValue()
                r1.setMutableInitialValue$animation_core_release(r3)
                r3 = 0
                r2.initialValueState = r3
                r2.initialValueAnimation = r3
            L21:
                if (r0 != 0) goto L2c
                androidx.compose.animation.core.TargetBasedAnimation r3 = r2.getAnimation()
                java.lang.Object r3 = r3.getInitialValue()
                goto L34
            L2c:
                androidx.compose.animation.core.TargetBasedAnimation r3 = r2.getAnimation()
                java.lang.Object r3 = r3.getTargetValue()
            L34:
                androidx.compose.animation.core.TargetBasedAnimation r0 = r2.getAnimation()
                r0.setMutableInitialValue$animation_core_release(r3)
                androidx.compose.animation.core.TargetBasedAnimation r0 = r2.getAnimation()
                r0.setMutableTargetValue$animation_core_release(r3)
                r2.setValue$animation_core_release(r3)
                androidx.compose.animation.core.TargetBasedAnimation r3 = r2.getAnimation()
                long r0 = r3.getDurationNanos()
                r2.setDurationNanos$animation_core_release(r0)
                goto L54
            L51:
                r2.setResetSnapValue$animation_core_release(r3)
            L54:
                return
        }

        public final void seekTo$animation_core_release(long r3) {
                r2 = this;
                float r0 = r2.getResetSnapValue$animation_core_release()
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L44
                r0 = 1
                r2.isSeeking = r0
                androidx.compose.animation.core.TargetBasedAnimation r0 = r2.getAnimation()
                java.lang.Object r0 = r0.getTargetValue()
                androidx.compose.animation.core.TargetBasedAnimation r1 = r2.getAnimation()
                java.lang.Object r1 = r1.getInitialValue()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L2f
                androidx.compose.animation.core.TargetBasedAnimation r3 = r2.getAnimation()
                java.lang.Object r3 = r3.getTargetValue()
                r2.setValue$animation_core_release(r3)
                goto L44
            L2f:
                androidx.compose.animation.core.TargetBasedAnimation r0 = r2.getAnimation()
                java.lang.Object r0 = r0.getValueFromNanos(r3)
                r2.setValue$animation_core_release(r0)
                androidx.compose.animation.core.TargetBasedAnimation r0 = r2.getAnimation()
                androidx.compose.animation.core.AnimationVector r3 = r0.getVelocityVectorFromNanos(r3)
                r2.velocityVector = r3
            L44:
                return
        }

        public final void setDurationNanos$animation_core_release(long r2) {
                r1 = this;
                androidx.compose.runtime.MutableLongState r0 = r1.durationNanos$delegate
                r0.setLongValue(r2)
                return
        }

        public final void setFinished$animation_core_release(boolean r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.isFinished$delegate
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                r0.setValue(r2)
                return
        }

        public final void setInitialValueAnimation$animation_core_release(androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState r8) {
                r7 = this;
                androidx.compose.animation.core.TargetBasedAnimation r0 = r7.getAnimation()
                java.lang.Object r0 = r0.getTargetValue()
                androidx.compose.animation.core.TargetBasedAnimation r1 = r7.getAnimation()
                java.lang.Object r1 = r1.getInitialValue()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 != 0) goto L1e
                androidx.compose.animation.core.TargetBasedAnimation r0 = r7.getAnimation()
                r7.initialValueAnimation = r0
                r7.initialValueState = r8
            L1e:
                androidx.compose.animation.core.TargetBasedAnimation r8 = new androidx.compose.animation.core.TargetBasedAnimation
                androidx.compose.animation.core.FiniteAnimationSpec<T> r0 = r7.interruptionSpec
                r2 = r0
                androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r3 = r7.typeConverter
                java.lang.Object r4 = r7.getValue()
                java.lang.Object r5 = r7.getValue()
                V extends androidx.compose.animation.core.AnimationVector r0 = r7.velocityVector
                androidx.compose.animation.core.AnimationVector r6 = androidx.compose.animation.core.AnimationVectorsKt.newInstance(r0)
                r1 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                r7.setAnimation(r8)
                androidx.compose.animation.core.TargetBasedAnimation r8 = r7.getAnimation()
                long r0 = r8.getDurationNanos()
                r7.setDurationNanos$animation_core_release(r0)
                r8 = 1
                r7.useOnlyInitialValue = r8
                return
        }

        public final void setInitialValueState$animation_core_release(androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState r1) {
                r0 = this;
                r0.initialValueState = r1
                return
        }

        public final void setResetSnapValue$animation_core_release(float r2) {
                r1 = this;
                androidx.compose.runtime.MutableFloatState r0 = r1.resetSnapValue$delegate
                r0.setFloatValue(r2)
                return
        }

        public void setValue$animation_core_release(T r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.value$delegate
                r0.setValue(r2)
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "current value: "
                r0.<init>(r1)
                java.lang.Object r1 = r2.getValue()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", target: "
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.Object r1 = r2.getTargetValue()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", spec: "
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.animation.core.FiniteAnimationSpec r1 = r2.getAnimationSpec()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        public final void updateInitialAndTargetValue$animation_core_release(T r2, T r3, androidx.compose.animation.core.FiniteAnimationSpec<T> r4) {
                r1 = this;
                r1.setTargetValue(r3)
                r1.setAnimationSpec(r4)
                androidx.compose.animation.core.TargetBasedAnimation r4 = r1.getAnimation()
                java.lang.Object r4 = r4.getInitialValue()
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
                if (r4 == 0) goto L23
                androidx.compose.animation.core.TargetBasedAnimation r4 = r1.getAnimation()
                java.lang.Object r4 = r4.getTargetValue()
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
                if (r3 == 0) goto L23
                return
            L23:
                r3 = 2
                r4 = 0
                r0 = 0
                updateAnimation$default(r1, r2, r0, r3, r4)
                return
        }

        public final void updateInitialValue$animation_core_release() {
                r6 = this;
                androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r0 = r6.initialValueState
                if (r0 != 0) goto L5
                return
            L5:
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r6.initialValueAnimation
                if (r1 != 0) goto La
                return
            La:
                long r2 = r0.getDurationNanos()
                double r2 = (double) r2
                float r4 = r0.getValue()
                double r4 = (double) r4
                double r2 = r2 * r4
                long r2 = kotlin.math.MathKt.roundToLong(r2)
                java.lang.Object r1 = r1.getValueFromNanos(r2)
                boolean r4 = r6.useOnlyInitialValue
                if (r4 == 0) goto L28
                androidx.compose.animation.core.TargetBasedAnimation r4 = r6.getAnimation()
                r4.setMutableTargetValue$animation_core_release(r1)
            L28:
                androidx.compose.animation.core.TargetBasedAnimation r4 = r6.getAnimation()
                r4.setMutableInitialValue$animation_core_release(r1)
                androidx.compose.animation.core.TargetBasedAnimation r4 = r6.getAnimation()
                long r4 = r4.getDurationNanos()
                r6.setDurationNanos$animation_core_release(r4)
                float r4 = r6.getResetSnapValue$animation_core_release()
                r5 = -1073741824(0xffffffffc0000000, float:-2.0)
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L45
                goto L49
            L45:
                boolean r4 = r6.useOnlyInitialValue
                if (r4 == 0) goto L4d
            L49:
                r6.setValue$animation_core_release(r1)
                goto L56
            L4d:
                androidx.compose.animation.core.Transition<S> r1 = r6.this$0
                long r4 = r1.getPlayTimeNanos()
                r6.seekTo$animation_core_release(r4)
            L56:
                long r4 = r0.getDurationNanos()
                int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r1 < 0) goto L64
                r0 = 0
                r6.initialValueState = r0
                r6.initialValueAnimation = r0
                goto L68
            L64:
                r1 = 0
                r0.setComplete(r1)
            L68:
                return
        }

        public final void updateTargetValue$animation_core_release(T r5, androidx.compose.animation.core.FiniteAnimationSpec<T> r6) {
                r4 = this;
                boolean r0 = r4.useOnlyInitialValue
                if (r0 == 0) goto L15
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r4.initialValueAnimation
                if (r0 == 0) goto Ld
                java.lang.Object r0 = r0.getTargetValue()
                goto Le
            Ld:
                r0 = 0
            Le:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                if (r0 == 0) goto L15
                return
            L15:
                java.lang.Object r0 = r4.getTargetValue()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                if (r0 == 0) goto L2a
                float r0 = r4.getResetSnapValue$animation_core_release()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L2a
                return
            L2a:
                r4.setTargetValue(r5)
                r4.setAnimationSpec(r6)
                float r6 = r4.getResetSnapValue$animation_core_release()
                r0 = -1069547520(0xffffffffc0400000, float:-3.0)
                int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r6 != 0) goto L3c
                r6 = r5
                goto L40
            L3c:
                java.lang.Object r6 = r4.getValue()
            L40:
                boolean r2 = r4.isFinished$animation_core_release()
                r3 = 1
                r2 = r2 ^ r3
                r4.updateAnimation(r6, r2)
                float r6 = r4.getResetSnapValue$animation_core_release()
                int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                r2 = 0
                if (r6 != 0) goto L53
                goto L54
            L53:
                r3 = r2
            L54:
                r4.setFinished$animation_core_release(r3)
                float r6 = r4.getResetSnapValue$animation_core_release()
                r3 = 0
                int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r6 < 0) goto L7b
                androidx.compose.animation.core.TargetBasedAnimation r5 = r4.getAnimation()
                long r5 = r5.getDurationNanos()
                androidx.compose.animation.core.TargetBasedAnimation r0 = r4.getAnimation()
                float r5 = (float) r5
                float r6 = r4.getResetSnapValue$animation_core_release()
                float r5 = r5 * r6
                long r5 = (long) r5
                java.lang.Object r5 = r0.getValueFromNanos(r5)
                r4.setValue$animation_core_release(r5)
                goto L86
            L7b:
                float r6 = r4.getResetSnapValue$animation_core_release()
                int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r6 != 0) goto L86
                r4.setValue$animation_core_release(r5)
            L86:
                r4.useOnlyInitialValue = r2
                r4.setResetSnapValue$animation_core_release(r1)
                return
        }
    }

    static {
            return
    }

    public Transition(androidx.compose.animation.core.MutableTransitionState<S> r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.animation.core.TransitionState<S of androidx.compose.animation.core.Transition>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.animation.core.TransitionState r2 = (androidx.compose.animation.core.TransitionState) r2
            r0 = 0
            r1.<init>(r2, r0, r3)
            return
    }

    public /* synthetic */ Transition(androidx.compose.animation.core.MutableTransitionState r1, java.lang.String r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public Transition(androidx.compose.animation.core.TransitionState<S> r4, androidx.compose.animation.core.Transition<?> r5, java.lang.String r6) {
            r3 = this;
            r3.<init>()
            r3.transitionState = r4
            r3.parentTransition = r5
            r3.label = r6
            java.lang.Object r5 = r3.getCurrentState()
            r6 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r6, r0, r6)
            r3.targetState$delegate = r5
            androidx.compose.animation.core.Transition$SegmentImpl r5 = new androidx.compose.animation.core.Transition$SegmentImpl
            java.lang.Object r1 = r3.getCurrentState()
            java.lang.Object r2 = r3.getCurrentState()
            r5.<init>(r1, r2)
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r6, r0, r6)
            r3.segment$delegate = r5
            r1 = 0
            androidx.compose.runtime.MutableLongState r5 = androidx.compose.runtime.SnapshotLongStateKt.mutableLongStateOf(r1)
            r3._playTimeNanos$delegate = r5
            r1 = -9223372036854775808
            androidx.compose.runtime.MutableLongState r5 = androidx.compose.runtime.SnapshotLongStateKt.mutableLongStateOf(r1)
            r3.startTimeNanos$delegate = r5
            r5 = 0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r6, r0, r6)
            r3.updateChildrenNeeded$delegate = r1
            androidx.compose.runtime.snapshots.SnapshotStateList r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r3._animations = r1
            androidx.compose.runtime.snapshots.SnapshotStateList r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r3._transitions = r1
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r6, r0, r6)
            r3.isSeeking$delegate = r5
            androidx.compose.animation.core.Transition$totalDurationNanos$2 r5 = new androidx.compose.animation.core.Transition$totalDurationNanos$2
            r5.<init>(r3)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.runtime.State r5 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r5)
            r3.totalDurationNanos$delegate = r5
            r4.transitionConfigured$animation_core_release(r3)
            return
    }

    public /* synthetic */ Transition(androidx.compose.animation.core.TransitionState r1, androidx.compose.animation.core.Transition r2, java.lang.String r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public Transition(androidx.compose.animation.core.TransitionState<S> r2, java.lang.String r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0, r3)
            return
    }

    public /* synthetic */ Transition(androidx.compose.animation.core.TransitionState r1, java.lang.String r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public Transition(S r2, java.lang.String r3) {
            r1 = this;
            androidx.compose.animation.core.MutableTransitionState r0 = new androidx.compose.animation.core.MutableTransitionState
            r0.<init>(r2)
            androidx.compose.animation.core.TransitionState r0 = (androidx.compose.animation.core.TransitionState) r0
            r2 = 0
            r1.<init>(r0, r2, r3)
            return
    }

    public static final /* synthetic */ long access$calculateTotalDurationNanos(androidx.compose.animation.core.Transition r2) {
            long r0 = r2.calculateTotalDurationNanos()
            return r0
    }

    public static final /* synthetic */ void access$onChildAnimationUpdated(androidx.compose.animation.core.Transition r0) {
            r0.onChildAnimationUpdated()
            return
    }

    private final long calculateTotalDurationNanos() {
            r8 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r8._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r4 = 0
            r5 = r4
        Lc:
            if (r5 >= r1) goto L1f
            java.lang.Object r6 = r0.get(r5)
            androidx.compose.animation.core.Transition$TransitionAnimationState r6 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r6
            long r6 = r6.getDurationNanos$animation_core_release()
            long r2 = java.lang.Math.max(r2, r6)
            int r5 = r5 + 1
            goto Lc
        L1f:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r8._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
        L27:
            if (r4 >= r1) goto L3a
            java.lang.Object r5 = r0.get(r4)
            androidx.compose.animation.core.Transition r5 = (androidx.compose.animation.core.Transition) r5
            long r5 = r5.calculateTotalDurationNanos()
            long r2 = java.lang.Math.max(r2, r5)
            int r4 = r4 + 1
            goto L27
        L3a:
            return r2
    }

    public static /* synthetic */ void getHasInitialValueAnimations$annotations() {
            return
    }

    private final boolean getUpdateChildrenNeeded() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.updateChildrenNeeded$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final long get_playTimeNanos() {
            r2 = this;
            androidx.compose.runtime.MutableLongState r0 = r2._playTimeNanos$delegate
            androidx.compose.runtime.LongState r0 = (androidx.compose.runtime.LongState) r0
            long r0 = r0.getLongValue()
            return r0
    }

    private final void onChildAnimationUpdated() {
            r9 = this;
            r0 = 1
            r9.setUpdateChildrenNeeded(r0)
            boolean r0 = r9.isSeeking()
            if (r0 == 0) goto L31
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r9._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = 0
            r5 = r2
        L16:
            if (r5 >= r1) goto L2e
            java.lang.Object r6 = r0.get(r5)
            androidx.compose.animation.core.Transition$TransitionAnimationState r6 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r6
            long r7 = r6.getDurationNanos$animation_core_release()
            long r3 = java.lang.Math.max(r3, r7)
            long r7 = r9.lastSeekedTimeNanos
            r6.seekTo$animation_core_release(r7)
            int r5 = r5 + 1
            goto L16
        L2e:
            r9.setUpdateChildrenNeeded(r2)
        L31:
            return
    }

    private final void resetAnimations() {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r5._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            r4.resetAnimation$animation_core_release()
            int r3 = r3 + 1
            goto La
        L18:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r5._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
        L20:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            r3.resetAnimations()
            int r2 = r2 + 1
            goto L20
        L2e:
            return
    }

    private final void setSegment(androidx.compose.animation.core.Transition.Segment<S> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.segment$delegate
            r0.setValue(r2)
            return
    }

    private final void setUpdateChildrenNeeded(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.updateChildrenNeeded$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void set_playTimeNanos(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableLongState r0 = r1._playTimeNanos$delegate
            r0.setLongValue(r2)
            return
    }

    public final boolean addAnimation$animation_core_release(androidx.compose.animation.core.Transition<S>.TransitionAnimationState<?, ?> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r1._animations
            boolean r2 = r0.add(r2)
            return r2
    }

    public final boolean addTransition$animation_core_release(androidx.compose.animation.core.Transition<?> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r1._transitions
            boolean r2 = r0.add(r2)
            return r2
    }

    public final void animateTo$animation_core_release(S r6, androidx.compose.runtime.Composer r7, int r8) {
            r5 = this;
            r0 = -1493585151(0xffffffffa6f9b301, float:-1.7326365E-15)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(animateTo):Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            if (r1 != 0) goto L24
            r1 = r8 & 8
            if (r1 != 0) goto L19
            boolean r1 = r7.changed(r6)
            goto L1d
        L19:
            boolean r1 = r7.changedInstance(r6)
        L1d:
            if (r1 == 0) goto L21
            r1 = 4
            goto L22
        L21:
            r1 = 2
        L22:
            r1 = r1 | r8
            goto L25
        L24:
            r1 = r8
        L25:
            r2 = r8 & 48
            r3 = 32
            if (r2 != 0) goto L36
            boolean r2 = r7.changed(r5)
            if (r2 == 0) goto L33
            r2 = r3
            goto L35
        L33:
            r2 = 16
        L35:
            r1 = r1 | r2
        L36:
            r2 = r1 & 19
            r4 = 18
            if (r2 != r4) goto L48
            boolean r2 = r7.getSkipping()
            if (r2 != 0) goto L43
            goto L48
        L43:
            r7.skipToGroupEnd()
            goto L11c
        L48:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L54
            r2 = -1
            java.lang.String r4 = "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1211)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L54:
            boolean r0 = r5.isSeeking()
            if (r0 != 0) goto L10a
            r0 = 1822507602(0x6ca14252, float:1.559602E27)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            r5.updateTarget$animation_core_release(r6)
            java.lang.Object r0 = r5.getCurrentState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L8a
            boolean r0 = r5.isRunning()
            if (r0 != 0) goto L8a
            boolean r0 = r5.getUpdateChildrenNeeded()
            if (r0 == 0) goto L7f
            goto L8a
        L7f:
            r0 = 1823982427(0x6cb7c35b, float:1.7772477E27)
            r7.startReplaceGroup(r0)
            r7.endReplaceGroup()
            goto L106
        L8a:
            r0 = 1822738893(0x6ca4c9cd, float:1.5937345E27)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = "1219@49831L24,1220@49911L1012,1220@49872L1051"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r2 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r2)
            r0 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r2 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r2)
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto Lc2
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r7)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r2.<init>(r0)
            r7.updateRememberedValue(r2)
            r0 = r2
        Lc2:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            kotlinx.coroutines.CoroutineScope r0 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r2 = 335900987(0x1405713b, float:6.737115E-27)
            java.lang.String r4 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r4)
            boolean r2 = r7.changedInstance(r0)
            r1 = r1 & 112(0x70, float:1.57E-43)
            if (r1 != r3) goto Le0
            r3 = 1
            goto Le1
        Le0:
            r3 = 0
        Le1:
            r2 = r2 | r3
            java.lang.Object r3 = r7.rememberedValue()
            if (r2 != 0) goto Lf0
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto Lfb
        Lf0:
            androidx.compose.animation.core.Transition$animateTo$1$1 r2 = new androidx.compose.animation.core.Transition$animateTo$1$1
            r2.<init>(r0, r5)
            r3 = r2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r7.updateRememberedValue(r3)
        Lfb:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r5, r3, r7, r1)
            r7.endReplaceGroup()
        L106:
            r7.endReplaceGroup()
            goto L113
        L10a:
            r0 = 1823992347(0x6cb7ea1b, float:1.7787117E27)
            r7.startReplaceGroup(r0)
            r7.endReplaceGroup()
        L113:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L11c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L11c:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L12c
            androidx.compose.animation.core.Transition$animateTo$2 r0 = new androidx.compose.animation.core.Transition$animateTo$2
            r0.<init>(r5, r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        L12c:
            return
    }

    public final void clearInitialAnimations$animation_core_release() {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r5._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            r4.clearInitialAnimation$animation_core_release()
            int r3 = r3 + 1
            goto La
        L18:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r5._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
        L20:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            r3.clearInitialAnimations$animation_core_release()
            int r2 = r2 + 1
            goto L20
        L2e:
            return
    }

    public final java.util.List<androidx.compose.animation.core.Transition<S>.TransitionAnimationState<?, ?>> getAnimations() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r1._animations
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final S getCurrentState() {
            r1 = this;
            androidx.compose.animation.core.TransitionState<S> r0 = r1.transitionState
            java.lang.Object r0 = r0.getCurrentState()
            return r0
    }

    public final boolean getHasInitialValueAnimations() {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r5._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L1c
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            androidx.compose.animation.core.SeekableTransitionState$SeekingAnimationState r4 = r4.getInitialValueState$animation_core_release()
            if (r4 == 0) goto L19
            goto L33
        L19:
            int r3 = r3 + 1
            goto La
        L1c:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r5._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r3 = r2
        L25:
            if (r3 >= r1) goto L38
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition r4 = (androidx.compose.animation.core.Transition) r4
            boolean r4 = r4.getHasInitialValueAnimations()
            if (r4 == 0) goto L35
        L33:
            r2 = 1
            goto L38
        L35:
            int r3 = r3 + 1
            goto L25
        L38:
            return r2
    }

    public final java.lang.String getLabel() {
            r1 = this;
            java.lang.String r0 = r1.label
            return r0
    }

    public final long getLastSeekedTimeNanos$animation_core_release() {
            r2 = this;
            long r0 = r2.lastSeekedTimeNanos
            return r0
    }

    public final androidx.compose.animation.core.Transition<?> getParentTransition() {
            r1 = this;
            androidx.compose.animation.core.Transition<?> r0 = r1.parentTransition
            return r0
    }

    public final long getPlayTimeNanos() {
            r2 = this;
            androidx.compose.animation.core.Transition<?> r0 = r2.parentTransition
            if (r0 == 0) goto L9
            long r0 = r0.getPlayTimeNanos()
            goto Ld
        L9:
            long r0 = r2.get_playTimeNanos()
        Ld:
            return r0
    }

    public final androidx.compose.animation.core.Transition.Segment<S> getSegment() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.segment$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.core.Transition$Segment r0 = (androidx.compose.animation.core.Transition.Segment) r0
            return r0
    }

    public final long getStartTimeNanos$animation_core_release() {
            r2 = this;
            androidx.compose.runtime.MutableLongState r0 = r2.startTimeNanos$delegate
            androidx.compose.runtime.LongState r0 = (androidx.compose.runtime.LongState) r0
            long r0 = r0.getLongValue()
            return r0
    }

    public final S getTargetState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final long getTotalDurationNanos() {
            r2 = this;
            androidx.compose.runtime.State r0 = r2.totalDurationNanos$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            return r0
    }

    public final java.util.List<androidx.compose.animation.core.Transition<?>> getTransitions() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r1._transitions
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final boolean isRunning() {
            r4 = this;
            long r0 = r4.getStartTimeNanos$animation_core_release()
            r2 = -9223372036854775808
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public final boolean isSeeking() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isSeeking$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void onDisposed$animation_core_release() {
            r1 = this;
            r1.onTransitionEnd$animation_core_release()
            androidx.compose.animation.core.TransitionState<S> r0 = r1.transitionState
            r0.transitionRemoved$animation_core_release()
            return
    }

    public final void onFrame$animation_core_release(long r5, float r7) {
            r4 = this;
            long r0 = r4.getStartTimeNanos$animation_core_release()
            r2 = -9223372036854775808
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Ld
            r4.onTransitionStart$animation_core_release(r5)
        Ld:
            long r0 = r4.getStartTimeNanos$animation_core_release()
            long r5 = r5 - r0
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L18
            goto L1f
        L18:
            double r5 = (double) r5
            double r1 = (double) r7
            double r5 = r5 / r1
            long r5 = kotlin.math.MathKt.roundToLong(r5)
        L1f:
            r4.setPlayTimeNanos(r5)
            if (r0 != 0) goto L26
            r7 = 1
            goto L27
        L26:
            r7 = 0
        L27:
            r4.onFrame$animation_core_release(r5, r7)
            return
    }

    public final void onFrame$animation_core_release(long r9, boolean r11) {
            r8 = this;
            long r0 = r8.getStartTimeNanos$animation_core_release()
            r2 = -9223372036854775808
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto Lf
            r8.onTransitionStart$animation_core_release(r9)
            goto L1c
        Lf:
            androidx.compose.animation.core.TransitionState<S> r0 = r8.transitionState
            boolean r0 = r0.isRunning$animation_core_release()
            if (r0 != 0) goto L1c
            androidx.compose.animation.core.TransitionState<S> r0 = r8.transitionState
            r0.setRunning$animation_core_release(r1)
        L1c:
            r0 = 0
            r8.setUpdateChildrenNeeded(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r2 = r8._animations
            java.util.List r2 = (java.util.List) r2
            int r3 = r2.size()
            r4 = r0
        L29:
            if (r4 >= r3) goto L44
            java.lang.Object r5 = r2.get(r4)
            androidx.compose.animation.core.Transition$TransitionAnimationState r5 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r5
            boolean r6 = r5.isFinished$animation_core_release()
            if (r6 != 0) goto L3a
            r5.onPlayTimeChanged$animation_core_release(r9, r11)
        L3a:
            boolean r5 = r5.isFinished$animation_core_release()
            if (r5 != 0) goto L41
            r1 = r0
        L41:
            int r4 = r4 + 1
            goto L29
        L44:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r2 = r8._transitions
            java.util.List r2 = (java.util.List) r2
            int r3 = r2.size()
            r4 = r0
        L4d:
            if (r4 >= r3) goto L78
            java.lang.Object r5 = r2.get(r4)
            androidx.compose.animation.core.Transition r5 = (androidx.compose.animation.core.Transition) r5
            java.lang.Object r6 = r5.getTargetState()
            java.lang.Object r7 = r5.getCurrentState()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 != 0) goto L66
            r5.onFrame$animation_core_release(r9, r11)
        L66:
            java.lang.Object r6 = r5.getTargetState()
            java.lang.Object r5 = r5.getCurrentState()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 != 0) goto L75
            r1 = r0
        L75:
            int r4 = r4 + 1
            goto L4d
        L78:
            if (r1 == 0) goto L7d
            r8.onTransitionEnd$animation_core_release()
        L7d:
            return
    }

    public final void onTransitionEnd$animation_core_release() {
            r4 = this;
            r0 = -9223372036854775808
            r4.setStartTimeNanos$animation_core_release(r0)
            androidx.compose.animation.core.TransitionState<S> r0 = r4.transitionState
            boolean r1 = r0 instanceof androidx.compose.animation.core.MutableTransitionState
            if (r1 == 0) goto L12
            java.lang.Object r1 = r4.getTargetState()
            r0.setCurrentState$animation_core_release(r1)
        L12:
            r0 = 0
            r4.setPlayTimeNanos(r0)
            androidx.compose.animation.core.TransitionState<S> r0 = r4.transitionState
            r1 = 0
            r0.setRunning$animation_core_release(r1)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r4._transitions
            java.util.List r0 = (java.util.List) r0
            int r2 = r0.size()
        L25:
            if (r1 >= r2) goto L33
            java.lang.Object r3 = r0.get(r1)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            r3.onTransitionEnd$animation_core_release()
            int r1 = r1 + 1
            goto L25
        L33:
            return
    }

    public final void onTransitionStart$animation_core_release(long r1) {
            r0 = this;
            r0.setStartTimeNanos$animation_core_release(r1)
            androidx.compose.animation.core.TransitionState<S> r1 = r0.transitionState
            r2 = 1
            r1.setRunning$animation_core_release(r2)
            return
    }

    public final void removeAnimation$animation_core_release(androidx.compose.animation.core.Transition<S>.DeferredAnimation<?, ?> r1) {
            r0 = this;
            androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData r1 = r1.getData$animation_core_release()
            if (r1 == 0) goto Lf
            androidx.compose.animation.core.Transition$TransitionAnimationState r1 = r1.getAnimation()
            if (r1 == 0) goto Lf
            r0.removeAnimation$animation_core_release(r1)
        Lf:
            return
    }

    public final void removeAnimation$animation_core_release(androidx.compose.animation.core.Transition<S>.TransitionAnimationState<?, ?> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r1._animations
            r0.remove(r2)
            return
    }

    public final boolean removeTransition$animation_core_release(androidx.compose.animation.core.Transition<?> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r1._transitions
            boolean r2 = r0.remove(r2)
            return r2
    }

    public final void resetAnimationFraction$animation_core_release(float r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r5._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            r4.resetAnimationValue$animation_core_release(r6)
            int r3 = r3 + 1
            goto La
        L18:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r5._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
        L20:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            r3.resetAnimationFraction$animation_core_release(r6)
            int r2 = r2 + 1
            goto L20
        L2e:
            return
    }

    public final void seek(S r6, S r7, long r8) {
            r5 = this;
            r0 = -9223372036854775808
            r5.setStartTimeNanos$animation_core_release(r0)
            androidx.compose.animation.core.TransitionState<S> r0 = r5.transitionState
            r1 = 0
            r0.setRunning$animation_core_release(r1)
            boolean r0 = r5.isSeeking()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r5.getCurrentState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L25
            java.lang.Object r0 = r5.getTargetState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L49
        L25:
            java.lang.Object r0 = r5.getCurrentState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 != 0) goto L38
            androidx.compose.animation.core.TransitionState<S> r0 = r5.transitionState
            boolean r2 = r0 instanceof androidx.compose.animation.core.MutableTransitionState
            if (r2 == 0) goto L38
            r0.setCurrentState$animation_core_release(r6)
        L38:
            r5.setTargetState$animation_core_release(r7)
            r0 = 1
            r5.setSeeking$animation_core_release(r0)
            androidx.compose.animation.core.Transition$SegmentImpl r0 = new androidx.compose.animation.core.Transition$SegmentImpl
            r0.<init>(r6, r7)
            androidx.compose.animation.core.Transition$Segment r0 = (androidx.compose.animation.core.Transition.Segment) r0
            r5.setSegment(r0)
        L49:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r6 = r5._transitions
            java.util.List r6 = (java.util.List) r6
            int r7 = r6.size()
            r0 = r1
        L52:
            if (r0 >= r7) goto L73
            java.lang.Object r2 = r6.get(r0)
            androidx.compose.animation.core.Transition r2 = (androidx.compose.animation.core.Transition) r2
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            boolean r3 = r2.isSeeking()
            if (r3 == 0) goto L70
            java.lang.Object r3 = r2.getCurrentState()
            java.lang.Object r4 = r2.getTargetState()
            r2.seek(r3, r4, r8)
        L70:
            int r0 = r0 + 1
            goto L52
        L73:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r6 = r5._animations
            java.util.List r6 = (java.util.List) r6
            int r7 = r6.size()
        L7b:
            if (r1 >= r7) goto L89
            java.lang.Object r0 = r6.get(r1)
            androidx.compose.animation.core.Transition$TransitionAnimationState r0 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r0
            r0.seekTo$animation_core_release(r8)
            int r1 = r1 + 1
            goto L7b
        L89:
            r5.lastSeekedTimeNanos = r8
            return
    }

    public final void seekAnimations$animation_core_release(long r7) {
            r6 = this;
            long r0 = r6.getStartTimeNanos$animation_core_release()
            r2 = -9223372036854775808
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Ld
            r6.setStartTimeNanos$animation_core_release(r7)
        Ld:
            r6.setPlayTimeNanos(r7)
            r0 = 0
            r6.setUpdateChildrenNeeded(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r1 = r6._animations
            java.util.List r1 = (java.util.List) r1
            int r2 = r1.size()
            r3 = r0
        L1d:
            if (r3 >= r2) goto L2b
            java.lang.Object r4 = r1.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            r4.seekTo$animation_core_release(r7)
            int r3 = r3 + 1
            goto L1d
        L2b:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r1 = r6._transitions
            java.util.List r1 = (java.util.List) r1
            int r2 = r1.size()
        L33:
            if (r0 >= r2) goto L4f
            java.lang.Object r3 = r1.get(r0)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            java.lang.Object r4 = r3.getTargetState()
            java.lang.Object r5 = r3.getCurrentState()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L4c
            r3.seekAnimations$animation_core_release(r7)
        L4c:
            int r0 = r0 + 1
            goto L33
        L4f:
            return
    }

    public final void setInitialAnimations$animation_core_release(androidx.compose.animation.core.SeekableTransitionState.SeekingAnimationState r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r5._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            r4.setInitialValueAnimation$animation_core_release(r6)
            int r3 = r3 + 1
            goto La
        L18:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r5._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
        L20:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            r3.setInitialAnimations$animation_core_release(r6)
            int r2 = r2 + 1
            goto L20
        L2e:
            return
    }

    public final void setLastSeekedTimeNanos$animation_core_release(long r1) {
            r0 = this;
            r0.lastSeekedTimeNanos = r1
            return
    }

    public final void setPlayTimeNanos(long r2) {
            r1 = this;
            androidx.compose.animation.core.Transition<?> r0 = r1.parentTransition
            if (r0 != 0) goto L7
            r1.set_playTimeNanos(r2)
        L7:
            return
    }

    public final void setSeeking$animation_core_release(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isSeeking$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setStartTimeNanos$animation_core_release(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableLongState r0 = r1.startTimeNanos$delegate
            r0.setLongValue(r2)
            return
    }

    public final void setTargetState$animation_core_release(S r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetState$delegate
            r0.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.util.List r0 = r6.getAnimations()
            int r1 = r0.size()
            java.lang.String r2 = "Transition animation values: "
            r3 = 0
        Lb:
            if (r3 >= r1) goto L2d
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r2 = r5.append(r2)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = ", "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            int r3 = r3 + 1
            goto Lb
        L2d:
            return r2
    }

    public final void updateInitialValues$animation_core_release() {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<S>$TransitionAnimationState<?, ?>> r0 = r5._animations
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.core.Transition$TransitionAnimationState r4 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r4
            r4.updateInitialValue$animation_core_release()
            int r3 = r3 + 1
            goto La
        L18:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.core.Transition<?>> r0 = r5._transitions
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
        L20:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.animation.core.Transition r3 = (androidx.compose.animation.core.Transition) r3
            r3.updateInitialValues$animation_core_release()
            int r2 = r2 + 1
            goto L20
        L2e:
            return
    }

    public final void updateTarget$animation_core_release(S r3) {
            r2 = this;
            java.lang.Object r0 = r2.getTargetState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L3f
            androidx.compose.animation.core.Transition$SegmentImpl r0 = new androidx.compose.animation.core.Transition$SegmentImpl
            java.lang.Object r1 = r2.getTargetState()
            r0.<init>(r1, r3)
            androidx.compose.animation.core.Transition$Segment r0 = (androidx.compose.animation.core.Transition.Segment) r0
            r2.setSegment(r0)
            java.lang.Object r0 = r2.getCurrentState()
            java.lang.Object r1 = r2.getTargetState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L2f
            androidx.compose.animation.core.TransitionState<S> r0 = r2.transitionState
            java.lang.Object r1 = r2.getTargetState()
            r0.setCurrentState$animation_core_release(r1)
        L2f:
            r2.setTargetState$animation_core_release(r3)
            boolean r3 = r2.isRunning()
            if (r3 != 0) goto L3c
            r3 = 1
            r2.setUpdateChildrenNeeded(r3)
        L3c:
            r2.resetAnimations()
        L3f:
            return
    }
}
