package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BN\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0013\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\f\u0010\u0019\u001a\u00020\r*\u00020\fH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/SizeNode;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "maxWidth", "maxHeight", "enforceIncoming", "", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SizeElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.SizeNode> {
    private final boolean enforceIncoming;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;
    private final float maxHeight;
    private final float maxWidth;
    private final float minHeight;
    private final float minWidth;

    private SizeElement(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.minWidth = r1
            r0.minHeight = r2
            r0.maxWidth = r3
            r0.maxHeight = r4
            r0.enforceIncoming = r5
            r0.inspectorInfo = r6
            return
    }

    public /* synthetic */ SizeElement(float r10, float r11, float r12, float r13, boolean r14, kotlin.jvm.functions.Function1 r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r9 = this;
            r0 = r16 & 1
            if (r0 == 0) goto Lc
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            r2 = r0
            goto Ld
        Lc:
            r2 = r10
        Ld:
            r0 = r16 & 2
            if (r0 == 0) goto L19
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            r3 = r0
            goto L1a
        L19:
            r3 = r11
        L1a:
            r0 = r16 & 4
            if (r0 == 0) goto L26
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            r4 = r0
            goto L27
        L26:
            r4 = r12
        L27:
            r0 = r16 & 8
            if (r0 == 0) goto L33
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            r5 = r0
            goto L34
        L33:
            r5 = r13
        L34:
            r8 = 0
            r1 = r9
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ SizeElement(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.SizeNode create() {
            r8 = this;
            androidx.compose.foundation.layout.SizeNode r7 = new androidx.compose.foundation.layout.SizeNode
            float r1 = r8.minWidth
            float r2 = r8.minHeight
            float r3 = r8.maxWidth
            float r4 = r8.maxHeight
            boolean r5 = r8.enforceIncoming
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.SizeNode create() {
            r1 = this;
            androidx.compose.foundation.layout.SizeNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.SizeElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.minWidth
            androidx.compose.foundation.layout.SizeElement r5 = (androidx.compose.foundation.layout.SizeElement) r5
            float r3 = r5.minWidth
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.minHeight
            float r3 = r5.minHeight
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r4.maxWidth
            float r3 = r5.maxWidth
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r4.maxHeight
            float r3 = r5.maxHeight
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.enforceIncoming
            boolean r5 = r5.enforceIncoming
            if (r1 == r5) goto L3f
            return r2
        L3f:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            float r0 = r2.minWidth
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            float r1 = r2.minHeight
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.maxWidth
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.maxHeight
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.enforceIncoming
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

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.SizeNode r2) {
            r1 = this;
            float r0 = r1.minWidth
            r2.m742setMinWidth0680j_4(r0)
            float r0 = r1.minHeight
            r2.m741setMinHeight0680j_4(r0)
            float r0 = r1.maxWidth
            r2.m740setMaxWidth0680j_4(r0)
            float r0 = r1.maxHeight
            r2.m739setMaxHeight0680j_4(r0)
            boolean r0 = r1.enforceIncoming
            r2.setEnforceIncoming(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.SizeNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.SizeNode r1 = (androidx.compose.foundation.layout.SizeNode) r1
            r0.update2(r1)
            return
    }
}
