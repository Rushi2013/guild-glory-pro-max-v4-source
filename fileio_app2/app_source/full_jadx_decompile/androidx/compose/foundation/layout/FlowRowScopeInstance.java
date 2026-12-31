package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0097\u0001J!\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0097\u0001J\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0097\u0001J\r\u0010\u000f\u001a\u00020\u0005*\u00020\u0005H\u0097\u0001J\u0014\u0010\u0010\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J!\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0097\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/FlowRowScopeInstance;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/foundation/layout/FlowRowScope;", "()V", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment$Vertical;", "alignBy", "alignmentLineBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "", "alignmentLine", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "alignByBaseline", "fillMaxRowHeight", "fraction", "", "weight", "fill", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlowRowScopeInstance implements androidx.compose.foundation.layout.RowScope, androidx.compose.foundation.layout.FlowRowScope {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.layout.FlowRowScopeInstance INSTANCE = null;
    private final /* synthetic */ androidx.compose.foundation.layout.RowScopeInstance $$delegate_0;

    static {
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = new androidx.compose.foundation.layout.FlowRowScopeInstance
            r0.<init>()
            androidx.compose.foundation.layout.FlowRowScopeInstance.INSTANCE = r0
            return
    }

    private FlowRowScopeInstance() {
            r1 = this;
            r1.<init>()
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r1.$$delegate_0 = r0
            return
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r2, androidx.compose.ui.Alignment.Vertical r3) {
            r1 = this;
            androidx.compose.foundation.layout.RowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.align(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, androidx.compose.ui.layout.HorizontalAlignmentLine r3) {
            r1 = this;
            androidx.compose.foundation.layout.RowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignBy(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r3) {
            r1 = this;
            androidx.compose.foundation.layout.RowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignBy(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignByBaseline(androidx.compose.ui.Modifier r2) {
            r1 = this;
            androidx.compose.foundation.layout.RowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignByBaseline(r2)
            return r2
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope
    public androidx.compose.ui.Modifier fillMaxRowHeight(androidx.compose.ui.Modifier r7, float r8) {
            r6 = this;
            double r0 = (double) r8
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.String r3 = "invalid fraction "
            if (r2 < 0) goto L38
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L1b
            androidx.compose.foundation.layout.FillCrossAxisSizeElement r0 = new androidx.compose.foundation.layout.FillCrossAxisSizeElement
            r0.<init>(r8)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r7 = r7.then(r0)
            return r7
        L1b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r3)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = "; must not be greater than 1.0"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L38:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r3)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = "; must be greater than or equal to zero"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier weight(androidx.compose.ui.Modifier r2, float r3, boolean r4) {
            r1 = this;
            androidx.compose.foundation.layout.RowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.weight(r2, r3, r4)
            return r2
    }
}
