package androidx.compose.ui.node;
/* compiled from: OnPositionedDispatcher.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/OnPositionedDispatcher;", "", "()V", "cachedNodes", "", "Landroidx/compose/ui/node/LayoutNode;", "[Landroidx/compose/ui/node/LayoutNode;", "layoutNodes", "Landroidx/compose/runtime/collection/MutableVector;", "dispatch", "", "dispatchHierarchy", "layoutNode", "isNotEmpty", "", "onNodePositioned", "node", "onRootNodePositioned", "rootNode", "remove", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OnPositionedDispatcher {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.OnPositionedDispatcher.Companion Companion = null;
    private static final int MinArraySize = 16;
    private androidx.compose.ui.node.LayoutNode[] cachedNodes;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> layoutNodes;

    /* compiled from: OnPositionedDispatcher.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/OnPositionedDispatcher$Companion;", "", "()V", "MinArraySize", "", "DepthComparator", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {

        /* compiled from: OnPositionedDispatcher.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/OnPositionedDispatcher$Companion$DepthComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Comparator;", "()V", "compare", "", "a", "b", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        private static final class DepthComparator implements java.util.Comparator<androidx.compose.ui.node.LayoutNode> {
            public static final androidx.compose.ui.node.OnPositionedDispatcher.Companion.DepthComparator INSTANCE = null;

            static {
                    androidx.compose.ui.node.OnPositionedDispatcher$Companion$DepthComparator r0 = new androidx.compose.ui.node.OnPositionedDispatcher$Companion$DepthComparator
                    r0.<init>()
                    androidx.compose.ui.node.OnPositionedDispatcher.Companion.DepthComparator.INSTANCE = r0
                    return
            }

            private DepthComparator() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* renamed from: compare  reason: avoid collision after fix types in other method */
            public int compare2(androidx.compose.ui.node.LayoutNode r3, androidx.compose.ui.node.LayoutNode r4) {
                    r2 = this;
                    int r0 = r4.getDepth$ui_release()
                    int r1 = r3.getDepth$ui_release()
                    int r0 = kotlin.jvm.internal.Intrinsics.compare(r0, r1)
                    if (r0 == 0) goto Lf
                    return r0
                Lf:
                    int r3 = r3.hashCode()
                    int r4 = r4.hashCode()
                    int r3 = kotlin.jvm.internal.Intrinsics.compare(r3, r4)
                    return r3
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(androidx.compose.ui.node.LayoutNode r1, androidx.compose.ui.node.LayoutNode r2) {
                    r0 = this;
                    androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
                    androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
                    int r1 = r0.compare2(r1, r2)
                    return r1
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.ui.node.OnPositionedDispatcher$Companion r0 = new androidx.compose.ui.node.OnPositionedDispatcher$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.OnPositionedDispatcher.Companion = r0
            r0 = 8
            androidx.compose.ui.node.OnPositionedDispatcher.$stable = r0
            return
    }

    public OnPositionedDispatcher() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.node.LayoutNode[] r1 = new androidx.compose.ui.node.LayoutNode[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.layoutNodes = r0
            return
    }

    private final void dispatchHierarchy(androidx.compose.ui.node.LayoutNode r4) {
            r3 = this;
            r4.dispatchOnPositionedCallbacks$ui_release()
            r0 = 0
            r4.setNeedsOnPositionedDispatch$ui_release(r0)
            androidx.compose.runtime.collection.MutableVector r4 = r4.get_children$ui_release()
            int r1 = r4.getSize()
            if (r1 <= 0) goto L20
            java.lang.Object[] r4 = r4.getContent()
        L15:
            r2 = r4[r0]
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            r3.dispatchHierarchy(r2)
            int r0 = r0 + 1
            if (r0 < r1) goto L15
        L20:
            return
    }

    public final void dispatch() {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r4.layoutNodes
            androidx.compose.ui.node.OnPositionedDispatcher$Companion$DepthComparator r1 = androidx.compose.ui.node.OnPositionedDispatcher.Companion.DepthComparator.INSTANCE
            java.util.Comparator r1 = (java.util.Comparator) r1
            r0.sortWith(r1)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r4.layoutNodes
            int r0 = r0.getSize()
            androidx.compose.ui.node.LayoutNode[] r1 = r4.cachedNodes
            if (r1 == 0) goto L16
            int r2 = r1.length
            if (r2 >= r0) goto L24
        L16:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r1 = r4.layoutNodes
            int r1 = r1.getSize()
            r2 = 16
            int r1 = java.lang.Math.max(r2, r1)
            androidx.compose.ui.node.LayoutNode[] r1 = new androidx.compose.ui.node.LayoutNode[r1]
        L24:
            r2 = 0
            r4.cachedNodes = r2
            r2 = 0
        L28:
            if (r2 >= r0) goto L37
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r3 = r4.layoutNodes
            java.lang.Object[] r3 = r3.getContent()
            r3 = r3[r2]
            r1[r2] = r3
            int r2 = r2 + 1
            goto L28
        L37:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r2 = r4.layoutNodes
            r2.clear()
            int r0 = r0 + (-1)
        L3e:
            r2 = -1
            if (r2 >= r0) goto L52
            r2 = r1[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r3 = r2.getNeedsOnPositionedDispatch$ui_release()
            if (r3 == 0) goto L4f
            r4.dispatchHierarchy(r2)
        L4f:
            int r0 = r0 + (-1)
            goto L3e
        L52:
            r4.cachedNodes = r1
            return
    }

    public final boolean isNotEmpty() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1.layoutNodes
            boolean r0 = r0.isNotEmpty()
            return r0
    }

    public final void onNodePositioned(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1.layoutNodes
            r0.add(r2)
            r0 = 1
            r2.setNeedsOnPositionedDispatch$ui_release(r0)
            return
    }

    public final void onRootNodePositioned(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1.layoutNodes
            r0.clear()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1.layoutNodes
            r0.add(r2)
            r0 = 1
            r2.setNeedsOnPositionedDispatch$ui_release(r0)
            return
    }

    public final void remove(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1.layoutNodes
            r0.remove(r2)
            return
    }
}
