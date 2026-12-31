package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0014\u001a\u00020\u0015H\u0096\u0002J\u0011\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0096\u0002J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Landroidx/compose/runtime/DataIterator;", "", "", "", "table", "Landroidx/compose/runtime/SlotTable;", "group", "", "(Landroidx/compose/runtime/SlotTable;I)V", "end", "getEnd", "()I", "index", "getIndex", "setIndex", "(I)V", "start", "getStart", "getTable", "()Landroidx/compose/runtime/SlotTable;", "hasNext", "", "iterator", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DataIterator implements java.lang.Iterable<java.lang.Object>, java.util.Iterator<java.lang.Object>, kotlin.jvm.internal.markers.KMappedMarker {
    private final int end;
    private int index;
    private final int start;
    private final androidx.compose.runtime.SlotTable table;

    public DataIterator(androidx.compose.runtime.SlotTable r3, int r4) {
            r2 = this;
            r2.<init>()
            r2.table = r3
            int[] r0 = r3.getGroups()
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r0, r4)
            r2.start = r0
            int r4 = r4 + 1
            int r1 = r3.getGroupsSize()
            if (r4 >= r1) goto L20
            int[] r3 = r3.getGroups()
            int r3 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r3, r4)
            goto L24
        L20:
            int r3 = r3.getSlotsSize()
        L24:
            r2.end = r3
            r2.index = r0
            return
    }

    public final int getEnd() {
            r1 = this;
            int r0 = r1.end
            return r0
    }

    public final int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public final int getStart() {
            r1 = this;
            int r0 = r1.start
            return r0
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
            r2 = this;
            int r0 = r2.index
            if (r0 < 0) goto L18
            androidx.compose.runtime.SlotTable r1 = r2.table
            java.lang.Object[] r1 = r1.getSlots()
            int r1 = r1.length
            if (r0 >= r1) goto L18
            androidx.compose.runtime.SlotTable r0 = r2.table
            java.lang.Object[] r0 = r0.getSlots()
            int r1 = r2.index
            r0 = r0[r1]
            goto L19
        L18:
            r0 = 0
        L19:
            int r1 = r2.index
            int r1 = r1 + 1
            r2.index = r1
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

    public final void setIndex(int r1) {
            r0 = this;
            r0.index = r1
            return
    }
}
