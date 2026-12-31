package androidx.compose.ui.node;
/* compiled from: DelegatableNode.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"requireView", "Landroid/view/View;", "Landroidx/compose/ui/node/DelegatableNode;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DelegatableNode_androidKt {
    public static final android.view.View requireView(androidx.compose.ui.node.DelegatableNode r1) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot get View because the Modifier node is not currently attached."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lf:
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r1)
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View r1 = (android.view.View) r1
            return r1
    }
}
