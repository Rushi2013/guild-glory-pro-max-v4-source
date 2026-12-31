package androidx.compose.foundation.layout;
/* compiled from: Intrinsic.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J&\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u001c\u0010\u001c\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicWidthNode;", "Landroidx/compose/foundation/layout/IntrinsicSizeModifier;", "width", "Landroidx/compose/foundation/layout/IntrinsicSize;", "enforceIncoming", "", "(Landroidx/compose/foundation/layout/IntrinsicSize;Z)V", "getEnforceIncoming", "()Z", "setEnforceIncoming", "(Z)V", "getWidth", "()Landroidx/compose/foundation/layout/IntrinsicSize;", "setWidth", "(Landroidx/compose/foundation/layout/IntrinsicSize;)V", "calculateContentConstraints", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "calculateContentConstraints-l58MMJ0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)J", "maxIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "minIntrinsicWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class IntrinsicWidthNode extends androidx.compose.foundation.layout.IntrinsicSizeModifier {
    private boolean enforceIncoming;
    private androidx.compose.foundation.layout.IntrinsicSize width;

    public IntrinsicWidthNode(androidx.compose.foundation.layout.IntrinsicSize r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.enforceIncoming = r2
            return
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    /* renamed from: calculateContentConstraints-l58MMJ0 */
    public long mo635calculateContentConstraintsl58MMJ0(androidx.compose.ui.layout.MeasureScope r2, androidx.compose.ui.layout.Measurable r3, long r4) {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicSize r2 = r1.width
            androidx.compose.foundation.layout.IntrinsicSize r0 = androidx.compose.foundation.layout.IntrinsicSize.Min
            if (r2 != r0) goto Lf
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            int r2 = r3.minIntrinsicWidth(r2)
            goto L17
        Lf:
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            int r2 = r3.maxIntrinsicWidth(r2)
        L17:
            if (r2 >= 0) goto L1a
            r2 = 0
        L1a:
            androidx.compose.ui.unit.Constraints$Companion r3 = androidx.compose.ui.unit.Constraints.Companion
            long r2 = r3.m6264fixedWidthOenEA2s(r2)
            return r2
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    public boolean getEnforceIncoming() {
            r1 = this;
            boolean r0 = r1.enforceIncoming
            return r0
    }

    public final androidx.compose.foundation.layout.IntrinsicSize getWidth() {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicSize r0 = r1.width
            return r0
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicSize r2 = r1.width
            androidx.compose.foundation.layout.IntrinsicSize r0 = androidx.compose.foundation.layout.IntrinsicSize.Min
            if (r2 != r0) goto Lb
            int r2 = r3.minIntrinsicWidth(r4)
            goto Lf
        Lb:
            int r2 = r3.maxIntrinsicWidth(r4)
        Lf:
            return r2
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicSize r2 = r1.width
            androidx.compose.foundation.layout.IntrinsicSize r0 = androidx.compose.foundation.layout.IntrinsicSize.Min
            if (r2 != r0) goto Lb
            int r2 = r3.minIntrinsicWidth(r4)
            goto Lf
        Lb:
            int r2 = r3.maxIntrinsicWidth(r4)
        Lf:
            return r2
    }

    public void setEnforceIncoming(boolean r1) {
            r0 = this;
            r0.enforceIncoming = r1
            return
    }

    public final void setWidth(androidx.compose.foundation.layout.IntrinsicSize r1) {
            r0 = this;
            r0.width = r1
            return
    }
}
