package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\u0013\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\f\u0010\u001b\u001a\u00020\u0019*\u00020\u001cH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableElement;", "T", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/AnchoredDraggableNode;", "state", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "startDragImmediately", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLandroidx/compose/foundation/OverscrollEffect;)V", "Ljava/lang/Boolean;", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableElement<T> extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.gestures.AnchoredDraggableNode<T>> {
    private final boolean enabled;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final androidx.compose.foundation.OverscrollEffect overscrollEffect;
    private final java.lang.Boolean reverseDirection;
    private final boolean startDragImmediately;
    private final androidx.compose.foundation.gestures.AnchoredDraggableState<T> state;

    public AnchoredDraggableElement(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1, androidx.compose.foundation.gestures.Orientation r2, boolean r3, java.lang.Boolean r4, androidx.compose.foundation.interaction.MutableInteractionSource r5, boolean r6, androidx.compose.foundation.OverscrollEffect r7) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.orientation = r2
            r0.enabled = r3
            r0.reverseDirection = r4
            r0.interactionSource = r5
            r0.startDragImmediately = r6
            r0.overscrollEffect = r7
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.gestures.AnchoredDraggableNode<T> create() {
            r9 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableNode r8 = new androidx.compose.foundation.gestures.AnchoredDraggableNode
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r9.state
            androidx.compose.foundation.gestures.Orientation r2 = r9.orientation
            boolean r3 = r9.enabled
            java.lang.Boolean r4 = r9.reverseDirection
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r9.interactionSource
            androidx.compose.foundation.OverscrollEffect r6 = r9.overscrollEffect
            boolean r7 = r9.startDragImmediately
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node create() {
            r1 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.gestures.AnchoredDraggableElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r4.state
            androidx.compose.foundation.gestures.AnchoredDraggableElement r5 = (androidx.compose.foundation.gestures.AnchoredDraggableElement) r5
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r3 = r5.orientation
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.enabled
            boolean r3 = r5.enabled
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.Boolean r1 = r4.reverseDirection
            java.lang.Boolean r3 = r5.reverseDirection
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r4.interactionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r5.interactionSource
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            boolean r1 = r4.startDragImmediately
            boolean r3 = r5.startDragImmediately
            if (r1 == r3) goto L42
            return r2
        L42:
            androidx.compose.foundation.OverscrollEffect r1 = r4.overscrollEffect
            androidx.compose.foundation.OverscrollEffect r5 = r5.overscrollEffect
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L4d
            return r2
        L4d:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r3.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.Orientation r1 = r3.orientation
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.reverseDirection
            r2 = 0
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r2
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r2
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.startDragImmediately
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.OverscrollEffect r1 = r3.overscrollEffect
            if (r1 == 0) goto L46
            int r2 = r1.hashCode()
        L46:
            int r0 = r0 + r2
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "anchoredDraggable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "state"
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r2 = r3.state
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "orientation"
            androidx.compose.foundation.gestures.Orientation r2 = r3.orientation
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "reverseDirection"
            java.lang.Boolean r2 = r3.reverseDirection
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.startDragImmediately
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "startDragImmediately"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "overscrollEffect"
            androidx.compose.foundation.OverscrollEffect r1 = r3.overscrollEffect
            r4.set(r0, r1)
            return
    }

    public void update(androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r9) {
            r8 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r8.state
            androidx.compose.foundation.gestures.Orientation r2 = r8.orientation
            boolean r3 = r8.enabled
            java.lang.Boolean r4 = r8.reverseDirection
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r8.interactionSource
            androidx.compose.foundation.OverscrollEffect r6 = r8.overscrollEffect
            boolean r7 = r8.startDragImmediately
            r0 = r9
            r0.update(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.Modifier.Node r1) {
            r0 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableNode r1 = (androidx.compose.foundation.gestures.AnchoredDraggableNode) r1
            r0.update(r1)
            return
    }
}
