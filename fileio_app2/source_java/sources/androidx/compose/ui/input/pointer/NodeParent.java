package androidx.compose.ui.input.pointer;
/* compiled from: HitPathTracker.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0014\u001a\u00020\u0013J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0017\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0016J\u0006\u0010\u0018\u001a\u00020\u0013J\u001e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/input/pointer/NodeParent;", "", "()V", "children", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/input/pointer/Node;", "getChildren", "()Landroidx/compose/runtime/collection/MutableVector;", "buildCache", "", "changes", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "parentCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "internalPointerEvent", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "isInBounds", "cleanUpHits", "", "clear", "dispatchCancel", "dispatchFinalEventPass", "dispatchMainEventPass", "removeDetachedPointerInputModifierNodes", "removeInvalidPointerIdsAndChanges", "pointerIdValue", "", "hitNodes", "Landroidx/collection/MutableObjectList;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class NodeParent {
    public static final int $stable = 0;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> children;

    static {
            int r0 = androidx.compose.runtime.collection.MutableVector.$stable
            androidx.compose.ui.input.pointer.NodeParent.$stable = r0
            return
    }

    public NodeParent() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.input.pointer.Node[] r1 = new androidx.compose.ui.input.pointer.Node[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.children = r0
            return
    }

    public boolean buildCache(androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r7, androidx.compose.ui.layout.LayoutCoordinates r8, androidx.compose.ui.input.pointer.InternalPointerEvent r9, boolean r10) {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r6.children
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L24
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
            r4 = r3
        Lf:
            r5 = r0[r3]
            androidx.compose.ui.input.pointer.Node r5 = (androidx.compose.ui.input.pointer.Node) r5
            boolean r5 = r5.buildCache(r7, r8, r9, r10)
            if (r5 != 0) goto L1e
            if (r4 == 0) goto L1c
            goto L1e
        L1c:
            r4 = r2
            goto L1f
        L1e:
            r4 = 1
        L1f:
            int r3 = r3 + 1
            if (r3 < r1) goto Lf
            r2 = r4
        L24:
            return r2
    }

    public void cleanUpHits(androidx.compose.ui.input.pointer.InternalPointerEvent r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r2 = r1.children
            int r2 = r2.getSize()
            int r2 = r2 + (-1)
        L8:
            r0 = -1
            if (r0 >= r2) goto L27
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r1.children
            java.lang.Object[] r0 = r0.getContent()
            r0 = r0[r2]
            androidx.compose.ui.input.pointer.Node r0 = (androidx.compose.ui.input.pointer.Node) r0
            androidx.compose.ui.input.pointer.util.PointerIdArray r0 = r0.getPointerIds()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L24
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r1.children
            r0.removeAt(r2)
        L24:
            int r2 = r2 + (-1)
            goto L8
        L27:
            return
    }

    public final void clear() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r1.children
            r0.clear()
            return
    }

    public void dispatchCancel() {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r4.children
            int r1 = r0.getSize()
            if (r1 <= 0) goto L18
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Ld:
            r3 = r0[r2]
            androidx.compose.ui.input.pointer.Node r3 = (androidx.compose.ui.input.pointer.Node) r3
            r3.dispatchCancel()
            int r2 = r2 + 1
            if (r2 < r1) goto Ld
        L18:
            return
    }

    public boolean dispatchFinalEventPass(androidx.compose.ui.input.pointer.InternalPointerEvent r7) {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r6.children
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L24
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
            r4 = r3
        Lf:
            r5 = r0[r3]
            androidx.compose.ui.input.pointer.Node r5 = (androidx.compose.ui.input.pointer.Node) r5
            boolean r5 = r5.dispatchFinalEventPass(r7)
            if (r5 != 0) goto L1e
            if (r4 == 0) goto L1c
            goto L1e
        L1c:
            r4 = r2
            goto L1f
        L1e:
            r4 = 1
        L1f:
            int r3 = r3 + 1
            if (r3 < r1) goto Lf
            r2 = r4
        L24:
            r6.cleanUpHits(r7)
            return r2
    }

    public boolean dispatchMainEventPass(androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r7, androidx.compose.ui.layout.LayoutCoordinates r8, androidx.compose.ui.input.pointer.InternalPointerEvent r9, boolean r10) {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r6.children
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L24
            java.lang.Object[] r0 = r0.getContent()
            r3 = r2
            r4 = r3
        Lf:
            r5 = r0[r3]
            androidx.compose.ui.input.pointer.Node r5 = (androidx.compose.ui.input.pointer.Node) r5
            boolean r5 = r5.dispatchMainEventPass(r7, r8, r9, r10)
            if (r5 != 0) goto L1e
            if (r4 == 0) goto L1c
            goto L1e
        L1c:
            r4 = r2
            goto L1f
        L1e:
            r4 = 1
        L1f:
            int r3 = r3 + 1
            if (r3 < r1) goto Lf
            r2 = r4
        L24:
            return r2
    }

    public final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> getChildren() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r1.children
            return r0
    }

    public final void removeDetachedPointerInputModifierNodes() {
            r3 = this;
            r0 = 0
        L1:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r1 = r3.children
            int r1 = r1.getSize()
            if (r0 >= r1) goto L2c
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r1 = r3.children
            java.lang.Object[] r1 = r1.getContent()
            r1 = r1[r0]
            androidx.compose.ui.input.pointer.Node r1 = (androidx.compose.ui.input.pointer.Node) r1
            androidx.compose.ui.Modifier$Node r2 = r1.getModifierNode()
            boolean r2 = r2.isAttached()
            if (r2 != 0) goto L26
            r1.dispatchCancel()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r1 = r3.children
            r1.removeAt(r0)
            goto L1
        L26:
            int r0 = r0 + 1
            r1.removeDetachedPointerInputModifierNodes()
            goto L1
        L2c:
            return
    }

    public void removeInvalidPointerIdsAndChanges(long r5, androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node> r7) {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.Node> r0 = r4.children
            int r1 = r0.getSize()
            if (r1 <= 0) goto L18
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Ld:
            r3 = r0[r2]
            androidx.compose.ui.input.pointer.Node r3 = (androidx.compose.ui.input.pointer.Node) r3
            r3.removeInvalidPointerIdsAndChanges(r5, r7)
            int r2 = r2 + 1
            if (r2 < r1) goto Ld
        L18:
            return
    }
}
