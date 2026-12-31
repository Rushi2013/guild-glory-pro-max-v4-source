package androidx.compose.foundation.layout;
/* compiled from: AlignmentLine.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B6\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\u0010\rJ\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\f\u0010\u001f\u001a\u00020\u000b*\u00020\nH\u0016R\u0019\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\"\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineOffsetDpElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/AlignmentLineOffsetDpNode;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "before", "Landroidx/compose/ui/unit/Dp;", "after", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/layout/AlignmentLine;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAfter-D9Ej5fM", "()F", "F", "getAlignmentLine", "()Landroidx/compose/ui/layout/AlignmentLine;", "getBefore-D9Ej5fM", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "create", "equals", "", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AlignmentLineOffsetDpElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.AlignmentLineOffsetDpNode> {
    private final float after;
    private final androidx.compose.ui.layout.AlignmentLine alignmentLine;
    private final float before;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;

    private AlignmentLineOffsetDpElement(androidx.compose.ui.layout.AlignmentLine r1, float r2, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>()
            r0.alignmentLine = r1
            r0.before = r2
            r0.after = r3
            r0.inspectorInfo = r4
            r1 = 0
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 >= 0) goto L1c
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            float r4 = r4.m6319getUnspecifiedD9Ej5fM()
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r4)
            if (r2 == 0) goto L2d
        L1c:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L39
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r1)
            if (r1 == 0) goto L2d
            goto L39
        L2d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Padding from alignment line must be a non-negative number"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L39:
            return
    }

    public /* synthetic */ AlignmentLineOffsetDpElement(androidx.compose.ui.layout.AlignmentLine r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.AlignmentLineOffsetDpNode create() {
            r5 = this;
            androidx.compose.foundation.layout.AlignmentLineOffsetDpNode r0 = new androidx.compose.foundation.layout.AlignmentLineOffsetDpNode
            androidx.compose.ui.layout.AlignmentLine r1 = r5.alignmentLine
            float r2 = r5.before
            float r3 = r5.after
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.AlignmentLineOffsetDpNode create() {
            r1 = this;
            androidx.compose.foundation.layout.AlignmentLineOffsetDpNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.AlignmentLineOffsetDpElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.AlignmentLineOffsetDpElement r5 = (androidx.compose.foundation.layout.AlignmentLineOffsetDpElement) r5
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r1 = 0
            if (r5 != 0) goto L10
            return r1
        L10:
            androidx.compose.ui.layout.AlignmentLine r2 = r4.alignmentLine
            androidx.compose.ui.layout.AlignmentLine r3 = r5.alignmentLine
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L2f
            float r2 = r4.before
            float r3 = r5.before
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 == 0) goto L2f
            float r2 = r4.after
            float r5 = r5.after
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r5)
            if (r5 == 0) goto L2f
            goto L30
        L2f:
            r0 = r1
        L30:
            return r0
    }

    /* renamed from: getAfter-D9Ej5fM  reason: not valid java name */
    public final float m539getAfterD9Ej5fM() {
            r1 = this;
            float r0 = r1.after
            return r0
    }

    public final androidx.compose.ui.layout.AlignmentLine getAlignmentLine() {
            r1 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            return r0
    }

    /* renamed from: getBefore-D9Ej5fM  reason: not valid java name */
    public final float m540getBeforeD9Ej5fM() {
            r1 = this;
            float r0 = r1.before
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> getInspectorInfo() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r0 = r1.inspectorInfo
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r2.alignmentLine
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r2.before
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.after
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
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

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.AlignmentLineOffsetDpNode r2) {
            r1 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            r2.setAlignmentLine(r0)
            float r0 = r1.before
            r2.m544setBefore0680j_4(r0)
            float r0 = r1.after
            r2.m543setAfter0680j_4(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.AlignmentLineOffsetDpNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.AlignmentLineOffsetDpNode r1 = (androidx.compose.foundation.layout.AlignmentLineOffsetDpNode) r1
            r0.update2(r1)
            return
    }
}
