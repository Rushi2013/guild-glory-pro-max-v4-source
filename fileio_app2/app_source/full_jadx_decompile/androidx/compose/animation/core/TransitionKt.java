package androidx.compose.animation.core;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u001b\u001a\u0002H\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0002\u0010\u001c\u001a3\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001d2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0002\u0010\u001e\u001a\u0082\u0001\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020!0\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u0010/\u001a\b\u0012\u0004\u0012\u0002000 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u0002000%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002000\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u00101\u001a\b\u0012\u0004\u0012\u0002020 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u0002020%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002020\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u00103\u001a\b\u0012\u0004\u0012\u0002040 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u0002040%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002040\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u00105\u001a\b\u0012\u0004\u0012\u0002060 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u0002060%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002060\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a\u0082\u0001\u00107\u001a\b\u0012\u0004\u0012\u0002080 \"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00132*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u0002080%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002080\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010,\u001a¦\u0001\u00109\u001a\b\u0012\u0004\u0012\u0002H\u00140 \"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0014\"\b\b\u0002\u0010:*\u00020;*\b\u0012\u0004\u0012\u0002H\"0\u00132\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H:0=2*\b\n\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140%0\u000f¢\u0006\u0002\b&¢\u0006\u0002\b'2\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002H\u00140\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010>\u001a\\\u0010?\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u0002H\"0\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00182&\u0010@\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(A\u0012\u0004\u0012\u0002H\u00140\u000f¢\u0006\u0002\b&H\u0087\b¢\u0006\u0002\u0010B\u001aA\u0010C\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u0002H\"0\u00132\u0006\u0010D\u001a\u0002H\u00142\u0006\u0010\u001b\u001a\u0002H\u00142\u0006\u0010E\u001a\u00020\u0018H\u0001¢\u0006\u0002\u0010F\u001aa\u0010G\u001a\u0018\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H:0HR\b\u0012\u0004\u0012\u0002H\"0\u0013\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0014\"\b\b\u0002\u0010:*\u00020;*\b\u0012\u0004\u0012\u0002H\"0\u00132\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H:0=2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010I\u001am\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00140 \"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0014\"\b\b\u0002\u0010:*\u00020;*\b\u0012\u0004\u0012\u0002H\"0\u00132\u0006\u0010K\u001a\u0002H\u00142\u0006\u0010L\u001a\u0002H\u00142\f\u0010M\u001a\b\u0012\u0004\u0012\u0002H\u00140%2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H:0=2\u0006\u0010\u0017\u001a\u00020\u0018H\u0001¢\u0006\u0002\u0010N\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u001b\u0010\b\u001a\u00020\t8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\"\u001e\u0010\u000e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"AnimationDebugDurationScale", "", "NoReset", "", "ResetAnimationSnap", "ResetAnimationSnapCurrent", "ResetAnimationSnapTarget", "ResetNoSnap", "SeekableStateObserver", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "getSeekableStateObserver", "()Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "SeekableStateObserver$delegate", "Lkotlin/Lazy;", "SeekableTransitionStateTotalDurationChanged", "Lkotlin/Function1;", "Landroidx/compose/animation/core/SeekableTransitionState;", "", "rememberTransition", "Landroidx/compose/animation/core/Transition;", "T", "transitionState", "Landroidx/compose/animation/core/TransitionState;", "label", "", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "updateTransition", "targetState", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/core/MutableTransitionState;", "(Landroidx/compose/animation/core/MutableTransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "animateDp", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/unit/Dp;", "S", "transitionSpec", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "targetValueByState", "Lkotlin/ParameterName;", "name", "state", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateFloat", "animateInt", "animateIntOffset", "Landroidx/compose/ui/unit/IntOffset;", "animateIntSize", "Landroidx/compose/ui/unit/IntSize;", "animateOffset", "Landroidx/compose/ui/geometry/Offset;", "animateRect", "Landroidx/compose/ui/geometry/Rect;", "animateSize", "Landroidx/compose/ui/geometry/Size;", "animateValue", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "createChildTransition", "transformToChildState", "parentState", "(Landroidx/compose/animation/core/Transition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "createChildTransitionInternal", "initialState", "childLabel", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/Transition;", "createDeferredAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition$DeferredAnimation;", "createTransitionAnimation", "initialValue", "targetValue", "animationSpec", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransitionKt {
    public static final int AnimationDebugDurationScale = 1;
    private static final float NoReset = -1.0f;
    private static final float ResetAnimationSnap = -3.0f;
    private static final float ResetAnimationSnapCurrent = -4.0f;
    private static final float ResetAnimationSnapTarget = -5.0f;
    private static final float ResetNoSnap = -2.0f;
    private static final kotlin.Lazy SeekableStateObserver$delegate = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.animation.core.SeekableTransitionState<?>, kotlin.Unit> SeekableTransitionStateTotalDurationChanged = null;

    static {
            androidx.compose.animation.core.TransitionKt$SeekableTransitionStateTotalDurationChanged$1 r0 = androidx.compose.animation.core.TransitionKt$SeekableTransitionStateTotalDurationChanged$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.TransitionKt.SeekableTransitionStateTotalDurationChanged = r0
            kotlin.LazyThreadSafetyMode r0 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.animation.core.TransitionKt$SeekableStateObserver$2 r1 = androidx.compose.animation.core.TransitionKt$SeekableStateObserver$2.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0, r1)
            androidx.compose.animation.core.TransitionKt.SeekableStateObserver$delegate = r0
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getSeekableTransitionStateTotalDurationChanged$p() {
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.SeekableTransitionState<?>, kotlin.Unit> r0 = androidx.compose.animation.core.TransitionKt.SeekableTransitionStateTotalDurationChanged
            return r0
    }

    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> animateDp(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.Dp>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.unit.Dp> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 184732935(0xb02cd07, float:2.5191335E-32)
            java.lang.String r1 = "CC(animateDp)P(2)1999@82290L75:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateDp$1 r9 = androidx.compose.animation.core.TransitionKt$animateDp$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "DpAnimation"
        L16:
            r5 = r10
            androidx.compose.ui.unit.Dp$Companion r10 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<java.lang.Float> animateFloat(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, java.lang.Float> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r1 = "CC(animateFloat)P(2)1968@80576L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateFloat$1 r9 = androidx.compose.animation.core.TransitionKt$animateFloat$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "FloatAnimation"
        L16:
            r5 = r10
            kotlin.jvm.internal.FloatCompanionObject r10 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<java.lang.Integer> animateInt(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Integer>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, java.lang.Integer> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1318902782(0x4e9cdbfe, float:1.3158316E9)
            java.lang.String r1 = "CC(animateInt)P(2)2123@89210L76:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateInt$1 r9 = androidx.compose.animation.core.TransitionKt$animateInt$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "IntAnimation"
        L16:
            r5 = r10
            kotlin.jvm.internal.IntCompanionObject r10 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.unit.IntOffset> animateIntOffset(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.unit.IntOffset> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 776131825(0x2e42d4f1, float:4.4299623E-11)
            java.lang.String r1 = "CC(animateIntOffset)P(2)2092@87507L82:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateIntOffset$1 r9 = androidx.compose.animation.core.TransitionKt$animateIntOffset$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "IntOffsetAnimation"
        L16:
            r5 = r10
            androidx.compose.ui.unit.IntOffset$Companion r10 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> animateIntSize(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.unit.IntSize> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -2104123233(0xffffffff8295a09f, float:-2.1985774E-37)
            java.lang.String r1 = "CC(animateIntSize)P(2)2153@90939L80:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateIntSize$1 r9 = androidx.compose.animation.core.TransitionKt$animateIntSize$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "IntSizeAnimation"
        L16:
            r5 = r10
            androidx.compose.ui.unit.IntSize$Companion r10 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> animateOffset(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Offset>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.geometry.Offset> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 2078477582(0x7be30d0e, float:2.3578323E36)
            java.lang.String r1 = "CC(animateOffset)P(2)2030@84030L79:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateOffset$1 r9 = androidx.compose.animation.core.TransitionKt$animateOffset$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "OffsetAnimation"
        L16:
            r5 = r10
            androidx.compose.ui.geometry.Offset$Companion r10 = androidx.compose.ui.geometry.Offset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.geometry.Rect> animateRect(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Rect>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.geometry.Rect> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1496278239(0x592f64df, float:3.0855644E15)
            java.lang.String r1 = "CC(animateRect)P(2)2183@92665L77:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateRect$1 r9 = androidx.compose.animation.core.TransitionKt$animateRect$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "RectAnimation"
        L16:
            r5 = r10
            androidx.compose.ui.geometry.Rect$Companion r10 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.geometry.Size> animateSize(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.geometry.Size>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.geometry.Size> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -802210820(0xffffffffd02f3bfc, float:-1.1759776E10)
            java.lang.String r1 = "CC(animateSize)P(2)2061@85759L77:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateSize$1 r9 = androidx.compose.animation.core.TransitionKt$animateSize$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "SizeAnimation"
        L16:
            r5 = r10
            androidx.compose.ui.geometry.Size$Companion r10 = androidx.compose.ui.geometry.Size.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            int r10 = r10 << 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    public static final <S, T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.runtime.State<T> animateValue(androidx.compose.animation.core.Transition<S> r8, androidx.compose.animation.core.TwoWayConverter<T, V> r9, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<T>> r10, java.lang.String r11, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends T> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r1 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            r0 = r15 & 2
            if (r0 == 0) goto L10
            androidx.compose.animation.core.TransitionKt$animateValue$1 r10 = androidx.compose.animation.core.TransitionKt$animateValue$1.INSTANCE
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
        L10:
            r15 = r15 & 4
            if (r15 == 0) goto L16
            java.lang.String r11 = "ValueAnimation"
        L16:
            r5 = r11
            java.lang.Object r11 = r8.getCurrentState()
            int r15 = r14 >> 9
            r15 = r15 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r15)
            java.lang.Object r1 = r12.invoke(r11, r13, r0)
            java.lang.Object r11 = r8.getTargetState()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object r2 = r12.invoke(r11, r13, r15)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r12 = r14 >> 3
            r12 = r12 & 112(0x70, float:1.57E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object r10 = r10.invoke(r11, r13, r12)
            r3 = r10
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r10 = r14 & 14
            r11 = 57344(0xe000, float:8.0356E-41)
            int r12 = r14 << 9
            r11 = r11 & r12
            r10 = r10 | r11
            int r11 = r14 << 6
            r12 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r12
            r7 = r10 | r11
            r0 = r8
            r4 = r9
            r6 = r13
            androidx.compose.runtime.State r8 = createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r8
    }

    public static final <S, T> androidx.compose.animation.core.Transition<T> createChildTransition(androidx.compose.animation.core.Transition<S> r7, java.lang.String r8, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends T> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = 1215497572(0x48730564, float:248853.56)
            java.lang.String r1 = "CC(createChildTransition)1813@74138L36,1814@74198L74,1815@74295L39,1816@74346L63:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            r0 = 1
            r12 = r12 & r0
            if (r12 == 0) goto Le
            java.lang.String r8 = "ChildTransition"
        Le:
            r4 = r8
            r8 = 272027253(0x1036ce75, float:3.605222E-29)
            java.lang.String r12 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r8, r12)
            r8 = r11 & 14
            r12 = r8 ^ 6
            r1 = 4
            if (r12 <= r1) goto L24
            boolean r12 = r10.changed(r7)
            if (r12 != 0) goto L2a
        L24:
            r12 = r11 & 6
            if (r12 != r1) goto L29
            goto L2a
        L29:
            r0 = 0
        L2a:
            java.lang.Object r12 = r10.rememberedValue()
            if (r0 != 0) goto L38
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r12 != r0) goto L3f
        L38:
            java.lang.Object r12 = r7.getCurrentState()
            r10.updateRememberedValue(r12)
        L3f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r0 = r7.isSeeking()
            if (r0 == 0) goto L4c
            java.lang.Object r12 = r7.getCurrentState()
        L4c:
            int r0 = r11 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r9.invoke(r12, r10, r1)
            java.lang.Object r12 = r7.getTargetState()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r3 = r9.invoke(r12, r10, r0)
            int r9 = r11 << 6
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r6 = r8 | r9
            r1 = r7
            r5 = r10
            androidx.compose.animation.core.Transition r7 = createChildTransitionInternal(r1, r2, r3, r4, r5, r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r7
    }

    public static final <S, T> androidx.compose.animation.core.Transition<T> createChildTransitionInternal(androidx.compose.animation.core.Transition<S> r9, T r10, T r11, java.lang.String r12, androidx.compose.runtime.Composer r13, int r14) {
            java.lang.String r0 = "C(createChildTransitionInternal)P(1,2)1826@74609L116,1830@74760L112,1830@74731L141:Transition.kt#pdpnli"
            r1 = -198307638(0xfffffffff42e10ca, float:-5.5163585E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1825)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            r0 = 1039290434(0x3df25042, float:0.11831714)
            java.lang.String r1 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            r0 = r14 & 14
            r0 = r0 ^ 6
            r2 = 1
            r3 = 0
            r4 = 4
            if (r0 <= r4) goto L2b
            boolean r5 = r13.changed(r9)
            if (r5 != 0) goto L2f
        L2b:
            r5 = r14 & 6
            if (r5 != r4) goto L31
        L2f:
            r5 = r2
            goto L32
        L31:
            r5 = r3
        L32:
            java.lang.Object r6 = r13.rememberedValue()
            if (r5 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L6a
        L40:
            androidx.compose.animation.core.Transition r6 = new androidx.compose.animation.core.Transition
            androidx.compose.animation.core.MutableTransitionState r5 = new androidx.compose.animation.core.MutableTransitionState
            r5.<init>(r10)
            androidx.compose.animation.core.TransitionState r5 = (androidx.compose.animation.core.TransitionState) r5
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = r9.getLabel()
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = " > "
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r12 = r7.append(r12)
            java.lang.String r12 = r12.toString()
            r6.<init>(r5, r9, r12)
            r13.updateRememberedValue(r6)
        L6a:
            androidx.compose.animation.core.Transition r6 = (androidx.compose.animation.core.Transition) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r12 = 1039295262(0x3df2631e, float:0.11835311)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r12, r1)
            if (r0 <= r4) goto L7d
            boolean r12 = r13.changed(r9)
            if (r12 != 0) goto L83
        L7d:
            r12 = r14 & 6
            if (r12 != r4) goto L82
            goto L83
        L82:
            r2 = r3
        L83:
            boolean r12 = r13.changed(r6)
            r12 = r12 | r2
            java.lang.Object r14 = r13.rememberedValue()
            if (r12 != 0) goto L96
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r14 != r12) goto La1
        L96:
            androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1 r12 = new androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1
            r12.<init>(r9, r6)
            r14 = r12
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r13.updateRememberedValue(r14)
        La1:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r14, r13, r3)
            boolean r12 = r9.isSeeking()
            if (r12 == 0) goto Lb7
            long r0 = r9.getLastSeekedTimeNanos$animation_core_release()
            r6.seek(r10, r11, r0)
            goto Lbd
        Lb7:
            r6.updateTarget$animation_core_release(r11)
            r6.setSeeking$animation_core_release(r3)
        Lbd:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lc6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r6
    }

    public static final <S, T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.Transition<S>.DeferredAnimation<T, V> createDeferredAnimation(androidx.compose.animation.core.Transition<S> r6, androidx.compose.animation.core.TwoWayConverter<T, V> r7, java.lang.String r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            java.lang.String r0 = "C(createDeferredAnimation)P(1)1780@72634L58,1781@72724L75,1781@72697L102:Transition.kt#pdpnli"
            r1 = -1714122528(0xffffffff99d490e0, float:-2.19788E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            r11 = r11 & 2
            if (r11 == 0) goto Le
            java.lang.String r8 = "DeferredAnimation"
        Le:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1a
            r11 = -1
            java.lang.String r0 = "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1779)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r11, r0)
        L1a:
            r11 = -1378234273(0xffffffffadd9d05f, float:-2.476258E-11)
            java.lang.String r0 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r11, r0)
            r11 = r10 & 14
            r11 = r11 ^ 6
            r1 = 1
            r2 = 0
            r3 = 4
            if (r11 <= r3) goto L31
            boolean r4 = r9.changed(r6)
            if (r4 != 0) goto L35
        L31:
            r4 = r10 & 6
            if (r4 != r3) goto L37
        L35:
            r4 = r1
            goto L38
        L37:
            r4 = r2
        L38:
            java.lang.Object r5 = r9.rememberedValue()
            if (r4 != 0) goto L46
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L4e
        L46:
            androidx.compose.animation.core.Transition$DeferredAnimation r5 = new androidx.compose.animation.core.Transition$DeferredAnimation
            r5.<init>(r6, r7, r8)
            r9.updateRememberedValue(r5)
        L4e:
            androidx.compose.animation.core.Transition$DeferredAnimation r5 = (androidx.compose.animation.core.Transition.DeferredAnimation) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r7 = -1378231376(0xffffffffadd9dbb0, float:-2.4767605E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r7, r0)
            if (r11 <= r3) goto L61
            boolean r7 = r9.changed(r6)
            if (r7 != 0) goto L67
        L61:
            r7 = r10 & 6
            if (r7 != r3) goto L66
            goto L67
        L66:
            r1 = r2
        L67:
            boolean r7 = r9.changedInstance(r5)
            r7 = r7 | r1
            java.lang.Object r8 = r9.rememberedValue()
            if (r7 != 0) goto L7a
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L85
        L7a:
            androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1$1 r7 = new androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1$1
            r7.<init>(r6, r5)
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r9.updateRememberedValue(r8)
        L85:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r8, r9, r2)
            boolean r6 = r6.isSeeking()
            if (r6 == 0) goto L96
            r5.setupSeeking$animation_core_release()
        L96:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L9f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            return r5
    }

    public static final <S, T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.runtime.State<T> createTransitionAnimation(androidx.compose.animation.core.Transition<S> r16, T r17, T r18, androidx.compose.animation.core.FiniteAnimationSpec<T> r19, androidx.compose.animation.core.TwoWayConverter<T, V> r20, java.lang.String r21, androidx.compose.runtime.Composer r22, int r23) {
            r6 = r16
            r7 = r18
            r8 = r19
            r9 = r22
            r10 = r23
            java.lang.String r0 = "C(createTransitionAnimation)P(1,3!1,4)1901@77675L499,1924@78558L128,1924@78520L166:Transition.kt#pdpnli"
            r1 = -304821198(0xffffffffedd4cc32, float:-8.23221E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1e
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1900)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r2)
        L1e:
            r0 = 1397689602(0x534f0d02, float:8.8927647E11)
            java.lang.String r11 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r11)
            r0 = r10 & 14
            r12 = r0 ^ 6
            r14 = 0
            r15 = 4
            if (r12 <= r15) goto L34
            boolean r0 = r9.changed(r6)
            if (r0 != 0) goto L38
        L34:
            r0 = r10 & 6
            if (r0 != r15) goto L3a
        L38:
            r0 = 1
            goto L3b
        L3a:
            r0 = r14
        L3b:
            java.lang.Object r1 = r22.rememberedValue()
            if (r0 != 0) goto L49
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L60
        L49:
            androidx.compose.animation.core.Transition$TransitionAnimationState r5 = new androidx.compose.animation.core.Transition$TransitionAnimationState
            r4 = r20
            androidx.compose.animation.core.AnimationVector r3 = androidx.compose.animation.core.AnimationStateKt.createZeroVectorFrom(r4, r7)
            r0 = r5
            r1 = r16
            r2 = r17
            r13 = r5
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5)
            r9.updateRememberedValue(r13)
            r1 = r13
        L60:
            androidx.compose.animation.core.Transition$TransitionAnimationState r1 = (androidx.compose.animation.core.Transition.TransitionAnimationState) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            boolean r0 = r16.isSeeking()
            if (r0 == 0) goto L71
            r0 = r17
            r1.updateInitialAndTargetValue$animation_core_release(r0, r7, r8)
            goto L74
        L71:
            r1.updateTargetValue$animation_core_release(r7, r8)
        L74:
            r0 = 1397717487(0x534f79ef, float:8.9110394E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r11)
            if (r12 <= r15) goto L82
            boolean r0 = r9.changed(r6)
            if (r0 != 0) goto L86
        L82:
            r0 = r10 & 6
            if (r0 != r15) goto L88
        L86:
            r13 = 1
            goto L89
        L88:
            r13 = r14
        L89:
            boolean r0 = r9.changed(r1)
            r0 = r0 | r13
            java.lang.Object r2 = r22.rememberedValue()
            if (r0 != 0) goto L9c
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto La7
        L9c:
            androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1 r0 = new androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1
            r0.<init>(r6, r1)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r9.updateRememberedValue(r2)
        La7:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r2, r9, r14)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            androidx.compose.runtime.State r1 = (androidx.compose.runtime.State) r1
            return r1
    }

    public static final androidx.compose.runtime.snapshots.SnapshotStateObserver getSeekableStateObserver() {
            kotlin.Lazy r0 = androidx.compose.animation.core.TransitionKt.SeekableStateObserver$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = (androidx.compose.runtime.snapshots.SnapshotStateObserver) r0
            return r0
    }

    public static final <T> androidx.compose.animation.core.Transition<T> rememberTransition(androidx.compose.animation.core.TransitionState<T> r8, java.lang.String r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            java.lang.String r0 = "C(rememberTransition)P(1)821@34295L94,836@35019L190,836@34990L219:Transition.kt#pdpnli"
            r1 = 1643203617(0x61f14c21, float:5.5639387E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            r12 = r12 & 2
            r0 = 0
            if (r12 == 0) goto Le
            r9 = r0
        Le:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1a
            r12 = -1
            java.lang.String r2 = "androidx.compose.animation.core.rememberTransition (Transition.kt:820)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r2)
        L1a:
            r12 = 587423396(0x23035ea4, float:7.121565E-18)
            java.lang.String r1 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r12, r1)
            r12 = r11 & 14
            r12 = r12 ^ 6
            r2 = 1
            r3 = 4
            r4 = 0
            if (r12 <= r3) goto L31
            boolean r5 = r10.changed(r8)
            if (r5 != 0) goto L35
        L31:
            r5 = r11 & 6
            if (r5 != r3) goto L37
        L35:
            r5 = r2
            goto L38
        L37:
            r5 = r4
        L38:
            java.lang.Object r6 = r10.rememberedValue()
            if (r5 != 0) goto L46
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L4e
        L46:
            androidx.compose.animation.core.Transition r6 = new androidx.compose.animation.core.Transition
            r6.<init>(r8, r9)
            r10.updateRememberedValue(r6)
        L4e:
            androidx.compose.animation.core.Transition r6 = (androidx.compose.animation.core.Transition) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r9 = r8 instanceof androidx.compose.animation.core.SeekableTransitionState
            if (r9 == 0) goto La2
            r9 = 1030413636(0x3d6add44, float:0.05733992)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "825@34526L382,825@34452L456"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            java.lang.Object r9 = r8.getCurrentState()
            java.lang.Object r5 = r8.getTargetState()
            r7 = 587431076(0x23037ca4, float:7.127918E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r7, r1)
            if (r12 <= r3) goto L78
            boolean r12 = r10.changed(r8)
            if (r12 != 0) goto L7e
        L78:
            r11 = r11 & 6
            if (r11 != r3) goto L7d
            goto L7e
        L7d:
            r2 = r4
        L7e:
            java.lang.Object r11 = r10.rememberedValue()
            if (r2 != 0) goto L8c
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r11 != r12) goto L96
        L8c:
            androidx.compose.animation.core.TransitionKt$rememberTransition$1$1 r11 = new androidx.compose.animation.core.TransitionKt$rememberTransition$1$1
            r11.<init>(r8, r0)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateRememberedValue(r11)
        L96:
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r9, r5, r11, r10, r4)
            r10.endReplaceGroup()
            goto Lb7
        La2:
            r9 = 1030875195(0x3d71e83b, float:0.059059363)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "834@34941L38"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            java.lang.Object r8 = r8.getTargetState()
            r6.animateTo$animation_core_release(r8, r10, r4)
            r10.endReplaceGroup()
        Lb7:
            r8 = 587446660(0x2303b984, float:7.140809E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r8, r1)
            boolean r8 = r10.changed(r6)
            java.lang.Object r9 = r10.rememberedValue()
            if (r8 != 0) goto Lcf
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto Lda
        Lcf:
            androidx.compose.animation.core.TransitionKt$rememberTransition$2$1 r8 = new androidx.compose.animation.core.TransitionKt$rememberTransition$2$1
            r8.<init>(r6)
            r9 = r8
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r10.updateRememberedValue(r9)
        Lda:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r9, r10, r4)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Leb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Leb:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r6
    }

    @kotlin.Deprecated(message = "Use rememberTransition() instead", replaceWith = @kotlin.ReplaceWith(expression = "rememberTransition(transitionState, label)", imports = {}))
    public static final <T> androidx.compose.animation.core.Transition<T> updateTransition(androidx.compose.animation.core.MutableTransitionState<T> r2, java.lang.String r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            java.lang.String r0 = "C(updateTransition)P(1)875@36666L32:Transition.kt#pdpnli"
            r1 = 882913843(0x34a03233, float:2.9838847E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            r6 = r6 & 2
            if (r6 == 0) goto Ld
            r3 = 0
        Ld:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L19
            r6 = -1
            java.lang.String r0 = "androidx.compose.animation.core.updateTransition (Transition.kt:873)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r6, r0)
        L19:
            androidx.compose.animation.core.TransitionState r2 = (androidx.compose.animation.core.TransitionState) r2
            r5 = r5 & 126(0x7e, float:1.77E-43)
            r6 = 0
            androidx.compose.animation.core.Transition r2 = rememberTransition(r2, r3, r4, r5, r6)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r2
    }

    public static final <T> androidx.compose.animation.core.Transition<T> updateTransition(T r2, java.lang.String r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            java.lang.String r0 = "C(updateTransition)P(1)92@3848L51,93@3915L22,94@3971L190,94@3942L219:Transition.kt#pdpnli"
            r1 = 2029166765(0x78f2a0ad, float:3.9368585E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            r6 = r6 & 2
            if (r6 == 0) goto Ld
            r3 = 0
        Ld:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L19
            r6 = -1
            java.lang.String r0 = "androidx.compose.animation.core.updateTransition (Transition.kt:91)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r6, r0)
        L19:
            r6 = -659287595(0xffffffffd8b411d5, float:-1.5839094E15)
            java.lang.String r0 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r0)
            java.lang.Object r6 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r6 != r1) goto L35
            androidx.compose.animation.core.Transition r6 = new androidx.compose.animation.core.Transition
            r6.<init>(r2, r3)
            r4.updateRememberedValue(r6)
        L35:
            androidx.compose.animation.core.Transition r6 = (androidx.compose.animation.core.Transition) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r3 = r5 & 8
            r3 = r3 | 48
            r5 = r5 & 14
            r3 = r3 | r5
            r6.animateTo$animation_core_release(r2, r4, r3)
            r2 = -659283520(0xffffffffd8b421c0, float:-1.5844564E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r2, r0)
            java.lang.Object r2 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L60
            androidx.compose.animation.core.TransitionKt$updateTransition$1$1 r2 = new androidx.compose.animation.core.TransitionKt$updateTransition$1$1
            r2.<init>(r6)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4.updateRememberedValue(r2)
        L60:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r3 = 54
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r2, r4, r3)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L73
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L73:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r6
    }
}
