package androidx.compose.ui.focus;
/* compiled from: OneDimensionalFocusSearch.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"Landroidx/compose/ui/focus/FocusableChildrenComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Comparator;", "()V", "compare", "", "a", "b", "pathFromRoot", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusableChildrenComparator implements java.util.Comparator<androidx.compose.ui.focus.FocusTargetNode> {
    public static final androidx.compose.ui.focus.FocusableChildrenComparator INSTANCE = null;

    static {
            androidx.compose.ui.focus.FocusableChildrenComparator r0 = new androidx.compose.ui.focus.FocusableChildrenComparator
            r0.<init>()
            androidx.compose.ui.focus.FocusableChildrenComparator.INSTANCE = r0
            return
    }

    private FocusableChildrenComparator() {
            r0 = this;
            r0.<init>()
            return
    }

    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> pathFromRoot(androidx.compose.ui.node.LayoutNode r4) {
            r3 = this;
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.node.LayoutNode[] r1 = new androidx.compose.ui.node.LayoutNode[r1]
            r2 = 0
            r0.<init>(r1, r2)
        La:
            if (r4 == 0) goto L14
            r0.add(r2, r4)
            androidx.compose.ui.node.LayoutNode r4 = r4.getParent$ui_release()
            goto La
        L14:
            return r0
    }

    /* renamed from: compare  reason: avoid collision after fix types in other method */
    public int compare2(androidx.compose.ui.focus.FocusTargetNode r5, androidx.compose.ui.focus.FocusTargetNode r6) {
            r4 = this;
            boolean r0 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r5)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L7a
            boolean r0 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r6)
            if (r0 != 0) goto Lf
            goto L7a
        Lf:
            androidx.compose.ui.node.DelegatableNode r5 = (androidx.compose.ui.node.DelegatableNode) r5
            androidx.compose.ui.node.LayoutNode r5 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r5)
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.LayoutNode r6 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r6)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r0 == 0) goto L22
            return r1
        L22:
            androidx.compose.runtime.collection.MutableVector r5 = r4.pathFromRoot(r5)
            androidx.compose.runtime.collection.MutableVector r6 = r4.pathFromRoot(r6)
            int r0 = r5.getSize()
            int r0 = r0 - r2
            int r3 = r6.getSize()
            int r3 = r3 - r2
            int r0 = java.lang.Math.min(r0, r3)
            if (r0 < 0) goto L6e
        L3a:
            java.lang.Object[] r2 = r5.getContent()
            r2 = r2[r1]
            java.lang.Object[] r3 = r6.getContent()
            r3 = r3[r1]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L69
            java.lang.Object[] r5 = r5.getContent()
            r5 = r5[r1]
            androidx.compose.ui.node.LayoutNode r5 = (androidx.compose.ui.node.LayoutNode) r5
            int r5 = r5.getPlaceOrder$ui_release()
            java.lang.Object[] r6 = r6.getContent()
            r6 = r6[r1]
            androidx.compose.ui.node.LayoutNode r6 = (androidx.compose.ui.node.LayoutNode) r6
            int r6 = r6.getPlaceOrder$ui_release()
            int r5 = kotlin.jvm.internal.Intrinsics.compare(r5, r6)
            return r5
        L69:
            if (r1 == r0) goto L6e
            int r1 = r1 + 1
            goto L3a
        L6e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Could not find a common ancestor between the two FocusModifiers."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7a:
            boolean r5 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r5)
            if (r5 == 0) goto L82
            r5 = -1
            return r5
        L82:
            boolean r5 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r6)
            if (r5 == 0) goto L89
            return r2
        L89:
            return r1
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(androidx.compose.ui.focus.FocusTargetNode r1, androidx.compose.ui.focus.FocusTargetNode r2) {
            r0 = this;
            androidx.compose.ui.focus.FocusTargetNode r1 = (androidx.compose.ui.focus.FocusTargetNode) r1
            androidx.compose.ui.focus.FocusTargetNode r2 = (androidx.compose.ui.focus.FocusTargetNode) r2
            int r1 = r0.compare2(r1, r2)
            return r1
    }
}
