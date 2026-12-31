package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001c\u0010\u0014\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J&\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001c\u0010\u001f\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000fH\u0016R\"\u0010\u0005\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMinHeight-D9Ej5fM", "()F", "setMinHeight-0680j_4", "(F)V", "F", "getMinWidth-D9Ej5fM", "setMinWidth-0680j_4", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class UnspecifiedConstraintsNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float minHeight;
    private float minWidth;

    private UnspecifiedConstraintsNode(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.minWidth = r1
            r0.minHeight = r2
            return
    }

    public /* synthetic */ UnspecifiedConstraintsNode(float r1, float r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    public /* synthetic */ UnspecifiedConstraintsNode(float r1, float r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    /* renamed from: getMinHeight-D9Ej5fM  reason: not valid java name */
    public final float m745getMinHeightD9Ej5fM() {
            r1 = this;
            float r0 = r1.minHeight
            return r0
    }

    /* renamed from: getMinWidth-D9Ej5fM  reason: not valid java name */
    public final float m746getMinWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.minWidth
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            int r3 = r3.maxIntrinsicHeight(r4)
            float r4 = r1.minHeight
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r4, r0)
            if (r4 != 0) goto L19
            float r4 = r1.minHeight
            int r2 = r2.mo367roundToPx0680j_4(r4)
            goto L1a
        L19:
            r2 = 0
        L1a:
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            int r3 = r3.maxIntrinsicWidth(r4)
            float r4 = r1.minWidth
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r4, r0)
            if (r4 != 0) goto L19
            float r4 = r1.minWidth
            int r2 = r2.mo367roundToPx0680j_4(r4)
            goto L1a
        L19:
            r2 = 0
        L1a:
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            float r0 = r7.minWidth
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r1)
            r1 = 0
            if (r0 != 0) goto L28
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
            if (r0 != 0) goto L28
            float r0 = r7.minWidth
            int r0 = r8.mo367roundToPx0680j_4(r0)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r2)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            goto L2c
        L28:
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
        L2c:
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            float r3 = r7.minHeight
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            float r4 = r4.m6319getUnspecifiedD9Ej5fM()
            boolean r3 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r4)
            if (r3 != 0) goto L57
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r10)
            if (r3 != 0) goto L57
            float r3 = r7.minHeight
            int r3 = r8.mo367roundToPx0680j_4(r3)
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            int r3 = kotlin.ranges.RangesKt.coerceAtMost(r3, r4)
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r1)
            goto L5b
        L57:
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r10)
        L5b:
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r0, r2, r1, r10)
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.foundation.layout.UnspecifiedConstraintsNode$measure$1 r10 = new androidx.compose.foundation.layout.UnspecifiedConstraintsNode$measure$1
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

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            int r3 = r3.minIntrinsicHeight(r4)
            float r4 = r1.minHeight
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r4, r0)
            if (r4 != 0) goto L19
            float r4 = r1.minHeight
            int r2 = r2.mo367roundToPx0680j_4(r4)
            goto L1a
        L19:
            r2 = 0
        L1a:
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            int r3 = r3.minIntrinsicWidth(r4)
            float r4 = r1.minWidth
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r4, r0)
            if (r4 != 0) goto L19
            float r4 = r1.minWidth
            int r2 = r2.mo367roundToPx0680j_4(r4)
            goto L1a
        L19:
            r2 = 0
        L1a:
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
            return r2
    }

    /* renamed from: setMinHeight-0680j_4  reason: not valid java name */
    public final void m747setMinHeight0680j_4(float r1) {
            r0 = this;
            r0.minHeight = r1
            return
    }

    /* renamed from: setMinWidth-0680j_4  reason: not valid java name */
    public final void m748setMinWidth0680j_4(float r1) {
            r0 = this;
            r0.minWidth = r1
            return
    }
}
