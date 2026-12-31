package androidx.compose.ui.focus;
/* compiled from: FocusTransactions.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a \u0010\u0003\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u001e\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001e\u0010\u000f\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u001e\u0010\u0011\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000e\u001a\u001e\u0010\u0013\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u000e\u001a\f\u0010\u0015\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0016\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a \u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0014\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002\u001a\f\u0010\u001b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u001c\u001a\u00020\u0002*\u00020\u0002H\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"captureFocus", "", "Landroidx/compose/ui/focus/FocusTargetNode;", "clearChildFocus", "forced", "refreshFocusEvents", "clearFocus", "freeFocus", "grantFocus", "performCustomClearFocus", "Landroidx/compose/ui/focus/CustomDestinationResult;", "focusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "performCustomClearFocus-Mxy_nc0", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Landroidx/compose/ui/focus/CustomDestinationResult;", "performCustomEnter", "performCustomEnter-Mxy_nc0", "performCustomExit", "performCustomExit-Mxy_nc0", "performCustomRequestFocus", "performCustomRequestFocus-Mxy_nc0", "performRequestFocus", "requestFocus", "requestFocus-Mxy_nc0", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Ljava/lang/Boolean;", "requestFocusForChild", "childNode", "requestFocusForOwner", "requireActiveChild", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusTransactionsKt {

    /* compiled from: FocusTransactions.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                androidx.compose.ui.focus.CustomDestinationResult[] r0 = androidx.compose.ui.focus.CustomDestinationResult.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                androidx.compose.ui.focus.CustomDestinationResult r2 = androidx.compose.ui.focus.CustomDestinationResult.None     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.Redirected     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                androidx.compose.ui.focus.CustomDestinationResult r4 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                androidx.compose.ui.focus.CustomDestinationResult r5 = androidx.compose.ui.focus.CustomDestinationResult.RedirectCancelled     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$0 = r0
                androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.FocusStateImpl r5 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.NoSuchFieldError -> L3c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L4c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    public static final boolean captureFocus(androidx.compose.ui.focus.FocusTargetNode r3) {
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r3)
            boolean r1 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto Ld
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L3d
        Ld:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L3d
            androidx.compose.ui.focus.FocusStateImpl r1 = r3.getFocusState()     // Catch: java.lang.Throwable -> L3d
            int[] r2 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1     // Catch: java.lang.Throwable -> L3d
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L3d
            r1 = r2[r1]     // Catch: java.lang.Throwable -> L3d
            r2 = 1
            if (r1 == r2) goto L31
            r3 = 2
            if (r1 == r3) goto L39
            r3 = 3
            if (r1 == r3) goto L2f
            r3 = 4
            if (r1 != r3) goto L29
            goto L2f
        L29:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L3d
            r3.<init>()     // Catch: java.lang.Throwable -> L3d
            throw r3     // Catch: java.lang.Throwable -> L3d
        L2f:
            r2 = 0
            goto L39
        L31:
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.Throwable -> L3d
            r3.setFocusState(r1)     // Catch: java.lang.Throwable -> L3d
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r3)     // Catch: java.lang.Throwable -> L3d
        L39:
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            return r2
        L3d:
            r3 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r3
    }

    private static final boolean clearChildFocus(androidx.compose.ui.focus.FocusTargetNode r0, boolean r1, boolean r2) {
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.getActiveChild(r0)
            if (r0 == 0) goto Lb
            boolean r0 = clearFocus(r0, r1, r2)
            goto Lc
        Lb:
            r0 = 1
        Lc:
            return r0
    }

    static /* synthetic */ boolean clearChildFocus$default(androidx.compose.ui.focus.FocusTargetNode r0, boolean r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 1
        La:
            boolean r0 = clearChildFocus(r0, r1, r2)
            return r0
    }

    public static final boolean clearFocus(androidx.compose.ui.focus.FocusTargetNode r3, boolean r4, boolean r5) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r3.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L40
            r2 = 2
            if (r0 == r2) goto L33
            r2 = 3
            if (r0 == r2) goto L20
            r3 = 4
            if (r0 != r3) goto L1a
        L18:
            r4 = r1
            goto L4b
        L1a:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L20:
            boolean r4 = clearChildFocus(r3, r4, r5)
            if (r4 == 0) goto L31
            androidx.compose.ui.focus.FocusStateImpl r4 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r3.setFocusState(r4)
            if (r5 == 0) goto L18
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r3)
            goto L18
        L31:
            r4 = 0
            goto L4b
        L33:
            if (r4 == 0) goto L4b
            androidx.compose.ui.focus.FocusStateImpl r0 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r3.setFocusState(r0)
            if (r5 == 0) goto L4b
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r3)
            goto L4b
        L40:
            androidx.compose.ui.focus.FocusStateImpl r4 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r3.setFocusState(r4)
            if (r5 == 0) goto L18
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r3)
            goto L18
        L4b:
            return r4
    }

    public static /* synthetic */ boolean clearFocus$default(androidx.compose.ui.focus.FocusTargetNode r0, boolean r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            boolean r0 = clearFocus(r0, r1, r2)
            return r0
    }

    public static final boolean freeFocus(androidx.compose.ui.focus.FocusTargetNode r4) {
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r4)
            boolean r1 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto Ld
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L3d
        Ld:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L3d
            androidx.compose.ui.focus.FocusStateImpl r1 = r4.getFocusState()     // Catch: java.lang.Throwable -> L3d
            int[] r2 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1     // Catch: java.lang.Throwable -> L3d
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L3d
            r1 = r2[r1]     // Catch: java.lang.Throwable -> L3d
            r2 = 1
            if (r1 == r2) goto L39
            r3 = 2
            if (r1 == r3) goto L31
            r4 = 3
            if (r1 == r4) goto L2f
            r4 = 4
            if (r1 != r4) goto L29
            goto L2f
        L29:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L3d
            r4.<init>()     // Catch: java.lang.Throwable -> L3d
            throw r4     // Catch: java.lang.Throwable -> L3d
        L2f:
            r2 = 0
            goto L39
        L31:
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.Throwable -> L3d
            r4.setFocusState(r1)     // Catch: java.lang.Throwable -> L3d
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r4)     // Catch: java.lang.Throwable -> L3d
        L39:
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            return r2
        L3d:
            r4 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r4
    }

    private static final boolean grantFocus(androidx.compose.ui.focus.FocusTargetNode r2) {
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1 r1 = new androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r0, r1)
            androidx.compose.ui.focus.FocusStateImpl r0 = r2.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 3
            if (r0 == r1) goto L20
            r1 = 4
            if (r0 == r1) goto L20
            goto L25
        L20:
            androidx.compose.ui.focus.FocusStateImpl r0 = androidx.compose.ui.focus.FocusStateImpl.Active
            r2.setFocusState(r0)
        L25:
            r2 = 1
            return r2
    }

    /* renamed from: performCustomClearFocus-Mxy_nc0  reason: not valid java name */
    public static final androidx.compose.ui.focus.CustomDestinationResult m3546performCustomClearFocusMxy_nc0(androidx.compose.ui.focus.FocusTargetNode r2, int r3) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r2.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L36
            r1 = 2
            if (r0 == r1) goto L33
            r1 = 3
            if (r0 == r1) goto L1f
            r2 = 4
            if (r0 != r2) goto L19
            goto L36
        L19:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L1f:
            androidx.compose.ui.focus.FocusTargetNode r0 = requireActiveChild(r2)
            androidx.compose.ui.focus.CustomDestinationResult r0 = m3546performCustomClearFocusMxy_nc0(r0, r3)
            androidx.compose.ui.focus.CustomDestinationResult r1 = androidx.compose.ui.focus.CustomDestinationResult.None
            if (r0 != r1) goto L2c
            r0 = 0
        L2c:
            if (r0 != 0) goto L38
            androidx.compose.ui.focus.CustomDestinationResult r0 = m3548performCustomExitMxy_nc0(r2, r3)
            goto L38
        L33:
            androidx.compose.ui.focus.CustomDestinationResult r0 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled
            goto L38
        L36:
            androidx.compose.ui.focus.CustomDestinationResult r0 = androidx.compose.ui.focus.CustomDestinationResult.None
        L38:
            return r0
    }

    /* renamed from: performCustomEnter-Mxy_nc0  reason: not valid java name */
    private static final androidx.compose.ui.focus.CustomDestinationResult m3547performCustomEnterMxy_nc0(androidx.compose.ui.focus.FocusTargetNode r2, int r3) {
            boolean r0 = androidx.compose.ui.focus.FocusTargetNode.access$isProcessingCustomEnter$p(r2)
            if (r0 != 0) goto L4b
            r0 = 1
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomEnter$p(r2, r0)
            r0 = 0
            androidx.compose.ui.focus.FocusProperties r1 = r2.fetchFocusProperties$ui_release()     // Catch: java.lang.Throwable -> L46
            kotlin.jvm.functions.Function1 r1 = r1.getEnter()     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusDirection r3 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r3)     // Catch: java.lang.Throwable -> L46
            java.lang.Object r3 = r1.invoke(r3)     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester r3 = (androidx.compose.ui.focus.FocusRequester) r3     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester$Companion r1 = androidx.compose.ui.focus.FocusRequester.Companion     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester r1 = r1.getDefault()     // Catch: java.lang.Throwable -> L46
            if (r3 == r1) goto L42
            androidx.compose.ui.focus.FocusRequester$Companion r1 = androidx.compose.ui.focus.FocusRequester.Companion     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester r1 = r1.getCancel()     // Catch: java.lang.Throwable -> L46
            if (r3 != r1) goto L33
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomEnter$p(r2, r0)
            return r3
        L33:
            boolean r3 = r3.focus$ui_release()     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L3c
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.Redirected     // Catch: java.lang.Throwable -> L46
            goto L3e
        L3c:
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.RedirectCancelled     // Catch: java.lang.Throwable -> L46
        L3e:
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomEnter$p(r2, r0)
            return r3
        L42:
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomEnter$p(r2, r0)
            goto L4b
        L46:
            r3 = move-exception
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomEnter$p(r2, r0)
            throw r3
        L4b:
            androidx.compose.ui.focus.CustomDestinationResult r2 = androidx.compose.ui.focus.CustomDestinationResult.None
            return r2
    }

    /* renamed from: performCustomExit-Mxy_nc0  reason: not valid java name */
    private static final androidx.compose.ui.focus.CustomDestinationResult m3548performCustomExitMxy_nc0(androidx.compose.ui.focus.FocusTargetNode r2, int r3) {
            boolean r0 = androidx.compose.ui.focus.FocusTargetNode.access$isProcessingCustomExit$p(r2)
            if (r0 != 0) goto L4b
            r0 = 1
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomExit$p(r2, r0)
            r0 = 0
            androidx.compose.ui.focus.FocusProperties r1 = r2.fetchFocusProperties$ui_release()     // Catch: java.lang.Throwable -> L46
            kotlin.jvm.functions.Function1 r1 = r1.getExit()     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusDirection r3 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r3)     // Catch: java.lang.Throwable -> L46
            java.lang.Object r3 = r1.invoke(r3)     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester r3 = (androidx.compose.ui.focus.FocusRequester) r3     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester$Companion r1 = androidx.compose.ui.focus.FocusRequester.Companion     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester r1 = r1.getDefault()     // Catch: java.lang.Throwable -> L46
            if (r3 == r1) goto L42
            androidx.compose.ui.focus.FocusRequester$Companion r1 = androidx.compose.ui.focus.FocusRequester.Companion     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusRequester r1 = r1.getCancel()     // Catch: java.lang.Throwable -> L46
            if (r3 != r1) goto L33
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomExit$p(r2, r0)
            return r3
        L33:
            boolean r3 = r3.focus$ui_release()     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L3c
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.Redirected     // Catch: java.lang.Throwable -> L46
            goto L3e
        L3c:
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.RedirectCancelled     // Catch: java.lang.Throwable -> L46
        L3e:
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomExit$p(r2, r0)
            return r3
        L42:
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomExit$p(r2, r0)
            goto L4b
        L46:
            r3 = move-exception
            androidx.compose.ui.focus.FocusTargetNode.access$setProcessingCustomExit$p(r2, r0)
            throw r3
        L4b:
            androidx.compose.ui.focus.CustomDestinationResult r2 = androidx.compose.ui.focus.CustomDestinationResult.None
            return r2
    }

    /* renamed from: performCustomRequestFocus-Mxy_nc0  reason: not valid java name */
    public static final androidx.compose.ui.focus.CustomDestinationResult m3549performCustomRequestFocusMxy_nc0(androidx.compose.ui.focus.FocusTargetNode r13, int r14) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r13.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L119
            r2 = 2
            if (r0 == r2) goto L119
            r3 = 3
            if (r0 == r3) goto L110
            r4 = 4
            if (r0 != r4) goto L10a
            androidx.compose.ui.node.DelegatableNode r13 = (androidx.compose.ui.node.DelegatableNode) r13
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r5 = r13.getNode()
            boolean r5 = r5.isAttached()
            if (r5 == 0) goto Lfd
            androidx.compose.ui.Modifier$Node r5 = r13.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r13 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r13)
        L36:
            r6 = 0
            if (r13 == 0) goto Lbd
            androidx.compose.ui.node.NodeChain r7 = r13.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r7 = r7.getHead$ui_release()
            int r7 = r7.getAggregateChildKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto La8
        L48:
            if (r5 == 0) goto La8
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto La3
            r7 = r5
            r8 = r6
        L53:
            if (r7 == 0) goto La3
            boolean r9 = r7 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r9 == 0) goto L5b
            goto Lbe
        L5b:
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto L9e
            boolean r9 = r7 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto L9e
            r9 = r7
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = 0
            r11 = r10
        L6f:
            if (r9 == 0) goto L9b
            int r12 = r9.getKindSet$ui_release()
            r12 = r12 & r0
            if (r12 == 0) goto L96
            int r11 = r11 + 1
            if (r11 != r1) goto L7e
            r7 = r9
            goto L96
        L7e:
            if (r8 != 0) goto L89
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            r12 = 16
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r12]
            r8.<init>(r12, r10)
        L89:
            if (r7 == 0) goto L91
            if (r8 == 0) goto L90
            r8.add(r7)
        L90:
            r7 = r6
        L91:
            if (r8 == 0) goto L96
            r8.add(r9)
        L96:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L6f
        L9b:
            if (r11 != r1) goto L9e
            goto L53
        L9e:
            androidx.compose.ui.Modifier$Node r7 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r8)
            goto L53
        La3:
            androidx.compose.ui.Modifier$Node r5 = r5.getParent$ui_release()
            goto L48
        La8:
            androidx.compose.ui.node.LayoutNode r13 = r13.getParent$ui_release()
            if (r13 == 0) goto Lba
            androidx.compose.ui.node.NodeChain r5 = r13.getNodes$ui_release()
            if (r5 == 0) goto Lba
            androidx.compose.ui.Modifier$Node r5 = r5.getTail$ui_release()
            goto L36
        Lba:
            r5 = r6
            goto L36
        Lbd:
            r7 = r6
        Lbe:
            androidx.compose.ui.focus.FocusTargetNode r7 = (androidx.compose.ui.focus.FocusTargetNode) r7
            if (r7 != 0) goto Lc5
            androidx.compose.ui.focus.CustomDestinationResult r13 = androidx.compose.ui.focus.CustomDestinationResult.None
            return r13
        Lc5:
            androidx.compose.ui.focus.FocusStateImpl r13 = r7.getFocusState()
            int[] r0 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r13 = r13.ordinal()
            r13 = r0[r13]
            if (r13 == r1) goto Lf8
            if (r13 == r2) goto Lf5
            if (r13 == r3) goto Lf0
            if (r13 != r4) goto Lea
            androidx.compose.ui.focus.CustomDestinationResult r13 = m3549performCustomRequestFocusMxy_nc0(r7, r14)
            androidx.compose.ui.focus.CustomDestinationResult r0 = androidx.compose.ui.focus.CustomDestinationResult.None
            if (r13 != r0) goto Le2
            goto Le3
        Le2:
            r6 = r13
        Le3:
            if (r6 != 0) goto Lfc
            androidx.compose.ui.focus.CustomDestinationResult r6 = m3547performCustomEnterMxy_nc0(r7, r14)
            goto Lfc
        Lea:
            kotlin.NoWhenBranchMatchedException r13 = new kotlin.NoWhenBranchMatchedException
            r13.<init>()
            throw r13
        Lf0:
            androidx.compose.ui.focus.CustomDestinationResult r6 = m3549performCustomRequestFocusMxy_nc0(r7, r14)
            goto Lfc
        Lf5:
            androidx.compose.ui.focus.CustomDestinationResult r6 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled
            goto Lfc
        Lf8:
            androidx.compose.ui.focus.CustomDestinationResult r6 = m3547performCustomEnterMxy_nc0(r7, r14)
        Lfc:
            return r6
        Lfd:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "visitAncestors called on an unattached node"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L10a:
            kotlin.NoWhenBranchMatchedException r13 = new kotlin.NoWhenBranchMatchedException
            r13.<init>()
            throw r13
        L110:
            androidx.compose.ui.focus.FocusTargetNode r13 = requireActiveChild(r13)
            androidx.compose.ui.focus.CustomDestinationResult r13 = m3546performCustomClearFocusMxy_nc0(r13, r14)
            return r13
        L119:
            androidx.compose.ui.focus.CustomDestinationResult r13 = androidx.compose.ui.focus.CustomDestinationResult.None
            return r13
    }

    public static final boolean performRequestFocus(androidx.compose.ui.focus.FocusTargetNode r11) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r11.getFocusState()
            int[] r1 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L105
            r2 = 2
            if (r0 == r2) goto L105
            r2 = 3
            r3 = 0
            r4 = 0
            if (r0 == r2) goto Lf7
            r2 = 4
            if (r0 != r2) goto Lf1
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r2 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r5 = r0.getNode()
            boolean r5 = r5.isAttached()
            if (r5 == 0) goto Le4
            androidx.compose.ui.Modifier$Node r5 = r0.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L39:
            if (r0 == 0) goto Lbf
            androidx.compose.ui.node.NodeChain r6 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r6 = r6.getHead$ui_release()
            int r6 = r6.getAggregateChildKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Laa
        L4a:
            if (r5 == 0) goto Laa
            int r6 = r5.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto La5
            r7 = r3
            r6 = r5
        L55:
            if (r6 == 0) goto La5
            boolean r8 = r6 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r8 == 0) goto L5e
            r3 = r6
            goto Lbf
        L5e:
            int r8 = r6.getKindSet$ui_release()
            r8 = r8 & r2
            if (r8 == 0) goto La0
            boolean r8 = r6 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto La0
            r8 = r6
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r4
        L71:
            if (r8 == 0) goto L9d
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto L98
            int r9 = r9 + 1
            if (r9 != r1) goto L80
            r6 = r8
            goto L98
        L80:
            if (r7 != 0) goto L8b
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            r10 = 16
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r10]
            r7.<init>(r10, r4)
        L8b:
            if (r6 == 0) goto L93
            if (r7 == 0) goto L92
            r7.add(r6)
        L92:
            r6 = r3
        L93:
            if (r7 == 0) goto L98
            r7.add(r8)
        L98:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L71
        L9d:
            if (r9 != r1) goto La0
            goto L55
        La0:
            androidx.compose.ui.Modifier$Node r6 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L55
        La5:
            androidx.compose.ui.Modifier$Node r5 = r5.getParent$ui_release()
            goto L4a
        Laa:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto Lbc
            androidx.compose.ui.node.NodeChain r5 = r0.getNodes$ui_release()
            if (r5 == 0) goto Lbc
            androidx.compose.ui.Modifier$Node r5 = r5.getTail$ui_release()
            goto L39
        Lbc:
            r5 = r3
            goto L39
        Lbf:
            androidx.compose.ui.focus.FocusTargetNode r3 = (androidx.compose.ui.focus.FocusTargetNode) r3
            if (r3 == 0) goto Ld7
            androidx.compose.ui.focus.FocusStateImpl r0 = r3.getFocusState()
            boolean r1 = requestFocusForChild(r3, r11)
            if (r1 == 0) goto L105
            androidx.compose.ui.focus.FocusStateImpl r2 = r3.getFocusState()
            if (r0 == r2) goto L105
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r3)
            goto L105
        Ld7:
            boolean r0 = requestFocusForOwner(r11)
            if (r0 == 0) goto L104
            boolean r0 = grantFocus(r11)
            if (r0 == 0) goto L104
            goto L105
        Le4:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        Lf1:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        Lf7:
            boolean r0 = clearChildFocus$default(r11, r4, r4, r2, r3)
            if (r0 == 0) goto L104
            boolean r0 = grantFocus(r11)
            if (r0 == 0) goto L104
            goto L105
        L104:
            r1 = r4
        L105:
            if (r1 == 0) goto L10a
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r11)
        L10a:
            return r1
    }

    public static final boolean requestFocus(androidx.compose.ui.focus.FocusTargetNode r1) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3518getEnterdhqQ8s()
            java.lang.Boolean r1 = m3550requestFocusMxy_nc0(r1, r0)
            if (r1 == 0) goto L11
            boolean r1 = r1.booleanValue()
            goto L12
        L11:
            r1 = 0
        L12:
            return r1
    }

    /* renamed from: requestFocus-Mxy_nc0  reason: not valid java name */
    public static final java.lang.Boolean m3550requestFocusMxy_nc0(androidx.compose.ui.focus.FocusTargetNode r3, int r4) {
            androidx.compose.ui.focus.FocusTransactionManager r0 = androidx.compose.ui.focus.FocusTargetNodeKt.requireTransactionManager(r3)
            androidx.compose.ui.focus.FocusTransactionsKt$requestFocus$1 r1 = new androidx.compose.ui.focus.FocusTransactionsKt$requestFocus$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            boolean r2 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L50
            if (r2 == 0) goto L14
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L50
        L14:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L50
            androidx.compose.runtime.collection.MutableVector r2 = androidx.compose.ui.focus.FocusTransactionManager.access$getCancellationListener$p(r0)     // Catch: java.lang.Throwable -> L50
            r2.add(r1)     // Catch: java.lang.Throwable -> L50
            androidx.compose.ui.focus.CustomDestinationResult r4 = m3549performCustomRequestFocusMxy_nc0(r3, r4)     // Catch: java.lang.Throwable -> L50
            int[] r1 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L50
            int r4 = r4.ordinal()     // Catch: java.lang.Throwable -> L50
            r4 = r1[r4]     // Catch: java.lang.Throwable -> L50
            r1 = 1
            if (r4 == r1) goto L44
            r3 = 2
            if (r4 == r3) goto L3f
            r3 = 3
            if (r4 == r3) goto L3d
            r3 = 4
            if (r4 != r3) goto L37
            goto L3d
        L37:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L50
            r3.<init>()     // Catch: java.lang.Throwable -> L50
            throw r3     // Catch: java.lang.Throwable -> L50
        L3d:
            r3 = 0
            goto L4c
        L3f:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L50
            goto L4c
        L44:
            boolean r3 = performRequestFocus(r3)     // Catch: java.lang.Throwable -> L50
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L50
        L4c:
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            return r3
        L50:
            r3 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r3
    }

    private static final boolean requestFocusForChild(androidx.compose.ui.focus.FocusTargetNode r14, androidx.compose.ui.focus.FocusTargetNode r15) {
            r0 = r15
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r3 = r0.getNode()
            boolean r3 = r3.isAttached()
            java.lang.String r4 = "visitAncestors called on an unattached node"
            if (r3 == 0) goto L1de
            androidx.compose.ui.Modifier$Node r3 = r0.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L22:
            r5 = 16
            r6 = 1
            r7 = 0
            r8 = 0
            if (r0 == 0) goto Laa
            androidx.compose.ui.node.NodeChain r9 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r9 = r9.getHead$ui_release()
            int r9 = r9.getAggregateChildKindSet$ui_release()
            r9 = r9 & r2
            if (r9 == 0) goto L95
        L38:
            if (r3 == 0) goto L95
            int r9 = r3.getKindSet$ui_release()
            r9 = r9 & r2
            if (r9 == 0) goto L90
            r9 = r3
            r10 = r8
        L43:
            if (r9 == 0) goto L90
            boolean r11 = r9 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r11 == 0) goto L4b
            goto Lab
        L4b:
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r2
            if (r11 == 0) goto L8b
            boolean r11 = r9 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L8b
            r11 = r9
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r7
        L5e:
            if (r11 == 0) goto L88
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r2
            if (r13 == 0) goto L83
            int r12 = r12 + 1
            if (r12 != r6) goto L6d
            r9 = r11
            goto L83
        L6d:
            if (r10 != 0) goto L76
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r5]
            r10.<init>(r13, r7)
        L76:
            if (r9 == 0) goto L7e
            if (r10 == 0) goto L7d
            r10.add(r9)
        L7d:
            r9 = r8
        L7e:
            if (r10 == 0) goto L83
            r10.add(r11)
        L83:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L5e
        L88:
            if (r12 != r6) goto L8b
            goto L43
        L8b:
            androidx.compose.ui.Modifier$Node r9 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto L43
        L90:
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            goto L38
        L95:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto La7
            androidx.compose.ui.node.NodeChain r3 = r0.getNodes$ui_release()
            if (r3 == 0) goto La7
            androidx.compose.ui.Modifier$Node r3 = r3.getTail$ui_release()
            goto L22
        La7:
            r3 = r8
            goto L22
        Laa:
            r9 = r8
        Lab:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r14)
            if (r0 == 0) goto L1d2
            androidx.compose.ui.focus.FocusStateImpl r0 = r14.getFocusState()
            int[] r2 = androidx.compose.ui.focus.FocusTransactionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r2[r0]
            if (r0 == r6) goto L1c6
            r2 = 2
            if (r0 == r2) goto L1c4
            r2 = 3
            if (r0 == r2) goto L1b4
            r2 = 4
            if (r0 != r2) goto L1ae
            r0 = r14
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto L1a4
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        Le5:
            if (r0 == 0) goto L168
            androidx.compose.ui.node.NodeChain r3 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto L154
        Lf6:
            if (r2 == 0) goto L154
            int r3 = r2.getKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto L14f
            r3 = r2
            r4 = r8
        L101:
            if (r3 == 0) goto L14f
            boolean r9 = r3 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r9 == 0) goto L10a
            r8 = r3
            goto L168
        L10a:
            int r9 = r3.getKindSet$ui_release()
            r9 = r9 & r1
            if (r9 == 0) goto L14a
            boolean r9 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto L14a
            r9 = r3
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r10 = r7
        L11d:
            if (r9 == 0) goto L147
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r1
            if (r11 == 0) goto L142
            int r10 = r10 + 1
            if (r10 != r6) goto L12c
            r3 = r9
            goto L142
        L12c:
            if (r4 != 0) goto L135
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r5]
            r4.<init>(r11, r7)
        L135:
            if (r3 == 0) goto L13d
            if (r4 == 0) goto L13c
            r4.add(r3)
        L13c:
            r3 = r8
        L13d:
            if (r4 == 0) goto L142
            r4.add(r9)
        L142:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L11d
        L147:
            if (r10 != r6) goto L14a
            goto L101
        L14a:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L101
        L14f:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto Lf6
        L154:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto L165
            androidx.compose.ui.node.NodeChain r2 = r0.getNodes$ui_release()
            if (r2 == 0) goto L165
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto Le5
        L165:
            r2 = r8
            goto Le5
        L168:
            androidx.compose.ui.focus.FocusTargetNode r8 = (androidx.compose.ui.focus.FocusTargetNode) r8
            if (r8 != 0) goto L17e
            boolean r0 = requestFocusForOwner(r14)
            if (r0 == 0) goto L17e
            boolean r6 = grantFocus(r15)
            if (r6 == 0) goto L1d1
            androidx.compose.ui.focus.FocusStateImpl r15 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent
            r14.setFocusState(r15)
            goto L1d1
        L17e:
            if (r8 == 0) goto L1c4
            boolean r0 = requestFocusForChild(r8, r14)
            if (r0 == 0) goto L1c4
            boolean r6 = requestFocusForChild(r14, r15)
            androidx.compose.ui.focus.FocusStateImpl r14 = r14.getFocusState()
            androidx.compose.ui.focus.FocusStateImpl r15 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent
            if (r14 != r15) goto L198
            if (r6 == 0) goto L1d1
            androidx.compose.ui.focus.FocusEventModifierNodeKt.refreshFocusEventNodes(r8)
            goto L1d1
        L198:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Deactivated node is focused"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L1a4:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = r4.toString()
            r14.<init>(r15)
            throw r14
        L1ae:
            kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException
            r14.<init>()
            throw r14
        L1b4:
            requireActiveChild(r14)
            boolean r14 = clearChildFocus$default(r14, r7, r7, r2, r8)
            if (r14 == 0) goto L1c4
            boolean r14 = grantFocus(r15)
            if (r14 == 0) goto L1c4
            goto L1d1
        L1c4:
            r6 = r7
            goto L1d1
        L1c6:
            boolean r6 = grantFocus(r15)
            if (r6 == 0) goto L1d1
            androidx.compose.ui.focus.FocusStateImpl r15 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent
            r14.setFocusState(r15)
        L1d1:
            return r6
        L1d2:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Non child node cannot request focus."
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L1de:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = r4.toString()
            r14.<init>(r15)
            throw r14
    }

    private static final boolean requestFocusForOwner(androidx.compose.ui.focus.FocusTargetNode r1) {
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            androidx.compose.ui.focus.FocusOwner r1 = r1.getFocusOwner()
            r0 = 0
            boolean r1 = r1.mo3532requestFocusForOwner7o62pno(r0, r0)
            return r1
    }

    private static final androidx.compose.ui.focus.FocusTargetNode requireActiveChild(androidx.compose.ui.focus.FocusTargetNode r1) {
            androidx.compose.ui.focus.FocusTargetNode r1 = androidx.compose.ui.focus.FocusTraversalKt.getActiveChild(r1)
            if (r1 == 0) goto L7
            return r1
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ActiveParent with no focused child"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }
}
