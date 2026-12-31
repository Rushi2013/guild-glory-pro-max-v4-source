package androidx.compose.ui.focus;
/* compiled from: OneDimensionalFocusSearch.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a \u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0002\u001aE\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u000e2\u0006\u0010\u000f\u001a\u0002H\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\f0\nH\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010\u0011\u001aE\u0010\u0012\u001a\u00020\f\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u000e2\u0006\u0010\u000f\u001a\u0002H\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\f0\nH\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010\u0011\u001a \u0010\u0013\u001a\u00020\u0007*\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0002\u001a:\u0010\u0014\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\u0007*\u00020\bH\u0002\u001a2\u0010\u001b\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a \u0010\u001e\u001a\u00020\u0007*\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0002\u001a \u0010\u001f\u001a\u00020\u0007*\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0002\u001a:\u0010 \u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\nH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0019\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"InvalidFocusDirection", "", "getInvalidFocusDirection$annotations", "()V", "NoActiveChild", "getNoActiveChild$annotations", "backwardFocusSearch", "", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", "Lkotlin/Function1;", "forEachItemAfter", "", "T", "Landroidx/compose/runtime/collection/MutableVector;", "item", "action", "(Landroidx/compose/runtime/collection/MutableVector;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "forEachItemBefore", "forwardFocusSearch", "generateAndSearchChildren", "focusedItem", "direction", "Landroidx/compose/ui/focus/FocusDirection;", "generateAndSearchChildren-4C6V_qg", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "isRoot", "oneDimensionalFocusSearch", "oneDimensionalFocusSearch--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "pickChildForBackwardSearch", "pickChildForForwardSearch", "searchChildren", "searchChildren-4C6V_qg", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OneDimensionalFocusSearchKt {
    private static final java.lang.String InvalidFocusDirection = "This function should only be used for 1-D focus search";
    private static final java.lang.String NoActiveChild = "ActiveParent must have a focusedChild";

    /* compiled from: OneDimensionalFocusSearch.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.NoSuchFieldError -> L19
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
                androidx.compose.ui.focus.OneDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: access$searchChildren-4C6V_qg  reason: not valid java name */
    public static final /* synthetic */ boolean m3553access$searchChildren4C6V_qg(androidx.compose.ui.focus.FocusTargetNode r0, androidx.compose.ui.focus.FocusTargetNode r1, int r2, kotlin.jvm.functions.Function1 r3) {
            boolean r0 = m3556searchChildren4C6V_qg(r0, r1, r2, r3)
            return r0
    }

    private static final boolean backwardFocusSearch(androidx.compose.ui.focus.FocusTargetNode r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r10) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r9.getFocusState()
            int[] r1 = androidx.compose.ui.focus.OneDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r0 == r5) goto L44
            if (r0 == r3) goto L3f
            if (r0 == r2) goto L3f
            if (r0 != r1) goto L39
            boolean r0 = pickChildForBackwardSearch(r9, r10)
            if (r0 != 0) goto L37
            androidx.compose.ui.focus.FocusProperties r0 = r9.fetchFocusProperties$ui_release()
            boolean r0 = r0.getCanFocus()
            if (r0 == 0) goto L34
            java.lang.Object r9 = r10.invoke(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            goto L35
        L34:
            r9 = r4
        L35:
            if (r9 == 0) goto La4
        L37:
            r4 = r5
            goto La4
        L39:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L3f:
            boolean r4 = pickChildForBackwardSearch(r9, r10)
            goto La4
        L44:
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.getActiveChild(r9)
            java.lang.String r6 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto La5
            androidx.compose.ui.focus.FocusStateImpl r7 = r0.getFocusState()
            int[] r8 = androidx.compose.ui.focus.OneDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r5) goto L7b
            if (r7 == r3) goto L70
            if (r7 == r2) goto L70
            if (r7 == r1) goto L66
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L66:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = r6.toString()
            r9.<init>(r10)
            throw r9
        L70:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3522getPreviousdhqQ8s()
            boolean r4 = m3554generateAndSearchChildren4C6V_qg(r9, r0, r1, r10)
            goto La4
        L7b:
            boolean r1 = backwardFocusSearch(r0, r10)
            if (r1 != 0) goto L37
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3522getPreviousdhqQ8s()
            boolean r9 = m3554generateAndSearchChildren4C6V_qg(r9, r0, r1, r10)
            if (r9 != 0) goto L37
            androidx.compose.ui.focus.FocusProperties r9 = r0.fetchFocusProperties$ui_release()
            boolean r9 = r9.getCanFocus()
            if (r9 == 0) goto La4
            java.lang.Object r9 = r10.invoke(r0)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La4
            goto L37
        La4:
            return r4
        La5:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = r6.toString()
            r9.<init>(r10)
            throw r9
    }

    private static final <T> void forEachItemAfter(androidx.compose.runtime.collection.MutableVector<T> r5, T r6, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r7) {
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            int r1 = r5.getSize()
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r0.<init>(r3, r1)
            int r1 = r0.getFirst()
            int r0 = r0.getLast()
            if (r1 > r0) goto L33
        L16:
            if (r3 == 0) goto L21
            java.lang.Object[] r4 = r5.getContent()
            r4 = r4[r1]
            r7.invoke(r4)
        L21:
            java.lang.Object[] r4 = r5.getContent()
            r4 = r4[r1]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 == 0) goto L2e
            r3 = r2
        L2e:
            if (r1 == r0) goto L33
            int r1 = r1 + 1
            goto L16
        L33:
            return
    }

    private static final <T> void forEachItemBefore(androidx.compose.runtime.collection.MutableVector<T> r5, T r6, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r7) {
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            int r1 = r5.getSize()
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r0.<init>(r3, r1)
            int r1 = r0.getFirst()
            int r0 = r0.getLast()
            if (r1 > r0) goto L33
        L16:
            if (r3 == 0) goto L21
            java.lang.Object[] r4 = r5.getContent()
            r4 = r4[r0]
            r7.invoke(r4)
        L21:
            java.lang.Object[] r4 = r5.getContent()
            r4 = r4[r0]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 == 0) goto L2e
            r3 = r2
        L2e:
            if (r0 == r1) goto L33
            int r0 = r0 + (-1)
            goto L16
        L33:
            return
    }

    private static final boolean forwardFocusSearch(androidx.compose.ui.focus.FocusTargetNode r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r4) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r3.getFocusState()
            int[] r1 = androidx.compose.ui.focus.OneDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L3d
            r1 = 2
            if (r0 == r1) goto L38
            r1 = 3
            if (r0 == r1) goto L38
            r1 = 4
            if (r0 != r1) goto L32
            androidx.compose.ui.focus.FocusProperties r0 = r3.fetchFocusProperties$ui_release()
            boolean r0 = r0.getCanFocus()
            if (r0 == 0) goto L2d
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r1 = r3.booleanValue()
            goto L57
        L2d:
            boolean r1 = pickChildForForwardSearch(r3, r4)
            goto L57
        L32:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L38:
            boolean r1 = pickChildForForwardSearch(r3, r4)
            goto L57
        L3d:
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.getActiveChild(r3)
            if (r0 == 0) goto L58
            boolean r2 = forwardFocusSearch(r0, r4)
            if (r2 != 0) goto L57
            androidx.compose.ui.focus.FocusDirection$Companion r2 = androidx.compose.ui.focus.FocusDirection.Companion
            int r2 = r2.m3521getNextdhqQ8s()
            boolean r3 = m3554generateAndSearchChildren4C6V_qg(r3, r0, r2, r4)
            if (r3 == 0) goto L56
            goto L57
        L56:
            r1 = 0
        L57:
            return r1
        L58:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "ActiveParent must have a focusedChild"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    /* renamed from: generateAndSearchChildren-4C6V_qg  reason: not valid java name */
    private static final boolean m3554generateAndSearchChildren4C6V_qg(androidx.compose.ui.focus.FocusTargetNode r1, androidx.compose.ui.focus.FocusTargetNode r2, int r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r4) {
            boolean r0 = m3556searchChildren4C6V_qg(r1, r2, r3, r4)
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1 r0 = new androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r1 = androidx.compose.ui.focus.BeyondBoundsLayoutKt.m3507searchBeyondBoundsOMvw8(r1, r3, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L1c
            boolean r1 = r1.booleanValue()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            return r1
    }

    private static /* synthetic */ void getInvalidFocusDirection$annotations() {
            return
    }

    private static /* synthetic */ void getNoActiveChild$annotations() {
            return
    }

    private static final boolean isRoot(androidx.compose.ui.focus.FocusTargetNode r10) {
            androidx.compose.ui.node.DelegatableNode r10 = (androidx.compose.ui.node.DelegatableNode) r10
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Lab
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
        L1e:
            r2 = 0
            r3 = 1
            r4 = 0
            if (r10 == 0) goto La7
            androidx.compose.ui.node.NodeChain r5 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r5 = r5.getHead$ui_release()
            int r5 = r5.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto L92
        L32:
            if (r1 == 0) goto L92
            int r5 = r1.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto L8d
            r5 = r1
            r6 = r4
        L3d:
            if (r5 == 0) goto L8d
            boolean r7 = r5 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L46
            r4 = r5
            goto La7
        L46:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto L88
            boolean r7 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L88
            r7 = r5
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r2
        L59:
            if (r7 == 0) goto L85
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L80
            int r8 = r8 + 1
            if (r8 != r3) goto L68
            r5 = r7
            goto L80
        L68:
            if (r6 != 0) goto L73
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r6.<init>(r9, r2)
        L73:
            if (r5 == 0) goto L7b
            if (r6 == 0) goto L7a
            r6.add(r5)
        L7a:
            r5 = r4
        L7b:
            if (r6 == 0) goto L80
            r6.add(r7)
        L80:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L59
        L85:
            if (r8 != r3) goto L88
            goto L3d
        L88:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L3d
        L8d:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L32
        L92:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto La4
            androidx.compose.ui.node.NodeChain r1 = r10.getNodes$ui_release()
            if (r1 == 0) goto La4
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto L1e
        La4:
            r1 = r4
            goto L1e
        La7:
            if (r4 != 0) goto Laa
            r2 = r3
        Laa:
            return r2
        Lab:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    /* renamed from: oneDimensionalFocusSearch--OM-vw8  reason: not valid java name */
    public static final boolean m3555oneDimensionalFocusSearchOMvw8(androidx.compose.ui.focus.FocusTargetNode r1, int r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r3) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L11
            boolean r1 = forwardFocusSearch(r1, r3)
            goto L21
        L11:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            boolean r2 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r2 == 0) goto L22
            boolean r1 = backwardFocusSearch(r1, r3)
        L21:
            return r1
        L22:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This function should only be used for 1-D focus search"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private static final boolean pickChildForBackwardSearch(androidx.compose.ui.focus.FocusTargetNode r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r12) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r2 = new androidx.compose.ui.focus.FocusTargetNode[r1]
            r3 = 0
            r0.<init>(r2, r3)
            androidx.compose.ui.node.DelegatableNode r11 = (androidx.compose.ui.node.DelegatableNode) r11
            r2 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r4 = r11.getNode()
            boolean r4 = r4.isAttached()
            if (r4 == 0) goto Lde
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r1]
            r4.<init>(r5, r3)
            androidx.compose.ui.Modifier$Node r5 = r11.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            if (r5 != 0) goto L35
            androidx.compose.ui.Modifier$Node r11 = r11.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r4, r11)
            goto L38
        L35:
            r4.add(r5)
        L38:
            boolean r11 = r4.isNotEmpty()
            r5 = 1
            if (r11 == 0) goto Lb6
            int r11 = r4.getSize()
            int r11 = r11 - r5
            java.lang.Object r11 = r4.removeAt(r11)
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            int r6 = r11.getAggregateChildKindSet$ui_release()
            r6 = r6 & r2
            if (r6 != 0) goto L55
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r4, r11)
            goto L38
        L55:
            if (r11 == 0) goto L38
            int r6 = r11.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Lb1
            r6 = 0
            r7 = r6
        L60:
            if (r11 == 0) goto L38
            boolean r8 = r11 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r8 == 0) goto L6c
            androidx.compose.ui.focus.FocusTargetNode r11 = (androidx.compose.ui.focus.FocusTargetNode) r11
            r0.add(r11)
            goto Lac
        L6c:
            int r8 = r11.getKindSet$ui_release()
            r8 = r8 & r2
            if (r8 == 0) goto Lac
            boolean r8 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Lac
            r8 = r11
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r3
        L7f:
            if (r8 == 0) goto La9
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto La4
            int r9 = r9 + 1
            if (r9 != r5) goto L8e
            r11 = r8
            goto La4
        L8e:
            if (r7 != 0) goto L97
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r1]
            r7.<init>(r10, r3)
        L97:
            if (r11 == 0) goto L9f
            if (r7 == 0) goto L9e
            r7.add(r11)
        L9e:
            r11 = r6
        L9f:
            if (r7 == 0) goto La4
            r7.add(r8)
        La4:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L7f
        La9:
            if (r9 != r5) goto Lac
            goto L60
        Lac:
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L60
        Lb1:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L55
        Lb6:
            androidx.compose.ui.focus.FocusableChildrenComparator r11 = androidx.compose.ui.focus.FocusableChildrenComparator.INSTANCE
            java.util.Comparator r11 = (java.util.Comparator) r11
            r0.sortWith(r11)
            int r11 = r0.getSize()
            if (r11 <= 0) goto Ldd
            int r11 = r11 - r5
            java.lang.Object[] r0 = r0.getContent()
        Lc8:
            r1 = r0[r11]
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            boolean r2 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r1)
            if (r2 == 0) goto Ld9
            boolean r1 = backwardFocusSearch(r1, r12)
            if (r1 == 0) goto Ld9
            return r5
        Ld9:
            int r11 = r11 + (-1)
            if (r11 >= 0) goto Lc8
        Ldd:
            return r3
        Lde:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    private static final boolean pickChildForForwardSearch(androidx.compose.ui.focus.FocusTargetNode r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r12) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r2 = new androidx.compose.ui.focus.FocusTargetNode[r1]
            r3 = 0
            r0.<init>(r2, r3)
            androidx.compose.ui.node.DelegatableNode r11 = (androidx.compose.ui.node.DelegatableNode) r11
            r2 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r4 = r11.getNode()
            boolean r4 = r4.isAttached()
            if (r4 == 0) goto Ldf
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r1]
            r4.<init>(r5, r3)
            androidx.compose.ui.Modifier$Node r5 = r11.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            if (r5 != 0) goto L35
            androidx.compose.ui.Modifier$Node r11 = r11.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r4, r11)
            goto L38
        L35:
            r4.add(r5)
        L38:
            boolean r11 = r4.isNotEmpty()
            r5 = 1
            if (r11 == 0) goto Lb6
            int r11 = r4.getSize()
            int r11 = r11 - r5
            java.lang.Object r11 = r4.removeAt(r11)
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            int r6 = r11.getAggregateChildKindSet$ui_release()
            r6 = r6 & r2
            if (r6 != 0) goto L55
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r4, r11)
            goto L38
        L55:
            if (r11 == 0) goto L38
            int r6 = r11.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Lb1
            r6 = 0
            r7 = r6
        L60:
            if (r11 == 0) goto L38
            boolean r8 = r11 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r8 == 0) goto L6c
            androidx.compose.ui.focus.FocusTargetNode r11 = (androidx.compose.ui.focus.FocusTargetNode) r11
            r0.add(r11)
            goto Lac
        L6c:
            int r8 = r11.getKindSet$ui_release()
            r8 = r8 & r2
            if (r8 == 0) goto Lac
            boolean r8 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Lac
            r8 = r11
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r3
        L7f:
            if (r8 == 0) goto La9
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto La4
            int r9 = r9 + 1
            if (r9 != r5) goto L8e
            r11 = r8
            goto La4
        L8e:
            if (r7 != 0) goto L97
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r1]
            r7.<init>(r10, r3)
        L97:
            if (r11 == 0) goto L9f
            if (r7 == 0) goto L9e
            r7.add(r11)
        L9e:
            r11 = r6
        L9f:
            if (r7 == 0) goto La4
            r7.add(r8)
        La4:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L7f
        La9:
            if (r9 != r5) goto Lac
            goto L60
        Lac:
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L60
        Lb1:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L55
        Lb6:
            androidx.compose.ui.focus.FocusableChildrenComparator r11 = androidx.compose.ui.focus.FocusableChildrenComparator.INSTANCE
            java.util.Comparator r11 = (java.util.Comparator) r11
            r0.sortWith(r11)
            int r11 = r0.getSize()
            if (r11 <= 0) goto Lde
            java.lang.Object[] r0 = r0.getContent()
            r1 = r3
        Lc8:
            r2 = r0[r1]
            androidx.compose.ui.focus.FocusTargetNode r2 = (androidx.compose.ui.focus.FocusTargetNode) r2
            boolean r4 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r2)
            if (r4 == 0) goto Lda
            boolean r2 = forwardFocusSearch(r2, r12)
            if (r2 == 0) goto Lda
            r3 = r5
            goto Lde
        Lda:
            int r1 = r1 + 1
            if (r1 < r11) goto Lc8
        Lde:
            return r3
        Ldf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    /* renamed from: searchChildren-4C6V_qg  reason: not valid java name */
    private static final boolean m3556searchChildren4C6V_qg(androidx.compose.ui.focus.FocusTargetNode r12, androidx.compose.ui.focus.FocusTargetNode r13, int r14, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r15) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r12.getFocusState()
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent
            if (r0 != r1) goto L19c
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r2 = new androidx.compose.ui.focus.FocusTargetNode[r1]
            r3 = 0
            r0.<init>(r2, r3)
            r2 = r12
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            r4 = 1024(0x400, float:1.435E-42)
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            androidx.compose.ui.Modifier$Node r5 = r2.getNode()
            boolean r5 = r5.isAttached()
            if (r5 == 0) goto L18f
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r6 = new androidx.compose.ui.Modifier.Node[r1]
            r5.<init>(r6, r3)
            androidx.compose.ui.Modifier$Node r6 = r2.getNode()
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            if (r6 != 0) goto L3e
            androidx.compose.ui.Modifier$Node r2 = r2.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r5, r2)
            goto L41
        L3e:
            r5.add(r6)
        L41:
            boolean r2 = r5.isNotEmpty()
            r6 = 1
            if (r2 == 0) goto Lbf
            int r2 = r5.getSize()
            int r2 = r2 - r6
            java.lang.Object r2 = r5.removeAt(r2)
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r7 = r2.getAggregateChildKindSet$ui_release()
            r7 = r7 & r4
            if (r7 != 0) goto L5e
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r5, r2)
            goto L41
        L5e:
            if (r2 == 0) goto L41
            int r7 = r2.getKindSet$ui_release()
            r7 = r7 & r4
            if (r7 == 0) goto Lba
            r7 = 0
            r8 = r7
        L69:
            if (r2 == 0) goto L41
            boolean r9 = r2 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r9 == 0) goto L75
            androidx.compose.ui.focus.FocusTargetNode r2 = (androidx.compose.ui.focus.FocusTargetNode) r2
            r0.add(r2)
            goto Lb5
        L75:
            int r9 = r2.getKindSet$ui_release()
            r9 = r9 & r4
            if (r9 == 0) goto Lb5
            boolean r9 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto Lb5
            r9 = r2
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = r3
        L88:
            if (r9 == 0) goto Lb2
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r4
            if (r11 == 0) goto Lad
            int r10 = r10 + 1
            if (r10 != r6) goto L97
            r2 = r9
            goto Lad
        L97:
            if (r8 != 0) goto La0
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r1]
            r8.<init>(r11, r3)
        La0:
            if (r2 == 0) goto La8
            if (r8 == 0) goto La7
            r8.add(r2)
        La7:
            r2 = r7
        La8:
            if (r8 == 0) goto Lad
            r8.add(r9)
        Lad:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L88
        Lb2:
            if (r10 != r6) goto Lb5
            goto L69
        Lb5:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r8)
            goto L69
        Lba:
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            goto L5e
        Lbf:
            androidx.compose.ui.focus.FocusableChildrenComparator r1 = androidx.compose.ui.focus.FocusableChildrenComparator.INSTANCE
            java.util.Comparator r1 = (java.util.Comparator) r1
            r0.sortWith(r1)
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3521getNextdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r14, r1)
            if (r1 == 0) goto L110
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r2 = r0.getSize()
            int r2 = r2 - r6
            r1.<init>(r3, r2)
            int r2 = r1.getFirst()
            int r1 = r1.getLast()
            if (r2 > r1) goto L15a
            r4 = r3
        Le7:
            if (r4 == 0) goto Lfe
            java.lang.Object[] r5 = r0.getContent()
            r5 = r5[r2]
            androidx.compose.ui.focus.FocusTargetNode r5 = (androidx.compose.ui.focus.FocusTargetNode) r5
            boolean r7 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r5)
            if (r7 == 0) goto Lfe
            boolean r5 = forwardFocusSearch(r5, r15)
            if (r5 == 0) goto Lfe
            return r6
        Lfe:
            java.lang.Object[] r5 = r0.getContent()
            r5 = r5[r2]
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r13)
            if (r5 == 0) goto L10b
            r4 = r6
        L10b:
            if (r2 == r1) goto L15a
            int r2 = r2 + 1
            goto Le7
        L110:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3522getPreviousdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r14, r1)
            if (r1 == 0) goto L183
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r2 = r0.getSize()
            int r2 = r2 - r6
            r1.<init>(r3, r2)
            int r2 = r1.getFirst()
            int r1 = r1.getLast()
            if (r2 > r1) goto L15a
            r4 = r3
        L131:
            if (r4 == 0) goto L148
            java.lang.Object[] r5 = r0.getContent()
            r5 = r5[r1]
            androidx.compose.ui.focus.FocusTargetNode r5 = (androidx.compose.ui.focus.FocusTargetNode) r5
            boolean r7 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r5)
            if (r7 == 0) goto L148
            boolean r5 = backwardFocusSearch(r5, r15)
            if (r5 == 0) goto L148
            return r6
        L148:
            java.lang.Object[] r5 = r0.getContent()
            r5 = r5[r1]
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r13)
            if (r5 == 0) goto L155
            r4 = r6
        L155:
            if (r1 == r2) goto L15a
            int r1 = r1 + (-1)
            goto L131
        L15a:
            androidx.compose.ui.focus.FocusDirection$Companion r13 = androidx.compose.ui.focus.FocusDirection.Companion
            int r13 = r13.m3521getNextdhqQ8s()
            boolean r13 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r14, r13)
            if (r13 != 0) goto L182
            androidx.compose.ui.focus.FocusProperties r13 = r12.fetchFocusProperties$ui_release()
            boolean r13 = r13.getCanFocus()
            if (r13 == 0) goto L182
            boolean r13 = isRoot(r12)
            if (r13 == 0) goto L177
            goto L182
        L177:
            java.lang.Object r12 = r15.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            return r12
        L182:
            return r3
        L183:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "This function should only be used for 1-D focus search"
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L18f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "visitChildren called on an unattached node"
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L19c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "This function should only be used within a parent that has focus."
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
    }
}
