package androidx.compose.material3;
/* compiled from: Switch.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\f\u0010\u001a\u001a\u00020\u0018*\u00020\u001bH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/ThumbElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/ThumbNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "checked", "", "(Landroidx/compose/foundation/interaction/InteractionSource;Z)V", "getChecked", "()Z", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "component1", "component2", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ThumbElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.material3.ThumbNode> {
    private final boolean checked;
    private final androidx.compose.foundation.interaction.InteractionSource interactionSource;

    public ThumbElement(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.checked = r2
            return
    }

    public static /* synthetic */ androidx.compose.material3.ThumbElement copy$default(androidx.compose.material3.ThumbElement r0, androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.interaction.InteractionSource r1 = r0.interactionSource
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            boolean r2 = r0.checked
        Lc:
            androidx.compose.material3.ThumbElement r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.foundation.interaction.InteractionSource component1() {
            r1 = this;
            androidx.compose.foundation.interaction.InteractionSource r0 = r1.interactionSource
            return r0
    }

    public final boolean component2() {
            r1 = this;
            boolean r0 = r1.checked
            return r0
    }

    public final androidx.compose.material3.ThumbElement copy(androidx.compose.foundation.interaction.InteractionSource r2, boolean r3) {
            r1 = this;
            androidx.compose.material3.ThumbElement r0 = new androidx.compose.material3.ThumbElement
            r0.<init>(r2, r3)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.material3.ThumbNode create() {
            r3 = this;
            androidx.compose.material3.ThumbNode r0 = new androidx.compose.material3.ThumbNode
            androidx.compose.foundation.interaction.InteractionSource r1 = r3.interactionSource
            boolean r2 = r3.checked
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.material3.ThumbNode create() {
            r1 = this;
            androidx.compose.material3.ThumbNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.material3.ThumbElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.ThumbElement r5 = (androidx.compose.material3.ThumbElement) r5
            androidx.compose.foundation.interaction.InteractionSource r1 = r4.interactionSource
            androidx.compose.foundation.interaction.InteractionSource r3 = r5.interactionSource
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.checked
            boolean r5 = r5.checked
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final boolean getChecked() {
            r1 = this;
            boolean r0 = r1.checked
            return r0
    }

    public final androidx.compose.foundation.interaction.InteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.InteractionSource r0 = r1.interactionSource
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.interaction.InteractionSource r0 = r2.interactionSource
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.checked
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "switchThumb"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.InteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.checked
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "checked"
            r4.set(r1, r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ThumbElement(interactionSource="
            r0.<init>(r1)
            androidx.compose.foundation.interaction.InteractionSource r1 = r2.interactionSource
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", checked="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.checked
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.material3.ThumbNode r3) {
            r2 = this;
            androidx.compose.foundation.interaction.InteractionSource r0 = r2.interactionSource
            r3.setInteractionSource(r0)
            boolean r0 = r3.getChecked()
            boolean r1 = r2.checked
            if (r0 == r1) goto L13
            r0 = r3
            androidx.compose.ui.node.LayoutModifierNode r0 = (androidx.compose.ui.node.LayoutModifierNode) r0
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r0)
        L13:
            boolean r0 = r2.checked
            r3.setChecked(r0)
            r3.update()
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.material3.ThumbNode r1) {
            r0 = this;
            androidx.compose.material3.ThumbNode r1 = (androidx.compose.material3.ThumbNode) r1
            r0.update2(r1)
            return
    }
}
