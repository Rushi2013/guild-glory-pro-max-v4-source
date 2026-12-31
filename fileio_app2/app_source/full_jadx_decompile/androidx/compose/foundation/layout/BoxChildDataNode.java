package androidx.compose.foundation.layout;
/* compiled from: Box.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u0000*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/BoxChildDataNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "alignment", "Landroidx/compose/ui/Alignment;", "matchParentSize", "", "(Landroidx/compose/ui/Alignment;Z)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "setAlignment", "(Landroidx/compose/ui/Alignment;)V", "getMatchParentSize", "()Z", "setMatchParentSize", "(Z)V", "modifyParentData", "Landroidx/compose/ui/unit/Density;", "parentData", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BoxChildDataNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.ParentDataModifierNode {
    private androidx.compose.ui.Alignment alignment;
    private boolean matchParentSize;

    public BoxChildDataNode(androidx.compose.ui.Alignment r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.alignment = r1
            r0.matchParentSize = r2
            return
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final boolean getMatchParentSize() {
            r1 = this;
            boolean r0 = r1.matchParentSize
            return r0
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public androidx.compose.foundation.layout.BoxChildDataNode modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            return r0
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public /* bridge */ /* synthetic */ java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.foundation.layout.BoxChildDataNode r1 = r0.modifyParentData(r1, r2)
            return r1
    }

    public final void setAlignment(androidx.compose.ui.Alignment r1) {
            r0 = this;
            r0.alignment = r1
            return
    }

    public final void setMatchParentSize(boolean r1) {
            r0 = this;
            r0.matchParentSize = r1
            return
    }
}
