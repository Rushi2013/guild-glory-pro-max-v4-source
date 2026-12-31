package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\n\u0010\"\u001a\u0004\u0018\u00010\u0000H\u0002J\n\u0010#\u001a\u0004\u0018\u00010\u0000H\u0002J\b\u0010$\u001a\u00020\u001dH\u0016J\b\u0010%\u001a\u00020\u001dH\u0016J\b\u0010&\u001a\u00020\u001dH\u0002J\b\u0010'\u001a\u00020\u001dH\u0002J*\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "icon", "Landroidx/compose/ui/input/pointer/PointerIcon;", "overrideDescendants", "", "(Landroidx/compose/ui/input/pointer/PointerIcon;Z)V", "cursorInBoundsOfNode", "value", "getIcon", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "setIcon", "(Landroidx/compose/ui/input/pointer/PointerIcon;)V", "getOverrideDescendants", "()Z", "setOverrideDescendants", "(Z)V", "pointerIconService", "Landroidx/compose/ui/input/pointer/PointerIconService;", "getPointerIconService", "()Landroidx/compose/ui/input/pointer/PointerIconService;", "traverseKey", "", "getTraverseKey", "()Ljava/lang/String;", "displayDefaultIcon", "", "displayIcon", "displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon", "displayIconFromCurrentNodeOrDescendantsWithCursorInBounds", "displayIconIfDescendantsDoNotHavePriority", "findDescendantNodeWithCursorInBounds", "findOverridingAncestorNode", "onCancelPointerInput", "onDetach", "onEnter", "onExit", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerHoverIconModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode, androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private boolean cursorInBoundsOfNode;
    private androidx.compose.ui.input.pointer.PointerIcon icon;
    private boolean overrideDescendants;
    private final java.lang.String traverseKey;

    static {
            return
    }

    public PointerHoverIconModifierNode(androidx.compose.ui.input.pointer.PointerIcon r2, boolean r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "androidx.compose.ui.input.pointer.PointerHoverIcon"
            r1.traverseKey = r0
            r1.icon = r2
            r1.overrideDescendants = r3
            return
    }

    public /* synthetic */ PointerHoverIconModifierNode(androidx.compose.ui.input.pointer.PointerIcon r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ boolean access$getCursorInBoundsOfNode$p(androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0) {
            boolean r0 = r0.cursorInBoundsOfNode
            return r0
    }

    private final void displayDefaultIcon() {
            r2 = this;
            androidx.compose.ui.input.pointer.PointerIconService r0 = r2.getPointerIconService()
            if (r0 == 0) goto La
            r1 = 0
            r0.setIcon(r1)
        La:
            return
    }

    private final void displayIcon() {
            r2 = this;
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = r2.findOverridingAncestorNode()
            if (r0 == 0) goto La
            androidx.compose.ui.input.pointer.PointerIcon r0 = r0.icon
            if (r0 != 0) goto Lc
        La:
            androidx.compose.ui.input.pointer.PointerIcon r0 = r2.icon
        Lc:
            androidx.compose.ui.input.pointer.PointerIconService r1 = r2.getPointerIconService()
            if (r1 == 0) goto L15
            r1.setIcon(r0)
        L15:
            return
    }

    private final void displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon() {
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r1 = r3
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1 r2 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.TraversableNodeKt.traverseAncestors(r1, r2)
            T r0 = r0.element
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierNode) r0
            if (r0 == 0) goto L1e
            r0.displayIcon()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 != 0) goto L24
            r3.displayDefaultIcon()
        L24:
            return
    }

    private final void displayIconFromCurrentNodeOrDescendantsWithCursorInBounds() {
            r2 = this;
            boolean r0 = r2.cursorInBoundsOfNode
            if (r0 != 0) goto L5
            return
        L5:
            boolean r0 = r2.overrideDescendants
            if (r0 != 0) goto L10
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = r2.findDescendantNodeWithCursorInBounds()
            if (r0 == 0) goto L10
            goto L11
        L10:
            r0 = r2
        L11:
            r1 = r0
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r1 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierNode) r1
            r0.displayIcon()
            return
    }

    private final void displayIconIfDescendantsDoNotHavePriority() {
            r3 = this;
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            r1 = 1
            r0.element = r1
            boolean r1 = r3.overrideDescendants
            if (r1 != 0) goto L19
            r1 = r3
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1 r2 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.TraversableNodeKt.traverseDescendants(r1, r2)
        L19:
            boolean r0 = r0.element
            if (r0 == 0) goto L20
            r3.displayIcon()
        L20:
            return
    }

    private final androidx.compose.ui.input.pointer.PointerHoverIconModifierNode findDescendantNodeWithCursorInBounds() {
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r1 = r3
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findDescendantNodeWithCursorInBounds$1 r2 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findDescendantNodeWithCursorInBounds$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.TraversableNodeKt.traverseDescendants(r1, r2)
            T r0 = r0.element
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierNode) r0
            return r0
    }

    private final androidx.compose.ui.input.pointer.PointerHoverIconModifierNode findOverridingAncestorNode() {
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r1 = r3
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1 r2 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.TraversableNodeKt.traverseAncestors(r1, r2)
            T r0 = r0.element
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierNode) r0
            return r0
    }

    private final androidx.compose.ui.input.pointer.PointerIconService getPointerIconService() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalPointerIconService()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.input.pointer.PointerIconService r0 = (androidx.compose.ui.input.pointer.PointerIconService) r0
            return r0
    }

    private final void onEnter() {
            r1 = this;
            r0 = 1
            r1.cursorInBoundsOfNode = r0
            r1.displayIconIfDescendantsDoNotHavePriority()
            return
    }

    private final void onExit() {
            r1 = this;
            boolean r0 = r1.cursorInBoundsOfNode
            if (r0 == 0) goto L10
            r0 = 0
            r1.cursorInBoundsOfNode = r0
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto L10
            r1.displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon()
        L10:
            return
    }

    public final androidx.compose.ui.input.pointer.PointerIcon getIcon() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerIcon r0 = r1.icon
            return r0
    }

    public final boolean getOverrideDescendants() {
            r1 = this;
            boolean r0 = r1.overrideDescendants
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public /* bridge */ /* synthetic */ java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.String r0 = r1.getTraverseKey()
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.String getTraverseKey() {
            r1 = this;
            java.lang.String r0 = r1.traverseKey
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r0 = this;
            r0.onExit()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r0 = this;
            r0.onExit()
            super.onDetach()
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r1, androidx.compose.ui.input.pointer.PointerEventPass r2, long r3) {
            r0 = this;
            androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            if (r2 != r3) goto L2b
            int r2 = r1.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r3 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r3 = r3.m4999getEnter7fucELk()
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r2, r3)
            if (r2 == 0) goto L18
            r0.onEnter()
            goto L2b
        L18:
            int r1 = r1.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r2 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r2 = r2.m5000getExit7fucELk()
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r1, r2)
            if (r1 == 0) goto L2b
            r0.onExit()
        L2b:
            return
    }

    public final void setIcon(androidx.compose.ui.input.pointer.PointerIcon r2) {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerIcon r0 = r1.icon
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L11
            r1.icon = r2
            boolean r2 = r1.cursorInBoundsOfNode
            if (r2 == 0) goto L11
            r1.displayIconIfDescendantsDoNotHavePriority()
        L11:
            return
    }

    public final void setOverrideDescendants(boolean r2) {
            r1 = this;
            boolean r0 = r1.overrideDescendants
            if (r0 == r2) goto L17
            r1.overrideDescendants = r2
            if (r2 == 0) goto L10
            boolean r2 = r1.cursorInBoundsOfNode
            if (r2 == 0) goto L17
            r1.displayIcon()
            goto L17
        L10:
            boolean r2 = r1.cursorInBoundsOfNode
            if (r2 == 0) goto L17
            r1.displayIconFromCurrentNodeOrDescendantsWithCursorInBounds()
        L17:
            return
    }
}
