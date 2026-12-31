package androidx.compose.ui.semantics;
/* compiled from: SemanticsNode.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000b\u001a\u00020\u0002H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0007H\u0002\u001a\"\u0010\u0011\u001a\u0004\u0018\u00010\u0002*\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0013H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0010*\u00020\u0007H\u0002\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"outerMergingSemantics", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/LayoutNode;", "getOuterMergingSemantics", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/node/SemanticsModifierNode;", "role", "Landroidx/compose/ui/semantics/Role;", "Landroidx/compose/ui/semantics/SemanticsNode;", "getRole", "(Landroidx/compose/ui/semantics/SemanticsNode;)Landroidx/compose/ui/semantics/Role;", "SemanticsNode", "layoutNode", "mergingEnabled", "", "outerSemanticsNode", "contentDescriptionFakeNodeId", "", "findClosestParentNode", "selector", "Lkotlin/Function1;", "roleFakeNodeId", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsNodeKt {
    public static final androidx.compose.ui.semantics.SemanticsNode SemanticsNode(androidx.compose.ui.node.LayoutNode r10, boolean r11) {
            androidx.compose.ui.node.NodeChain r0 = r10.getNodes$ui_release()
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r2 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r0)
            r2 = r2 & r1
            r3 = 0
            if (r2 == 0) goto L7e
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
        L16:
            if (r0 == 0) goto L7e
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L72
            r2 = r0
            r4 = r3
        L21:
            if (r2 == 0) goto L72
            boolean r5 = r2 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r5 == 0) goto L29
            r3 = r2
            goto L7e
        L29:
            int r5 = r2.getKindSet$ui_release()
            r5 = r5 & r1
            if (r5 == 0) goto L6d
            boolean r5 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L6d
            r5 = r2
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L3d:
            r8 = 1
            if (r5 == 0) goto L6a
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r1
            if (r9 == 0) goto L65
            int r7 = r7 + 1
            if (r7 != r8) goto L4d
            r2 = r5
            goto L65
        L4d:
            if (r4 != 0) goto L58
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
        L58:
            if (r2 == 0) goto L60
            if (r4 == 0) goto L5f
            r4.add(r2)
        L5f:
            r2 = r3
        L60:
            if (r4 == 0) goto L65
            r4.add(r5)
        L65:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L3d
        L6a:
            if (r7 != r8) goto L6d
            goto L21
        L6d:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L21
        L72:
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L7e
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L16
        L7e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.ui.node.SemanticsModifierNode r3 = (androidx.compose.ui.node.SemanticsModifierNode) r3
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r10.getCollapsedSemantics$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = new androidx.compose.ui.semantics.SemanticsNode
            r2.<init>(r0, r11, r10, r1)
            return r2
    }

    public static final androidx.compose.ui.semantics.SemanticsNode SemanticsNode(androidx.compose.ui.node.SemanticsModifierNode r2, boolean r3, androidx.compose.ui.node.LayoutNode r4) {
            androidx.compose.ui.semantics.SemanticsNode r0 = new androidx.compose.ui.semantics.SemanticsNode
            androidx.compose.ui.Modifier$Node r2 = r2.getNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r4.getCollapsedSemantics$ui_release()
            if (r1 != 0) goto L11
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r1.<init>()
        L11:
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.semantics.SemanticsNode SemanticsNode$default(androidx.compose.ui.node.SemanticsModifierNode r0, boolean r1, androidx.compose.ui.node.LayoutNode r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto Lb
            r2 = r0
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r2)
        Lb:
            androidx.compose.ui.semantics.SemanticsNode r0 = SemanticsNode(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$contentDescriptionFakeNodeId(androidx.compose.ui.semantics.SemanticsNode r0) {
            int r0 = contentDescriptionFakeNodeId(r0)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.semantics.Role access$getRole(androidx.compose.ui.semantics.SemanticsNode r0) {
            androidx.compose.ui.semantics.Role r0 = getRole(r0)
            return r0
    }

    public static final /* synthetic */ int access$roleFakeNodeId(androidx.compose.ui.semantics.SemanticsNode r0) {
            int r0 = roleFakeNodeId(r0)
            return r0
    }

    private static final int contentDescriptionFakeNodeId(androidx.compose.ui.semantics.SemanticsNode r1) {
            int r1 = r1.getId()
            r0 = 2000000000(0x77359400, float:3.682842E33)
            int r1 = r1 + r0
            return r1
    }

    public static final androidx.compose.ui.node.LayoutNode findClosestParentNode(androidx.compose.ui.node.LayoutNode r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNode, java.lang.Boolean> r2) {
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
        L4:
            if (r1 == 0) goto L18
            java.lang.Object r0 = r2.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13
            return r1
        L13:
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            goto L4
        L18:
            r1 = 0
            return r1
    }

    public static final androidx.compose.ui.node.SemanticsModifierNode getOuterMergingSemantics(androidx.compose.ui.node.LayoutNode r9) {
            androidx.compose.ui.node.NodeChain r9 = r9.getNodes$ui_release()
            r0 = 8
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r1 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r9)
            r1 = r1 & r0
            r2 = 0
            if (r1 == 0) goto L87
            androidx.compose.ui.Modifier$Node r9 = r9.getHead$ui_release()
        L16:
            if (r9 == 0) goto L87
            int r1 = r9.getKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto L7b
            r1 = r9
            r3 = r2
        L21:
            if (r1 == 0) goto L7b
            boolean r4 = r1 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r4 == 0) goto L32
            r4 = r1
            androidx.compose.ui.node.SemanticsModifierNode r4 = (androidx.compose.ui.node.SemanticsModifierNode) r4
            boolean r4 = r4.getShouldMergeDescendantSemantics()
            if (r4 == 0) goto L76
            r2 = r1
            goto L87
        L32:
            int r4 = r1.getKindSet$ui_release()
            r4 = r4 & r0
            if (r4 == 0) goto L76
            boolean r4 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L76
            r4 = r1
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L46:
            r7 = 1
            if (r4 == 0) goto L73
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L6e
            int r6 = r6 + 1
            if (r6 != r7) goto L56
            r1 = r4
            goto L6e
        L56:
            if (r3 != 0) goto L61
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
        L61:
            if (r1 == 0) goto L69
            if (r3 == 0) goto L68
            r3.add(r1)
        L68:
            r1 = r2
        L69:
            if (r3 == 0) goto L6e
            r3.add(r4)
        L6e:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L46
        L73:
            if (r6 != r7) goto L76
            goto L21
        L76:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L21
        L7b:
            int r1 = r9.getAggregateChildKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto L87
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L16
        L87:
            androidx.compose.ui.node.SemanticsModifierNode r2 = (androidx.compose.ui.node.SemanticsModifierNode) r2
            return r2
    }

    private static final androidx.compose.ui.semantics.Role getRole(androidx.compose.ui.semantics.SemanticsNode r1) {
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getRole()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r0)
            androidx.compose.ui.semantics.Role r1 = (androidx.compose.ui.semantics.Role) r1
            return r1
    }

    private static final int roleFakeNodeId(androidx.compose.ui.semantics.SemanticsNode r1) {
            int r1 = r1.getId()
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            int r1 = r1 + r0
            return r1
    }
}
