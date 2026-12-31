package androidx.compose.foundation.lazy;
/* compiled from: LazyItemScopeImpl.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ&\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "fraction", "", "widthState", "Landroidx/compose/runtime/State;", "", "heightState", "(FLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V", "getFraction", "()F", "setFraction", "(F)V", "getHeightState", "()Landroidx/compose/runtime/State;", "setHeightState", "(Landroidx/compose/runtime/State;)V", "getWidthState", "setWidthState", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ParentSizeNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float fraction;
    private androidx.compose.runtime.State<java.lang.Integer> heightState;
    private androidx.compose.runtime.State<java.lang.Integer> widthState;

    public ParentSizeNode(float r1, androidx.compose.runtime.State<java.lang.Integer> r2, androidx.compose.runtime.State<java.lang.Integer> r3) {
            r0 = this;
            r0.<init>()
            r0.fraction = r1
            r0.widthState = r2
            r0.heightState = r3
            return
    }

    public /* synthetic */ ParentSizeNode(float r2, androidx.compose.runtime.State r3, androidx.compose.runtime.State r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r1 = this;
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            r1.<init>(r2, r3, r4)
            return
    }

    public final float getFraction() {
            r1 = this;
            float r0 = r1.fraction
            return r0
    }

    public final androidx.compose.runtime.State<java.lang.Integer> getHeightState() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Integer> r0 = r1.heightState
            return r0
    }

    public final androidx.compose.runtime.State<java.lang.Integer> getWidthState() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Integer> r0 = r1.widthState
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            androidx.compose.runtime.State<java.lang.Integer> r0 = r7.widthState
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L25
            java.lang.Object r2 = r0.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 == r1) goto L25
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r2 = r7.fraction
            float r0 = r0 * r2
            int r0 = java.lang.Math.round(r0)
            goto L26
        L25:
            r0 = r1
        L26:
            androidx.compose.runtime.State<java.lang.Integer> r2 = r7.heightState
            if (r2 == 0) goto L48
            java.lang.Object r3 = r2.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 == r1) goto L48
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r3 = r7.fraction
            float r2 = r2 * r3
            int r2 = java.lang.Math.round(r2)
            goto L49
        L48:
            r2 = r1
        L49:
            if (r0 == r1) goto L4d
            r3 = r0
            goto L51
        L4d:
            int r3 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
        L51:
            if (r2 == r1) goto L55
            r4 = r2
            goto L59
        L55:
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r10)
        L59:
            if (r0 == r1) goto L5c
            goto L60
        L5c:
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
        L60:
            if (r2 == r1) goto L63
            goto L67
        L63:
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
        L67:
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r3, r0, r4, r2)
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.foundation.lazy.ParentSizeNode$measure$1 r10 = new androidx.compose.foundation.lazy.ParentSizeNode$measure$1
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

    public final void setFraction(float r1) {
            r0 = this;
            r0.fraction = r1
            return
    }

    public final void setHeightState(androidx.compose.runtime.State<java.lang.Integer> r1) {
            r0 = this;
            r0.heightState = r1
            return
    }

    public final void setWidthState(androidx.compose.runtime.State<java.lang.Integer> r1) {
            r0 = this;
            r0.widthState = r1
            return
    }
}
