package androidx.compose.foundation.layout;
/* compiled from: Padding.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ&\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\"\u0010\u0005\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/foundation/layout/PaddingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "start", "Landroidx/compose/ui/unit/Dp;", "top", "end", "bottom", "rtlAware", "", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBottom-D9Ej5fM", "()F", "setBottom-0680j_4", "(F)V", "F", "getEnd-D9Ej5fM", "setEnd-0680j_4", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "getStart-D9Ej5fM", "setStart-0680j_4", "getTop-D9Ej5fM", "setTop-0680j_4", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PaddingNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float bottom;
    private float end;
    private boolean rtlAware;
    private float start;
    private float top;

    private PaddingNode(float r1, float r2, float r3, float r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.top = r2
            r0.end = r3
            r0.bottom = r4
            r0.rtlAware = r5
            return
    }

    public /* synthetic */ PaddingNode(float r9, float r10, float r11, float r12, boolean r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r8 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto La
            float r9 = (float) r0
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
        La:
            r2 = r9
            r9 = r14 & 2
            if (r9 == 0) goto L14
            float r9 = (float) r0
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
        L14:
            r3 = r10
            r9 = r14 & 4
            if (r9 == 0) goto L1e
            float r9 = (float) r0
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
        L1e:
            r4 = r11
            r9 = r14 & 8
            if (r9 == 0) goto L28
            float r9 = (float) r0
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
        L28:
            r5 = r12
            r7 = 0
            r1 = r8
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ PaddingNode(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: getBottom-D9Ej5fM  reason: not valid java name */
    public final float m686getBottomD9Ej5fM() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: getEnd-D9Ej5fM  reason: not valid java name */
    public final float m687getEndD9Ej5fM() {
            r1 = this;
            float r0 = r1.end
            return r0
    }

    public final boolean getRtlAware() {
            r1 = this;
            boolean r0 = r1.rtlAware
            return r0
    }

    /* renamed from: getStart-D9Ej5fM  reason: not valid java name */
    public final float m688getStartD9Ej5fM() {
            r1 = this;
            float r0 = r1.start
            return r0
    }

    /* renamed from: getTop-D9Ej5fM  reason: not valid java name */
    public final float m689getTopD9Ej5fM() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, androidx.compose.ui.layout.Measurable r12, long r13) {
            r10 = this;
            float r0 = r10.start
            int r0 = r11.mo367roundToPx0680j_4(r0)
            float r1 = r10.end
            int r1 = r11.mo367roundToPx0680j_4(r1)
            int r0 = r0 + r1
            float r1 = r10.top
            int r1 = r11.mo367roundToPx0680j_4(r1)
            float r2 = r10.bottom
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
            androidx.compose.foundation.layout.PaddingNode$measure$1 r13 = new androidx.compose.foundation.layout.PaddingNode$measure$1
            r13.<init>(r10, r12, r11)
            r7 = r13
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    /* renamed from: setBottom-0680j_4  reason: not valid java name */
    public final void m690setBottom0680j_4(float r1) {
            r0 = this;
            r0.bottom = r1
            return
    }

    /* renamed from: setEnd-0680j_4  reason: not valid java name */
    public final void m691setEnd0680j_4(float r1) {
            r0 = this;
            r0.end = r1
            return
    }

    public final void setRtlAware(boolean r1) {
            r0 = this;
            r0.rtlAware = r1
            return
    }

    /* renamed from: setStart-0680j_4  reason: not valid java name */
    public final void m692setStart0680j_4(float r1) {
            r0 = this;
            r0.start = r1
            return
    }

    /* renamed from: setTop-0680j_4  reason: not valid java name */
    public final void m693setTop0680j_4(float r1) {
            r0 = this;
            r0.top = r1
            return
    }
}
