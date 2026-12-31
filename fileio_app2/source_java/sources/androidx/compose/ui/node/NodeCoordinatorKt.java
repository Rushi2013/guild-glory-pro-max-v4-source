package androidx.compose.ui.node;
/* compiled from: NodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\b"}, d2 = {"nextUntil", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "type", "Landroidx/compose/ui/node/NodeKind;", "stopType", "nextUntil-hw7D004", "(Landroidx/compose/ui/node/DelegatableNode;II)Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NodeCoordinatorKt {
    /* renamed from: access$nextUntil-hw7D004  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier.Node m5407access$nextUntilhw7D004(androidx.compose.ui.node.DelegatableNode r0, int r1, int r2) {
            androidx.compose.ui.Modifier$Node r0 = m5408nextUntilhw7D004(r0, r1, r2)
            return r0
    }

    /* renamed from: nextUntil-hw7D004  reason: not valid java name */
    private static final androidx.compose.ui.Modifier.Node m5408nextUntilhw7D004(androidx.compose.ui.node.DelegatableNode r3, int r4, int r5) {
            androidx.compose.ui.Modifier$Node r3 = r3.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            r0 = 0
            if (r3 != 0) goto Lc
            return r0
        Lc:
            int r1 = r3.getAggregateChildKindSet$ui_release()
            r1 = r1 & r4
            if (r1 != 0) goto L14
            return r0
        L14:
            if (r3 == 0) goto L28
            int r1 = r3.getKindSet$ui_release()
            r2 = r1 & r5
            if (r2 == 0) goto L1f
            return r0
        L1f:
            r1 = r1 & r4
            if (r1 == 0) goto L23
            return r3
        L23:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L14
        L28:
            return r0
    }
}
