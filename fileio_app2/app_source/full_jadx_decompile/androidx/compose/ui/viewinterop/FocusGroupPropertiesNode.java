package androidx.compose.ui.viewinterop;
/* compiled from: FocusGroupNode.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u001c\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0007H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Landroidx/compose/ui/viewinterop/FocusGroupPropertiesNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "Landroid/view/View$OnAttachStateChangeListener;", "()V", "focusedChild", "Landroid/view/View;", "getFocusedChild", "()Landroid/view/View;", "setFocusedChild", "(Landroid/view/View;)V", "applyFocusProperties", "", "focusProperties", "Landroidx/compose/ui/focus/FocusProperties;", "getFocusTargetOfEmbeddedViewWrapper", "Landroidx/compose/ui/focus/FocusTargetNode;", "onAttach", "onDetach", "onEnter", "Landroidx/compose/ui/focus/FocusRequester;", "focusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "onEnter-3ESFkO8", "(I)Landroidx/compose/ui/focus/FocusRequester;", "onExit", "onExit-3ESFkO8", "onGlobalFocusChanged", "oldFocus", "newFocus", "onViewAttachedToWindow", "v", "onViewDetachedFromWindow", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusGroupPropertiesNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.focus.FocusPropertiesModifierNode, android.view.ViewTreeObserver.OnGlobalFocusChangeListener, android.view.View.OnAttachStateChangeListener {
    private android.view.View focusedChild;

    public FocusGroupPropertiesNode() {
            r0 = this;
            r0.<init>()
            return
    }

    private final androidx.compose.ui.focus.FocusTargetNode getFocusTargetOfEmbeddedViewWrapper() {
            r11 = this;
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 1024(0x400, float:1.435E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 != 0) goto L19
            java.lang.String r2 = "visitLocalDescendants called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L19:
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L90
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            r2 = 0
            r3 = r2
        L2a:
            if (r0 == 0) goto L90
            int r4 = r0.getKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto L8b
            r4 = 0
            r5 = r0
            r6 = r4
        L36:
            if (r5 == 0) goto L8b
            boolean r7 = r5 instanceof androidx.compose.ui.focus.FocusTargetNode
            r8 = 1
            if (r7 == 0) goto L44
            androidx.compose.ui.focus.FocusTargetNode r5 = (androidx.compose.ui.focus.FocusTargetNode) r5
            if (r3 == 0) goto L42
            return r5
        L42:
            r3 = r8
            goto L86
        L44:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r1
            if (r7 == 0) goto L86
            boolean r7 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L86
            r7 = r5
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r9 = r2
        L57:
            if (r7 == 0) goto L83
            int r10 = r7.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto L7e
            int r9 = r9 + 1
            if (r9 != r8) goto L66
            r5 = r7
            goto L7e
        L66:
            if (r6 != 0) goto L71
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            r10 = 16
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r10]
            r6.<init>(r10, r2)
        L71:
            if (r5 == 0) goto L79
            if (r6 == 0) goto L78
            r6.add(r5)
        L78:
            r5 = r4
        L79:
            if (r6 == 0) goto L7e
            r6.add(r7)
        L7e:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L57
        L83:
            if (r9 != r8) goto L86
            goto L36
        L86:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L36
        L8b:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L2a
        L90:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not find focus target of embedded view wrapper"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(androidx.compose.ui.focus.FocusProperties r2) {
            r1 = this;
            r0 = 0
            r2.setCanFocus(r0)
            androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$applyFocusProperties$1 r0 = new androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$applyFocusProperties$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.setEnter(r0)
            androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$applyFocusProperties$2 r0 = new androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$applyFocusProperties$2
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.setExit(r0)
            return
    }

    public final android.view.View getFocusedChild() {
            r1 = this;
            android.view.View r0 = r1.focusedChild
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            super.onAttach()
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            android.view.View r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getView(r0)
            r1 = r2
            android.view.View$OnAttachStateChangeListener r1 = (android.view.View.OnAttachStateChangeListener) r1
            r0.addOnAttachStateChangeListener(r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            android.view.View r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getView(r0)
            r1 = r2
            android.view.View$OnAttachStateChangeListener r1 = (android.view.View.OnAttachStateChangeListener) r1
            r0.removeOnAttachStateChangeListener(r1)
            r0 = 0
            r2.focusedChild = r0
            super.onDetach()
            return
    }

    /* renamed from: onEnter-3ESFkO8  reason: not valid java name */
    public final androidx.compose.ui.focus.FocusRequester m6549onEnter3ESFkO8(int r5) {
            r4 = this;
            r0 = r4
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            android.view.View r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getView(r0)
            boolean r1 = r0.isFocused()
            if (r1 != 0) goto L46
            boolean r1 = r0.hasFocus()
            if (r1 == 0) goto L14
            goto L46
        L14:
            r1 = r4
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.Owner r2 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            androidx.compose.ui.focus.FocusOwner r2 = r2.getFocusOwner()
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            java.lang.String r3 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            android.view.View r1 = (android.view.View) r1
            java.lang.Integer r5 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.m3525toAndroidFocusDirection3ESFkO8(r5)
            android.graphics.Rect r1 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getCurrentlyFocusedRect(r2, r1, r0)
            boolean r5 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.requestInteropFocus(r0, r5, r1)
            if (r5 == 0) goto L3f
            androidx.compose.ui.focus.FocusRequester$Companion r5 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r5 = r5.getDefault()
            goto L45
        L3f:
            androidx.compose.ui.focus.FocusRequester$Companion r5 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r5 = r5.getCancel()
        L45:
            return r5
        L46:
            androidx.compose.ui.focus.FocusRequester$Companion r5 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r5 = r5.getDefault()
            return r5
    }

    /* renamed from: onExit-3ESFkO8  reason: not valid java name */
    public final androidx.compose.ui.focus.FocusRequester m6550onExit3ESFkO8(int r8) {
            r7 = this;
            r0 = r7
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            android.view.View r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getView(r0)
            boolean r1 = r0.hasFocus()
            if (r1 != 0) goto L14
            androidx.compose.ui.focus.FocusRequester$Companion r8 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r8 = r8.getDefault()
            return r8
        L14:
            r1 = r7
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.Owner r2 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            androidx.compose.ui.focus.FocusOwner r2 = r2.getFocusOwner()
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            java.lang.String r3 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            android.view.View r1 = (android.view.View) r1
            boolean r3 = r0 instanceof android.view.ViewGroup
            java.lang.String r4 = "host view did not take focus"
            if (r3 != 0) goto L47
            boolean r8 = r1.requestFocus()
            if (r8 == 0) goto L3d
            androidx.compose.ui.focus.FocusRequester$Companion r8 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r8 = r8.getDefault()
            return r8
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = r4.toString()
            r8.<init>(r0)
            throw r8
        L47:
            android.graphics.Rect r2 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getCurrentlyFocusedRect(r2, r1, r0)
            java.lang.Integer r8 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.m3525toAndroidFocusDirection3ESFkO8(r8)
            if (r8 == 0) goto L56
            int r8 = r8.intValue()
            goto L58
        L56:
            r8 = 130(0x82, float:1.82E-43)
        L58:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r5 = r7.focusedChild
            if (r5 == 0) goto L68
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r3 = r3.findNextFocus(r6, r5, r8)
            goto L6f
        L68:
            r5 = r1
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r3 = r3.findNextFocusFromRect(r5, r2, r8)
        L6f:
            if (r3 == 0) goto L81
            boolean r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$containsDescendant(r0, r3)
            if (r0 == 0) goto L81
            r3.requestFocus(r8, r2)
            androidx.compose.ui.focus.FocusRequester$Companion r8 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r8 = r8.getCancel()
            return r8
        L81:
            boolean r8 = r1.requestFocus()
            if (r8 == 0) goto L8e
            androidx.compose.ui.focus.FocusRequester$Companion r8 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r8 = r8.getDefault()
            return r8
        L8e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = r4.toString()
            r8.<init>(r0)
            throw r8
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(android.view.View r7, android.view.View r8) {
            r6 = this;
            r0 = r6
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.ui.node.Owner r1 = r1.getOwner$ui_release()
            if (r1 != 0) goto Le
            return
        Le:
            r1 = r6
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            android.view.View r1 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$getView(r1)
            androidx.compose.ui.node.Owner r2 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.focus.FocusOwner r2 = r2.getFocusOwner()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            r3 = 1
            r4 = 0
            if (r7 == 0) goto L33
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r5 != 0) goto L33
            boolean r7 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$containsDescendant(r1, r7)
            if (r7 == 0) goto L33
            r7 = r3
            goto L34
        L33:
            r7 = r4
        L34:
            if (r8 == 0) goto L44
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 != 0) goto L44
            boolean r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.access$containsDescendant(r1, r8)
            if (r0 == 0) goto L44
            r0 = r3
            goto L45
        L44:
            r0 = r4
        L45:
            if (r7 == 0) goto L4c
            if (r0 == 0) goto L4c
            r6.focusedChild = r8
            goto L99
        L4c:
            if (r0 == 0) goto L7a
            r6.focusedChild = r8
            androidx.compose.ui.focus.FocusTargetNode r7 = r6.getFocusTargetOfEmbeddedViewWrapper()
            androidx.compose.ui.focus.FocusStateImpl r8 = r7.getFocusState()
            boolean r8 = r8.getHasFocus()
            if (r8 != 0) goto L99
            androidx.compose.ui.focus.FocusTransactionManager r8 = r2.getFocusTransactionManager()
            boolean r0 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r8)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L6b
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r8)     // Catch: java.lang.Throwable -> L75
        L6b:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r8)     // Catch: java.lang.Throwable -> L75
            androidx.compose.ui.focus.FocusTransactionsKt.performRequestFocus(r7)     // Catch: java.lang.Throwable -> L75
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r8)
            goto L99
        L75:
            r7 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r8)
            throw r7
        L7a:
            r8 = 0
            if (r7 == 0) goto L97
            r6.focusedChild = r8
            androidx.compose.ui.focus.FocusTargetNode r7 = r6.getFocusTargetOfEmbeddedViewWrapper()
            androidx.compose.ui.focus.FocusStateImpl r7 = r7.getFocusState()
            boolean r7 = r7.isFocused()
            if (r7 == 0) goto L99
            androidx.compose.ui.focus.FocusDirection$Companion r7 = androidx.compose.ui.focus.FocusDirection.Companion
            int r7 = r7.m3519getExitdhqQ8s()
            r2.mo3528clearFocusI7lrPNg(r4, r3, r4, r7)
            goto L99
        L97:
            r6.focusedChild = r8
        L99:
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View r2) {
            r1 = this;
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r0 = r1
            android.view.ViewTreeObserver$OnGlobalFocusChangeListener r0 = (android.view.ViewTreeObserver.OnGlobalFocusChangeListener) r0
            r2.addOnGlobalFocusChangeListener(r0)
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r0 = r1
            android.view.ViewTreeObserver$OnGlobalFocusChangeListener r0 = (android.view.ViewTreeObserver.OnGlobalFocusChangeListener) r0
            r2.removeOnGlobalFocusChangeListener(r0)
            return
    }

    public final void setFocusedChild(android.view.View r1) {
            r0 = this;
            r0.focusedChild = r1
            return
    }
}
