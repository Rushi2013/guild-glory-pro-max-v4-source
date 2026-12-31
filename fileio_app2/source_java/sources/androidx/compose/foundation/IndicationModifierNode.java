package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/IndicationModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "indicationNode", "Landroidx/compose/ui/node/DelegatableNode;", "(Landroidx/compose/ui/node/DelegatableNode;)V", "update", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class IndicationModifierNode extends androidx.compose.ui.node.DelegatingNode {
    private androidx.compose.ui.node.DelegatableNode indicationNode;

    public IndicationModifierNode(androidx.compose.ui.node.DelegatableNode r1) {
            r0 = this;
            r0.<init>()
            r0.indicationNode = r1
            r0.delegate(r1)
            return
    }

    public final void update(androidx.compose.ui.node.DelegatableNode r2) {
            r1 = this;
            androidx.compose.ui.node.DelegatableNode r0 = r1.indicationNode
            r1.undelegate(r0)
            r1.indicationNode = r2
            r1.delegate(r2)
            return
    }
}
