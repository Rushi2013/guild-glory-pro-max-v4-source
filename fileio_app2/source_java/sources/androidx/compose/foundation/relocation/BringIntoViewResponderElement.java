package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewResponder.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\f\u0010\u0010\u001a\u00020\u000e*\u00020\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewResponderElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;", "responder", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "(Landroidx/compose/foundation/relocation/BringIntoViewResponder;)V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BringIntoViewResponderElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.relocation.BringIntoViewResponderNode> {
    private final androidx.compose.foundation.relocation.BringIntoViewResponder responder;

    public BringIntoViewResponderElement(androidx.compose.foundation.relocation.BringIntoViewResponder r1) {
            r0 = this;
            r0.<init>()
            r0.responder = r1
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.relocation.BringIntoViewResponderNode create() {
            r2 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode
            androidx.compose.foundation.relocation.BringIntoViewResponder r1 = r2.responder
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewResponderNode create() {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 == r2) goto L15
            boolean r0 = r2 instanceof androidx.compose.foundation.relocation.BringIntoViewResponderElement
            if (r0 == 0) goto L13
            androidx.compose.foundation.relocation.BringIntoViewResponder r0 = r1.responder
            androidx.compose.foundation.relocation.BringIntoViewResponderElement r2 = (androidx.compose.foundation.relocation.BringIntoViewResponderElement) r2
            androidx.compose.foundation.relocation.BringIntoViewResponder r2 = r2.responder
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 == 0) goto L13
            goto L15
        L13:
            r2 = 0
            goto L16
        L15:
            r2 = 1
        L16:
            return r2
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponder r0 = r1.responder
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = "bringIntoViewResponder"
            r3.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            java.lang.String r0 = "responder"
            androidx.compose.foundation.relocation.BringIntoViewResponder r1 = r2.responder
            r3.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.relocation.BringIntoViewResponderNode r2) {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponder r0 = r1.responder
            r2.setResponder(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.relocation.BringIntoViewResponderNode r1) {
            r0 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r1 = (androidx.compose.foundation.relocation.BringIntoViewResponderNode) r1
            r0.update2(r1)
            return
    }
}
