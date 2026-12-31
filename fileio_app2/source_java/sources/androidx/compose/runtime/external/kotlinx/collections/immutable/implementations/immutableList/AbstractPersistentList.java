package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: AbstractPersistentList.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010(\n\u0000\n\u0002\u0010*\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0016¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Lkotlin/collections/AbstractList;", "()V", "addAll", "index", "", "c", "", "elements", "clear", "contains", "", "element", "(Ljava/lang/Object;)Z", "containsAll", "iterator", "", "listIterator", "", "remove", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "removeAll", "retainAll", "subList", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;", "fromIndex", "toIndex", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AbstractPersistentList<E> extends kotlin.collections.AbstractList<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> {
    public static final int $stable = 0;

    static {
            return
    }

    public AbstractPersistentList() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection addAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.addAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> addAll(int r3, java.util.Collection<? extends E> r4) {
            r2 = this;
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r0.builder()
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            r1.addAll(r3, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r3 = r0.build()
            return r3
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> addAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r0.builder()
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            r1.addAll(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r3 = r0.build()
            return r3
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection clear() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.clear()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r0
            return r0
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> clear() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.persistentVectorOf()
            return r0
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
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

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator<E> iterator() {
            r1 = this;
            java.util.ListIterator r0 = r1.listIterator()
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.util.ListIterator<E> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection remove(java.lang.Object r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.remove(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> remove(E r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto Lc
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r1.removeAt(r2)
            return r2
        Lc:
            r2 = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r2
            return r2
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection removeAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.removeAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> removeAll(java.util.Collection<? extends E> r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList$removeAll$1 r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList$removeAll$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r1.removeAll(r0)
            return r2
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection retainAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.retainAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> retainAll(java.util.Collection<? extends E> r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList$retainAll$1 r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList$retainAll$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r1.removeAll(r0)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> subList(int r1, int r2) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r1 = super.subList(r1, r2)
            return r1
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList
    public /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r1 = r0.subList(r1, r2)
            java.util.List r1 = (java.util.List) r1
            return r1
    }
}
