package androidx.compose.ui.node;
/* compiled from: LayoutNodeDrawScope.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"nextDrawNode", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNodeDrawScopeKt {
    public static final /* synthetic */ androidx.compose.ui.Modifier.Node access$nextDrawNode(androidx.compose.ui.node.DelegatableNode r0) {
            androidx.compose.ui.Modifier$Node r0 = nextDrawNode(r0)
            return r0
    }

    private static final androidx.compose.ui.Modifier.Node nextDrawNode(androidx.compose.ui.node.DelegatableNode r4) {
            r0 = 4
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            r1 = 2
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r4 = r4.getNode()
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            r2 = 0
            if (r4 != 0) goto L16
            return r2
        L16:
            int r3 = r4.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto L1e
            return r2
        L1e:
            if (r4 == 0) goto L35
            int r3 = r4.getKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto L28
            return r2
        L28:
            int r3 = r4.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L30
            return r4
        L30:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L1e
        L35:
            return r2
    }
}
