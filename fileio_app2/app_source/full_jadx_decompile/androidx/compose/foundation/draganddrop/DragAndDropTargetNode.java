package androidx.compose.foundation.draganddrop;
/* compiled from: DragAndDropTarget.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B0\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J1\u0010\u0012\u001a\u00020\u000f2!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/draganddrop/DragAndDropTargetNode;", "Landroidx/compose/ui/node/DelegatingNode;", "shouldStartDragAndDrop", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Lkotlin/ParameterName;", "name", "event", "", "target", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/DragAndDropTarget;)V", "dragAndDropNode", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "createAndAttachDragAndDropModifierNode", "", "onAttach", "onDetach", "update", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DragAndDropTargetNode extends androidx.compose.ui.node.DelegatingNode {
    private androidx.compose.ui.draganddrop.DragAndDropModifierNode dragAndDropNode;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> shouldStartDragAndDrop;
    private androidx.compose.ui.draganddrop.DragAndDropTarget target;

    public DragAndDropTargetNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1, androidx.compose.ui.draganddrop.DragAndDropTarget r2) {
            r0 = this;
            r0.<init>()
            r0.shouldStartDragAndDrop = r1
            r0.target = r2
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getShouldStartDragAndDrop$p(androidx.compose.foundation.draganddrop.DragAndDropTargetNode r0) {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r0 = r0.shouldStartDragAndDrop
            return r0
    }

    private final void createAndAttachDragAndDropModifierNode() {
            r2 = this;
            androidx.compose.foundation.draganddrop.DragAndDropTargetNode$createAndAttachDragAndDropModifierNode$1 r0 = new androidx.compose.foundation.draganddrop.DragAndDropTargetNode$createAndAttachDragAndDropModifierNode$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.draganddrop.DragAndDropTarget r1 = r2.target
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode(r0, r1)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.DelegatableNode r0 = r2.delegate(r0)
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r0
            r2.dragAndDropNode = r0
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r0 = this;
            r0.createAndAttachDragAndDropModifierNode()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r1.dragAndDropNode
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1.undelegate(r0)
            return
    }

    public final void update(kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1, androidx.compose.ui.draganddrop.DragAndDropTarget r2) {
            r0 = this;
            r0.shouldStartDragAndDrop = r1
            androidx.compose.ui.draganddrop.DragAndDropTarget r1 = r0.target
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L18
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r1 = r0.dragAndDropNode
            if (r1 == 0) goto L13
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r0.undelegate(r1)
        L13:
            r0.target = r2
            r0.createAndAttachDragAndDropModifierNode()
        L18:
            return
    }
}
