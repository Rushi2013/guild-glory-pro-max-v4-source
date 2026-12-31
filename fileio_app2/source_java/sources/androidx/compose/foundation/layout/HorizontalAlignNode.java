package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\t\u001a\u00020\n*\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/HorizontalAlignNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "horizontal", "Landroidx/compose/ui/Alignment$Horizontal;", "(Landroidx/compose/ui/Alignment$Horizontal;)V", "getHorizontal", "()Landroidx/compose/ui/Alignment$Horizontal;", "setHorizontal", "modifyParentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/ui/unit/Density;", "parentData", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HorizontalAlignNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.ParentDataModifierNode {
    public static final int $stable = 8;
    private androidx.compose.ui.Alignment.Horizontal horizontal;

    static {
            return
    }

    public HorizontalAlignNode(androidx.compose.ui.Alignment.Horizontal r1) {
            r0 = this;
            r0.<init>()
            r0.horizontal = r1
            return
    }

    public final androidx.compose.ui.Alignment.Horizontal getHorizontal() {
            r1 = this;
            androidx.compose.ui.Alignment$Horizontal r0 = r1.horizontal
            return r0
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public androidx.compose.foundation.layout.RowColumnParentData modifyParentData(androidx.compose.ui.unit.Density r8, java.lang.Object r9) {
            r7 = this;
            boolean r8 = r9 instanceof androidx.compose.foundation.layout.RowColumnParentData
            if (r8 == 0) goto L7
            androidx.compose.foundation.layout.RowColumnParentData r9 = (androidx.compose.foundation.layout.RowColumnParentData) r9
            goto L8
        L7:
            r9 = 0
        L8:
            if (r9 != 0) goto L17
            androidx.compose.foundation.layout.RowColumnParentData r9 = new androidx.compose.foundation.layout.RowColumnParentData
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
        L17:
            androidx.compose.foundation.layout.CrossAxisAlignment$Companion r8 = androidx.compose.foundation.layout.CrossAxisAlignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r7.horizontal
            androidx.compose.foundation.layout.CrossAxisAlignment r8 = r8.horizontal$foundation_layout_release(r0)
            r9.setCrossAxisAlignment(r8)
            return r9
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public /* bridge */ /* synthetic */ java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.foundation.layout.RowColumnParentData r1 = r0.modifyParentData(r1, r2)
            return r1
    }

    public final void setHorizontal(androidx.compose.ui.Alignment.Horizontal r1) {
            r0 = this;
            r0.horizontal = r1
            return
    }
}
