package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: PersistentVectorIterator.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B;\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0010J\r\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0088\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorIterator;", "T", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "root", "", "", "tail", "index", "", "size", "trieHeight", "([Ljava/lang/Object;[Ljava/lang/Object;III)V", "[Ljava/lang/Object;", "trieIterator", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "next", "()Ljava/lang/Object;", "previous", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentVectorIterator<T> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator<T> {
    public static final int $stable = 8;
    private final T[] tail;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> trieIterator;

    static {
            return
    }

    public PersistentVectorIterator(java.lang.Object[] r1, T[] r2, int r3, int r4, int r5) {
            r0 = this;
            r0.<init>(r3, r4)
            r0.tail = r2
            int r2 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.rootSize(r4)
            int r3 = kotlin.ranges.RangesKt.coerceAtMost(r3, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator
            r4.<init>(r1, r3, r2, r5)
            r0.trieIterator = r4
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public T next() {
            r3 = this;
            r3.checkHasNext$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> r0 = r3.trieIterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L1b
            int r0 = r3.getIndex()
            int r0 = r0 + 1
            r3.setIndex(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> r0 = r3.trieIterator
            java.lang.Object r0 = r0.next()
            return r0
        L1b:
            T[] r0 = r3.tail
            int r1 = r3.getIndex()
            int r2 = r1 + 1
            r3.setIndex(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> r2 = r3.trieIterator
            int r2 = r2.getSize()
            int r1 = r1 - r2
            r0 = r0[r1]
            return r0
    }

    @Override // java.util.ListIterator
    public T previous() {
            r3 = this;
            r3.checkHasPrevious$runtime_release()
            int r0 = r3.getIndex()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> r1 = r3.trieIterator
            int r1 = r1.getSize()
            if (r0 <= r1) goto L28
            T[] r0 = r3.tail
            int r1 = r3.getIndex()
            int r1 = r1 + (-1)
            r3.setIndex(r1)
            int r1 = r3.getIndex()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> r2 = r3.trieIterator
            int r2 = r2.getSize()
            int r1 = r1 - r2
            r0 = r0[r1]
            return r0
        L28:
            int r0 = r3.getIndex()
            int r0 = r0 + (-1)
            r3.setIndex(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator<T> r0 = r3.trieIterator
            java.lang.Object r0 = r0.previous()
            return r0
    }
}
