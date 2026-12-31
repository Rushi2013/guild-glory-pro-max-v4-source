package androidx.compose.material3;
/* compiled from: InteractiveComponentSize.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\f\u0010\u000e\u001a\u00020\f*\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/MinimumInteractiveModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/MinimumInteractiveModifierNode;", "()V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MinimumInteractiveModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.material3.MinimumInteractiveModifierNode> {
    public static final int $stable = 0;
    public static final androidx.compose.material3.MinimumInteractiveModifier INSTANCE = null;

    static {
            androidx.compose.material3.MinimumInteractiveModifier r0 = new androidx.compose.material3.MinimumInteractiveModifier
            r0.<init>()
            androidx.compose.material3.MinimumInteractiveModifier.INSTANCE = r0
            return
    }

    private MinimumInteractiveModifier() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.material3.MinimumInteractiveModifierNode create() {
            r1 = this;
            androidx.compose.material3.MinimumInteractiveModifierNode r0 = new androidx.compose.material3.MinimumInteractiveModifierNode
            r0.<init>()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.material3.MinimumInteractiveModifierNode create() {
            r1 = this;
            androidx.compose.material3.MinimumInteractiveModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r1 = 1
            goto L5
        L4:
            r1 = 0
        L5:
            return r1
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            int r0 = java.lang.System.identityHashCode(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = "minimumInteractiveComponentSize"
            r3.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            java.lang.String r0 = "README"
            java.lang.String r1 = "Reserves at least 48.dp in size to disambiguate touch interactions if the element would measure smaller"
            r3.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.material3.MinimumInteractiveModifierNode r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.material3.MinimumInteractiveModifierNode r1) {
            r0 = this;
            androidx.compose.material3.MinimumInteractiveModifierNode r1 = (androidx.compose.material3.MinimumInteractiveModifierNode) r1
            r0.update2(r1)
            return
    }
}
