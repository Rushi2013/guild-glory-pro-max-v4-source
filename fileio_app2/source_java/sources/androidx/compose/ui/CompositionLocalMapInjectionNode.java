package androidx.compose.ui;
/* compiled from: ComposedModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016R$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/CompositionLocalMapInjectionNode;", "Landroidx/compose/ui/Modifier$Node;", "map", "Landroidx/compose/runtime/CompositionLocalMap;", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "value", "getMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "setMap", "onAttach", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionLocalMapInjectionNode extends androidx.compose.ui.Modifier.Node {
    public static final int $stable = 8;
    private androidx.compose.runtime.CompositionLocalMap map;

    static {
            return
    }

    public CompositionLocalMapInjectionNode(androidx.compose.runtime.CompositionLocalMap r1) {
            r0 = this;
            r0.<init>()
            r0.map = r1
            return
    }

    public final androidx.compose.runtime.CompositionLocalMap getMap() {
            r1 = this;
            androidx.compose.runtime.CompositionLocalMap r0 = r1.map
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.runtime.CompositionLocalMap r1 = r2.map
            r0.setCompositionLocalMap(r1)
            return
    }

    public final void setMap(androidx.compose.runtime.CompositionLocalMap r2) {
            r1 = this;
            r1.map = r2
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            r0.setCompositionLocalMap(r2)
            return
    }
}
