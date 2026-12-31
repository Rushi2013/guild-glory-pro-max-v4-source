package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001aBC\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\u0010\u0014J\b\u00106\u001a\u00020\fH\u0002J\b\u00107\u001a\u00020\u0013H\u0004J\b\u00108\u001a\u00020\u0013H\u0002J\b\u00109\u001a\u00020\u0013H\u0002J\b\u0010:\u001a\u00020\u0013H\u0002J\u0006\u0010;\u001a\u00020\u0013J\u0006\u0010<\u001a\u00020\u0013J\u0006\u0010=\u001a\u00020\u0013J\u000e\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020@J\u0018\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u00020Cø\u0001\u0000¢\u0006\u0004\bD\u0010EJ(\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020Lø\u0001\u0000¢\u0006\u0004\bM\u0010NJ\u0018\u0010O\u001a\u00020\f2\u0006\u0010B\u001a\u00020Cø\u0001\u0000¢\u0006\u0004\bP\u0010EJ\u000f\u0010Q\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0002\u0010RJ\b\u0010S\u001a\u00020\fH\u0002JN\u0010T\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0004ø\u0001\u0000¢\u0006\u0002\bUJ\f\u0010V\u001a\u00020\u0013*\u00020WH\u0016J\n\u0010X\u001a\u00020\u0013*\u00020WJ\u0012\u0010Y\u001a\u00020\u0013*\u00020ZH¦@¢\u0006\u0002\u0010[J\u001f\u0010\\\u001a\u00020\u0013*\u00020]2\u0006\u0010^\u001a\u00020\u0016H\u0084@ø\u0001\u0000¢\u0006\u0004\b_\u0010`R\u0016\u0010\u0015\u001a\u00020\u0016X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0011\u0010/\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b0\u0010\u001eR\u0014\u00101\u001a\u000202X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0010\u00105\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006b"}, d2 = {"Landroidx/compose/foundation/AbstractClickableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/TraversableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "centerOffset", "Landroidx/compose/ui/geometry/Offset;", "J", "currentKeyPressInteractions", "", "Landroidx/compose/ui/input/key/Key;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "<set-?>", "getEnabled", "()Z", "focusableInNonTouchMode", "Landroidx/compose/foundation/FocusableInNonTouchMode;", "focusableNode", "Landroidx/compose/foundation/FocusableNode;", "hoverInteraction", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "indicationNode", "Landroidx/compose/ui/node/DelegatableNode;", "lazilyCreateIndication", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "pressInteraction", "shouldAutoInvalidate", "getShouldAutoInvalidate", "shouldMergeDescendantSemantics", "getShouldMergeDescendantSemantics", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "userProvidedInteractionSource", "delayPressInteraction", "disposeInteractions", "emitHoverEnter", "emitHoverExit", "initializeIndicationAndInteractionSourceIfNeeded", "onAttach", "onCancelPointerInput", "onDetach", "onFocusEvent", "focusState", "Landroidx/compose/ui/focus/FocusState;", "onKeyEvent", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "onKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onPreKeyEvent", "onPreKeyEvent-ZmokQxo", "resetPointerInputHandler", "()Lkotlin/Unit;", "shouldLazilyCreateIndication", "updateCommon", "updateCommon-QzZPfjk", "applyAdditionalSemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "applySemantics", "clickPointerInput", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePressInteraction", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "handlePressInteraction-d-4ec7I", "(Landroidx/compose/foundation/gestures/PressGestureScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TraverseKey", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AbstractClickableNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.input.key.KeyInputModifierNode, androidx.compose.ui.focus.FocusEventModifierNode, androidx.compose.ui.node.SemanticsModifierNode, androidx.compose.ui.node.TraversableNode {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.AbstractClickableNode.TraverseKey TraverseKey = null;
    private long centerOffset;
    private final java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction.Press> currentKeyPressInteractions;
    private boolean enabled;
    private final androidx.compose.foundation.FocusableInNonTouchMode focusableInNonTouchMode;
    private final androidx.compose.foundation.FocusableNode focusableNode;
    private androidx.compose.foundation.interaction.HoverInteraction.Enter hoverInteraction;
    private androidx.compose.ui.node.DelegatableNode indicationNode;
    private androidx.compose.foundation.IndicationNodeFactory indicationNodeFactory;
    private androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private boolean lazilyCreateIndication;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onClick;
    private java.lang.String onClickLabel;
    private androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputNode;
    private androidx.compose.foundation.interaction.PressInteraction.Press pressInteraction;
    private androidx.compose.ui.semantics.Role role;
    private final boolean shouldAutoInvalidate;
    private final java.lang.Object traverseKey;
    private androidx.compose.foundation.interaction.MutableInteractionSource userProvidedInteractionSource;

    /* compiled from: Clickable.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/AbstractClickableNode$TraverseKey;", "", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TraverseKey {
        private TraverseKey() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ TraverseKey(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.AbstractClickableNode$TraverseKey r0 = new androidx.compose.foundation.AbstractClickableNode$TraverseKey
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.AbstractClickableNode.TraverseKey = r0
            r0 = 8
            androidx.compose.foundation.AbstractClickableNode.$stable = r0
            return
    }

    private AbstractClickableNode(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.indicationNodeFactory = r2
            r0.onClickLabel = r4
            r0.role = r5
            r0.enabled = r3
            r0.onClick = r6
            androidx.compose.foundation.FocusableInNonTouchMode r1 = new androidx.compose.foundation.FocusableInNonTouchMode
            r1.<init>()
            r0.focusableInNonTouchMode = r1
            androidx.compose.foundation.FocusableNode r1 = new androidx.compose.foundation.FocusableNode
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r0.interactionSource
            r1.<init>(r2)
            r0.focusableNode = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.currentKeyPressInteractions = r1
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r0.centerOffset = r1
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r0.interactionSource
            r0.userProvidedInteractionSource = r1
            boolean r1 = r0.shouldLazilyCreateIndication()
            r0.lazilyCreateIndication = r1
            androidx.compose.foundation.AbstractClickableNode$TraverseKey r1 = androidx.compose.foundation.AbstractClickableNode.TraverseKey
            r0.traverseKey = r1
            return
    }

    public /* synthetic */ AbstractClickableNode(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ boolean access$delayPressInteraction(androidx.compose.foundation.AbstractClickableNode r0) {
            boolean r0 = r0.delayPressInteraction()
            return r0
    }

    public static final /* synthetic */ void access$emitHoverEnter(androidx.compose.foundation.AbstractClickableNode r0) {
            r0.emitHoverEnter()
            return
    }

    public static final /* synthetic */ void access$emitHoverExit(androidx.compose.foundation.AbstractClickableNode r0) {
            r0.emitHoverExit()
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource access$getInteractionSource$p(androidx.compose.foundation.AbstractClickableNode r0) {
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r0.interactionSource
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.interaction.PressInteraction.Press access$getPressInteraction$p(androidx.compose.foundation.AbstractClickableNode r0) {
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = r0.pressInteraction
            return r0
    }

    public static final /* synthetic */ void access$setPressInteraction$p(androidx.compose.foundation.AbstractClickableNode r0, androidx.compose.foundation.interaction.PressInteraction.Press r1) {
            r0.pressInteraction = r1
            return
    }

    private final boolean delayPressInteraction() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.TraversableNode r0 = (androidx.compose.ui.node.TraversableNode) r0
            boolean r0 = androidx.compose.foundation.ClickableKt.hasScrollableContainer(r0)
            if (r0 != 0) goto L15
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            boolean r0 = androidx.compose.foundation.Clickable_androidKt.isComposeRootInScrollableContainer(r0)
            if (r0 == 0) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = 1
        L16:
            return r0
    }

    private final void emitHoverEnter() {
            r8 = this;
            androidx.compose.foundation.interaction.HoverInteraction$Enter r0 = r8.hoverInteraction
            if (r0 != 0) goto L22
            androidx.compose.foundation.interaction.HoverInteraction$Enter r0 = new androidx.compose.foundation.interaction.HoverInteraction$Enter
            r0.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r8.interactionSource
            if (r1 == 0) goto L20
            kotlinx.coroutines.CoroutineScope r2 = r8.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1 r3 = new androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1
            r4 = 0
            r3.<init>(r1, r0, r4)
            r5 = r3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
        L20:
            r8.hoverInteraction = r0
        L22:
            return
    }

    private final void emitHoverExit() {
            r9 = this;
            androidx.compose.foundation.interaction.HoverInteraction$Enter r0 = r9.hoverInteraction
            if (r0 == 0) goto L23
            androidx.compose.foundation.interaction.HoverInteraction$Exit r1 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r1.<init>(r0)
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r9.interactionSource
            r2 = 0
            if (r0 == 0) goto L21
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1 r4 = new androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1
            r4.<init>(r0, r1, r2)
            r6 = r4
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L21:
            r9.hoverInteraction = r2
        L23:
            return
    }

    private final void initializeIndicationAndInteractionSourceIfNeeded() {
            r3 = this;
            androidx.compose.ui.node.DelegatableNode r0 = r3.indicationNode
            if (r0 == 0) goto L5
            return
        L5:
            androidx.compose.foundation.IndicationNodeFactory r0 = r3.indicationNodeFactory
            if (r0 == 0) goto L2a
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            if (r1 != 0) goto L13
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r3.interactionSource = r1
        L13:
            androidx.compose.foundation.FocusableNode r1 = r3.focusableNode
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r1.update(r2)
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            androidx.compose.ui.node.DelegatableNode r0 = r0.create(r1)
            r3.delegate(r0)
            r3.indicationNode = r0
        L2a:
            return
    }

    private final boolean shouldLazilyCreateIndication() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.userProvidedInteractionSource
            if (r0 != 0) goto La
            androidx.compose.foundation.IndicationNodeFactory r0 = r1.indicationNodeFactory
            if (r0 == 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    public void applyAdditionalSemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            r2 = this;
            androidx.compose.ui.semantics.Role r0 = r2.role
            if (r0 == 0) goto Le
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.m5593unboximpl()
            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5613setRolekuIjeqM(r3, r0)
        Le:
            java.lang.String r0 = r2.onClickLabel
            androidx.compose.foundation.AbstractClickableNode$applySemantics$1 r1 = new androidx.compose.foundation.AbstractClickableNode$applySemantics$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.onClick(r3, r0, r1)
            boolean r0 = r2.enabled
            if (r0 == 0) goto L24
            androidx.compose.foundation.FocusableNode r0 = r2.focusableNode
            r0.applySemantics(r3)
            goto L27
        L24:
            androidx.compose.ui.semantics.SemanticsPropertiesKt.disabled(r3)
        L27:
            r2.applyAdditionalSemantics(r3)
            return
    }

    public abstract java.lang.Object clickPointerInput(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    protected final void disposeInteractions() {
            r4 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r4.interactionSource
            if (r0 == 0) goto L43
            androidx.compose.foundation.interaction.PressInteraction$Press r1 = r4.pressInteraction
            if (r1 == 0) goto L12
            androidx.compose.foundation.interaction.PressInteraction$Cancel r2 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r2.<init>(r1)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r0.tryEmit(r2)
        L12:
            androidx.compose.foundation.interaction.HoverInteraction$Enter r1 = r4.hoverInteraction
            if (r1 == 0) goto L20
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r2.<init>(r1)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r0.tryEmit(r2)
        L20:
            java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction$Press> r1 = r4.currentKeyPressInteractions
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L43
            java.lang.Object r2 = r1.next()
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = (androidx.compose.foundation.interaction.PressInteraction.Press) r2
            androidx.compose.foundation.interaction.PressInteraction$Cancel r3 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r3.<init>(r2)
            androidx.compose.foundation.interaction.Interaction r3 = (androidx.compose.foundation.interaction.Interaction) r3
            r0.tryEmit(r3)
            goto L2c
        L43:
            r0 = 0
            r4.pressInteraction = r0
            r4.hoverInteraction = r0
            java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r4.currentKeyPressInteractions
            r0.clear()
            return
    }

    protected final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    protected final kotlin.jvm.functions.Function0<kotlin.Unit> getOnClick() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onClick
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldMergeDescendantSemantics() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.Object r0 = r1.traverseKey
            return r0
    }

    /* renamed from: handlePressInteraction-d-4ec7I  reason: not valid java name */
    protected final java.lang.Object m207handlePressInteractiond4ec7I(androidx.compose.foundation.gestures.PressGestureScope r9, long r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            r8 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r8.interactionSource
            if (r4 == 0) goto L1b
            androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1 r7 = new androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r5 = r8
            r0.<init>(r1, r2, r4, r5, r6)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r9 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r12)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L1b
            return r9
        L1b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
            r1 = this;
            boolean r0 = r1.lazilyCreateIndication
            if (r0 != 0) goto L7
            r1.initializeIndicationAndInteractionSourceIfNeeded()
        L7:
            boolean r0 = r1.enabled
            if (r0 == 0) goto L19
            androidx.compose.foundation.FocusableInNonTouchMode r0 = r1.focusableInNonTouchMode
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1.delegate(r0)
            androidx.compose.foundation.FocusableNode r0 = r1.focusableNode
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1.delegate(r0)
        L19:
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
            r3 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r3.interactionSource
            if (r0 == 0) goto L12
            androidx.compose.foundation.interaction.HoverInteraction$Enter r1 = r3.hoverInteraction
            if (r1 == 0) goto L12
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r2.<init>(r1)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r0.tryEmit(r2)
        L12:
            r0 = 0
            r3.hoverInteraction = r0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r3.pointerInputNode
            if (r0 == 0) goto L1c
            r0.onCancelPointerInput()
        L1c:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
            r2 = this;
            r2.disposeInteractions()
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r2.userProvidedInteractionSource
            r1 = 0
            if (r0 != 0) goto La
            r2.interactionSource = r1
        La:
            androidx.compose.ui.node.DelegatableNode r0 = r2.indicationNode
            if (r0 == 0) goto L11
            r2.undelegate(r0)
        L11:
            r2.indicationNode = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void onFocusEvent(androidx.compose.ui.focus.FocusState r2) {
            r1 = this;
            boolean r0 = r2.isFocused()
            if (r0 == 0) goto L9
            r1.initializeIndicationAndInteractionSourceIfNeeded()
        L9:
            boolean r0 = r1.enabled
            if (r0 == 0) goto L12
            androidx.compose.foundation.FocusableNode r0 = r1.focusableNode
            r0.onFocusEvent(r2)
        L12:
            return
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onKeyEvent-ZmokQxo  reason: not valid java name */
    public final boolean mo208onKeyEventZmokQxo(android.view.KeyEvent r11) {
            r10 = this;
            r10.initializeIndicationAndInteractionSourceIfNeeded()
            boolean r0 = r10.enabled
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L4c
            boolean r0 = androidx.compose.foundation.Clickable_androidKt.m283isPressZmokQxo(r11)
            if (r0 == 0) goto L4c
            java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r10.currentKeyPressInteractions
            long r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r11)
            androidx.compose.ui.input.key.Key r4 = androidx.compose.ui.input.key.Key.m4593boximpl(r4)
            boolean r0 = r0.containsKey(r4)
            if (r0 != 0) goto L85
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r4 = r10.centerOffset
            r0.<init>(r4, r3)
            java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction$Press> r2 = r10.currentKeyPressInteractions
            long r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r11)
            androidx.compose.ui.input.key.Key r11 = androidx.compose.ui.input.key.Key.m4593boximpl(r4)
            r2.put(r11, r0)
            androidx.compose.foundation.interaction.MutableInteractionSource r11 = r10.interactionSource
            if (r11 == 0) goto L86
            kotlinx.coroutines.CoroutineScope r4 = r10.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1 r11 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1
            r11.<init>(r10, r0, r3)
            r7 = r11
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            goto L86
        L4c:
            boolean r0 = r10.enabled
            if (r0 == 0) goto L85
            boolean r0 = androidx.compose.foundation.Clickable_androidKt.m281isClickZmokQxo(r11)
            if (r0 == 0) goto L85
            java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r10.currentKeyPressInteractions
            long r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r11)
            androidx.compose.ui.input.key.Key r11 = androidx.compose.ui.input.key.Key.m4593boximpl(r4)
            java.lang.Object r11 = r0.remove(r11)
            androidx.compose.foundation.interaction.PressInteraction$Press r11 = (androidx.compose.foundation.interaction.PressInteraction.Press) r11
            if (r11 == 0) goto L7f
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r10.interactionSource
            if (r0 == 0) goto L7f
            kotlinx.coroutines.CoroutineScope r4 = r10.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2$1 r0 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2$1
            r0.<init>(r10, r11, r3)
            r7 = r0
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
        L7f:
            kotlin.jvm.functions.Function0<kotlin.Unit> r11 = r10.onClick
            r11.invoke()
            goto L86
        L85:
            r1 = r2
        L86:
            return r1
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY  reason: not valid java name */
    public final void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r10, androidx.compose.ui.input.pointer.PointerEventPass r11, long r12) {
            r9 = this;
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6475getCenterozmzZPI(r12)
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r2 = (float) r2
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            float r0 = (float) r0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r0)
            r9.centerOffset = r0
            r9.initializeIndicationAndInteractionSourceIfNeeded()
            boolean r0 = r9.enabled
            r1 = 0
            if (r0 == 0) goto L63
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            if (r11 != r0) goto L63
            int r0 = r10.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r2 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r2 = r2.m4999getEnter7fucELk()
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r0, r2)
            if (r2 == 0) goto L44
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1 r0 = new androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1
            r0.<init>(r9, r1)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            goto L63
        L44:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r2 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r2 = r2.m5000getExit7fucELk()
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r0, r2)
            if (r0 == 0) goto L63
            kotlinx.coroutines.CoroutineScope r2 = r9.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2 r0 = new androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2
            r0.<init>(r9, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
        L63:
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r9.pointerInputNode
            if (r0 != 0) goto L7c
            androidx.compose.foundation.AbstractClickableNode$onPointerEvent$3 r0 = new androidx.compose.foundation.AbstractClickableNode$onPointerEvent$3
            r0.<init>(r9, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r0)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.DelegatableNode r0 = r9.delegate(r0)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r0
            r9.pointerInputNode = r0
        L7c:
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r9.pointerInputNode
            if (r0 == 0) goto L83
            r0.mo209onPointerEventH0pRuoY(r10, r11, r12)
        L83:
            return
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onPreKeyEvent-ZmokQxo  reason: not valid java name */
    public final boolean mo210onPreKeyEventZmokQxo(android.view.KeyEvent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    protected final kotlin.Unit resetPointerInputHandler() {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputNode
            if (r0 == 0) goto La
            r0.resetPointerInputHandler()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    /* renamed from: updateCommon-QzZPfjk  reason: not valid java name */
    protected final void m211updateCommonQzZPfjk(androidx.compose.foundation.interaction.MutableInteractionSource r3, androidx.compose.foundation.IndicationNodeFactory r4, boolean r5, java.lang.String r6, androidx.compose.ui.semantics.Role r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
            r2 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r2.userProvidedInteractionSource
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r1 = 1
            if (r0 != 0) goto L12
            r2.disposeInteractions()
            r2.userProvidedInteractionSource = r3
            r2.interactionSource = r3
            r3 = r1
            goto L13
        L12:
            r3 = 0
        L13:
            androidx.compose.foundation.IndicationNodeFactory r0 = r2.indicationNodeFactory
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L1e
            r2.indicationNodeFactory = r4
            r3 = r1
        L1e:
            boolean r4 = r2.enabled
            if (r4 == r5) goto L4c
            if (r5 == 0) goto L33
            androidx.compose.foundation.FocusableInNonTouchMode r4 = r2.focusableInNonTouchMode
            androidx.compose.ui.node.DelegatableNode r4 = (androidx.compose.ui.node.DelegatableNode) r4
            r2.delegate(r4)
            androidx.compose.foundation.FocusableNode r4 = r2.focusableNode
            androidx.compose.ui.node.DelegatableNode r4 = (androidx.compose.ui.node.DelegatableNode) r4
            r2.delegate(r4)
            goto L44
        L33:
            androidx.compose.foundation.FocusableInNonTouchMode r4 = r2.focusableInNonTouchMode
            androidx.compose.ui.node.DelegatableNode r4 = (androidx.compose.ui.node.DelegatableNode) r4
            r2.undelegate(r4)
            androidx.compose.foundation.FocusableNode r4 = r2.focusableNode
            androidx.compose.ui.node.DelegatableNode r4 = (androidx.compose.ui.node.DelegatableNode) r4
            r2.undelegate(r4)
            r2.disposeInteractions()
        L44:
            r4 = r2
            androidx.compose.ui.node.SemanticsModifierNode r4 = (androidx.compose.ui.node.SemanticsModifierNode) r4
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r4)
            r2.enabled = r5
        L4c:
            java.lang.String r4 = r2.onClickLabel
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L5c
            r2.onClickLabel = r6
            r4 = r2
            androidx.compose.ui.node.SemanticsModifierNode r4 = (androidx.compose.ui.node.SemanticsModifierNode) r4
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r4)
        L5c:
            androidx.compose.ui.semantics.Role r4 = r2.role
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r4 != 0) goto L6c
            r2.role = r7
            r4 = r2
            androidx.compose.ui.node.SemanticsModifierNode r4 = (androidx.compose.ui.node.SemanticsModifierNode) r4
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r4)
        L6c:
            r2.onClick = r8
            boolean r4 = r2.lazilyCreateIndication
            boolean r5 = r2.shouldLazilyCreateIndication()
            if (r4 == r5) goto L83
            boolean r4 = r2.shouldLazilyCreateIndication()
            r2.lazilyCreateIndication = r4
            if (r4 != 0) goto L83
            androidx.compose.ui.node.DelegatableNode r4 = r2.indicationNode
            if (r4 != 0) goto L83
            goto L84
        L83:
            r1 = r3
        L84:
            if (r1 == 0) goto L99
            androidx.compose.ui.node.DelegatableNode r3 = r2.indicationNode
            if (r3 != 0) goto L8e
            boolean r4 = r2.lazilyCreateIndication
            if (r4 != 0) goto L99
        L8e:
            if (r3 == 0) goto L93
            r2.undelegate(r3)
        L93:
            r3 = 0
            r2.indicationNode = r3
            r2.initializeIndicationAndInteractionSourceIfNeeded()
        L99:
            androidx.compose.foundation.FocusableNode r3 = r2.focusableNode
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r2.interactionSource
            r3.update(r4)
            return
    }
}
