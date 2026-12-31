package androidx.compose.foundation;
/* compiled from: Scroll.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\u0002H\u0016J\u0013\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\tR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ScrollingLayoutNode;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "isReversed", "", "isVertical", "(Landroidx/compose/foundation/ScrollState;ZZ)V", "()Z", "getScrollState", "()Landroidx/compose/foundation/ScrollState;", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollingLayoutElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.ScrollingLayoutNode> {
    public static final int $stable = 0;
    private final boolean isReversed;
    private final boolean isVertical;
    private final androidx.compose.foundation.ScrollState scrollState;

    static {
            return
    }

    public ScrollingLayoutElement(androidx.compose.foundation.ScrollState r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.scrollState = r1
            r0.isReversed = r2
            r0.isVertical = r3
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.ScrollingLayoutNode create() {
            r4 = this;
            androidx.compose.foundation.ScrollingLayoutNode r0 = new androidx.compose.foundation.ScrollingLayoutNode
            androidx.compose.foundation.ScrollState r1 = r4.scrollState
            boolean r2 = r4.isReversed
            boolean r3 = r4.isVertical
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.ScrollingLayoutNode create() {
            r1 = this;
            androidx.compose.foundation.ScrollingLayoutNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.ScrollingLayoutElement
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.ScrollState r0 = r3.scrollState
            androidx.compose.foundation.ScrollingLayoutElement r4 = (androidx.compose.foundation.ScrollingLayoutElement) r4
            androidx.compose.foundation.ScrollState r2 = r4.scrollState
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L1f
            boolean r0 = r3.isReversed
            boolean r2 = r4.isReversed
            if (r0 != r2) goto L1f
            boolean r0 = r3.isVertical
            boolean r4 = r4.isVertical
            if (r0 != r4) goto L1f
            r1 = 1
        L1f:
            return r1
    }

    public final androidx.compose.foundation.ScrollState getScrollState() {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.scrollState
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.ScrollState r0 = r2.scrollState
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.isReversed
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isVertical
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "layoutInScroll"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "state"
            androidx.compose.foundation.ScrollState r2 = r3.scrollState
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.isReversed
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "isReversed"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.isVertical
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "isVertical"
            r4.set(r1, r0)
            return
    }

    public final boolean isReversed() {
            r1 = this;
            boolean r0 = r1.isReversed
            return r0
    }

    public final boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.ScrollingLayoutNode r2) {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.scrollState
            r2.setScrollerState(r0)
            boolean r0 = r1.isReversed
            r2.setReversed(r0)
            boolean r0 = r1.isVertical
            r2.setVertical(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.ScrollingLayoutNode r1) {
            r0 = this;
            androidx.compose.foundation.ScrollingLayoutNode r1 = (androidx.compose.foundation.ScrollingLayoutNode) r1
            r0.update2(r1)
            return
    }
}
