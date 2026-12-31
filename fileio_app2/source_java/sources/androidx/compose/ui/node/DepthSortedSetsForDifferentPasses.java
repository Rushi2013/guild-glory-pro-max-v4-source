package androidx.compose.ui.node;
/* compiled from: DepthSortedSet.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\u000bJC\u0010\u0011\u001a\u00020\t28\b\u0004\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\t0\u0013H\u0086\bJ\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "", "extraAssertions", "", "(Z)V", "lookaheadSet", "Landroidx/compose/ui/node/DepthSortedSet;", "set", "add", "", "node", "Landroidx/compose/ui/node/LayoutNode;", "affectsLookahead", "contains", "isEmpty", "isNotEmpty", "pop", "popEach", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "remove", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DepthSortedSetsForDifferentPasses {
    public static final int $stable = 8;
    private final androidx.compose.ui.node.DepthSortedSet lookaheadSet;
    private final androidx.compose.ui.node.DepthSortedSet set;

    static {
            return
    }

    public DepthSortedSetsForDifferentPasses(boolean r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.node.DepthSortedSet r0 = new androidx.compose.ui.node.DepthSortedSet
            r0.<init>(r2)
            r1.lookaheadSet = r0
            androidx.compose.ui.node.DepthSortedSet r0 = new androidx.compose.ui.node.DepthSortedSet
            r0.<init>(r2)
            r1.set = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.node.DepthSortedSet access$getLookaheadSet$p(androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0) {
            androidx.compose.ui.node.DepthSortedSet r0 = r0.lookaheadSet
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.DepthSortedSet access$getSet$p(androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r0) {
            androidx.compose.ui.node.DepthSortedSet r0 = r0.set
            return r0
    }

    public final void add(androidx.compose.ui.node.LayoutNode r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto Ld
            androidx.compose.ui.node.DepthSortedSet r2 = r0.lookaheadSet
            r2.add(r1)
            androidx.compose.ui.node.DepthSortedSet r2 = r0.set
            r2.add(r1)
            goto L1a
        Ld:
            androidx.compose.ui.node.DepthSortedSet r2 = r0.lookaheadSet
            boolean r2 = r2.contains(r1)
            if (r2 != 0) goto L1a
            androidx.compose.ui.node.DepthSortedSet r2 = r0.set
            r2.add(r1)
        L1a:
            return
    }

    public final boolean contains(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSet r0 = r1.lookaheadSet
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L13
            androidx.compose.ui.node.DepthSortedSet r0 = r1.set
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L11
            goto L13
        L11:
            r2 = 0
            goto L14
        L13:
            r2 = 1
        L14:
            return r2
    }

    public final boolean contains(androidx.compose.ui.node.LayoutNode r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSet r0 = r1.lookaheadSet
            boolean r0 = r0.contains(r2)
            if (r3 == 0) goto L9
            goto L17
        L9:
            if (r0 != 0) goto L16
            androidx.compose.ui.node.DepthSortedSet r3 = r1.set
            boolean r2 = r3.contains(r2)
            if (r2 == 0) goto L14
            goto L16
        L14:
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSet r0 = r1.set
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            androidx.compose.ui.node.DepthSortedSet r0 = r1.lookaheadSet
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    public final boolean isEmpty(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            androidx.compose.ui.node.DepthSortedSet r1 = r0.lookaheadSet
            goto L7
        L5:
            androidx.compose.ui.node.DepthSortedSet r1 = r0.set
        L7:
            boolean r1 = r1.isEmpty()
            return r1
    }

    public final boolean isNotEmpty() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode pop() {
            r1 = this;
            androidx.compose.ui.node.DepthSortedSet r0 = r1.lookaheadSet
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf
            androidx.compose.ui.node.DepthSortedSet r0 = r1.lookaheadSet
            androidx.compose.ui.node.LayoutNode r0 = r0.pop()
            return r0
        Lf:
            androidx.compose.ui.node.DepthSortedSet r0 = r1.set
            androidx.compose.ui.node.LayoutNode r0 = r0.pop()
            return r0
    }

    public final void popEach(kotlin.jvm.functions.Function2<? super androidx.compose.ui.node.LayoutNode, ? super java.lang.Boolean, kotlin.Unit> r3) {
            r2 = this;
        L0:
            boolean r0 = r2.isNotEmpty()
            if (r0 == 0) goto L27
            androidx.compose.ui.node.DepthSortedSet r0 = access$getLookaheadSet$p(r2)
            boolean r0 = r0.isEmpty()
            r1 = r0 ^ 1
            if (r0 != 0) goto L17
            androidx.compose.ui.node.DepthSortedSet r0 = access$getLookaheadSet$p(r2)
            goto L1b
        L17:
            androidx.compose.ui.node.DepthSortedSet r0 = access$getSet$p(r2)
        L1b:
            androidx.compose.ui.node.LayoutNode r0 = r0.pop()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3.invoke(r0, r1)
            goto L0
        L27:
            return
    }

    public final boolean remove(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            androidx.compose.ui.node.DepthSortedSet r0 = r2.lookaheadSet
            boolean r0 = r0.remove(r3)
            androidx.compose.ui.node.DepthSortedSet r1 = r2.set
            boolean r3 = r1.remove(r3)
            if (r3 != 0) goto L13
            if (r0 == 0) goto L11
            goto L13
        L11:
            r3 = 0
            goto L14
        L13:
            r3 = 1
        L14:
            return r3
    }

    public final boolean remove(androidx.compose.ui.node.LayoutNode r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L9
            androidx.compose.ui.node.DepthSortedSet r2 = r0.lookaheadSet
            boolean r1 = r2.remove(r1)
            goto Lf
        L9:
            androidx.compose.ui.node.DepthSortedSet r2 = r0.set
            boolean r1 = r2.remove(r1)
        Lf:
            return r1
    }
}
