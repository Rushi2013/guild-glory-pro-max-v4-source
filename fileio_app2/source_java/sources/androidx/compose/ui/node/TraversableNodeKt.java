package androidx.compose.ui.node;
/* compiled from: TraversableNode.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0002*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a-\u0010\u0007\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\f\u001a(\u0010\u0007\u001a\u00020\b*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u001a-\u0010\r\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\f\u001a(\u0010\r\u001a\u00020\b*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u001a-\u0010\u000e\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0002\u0010\f\u001a(\u0010\u000e\u001a\u00020\b*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\n¨\u0006\u0010"}, d2 = {"findNearestAncestor", "T", "Landroidx/compose/ui/node/TraversableNode;", "(Landroidx/compose/ui/node/TraversableNode;)Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/DelegatableNode;", "key", "", "traverseAncestors", "", "block", "Lkotlin/Function1;", "", "(Landroidx/compose/ui/node/TraversableNode;Lkotlin/jvm/functions/Function1;)V", "traverseChildren", "traverseDescendants", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TraversableNodeKt {
    public static final androidx.compose.ui.node.TraversableNode findNearestAncestor(androidx.compose.ui.node.DelegatableNode r10, java.lang.Object r11) {
            r0 = 262144(0x40000, float:3.67342E-40)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lb0
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
        L1c:
            r2 = 0
            if (r10 == 0) goto Laf
            androidx.compose.ui.node.NodeChain r3 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L9a
        L2e:
            if (r1 == 0) goto L9a
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L95
            r3 = r1
            r4 = r2
        L39:
            if (r3 == 0) goto L95
            boolean r5 = r3 instanceof androidx.compose.ui.node.TraversableNode
            if (r5 == 0) goto L4c
            androidx.compose.ui.node.TraversableNode r3 = (androidx.compose.ui.node.TraversableNode) r3
            java.lang.Object r5 = r3.getTraverseKey()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r5)
            if (r5 == 0) goto L90
            return r3
        L4c:
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto L90
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L90
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L60:
            r8 = 1
            if (r5 == 0) goto L8d
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L88
            int r7 = r7 + 1
            if (r7 != r8) goto L70
            r3 = r5
            goto L88
        L70:
            if (r4 != 0) goto L7b
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
        L7b:
            if (r3 == 0) goto L83
            if (r4 == 0) goto L82
            r4.add(r3)
        L82:
            r3 = r2
        L83:
            if (r4 == 0) goto L88
            r4.add(r5)
        L88:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L60
        L8d:
            if (r7 != r8) goto L90
            goto L39
        L90:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L39
        L95:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L2e
        L9a:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto Lac
            androidx.compose.ui.node.NodeChain r1 = r10.getNodes$ui_release()
            if (r1 == 0) goto Lac
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto L1c
        Lac:
            r1 = r2
            goto L1c
        Laf:
            return r2
        Lb0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitAncestors called on an unattached node"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    public static final <T extends androidx.compose.ui.node.TraversableNode> T findNearestAncestor(T r11) {
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 262144(0x40000, float:3.67342E-40)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Lbd
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L1f:
            r3 = 0
            if (r0 == 0) goto Lbc
            androidx.compose.ui.node.NodeChain r4 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r4 = r4.getHead$ui_release()
            int r4 = r4.getAggregateChildKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto La7
        L31:
            if (r2 == 0) goto La7
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto La2
            r4 = r2
            r5 = r3
        L3c:
            if (r4 == 0) goto La2
            boolean r6 = r4 instanceof androidx.compose.ui.node.TraversableNode
            if (r6 == 0) goto L59
            androidx.compose.ui.node.TraversableNode r4 = (androidx.compose.ui.node.TraversableNode) r4
            java.lang.Object r6 = r11.getTraverseKey()
            java.lang.Object r7 = r4.getTraverseKey()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L9d
            boolean r6 = androidx.compose.ui.Actual_jvmKt.areObjectsOfSameType(r11, r4)
            if (r6 == 0) goto L9d
            return r4
        L59:
            int r6 = r4.getKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto L9d
            boolean r6 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L9d
            r6 = r4
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L6d:
            r9 = 1
            if (r6 == 0) goto L9a
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto L95
            int r8 = r8 + 1
            if (r8 != r9) goto L7d
            r4 = r6
            goto L95
        L7d:
            if (r5 != 0) goto L88
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
        L88:
            if (r4 == 0) goto L90
            if (r5 == 0) goto L8f
            r5.add(r4)
        L8f:
            r4 = r3
        L90:
            if (r5 == 0) goto L95
            r5.add(r6)
        L95:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L6d
        L9a:
            if (r8 != r9) goto L9d
            goto L3c
        L9d:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L3c
        La2:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L31
        La7:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto Lb9
            androidx.compose.ui.node.NodeChain r2 = r0.getNodes$ui_release()
            if (r2 == 0) goto Lb9
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L1f
        Lb9:
            r2 = r3
            goto L1f
        Lbc:
            return r3
        Lbd:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
    }

    public static final void traverseAncestors(androidx.compose.ui.node.DelegatableNode r10, java.lang.Object r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.TraversableNode, java.lang.Boolean> r12) {
            r0 = 262144(0x40000, float:3.67342E-40)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lc1
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
        L1c:
            if (r10 == 0) goto Lc0
            androidx.compose.ui.node.NodeChain r2 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getHead$ui_release()
            int r2 = r2.getAggregateChildKindSet$ui_release()
            r2 = r2 & r0
            r3 = 0
            if (r2 == 0) goto Lab
        L2e:
            if (r1 == 0) goto Lab
            int r2 = r1.getKindSet$ui_release()
            r2 = r2 & r0
            if (r2 == 0) goto La6
            r2 = r1
            r4 = r3
        L39:
            if (r2 == 0) goto La6
            boolean r5 = r2 instanceof androidx.compose.ui.node.TraversableNode
            r6 = 1
            if (r5 == 0) goto L59
            androidx.compose.ui.node.TraversableNode r2 = (androidx.compose.ui.node.TraversableNode) r2
            java.lang.Object r5 = r2.getTraverseKey()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r5)
            if (r5 == 0) goto L56
            java.lang.Object r2 = r12.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r6 = r2.booleanValue()
        L56:
            if (r6 != 0) goto La1
            return
        L59:
            int r5 = r2.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto La1
            boolean r5 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto La1
            r5 = r2
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L6d:
            if (r5 == 0) goto L9e
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L78
            r9 = r6
            goto L79
        L78:
            r9 = r7
        L79:
            if (r9 == 0) goto L99
            int r8 = r8 + 1
            if (r8 != r6) goto L81
            r2 = r5
            goto L99
        L81:
            if (r4 != 0) goto L8c
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r4.<init>(r9, r7)
        L8c:
            if (r2 == 0) goto L94
            if (r4 == 0) goto L93
            r4.add(r2)
        L93:
            r2 = r3
        L94:
            if (r4 == 0) goto L99
            r4.add(r5)
        L99:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L6d
        L9e:
            if (r8 != r6) goto La1
            goto L39
        La1:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L39
        La6:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L2e
        Lab:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto Lbd
            androidx.compose.ui.node.NodeChain r1 = r10.getNodes$ui_release()
            if (r1 == 0) goto Lbd
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto L1c
        Lbd:
            r1 = r3
            goto L1c
        Lc0:
            return
        Lc1:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitAncestors called on an unattached node"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    public static final <T extends androidx.compose.ui.node.TraversableNode> void traverseAncestors(T r11, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r12) {
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 262144(0x40000, float:3.67342E-40)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Lcf
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L1f:
            if (r0 == 0) goto Lce
            androidx.compose.ui.node.NodeChain r3 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r1
            r4 = 0
            if (r3 == 0) goto Lb9
        L31:
            if (r2 == 0) goto Lb9
            int r3 = r2.getKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto Lb3
            r3 = r2
            r5 = r4
        L3c:
            if (r3 == 0) goto Lb3
            boolean r6 = r3 instanceof androidx.compose.ui.node.TraversableNode
            r7 = 1
            if (r6 == 0) goto L66
            androidx.compose.ui.node.TraversableNode r3 = (androidx.compose.ui.node.TraversableNode) r3
            java.lang.Object r6 = r11.getTraverseKey()
            java.lang.Object r8 = r3.getTraverseKey()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 == 0) goto L63
            boolean r6 = androidx.compose.ui.Actual_jvmKt.areObjectsOfSameType(r11, r3)
            if (r6 == 0) goto L63
            java.lang.Object r3 = r12.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r7 = r3.booleanValue()
        L63:
            if (r7 != 0) goto Lae
            return
        L66:
            int r6 = r3.getKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto Lae
            boolean r6 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto Lae
            r6 = r3
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r8 = 0
            r9 = r8
        L7a:
            if (r6 == 0) goto Lab
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto L85
            r10 = r7
            goto L86
        L85:
            r10 = r8
        L86:
            if (r10 == 0) goto La6
            int r9 = r9 + 1
            if (r9 != r7) goto L8e
            r3 = r6
            goto La6
        L8e:
            if (r5 != 0) goto L99
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r10 = 16
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r10]
            r5.<init>(r10, r8)
        L99:
            if (r3 == 0) goto La1
            if (r5 == 0) goto La0
            r5.add(r3)
        La0:
            r3 = r4
        La1:
            if (r5 == 0) goto La6
            r5.add(r6)
        La6:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L7a
        Lab:
            if (r9 != r7) goto Lae
            goto L3c
        Lae:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L3c
        Lb3:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L31
        Lb9:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto Lcb
            androidx.compose.ui.node.NodeChain r2 = r0.getNodes$ui_release()
            if (r2 == 0) goto Lcb
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L1f
        Lcb:
            r2 = r4
            goto L1f
        Lce:
            return
        Lcf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitAncestors called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    public static final void traverseChildren(androidx.compose.ui.node.DelegatableNode r10, java.lang.Object r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.TraversableNode, java.lang.Boolean> r12) {
            r0 = 262144(0x40000, float:3.67342E-40)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lc8
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r1.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L2c
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L2f
        L2c:
            r1.add(r3)
        L2f:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto Lc7
            int r10 = r1.getSize()
            r3 = 1
            int r10 = r10 - r3
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r5 = r10.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 != 0) goto L4c
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L2f
        L4c:
            if (r10 == 0) goto L2f
            int r5 = r10.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Lc2
            r5 = 0
            r6 = r5
        L57:
            if (r10 == 0) goto L2f
            boolean r7 = r10 instanceof androidx.compose.ui.node.TraversableNode
            if (r7 == 0) goto L78
            androidx.compose.ui.node.TraversableNode r10 = (androidx.compose.ui.node.TraversableNode) r10
            java.lang.Object r7 = r10.getTraverseKey()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r7)
            if (r7 == 0) goto L74
            java.lang.Object r10 = r12.invoke(r10)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            goto L75
        L74:
            r10 = r3
        L75:
            if (r10 != 0) goto Lbd
            return
        L78:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto Lbd
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto Lbd
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r4
        L8b:
            if (r7 == 0) goto Lba
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L96
            r9 = r3
            goto L97
        L96:
            r9 = r4
        L97:
            if (r9 == 0) goto Lb5
            int r8 = r8 + 1
            if (r8 != r3) goto L9f
            r10 = r7
            goto Lb5
        L9f:
            if (r6 != 0) goto La8
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r2]
            r6.<init>(r9, r4)
        La8:
            if (r10 == 0) goto Lb0
            if (r6 == 0) goto Laf
            r6.add(r10)
        Laf:
            r10 = r5
        Lb0:
            if (r6 == 0) goto Lb5
            r6.add(r7)
        Lb5:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L8b
        Lba:
            if (r8 != r3) goto Lbd
            goto L57
        Lbd:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L57
        Lc2:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L4c
        Lc7:
            return
        Lc8:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitChildren called on an unattached node"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    public static final <T extends androidx.compose.ui.node.TraversableNode> void traverseChildren(T r11, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r12) {
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 262144(0x40000, float:3.67342E-40)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Ld6
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r3 = 16
            androidx.compose.ui.Modifier$Node[] r4 = new androidx.compose.ui.Modifier.Node[r3]
            r5 = 0
            r2.<init>(r4, r5)
            androidx.compose.ui.Modifier$Node r4 = r0.getNode()
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            if (r4 != 0) goto L2f
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r0)
            goto L32
        L2f:
            r2.add(r4)
        L32:
            boolean r0 = r2.isNotEmpty()
            if (r0 == 0) goto Ld5
            int r0 = r2.getSize()
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r2.removeAt(r0)
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            int r6 = r0.getAggregateChildKindSet$ui_release()
            r6 = r6 & r1
            if (r6 != 0) goto L4f
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r0)
            goto L32
        L4f:
            if (r0 == 0) goto L32
            int r6 = r0.getKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto Lcf
            r6 = 0
            r7 = r6
        L5a:
            if (r0 == 0) goto L32
            boolean r8 = r0 instanceof androidx.compose.ui.node.TraversableNode
            if (r8 == 0) goto L85
            androidx.compose.ui.node.TraversableNode r0 = (androidx.compose.ui.node.TraversableNode) r0
            java.lang.Object r8 = r11.getTraverseKey()
            java.lang.Object r9 = r0.getTraverseKey()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto L81
            boolean r8 = androidx.compose.ui.Actual_jvmKt.areObjectsOfSameType(r11, r0)
            if (r8 == 0) goto L81
            java.lang.Object r0 = r12.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L82
        L81:
            r0 = r4
        L82:
            if (r0 != 0) goto Lca
            return
        L85:
            int r8 = r0.getKindSet$ui_release()
            r8 = r8 & r1
            if (r8 == 0) goto Lca
            boolean r8 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Lca
            r8 = r0
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r5
        L98:
            if (r8 == 0) goto Lc7
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto La3
            r10 = r4
            goto La4
        La3:
            r10 = r5
        La4:
            if (r10 == 0) goto Lc2
            int r9 = r9 + 1
            if (r9 != r4) goto Lac
            r0 = r8
            goto Lc2
        Lac:
            if (r7 != 0) goto Lb5
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r3]
            r7.<init>(r10, r5)
        Lb5:
            if (r0 == 0) goto Lbd
            if (r7 == 0) goto Lbc
            r7.add(r0)
        Lbc:
            r0 = r6
        Lbd:
            if (r7 == 0) goto Lc2
            r7.add(r8)
        Lc2:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L98
        Lc7:
            if (r9 != r4) goto Lca
            goto L5a
        Lca:
            androidx.compose.ui.Modifier$Node r0 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L5a
        Lcf:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4f
        Ld5:
            return
        Ld6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    public static final void traverseDescendants(androidx.compose.ui.node.DelegatableNode r12, java.lang.Object r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.TraversableNode, ? extends androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction> r14) {
            r0 = 262144(0x40000, float:3.67342E-40)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r12.getNode()
            boolean r1 = r1.isAttached()
            if (r1 != 0) goto L16
            java.lang.String r1 = "visitSubtreeIf called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L16:
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r1.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r12.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L32
            androidx.compose.ui.Modifier$Node r12 = r12.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r12)
            goto L35
        L32:
            r1.add(r3)
        L35:
            boolean r12 = r1.isNotEmpty()
            if (r12 == 0) goto Lcf
            int r12 = r1.getSize()
            r3 = 1
            int r12 = r12 - r3
            java.lang.Object r12 = r1.removeAt(r12)
            androidx.compose.ui.Modifier$Node r12 = (androidx.compose.ui.Modifier.Node) r12
            int r5 = r12.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Lca
            r5 = r12
        L4f:
            if (r5 == 0) goto Lca
            int r6 = r5.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto Lc5
            r6 = 0
            r7 = r5
            r8 = r6
        L5b:
            if (r7 == 0) goto Lc5
            boolean r9 = r7 instanceof androidx.compose.ui.node.TraversableNode
            if (r9 == 0) goto L80
            androidx.compose.ui.node.TraversableNode r7 = (androidx.compose.ui.node.TraversableNode) r7
            java.lang.Object r9 = r7.getTraverseKey()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r9)
            if (r9 == 0) goto L74
            java.lang.Object r7 = r14.invoke(r7)
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r7 = (androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction) r7
            goto L76
        L74:
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r7 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal
        L76:
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r9 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal
            if (r7 != r9) goto L7b
            return
        L7b:
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r9 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal
            if (r7 == r9) goto L35
            goto Lc0
        L80:
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lc0
            boolean r9 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto Lc0
            r9 = r7
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = r4
        L93:
            if (r9 == 0) goto Lbd
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto Lb8
            int r10 = r10 + 1
            if (r10 != r3) goto La2
            r7 = r9
            goto Lb8
        La2:
            if (r8 != 0) goto Lab
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r2]
            r8.<init>(r11, r4)
        Lab:
            if (r7 == 0) goto Lb3
            if (r8 == 0) goto Lb2
            r8.add(r7)
        Lb2:
            r7 = r6
        Lb3:
            if (r8 == 0) goto Lb8
            r8.add(r9)
        Lb8:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L93
        Lbd:
            if (r10 != r3) goto Lc0
            goto L5b
        Lc0:
            androidx.compose.ui.Modifier$Node r7 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r8)
            goto L5b
        Lc5:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L4f
        Lca:
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r12)
            goto L35
        Lcf:
            return
    }

    public static final <T extends androidx.compose.ui.node.TraversableNode> void traverseDescendants(T r13, kotlin.jvm.functions.Function1<? super T, ? extends androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction> r14) {
            r0 = r13
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 262144(0x40000, float:3.67342E-40)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 != 0) goto L19
            java.lang.String r2 = "visitSubtreeIf called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L19:
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r3 = 16
            androidx.compose.ui.Modifier$Node[] r4 = new androidx.compose.ui.Modifier.Node[r3]
            r5 = 0
            r2.<init>(r4, r5)
            androidx.compose.ui.Modifier$Node r4 = r0.getNode()
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            if (r4 != 0) goto L35
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r0)
            goto L38
        L35:
            r2.add(r4)
        L38:
            boolean r0 = r2.isNotEmpty()
            if (r0 == 0) goto Ldd
            int r0 = r2.getSize()
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r2.removeAt(r0)
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            int r6 = r0.getAggregateChildKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto Ld8
            r6 = r0
        L52:
            if (r6 == 0) goto Ld8
            int r7 = r6.getKindSet$ui_release()
            r7 = r7 & r1
            if (r7 == 0) goto Ld2
            r7 = 0
            r8 = r6
            r9 = r7
        L5e:
            if (r8 == 0) goto Ld2
            boolean r10 = r8 instanceof androidx.compose.ui.node.TraversableNode
            if (r10 == 0) goto L8d
            androidx.compose.ui.node.TraversableNode r8 = (androidx.compose.ui.node.TraversableNode) r8
            java.lang.Object r10 = r13.getTraverseKey()
            java.lang.Object r11 = r8.getTraverseKey()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 == 0) goto L81
            boolean r10 = androidx.compose.ui.Actual_jvmKt.areObjectsOfSameType(r13, r8)
            if (r10 == 0) goto L81
            java.lang.Object r8 = r14.invoke(r8)
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r8 = (androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction) r8
            goto L83
        L81:
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r8 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal
        L83:
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r10 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal
            if (r8 != r10) goto L88
            return
        L88:
            androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction r10 = androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal
            if (r8 == r10) goto L38
            goto Lcd
        L8d:
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto Lcd
            boolean r10 = r8 instanceof androidx.compose.ui.node.DelegatingNode
            if (r10 == 0) goto Lcd
            r10 = r8
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()
            r11 = r5
        La0:
            if (r10 == 0) goto Lca
            int r12 = r10.getKindSet$ui_release()
            r12 = r12 & r1
            if (r12 == 0) goto Lc5
            int r11 = r11 + 1
            if (r11 != r4) goto Laf
            r8 = r10
            goto Lc5
        Laf:
            if (r9 != 0) goto Lb8
            androidx.compose.runtime.collection.MutableVector r9 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r3]
            r9.<init>(r12, r5)
        Lb8:
            if (r8 == 0) goto Lc0
            if (r9 == 0) goto Lbf
            r9.add(r8)
        Lbf:
            r8 = r7
        Lc0:
            if (r9 == 0) goto Lc5
            r9.add(r10)
        Lc5:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto La0
        Lca:
            if (r11 != r4) goto Lcd
            goto L5e
        Lcd:
            androidx.compose.ui.Modifier$Node r8 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r9)
            goto L5e
        Ld2:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L52
        Ld8:
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r0)
            goto L38
        Ldd:
            return
    }
}
