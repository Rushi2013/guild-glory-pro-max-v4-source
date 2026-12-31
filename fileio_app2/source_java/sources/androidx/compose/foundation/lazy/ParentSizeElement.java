package androidx.compose.foundation.lazy;
/* compiled from: LazyItemScopeImpl.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0002H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J\f\u0010\u001c\u001a\u00020\u001a*\u00020\u001dH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/ParentSizeNode;", "fraction", "", "widthState", "Landroidx/compose/runtime/State;", "", "heightState", "inspectorName", "", "(FLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Ljava/lang/String;)V", "getFraction", "()F", "getHeightState", "()Landroidx/compose/runtime/State;", "getInspectorName", "()Ljava/lang/String;", "getWidthState", "create", "equals", "", "other", "", "hashCode", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ParentSizeElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.lazy.ParentSizeNode> {
    private final float fraction;
    private final androidx.compose.runtime.State<java.lang.Integer> heightState;
    private final java.lang.String inspectorName;
    private final androidx.compose.runtime.State<java.lang.Integer> widthState;

    public ParentSizeElement(float r1, androidx.compose.runtime.State<java.lang.Integer> r2, androidx.compose.runtime.State<java.lang.Integer> r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.fraction = r1
            r0.widthState = r2
            r0.heightState = r3
            r0.inspectorName = r4
            return
    }

    public /* synthetic */ ParentSizeElement(float r2, androidx.compose.runtime.State r3, androidx.compose.runtime.State r4, java.lang.String r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Lb
            r4 = r0
        Lb:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.lazy.ParentSizeNode create() {
            r4 = this;
            androidx.compose.foundation.lazy.ParentSizeNode r0 = new androidx.compose.foundation.lazy.ParentSizeNode
            float r1 = r4.fraction
            androidx.compose.runtime.State<java.lang.Integer> r2 = r4.widthState
            androidx.compose.runtime.State<java.lang.Integer> r3 = r4.heightState
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.ParentSizeNode create() {
            r1 = this;
            androidx.compose.foundation.lazy.ParentSizeNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.lazy.ParentSizeElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.fraction
            androidx.compose.foundation.lazy.ParentSizeElement r5 = (androidx.compose.foundation.lazy.ParentSizeElement) r5
            float r3 = r5.fraction
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L29
            androidx.compose.runtime.State<java.lang.Integer> r1 = r4.widthState
            androidx.compose.runtime.State<java.lang.Integer> r3 = r5.widthState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L29
            androidx.compose.runtime.State<java.lang.Integer> r1 = r4.heightState
            androidx.compose.runtime.State<java.lang.Integer> r5 = r5.heightState
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == 0) goto L29
            goto L2a
        L29:
            r0 = r2
        L2a:
            return r0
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

    public final java.lang.String getInspectorName() {
            r1 = this;
            java.lang.String r0 = r1.inspectorName
            return r0
    }

    public final androidx.compose.runtime.State<java.lang.Integer> getWidthState() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Integer> r0 = r1.widthState
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.runtime.State<java.lang.Integer> r0 = r3.widthState
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            androidx.compose.runtime.State<java.lang.Integer> r2 = r3.heightState
            if (r2 == 0) goto L15
            int r1 = r2.hashCode()
        L15:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.fraction
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = r1.inspectorName
            r2.setName(r0)
            float r0 = r1.fraction
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2.setValue(r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.lazy.ParentSizeNode r2) {
            r1 = this;
            float r0 = r1.fraction
            r2.setFraction(r0)
            androidx.compose.runtime.State<java.lang.Integer> r0 = r1.widthState
            r2.setWidthState(r0)
            androidx.compose.runtime.State<java.lang.Integer> r0 = r1.heightState
            r2.setHeightState(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.lazy.ParentSizeNode r1) {
            r0 = this;
            androidx.compose.foundation.lazy.ParentSizeNode r1 = (androidx.compose.foundation.lazy.ParentSizeNode) r1
            r0.update2(r1)
            return
    }
}
