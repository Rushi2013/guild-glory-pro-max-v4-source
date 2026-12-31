package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\f\u0010\u0013\u001a\u00020\u0011*\u00020\u0014H\u0016R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/WithAlignmentLineBlockElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/SiblingsAlignedNode$WithAlignmentLineBlockNode;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "", "(Lkotlin/jvm/functions/Function1;)V", "getBlock", "()Lkotlin/jvm/functions/Function1;", "create", "equals", "", "other", "", "hashCode", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WithAlignmentLineBlockElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineBlockNode> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> block;

    static {
            return
    }

    public WithAlignmentLineBlockElement(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r1) {
            r0 = this;
            r0.<init>()
            r0.block = r1
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineBlockNode create() {
            r2 = this;
            androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineBlockNode r0 = new androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineBlockNode
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r1 = r2.block
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineBlockNode create() {
            r1 = this;
            androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineBlockNode r0 = r1.create()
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
            boolean r1 = r4 instanceof androidx.compose.foundation.layout.WithAlignmentLineBlockElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.WithAlignmentLineBlockElement r4 = (androidx.compose.foundation.layout.WithAlignmentLineBlockElement) r4
            goto Lc
        Lb:
            r4 = 0
        Lc:
            r1 = 0
            if (r4 != 0) goto L10
            return r1
        L10:
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r2 = r3.block
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r4 = r4.block
            if (r2 != r4) goto L17
            goto L18
        L17:
            r0 = r1
        L18:
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> getBlock() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.block
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.block
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = "alignBy"
            r2.setName(r0)
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.block
            r2.setValue(r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineBlockNode r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.block
            r2.setBlock(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineBlockNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.SiblingsAlignedNode$WithAlignmentLineBlockNode r1 = (androidx.compose.foundation.layout.SiblingsAlignedNode.WithAlignmentLineBlockNode) r1
            r0.update2(r1)
            return
    }
}
