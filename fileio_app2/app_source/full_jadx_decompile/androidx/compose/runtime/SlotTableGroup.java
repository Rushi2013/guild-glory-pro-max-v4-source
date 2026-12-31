package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010(\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0012\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\rH\u0016J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010)H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0002R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u0016\u0010\u001f\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0010¨\u0006,"}, d2 = {"Landroidx/compose/runtime/SlotTableGroup;", "Landroidx/compose/runtime/tooling/CompositionGroup;", "", "table", "Landroidx/compose/runtime/SlotTable;", "group", "", "version", "(Landroidx/compose/runtime/SlotTable;II)V", "compositionGroups", "getCompositionGroups", "()Ljava/lang/Iterable;", "data", "", "getData", "getGroup", "()I", "groupSize", "getGroupSize", "identity", "getIdentity", "()Ljava/lang/Object;", "isEmpty", "", "()Z", "key", "getKey", "node", "getNode", "slotsSize", "getSlotsSize", "sourceInfo", "", "getSourceInfo", "()Ljava/lang/String;", "getTable", "()Landroidx/compose/runtime/SlotTable;", "getVersion", "find", "identityToFind", "iterator", "", "validateRead", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SlotTableGroup implements androidx.compose.runtime.tooling.CompositionGroup, java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup>, kotlin.jvm.internal.markers.KMappedMarker {
    private final int group;
    private final androidx.compose.runtime.SlotTable table;
    private final int version;

    public SlotTableGroup(androidx.compose.runtime.SlotTable r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.table = r1
            r0.group = r2
            r0.version = r3
            return
    }

    public /* synthetic */ SlotTableGroup(androidx.compose.runtime.SlotTable r1, int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L8
            int r3 = r1.getVersion$runtime_release()
        L8:
            r0.<init>(r1, r2, r3)
            return
    }

    private static final androidx.compose.runtime.tooling.CompositionGroup find$findAnchoredGroup(androidx.compose.runtime.SlotTableGroup r3, androidx.compose.runtime.Anchor r4) {
            androidx.compose.runtime.SlotTable r0 = r3.table
            boolean r0 = r0.ownsAnchor(r4)
            if (r0 == 0) goto L2e
            androidx.compose.runtime.SlotTable r0 = r3.table
            int r4 = r0.anchorIndex(r4)
            int r0 = r3.group
            if (r4 < r0) goto L2e
            int r0 = r4 - r0
            androidx.compose.runtime.SlotTable r1 = r3.table
            int[] r1 = r1.getGroups()
            int r2 = r3.group
            int r1 = androidx.compose.runtime.SlotTableKt.access$groupSize(r1, r2)
            if (r0 >= r1) goto L2e
            androidx.compose.runtime.SlotTableGroup r0 = new androidx.compose.runtime.SlotTableGroup
            androidx.compose.runtime.SlotTable r1 = r3.table
            int r3 = r3.version
            r0.<init>(r1, r4, r3)
            androidx.compose.runtime.tooling.CompositionGroup r0 = (androidx.compose.runtime.tooling.CompositionGroup) r0
            return r0
        L2e:
            r3 = 0
            return r3
    }

    private static final androidx.compose.runtime.tooling.CompositionGroup find$findRelativeGroup(androidx.compose.runtime.tooling.CompositionGroup r0, int r1) {
            java.lang.Iterable r0 = r0.getCompositionGroups()
            java.util.List r0 = kotlin.collections.CollectionsKt.drop(r0, r1)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            androidx.compose.runtime.tooling.CompositionGroup r0 = (androidx.compose.runtime.tooling.CompositionGroup) r0
            return r0
    }

    private final void validateRead() {
            r2 = this;
            androidx.compose.runtime.SlotTable r0 = r2.table
            int r0 = r0.getVersion$runtime_release()
            int r1 = r2.version
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public androidx.compose.runtime.tooling.CompositionGroup find(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.runtime.Anchor
            if (r0 == 0) goto Lb
            androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
            androidx.compose.runtime.tooling.CompositionGroup r3 = find$findAnchoredGroup(r2, r3)
            goto L26
        Lb:
            boolean r0 = r3 instanceof androidx.compose.runtime.SourceInformationSlotTableGroupIdentity
            r1 = 0
            if (r0 == 0) goto L25
            androidx.compose.runtime.SourceInformationSlotTableGroupIdentity r3 = (androidx.compose.runtime.SourceInformationSlotTableGroupIdentity) r3
            java.lang.Object r0 = r3.getParentIdentity()
            androidx.compose.runtime.tooling.CompositionGroup r0 = r2.find(r0)
            if (r0 == 0) goto L25
            int r3 = r3.getIndex()
            androidx.compose.runtime.tooling.CompositionGroup r3 = find$findRelativeGroup(r0, r3)
            goto L26
        L25:
            r3 = r1
        L26:
            return r3
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup> getCompositionGroups() {
            r1 = this;
            r0 = r1
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Iterable<java.lang.Object> getData() {
            r4 = this;
            androidx.compose.runtime.SlotTable r0 = r4.table
            int r1 = r4.group
            androidx.compose.runtime.GroupSourceInformation r0 = r0.sourceInformationOf(r1)
            if (r0 == 0) goto L16
            androidx.compose.runtime.SourceInformationGroupDataIterator r1 = new androidx.compose.runtime.SourceInformationGroupDataIterator
            androidx.compose.runtime.SlotTable r2 = r4.table
            int r3 = r4.group
            r1.<init>(r2, r3, r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            goto L22
        L16:
            androidx.compose.runtime.DataIterator r0 = new androidx.compose.runtime.DataIterator
            androidx.compose.runtime.SlotTable r1 = r4.table
            int r2 = r4.group
            r0.<init>(r1, r2)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
        L22:
            return r1
    }

    public final int getGroup() {
            r1 = this;
            int r0 = r1.group
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public int getGroupSize() {
            r2 = this;
            androidx.compose.runtime.SlotTable r0 = r2.table
            int[] r0 = r0.getGroups()
            int r1 = r2.group
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r1)
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Object getIdentity() {
            r2 = this;
            r2.validateRead()
            androidx.compose.runtime.SlotTable r0 = r2.table
            androidx.compose.runtime.SlotReader r0 = r0.openReader()
            int r1 = r2.group     // Catch: java.lang.Throwable -> L13
            androidx.compose.runtime.Anchor r1 = r0.anchor(r1)     // Catch: java.lang.Throwable -> L13
            r0.close()
            return r1
        L13:
            r1 = move-exception
            r0.close()
            throw r1
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Object getKey() {
            r3 = this;
            androidx.compose.runtime.SlotTable r0 = r3.table
            int[] r0 = r0.getGroups()
            int r1 = r3.group
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r0, r1)
            if (r0 == 0) goto L26
            androidx.compose.runtime.SlotTable r0 = r3.table
            java.lang.Object[] r0 = r0.getSlots()
            androidx.compose.runtime.SlotTable r1 = r3.table
            int[] r1 = r1.getGroups()
            int r2 = r3.group
            int r1 = androidx.compose.runtime.SlotTableKt.access$objectKeyIndex(r1, r2)
            r0 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L36
        L26:
            androidx.compose.runtime.SlotTable r0 = r3.table
            int[] r0 = r0.getGroups()
            int r1 = r3.group
            int r0 = androidx.compose.runtime.SlotTableKt.access$key(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L36:
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Object getNode() {
            r3 = this;
            androidx.compose.runtime.SlotTable r0 = r3.table
            int[] r0 = r0.getGroups()
            int r1 = r3.group
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r1)
            if (r0 == 0) goto L23
            androidx.compose.runtime.SlotTable r0 = r3.table
            java.lang.Object[] r0 = r0.getSlots()
            androidx.compose.runtime.SlotTable r1 = r3.table
            int[] r1 = r1.getGroups()
            int r2 = r3.group
            int r1 = androidx.compose.runtime.SlotTableKt.access$nodeIndex(r1, r2)
            r0 = r0[r1]
            goto L24
        L23:
            r0 = 0
        L24:
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public int getSlotsSize() {
            r3 = this;
            int r0 = r3.group
            int r1 = r3.getGroupSize()
            int r0 = r0 + r1
            androidx.compose.runtime.SlotTable r1 = r3.table
            int r1 = r1.getGroupsSize()
            if (r0 >= r1) goto L1a
            androidx.compose.runtime.SlotTable r1 = r3.table
            int[] r1 = r1.getGroups()
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r0)
            goto L20
        L1a:
            androidx.compose.runtime.SlotTable r0 = r3.table
            int r0 = r0.getSlotsSize()
        L20:
            androidx.compose.runtime.SlotTable r1 = r3.table
            int[] r1 = r1.getGroups()
            int r2 = r3.group
            int r1 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r2)
            int r0 = r0 - r1
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.String getSourceInfo() {
            r4 = this;
            androidx.compose.runtime.SlotTable r0 = r4.table
            int[] r0 = r0.getGroups()
            int r1 = r4.group
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasAux(r0, r1)
            r1 = 0
            if (r0 == 0) goto L2b
            androidx.compose.runtime.SlotTable r0 = r4.table
            java.lang.Object[] r0 = r0.getSlots()
            androidx.compose.runtime.SlotTable r2 = r4.table
            int[] r2 = r2.getGroups()
            int r3 = r4.group
            int r2 = androidx.compose.runtime.SlotTableKt.access$auxIndex(r2, r3)
            r0 = r0[r2]
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L39
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            goto L39
        L2b:
            androidx.compose.runtime.SlotTable r0 = r4.table
            int r2 = r4.group
            androidx.compose.runtime.GroupSourceInformation r0 = r0.sourceInformationOf(r2)
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getSourceInformation()
        L39:
            return r1
    }

    public final androidx.compose.runtime.SlotTable getTable() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            return r0
    }

    public final int getVersion() {
            r1 = this;
            int r0 = r1.version
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public boolean isEmpty() {
            r2 = this;
            androidx.compose.runtime.SlotTable r0 = r2.table
            int[] r0 = r0.getGroups()
            int r1 = r2.group
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r1)
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<androidx.compose.runtime.tooling.CompositionGroup> iterator() {
            r6 = this;
            r6.validateRead()
            androidx.compose.runtime.SlotTable r0 = r6.table
            int r1 = r6.group
            androidx.compose.runtime.GroupSourceInformation r0 = r0.sourceInformationOf(r1)
            if (r0 == 0) goto L22
            androidx.compose.runtime.SourceInformationGroupIterator r1 = new androidx.compose.runtime.SourceInformationGroupIterator
            androidx.compose.runtime.SlotTable r2 = r6.table
            int r3 = r6.group
            androidx.compose.runtime.AnchoredGroupPath r4 = new androidx.compose.runtime.AnchoredGroupPath
            int r5 = r6.group
            r4.<init>(r5)
            androidx.compose.runtime.SourceInformationGroupPath r4 = (androidx.compose.runtime.SourceInformationGroupPath) r4
            r1.<init>(r2, r3, r0, r4)
            java.util.Iterator r1 = (java.util.Iterator) r1
            goto L3b
        L22:
            androidx.compose.runtime.GroupIterator r0 = new androidx.compose.runtime.GroupIterator
            androidx.compose.runtime.SlotTable r1 = r6.table
            int r2 = r6.group
            int r3 = r2 + 1
            int[] r4 = r1.getGroups()
            int r5 = r6.group
            int r4 = androidx.compose.runtime.SlotTableKt.access$groupSize(r4, r5)
            int r2 = r2 + r4
            r0.<init>(r1, r3, r2)
            r1 = r0
            java.util.Iterator r1 = (java.util.Iterator) r1
        L3b:
            return r1
    }
}
