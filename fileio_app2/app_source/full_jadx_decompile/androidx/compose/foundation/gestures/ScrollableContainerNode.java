package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u00012\u00020\u0002:\u0001\u000fB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004R\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableContainerNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "enabled", "", "(Z)V", "<set-?>", "getEnabled", "()Z", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "update", "", "TraverseKey", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollableContainerNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.gestures.ScrollableContainerNode.TraverseKey TraverseKey = null;
    private boolean enabled;
    private final java.lang.Object traverseKey;

    /* compiled from: Scrollable.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableContainerNode$TraverseKey;", "", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            androidx.compose.foundation.gestures.ScrollableContainerNode$TraverseKey r0 = new androidx.compose.foundation.gestures.ScrollableContainerNode$TraverseKey
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.gestures.ScrollableContainerNode.TraverseKey = r0
            r0 = 8
            androidx.compose.foundation.gestures.ScrollableContainerNode.$stable = r0
            return
    }

    public ScrollableContainerNode(boolean r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.foundation.gestures.ScrollableContainerNode$TraverseKey r0 = androidx.compose.foundation.gestures.ScrollableContainerNode.TraverseKey
            r1.traverseKey = r0
            r1.enabled = r2
            return
    }

    public final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.Object r0 = r1.traverseKey
            return r0
    }

    public final void update(boolean r1) {
            r0 = this;
            r0.enabled = r1
            return
    }
}
