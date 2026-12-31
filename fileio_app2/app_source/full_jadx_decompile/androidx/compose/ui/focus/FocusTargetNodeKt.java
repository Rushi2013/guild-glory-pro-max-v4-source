package androidx.compose.ui.focus;
/* compiled from: FocusTargetNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"focusTransactionManager", "Landroidx/compose/ui/focus/FocusTransactionManager;", "Landroidx/compose/ui/focus/FocusTargetNode;", "getFocusTransactionManager", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTransactionManager;", "invalidateFocusTarget", "", "requireTransactionManager", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusTargetNodeKt {
    public static final /* synthetic */ androidx.compose.ui.focus.FocusTransactionManager access$getFocusTransactionManager(androidx.compose.ui.focus.FocusTargetNode r0) {
            androidx.compose.ui.focus.FocusTransactionManager r0 = getFocusTransactionManager(r0)
            return r0
    }

    private static final androidx.compose.ui.focus.FocusTransactionManager getFocusTransactionManager(androidx.compose.ui.focus.FocusTargetNode r0) {
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator$ui_release()
            if (r0 == 0) goto L21
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            if (r0 == 0) goto L21
            androidx.compose.ui.node.Owner r0 = r0.getOwner$ui_release()
            if (r0 == 0) goto L21
            androidx.compose.ui.focus.FocusOwner r0 = r0.getFocusOwner()
            if (r0 == 0) goto L21
            androidx.compose.ui.focus.FocusTransactionManager r0 = r0.getFocusTransactionManager()
            goto L22
        L21:
            r0 = 0
        L22:
            return r0
    }

    public static final void invalidateFocusTarget(androidx.compose.ui.focus.FocusTargetNode r1) {
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.focus.FocusOwner r0 = r0.getFocusOwner()
            r0.scheduleInvalidation(r1)
            return
    }

    public static final androidx.compose.ui.focus.FocusTransactionManager requireTransactionManager(androidx.compose.ui.focus.FocusTargetNode r0) {
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.focus.FocusOwner r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.FocusTransactionManager r0 = r0.getFocusTransactionManager()
            return r0
    }
}
