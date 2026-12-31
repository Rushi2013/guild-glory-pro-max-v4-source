package androidx.compose.foundation;
/* compiled from: Scroll.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u001c\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0012H\u0016J&\u0010\u0019\u001a\u00020\u001a*\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u001c\u0010!\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\"\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0012H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\f\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "scrollerState", "Landroidx/compose/foundation/ScrollState;", "isReversed", "", "isVertical", "(Landroidx/compose/foundation/ScrollState;ZZ)V", "()Z", "setReversed", "(Z)V", "setVertical", "getScrollerState", "()Landroidx/compose/foundation/ScrollState;", "setScrollerState", "(Landroidx/compose/foundation/ScrollState;)V", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollingLayoutNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    public static final int $stable = 8;
    private boolean isReversed;
    private boolean isVertical;
    private androidx.compose.foundation.ScrollState scrollerState;

    static {
            return
    }

    public ScrollingLayoutNode(androidx.compose.foundation.ScrollState r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.scrollerState = r1
            r0.isReversed = r2
            r0.isVertical = r3
            return
    }

    public final androidx.compose.foundation.ScrollState getScrollerState() {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.scrollerState
            return r0
    }

    public final boolean isReversed() {
            r1 = this;
            boolean r0 = r1.isReversed
            return r0
    }

    public final boolean isVertical() {
            r1 = this;
            boolean r0 = r1.isVertical
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            boolean r1 = r0.isVertical
            if (r1 == 0) goto L9
            int r1 = r2.maxIntrinsicHeight(r3)
            goto L10
        L9:
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.maxIntrinsicHeight(r1)
        L10:
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            boolean r1 = r0.isVertical
            if (r1 == 0) goto Lc
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.maxIntrinsicWidth(r1)
            goto L10
        Lc:
            int r1 = r2.maxIntrinsicWidth(r3)
        L10:
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, androidx.compose.ui.layout.Measurable r12, long r13) {
            r10 = this;
            boolean r0 = r10.isVertical
            if (r0 == 0) goto L7
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L9
        L7:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L9:
            androidx.compose.foundation.CheckScrollableContainerConstraintsKt.m264checkScrollableContainerConstraintsK40F9xA(r13, r0)
            boolean r0 = r10.isVertical
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L15
            r7 = r1
            goto L1a
        L15:
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r13)
            r7 = r0
        L1a:
            boolean r0 = r10.isVertical
            if (r0 == 0) goto L22
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r13)
        L22:
            r5 = r1
            r8 = 5
            r9 = 0
            r4 = 0
            r6 = 0
            r2 = r13
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r2, r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.layout.Placeable r12 = r12.mo5175measureBRTryo0(r0)
            int r0 = r12.getWidth()
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r13)
            int r3 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            int r0 = r12.getHeight()
            int r13 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r13)
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r0, r13)
            int r13 = r12.getHeight()
            int r13 = r13 - r4
            int r14 = r12.getWidth()
            int r14 = r14 - r3
            boolean r0 = r10.isVertical
            if (r0 == 0) goto L57
            goto L58
        L57:
            r13 = r14
        L58:
            androidx.compose.foundation.ScrollState r14 = r10.scrollerState
            r14.setMaxValue$foundation_release(r13)
            androidx.compose.foundation.ScrollState r14 = r10.scrollerState
            boolean r0 = r10.isVertical
            if (r0 == 0) goto L65
            r0 = r4
            goto L66
        L65:
            r0 = r3
        L66:
            r14.setViewportSize$foundation_release(r0)
            androidx.compose.foundation.ScrollingLayoutNode$measure$1 r14 = new androidx.compose.foundation.ScrollingLayoutNode$measure$1
            r14.<init>(r10, r13, r12)
            r6 = r14
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r5 = 0
            r2 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r11
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            boolean r1 = r0.isVertical
            if (r1 == 0) goto L9
            int r1 = r2.minIntrinsicHeight(r3)
            goto L10
        L9:
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.minIntrinsicHeight(r1)
        L10:
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            boolean r1 = r0.isVertical
            if (r1 == 0) goto Lc
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.minIntrinsicWidth(r1)
            goto L10
        Lc:
            int r1 = r2.minIntrinsicWidth(r3)
        L10:
            return r1
    }

    public final void setReversed(boolean r1) {
            r0 = this;
            r0.isReversed = r1
            return
    }

    public final void setScrollerState(androidx.compose.foundation.ScrollState r1) {
            r0 = this;
            r0.scrollerState = r1
            return
    }

    public final void setVertical(boolean r1) {
            r0 = this;
            r0.isVertical = r1
            return
    }
}
