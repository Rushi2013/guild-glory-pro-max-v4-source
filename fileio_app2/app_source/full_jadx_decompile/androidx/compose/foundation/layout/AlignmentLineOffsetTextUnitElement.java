package androidx.compose.foundation.layout;
/* compiled from: AlignmentLine.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B6\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\u0010\rJ\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\f\u0010\u001f\u001a\u00020\u000b*\u00020\nH\u0016R\u0019\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\"\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "before", "Landroidx/compose/ui/unit/TextUnit;", "after", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/layout/AlignmentLine;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAfter-XSAIIZE", "()J", "J", "getAlignmentLine", "()Landroidx/compose/ui/layout/AlignmentLine;", "getBefore-XSAIIZE", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "create", "equals", "", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AlignmentLineOffsetTextUnitElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode> {
    private final long after;
    private final androidx.compose.ui.layout.AlignmentLine alignmentLine;
    private final long before;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;

    private AlignmentLineOffsetTextUnitElement(androidx.compose.ui.layout.AlignmentLine r1, long r2, long r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.alignmentLine = r1
            r0.before = r2
            r0.after = r4
            r0.inspectorInfo = r6
            return
    }

    public /* synthetic */ AlignmentLineOffsetTextUnitElement(androidx.compose.ui.layout.AlignmentLine r1, long r2, long r4, kotlin.jvm.functions.Function1 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r4, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode create() {
            r8 = this;
            androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode r7 = new androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode
            androidx.compose.ui.layout.AlignmentLine r1 = r8.alignmentLine
            long r2 = r8.before
            long r4 = r8.after
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r4, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode create() {
            r1 = this;
            androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitElement r7 = (androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitElement) r7
            goto Lc
        Lb:
            r7 = 0
        Lc:
            r1 = 0
            if (r7 != 0) goto L10
            return r1
        L10:
            androidx.compose.ui.layout.AlignmentLine r2 = r6.alignmentLine
            androidx.compose.ui.layout.AlignmentLine r3 = r7.alignmentLine
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L2f
            long r2 = r6.before
            long r4 = r7.before
            boolean r2 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r2, r4)
            if (r2 == 0) goto L2f
            long r2 = r6.after
            long r4 = r7.after
            boolean r7 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r2, r4)
            if (r7 == 0) goto L2f
            goto L30
        L2f:
            r0 = r1
        L30:
            return r0
    }

    /* renamed from: getAfter-XSAIIZE  reason: not valid java name */
    public final long m545getAfterXSAIIZE() {
            r2 = this;
            long r0 = r2.after
            return r0
    }

    public final androidx.compose.ui.layout.AlignmentLine getAlignmentLine() {
            r1 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
            return r0
    }

    /* renamed from: getBefore-XSAIIZE  reason: not valid java name */
    public final long m546getBeforeXSAIIZE() {
            r2 = this;
            long r0 = r2.before
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> getInspectorInfo() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r0 = r1.inspectorInfo
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r3.alignmentLine
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.before
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.after
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r1)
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
    public void update2(androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode r3) {
            r2 = this;
            androidx.compose.ui.layout.AlignmentLine r0 = r2.alignmentLine
            r3.setAlignmentLine(r0)
            long r0 = r2.before
            r3.m550setBeforeR2X_6o(r0)
            long r0 = r2.after
            r3.m549setAfterR2X_6o(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode r1 = (androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitNode) r1
            r0.update2(r1)
            return
    }
}
