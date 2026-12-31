package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\b\u0010J\u001a\u00020KH\u0016J \u0010L\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ \u0010Q\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\bR\u0010PJ \u0010S\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\bT\u0010PJ&\u0010U\u001a\u00020V*\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020.H\u0016ø\u0001\u0000¢\u0006\u0004\b[\u0010\\R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010*\"\u0004\b+\u0010,R&\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020.@BX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\"\u0004\b0\u00101R\u000e\u00103\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\u00020\u0007X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00102R2\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R2\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00106\"\u0004\b:\u00108R.\u0010;\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040=\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070>0<¢\u0006\u0002\b?¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR2\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00106\"\u0004\bC\u00108R.\u0010D\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040=\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0>0<¢\u0006\u0002\b?¢\u0006\b\n\u0000\u001a\u0004\bE\u0010AR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006]"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "transition", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "sizeAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "offsetAnimation", "Landroidx/compose/ui/unit/IntOffset;", "slideAnimation", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "isEnabled", "Lkotlin/Function0;", "", "graphicsLayerBlock", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "alignment", "Landroidx/compose/ui/Alignment;", "getAlignment", "()Landroidx/compose/ui/Alignment;", "currentAlignment", "getCurrentAlignment", "setCurrentAlignment", "(Landroidx/compose/ui/Alignment;)V", "getEnter", "()Landroidx/compose/animation/EnterTransition;", "setEnter", "(Landroidx/compose/animation/EnterTransition;)V", "getExit", "()Landroidx/compose/animation/ExitTransition;", "setExit", "(Landroidx/compose/animation/ExitTransition;)V", "getGraphicsLayerBlock", "()Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "setGraphicsLayerBlock", "(Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "()Lkotlin/jvm/functions/Function0;", "setEnabled", "(Lkotlin/jvm/functions/Function0;)V", "value", "Landroidx/compose/ui/unit/Constraints;", "lookaheadConstraints", "setLookaheadConstraints-BRTryo0", "(J)V", "J", "lookaheadConstraintsAvailable", "lookaheadSize", "getOffsetAnimation", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "setOffsetAnimation", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;)V", "getSizeAnimation", "setSizeAnimation", "sizeTransitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "getSizeTransitionSpec", "()Lkotlin/jvm/functions/Function1;", "getSlideAnimation", "setSlideAnimation", "slideSpec", "getSlideSpec", "getTransition", "()Landroidx/compose/animation/core/Transition;", "setTransition", "(Landroidx/compose/animation/core/Transition;)V", "onAttach", "", "sizeByState", "targetState", "fullSize", "sizeByState-Uzc_VyU", "(Landroidx/compose/animation/EnterExitState;J)J", "slideTargetValueByState", "slideTargetValueByState-oFUgxo0", "targetOffsetByState", "targetOffsetByState-oFUgxo0", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EnterExitTransitionModifierNode extends androidx.compose.animation.LayoutModifierNodeWithPassThroughIntrinsics {
    private androidx.compose.ui.Alignment currentAlignment;
    private androidx.compose.animation.EnterTransition enter;
    private androidx.compose.animation.ExitTransition exit;
    private androidx.compose.animation.GraphicsLayerBlockForEnterExit graphicsLayerBlock;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled;
    private long lookaheadConstraints;
    private boolean lookaheadConstraintsAvailable;
    private long lookaheadSize;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> offsetAnimation;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> sizeAnimation;
    private final kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize>> sizeTransitionSpec;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> slideAnimation;
    private final kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset>> slideSpec;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> transition;

    /* compiled from: EnterExitTransition.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.animation.EnterExitState[] r0 = androidx.compose.animation.EnterExitState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.Visible     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PreEnter     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PostExit     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.animation.EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public EnterExitTransitionModifierNode(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r2, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r4, androidx.compose.animation.EnterTransition r5, androidx.compose.animation.ExitTransition r6, kotlin.jvm.functions.Function0<java.lang.Boolean> r7, androidx.compose.animation.GraphicsLayerBlockForEnterExit r8) {
            r0 = this;
            r0.<init>()
            r0.transition = r1
            r0.sizeAnimation = r2
            r0.offsetAnimation = r3
            r0.slideAnimation = r4
            r0.enter = r5
            r0.exit = r6
            r0.isEnabled = r7
            r0.graphicsLayerBlock = r8
            long r1 = androidx.compose.animation.AnimationModifierKt.getInvalidSize()
            r0.lookaheadSize = r1
            r7 = 15
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            long r1 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r3, r4, r5, r6, r7, r8)
            r0.lookaheadConstraints = r1
            androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1 r1 = new androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.sizeTransitionSpec = r1
            androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1 r1 = new androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.slideSpec = r1
            return
    }

    /* renamed from: setLookaheadConstraints-BRTryo0  reason: not valid java name */
    private final void m90setLookaheadConstraintsBRTryo0(long r2) {
            r1 = this;
            r0 = 1
            r1.lookaheadConstraintsAvailable = r0
            r1.lookaheadConstraints = r2
            return
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r3 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r3.transition
            androidx.compose.animation.core.Transition$Segment r0 = r0.getSegment()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PreEnter
            androidx.compose.animation.EnterExitState r2 = androidx.compose.animation.EnterExitState.Visible
            boolean r0 = r0.isTransitioningTo(r1, r2)
            r1 = 0
            if (r0 == 0) goto L34
            androidx.compose.animation.EnterTransition r0 = r3.enter
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            androidx.compose.animation.ChangeSize r0 = r0.getChangeSize()
            if (r0 == 0) goto L23
            androidx.compose.ui.Alignment r0 = r0.getAlignment()
            if (r0 != 0) goto L47
        L23:
            androidx.compose.animation.ExitTransition r0 = r3.exit
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            androidx.compose.animation.ChangeSize r0 = r0.getChangeSize()
            if (r0 == 0) goto L59
            androidx.compose.ui.Alignment r1 = r0.getAlignment()
            goto L59
        L34:
            androidx.compose.animation.ExitTransition r0 = r3.exit
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            androidx.compose.animation.ChangeSize r0 = r0.getChangeSize()
            if (r0 == 0) goto L49
            androidx.compose.ui.Alignment r0 = r0.getAlignment()
            if (r0 != 0) goto L47
            goto L49
        L47:
            r1 = r0
            goto L59
        L49:
            androidx.compose.animation.EnterTransition r0 = r3.enter
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            androidx.compose.animation.ChangeSize r0 = r0.getChangeSize()
            if (r0 == 0) goto L59
            androidx.compose.ui.Alignment r1 = r0.getAlignment()
        L59:
            return r1
    }

    public final androidx.compose.ui.Alignment getCurrentAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.currentAlignment
            return r0
    }

    public final androidx.compose.animation.EnterTransition getEnter() {
            r1 = this;
            androidx.compose.animation.EnterTransition r0 = r1.enter
            return r0
    }

    public final androidx.compose.animation.ExitTransition getExit() {
            r1 = this;
            androidx.compose.animation.ExitTransition r0 = r1.exit
            return r0
    }

    public final androidx.compose.animation.GraphicsLayerBlockForEnterExit getGraphicsLayerBlock() {
            r1 = this;
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r0 = r1.graphicsLayerBlock
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> getOffsetAnimation() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.offsetAnimation
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> getSizeAnimation() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r1.sizeAnimation
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize>> getSizeTransitionSpec() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition$Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize>> r0 = r1.sizeTransitionSpec
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> getSlideAnimation() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.slideAnimation
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition.Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset>> getSlideSpec() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition$Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset>> r0 = r1.slideSpec
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> getTransition() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r1.transition
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s  reason: not valid java name */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r21, androidx.compose.ui.layout.Measurable r22, long r23) {
            r20 = this;
            r0 = r20
            r1 = r23
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r3 = r0.transition
            java.lang.Object r3 = r3.getCurrentState()
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r4 = r0.transition
            java.lang.Object r4 = r4.getTargetState()
            r5 = 0
            if (r3 != r4) goto L16
            r0.currentAlignment = r5
            goto L28
        L16:
            androidx.compose.ui.Alignment r3 = r0.currentAlignment
            if (r3 != 0) goto L28
            androidx.compose.ui.Alignment r3 = r20.getAlignment()
            if (r3 != 0) goto L26
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getTopStart()
        L26:
            r0.currentAlignment = r3
        L28:
            boolean r3 = r21.isLookingAhead()
            if (r3 == 0) goto L5d
            androidx.compose.ui.layout.Placeable r3 = r22.mo5175measureBRTryo0(r23)
            int r4 = r3.getWidth()
            int r5 = r3.getHeight()
            long r4 = androidx.compose.ui.unit.IntSizeKt.IntSize(r4, r5)
            r0.lookaheadSize = r4
            r0.m90setLookaheadConstraintsBRTryo0(r1)
            int r7 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r8 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$1 r1 = new androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
            r1.<init>(r3)
            r10 = r1
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = 4
            r12 = 0
            r9 = 0
            r6 = r21
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r6, r7, r8, r9, r10, r11, r12)
            return r1
        L5d:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r3 = r0.isEnabled
            java.lang.Object r3 = r3.invoke()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L130
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r3 = r0.graphicsLayerBlock
            kotlin.jvm.functions.Function1 r12 = r3.init()
            androidx.compose.ui.layout.Placeable r7 = r22.mo5175measureBRTryo0(r23)
            int r3 = r7.getWidth()
            int r4 = r7.getHeight()
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r4)
            long r8 = r0.lookaheadSize
            boolean r6 = androidx.compose.animation.AnimationModifierKt.m68isValidozmzZPI(r8)
            if (r6 == 0) goto L8d
            long r8 = r0.lookaheadSize
            r14 = r8
            goto L8e
        L8d:
            r14 = r3
        L8e:
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r6 = r0.sizeAnimation
            if (r6 == 0) goto L9f
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition$Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize>> r5 = r0.sizeTransitionSpec
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1 r8 = new androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
            r8.<init>(r0, r14)
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.State r5 = r6.animate(r5, r8)
        L9f:
            if (r5 == 0) goto Lab
            java.lang.Object r3 = r5.getValue()
            androidx.compose.ui.unit.IntSize r3 = (androidx.compose.ui.unit.IntSize) r3
            long r3 = r3.m6473unboximpl()
        Lab:
            long r1 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r1, r3)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3 = r0.offsetAnimation
            if (r3 == 0) goto Lcf
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$1 r4 = androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2 r5 = new androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
            r5.<init>(r0, r14)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.State r3 = r3.animate(r4, r5)
            if (r3 == 0) goto Lcf
            java.lang.Object r3 = r3.getValue()
            androidx.compose.ui.unit.IntOffset r3 = (androidx.compose.ui.unit.IntOffset) r3
            long r3 = r3.m6436unboximpl()
            goto Ld5
        Lcf:
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r3 = r3.m6437getZeronOccac()
        Ld5:
            r10 = r3
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3 = r0.slideAnimation
            if (r3 == 0) goto Lf4
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.Transition$Segment<androidx.compose.animation.EnterExitState>, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset>> r4 = r0.slideSpec
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1 r5 = new androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
            r5.<init>(r0, r14)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.State r3 = r3.animate(r4, r5)
            if (r3 == 0) goto Lf4
            java.lang.Object r3 = r3.getValue()
            androidx.compose.ui.unit.IntOffset r3 = (androidx.compose.ui.unit.IntOffset) r3
            long r3 = r3.m6436unboximpl()
            goto Lfa
        Lf4:
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r3 = r3.m6437getZeronOccac()
        Lfa:
            androidx.compose.ui.Alignment r13 = r0.currentAlignment
            if (r13 == 0) goto L107
            androidx.compose.ui.unit.LayoutDirection r18 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r16 = r1
            long r5 = r13.mo3445alignKFBX0sM(r14, r16, r18)
            goto L10d
        L107:
            androidx.compose.ui.unit.IntOffset$Companion r5 = androidx.compose.ui.unit.IntOffset.Companion
            long r5 = r5.m6437getZeronOccac()
        L10d:
            long r8 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r3)
            int r14 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            int r15 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$2 r1 = new androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            r6 = r1
            r6.<init>(r7, r8, r10, r12)
            r17 = r1
            kotlin.jvm.functions.Function1 r17 = (kotlin.jvm.functions.Function1) r17
            r18 = 4
            r19 = 0
            r16 = 0
            r13 = r21
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r13, r14, r15, r16, r17, r18, r19)
            return r1
        L130:
            androidx.compose.ui.layout.Placeable r1 = r22.mo5175measureBRTryo0(r23)
            int r3 = r1.getWidth()
            int r4 = r1.getHeight()
            androidx.compose.animation.EnterExitTransitionModifierNode$measure$3$1 r2 = new androidx.compose.animation.EnterExitTransitionModifierNode$measure$3$1
            r2.<init>(r1)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r5 = 0
            r2 = r21
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            super.onAttach()
            r0 = 0
            r2.lookaheadConstraintsAvailable = r0
            long r0 = androidx.compose.animation.AnimationModifierKt.getInvalidSize()
            r2.lookaheadSize = r0
            return
    }

    public final void setCurrentAlignment(androidx.compose.ui.Alignment r1) {
            r0 = this;
            r0.currentAlignment = r1
            return
    }

    public final void setEnabled(kotlin.jvm.functions.Function0<java.lang.Boolean> r1) {
            r0 = this;
            r0.isEnabled = r1
            return
    }

    public final void setEnter(androidx.compose.animation.EnterTransition r1) {
            r0 = this;
            r0.enter = r1
            return
    }

    public final void setExit(androidx.compose.animation.ExitTransition r1) {
            r0 = this;
            r0.exit = r1
            return
    }

    public final void setGraphicsLayerBlock(androidx.compose.animation.GraphicsLayerBlockForEnterExit r1) {
            r0 = this;
            r0.graphicsLayerBlock = r1
            return
    }

    public final void setOffsetAnimation(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1) {
            r0 = this;
            r0.offsetAnimation = r1
            return
    }

    public final void setSizeAnimation(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1) {
            r0 = this;
            r0.sizeAnimation = r1
            return
    }

    public final void setSlideAnimation(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1) {
            r0 = this;
            r0.slideAnimation = r1
            return
    }

    public final void setTransition(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1) {
            r0 = this;
            r0.transition = r1
            return
    }

    /* renamed from: sizeByState-Uzc_VyU  reason: not valid java name */
    public final long m92sizeByStateUzc_VyU(androidx.compose.animation.EnterExitState r2, long r3) {
            r1 = this;
            int[] r0 = androidx.compose.animation.EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L58
            r0 = 2
            if (r2 == r0) goto L38
            r0 = 3
            if (r2 != r0) goto L32
            androidx.compose.animation.ExitTransition r2 = r1.exit
            androidx.compose.animation.TransitionData r2 = r2.getData$animation_release()
            androidx.compose.animation.ChangeSize r2 = r2.getChangeSize()
            if (r2 == 0) goto L58
            kotlin.jvm.functions.Function1 r2 = r2.getSize()
            if (r2 == 0) goto L58
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r3)
            java.lang.Object r2 = r2.invoke(r3)
            androidx.compose.ui.unit.IntSize r2 = (androidx.compose.ui.unit.IntSize) r2
            long r3 = r2.m6473unboximpl()
            goto L58
        L32:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L38:
            androidx.compose.animation.EnterTransition r2 = r1.enter
            androidx.compose.animation.TransitionData r2 = r2.getData$animation_release()
            androidx.compose.animation.ChangeSize r2 = r2.getChangeSize()
            if (r2 == 0) goto L58
            kotlin.jvm.functions.Function1 r2 = r2.getSize()
            if (r2 == 0) goto L58
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r3)
            java.lang.Object r2 = r2.invoke(r3)
            androidx.compose.ui.unit.IntSize r2 = (androidx.compose.ui.unit.IntSize) r2
            long r3 = r2.m6473unboximpl()
        L58:
            return r3
    }

    /* renamed from: slideTargetValueByState-oFUgxo0  reason: not valid java name */
    public final long m93slideTargetValueByStateoFUgxo0(androidx.compose.animation.EnterExitState r4, long r5) {
            r3 = this;
            androidx.compose.animation.EnterTransition r0 = r3.enter
            androidx.compose.animation.TransitionData r0 = r0.getData$animation_release()
            androidx.compose.animation.Slide r0 = r0.getSlide()
            if (r0 == 0) goto L21
            kotlin.jvm.functions.Function1 r0 = r0.getSlideOffset()
            if (r0 == 0) goto L21
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m6461boximpl(r5)
            java.lang.Object r0 = r0.invoke(r1)
            androidx.compose.ui.unit.IntOffset r0 = (androidx.compose.ui.unit.IntOffset) r0
            long r0 = r0.m6436unboximpl()
            goto L27
        L21:
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
        L27:
            androidx.compose.animation.ExitTransition r2 = r3.exit
            androidx.compose.animation.TransitionData r2 = r2.getData$animation_release()
            androidx.compose.animation.Slide r2 = r2.getSlide()
            if (r2 == 0) goto L48
            kotlin.jvm.functions.Function1 r2 = r2.getSlideOffset()
            if (r2 == 0) goto L48
            androidx.compose.ui.unit.IntSize r5 = androidx.compose.ui.unit.IntSize.m6461boximpl(r5)
            java.lang.Object r5 = r2.invoke(r5)
            androidx.compose.ui.unit.IntOffset r5 = (androidx.compose.ui.unit.IntOffset) r5
            long r5 = r5.m6436unboximpl()
            goto L4e
        L48:
            androidx.compose.ui.unit.IntOffset$Companion r5 = androidx.compose.ui.unit.IntOffset.Companion
            long r5 = r5.m6437getZeronOccac()
        L4e:
            int[] r2 = androidx.compose.animation.EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r2[r4]
            r2 = 1
            if (r4 == r2) goto L67
            r2 = 2
            if (r4 == r2) goto L6d
            r0 = 3
            if (r4 != r0) goto L61
            r0 = r5
            goto L6d
        L61:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L67:
            androidx.compose.ui.unit.IntOffset$Companion r4 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r4.m6437getZeronOccac()
        L6d:
            return r0
    }

    /* renamed from: targetOffsetByState-oFUgxo0  reason: not valid java name */
    public final long m94targetOffsetByStateoFUgxo0(androidx.compose.animation.EnterExitState r11, long r12) {
            r10 = this;
            androidx.compose.ui.Alignment r0 = r10.currentAlignment
            if (r0 != 0) goto Lc
            androidx.compose.ui.unit.IntOffset$Companion r11 = androidx.compose.ui.unit.IntOffset.Companion
            long r11 = r11.m6437getZeronOccac()
            goto L95
        Lc:
            androidx.compose.ui.Alignment r0 = r10.getAlignment()
            if (r0 != 0) goto L1a
            androidx.compose.ui.unit.IntOffset$Companion r11 = androidx.compose.ui.unit.IntOffset.Companion
            long r11 = r11.m6437getZeronOccac()
            goto L95
        L1a:
            androidx.compose.ui.Alignment r0 = r10.currentAlignment
            androidx.compose.ui.Alignment r1 = r10.getAlignment()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L2d
            androidx.compose.ui.unit.IntOffset$Companion r11 = androidx.compose.ui.unit.IntOffset.Companion
            long r11 = r11.m6437getZeronOccac()
            goto L95
        L2d:
            int[] r0 = androidx.compose.animation.EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r11 = r0[r11]
            r0 = 1
            if (r11 == r0) goto L8f
            r0 = 2
            if (r11 == r0) goto L88
            r0 = 3
            if (r11 != r0) goto L82
            androidx.compose.animation.ExitTransition r11 = r10.exit
            androidx.compose.animation.TransitionData r11 = r11.getData$animation_release()
            androidx.compose.animation.ChangeSize r11 = r11.getChangeSize()
            if (r11 == 0) goto L7b
            kotlin.jvm.functions.Function1 r11 = r11.getSize()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r12)
            java.lang.Object r11 = r11.invoke(r0)
            androidx.compose.ui.unit.IntSize r11 = (androidx.compose.ui.unit.IntSize) r11
            long r6 = r11.m6473unboximpl()
            androidx.compose.ui.Alignment r0 = r10.getAlignment()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r1 = r12
            r3 = r6
            long r8 = r0.mo3445alignKFBX0sM(r1, r3, r5)
            androidx.compose.ui.Alignment r0 = r10.currentAlignment
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            long r11 = r0.mo3445alignKFBX0sM(r1, r3, r5)
            long r11 = androidx.compose.ui.unit.IntOffset.m6430minusqkQi6aY(r8, r11)
            goto L95
        L7b:
            androidx.compose.ui.unit.IntOffset$Companion r11 = androidx.compose.ui.unit.IntOffset.Companion
            long r11 = r11.m6437getZeronOccac()
            goto L95
        L82:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L88:
            androidx.compose.ui.unit.IntOffset$Companion r11 = androidx.compose.ui.unit.IntOffset.Companion
            long r11 = r11.m6437getZeronOccac()
            goto L95
        L8f:
            androidx.compose.ui.unit.IntOffset$Companion r11 = androidx.compose.ui.unit.IntOffset.Companion
            long r11 = r11.m6437getZeronOccac()
        L95:
            return r11
    }
}
