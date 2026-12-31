package androidx.compose.ui.layout;
/* compiled from: LookaheadLayoutCoordinates.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"rootLookaheadDelegate", "Landroidx/compose/ui/node/LookaheadDelegate;", "getRootLookaheadDelegate", "(Landroidx/compose/ui/node/LookaheadDelegate;)Landroidx/compose/ui/node/LookaheadDelegate;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LookaheadLayoutCoordinatesKt {
    public static final androidx.compose.ui.node.LookaheadDelegate getRootLookaheadDelegate(androidx.compose.ui.node.LookaheadDelegate r2) {
            androidx.compose.ui.node.LayoutNode r2 = r2.getLayoutNode()
        L4:
            androidx.compose.ui.node.LayoutNode r0 = r2.getParent$ui_release()
            r1 = 0
            if (r0 == 0) goto L10
            androidx.compose.ui.node.LayoutNode r0 = r0.getLookaheadRoot$ui_release()
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L3d
            androidx.compose.ui.node.LayoutNode r0 = r2.getParent$ui_release()
            if (r0 == 0) goto L1d
            androidx.compose.ui.node.LayoutNode r1 = r0.getLookaheadRoot$ui_release()
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r0 = r1.isVirtualLookaheadRoot$ui_release()
            if (r0 == 0) goto L2e
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L4
        L2e:
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.node.LayoutNode r2 = r2.getLookaheadRoot$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L4
        L3d:
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.LookaheadDelegate r2 = r2.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
    }
}
