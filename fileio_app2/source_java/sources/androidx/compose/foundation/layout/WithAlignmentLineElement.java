package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\f\u0010\u0012\u001a\u00020\u0010*\u00020\u0013H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/WithAlignmentLineElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/SiblingsAlignedNode$WithAlignmentLineNode;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "(Landroidx/compose/ui/layout/AlignmentLine;)V", "getAlignmentLine", "()Landroidx/compose/ui/layout/AlignmentLine;", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WithAlignmentLineElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.layout.AlignmentLine alignmentLine;

    static {
            return
    }

    public WithAlignmentLineElement(androidx.compose.ui.layout.AlignmentLine r1) {
            r0 = this;
            r0.<init>()
            r0.alignmentLine = r1
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineNode create() {
            r2 = this;
            androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineNode r0 = new androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineNode
            androidx.compose.ui.layout.AlignmentLine r1 = r2.alignmentLine
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineNode create() {
            r1 = this;
            androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.WithAlignmentLineElement
            if (r0 == 0) goto Lb
            androidx.compose.foundation.layout.WithAlignmentLineElement r2 = (androidx.compose.foundation.layout.WithAlignmentLineElement) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L10
            r2 = 0
            return r2
        L10:
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            androidx.compose.ui.layout.AlignmentLine r2 = r2.alignmentLine
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    public final androidx.compose.ui.layout.AlignmentLine getAlignmentLine() {
            r1 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = "alignBy"
            r2.setName(r0)
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            r2.setValue(r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineNode r2) {
            r1 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            r2.setAlignmentLine(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineNode r1 = (androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineNode) r1
            r0.update2(r1)
            return
    }
}
