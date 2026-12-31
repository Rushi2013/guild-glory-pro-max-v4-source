package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateList.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0011\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\u0016\u0010\u0018\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u0016\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0014J\u0016\u0010\u001d\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\u0016\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0012H\u0016J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0002J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0016\u0010)\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\u0015\u0010*\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u001fJ\u0016\u0010+\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\u001e\u0010,\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010-J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010/\u001a\u00020\u0015H\u0002R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Landroidx/compose/runtime/snapshots/SubList;", "T", "", "parentList", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "fromIndex", "", "toIndex", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;II)V", "offset", "getParentList", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "<set-?>", "size", "getSize", "()I", "structure", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "validateModification", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SubList<T> implements java.util.List<T>, kotlin.jvm.internal.markers.KMutableList {
    private final int offset;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<T> parentList;
    private int size;
    private int structure;

    public SubList(androidx.compose.runtime.snapshots.SnapshotStateList<T> r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.parentList = r1
            r0.offset = r2
            int r1 = r1.getStructure$runtime_release()
            r0.structure = r1
            int r3 = r3 - r2
            r0.size = r3
            return
    }

    private final void validateModification() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r0 = r0.getStructure$runtime_release()
            int r1 = r2.structure
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List
    public void add(int r3, T r4) {
            r2 = this;
            r2.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r1 = r2.offset
            int r1 = r1 + r3
            r0.add(r1, r4)
            int r3 = r2.size()
            int r3 = r3 + 1
            r2.size = r3
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r3 = r2.parentList
            int r3 = r3.getStructure$runtime_release()
            r2.structure = r3
            return
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T r4) {
            r3 = this;
            r3.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r3.parentList
            int r1 = r3.offset
            int r2 = r3.size()
            int r1 = r1 + r2
            r0.add(r1, r4)
            int r4 = r3.size()
            r0 = 1
            int r4 = r4 + r0
            r3.size = r4
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r4 = r3.parentList
            int r4 = r4.getStructure$runtime_release()
            r3.structure = r4
            return r0
    }

    @Override // java.util.List
    public boolean addAll(int r3, java.util.Collection<? extends T> r4) {
            r2 = this;
            r2.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r1 = r2.offset
            int r3 = r3 + r1
            boolean r3 = r0.addAll(r3, r4)
            if (r3 == 0) goto L21
            int r0 = r2.size()
            int r4 = r4.size()
            int r0 = r0 + r4
            r2.size = r0
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r4 = r2.parentList
            int r4 = r4.getStructure$runtime_release()
            r2.structure = r4
        L21:
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends T> r2) {
            r1 = this;
            int r0 = r1.size()
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
            r3 = this;
            int r0 = r3.size()
            if (r0 <= 0) goto L20
            r3.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r3.parentList
            int r1 = r3.offset
            int r2 = r3.size()
            int r2 = r2 + r1
            r0.removeRange(r1, r2)
            r0 = 0
            r3.size = r0
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r3.parentList
            int r0 = r0.getStructure$runtime_release()
            r3.structure = r0
        L20:
            return
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L26
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L15
            r1 = 0
        L26:
            return r1
    }

    @Override // java.util.List
    public T get(int r3) {
            r2 = this;
            r2.validateModification()
            int r0 = r2.size()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$validateRange(r3, r0)
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r1 = r2.offset
            int r1 = r1 + r3
            java.lang.Object r3 = r0.get(r1)
            return r3
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateList<T> getParentList() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r1.parentList
            return r0
    }

    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    @Override // java.util.List
    public int indexOf(java.lang.Object r4) {
            r3 = this;
            r3.validateModification()
            int r0 = r3.offset
            int r1 = r3.size()
            int r1 = r1 + r0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            r1 = r0
            kotlin.collections.IntIterator r1 = (kotlin.collections.IntIterator) r1
            int r1 = r1.nextInt()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r2 = r3.parentList
            java.lang.Object r2 = r2.get(r1)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto L14
            int r4 = r3.offset
            int r1 = r1 - r4
            return r1
        L31:
            r4 = -1
            return r4
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            int r0 = r1.size()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<T> iterator() {
            r1 = this;
            java.util.ListIterator r0 = r1.listIterator()
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.List
    public int lastIndexOf(java.lang.Object r3) {
            r2 = this;
            r2.validateModification()
            int r0 = r2.offset
            int r1 = r2.size()
            int r0 = r0 + r1
            int r0 = r0 + (-1)
        Lc:
            int r1 = r2.offset
            if (r0 < r1) goto L23
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.parentList
            java.lang.Object r1 = r1.get(r0)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r1 == 0) goto L20
            int r3 = r2.offset
            int r0 = r0 - r3
            return r0
        L20:
            int r0 = r0 + (-1)
            goto Lc
        L23:
            r3 = -1
            return r3
    }

    @Override // java.util.List
    public java.util.ListIterator<T> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.List
    public java.util.ListIterator<T> listIterator(int r2) {
            r1 = this;
            r1.validateModification()
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
            r0.<init>()
            int r2 = r2 + (-1)
            r0.element = r2
            androidx.compose.runtime.snapshots.SubList$listIterator$1 r2 = new androidx.compose.runtime.snapshots.SubList$listIterator$1
            r2.<init>(r0, r1)
            java.util.ListIterator r2 = (java.util.ListIterator) r2
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int r1) {
            r0 = this;
            java.lang.Object r1 = r0.removeAt(r1)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.remove(r1)
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r4) {
            r3 = this;
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        L5:
            r1 = r0
        L6:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r4.next()
            boolean r2 = r3.remove(r2)
            if (r2 != 0) goto L18
            if (r1 == 0) goto L5
        L18:
            r1 = 1
            goto L6
        L1a:
            return r1
    }

    public T removeAt(int r3) {
            r2 = this;
            r2.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r1 = r2.offset
            int r1 = r1 + r3
            java.lang.Object r3 = r0.remove(r1)
            int r0 = r2.size()
            int r0 = r0 + (-1)
            r2.size = r0
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r0 = r0.getStructure$runtime_release()
            r2.structure = r0
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r4) {
            r3 = this;
            r3.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r3.parentList
            int r1 = r3.offset
            int r2 = r3.size()
            int r2 = r2 + r1
            int r4 = r0.retainAllInRange$runtime_release(r4, r1, r2)
            if (r4 <= 0) goto L21
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r3.parentList
            int r0 = r0.getStructure$runtime_release()
            r3.structure = r0
            int r0 = r3.size()
            int r0 = r0 - r4
            r3.size = r0
        L21:
            if (r4 <= 0) goto L25
            r4 = 1
            goto L26
        L25:
            r4 = 0
        L26:
            return r4
    }

    @Override // java.util.List
    public T set(int r3, T r4) {
            r2 = this;
            int r0 = r2.size()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$validateRange(r3, r0)
            r2.validateModification()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.parentList
            int r1 = r2.offset
            int r3 = r3 + r1
            java.lang.Object r3 = r0.set(r3, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r4 = r2.parentList
            int r4 = r4.getStructure$runtime_release()
            r2.structure = r4
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.List
    public java.util.List<T> subList(int r4, int r5) {
            r3 = this;
            if (r4 < 0) goto Lc
            if (r4 > r5) goto Lc
            int r0 = r3.size()
            if (r5 > r0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L14
            java.lang.String r0 = "fromIndex or toIndex are out of bounds"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L14:
            r3.validateModification()
            androidx.compose.runtime.snapshots.SubList r0 = new androidx.compose.runtime.snapshots.SubList
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r3.parentList
            int r2 = r3.offset
            int r4 = r4 + r2
            int r5 = r5 + r2
            r0.<init>(r1, r4, r5)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public java.lang.Object[] toArray() {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] r2) {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
            return r2
    }
}
