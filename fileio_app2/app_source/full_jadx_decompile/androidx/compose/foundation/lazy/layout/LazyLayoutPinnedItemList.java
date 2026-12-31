package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPinnableItem.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0015\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0003J\u0017\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0096\u0001J\u0011\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\bH\u0096\u0003J\u0011\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0001J\t\u0010\u0014\u001a\u00020\fH\u0096\u0001J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0003J\u0011\u0010\u0017\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0001J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0096\u0001J\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u0012\u001a\u00020\bH\u0096\u0001J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0002\b\u001fJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0096\u0001R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006$"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList$PinnedItem;", "()V", "items", "", "(Ljava/util/List;)V", "size", "", "getSize", "()I", "contains", "", "element", "containsAll", "elements", "", "get", "index", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "pin", "", "item", "pin$foundation_release", "release", "release$foundation_release", "subList", "fromIndex", "toIndex", "PinnedItem", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutPinnedItemList implements java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> items;

    /* compiled from: LazyLayoutPinnableItem.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList$PinnedItem;", "", "index", "", "getIndex", "()I", "key", "getKey", "()Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface PinnedItem {
        int getIndex();

        java.lang.Object getKey();
    }

    static {
            return
    }

    public LazyLayoutPinnedItemList() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = new androidx.compose.runtime.snapshots.SnapshotStateList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.<init>(r0)
            return
    }

    private LazyLayoutPinnedItemList(java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> r1) {
            r0 = this;
            r0.<init>()
            r0.items = r1
            return
    }

    /* renamed from: add  reason: avoid collision after fix types in other method */
    public void add2(int r1, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    public boolean add(androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public boolean addAll(int r1, java.util.Collection<? extends androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public boolean contains(androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r2
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem get(int r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r2
            return r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem get(int r1) {
            r0 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r1 = r0.get(r1)
            return r1
    }

    public int getSize() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            int r0 = r0.size()
            return r0
    }

    public int indexOf(androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            int r2 = r0.indexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r2
            int r2 = r1.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> iterator() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public int lastIndexOf(androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            int r2 = r0.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r2
            int r2 = r1.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> listIterator() {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            java.util.ListIterator r0 = r0.listIterator()
            return r0
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> listIterator(int r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            java.util.ListIterator r2 = r0.listIterator(r2)
            return r2
    }

    public final void pin$foundation_release(androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            r0.add(r2)
            return
    }

    public final void release$foundation_release(androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            r0.remove(r2)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public void replaceAll(java.util.function.UnaryOperator<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    /* renamed from: set  reason: avoid collision after fix types in other method */
    public androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem set2(int r1, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem set(int r1, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.List
    public void sort(java.util.Comparator<? super androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem> subList(int r2, int r3) {
            r1 = this;
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem> r0 = r1.items
            java.util.List r2 = r0.subList(r2, r3)
            return r2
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
