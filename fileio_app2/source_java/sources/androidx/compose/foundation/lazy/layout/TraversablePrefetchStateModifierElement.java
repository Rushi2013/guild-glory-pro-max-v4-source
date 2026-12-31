package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0004HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateNode;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;)V", "component1", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TraversablePrefetchStateModifierElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode> {
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState prefetchState;

    public TraversablePrefetchStateModifierElement(androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1) {
            r0 = this;
            r0.<init>()
            r0.prefetchState = r1
            return
    }

    private final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState component1() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r1.prefetchState
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement copy$default(androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r0, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = r0.prefetchState
        L6:
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement copy(androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r0 = new androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement
            r0.<init>(r2)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode create() {
            r2 = this;
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode r0 = new androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = r2.prefetchState
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode create() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r4 = (androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement) r4
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = r3.prefetchState
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r4 = r4.prefetchState
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r1.prefetchState
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = "traversablePrefetchState"
            r2.setName(r0)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r1.prefetchState
            r2.setValue(r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TraversablePrefetchStateModifierElement(prefetchState="
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = r2.prefetchState
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r1.prefetchState
            r2.setPrefetchState(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode r1) {
            r0 = this;
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode r1 = (androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode) r1
            r0.update2(r1)
            return
    }
}
