package androidx.compose.ui.node;
/* compiled from: DelegatingNode.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\rH\u0004¢\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u0016H\u0080\b¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\u0014H\u0010¢\u0006\u0002\b\u0019J\r\u0010\u001a\u001a\u00020\u0014H\u0010¢\u0006\u0002\b\u001bJ\r\u0010\u001c\u001a\u00020\u0014H\u0010¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u0014H\u0010¢\u0006\u0002\b\u001fJ\r\u0010 \u001a\u00020\u0014H\u0010¢\u0006\u0002\b!J\u0015\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0001H\u0010¢\u0006\u0002\b$J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000eH\u0004J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000eH\u0000¢\u0006\u0002\b(J\u0017\u0010)\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010+H\u0010¢\u0006\u0002\b,J\u0018\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u000200H\u0002J\u0018\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\u0001H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\f¨\u00064"}, d2 = {"Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/Modifier$Node;", "()V", "delegate", "getDelegate$ui_release", "()Landroidx/compose/ui/Modifier$Node;", "setDelegate$ui_release", "(Landroidx/compose/ui/Modifier$Node;)V", "selfKindSet", "", "getSelfKindSet$ui_release$annotations", "getSelfKindSet$ui_release", "()I", "T", "Landroidx/compose/ui/node/DelegatableNode;", "delegatableNode", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/DelegatableNode;", "delegateUnprotected", "delegateUnprotected$ui_release", "forEachImmediateDelegate", "", "block", "Lkotlin/Function1;", "forEachImmediateDelegate$ui_release", "markAsAttached", "markAsAttached$ui_release", "markAsDetached", "markAsDetached$ui_release", "reset", "reset$ui_release", "runAttachLifecycle", "runAttachLifecycle$ui_release", "runDetachLifecycle", "runDetachLifecycle$ui_release", "setAsDelegateTo", "owner", "setAsDelegateTo$ui_release", "undelegate", "instance", "undelegateUnprotected", "undelegateUnprotected$ui_release", "updateCoordinator", "coordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "updateCoordinator$ui_release", "updateNodeKindSet", "newKindSet", "recalculateOwner", "", "validateDelegateKindSet", "delegateKindSet", "delegateNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class DelegatingNode extends androidx.compose.ui.Modifier.Node {
    public static final int $stable = 8;
    private androidx.compose.ui.Modifier.Node delegate;
    private final int selfKindSet;

    static {
            return
    }

    public DelegatingNode() {
            r1 = this;
            r1.<init>()
            r0 = r1
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            int r0 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFrom(r0)
            r1.selfKindSet = r0
            return
    }

    public static /* synthetic */ void getSelfKindSet$ui_release$annotations() {
            return
    }

    private final void updateNodeKindSet(int r4, boolean r5) {
            r3 = this;
            int r0 = r3.getKindSet$ui_release()
            r3.setKindSet$ui_release(r4)
            if (r0 == r4) goto L5c
            r0 = r3
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            boolean r0 = androidx.compose.ui.node.DelegatableNodeKt.isDelegationRoot(r0)
            if (r0 == 0) goto L15
            r3.setAggregateChildKindSet$ui_release(r4)
        L15:
            boolean r0 = r3.isAttached()
            if (r0 == 0) goto L5c
            androidx.compose.ui.Modifier$Node r0 = r3.getNode()
            r1 = r3
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
        L22:
            if (r1 == 0) goto L33
            int r2 = r1.getKindSet$ui_release()
            r4 = r4 | r2
            r1.setKindSet$ui_release(r4)
            if (r1 == r0) goto L33
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L22
        L33:
            if (r5 == 0) goto L3e
            if (r1 != r0) goto L3e
            int r4 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFromIncludingDelegates(r0)
            r0.setKindSet$ui_release(r4)
        L3e:
            if (r1 == 0) goto L4b
            androidx.compose.ui.Modifier$Node r5 = r1.getChild$ui_release()
            if (r5 == 0) goto L4b
            int r5 = r5.getAggregateChildKindSet$ui_release()
            goto L4c
        L4b:
            r5 = 0
        L4c:
            r4 = r4 | r5
        L4d:
            if (r1 == 0) goto L5c
            int r5 = r1.getKindSet$ui_release()
            r4 = r4 | r5
            r1.setAggregateChildKindSet$ui_release(r4)
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L4d
        L5c:
            return
    }

    private final void validateDelegateKindSet(int r4, androidx.compose.ui.Modifier.Node r5) {
            r3 = this;
            int r0 = r3.getKindSet$ui_release()
            r1 = 2
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r4 = r4 & r2
            if (r4 == 0) goto L33
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r4 = r4 & r0
            if (r4 == 0) goto L33
            boolean r4 = r3 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r4 != 0) goto L33
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: "
            r4.<init>(r0)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r0 = "\nDelegate Node: "
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r4)
        L33:
            return
    }

    protected final <T extends androidx.compose.ui.node.DelegatableNode> T delegate(T r7) {
            r6 = this;
            androidx.compose.ui.Modifier$Node r0 = r7.getNode()
            r1 = 0
            if (r0 == r7) goto L2f
            boolean r2 = r7 instanceof androidx.compose.ui.Modifier.Node
            if (r2 == 0) goto Lf
            r2 = r7
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 == 0) goto L16
            androidx.compose.ui.Modifier$Node r1 = r2.getParent$ui_release()
        L16:
            androidx.compose.ui.Modifier$Node r2 = r6.getNode()
            if (r0 != r2) goto L23
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r0 == 0) goto L23
            return r7
        L23:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot delegate to an already delegated node"
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L2f:
            boolean r2 = r0.isAttached()
            if (r2 == 0) goto L3a
            java.lang.String r2 = "Cannot delegate to an already attached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L3a:
            androidx.compose.ui.Modifier$Node r2 = r6.getNode()
            r0.setAsDelegateTo$ui_release(r2)
            int r2 = r6.getKindSet$ui_release()
            int r3 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFromIncludingDelegates(r0)
            r0.setKindSet$ui_release(r3)
            r6.validateDelegateKindSet(r3, r0)
            androidx.compose.ui.Modifier$Node r4 = r6.delegate
            r0.setChild$ui_release(r4)
            r6.delegate = r0
            r4 = r6
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            r0.setParent$ui_release(r4)
            int r4 = r6.getKindSet$ui_release()
            r4 = r4 | r3
            r5 = 0
            r6.updateNodeKindSet(r4, r5)
            boolean r4 = r6.isAttached()
            if (r4 == 0) goto La1
            r4 = 2
            int r5 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            r3 = r3 & r5
            if (r3 == 0) goto L91
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            r2 = r2 & r3
            if (r2 == 0) goto L7b
            goto L91
        L7b:
            r2 = r6
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r2)
            androidx.compose.ui.node.NodeChain r2 = r2.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r6.getNode()
            r3.updateCoordinator$ui_release(r1)
            r2.syncCoordinators()
            goto L98
        L91:
            androidx.compose.ui.node.NodeCoordinator r1 = r6.getCoordinator$ui_release()
            r6.updateCoordinator$ui_release(r1)
        L98:
            r0.markAsAttached$ui_release()
            r0.runAttachLifecycle$ui_release()
            androidx.compose.ui.node.NodeKindKt.autoInvalidateInsertedNode(r0)
        La1:
            return r7
    }

    public final <T extends androidx.compose.ui.node.DelegatableNode> T delegateUnprotected$ui_release(T r1) {
            r0 = this;
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            return r1
    }

    public final void forEachImmediateDelegate$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L4:
            if (r0 == 0) goto Le
            r2.invoke(r0)
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        Le:
            return
    }

    public final androidx.compose.ui.Modifier.Node getDelegate$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.delegate
            return r0
    }

    public final int getSelfKindSet$ui_release() {
            r1 = this;
            int r0 = r1.selfKindSet
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void markAsAttached$ui_release() {
            r2 = this;
            super.markAsAttached$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r2.getDelegate$ui_release()
        L7:
            if (r0 == 0) goto L1e
            androidx.compose.ui.node.NodeCoordinator r1 = r2.getCoordinator$ui_release()
            r0.updateCoordinator$ui_release(r1)
            boolean r1 = r0.isAttached()
            if (r1 != 0) goto L19
            r0.markAsAttached$ui_release()
        L19:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L7
        L1e:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void markAsDetached$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L4:
            if (r0 == 0) goto Le
            r0.markAsDetached$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        Le:
            super.markAsDetached$ui_release()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void reset$ui_release() {
            r1 = this;
            super.reset$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L7:
            if (r0 == 0) goto L11
            r0.reset$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L7
        L11:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void runAttachLifecycle$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L4:
            if (r0 == 0) goto Le
            r0.runAttachLifecycle$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L4
        Le:
            super.runAttachLifecycle$ui_release()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void runDetachLifecycle$ui_release() {
            r1 = this;
            super.runDetachLifecycle$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L7:
            if (r0 == 0) goto L11
            r0.runDetachLifecycle$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L7
        L11:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void setAsDelegateTo$ui_release(androidx.compose.ui.Modifier.Node r2) {
            r1 = this;
            super.setAsDelegateTo$ui_release(r2)
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L7:
            if (r0 == 0) goto L11
            r0.setAsDelegateTo$ui_release(r2)
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L7
        L11:
            return
    }

    public final void setDelegate$ui_release(androidx.compose.ui.Modifier.Node r1) {
            r0 = this;
            r0.delegate = r1
            return
    }

    protected final void undelegate(androidx.compose.ui.node.DelegatableNode r6) {
            r5 = this;
            androidx.compose.ui.Modifier$Node r0 = r5.delegate
            r1 = 0
            r2 = r1
        L4:
            if (r0 == 0) goto L77
            if (r0 != r6) goto L6f
            boolean r6 = r0.isAttached()
            if (r6 == 0) goto L17
            androidx.compose.ui.node.NodeKindKt.autoInvalidateRemovedNode(r0)
            r0.runDetachLifecycle$ui_release()
            r0.markAsDetached$ui_release()
        L17:
            r0.setAsDelegateTo$ui_release(r0)
            r6 = 0
            r0.setAggregateChildKindSet$ui_release(r6)
            if (r2 != 0) goto L27
            androidx.compose.ui.Modifier$Node r6 = r0.getChild$ui_release()
            r5.delegate = r6
            goto L2e
        L27:
            androidx.compose.ui.Modifier$Node r6 = r0.getChild$ui_release()
            r2.setChild$ui_release(r6)
        L2e:
            r0.setChild$ui_release(r1)
            r0.setParent$ui_release(r1)
            int r6 = r5.getKindSet$ui_release()
            r0 = r5
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            int r0 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFromIncludingDelegates(r0)
            r2 = 1
            r5.updateNodeKindSet(r0, r2)
            boolean r2 = r5.isAttached()
            if (r2 == 0) goto L6e
            r2 = 2
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            r6 = r6 & r3
            if (r6 == 0) goto L6e
            int r6 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            r6 = r6 & r0
            if (r6 == 0) goto L59
            goto L6e
        L59:
            r6 = r5
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.LayoutNode r6 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r6)
            androidx.compose.ui.node.NodeChain r6 = r6.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r0 = r5.getNode()
            r0.updateCoordinator$ui_release(r1)
            r6.syncCoordinators()
        L6e:
            return
        L6f:
            androidx.compose.ui.Modifier$Node r2 = r0.getChild$ui_release()
            r4 = r2
            r2 = r0
            r0 = r4
            goto L4
        L77:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find delegate: "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
    }

    public final void undelegateUnprotected$ui_release(androidx.compose.ui.node.DelegatableNode r1) {
            r0 = this;
            r0.undelegate(r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void updateCoordinator$ui_release(androidx.compose.ui.node.NodeCoordinator r2) {
            r1 = this;
            super.updateCoordinator$ui_release(r2)
            androidx.compose.ui.Modifier$Node r0 = r1.getDelegate$ui_release()
        L7:
            if (r0 == 0) goto L11
            r0.updateCoordinator$ui_release(r2)
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L7
        L11:
            return
    }
}
