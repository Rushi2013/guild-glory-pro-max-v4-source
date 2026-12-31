package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020 H\u0016J\u001c\u0010%\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010&\u001a\u00020 H\u0016J&\u0010'\u001a\u00020(*\u00020)2\u0006\u0010\"\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001c\u0010.\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020 H\u0016J\u001c\u0010/\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010&\u001a\u00020 H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u0005\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\"\u0010\u0003\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\u001e\u0010\u001a\u001a\u00020\u001b*\u00020\u001c8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "maxWidth", "maxHeight", "enforceIncoming", "", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEnforceIncoming", "()Z", "setEnforceIncoming", "(Z)V", "getMaxHeight-D9Ej5fM", "()F", "setMaxHeight-0680j_4", "(F)V", "F", "getMaxWidth-D9Ej5fM", "setMaxWidth-0680j_4", "getMinHeight-D9Ej5fM", "setMinHeight-0680j_4", "getMinWidth-D9Ej5fM", "setMinWidth-0680j_4", "targetConstraints", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/Density;", "getTargetConstraints-OenEA2s", "(Landroidx/compose/ui/unit/Density;)J", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SizeNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private boolean enforceIncoming;
    private float maxHeight;
    private float maxWidth;
    private float minHeight;
    private float minWidth;

    private SizeNode(float r1, float r2, float r3, float r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.minWidth = r1
            r0.minHeight = r2
            r0.maxWidth = r3
            r0.maxHeight = r4
            r0.enforceIncoming = r5
            return
    }

    public /* synthetic */ SizeNode(float r8, float r9, float r10, float r11, boolean r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 1
            if (r14 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r8 = androidx.compose.ui.unit.Dp.Companion
            float r8 = r8.m6319getUnspecifiedD9Ej5fM()
        La:
            r1 = r8
            r8 = r13 & 2
            if (r8 == 0) goto L15
            androidx.compose.ui.unit.Dp$Companion r8 = androidx.compose.ui.unit.Dp.Companion
            float r9 = r8.m6319getUnspecifiedD9Ej5fM()
        L15:
            r2 = r9
            r8 = r13 & 4
            if (r8 == 0) goto L20
            androidx.compose.ui.unit.Dp$Companion r8 = androidx.compose.ui.unit.Dp.Companion
            float r10 = r8.m6319getUnspecifiedD9Ej5fM()
        L20:
            r3 = r10
            r8 = r13 & 8
            if (r8 == 0) goto L2b
            androidx.compose.ui.unit.Dp$Companion r8 = androidx.compose.ui.unit.Dp.Companion
            float r11 = r8.m6319getUnspecifiedD9Ej5fM()
        L2b:
            r4 = r11
            r6 = 0
            r0 = r7
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ SizeNode(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: getTargetConstraints-OenEA2s  reason: not valid java name */
    private final long m734getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density r8) {
            r7 = this;
            float r0 = r7.maxWidth
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r1)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L1d
            float r0 = r7.maxWidth
            int r0 = r8.mo367roundToPx0680j_4(r0)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            goto L1e
        L1d:
            r0 = r1
        L1e:
            float r3 = r7.maxHeight
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            float r4 = r4.m6319getUnspecifiedD9Ej5fM()
            boolean r3 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r4)
            if (r3 != 0) goto L37
            float r3 = r7.maxHeight
            int r3 = r8.mo367roundToPx0680j_4(r3)
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
            goto L38
        L37:
            r3 = r1
        L38:
            float r4 = r7.minWidth
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r4, r5)
            if (r4 != 0) goto L57
            float r4 = r7.minWidth
            int r4 = r8.mo367roundToPx0680j_4(r4)
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r4, r0)
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r2)
            if (r4 == r1) goto L57
            goto L58
        L57:
            r4 = r2
        L58:
            float r5 = r7.minHeight
            androidx.compose.ui.unit.Dp$Companion r6 = androidx.compose.ui.unit.Dp.Companion
            float r6 = r6.m6319getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r5, r6)
            if (r5 != 0) goto L77
            float r5 = r7.minHeight
            int r8 = r8.mo367roundToPx0680j_4(r5)
            int r8 = kotlin.ranges.RangesKt.coerceAtMost(r8, r3)
            int r8 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r2)
            if (r8 == r1) goto L77
            r2 = r8
        L77:
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r2, r3)
            return r0
    }

    public final boolean getEnforceIncoming() {
            r1 = this;
            boolean r0 = r1.enforceIncoming
            return r0
    }

    /* renamed from: getMaxHeight-D9Ej5fM  reason: not valid java name */
    public final float m735getMaxHeightD9Ej5fM() {
            r1 = this;
            float r0 = r1.maxHeight
            return r0
    }

    /* renamed from: getMaxWidth-D9Ej5fM  reason: not valid java name */
    public final float m736getMaxWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.maxWidth
            return r0
    }

    /* renamed from: getMinHeight-D9Ej5fM  reason: not valid java name */
    public final float m737getMinHeightD9Ej5fM() {
            r1 = this;
            float r0 = r1.minHeight
            return r0
    }

    /* renamed from: getMinWidth-D9Ej5fM  reason: not valid java name */
    public final float m738getMinWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.minWidth
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            long r0 = r2.m734getTargetConstraintsOenEA2s(r3)
            boolean r3 = androidx.compose.ui.unit.Constraints.m6249getHasFixedHeightimpl(r0)
            if (r3 == 0) goto L11
            int r3 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r0)
            goto L19
        L11:
            int r3 = r4.maxIntrinsicHeight(r5)
            int r3 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r0, r3)
        L19:
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            long r0 = r2.m734getTargetConstraintsOenEA2s(r3)
            boolean r3 = androidx.compose.ui.unit.Constraints.m6250getHasFixedWidthimpl(r0)
            if (r3 == 0) goto L11
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            goto L19
        L11:
            int r3 = r4.maxIntrinsicWidth(r5)
            int r3 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r0, r3)
        L19:
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            r0 = r8
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            long r0 = r7.m734getTargetConstraintsOenEA2s(r0)
            boolean r2 = r7.enforceIncoming
            if (r2 == 0) goto L11
            long r10 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r10, r0)
            goto L91
        L11:
            float r2 = r7.minWidth
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 != 0) goto L24
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            goto L30
        L24:
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r3)
        L30:
            float r3 = r7.maxWidth
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            float r4 = r4.m6319getUnspecifiedD9Ej5fM()
            boolean r3 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r4)
            if (r3 != 0) goto L43
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            goto L4f
        L43:
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            int r4 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r4)
        L4f:
            float r4 = r7.minHeight
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r4, r5)
            if (r4 != 0) goto L62
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r0)
            goto L6e
        L62:
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r10)
            int r5 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r0)
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r4, r5)
        L6e:
            float r5 = r7.maxHeight
            androidx.compose.ui.unit.Dp$Companion r6 = androidx.compose.ui.unit.Dp.Companion
            float r6 = r6.m6319getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r5, r6)
            if (r5 != 0) goto L81
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r0)
            goto L8d
        L81:
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            int r11 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r0)
            int r10 = kotlin.ranges.RangesKt.coerceAtLeast(r10, r11)
        L8d:
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r2, r3, r4, r10)
        L91:
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.foundation.layout.SizeNode$measure$1 r10 = new androidx.compose.foundation.layout.SizeNode$measure$1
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
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            long r0 = r2.m734getTargetConstraintsOenEA2s(r3)
            boolean r3 = androidx.compose.ui.unit.Constraints.m6249getHasFixedHeightimpl(r0)
            if (r3 == 0) goto L11
            int r3 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r0)
            goto L19
        L11:
            int r3 = r4.minIntrinsicHeight(r5)
            int r3 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r0, r3)
        L19:
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            long r0 = r2.m734getTargetConstraintsOenEA2s(r3)
            boolean r3 = androidx.compose.ui.unit.Constraints.m6250getHasFixedWidthimpl(r0)
            if (r3 == 0) goto L11
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            goto L19
        L11:
            int r3 = r4.minIntrinsicWidth(r5)
            int r3 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r0, r3)
        L19:
            return r3
    }

    public final void setEnforceIncoming(boolean r1) {
            r0 = this;
            r0.enforceIncoming = r1
            return
    }

    /* renamed from: setMaxHeight-0680j_4  reason: not valid java name */
    public final void m739setMaxHeight0680j_4(float r1) {
            r0 = this;
            r0.maxHeight = r1
            return
    }

    /* renamed from: setMaxWidth-0680j_4  reason: not valid java name */
    public final void m740setMaxWidth0680j_4(float r1) {
            r0 = this;
            r0.maxWidth = r1
            return
    }

    /* renamed from: setMinHeight-0680j_4  reason: not valid java name */
    public final void m741setMinHeight0680j_4(float r1) {
            r0 = this;
            r0.minHeight = r1
            return
    }

    /* renamed from: setMinWidth-0680j_4  reason: not valid java name */
    public final void m742setMinWidth0680j_4(float r1) {
            r0 = this;
            r0.minWidth = r1
            return
    }
}
