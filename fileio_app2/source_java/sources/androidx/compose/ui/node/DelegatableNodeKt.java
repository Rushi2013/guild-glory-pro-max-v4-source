package androidx.compose.ui.node;
/* compiled from: DelegatableNode.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a\u001a\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002\u001a5\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\u000b\u0018\u00010\n\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\rH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u0007H\u0000\u001aA\u0010\u0012\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\"\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\n\u0010\u001b\u001a\u00020\u0005*\u00020\u0002\u001a3\u0010\u001c\u001a\u0004\u0018\u0001H\u000b\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\u001d*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\rH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u0007*\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0000\u001a\u0016\u0010\"\u001a\u0004\u0018\u00010\u0007*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002\u001a\"\u0010#\u001a\u00020$*\u00020\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\rH\u0000ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\n\u0010'\u001a\u00020(*\u00020\u0002\u001a\n\u0010)\u001a\u00020**\u00020\u0002\u001a\n\u0010+\u001a\u00020,*\u00020\u0002\u001a\n\u0010-\u001a\u00020.*\u00020\u0002\u001a\f\u0010/\u001a\u000200*\u00020\u0002H\u0000\u001a\f\u00101\u001a\u000202*\u00020\u0002H\u0000\u001aK\u00103\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\b\b\u0002\u00104\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a3\u00103\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00104\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\b\u001aA\u00107\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a)\u00107\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\b\u001aA\u0010:\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b;\u00109\u001a)\u0010:\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\b\u001aA\u0010<\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b=\u00109\u001a)\u0010<\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\b\u001a3\u0010<\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00104\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\b\u001aM\u0010>\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001aA\u0010B\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\bC\u00109\u001aA\u0010D\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\bE\u00109\u001aA\u0010F\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\bG\u00109\u001a)\u0010F\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0015H\u0080\b\u001aA\u0010H\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u00010\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\bI\u00109\u001a)\u0010H\u001a\u00020\u0005*\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0015H\u0080\b\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J"}, d2 = {"isDelegationRoot", "", "Landroidx/compose/ui/node/DelegatableNode;", "(Landroidx/compose/ui/node/DelegatableNode;)Z", "addLayoutNodeChildren", "", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Node;", "node", "ancestors", "", "T", "type", "Landroidx/compose/ui/node/NodeKind;", "ancestors-64DMado", "(Landroidx/compose/ui/node/DelegatableNode;I)Ljava/util/List;", "asLayoutModifierNode", "Landroidx/compose/ui/node/LayoutModifierNode;", "dispatchForKind", "kind", "block", "Lkotlin/Function1;", "dispatchForKind-6rFNWt0", "(Landroidx/compose/ui/Modifier$Node;ILkotlin/jvm/functions/Function1;)V", "has", "has-64DMado", "(Landroidx/compose/ui/node/DelegatableNode;I)Z", "invalidateSubtree", "nearestAncestor", "", "nearestAncestor-64DMado", "(Landroidx/compose/ui/node/DelegatableNode;I)Ljava/lang/Object;", "mask", "", "pop", "requireCoordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "requireCoordinator-64DMado", "(Landroidx/compose/ui/node/DelegatableNode;I)Landroidx/compose/ui/node/NodeCoordinator;", "requireDensity", "Landroidx/compose/ui/unit/Density;", "requireGraphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "requireLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "requireLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "requireLayoutNode", "Landroidx/compose/ui/node/LayoutNode;", "requireOwner", "Landroidx/compose/ui/node/Owner;", "visitAncestors", "includeSelf", "visitAncestors-Y-YKmho", "(Landroidx/compose/ui/node/DelegatableNode;IZLkotlin/jvm/functions/Function1;)V", "visitChildren", "visitChildren-6rFNWt0", "(Landroidx/compose/ui/node/DelegatableNode;ILkotlin/jvm/functions/Function1;)V", "visitLocalAncestors", "visitLocalAncestors-6rFNWt0", "visitLocalDescendants", "visitLocalDescendants-6rFNWt0", "visitSelfAndAncestors", "untilType", "visitSelfAndAncestors-5BbP62I", "(Landroidx/compose/ui/node/DelegatableNode;IILkotlin/jvm/functions/Function1;)V", "visitSelfAndChildren", "visitSelfAndChildren-6rFNWt0", "visitSelfAndLocalDescendants", "visitSelfAndLocalDescendants-6rFNWt0", "visitSubtree", "visitSubtree-6rFNWt0", "visitSubtreeIf", "visitSubtreeIf-6rFNWt0", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DelegatableNodeKt {
    public static final /* synthetic */ void access$addLayoutNodeChildren(androidx.compose.runtime.collection.MutableVector r0, androidx.compose.ui.Modifier.Node r1) {
            addLayoutNodeChildren(r0, r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.Modifier.Node access$pop(androidx.compose.runtime.collection.MutableVector r0) {
            androidx.compose.ui.Modifier$Node r0 = pop(r0)
            return r0
    }

    private static final void addLayoutNodeChildren(androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Node> r2, androidx.compose.ui.Modifier.Node r3) {
            androidx.compose.ui.node.DelegatableNode r3 = (androidx.compose.ui.node.DelegatableNode) r3
            androidx.compose.ui.node.LayoutNode r3 = requireLayoutNode(r3)
            androidx.compose.runtime.collection.MutableVector r3 = r3.get_children$ui_release()
            int r0 = r3.getSize()
            if (r0 <= 0) goto L29
            int r0 = r0 + (-1)
            java.lang.Object[] r3 = r3.getContent()
        L16:
            r1 = r3[r0]
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            androidx.compose.ui.node.NodeChain r1 = r1.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r1 = r1.getHead$ui_release()
            r2.add(r1)
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L16
        L29:
            return
    }

    /* renamed from: ancestors-64DMado  reason: not valid java name */
    public static final /* synthetic */ <T> java.util.List<T> m5293ancestors64DMado(androidx.compose.ui.node.DelegatableNode r10, int r11) {
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto Ld3
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = requireLayoutNode(r10)
            r1 = 0
            r2 = r1
        L18:
            if (r10 == 0) goto Lcf
            androidx.compose.ui.node.NodeChain r3 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r11
            if (r3 == 0) goto Lba
        L29:
            if (r0 == 0) goto Lba
            int r3 = r0.getKindSet$ui_release()
            r3 = r3 & r11
            if (r3 == 0) goto Lb4
            r3 = r0
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            r3 = r0
            r4 = r1
        L37:
            if (r3 == 0) goto Lb4
            r5 = 3
            java.lang.String r6 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r5, r6)
            boolean r5 = r3 instanceof java.lang.Object
            if (r5 == 0) goto L53
            if (r2 != 0) goto L4c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
        L4c:
            r5 = r2
            java.util.List r5 = (java.util.List) r5
            r2.add(r3)
            goto Lac
        L53:
            r5 = r3
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r11
            if (r5 == 0) goto Lac
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto Lac
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L6a:
            r8 = 1
            if (r5 == 0) goto La9
            r9 = r5
            androidx.compose.ui.Modifier$Node r9 = (androidx.compose.ui.Modifier.Node) r9
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r11
            if (r9 == 0) goto La4
            int r7 = r7 + 1
            if (r7 != r8) goto L7d
            r3 = r5
            goto La4
        L7d:
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 != 0) goto L8e
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
        L8e:
            r8 = r3
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            if (r3 == 0) goto L9c
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 == 0) goto L9b
            r4.add(r3)
        L9b:
            r3 = r1
        L9c:
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 == 0) goto La4
            r4.add(r5)
        La4:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L6a
        La9:
            if (r7 != r8) goto Lac
            goto L37
        Lac:
            r3 = r4
            androidx.compose.runtime.collection.MutableVector r3 = (androidx.compose.runtime.collection.MutableVector) r3
            androidx.compose.ui.Modifier$Node r3 = access$pop(r4)
            goto L37
        Lb4:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L29
        Lba:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto Lcc
            androidx.compose.ui.node.NodeChain r0 = r10.getNodes$ui_release()
            if (r0 == 0) goto Lcc
            androidx.compose.ui.Modifier$Node r0 = r0.getTail$ui_release()
            goto L18
        Lcc:
            r0 = r1
            goto L18
        Lcf:
            r10 = r2
            java.util.List r10 = (java.util.List) r10
            return r2
        Ld3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitAncestors called on an unattached node"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    public static final androidx.compose.ui.node.LayoutModifierNode asLayoutModifierNode(androidx.compose.ui.Modifier.Node r4) {
            r0 = 2
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r2 = r4.getKindSet$ui_release()
            r1 = r1 & r2
            r2 = 0
            if (r1 == 0) goto L42
            boolean r1 = r4 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r1 == 0) goto L14
            androidx.compose.ui.node.LayoutModifierNode r4 = (androidx.compose.ui.node.LayoutModifierNode) r4
            return r4
        L14:
            boolean r1 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r1 == 0) goto L42
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
        L1e:
            if (r4 == 0) goto L42
            boolean r1 = r4 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r1 == 0) goto L27
            androidx.compose.ui.node.LayoutModifierNode r4 = (androidx.compose.ui.node.LayoutModifierNode) r4
            return r4
        L27:
            boolean r1 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r1 == 0) goto L3d
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r3 = r4.getKindSet$ui_release()
            r1 = r1 & r3
            if (r1 == 0) goto L3d
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            goto L1e
        L3d:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L1e
        L42:
            return r2
    }

    /* renamed from: dispatchForKind-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5294dispatchForKind6rFNWt0(androidx.compose.ui.Modifier.Node r7, int r8, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r9) {
            r0 = 0
            r1 = r0
        L2:
            if (r7 == 0) goto L73
            r2 = 3
            java.lang.String r3 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r3)
            boolean r2 = r7 instanceof java.lang.Object
            if (r2 == 0) goto L12
            r9.invoke(r7)
            goto L6b
        L12:
            r2 = r7
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r7.getKindSet$ui_release()
            r2 = r2 & r8
            if (r2 == 0) goto L6b
            boolean r2 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r2 == 0) goto L6b
            r2 = r7
            androidx.compose.ui.node.DelegatingNode r2 = (androidx.compose.ui.node.DelegatingNode) r2
            androidx.compose.ui.Modifier$Node r2 = r2.getDelegate$ui_release()
            r3 = 0
            r4 = r3
        L29:
            r5 = 1
            if (r2 == 0) goto L68
            r6 = r2
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            int r6 = r2.getKindSet$ui_release()
            r6 = r6 & r8
            if (r6 == 0) goto L63
            int r4 = r4 + 1
            if (r4 != r5) goto L3c
            r7 = r2
            goto L63
        L3c:
            r5 = r1
            androidx.compose.runtime.collection.MutableVector r5 = (androidx.compose.runtime.collection.MutableVector) r5
            if (r1 != 0) goto L4d
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r5 = 16
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r5]
            r1.<init>(r5, r3)
            r5 = r1
            androidx.compose.runtime.collection.MutableVector r5 = (androidx.compose.runtime.collection.MutableVector) r5
        L4d:
            r5 = r7
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            if (r7 == 0) goto L5b
            r5 = r1
            androidx.compose.runtime.collection.MutableVector r5 = (androidx.compose.runtime.collection.MutableVector) r5
            if (r1 == 0) goto L5a
            r1.add(r7)
        L5a:
            r7 = r0
        L5b:
            r5 = r1
            androidx.compose.runtime.collection.MutableVector r5 = (androidx.compose.runtime.collection.MutableVector) r5
            if (r1 == 0) goto L63
            r1.add(r2)
        L63:
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            goto L29
        L68:
            if (r4 != r5) goto L6b
            goto L2
        L6b:
            r7 = r1
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            androidx.compose.ui.Modifier$Node r7 = access$pop(r1)
            goto L2
        L73:
            return
    }

    /* renamed from: has-64DMado  reason: not valid java name */
    public static final boolean m5295has64DMado(androidx.compose.ui.node.DelegatableNode r0, int r1) {
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            int r0 = r0.getAggregateChildKindSet$ui_release()
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public static final void invalidateSubtree(androidx.compose.ui.node.DelegatableNode r3) {
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L14
            androidx.compose.ui.node.LayoutNode r3 = requireLayoutNode(r3)
            r0 = 1
            r1 = 0
            r2 = 0
            androidx.compose.ui.node.LayoutNode.invalidateSubtree$default(r3, r2, r0, r1)
        L14:
            return
    }

    public static final boolean isDelegationRoot(androidx.compose.ui.node.DelegatableNode r1) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            if (r0 != r1) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public static final androidx.compose.ui.Modifier.Node nearestAncestor(androidx.compose.ui.node.DelegatableNode r3, int r4) {
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Lf
            java.lang.String r0 = "nearestAncestor called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lf:
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r3 = requireLayoutNode(r3)
        L1b:
            r1 = 0
            if (r3 == 0) goto L4f
            androidx.compose.ui.node.NodeChain r2 = r3.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getHead$ui_release()
            int r2 = r2.getAggregateChildKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L3c
        L2d:
            if (r0 == 0) goto L3c
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L37
            return r0
        L37:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L2d
        L3c:
            androidx.compose.ui.node.LayoutNode r3 = r3.getParent$ui_release()
            if (r3 == 0) goto L4d
            androidx.compose.ui.node.NodeChain r0 = r3.getNodes$ui_release()
            if (r0 == 0) goto L4d
            androidx.compose.ui.Modifier$Node r0 = r0.getTail$ui_release()
            goto L1b
        L4d:
            r0 = r1
            goto L1b
        L4f:
            return r1
    }

    /* renamed from: nearestAncestor-64DMado  reason: not valid java name */
    public static final /* synthetic */ <T> T m5296nearestAncestor64DMado(androidx.compose.ui.node.DelegatableNode r9, int r10) {
            androidx.compose.ui.Modifier$Node r0 = r9.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto Lc0
            androidx.compose.ui.Modifier$Node r0 = r9.getNode()
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r9 = requireLayoutNode(r9)
        L16:
            r1 = 0
            if (r9 == 0) goto Lbf
            androidx.compose.ui.node.NodeChain r2 = r9.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getHead$ui_release()
            int r2 = r2.getAggregateChildKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto Laa
        L28:
            if (r0 == 0) goto Laa
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto La4
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r0
            r3 = r1
        L36:
            if (r2 == 0) goto La4
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L43
            return r2
        L43:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto L9c
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L9c
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L5a:
            r7 = 1
            if (r4 == 0) goto L99
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto L94
            int r6 = r6 + 1
            if (r6 != r7) goto L6d
            r2 = r4
            goto L94
        L6d:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L7e
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L7e:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L8c
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L8b
            r3.add(r2)
        L8b:
            r2 = r1
        L8c:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L94
            r3.add(r4)
        L94:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L5a
        L99:
            if (r6 != r7) goto L9c
            goto L36
        L9c:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = access$pop(r3)
            goto L36
        La4:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L28
        Laa:
            androidx.compose.ui.node.LayoutNode r9 = r9.getParent$ui_release()
            if (r9 == 0) goto Lbc
            androidx.compose.ui.node.NodeChain r0 = r9.getNodes$ui_release()
            if (r0 == 0) goto Lbc
            androidx.compose.ui.Modifier$Node r0 = r0.getTail$ui_release()
            goto L16
        Lbc:
            r0 = r1
            goto L16
        Lbf:
            return r1
        Lc0:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "visitAncestors called on an unattached node"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    private static final androidx.compose.ui.Modifier.Node pop(androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.Modifier.Node> r1) {
            if (r1 == 0) goto L16
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L9
            goto L16
        L9:
            int r0 = r1.getSize()
            int r0 = r0 + (-1)
            java.lang.Object r1 = r1.removeAt(r0)
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            goto L17
        L16:
            r1 = 0
        L17:
            return r1
    }

    /* renamed from: requireCoordinator-64DMado  reason: not valid java name */
    public static final androidx.compose.ui.node.NodeCoordinator m5297requireCoordinator64DMado(androidx.compose.ui.node.DelegatableNode r2, int r3) {
            androidx.compose.ui.Modifier$Node r0 = r2.getNode()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.Modifier$Node r1 = r0.getTail()
            if (r1 == r2) goto L12
            goto L1f
        L12:
            boolean r2 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r3)
            if (r2 == 0) goto L1f
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        L1f:
            return r0
    }

    public static final androidx.compose.ui.unit.Density requireDensity(androidx.compose.ui.node.DelegatableNode r0) {
            androidx.compose.ui.node.LayoutNode r0 = requireLayoutNode(r0)
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            return r0
    }

    public static final androidx.compose.ui.graphics.GraphicsContext requireGraphicsContext(androidx.compose.ui.node.DelegatableNode r0) {
            androidx.compose.ui.node.Owner r0 = requireOwner(r0)
            androidx.compose.ui.graphics.GraphicsContext r0 = r0.getGraphicsContext()
            return r0
    }

    public static final androidx.compose.ui.layout.LayoutCoordinates requireLayoutCoordinates(androidx.compose.ui.node.DelegatableNode r1) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot get LayoutCoordinates, Modifier.Node is not attached."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lf:
            r0 = 2
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.node.NodeCoordinator r1 = m5297requireCoordinator64DMado(r1, r0)
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getCoordinates()
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto L27
            java.lang.String r0 = "LayoutCoordinates is not attached."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L27:
            return r1
    }

    public static final androidx.compose.ui.unit.LayoutDirection requireLayoutDirection(androidx.compose.ui.node.DelegatableNode r0) {
            androidx.compose.ui.node.LayoutNode r0 = requireLayoutNode(r0)
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    public static final androidx.compose.ui.node.LayoutNode requireLayoutNode(androidx.compose.ui.node.DelegatableNode r0) {
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator$ui_release()
            if (r0 == 0) goto Lf
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            return r0
        Lf:
            java.lang.String r0 = "Cannot obtain node coordinator. Is the Modifier.Node attached?"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    public static final androidx.compose.ui.node.Owner requireOwner(androidx.compose.ui.node.DelegatableNode r0) {
            androidx.compose.ui.node.LayoutNode r0 = requireLayoutNode(r0)
            androidx.compose.ui.node.Owner r0 = r0.getOwner$ui_release()
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.String r0 = "This node does not have an owner."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    public static final void visitAncestors(androidx.compose.ui.node.DelegatableNode r1, int r2, boolean r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r4) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L53
            if (r3 == 0) goto L11
            androidx.compose.ui.Modifier$Node r3 = r1.getNode()
            goto L19
        L11:
            androidx.compose.ui.Modifier$Node r3 = r1.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
        L19:
            androidx.compose.ui.node.LayoutNode r1 = requireLayoutNode(r1)
        L1d:
            if (r1 == 0) goto L52
            androidx.compose.ui.node.NodeChain r0 = r1.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
            int r0 = r0.getAggregateChildKindSet$ui_release()
            r0 = r0 & r2
            if (r0 == 0) goto L3f
        L2e:
            if (r3 == 0) goto L3f
            int r0 = r3.getKindSet$ui_release()
            r0 = r0 & r2
            if (r0 == 0) goto L3a
            r4.invoke(r3)
        L3a:
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            goto L2e
        L3f:
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            if (r1 == 0) goto L50
            androidx.compose.ui.node.NodeChain r3 = r1.getNodes$ui_release()
            if (r3 == 0) goto L50
            androidx.compose.ui.Modifier$Node r3 = r3.getTail$ui_release()
            goto L1d
        L50:
            r3 = 0
            goto L1d
        L52:
            return
        L53:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "visitAncestors called on an unattached node"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ void visitAncestors$default(androidx.compose.ui.node.DelegatableNode r0, int r1, boolean r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.ui.Modifier$Node r4 = r0.getNode()
            boolean r4 = r4.isAttached()
            if (r4 == 0) goto L58
            if (r2 == 0) goto L16
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            goto L1e
        L16:
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
        L1e:
            androidx.compose.ui.node.LayoutNode r0 = requireLayoutNode(r0)
        L22:
            if (r0 == 0) goto L57
            androidx.compose.ui.node.NodeChain r4 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r4 = r4.getHead$ui_release()
            int r4 = r4.getAggregateChildKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto L44
        L33:
            if (r2 == 0) goto L44
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto L3f
            r3.invoke(r2)
        L3f:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L33
        L44:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto L55
            androidx.compose.ui.node.NodeChain r2 = r0.getNodes$ui_release()
            if (r2 == 0) goto L55
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L22
        L55:
            r2 = 0
            goto L22
        L57:
            return
        L58:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "visitAncestors called on an unattached node"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: visitAncestors-Y-YKmho  reason: not valid java name */
    public static final /* synthetic */ <T> void m5298visitAncestorsYYKmho(androidx.compose.ui.node.DelegatableNode r8, int r9, boolean r10, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r11) {
            androidx.compose.ui.Modifier$Node r0 = r8.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto Lca
            if (r10 == 0) goto L11
            androidx.compose.ui.Modifier$Node r10 = r8.getNode()
            goto L19
        L11:
            androidx.compose.ui.Modifier$Node r10 = r8.getNode()
            androidx.compose.ui.Modifier$Node r10 = r10.getParent$ui_release()
        L19:
            androidx.compose.ui.node.LayoutNode r8 = requireLayoutNode(r8)
        L1d:
            if (r8 == 0) goto Lc9
            androidx.compose.ui.node.NodeChain r0 = r8.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
            int r0 = r0.getAggregateChildKindSet$ui_release()
            r0 = r0 & r9
            r1 = 0
            if (r0 == 0) goto Lb4
        L2f:
            if (r10 == 0) goto Lb4
            int r0 = r10.getKindSet$ui_release()
            r0 = r0 & r9
            if (r0 == 0) goto Lae
            r0 = r10
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            r0 = r10
            r2 = r1
        L3d:
            if (r0 == 0) goto Lae
            r3 = 3
            java.lang.String r4 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r3, r4)
            boolean r3 = r0 instanceof java.lang.Object
            if (r3 == 0) goto L4d
            r11.invoke(r0)
            goto La6
        L4d:
            r3 = r0
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r3 = r0.getKindSet$ui_release()
            r3 = r3 & r9
            if (r3 == 0) goto La6
            boolean r3 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r3 == 0) goto La6
            r3 = r0
            androidx.compose.ui.node.DelegatingNode r3 = (androidx.compose.ui.node.DelegatingNode) r3
            androidx.compose.ui.Modifier$Node r3 = r3.getDelegate$ui_release()
            r4 = 0
            r5 = r4
        L64:
            r6 = 1
            if (r3 == 0) goto La3
            r7 = r3
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            int r7 = r3.getKindSet$ui_release()
            r7 = r7 & r9
            if (r7 == 0) goto L9e
            int r5 = r5 + 1
            if (r5 != r6) goto L77
            r0 = r3
            goto L9e
        L77:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 != 0) goto L88
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r6 = 16
            androidx.compose.ui.Modifier$Node[] r6 = new androidx.compose.ui.Modifier.Node[r6]
            r2.<init>(r6, r4)
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
        L88:
            r6 = r0
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            if (r0 == 0) goto L96
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L95
            r2.add(r0)
        L95:
            r0 = r1
        L96:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L9e
            r2.add(r3)
        L9e:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L64
        La3:
            if (r5 != r6) goto La6
            goto L3d
        La6:
            r0 = r2
            androidx.compose.runtime.collection.MutableVector r0 = (androidx.compose.runtime.collection.MutableVector) r0
            androidx.compose.ui.Modifier$Node r0 = access$pop(r2)
            goto L3d
        Lae:
            androidx.compose.ui.Modifier$Node r10 = r10.getParent$ui_release()
            goto L2f
        Lb4:
            androidx.compose.ui.node.LayoutNode r8 = r8.getParent$ui_release()
            if (r8 == 0) goto Lc6
            androidx.compose.ui.node.NodeChain r10 = r8.getNodes$ui_release()
            if (r10 == 0) goto Lc6
            androidx.compose.ui.Modifier$Node r10 = r10.getTail$ui_release()
            goto L1d
        Lc6:
            r10 = r1
            goto L1d
        Lc9:
            return
        Lca:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "visitAncestors called on an unattached node"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
    }

    /* renamed from: visitAncestors-Y-YKmho$default  reason: not valid java name */
    public static /* synthetic */ void m5299visitAncestorsYYKmho$default(androidx.compose.ui.node.DelegatableNode r6, int r7, boolean r8, kotlin.jvm.functions.Function1 r9, int r10, java.lang.Object r11) {
            r10 = r10 & 2
            r11 = 0
            if (r10 == 0) goto L6
            r8 = r11
        L6:
            androidx.compose.ui.Modifier$Node r10 = r6.getNode()
            boolean r10 = r10.isAttached()
            if (r10 == 0) goto Lcf
            if (r8 == 0) goto L17
            androidx.compose.ui.Modifier$Node r8 = r6.getNode()
            goto L1f
        L17:
            androidx.compose.ui.Modifier$Node r8 = r6.getNode()
            androidx.compose.ui.Modifier$Node r8 = r8.getParent$ui_release()
        L1f:
            androidx.compose.ui.node.LayoutNode r6 = requireLayoutNode(r6)
        L23:
            if (r6 == 0) goto Lce
            androidx.compose.ui.node.NodeChain r10 = r6.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r10 = r10.getHead$ui_release()
            int r10 = r10.getAggregateChildKindSet$ui_release()
            r10 = r10 & r7
            r0 = 0
            if (r10 == 0) goto Lb9
        L35:
            if (r8 == 0) goto Lb9
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r7
            if (r10 == 0) goto Lb3
            r10 = r8
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            r10 = r8
            r1 = r0
        L43:
            if (r10 == 0) goto Lb3
            r2 = 3
            java.lang.String r3 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r3)
            boolean r2 = r10 instanceof java.lang.Object
            if (r2 == 0) goto L53
            r9.invoke(r10)
            goto Lab
        L53:
            r2 = r10
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r10.getKindSet$ui_release()
            r2 = r2 & r7
            if (r2 == 0) goto Lab
            boolean r2 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r2 == 0) goto Lab
            r2 = r10
            androidx.compose.ui.node.DelegatingNode r2 = (androidx.compose.ui.node.DelegatingNode) r2
            androidx.compose.ui.Modifier$Node r2 = r2.getDelegate$ui_release()
            r3 = r11
        L69:
            r4 = 1
            if (r2 == 0) goto La8
            r5 = r2
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            int r5 = r2.getKindSet$ui_release()
            r5 = r5 & r7
            if (r5 == 0) goto La3
            int r3 = r3 + 1
            if (r3 != r4) goto L7c
            r10 = r2
            goto La3
        L7c:
            r4 = r1
            androidx.compose.runtime.collection.MutableVector r4 = (androidx.compose.runtime.collection.MutableVector) r4
            if (r1 != 0) goto L8d
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r4 = 16
            androidx.compose.ui.Modifier$Node[] r4 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r4, r11)
            r4 = r1
            androidx.compose.runtime.collection.MutableVector r4 = (androidx.compose.runtime.collection.MutableVector) r4
        L8d:
            r4 = r10
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            if (r10 == 0) goto L9b
            r4 = r1
            androidx.compose.runtime.collection.MutableVector r4 = (androidx.compose.runtime.collection.MutableVector) r4
            if (r1 == 0) goto L9a
            r1.add(r10)
        L9a:
            r10 = r0
        L9b:
            r4 = r1
            androidx.compose.runtime.collection.MutableVector r4 = (androidx.compose.runtime.collection.MutableVector) r4
            if (r1 == 0) goto La3
            r1.add(r2)
        La3:
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            goto L69
        La8:
            if (r3 != r4) goto Lab
            goto L43
        Lab:
            r10 = r1
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            androidx.compose.ui.Modifier$Node r10 = access$pop(r1)
            goto L43
        Lb3:
            androidx.compose.ui.Modifier$Node r8 = r8.getParent$ui_release()
            goto L35
        Lb9:
            androidx.compose.ui.node.LayoutNode r6 = r6.getParent$ui_release()
            if (r6 == 0) goto Lcb
            androidx.compose.ui.node.NodeChain r8 = r6.getNodes$ui_release()
            if (r8 == 0) goto Lcb
            androidx.compose.ui.Modifier$Node r8 = r8.getTail$ui_release()
            goto L23
        Lcb:
            r8 = r0
            goto L23
        Lce:
            return
        Lcf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "visitAncestors called on an unattached node"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final void visitChildren(androidx.compose.ui.node.DelegatableNode r3, int r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r5) {
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L59
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r1 = new androidx.compose.ui.Modifier.Node[r1]
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.Modifier$Node r1 = r3.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            if (r1 != 0) goto L26
            androidx.compose.ui.Modifier$Node r3 = r3.getNode()
            access$addLayoutNodeChildren(r0, r3)
            goto L29
        L26:
            r0.add(r1)
        L29:
            boolean r3 = r0.isNotEmpty()
            if (r3 == 0) goto L58
            int r3 = r0.getSize()
            int r3 = r3 + (-1)
            java.lang.Object r3 = r0.removeAt(r3)
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r1 = r3.getAggregateChildKindSet$ui_release()
            r1 = r1 & r4
            if (r1 != 0) goto L46
            access$addLayoutNodeChildren(r0, r3)
            goto L29
        L46:
            if (r3 == 0) goto L29
            int r1 = r3.getKindSet$ui_release()
            r1 = r1 & r4
            if (r1 == 0) goto L53
            r5.invoke(r3)
            goto L29
        L53:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L46
        L58:
            return
        L59:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "visitChildren called on an unattached node"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    /* renamed from: visitChildren-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5300visitChildren6rFNWt0(androidx.compose.ui.node.DelegatableNode r9, int r10, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r11) {
            androidx.compose.ui.Modifier$Node r0 = r9.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto Lc7
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r2 = new androidx.compose.ui.Modifier.Node[r1]
            r3 = 0
            r0.<init>(r2, r3)
            androidx.compose.ui.Modifier$Node r2 = r9.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            if (r2 != 0) goto L26
            androidx.compose.ui.Modifier$Node r9 = r9.getNode()
            access$addLayoutNodeChildren(r0, r9)
            goto L29
        L26:
            r0.add(r2)
        L29:
            boolean r9 = r0.isNotEmpty()
            if (r9 == 0) goto Lc6
            int r9 = r0.getSize()
            r2 = 1
            int r9 = r9 - r2
            java.lang.Object r9 = r0.removeAt(r9)
            androidx.compose.ui.Modifier$Node r9 = (androidx.compose.ui.Modifier.Node) r9
            int r4 = r9.getAggregateChildKindSet$ui_release()
            r4 = r4 & r10
            if (r4 != 0) goto L46
            access$addLayoutNodeChildren(r0, r9)
            goto L29
        L46:
            if (r9 == 0) goto L29
            int r4 = r9.getKindSet$ui_release()
            r4 = r4 & r10
            if (r4 == 0) goto Lc1
            r4 = r9
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            r4 = 0
            r5 = r4
        L54:
            if (r9 == 0) goto L29
            r6 = 3
            java.lang.String r7 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r6, r7)
            boolean r6 = r9 instanceof java.lang.Object
            if (r6 == 0) goto L64
            r11.invoke(r9)
            goto Lb9
        L64:
            r6 = r9
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            int r6 = r9.getKindSet$ui_release()
            r6 = r6 & r10
            if (r6 == 0) goto Lb9
            boolean r6 = r9 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto Lb9
            r6 = r9
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = r3
        L7a:
            if (r6 == 0) goto Lb6
            r8 = r6
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r6.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto Lb1
            int r7 = r7 + 1
            if (r7 != r2) goto L8c
            r9 = r6
            goto Lb1
        L8c:
            r8 = r5
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r5 != 0) goto L9b
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r1]
            r5.<init>(r8, r3)
            r8 = r5
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
        L9b:
            r8 = r9
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            if (r9 == 0) goto La9
            r8 = r5
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r5 == 0) goto La8
            r5.add(r9)
        La8:
            r9 = r4
        La9:
            r8 = r5
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r5 == 0) goto Lb1
            r5.add(r6)
        Lb1:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L7a
        Lb6:
            if (r7 != r2) goto Lb9
            goto L54
        Lb9:
            r9 = r5
            androidx.compose.runtime.collection.MutableVector r9 = (androidx.compose.runtime.collection.MutableVector) r9
            androidx.compose.ui.Modifier$Node r9 = access$pop(r5)
            goto L54
        Lc1:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L46
        Lc6:
            return
        Lc7:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "visitChildren called on an unattached node"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    public static final void visitLocalAncestors(androidx.compose.ui.node.DelegatableNode r1, int r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r3) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitLocalAncestors called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
        L18:
            if (r1 == 0) goto L29
            int r0 = r1.getKindSet$ui_release()
            r0 = r0 & r2
            if (r0 == 0) goto L24
            r3.invoke(r1)
        L24:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L18
        L29:
            return
    }

    /* renamed from: visitLocalAncestors-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5301visitLocalAncestors6rFNWt0(androidx.compose.ui.node.DelegatableNode r8, int r9, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r10) {
            androidx.compose.ui.Modifier$Node r0 = r8.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L13
            java.lang.String r0 = "visitLocalAncestors called on an unattached node"
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L13:
            androidx.compose.ui.Modifier$Node r8 = r8.getNode()
            androidx.compose.ui.Modifier$Node r8 = r8.getParent$ui_release()
        L1b:
            if (r8 == 0) goto La1
            int r0 = r8.getKindSet$ui_release()
            r0 = r0 & r9
            if (r0 == 0) goto L9b
            r0 = r8
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            r0 = 0
            r1 = r8
            r2 = r0
        L2a:
            if (r1 == 0) goto L9b
            r3 = 3
            java.lang.String r4 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r3, r4)
            boolean r3 = r1 instanceof java.lang.Object
            if (r3 == 0) goto L3a
            r10.invoke(r1)
            goto L93
        L3a:
            r3 = r1
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r9
            if (r3 == 0) goto L93
            boolean r3 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r3 == 0) goto L93
            r3 = r1
            androidx.compose.ui.node.DelegatingNode r3 = (androidx.compose.ui.node.DelegatingNode) r3
            androidx.compose.ui.Modifier$Node r3 = r3.getDelegate$ui_release()
            r4 = 0
            r5 = r4
        L51:
            r6 = 1
            if (r3 == 0) goto L90
            r7 = r3
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            int r7 = r3.getKindSet$ui_release()
            r7 = r7 & r9
            if (r7 == 0) goto L8b
            int r5 = r5 + 1
            if (r5 != r6) goto L64
            r1 = r3
            goto L8b
        L64:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 != 0) goto L75
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r6 = 16
            androidx.compose.ui.Modifier$Node[] r6 = new androidx.compose.ui.Modifier.Node[r6]
            r2.<init>(r6, r4)
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
        L75:
            r6 = r1
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            if (r1 == 0) goto L83
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L82
            r2.add(r1)
        L82:
            r1 = r0
        L83:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L8b
            r2.add(r3)
        L8b:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L51
        L90:
            if (r5 != r6) goto L93
            goto L2a
        L93:
            r1 = r2
            androidx.compose.runtime.collection.MutableVector r1 = (androidx.compose.runtime.collection.MutableVector) r1
            androidx.compose.ui.Modifier$Node r1 = access$pop(r2)
            goto L2a
        L9b:
            androidx.compose.ui.Modifier$Node r8 = r8.getParent$ui_release()
            goto L1b
        La1:
            return
    }

    public static final void visitLocalDescendants(androidx.compose.ui.node.DelegatableNode r1, int r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r3) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            int r0 = r1.getAggregateChildKindSet$ui_release()
            r0 = r0 & r2
            if (r0 == 0) goto L30
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
        L1f:
            if (r1 == 0) goto L30
            int r0 = r1.getKindSet$ui_release()
            r0 = r0 & r2
            if (r0 == 0) goto L2b
            r3.invoke(r1)
        L2b:
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            goto L1f
        L30:
            return
    }

    public static final void visitLocalDescendants(androidx.compose.ui.node.DelegatableNode r1, int r2, boolean r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r4) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            int r0 = r1.getAggregateChildKindSet$ui_release()
            r0 = r0 & r2
            if (r0 != 0) goto L1c
            return
        L1c:
            if (r3 == 0) goto L1f
            goto L23
        L1f:
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
        L23:
            if (r1 == 0) goto L34
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r2
            if (r3 == 0) goto L2f
            r4.invoke(r1)
        L2f:
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            goto L23
        L34:
            return
    }

    public static /* synthetic */ void visitLocalDescendants$default(androidx.compose.ui.node.DelegatableNode r0, int r1, boolean r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.ui.Modifier$Node r4 = r0.getNode()
            boolean r4 = r4.isAttached()
            if (r4 != 0) goto L15
            java.lang.String r4 = "visitLocalDescendants called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r4)
        L15:
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            int r4 = r0.getAggregateChildKindSet$ui_release()
            r4 = r4 & r1
            if (r4 != 0) goto L21
            return
        L21:
            if (r2 == 0) goto L24
            goto L28
        L24:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
        L28:
            if (r0 == 0) goto L39
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L34
            r3.invoke(r0)
        L34:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L28
        L39:
            return
    }

    /* renamed from: visitLocalDescendants-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5302visitLocalDescendants6rFNWt0(androidx.compose.ui.node.DelegatableNode r8, int r9, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r10) {
            androidx.compose.ui.Modifier$Node r0 = r8.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L13
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L13:
            androidx.compose.ui.Modifier$Node r8 = r8.getNode()
            int r0 = r8.getAggregateChildKindSet$ui_release()
            r0 = r0 & r9
            if (r0 == 0) goto La8
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
        L22:
            if (r8 == 0) goto La8
            int r0 = r8.getKindSet$ui_release()
            r0 = r0 & r9
            if (r0 == 0) goto La2
            r0 = r8
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            r0 = 0
            r1 = r8
            r2 = r0
        L31:
            if (r1 == 0) goto La2
            r3 = 3
            java.lang.String r4 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r3, r4)
            boolean r3 = r1 instanceof java.lang.Object
            if (r3 == 0) goto L41
            r10.invoke(r1)
            goto L9a
        L41:
            r3 = r1
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r9
            if (r3 == 0) goto L9a
            boolean r3 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r3 == 0) goto L9a
            r3 = r1
            androidx.compose.ui.node.DelegatingNode r3 = (androidx.compose.ui.node.DelegatingNode) r3
            androidx.compose.ui.Modifier$Node r3 = r3.getDelegate$ui_release()
            r4 = 0
            r5 = r4
        L58:
            r6 = 1
            if (r3 == 0) goto L97
            r7 = r3
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            int r7 = r3.getKindSet$ui_release()
            r7 = r7 & r9
            if (r7 == 0) goto L92
            int r5 = r5 + 1
            if (r5 != r6) goto L6b
            r1 = r3
            goto L92
        L6b:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 != 0) goto L7c
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r6 = 16
            androidx.compose.ui.Modifier$Node[] r6 = new androidx.compose.ui.Modifier.Node[r6]
            r2.<init>(r6, r4)
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
        L7c:
            r6 = r1
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            if (r1 == 0) goto L8a
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L89
            r2.add(r1)
        L89:
            r1 = r0
        L8a:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L92
            r2.add(r3)
        L92:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L58
        L97:
            if (r5 != r6) goto L9a
            goto L31
        L9a:
            r1 = r2
            androidx.compose.runtime.collection.MutableVector r1 = (androidx.compose.runtime.collection.MutableVector) r1
            androidx.compose.ui.Modifier$Node r1 = access$pop(r2)
            goto L31
        La2:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L22
        La8:
            return
    }

    /* renamed from: visitSelfAndAncestors-5BbP62I  reason: not valid java name */
    public static final /* synthetic */ <T> void m5303visitSelfAndAncestors5BbP62I(androidx.compose.ui.node.DelegatableNode r11, int r12, int r13, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r14) {
            androidx.compose.ui.Modifier$Node r0 = r11.getNode()
            r1 = r12 | r13
            androidx.compose.ui.Modifier$Node r2 = r11.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Ld6
            androidx.compose.ui.Modifier$Node r2 = r11.getNode()
            androidx.compose.ui.node.LayoutNode r11 = requireLayoutNode(r11)
        L18:
            if (r11 == 0) goto Ld5
            androidx.compose.ui.node.NodeChain r3 = r11.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r1
            r4 = 0
            if (r3 == 0) goto Lc0
        L2a:
            if (r2 == 0) goto Lc0
            int r3 = r2.getKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto Lba
            r3 = r2
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            if (r2 == r0) goto L40
            int r3 = r2.getKindSet$ui_release()
            r3 = r3 & r13
            if (r3 == 0) goto L40
            return
        L40:
            int r3 = r2.getKindSet$ui_release()
            r3 = r3 & r12
            if (r3 == 0) goto Lba
            r3 = r2
            r5 = r4
        L49:
            if (r3 == 0) goto Lba
            r6 = 3
            java.lang.String r7 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r6, r7)
            boolean r6 = r3 instanceof java.lang.Object
            if (r6 == 0) goto L59
            r14.invoke(r3)
            goto Lb2
        L59:
            r6 = r3
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            int r6 = r3.getKindSet$ui_release()
            r6 = r6 & r12
            if (r6 == 0) goto Lb2
            boolean r6 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto Lb2
            r6 = r3
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L70:
            r9 = 1
            if (r6 == 0) goto Laf
            r10 = r6
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r12
            if (r10 == 0) goto Laa
            int r8 = r8 + 1
            if (r8 != r9) goto L83
            r3 = r6
            goto Laa
        L83:
            r9 = r5
            androidx.compose.runtime.collection.MutableVector r9 = (androidx.compose.runtime.collection.MutableVector) r9
            if (r5 != 0) goto L94
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
            r9 = r5
            androidx.compose.runtime.collection.MutableVector r9 = (androidx.compose.runtime.collection.MutableVector) r9
        L94:
            r9 = r3
            androidx.compose.ui.Modifier$Node r9 = (androidx.compose.ui.Modifier.Node) r9
            if (r3 == 0) goto La2
            r9 = r5
            androidx.compose.runtime.collection.MutableVector r9 = (androidx.compose.runtime.collection.MutableVector) r9
            if (r5 == 0) goto La1
            r5.add(r3)
        La1:
            r3 = r4
        La2:
            r9 = r5
            androidx.compose.runtime.collection.MutableVector r9 = (androidx.compose.runtime.collection.MutableVector) r9
            if (r5 == 0) goto Laa
            r5.add(r6)
        Laa:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L70
        Laf:
            if (r8 != r9) goto Lb2
            goto L49
        Lb2:
            r3 = r5
            androidx.compose.runtime.collection.MutableVector r3 = (androidx.compose.runtime.collection.MutableVector) r3
            androidx.compose.ui.Modifier$Node r3 = access$pop(r5)
            goto L49
        Lba:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L2a
        Lc0:
            androidx.compose.ui.node.LayoutNode r11 = r11.getParent$ui_release()
            if (r11 == 0) goto Ld2
            androidx.compose.ui.node.NodeChain r2 = r11.getNodes$ui_release()
            if (r2 == 0) goto Ld2
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L18
        Ld2:
            r2 = r4
            goto L18
        Ld5:
            return
        Ld6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitAncestors called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    /* renamed from: visitSelfAndChildren-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5304visitSelfAndChildren6rFNWt0(androidx.compose.ui.node.DelegatableNode r11, int r12, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r13) {
            androidx.compose.ui.Modifier$Node r0 = r11.getNode()
            r1 = 0
            r2 = r1
        L6:
            java.lang.String r3 = "T"
            r4 = 3
            r5 = 16
            r6 = 0
            r7 = 1
            if (r0 == 0) goto L77
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r3)
            boolean r3 = r0 instanceof java.lang.Object
            if (r3 == 0) goto L1a
            r13.invoke(r0)
            goto L6f
        L1a:
            r3 = r0
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r3 = r0.getKindSet$ui_release()
            r3 = r3 & r12
            if (r3 == 0) goto L6f
            boolean r3 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r3 == 0) goto L6f
            r3 = r0
            androidx.compose.ui.node.DelegatingNode r3 = (androidx.compose.ui.node.DelegatingNode) r3
            androidx.compose.ui.Modifier$Node r3 = r3.getDelegate$ui_release()
            r4 = r6
        L30:
            if (r3 == 0) goto L6c
            r8 = r3
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r3.getKindSet$ui_release()
            r8 = r8 & r12
            if (r8 == 0) goto L67
            int r4 = r4 + 1
            if (r4 != r7) goto L42
            r0 = r3
            goto L67
        L42:
            r8 = r2
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r2 != 0) goto L51
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r5]
            r2.<init>(r8, r6)
            r8 = r2
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
        L51:
            r8 = r0
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            if (r0 == 0) goto L5f
            r8 = r2
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r2 == 0) goto L5e
            r2.add(r0)
        L5e:
            r0 = r1
        L5f:
            r8 = r2
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r2 == 0) goto L67
            r2.add(r3)
        L67:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L30
        L6c:
            if (r4 != r7) goto L6f
            goto L6
        L6f:
            r0 = r2
            androidx.compose.runtime.collection.MutableVector r0 = (androidx.compose.runtime.collection.MutableVector) r0
            androidx.compose.ui.Modifier$Node r0 = access$pop(r2)
            goto L6
        L77:
            androidx.compose.ui.Modifier$Node r0 = r11.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L136
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r2 = new androidx.compose.ui.Modifier.Node[r5]
            r0.<init>(r2, r6)
            androidx.compose.ui.Modifier$Node r2 = r11.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            if (r2 != 0) goto L9a
            androidx.compose.ui.Modifier$Node r11 = r11.getNode()
            access$addLayoutNodeChildren(r0, r11)
            goto L9d
        L9a:
            r0.add(r2)
        L9d:
            boolean r11 = r0.isNotEmpty()
            if (r11 == 0) goto L135
            int r11 = r0.getSize()
            int r11 = r11 - r7
            java.lang.Object r11 = r0.removeAt(r11)
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            int r2 = r11.getAggregateChildKindSet$ui_release()
            r2 = r2 & r12
            if (r2 != 0) goto Lb9
            access$addLayoutNodeChildren(r0, r11)
            goto L9d
        Lb9:
            if (r11 == 0) goto L9d
            int r2 = r11.getKindSet$ui_release()
            r2 = r2 & r12
            if (r2 == 0) goto L130
            r2 = r11
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r1
        Lc6:
            if (r11 == 0) goto L9d
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r3)
            boolean r8 = r11 instanceof java.lang.Object
            if (r8 == 0) goto Ld3
            r13.invoke(r11)
            goto L128
        Ld3:
            r8 = r11
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r11.getKindSet$ui_release()
            r8 = r8 & r12
            if (r8 == 0) goto L128
            boolean r8 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto L128
            r8 = r11
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r6
        Le9:
            if (r8 == 0) goto L125
            r10 = r8
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r12
            if (r10 == 0) goto L120
            int r9 = r9 + 1
            if (r9 != r7) goto Lfb
            r11 = r8
            goto L120
        Lfb:
            r10 = r2
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            if (r2 != 0) goto L10a
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r5]
            r2.<init>(r10, r6)
            r10 = r2
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
        L10a:
            r10 = r11
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            if (r11 == 0) goto L118
            r10 = r2
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            if (r2 == 0) goto L117
            r2.add(r11)
        L117:
            r11 = r1
        L118:
            r10 = r2
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            if (r2 == 0) goto L120
            r2.add(r8)
        L120:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto Le9
        L125:
            if (r9 != r7) goto L128
            goto Lc6
        L128:
            r11 = r2
            androidx.compose.runtime.collection.MutableVector r11 = (androidx.compose.runtime.collection.MutableVector) r11
            androidx.compose.ui.Modifier$Node r11 = access$pop(r2)
            goto Lc6
        L130:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto Lb9
        L135:
            return
        L136:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    /* renamed from: visitSelfAndLocalDescendants-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5305visitSelfAndLocalDescendants6rFNWt0(androidx.compose.ui.node.DelegatableNode r8, int r9, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r10) {
            androidx.compose.ui.Modifier$Node r0 = r8.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L13
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L13:
            androidx.compose.ui.Modifier$Node r8 = r8.getNode()
            int r0 = r8.getAggregateChildKindSet$ui_release()
            r0 = r0 & r9
            if (r0 == 0) goto La4
        L1e:
            if (r8 == 0) goto La4
            int r0 = r8.getKindSet$ui_release()
            r0 = r0 & r9
            if (r0 == 0) goto L9e
            r0 = r8
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            r0 = 0
            r1 = r8
            r2 = r0
        L2d:
            if (r1 == 0) goto L9e
            r3 = 3
            java.lang.String r4 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r3, r4)
            boolean r3 = r1 instanceof java.lang.Object
            if (r3 == 0) goto L3d
            r10.invoke(r1)
            goto L96
        L3d:
            r3 = r1
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r9
            if (r3 == 0) goto L96
            boolean r3 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r3 == 0) goto L96
            r3 = r1
            androidx.compose.ui.node.DelegatingNode r3 = (androidx.compose.ui.node.DelegatingNode) r3
            androidx.compose.ui.Modifier$Node r3 = r3.getDelegate$ui_release()
            r4 = 0
            r5 = r4
        L54:
            r6 = 1
            if (r3 == 0) goto L93
            r7 = r3
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            int r7 = r3.getKindSet$ui_release()
            r7 = r7 & r9
            if (r7 == 0) goto L8e
            int r5 = r5 + 1
            if (r5 != r6) goto L67
            r1 = r3
            goto L8e
        L67:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 != 0) goto L78
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r6 = 16
            androidx.compose.ui.Modifier$Node[] r6 = new androidx.compose.ui.Modifier.Node[r6]
            r2.<init>(r6, r4)
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
        L78:
            r6 = r1
            androidx.compose.ui.Modifier$Node r6 = (androidx.compose.ui.Modifier.Node) r6
            if (r1 == 0) goto L86
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L85
            r2.add(r1)
        L85:
            r1 = r0
        L86:
            r6 = r2
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            if (r2 == 0) goto L8e
            r2.add(r3)
        L8e:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L54
        L93:
            if (r5 != r6) goto L96
            goto L2d
        L96:
            r1 = r2
            androidx.compose.runtime.collection.MutableVector r1 = (androidx.compose.runtime.collection.MutableVector) r1
            androidx.compose.ui.Modifier$Node r1 = access$pop(r2)
            goto L2d
        L9e:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L1e
        La4:
            return
    }

    public static final void visitSubtree(androidx.compose.ui.node.DelegatableNode r3, int r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r5) {
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitSubtree called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            androidx.compose.ui.node.LayoutNode r3 = requireLayoutNode(r3)
            androidx.compose.ui.node.NestedVectorStack r1 = new androidx.compose.ui.node.NestedVectorStack
            r1.<init>()
        L21:
            if (r3 == 0) goto L5c
            if (r0 != 0) goto L2d
            androidx.compose.ui.node.NodeChain r0 = r3.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
        L2d:
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L45
        L34:
            if (r0 == 0) goto L45
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L40
            r5.invoke(r0)
        L40:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L34
        L45:
            androidx.compose.runtime.collection.MutableVector r3 = r3.get_children$ui_release()
            r1.push(r3)
            boolean r3 = r1.isNotEmpty()
            r0 = 0
            if (r3 == 0) goto L5a
            java.lang.Object r3 = r1.pop()
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            goto L21
        L5a:
            r3 = r0
            goto L21
        L5c:
            return
    }

    /* renamed from: visitSubtree-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5306visitSubtree6rFNWt0(androidx.compose.ui.node.DelegatableNode r10, int r11, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r12) {
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L13
            java.lang.String r0 = "visitSubtree called on an unattached node"
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L13:
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = requireLayoutNode(r10)
            androidx.compose.ui.node.NestedVectorStack r1 = new androidx.compose.ui.node.NestedVectorStack
            r1.<init>()
        L24:
            if (r10 == 0) goto Ld5
            if (r0 != 0) goto L30
            androidx.compose.ui.node.NodeChain r0 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
        L30:
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r11
            r3 = 0
            if (r2 == 0) goto Lbd
        L38:
            if (r0 == 0) goto Lbd
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r11
            if (r2 == 0) goto Lb7
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r0
            r4 = r3
        L46:
            if (r2 == 0) goto Lb7
            r5 = 3
            java.lang.String r6 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r5, r6)
            boolean r5 = r2 instanceof java.lang.Object
            if (r5 == 0) goto L56
            r12.invoke(r2)
            goto Laf
        L56:
            r5 = r2
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            int r5 = r2.getKindSet$ui_release()
            r5 = r5 & r11
            if (r5 == 0) goto Laf
            boolean r5 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto Laf
            r5 = r2
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L6d:
            r8 = 1
            if (r5 == 0) goto Lac
            r9 = r5
            androidx.compose.ui.Modifier$Node r9 = (androidx.compose.ui.Modifier.Node) r9
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r11
            if (r9 == 0) goto La7
            int r7 = r7 + 1
            if (r7 != r8) goto L80
            r2 = r5
            goto La7
        L80:
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 != 0) goto L91
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
        L91:
            r8 = r2
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            if (r2 == 0) goto L9f
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 == 0) goto L9e
            r4.add(r2)
        L9e:
            r2 = r3
        L9f:
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 == 0) goto La7
            r4.add(r5)
        La7:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L6d
        Lac:
            if (r7 != r8) goto Laf
            goto L46
        Laf:
            r2 = r4
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = access$pop(r4)
            goto L46
        Lb7:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L38
        Lbd:
            androidx.compose.runtime.collection.MutableVector r10 = r10.get_children$ui_release()
            r1.push(r10)
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto Ld1
            java.lang.Object r10 = r1.pop()
            androidx.compose.ui.node.LayoutNode r10 = (androidx.compose.ui.node.LayoutNode) r10
            goto Ld2
        Ld1:
            r10 = r3
        Ld2:
            r0 = r3
            goto L24
        Ld5:
            return
    }

    public static final void visitSubtreeIf(androidx.compose.ui.node.DelegatableNode r3, int r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, java.lang.Boolean> r5) {
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L10:
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r1 = new androidx.compose.ui.Modifier.Node[r1]
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.Modifier$Node r1 = r3.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            if (r1 != 0) goto L2c
            androidx.compose.ui.Modifier$Node r3 = r3.getNode()
            access$addLayoutNodeChildren(r0, r3)
            goto L2f
        L2c:
            r0.add(r1)
        L2f:
            boolean r3 = r0.isNotEmpty()
            if (r3 == 0) goto L67
            int r3 = r0.getSize()
            int r3 = r3 + (-1)
            java.lang.Object r3 = r0.removeAt(r3)
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r1 = r3.getAggregateChildKindSet$ui_release()
            r1 = r1 & r4
            if (r1 == 0) goto L63
            r1 = r3
        L49:
            if (r1 == 0) goto L63
            int r2 = r1.getKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L5e
            java.lang.Object r2 = r5.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L2f
        L5e:
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            goto L49
        L63:
            access$addLayoutNodeChildren(r0, r3)
            goto L2f
        L67:
            return
    }

    /* renamed from: visitSubtreeIf-6rFNWt0  reason: not valid java name */
    public static final /* synthetic */ <T> void m5307visitSubtreeIf6rFNWt0(androidx.compose.ui.node.DelegatableNode r11, int r12, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r13) {
            androidx.compose.ui.Modifier$Node r0 = r11.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L13
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L13:
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.Modifier$Node[] r2 = new androidx.compose.ui.Modifier.Node[r1]
            r3 = 0
            r0.<init>(r2, r3)
            androidx.compose.ui.Modifier$Node r2 = r11.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            if (r2 != 0) goto L2f
            androidx.compose.ui.Modifier$Node r11 = r11.getNode()
            access$addLayoutNodeChildren(r0, r11)
            goto L32
        L2f:
            r0.add(r2)
        L32:
            boolean r11 = r0.isNotEmpty()
            if (r11 == 0) goto Ldc
            int r11 = r0.getSize()
            r2 = 1
            int r11 = r11 - r2
            java.lang.Object r11 = r0.removeAt(r11)
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            int r4 = r11.getAggregateChildKindSet$ui_release()
            r4 = r4 & r12
            if (r4 == 0) goto Ld7
            r4 = r11
        L4c:
            if (r4 == 0) goto Ld7
            int r5 = r4.getKindSet$ui_release()
            r5 = r5 & r12
            if (r5 == 0) goto Ld1
            r5 = r4
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            r5 = 0
            r6 = r4
            r7 = r5
        L5b:
            if (r6 == 0) goto Ld1
            r8 = 3
            java.lang.String r9 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r8, r9)
            boolean r8 = r6 instanceof java.lang.Object
            if (r8 == 0) goto L74
            java.lang.Object r6 = r13.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto Lc9
            goto L32
        L74:
            r8 = r6
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r6.getKindSet$ui_release()
            r8 = r8 & r12
            if (r8 == 0) goto Lc9
            boolean r8 = r6 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Lc9
            r8 = r6
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r3
        L8a:
            if (r8 == 0) goto Lc6
            r10 = r8
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r12
            if (r10 == 0) goto Lc1
            int r9 = r9 + 1
            if (r9 != r2) goto L9c
            r6 = r8
            goto Lc1
        L9c:
            r10 = r7
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            if (r7 != 0) goto Lab
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r1]
            r7.<init>(r10, r3)
            r10 = r7
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
        Lab:
            r10 = r6
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            if (r6 == 0) goto Lb9
            r10 = r7
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            if (r7 == 0) goto Lb8
            r7.add(r6)
        Lb8:
            r6 = r5
        Lb9:
            r10 = r7
            androidx.compose.runtime.collection.MutableVector r10 = (androidx.compose.runtime.collection.MutableVector) r10
            if (r7 == 0) goto Lc1
            r7.add(r8)
        Lc1:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L8a
        Lc6:
            if (r9 != r2) goto Lc9
            goto L5b
        Lc9:
            r6 = r7
            androidx.compose.runtime.collection.MutableVector r6 = (androidx.compose.runtime.collection.MutableVector) r6
            androidx.compose.ui.Modifier$Node r6 = access$pop(r7)
            goto L5b
        Ld1:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L4c
        Ld7:
            access$addLayoutNodeChildren(r0, r11)
            goto L32
        Ldc:
            return
    }
}
