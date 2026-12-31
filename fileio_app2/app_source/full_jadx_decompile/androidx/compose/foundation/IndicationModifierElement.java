package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\f\u0010\u0012\u001a\u00020\u0010*\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/IndicationModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "indication", "Landroidx/compose/foundation/IndicationNodeFactory;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;)V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class IndicationModifierElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.IndicationModifierNode> {
    private final androidx.compose.foundation.IndicationNodeFactory indication;
    private final androidx.compose.foundation.interaction.InteractionSource interactionSource;

    public IndicationModifierElement(androidx.compose.foundation.interaction.InteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.indication = r2
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.IndicationModifierNode create() {
            r3 = this;
            androidx.compose.foundation.IndicationModifierNode r0 = new androidx.compose.foundation.IndicationModifierNode
            androidx.compose.foundation.IndicationNodeFactory r1 = r3.indication
            androidx.compose.foundation.interaction.InteractionSource r2 = r3.interactionSource
            androidx.compose.ui.node.DelegatableNode r1 = r1.create(r2)
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.IndicationModifierNode create() {
            r1 = this;
            androidx.compose.foundation.IndicationModifierNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.IndicationModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.interaction.InteractionSource r1 = r4.interactionSource
            androidx.compose.foundation.IndicationModifierElement r5 = (androidx.compose.foundation.IndicationModifierElement) r5
            androidx.compose.foundation.interaction.InteractionSource r3 = r5.interactionSource
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.IndicationNodeFactory r1 = r4.indication
            androidx.compose.foundation.IndicationNodeFactory r5 = r5.indication
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.interaction.InteractionSource r0 = r2.interactionSource
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.IndicationNodeFactory r1 = r2.indication
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r5) {
            r4 = this;
            java.lang.String r0 = "indication"
            r5.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r1 = r5.getProperties()
            java.lang.String r2 = "interactionSource"
            androidx.compose.foundation.interaction.InteractionSource r3 = r4.interactionSource
            r1.set(r2, r3)
            androidx.compose.ui.platform.ValueElementSequence r5 = r5.getProperties()
            androidx.compose.foundation.IndicationNodeFactory r1 = r4.indication
            r5.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.IndicationModifierNode r3) {
            r2 = this;
            androidx.compose.foundation.IndicationNodeFactory r0 = r2.indication
            androidx.compose.foundation.interaction.InteractionSource r1 = r2.interactionSource
            androidx.compose.ui.node.DelegatableNode r0 = r0.create(r1)
            r3.update(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.IndicationModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.IndicationModifierNode r1 = (androidx.compose.foundation.IndicationModifierNode) r1
            r0.update2(r1)
            return
    }
}
