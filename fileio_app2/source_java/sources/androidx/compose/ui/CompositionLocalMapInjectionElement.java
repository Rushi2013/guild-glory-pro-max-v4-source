package androidx.compose.ui;
/* compiled from: ComposedModifier.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\f\u0010\u0012\u001a\u00020\u0010*\u00020\u0013H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/CompositionLocalMapInjectionElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/CompositionLocalMapInjectionNode;", "map", "Landroidx/compose/runtime/CompositionLocalMap;", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "getMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionLocalMapInjectionElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.CompositionLocalMapInjectionNode> {
    public static final int $stable = 0;
    private final androidx.compose.runtime.CompositionLocalMap map;

    static {
            return
    }

    public CompositionLocalMapInjectionElement(androidx.compose.runtime.CompositionLocalMap r1) {
            r0 = this;
            r0.<init>()
            r0.map = r1
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.ui.CompositionLocalMapInjectionNode create() {
            r2 = this;
            androidx.compose.ui.CompositionLocalMapInjectionNode r0 = new androidx.compose.ui.CompositionLocalMapInjectionNode
            androidx.compose.runtime.CompositionLocalMap r1 = r2.map
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.CompositionLocalMapInjectionNode create() {
            r1 = this;
            androidx.compose.ui.CompositionLocalMapInjectionNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.CompositionLocalMapInjectionElement
            if (r0 == 0) goto L12
            androidx.compose.ui.CompositionLocalMapInjectionElement r2 = (androidx.compose.ui.CompositionLocalMapInjectionElement) r2
            androidx.compose.runtime.CompositionLocalMap r2 = r2.map
            androidx.compose.runtime.CompositionLocalMap r0 = r1.map
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r2 == 0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    public final androidx.compose.runtime.CompositionLocalMap getMap() {
            r1 = this;
            androidx.compose.runtime.CompositionLocalMap r0 = r1.map
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            androidx.compose.runtime.CompositionLocalMap r0 = r1.map
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = "<Injected CompositionLocalMap>"
            r2.setName(r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.CompositionLocalMapInjectionNode r2) {
            r1 = this;
            androidx.compose.runtime.CompositionLocalMap r0 = r1.map
            r2.setMap(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.CompositionLocalMapInjectionNode r1) {
            r0 = this;
            androidx.compose.ui.CompositionLocalMapInjectionNode r1 = (androidx.compose.ui.CompositionLocalMapInjectionNode) r1
            r0.update2(r1)
            return
    }
}
