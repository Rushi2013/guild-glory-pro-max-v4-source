package androidx.compose.foundation.layout;
/* compiled from: ContextualFlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0097\u0001J!\u0010\u0010\u001a\u00020\r*\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0012H\u0097\u0001J\u0015\u0010\u0010\u001a\u00020\r*\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0097\u0001J\u0017\u0010\u0016\u001a\u00020\r*\u00020\r2\b\b\u0001\u0010\u0017\u001a\u00020\u0018H\u0097\u0001J\u001f\u0010\u0019\u001a\u00020\r*\u00020\r2\b\b\u0001\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0097\u0001R\u0014\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowColumnOverflowScopeImpl;", "Landroidx/compose/foundation/layout/FlowColumnOverflowScope;", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflowScope;", "state", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "(Landroidx/compose/foundation/layout/FlowLayoutOverflowState;)V", "shownItemCount", "", "getShownItemCount", "()I", "totalItemCount", "getTotalItemCount", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment$Horizontal;", "alignBy", "alignmentLineBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "alignmentLine", "Landroidx/compose/ui/layout/VerticalAlignmentLine;", "fillMaxColumnWidth", "fraction", "", "weight", "fill", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextualFlowColumnOverflowScopeImpl implements androidx.compose.foundation.layout.FlowColumnOverflowScope, androidx.compose.foundation.layout.ContextualFlowColumnOverflowScope {
    public static final int $stable = 0;
    private final /* synthetic */ androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl $$delegate_0;
    private final androidx.compose.foundation.layout.FlowLayoutOverflowState state;

    static {
            return
    }

    public ContextualFlowColumnOverflowScopeImpl(androidx.compose.foundation.layout.FlowLayoutOverflowState r2) {
            r1 = this;
            r1.<init>()
            r1.state = r2
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = new androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl
            r0.<init>(r2)
            r1.$$delegate_0 = r0
            return
    }

    @Override // androidx.compose.foundation.layout.ColumnScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r2, androidx.compose.ui.Alignment.Horizontal r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.align(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.ColumnScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, androidx.compose.ui.layout.VerticalAlignmentLine r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignBy(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.ColumnScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignBy(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope
    public androidx.compose.ui.Modifier fillMaxColumnWidth(androidx.compose.ui.Modifier r2, float r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.fillMaxColumnWidth(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.FlowColumnOverflowScope
    public int getShownItemCount() {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            int r0 = r0.getShownItemCount()
            return r0
    }

    @Override // androidx.compose.foundation.layout.FlowColumnOverflowScope
    public int getTotalItemCount() {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            int r0 = r0.getTotalItemCount()
            return r0
    }

    @Override // androidx.compose.foundation.layout.ColumnScope
    public androidx.compose.ui.Modifier weight(androidx.compose.ui.Modifier r2, float r3, boolean r4) {
            r1 = this;
            androidx.compose.foundation.layout.FlowColumnOverflowScopeImpl r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.weight(r2, r3, r4)
            return r2
    }
}
