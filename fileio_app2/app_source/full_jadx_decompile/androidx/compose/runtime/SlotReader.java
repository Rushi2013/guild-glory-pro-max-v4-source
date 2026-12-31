package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0015\n\u0002\b\u0016\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010H\u001a\u00020C2\b\b\u0002\u0010I\u001a\u00020\nJ\u0006\u0010J\u001a\u00020KJ\u0006\u0010L\u001a\u00020KJ\u000e\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\nJ\u0006\u0010N\u001a\u00020KJ\u0006\u0010O\u001a\u00020KJ\f\u0010P\u001a\b\u0012\u0004\u0012\u00020R0QJ\u0010\u0010S\u001a\u0004\u0018\u00010\u00012\u0006\u0010I\u001a\u00020\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010I\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u0010\u0010T\u001a\u0004\u0018\u00010\u00012\u0006\u0010I\u001a\u00020\nJ\u0018\u0010T\u001a\u0004\u0018\u00010\u00012\u0006\u0010U\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010H\u001a\u00020CJ\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010I\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u000e\u0010V\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\nJ\u000e\u0010+\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\nJ\u000e\u00100\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\nJ\b\u0010W\u001a\u0004\u0018\u00010\u0001J\u0010\u0010X\u001a\u0004\u0018\u00010\u00012\u0006\u0010I\u001a\u00020\nJ\u000e\u00101\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u000e\u00103\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u000e\u0010Y\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nJ\u000e\u0010Z\u001a\u00020K2\u0006\u0010I\u001a\u00020\nJ\u000e\u0010[\u001a\u00020K2\u0006\u0010I\u001a\u00020\nJ\u0006\u0010\\\u001a\u00020\nJ\u0006\u0010]\u001a\u00020KJ\u0006\u0010^\u001a\u00020KJ\u0006\u0010_\u001a\u00020KJ\b\u0010`\u001a\u00020aH\u0016J\u0016\u0010b\u001a\u0004\u0018\u00010\u0001*\u00020'2\u0006\u0010I\u001a\u00020\nH\u0002J\u0016\u0010X\u001a\u0004\u0018\u00010\u0001*\u00020'2\u0006\u0010I\u001a\u00020\nH\u0002J\u0016\u0010c\u001a\u0004\u0018\u00010\u0001*\u00020'2\u0006\u0010I\u001a\u00020\nH\u0002R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\rR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\rR\u0011\u0010\"\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b#\u0010\rR\u0011\u0010$\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b%\u0010\rR\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u0011\u0010+\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010\tR\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010\tR\u0011\u0010/\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b/\u0010\tR\u0011\u00100\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b0\u0010\tR\u0011\u00101\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b2\u0010\rR\u001e\u00103\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\rR\u0011\u00105\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b6\u0010\rR\u0011\u00107\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b8\u0010\rR\u0011\u00109\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b:\u0010\rR\u0011\u0010;\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b<\u0010\rR\u0018\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?R\u000e\u0010@\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010A\u001a\"\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D\u0018\u00010Bj\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D\u0018\u0001`EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010G¨\u0006d"}, d2 = {"Landroidx/compose/runtime/SlotReader;", "", "table", "Landroidx/compose/runtime/SlotTable;", "(Landroidx/compose/runtime/SlotTable;)V", "<set-?>", "", "closed", "getClosed", "()Z", "", "currentEnd", "getCurrentEnd", "()I", "currentGroup", "getCurrentGroup", "currentSlot", "currentSlotEnd", "currentSlotStack", "Landroidx/compose/runtime/IntStack;", "emptyCount", "groupAux", "getGroupAux", "()Ljava/lang/Object;", "groupEnd", "getGroupEnd", "groupKey", "getGroupKey", "groupNode", "getGroupNode", "groupObjectKey", "getGroupObjectKey", "groupSize", "getGroupSize", "groupSlotCount", "getGroupSlotCount", "groupSlotIndex", "getGroupSlotIndex", "groups", "", "groupsSize", "hadNext", "getHadNext", "hasObjectKey", "getHasObjectKey", "inEmpty", "getInEmpty", "isGroupEnd", "isNode", "nodeCount", "getNodeCount", "parent", "getParent", "parentNodes", "getParentNodes", "remainingSlots", "getRemainingSlots", "size", "getSize", "slot", "getSlot", "slots", "", "[Ljava/lang/Object;", "slotsSize", "sourceInformationMap", "Ljava/util/HashMap;", "Landroidx/compose/runtime/Anchor;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/HashMap;", "getTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "anchor", "index", "beginEmpty", "", "close", "containsMark", "endEmpty", "endGroup", "extractKeys", "", "Landroidx/compose/runtime/KeyInfo;", "get", "groupGet", "group", "hasMark", "next", "node", "parentOf", "reposition", "restoreParent", "skipGroup", "skipToGroupEnd", "startGroup", "startNode", "toString", "", "aux", "objectKey", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SlotReader {
    public static final int $stable = 8;
    private boolean closed;
    private int currentEnd;
    private int currentGroup;
    private int currentSlot;
    private int currentSlotEnd;
    private final androidx.compose.runtime.IntStack currentSlotStack;
    private int emptyCount;
    private final int[] groups;
    private final int groupsSize;
    private boolean hadNext;
    private int parent;
    private final java.lang.Object[] slots;
    private final int slotsSize;
    private java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> sourceInformationMap;
    private final androidx.compose.runtime.SlotTable table;

    static {
            return
    }

    public SlotReader(androidx.compose.runtime.SlotTable r3) {
            r2 = this;
            r2.<init>()
            r2.table = r3
            int[] r0 = r3.getGroups()
            r2.groups = r0
            int r0 = r3.getGroupsSize()
            r2.groupsSize = r0
            java.lang.Object[] r1 = r3.getSlots()
            r2.slots = r1
            int r3 = r3.getSlotsSize()
            r2.slotsSize = r3
            r2.currentEnd = r0
            r3 = -1
            r2.parent = r3
            androidx.compose.runtime.IntStack r3 = new androidx.compose.runtime.IntStack
            r3.<init>()
            r2.currentSlotStack = r3
            return
    }

    public static /* synthetic */ androidx.compose.runtime.Anchor anchor$default(androidx.compose.runtime.SlotReader r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.currentGroup
        L6:
            androidx.compose.runtime.Anchor r0 = r0.anchor(r1)
            return r0
    }

    private final java.lang.Object aux(int[] r2, int r3) {
            r1 = this;
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasAux(r2, r3)
            if (r0 == 0) goto Lf
            java.lang.Object[] r0 = r1.slots
            int r2 = androidx.compose.runtime.SlotTableKt.access$auxIndex(r2, r3)
            r2 = r0[r2]
            goto L15
        Lf:
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
        L15:
            return r2
    }

    private final java.lang.Object node(int[] r2, int r3) {
            r1 = this;
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r2, r3)
            if (r0 == 0) goto Lf
            java.lang.Object[] r0 = r1.slots
            int r2 = androidx.compose.runtime.SlotTableKt.access$nodeIndex(r2, r3)
            r2 = r0[r2]
            goto L15
        Lf:
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
        L15:
            return r2
    }

    private final java.lang.Object objectKey(int[] r2, int r3) {
            r1 = this;
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r2, r3)
            if (r0 == 0) goto Lf
            java.lang.Object[] r0 = r1.slots
            int r2 = androidx.compose.runtime.SlotTableKt.access$objectKeyIndex(r2, r3)
            r2 = r0[r2]
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public final androidx.compose.runtime.Anchor anchor(int r4) {
            r3 = this;
            androidx.compose.runtime.SlotTable r0 = r3.table
            java.util.ArrayList r0 = r0.getAnchors$runtime_release()
            int r1 = r3.groupsSize
            int r1 = androidx.compose.runtime.SlotTableKt.access$search(r0, r4, r1)
            if (r1 >= 0) goto L1a
            androidx.compose.runtime.Anchor r2 = new androidx.compose.runtime.Anchor
            r2.<init>(r4)
            int r1 = r1 + 1
            int r4 = -r1
            r0.add(r4, r2)
            goto L21
        L1a:
            java.lang.Object r4 = r0.get(r1)
            r2 = r4
            androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
        L21:
            return r2
    }

    public final void beginEmpty() {
            r1 = this;
            int r0 = r1.emptyCount
            int r0 = r0 + 1
            r1.emptyCount = r0
            return
    }

    public final void close() {
            r2 = this;
            r0 = 1
            r2.closed = r0
            androidx.compose.runtime.SlotTable r0 = r2.table
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r1 = r2.sourceInformationMap
            r0.close$runtime_release(r2, r1)
            return
    }

    public final boolean containsMark(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$containsMark(r0, r2)
            return r2
    }

    public final void endEmpty() {
            r1 = this;
            int r0 = r1.emptyCount
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto Le
            java.lang.String r0 = "Unbalanced begin/end empty"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        Le:
            int r0 = r1.emptyCount
            int r0 = r0 + (-1)
            r1.emptyCount = r0
            return
    }

    public final void endGroup() {
            r4 = this;
            int r0 = r4.emptyCount
            if (r0 != 0) goto L4e
            int r0 = r4.currentGroup
            int r1 = r4.currentEnd
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r3
        Lf:
            if (r0 != 0) goto L16
            java.lang.String r0 = "endGroup() not called at the end of a group"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L16:
            int[] r0 = r4.groups
            int r1 = r4.parent
            int r0 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r0, r1)
            r4.parent = r0
            if (r0 >= 0) goto L25
            int r1 = r4.groupsSize
            goto L2c
        L25:
            int[] r1 = r4.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$groupSize(r1, r0)
            int r1 = r1 + r0
        L2c:
            r4.currentEnd = r1
            androidx.compose.runtime.IntStack r1 = r4.currentSlotStack
            int r1 = r1.pop()
            if (r1 >= 0) goto L3b
            r4.currentSlot = r3
            r4.currentSlotEnd = r3
            goto L4e
        L3b:
            r4.currentSlot = r1
            int r1 = r4.groupsSize
            int r1 = r1 - r2
            if (r0 < r1) goto L45
            int r0 = r4.slotsSize
            goto L4c
        L45:
            int[] r1 = r4.groups
            int r0 = r0 + r2
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r0)
        L4c:
            r4.currentSlotEnd = r0
        L4e:
            return
    }

    public final java.util.List<androidx.compose.runtime.KeyInfo> extractKeys() {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            int r1 = r10.emptyCount
            if (r1 <= 0) goto Lc
            return r0
        Lc:
            int r1 = r10.currentGroup
            r2 = 0
            r8 = r2
        L10:
            int r2 = r10.currentEnd
            if (r1 >= r2) goto L46
            androidx.compose.runtime.KeyInfo r2 = new androidx.compose.runtime.KeyInfo
            int[] r3 = r10.groups
            int r4 = androidx.compose.runtime.SlotTableKt.access$key(r3, r1)
            int[] r3 = r10.groups
            java.lang.Object r5 = r10.objectKey(r3, r1)
            int[] r3 = r10.groups
            boolean r3 = androidx.compose.runtime.SlotTableKt.access$isNode(r3, r1)
            if (r3 == 0) goto L2c
            r3 = 1
            goto L32
        L2c:
            int[] r3 = r10.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r3, r1)
        L32:
            r7 = r3
            int r9 = r8 + 1
            r3 = r2
            r6 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r0.add(r2)
            int[] r2 = r10.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r2, r1)
            int r1 = r1 + r2
            r8 = r9
            goto L10
        L46:
            return r0
    }

    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.currentSlot
            int r0 = r0 + r2
            int r2 = r1.currentSlotEnd
            if (r0 >= r2) goto Lc
            java.lang.Object[] r2 = r1.slots
            r2 = r2[r0]
            goto L12
        Lc:
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
        L12:
            return r2
    }

    public final boolean getClosed() {
            r1 = this;
            boolean r0 = r1.closed
            return r0
    }

    public final int getCurrentEnd() {
            r1 = this;
            int r0 = r1.currentEnd
            return r0
    }

    public final int getCurrentGroup() {
            r1 = this;
            int r0 = r1.currentGroup
            return r0
    }

    public final java.lang.Object getGroupAux() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentEnd
            if (r0 >= r1) goto Ld
            int[] r1 = r2.groups
            java.lang.Object r0 = r2.aux(r1, r0)
            goto L12
        Ld:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L12:
            return r0
    }

    public final int getGroupEnd() {
            r1 = this;
            int r0 = r1.currentEnd
            return r0
    }

    public final int getGroupKey() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentEnd
            if (r0 >= r1) goto Ld
            int[] r1 = r2.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$key(r1, r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public final java.lang.Object getGroupNode() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentEnd
            if (r0 >= r1) goto Ld
            int[] r1 = r2.groups
            java.lang.Object r0 = r2.node(r1, r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public final java.lang.Object getGroupObjectKey() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentEnd
            if (r0 >= r1) goto Ld
            int[] r1 = r2.groups
            java.lang.Object r0 = r2.objectKey(r1, r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public final int getGroupSize() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.currentGroup
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r1)
            return r0
    }

    public final int getGroupSlotCount() {
            r3 = this;
            int r0 = r3.currentGroup
            int[] r1 = r3.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r1, r0)
            int r0 = r0 + 1
            int r2 = r3.groupsSize
            if (r0 >= r2) goto L15
            int[] r2 = r3.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r2, r0)
            goto L17
        L15:
            int r0 = r3.slotsSize
        L17:
            int r0 = r0 - r1
            return r0
    }

    public final int getGroupSlotIndex() {
            r3 = this;
            int r0 = r3.currentSlot
            int[] r1 = r3.groups
            int r2 = r3.parent
            int r1 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r1, r2)
            int r0 = r0 - r1
            return r0
    }

    public final boolean getHadNext() {
            r1 = this;
            boolean r0 = r1.hadNext
            return r0
    }

    public final boolean getHasObjectKey() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentEnd
            if (r0 >= r1) goto L10
            int[] r1 = r2.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r1, r0)
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    public final boolean getInEmpty() {
            r1 = this;
            int r0 = r1.emptyCount
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int getNodeCount() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.currentGroup
            int r0 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r0, r1)
            return r0
    }

    public final int getParent() {
            r1 = this;
            int r0 = r1.parent
            return r0
    }

    public final int getParentNodes() {
            r2 = this;
            int r0 = r2.parent
            if (r0 < 0) goto Lb
            int[] r1 = r2.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r1, r0)
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    public final int getRemainingSlots() {
            r2 = this;
            int r0 = r2.currentSlotEnd
            int r1 = r2.currentSlot
            int r0 = r0 - r1
            return r0
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.groupsSize
            return r0
    }

    public final int getSlot() {
            r3 = this;
            int r0 = r3.currentSlot
            int[] r1 = r3.groups
            int r2 = r3.parent
            int r1 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r1, r2)
            int r0 = r0 - r1
            return r0
    }

    public final androidx.compose.runtime.SlotTable getTable$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            return r0
    }

    public final java.lang.Object groupAux(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            java.lang.Object r2 = r1.aux(r0, r2)
            return r2
    }

    public final int groupEnd(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r2)
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.Object groupGet(int r2) {
            r1 = this;
            int r0 = r1.currentGroup
            java.lang.Object r2 = r1.groupGet(r0, r2)
            return r2
    }

    public final java.lang.Object groupGet(int r3, int r4) {
            r2 = this;
            int[] r0 = r2.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r0, r3)
            int r3 = r3 + 1
            int r1 = r2.groupsSize
            if (r3 >= r1) goto L13
            int[] r1 = r2.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r3)
            goto L15
        L13:
            int r3 = r2.slotsSize
        L15:
            int r0 = r0 + r4
            if (r0 >= r3) goto L1d
            java.lang.Object[] r3 = r2.slots
            r3 = r3[r0]
            goto L23
        L1d:
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
        L23:
            return r3
    }

    public final int groupKey(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$key(r0, r2)
            return r2
    }

    public final int groupKey(androidx.compose.runtime.Anchor r3) {
            r2 = this;
            boolean r0 = r3.getValid()
            if (r0 == 0) goto L13
            int[] r0 = r2.groups
            androidx.compose.runtime.SlotTable r1 = r2.table
            int r3 = r1.anchorIndex(r3)
            int r3 = androidx.compose.runtime.SlotTableKt.access$key(r0, r3)
            goto L14
        L13:
            r3 = 0
        L14:
            return r3
    }

    public final java.lang.Object groupObjectKey(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            java.lang.Object r2 = r1.objectKey(r0, r2)
            return r2
    }

    public final int groupSize(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r2)
            return r2
    }

    public final boolean hasMark(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$hasMark(r0, r2)
            return r2
    }

    public final boolean hasObjectKey(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r0, r2)
            return r2
    }

    public final boolean isGroupEnd() {
            r2 = this;
            boolean r0 = r2.getInEmpty()
            if (r0 != 0) goto Lf
            int r0 = r2.currentGroup
            int r1 = r2.currentEnd
            if (r0 != r1) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            return r0
    }

    public final boolean isNode() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.currentGroup
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r1)
            return r0
    }

    public final boolean isNode(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r2)
            return r2
    }

    public final java.lang.Object next() {
            r3 = this;
            int r0 = r3.emptyCount
            if (r0 > 0) goto L17
            int r0 = r3.currentSlot
            int r1 = r3.currentSlotEnd
            if (r0 < r1) goto Lb
            goto L17
        Lb:
            r1 = 1
            r3.hadNext = r1
            java.lang.Object[] r1 = r3.slots
            int r2 = r0 + 1
            r3.currentSlot = r2
            r0 = r1[r0]
            return r0
        L17:
            r0 = 0
            r3.hadNext = r0
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            return r0
    }

    public final java.lang.Object node(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r2)
            if (r0 == 0) goto Lf
            int[] r0 = r1.groups
            java.lang.Object r2 = r1.node(r0, r2)
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public final int nodeCount(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r0, r2)
            return r2
    }

    public final int parent(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r0, r2)
            return r2
    }

    public final int parentOf(int r3) {
            r2 = this;
            if (r3 < 0) goto L8
            int r0 = r2.groupsSize
            if (r3 >= r0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid group index "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L1d:
            int[] r0 = r2.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r0, r3)
            return r3
    }

    public final void reposition(int r3) {
            r2 = this;
            int r0 = r2.emptyCount
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot reposition while in an empty region"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            r2.currentGroup = r3
            int r0 = r2.groupsSize
            if (r3 >= r0) goto L1c
            int[] r0 = r2.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r0, r3)
            goto L1d
        L1c:
            r3 = -1
        L1d:
            r2.parent = r3
            if (r3 >= 0) goto L26
            int r3 = r2.groupsSize
            r2.currentEnd = r3
            goto L2f
        L26:
            int[] r0 = r2.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r3)
            int r3 = r3 + r0
            r2.currentEnd = r3
        L2f:
            r2.currentSlot = r1
            r2.currentSlotEnd = r1
            return
    }

    public final void restoreParent(int r6) {
            r5 = this;
            int[] r0 = r5.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r6)
            int r0 = r0 + r6
            int r1 = r5.currentGroup
            r2 = 0
            if (r1 < r6) goto L10
            if (r1 > r0) goto L10
            r3 = 1
            goto L11
        L10:
            r3 = r2
        L11:
            if (r3 != 0) goto L2f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Index "
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r4 = " is not a parent of "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r1 = r1.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r1)
        L2f:
            r5.parent = r6
            r5.currentEnd = r0
            r5.currentSlot = r2
            r5.currentSlotEnd = r2
            return
    }

    public final int skipGroup() {
            r3 = this;
            int r0 = r3.emptyCount
            r1 = 1
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot skip while in an empty region"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            int[] r0 = r3.groups
            int r2 = r3.currentGroup
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r2)
            if (r0 == 0) goto L1a
            goto L22
        L1a:
            int[] r0 = r3.groups
            int r1 = r3.currentGroup
            int r1 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r0, r1)
        L22:
            int r0 = r3.currentGroup
            int[] r2 = r3.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r2, r0)
            int r0 = r0 + r2
            r3.currentGroup = r0
            return r1
    }

    public final void skipToGroupEnd() {
            r2 = this;
            int r0 = r2.emptyCount
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot skip the enclosing group while in an empty region"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            int r0 = r2.currentEnd
            r2.currentGroup = r0
            r2.currentSlot = r1
            r2.currentSlotEnd = r1
            return
    }

    public final void startGroup() {
            r5 = this;
            int r0 = r5.emptyCount
            if (r0 > 0) goto L69
            int r0 = r5.parent
            int r1 = r5.currentGroup
            int[] r2 = r5.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r2, r1)
            r3 = 1
            if (r2 != r0) goto L13
            r2 = r3
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 != 0) goto L1b
            java.lang.String r2 = "Invalid slot table detected"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r2)
        L1b:
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r2 = r5.sourceInformationMap
            if (r2 == 0) goto L30
            androidx.compose.runtime.Anchor r0 = r5.anchor(r0)
            java.lang.Object r0 = r2.get(r0)
            androidx.compose.runtime.GroupSourceInformation r0 = (androidx.compose.runtime.GroupSourceInformation) r0
            if (r0 == 0) goto L30
            androidx.compose.runtime.SlotTable r2 = r5.table
            r0.reportGroup(r2, r1)
        L30:
            androidx.compose.runtime.IntStack r0 = r5.currentSlotStack
            int r2 = r5.currentSlot
            int r4 = r5.currentSlotEnd
            if (r2 != 0) goto L3f
            if (r4 != 0) goto L3f
            r2 = -1
            r0.push(r2)
            goto L42
        L3f:
            r0.push(r2)
        L42:
            r5.parent = r1
            int[] r0 = r5.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r1)
            int r0 = r0 + r1
            r5.currentEnd = r0
            int r0 = r1 + 1
            r5.currentGroup = r0
            int[] r2 = r5.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r2, r1)
            r5.currentSlot = r2
            int r2 = r5.groupsSize
            int r2 = r2 - r3
            if (r1 < r2) goto L61
            int r0 = r5.slotsSize
            goto L67
        L61:
            int[] r1 = r5.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r0)
        L67:
            r5.currentSlotEnd = r0
        L69:
            return
    }

    public final void startNode() {
            r2 = this;
            int r0 = r2.emptyCount
            if (r0 > 0) goto L16
            int[] r0 = r2.groups
            int r1 = r2.currentGroup
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r1)
            if (r0 != 0) goto L13
            java.lang.String r0 = "Expected a node group"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L13:
            r2.startGroup()
        L16:
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlotReader(current="
            r0.<init>(r1)
            int r1 = r2.currentGroup
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", key="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.getGroupKey()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", parent="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.parent
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", end="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.currentEnd
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
