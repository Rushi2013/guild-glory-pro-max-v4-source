package androidx.compose.foundation.layout;
/* compiled from: Padding.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J&\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "getPaddingValues", "()Landroidx/compose/foundation/layout/PaddingValues;", "setPaddingValues", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PaddingValuesModifier extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private androidx.compose.foundation.layout.PaddingValues paddingValues;

    public PaddingValuesModifier(androidx.compose.foundation.layout.PaddingValues r1) {
            r0 = this;
            r0.<init>()
            r0.paddingValues = r1
            return
    }

    public final androidx.compose.foundation.layout.PaddingValues getPaddingValues() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, androidx.compose.ui.layout.Measurable r12, long r13) {
            r10 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r10.paddingValues
            androidx.compose.ui.unit.LayoutDirection r1 = r11.getLayoutDirection()
            float r0 = r0.mo632calculateLeftPaddingu2uoSUM(r1)
            r1 = 0
            float r1 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            int r0 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r0, r2)
            if (r0 < 0) goto La9
            androidx.compose.foundation.layout.PaddingValues r0 = r10.paddingValues
            float r0 = r0.mo634calculateTopPaddingD9Ej5fM()
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            int r0 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r0, r2)
            if (r0 < 0) goto La9
            androidx.compose.foundation.layout.PaddingValues r0 = r10.paddingValues
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            float r0 = r0.mo633calculateRightPaddingu2uoSUM(r2)
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            int r0 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r0, r2)
            if (r0 < 0) goto La9
            androidx.compose.foundation.layout.PaddingValues r0 = r10.paddingValues
            float r0 = r0.mo631calculateBottomPaddingD9Ej5fM()
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            int r0 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r0, r1)
            if (r0 < 0) goto La9
            androidx.compose.foundation.layout.PaddingValues r0 = r10.paddingValues
            androidx.compose.ui.unit.LayoutDirection r1 = r11.getLayoutDirection()
            float r0 = r0.mo632calculateLeftPaddingu2uoSUM(r1)
            int r0 = r11.mo367roundToPx0680j_4(r0)
            androidx.compose.foundation.layout.PaddingValues r1 = r10.paddingValues
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            float r1 = r1.mo633calculateRightPaddingu2uoSUM(r2)
            int r1 = r11.mo367roundToPx0680j_4(r1)
            int r0 = r0 + r1
            androidx.compose.foundation.layout.PaddingValues r1 = r10.paddingValues
            float r1 = r1.mo634calculateTopPaddingD9Ej5fM()
            int r1 = r11.mo367roundToPx0680j_4(r1)
            androidx.compose.foundation.layout.PaddingValues r2 = r10.paddingValues
            float r2 = r2.mo631calculateBottomPaddingD9Ej5fM()
            int r2 = r11.mo367roundToPx0680j_4(r2)
            int r1 = r1 + r2
            int r2 = -r0
            int r3 = -r1
            long r2 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r13, r2, r3)
            androidx.compose.ui.layout.Placeable r12 = r12.mo5175measureBRTryo0(r2)
            int r2 = r12.getWidth()
            int r2 = r2 + r0
            int r4 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r13, r2)
            int r0 = r12.getHeight()
            int r0 = r0 + r1
            int r5 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r13, r0)
            androidx.compose.foundation.layout.PaddingValuesModifier$measure$2 r13 = new androidx.compose.foundation.layout.PaddingValuesModifier$measure$2
            r13.<init>(r12, r11, r10)
            r7 = r13
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r11
        La9:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Padding must be non-negative"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    public final void setPaddingValues(androidx.compose.foundation.layout.PaddingValues r1) {
            r0 = this;
            r0.paddingValues = r1
            return
    }
}
