package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldTextLayoutModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B]\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00126\u0010\r\u001a2\u0012\u0004\u0012\u00020\u000f\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0016J^\u0010!\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f26\u0010\r\u001a2\u0012\u0004\u0012\u00020\u000f\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e¢\u0006\u0002\b\u0016J&\u0010\"\u001a\u00020#*\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016ø\u0001\u0000¢\u0006\u0004\b)\u0010*R\"\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001c\u0010\u001dR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "singleLine", "", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZLkotlin/jvm/functions/Function2;)V", "baselineCache", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "getBaselineCache$annotations", "()V", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "updateNode", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldTextLayoutModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> baselineCache;
    private boolean singleLine;
    private androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;

    static {
            return
    }

    public TextFieldTextLayoutModifierNode(androidx.compose.foundation.text.input.internal.TextLayoutState r1, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.ui.text.TextStyle r3, boolean r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.textLayoutState = r1
            r0.singleLine = r4
            r1.setOnTextLayout(r5)
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r0.textLayoutState
            boolean r4 = r0.singleLine
            r5 = r4 ^ 1
            r1.updateNonMeasureInputs(r2, r3, r4, r5)
            return
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
            return
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r7, androidx.compose.ui.layout.Measurable r8, long r9) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r6.textLayoutState
            r1 = r7
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            androidx.compose.ui.unit.LayoutDirection r2 = r7.getLayoutDirection()
            r3 = r6
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r3 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r3
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            java.lang.Object r3 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r3, r4)
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = (androidx.compose.ui.text.font.FontFamily.Resolver) r3
            r4 = r9
            androidx.compose.ui.text.TextLayoutResult r9 = r0.m1218layoutWithNewMeasureInputshBUhpc(r1, r2, r3, r4)
            androidx.compose.ui.unit.Constraints$Companion r10 = androidx.compose.ui.unit.Constraints.Companion
            long r0 = r9.m5757getSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            long r1 = r9.m5757getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            long r2 = r9.m5757getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            long r3 = r9.m5757getSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            long r0 = r10.m6261fitPrioritizingWidthZbe2FdA(r0, r1, r2, r3)
            androidx.compose.ui.layout.Placeable r8 = r8.mo5175measureBRTryo0(r0)
            androidx.compose.foundation.text.input.internal.TextLayoutState r10 = r6.textLayoutState
            boolean r0 = r6.singleLine
            r1 = 0
            if (r0 == 0) goto L5b
            float r0 = r9.getLineBottom(r1)
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            float r0 = r7.mo370toDpu2uoSUM(r0)
            goto L60
        L5b:
            float r0 = (float) r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
        L60:
            r10.m1219setMinHeightForSingleLineField0680j_4(r0)
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r10 = r6.baselineCache
            if (r10 != 0) goto L6f
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r0 = 2
            r10.<init>(r0)
            java.util.Map r10 = (java.util.Map) r10
        L6f:
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline()
            float r1 = r9.getFirstBaseline()
            int r1 = java.lang.Math.round(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.put(r0, r1)
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline()
            float r1 = r9.getLastBaseline()
            int r1 = java.lang.Math.round(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.put(r0, r1)
            r6.baselineCache = r10
            long r0 = r9.m5757getSizeYbymL2g()
            int r10 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            long r0 = r9.m5757getSizeYbymL2g()
            int r9 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r6.baselineCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode$measure$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode$measure$1
            r1.<init>(r8)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.layout.MeasureResult r7 = r7.layout(r10, r9, r0, r1)
            return r7
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            r0.setTextLayoutNodeCoordinates(r2)
            return
    }

    public final void updateNode(androidx.compose.foundation.text.input.internal.TextLayoutState r1, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.ui.text.TextStyle r3, boolean r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r5) {
            r0 = this;
            r0.textLayoutState = r1
            r1.setOnTextLayout(r5)
            r0.singleLine = r4
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r0.textLayoutState
            r5 = r4 ^ 1
            r1.updateNonMeasureInputs(r2, r3, r4, r5)
            return
    }
}
