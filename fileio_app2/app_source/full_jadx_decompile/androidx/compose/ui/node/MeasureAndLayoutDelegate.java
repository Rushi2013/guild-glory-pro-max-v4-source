package androidx.compose.ui.node;
/* compiled from: MeasureAndLayoutDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0000\u0018\u00002\u00020\u0001:\u0001SB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020\bJ\"\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002ø\u0001\u0000¢\u0006\u0002\b/J\"\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002ø\u0001\u0000¢\u0006\u0002\b1J\b\u00102\u001a\u00020)H\u0002J\u0010\u00103\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0003H\u0002J\u0016\u00104\u001a\u00020)2\u0006\u0010-\u001a\u00020\u00032\u0006\u00105\u001a\u00020\bJ\u0018\u00106\u001a\u00020)2\u0006\u0010-\u001a\u00020\u00032\u0006\u00105\u001a\u00020\bH\u0002J\u0018\u00107\u001a\u00020\b2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020)\u0018\u000109J \u00107\u001a\u00020)2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001eø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0006\u0010<\u001a\u00020)J\u000e\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020\u0003J\u0018\u0010?\u001a\u00020)2\u0006\u0010>\u001a\u00020\u00032\u0006\u00105\u001a\u00020\bH\u0002J\u001f\u0010@\u001a\u00020)2\u0006\u0010A\u001a\u00020\b2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020)09H\u0082\bJ\u000e\u0010C\u001a\u00020)2\u0006\u0010D\u001a\u00020\u0016J$\u0010E\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\b2\b\b\u0002\u0010F\u001a\u00020\bH\u0002J\u0010\u0010G\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0003H\u0002J\u0018\u0010H\u001a\u00020)2\u0006\u0010-\u001a\u00020\u00032\u0006\u00105\u001a\u00020\bH\u0002J\u0018\u0010I\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\bJ\u0018\u0010K\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\bJ\u000e\u0010L\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0003J\u0018\u0010M\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\bJ\u0018\u0010N\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\bJ\u0018\u0010O\u001a\u00020)2\u0006\u0010.\u001a\u00020\u001eø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u0014\u0010R\u001a\u00020\b*\u00020\u00032\u0006\u00105\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0018\u0010\"\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0018\u0010$\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010!R\u0018\u0010&\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006T"}, d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "", "root", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "consistencyChecker", "Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "duringFullMeasureLayoutPass", "", "duringMeasureLayout", "hasPendingMeasureOrLayout", "getHasPendingMeasureOrLayout", "()Z", "hasPendingOnPositionedCallbacks", "getHasPendingOnPositionedCallbacks", "<set-?>", "", "measureIteration", "getMeasureIteration", "()J", "onLayoutCompletedListeners", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "onPositionedDispatcher", "Landroidx/compose/ui/node/OnPositionedDispatcher;", "postponedMeasureRequests", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "relayoutNodes", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "rootConstraints", "Landroidx/compose/ui/unit/Constraints;", "canAffectParent", "getCanAffectParent", "(Landroidx/compose/ui/node/LayoutNode;)Z", "canAffectParentInLookahead", "getCanAffectParentInLookahead", "measureAffectsParent", "getMeasureAffectsParent", "measureAffectsParentLookahead", "getMeasureAffectsParentLookahead", "callOnLayoutCompletedListeners", "", "dispatchOnPositionedCallbacks", "forceDispatch", "doLookaheadRemeasure", "layoutNode", "constraints", "doLookaheadRemeasure-sdFAvZA", "doRemeasure", "doRemeasure-sdFAvZA", "drainPostponedMeasureRequests", "ensureSubtreeLookaheadReplaced", "forceMeasureTheSubtree", "affectsLookahead", "forceMeasureTheSubtreeInternal", "measureAndLayout", "onLayout", "Lkotlin/Function0;", "measureAndLayout-0kLqBqw", "(Landroidx/compose/ui/node/LayoutNode;J)V", "measureOnly", "onNodeDetached", "node", "onlyRemeasureIfScheduled", "performMeasureAndLayout", "fullPass", "block", "registerOnLayoutCompletedListener", "listener", "remeasureAndRelayoutIfNeeded", "relayoutNeeded", "remeasureLookaheadRootsInSubtree", "remeasureOnly", "requestLookaheadRelayout", "forced", "requestLookaheadRemeasure", "requestOnPositionedCallback", "requestRelayout", "requestRemeasure", "updateRootConstraints", "updateRootConstraints-BRTryo0", "(J)V", "measurePending", "PostponedRequest", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MeasureAndLayoutDelegate {
    public static final int $stable = 8;
    private final androidx.compose.ui.node.LayoutTreeConsistencyChecker consistencyChecker;
    private boolean duringFullMeasureLayoutPass;
    private boolean duringMeasureLayout;
    private long measureIteration;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.Owner.OnLayoutCompletedListener> onLayoutCompletedListeners;
    private final androidx.compose.ui.node.OnPositionedDispatcher onPositionedDispatcher;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest> postponedMeasureRequests;
    private final androidx.compose.ui.node.DepthSortedSetsForDifferentPasses relayoutNodes;
    private final androidx.compose.ui.node.LayoutNode root;
    private androidx.compose.ui.unit.Constraints rootConstraints;

    /* compiled from: MeasureAndLayoutDelegate.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "", "node", "Landroidx/compose/ui/node/LayoutNode;", "isLookahead", "", "isForced", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", "()Z", "getNode", "()Landroidx/compose/ui/node/LayoutNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PostponedRequest {
        public static final int $stable = 8;
        private final boolean isForced;
        private final boolean isLookahead;
        private final androidx.compose.ui.node.LayoutNode node;

        static {
                return
        }

        public PostponedRequest(androidx.compose.ui.node.LayoutNode r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.node = r1
                r0.isLookahead = r2
                r0.isForced = r3
                return
        }

        public final androidx.compose.ui.node.LayoutNode getNode() {
                r1 = this;
                androidx.compose.ui.node.LayoutNode r0 = r1.node
                return r0
        }

        public final boolean isForced() {
                r1 = this;
                boolean r0 = r1.isForced
                return r0
        }

        public final boolean isLookahead() {
                r1 = this;
                boolean r0 = r1.isLookahead
                return r0
        }
    }

    /* compiled from: MeasureAndLayoutDelegate.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = androidx.compose.ui.node.LayoutNode.LayoutState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.ui.node.MeasureAndLayoutDelegate.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public MeasureAndLayoutDelegate(androidx.compose.ui.node.LayoutNode r8) {
            r7 = this;
            r7.<init>()
            r7.root = r8
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0 = new androidx.compose.ui.node.DepthSortedSetsForDifferentPasses
            androidx.compose.ui.node.Owner$Companion r1 = androidx.compose.ui.node.Owner.Companion
            boolean r1 = r1.getEnableExtraAssertions()
            r0.<init>(r1)
            r7.relayoutNodes = r0
            androidx.compose.ui.node.OnPositionedDispatcher r1 = new androidx.compose.ui.node.OnPositionedDispatcher
            r1.<init>()
            r7.onPositionedDispatcher = r1
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.node.Owner$OnLayoutCompletedListener[] r3 = new androidx.compose.ui.node.Owner.OnLayoutCompletedListener[r2]
            r4 = 0
            r1.<init>(r3, r4)
            r7.onLayoutCompletedListeners = r1
            r5 = 1
            r7.measureIteration = r5
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest[] r2 = new androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest[r2]
            r1.<init>(r2, r4)
            r7.postponedMeasureRequests = r1
            androidx.compose.ui.node.Owner$Companion r2 = androidx.compose.ui.node.Owner.Companion
            boolean r2 = r2.getEnableExtraAssertions()
            if (r2 == 0) goto L44
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r2 = new androidx.compose.ui.node.LayoutTreeConsistencyChecker
            java.util.List r1 = r1.asMutableList()
            r2.<init>(r8, r0, r1)
            goto L45
        L44:
            r2 = 0
        L45:
            r7.consistencyChecker = r2
            return
    }

    public static final /* synthetic */ androidx.compose.ui.node.LayoutNode access$getRoot$p(androidx.compose.ui.node.MeasureAndLayoutDelegate r0) {
            androidx.compose.ui.node.LayoutNode r0 = r0.root
            return r0
    }

    private final void callOnLayoutCompletedListeners() {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.Owner$OnLayoutCompletedListener> r0 = r4.onLayoutCompletedListeners
            int r1 = r0.getSize()
            if (r1 <= 0) goto L18
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Ld:
            r3 = r0[r2]
            androidx.compose.ui.node.Owner$OnLayoutCompletedListener r3 = (androidx.compose.ui.node.Owner.OnLayoutCompletedListener) r3
            r3.onLayoutComplete()
            int r2 = r2 + 1
            if (r2 < r1) goto Ld
        L18:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.Owner$OnLayoutCompletedListener> r0 = r4.onLayoutCompletedListeners
            r0.clear()
            return
    }

    public static /* synthetic */ void dispatchOnPositionedCallbacks$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.dispatchOnPositionedCallbacks(r1)
            return
    }

    /* renamed from: doLookaheadRemeasure-sdFAvZA  reason: not valid java name */
    private final boolean m5362doLookaheadRemeasuresdFAvZA(androidx.compose.ui.node.LayoutNode r10, androidx.compose.ui.unit.Constraints r11) {
            r9 = this;
            androidx.compose.ui.node.LayoutNode r0 = r10.getLookaheadRoot$ui_release()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r0 = 1
            r2 = 0
            if (r11 == 0) goto L11
            boolean r11 = r10.m5329lookaheadRemeasure_Sx5XlM$ui_release(r11)
            goto L15
        L11:
            boolean r11 = androidx.compose.ui.node.LayoutNode.m5325lookaheadRemeasure_Sx5XlM$ui_release$default(r10, r2, r0, r2)
        L15:
            androidx.compose.ui.node.LayoutNode r3 = r10.getParent$ui_release()
            if (r11 == 0) goto L48
            if (r3 == 0) goto L48
            androidx.compose.ui.node.LayoutNode r4 = r3.getLookaheadRoot$ui_release()
            if (r4 != 0) goto L2c
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r3, r4, r5, r6, r7, r8)
            goto L48
        L2c:
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = r10.getMeasuredByParentInLookahead$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            if (r4 != r5) goto L3d
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r3, r4, r5, r6, r7, r8)
            goto L48
        L3d:
            androidx.compose.ui.node.LayoutNode$UsageByParent r10 = r10.getMeasuredByParentInLookahead$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
            if (r10 != r4) goto L48
            androidx.compose.ui.node.LayoutNode.requestLookaheadRelayout$ui_release$default(r3, r1, r0, r2)
        L48:
            return r11
    }

    /* renamed from: doRemeasure-sdFAvZA  reason: not valid java name */
    private final boolean m5363doRemeasuresdFAvZA(androidx.compose.ui.node.LayoutNode r9, androidx.compose.ui.unit.Constraints r10) {
            r8 = this;
            r0 = 1
            r1 = 0
            if (r10 == 0) goto L9
            boolean r10 = r9.m5330remeasure_Sx5XlM$ui_release(r10)
            goto Ld
        L9:
            boolean r10 = androidx.compose.ui.node.LayoutNode.m5326remeasure_Sx5XlM$ui_release$default(r9, r1, r0, r1)
        Ld:
            androidx.compose.ui.node.LayoutNode r2 = r9.getParent$ui_release()
            if (r10 == 0) goto L32
            if (r2 == 0) goto L32
            androidx.compose.ui.node.LayoutNode$UsageByParent r3 = r9.getMeasuredByParent$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            if (r3 != r4) goto L26
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r2, r3, r4, r5, r6, r7)
            goto L32
        L26:
            androidx.compose.ui.node.LayoutNode$UsageByParent r9 = r9.getMeasuredByParent$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r3 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
            if (r9 != r3) goto L32
            r9 = 0
            androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r2, r9, r0, r1)
        L32:
            return r10
    }

    private final void drainPostponedMeasureRequests() {
            r18 = this;
            r0 = r18
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r1 = r0.postponedMeasureRequests
            boolean r1 = r1.isNotEmpty()
            if (r1 == 0) goto L55
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r1 = r0.postponedMeasureRequests
            int r2 = r1.getSize()
            if (r2 <= 0) goto L50
            java.lang.Object[] r1 = r1.getContent()
            r3 = 0
        L17:
            r4 = r1[r3]
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r4 = (androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest) r4
            androidx.compose.ui.node.LayoutNode r5 = r4.getNode()
            boolean r5 = r5.isAttached()
            if (r5 == 0) goto L4c
            boolean r5 = r4.isLookahead()
            if (r5 != 0) goto L3b
            androidx.compose.ui.node.LayoutNode r6 = r4.getNode()
            boolean r7 = r4.isForced()
            r10 = 2
            r11 = 0
            r8 = 0
            r9 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r6, r7, r8, r9, r10, r11)
            goto L4c
        L3b:
            androidx.compose.ui.node.LayoutNode r12 = r4.getNode()
            boolean r13 = r4.isForced()
            r16 = 2
            r17 = 0
            r14 = 0
            r15 = 0
            androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r12, r13, r14, r15, r16, r17)
        L4c:
            int r3 = r3 + 1
            if (r3 < r2) goto L17
        L50:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r1 = r0.postponedMeasureRequests
            r1.clear()
        L55:
            return
    }

    private final void ensureSubtreeLookaheadReplaced(androidx.compose.ui.node.LayoutNode r7) {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector r7 = r7.get_children$ui_release()
            int r0 = r7.getSize()
            if (r0 <= 0) goto L3a
            java.lang.Object[] r7 = r7.getContent()
            r1 = 0
        Lf:
            r2 = r7[r1]
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            java.lang.Boolean r3 = r2.isPlacedInLookahead()
            r4 = 1
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 == 0) goto L36
            boolean r3 = r2.isDeactivated()
            if (r3 != 0) goto L36
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r3 = r6.relayoutNodes
            boolean r3 = r3.contains(r2, r4)
            if (r3 == 0) goto L33
            r2.lookaheadReplace$ui_release()
        L33:
            r6.ensureSubtreeLookaheadReplaced(r2)
        L36:
            int r1 = r1 + 1
            if (r1 < r0) goto Lf
        L3a:
            return
    }

    private final void forceMeasureTheSubtreeInternal(androidx.compose.ui.node.LayoutNode r8, boolean r9) {
            r7 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r8.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L52
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
            r3 = r2
        L10:
            r4 = r0[r3]
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            if (r9 != 0) goto L1c
            boolean r5 = r7.getMeasureAffectsParent(r4)
            if (r5 != 0) goto L24
        L1c:
            if (r9 == 0) goto L4e
            boolean r5 = r7.getMeasureAffectsParentLookahead(r4)
            if (r5 == 0) goto L4e
        L24:
            boolean r5 = androidx.compose.ui.node.LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(r4)
            if (r5 == 0) goto L42
            if (r9 != 0) goto L42
            boolean r5 = r4.getLookaheadMeasurePending$ui_release()
            r6 = 1
            if (r5 == 0) goto L3f
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r5 = r7.relayoutNodes
            boolean r5 = r5.contains(r4, r6)
            if (r5 == 0) goto L3f
            r7.remeasureAndRelayoutIfNeeded(r4, r6, r2)
            goto L42
        L3f:
            r7.forceMeasureTheSubtree(r4, r6)
        L42:
            r7.onlyRemeasureIfScheduled(r4, r9)
            boolean r5 = r7.measurePending(r4, r9)
            if (r5 != 0) goto L4e
            r7.forceMeasureTheSubtreeInternal(r4, r9)
        L4e:
            int r3 = r3 + 1
            if (r3 < r1) goto L10
        L52:
            r7.onlyRemeasureIfScheduled(r8, r9)
            return
    }

    private final boolean getCanAffectParent(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            boolean r0 = r2.getMeasurePending$ui_release()
            if (r0 == 0) goto Le
            boolean r2 = r1.getMeasureAffectsParent(r2)
            if (r2 == 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    private final boolean getCanAffectParentInLookahead(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            boolean r0 = r2.getLookaheadMeasurePending$ui_release()
            if (r0 == 0) goto Le
            boolean r2 = r1.getMeasureAffectsParentLookahead(r2)
            if (r2 == 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    private final boolean getMeasureAffectsParent(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r3.getMeasuredByParent$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            if (r0 == r1) goto L1d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.AlignmentLinesOwner r3 = r3.getAlignmentLinesOwner$ui_release()
            androidx.compose.ui.node.AlignmentLines r3 = r3.getAlignmentLines()
            boolean r3 = r3.getRequired$ui_release()
            if (r3 == 0) goto L1b
            goto L1d
        L1b:
            r3 = 0
            goto L1e
        L1d:
            r3 = 1
        L1e:
            return r3
    }

    private final boolean getMeasureAffectsParentLookahead(androidx.compose.ui.node.LayoutNode r4) {
            r3 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r4.getMeasuredByParentInLookahead$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            r2 = 1
            if (r0 == r1) goto L21
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r4.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.AlignmentLinesOwner r4 = r4.getLookaheadAlignmentLinesOwner$ui_release()
            if (r4 == 0) goto L20
            androidx.compose.ui.node.AlignmentLines r4 = r4.getAlignmentLines()
            if (r4 == 0) goto L20
            boolean r4 = r4.getRequired$ui_release()
            if (r4 != r2) goto L20
            goto L21
        L20:
            r2 = 0
        L21:
            return r2
    }

    public static /* synthetic */ boolean measureAndLayout$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r0, kotlin.jvm.functions.Function0 r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            boolean r0 = r0.measureAndLayout(r1)
            return r0
    }

    private final boolean measurePending(androidx.compose.ui.node.LayoutNode r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L7
            boolean r1 = r1.getLookaheadMeasurePending$ui_release()
            goto Lb
        L7:
            boolean r1 = r1.getMeasurePending$ui_release()
        Lb:
            return r1
    }

    private final void onlyRemeasureIfScheduled(androidx.compose.ui.node.LayoutNode r2, boolean r3) {
            r1 = this;
            boolean r0 = r1.measurePending(r2, r3)
            if (r0 == 0) goto L12
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0 = r1.relayoutNodes
            boolean r0 = r0.contains(r2, r3)
            if (r0 == 0) goto L12
            r0 = 0
            r1.remeasureAndRelayoutIfNeeded(r2, r3, r0)
        L12:
            return
    }

    private final void performMeasureAndLayout(boolean r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Ld
            java.lang.String r0 = "performMeasureAndLayout called with unattached root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        Ld:
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            boolean r0 = r0.isPlaced()
            if (r0 != 0) goto L1a
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L1a:
            boolean r0 = r1.duringMeasureLayout
            if (r0 == 0) goto L23
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L23:
            androidx.compose.ui.unit.Constraints r0 = r1.rootConstraints
            if (r0 == 0) goto L4e
            r0 = 1
            r1.duringMeasureLayout = r0
            r1.duringFullMeasureLayoutPass = r2
            r2 = 0
            r3.invoke()     // Catch: java.lang.Throwable -> L42
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.duringMeasureLayout = r2
            r1.duringFullMeasureLayoutPass = r2
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r2 = r1.consistencyChecker
            if (r2 == 0) goto L4e
            r2.assertConsistent()
            goto L4e
        L42:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            r1.duringMeasureLayout = r2
            r1.duringFullMeasureLayoutPass = r2
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r3
        L4e:
            return
    }

    private final boolean remeasureAndRelayoutIfNeeded(androidx.compose.ui.node.LayoutNode r5, boolean r6, boolean r7) {
            r4 = this;
            boolean r0 = r5.isDeactivated()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r5.isPlaced()
            r2 = 1
            if (r0 != 0) goto L35
            boolean r0 = r5.isPlacedByParent()
            if (r0 != 0) goto L35
            boolean r0 = r4.getCanAffectParent(r5)
            if (r0 != 0) goto L35
            java.lang.Boolean r0 = r5.isPlacedInLookahead()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L35
            boolean r0 = r4.getCanAffectParentInLookahead(r5)
            if (r0 != 0) goto L35
            boolean r0 = r5.getAlignmentLinesRequired$ui_release()
            if (r0 == 0) goto Lad
        L35:
            androidx.compose.ui.node.LayoutNode r0 = r4.root
            if (r5 != r0) goto L3f
            androidx.compose.ui.unit.Constraints r0 = r4.rootConstraints
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L40
        L3f:
            r0 = 0
        L40:
            if (r6 == 0) goto L68
            boolean r6 = r5.getLookaheadMeasurePending$ui_release()
            if (r6 == 0) goto L4c
            boolean r1 = r4.m5362doLookaheadRemeasuresdFAvZA(r5, r0)
        L4c:
            if (r7 == 0) goto Laa
            if (r1 != 0) goto L56
            boolean r6 = r5.getLookaheadLayoutPending$ui_release()
            if (r6 == 0) goto Laa
        L56:
            java.lang.Boolean r6 = r5.isPlacedInLookahead()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto Laa
            r5.lookaheadReplace$ui_release()
            goto Laa
        L68:
            boolean r6 = r5.getMeasurePending$ui_release()
            if (r6 == 0) goto L73
            boolean r6 = r4.m5363doRemeasuresdFAvZA(r5, r0)
            goto L74
        L73:
            r6 = r1
        L74:
            if (r7 == 0) goto La9
            boolean r7 = r5.getLayoutPending$ui_release()
            if (r7 == 0) goto La9
            androidx.compose.ui.node.LayoutNode r7 = r4.root
            if (r5 == r7) goto L92
            androidx.compose.ui.node.LayoutNode r7 = r5.getParent$ui_release()
            if (r7 == 0) goto La9
            boolean r7 = r7.isPlaced()
            if (r7 != r2) goto La9
            boolean r7 = r5.isPlacedByParent()
            if (r7 == 0) goto La9
        L92:
            androidx.compose.ui.node.LayoutNode r7 = r4.root
            if (r5 != r7) goto L9a
            r5.place$ui_release(r1, r1)
            goto L9d
        L9a:
            r5.replace$ui_release()
        L9d:
            androidx.compose.ui.node.OnPositionedDispatcher r7 = r4.onPositionedDispatcher
            r7.onNodePositioned(r5)
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto La9
            r5.assertConsistent()
        La9:
            r1 = r6
        Laa:
            r4.drainPostponedMeasureRequests()
        Lad:
            return r1
    }

    static /* synthetic */ boolean remeasureAndRelayoutIfNeeded$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r1, androidx.compose.ui.node.LayoutNode r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            r0 = 1
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            boolean r1 = r1.remeasureAndRelayoutIfNeeded(r2, r3, r4)
            return r1
    }

    private final void remeasureLookaheadRootsInSubtree(androidx.compose.ui.node.LayoutNode r5) {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector r5 = r5.get_children$ui_release()
            int r0 = r5.getSize()
            if (r0 <= 0) goto L2b
            java.lang.Object[] r5 = r5.getContent()
            r1 = 0
        Lf:
            r2 = r5[r1]
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            boolean r3 = r4.getMeasureAffectsParent(r2)
            if (r3 == 0) goto L27
            boolean r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(r2)
            if (r3 == 0) goto L24
            r3 = 1
            r4.remeasureOnly(r2, r3)
            goto L27
        L24:
            r4.remeasureLookaheadRootsInSubtree(r2)
        L27:
            int r1 = r1 + 1
            if (r1 < r0) goto Lf
        L2b:
            return
    }

    private final void remeasureOnly(androidx.compose.ui.node.LayoutNode r2, boolean r3) {
            r1 = this;
            boolean r0 = r2.isDeactivated()
            if (r0 == 0) goto L7
            return
        L7:
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            if (r2 != r0) goto L11
            androidx.compose.ui.unit.Constraints r0 = r1.rootConstraints
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L12
        L11:
            r0 = 0
        L12:
            if (r3 == 0) goto L18
            r1.m5362doLookaheadRemeasuresdFAvZA(r2, r0)
            goto L1b
        L18:
            r1.m5363doRemeasuresdFAvZA(r2, r0)
        L1b:
            return
    }

    public static /* synthetic */ boolean requestLookaheadRelayout$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            boolean r0 = r0.requestLookaheadRelayout(r1, r2)
            return r0
    }

    public static /* synthetic */ boolean requestLookaheadRemeasure$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            boolean r0 = r0.requestLookaheadRemeasure(r1, r2)
            return r0
    }

    public static /* synthetic */ boolean requestRelayout$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            boolean r0 = r0.requestRelayout(r1, r2)
            return r0
    }

    public static /* synthetic */ boolean requestRemeasure$default(androidx.compose.ui.node.MeasureAndLayoutDelegate r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            boolean r0 = r0.requestRemeasure(r1, r2)
            return r0
    }

    public final void dispatchOnPositionedCallbacks(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L9
            androidx.compose.ui.node.OnPositionedDispatcher r2 = r1.onPositionedDispatcher
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            r2.onRootNodePositioned(r0)
        L9:
            androidx.compose.ui.node.OnPositionedDispatcher r2 = r1.onPositionedDispatcher
            r2.dispatch()
            return
    }

    public final void forceMeasureTheSubtree(androidx.compose.ui.node.LayoutNode r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0 = r1.relayoutNodes
            boolean r0 = r0.isEmpty(r3)
            if (r0 == 0) goto L9
            return
        L9:
            boolean r0 = r1.duringMeasureLayout
            if (r0 != 0) goto L12
            java.lang.String r0 = "forceMeasureTheSubtree should be executed during the measureAndLayout pass"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L12:
            boolean r0 = r1.measurePending(r2, r3)
            if (r0 == 0) goto L1d
            java.lang.String r0 = "node not yet measured"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L1d:
            r1.forceMeasureTheSubtreeInternal(r2, r3)
            return
    }

    public final boolean getHasPendingMeasureOrLayout() {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0 = r1.relayoutNodes
            boolean r0 = r0.isNotEmpty()
            return r0
    }

    public final boolean getHasPendingOnPositionedCallbacks() {
            r1 = this;
            androidx.compose.ui.node.OnPositionedDispatcher r0 = r1.onPositionedDispatcher
            boolean r0 = r0.isNotEmpty()
            return r0
    }

    public final long getMeasureIteration() {
            r2 = this;
            boolean r0 = r2.duringMeasureLayout
            if (r0 != 0) goto L9
            java.lang.String r0 = "measureIteration should be only used during the measure/layout pass"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L9:
            long r0 = r2.measureIteration
            return r0
    }

    public final boolean measureAndLayout(kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
            r11 = this;
            androidx.compose.ui.node.LayoutNode r0 = r11.root
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Ld
            java.lang.String r0 = "performMeasureAndLayout called with unattached root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        Ld:
            androidx.compose.ui.node.LayoutNode r0 = r11.root
            boolean r0 = r0.isPlaced()
            if (r0 != 0) goto L1a
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L1a:
            boolean r0 = r11.duringMeasureLayout
            if (r0 == 0) goto L23
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L23:
            androidx.compose.ui.unit.Constraints r0 = r11.rootConstraints
            r1 = 0
            if (r0 == 0) goto L85
            r0 = 1
            r11.duringMeasureLayout = r0
            r11.duringFullMeasureLayoutPass = r0
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r2 = r11.relayoutNodes     // Catch: java.lang.Throwable -> L7f
            boolean r2 = r2.isNotEmpty()     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L71
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r2 = r11.relayoutNodes     // Catch: java.lang.Throwable -> L7f
            r3 = r1
        L38:
            boolean r4 = r2.isNotEmpty()     // Catch: java.lang.Throwable -> L7f
            if (r4 == 0) goto L6b
            androidx.compose.ui.node.DepthSortedSet r4 = androidx.compose.ui.node.DepthSortedSetsForDifferentPasses.access$getLookaheadSet$p(r2)     // Catch: java.lang.Throwable -> L7f
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L7f
            r7 = r4 ^ 1
            if (r4 != 0) goto L53
            androidx.compose.ui.node.DepthSortedSet r4 = androidx.compose.ui.node.DepthSortedSetsForDifferentPasses.access$getLookaheadSet$p(r2)     // Catch: java.lang.Throwable -> L7f
        L4e:
            androidx.compose.ui.node.LayoutNode r4 = r4.pop()     // Catch: java.lang.Throwable -> L7f
            goto L58
        L53:
            androidx.compose.ui.node.DepthSortedSet r4 = androidx.compose.ui.node.DepthSortedSetsForDifferentPasses.access$getSet$p(r2)     // Catch: java.lang.Throwable -> L7f
            goto L4e
        L58:
            r9 = 4
            r10 = 0
            r8 = 0
            r5 = r11
            r6 = r4
            boolean r5 = remeasureAndRelayoutIfNeeded$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L7f
            androidx.compose.ui.node.LayoutNode r6 = access$getRoot$p(r11)     // Catch: java.lang.Throwable -> L7f
            if (r4 != r6) goto L38
            if (r5 == 0) goto L38
            r3 = r0
            goto L38
        L6b:
            if (r12 == 0) goto L72
            r12.invoke()     // Catch: java.lang.Throwable -> L7f
            goto L72
        L71:
            r3 = r1
        L72:
            r11.duringMeasureLayout = r1
            r11.duringFullMeasureLayoutPass = r1
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r12 = r11.consistencyChecker
            if (r12 == 0) goto L7d
            r12.assertConsistent()
        L7d:
            r1 = r3
            goto L85
        L7f:
            r12 = move-exception
            r11.duringMeasureLayout = r1
            r11.duringFullMeasureLayoutPass = r1
            throw r12
        L85:
            r11.callOnLayoutCompletedListeners()
            return r1
    }

    /* renamed from: measureAndLayout-0kLqBqw  reason: not valid java name */
    public final void m5364measureAndLayout0kLqBqw(androidx.compose.ui.node.LayoutNode r4, long r5) {
            r3 = this;
            boolean r0 = r4.isDeactivated()
            if (r0 == 0) goto L7
            return
        L7:
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L14
            java.lang.String r0 = "measureAndLayout called on root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L14:
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L21
            java.lang.String r0 = "performMeasureAndLayout called with unattached root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L21:
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            boolean r0 = r0.isPlaced()
            if (r0 != 0) goto L2e
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L2e:
            boolean r0 = r3.duringMeasureLayout
            if (r0 == 0) goto L37
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L37:
            androidx.compose.ui.unit.Constraints r0 = r3.rootConstraints
            if (r0 == 0) goto L9a
            r0 = 1
            r3.duringMeasureLayout = r0
            r1 = 0
            r3.duringFullMeasureLayoutPass = r1
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r2 = r3.relayoutNodes     // Catch: java.lang.Throwable -> L94
            r2.remove(r4)     // Catch: java.lang.Throwable -> L94
            androidx.compose.ui.unit.Constraints r2 = androidx.compose.ui.unit.Constraints.m6240boximpl(r5)     // Catch: java.lang.Throwable -> L94
            boolean r2 = r3.m5362doLookaheadRemeasuresdFAvZA(r4, r2)     // Catch: java.lang.Throwable -> L94
            if (r2 != 0) goto L56
            boolean r2 = r4.getLookaheadLayoutPending$ui_release()     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto L67
        L56:
            java.lang.Boolean r2 = r4.isPlacedInLookahead()     // Catch: java.lang.Throwable -> L94
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L94
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L67
            r4.lookaheadReplace$ui_release()     // Catch: java.lang.Throwable -> L94
        L67:
            r3.ensureSubtreeLookaheadReplaced(r4)     // Catch: java.lang.Throwable -> L94
            androidx.compose.ui.unit.Constraints r5 = androidx.compose.ui.unit.Constraints.m6240boximpl(r5)     // Catch: java.lang.Throwable -> L94
            r3.m5363doRemeasuresdFAvZA(r4, r5)     // Catch: java.lang.Throwable -> L94
            boolean r5 = r4.getLayoutPending$ui_release()     // Catch: java.lang.Throwable -> L94
            if (r5 == 0) goto L85
            boolean r5 = r4.isPlaced()     // Catch: java.lang.Throwable -> L94
            if (r5 == 0) goto L85
            r4.replace$ui_release()     // Catch: java.lang.Throwable -> L94
            androidx.compose.ui.node.OnPositionedDispatcher r5 = r3.onPositionedDispatcher     // Catch: java.lang.Throwable -> L94
            r5.onNodePositioned(r4)     // Catch: java.lang.Throwable -> L94
        L85:
            r3.drainPostponedMeasureRequests()     // Catch: java.lang.Throwable -> L94
            r3.duringMeasureLayout = r1
            r3.duringFullMeasureLayoutPass = r1
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r4 = r3.consistencyChecker
            if (r4 == 0) goto L9a
            r4.assertConsistent()
            goto L9a
        L94:
            r4 = move-exception
            r3.duringMeasureLayout = r1
            r3.duringFullMeasureLayoutPass = r1
            throw r4
        L9a:
            r3.callOnLayoutCompletedListeners()
            return
    }

    public final void measureOnly() {
            r3 = this;
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0 = r3.relayoutNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L67
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L15
            java.lang.String r0 = "performMeasureAndLayout called with unattached root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L15:
            androidx.compose.ui.node.LayoutNode r0 = r3.root
            boolean r0 = r0.isPlaced()
            if (r0 != 0) goto L22
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L22:
            boolean r0 = r3.duringMeasureLayout
            if (r0 == 0) goto L2b
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L2b:
            androidx.compose.ui.unit.Constraints r0 = r3.rootConstraints
            if (r0 == 0) goto L67
            r0 = 1
            r3.duringMeasureLayout = r0
            r1 = 0
            r3.duringFullMeasureLayoutPass = r1
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r2 = r3.relayoutNodes     // Catch: java.lang.Throwable -> L61
            boolean r2 = r2.isEmpty(r0)     // Catch: java.lang.Throwable -> L61
            if (r2 != 0) goto L50
            androidx.compose.ui.node.LayoutNode r2 = r3.root     // Catch: java.lang.Throwable -> L61
            androidx.compose.ui.node.LayoutNode r2 = r2.getLookaheadRoot$ui_release()     // Catch: java.lang.Throwable -> L61
            if (r2 == 0) goto L4b
            androidx.compose.ui.node.LayoutNode r2 = r3.root     // Catch: java.lang.Throwable -> L61
            r3.remeasureOnly(r2, r0)     // Catch: java.lang.Throwable -> L61
            goto L50
        L4b:
            androidx.compose.ui.node.LayoutNode r0 = r3.root     // Catch: java.lang.Throwable -> L61
            r3.remeasureLookaheadRootsInSubtree(r0)     // Catch: java.lang.Throwable -> L61
        L50:
            androidx.compose.ui.node.LayoutNode r0 = r3.root     // Catch: java.lang.Throwable -> L61
            r3.remeasureOnly(r0, r1)     // Catch: java.lang.Throwable -> L61
            r3.duringMeasureLayout = r1
            r3.duringFullMeasureLayoutPass = r1
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r0 = r3.consistencyChecker
            if (r0 == 0) goto L67
            r0.assertConsistent()
            goto L67
        L61:
            r0 = move-exception
            r3.duringMeasureLayout = r1
            r3.duringFullMeasureLayoutPass = r1
            throw r0
        L67:
            return
    }

    public final void onNodeDetached(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0 = r1.relayoutNodes
            r0.remove(r2)
            androidx.compose.ui.node.OnPositionedDispatcher r0 = r1.onPositionedDispatcher
            r0.remove(r2)
            return
    }

    public final void registerOnLayoutCompletedListener(androidx.compose.ui.node.Owner.OnLayoutCompletedListener r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.Owner$OnLayoutCompletedListener> r0 = r1.onLayoutCompletedListeners
            r0.add(r2)
            return
    }

    public final boolean requestLookaheadRelayout(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
            r4 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r5.getLayoutState$ui_release()
            int[] r1 = androidx.compose.ui.node.MeasureAndLayoutDelegate.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L94
            r3 = 2
            if (r0 == r3) goto L23
            r3 = 3
            if (r0 == r3) goto L94
            r3 = 4
            if (r0 == r3) goto L23
            r3 = 5
            if (r0 != r3) goto L1d
            goto L23
        L1d:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L23:
            boolean r0 = r5.getLookaheadMeasurePending$ui_release()
            if (r0 != 0) goto L2f
            boolean r0 = r5.getLookaheadLayoutPending$ui_release()
            if (r0 == 0) goto L3a
        L2f:
            if (r6 != 0) goto L3a
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto L9b
            r5.assertConsistent()
            goto L9b
        L3a:
            r5.markLookaheadLayoutPending$ui_release()
            r5.markLayoutPending$ui_release()
            boolean r6 = r5.isDeactivated()
            if (r6 == 0) goto L47
            goto L9b
        L47:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui_release()
            java.lang.Boolean r0 = r5.isPlacedInLookahead()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L71
            if (r6 == 0) goto L62
            boolean r0 = r6.getLookaheadMeasurePending$ui_release()
            if (r0 != r2) goto L62
            goto L71
        L62:
            if (r6 == 0) goto L6b
            boolean r0 = r6.getLookaheadLayoutPending$ui_release()
            if (r0 != r2) goto L6b
            goto L71
        L6b:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            r6.add(r5, r2)
            goto L8e
        L71:
            boolean r0 = r5.isPlaced()
            if (r0 == 0) goto L8e
            if (r6 == 0) goto L80
            boolean r0 = r6.getLayoutPending$ui_release()
            if (r0 != r2) goto L80
            goto L8e
        L80:
            if (r6 == 0) goto L89
            boolean r6 = r6.getMeasurePending$ui_release()
            if (r6 != r2) goto L89
            goto L8e
        L89:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            r6.add(r5, r1)
        L8e:
            boolean r5 = r4.duringFullMeasureLayoutPass
            if (r5 != 0) goto L9b
            r1 = r2
            goto L9b
        L94:
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto L9b
            r5.assertConsistent()
        L9b:
            return r1
    }

    public final boolean requestLookaheadRemeasure(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
            r4 = this;
            androidx.compose.ui.node.LayoutNode r0 = r5.getLookaheadRoot$ui_release()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L12
            java.lang.String r0 = "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L12:
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r5.getLayoutState$ui_release()
            int[] r3 = androidx.compose.ui.node.MeasureAndLayoutDelegate.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r3[r0]
            if (r0 == r2) goto La4
            r3 = 2
            if (r0 == r3) goto L93
            r3 = 3
            if (r0 == r3) goto L93
            r3 = 4
            if (r0 == r3) goto L93
            r3 = 5
            if (r0 != r3) goto L8d
            boolean r0 = r5.getLookaheadMeasurePending$ui_release()
            if (r0 == 0) goto L36
            if (r6 != 0) goto L36
            goto La4
        L36:
            r5.markLookaheadMeasurePending$ui_release()
            r5.markMeasurePending$ui_release()
            boolean r6 = r5.isDeactivated()
            if (r6 == 0) goto L43
            goto La4
        L43:
            java.lang.Boolean r6 = r5.isPlacedInLookahead()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 != 0) goto L57
            boolean r6 = r4.getCanAffectParentInLookahead(r5)
            if (r6 == 0) goto L63
        L57:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui_release()
            if (r6 == 0) goto L82
            boolean r6 = r6.getLookaheadMeasurePending$ui_release()
            if (r6 != r2) goto L82
        L63:
            boolean r6 = r5.isPlaced()
            if (r6 != 0) goto L6f
            boolean r6 = r4.getCanAffectParent(r5)
            if (r6 == 0) goto L87
        L6f:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui_release()
            if (r6 == 0) goto L7c
            boolean r6 = r6.getMeasurePending$ui_release()
            if (r6 != r2) goto L7c
            goto L87
        L7c:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            r6.add(r5, r1)
            goto L87
        L82:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            r6.add(r5, r2)
        L87:
            boolean r5 = r4.duringFullMeasureLayoutPass
            if (r5 != 0) goto La4
            r1 = r2
            goto La4
        L8d:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L93:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r0 = r4.postponedMeasureRequests
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r3 = new androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest
            r3.<init>(r5, r2, r6)
            r0.add(r3)
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto La4
            r5.assertConsistent()
        La4:
            return r1
    }

    public final void requestOnPositionedCallback(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.ui.node.OnPositionedDispatcher r0 = r1.onPositionedDispatcher
            r0.onNodePositioned(r2)
            return
    }

    public final boolean requestRelayout(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
            r4 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r5.getLayoutState$ui_release()
            int[] r1 = androidx.compose.ui.node.MeasureAndLayoutDelegate.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L72
            r3 = 2
            if (r0 == r3) goto L72
            r3 = 3
            if (r0 == r3) goto L72
            r3 = 4
            if (r0 == r3) goto L72
            r3 = 5
            if (r0 != r3) goto L6c
            if (r6 != 0) goto L3c
            boolean r6 = r5.isPlaced()
            boolean r0 = r5.isPlacedByParent()
            if (r6 != r0) goto L3c
            boolean r6 = r5.getMeasurePending$ui_release()
            if (r6 != 0) goto L34
            boolean r6 = r5.getLayoutPending$ui_release()
            if (r6 == 0) goto L3c
        L34:
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto L79
            r5.assertConsistent()
            goto L79
        L3c:
            r5.markLayoutPending$ui_release()
            boolean r6 = r5.isDeactivated()
            if (r6 == 0) goto L46
            goto L79
        L46:
            boolean r6 = r5.isPlacedByParent()
            if (r6 == 0) goto L79
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui_release()
            if (r6 == 0) goto L59
            boolean r0 = r6.getLayoutPending$ui_release()
            if (r0 != r1) goto L59
            goto L67
        L59:
            if (r6 == 0) goto L62
            boolean r6 = r6.getMeasurePending$ui_release()
            if (r6 != r1) goto L62
            goto L67
        L62:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            r6.add(r5, r2)
        L67:
            boolean r5 = r4.duringFullMeasureLayoutPass
            if (r5 != 0) goto L79
            goto L7a
        L6c:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L72:
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto L79
            r5.assertConsistent()
        L79:
            r1 = r2
        L7a:
            return r1
    }

    public final boolean requestRemeasure(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
            r4 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r5.getLayoutState$ui_release()
            int[] r1 = androidx.compose.ui.node.MeasureAndLayoutDelegate.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L69
            r3 = 2
            if (r0 == r3) goto L69
            r3 = 3
            if (r0 == r3) goto L58
            r3 = 4
            if (r0 == r3) goto L58
            r3 = 5
            if (r0 != r3) goto L52
            boolean r0 = r5.getMeasurePending$ui_release()
            if (r0 == 0) goto L25
            if (r6 != 0) goto L25
            goto L69
        L25:
            r5.markMeasurePending$ui_release()
            boolean r6 = r5.isDeactivated()
            if (r6 == 0) goto L2f
            goto L69
        L2f:
            boolean r6 = r5.isPlaced()
            if (r6 != 0) goto L3b
            boolean r6 = r4.getCanAffectParent(r5)
            if (r6 == 0) goto L69
        L3b:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui_release()
            if (r6 == 0) goto L48
            boolean r6 = r6.getMeasurePending$ui_release()
            if (r6 != r1) goto L48
            goto L4d
        L48:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            r6.add(r5, r2)
        L4d:
            boolean r5 = r4.duringFullMeasureLayoutPass
            if (r5 != 0) goto L69
            goto L6a
        L52:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L58:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r0 = r4.postponedMeasureRequests
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r1 = new androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest
            r1.<init>(r5, r2, r6)
            r0.add(r1)
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r5 = r4.consistencyChecker
            if (r5 == 0) goto L69
            r5.assertConsistent()
        L69:
            r1 = r2
        L6a:
            return r1
    }

    /* renamed from: updateRootConstraints-BRTryo0  reason: not valid java name */
    public final void m5365updateRootConstraintsBRTryo0(long r5) {
            r4 = this;
            androidx.compose.ui.unit.Constraints r0 = r4.rootConstraints
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lf
        L7:
            long r2 = r0.m6258unboximpl()
            boolean r0 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r2, r5)
        Lf:
            if (r0 != 0) goto L41
            boolean r0 = r4.duringMeasureLayout
            if (r0 == 0) goto L1b
            java.lang.String r0 = "updateRootConstraints called while measuring"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L1b:
            androidx.compose.ui.unit.Constraints r5 = androidx.compose.ui.unit.Constraints.m6240boximpl(r5)
            r4.rootConstraints = r5
            androidx.compose.ui.node.LayoutNode r5 = r4.root
            androidx.compose.ui.node.LayoutNode r5 = r5.getLookaheadRoot$ui_release()
            if (r5 == 0) goto L2e
            androidx.compose.ui.node.LayoutNode r5 = r4.root
            r5.markLookaheadMeasurePending$ui_release()
        L2e:
            androidx.compose.ui.node.LayoutNode r5 = r4.root
            r5.markMeasurePending$ui_release()
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r5 = r4.relayoutNodes
            androidx.compose.ui.node.LayoutNode r6 = r4.root
            androidx.compose.ui.node.LayoutNode r0 = r6.getLookaheadRoot$ui_release()
            if (r0 == 0) goto L3e
            r1 = 1
        L3e:
            r5.add(r6, r1)
        L41:
            return
    }
}
