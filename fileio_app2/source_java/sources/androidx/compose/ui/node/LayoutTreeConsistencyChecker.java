package androidx.compose.ui.node;
/* compiled from: LayoutTreeConsistencyChecker.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\f\u0010\u0012\u001a\u00020\r*\u00020\u0003H\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "", "root", "Landroidx/compose/ui/node/LayoutNode;", "relayoutNodes", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "postponedMeasureRequests", "", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;Ljava/util/List;)V", "assertConsistent", "", "isTreeConsistent", "", "node", "logTree", "", "nodeToString", "consistentLayoutState", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutTreeConsistencyChecker {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest> postponedMeasureRequests;
    private final androidx.compose.ui.node.DepthSortedSetsForDifferentPasses relayoutNodes;
    private final androidx.compose.ui.node.LayoutNode root;

    static {
            return
    }

    public LayoutTreeConsistencyChecker(androidx.compose.ui.node.LayoutNode r1, androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r2, java.util.List<androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest> r3) {
            r0 = this;
            r0.<init>()
            r0.root = r1
            r0.relayoutNodes = r2
            r0.postponedMeasureRequests = r3
            return
    }

    private final boolean consistentLayoutState(androidx.compose.ui.node.LayoutNode r12) {
            r11 = this;
            androidx.compose.ui.node.LayoutNode r0 = r12.getParent$ui_release()
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.compose.ui.node.LayoutNode$LayoutState r2 = r0.getLayoutState$ui_release()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            boolean r3 = r12.isPlaced()
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L26
            int r3 = r12.getPlaceOrder$ui_release()
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r6) goto La8
            if (r0 == 0) goto La8
            boolean r3 = r0.isPlaced()
            if (r3 != r5) goto La8
        L26:
            boolean r3 = r12.getMeasurePending$ui_release()
            if (r3 == 0) goto L54
            java.util.List<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r3 = r11.postponedMeasureRequests
            int r6 = r3.size()
            r7 = r4
        L33:
            if (r7 >= r6) goto L50
            java.lang.Object r8 = r3.get(r7)
            r9 = r8
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r9 = (androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest) r9
            androidx.compose.ui.node.LayoutNode r10 = r9.getNode()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 == 0) goto L4d
            boolean r9 = r9.isLookahead()
            if (r9 != 0) goto L4d
            goto L51
        L4d:
            int r7 = r7 + 1
            goto L33
        L50:
            r8 = r1
        L51:
            if (r8 == 0) goto L54
            return r5
        L54:
            boolean r3 = r12.getMeasurePending$ui_release()
            if (r3 == 0) goto L82
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r1 = r11.relayoutNodes
            boolean r1 = r1.contains(r12)
            if (r1 != 0) goto L80
            androidx.compose.ui.node.LayoutNode$LayoutState r12 = r12.getLayoutState$ui_release()
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
            if (r12 == r1) goto L80
            if (r0 == 0) goto L73
            boolean r12 = r0.getMeasurePending$ui_release()
            if (r12 != r5) goto L73
            goto L80
        L73:
            if (r0 == 0) goto L7c
            boolean r12 = r0.getLookaheadMeasurePending$ui_release()
            if (r12 != r5) goto L7c
            goto L80
        L7c:
            androidx.compose.ui.node.LayoutNode$LayoutState r12 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
            if (r2 != r12) goto L81
        L80:
            r4 = r5
        L81:
            return r4
        L82:
            boolean r3 = r12.getLayoutPending$ui_release()
            if (r3 == 0) goto La8
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r1 = r11.relayoutNodes
            boolean r12 = r1.contains(r12)
            if (r12 != 0) goto La6
            if (r0 == 0) goto La6
            boolean r12 = r0.getMeasurePending$ui_release()
            if (r12 != 0) goto La6
            boolean r12 = r0.getLayoutPending$ui_release()
            if (r12 != 0) goto La6
            androidx.compose.ui.node.LayoutNode$LayoutState r12 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
            if (r2 == r12) goto La6
            androidx.compose.ui.node.LayoutNode$LayoutState r12 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
            if (r2 != r12) goto La7
        La6:
            r4 = r5
        La7:
            return r4
        La8:
            java.lang.Boolean r3 = r12.isPlacedInLookahead()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 == 0) goto L149
            boolean r3 = r12.getLookaheadMeasurePending$ui_release()
            if (r3 == 0) goto Le4
            java.util.List<androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest> r3 = r11.postponedMeasureRequests
            int r6 = r3.size()
            r7 = r4
        Lc3:
            if (r7 >= r6) goto Le1
            java.lang.Object r8 = r3.get(r7)
            r9 = r8
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r9 = (androidx.compose.ui.node.MeasureAndLayoutDelegate.PostponedRequest) r9
            androidx.compose.ui.node.LayoutNode r10 = r9.getNode()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 == 0) goto Lde
            boolean r9 = r9.isLookahead()
            if (r9 == 0) goto Lde
            r1 = r8
            goto Le1
        Lde:
            int r7 = r7 + 1
            goto Lc3
        Le1:
            if (r1 == 0) goto Le4
            return r5
        Le4:
            boolean r1 = r12.getLookaheadMeasurePending$ui_release()
            if (r1 == 0) goto L113
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r1 = r11.relayoutNodes
            boolean r1 = r1.contains(r12, r5)
            if (r1 != 0) goto L111
            if (r0 == 0) goto Lfb
            boolean r1 = r0.getLookaheadMeasurePending$ui_release()
            if (r1 != r5) goto Lfb
            goto L111
        Lfb:
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
            if (r2 == r1) goto L111
            if (r0 == 0) goto L112
            boolean r0 = r0.getMeasurePending$ui_release()
            if (r0 != r5) goto L112
            androidx.compose.ui.node.LayoutNode r0 = r12.getLookaheadRoot$ui_release()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
            if (r12 == 0) goto L112
        L111:
            r4 = r5
        L112:
            return r4
        L113:
            boolean r1 = r12.getLookaheadLayoutPending$ui_release()
            if (r1 == 0) goto L149
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r1 = r11.relayoutNodes
            boolean r1 = r1.contains(r12, r5)
            if (r1 != 0) goto L147
            if (r0 == 0) goto L147
            boolean r1 = r0.getLookaheadMeasurePending$ui_release()
            if (r1 != 0) goto L147
            boolean r1 = r0.getLookaheadLayoutPending$ui_release()
            if (r1 != 0) goto L147
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
            if (r2 == r1) goto L147
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
            if (r2 == r1) goto L147
            boolean r0 = r0.getLayoutPending$ui_release()
            if (r0 == 0) goto L148
            androidx.compose.ui.node.LayoutNode r0 = r12.getLookaheadRoot$ui_release()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
            if (r12 == 0) goto L148
        L147:
            r4 = r5
        L148:
            return r4
        L149:
            return r5
    }

    private final boolean isTreeConsistent(androidx.compose.ui.node.LayoutNode r5) {
            r4 = this;
            boolean r0 = r4.consistentLayoutState(r5)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.util.List r5 = r5.getChildren$ui_release()
            int r0 = r5.size()
            r2 = r1
        L11:
            if (r2 >= r0) goto L23
            java.lang.Object r3 = r5.get(r2)
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            boolean r3 = r4.isTreeConsistent(r3)
            if (r3 != 0) goto L20
            return r1
        L20:
            int r2 = r2 + 1
            goto L11
        L23:
            r5 = 1
            return r5
    }

    private final java.lang.String logTree() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Tree state:"
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = "append(value)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r2 = 10
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "append('\\n')"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            androidx.compose.ui.node.LayoutNode r1 = r3.root
            r2 = 0
            logTree$printSubTree(r3, r0, r1, r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    private static final void logTree$printSubTree(androidx.compose.ui.node.LayoutTreeConsistencyChecker r4, java.lang.StringBuilder r5, androidx.compose.ui.node.LayoutNode r6, int r7) {
            java.lang.String r0 = r4.nodeToString(r6)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            r2 = 0
            if (r1 <= 0) goto L2f
            r1 = r2
        Lf:
            if (r1 >= r7) goto L19
            java.lang.String r3 = ".."
            r5.append(r3)
            int r1 = r1 + 1
            goto Lf
        L19:
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.String r1 = "append(value)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = 10
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "append('\\n')"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r7 = r7 + 1
        L2f:
            java.util.List r6 = r6.getChildren$ui_release()
            int r0 = r6.size()
        L37:
            if (r2 >= r0) goto L45
            java.lang.Object r1 = r6.get(r2)
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            logTree$printSubTree(r4, r5, r1, r7)
            int r2 = r2 + 1
            goto L37
        L45:
            return
    }

    private final java.lang.String nodeToString(androidx.compose.ui.node.LayoutNode r5) {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "["
            r1.<init>(r2)
            androidx.compose.ui.node.LayoutNode$LayoutState r2 = r5.getLayoutState$ui_release()
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 93
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            boolean r1 = r5.isPlaced()
            if (r1 != 0) goto L2f
            java.lang.String r1 = "[!isPlaced]"
            r0.append(r1)
        L2f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "[measuredByParent="
            r1.<init>(r3)
            androidx.compose.ui.node.LayoutNode$UsageByParent r3 = r5.getMeasuredByParent$ui_release()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            boolean r5 = r4.consistentLayoutState(r5)
            if (r5 != 0) goto L54
            java.lang.String r5 = "[INCONSISTENT]"
            r0.append(r5)
        L54:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public final void assertConsistent() {
            r2 = this;
            androidx.compose.ui.node.LayoutNode r0 = r2.root
            boolean r0 = r2.isTreeConsistent(r0)
            if (r0 == 0) goto L9
            return
        L9:
            java.lang.String r0 = r2.logTree()
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Inconsistency found!"
            r0.<init>(r1)
            throw r0
    }
}
