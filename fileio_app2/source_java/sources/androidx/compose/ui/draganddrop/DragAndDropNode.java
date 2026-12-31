package androidx.compose.ui.draganddrop;
/* compiled from: DragAndDropNode.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001(B*\u0012#\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J;\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00160\u0005¢\u0006\u0002\b\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010!\u001a\u00020\u0016H\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010'\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "onDragAndDropStart", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Lkotlin/ParameterName;", "name", "event", "Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "(Lkotlin/jvm/functions/Function1;)V", "lastChildDragAndDropModifierNode", "thisDragAndDropTarget", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "acceptDragAndDropTransfer", "", "startEvent", "drag", "", "transferData", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "decorationSize", "Landroidx/compose/ui/geometry/Size;", "drawDragDecoration", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "drag-12SF9DM", "(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)V", "onChanged", "onDetach", "onDrop", "onEnded", "onEntered", "onExited", "onMoved", "onStarted", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragAndDropNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode, androidx.compose.ui.draganddrop.DragAndDropModifierNode {
    public static final int $stable = 0;
    public static final androidx.compose.ui.draganddrop.DragAndDropNode.Companion Companion = null;
    private androidx.compose.ui.draganddrop.DragAndDropModifierNode lastChildDragAndDropModifierNode;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, androidx.compose.ui.draganddrop.DragAndDropTarget> onDragAndDropStart;
    private androidx.compose.ui.draganddrop.DragAndDropTarget thisDragAndDropTarget;
    private final java.lang.Object traverseKey;

    /* compiled from: DragAndDropNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode$Companion;", "", "()V", "DragAndDropTraversableKey", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {

        /* compiled from: DragAndDropNode.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode$Companion$DragAndDropTraversableKey;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        private static final class DragAndDropTraversableKey {
            public static final androidx.compose.ui.draganddrop.DragAndDropNode.Companion.DragAndDropTraversableKey INSTANCE = null;

            static {
                    androidx.compose.ui.draganddrop.DragAndDropNode$Companion$DragAndDropTraversableKey r0 = new androidx.compose.ui.draganddrop.DragAndDropNode$Companion$DragAndDropTraversableKey
                    r0.<init>()
                    androidx.compose.ui.draganddrop.DragAndDropNode.Companion.DragAndDropTraversableKey.INSTANCE = r0
                    return
            }

            private DragAndDropTraversableKey() {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.ui.draganddrop.DragAndDropNode$Companion r0 = new androidx.compose.ui.draganddrop.DragAndDropNode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.draganddrop.DragAndDropNode.Companion = r0
            r0 = 8
            androidx.compose.ui.draganddrop.DragAndDropNode.$stable = r0
            return
    }

    public DragAndDropNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, ? extends androidx.compose.ui.draganddrop.DragAndDropTarget> r1) {
            r0 = this;
            r0.<init>()
            r0.onDragAndDropStart = r1
            androidx.compose.ui.draganddrop.DragAndDropNode$Companion$DragAndDropTraversableKey r1 = androidx.compose.ui.draganddrop.DragAndDropNode.Companion.DragAndDropTraversableKey.INSTANCE
            r0.traverseKey = r1
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnDragAndDropStart$p(androidx.compose.ui.draganddrop.DragAndDropNode r0) {
            kotlin.jvm.functions.Function1<androidx.compose.ui.draganddrop.DragAndDropEvent, androidx.compose.ui.draganddrop.DragAndDropTarget> r0 = r0.onDragAndDropStart
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.draganddrop.DragAndDropTarget access$getThisDragAndDropTarget$p(androidx.compose.ui.draganddrop.DragAndDropNode r0) {
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r0.thisDragAndDropTarget
            return r0
    }

    public static final /* synthetic */ void access$setLastChildDragAndDropModifierNode$p(androidx.compose.ui.draganddrop.DragAndDropNode r0, androidx.compose.ui.draganddrop.DragAndDropModifierNode r1) {
            r0.lastChildDragAndDropModifierNode = r1
            return
    }

    public static final /* synthetic */ void access$setThisDragAndDropTarget$p(androidx.compose.ui.draganddrop.DragAndDropNode r0, androidx.compose.ui.draganddrop.DragAndDropTarget r1) {
            r0.thisDragAndDropTarget = r1
            return
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropModifierNode
    public boolean acceptDragAndDropTransfer(androidx.compose.ui.draganddrop.DragAndDropEvent r4) {
            r3 = this;
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            r1 = r3
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
            androidx.compose.ui.draganddrop.DragAndDropNode$acceptDragAndDropTransfer$1 r2 = new androidx.compose.ui.draganddrop.DragAndDropNode$acceptDragAndDropTransfer$1
            r2.<init>(r4, r3, r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.draganddrop.DragAndDropNodeKt.access$traverseSelfAndDescendants(r1, r2)
            boolean r4 = r0.element
            return r4
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropModifierNode
    /* renamed from: drag-12SF9DM */
    public void mo3471drag12SF9DM(androidx.compose.ui.draganddrop.DragAndDropTransferData r2, long r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5) {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.draganddrop.DragAndDropManager r0 = r0.getDragAndDropManager()
            r0.mo3470drag12SF9DM(r2, r3, r5)
            return
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.Object r0 = r1.traverseKey
            return r0
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public void onChanged(androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r1.thisDragAndDropTarget
            if (r0 != 0) goto Lc
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r1.lastChildDragAndDropModifierNode
            if (r0 == 0) goto Lf
            r0.onChanged(r2)
            goto Lf
        Lc:
            r0.onChanged(r2)
        Lf:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            r0 = 0
            r1.thisDragAndDropTarget = r0
            r1.lastChildDragAndDropModifierNode = r0
            return
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public boolean onDrop(androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r1.lastChildDragAndDropModifierNode
            if (r0 != 0) goto Lf
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r1.thisDragAndDropTarget
            if (r0 == 0) goto Ld
            boolean r2 = r0.onDrop(r2)
            goto L13
        Ld:
            r2 = 0
            goto L13
        Lf:
            boolean r2 = r0.onDrop(r2)
        L13:
            return r2
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public void onEnded(androidx.compose.ui.draganddrop.DragAndDropEvent r3) {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.TraversableNode r0 = (androidx.compose.ui.node.TraversableNode) r0
            androidx.compose.ui.draganddrop.DragAndDropNode$onEnded$1 r1 = new androidx.compose.ui.draganddrop.DragAndDropNode$onEnded$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.draganddrop.DragAndDropNodeKt.access$traverseSelfAndDescendants(r0, r1)
            return
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public void onEntered(androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r1.thisDragAndDropTarget
            if (r0 != 0) goto Lc
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r1.lastChildDragAndDropModifierNode
            if (r0 == 0) goto Lf
            r0.onEntered(r2)
            goto Lf
        Lc:
            r0.onEntered(r2)
        Lf:
            return
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public void onExited(androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r1.thisDragAndDropTarget
            if (r0 == 0) goto L7
            r0.onExited(r2)
        L7:
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r1.lastChildDragAndDropModifierNode
            if (r0 == 0) goto Le
            r0.onExited(r2)
        Le:
            r2 = 0
            r1.lastChildDragAndDropModifierNode = r2
            return
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public void onMoved(androidx.compose.ui.draganddrop.DragAndDropEvent r5) {
            r4 = this;
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r4.lastChildDragAndDropModifierNode
            if (r0 == 0) goto L11
            long r1 = androidx.compose.ui.draganddrop.DragAndDrop_androidKt.getPositionInRoot(r5)
            boolean r1 = androidx.compose.ui.draganddrop.DragAndDropNodeKt.m3472access$containsUv8p0NA(r0, r1)
            r2 = 1
            if (r1 != r2) goto L11
            r1 = r0
            goto L35
        L11:
            r1 = r4
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
            androidx.compose.ui.Modifier$Node r2 = r1.getNode()
            boolean r2 = r2.isAttached()
            if (r2 != 0) goto L20
            r1 = 0
            goto L33
        L20:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstDescendantOrNull$1 r3 = new androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstDescendantOrNull$1
            r3.<init>(r2, r4, r5)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.node.TraversableNodeKt.traverseDescendants(r1, r3)
            T r1 = r2.element
            androidx.compose.ui.node.TraversableNode r1 = (androidx.compose.ui.node.TraversableNode) r1
        L33:
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r1 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r1
        L35:
            if (r1 == 0) goto L47
            if (r0 != 0) goto L47
            r0 = r1
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = (androidx.compose.ui.draganddrop.DragAndDropTarget) r0
            androidx.compose.ui.draganddrop.DragAndDropNodeKt.access$dispatchEntered(r0, r5)
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r4.thisDragAndDropTarget
            if (r0 == 0) goto L77
            r0.onExited(r5)
            goto L77
        L47:
            if (r1 != 0) goto L56
            if (r0 == 0) goto L56
            androidx.compose.ui.draganddrop.DragAndDropTarget r2 = r4.thisDragAndDropTarget
            if (r2 == 0) goto L52
            androidx.compose.ui.draganddrop.DragAndDropNodeKt.access$dispatchEntered(r2, r5)
        L52:
            r0.onExited(r5)
            goto L77
        L56:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r2 != 0) goto L6a
            if (r1 == 0) goto L64
            r2 = r1
            androidx.compose.ui.draganddrop.DragAndDropTarget r2 = (androidx.compose.ui.draganddrop.DragAndDropTarget) r2
            androidx.compose.ui.draganddrop.DragAndDropNodeKt.access$dispatchEntered(r2, r5)
        L64:
            if (r0 == 0) goto L77
            r0.onExited(r5)
            goto L77
        L6a:
            if (r1 == 0) goto L70
            r1.onMoved(r5)
            goto L77
        L70:
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r4.thisDragAndDropTarget
            if (r0 == 0) goto L77
            r0.onMoved(r5)
        L77:
            r4.lastChildDragAndDropModifierNode = r1
            return
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public void onStarted(androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropTarget r0 = r1.thisDragAndDropTarget
            if (r0 != 0) goto Lc
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r1.lastChildDragAndDropModifierNode
            if (r0 == 0) goto Lf
            r0.onStarted(r2)
            goto Lf
        Lc:
            r0.onStarted(r2)
        Lf:
            return
    }
}
