package androidx.compose.foundation.layout;
/* compiled from: Padding.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BN\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010!\u001a\u00020\u0002H\u0016J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010$H\u0096\u0002J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0002H\u0016J\f\u0010)\u001a\u00020\r*\u00020\fH\u0016R\"\u0010\u0007\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\"\u0010\u0005\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/PaddingNode;", "start", "Landroidx/compose/ui/unit/Dp;", "top", "end", "bottom", "rtlAware", "", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBottom-D9Ej5fM", "()F", "setBottom-0680j_4", "(F)V", "F", "getEnd-D9Ej5fM", "setEnd-0680j_4", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "getStart-D9Ej5fM", "setStart-0680j_4", "getTop-D9Ej5fM", "setTop-0680j_4", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PaddingElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.PaddingNode> {
    private float bottom;
    private float end;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;
    private boolean rtlAware;
    private float start;
    private float top;

    private PaddingElement(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.top = r2
            r0.end = r3
            r0.bottom = r4
            r0.rtlAware = r5
            r0.inspectorInfo = r6
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L20
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 == 0) goto L57
        L20:
            float r1 = r0.top
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L32
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 == 0) goto L57
        L32:
            float r1 = r0.end
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L44
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 == 0) goto L57
        L44:
            float r1 = r0.bottom
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L63
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 == 0) goto L57
            goto L63
        L57:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Padding must be non-negative"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L63:
            return
    }

    public /* synthetic */ PaddingElement(float r11, float r12, float r13, float r14, boolean r15, kotlin.jvm.functions.Function1 r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r10 = this;
            r0 = r17 & 1
            r1 = 0
            if (r0 == 0) goto Lc
            float r0 = (float) r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r3 = r0
            goto Ld
        Lc:
            r3 = r11
        Ld:
            r0 = r17 & 2
            if (r0 == 0) goto L18
            float r0 = (float) r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r4 = r0
            goto L19
        L18:
            r4 = r12
        L19:
            r0 = r17 & 4
            if (r0 == 0) goto L24
            float r0 = (float) r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r5 = r0
            goto L25
        L24:
            r5 = r13
        L25:
            r0 = r17 & 8
            if (r0 == 0) goto L30
            float r0 = (float) r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r9 = 0
            r2 = r10
            r7 = r15
            r8 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ PaddingElement(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.PaddingNode create() {
            r8 = this;
            androidx.compose.foundation.layout.PaddingNode r7 = new androidx.compose.foundation.layout.PaddingNode
            float r1 = r8.start
            float r2 = r8.top
            float r3 = r8.end
            float r4 = r8.bottom
            boolean r5 = r8.rtlAware
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.PaddingNode create() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.layout.PaddingElement
            if (r0 == 0) goto L7
            androidx.compose.foundation.layout.PaddingElement r4 = (androidx.compose.foundation.layout.PaddingElement) r4
            goto L8
        L7:
            r4 = 0
        L8:
            r0 = 0
            if (r4 != 0) goto Lc
            return r0
        Lc:
            float r1 = r3.start
            float r2 = r4.start
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 == 0) goto L3b
            float r1 = r3.top
            float r2 = r4.top
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 == 0) goto L3b
            float r1 = r3.end
            float r2 = r4.end
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 == 0) goto L3b
            float r1 = r3.bottom
            float r2 = r4.bottom
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 == 0) goto L3b
            boolean r1 = r3.rtlAware
            boolean r4 = r4.rtlAware
            if (r1 != r4) goto L3b
            r0 = 1
        L3b:
            return r0
    }

    /* renamed from: getBottom-D9Ej5fM  reason: not valid java name */
    public final float m666getBottomD9Ej5fM() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: getEnd-D9Ej5fM  reason: not valid java name */
    public final float m667getEndD9Ej5fM() {
            r1 = this;
            float r0 = r1.end
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> getInspectorInfo() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r0 = r1.inspectorInfo
            return r0
    }

    public final boolean getRtlAware() {
            r1 = this;
            boolean r0 = r1.rtlAware
            return r0
    }

    /* renamed from: getStart-D9Ej5fM  reason: not valid java name */
    public final float m668getStartD9Ej5fM() {
            r1 = this;
            float r0 = r1.start
            return r0
    }

    /* renamed from: getTop-D9Ej5fM  reason: not valid java name */
    public final float m669getTopD9Ej5fM() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            float r0 = r2.start
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            float r1 = r2.top
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.end
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.bottom
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.rtlAware
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r0 = r1.inspectorInfo
            r0.invoke(r2)
            return
    }

    /* renamed from: setBottom-0680j_4  reason: not valid java name */
    public final void m670setBottom0680j_4(float r1) {
            r0 = this;
            r0.bottom = r1
            return
    }

    /* renamed from: setEnd-0680j_4  reason: not valid java name */
    public final void m671setEnd0680j_4(float r1) {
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
    public final void m672setStart0680j_4(float r1) {
            r0 = this;
            r0.start = r1
            return
    }

    /* renamed from: setTop-0680j_4  reason: not valid java name */
    public final void m673setTop0680j_4(float r1) {
            r0 = this;
            r0.top = r1
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.PaddingNode r2) {
            r1 = this;
            float r0 = r1.start
            r2.m692setStart0680j_4(r0)
            float r0 = r1.top
            r2.m693setTop0680j_4(r0)
            float r0 = r1.end
            r2.m691setEnd0680j_4(r0)
            float r0 = r1.bottom
            r2.m690setBottom0680j_4(r0)
            boolean r0 = r1.rtlAware
            r2.setRtlAware(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.PaddingNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.PaddingNode r1 = (androidx.compose.foundation.layout.PaddingNode) r1
            r0.update2(r1)
            return
    }
}
