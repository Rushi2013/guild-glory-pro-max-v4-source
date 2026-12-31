package androidx.compose.foundation.gestures;
/* compiled from: Transformable.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0002H\u0016J\u0013\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\f\u0010\u0015\u001a\u00020\u0013*\u00020\u0016H\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/gestures/TransformableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/TransformableNode;", "state", "Landroidx/compose/foundation/gestures/TransformableState;", "canPan", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "lockRotationOnZoomPan", "enabled", "(Landroidx/compose/foundation/gestures/TransformableState;Lkotlin/jvm/functions/Function1;ZZ)V", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TransformableElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.gestures.TransformableNode> {
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> canPan;
    private final boolean enabled;
    private final boolean lockRotationOnZoomPan;
    private final androidx.compose.foundation.gestures.TransformableState state;

    public TransformableElement(androidx.compose.foundation.gestures.TransformableState r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Boolean> r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.canPan = r2
            r0.lockRotationOnZoomPan = r3
            r0.enabled = r4
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.gestures.TransformableNode create() {
            r5 = this;
            androidx.compose.foundation.gestures.TransformableNode r0 = new androidx.compose.foundation.gestures.TransformableNode
            androidx.compose.foundation.gestures.TransformableState r1 = r5.state
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r2 = r5.canPan
            boolean r3 = r5.lockRotationOnZoomPan
            boolean r4 = r5.enabled
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.gestures.TransformableNode create() {
            r1 = this;
            androidx.compose.foundation.gestures.TransformableNode r0 = r1.create()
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
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.foundation.gestures.TransformableElement r5 = (androidx.compose.foundation.gestures.TransformableElement) r5
            androidx.compose.foundation.gestures.TransformableState r2 = r4.state
            androidx.compose.foundation.gestures.TransformableState r3 = r5.state
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L20
            return r1
        L20:
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r2 = r4.canPan
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r3 = r5.canPan
            if (r2 == r3) goto L27
            return r1
        L27:
            boolean r2 = r4.lockRotationOnZoomPan
            boolean r3 = r5.lockRotationOnZoomPan
            if (r2 == r3) goto L2e
            return r1
        L2e:
            boolean r2 = r4.enabled
            boolean r5 = r5.enabled
            if (r2 == r5) goto L35
            return r1
        L35:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.gestures.TransformableState r0 = r2.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r1 = r2.canPan
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.lockRotationOnZoomPan
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "transformable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "state"
            androidx.compose.foundation.gestures.TransformableState r2 = r3.state
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "canPan"
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r2 = r3.canPan
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.lockRotationOnZoomPan
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "lockRotationOnZoomPan"
            r4.set(r1, r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.gestures.TransformableNode r5) {
            r4 = this;
            androidx.compose.foundation.gestures.TransformableState r0 = r4.state
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r1 = r4.canPan
            boolean r2 = r4.lockRotationOnZoomPan
            boolean r3 = r4.enabled
            r5.update(r0, r1, r2, r3)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.gestures.TransformableNode r1) {
            r0 = this;
            androidx.compose.foundation.gestures.TransformableNode r1 = (androidx.compose.foundation.gestures.TransformableNode) r1
            r0.update2(r1)
            return
    }
}
