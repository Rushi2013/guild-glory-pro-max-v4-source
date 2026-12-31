package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\u0010\fJ&\u0010\u0019\u001a\u00020\u001a*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!R,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/WrapContentNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "direction", "Landroidx/compose/foundation/layout/Direction;", "unbounded", "", "alignmentCallback", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntOffset;", "(Landroidx/compose/foundation/layout/Direction;ZLkotlin/jvm/functions/Function2;)V", "getAlignmentCallback", "()Lkotlin/jvm/functions/Function2;", "setAlignmentCallback", "(Lkotlin/jvm/functions/Function2;)V", "getDirection", "()Landroidx/compose/foundation/layout/Direction;", "setDirection", "(Landroidx/compose/foundation/layout/Direction;)V", "getUnbounded", "()Z", "setUnbounded", "(Z)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WrapContentNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> alignmentCallback;
    private androidx.compose.foundation.layout.Direction direction;
    private boolean unbounded;

    public WrapContentNode(androidx.compose.foundation.layout.Direction r1, boolean r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> r3) {
            r0 = this;
            r0.<init>()
            r0.direction = r1
            r0.unbounded = r2
            r0.alignmentCallback = r3
            return
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> getAlignmentCallback() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> r0 = r1.alignmentCallback
            return r0
    }

    public final androidx.compose.foundation.layout.Direction getDirection() {
            r1 = this;
            androidx.compose.foundation.layout.Direction r0 = r1.direction
            return r0
    }

    public final boolean getUnbounded() {
            r1 = this;
            boolean r0 = r1.unbounded
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r15, androidx.compose.ui.layout.Measurable r16, long r17) {
            r14 = this;
            r6 = r14
            androidx.compose.foundation.layout.Direction r0 = r6.direction
            androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Vertical
            r2 = 0
            if (r0 == r1) goto La
            r0 = r2
            goto Le
        La:
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r17)
        Le:
            androidx.compose.foundation.layout.Direction r1 = r6.direction
            androidx.compose.foundation.layout.Direction r3 = androidx.compose.foundation.layout.Direction.Horizontal
            if (r1 == r3) goto L15
            goto L19
        L15:
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r17)
        L19:
            androidx.compose.foundation.layout.Direction r1 = r6.direction
            androidx.compose.foundation.layout.Direction r3 = androidx.compose.foundation.layout.Direction.Vertical
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r3) goto L28
            boolean r1 = r6.unbounded
            if (r1 == 0) goto L28
            r1 = r4
            goto L2c
        L28:
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r17)
        L2c:
            androidx.compose.foundation.layout.Direction r3 = r6.direction
            androidx.compose.foundation.layout.Direction r5 = androidx.compose.foundation.layout.Direction.Horizontal
            if (r3 == r5) goto L37
            boolean r3 = r6.unbounded
            if (r3 == 0) goto L37
            goto L3b
        L37:
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r17)
        L3b:
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r0, r1, r2, r4)
            r2 = r16
            androidx.compose.ui.layout.Placeable r3 = r2.mo5175measureBRTryo0(r0)
            int r0 = r3.getWidth()
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r17)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r17)
            int r8 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            int r0 = r3.getHeight()
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r17)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r17)
            int r9 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            androidx.compose.foundation.layout.WrapContentNode$measure$1 r7 = new androidx.compose.foundation.layout.WrapContentNode$measure$1
            r0 = r7
            r1 = r14
            r2 = r8
            r4 = r9
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r11 = r7
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r12 = 4
            r13 = 0
            r10 = 0
            r7 = r15
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    public final void setAlignmentCallback(kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> r1) {
            r0 = this;
            r0.alignmentCallback = r1
            return
    }

    public final void setDirection(androidx.compose.foundation.layout.Direction r1) {
            r0 = this;
            r0.direction = r1
            return
    }

    public final void setUnbounded(boolean r1) {
            r0 = this;
            r0.unbounded = r1
            return
    }
}
