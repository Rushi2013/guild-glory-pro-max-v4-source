package androidx.compose.ui.input.pointer;
/* compiled from: HitPathTracker.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0015J\u0006\u0010\u001d\u001a\u00020\u000eJ\u0006\u0010\u001e\u001a\u00020\u000eJ\u001e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/pointer/HitPathTracker;", "", "rootCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "hitPointerIdsAndNodes", "Landroidx/collection/MutableLongObjectMap;", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/ui/input/pointer/Node;", "root", "Landroidx/compose/ui/input/pointer/NodeParent;", "getRoot$ui_release", "()Landroidx/compose/ui/input/pointer/NodeParent;", "addHitPath", "", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "pointerInputNodes", "", "Landroidx/compose/ui/Modifier$Node;", "prunePointerIdsAndChangesNotInNodesList", "", "addHitPath-QJqDSyo", "(JLjava/util/List;Z)V", "clearPreviouslyHitModifierNodeCache", "dispatchChanges", "internalPointerEvent", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "isInBounds", "processCancel", "removeDetachedPointerInputNodes", "removeInvalidPointerIdsAndChanges", "", "hitNodes", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HitPathTracker {
    public static final int $stable = 8;
    private final androidx.collection.MutableLongObjectMap<androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node>> hitPointerIdsAndNodes;
    private final androidx.compose.ui.input.pointer.NodeParent root;
    private final androidx.compose.ui.layout.LayoutCoordinates rootCoordinates;

    static {
            return
    }

    public HitPathTracker(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            r1.<init>()
            r1.rootCoordinates = r2
            androidx.compose.ui.input.pointer.NodeParent r2 = new androidx.compose.ui.input.pointer.NodeParent
            r2.<init>()
            r1.root = r2
            androidx.collection.MutableLongObjectMap r2 = new androidx.collection.MutableLongObjectMap
            r0 = 10
            r2.<init>(r0)
            r1.hitPointerIdsAndNodes = r2
            return
    }

    /* renamed from: addHitPath-QJqDSyo$default  reason: not valid java name */
    public static /* synthetic */ void m4973addHitPathQJqDSyo$default(androidx.compose.ui.input.pointer.HitPathTracker r0, long r1, java.util.List r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            r0.m4974addHitPathQJqDSyo(r1, r3, r4)
            return
    }

    public static /* synthetic */ boolean dispatchChanges$default(androidx.compose.ui.input.pointer.HitPathTracker r0, androidx.compose.ui.input.pointer.InternalPointerEvent r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 1
        L5:
            boolean r0 = r0.dispatchChanges(r1, r2)
            return r0
    }

    private final void removeInvalidPointerIdsAndChanges(long r2, androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node> r4) {
            r1 = this;
            androidx.compose.ui.input.pointer.NodeParent r0 = r1.root
            r0.removeInvalidPointerIdsAndChanges(r2, r4)
            return
    }

    /* renamed from: addHitPath-QJqDSyo  reason: not valid java name */
    public final void m4974addHitPathQJqDSyo(long r18, java.util.List<? extends androidx.compose.ui.Modifier.Node> r20, boolean r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            androidx.compose.ui.input.pointer.NodeParent r3 = r0.root
            androidx.collection.MutableLongObjectMap<androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node>> r4 = r0.hitPointerIdsAndNodes
            r4.clear()
            int r4 = r20.size()
            r6 = 0
            r7 = r6
            r8 = 1
        L12:
            if (r7 >= r4) goto La0
            r9 = r20
            java.lang.Object r10 = r9.get(r7)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            r11 = 0
            if (r8 == 0) goto L6e
            androidx.compose.runtime.collection.MutableVector r12 = r3.getChildren()
            int r13 = r12.getSize()
            if (r13 <= 0) goto L43
            java.lang.Object[] r12 = r12.getContent()
            r14 = r6
        L2e:
            r15 = r12[r14]
            r16 = r15
            androidx.compose.ui.input.pointer.Node r16 = (androidx.compose.ui.input.pointer.Node) r16
            androidx.compose.ui.Modifier$Node r5 = r16.getModifierNode()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r10)
            if (r5 == 0) goto L3f
            goto L44
        L3f:
            int r14 = r14 + 1
            if (r14 < r13) goto L2e
        L43:
            r15 = r11
        L44:
            androidx.compose.ui.input.pointer.Node r15 = (androidx.compose.ui.input.pointer.Node) r15
            if (r15 == 0) goto L6d
            r15.markIsIn()
            androidx.compose.ui.input.pointer.util.PointerIdArray r3 = r15.getPointerIds()
            r3.m5139add0FcD4WY(r1)
            androidx.collection.MutableLongObjectMap<androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node>> r3 = r0.hitPointerIdsAndNodes
            java.lang.Object r5 = r3.get(r1)
            if (r5 != 0) goto L63
            androidx.collection.MutableObjectList r5 = new androidx.collection.MutableObjectList
            r10 = 1
            r5.<init>(r6, r10, r11)
            r3.set(r1, r5)
        L63:
            androidx.collection.MutableObjectList r5 = (androidx.collection.MutableObjectList) r5
            r5.add(r15)
            androidx.compose.ui.input.pointer.NodeParent r15 = (androidx.compose.ui.input.pointer.NodeParent) r15
            r3 = r15
            r13 = 1
            goto L9c
        L6d:
            r8 = r6
        L6e:
            androidx.compose.ui.input.pointer.Node r5 = new androidx.compose.ui.input.pointer.Node
            r5.<init>(r10)
            androidx.compose.ui.input.pointer.util.PointerIdArray r10 = r5.getPointerIds()
            r10.m5139add0FcD4WY(r1)
            androidx.collection.MutableLongObjectMap<androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node>> r10 = r0.hitPointerIdsAndNodes
            java.lang.Object r12 = r10.get(r1)
            if (r12 != 0) goto L8c
            androidx.collection.MutableObjectList r12 = new androidx.collection.MutableObjectList
            r13 = 1
            r12.<init>(r6, r13, r11)
            r10.set(r1, r12)
            goto L8d
        L8c:
            r13 = 1
        L8d:
            androidx.collection.MutableObjectList r12 = (androidx.collection.MutableObjectList) r12
            r12.add(r5)
            androidx.compose.runtime.collection.MutableVector r3 = r3.getChildren()
            r3.add(r5)
            androidx.compose.ui.input.pointer.NodeParent r5 = (androidx.compose.ui.input.pointer.NodeParent) r5
            r3 = r5
        L9c:
            int r7 = r7 + 1
            goto L12
        La0:
            if (r21 == 0) goto Lee
            androidx.collection.MutableLongObjectMap<androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node>> r1 = r0.hitPointerIdsAndNodes
            androidx.collection.LongObjectMap r1 = (androidx.collection.LongObjectMap) r1
            long[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto Lee
            r5 = r6
        Lb2:
            r7 = r1[r5]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto Le9
            int r9 = r5 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r6
        Lcc:
            if (r11 >= r9) goto Le7
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto Le3
            int r12 = r5 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            androidx.collection.MutableObjectList r12 = (androidx.collection.MutableObjectList) r12
            r0.removeInvalidPointerIdsAndChanges(r13, r12)
        Le3:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto Lcc
        Le7:
            if (r9 != r10) goto Lee
        Le9:
            if (r5 == r4) goto Lee
            int r5 = r5 + 1
            goto Lb2
        Lee:
            return
    }

    public final void clearPreviouslyHitModifierNodeCache() {
            r1 = this;
            androidx.compose.ui.input.pointer.NodeParent r0 = r1.root
            r0.clear()
            return
    }

    public final boolean dispatchChanges(androidx.compose.ui.input.pointer.InternalPointerEvent r5, boolean r6) {
            r4 = this;
            androidx.compose.ui.input.pointer.NodeParent r0 = r4.root
            androidx.collection.LongSparseArray r1 = r5.getChanges()
            androidx.compose.ui.layout.LayoutCoordinates r2 = r4.rootCoordinates
            boolean r0 = r0.buildCache(r1, r2, r5, r6)
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            androidx.compose.ui.input.pointer.NodeParent r0 = r4.root
            androidx.collection.LongSparseArray r2 = r5.getChanges()
            androidx.compose.ui.layout.LayoutCoordinates r3 = r4.rootCoordinates
            boolean r6 = r0.dispatchMainEventPass(r2, r3, r5, r6)
            androidx.compose.ui.input.pointer.NodeParent r0 = r4.root
            boolean r5 = r0.dispatchFinalEventPass(r5)
            if (r5 != 0) goto L26
            if (r6 == 0) goto L27
        L26:
            r1 = 1
        L27:
            return r1
    }

    public final androidx.compose.ui.input.pointer.NodeParent getRoot$ui_release() {
            r1 = this;
            androidx.compose.ui.input.pointer.NodeParent r0 = r1.root
            return r0
    }

    public final void processCancel() {
            r1 = this;
            androidx.compose.ui.input.pointer.NodeParent r0 = r1.root
            r0.dispatchCancel()
            r1.clearPreviouslyHitModifierNodeCache()
            return
    }

    public final void removeDetachedPointerInputNodes() {
            r1 = this;
            androidx.compose.ui.input.pointer.NodeParent r0 = r1.root
            r0.removeDetachedPointerInputModifierNodes()
            return
    }
}
