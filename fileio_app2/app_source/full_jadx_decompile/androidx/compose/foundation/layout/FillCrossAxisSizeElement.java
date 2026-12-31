package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\f\u0010\u0012\u001a\u00020\u0010*\u00020\u0013H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/FillCrossAxisSizeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/FillCrossAxisSizeNode;", "fraction", "", "(F)V", "getFraction", "()F", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FillCrossAxisSizeElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.FillCrossAxisSizeNode> {
    public static final int $stable = 0;
    private final float fraction;

    static {
            return
    }

    public FillCrossAxisSizeElement(float r1) {
            r0 = this;
            r0.<init>()
            r0.fraction = r1
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.FillCrossAxisSizeNode create() {
            r2 = this;
            androidx.compose.foundation.layout.FillCrossAxisSizeNode r0 = new androidx.compose.foundation.layout.FillCrossAxisSizeNode
            float r1 = r2.fraction
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.FillCrossAxisSizeNode create() {
            r1 = this;
            androidx.compose.foundation.layout.FillCrossAxisSizeNode r0 = r1.create()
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
            boolean r1 = r4 instanceof androidx.compose.foundation.layout.FillCrossAxisSizeNode
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.FillCrossAxisSizeNode r4 = (androidx.compose.foundation.layout.FillCrossAxisSizeNode) r4
            goto Lc
        Lb:
            r4 = 0
        Lc:
            r1 = 0
            if (r4 != 0) goto L10
            return r1
        L10:
            float r2 = r3.fraction
            float r4 = r4.getFraction()
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            return r0
    }

    public final float getFraction() {
            r1 = this;
            float r0 = r1.fraction
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            float r0 = r1.fraction
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = "fraction"
            r3.setName(r0)
            float r1 = r2.fraction
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r3.setValue(r1)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            float r1 = r2.fraction
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r3.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.FillCrossAxisSizeNode r2) {
            r1 = this;
            float r0 = r1.fraction
            r2.setFraction(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.FillCrossAxisSizeNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.FillCrossAxisSizeNode r1 = (androidx.compose.foundation.layout.FillCrossAxisSizeNode) r1
            r0.update2(r1)
            return
    }
}
