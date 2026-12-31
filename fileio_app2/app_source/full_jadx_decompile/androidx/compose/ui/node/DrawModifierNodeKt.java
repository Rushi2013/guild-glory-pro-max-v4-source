package androidx.compose.ui.node;
/* compiled from: DrawModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"invalidateDraw", "", "Landroidx/compose/ui/node/DrawModifierNode;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawModifierNodeKt {
    public static final void invalidateDraw(androidx.compose.ui.node.DrawModifierNode r1) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L18
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r0 = 1
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.node.NodeCoordinator r1 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r1, r0)
            r1.invalidateLayer()
        L18:
            return
    }
}
