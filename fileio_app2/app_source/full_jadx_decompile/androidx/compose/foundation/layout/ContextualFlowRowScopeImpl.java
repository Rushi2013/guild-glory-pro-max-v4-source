package androidx.compose.foundation.layout;
/* compiled from: ContextualFlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0015\u0010\u0011\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0097\u0001J!\u0010\u0015\u001a\u00020\u0012*\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u0017H\u0097\u0001J\u0015\u0010\u0015\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0097\u0001J\r\u0010\u001b\u001a\u00020\u0012*\u00020\u0012H\u0097\u0001J\u0017\u0010\u001c\u001a\u00020\u0012*\u00020\u00122\b\b\u0003\u0010\u001d\u001a\u00020\u001eH\u0097\u0001J\u001f\u0010\u001f\u001a\u00020\u0012*\u00020\u00122\b\b\u0001\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0097\u0001R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\b\u001a\u00020\u0007X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u00020\u0007X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowRowScopeImpl;", "Landroidx/compose/foundation/layout/FlowRowScope;", "Landroidx/compose/foundation/layout/ContextualFlowRowScope;", "lineIndex", "", "indexInLine", "maxWidthInLine", "Landroidx/compose/ui/unit/Dp;", "maxHeight", "(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIndexInLine", "()I", "getLineIndex", "getMaxHeight-D9Ej5fM", "()F", "F", "getMaxWidthInLine-D9Ej5fM", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment$Vertical;", "alignBy", "alignmentLineBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "alignmentLine", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "alignByBaseline", "fillMaxRowHeight", "fraction", "", "weight", "fill", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextualFlowRowScopeImpl implements androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.ContextualFlowRowScope {
    public static final int $stable = 0;
    private final /* synthetic */ androidx.compose.foundation.layout.FlowRowScopeInstance $$delegate_0;
    private final int indexInLine;
    private final int lineIndex;
    private final float maxHeight;
    private final float maxWidthInLine;

    static {
            return
    }

    private ContextualFlowRowScopeImpl(int r1, int r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.lineIndex = r1
            r0.indexInLine = r2
            r0.maxWidthInLine = r3
            r0.maxHeight = r4
            androidx.compose.foundation.layout.FlowRowScopeInstance r1 = androidx.compose.foundation.layout.FlowRowScopeInstance.INSTANCE
            r0.$$delegate_0 = r1
            return
    }

    public /* synthetic */ ContextualFlowRowScopeImpl(int r1, int r2, float r3, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r2, androidx.compose.ui.Alignment.Vertical r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.align(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, androidx.compose.ui.layout.HorizontalAlignmentLine r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignBy(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignBy(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignByBaseline(androidx.compose.ui.Modifier r2) {
            r1 = this;
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.alignByBaseline(r2)
            return r2
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope
    public androidx.compose.ui.Modifier fillMaxRowHeight(androidx.compose.ui.Modifier r2, float r3) {
            r1 = this;
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.fillMaxRowHeight(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.ContextualFlowRowScope
    public int getIndexInLine() {
            r1 = this;
            int r0 = r1.indexInLine
            return r0
    }

    @Override // androidx.compose.foundation.layout.ContextualFlowRowScope
    public int getLineIndex() {
            r1 = this;
            int r0 = r1.lineIndex
            return r0
    }

    @Override // androidx.compose.foundation.layout.ContextualFlowRowScope
    /* renamed from: getMaxHeight-D9Ej5fM */
    public float mo601getMaxHeightD9Ej5fM() {
            r1 = this;
            float r0 = r1.maxHeight
            return r0
    }

    @Override // androidx.compose.foundation.layout.ContextualFlowRowScope
    /* renamed from: getMaxWidthInLine-D9Ej5fM */
    public float mo602getMaxWidthInLineD9Ej5fM() {
            r1 = this;
            float r0 = r1.maxWidthInLine
            return r0
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier weight(androidx.compose.ui.Modifier r2, float r3, boolean r4) {
            r1 = this;
            androidx.compose.foundation.layout.FlowRowScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.weight(r2, r3, r4)
            return r2
    }
}
