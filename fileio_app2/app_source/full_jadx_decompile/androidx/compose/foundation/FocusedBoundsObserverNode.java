package androidx.compose.foundation;
/* compiled from: FocusedBounds.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u001b\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R(\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsObserverNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "onPositioned", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "", "(Lkotlin/jvm/functions/Function1;)V", "getOnPositioned", "()Lkotlin/jvm/functions/Function1;", "setOnPositioned", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "onFocusBoundsChanged", "focusedBounds", "TraverseKey", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusedBoundsObserverNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.FocusedBoundsObserverNode.TraverseKey TraverseKey = null;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> onPositioned;
    private final java.lang.Object traverseKey;

    /* compiled from: FocusedBounds.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsObserverNode$TraverseKey;", "", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            androidx.compose.foundation.FocusedBoundsObserverNode$TraverseKey r0 = new androidx.compose.foundation.FocusedBoundsObserverNode$TraverseKey
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.FocusedBoundsObserverNode.TraverseKey = r0
            r0 = 8
            androidx.compose.foundation.FocusedBoundsObserverNode.$stable = r0
            return
    }

    public FocusedBoundsObserverNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.onPositioned = r1
            androidx.compose.foundation.FocusedBoundsObserverNode$TraverseKey r1 = androidx.compose.foundation.FocusedBoundsObserverNode.TraverseKey
            r0.traverseKey = r1
            return
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> getOnPositioned() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> r0 = r1.onPositioned
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.Object r0 = r1.traverseKey
            return r0
    }

    public final void onFocusBoundsChanged(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> r0 = r1.onPositioned
            r0.invoke(r2)
            r0 = r1
            androidx.compose.ui.node.TraversableNode r0 = (androidx.compose.ui.node.TraversableNode) r0
            androidx.compose.ui.node.TraversableNode r0 = androidx.compose.ui.node.TraversableNodeKt.findNearestAncestor(r0)
            androidx.compose.foundation.FocusedBoundsObserverNode r0 = (androidx.compose.foundation.FocusedBoundsObserverNode) r0
            if (r0 == 0) goto L13
            r0.onFocusBoundsChanged(r2)
        L13:
            return
    }

    public final void setOnPositioned(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit> r1) {
            r0 = this;
            r0.onPositioned = r1
            return
    }
}
