package androidx.compose.foundation;
/* compiled from: Scroll.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\f\u0010#\u001a\u00020!*\u00020$H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Landroidx/compose/foundation/ScrollSemanticsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ScrollSemanticsModifierNode;", "state", "Landroidx/compose/foundation/ScrollState;", "reverseScrolling", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "isScrollable", "isVertical", "(Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZZ)V", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/FlingBehavior;", "()Z", "getReverseScrolling", "getState", "()Landroidx/compose/foundation/ScrollState;", "component1", "component2", "component3", "component4", "component5", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollSemanticsElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.ScrollSemanticsModifierNode> {
    private final androidx.compose.foundation.gestures.FlingBehavior flingBehavior;
    private final boolean isScrollable;
    private final boolean isVertical;
    private final boolean reverseScrolling;
    private final androidx.compose.foundation.ScrollState state;

    public ScrollSemanticsElement(androidx.compose.foundation.ScrollState r1, boolean r2, androidx.compose.foundation.gestures.FlingBehavior r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.reverseScrolling = r2
            r0.flingBehavior = r3
            r0.isScrollable = r4
            r0.isVertical = r5
            return
    }

    public static /* synthetic */ androidx.compose.foundation.ScrollSemanticsElement copy$default(androidx.compose.foundation.ScrollSemanticsElement r3, androidx.compose.foundation.ScrollState r4, boolean r5, androidx.compose.foundation.gestures.FlingBehavior r6, boolean r7, boolean r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            androidx.compose.foundation.ScrollState r4 = r3.state
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            boolean r5 = r3.reverseScrolling
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            androidx.compose.foundation.gestures.FlingBehavior r6 = r3.flingBehavior
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            boolean r7 = r3.isScrollable
        L1a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L21
            boolean r8 = r3.isVertical
        L21:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.foundation.ScrollSemanticsElement r3 = r5.copy(r6, r7, r8, r9, r10)
            return r3
    }

    public final androidx.compose.foundation.ScrollState component1() {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.state
            return r0
    }

    public final boolean component2() {
            r1 = this;
            boolean r0 = r1.reverseScrolling
            return r0
    }

    public final androidx.compose.foundation.gestures.FlingBehavior component3() {
            r1 = this;
            androidx.compose.foundation.gestures.FlingBehavior r0 = r1.flingBehavior
            return r0
    }

    public final boolean component4() {
            r1 = this;
            boolean r0 = r1.isScrollable
            return r0
    }

    public final boolean component5() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    public final androidx.compose.foundation.ScrollSemanticsElement copy(androidx.compose.foundation.ScrollState r8, boolean r9, androidx.compose.foundation.gestures.FlingBehavior r10, boolean r11, boolean r12) {
            r7 = this;
            androidx.compose.foundation.ScrollSemanticsElement r6 = new androidx.compose.foundation.ScrollSemanticsElement
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.ScrollSemanticsModifierNode create() {
            r7 = this;
            androidx.compose.foundation.ScrollSemanticsModifierNode r6 = new androidx.compose.foundation.ScrollSemanticsModifierNode
            androidx.compose.foundation.ScrollState r1 = r7.state
            boolean r2 = r7.reverseScrolling
            androidx.compose.foundation.gestures.FlingBehavior r3 = r7.flingBehavior
            boolean r4 = r7.isScrollable
            boolean r5 = r7.isVertical
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.ScrollSemanticsModifierNode create() {
            r1 = this;
            androidx.compose.foundation.ScrollSemanticsModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.ScrollSemanticsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.ScrollSemanticsElement r5 = (androidx.compose.foundation.ScrollSemanticsElement) r5
            androidx.compose.foundation.ScrollState r1 = r4.state
            androidx.compose.foundation.ScrollState r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.reverseScrolling
            boolean r3 = r5.reverseScrolling
            if (r1 == r3) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.gestures.FlingBehavior r1 = r4.flingBehavior
            androidx.compose.foundation.gestures.FlingBehavior r3 = r5.flingBehavior
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            boolean r1 = r4.isScrollable
            boolean r3 = r5.isScrollable
            if (r1 == r3) goto L30
            return r2
        L30:
            boolean r1 = r4.isVertical
            boolean r5 = r5.isVertical
            if (r1 == r5) goto L37
            return r2
        L37:
            return r0
    }

    public final androidx.compose.foundation.gestures.FlingBehavior getFlingBehavior() {
            r1 = this;
            androidx.compose.foundation.gestures.FlingBehavior r0 = r1.flingBehavior
            return r0
    }

    public final boolean getReverseScrolling() {
            r1 = this;
            boolean r0 = r1.reverseScrolling
            return r0
    }

    public final androidx.compose.foundation.ScrollState getState() {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.ScrollState r0 = r2.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.reverseScrolling
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.FlingBehavior r1 = r2.flingBehavior
            if (r1 != 0) goto L17
            r1 = 0
            goto L1b
        L17:
            int r1 = r1.hashCode()
        L1b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isScrollable
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isVertical
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    public final boolean isScrollable() {
            r1 = this;
            boolean r0 = r1.isScrollable
            return r0
    }

    public final boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollSemanticsElement(state="
            r0.<init>(r1)
            androidx.compose.foundation.ScrollState r1 = r2.state
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", reverseScrolling="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.reverseScrolling
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", flingBehavior="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.gestures.FlingBehavior r1 = r2.flingBehavior
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isScrollable="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isScrollable
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isVertical="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isVertical
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.ScrollSemanticsModifierNode r2) {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.state
            r2.setState(r0)
            boolean r0 = r1.reverseScrolling
            r2.setReverseScrolling(r0)
            androidx.compose.foundation.gestures.FlingBehavior r0 = r1.flingBehavior
            r2.setFlingBehavior(r0)
            boolean r0 = r1.isScrollable
            r2.setScrollable(r0)
            boolean r0 = r1.isVertical
            r2.setVertical(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.ScrollSemanticsModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.ScrollSemanticsModifierNode r1 = (androidx.compose.foundation.ScrollSemanticsModifierNode) r1
            r0.update2(r1)
            return
    }
}
