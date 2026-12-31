package androidx.compose.foundation.layout;
/* compiled from: Intrinsic.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH&ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001c\u0010\u0015\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J$\u0010\u0017\u001a\u00020\u0018*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001c\u0010\u001c\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0011H\u0016R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicSizeModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "()V", "enforceIncoming", "", "getEnforceIncoming", "()Z", "calculateContentConstraints", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "calculateContentConstraints-l58MMJ0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)J", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
abstract class IntrinsicSizeModifier extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    public IntrinsicSizeModifier() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: calculateContentConstraints-l58MMJ0 */
    public abstract long mo635calculateContentConstraintsl58MMJ0(androidx.compose.ui.layout.MeasureScope r1, androidx.compose.ui.layout.Measurable r2, long r3);

    public abstract boolean getEnforceIncoming();

    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            int r1 = r2.maxIntrinsicHeight(r3)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            int r1 = r2.maxIntrinsicWidth(r3)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            long r0 = r7.mo635calculateContentConstraintsl58MMJ0(r8, r9, r10)
            boolean r2 = r7.getEnforceIncoming()
            if (r2 == 0) goto Le
            long r0 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r10, r0)
        Le:
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r0)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.foundation.layout.IntrinsicSizeModifier$measure$1 r10 = new androidx.compose.foundation.layout.IntrinsicSizeModifier$measure$1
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

    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            int r1 = r2.minIntrinsicHeight(r3)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            int r1 = r2.minIntrinsicWidth(r3)
            return r1
    }
}
