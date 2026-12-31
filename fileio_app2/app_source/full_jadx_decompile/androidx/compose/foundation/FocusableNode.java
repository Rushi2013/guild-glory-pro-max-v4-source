package androidx.compose.foundation;
/* compiled from: Focusable.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\f\u0010\u001b\u001a\u00020\u0016*\u00020\u001cH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/FocusableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "focusState", "Landroidx/compose/ui/focus/FocusState;", "focusableInteractionNode", "Landroidx/compose/foundation/FocusableInteractionNode;", "focusablePinnableContainer", "Landroidx/compose/foundation/FocusablePinnableContainerNode;", "focusedBoundsNode", "Landroidx/compose/foundation/FocusedBoundsNode;", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "onFocusEvent", "", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "update", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusableNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.focus.FocusEventModifierNode, androidx.compose.ui.node.SemanticsModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.ui.focus.FocusRequesterModifierNode {
    public static final int $stable = 8;
    private androidx.compose.ui.focus.FocusState focusState;
    private final androidx.compose.foundation.FocusableInteractionNode focusableInteractionNode;
    private final androidx.compose.foundation.FocusablePinnableContainerNode focusablePinnableContainer;
    private final androidx.compose.foundation.FocusedBoundsNode focusedBoundsNode;
    private final boolean shouldAutoInvalidate;

    static {
            return
    }

    public FocusableNode(androidx.compose.foundation.interaction.MutableInteractionSource r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.foundation.FocusableInteractionNode r0 = new androidx.compose.foundation.FocusableInteractionNode
            r0.<init>(r2)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.DelegatableNode r2 = r1.delegate(r0)
            androidx.compose.foundation.FocusableInteractionNode r2 = (androidx.compose.foundation.FocusableInteractionNode) r2
            r1.focusableInteractionNode = r2
            androidx.compose.foundation.FocusablePinnableContainerNode r2 = new androidx.compose.foundation.FocusablePinnableContainerNode
            r2.<init>()
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r1.delegate(r2)
            androidx.compose.foundation.FocusablePinnableContainerNode r2 = (androidx.compose.foundation.FocusablePinnableContainerNode) r2
            r1.focusablePinnableContainer = r2
            androidx.compose.foundation.FocusedBoundsNode r2 = new androidx.compose.foundation.FocusedBoundsNode
            r2.<init>()
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r1.delegate(r2)
            androidx.compose.foundation.FocusedBoundsNode r2 = (androidx.compose.foundation.FocusedBoundsNode) r2
            r1.focusedBoundsNode = r2
            androidx.compose.ui.focus.FocusTargetModifierNode r2 = androidx.compose.ui.focus.FocusTargetModifierNodeKt.FocusTargetModifierNode()
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            r1.delegate(r2)
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r4) {
            r3 = this;
            androidx.compose.ui.focus.FocusState r0 = r3.focusState
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Ld
            boolean r0 = r0.isFocused()
            if (r0 != r2) goto Ld
            r1 = r2
        Ld:
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setFocused(r4, r1)
            androidx.compose.foundation.FocusableNode$applySemantics$1 r0 = new androidx.compose.foundation.FocusableNode$applySemantics$1
            r0.<init>(r3)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.requestFocus$default(r4, r1, r0, r2, r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(androidx.compose.ui.focus.FocusState r8) {
            r7 = this;
            androidx.compose.ui.focus.FocusState r0 = r7.focusState
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto L3e
            boolean r0 = r8.isFocused()
            if (r0 == 0) goto L21
            kotlinx.coroutines.CoroutineScope r1 = r7.getCoroutineScope()
            androidx.compose.foundation.FocusableNode$onFocusEvent$1 r2 = new androidx.compose.foundation.FocusableNode$onFocusEvent$1
            r3 = 0
            r2.<init>(r7, r3)
            r4 = r2
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
        L21:
            boolean r1 = r7.isAttached()
            if (r1 == 0) goto L2d
            r1 = r7
            androidx.compose.ui.node.SemanticsModifierNode r1 = (androidx.compose.ui.node.SemanticsModifierNode) r1
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r1)
        L2d:
            androidx.compose.foundation.FocusableInteractionNode r1 = r7.focusableInteractionNode
            r1.setFocus(r0)
            androidx.compose.foundation.FocusedBoundsNode r1 = r7.focusedBoundsNode
            r1.setFocus(r0)
            androidx.compose.foundation.FocusablePinnableContainerNode r1 = r7.focusablePinnableContainer
            r1.setFocus(r0)
            r7.focusState = r8
        L3e:
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.foundation.FocusedBoundsNode r0 = r1.focusedBoundsNode
            r0.onGloballyPositioned(r2)
            return
    }

    public final void update(androidx.compose.foundation.interaction.MutableInteractionSource r2) {
            r1 = this;
            androidx.compose.foundation.FocusableInteractionNode r0 = r1.focusableInteractionNode
            r0.update(r2)
            return
    }
}
