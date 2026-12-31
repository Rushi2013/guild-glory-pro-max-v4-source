package androidx.compose.ui.graphics.vector;
/* compiled from: VectorCompose.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0014J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0002H\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/graphics/vector/VNode;", "root", "(Landroidx/compose/ui/graphics/vector/VNode;)V", "insertBottomUp", "", "index", "", "instance", "insertTopDown", "move", "from", "to", "count", "onClear", "remove", "asGroup", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorApplier extends androidx.compose.runtime.AbstractApplier<androidx.compose.ui.graphics.vector.VNode> {
    public static final int $stable = 0;

    static {
            return
    }

    public VectorApplier(androidx.compose.ui.graphics.vector.VNode r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private final androidx.compose.ui.graphics.vector.GroupComponent asGroup(androidx.compose.ui.graphics.vector.VNode r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.graphics.vector.GroupComponent
            if (r0 == 0) goto L7
            androidx.compose.ui.graphics.vector.GroupComponent r2 = (androidx.compose.ui.graphics.vector.GroupComponent) r2
            return r2
        L7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot only insert VNode into Group"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    public void insertBottomUp(int r2, androidx.compose.ui.graphics.vector.VNode r3) {
            r1 = this;
            java.lang.Object r0 = r1.getCurrent()
            androidx.compose.ui.graphics.vector.VNode r0 = (androidx.compose.ui.graphics.vector.VNode) r0
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r1.asGroup(r0)
            r0.insertAt(r2, r3)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public /* bridge */ /* synthetic */ void insertBottomUp(int r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.ui.graphics.vector.VNode r2 = (androidx.compose.ui.graphics.vector.VNode) r2
            r0.insertBottomUp(r1, r2)
            return
    }

    public void insertTopDown(int r1, androidx.compose.ui.graphics.vector.VNode r2) {
            r0 = this;
            return
    }

    @Override // androidx.compose.runtime.Applier
    public /* bridge */ /* synthetic */ void insertTopDown(int r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.ui.graphics.vector.VNode r2 = (androidx.compose.ui.graphics.vector.VNode) r2
            r0.insertTopDown(r1, r2)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void move(int r2, int r3, int r4) {
            r1 = this;
            java.lang.Object r0 = r1.getCurrent()
            androidx.compose.ui.graphics.vector.VNode r0 = (androidx.compose.ui.graphics.vector.VNode) r0
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r1.asGroup(r0)
            r0.move(r2, r3, r4)
            return
    }

    @Override // androidx.compose.runtime.AbstractApplier
    protected void onClear() {
            r3 = this;
            java.lang.Object r0 = r3.getRoot()
            androidx.compose.ui.graphics.vector.VNode r0 = (androidx.compose.ui.graphics.vector.VNode) r0
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r3.asGroup(r0)
            r1 = 0
            int r2 = r0.getNumChildren()
            r0.remove(r1, r2)
            return
    }

    @Override // androidx.compose.runtime.Applier
    public void remove(int r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.getCurrent()
            androidx.compose.ui.graphics.vector.VNode r0 = (androidx.compose.ui.graphics.vector.VNode) r0
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r1.asGroup(r0)
            r0.remove(r2, r3)
            return
    }
}
