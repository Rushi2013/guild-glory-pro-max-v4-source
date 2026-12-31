package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;
/* compiled from: PersistentOrderedMapBuilderContentIterators.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B#\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\t\u0010\u001e\u001a\u00020\u0019H\u0096\u0002J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002J\b\u0010 \u001a\u00020\u001bH\u0016R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilderLinksIterator;", "K", "V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/LinkedValue;", "nextKey", "", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;)V", "getBuilder$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;", "expectedModCount", "", "index", "getIndex$runtime_release", "()I", "setIndex$runtime_release", "(I)V", "lastIteratedKey", "getLastIteratedKey$runtime_release", "()Ljava/lang/Object;", "setLastIteratedKey$runtime_release", "(Ljava/lang/Object;)V", "nextWasInvoked", "", "checkForComodification", "", "checkHasNext", "checkNextWasInvoked", "hasNext", "next", "remove", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class PersistentOrderedMapBuilderLinksIterator<K, V> implements java.util.Iterator<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.LinkedValue<V>>, kotlin.jvm.internal.markers.KMutableIterator {
    public static final int $stable = 8;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> builder;
    private int expectedModCount;
    private int index;
    private java.lang.Object lastIteratedKey;
    private java.lang.Object nextKey;
    private boolean nextWasInvoked;

    static {
            return
    }

    public PersistentOrderedMapBuilderLinksIterator(java.lang.Object r1, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r2) {
            r0 = this;
            r0.<init>()
            r0.nextKey = r1
            r0.builder = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            r0.lastIteratedKey = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r1 = r2.getHashMapBuilder$runtime_release()
            int r1 = r1.getModCount$runtime_release()
            r0.expectedModCount = r1
            return
    }

    private final void checkForComodification() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r0 = r2.builder
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r0 = r0.getHashMapBuilder$runtime_release()
            int r0 = r0.getModCount$runtime_release()
            int r1 = r2.expectedModCount
            if (r0 != r1) goto Lf
            return
        Lf:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    private final void checkHasNext() {
            r1 = this;
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7
            return
        L7:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    private final void checkNextWasInvoked() {
            r1 = this;
            boolean r0 = r1.nextWasInvoked
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> getBuilder$runtime_release() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r0 = r1.builder
            return r0
    }

    public final int getIndex$runtime_release() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public final java.lang.Object getLastIteratedKey$runtime_release() {
            r1 = this;
            java.lang.Object r0 = r1.lastIteratedKey
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.index
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r1 = r2.builder
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    @Override // java.util.Iterator
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.LinkedValue<V> next() {
            r3 = this;
            r3.checkForComodification()
            r3.checkHasNext()
            java.lang.Object r0 = r3.nextKey
            r3.lastIteratedKey = r0
            r0 = 1
            r3.nextWasInvoked = r0
            int r1 = r3.index
            int r1 = r1 + r0
            r3.index = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r0 = r3.builder
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r0 = r0.getHashMapBuilder$runtime_release()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r3.nextKey
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L2b
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.LinkedValue r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.LinkedValue) r0
            java.lang.Object r1 = r0.getNext()
            r3.nextKey = r1
            return r0
        L2b:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Hash code of a key ("
            r1.<init>(r2)
            java.lang.Object r2 = r3.nextKey
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ") has changed after it was added to the persistent map."
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ java.lang.Object next() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.LinkedValue r0 = r1.next()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            r2.checkNextWasInvoked()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r0 = r2.builder
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r2.lastIteratedKey
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r0.remove(r1)
            r0 = 0
            r2.lastIteratedKey = r0
            r0 = 0
            r2.nextWasInvoked = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder<K, V> r0 = r2.builder
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r0 = r0.getHashMapBuilder$runtime_release()
            int r0 = r0.getModCount$runtime_release()
            r2.expectedModCount = r0
            int r0 = r2.index
            int r0 = r0 + (-1)
            r2.index = r0
            return
    }

    public final void setIndex$runtime_release(int r1) {
            r0 = this;
            r0.index = r1
            return
    }

    public final void setLastIteratedKey$runtime_release(java.lang.Object r1) {
            r0 = this;
            r0.lastIteratedKey = r1
            return
    }
}
