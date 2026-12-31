package androidx.compose.ui.node;
/* compiled from: MeasureScopeWithLayoutNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"getChildrenOfVirtualChildren", "", "Landroidx/compose/ui/layout/Measurable;", "scope", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "isInLookaheadPass", "", "Landroidx/compose/ui/node/LayoutNode;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MeasureScopeWithLayoutNodeKt {

    /* compiled from: MeasureScopeWithLayoutNode.kt */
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
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring     // Catch: java.lang.NoSuchFieldError -> L22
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
                androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final java.util.List<java.util.List<androidx.compose.ui.layout.Measurable>> getChildrenOfVirtualChildren(androidx.compose.ui.layout.IntrinsicMeasureScope r6) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            androidx.compose.ui.node.MeasureScopeWithLayoutNode r6 = (androidx.compose.ui.node.MeasureScopeWithLayoutNode) r6
            androidx.compose.ui.node.LayoutNode r6 = r6.getLayoutNode()
            boolean r0 = isInLookaheadPass(r6)
            java.util.List r6 = r6.getFoldedChildren$ui_release()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r6.size()
            r1.<init>(r2)
            int r2 = r6.size()
            r3 = 0
        L21:
            if (r3 >= r2) goto L3d
            java.lang.Object r4 = r6.get(r3)
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            if (r0 == 0) goto L33
            java.util.List r4 = r4.getChildLookaheadMeasurables$ui_release()
            goto L37
        L33:
            java.util.List r4 = r4.getChildMeasurables$ui_release()
        L37:
            r5.add(r4)
            int r3 = r3 + 1
            goto L21
        L3d:
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    private static final boolean isInLookaheadPass(androidx.compose.ui.node.LayoutNode r3) {
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r3.getLayoutState$ui_release()
            int[] r1 = androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L39
            r2 = 2
            if (r0 == r2) goto L39
            r1 = 3
            if (r0 == r1) goto L38
            r1 = 4
            if (r0 == r1) goto L38
            r1 = 5
            if (r0 != r1) goto L32
            androidx.compose.ui.node.LayoutNode r3 = r3.getParent$ui_release()
            if (r3 == 0) goto L26
            boolean r1 = isInLookaheadPass(r3)
            goto L39
        L26:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "no parent for idle node"
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
        L32:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L38:
            r1 = 0
        L39:
            return r1
    }
}
