package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BM\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000205H\u0002JM\u00109\u001a\u0002052=\u0010:\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110<¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(=\u0012\u0004\u0012\u0002050;\u0012\n\u0012\b\u0012\u0004\u0012\u0002050(\u0012\u0006\u0012\u0004\u0018\u00010)0 H\u0096@¢\u0006\u0002\u0010>J\b\u0010?\u001a\u000205H\u0016J\u001a\u0010@\u001a\u0002052\u0006\u0010A\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u001a\u0010D\u001a\u0002052\u0006\u0010E\u001a\u00020FH\u0016ø\u0001\u0000¢\u0006\u0004\bG\u0010CJ\u001a\u0010H\u001a\u00020\u00102\u0006\u0010I\u001a\u00020JH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\b\u0010M\u001a\u000205H\u0016J*\u0010N\u001a\u0002052\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u001a\u0010W\u001a\u00020\u00102\u0006\u0010I\u001a\u00020JH\u0016ø\u0001\u0000¢\u0006\u0004\bX\u0010LJ\"\u0010Y\u001a\u0002052\u0006\u0010I\u001a\u00020P2\u0006\u0010Z\u001a\u00020TH\u0002ø\u0001\u0000¢\u0006\u0004\b[\u0010\\J\b\u0010]\u001a\u000205H\u0002J\b\u0010^\u001a\u00020\u0010H\u0016JN\u0010_\u001a\u0002052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\b\u0010`\u001a\u000205H\u0002J\f\u0010a\u001a\u000205*\u00020bH\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u001f\u001a4\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u0010\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010&\u001a \b\u0001\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0(\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010 X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u00020\u0010X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "state", "Landroidx/compose/foundation/gestures/ScrollableState;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "contentInViewNode", "Landroidx/compose/foundation/gestures/ContentInViewNode;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "nestedScrollConnection", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "nestedScrollDispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "scrollByAction", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "scrollByOffsetAction", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "scrollConfig", "Landroidx/compose/foundation/gestures/ScrollConfig;", "scrollableContainerNode", "Landroidx/compose/foundation/gestures/ScrollableContainerNode;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "applyFocusProperties", "", "focusProperties", "Landroidx/compose/ui/focus/FocusProperties;", "clearScrollSemanticsActions", "drag", "forEachDelta", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "dragDelta", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAttach", "onDragStarted", "startedPosition", "onDragStarted-k-4lQ0M", "(J)V", "onDragStopped", "velocity", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "onKeyEvent", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "onKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "onObservedReadsChanged", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onPreKeyEvent", "onPreKeyEvent-ZmokQxo", "processMouseWheelEvent", "size", "processMouseWheelEvent-O0kMr_c", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)V", "setScrollSemanticsActions", "startDragImmediately", "update", "updateDefaultFlingBehavior", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollableNode extends androidx.compose.foundation.gestures.DragGestureNode implements androidx.compose.ui.node.ObserverModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.focus.FocusPropertiesModifierNode, androidx.compose.ui.input.key.KeyInputModifierNode, androidx.compose.ui.node.SemanticsModifierNode {
    private final androidx.compose.foundation.gestures.ContentInViewNode contentInViewNode;
    private final androidx.compose.foundation.gestures.DefaultFlingBehavior defaultFlingBehavior;
    private androidx.compose.foundation.gestures.FlingBehavior flingBehavior;
    private final androidx.compose.foundation.gestures.ScrollableNestedScrollConnection nestedScrollConnection;
    private final androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher nestedScrollDispatcher;
    private androidx.compose.foundation.OverscrollEffect overscrollEffect;
    private kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.Boolean> scrollByAction;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset>, ? extends java.lang.Object> scrollByOffsetAction;
    private androidx.compose.foundation.gestures.ScrollConfig scrollConfig;
    private final androidx.compose.foundation.gestures.ScrollableContainerNode scrollableContainerNode;
    private final androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic;
    private final boolean shouldAutoInvalidate;


    public ScrollableNode(androidx.compose.foundation.gestures.ScrollableState r13, androidx.compose.foundation.OverscrollEffect r14, androidx.compose.foundation.gestures.FlingBehavior r15, androidx.compose.foundation.gestures.Orientation r16, boolean r17, boolean r18, androidx.compose.foundation.interaction.MutableInteractionSource r19, androidx.compose.foundation.gestures.BringIntoViewSpec r20) {
            r12 = this;
            r0 = r12
            r8 = r16
            r9 = r17
            kotlin.jvm.functions.Function1 r1 = androidx.compose.foundation.gestures.ScrollableKt.access$getCanDragCalculation$p()
            r2 = r19
            r12.<init>(r1, r9, r2, r8)
            r1 = r14
            r0.overscrollEffect = r1
            r1 = r15
            r0.flingBehavior = r1
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r10 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher
            r10.<init>()
            r0.nestedScrollDispatcher = r10
            androidx.compose.foundation.gestures.ScrollableContainerNode r1 = new androidx.compose.foundation.gestures.ScrollableContainerNode
            r1.<init>(r9)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r12.delegate(r1)
            androidx.compose.foundation.gestures.ScrollableContainerNode r1 = (androidx.compose.foundation.gestures.ScrollableContainerNode) r1
            r0.scrollableContainerNode = r1
            androidx.compose.foundation.gestures.DefaultFlingBehavior r1 = new androidx.compose.foundation.gestures.DefaultFlingBehavior
            androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1 r2 = androidx.compose.foundation.gestures.ScrollableKt.access$getUnityDensity$p()
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.animation.core.DecayAnimationSpec r2 = androidx.compose.animation.SplineBasedDecayKt.splineBasedDecay(r2)
            r3 = 0
            r4 = 2
            r1.<init>(r2, r3, r4, r3)
            r0.defaultFlingBehavior = r1
            androidx.compose.foundation.OverscrollEffect r3 = r0.overscrollEffect
            androidx.compose.foundation.gestures.FlingBehavior r2 = r0.flingBehavior
            if (r2 != 0) goto L47
            androidx.compose.foundation.gestures.FlingBehavior r1 = (androidx.compose.foundation.gestures.FlingBehavior) r1
            r4 = r1
            goto L48
        L47:
            r4 = r2
        L48:
            androidx.compose.foundation.gestures.ScrollingLogic r11 = new androidx.compose.foundation.gestures.ScrollingLogic
            r1 = r11
            r2 = r13
            r5 = r16
            r6 = r18
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.scrollingLogic = r11
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r1 = new androidx.compose.foundation.gestures.ScrollableNestedScrollConnection
            r1.<init>(r11, r9)
            r0.nestedScrollConnection = r1
            androidx.compose.foundation.gestures.ContentInViewNode r2 = new androidx.compose.foundation.gestures.ContentInViewNode
            r3 = r18
            r4 = r20
            r2.<init>(r8, r11, r3, r4)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r12.delegate(r2)
            androidx.compose.foundation.gestures.ContentInViewNode r2 = (androidx.compose.foundation.gestures.ContentInViewNode) r2
            r0.contentInViewNode = r2
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r1
            androidx.compose.ui.node.DelegatableNode r1 = androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.nestedScrollModifierNode(r1, r10)
            r12.delegate(r1)
            androidx.compose.ui.focus.FocusTargetModifierNode r1 = androidx.compose.ui.focus.FocusTargetModifierNodeKt.FocusTargetModifierNode()
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r12.delegate(r1)
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r1 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode
            androidx.compose.foundation.relocation.BringIntoViewResponder r2 = (androidx.compose.foundation.relocation.BringIntoViewResponder) r2
            r1.<init>(r2)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r12.delegate(r1)
            androidx.compose.foundation.FocusedBoundsObserverNode r1 = new androidx.compose.foundation.FocusedBoundsObserverNode
            androidx.compose.foundation.gestures.ScrollableNode$1 r2 = new androidx.compose.foundation.gestures.ScrollableNode$1
            r2.<init>(r12)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.<init>(r2)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r12.delegate(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ContentInViewNode access$getContentInViewNode$p(androidx.compose.foundation.gestures.ScrollableNode r0) {
            androidx.compose.foundation.gestures.ContentInViewNode r0 = r0.contentInViewNode
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.DefaultFlingBehavior access$getDefaultFlingBehavior$p(androidx.compose.foundation.gestures.ScrollableNode r0) {
            androidx.compose.foundation.gestures.DefaultFlingBehavior r0 = r0.defaultFlingBehavior
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic access$getScrollingLogic$p(androidx.compose.foundation.gestures.ScrollableNode r0) {
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r0.scrollingLogic
            return r0
    }

    private final void clearScrollSemanticsActions() {
            r1 = this;
            r0 = 0
            r1.scrollByAction = r0
            r1.scrollByOffsetAction = r0
            return
    }

    /* renamed from: processMouseWheelEvent-O0kMr_c  reason: not valid java name */
    private final void m484processMouseWheelEventO0kMr_c(androidx.compose.ui.input.pointer.PointerEvent r10, long r11) {
            r9 = this;
            java.util.List r0 = r10.getChanges()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L1c
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            boolean r4 = r4.isConsumed()
            if (r4 == 0) goto L19
            goto L56
        L19:
            int r3 = r3 + 1
            goto La
        L1c:
            androidx.compose.foundation.gestures.ScrollConfig r0 = r9.scrollConfig
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = r9
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.unit.Density r1 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r1)
            long r11 = r0.mo394calculateMouseWheelScroll8xgXZGE(r1, r10, r11)
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1 r0 = new androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1
            r1 = 0
            r0.<init>(r9, r11, r1)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            java.util.List r10 = r10.getChanges()
            int r11 = r10.size()
        L48:
            if (r2 >= r11) goto L56
            java.lang.Object r12 = r10.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            r12.consume()
            int r2 = r2 + 1
            goto L48
        L56:
            return
    }

    private final void setScrollSemanticsActions() {
            r2 = this;
            androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1 r0 = new androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2.scrollByAction = r0
            androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2 r0 = new androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2.scrollByOffsetAction = r0
            return
    }

    private final void updateDefaultFlingBehavior() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            androidx.compose.foundation.gestures.ScrollableNode$updateDefaultFlingBehavior$1 r1 = new androidx.compose.foundation.gestures.ScrollableNode$updateDefaultFlingBehavior$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r0, r1)
            return
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(androidx.compose.ui.focus.FocusProperties r2) {
            r1 = this;
            r0 = 0
            r2.setCanFocus(r0)
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r4) {
            r3 = this;
            boolean r0 = r3.getEnabled()
            if (r0 == 0) goto L11
            kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.Boolean> r0 = r3.scrollByAction
            if (r0 == 0) goto Le
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset>, ? extends java.lang.Object> r0 = r3.scrollByOffsetAction
            if (r0 != 0) goto L11
        Le:
            r3.setScrollSemanticsActions()
        L11:
            kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.Boolean> r0 = r3.scrollByAction
            if (r0 == 0) goto L1a
            r1 = 1
            r2 = 0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.scrollBy$default(r4, r2, r0, r1, r2)
        L1a:
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset>, ? extends java.lang.Object> r0 = r3.scrollByOffsetAction
            if (r0 == 0) goto L21
            androidx.compose.ui.semantics.SemanticsPropertiesKt.scrollByOffset(r4, r0)
        L21:
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public java.lang.Object drag(kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r4.scrollingLogic
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput
            androidx.compose.foundation.gestures.ScrollableNode$drag$2$1 r2 = new androidx.compose.foundation.gestures.ScrollableNode$drag$2$1
            r3 = 0
            r2.<init>(r5, r0, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r5 = r0.scroll(r1, r2, r6)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L17
            return r5
        L17:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r1 = this;
            r1.updateDefaultFlingBehavior()
            r0 = r1
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.foundation.gestures.ScrollConfig r0 = androidx.compose.foundation.gestures.AndroidScrollable_androidKt.platformScrollConfig(r0)
            r1.scrollConfig = r0
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStarted-k-4lQ0M */
    public void mo390onDragStartedk4lQ0M(long r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStopped-TH1AsA0 */
    public void mo391onDragStoppedTH1AsA0(long r8) {
            r7 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r7.nestedScrollDispatcher
            kotlinx.coroutines.CoroutineScope r1 = r0.getCoroutineScope()
            androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1
            r2 = 0
            r0.<init>(r7, r8, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onKeyEvent-ZmokQxo */
    public boolean mo208onKeyEventZmokQxo(android.view.KeyEvent r9) {
            r8 = this;
            boolean r0 = r8.getEnabled()
            if (r0 == 0) goto L9f
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r9)
            androidx.compose.ui.input.key.Key$Companion r2 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r2.m4784getPageDownEK5gGoQ()
            boolean r0 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
            if (r0 != 0) goto L26
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r9)
            androidx.compose.ui.input.key.Key$Companion r2 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r2.m4785getPageUpEK5gGoQ()
            boolean r0 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
            if (r0 == 0) goto L9f
        L26:
            int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r9)
            androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r1 = r1.m4901getKeyDownCS__XNY()
            boolean r0 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r0, r1)
            if (r0 == 0) goto L9f
            boolean r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4908isCtrlPressedZmokQxo(r9)
            if (r0 != 0) goto L9f
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r8.scrollingLogic
            boolean r0 = r0.isVertical()
            r1 = 0
            if (r0 == 0) goto L68
            androidx.compose.foundation.gestures.ContentInViewNode r0 = r8.contentInViewNode
            long r2 = r0.m401getViewportSizeYbymL2g$foundation_release()
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            long r2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r9)
            androidx.compose.ui.input.key.Key$Companion r9 = androidx.compose.ui.input.key.Key.Companion
            long r4 = r9.m4785getPageUpEK5gGoQ()
            boolean r9 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r2, r4)
            if (r9 == 0) goto L61
            float r9 = (float) r0
            goto L63
        L61:
            float r9 = (float) r0
            float r9 = -r9
        L63:
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r9)
            goto L8a
        L68:
            androidx.compose.foundation.gestures.ContentInViewNode r0 = r8.contentInViewNode
            long r2 = r0.m401getViewportSizeYbymL2g$foundation_release()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            long r2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r9)
            androidx.compose.ui.input.key.Key$Companion r9 = androidx.compose.ui.input.key.Key.Companion
            long r4 = r9.m4785getPageUpEK5gGoQ()
            boolean r9 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r2, r4)
            if (r9 == 0) goto L84
            float r9 = (float) r0
            goto L86
        L84:
            float r9 = (float) r0
            float r9 = -r9
        L86:
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r1)
        L8a:
            kotlinx.coroutines.CoroutineScope r2 = r8.getCoroutineScope()
            androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1 r9 = new androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1
            r3 = 0
            r9.<init>(r8, r0, r3)
            r5 = r9
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r4 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            r9 = 1
            goto La0
        L9f:
            r9 = 0
        La0:
            return r9
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r0 = this;
            r0.updateDefaultFlingBehavior()
            return
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r6, androidx.compose.ui.input.pointer.PointerEventPass r7, long r8) {
            r5 = this;
            java.util.List r0 = r6.getChanges()
            int r1 = r0.size()
            r2 = 0
        L9:
            if (r2 >= r1) goto L28
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            kotlin.jvm.functions.Function1 r4 = r5.getCanDrag()
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L25
            super.mo209onPointerEventH0pRuoY(r6, r7, r8)
            goto L28
        L25:
            int r2 = r2 + 1
            goto L9
        L28:
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            if (r7 != r0) goto L3f
            int r7 = r6.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5004getScroll7fucELk()
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r7, r0)
            if (r7 == 0) goto L3f
            r5.m484processMouseWheelEventO0kMr_c(r6, r8)
        L3f:
            return
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onPreKeyEvent-ZmokQxo */
    public boolean mo210onPreKeyEventZmokQxo(android.view.KeyEvent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r1.scrollingLogic
            boolean r0 = r0.shouldScrollImmediately()
            return r0
    }

    public final void update(androidx.compose.foundation.gestures.ScrollableState r16, androidx.compose.foundation.gestures.Orientation r17, androidx.compose.foundation.OverscrollEffect r18, boolean r19, boolean r20, androidx.compose.foundation.gestures.FlingBehavior r21, androidx.compose.foundation.interaction.MutableInteractionSource r22, androidx.compose.foundation.gestures.BringIntoViewSpec r23) {
            r15 = this;
            r6 = r15
            r2 = r19
            r0 = r21
            boolean r1 = r15.getEnabled()
            if (r1 == r2) goto L17
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r1 = r6.nestedScrollConnection
            r1.setEnabled(r2)
            androidx.compose.foundation.gestures.ScrollableContainerNode r1 = r6.scrollableContainerNode
            r1.update(r2)
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            r7 = r1
            if (r0 != 0) goto L21
            androidx.compose.foundation.gestures.DefaultFlingBehavior r1 = r6.defaultFlingBehavior
            androidx.compose.foundation.gestures.FlingBehavior r1 = (androidx.compose.foundation.gestures.FlingBehavior) r1
            r13 = r1
            goto L22
        L21:
            r13 = r0
        L22:
            androidx.compose.foundation.gestures.ScrollingLogic r8 = r6.scrollingLogic
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r14 = r6.nestedScrollDispatcher
            r9 = r16
            r10 = r17
            r11 = r18
            r12 = r20
            boolean r5 = r8.update(r9, r10, r11, r12, r13, r14)
            androidx.compose.foundation.gestures.ContentInViewNode r1 = r6.contentInViewNode
            r3 = r17
            r4 = r20
            r8 = r23
            r1.update(r3, r4, r8)
            r1 = r18
            r6.overscrollEffect = r1
            r6.flingBehavior = r0
            kotlin.jvm.functions.Function1 r1 = androidx.compose.foundation.gestures.ScrollableKt.access$getCanDragCalculation$p()
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r6.scrollingLogic
            boolean r0 = r0.isVertical()
            if (r0 == 0) goto L52
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L54
        L52:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L54:
            r4 = r0
            r0 = r15
            r2 = r19
            r3 = r22
            r0.update(r1, r2, r3, r4, r5)
            if (r7 == 0) goto L68
            r15.clearScrollSemanticsActions()
            r0 = r6
            androidx.compose.ui.node.SemanticsModifierNode r0 = (androidx.compose.ui.node.SemanticsModifierNode) r0
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r0)
        L68:
            return
    }
}
