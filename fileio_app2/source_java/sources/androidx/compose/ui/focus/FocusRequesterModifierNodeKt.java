package androidx.compose.ui.focus;
/* compiled from: FocusRequesterModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0002H\u0000\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0007¨\u0006\t"}, d2 = {"captureFocus", "", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "freeFocus", "pinFocusedChild", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "requestFocus", "restoreFocusedChild", "saveFocusedChild", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusRequesterModifierNodeKt {
    public static final boolean captureFocus(androidx.compose.ui.focus.FocusRequesterModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 16
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L66
            boolean r7 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L21
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            boolean r1 = androidx.compose.ui.focus.FocusTransactionsKt.captureFocus(r1)
            if (r1 == 0) goto L61
            return r6
        L21:
            int r7 = r1.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L61
            boolean r7 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L61
            r7 = r1
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L34:
            if (r7 == 0) goto L5e
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L59
            int r8 = r8 + 1
            if (r8 != r6) goto L43
            r1 = r7
            goto L59
        L43:
            if (r3 != 0) goto L4c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L4c:
            if (r1 == 0) goto L54
            if (r3 == 0) goto L53
            r3.add(r1)
        L53:
            r1 = r2
        L54:
            if (r3 == 0) goto L59
            r3.add(r7)
        L59:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L34
        L5e:
            if (r8 != r6) goto L61
            goto Le
        L61:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L66:
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L10c
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r3, r5)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L89
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        L89:
            r1.add(r3)
        L8c:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto L10b
            int r10 = r1.getSize()
            int r10 = r10 - r6
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r3 = r10.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto La8
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        La8:
            if (r10 == 0) goto L8c
            int r3 = r10.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L106
            r3 = r2
        Lb2:
            if (r10 == 0) goto L8c
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto Lc1
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            boolean r10 = androidx.compose.ui.focus.FocusTransactionsKt.captureFocus(r10)
            if (r10 == 0) goto L101
            return r6
        Lc1:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L101
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L101
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        Ld4:
            if (r7 == 0) goto Lfe
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lf9
            int r8 = r8 + 1
            if (r8 != r6) goto Le3
            r10 = r7
            goto Lf9
        Le3:
            if (r3 != 0) goto Lec
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        Lec:
            if (r10 == 0) goto Lf4
            if (r3 == 0) goto Lf3
            r3.add(r10)
        Lf3:
            r10 = r2
        Lf4:
            if (r3 == 0) goto Lf9
            r3.add(r7)
        Lf9:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto Ld4
        Lfe:
            if (r8 != r6) goto L101
            goto Lb2
        L101:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lb2
        L106:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto La8
        L10b:
            return r5
        L10c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final boolean freeFocus(androidx.compose.ui.focus.FocusRequesterModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 16
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L66
            boolean r7 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L21
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            boolean r1 = androidx.compose.ui.focus.FocusTransactionsKt.freeFocus(r1)
            if (r1 == 0) goto L61
            return r6
        L21:
            int r7 = r1.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L61
            boolean r7 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L61
            r7 = r1
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L34:
            if (r7 == 0) goto L5e
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L59
            int r8 = r8 + 1
            if (r8 != r6) goto L43
            r1 = r7
            goto L59
        L43:
            if (r3 != 0) goto L4c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L4c:
            if (r1 == 0) goto L54
            if (r3 == 0) goto L53
            r3.add(r1)
        L53:
            r1 = r2
        L54:
            if (r3 == 0) goto L59
            r3.add(r7)
        L59:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L34
        L5e:
            if (r8 != r6) goto L61
            goto Le
        L61:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L66:
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L10c
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r3, r5)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L89
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        L89:
            r1.add(r3)
        L8c:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto L10b
            int r10 = r1.getSize()
            int r10 = r10 - r6
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r3 = r10.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto La8
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        La8:
            if (r10 == 0) goto L8c
            int r3 = r10.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L106
            r3 = r2
        Lb2:
            if (r10 == 0) goto L8c
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto Lc1
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            boolean r10 = androidx.compose.ui.focus.FocusTransactionsKt.freeFocus(r10)
            if (r10 == 0) goto L101
            return r6
        Lc1:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L101
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L101
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        Ld4:
            if (r7 == 0) goto Lfe
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lf9
            int r8 = r8 + 1
            if (r8 != r6) goto Le3
            r10 = r7
            goto Lf9
        Le3:
            if (r3 != 0) goto Lec
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        Lec:
            if (r10 == 0) goto Lf4
            if (r3 == 0) goto Lf3
            r3.add(r10)
        Lf3:
            r10 = r2
        Lf4:
            if (r3 == 0) goto Lf9
            r3.add(r7)
        Lf9:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto Ld4
        Lfe:
            if (r8 != r6) goto L101
            goto Lb2
        L101:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lb2
        L106:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto La8
        L10b:
            return r5
        L10c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final androidx.compose.ui.layout.PinnableContainer.PinnedHandle pinFocusedChild(androidx.compose.ui.focus.FocusRequesterModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 16
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L66
            boolean r7 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L21
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r1 = androidx.compose.ui.focus.FocusRestorerKt.pinFocusedChild(r1)
            if (r1 == 0) goto L61
            return r1
        L21:
            int r7 = r1.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L61
            boolean r7 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L61
            r7 = r1
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L34:
            if (r7 == 0) goto L5e
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L59
            int r8 = r8 + 1
            if (r8 != r6) goto L43
            r1 = r7
            goto L59
        L43:
            if (r3 != 0) goto L4c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L4c:
            if (r1 == 0) goto L54
            if (r3 == 0) goto L53
            r3.add(r1)
        L53:
            r1 = r2
        L54:
            if (r3 == 0) goto L59
            r3.add(r7)
        L59:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L34
        L5e:
            if (r8 != r6) goto L61
            goto Le
        L61:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L66:
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L10c
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r3, r5)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L89
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        L89:
            r1.add(r3)
        L8c:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto L10b
            int r10 = r1.getSize()
            int r10 = r10 - r6
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r3 = r10.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto La8
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        La8:
            if (r10 == 0) goto L8c
            int r3 = r10.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L106
            r3 = r2
        Lb2:
            if (r10 == 0) goto L8c
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto Lc1
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r10 = androidx.compose.ui.focus.FocusRestorerKt.pinFocusedChild(r10)
            if (r10 == 0) goto L101
            return r10
        Lc1:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L101
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L101
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        Ld4:
            if (r7 == 0) goto Lfe
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lf9
            int r8 = r8 + 1
            if (r8 != r6) goto Le3
            r10 = r7
            goto Lf9
        Le3:
            if (r3 != 0) goto Lec
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        Lec:
            if (r10 == 0) goto Lf4
            if (r3 == 0) goto Lf3
            r3.add(r10)
        Lf3:
            r10 = r2
        Lf4:
            if (r3 == 0) goto Lf9
            r3.add(r7)
        Lf9:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto Ld4
        Lfe:
            if (r8 != r6) goto L101
            goto Lb2
        L101:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lb2
        L106:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto La8
        L10b:
            return r2
        L10c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final boolean requestFocus(androidx.compose.ui.focus.FocusRequesterModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 16
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L7d
            boolean r7 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L38
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            androidx.compose.ui.focus.FocusProperties r10 = r1.fetchFocusProperties$ui_release()
            boolean r10 = r10.getCanFocus()
            if (r10 == 0) goto L29
            boolean r10 = androidx.compose.ui.focus.FocusTransactionsKt.requestFocus(r1)
            goto L37
        L29:
            androidx.compose.ui.focus.FocusDirection$Companion r10 = androidx.compose.ui.focus.FocusDirection.Companion
            int r10 = r10.m3518getEnterdhqQ8s()
            androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1 r0 = androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            boolean r10 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.m3560findChildCorrespondingToFocusEnterOMvw8(r1, r10, r0)
        L37:
            return r10
        L38:
            int r7 = r1.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L78
            boolean r7 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L78
            r7 = r1
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L4b:
            if (r7 == 0) goto L75
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L70
            int r8 = r8 + 1
            if (r8 != r6) goto L5a
            r1 = r7
            goto L70
        L5a:
            if (r3 != 0) goto L63
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L63:
            if (r1 == 0) goto L6b
            if (r3 == 0) goto L6a
            r3.add(r1)
        L6a:
            r1 = r2
        L6b:
            if (r3 == 0) goto L70
            r3.add(r7)
        L70:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L4b
        L75:
            if (r8 != r6) goto L78
            goto Le
        L78:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L7d:
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L13a
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r3, r5)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto La0
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto La3
        La0:
            r1.add(r3)
        La3:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto L139
            int r10 = r1.getSize()
            int r10 = r10 - r6
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r3 = r10.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto Lbf
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto La3
        Lbf:
            if (r10 == 0) goto La3
            int r3 = r10.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L134
            r3 = r2
        Lc9:
            if (r10 == 0) goto La3
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto Lef
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            androidx.compose.ui.focus.FocusProperties r0 = r10.fetchFocusProperties$ui_release()
            boolean r0 = r0.getCanFocus()
            if (r0 == 0) goto Le0
            boolean r10 = androidx.compose.ui.focus.FocusTransactionsKt.requestFocus(r10)
            goto Lee
        Le0:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3518getEnterdhqQ8s()
            androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1 r1 = androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            boolean r10 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.m3560findChildCorrespondingToFocusEnterOMvw8(r10, r0, r1)
        Lee:
            return r10
        Lef:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L12f
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L12f
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L102:
            if (r7 == 0) goto L12c
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L127
            int r8 = r8 + 1
            if (r8 != r6) goto L111
            r10 = r7
            goto L127
        L111:
            if (r3 != 0) goto L11a
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L11a:
            if (r10 == 0) goto L122
            if (r3 == 0) goto L121
            r3.add(r10)
        L121:
            r10 = r2
        L122:
            if (r3 == 0) goto L127
            r3.add(r7)
        L127:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L102
        L12c:
            if (r8 != r6) goto L12f
            goto Lc9
        L12f:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lc9
        L134:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto Lbf
        L139:
            return r5
        L13a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final boolean restoreFocusedChild(androidx.compose.ui.focus.FocusRequesterModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 16
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L66
            boolean r7 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L21
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            boolean r1 = androidx.compose.ui.focus.FocusRestorerKt.restoreFocusedChild(r1)
            if (r1 == 0) goto L61
            return r6
        L21:
            int r7 = r1.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L61
            boolean r7 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L61
            r7 = r1
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L34:
            if (r7 == 0) goto L5e
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L59
            int r8 = r8 + 1
            if (r8 != r6) goto L43
            r1 = r7
            goto L59
        L43:
            if (r3 != 0) goto L4c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L4c:
            if (r1 == 0) goto L54
            if (r3 == 0) goto L53
            r3.add(r1)
        L53:
            r1 = r2
        L54:
            if (r3 == 0) goto L59
            r3.add(r7)
        L59:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L34
        L5e:
            if (r8 != r6) goto L61
            goto Le
        L61:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L66:
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L10c
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r3, r5)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L89
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        L89:
            r1.add(r3)
        L8c:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto L10b
            int r10 = r1.getSize()
            int r10 = r10 - r6
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r3 = r10.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto La8
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        La8:
            if (r10 == 0) goto L8c
            int r3 = r10.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L106
            r3 = r2
        Lb2:
            if (r10 == 0) goto L8c
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto Lc1
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            boolean r10 = androidx.compose.ui.focus.FocusRestorerKt.restoreFocusedChild(r10)
            if (r10 == 0) goto L101
            return r6
        Lc1:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L101
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L101
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        Ld4:
            if (r7 == 0) goto Lfe
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lf9
            int r8 = r8 + 1
            if (r8 != r6) goto Le3
            r10 = r7
            goto Lf9
        Le3:
            if (r3 != 0) goto Lec
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        Lec:
            if (r10 == 0) goto Lf4
            if (r3 == 0) goto Lf3
            r3.add(r10)
        Lf3:
            r10 = r2
        Lf4:
            if (r3 == 0) goto Lf9
            r3.add(r7)
        Lf9:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto Ld4
        Lfe:
            if (r8 != r6) goto L101
            goto Lb2
        L101:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lb2
        L106:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto La8
        L10b:
            return r5
        L10c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final boolean saveFocusedChild(androidx.compose.ui.focus.FocusRequesterModifierNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            r2 = 0
            r3 = r2
        Le:
            r4 = 16
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L66
            boolean r7 = r1 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L21
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            boolean r1 = androidx.compose.ui.focus.FocusRestorerKt.saveFocusedChild(r1)
            if (r1 == 0) goto L61
            return r6
        L21:
            int r7 = r1.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L61
            boolean r7 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L61
            r7 = r1
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L34:
            if (r7 == 0) goto L5e
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L59
            int r8 = r8 + 1
            if (r8 != r6) goto L43
            r1 = r7
            goto L59
        L43:
            if (r3 != 0) goto L4c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        L4c:
            if (r1 == 0) goto L54
            if (r3 == 0) goto L53
            r3.add(r1)
        L53:
            r1 = r2
        L54:
            if (r3 == 0) goto L59
            r3.add(r7)
        L59:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L34
        L5e:
            if (r8 != r6) goto L61
            goto Le
        L61:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Le
        L66:
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto L10c
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r4]
            r1.<init>(r3, r5)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L89
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        L89:
            r1.add(r3)
        L8c:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto L10b
            int r10 = r1.getSize()
            int r10 = r10 - r6
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r3 = r10.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 != 0) goto La8
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L8c
        La8:
            if (r10 == 0) goto L8c
            int r3 = r10.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L106
            r3 = r2
        Lb2:
            if (r10 == 0) goto L8c
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto Lc1
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            boolean r10 = androidx.compose.ui.focus.FocusRestorerKt.saveFocusedChild(r10)
            if (r10 == 0) goto L101
            return r6
        Lc1:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L101
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L101
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        Ld4:
            if (r7 == 0) goto Lfe
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lf9
            int r8 = r8 + 1
            if (r8 != r6) goto Le3
            r10 = r7
            goto Lf9
        Le3:
            if (r3 != 0) goto Lec
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r9, r5)
        Lec:
            if (r10 == 0) goto Lf4
            if (r3 == 0) goto Lf3
            r3.add(r10)
        Lf3:
            r10 = r2
        Lf4:
            if (r3 == 0) goto Lf9
            r3.add(r7)
        Lf9:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto Ld4
        Lfe:
            if (r8 != r6) goto L101
            goto Lb2
        L101:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lb2
        L106:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto La8
        L10b:
            return r5
        L10c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }
}
