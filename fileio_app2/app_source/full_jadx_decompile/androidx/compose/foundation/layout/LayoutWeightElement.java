package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0002H\u0016J\u0013\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/LayoutWeightElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/LayoutWeightNode;", "weight", "", "fill", "", "(FZ)V", "getFill", "()Z", "getWeight", "()F", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutWeightElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.LayoutWeightNode> {
    public static final int $stable = 0;
    private final boolean fill;
    private final float weight;

    static {
            return
    }

    public LayoutWeightElement(float r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.weight = r1
            r0.fill = r2
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.LayoutWeightNode create() {
            r3 = this;
            androidx.compose.foundation.layout.LayoutWeightNode r0 = new androidx.compose.foundation.layout.LayoutWeightNode
            float r1 = r3.weight
            boolean r2 = r3.fill
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.LayoutWeightNode create() {
            r1 = this;
            androidx.compose.foundation.layout.LayoutWeightNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.LayoutWeightElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.LayoutWeightElement r5 = (androidx.compose.foundation.layout.LayoutWeightElement) r5
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r1 = 0
            if (r5 != 0) goto L10
            return r1
        L10:
            float r2 = r4.weight
            float r3 = r5.weight
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L1f
            boolean r2 = r4.fill
            boolean r5 = r5.fill
            if (r2 != r5) goto L1f
            goto L20
        L1f:
            r0 = r1
        L20:
            return r0
    }

    public final boolean getFill() {
            r1 = this;
            boolean r0 = r1.fill
            return r0
    }

    public final float getWeight() {
            r1 = this;
            float r0 = r1.weight
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            float r0 = r2.weight
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r2.fill
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "weight"
            r4.setName(r0)
            float r1 = r3.weight
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r4.setValue(r1)
            androidx.compose.ui.platform.ValueElementSequence r1 = r4.getProperties()
            float r2 = r3.weight
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.set(r0, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.fill
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "fill"
            r4.set(r1, r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.LayoutWeightNode r2) {
            r1 = this;
            float r0 = r1.weight
            r2.setWeight(r0)
            boolean r0 = r1.fill
            r2.setFill(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.LayoutWeightNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.LayoutWeightNode r1 = (androidx.compose.foundation.layout.LayoutWeightNode) r1
            r0.update2(r1)
            return
    }
}
