package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\u0011\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/SourceInformationGroupDataIterator;", "", "", "", "table", "Landroidx/compose/runtime/SlotTable;", "group", "", "sourceInformation", "Landroidx/compose/runtime/GroupSourceInformation;", "(Landroidx/compose/runtime/SlotTable;ILandroidx/compose/runtime/GroupSourceInformation;)V", "base", "end", "filter", "Landroidx/compose/runtime/BitVector;", "index", "start", "getTable", "()Landroidx/compose/runtime/SlotTable;", "hasNext", "", "iterator", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SourceInformationGroupDataIterator implements java.lang.Iterable<java.lang.Object>, java.util.Iterator<java.lang.Object>, kotlin.jvm.internal.markers.KMappedMarker {
    private final int base;
    private final int end;
    private final androidx.compose.runtime.BitVector filter;
    private int index;
    private final int start;
    private final androidx.compose.runtime.SlotTable table;

    public SourceInformationGroupDataIterator(androidx.compose.runtime.SlotTable r4, int r5, androidx.compose.runtime.GroupSourceInformation r6) {
            r3 = this;
            r3.<init>()
            r3.table = r4
            int[] r0 = r4.getGroups()
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r0, r5)
            r3.base = r0
            int r1 = r6.getDataStartOffset()
            r3.start = r1
            int r1 = r6.getDataEndOffset()
            if (r1 <= 0) goto L1c
            goto L33
        L1c:
            int r5 = r5 + 1
            int r1 = r4.getGroupsSize()
            if (r5 >= r1) goto L2d
            int[] r4 = r4.getGroups()
            int r4 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r4, r5)
            goto L31
        L2d:
            int r4 = r4.getSlotsSize()
        L31:
            int r1 = r4 - r0
        L33:
            r3.end = r1
            androidx.compose.runtime.BitVector r4 = new androidx.compose.runtime.BitVector
            r4.<init>()
            java.util.ArrayList r5 = r6.getGroups()
            if (r5 != 0) goto L41
            goto L62
        L41:
            java.util.List r5 = (java.util.List) r5
            int r6 = r5.size()
            r0 = 0
        L48:
            if (r0 >= r6) goto L62
            java.lang.Object r1 = r5.get(r0)
            boolean r2 = r1 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r2 == 0) goto L5f
            androidx.compose.runtime.GroupSourceInformation r1 = (androidx.compose.runtime.GroupSourceInformation) r1
            int r2 = r1.getDataStartOffset()
            int r1 = r1.getDataEndOffset()
            r4.setRange(r2, r1)
        L5f:
            int r0 = r0 + 1
            goto L48
        L62:
            r3.filter = r4
            int r5 = r3.start
            int r4 = r4.nextClear(r5)
            r3.index = r4
            return
    }

    public final androidx.compose.runtime.SlotTable getTable() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.index
            int r1 = r2.end
            if (r0 >= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<java.lang.Object> iterator() {
            r1 = this;
            r0 = r1
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
            r3 = this;
            int r0 = r3.end
            int r1 = r3.index
            if (r1 < 0) goto L16
            if (r1 >= r0) goto L16
            androidx.compose.runtime.SlotTable r0 = r3.table
            java.lang.Object[] r0 = r0.getSlots()
            int r1 = r3.base
            int r2 = r3.index
            int r1 = r1 + r2
            r0 = r0[r1]
            goto L17
        L16:
            r0 = 0
        L17:
            androidx.compose.runtime.BitVector r1 = r3.filter
            int r2 = r3.index
            int r2 = r2 + 1
            int r1 = r1.nextClear(r2)
            r3.index = r1
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
