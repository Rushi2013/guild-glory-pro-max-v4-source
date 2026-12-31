package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: PersistentVectorMutableIterator.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u000e\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0014J\r\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0019\u001a\u00020\u000eH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorMutableIterator;", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "index", "", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;I)V", "expectedModCount", "lastIteratedIndex", "trieIterator", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "add", "", "element", "(Ljava/lang/Object;)V", "checkForComodification", "checkHasIterated", "next", "()Ljava/lang/Object;", "previous", "remove", "reset", "set", "setupTrieIterator", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentVectorMutableIterator<T> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMutableListIterator {
    public static final int $stable = 8;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> builder;
    private int expectedModCount;
    private int lastIteratedIndex;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<? extends T> trieIterator;

    static {
            return
    }

    public PersistentVectorMutableIterator(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r2, int r3) {
            r1 = this;
            int r0 = r2.size()
            r1.<init>(r3, r0)
            r1.builder = r2
            int r2 = r2.getModCount$runtime_release()
            r1.expectedModCount = r2
            r2 = -1
            r1.lastIteratedIndex = r2
            r1.setupTrieIterator()
            return
    }

    private final void checkForComodification() {
            r2 = this;
            int r0 = r2.expectedModCount
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r1 = r2.builder
            int r1 = r1.getModCount$runtime_release()
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    private final void checkHasIterated() {
            r2 = this;
            int r0 = r2.lastIteratedIndex
            r1 = -1
            if (r0 == r1) goto L6
            return
        L6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    private final void reset() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r1.builder
            int r0 = r0.size()
            r1.setSize(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r1.builder
            int r0 = r0.getModCount$runtime_release()
            r1.expectedModCount = r0
            r0 = -1
            r1.lastIteratedIndex = r0
            r1.setupTrieIterator()
            return
    }

    private final void setupTrieIterator() {
            r5 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r5.builder
            java.lang.Object[] r0 = r0.getRoot$runtime_release()
            if (r0 != 0) goto Lc
            r0 = 0
            r5.trieIterator = r0
            return
        Lc:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r1 = r5.builder
            int r1 = r1.size()
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.rootSize(r1)
            int r2 = r5.getIndex()
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r3 = r5.builder
            int r3 = r3.getRootShift$runtime_release()
            int r3 = r3 / 5
            int r3 = r3 + 1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<? extends T> r4 = r5.trieIterator
            if (r4 != 0) goto L34
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator
            r4.<init>(r0, r2, r1, r3)
            r5.trieIterator = r4
            goto L3a
        L34:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r4.reset$runtime_release(r0, r2, r1, r3)
        L3a:
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public void add(T r3) {
            r2 = this;
            r2.checkForComodification()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r2.builder
            int r1 = r2.getIndex()
            r0.add(r1, r3)
            int r3 = r2.getIndex()
            int r3 = r3 + 1
            r2.setIndex(r3)
            r2.reset()
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public T next() {
            r4 = this;
            r4.checkForComodification()
            r4.checkHasNext$runtime_release()
            int r0 = r4.getIndex()
            r4.lastIteratedIndex = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<? extends T> r0 = r4.trieIterator
            if (r0 != 0) goto L22
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r4.builder
            java.lang.Object[] r0 = r0.getTail$runtime_release()
            int r1 = r4.getIndex()
            int r2 = r1 + 1
            r4.setIndex(r2)
            r0 = r0[r1]
            return r0
        L22:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            int r1 = r4.getIndex()
            int r1 = r1 + 1
            r4.setIndex(r1)
            java.lang.Object r0 = r0.next()
            return r0
        L36:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r1 = r4.builder
            java.lang.Object[] r1 = r1.getTail$runtime_release()
            int r2 = r4.getIndex()
            int r3 = r2 + 1
            r4.setIndex(r3)
            int r0 = r0.getSize()
            int r2 = r2 - r0
            r0 = r1[r2]
            return r0
    }

    @Override // java.util.ListIterator
    public T previous() {
            r3 = this;
            r3.checkForComodification()
            r3.checkHasPrevious$runtime_release()
            int r0 = r3.getIndex()
            int r0 = r0 + (-1)
            r3.lastIteratedIndex = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<? extends T> r0 = r3.trieIterator
            if (r0 != 0) goto L28
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r3.builder
            java.lang.Object[] r0 = r0.getTail$runtime_release()
            int r1 = r3.getIndex()
            int r1 = r1 + (-1)
            r3.setIndex(r1)
            int r1 = r3.getIndex()
            r0 = r0[r1]
            return r0
        L28:
            int r1 = r3.getIndex()
            int r2 = r0.getSize()
            if (r1 <= r2) goto L4d
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r1 = r3.builder
            java.lang.Object[] r1 = r1.getTail$runtime_release()
            int r2 = r3.getIndex()
            int r2 = r2 + (-1)
            r3.setIndex(r2)
            int r2 = r3.getIndex()
            int r0 = r0.getSize()
            int r2 = r2 - r0
            r0 = r1[r2]
            return r0
        L4d:
            int r1 = r3.getIndex()
            int r1 = r1 + (-1)
            r3.setIndex(r1)
            java.lang.Object r0 = r0.previous()
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public void remove() {
            r2 = this;
            r2.checkForComodification()
            r2.checkHasIterated()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r2.builder
            int r1 = r2.lastIteratedIndex
            r0.remove(r1)
            int r0 = r2.lastIteratedIndex
            int r1 = r2.getIndex()
            if (r0 >= r1) goto L1a
            int r0 = r2.lastIteratedIndex
            r2.setIndex(r0)
        L1a:
            r2.reset()
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public void set(T r3) {
            r2 = this;
            r2.checkForComodification()
            r2.checkHasIterated()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r0 = r2.builder
            int r1 = r2.lastIteratedIndex
            r0.set(r1, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<T> r3 = r2.builder
            int r3 = r3.getModCount$runtime_release()
            r2.expectedModCount = r3
            r2.setupTrieIterator()
            return
    }
}
