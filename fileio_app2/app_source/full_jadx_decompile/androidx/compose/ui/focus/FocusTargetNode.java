package androidx.compose.ui.focus;
/* compiled from: FocusTargetNode.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00015B\u0005¢\u0006\u0002\u0010\u0006J\r\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b\"J/\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0'H\u0080\bø\u0001\u0000¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0'H\u0080\bø\u0001\u0000¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020.H\u0000¢\u0006\u0002\b/J\b\u00100\u001a\u00020!H\u0002J\r\u00101\u001a\u00020!H\u0000¢\u0006\u0002\b2J\b\u00103\u001a\u00020!H\u0016J\b\u00104\u001a\u00020!H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusTargetModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "()V", "beyondBoundsLayoutParent", "Landroidx/compose/ui/layout/BeyondBoundsLayout;", "getBeyondBoundsLayoutParent", "()Landroidx/compose/ui/layout/BeyondBoundsLayout;", "committedFocusState", "Landroidx/compose/ui/focus/FocusStateImpl;", "value", "focusState", "getFocusState$annotations", "getFocusState", "()Landroidx/compose/ui/focus/FocusStateImpl;", "setFocusState", "(Landroidx/compose/ui/focus/FocusStateImpl;)V", "isProcessingCustomEnter", "", "isProcessingCustomExit", "previouslyFocusedChildHash", "", "getPreviouslyFocusedChildHash", "()I", "setPreviouslyFocusedChildHash", "(I)V", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "commitFocusState", "", "commitFocusState$ui_release", "fetchCustomEnter", "focusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusRequester;", "fetchCustomEnter-aToIllA$ui_release", "(ILkotlin/jvm/functions/Function1;)V", "fetchCustomExit", "fetchCustomExit-aToIllA$ui_release", "fetchFocusProperties", "Landroidx/compose/ui/focus/FocusProperties;", "fetchFocusProperties$ui_release", "initializeFocusState", "invalidateFocus", "invalidateFocus$ui_release", "onDetach", "onObservedReadsChanged", "FocusTargetElement", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusTargetNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.focus.FocusTargetModifierNode, androidx.compose.ui.node.ObserverModifierNode, androidx.compose.ui.modifier.ModifierLocalModifierNode {
    public static final int $stable = 8;
    private androidx.compose.ui.focus.FocusStateImpl committedFocusState;
    private boolean isProcessingCustomEnter;
    private boolean isProcessingCustomExit;
    private int previouslyFocusedChildHash;
    private final boolean shouldAutoInvalidate;

    /* compiled from: FocusTargetNode.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\f\u0010\u000e\u001a\u00020\f*\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusTargetNode;", "()V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FocusTargetElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.focus.FocusTargetNode> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.focus.FocusTargetNode.FocusTargetElement INSTANCE = null;

        static {
                androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement r0 = new androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                r0.<init>()
                androidx.compose.ui.focus.FocusTargetNode.FocusTargetElement.INSTANCE = r0
                return
        }

        private FocusTargetElement() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public /* bridge */ /* synthetic */ androidx.compose.ui.focus.FocusTargetNode create() {
                r1 = this;
                androidx.compose.ui.focus.FocusTargetNode r0 = r1.create2()
                androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        /* renamed from: create  reason: avoid collision after fix types in other method */
        public androidx.compose.ui.focus.FocusTargetNode create2() {
                r1 = this;
                androidx.compose.ui.focus.FocusTargetNode r0 = new androidx.compose.ui.focus.FocusTargetNode
                r0.<init>()
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r1 != r0) goto L4
                r1 = 1
                goto L5
            L4:
                r1 = 0
            L5:
                return r1
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public int hashCode() {
                r1 = this;
                java.lang.String r0 = "focusTarget"
                int r0 = r0.hashCode()
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
                r1 = this;
                java.lang.String r0 = "focusTarget"
                r2.setName(r0)
                return
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public /* bridge */ /* synthetic */ void update(androidx.compose.ui.focus.FocusTargetNode r1) {
                r0 = this;
                androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
                r0.update2(r1)
                return
        }

        /* renamed from: update  reason: avoid collision after fix types in other method */
        public void update2(androidx.compose.ui.focus.FocusTargetNode r1) {
                r0 = this;
                return
        }
    }

    /* compiled from: FocusTargetNode.kt */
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
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.focus.FocusTargetNode.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public FocusTargetNode() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ boolean access$isProcessingCustomEnter$p(androidx.compose.ui.focus.FocusTargetNode r0) {
            boolean r0 = r0.isProcessingCustomEnter
            return r0
    }

    public static final /* synthetic */ boolean access$isProcessingCustomExit$p(androidx.compose.ui.focus.FocusTargetNode r0) {
            boolean r0 = r0.isProcessingCustomExit
            return r0
    }

    public static final /* synthetic */ void access$setProcessingCustomEnter$p(androidx.compose.ui.focus.FocusTargetNode r0, boolean r1) {
            r0.isProcessingCustomEnter = r1
            return
    }

    public static final /* synthetic */ void access$setProcessingCustomExit$p(androidx.compose.ui.focus.FocusTargetNode r0, boolean r1) {
            r0.isProcessingCustomExit = r1
            return
    }

    public static /* synthetic */ void getFocusState$annotations() {
            return
    }

    private final void initializeFocusState() {
            r2 = this;
            boolean r0 = initializeFocusState$isInitialized(r2)
            if (r0 != 0) goto L35
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r2)
            boolean r1 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L13
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L30
        L13:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L30
            boolean r1 = initializeFocusState$isInActiveSubTree(r2)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L25
            boolean r1 = initializeFocusState$hasActiveChild(r2)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L25
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.Throwable -> L30
            goto L27
        L25:
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.Throwable -> L30
        L27:
            r2.setFocusState(r1)     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L30
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            return
        L30:
            r1 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r1
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Re-initializing focus target node."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final boolean initializeFocusState$hasActiveChild(androidx.compose.ui.focus.FocusTargetNode r12) {
            androidx.compose.ui.node.DelegatableNode r12 = (androidx.compose.ui.node.DelegatableNode) r12
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r12.getNode()
            boolean r1 = r1.isAttached()
            if (r1 != 0) goto L18
            java.lang.String r1 = "visitSubtreeIf called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        L18:
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r1.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r12.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L34
            androidx.compose.ui.Modifier$Node r12 = r12.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r12)
            goto L37
        L34:
            r1.add(r3)
        L37:
            boolean r12 = r1.isNotEmpty()
            if (r12 == 0) goto Ldd
            int r12 = r1.getSize()
            r3 = 1
            int r12 = r12 - r3
            java.lang.Object r12 = r1.removeAt(r12)
            androidx.compose.ui.Modifier$Node r12 = (androidx.compose.ui.Modifier.Node) r12
            int r5 = r12.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Ld8
            r5 = r12
        L51:
            if (r5 == 0) goto Ld8
            int r6 = r5.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto Ld2
            r6 = 0
            r7 = r5
            r8 = r6
        L5d:
            if (r7 == 0) goto Ld2
            boolean r9 = r7 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r9 == 0) goto L8d
            androidx.compose.ui.focus.FocusTargetNode r7 = (androidx.compose.ui.focus.FocusTargetNode) r7
            boolean r9 = initializeFocusState$isInitialized(r7)
            if (r9 != 0) goto L6d
            goto Lcd
        L6d:
            androidx.compose.ui.focus.FocusStateImpl r12 = r7.getFocusState()
            int[] r0 = androidx.compose.ui.focus.FocusTargetNode.WhenMappings.$EnumSwitchMapping$0
            int r12 = r12.ordinal()
            r12 = r0[r12]
            if (r12 == r3) goto L8b
            r0 = 2
            if (r12 == r0) goto L8b
            r0 = 3
            if (r12 == r0) goto L8b
            r0 = 4
            if (r12 != r0) goto L85
            goto L8c
        L85:
            kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
            r12.<init>()
            throw r12
        L8b:
            r4 = r3
        L8c:
            return r4
        L8d:
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lcd
            boolean r9 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto Lcd
            r9 = r7
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = r4
        La0:
            if (r9 == 0) goto Lca
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto Lc5
            int r10 = r10 + 1
            if (r10 != r3) goto Laf
            r7 = r9
            goto Lc5
        Laf:
            if (r8 != 0) goto Lb8
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r2]
            r8.<init>(r11, r4)
        Lb8:
            if (r7 == 0) goto Lc0
            if (r8 == 0) goto Lbf
            r8.add(r7)
        Lbf:
            r7 = r6
        Lc0:
            if (r8 == 0) goto Lc5
            r8.add(r9)
        Lc5:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto La0
        Lca:
            if (r10 != r3) goto Lcd
            goto L5d
        Lcd:
            androidx.compose.ui.Modifier$Node r7 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r8)
            goto L5d
        Ld2:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L51
        Ld8:
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r12)
            goto L37
        Ldd:
            return r4
    }

    private static final boolean initializeFocusState$isInActiveSubTree(androidx.compose.ui.focus.FocusTargetNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lce
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
        L1e:
            r2 = 0
            if (r10 == 0) goto Lcd
            androidx.compose.ui.node.NodeChain r3 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            r4 = 0
            if (r3 == 0) goto Lb8
        L31:
            if (r1 == 0) goto Lb8
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto Lb2
            r3 = r1
            r5 = r4
        L3c:
            if (r3 == 0) goto Lb2
            boolean r6 = r3 instanceof androidx.compose.ui.focus.FocusTargetNode
            r7 = 1
            if (r6 == 0) goto L6b
            androidx.compose.ui.focus.FocusTargetNode r3 = (androidx.compose.ui.focus.FocusTargetNode) r3
            boolean r6 = initializeFocusState$isInitialized(r3)
            if (r6 == 0) goto Lad
            androidx.compose.ui.focus.FocusStateImpl r10 = r3.getFocusState()
            int[] r0 = androidx.compose.ui.focus.FocusTargetNode.WhenMappings.$EnumSwitchMapping$0
            int r10 = r10.ordinal()
            r10 = r0[r10]
            if (r10 == r7) goto L6a
            r0 = 2
            if (r10 == r0) goto L6a
            r0 = 3
            if (r10 == r0) goto L69
            r0 = 4
            if (r10 != r0) goto L63
            goto L6a
        L63:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L69:
            r2 = r7
        L6a:
            return r2
        L6b:
            int r6 = r3.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto Lad
            boolean r6 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto Lad
            r6 = r3
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r8 = r2
        L7e:
            if (r6 == 0) goto Laa
            int r9 = r6.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto La5
            int r8 = r8 + 1
            if (r8 != r7) goto L8d
            r3 = r6
            goto La5
        L8d:
            if (r5 != 0) goto L98
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r2)
        L98:
            if (r3 == 0) goto La0
            if (r5 == 0) goto L9f
            r5.add(r3)
        L9f:
            r3 = r4
        La0:
            if (r5 == 0) goto La5
            r5.add(r6)
        La5:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L7e
        Laa:
            if (r8 != r7) goto Lad
            goto L3c
        Lad:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L3c
        Lb2:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L31
        Lb8:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto Lca
            androidx.compose.ui.node.NodeChain r1 = r10.getNodes$ui_release()
            if (r1 == 0) goto Lca
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto L1e
        Lca:
            r1 = r4
            goto L1e
        Lcd:
            return r2
        Lce:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    private static final boolean initializeFocusState$isInitialized(androidx.compose.ui.focus.FocusTargetNode r0) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.committedFocusState
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final void commitFocusState$ui_release() {
            r1 = this;
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r1)
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.getUncommittedFocusState(r1)
            if (r0 == 0) goto Ld
            r1.committedFocusState = r0
            return
        Ld:
            java.lang.String r0 = "committing a node that was not updated in the current transaction"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    /* renamed from: fetchCustomEnter-aToIllA$ui_release  reason: not valid java name */
    public final void m3544fetchCustomEnteraToIllA$ui_release(int r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusRequester, kotlin.Unit> r5) {
            r3 = this;
            boolean r0 = access$isProcessingCustomEnter$p(r3)
            if (r0 != 0) goto L3d
            r0 = 1
            access$setProcessingCustomEnter$p(r3, r0)
            r1 = 0
            androidx.compose.ui.focus.FocusProperties r2 = r3.fetchFocusProperties$ui_release()     // Catch: java.lang.Throwable -> L32
            kotlin.jvm.functions.Function1 r2 = r2.getEnter()     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusDirection r4 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r4)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r2.invoke(r4)     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusRequester$Companion r2 = androidx.compose.ui.focus.FocusRequester.Companion     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusRequester r2 = r2.getDefault()     // Catch: java.lang.Throwable -> L32
            if (r4 == r2) goto L28
            r5.invoke(r4)     // Catch: java.lang.Throwable -> L32
        L28:
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            access$setProcessingCustomEnter$p(r3, r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            goto L3d
        L32:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            access$setProcessingCustomEnter$p(r3, r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r4
        L3d:
            return
    }

    /* renamed from: fetchCustomExit-aToIllA$ui_release  reason: not valid java name */
    public final void m3545fetchCustomExitaToIllA$ui_release(int r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusRequester, kotlin.Unit> r5) {
            r3 = this;
            boolean r0 = access$isProcessingCustomExit$p(r3)
            if (r0 != 0) goto L3d
            r0 = 1
            access$setProcessingCustomExit$p(r3, r0)
            r1 = 0
            androidx.compose.ui.focus.FocusProperties r2 = r3.fetchFocusProperties$ui_release()     // Catch: java.lang.Throwable -> L32
            kotlin.jvm.functions.Function1 r2 = r2.getExit()     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusDirection r4 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r4)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r2.invoke(r4)     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusRequester$Companion r2 = androidx.compose.ui.focus.FocusRequester.Companion     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.focus.FocusRequester r2 = r2.getDefault()     // Catch: java.lang.Throwable -> L32
            if (r4 == r2) goto L28
            r5.invoke(r4)     // Catch: java.lang.Throwable -> L32
        L28:
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            access$setProcessingCustomExit$p(r3, r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            goto L3d
        L32:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            access$setProcessingCustomExit$p(r3, r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r4
        L3d:
            return
    }

    public final androidx.compose.ui.focus.FocusProperties fetchFocusProperties$ui_release() {
            r15 = this;
            androidx.compose.ui.focus.FocusPropertiesImpl r0 = new androidx.compose.ui.focus.FocusPropertiesImpl
            r0.<init>()
            r1 = r15
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r2 = 2048(0x800, float:2.87E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            r3 = 1024(0x400, float:1.435E-42)
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            androidx.compose.ui.Modifier$Node r4 = r1.getNode()
            r5 = r2 | r3
            androidx.compose.ui.Modifier$Node r6 = r1.getNode()
            boolean r6 = r6.isAttached()
            if (r6 == 0) goto Ld0
            androidx.compose.ui.Modifier$Node r6 = r1.getNode()
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r1)
        L2c:
            if (r1 == 0) goto Lcd
            androidx.compose.ui.node.NodeChain r7 = r1.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r7 = r7.getHead$ui_release()
            int r7 = r7.getAggregateChildKindSet$ui_release()
            r7 = r7 & r5
            r8 = 0
            if (r7 == 0) goto Lb8
        L3e:
            if (r6 == 0) goto Lb8
            int r7 = r6.getKindSet$ui_release()
            r7 = r7 & r5
            if (r7 == 0) goto Lb3
            if (r6 == r4) goto L52
            int r7 = r6.getKindSet$ui_release()
            r7 = r7 & r3
            if (r7 == 0) goto L52
            goto Lcd
        L52:
            int r7 = r6.getKindSet$ui_release()
            r7 = r7 & r2
            if (r7 == 0) goto Lb3
            r7 = r6
            r9 = r8
        L5b:
            if (r7 == 0) goto Lb3
            boolean r10 = r7 instanceof androidx.compose.ui.focus.FocusPropertiesModifierNode
            if (r10 == 0) goto L6a
            androidx.compose.ui.focus.FocusPropertiesModifierNode r7 = (androidx.compose.ui.focus.FocusPropertiesModifierNode) r7
            r10 = r0
            androidx.compose.ui.focus.FocusProperties r10 = (androidx.compose.ui.focus.FocusProperties) r10
            r7.applyFocusProperties(r10)
            goto Lae
        L6a:
            int r10 = r7.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto Lae
            boolean r10 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r10 == 0) goto Lae
            r10 = r7
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()
            r11 = 0
            r12 = r11
        L7e:
            r13 = 1
            if (r10 == 0) goto Lab
            int r14 = r10.getKindSet$ui_release()
            r14 = r14 & r2
            if (r14 == 0) goto La6
            int r12 = r12 + 1
            if (r12 != r13) goto L8e
            r7 = r10
            goto La6
        L8e:
            if (r9 != 0) goto L99
            androidx.compose.runtime.collection.MutableVector r9 = new androidx.compose.runtime.collection.MutableVector
            r13 = 16
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r13]
            r9.<init>(r13, r11)
        L99:
            if (r7 == 0) goto La1
            if (r9 == 0) goto La0
            r9.add(r7)
        La0:
            r7 = r8
        La1:
            if (r9 == 0) goto La6
            r9.add(r10)
        La6:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L7e
        Lab:
            if (r12 != r13) goto Lae
            goto L5b
        Lae:
            androidx.compose.ui.Modifier$Node r7 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r9)
            goto L5b
        Lb3:
            androidx.compose.ui.Modifier$Node r6 = r6.getParent$ui_release()
            goto L3e
        Lb8:
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            if (r1 == 0) goto Lca
            androidx.compose.ui.node.NodeChain r6 = r1.getNodes$ui_release()
            if (r6 == 0) goto Lca
            androidx.compose.ui.Modifier$Node r6 = r6.getTail$ui_release()
            goto L2c
        Lca:
            r6 = r8
            goto L2c
        Lcd:
            androidx.compose.ui.focus.FocusProperties r0 = (androidx.compose.ui.focus.FocusProperties) r0
            return r0
        Ld0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "visitAncestors called on an unattached node"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.ui.layout.BeyondBoundsLayout getBeyondBoundsLayoutParent() {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.ui.layout.BeyondBoundsLayoutKt.getModifierLocalBeyondBoundsLayout()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            java.lang.Object r0 = r1.getCurrent(r0)
            androidx.compose.ui.layout.BeyondBoundsLayout r0 = (androidx.compose.ui.layout.BeyondBoundsLayout) r0
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusTargetModifierNode
    public /* bridge */ /* synthetic */ androidx.compose.ui.focus.FocusState getFocusState() {
            r1 = this;
            androidx.compose.ui.focus.FocusStateImpl r0 = r1.getFocusState()
            androidx.compose.ui.focus.FocusState r0 = (androidx.compose.ui.focus.FocusState) r0
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusTargetModifierNode
    public androidx.compose.ui.focus.FocusStateImpl getFocusState() {
            r1 = this;
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.access$getFocusTransactionManager(r1)
            if (r0 == 0) goto Lc
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.getUncommittedFocusState(r1)
            if (r0 != 0) goto L12
        Lc:
            androidx.compose.ui.focus.FocusStateImpl r0 = r1.committedFocusState
            if (r0 != 0) goto L12
            androidx.compose.ui.focus.FocusStateImpl r0 = androidx.compose.ui.focus.FocusStateImpl.Inactive
        L12:
            return r0
    }

    public final int getPreviouslyFocusedChildHash() {
            r1 = this;
            int r0 = r1.previouslyFocusedChildHash
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    public final void invalidateFocus$ui_release() {
            r4 = this;
            androidx.compose.ui.focus.FocusStateImpl r0 = r4.committedFocusState
            if (r0 != 0) goto L7
            r4.initializeFocusState()
        L7:
            androidx.compose.ui.focus.FocusStateImpl r0 = r4.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTargetNode.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L1a
            r2 = 2
            if (r0 == r2) goto L1a
            goto L4f
        L1a:
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r2 = r4
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1 r3 = new androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
            r3.<init>(r0, r4)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r2, r3)
            T r2 = r0.element
            if (r2 != 0) goto L37
            java.lang.String r0 = "focusProperties"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            goto L3b
        L37:
            T r0 = r0.element
            androidx.compose.ui.focus.FocusProperties r0 = (androidx.compose.ui.focus.FocusProperties) r0
        L3b:
            boolean r0 = r0.getCanFocus()
            if (r0 != 0) goto L4f
            r0 = r4
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.focus.FocusOwner r0 = r0.getFocusOwner()
            r0.clearFocus(r1)
        L4f:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r4 = this;
            androidx.compose.ui.focus.FocusStateImpl r0 = r4.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTargetNode.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L36
            r2 = 2
            if (r0 == r2) goto L36
            r1 = 3
            if (r0 == r1) goto L16
            goto L4e
        L16:
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r4)
            boolean r1 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L23
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L31
        L23:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L31
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.Throwable -> L31
            r4.setFocusState(r1)     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            goto L4e
        L31:
            r1 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r1
        L36:
            r0 = r4
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.focus.FocusOwner r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.FocusDirection$Companion r2 = androidx.compose.ui.focus.FocusDirection.Companion
            int r2 = r2.m3519getExitdhqQ8s()
            r3 = 0
            r0.mo3528clearFocusI7lrPNg(r1, r1, r3, r2)
            androidx.compose.ui.focus.FocusTargetNodeKt.invalidateFocusTarget(r4)
        L4e:
            r0 = 0
            r4.committedFocusState = r0
            return
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r2 = this;
            androidx.compose.ui.focus.FocusStateImpl r0 = r2.getFocusState()
            r2.invalidateFocus$ui_release()
            androidx.compose.ui.focus.FocusStateImpl r1 = r2.getFocusState()
            if (r0 == r1) goto L10
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r2)
        L10:
            return
    }

    public void setFocusState(androidx.compose.ui.focus.FocusStateImpl r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r1)
            r0.setUncommittedFocusState(r1, r2)
            return
    }

    public final void setPreviouslyFocusedChildHash(int r1) {
            r0 = this;
            r0.previouslyFocusedChildHash = r1
            return
    }
}
