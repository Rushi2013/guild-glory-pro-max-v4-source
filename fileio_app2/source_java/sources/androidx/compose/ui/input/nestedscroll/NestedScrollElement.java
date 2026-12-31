package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollModifier.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0002H\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\f\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "connection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "dispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "getConnection", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "getDispatcher", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class NestedScrollElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.input.nestedscroll.NestedScrollNode> {
    private final androidx.compose.ui.input.nestedscroll.NestedScrollConnection connection;
    private final androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher dispatcher;

    public NestedScrollElement(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2) {
            r0 = this;
            r0.<init>()
            r0.connection = r1
            r0.dispatcher = r2
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.input.nestedscroll.NestedScrollNode create() {
            r1 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.input.nestedscroll.NestedScrollNode create2() {
            r3 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1 = r3.connection
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = r3.dispatcher
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollElement
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.nestedscroll.NestedScrollElement r4 = (androidx.compose.ui.input.nestedscroll.NestedScrollElement) r4
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r4.connection
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r2 = r3.connection
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L13
            return r1
        L13:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4 = r4.dispatcher
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r3.dispatcher
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 != 0) goto L1e
            return r1
        L1e:
            r4 = 1
            return r4
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollConnection getConnection() {
            r1 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r1.connection
            return r0
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher getDispatcher() {
            r1 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r1.dispatcher
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r2.connection
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r1 = r2.dispatcher
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "nestedScroll"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "connection"
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r2 = r3.connection
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "dispatcher"
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r1 = r3.dispatcher
            r4.set(r0, r1)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.input.nestedscroll.NestedScrollNode r1) {
            r0 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r1 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.input.nestedscroll.NestedScrollNode r3) {
            r2 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r2.connection
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r1 = r2.dispatcher
            r3.updateNode$ui_release(r0, r1)
            return
    }
}
