package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0002J\t\u0010\u0011\u001a\u00020\u0002H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/GroupIterator;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "table", "Landroidx/compose/runtime/SlotTable;", "start", "", "end", "(Landroidx/compose/runtime/SlotTable;II)V", "getEnd", "()I", "index", "getTable", "()Landroidx/compose/runtime/SlotTable;", "version", "hasNext", "", "next", "validateRead", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GroupIterator implements java.util.Iterator<androidx.compose.runtime.tooling.CompositionGroup>, kotlin.jvm.internal.markers.KMappedMarker {
    private final int end;
    private int index;
    private final androidx.compose.runtime.SlotTable table;
    private final int version;

    public GroupIterator(androidx.compose.runtime.SlotTable r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.table = r1
            r0.end = r3
            r0.index = r2
            int r2 = r1.getVersion$runtime_release()
            r0.version = r2
            boolean r1 = r1.getWriter$runtime_release()
            if (r1 != 0) goto L16
            return
        L16:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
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

    public final int getEnd() {
            r1 = this;
            int r0 = r1.end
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

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public androidx.compose.runtime.tooling.CompositionGroup next() {
            r4 = this;
            r4.validateRead()
            int r0 = r4.index
            androidx.compose.runtime.SlotTable r1 = r4.table
            int[] r1 = r1.getGroups()
            int r1 = androidx.compose.runtime.SlotTableKt.access$groupSize(r1, r0)
            int r1 = r1 + r0
            r4.index = r1
            androidx.compose.runtime.SlotTableGroup r1 = new androidx.compose.runtime.SlotTableGroup
            androidx.compose.runtime.SlotTable r2 = r4.table
            int r3 = r4.version
            r1.<init>(r2, r0, r3)
            androidx.compose.runtime.tooling.CompositionGroup r1 = (androidx.compose.runtime.tooling.CompositionGroup) r1
            return r1
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ androidx.compose.runtime.tooling.CompositionGroup next() {
            r1 = this;
            androidx.compose.runtime.tooling.CompositionGroup r0 = r1.next()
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
