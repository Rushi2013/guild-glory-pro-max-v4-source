package androidx.compose.ui.focus;
/* compiled from: FocusEventModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"getFocusState", "Landroidx/compose/ui/focus/FocusState;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "invalidateFocusEvent", "", "refreshFocusEventNodes", "Landroidx/compose/ui/focus/FocusTargetNode;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusEventModifierNodeKt {

    /* compiled from: FocusEventModifierNode.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.focus.FocusEventModifierNodeKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final androidx.compose.ui.focus.FocusState getFocusState(androidx.compose.ui.focus.FocusEventModifierNode r12) {
            androidx.compose.ui.node.DelegatableNode r12 = (androidx.compose.ui.node.DelegatableNode) r12
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r12.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 3
            r5 = 2
            r6 = 16
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L77
            boolean r9 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r9 == 0) goto L32
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            androidx.compose.ui.focus.FocusStateImpl r1 = r1.getFocusState()
            int[] r6 = androidx.compose.ui.focus.FocusEventModifierNodeKt.WhenMappings.$EnumSwitchMapping$0
            int r7 = r1.ordinal()
            r6 = r6[r7]
            if (r6 == r8) goto L2f
            if (r6 == r5) goto L2f
            if (r6 == r4) goto L2f
            goto L72
        L2f:
            androidx.compose.ui.focus.FocusState r1 = (androidx.compose.ui.focus.FocusState) r1
            return r1
        L32:
            int r4 = r1.getKindSet$ui_release()
            r4 = r4 & r0
            if (r4 == 0) goto L72
            boolean r4 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L72
            r4 = r1
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = r7
        L45:
            if (r4 == 0) goto L6f
            int r9 = r4.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L6a
            int r5 = r5 + 1
            if (r5 != r8) goto L54
            r1 = r4
            goto L6a
        L54:
            if (r3 != 0) goto L5d
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r6]
            r3.<init>(r9, r7)
        L5d:
            if (r1 == 0) goto L65
            if (r3 == 0) goto L64
            r3.add(r1)
        L64:
            r1 = r2
        L65:
            if (r3 == 0) goto L6a
            r3.add(r4)
        L6a:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L45
        L6f:
            if (r5 != r8) goto L72
            goto Le
        L72:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L77:
            androidx.compose.ui.Modifier$Node r1 = r12.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L130
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r6]
            r1.<init>(r3, r7)
            androidx.compose.ui.Modifier$Node r3 = r12.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L9a
            androidx.compose.ui.Modifier$Node r12 = r12.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r12)
            goto L9d
        L9a:
            r1.add(r3)
        L9d:
            boolean r12 = r1.isNotEmpty()
            if (r12 == 0) goto L12b
            int r12 = r1.getSize()
            int r12 = r12 - r8
            java.lang.Object r12 = r1.removeAt(r12)
            androidx.compose.ui.Modifier$Node r12 = (androidx.compose.ui.Modifier.Node) r12
            int r3 = r12.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto Lb9
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r12)
            goto L9d
        Lb9:
            if (r12 == 0) goto L9d
            int r3 = r12.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L126
            r3 = r2
        Lc3:
            if (r12 == 0) goto L9d
            boolean r9 = r12 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r9 == 0) goto Le1
            androidx.compose.ui.focus.FocusTargetNode r12 = (androidx.compose.ui.focus.FocusTargetNode) r12
            androidx.compose.ui.focus.FocusStateImpl r12 = r12.getFocusState()
            int[] r9 = androidx.compose.ui.focus.FocusEventModifierNodeKt.WhenMappings.$EnumSwitchMapping$0
            int r10 = r12.ordinal()
            r9 = r9[r10]
            if (r9 == r8) goto Lde
            if (r9 == r5) goto Lde
            if (r9 == r4) goto Lde
            goto L121
        Lde:
            androidx.compose.ui.focus.FocusState r12 = (androidx.compose.ui.focus.FocusState) r12
            return r12
        Le1:
            int r9 = r12.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L121
            boolean r9 = r12 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto L121
            r9 = r12
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = r7
        Lf4:
            if (r9 == 0) goto L11e
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto L119
            int r10 = r10 + 1
            if (r10 != r8) goto L103
            r12 = r9
            goto L119
        L103:
            if (r3 != 0) goto L10c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r6]
            r3.<init>(r11, r7)
        L10c:
            if (r12 == 0) goto L114
            if (r3 == 0) goto L113
            r3.add(r12)
        L113:
            r12 = r2
        L114:
            if (r3 == 0) goto L119
            r3.add(r9)
        L119:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto Lf4
        L11e:
            if (r10 != r8) goto L121
            goto Lc3
        L121:
            androidx.compose.ui.Modifier$Node r12 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lc3
        L126:
            androidx.compose.ui.Modifier$Node r12 = r12.getChild$ui_release()
            goto Lb9
        L12b:
            androidx.compose.ui.focus.FocusStateImpl r12 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            androidx.compose.ui.focus.FocusState r12 = (androidx.compose.ui.focus.FocusState) r12
            return r12
        L130:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            throw r12
    }

    public static final void invalidateFocusEvent(androidx.compose.ui.focus.FocusEventModifierNode r1) {
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.focus.FocusOwner r0 = r0.getFocusOwner()
            r0.scheduleInvalidation(r1)
            return
    }

    public static final void refreshFocusEventNodes(androidx.compose.ui.focus.FocusTargetNode r13) {
            androidx.compose.ui.node.DelegatableNode r13 = (androidx.compose.ui.node.DelegatableNode) r13
            r0 = 4096(0x1000, float:5.74E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            r1 = 1024(0x400, float:1.435E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r13.getNode()
            r3 = r0 | r1
            androidx.compose.ui.Modifier$Node r4 = r13.getNode()
            boolean r4 = r4.isAttached()
            if (r4 == 0) goto Lc9
            androidx.compose.ui.Modifier$Node r4 = r13.getNode()
            androidx.compose.ui.node.LayoutNode r13 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r13)
        L26:
            if (r13 == 0) goto Lc8
            androidx.compose.ui.node.NodeChain r5 = r13.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r5 = r5.getHead$ui_release()
            int r5 = r5.getAggregateChildKindSet$ui_release()
            r5 = r5 & r3
            r6 = 0
            if (r5 == 0) goto Lb3
        L38:
            if (r4 == 0) goto Lb3
            int r5 = r4.getKindSet$ui_release()
            r5 = r5 & r3
            if (r5 == 0) goto Lae
            if (r4 == r2) goto L4c
            int r5 = r4.getKindSet$ui_release()
            r5 = r5 & r1
            if (r5 == 0) goto L4c
            goto Lc8
        L4c:
            int r5 = r4.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Lae
            r5 = r4
            r7 = r6
        L55:
            if (r5 == 0) goto Lae
            boolean r8 = r5 instanceof androidx.compose.ui.focus.FocusEventModifierNode
            if (r8 == 0) goto L65
            androidx.compose.ui.focus.FocusEventModifierNode r5 = (androidx.compose.ui.focus.FocusEventModifierNode) r5
            androidx.compose.ui.focus.FocusState r8 = getFocusState(r5)
            r5.onFocusEvent(r8)
            goto La9
        L65:
            int r8 = r5.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto La9
            boolean r8 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto La9
            r8 = r5
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = 0
            r10 = r9
        L79:
            r11 = 1
            if (r8 == 0) goto La6
            int r12 = r8.getKindSet$ui_release()
            r12 = r12 & r0
            if (r12 == 0) goto La1
            int r10 = r10 + 1
            if (r10 != r11) goto L89
            r5 = r8
            goto La1
        L89:
            if (r7 != 0) goto L94
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            r11 = 16
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r11]
            r7.<init>(r11, r9)
        L94:
            if (r5 == 0) goto L9c
            if (r7 == 0) goto L9b
            r7.add(r5)
        L9b:
            r5 = r6
        L9c:
            if (r7 == 0) goto La1
            r7.add(r8)
        La1:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L79
        La6:
            if (r10 != r11) goto La9
            goto L55
        La9:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L55
        Lae:
            androidx.compose.ui.Modifier$Node r4 = r4.getParent$ui_release()
            goto L38
        Lb3:
            androidx.compose.ui.node.LayoutNode r13 = r13.getParent$ui_release()
            if (r13 == 0) goto Lc5
            androidx.compose.ui.node.NodeChain r4 = r13.getNodes$ui_release()
            if (r4 == 0) goto Lc5
            androidx.compose.ui.Modifier$Node r4 = r4.getTail$ui_release()
            goto L26
        Lc5:
            r4 = r6
            goto L26
        Lc8:
            return
        Lc9:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
    }
}
