package androidx.compose.ui.node;
/* compiled from: DepthSortedSet.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u0086\bJ\u0006\u0010\u0018\u001a\u00020\u0007J\u001f\u0010\u0019\u001a\u00020\u00132\u0014\b\u0004\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00130\u001bH\u0086\bJ\u000e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/node/DepthSortedSet;", "", "extraAssertions", "", "(Z)V", "DepthComparator", "Ljava/util/Comparator;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Comparator;", "mapOfOriginalDepth", "", "", "getMapOfOriginalDepth", "()Ljava/util/Map;", "mapOfOriginalDepth$delegate", "Lkotlin/Lazy;", "set", "Landroidx/compose/ui/node/TreeSet;", "add", "", "node", "contains", "isEmpty", "isNotEmpty", "pop", "popEach", "block", "Lkotlin/Function1;", "remove", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DepthSortedSet {
    public static final int $stable = 8;
    private final java.util.Comparator<androidx.compose.ui.node.LayoutNode> DepthComparator;
    private final boolean extraAssertions;
    private final kotlin.Lazy mapOfOriginalDepth$delegate;
    private final androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> set;

    static {
            return
    }

    public DepthSortedSet(boolean r2) {
            r1 = this;
            r1.<init>()
            r1.extraAssertions = r2
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.node.DepthSortedSet$mapOfOriginalDepth$2 r0 = androidx.compose.ui.node.DepthSortedSet$mapOfOriginalDepth$2.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2, r0)
            r1.mapOfOriginalDepth$delegate = r2
            androidx.compose.ui.node.DepthSortedSet$DepthComparator$1 r2 = new androidx.compose.ui.node.DepthSortedSet$DepthComparator$1
            r2.<init>()
            java.util.Comparator r2 = (java.util.Comparator) r2
            r1.DepthComparator = r2
            androidx.compose.ui.node.TreeSet r0 = new androidx.compose.ui.node.TreeSet
            r0.<init>(r2)
            r1.set = r0
            return
    }

    private final java.util.Map<androidx.compose.ui.node.LayoutNode, java.lang.Integer> getMapOfOriginalDepth() {
            r1 = this;
            kotlin.Lazy r0 = r1.mapOfOriginalDepth$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            return r0
    }

    public final void add(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            boolean r0 = r3.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "DepthSortedSet.add called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            boolean r0 = r2.extraAssertions
            if (r0 == 0) goto L3f
            java.util.Map r0 = r2.getMapOfOriginalDepth()
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L2b
            java.util.Map r0 = r2.getMapOfOriginalDepth()
            int r1 = r3.getDepth$ui_release()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r3, r1)
            goto L3f
        L2b:
            int r1 = r3.getDepth$ui_release()
            int r0 = r0.intValue()
            if (r0 != r1) goto L37
            r0 = 1
            goto L38
        L37:
            r0 = 0
        L38:
            if (r0 != 0) goto L3f
            java.lang.String r0 = "invalid node depth"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L3f:
            androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> r0 = r2.set
            r0.add(r3)
            return
    }

    public final boolean contains(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> r0 = r2.set
            boolean r0 = r0.contains(r3)
            boolean r1 = r2.extraAssertions
            if (r1 == 0) goto L1e
            java.util.Map r1 = r2.getMapOfOriginalDepth()
            boolean r3 = r1.containsKey(r3)
            if (r0 != r3) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            if (r3 != 0) goto L1e
            java.lang.String r3 = "inconsistency in TreeSet"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r3)
        L1e:
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> r0 = r1.set
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode pop() {
            r1 = this;
            androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> r0 = r1.set
            java.lang.Object r0 = r0.first()
            androidx.compose.ui.node.LayoutNode r0 = (androidx.compose.ui.node.LayoutNode) r0
            r1.remove(r0)
            return r0
    }

    public final void popEach(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2) {
            r1 = this;
        L0:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Le
            androidx.compose.ui.node.LayoutNode r0 = r1.pop()
            r2.invoke(r0)
            goto L0
        Le:
            return
    }

    public final boolean remove(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            boolean r0 = r3.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "DepthSortedSet.remove called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> r0 = r2.set
            boolean r0 = r0.remove(r3)
            boolean r1 = r2.extraAssertions
            if (r1 == 0) goto L36
            java.util.Map r1 = r2.getMapOfOriginalDepth()
            java.lang.Object r1 = r1.remove(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r0 == 0) goto L2a
            int r3 = r3.getDepth$ui_release()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L2b
        L2a:
            r3 = 0
        L2b:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r3 != 0) goto L36
            java.lang.String r3 = "invalid node depth"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r3)
        L36:
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.ui.node.TreeSet<androidx.compose.ui.node.LayoutNode> r0 = r1.set
            java.lang.String r0 = r0.toString()
            return r0
    }
}
