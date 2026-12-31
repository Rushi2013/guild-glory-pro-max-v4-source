package androidx.compose.ui.draganddrop;
/* compiled from: DragAndDropNode.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a1\u0010\u0000\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\n\u001a\u001e\u0010\u000b\u001a\u00020\b*\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001a4\u0010\u0012\u001a\u0004\u0018\u0001H\u0013\"\b\b\u0000\u0010\u0013*\u00020\u0014*\u0002H\u00132\u0014\b\u0004\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u00020\b0\u0003H\u0082\b¢\u0006\u0002\u0010\u0016\u001a/\u0010\u0017\u001a\u00020\u0011\"\b\b\u0000\u0010\u0013*\u00020\u0014*\u0002H\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u00020\u00190\u0003H\u0002¢\u0006\u0002\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"DragAndDropModifierNode", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "shouldStartDragAndDrop", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Lkotlin/ParameterName;", "name", "event", "", "target", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "contains", "position", "Landroidx/compose/ui/geometry/Offset;", "contains-Uv8p0NA", "(Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;J)Z", "dispatchEntered", "", "firstDescendantOrNull", "T", "Landroidx/compose/ui/node/TraversableNode;", "predicate", "(Landroidx/compose/ui/node/TraversableNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/TraversableNode;", "traverseSelfAndDescendants", "block", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "(Landroidx/compose/ui/node/TraversableNode;Lkotlin/jvm/functions/Function1;)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragAndDropNodeKt {
    public static final androidx.compose.ui.draganddrop.DragAndDropModifierNode DragAndDropModifierNode() {
            androidx.compose.ui.draganddrop.DragAndDropNode r0 = new androidx.compose.ui.draganddrop.DragAndDropNode
            androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$1 r1 = androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.<init>(r1)
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r0
            return r0
    }

    public static final androidx.compose.ui.draganddrop.DragAndDropModifierNode DragAndDropModifierNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, java.lang.Boolean> r2, androidx.compose.ui.draganddrop.DragAndDropTarget r3) {
            androidx.compose.ui.draganddrop.DragAndDropNode r0 = new androidx.compose.ui.draganddrop.DragAndDropNode
            androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$2 r1 = new androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$2
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.<init>(r1)
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r0
            return r0
    }

    /* renamed from: access$contains-Uv8p0NA  reason: not valid java name */
    public static final /* synthetic */ boolean m3472access$containsUv8p0NA(androidx.compose.ui.draganddrop.DragAndDropModifierNode r0, long r1) {
            boolean r0 = m3473containsUv8p0NA(r0, r1)
            return r0
    }

    public static final /* synthetic */ void access$dispatchEntered(androidx.compose.ui.draganddrop.DragAndDropTarget r0, androidx.compose.ui.draganddrop.DragAndDropEvent r1) {
            dispatchEntered(r0, r1)
            return
    }

    public static final /* synthetic */ void access$traverseSelfAndDescendants(androidx.compose.ui.node.TraversableNode r0, kotlin.jvm.functions.Function1 r1) {
            traverseSelfAndDescendants(r0, r1)
            return
    }

    /* renamed from: contains-Uv8p0NA  reason: not valid java name */
    private static final boolean m3473containsUv8p0NA(androidx.compose.ui.draganddrop.DragAndDropModifierNode r5, long r6) {
            androidx.compose.ui.Modifier$Node r0 = r5.getNode()
            boolean r0 = r0.isAttached()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            androidx.compose.ui.node.DelegatableNode r5 = (androidx.compose.ui.node.DelegatableNode) r5
            androidx.compose.ui.node.LayoutNode r5 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r5)
            androidx.compose.ui.layout.LayoutCoordinates r5 = r5.getCoordinates()
            boolean r0 = r5.isAttached()
            if (r0 != 0) goto L1d
            return r1
        L1d:
            long r2 = r5.mo5183getSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            long r3 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(r5)
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r0 = (float) r0
            float r0 = r0 + r5
            float r2 = (float) r2
            float r2 = r2 + r3
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 > 0) goto L52
            int r5 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r5 > 0) goto L52
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 > 0) goto L52
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 > 0) goto L52
            r1 = 1
        L52:
            return r1
    }

    private static final void dispatchEntered(androidx.compose.ui.draganddrop.DragAndDropTarget r0, androidx.compose.ui.draganddrop.DragAndDropEvent r1) {
            r0.onEntered(r1)
            r0.onMoved(r1)
            return
    }

    private static final <T extends androidx.compose.ui.node.TraversableNode> T firstDescendantOrNull(T r2, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r3) {
            androidx.compose.ui.Modifier$Node r0 = r2.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            androidx.compose.ui.draganddrop.DragAndDropNodeKt$firstDescendantOrNull$1 r1 = new androidx.compose.ui.draganddrop.DragAndDropNodeKt$firstDescendantOrNull$1
            r1.<init>(r3, r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.node.TraversableNodeKt.traverseDescendants(r2, r1)
            T r2 = r0.element
            androidx.compose.ui.node.TraversableNode r2 = (androidx.compose.ui.node.TraversableNode) r2
            return r2
    }

    private static final <T extends androidx.compose.ui.node.TraversableNode> void traverseSelfAndDescendants(T r2, kotlin.jvm.functions.Function1<? super T, ? extends androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction> r3) {
            java.lang.Object r0 = r3.invoke(r2)
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r1 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal
            if (r0 == r1) goto L9
            return
        L9:
            androidx.compose.ui.node.TraversableNodeKt.traverseDescendants(r2, r3)
            return
    }
}
