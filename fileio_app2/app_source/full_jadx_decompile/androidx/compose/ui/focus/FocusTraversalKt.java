package androidx.compose.ui.focus;
/* compiled from: FocusTraversal.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0007\u001a\u00020\b*\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000\u001a\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0002\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0001H\u0000\u001aF\u0010\u0013\u001a\u0004\u0018\u00010\u0005*\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0016H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"activeChild", "Landroidx/compose/ui/focus/FocusTargetNode;", "getActiveChild", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "isEligibleForFocusSearch", "", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "customFocusSearch", "Landroidx/compose/ui/focus/FocusRequester;", "focusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "customFocusSearch--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/focus/FocusRequester;", "findActiveFocusNode", "findNonDeactivatedParent", "focusRect", "Landroidx/compose/ui/geometry/Rect;", "focusSearch", "previouslyFocusedRect", "onFound", "Lkotlin/Function1;", "focusSearch-0X8WOeE", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusTraversalKt {

    /* compiled from: FocusTraversal.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$0 = r0
                androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.FocusStateImpl r3 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    /* renamed from: customFocusSearch--OM-vw8  reason: not valid java name */
    public static final androidx.compose.ui.focus.FocusRequester m3551customFocusSearchOMvw8(androidx.compose.ui.focus.FocusTargetNode r4, int r5, androidx.compose.ui.unit.LayoutDirection r6) {
            androidx.compose.ui.focus.FocusProperties r4 = r4.fetchFocusProperties$ui_release()
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r0)
            if (r0 == 0) goto L16
            androidx.compose.ui.focus.FocusRequester r4 = r4.getNext()
            goto Lf5
        L16:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r0)
            if (r0 == 0) goto L28
            androidx.compose.ui.focus.FocusRequester r4 = r4.getPrevious()
            goto Lf5
        L28:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r0)
            if (r0 == 0) goto L3a
            androidx.compose.ui.focus.FocusRequester r4 = r4.getUp()
            goto Lf5
        L3a:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r0)
            if (r0 == 0) goto L4c
            androidx.compose.ui.focus.FocusRequester r4 = r4.getDown()
            goto Lf5
        L4c:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r0)
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L89
            int[] r5 = androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r3) goto L72
            if (r5 != r2) goto L6c
            androidx.compose.ui.focus.FocusRequester r5 = r4.getEnd()
            goto L76
        L6c:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L72:
            androidx.compose.ui.focus.FocusRequester r5 = r4.getStart()
        L76:
            androidx.compose.ui.focus.FocusRequester$Companion r6 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r6 = r6.getDefault()
            if (r5 != r6) goto L7f
            r5 = r1
        L7f:
            if (r5 != 0) goto L87
            androidx.compose.ui.focus.FocusRequester r4 = r4.getLeft()
            goto Lf5
        L87:
            r4 = r5
            goto Lf5
        L89:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r0)
            if (r0 == 0) goto Lc0
            int[] r5 = androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r3) goto Lac
            if (r5 != r2) goto La6
            androidx.compose.ui.focus.FocusRequester r5 = r4.getStart()
            goto Lb0
        La6:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        Lac:
            androidx.compose.ui.focus.FocusRequester r5 = r4.getEnd()
        Lb0:
            androidx.compose.ui.focus.FocusRequester$Companion r6 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r6 = r6.getDefault()
            if (r5 != r6) goto Lb9
            r5 = r1
        Lb9:
            if (r5 != 0) goto L87
            androidx.compose.ui.focus.FocusRequester r4 = r4.getRight()
            goto Lf5
        Lc0:
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3518getEnterdhqQ8s()
            boolean r6 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r6)
            if (r6 == 0) goto Ldb
            kotlin.jvm.functions.Function1 r4 = r4.getEnter()
            androidx.compose.ui.focus.FocusDirection r5 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r5)
            java.lang.Object r4 = r4.invoke(r5)
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4
            goto Lf5
        Ldb:
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3519getExitdhqQ8s()
            boolean r6 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r6)
            if (r6 == 0) goto Lf6
            kotlin.jvm.functions.Function1 r4 = r4.getExit()
            androidx.compose.ui.focus.FocusDirection r5 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r5)
            java.lang.Object r4 = r4.invoke(r5)
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4
        Lf5:
            return r4
        Lf6:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "invalid FocusDirection"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final androidx.compose.ui.focus.FocusTargetNode findActiveFocusNode(androidx.compose.ui.focus.FocusTargetNode r10) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r10.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto Lde
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L20
            r1 = 3
            if (r0 == r1) goto Lde
            r10 = 4
            if (r0 != r10) goto L1a
            return r3
        L1a:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L20:
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r2 = r10.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Ld1
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r4 = 16
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r4]
            r6 = 0
            r2.<init>(r5, r6)
            androidx.compose.ui.Modifier$Node r5 = r10.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            if (r5 != 0) goto L4e
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r10)
            goto L51
        L4e:
            r2.add(r5)
        L51:
            boolean r10 = r2.isNotEmpty()
            if (r10 == 0) goto Ld0
            int r10 = r2.getSize()
            int r10 = r10 - r1
            java.lang.Object r10 = r2.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r5 = r10.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 != 0) goto L6d
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r10)
            goto L51
        L6d:
            if (r10 == 0) goto L51
            int r5 = r10.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Lcb
            r5 = r3
        L77:
            if (r10 == 0) goto L51
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L86
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            androidx.compose.ui.focus.FocusTargetNode r10 = findActiveFocusNode(r10)
            if (r10 == 0) goto Lc6
            return r10
        L86:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto Lc6
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto Lc6
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r6
        L99:
            if (r7 == 0) goto Lc3
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lbe
            int r8 = r8 + 1
            if (r8 != r1) goto La8
            r10 = r7
            goto Lbe
        La8:
            if (r5 != 0) goto Lb1
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r4]
            r5.<init>(r9, r6)
        Lb1:
            if (r10 == 0) goto Lb9
            if (r5 == 0) goto Lb8
            r5.add(r10)
        Lb8:
            r10 = r3
        Lb9:
            if (r5 == 0) goto Lbe
            r5.add(r7)
        Lbe:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L99
        Lc3:
            if (r8 != r1) goto Lc6
            goto L77
        Lc6:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L77
        Lcb:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L6d
        Ld0:
            return r3
        Ld1:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        Lde:
            return r10
    }

    private static final androidx.compose.ui.focus.FocusTargetNode findNonDeactivatedParent(androidx.compose.ui.focus.FocusTargetNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lb2
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
        L1e:
            r2 = 0
            if (r10 == 0) goto Lb1
            androidx.compose.ui.node.NodeChain r3 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L9c
        L30:
            if (r1 == 0) goto L9c
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L97
            r3 = r1
            r4 = r2
        L3b:
            if (r3 == 0) goto L97
            boolean r5 = r3 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r5 == 0) goto L4e
            androidx.compose.ui.focus.FocusTargetNode r3 = (androidx.compose.ui.focus.FocusTargetNode) r3
            androidx.compose.ui.focus.FocusProperties r5 = r3.fetchFocusProperties$ui_release()
            boolean r5 = r5.getCanFocus()
            if (r5 == 0) goto L92
            return r3
        L4e:
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto L92
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L92
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L62:
            r8 = 1
            if (r5 == 0) goto L8f
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L8a
            int r7 = r7 + 1
            if (r7 != r8) goto L72
            r3 = r5
            goto L8a
        L72:
            if (r4 != 0) goto L7d
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
        L7d:
            if (r3 == 0) goto L85
            if (r4 == 0) goto L84
            r4.add(r3)
        L84:
            r3 = r2
        L85:
            if (r4 == 0) goto L8a
            r4.add(r5)
        L8a:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L62
        L8f:
            if (r7 != r8) goto L92
            goto L3b
        L92:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L3b
        L97:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L30
        L9c:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto Lae
            androidx.compose.ui.node.NodeChain r1 = r10.getNodes$ui_release()
            if (r1 == 0) goto Lae
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto L1e
        Lae:
            r1 = r2
            goto L1e
        Lb1:
            return r2
        Lb2:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final androidx.compose.ui.geometry.Rect focusRect(androidx.compose.ui.focus.FocusTargetNode r2) {
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getCoordinator$ui_release()
            if (r2 == 0) goto L13
            androidx.compose.ui.layout.LayoutCoordinates r2 = (androidx.compose.ui.layout.LayoutCoordinates) r2
            androidx.compose.ui.layout.LayoutCoordinates r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(r2)
            r1 = 0
            androidx.compose.ui.geometry.Rect r2 = r0.localBoundingBoxOf(r2, r1)
            if (r2 != 0) goto L19
        L13:
            androidx.compose.ui.geometry.Rect$Companion r2 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r2 = r2.getZero()
        L19:
            return r2
    }

    /* renamed from: focusSearch-0X8WOeE  reason: not valid java name */
    public static final java.lang.Boolean m3552focusSearch0X8WOeE(androidx.compose.ui.focus.FocusTargetNode r3, int r4, androidx.compose.ui.unit.LayoutDirection r5, androidx.compose.ui.geometry.Rect r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r7) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            r1 = 1
            if (r0 == 0) goto Lf
            r0 = r1
            goto L19
        Lf:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L19:
            if (r0 == 0) goto L25
            boolean r3 = androidx.compose.ui.focus.OneDimensionalFocusSearchKt.m3555oneDimensionalFocusSearchOMvw8(r3, r4, r7)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto Lca
        L25:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L33
            r0 = r1
            goto L3d
        L33:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L3d:
            if (r0 == 0) goto L41
            r0 = r1
            goto L4b
        L41:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L4b:
            if (r0 == 0) goto L4f
            r0 = r1
            goto L59
        L4f:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L59:
            if (r0 == 0) goto L61
            java.lang.Boolean r3 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.m3564twoDimensionalFocusSearchsMXa3k8(r3, r4, r6, r7)
            goto Lca
        L61:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3518getEnterdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            r2 = 0
            if (r0 == 0) goto L9b
            int[] r4 = androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r1) goto L88
            r5 = 2
            if (r4 != r5) goto L82
            androidx.compose.ui.focus.FocusDirection$Companion r4 = androidx.compose.ui.focus.FocusDirection.Companion
            int r4 = r4.m3520getLeftdhqQ8s()
            goto L8e
        L82:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L88:
            androidx.compose.ui.focus.FocusDirection$Companion r4 = androidx.compose.ui.focus.FocusDirection.Companion
            int r4 = r4.m3523getRightdhqQ8s()
        L8e:
            androidx.compose.ui.focus.FocusTargetNode r3 = findActiveFocusNode(r3)
            if (r3 == 0) goto L99
            java.lang.Boolean r3 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.m3564twoDimensionalFocusSearchsMXa3k8(r3, r4, r6, r7)
            goto Lca
        L99:
            r3 = r2
            goto Lca
        L9b:
            androidx.compose.ui.focus.FocusDirection$Companion r5 = androidx.compose.ui.focus.FocusDirection.Companion
            int r5 = r5.m3519getExitdhqQ8s()
            boolean r5 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r5)
            if (r5 == 0) goto Lcb
            androidx.compose.ui.focus.FocusTargetNode r4 = findActiveFocusNode(r3)
            if (r4 == 0) goto Lb1
            androidx.compose.ui.focus.FocusTargetNode r2 = findNonDeactivatedParent(r4)
        Lb1:
            if (r2 == 0) goto Lc5
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto Lba
            goto Lc5
        Lba:
            java.lang.Object r3 = r7.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            goto Lc6
        Lc5:
            r3 = 0
        Lc6:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
        Lca:
            return r3
        Lcb:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Focus search invoked with invalid FocusDirection "
            r5.<init>(r6)
            java.lang.String r4 = androidx.compose.ui.focus.FocusDirection.m3513toStringimpl(r4)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static final androidx.compose.ui.focus.FocusTargetNode getActiveChild(androidx.compose.ui.focus.FocusTargetNode r10) {
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            boolean r0 = r0.isAttached()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r2 = r10.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Ld7
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r3 = 16
            androidx.compose.ui.Modifier$Node[] r4 = new androidx.compose.ui.Modifier.Node[r3]
            r5 = 0
            r2.<init>(r4, r5)
            androidx.compose.ui.Modifier$Node r4 = r10.getNode()
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            if (r4 != 0) goto L3a
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r10)
            goto L3d
        L3a:
            r2.add(r4)
        L3d:
            boolean r10 = r2.isNotEmpty()
            if (r10 == 0) goto Ld6
            int r10 = r2.getSize()
            r4 = 1
            int r10 = r10 - r4
            java.lang.Object r10 = r2.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r6 = r10.getAggregateChildKindSet$ui_release()
            r6 = r6 & r0
            if (r6 != 0) goto L5a
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r2, r10)
            goto L3d
        L5a:
            if (r10 == 0) goto L3d
            int r6 = r10.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto Ld1
            r6 = r1
        L64:
            if (r10 == 0) goto L3d
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L8c
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            androidx.compose.ui.Modifier$Node r7 = r10.getNode()
            boolean r7 = r7.isAttached()
            if (r7 == 0) goto Lcc
            androidx.compose.ui.focus.FocusStateImpl r7 = r10.getFocusState()
            int[] r8 = androidx.compose.ui.focus.FocusTraversalKt.WhenMappings.$EnumSwitchMapping$1
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r4) goto L8b
            r8 = 2
            if (r7 == r8) goto L8b
            r8 = 3
            if (r7 == r8) goto L8b
            goto Lcc
        L8b:
            return r10
        L8c:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto Lcc
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto Lcc
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r5
        L9f:
            if (r7 == 0) goto Lc9
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lc4
            int r8 = r8 + 1
            if (r8 != r4) goto Lae
            r10 = r7
            goto Lc4
        Lae:
            if (r6 != 0) goto Lb7
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r3]
            r6.<init>(r9, r5)
        Lb7:
            if (r10 == 0) goto Lbf
            if (r6 == 0) goto Lbe
            r6.add(r10)
        Lbe:
            r10 = r1
        Lbf:
            if (r6 == 0) goto Lc4
            r6.add(r7)
        Lc4:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L9f
        Lc9:
            if (r8 != r4) goto Lcc
            goto L64
        Lcc:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L64
        Ld1:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L5a
        Ld6:
            return r1
        Ld7:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public static final boolean isEligibleForFocusSearch(androidx.compose.ui.focus.FocusTargetNode r2) {
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getCoordinator$ui_release()
            if (r0 == 0) goto L26
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            if (r0 == 0) goto L26
            boolean r0 = r0.isPlaced()
            r1 = 1
            if (r0 != r1) goto L26
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getCoordinator$ui_release()
            if (r2 == 0) goto L26
            androidx.compose.ui.node.LayoutNode r2 = r2.getLayoutNode()
            if (r2 == 0) goto L26
            boolean r2 = r2.isAttached()
            if (r2 != r1) goto L26
            goto L27
        L26:
            r1 = 0
        L27:
            return r1
    }
}
