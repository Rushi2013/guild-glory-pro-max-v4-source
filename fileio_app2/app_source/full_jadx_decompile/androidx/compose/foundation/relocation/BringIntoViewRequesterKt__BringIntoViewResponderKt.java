package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewResponder.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0006H\u0000\u001a!\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"bringIntoViewResponder", "Landroidx/compose/ui/Modifier;", "responder", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "findBringIntoViewParent", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "Landroidx/compose/ui/node/DelegatableNode;", "localRectOf", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "sourceCoordinates", "rect", "localRectOf$BringIntoViewRequesterKt__BringIntoViewResponderKt", "foundation_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class BringIntoViewRequesterKt__BringIntoViewResponderKt {
    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$localRectOf(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, androidx.compose.ui.geometry.Rect r2) {
            androidx.compose.ui.geometry.Rect r0 = localRectOf$BringIntoViewRequesterKt__BringIntoViewResponderKt(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier bringIntoViewResponder(androidx.compose.ui.Modifier r1, androidx.compose.foundation.relocation.BringIntoViewResponder r2) {
            androidx.compose.foundation.relocation.BringIntoViewResponderElement r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static final androidx.compose.foundation.relocation.BringIntoViewParent findBringIntoViewParent(androidx.compose.ui.node.DelegatableNode r1) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$TraverseKey r0 = androidx.compose.foundation.relocation.BringIntoViewResponderNode.TraverseKey
            androidx.compose.ui.node.TraversableNode r0 = androidx.compose.ui.node.TraversableNodeKt.findNearestAncestor(r1, r0)
            androidx.compose.foundation.relocation.BringIntoViewParent r0 = (androidx.compose.foundation.relocation.BringIntoViewParent) r0
            if (r0 != 0) goto L1a
            androidx.compose.foundation.relocation.BringIntoViewParent r0 = androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt.defaultBringIntoViewParent(r1)
        L1a:
            return r0
    }

    private static final androidx.compose.ui.geometry.Rect localRectOf$BringIntoViewRequesterKt__BringIntoViewResponderKt(androidx.compose.ui.layout.LayoutCoordinates r1, androidx.compose.ui.layout.LayoutCoordinates r2, androidx.compose.ui.geometry.Rect r3) {
            r0 = 0
            androidx.compose.ui.geometry.Rect r1 = r1.localBoundingBoxOf(r2, r0)
            long r1 = r1.m3634getTopLeftF1C5BW0()
            androidx.compose.ui.geometry.Rect r1 = r3.m3636translatek4lQ0M(r1)
            return r1
    }
}
