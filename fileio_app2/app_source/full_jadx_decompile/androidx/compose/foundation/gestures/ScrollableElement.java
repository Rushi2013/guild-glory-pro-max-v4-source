package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\b\u0010\"\u001a\u00020\u0002H\u0016J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0002H\u0016J\f\u0010+\u001a\u00020)*\u00020,H\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006-"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/ScrollableNode;", "state", "Landroidx/compose/foundation/gestures/ScrollableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "enabled", "", "reverseDirection", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "getBringIntoViewSpec", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "getEnabled", "()Z", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/FlingBehavior;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getOverscrollEffect", "()Landroidx/compose/foundation/OverscrollEffect;", "getReverseDirection", "getState", "()Landroidx/compose/foundation/gestures/ScrollableState;", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollableElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.gestures.ScrollableNode> {
    private final androidx.compose.foundation.gestures.BringIntoViewSpec bringIntoViewSpec;
    private final boolean enabled;
    private final androidx.compose.foundation.gestures.FlingBehavior flingBehavior;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final androidx.compose.foundation.OverscrollEffect overscrollEffect;
    private final boolean reverseDirection;
    private final androidx.compose.foundation.gestures.ScrollableState state;

    public ScrollableElement(androidx.compose.foundation.gestures.ScrollableState r1, androidx.compose.foundation.gestures.Orientation r2, androidx.compose.foundation.OverscrollEffect r3, boolean r4, boolean r5, androidx.compose.foundation.gestures.FlingBehavior r6, androidx.compose.foundation.interaction.MutableInteractionSource r7, androidx.compose.foundation.gestures.BringIntoViewSpec r8) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.orientation = r2
            r0.overscrollEffect = r3
            r0.enabled = r4
            r0.reverseDirection = r5
            r0.flingBehavior = r6
            r0.interactionSource = r7
            r0.bringIntoViewSpec = r8
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.gestures.ScrollableNode create() {
            r10 = this;
            androidx.compose.foundation.gestures.ScrollableNode r9 = new androidx.compose.foundation.gestures.ScrollableNode
            androidx.compose.foundation.gestures.ScrollableState r1 = r10.state
            androidx.compose.foundation.OverscrollEffect r2 = r10.overscrollEffect
            androidx.compose.foundation.gestures.FlingBehavior r3 = r10.flingBehavior
            androidx.compose.foundation.gestures.Orientation r4 = r10.orientation
            boolean r5 = r10.enabled
            boolean r6 = r10.reverseDirection
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r10.interactionSource
            androidx.compose.foundation.gestures.BringIntoViewSpec r8 = r10.bringIntoViewSpec
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.gestures.ScrollableNode create() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.gestures.ScrollableElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.gestures.ScrollableState r1 = r4.state
            androidx.compose.foundation.gestures.ScrollableElement r5 = (androidx.compose.foundation.gestures.ScrollableElement) r5
            androidx.compose.foundation.gestures.ScrollableState r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r3 = r5.orientation
            if (r1 == r3) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.OverscrollEffect r1 = r4.overscrollEffect
            androidx.compose.foundation.OverscrollEffect r3 = r5.overscrollEffect
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            boolean r1 = r4.enabled
            boolean r3 = r5.enabled
            if (r1 == r3) goto L30
            return r2
        L30:
            boolean r1 = r4.reverseDirection
            boolean r3 = r5.reverseDirection
            if (r1 == r3) goto L37
            return r2
        L37:
            androidx.compose.foundation.gestures.FlingBehavior r1 = r4.flingBehavior
            androidx.compose.foundation.gestures.FlingBehavior r3 = r5.flingBehavior
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L42
            return r2
        L42:
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r4.interactionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r5.interactionSource
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4d
            return r2
        L4d:
            androidx.compose.foundation.gestures.BringIntoViewSpec r1 = r4.bringIntoViewSpec
            androidx.compose.foundation.gestures.BringIntoViewSpec r5 = r5.bringIntoViewSpec
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L58
            return r2
        L58:
            return r0
    }

    public final androidx.compose.foundation.gestures.BringIntoViewSpec getBringIntoViewSpec() {
            r1 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r1.bringIntoViewSpec
            return r0
    }

    public final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    public final androidx.compose.foundation.gestures.FlingBehavior getFlingBehavior() {
            r1 = this;
            androidx.compose.foundation.gestures.FlingBehavior r0 = r1.flingBehavior
            return r0
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.interactionSource
            return r0
    }

    public final androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public final androidx.compose.foundation.OverscrollEffect getOverscrollEffect() {
            r1 = this;
            androidx.compose.foundation.OverscrollEffect r0 = r1.overscrollEffect
            return r0
    }

    public final boolean getReverseDirection() {
            r1 = this;
            boolean r0 = r1.reverseDirection
            return r0
    }

    public final androidx.compose.foundation.gestures.ScrollableState getState() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r3.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.Orientation r1 = r3.orientation
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.OverscrollEffect r1 = r3.overscrollEffect
            r2 = 0
            if (r1 == 0) goto L1b
            int r1 = r1.hashCode()
            goto L1c
        L1b:
            r1 = r2
        L1c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.reverseDirection
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.FlingBehavior r1 = r3.flingBehavior
            if (r1 == 0) goto L3a
            int r1 = r1.hashCode()
            goto L3b
        L3a:
            r1 = r2
        L3b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            if (r1 == 0) goto L47
            int r1 = r1.hashCode()
            goto L48
        L47:
            r1 = r2
        L48:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.BringIntoViewSpec r1 = r3.bringIntoViewSpec
            if (r1 == 0) goto L53
            int r2 = r1.hashCode()
        L53:
            int r0 = r0 + r2
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "scrollable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "orientation"
            androidx.compose.foundation.gestures.Orientation r2 = r3.orientation
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "state"
            androidx.compose.foundation.gestures.ScrollableState r2 = r3.state
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "overscrollEffect"
            androidx.compose.foundation.OverscrollEffect r2 = r3.overscrollEffect
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.reverseDirection
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "reverseDirection"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "flingBehavior"
            androidx.compose.foundation.gestures.FlingBehavior r2 = r3.flingBehavior
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "bringIntoViewSpec"
            androidx.compose.foundation.gestures.BringIntoViewSpec r1 = r3.bringIntoViewSpec
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.gestures.ScrollableNode r10) {
            r9 = this;
            androidx.compose.foundation.gestures.ScrollableState r1 = r9.state
            androidx.compose.foundation.gestures.Orientation r2 = r9.orientation
            androidx.compose.foundation.OverscrollEffect r3 = r9.overscrollEffect
            boolean r4 = r9.enabled
            boolean r5 = r9.reverseDirection
            androidx.compose.foundation.gestures.FlingBehavior r6 = r9.flingBehavior
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r9.interactionSource
            androidx.compose.foundation.gestures.BringIntoViewSpec r8 = r9.bringIntoViewSpec
            r0 = r10
            r0.update(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.gestures.ScrollableNode r1) {
            r0 = this;
            androidx.compose.foundation.gestures.ScrollableNode r1 = (androidx.compose.foundation.gestures.ScrollableNode) r1
            r0.update2(r1)
            return
    }
}
