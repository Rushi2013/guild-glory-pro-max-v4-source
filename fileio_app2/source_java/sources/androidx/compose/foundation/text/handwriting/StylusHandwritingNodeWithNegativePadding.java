package androidx.compose.foundation.text.handwriting;
/* compiled from: StylusHandwriting.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0005H\u0016J&\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/handwriting/StylusHandwritingNodeWithNegativePadding;", "Landroidx/compose/foundation/text/handwriting/StylusHandwritingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "onHandwritingSlopExceeded", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "sharePointerInputWithSiblings", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StylusHandwritingNodeWithNegativePadding extends androidx.compose.foundation.text.handwriting.StylusHandwritingNode implements androidx.compose.ui.node.LayoutModifierNode {
    public static final int $stable = 0;

    static {
            return
    }

    public StylusHandwritingNodeWithNegativePadding(kotlin.jvm.functions.Function0<java.lang.Boolean> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r12, androidx.compose.ui.layout.Measurable r13, long r14) {
            r11 = this;
            float r0 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.getHandwritingBoundsVerticalOffset()
            int r0 = r12.mo367roundToPx0680j_4(r0)
            float r1 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.getHandwritingBoundsHorizontalOffset()
            int r1 = r12.mo367roundToPx0680j_4(r1)
            int r2 = r1 * 2
            int r3 = r0 * 2
            long r14 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r14, r2, r3)
            androidx.compose.ui.layout.Placeable r13 = r13.mo5175measureBRTryo0(r14)
            int r14 = r13.getHeight()
            int r6 = r14 - r3
            int r14 = r13.getWidth()
            int r5 = r14 - r2
            androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding$measure$1 r14 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNodeWithNegativePadding$measure$1
            r14.<init>(r13, r1, r0)
            r8 = r14
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r9 = 4
            r10 = 0
            r7 = 0
            r4 = r12
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r4, r5, r6, r7, r8, r9, r10)
            return r12
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public boolean sharePointerInputWithSiblings() {
            r1 = this;
            r0 = 1
            return r0
    }
}
