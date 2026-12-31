package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J&\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/FillNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "direction", "Landroidx/compose/foundation/layout/Direction;", "fraction", "", "(Landroidx/compose/foundation/layout/Direction;F)V", "getDirection", "()Landroidx/compose/foundation/layout/Direction;", "setDirection", "(Landroidx/compose/foundation/layout/Direction;)V", "getFraction", "()F", "setFraction", "(F)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FillNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private androidx.compose.foundation.layout.Direction direction;
    private float fraction;

    public FillNode(androidx.compose.foundation.layout.Direction r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.direction = r1
            r0.fraction = r2
            return
    }

    public final androidx.compose.foundation.layout.Direction getDirection() {
            r1 = this;
            androidx.compose.foundation.layout.Direction r0 = r1.direction
            return r0
    }

    public final float getFraction() {
            r1 = this;
            float r0 = r1.fraction
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            boolean r0 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r10)
            if (r0 == 0) goto L26
            androidx.compose.foundation.layout.Direction r0 = r7.direction
            androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Vertical
            if (r0 == r1) goto L26
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            float r0 = (float) r0
            float r1 = r7.fraction
            float r0 = r0 * r1
            int r0 = java.lang.Math.round(r0)
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            r1 = r0
            goto L2e
        L26:
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
        L2e:
            boolean r2 = androidx.compose.ui.unit.Constraints.m6247getHasBoundedHeightimpl(r10)
            if (r2 == 0) goto L54
            androidx.compose.foundation.layout.Direction r2 = r7.direction
            androidx.compose.foundation.layout.Direction r3 = androidx.compose.foundation.layout.Direction.Horizontal
            if (r2 == r3) goto L54
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            float r2 = (float) r2
            float r3 = r7.fraction
            float r2 = r2 * r3
            int r2 = java.lang.Math.round(r2)
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r10)
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            int r10 = kotlin.ranges.RangesKt.coerceIn(r2, r3, r10)
            r11 = r10
            goto L5e
        L54:
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r10)
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            r11 = r10
            r10 = r2
        L5e:
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r0, r1, r10, r11)
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.foundation.layout.FillNode$measure$1 r10 = new androidx.compose.foundation.layout.FillNode$measure$1
            r10.<init>(r9)
            r4 = r10
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    public final void setDirection(androidx.compose.foundation.layout.Direction r1) {
            r0 = this;
            r0.direction = r1
            return
    }

    public final void setFraction(float r1) {
            r0 = this;
            r0.fraction = r1
            return
    }
}
