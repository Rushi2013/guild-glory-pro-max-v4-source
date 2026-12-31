package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\f\u0010\u001a\u001a\u00020\u0018*\u00020\u001bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "icon", "Landroidx/compose/ui/input/pointer/PointerIcon;", "overrideDescendants", "", "(Landroidx/compose/ui/input/pointer/PointerIcon;Z)V", "getIcon", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "getOverrideDescendants", "()Z", "component1", "component2", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerHoverIconModifierElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.input.pointer.PointerHoverIconModifierNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.input.pointer.PointerIcon icon;
    private final boolean overrideDescendants;

    static {
            return
    }

    public PointerHoverIconModifierElement(androidx.compose.ui.input.pointer.PointerIcon r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.icon = r1
            r0.overrideDescendants = r2
            return
    }

    public /* synthetic */ PointerHoverIconModifierElement(androidx.compose.ui.input.pointer.PointerIcon r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerHoverIconModifierElement copy$default(androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r0, androidx.compose.ui.input.pointer.PointerIcon r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.input.pointer.PointerIcon r1 = r0.icon
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            boolean r2 = r0.overrideDescendants
        Lc:
            androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.ui.input.pointer.PointerIcon component1() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerIcon r0 = r1.icon
            return r0
    }

    public final boolean component2() {
            r1 = this;
            boolean r0 = r1.overrideDescendants
            return r0
    }

    public final androidx.compose.ui.input.pointer.PointerHoverIconModifierElement copy(androidx.compose.ui.input.pointer.PointerIcon r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r0 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierElement
            r0.<init>(r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.input.pointer.PointerHoverIconModifierNode create() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.input.pointer.PointerHoverIconModifierNode create2() {
            r3 = this;
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r0 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierNode
            androidx.compose.ui.input.pointer.PointerIcon r1 = r3.icon
            boolean r2 = r3.overrideDescendants
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.input.pointer.PointerHoverIconModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r5 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierElement) r5
            androidx.compose.ui.input.pointer.PointerIcon r1 = r4.icon
            androidx.compose.ui.input.pointer.PointerIcon r3 = r5.icon
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.overrideDescendants
            boolean r5 = r5.overrideDescendants
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final androidx.compose.ui.input.pointer.PointerIcon getIcon() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerIcon r0 = r1.icon
            return r0
    }

    public final boolean getOverrideDescendants() {
            r1 = this;
            boolean r0 = r1.overrideDescendants
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.ui.input.pointer.PointerIcon r0 = r2.icon
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.overrideDescendants
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "pointerHoverIcon"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "icon"
            androidx.compose.ui.input.pointer.PointerIcon r2 = r3.icon
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.overrideDescendants
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "overrideDescendants"
            r4.set(r1, r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerHoverIconModifierElement(icon="
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r1 = r2.icon
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", overrideDescendants="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.overrideDescendants
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r1) {
            r0 = this;
            androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r1 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.input.pointer.PointerHoverIconModifierNode r2) {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerIcon r0 = r1.icon
            r2.setIcon(r0)
            boolean r0 = r1.overrideDescendants
            r2.setOverrideDescendants(r0)
            return
    }
}
