package androidx.compose.foundation.draganddrop;
/* compiled from: DragAndDropTarget.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\u0012!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0013\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\f\u0010\u001a\u001a\u00020\u0018*\u00020\u001bH\u0016R,\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/draganddrop/DropTargetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/draganddrop/DragAndDropTargetNode;", "shouldStartDragAndDrop", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Lkotlin/ParameterName;", "name", "event", "", "target", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/DragAndDropTarget;)V", "getShouldStartDragAndDrop", "()Lkotlin/jvm/functions/Function1;", "getTarget", "()Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DropTargetElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.draganddrop.DragAndDropTargetNode> {
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> shouldStartDragAndDrop;
    private final androidx.compose.ui.draganddrop.DragAndDropTarget target;

    public DropTargetElement(kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1, androidx.compose.ui.draganddrop.DragAndDropTarget r2) {
            r0 = this;
            r0.<init>()
            r0.shouldStartDragAndDrop = r1
            r0.target = r2
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.draganddrop.DragAndDropTargetNode create() {
            r3 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r3.target
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1 = r3.shouldStartDragAndDrop
            androidx.compose.foundation.draganddrop.DragAndDropTargetNode r2 = new androidx.compose.foundation.draganddrop.DragAndDropTargetNode
            r2.<init>(r1, r0)
            return r2
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.draganddrop.DragAndDropTargetNode create() {
            r1 = this;
            androidx.compose.foundation.draganddrop.DragAndDropTargetNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.draganddrop.DropTargetElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.draganddrop.DragAndDropTarget r1 = r4.target
            androidx.compose.foundation.draganddrop.DropTargetElement r5 = (androidx.compose.foundation.draganddrop.DropTargetElement) r5
            androidx.compose.ui.draganddrop.DragAndDropTarget r3 = r5.target
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1 = r4.shouldStartDragAndDrop
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r5 = r5.shouldStartDragAndDrop
            if (r1 != r5) goto L1e
            goto L1f
        L1e:
            r0 = r2
        L1f:
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> getShouldStartDragAndDrop() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r0 = r1.shouldStartDragAndDrop
            return r0
    }

    public final androidx.compose.ui.draganddrop.DragAndDropTarget getTarget() {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r1.target
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r2.target
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1 = r2.shouldStartDragAndDrop
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "dropTarget"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "target"
            androidx.compose.ui.draganddrop.DragAndDropTarget r2 = r3.target
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "shouldStartDragAndDrop"
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1 = r3.shouldStartDragAndDrop
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.draganddrop.DragAndDropTargetNode r3) {
            r2 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r2.target
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r1 = r2.shouldStartDragAndDrop
            r3.update(r1, r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.draganddrop.DragAndDropTargetNode r1) {
            r0 = this;
            androidx.compose.foundation.draganddrop.DragAndDropTargetNode r1 = (androidx.compose.foundation.draganddrop.DragAndDropTargetNode) r1
            r0.update2(r1)
            return
    }
}
