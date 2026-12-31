package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;)V", "getPrefetchState", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "setPrefetchState", "traverseKey", "", "getTraverseKey", "()Ljava/lang/String;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TraversablePrefetchStateNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode {
    private androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState prefetchState;
    private final java.lang.String traverseKey;

    public TraversablePrefetchStateNode(androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1) {
            r0 = this;
            r0.<init>()
            r0.prefetchState = r1
            java.lang.String r1 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
            r0.traverseKey = r1
            return
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState getPrefetchState() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r1.prefetchState
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public /* bridge */ /* synthetic */ java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.String r0 = r1.getTraverseKey()
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.String getTraverseKey() {
            r1 = this;
            java.lang.String r0 = r1.traverseKey
            return r0
    }

    public final void setPrefetchState(androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1) {
            r0 = this;
            r0.prefetchState = r1
            return
    }
}
