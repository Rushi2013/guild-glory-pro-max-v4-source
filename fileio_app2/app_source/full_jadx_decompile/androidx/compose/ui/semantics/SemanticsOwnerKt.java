package androidx.compose.ui.semantics;
/* compiled from: SemanticsOwner.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u001a,\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b*\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¨\u0006\u000b"}, d2 = {"getAllSemanticsNodes", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "Landroidx/compose/ui/semantics/SemanticsOwner;", "mergingEnabled", "", "skipDeactivatedNodes", "getAllSemanticsNodesToMap", "", "", "useUnmergedTree", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsOwnerKt {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use a new overload instead")
    public static final /* synthetic */ java.util.List getAllSemanticsNodes(androidx.compose.ui.semantics.SemanticsOwner r1, boolean r2) {
            r0 = 1
            java.util.List r1 = getAllSemanticsNodes(r1, r2, r0)
            return r1
    }

    public static final java.util.List<androidx.compose.ui.semantics.SemanticsNode> getAllSemanticsNodes(androidx.compose.ui.semantics.SemanticsOwner r0, boolean r1, boolean r2) {
            r1 = r1 ^ 1
            java.util.Map r0 = getAllSemanticsNodesToMap(r0, r1, r2)
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            return r0
    }

    public static /* synthetic */ java.util.List getAllSemanticsNodes$default(androidx.compose.ui.semantics.SemanticsOwner r0, boolean r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 1
        L5:
            java.util.List r0 = getAllSemanticsNodes(r0, r1, r2)
            return r0
    }

    public static final java.util.Map<java.lang.Integer, androidx.compose.ui.semantics.SemanticsNode> getAllSemanticsNodesToMap(androidx.compose.ui.semantics.SemanticsOwner r1, boolean r2, boolean r3) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            if (r2 == 0) goto Le
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getUnmergedRootSemanticsNode()
            goto L12
        Le:
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getRootSemanticsNode()
        L12:
            if (r3 == 0) goto L1e
            androidx.compose.ui.node.LayoutNode r2 = r1.getLayoutNode$ui_release()
            boolean r2 = r2.isDeactivated()
            if (r2 != 0) goto L21
        L1e:
            getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(r0, r3, r1)
        L21:
            return r0
    }

    public static /* synthetic */ java.util.Map getAllSemanticsNodesToMap$default(androidx.compose.ui.semantics.SemanticsOwner r0, boolean r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 1
        La:
            java.util.Map r0 = getAllSemanticsNodesToMap(r0, r1, r2)
            return r0
    }

    private static final void getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(java.util.Map<java.lang.Integer, androidx.compose.ui.semantics.SemanticsNode> r7, boolean r8, androidx.compose.ui.semantics.SemanticsNode r9) {
            int r0 = r9.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r0, r9)
            r4 = r8 ^ 1
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            r1 = r9
            java.util.List r9 = androidx.compose.ui.semantics.SemanticsNode.getChildren$ui_release$default(r1, r2, r3, r4, r5, r6)
            int r0 = r9.size()
            r1 = 0
        L1b:
            if (r1 >= r0) goto L29
            java.lang.Object r2 = r9.get(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
            getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(r7, r8, r2)
            int r1 = r1 + 1
            goto L1b
        L29:
            return
    }
}
