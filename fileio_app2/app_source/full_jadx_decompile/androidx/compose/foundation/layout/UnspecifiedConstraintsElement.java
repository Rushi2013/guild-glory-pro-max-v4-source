package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0016R\u0019\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMinHeight-D9Ej5fM", "()F", "F", "getMinWidth-D9Ej5fM", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class UnspecifiedConstraintsElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.UnspecifiedConstraintsNode> {
    private final float minHeight;
    private final float minWidth;

    private UnspecifiedConstraintsElement(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.minWidth = r1
            r0.minHeight = r2
            return
    }

    public /* synthetic */ UnspecifiedConstraintsElement(float r1, float r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    public /* synthetic */ UnspecifiedConstraintsElement(float r1, float r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.UnspecifiedConstraintsNode create() {
            r4 = this;
            androidx.compose.foundation.layout.UnspecifiedConstraintsNode r0 = new androidx.compose.foundation.layout.UnspecifiedConstraintsNode
            float r1 = r4.minWidth
            float r2 = r4.minHeight
            r3 = 0
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.UnspecifiedConstraintsNode create() {
            r1 = this;
            androidx.compose.foundation.layout.UnspecifiedConstraintsNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.layout.UnspecifiedConstraintsElement
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            float r0 = r3.minWidth
            androidx.compose.foundation.layout.UnspecifiedConstraintsElement r4 = (androidx.compose.foundation.layout.UnspecifiedConstraintsElement) r4
            float r2 = r4.minWidth
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
            if (r0 == 0) goto L1d
            float r0 = r3.minHeight
            float r4 = r4.minHeight
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r4)
            if (r4 == 0) goto L1d
            r1 = 1
        L1d:
            return r1
    }

    /* renamed from: getMinHeight-D9Ej5fM  reason: not valid java name */
    public final float m743getMinHeightD9Ej5fM() {
            r1 = this;
            float r0 = r1.minHeight
            return r0
    }

    /* renamed from: getMinWidth-D9Ej5fM  reason: not valid java name */
    public final float m744getMinWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.minWidth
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
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "defaultMinSize"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.minWidth
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r1)
            java.lang.String r2 = "minWidth"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            float r0 = r3.minHeight
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            java.lang.String r1 = "minHeight"
            r4.set(r1, r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.UnspecifiedConstraintsNode r2) {
            r1 = this;
            float r0 = r1.minWidth
            r2.m748setMinWidth0680j_4(r0)
            float r0 = r1.minHeight
            r2.m747setMinHeight0680j_4(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.UnspecifiedConstraintsNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.UnspecifiedConstraintsNode r1 = (androidx.compose.foundation.layout.UnspecifiedConstraintsNode) r1
            r0.update2(r1)
            return
    }
}
