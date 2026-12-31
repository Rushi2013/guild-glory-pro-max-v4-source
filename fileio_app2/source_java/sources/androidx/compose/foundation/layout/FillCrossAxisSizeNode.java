package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\t\u001a\u00020\n*\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/FillCrossAxisSizeNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "fraction", "", "(F)V", "getFraction", "()F", "setFraction", "modifyParentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/ui/unit/Density;", "parentData", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FillCrossAxisSizeNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.ParentDataModifierNode {
    public static final int $stable = 8;
    private float fraction;

    static {
            return
    }

    public FillCrossAxisSizeNode(float r1) {
            r0 = this;
            r0.<init>()
            r0.fraction = r1
            return
    }

    public final float getFraction() {
            r1 = this;
            float r0 = r1.fraction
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
            androidx.compose.foundation.layout.FlowLayoutData r8 = r9.getFlowLayoutData()
            if (r8 != 0) goto L24
            androidx.compose.foundation.layout.FlowLayoutData r8 = new androidx.compose.foundation.layout.FlowLayoutData
            float r0 = r7.fraction
            r8.<init>(r0)
        L24:
            r9.setFlowLayoutData(r8)
            androidx.compose.foundation.layout.FlowLayoutData r8 = r9.getFlowLayoutData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            float r0 = r7.fraction
            r8.setFillCrossAxisFraction(r0)
            return r9
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public /* bridge */ /* synthetic */ java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.foundation.layout.RowColumnParentData r1 = r0.modifyParentData(r1, r2)
            return r1
    }

    public final void setFraction(float r1) {
            r0 = this;
            r0.fraction = r1
            return
    }
}
