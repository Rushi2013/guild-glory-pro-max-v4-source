package androidx.compose.ui.focus;
/* compiled from: FocusRestorer.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0007\u001a\u000e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\tH\u0000\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\tH\u0001\u001a\f\u0010\f\u001a\u00020\u000b*\u00020\tH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"PrevFocusedChild", "", "focusRestorer", "Landroidx/compose/ui/Modifier;", "onRestoreFailed", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/FocusRequester;", "pinFocusedChild", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "Landroidx/compose/ui/focus/FocusTargetNode;", "restoreFocusedChild", "", "saveFocusedChild", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusRestorerKt {
    private static final java.lang.String PrevFocusedChild = "previouslyFocusedChildHash";

    public static final androidx.compose.ui.Modifier focusRestorer(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r2) {
            androidx.compose.ui.focus.FocusRestorerElement r0 = new androidx.compose.ui.focus.FocusRestorerElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier focusRestorer$default(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function0 r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.Modifier r0 = focusRestorer(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.layout.PinnableContainer.PinnedHandle pinFocusedChild(androidx.compose.ui.focus.FocusTargetNode r1) {
            androidx.compose.ui.focus.FocusTargetNode r1 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r1)
            if (r1 == 0) goto L1b
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r1 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r1
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.layout.PinnableContainerKt.getLocalPinnableContainer()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            java.lang.Object r1 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r1, r0)
            androidx.compose.ui.layout.PinnableContainer r1 = (androidx.compose.ui.layout.PinnableContainer) r1
            if (r1 == 0) goto L1b
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r1 = r1.pin()
            goto L1c
        L1b:
            r1 = 0
        L1c:
            return r1
    }

    public static final boolean restoreFocusedChild(androidx.compose.ui.focus.FocusTargetNode r11) {
            int r0 = r11.getPreviouslyFocusedChildHash()
            if (r0 != 0) goto L28
            r0 = r11
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r0
            if (r0 == 0) goto L28
            java.lang.String r1 = "previouslyFocusedChildHash"
            java.lang.Object r0 = r0.consumeRestored(r1)
            if (r0 == 0) goto L28
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r11.setPreviouslyFocusedChildHash(r0)
        L28:
            int r0 = r11.getPreviouslyFocusedChildHash()
            r1 = 0
            if (r0 != 0) goto L30
            return r1
        L30:
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r2 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r3 = r0.getNode()
            boolean r3 = r3.isAttached()
            if (r3 == 0) goto L102
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r4 = 16
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r5, r1)
            androidx.compose.ui.Modifier$Node r5 = r0.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            if (r5 != 0) goto L5e
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r3, r0)
            goto L61
        L5e:
            r3.add(r5)
        L61:
            boolean r0 = r3.isNotEmpty()
            if (r0 == 0) goto L101
            int r0 = r3.getSize()
            r5 = 1
            int r0 = r0 - r5
            java.lang.Object r0 = r3.removeAt(r0)
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            int r6 = r0.getAggregateChildKindSet$ui_release()
            r6 = r6 & r2
            if (r6 != 0) goto L7e
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r3, r0)
            goto L61
        L7e:
            if (r0 == 0) goto L61
            int r6 = r0.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Lfb
            r6 = 0
            r7 = r6
        L89:
            if (r0 == 0) goto L61
            boolean r8 = r0 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r8 == 0) goto Lb6
            androidx.compose.ui.focus.FocusTargetNode r0 = (androidx.compose.ui.focus.FocusTargetNode) r0
            boolean r8 = r0.isAttached()
            if (r8 == 0) goto Lf6
            r8 = r0
            androidx.compose.ui.node.DelegatableNode r8 = (androidx.compose.ui.node.DelegatableNode) r8
            androidx.compose.ui.node.LayoutNode r8 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r8)
            int r8 = r8.getCompositeKeyHash()
            int r9 = r11.getPreviouslyFocusedChildHash()
            if (r8 != r9) goto Lf6
            boolean r11 = restoreFocusedChild(r0)
            if (r11 != 0) goto Lb4
            boolean r11 = androidx.compose.ui.focus.FocusTransactionsKt.requestFocus(r0)
            if (r11 == 0) goto Lb5
        Lb4:
            r1 = r5
        Lb5:
            return r1
        Lb6:
            int r8 = r0.getKindSet$ui_release()
            r8 = r8 & r2
            if (r8 == 0) goto Lf6
            boolean r8 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Lf6
            r8 = r0
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r1
        Lc9:
            if (r8 == 0) goto Lf3
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto Lee
            int r9 = r9 + 1
            if (r9 != r5) goto Ld8
            r0 = r8
            goto Lee
        Ld8:
            if (r7 != 0) goto Le1
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r4]
            r7.<init>(r10, r1)
        Le1:
            if (r0 == 0) goto Le9
            if (r7 == 0) goto Le8
            r7.add(r0)
        Le8:
            r0 = r6
        Le9:
            if (r7 == 0) goto Lee
            r7.add(r8)
        Lee:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto Lc9
        Lf3:
            if (r9 != r5) goto Lf6
            goto L89
        Lf6:
            androidx.compose.ui.Modifier$Node r0 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L89
        Lfb:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L7e
        L101:
            return r1
        L102:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
    }

    public static final boolean saveFocusedChild(androidx.compose.ui.focus.FocusTargetNode r11) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r11.getFocusState()
            boolean r0 = r0.getHasFocus()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r2 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r3 = r0.getNode()
            boolean r3 = r3.isAttached()
            if (r3 == 0) goto Lef
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r4 = 16
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r4]
            r3.<init>(r5, r1)
            androidx.compose.ui.Modifier$Node r5 = r0.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            if (r5 != 0) goto L3a
            androidx.compose.ui.Modifier$Node r0 = r0.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r3, r0)
            goto L3d
        L3a:
            r3.add(r5)
        L3d:
            boolean r0 = r3.isNotEmpty()
            if (r0 == 0) goto Lee
            int r0 = r3.getSize()
            r5 = 1
            int r0 = r0 - r5
            java.lang.Object r0 = r3.removeAt(r0)
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            int r6 = r0.getAggregateChildKindSet$ui_release()
            r6 = r6 & r2
            if (r6 != 0) goto L5a
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r3, r0)
            goto L3d
        L5a:
            if (r0 == 0) goto L3d
            int r6 = r0.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Le8
            r6 = 0
            r7 = r6
        L65:
            if (r0 == 0) goto L3d
            boolean r8 = r0 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r8 == 0) goto La2
            androidx.compose.ui.focus.FocusTargetNode r0 = (androidx.compose.ui.focus.FocusTargetNode) r0
            androidx.compose.ui.focus.FocusStateImpl r8 = r0.getFocusState()
            boolean r8 = r8.getHasFocus()
            if (r8 == 0) goto Le2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            int r0 = r0.getCompositeKeyHash()
            r11.setPreviouslyFocusedChildHash(r0)
            r0 = r11
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r0
            if (r0 == 0) goto La1
            androidx.compose.ui.focus.FocusRestorerKt$saveFocusedChild$1$1 r1 = new androidx.compose.ui.focus.FocusRestorerKt$saveFocusedChild$1$1
            r1.<init>(r11)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.String r11 = "previouslyFocusedChildHash"
            r0.registerProvider(r11, r1)
        La1:
            return r5
        La2:
            int r8 = r0.getKindSet$ui_release()
            r8 = r8 & r2
            if (r8 == 0) goto Le2
            boolean r8 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Le2
            r8 = r0
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r1
        Lb5:
            if (r8 == 0) goto Ldf
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto Lda
            int r9 = r9 + 1
            if (r9 != r5) goto Lc4
            r0 = r8
            goto Lda
        Lc4:
            if (r7 != 0) goto Lcd
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r4]
            r7.<init>(r10, r1)
        Lcd:
            if (r0 == 0) goto Ld5
            if (r7 == 0) goto Ld4
            r7.add(r0)
        Ld4:
            r0 = r6
        Ld5:
            if (r7 == 0) goto Lda
            r7.add(r8)
        Lda:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto Lb5
        Ldf:
            if (r9 != r5) goto Le2
            goto L65
        Le2:
            androidx.compose.ui.Modifier$Node r0 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L65
        Le8:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L5a
        Lee:
            return r1
        Lef:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
    }
}
