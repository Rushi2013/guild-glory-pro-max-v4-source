package androidx.compose.foundation.layout;
/* compiled from: Intrinsic.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B.\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0013\u001a\u00020\u0002H\u0016J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\f\u0010\u001b\u001a\u00020\n*\u00020\tH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicHeightElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/IntrinsicHeightNode;", "height", "Landroidx/compose/foundation/layout/IntrinsicSize;", "enforceIncoming", "", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/layout/IntrinsicSize;ZLkotlin/jvm/functions/Function1;)V", "getEnforceIncoming", "()Z", "getHeight", "()Landroidx/compose/foundation/layout/IntrinsicSize;", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class IntrinsicHeightElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.IntrinsicHeightNode> {
    private final boolean enforceIncoming;
    private final androidx.compose.foundation.layout.IntrinsicSize height;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;

    public IntrinsicHeightElement(androidx.compose.foundation.layout.IntrinsicSize r1, boolean r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.height = r1
            r0.enforceIncoming = r2
            r0.inspectorInfo = r3
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.IntrinsicHeightNode create() {
            r3 = this;
            androidx.compose.foundation.layout.IntrinsicHeightNode r0 = new androidx.compose.foundation.layout.IntrinsicHeightNode
            androidx.compose.foundation.layout.IntrinsicSize r1 = r3.height
            boolean r2 = r3.enforceIncoming
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.IntrinsicHeightNode create() {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicHeightNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.IntrinsicHeightElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.IntrinsicHeightElement r5 = (androidx.compose.foundation.layout.IntrinsicHeightElement) r5
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r1 = 0
            if (r5 != 0) goto L10
            return r1
        L10:
            androidx.compose.foundation.layout.IntrinsicSize r2 = r4.height
            androidx.compose.foundation.layout.IntrinsicSize r3 = r5.height
            if (r2 != r3) goto L1d
            boolean r2 = r4.enforceIncoming
            boolean r5 = r5.enforceIncoming
            if (r2 != r5) goto L1d
            goto L1e
        L1d:
            r0 = r1
        L1e:
            return r0
    }

    public final boolean getEnforceIncoming() {
            r1 = this;
            boolean r0 = r1.enforceIncoming
            return r0
    }

    public final androidx.compose.foundation.layout.IntrinsicSize getHeight() {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicSize r0 = r1.height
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
            androidx.compose.foundation.layout.IntrinsicSize r0 = r2.height
            int r0 = r0.hashCode()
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
    public void update2(androidx.compose.foundation.layout.IntrinsicHeightNode r2) {
            r1 = this;
            androidx.compose.foundation.layout.IntrinsicSize r0 = r1.height
            r2.setHeight(r0)
            boolean r0 = r1.enforceIncoming
            r2.setEnforceIncoming(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.IntrinsicHeightNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.IntrinsicHeightNode r1 = (androidx.compose.foundation.layout.IntrinsicHeightNode) r1
            r0.update2(r1)
            return
    }
}
