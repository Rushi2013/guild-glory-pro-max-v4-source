package androidx.compose.foundation;
/* compiled from: FocusedBounds.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\bH\u0016J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "()V", "isFocused", "", "layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "observer", "Landroidx/compose/foundation/FocusedBoundsObserverNode;", "getObserver", "()Landroidx/compose/foundation/FocusedBoundsObserverNode;", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "notifyObserverWhenAttached", "", "onGloballyPositioned", "coordinates", "setFocus", "focused", "TraverseKey", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusedBoundsNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.FocusedBoundsNode.TraverseKey TraverseKey = null;
    private boolean isFocused;
    private androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates;
    private final boolean shouldAutoInvalidate;

    /* compiled from: FocusedBounds.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsNode$TraverseKey;", "", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TraverseKey {
        private TraverseKey() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ TraverseKey(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.FocusedBoundsNode$TraverseKey r0 = new androidx.compose.foundation.FocusedBoundsNode$TraverseKey
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.FocusedBoundsNode.TraverseKey = r0
            r0 = 8
            androidx.compose.foundation.FocusedBoundsNode.$stable = r0
            return
    }

    public FocusedBoundsNode() {
            r0 = this;
            r0.<init>()
            return
    }

    private final androidx.compose.foundation.FocusedBoundsObserverNode getObserver() {
            r3 = this;
            boolean r0 = r3.isAttached()
            r1 = 0
            if (r0 == 0) goto L17
            r0 = r3
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.foundation.FocusedBoundsObserverNode$TraverseKey r2 = androidx.compose.foundation.FocusedBoundsObserverNode.TraverseKey
            androidx.compose.ui.node.TraversableNode r0 = androidx.compose.ui.node.TraversableNodeKt.findNearestAncestor(r0, r2)
            boolean r2 = r0 instanceof androidx.compose.foundation.FocusedBoundsObserverNode
            if (r2 == 0) goto L17
            r1 = r0
            androidx.compose.foundation.FocusedBoundsObserverNode r1 = (androidx.compose.foundation.FocusedBoundsObserverNode) r1
        L17:
            return r1
    }

    private final void notifyObserverWhenAttached() {
            r2 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.layoutCoordinates
            if (r0 == 0) goto L18
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L18
            androidx.compose.foundation.FocusedBoundsObserverNode r0 = r2.getObserver()
            if (r0 == 0) goto L18
            androidx.compose.ui.layout.LayoutCoordinates r1 = r2.layoutCoordinates
            r0.onFocusBoundsChanged(r1)
        L18:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            androidx.compose.foundation.FocusedBoundsNode$TraverseKey r0 = androidx.compose.foundation.FocusedBoundsNode.TraverseKey
            return r0
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            r1.layoutCoordinates = r2
            boolean r0 = r1.isFocused
            if (r0 != 0) goto L7
            return
        L7:
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto L11
            r1.notifyObserverWhenAttached()
            goto L1b
        L11:
            androidx.compose.foundation.FocusedBoundsObserverNode r2 = r1.getObserver()
            if (r2 == 0) goto L1b
            r0 = 0
            r2.onFocusBoundsChanged(r0)
        L1b:
            return
    }

    public final void setFocus(boolean r3) {
            r2 = this;
            boolean r0 = r2.isFocused
            if (r3 != r0) goto L5
            return
        L5:
            if (r3 != 0) goto L12
            androidx.compose.foundation.FocusedBoundsObserverNode r0 = r2.getObserver()
            if (r0 == 0) goto L15
            r1 = 0
            r0.onFocusBoundsChanged(r1)
            goto L15
        L12:
            r2.notifyObserverWhenAttached()
        L15:
            r2.isFocused = r3
            return
    }
}
