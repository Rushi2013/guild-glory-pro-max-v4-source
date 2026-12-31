package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aQ\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001aQ\u0010\u0019\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u001a2\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u0014H\u0007\u001aQ\u0010\u001d\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u001e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\b\u0002\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001a\"\u0010!\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u0002H\u0007\u001a\"\u0010#\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020\u0002H\u0007\u001a6\u0010&\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\b\b\u0002\u0010'\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a6\u0010+\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\b\b\u0002\u0010,\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001aQ\u0010/\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u00100\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\b\u0002\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001aQ\u00102\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u00100\u001a\u00020\u001a2\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\b\u0002\u00103\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\u0014H\u0007\u001aQ\u00104\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u00100\u001a\u00020\u001e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001a;\u00106\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00040\u0014H\u0007\u001a=\u00108\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2#\b\u0002\u00109\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001a=\u0010:\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2#\b\u0002\u0010;\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001a;\u0010<\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2!\u0010=\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00040\u0014H\u0007\u001a=\u0010>\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2#\b\u0002\u0010?\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001a=\u0010@\u001a\u00020$2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2#\b\u0002\u0010A\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0014H\u0007\u001a/\u0010B\u001a\u00020C*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\f2\u0006\u0010G\u001a\u00020$2\u0006\u0010H\u001a\u00020IH\u0003¢\u0006\u0002\u0010J\u001a?\u0010K\u001a\u00020L*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\f2\u0006\u0010G\u001a\u00020$2\u000e\b\u0002\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120N2\u0006\u0010H\u001a\u00020IH\u0001¢\u0006\u0002\u0010O\u001a,\u0010P\u001a\u0004\u0018\u0001HQ\"\b\b\u0000\u0010Q*\u00020R*\u00020\f2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HQ0TH\u0080\u0002¢\u0006\u0002\u0010U\u001a,\u0010P\u001a\u0004\u0018\u0001HQ\"\b\b\u0000\u0010Q*\u00020R*\u00020$2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HQ0TH\u0080\u0002¢\u0006\u0002\u0010V\u001a\f\u0010W\u001a\u00020\u001a*\u00020\u0010H\u0002\u001a\f\u0010W\u001a\u00020\u001a*\u00020\u001eH\u0002\u001a\u001f\u0010X\u001a\u00020\f*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\fH\u0001¢\u0006\u0002\u0010Y\u001a\u001f\u0010Z\u001a\u00020$*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010G\u001a\u00020$H\u0001¢\u0006\u0002\u0010[\u001a\u0015\u0010\\\u001a\u00020\f*\u00020\f2\u0006\u0010]\u001a\u00020RH\u0080\u0004\u001a\u0015\u0010\\\u001a\u00020$*\u00020$2\u0006\u0010]\u001a\u00020RH\u0080\u0004\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006^²\u0006\n\u0010_\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010`\u001a\u00020$X\u008a\u008e\u0002"}, d2 = {"DefaultAlphaAndScaleSpring", "Landroidx/compose/animation/core/SpringSpec;", "", "DefaultOffsetAnimationSpec", "Landroidx/compose/ui/unit/IntOffset;", "DefaultSizeAnimationSpec", "Landroidx/compose/ui/unit/IntSize;", "TransformOriginVectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/graphics/TransformOrigin;", "Landroidx/compose/animation/core/AnimationVector2D;", "expandHorizontally", "Landroidx/compose/animation/EnterTransition;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "expandFrom", "Landroidx/compose/ui/Alignment$Horizontal;", "clip", "", "initialWidth", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "fullWidth", "expandIn", "Landroidx/compose/ui/Alignment;", "initialSize", "fullSize", "expandVertically", "Landroidx/compose/ui/Alignment$Vertical;", "initialHeight", "fullHeight", "fadeIn", "initialAlpha", "fadeOut", "Landroidx/compose/animation/ExitTransition;", "targetAlpha", "scaleIn", "initialScale", "transformOrigin", "scaleIn-L8ZKh-E", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/EnterTransition;", "scaleOut", "targetScale", "scaleOut-L8ZKh-E", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/ExitTransition;", "shrinkHorizontally", "shrinkTowards", "targetWidth", "shrinkOut", "targetSize", "shrinkVertically", "targetHeight", "slideIn", "initialOffset", "slideInHorizontally", "initialOffsetX", "slideInVertically", "initialOffsetY", "slideOut", "targetOffset", "slideOutHorizontally", "targetOffsetX", "slideOutVertically", "targetOffsetY", "createGraphicsLayerBlock", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "enter", "exit", "label", "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "createModifier", "Landroidx/compose/ui/Modifier;", "isEnabled", "Lkotlin/Function0;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "get", "T", "Landroidx/compose/animation/TransitionEffect;", "key", "Landroidx/compose/animation/TransitionEffectKey;", "(Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/TransitionEffectKey;)Landroidx/compose/animation/TransitionEffect;", "(Landroidx/compose/animation/ExitTransition;Landroidx/compose/animation/TransitionEffectKey;)Landroidx/compose/animation/TransitionEffect;", "toAlignment", "trackActiveEnter", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterTransition;", "trackActiveExit", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/ExitTransition;", "withEffect", "effect", "animation_release", "activeEnter", "activeExit"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EnterExitTransitionKt {
    private static final androidx.compose.animation.core.SpringSpec<java.lang.Float> DefaultAlphaAndScaleSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> DefaultOffsetAnimationSpec = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntSize> DefaultSizeAnimationSpec = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.graphics.TransformOrigin, androidx.compose.animation.core.AnimationVector2D> TransformOriginVectorConverter = null;

    /* renamed from: $r8$lambda$GEMmNwaA6iO1ANzb7W_coQ_F-Iw  reason: not valid java name */
    public static /* synthetic */ kotlin.jvm.functions.Function1 m72$r8$lambda$GEMmNwaA6iO1ANzb7W_coQ_FIw(androidx.compose.animation.core.Transition.DeferredAnimation r0, androidx.compose.animation.core.Transition.DeferredAnimation r1, androidx.compose.animation.core.Transition r2, androidx.compose.animation.EnterTransition r3, androidx.compose.animation.ExitTransition r4, androidx.compose.animation.core.Transition.DeferredAnimation r5) {
            kotlin.jvm.functions.Function1 r0 = createGraphicsLayerBlock$lambda$13$lambda$12(r0, r1, r2, r3, r4, r5)
            return r0
    }

    static {
            androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1 r0 = androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2 r1 = androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = androidx.compose.animation.core.VectorConvertersKt.TwoWayConverter(r0, r1)
            androidx.compose.animation.EnterExitTransitionKt.TransformOriginVectorConverter = r0
            r0 = 5
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            r3 = 0
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r3)
            androidx.compose.animation.EnterExitTransitionKt.DefaultAlphaAndScaleSpring = r0
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.unit.IntOffset r0 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r4)
            r4 = 1
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r0, r4, r3)
            androidx.compose.animation.EnterExitTransitionKt.DefaultOffsetAnimationSpec = r0
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r5 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r5)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r0, r4, r3)
            androidx.compose.animation.EnterExitTransitionKt.DefaultSizeAnimationSpec = r0
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.SpringSpec access$getDefaultAlphaAndScaleSpring$p() {
            androidx.compose.animation.core.SpringSpec<java.lang.Float> r0 = androidx.compose.animation.EnterExitTransitionKt.DefaultAlphaAndScaleSpring
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.SpringSpec access$getDefaultOffsetAnimationSpec$p() {
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> r0 = androidx.compose.animation.EnterExitTransitionKt.DefaultOffsetAnimationSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.SpringSpec access$getDefaultSizeAnimationSpec$p() {
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntSize> r0 = androidx.compose.animation.EnterExitTransitionKt.DefaultSizeAnimationSpec
            return r0
    }

    private static final androidx.compose.animation.GraphicsLayerBlockForEnterExit createGraphicsLayerBlock(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r21, androidx.compose.animation.EnterTransition r22, androidx.compose.animation.ExitTransition r23, java.lang.String r24, androidx.compose.runtime.Composer r25, int r26) {
            r0 = r24
            r7 = r25
            r8 = r26
            java.lang.String r1 = "C(createGraphicsLayerBlock)985@42946L2853:EnterExitTransition.kt#xbi5r1"
            r2 = 642253525(0x264802d5, float:6.9392777E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1a
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:958)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r8, r1, r3)
        L1a:
            androidx.compose.animation.TransitionData r1 = r22.getData$animation_release()
            androidx.compose.animation.Fade r1 = r1.getFade()
            r9 = 0
            r10 = 1
            if (r1 != 0) goto L33
            androidx.compose.animation.TransitionData r1 = r23.getData$animation_release()
            androidx.compose.animation.Fade r1 = r1.getFade()
            if (r1 == 0) goto L31
            goto L33
        L31:
            r1 = r9
            goto L34
        L33:
            r1 = r10
        L34:
            androidx.compose.animation.TransitionData r2 = r22.getData$animation_release()
            androidx.compose.animation.Scale r2 = r2.getScale()
            if (r2 != 0) goto L4b
            androidx.compose.animation.TransitionData r2 = r23.getData$animation_release()
            androidx.compose.animation.Scale r2 = r2.getScale()
            if (r2 == 0) goto L49
            goto L4b
        L49:
            r11 = r9
            goto L4c
        L4b:
            r11 = r10
        L4c:
            java.lang.String r12 = "CC(remember):EnterExitTransition.kt#9igjgp"
            r13 = 0
            if (r1 == 0) goto La2
            r1 = -675389204(0xffffffffd7be60ec, float:-4.1864697E14)
            r7.startReplaceGroup(r1)
            java.lang.String r1 = "968@42460L27,967@42377L120"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r2 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = -1545804535(0xffffffffa3dce509, float:-2.3949448E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r12)
            java.lang.Object r1 = r25.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto L8a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r3 = " alpha"
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r7.updateRememberedValue(r1)
        L8a:
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            r1 = r8 & 14
            r5 = r1 | 384(0x180, float:5.38E-43)
            r6 = 0
            r1 = r21
            r4 = r25
            androidx.compose.animation.core.Transition$DeferredAnimation r1 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r1, r2, r3, r4, r5, r6)
            r25.endReplaceGroup()
            r15 = r1
            goto Lac
        La2:
            r1 = -675252433(0xffffffffd7c0772f, float:-4.2323624E14)
            r7.startReplaceGroup(r1)
            r25.endReplaceGroup()
            r15 = r13
        Lac:
            if (r11 == 0) goto Lfe
            r1 = -675193780(0xffffffffd7c15c4c, float:-4.252043E14)
            r7.startReplaceGroup(r1)
            java.lang.String r1 = "974@42657L27,973@42574L120"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r2 = -1545798231(0xffffffffa3dcfda9, float:-2.3959877E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r12)
            java.lang.Object r2 = r25.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto Le7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " scale"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = r0.toString()
            r7.updateRememberedValue(r2)
        Le7:
            java.lang.String r2 = (java.lang.String) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            r0 = r8 & 14
            r4 = r0 | 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r21
            r3 = r25
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r0, r1, r2, r3, r4, r5)
            r25.endReplaceGroup()
            r6 = r0
            goto L108
        Lfe:
            r0 = -675057009(0xffffffffd7c3728f, float:-4.297936E14)
            r7.startReplaceGroup(r0)
            r25.endReplaceGroup()
            r6 = r13
        L108:
            if (r11 == 0) goto L12a
            r0 = -674987940(0xffffffffd7c4805c, float:-4.3211116E14)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = "979@42781L136"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.graphics.TransformOrigin, androidx.compose.animation.core.AnimationVector2D> r1 = androidx.compose.animation.EnterExitTransitionKt.TransformOriginVectorConverter
            r0 = r8 & 14
            r4 = r0 | 384(0x180, float:5.38E-43)
            r5 = 0
            java.lang.String r2 = "TransformOriginInterruptionHandling"
            r0 = r21
            r3 = r25
            androidx.compose.animation.core.Transition$DeferredAnimation r13 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r0, r1, r2, r3, r4, r5)
            r25.endReplaceGroup()
            goto L133
        L12a:
            r0 = -674835793(0xffffffffd7c6d2af, float:-4.3721636E14)
            r7.startReplaceGroup(r0)
            r25.endReplaceGroup()
        L133:
            r0 = -1545786157(0xffffffffa3dd2cd3, float:-2.3979852E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r12)
            boolean r0 = r7.changedInstance(r15)
            r1 = r8 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 32
            if (r1 <= r2) goto L14e
            r1 = r22
            boolean r3 = r7.changed(r1)
            if (r3 != 0) goto L154
            goto L150
        L14e:
            r1 = r22
        L150:
            r3 = r8 & 48
            if (r3 != r2) goto L156
        L154:
            r2 = r10
            goto L157
        L156:
            r2 = r9
        L157:
            r0 = r0 | r2
            r2 = r8 & 896(0x380, float:1.256E-42)
            r2 = r2 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 <= r3) goto L169
            r2 = r23
            boolean r4 = r7.changed(r2)
            if (r4 != 0) goto L16f
            goto L16b
        L169:
            r2 = r23
        L16b:
            r4 = r8 & 384(0x180, float:5.38E-43)
            if (r4 != r3) goto L171
        L16f:
            r3 = r10
            goto L172
        L171:
            r3 = r9
        L172:
            r0 = r0 | r3
            boolean r3 = r7.changedInstance(r6)
            r0 = r0 | r3
            r3 = r8 & 14
            r3 = r3 ^ 6
            r4 = 4
            if (r3 <= r4) goto L188
            r3 = r21
            boolean r5 = r7.changed(r3)
            if (r5 != 0) goto L18e
            goto L18a
        L188:
            r3 = r21
        L18a:
            r5 = r8 & 6
            if (r5 != r4) goto L18f
        L18e:
            r9 = r10
        L18f:
            r0 = r0 | r9
            boolean r4 = r7.changedInstance(r13)
            r0 = r0 | r4
            java.lang.Object r4 = r25.rememberedValue()
            if (r0 != 0) goto L1a3
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L1b6
        L1a3:
            androidx.compose.animation.EnterExitTransitionKt$$ExternalSyntheticLambda0 r4 = new androidx.compose.animation.EnterExitTransitionKt$$ExternalSyntheticLambda0
            r14 = r4
            r16 = r6
            r17 = r21
            r18 = r22
            r19 = r23
            r20 = r13
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r7.updateRememberedValue(r4)
        L1b6:
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r4 = (androidx.compose.animation.GraphicsLayerBlockForEnterExit) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1c4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1c4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            return r4
    }

    private static final kotlin.jvm.functions.Function1 createGraphicsLayerBlock$lambda$13$lambda$12(androidx.compose.animation.core.Transition.DeferredAnimation r3, androidx.compose.animation.core.Transition.DeferredAnimation r4, androidx.compose.animation.core.Transition r5, androidx.compose.animation.EnterTransition r6, androidx.compose.animation.ExitTransition r7, androidx.compose.animation.core.Transition.DeferredAnimation r8) {
            r0 = 0
            if (r3 == 0) goto L16
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1 r1 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
            r1.<init>(r6, r7)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2 r2 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2
            r2.<init>(r6, r7)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.State r3 = r3.animate(r1, r2)
            goto L17
        L16:
            r3 = r0
        L17:
            if (r4 == 0) goto L2c
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1 r1 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1
            r1.<init>(r6, r7)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2 r2 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2
            r2.<init>(r6, r7)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.State r4 = r4.animate(r1, r2)
            goto L2d
        L2c:
            r4 = r0
        L2d:
            java.lang.Object r5 = r5.getCurrentState()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PreEnter
            if (r5 != r1) goto L53
            androidx.compose.animation.TransitionData r5 = r6.getData$animation_release()
            androidx.compose.animation.Scale r5 = r5.getScale()
            if (r5 == 0) goto L48
        L3f:
            long r1 = r5.m102getTransformOriginSzJe1aQ()
            androidx.compose.ui.graphics.TransformOrigin r5 = androidx.compose.ui.graphics.TransformOrigin.m4218boximpl(r1)
            goto L72
        L48:
            androidx.compose.animation.TransitionData r5 = r7.getData$animation_release()
            androidx.compose.animation.Scale r5 = r5.getScale()
            if (r5 == 0) goto L71
            goto L3f
        L53:
            androidx.compose.animation.TransitionData r5 = r7.getData$animation_release()
            androidx.compose.animation.Scale r5 = r5.getScale()
            if (r5 == 0) goto L66
        L5d:
            long r1 = r5.m102getTransformOriginSzJe1aQ()
            androidx.compose.ui.graphics.TransformOrigin r5 = androidx.compose.ui.graphics.TransformOrigin.m4218boximpl(r1)
            goto L72
        L66:
            androidx.compose.animation.TransitionData r5 = r6.getData$animation_release()
            androidx.compose.animation.Scale r5 = r5.getScale()
            if (r5 == 0) goto L71
            goto L5d
        L71:
            r5 = r0
        L72:
            if (r8 == 0) goto L83
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1 r0 = androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2 r1 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2
            r1.<init>(r5, r6, r7)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.State r0 = r8.animate(r0, r1)
        L83:
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1 r5 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1
            r5.<init>(r3, r4, r0)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            return r5
    }

    public static final androidx.compose.ui.Modifier createModifier(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r21, androidx.compose.animation.EnterTransition r22, androidx.compose.animation.ExitTransition r23, kotlin.jvm.functions.Function0<java.lang.Boolean> r24, java.lang.String r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r6 = r21
            r7 = r25
            r9 = r26
            r8 = r27
            java.lang.String r0 = "C(createModifier)870@38224L31,871@38277L28,896@39249L56,898@39349L58:EnterExitTransition.kt#xbi5r1"
            r1 = 28261782(0x1af3d96, float:6.437322E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            r0 = r28 & 4
            if (r0 == 0) goto L1a
            androidx.compose.animation.EnterExitTransitionKt$createModifier$1 r0 = androidx.compose.animation.EnterExitTransitionKt$createModifier$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r10 = r0
            goto L1c
        L1a:
            r10 = r24
        L1c:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.createModifier (EnterExitTransition.kt:869)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L28:
            r11 = r8 & 14
            r0 = r8 & 126(0x7e, float:1.77E-43)
            r1 = r22
            androidx.compose.animation.EnterTransition r12 = trackActiveEnter(r6, r1, r9, r0)
            int r13 = r8 >> 3
            r0 = r13 & 112(0x70, float:1.57E-43)
            r0 = r0 | r11
            r1 = r23
            androidx.compose.animation.ExitTransition r14 = trackActiveExit(r6, r1, r9, r0)
            androidx.compose.animation.TransitionData r0 = r12.getData$animation_release()
            androidx.compose.animation.Slide r0 = r0.getSlide()
            r16 = 1
            if (r0 != 0) goto L56
            androidx.compose.animation.TransitionData r0 = r14.getData$animation_release()
            androidx.compose.animation.Slide r0 = r0.getSlide()
            if (r0 == 0) goto L54
            goto L56
        L54:
            r0 = 0
            goto L58
        L56:
            r0 = r16
        L58:
            androidx.compose.animation.TransitionData r1 = r12.getData$animation_release()
            androidx.compose.animation.ChangeSize r1 = r1.getChangeSize()
            if (r1 != 0) goto L70
            androidx.compose.animation.TransitionData r1 = r14.getData$animation_release()
            androidx.compose.animation.ChangeSize r1 = r1.getChangeSize()
            if (r1 == 0) goto L6d
            goto L70
        L6d:
            r17 = 0
            goto L72
        L70:
            r17 = r16
        L72:
            r18 = 0
            java.lang.String r5 = "CC(remember):EnterExitTransition.kt#9igjgp"
            if (r0 == 0) goto Lcc
            r0 = -821375963(0xffffffffcf0acc25, float:-2.3286346E9)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "878@38627L27,878@38576L79"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            r0 = -165041447(0xfffffffff629aad9, float:-8.603158E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r5)
            java.lang.Object r0 = r26.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto Lb1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r2 = " slide"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.updateRememberedValue(r0)
        Lb1:
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            r4 = r11 | 384(0x180, float:5.38E-43)
            r19 = 0
            r0 = r21
            r3 = r26
            r15 = r5
            r5 = r19
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r0, r1, r2, r3, r4, r5)
            r26.endReplaceGroup()
            r19 = r0
            goto Ld8
        Lcc:
            r15 = r5
            r0 = -821278096(0xffffffffcf0c4a70, float:-2.3536886E9)
            r9.startReplaceGroup(r0)
            r26.endReplaceGroup()
            r19 = r18
        Ld8:
            if (r17 == 0) goto L12a
            r0 = -821202177(0xffffffffcf0d72ff, float:-2.3731238E9)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "883@38800L35,883@38751L85"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            r0 = -165035903(0xfffffffff629c081, float:-8.607447E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r15)
            java.lang.Object r0 = r26.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L113
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r2 = " shrink/expand"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.updateRememberedValue(r0)
        L113:
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            r4 = r11 | 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r21
            r3 = r26
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r0, r1, r2, r3, r4, r5)
            r26.endReplaceGroup()
            r20 = r0
            goto L135
        L12a:
            r0 = -821099041(0xffffffffcf0f05df, float:-2.3995267E9)
            r9.startReplaceGroup(r0)
            r26.endReplaceGroup()
            r20 = r18
        L135:
            if (r17 == 0) goto L187
            r0 = -821034002(0xffffffffcf1003ee, float:-2.4161766E9)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "889@38995L48,887@38919L134"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            r0 = -165029650(0xfffffffff629d8ee, float:-8.6122854E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r15)
            java.lang.Object r0 = r26.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L170
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r2 = " InterruptionHandlingOffset"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.updateRememberedValue(r0)
        L170:
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            r4 = r11 | 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r21
            r3 = r26
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r0, r1, r2, r3, r4, r5)
            r26.endReplaceGroup()
            r18 = r0
            goto L190
        L187:
            r0 = -820883777(0xffffffffcf124ebf, float:-2.4546342E9)
            r9.startReplaceGroup(r0)
            r26.endReplaceGroup()
        L190:
            androidx.compose.animation.TransitionData r0 = r12.getData$animation_release()
            androidx.compose.animation.ChangeSize r0 = r0.getChangeSize()
            if (r0 == 0) goto L1a1
            boolean r0 = r0.getClip()
            if (r0 != 0) goto L1a1
            goto L1b4
        L1a1:
            androidx.compose.animation.TransitionData r0 = r14.getData$animation_release()
            androidx.compose.animation.ChangeSize r0 = r0.getChangeSize()
            if (r0 == 0) goto L1b2
            boolean r0 = r0.getClip()
            if (r0 != 0) goto L1b2
            goto L1b4
        L1b2:
            if (r17 != 0) goto L1b7
        L1b4:
            r5 = r16
            goto L1b8
        L1b7:
            r5 = 0
        L1b8:
            r0 = r13 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r0
            r0 = r21
            r1 = r12
            r2 = r14
            r3 = r25
            r4 = r26
            r7 = r5
            r5 = r11
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r11 = createGraphicsLayerBlock(r0, r1, r2, r3, r4, r5)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = -165018312(0xfffffffff62a0538, float:-8.621058E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r15)
            boolean r1 = r9.changed(r7)
            r2 = r8 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            if (r2 <= r3) goto L1e5
            boolean r2 = r9.changed(r10)
            if (r2 != 0) goto L1e9
        L1e5:
            r2 = r8 & 3072(0xc00, float:4.305E-42)
            if (r2 != r3) goto L1ec
        L1e9:
            r15 = r16
            goto L1ed
        L1ec:
            r15 = 0
        L1ed:
            r1 = r1 | r15
            java.lang.Object r2 = r26.rememberedValue()
            if (r1 != 0) goto L1fc
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L207
        L1fc:
            androidx.compose.animation.EnterExitTransitionKt$createModifier$2$1 r1 = new androidx.compose.animation.EnterExitTransitionKt$createModifier$2$1
            r1.<init>(r7, r10)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r9.updateRememberedValue(r2)
        L207:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            androidx.compose.ui.Modifier r13 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r0, r2)
            androidx.compose.animation.EnterExitTransitionElement r15 = new androidx.compose.animation.EnterExitTransitionElement
            r0 = r15
            r1 = r21
            r2 = r20
            r3 = r18
            r4 = r19
            r5 = r12
            r6 = r14
            r7 = r10
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r15 = (androidx.compose.ui.Modifier) r15
            androidx.compose.ui.Modifier r0 = r13.then(r15)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L231
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L231:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            return r0
    }

    public static final androidx.compose.animation.EnterTransition expandHorizontally(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1, androidx.compose.ui.Alignment.Horizontal r2, boolean r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            androidx.compose.ui.Alignment r2 = toAlignment(r2)
            androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterTransition r1 = expandIn(r1, r2, r3, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition expandHorizontally$default(androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.ui.Alignment.Horizontal r4, boolean r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 1
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getEnd()
        L23:
            r8 = r7 & 4
            if (r8 == 0) goto L28
            r5 = r0
        L28:
            r7 = r7 & 8
            if (r7 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$1 r6 = androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L30:
            androidx.compose.animation.EnterTransition r3 = expandHorizontally(r3, r4, r5, r6)
            return r3
    }

    public static final androidx.compose.animation.EnterTransition expandIn(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r11, androidx.compose.ui.Alignment r12, boolean r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r14) {
            androidx.compose.animation.EnterTransitionImpl r0 = new androidx.compose.animation.EnterTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.ChangeSize r4 = new androidx.compose.animation.ChangeSize
            r4.<init>(r12, r14, r11, r13)
            r8 = 59
            r9 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.EnterTransition r0 = (androidx.compose.animation.EnterTransition) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition expandIn$default(androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.ui.Alignment r4, boolean r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 1
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getBottomEnd()
        L23:
            r8 = r7 & 4
            if (r8 == 0) goto L28
            r5 = r0
        L28:
            r7 = r7 & 8
            if (r7 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$expandIn$1 r6 = androidx.compose.animation.EnterExitTransitionKt$expandIn$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L30:
            androidx.compose.animation.EnterTransition r3 = expandIn(r3, r4, r5, r6)
            return r3
    }

    public static final androidx.compose.animation.EnterTransition expandVertically(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1, androidx.compose.ui.Alignment.Vertical r2, boolean r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            androidx.compose.ui.Alignment r2 = toAlignment(r2)
            androidx.compose.animation.EnterExitTransitionKt$expandVertically$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterTransition r1 = expandIn(r1, r2, r3, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition expandVertically$default(androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.ui.Alignment.Vertical r4, boolean r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 1
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r4 = r4.getBottom()
        L23:
            r8 = r7 & 4
            if (r8 == 0) goto L28
            r5 = r0
        L28:
            r7 = r7 & 8
            if (r7 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$expandVertically$1 r6 = androidx.compose.animation.EnterExitTransitionKt$expandVertically$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L30:
            androidx.compose.animation.EnterTransition r3 = expandVertically(r3, r4, r5, r6)
            return r3
    }

    public static final androidx.compose.animation.EnterTransition fadeIn(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r11, float r12) {
            androidx.compose.animation.EnterTransitionImpl r0 = new androidx.compose.animation.EnterTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.Fade r2 = new androidx.compose.animation.Fade
            r2.<init>(r12, r11)
            r8 = 62
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.EnterTransition r0 = (androidx.compose.animation.EnterTransition) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition fadeIn$default(androidx.compose.animation.core.FiniteAnimationSpec r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto Lf
            r2 = 1137180672(0x43c80000, float:400.0)
            r5 = 5
            r1 = 0
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r2, r1, r5, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
        Lf:
            r4 = r4 & 2
            if (r4 == 0) goto L14
            r3 = r0
        L14:
            androidx.compose.animation.EnterTransition r2 = fadeIn(r2, r3)
            return r2
    }

    public static final androidx.compose.animation.ExitTransition fadeOut(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r11, float r12) {
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.Fade r2 = new androidx.compose.animation.Fade
            r2.<init>(r12, r11)
            r8 = 62
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition fadeOut$default(androidx.compose.animation.core.FiniteAnimationSpec r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto Lf
            r2 = 1137180672(0x43c80000, float:400.0)
            r5 = 5
            r1 = 0
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r2, r1, r5, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
        Lf:
            r4 = r4 & 2
            if (r4 == 0) goto L14
            r3 = r0
        L14:
            androidx.compose.animation.ExitTransition r2 = fadeOut(r2, r3)
            return r2
    }

    public static final <T extends androidx.compose.animation.TransitionEffect> T get(androidx.compose.animation.EnterTransition r0, androidx.compose.animation.TransitionEffectKey<T> r1) {
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            java.util.Map r0 = r0.getEffectsMap()
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof androidx.compose.animation.TransitionEffect
            if (r1 == 0) goto L13
            androidx.compose.animation.TransitionEffect r0 = (androidx.compose.animation.TransitionEffect) r0
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    public static final <T extends androidx.compose.animation.TransitionEffect> T get(androidx.compose.animation.ExitTransition r0, androidx.compose.animation.TransitionEffectKey<T> r1) {
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            java.util.Map r0 = r0.getEffectsMap()
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof androidx.compose.animation.TransitionEffect
            if (r1 == 0) goto L13
            androidx.compose.animation.TransitionEffect r0 = (androidx.compose.animation.TransitionEffect) r0
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    /* renamed from: scaleIn-L8ZKh-E  reason: not valid java name */
    public static final androidx.compose.animation.EnterTransition m73scaleInL8ZKhE(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r11, float r12, long r13) {
            androidx.compose.animation.EnterTransitionImpl r0 = new androidx.compose.animation.EnterTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.Scale r7 = new androidx.compose.animation.Scale
            r6 = 0
            r1 = r7
            r2 = r12
            r3 = r13
            r5 = r11
            r1.<init>(r2, r3, r5, r6)
            r8 = 55
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r11 = 0
            r1 = r10
            r5 = r7
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.EnterTransition r0 = (androidx.compose.animation.EnterTransition) r0
            return r0
    }

    /* renamed from: scaleIn-L8ZKh-E$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.EnterTransition m74scaleInL8ZKhE$default(androidx.compose.animation.core.FiniteAnimationSpec r2, float r3, long r4, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto Lf
            r2 = 1137180672(0x43c80000, float:400.0)
            r7 = 5
            r1 = 0
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r2, r1, r7, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
        Lf:
            r7 = r6 & 2
            if (r7 == 0) goto L14
            r3 = r0
        L14:
            r6 = r6 & 4
            if (r6 == 0) goto L1e
            androidx.compose.ui.graphics.TransformOrigin$Companion r4 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r4 = r4.m4231getCenterSzJe1aQ()
        L1e:
            androidx.compose.animation.EnterTransition r2 = m73scaleInL8ZKhE(r2, r3, r4)
            return r2
    }

    /* renamed from: scaleOut-L8ZKh-E  reason: not valid java name */
    public static final androidx.compose.animation.ExitTransition m75scaleOutL8ZKhE(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r11, float r12, long r13) {
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.Scale r7 = new androidx.compose.animation.Scale
            r6 = 0
            r1 = r7
            r2 = r12
            r3 = r13
            r5 = r11
            r1.<init>(r2, r3, r5, r6)
            r8 = 55
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r11 = 0
            r1 = r10
            r5 = r7
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            return r0
    }

    /* renamed from: scaleOut-L8ZKh-E$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.ExitTransition m76scaleOutL8ZKhE$default(androidx.compose.animation.core.FiniteAnimationSpec r2, float r3, long r4, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto Lf
            r2 = 1137180672(0x43c80000, float:400.0)
            r7 = 5
            r1 = 0
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r2, r1, r7, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
        Lf:
            r7 = r6 & 2
            if (r7 == 0) goto L14
            r3 = r0
        L14:
            r6 = r6 & 4
            if (r6 == 0) goto L1e
            androidx.compose.ui.graphics.TransformOrigin$Companion r4 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r4 = r4.m4231getCenterSzJe1aQ()
        L1e:
            androidx.compose.animation.ExitTransition r2 = m75scaleOutL8ZKhE(r2, r3, r4)
            return r2
    }

    public static final androidx.compose.animation.ExitTransition shrinkHorizontally(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1, androidx.compose.ui.Alignment.Horizontal r2, boolean r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            androidx.compose.ui.Alignment r2 = toAlignment(r2)
            androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.ExitTransition r1 = shrinkOut(r1, r2, r3, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition shrinkHorizontally$default(androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.ui.Alignment.Horizontal r4, boolean r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 1
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getEnd()
        L23:
            r8 = r7 & 4
            if (r8 == 0) goto L28
            r5 = r0
        L28:
            r7 = r7 & 8
            if (r7 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$1 r6 = androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L30:
            androidx.compose.animation.ExitTransition r3 = shrinkHorizontally(r3, r4, r5, r6)
            return r3
    }

    public static final androidx.compose.animation.ExitTransition shrinkOut(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r11, androidx.compose.ui.Alignment r12, boolean r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r14) {
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.ChangeSize r4 = new androidx.compose.animation.ChangeSize
            r4.<init>(r12, r14, r11, r13)
            r8 = 59
            r9 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition shrinkOut$default(androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.ui.Alignment r4, boolean r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 1
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getBottomEnd()
        L23:
            r8 = r7 & 4
            if (r8 == 0) goto L28
            r5 = r0
        L28:
            r7 = r7 & 8
            if (r7 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1 r6 = androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L30:
            androidx.compose.animation.ExitTransition r3 = shrinkOut(r3, r4, r5, r6)
            return r3
    }

    public static final androidx.compose.animation.ExitTransition shrinkVertically(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1, androidx.compose.ui.Alignment.Vertical r2, boolean r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            androidx.compose.ui.Alignment r2 = toAlignment(r2)
            androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.ExitTransition r1 = shrinkOut(r1, r2, r3, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition shrinkVertically$default(androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.ui.Alignment.Vertical r4, boolean r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 1
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r3, r0, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r4 = r4.getBottom()
        L23:
            r8 = r7 & 4
            if (r8 == 0) goto L28
            r5 = r0
        L28:
            r7 = r7 & 8
            if (r7 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$1 r6 = androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L30:
            androidx.compose.animation.ExitTransition r3 = shrinkVertically(r3, r4, r5, r6)
            return r3
    }

    public static final androidx.compose.animation.EnterTransition slideIn(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntOffset> r12) {
            androidx.compose.animation.EnterTransitionImpl r0 = new androidx.compose.animation.EnterTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.Slide r3 = new androidx.compose.animation.Slide
            r3.<init>(r12, r11)
            r8 = 61
            r9 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.EnterTransition r0 = (androidx.compose.animation.EnterTransition) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition slideIn$default(androidx.compose.animation.core.FiniteAnimationSpec r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L18
            androidx.compose.ui.unit.IntOffset$Companion r2 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r2)
            androidx.compose.ui.unit.IntOffset r2 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r4 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r2, r5, r4)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
        L18:
            androidx.compose.animation.EnterTransition r2 = slideIn(r2, r3)
            return r2
    }

    public static final androidx.compose.animation.EnterTransition slideInHorizontally(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r2) {
            androidx.compose.animation.EnterExitTransitionKt$slideInHorizontally$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$slideInHorizontally$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterTransition r1 = slideIn(r1, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition slideInHorizontally$default(androidx.compose.animation.core.FiniteAnimationSpec r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L19
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntOffset r3 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r6 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 1
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r3, r2, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r5 = r5 & 2
            if (r5 == 0) goto L21
            androidx.compose.animation.EnterExitTransitionKt$slideInHorizontally$1 r4 = androidx.compose.animation.EnterExitTransitionKt$slideInHorizontally$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        L21:
            androidx.compose.animation.EnterTransition r3 = slideInHorizontally(r3, r4)
            return r3
    }

    public static final androidx.compose.animation.EnterTransition slideInVertically(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r2) {
            androidx.compose.animation.EnterExitTransitionKt$slideInVertically$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$slideInVertically$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.EnterTransition r1 = slideIn(r1, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.EnterTransition slideInVertically$default(androidx.compose.animation.core.FiniteAnimationSpec r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L19
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntOffset r3 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r6 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 1
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r3, r2, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r5 = r5 & 2
            if (r5 == 0) goto L21
            androidx.compose.animation.EnterExitTransitionKt$slideInVertically$1 r4 = androidx.compose.animation.EnterExitTransitionKt$slideInVertically$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        L21:
            androidx.compose.animation.EnterTransition r3 = slideInVertically(r3, r4)
            return r3
    }

    public static final androidx.compose.animation.ExitTransition slideOut(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntOffset> r12) {
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.Slide r3 = new androidx.compose.animation.Slide
            r3.<init>(r12, r11)
            r8 = 61
            r9 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition slideOut$default(androidx.compose.animation.core.FiniteAnimationSpec r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L18
            androidx.compose.ui.unit.IntOffset$Companion r2 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r2)
            androidx.compose.ui.unit.IntOffset r2 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r4 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r2, r5, r4)
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
        L18:
            androidx.compose.animation.ExitTransition r2 = slideOut(r2, r3)
            return r2
    }

    public static final androidx.compose.animation.ExitTransition slideOutHorizontally(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r2) {
            androidx.compose.animation.EnterExitTransitionKt$slideOutHorizontally$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$slideOutHorizontally$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.ExitTransition r1 = slideOut(r1, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition slideOutHorizontally$default(androidx.compose.animation.core.FiniteAnimationSpec r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L19
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntOffset r3 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r6 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 1
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r3, r2, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r5 = r5 & 2
            if (r5 == 0) goto L21
            androidx.compose.animation.EnterExitTransitionKt$slideOutHorizontally$1 r4 = androidx.compose.animation.EnterExitTransitionKt$slideOutHorizontally$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        L21:
            androidx.compose.animation.ExitTransition r3 = slideOutHorizontally(r3, r4)
            return r3
    }

    public static final androidx.compose.animation.ExitTransition slideOutVertically(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r2) {
            androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$2 r0 = new androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.ExitTransition r1 = slideOut(r1, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.animation.ExitTransition slideOutVertically$default(androidx.compose.animation.core.FiniteAnimationSpec r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L19
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r3)
            androidx.compose.ui.unit.IntOffset r3 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r6 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 1
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r3, r2, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        L19:
            r5 = r5 & 2
            if (r5 == 0) goto L21
            androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$1 r4 = androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        L21:
            androidx.compose.animation.ExitTransition r3 = slideOutVertically(r3, r4)
            return r3
    }

    private static final androidx.compose.ui.Alignment toAlignment(androidx.compose.ui.Alignment.Horizontal r1) {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r0.getStart()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L13
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenterStart()
            goto L2c
        L13:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r0.getEnd()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 == 0) goto L26
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenterEnd()
            goto L2c
        L26:
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
        L2c:
            return r1
    }

    private static final androidx.compose.ui.Alignment toAlignment(androidx.compose.ui.Alignment.Vertical r1) {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getTop()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L13
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopCenter()
            goto L2c
        L13:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getBottom()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 == 0) goto L26
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getBottomCenter()
            goto L2c
        L26:
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
        L2c:
            return r1
    }

    public static final androidx.compose.animation.EnterTransition trackActiveEnter(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r3, androidx.compose.animation.EnterTransition r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(trackActiveEnter)915@40149L40:EnterExitTransition.kt#xbi5r1"
            r1 = 21614502(0x149cfa6, float:3.706685E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:910)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r0 = -1583278438(0xffffffffa1a1169a, float:-1.0915767E-18)
            java.lang.String r1 = "CC(remember):EnterExitTransition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r1)
            r0 = r6 & 14
            r0 = r0 ^ 6
            r1 = 4
            if (r0 <= r1) goto L29
            boolean r0 = r5.changed(r3)
            if (r0 != 0) goto L2d
        L29:
            r6 = r6 & 6
            if (r6 != r1) goto L2f
        L2d:
            r6 = 1
            goto L30
        L2f:
            r6 = 0
        L30:
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L3e
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L47
        L3e:
            r6 = 2
            r0 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r6, r0)
            r5.updateRememberedValue(r0)
        L47:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            java.lang.Object r6 = r3.getCurrentState()
            java.lang.Object r1 = r3.getTargetState()
            if (r6 != r1) goto L72
            java.lang.Object r6 = r3.getCurrentState()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.Visible
            if (r6 != r1) goto L72
            boolean r3 = r3.isSeeking()
            if (r3 == 0) goto L68
            trackActiveEnter$lambda$6(r0, r4)
            goto L85
        L68:
            androidx.compose.animation.EnterTransition$Companion r3 = androidx.compose.animation.EnterTransition.Companion
            androidx.compose.animation.EnterTransition r3 = r3.getNone()
            trackActiveEnter$lambda$6(r0, r3)
            goto L85
        L72:
            java.lang.Object r3 = r3.getTargetState()
            androidx.compose.animation.EnterExitState r6 = androidx.compose.animation.EnterExitState.Visible
            if (r3 != r6) goto L85
            androidx.compose.animation.EnterTransition r3 = trackActiveEnter$lambda$5(r0)
            androidx.compose.animation.EnterTransition r3 = r3.plus(r4)
            trackActiveEnter$lambda$6(r0, r3)
        L85:
            androidx.compose.animation.EnterTransition r3 = trackActiveEnter$lambda$5(r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L92:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r3
    }

    private static final androidx.compose.animation.EnterTransition trackActiveEnter$lambda$5(androidx.compose.runtime.MutableState<androidx.compose.animation.EnterTransition> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.EnterTransition r0 = (androidx.compose.animation.EnterTransition) r0
            return r0
    }

    private static final void trackActiveEnter$lambda$6(androidx.compose.runtime.MutableState<androidx.compose.animation.EnterTransition> r0, androidx.compose.animation.EnterTransition r1) {
            r0.setValue(r1)
            return
    }

    public static final androidx.compose.animation.ExitTransition trackActiveExit(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r3, androidx.compose.animation.ExitTransition r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(trackActiveExit)935@41130L39:EnterExitTransition.kt#xbi5r1"
            r1 = -1363864804(0xffffffffaeb5131c, float:-8.2343216E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:930)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r0 = 1483140299(0x5866eccb, float:1.0156188E15)
            java.lang.String r1 = "CC(remember):EnterExitTransition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r1)
            r0 = r6 & 14
            r0 = r0 ^ 6
            r1 = 4
            if (r0 <= r1) goto L29
            boolean r0 = r5.changed(r3)
            if (r0 != 0) goto L2d
        L29:
            r6 = r6 & 6
            if (r6 != r1) goto L2f
        L2d:
            r6 = 1
            goto L30
        L2f:
            r6 = 0
        L30:
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L3e
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L47
        L3e:
            r6 = 2
            r0 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r6, r0)
            r5.updateRememberedValue(r0)
        L47:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            java.lang.Object r6 = r3.getCurrentState()
            java.lang.Object r1 = r3.getTargetState()
            if (r6 != r1) goto L72
            java.lang.Object r6 = r3.getCurrentState()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.Visible
            if (r6 != r1) goto L72
            boolean r3 = r3.isSeeking()
            if (r3 == 0) goto L68
            trackActiveExit$lambda$9(r0, r4)
            goto L85
        L68:
            androidx.compose.animation.ExitTransition$Companion r3 = androidx.compose.animation.ExitTransition.Companion
            androidx.compose.animation.ExitTransition r3 = r3.getNone()
            trackActiveExit$lambda$9(r0, r3)
            goto L85
        L72:
            java.lang.Object r3 = r3.getTargetState()
            androidx.compose.animation.EnterExitState r6 = androidx.compose.animation.EnterExitState.Visible
            if (r3 == r6) goto L85
            androidx.compose.animation.ExitTransition r3 = trackActiveExit$lambda$8(r0)
            androidx.compose.animation.ExitTransition r3 = r3.plus(r4)
            trackActiveExit$lambda$9(r0, r3)
        L85:
            androidx.compose.animation.ExitTransition r3 = trackActiveExit$lambda$8(r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L92:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r3
    }

    private static final androidx.compose.animation.ExitTransition trackActiveExit$lambda$8(androidx.compose.runtime.MutableState<androidx.compose.animation.ExitTransition> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            return r0
    }

    private static final void trackActiveExit$lambda$9(androidx.compose.runtime.MutableState<androidx.compose.animation.ExitTransition> r0, androidx.compose.animation.ExitTransition r1) {
            r0.setValue(r1)
            return
    }

    public static final androidx.compose.animation.EnterTransition withEffect(androidx.compose.animation.EnterTransition r10, androidx.compose.animation.TransitionEffect r11) {
            androidx.compose.animation.EnterTransitionImpl r10 = new androidx.compose.animation.EnterTransitionImpl
            androidx.compose.animation.TransitionData r9 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.TransitionEffectKey r0 = r11.getKey$animation_release()
            kotlin.Pair r11 = kotlin.TuplesKt.to(r0, r11)
            java.util.Map r6 = kotlin.collections.MapsKt.mapOf(r11)
            r7 = 31
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.<init>(r9)
            androidx.compose.animation.EnterTransition r10 = (androidx.compose.animation.EnterTransition) r10
            return r10
    }

    public static final androidx.compose.animation.ExitTransition withEffect(androidx.compose.animation.ExitTransition r10, androidx.compose.animation.TransitionEffect r11) {
            androidx.compose.animation.ExitTransitionImpl r10 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r9 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.TransitionEffectKey r0 = r11.getKey$animation_release()
            kotlin.Pair r11 = kotlin.TuplesKt.to(r0, r11)
            java.util.Map r6 = kotlin.collections.MapsKt.mapOf(r11)
            r7 = 31
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.<init>(r9)
            androidx.compose.animation.ExitTransition r10 = (androidx.compose.animation.ExitTransition) r10
            return r10
    }
}
