package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateList.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J\t\u0010\u0011\u001a\u00020\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\r\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u001b\u001a\u00020\u000eH\u0002R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/snapshots/StateListIterator;", "T", "", "list", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "offset", "", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;I)V", "index", "lastRequested", "getList", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "structure", "add", "", "element", "(Ljava/lang/Object;)V", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "previous", "previousIndex", "remove", "set", "validateModification", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StateListIterator<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMutableListIterator {
    private int index;
    private int lastRequested;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<T> list;
    private int structure;

    public StateListIterator(androidx.compose.runtime.snapshots.SnapshotStateList<T> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.list = r1
            int r2 = r2 + (-1)
            r0.index = r2
            r2 = -1
            r0.lastRequested = r2
            int r1 = r1.getStructure$runtime_release()
            r0.structure = r1
            return
    }

    private final void validateModification() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.list
            int r0 = r0.getStructure$runtime_release()
            int r1 = r2.structure
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public void add(T r3) {
            r2 = this;
            r2.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.list
            int r1 = r2.index
            int r1 = r1 + 1
            r0.add(r1, r3)
            r3 = -1
            r2.lastRequested = r3
            int r3 = r2.index
            int r3 = r3 + 1
            r2.index = r3
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r3 = r2.list
            int r3 = r3.getStructure$runtime_release()
            r2.structure = r3
            return
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateList<T> getList() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r1.list
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
            r3 = this;
            int r0 = r3.index
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r3.list
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            if (r0 >= r1) goto Ld
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
            r1 = this;
            int r0 = r1.index
            if (r0 < 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
            r2 = this;
            r2.validateModification()
            int r0 = r2.index
            int r0 = r0 + 1
            r2.lastRequested = r0
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.list
            int r1 = r1.size()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$validateRange(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.list
            java.lang.Object r1 = r1.get(r0)
            r2.index = r0
            return r1
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
            r1 = this;
            int r0 = r1.index
            int r0 = r0 + 1
            return r0
    }

    @Override // java.util.ListIterator
    public T previous() {
            r2 = this;
            r2.validateModification()
            int r0 = r2.index
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.list
            int r1 = r1.size()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$validateRange(r0, r1)
            int r0 = r2.index
            r2.lastRequested = r0
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.list
            java.lang.Object r0 = r1.get(r0)
            int r1 = r2.index
            int r1 = r1 + (-1)
            r2.index = r1
            return r0
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
            r2 = this;
            r2.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.list
            int r1 = r2.index
            r0.remove(r1)
            int r0 = r2.index
            r1 = -1
            int r0 = r0 + r1
            r2.index = r0
            r2.lastRequested = r1
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.list
            int r0 = r0.getStructure$runtime_release()
            r2.structure = r0
            return
    }

    @Override // java.util.ListIterator
    public void set(T r3) {
            r2 = this;
            r2.validateModification()
            int r0 = r2.lastRequested
            if (r0 < 0) goto L15
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.list
            r1.set(r0, r3)
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r3 = r2.list
            int r3 = r3.getStructure$runtime_release()
            r2.structure = r3
            return
        L15:
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$invalidIteratorSet()
            kotlin.KotlinNothingValueException r3 = new kotlin.KotlinNothingValueException
            r3.<init>()
            throw r3
    }
}
