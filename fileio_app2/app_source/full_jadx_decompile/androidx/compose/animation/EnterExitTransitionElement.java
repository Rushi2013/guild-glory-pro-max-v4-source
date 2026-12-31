package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J!\u00101\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J!\u00102\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J!\u00103\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u00107\u001a\u00020\u0015HÆ\u0003J\u00ad\u0001\u00108\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\b\u00109\u001a\u00020\u0002H\u0016J\u0013\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0002H\u0016J\f\u0010D\u001a\u00020B*\u00020EH\u0016R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010#\"\u0004\b$\u0010%R2\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R2\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R2\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006F"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/EnterExitTransitionModifierNode;", "transition", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "sizeAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "offsetAnimation", "Landroidx/compose/ui/unit/IntOffset;", "slideAnimation", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "isEnabled", "Lkotlin/Function0;", "", "graphicsLayerBlock", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "getEnter", "()Landroidx/compose/animation/EnterTransition;", "setEnter", "(Landroidx/compose/animation/EnterTransition;)V", "getExit", "()Landroidx/compose/animation/ExitTransition;", "setExit", "(Landroidx/compose/animation/ExitTransition;)V", "getGraphicsLayerBlock", "()Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "setGraphicsLayerBlock", "(Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "()Lkotlin/jvm/functions/Function0;", "setEnabled", "(Lkotlin/jvm/functions/Function0;)V", "getOffsetAnimation", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "setOffsetAnimation", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;)V", "getSizeAnimation", "setSizeAnimation", "getSlideAnimation", "setSlideAnimation", "getTransition", "()Landroidx/compose/animation/core/Transition;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EnterExitTransitionElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.animation.EnterExitTransitionModifierNode> {
    private androidx.compose.animation.EnterTransition enter;
    private androidx.compose.animation.ExitTransition exit;
    private androidx.compose.animation.GraphicsLayerBlockForEnterExit graphicsLayerBlock;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> offsetAnimation;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> sizeAnimation;
    private androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> slideAnimation;
    private final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> transition;

    public EnterExitTransitionElement(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r2, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r4, androidx.compose.animation.EnterTransition r5, androidx.compose.animation.ExitTransition r6, kotlin.jvm.functions.Function0<java.lang.Boolean> r7, androidx.compose.animation.GraphicsLayerBlockForEnterExit r8) {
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
            return
    }

    public static /* synthetic */ androidx.compose.animation.EnterExitTransitionElement copy$default(androidx.compose.animation.EnterExitTransitionElement r9, androidx.compose.animation.core.Transition r10, androidx.compose.animation.core.Transition.DeferredAnimation r11, androidx.compose.animation.core.Transition.DeferredAnimation r12, androidx.compose.animation.core.Transition.DeferredAnimation r13, androidx.compose.animation.EnterTransition r14, androidx.compose.animation.ExitTransition r15, kotlin.jvm.functions.Function0 r16, androidx.compose.animation.GraphicsLayerBlockForEnterExit r17, int r18, java.lang.Object r19) {
            r0 = r9
            r1 = r18
            r2 = r1 & 1
            if (r2 == 0) goto La
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r2 = r0.transition
            goto Lb
        La:
            r2 = r10
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r3 = r0.sizeAnimation
            goto L13
        L12:
            r3 = r11
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r4 = r0.offsetAnimation
            goto L1b
        L1a:
            r4 = r12
        L1b:
            r5 = r1 & 8
            if (r5 == 0) goto L22
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r5 = r0.slideAnimation
            goto L23
        L22:
            r5 = r13
        L23:
            r6 = r1 & 16
            if (r6 == 0) goto L2a
            androidx.compose.animation.EnterTransition r6 = r0.enter
            goto L2b
        L2a:
            r6 = r14
        L2b:
            r7 = r1 & 32
            if (r7 == 0) goto L32
            androidx.compose.animation.ExitTransition r7 = r0.exit
            goto L33
        L32:
            r7 = r15
        L33:
            r8 = r1 & 64
            if (r8 == 0) goto L3a
            kotlin.jvm.functions.Function0<java.lang.Boolean> r8 = r0.isEnabled
            goto L3c
        L3a:
            r8 = r16
        L3c:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L43
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r1 = r0.graphicsLayerBlock
            goto L45
        L43:
            r1 = r17
        L45:
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r14 = r6
            r15 = r7
            r16 = r8
            r17 = r1
            androidx.compose.animation.EnterExitTransitionElement r0 = r9.copy(r10, r11, r12, r13, r14, r15, r16, r17)
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> component1() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r1.transition
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> component2() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r1.sizeAnimation
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> component3() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.offsetAnimation
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> component4() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.slideAnimation
            return r0
    }

    public final androidx.compose.animation.EnterTransition component5() {
            r1 = this;
            androidx.compose.animation.EnterTransition r0 = r1.enter
            return r0
    }

    public final androidx.compose.animation.ExitTransition component6() {
            r1 = this;
            androidx.compose.animation.ExitTransition r0 = r1.exit
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> component7() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            return r0
    }

    public final androidx.compose.animation.GraphicsLayerBlockForEnterExit component8() {
            r1 = this;
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r0 = r1.graphicsLayerBlock
            return r0
    }

    public final androidx.compose.animation.EnterExitTransitionElement copy(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r11, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r12, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r13, androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r14, androidx.compose.animation.EnterTransition r15, androidx.compose.animation.ExitTransition r16, kotlin.jvm.functions.Function0<java.lang.Boolean> r17, androidx.compose.animation.GraphicsLayerBlockForEnterExit r18) {
            r10 = this;
            androidx.compose.animation.EnterExitTransitionElement r9 = new androidx.compose.animation.EnterExitTransitionElement
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.animation.EnterExitTransitionModifierNode create() {
            r10 = this;
            androidx.compose.animation.EnterExitTransitionModifierNode r9 = new androidx.compose.animation.EnterExitTransitionModifierNode
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1 = r10.transition
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r2 = r10.sizeAnimation
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3 = r10.offsetAnimation
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r4 = r10.slideAnimation
            androidx.compose.animation.EnterTransition r5 = r10.enter
            androidx.compose.animation.ExitTransition r6 = r10.exit
            kotlin.jvm.functions.Function0<java.lang.Boolean> r7 = r10.isEnabled
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r8 = r10.graphicsLayerBlock
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.animation.EnterExitTransitionModifierNode create() {
            r1 = this;
            androidx.compose.animation.EnterExitTransitionModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.EnterExitTransitionElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.EnterExitTransitionElement r5 = (androidx.compose.animation.EnterExitTransitionElement) r5
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1 = r4.transition
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r3 = r5.transition
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1 = r4.sizeAnimation
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r3 = r5.sizeAnimation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1 = r4.offsetAnimation
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3 = r5.offsetAnimation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1 = r4.slideAnimation
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r3 = r5.slideAnimation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            androidx.compose.animation.EnterTransition r1 = r4.enter
            androidx.compose.animation.EnterTransition r3 = r5.enter
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            androidx.compose.animation.ExitTransition r1 = r4.exit
            androidx.compose.animation.ExitTransition r3 = r5.exit
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r4.isEnabled
            kotlin.jvm.functions.Function0<java.lang.Boolean> r3 = r5.isEnabled
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r1 = r4.graphicsLayerBlock
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r5 = r5.graphicsLayerBlock
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L64
            return r2
        L64:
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

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>.DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> getSlideAnimation() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.slideAnimation
            return r0
    }

    public final androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> getTransition() {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r1.transition
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r3.transition
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1 = r3.sizeAnimation
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1 = r3.offsetAnimation
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1 = r3.slideAnimation
            if (r1 != 0) goto L28
            goto L2c
        L28:
            int r2 = r1.hashCode()
        L2c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.animation.EnterTransition r1 = r3.enter
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.ExitTransition r1 = r3.exit
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r3.isEnabled
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r1 = r3.graphicsLayerBlock
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "enterExitTransition"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "transition"
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r2 = r3.transition
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "sizeAnimation"
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r2 = r3.sizeAnimation
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "offsetAnimation"
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r2 = r3.offsetAnimation
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "slideAnimation"
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r2 = r3.slideAnimation
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "enter"
            androidx.compose.animation.EnterTransition r2 = r3.enter
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "exit"
            androidx.compose.animation.ExitTransition r2 = r3.exit
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "graphicsLayerBlock"
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r1 = r3.graphicsLayerBlock
            r4.set(r0, r1)
            return
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            return r0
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

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EnterExitTransitionElement(transition="
            r0.<init>(r1)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r1 = r2.transition
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", sizeAnimation="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1 = r2.sizeAnimation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", offsetAnimation="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1 = r2.offsetAnimation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", slideAnimation="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r1 = r2.slideAnimation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", enter="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.EnterTransition r1 = r2.enter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", exit="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.ExitTransition r1 = r2.exit
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isEnabled="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.isEnabled
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", graphicsLayerBlock="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r1 = r2.graphicsLayerBlock
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.animation.EnterExitTransitionModifierNode r2) {
            r1 = this;
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r0 = r1.transition
            r2.setTransition(r0)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r1.sizeAnimation
            r2.setSizeAnimation(r0)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.offsetAnimation
            r2.setOffsetAnimation(r0)
            androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState>$DeferredAnimation<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r1.slideAnimation
            r2.setSlideAnimation(r0)
            androidx.compose.animation.EnterTransition r0 = r1.enter
            r2.setEnter(r0)
            androidx.compose.animation.ExitTransition r0 = r1.exit
            r2.setExit(r0)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            r2.setEnabled(r0)
            androidx.compose.animation.GraphicsLayerBlockForEnterExit r0 = r1.graphicsLayerBlock
            r2.setGraphicsLayerBlock(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.animation.EnterExitTransitionModifierNode r1) {
            r0 = this;
            androidx.compose.animation.EnterExitTransitionModifierNode r1 = (androidx.compose.animation.EnterExitTransitionModifierNode) r1
            r0.update2(r1)
            return
    }
}
