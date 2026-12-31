package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: PersistentHashMapBuilderContentIterators.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeMutableEntriesIterator;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "", "parentIterator", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilderEntriesIterator;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilderEntriesIterator;)V", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNodeMutableEntriesIterator<K, V> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, java.util.Map.Entry<K, V>> {
    public static final int $stable = 8;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilderEntriesIterator<K, V> parentIterator;

    static {
            return
    }

    public TrieNodeMutableEntriesIterator(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilderEntriesIterator<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.parentIterator = r1
            return
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ java.lang.Object next() {
            r1 = this;
            java.util.Map$Entry r0 = r1.next()
            return r0
    }

    @Override // java.util.Iterator
    public java.util.Map.Entry<K, V> next() {
            r5 = this;
            boolean r0 = r5.hasNextKey()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r5.getIndex()
            int r0 = r0 + 2
            r5.setIndex(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.MutableMapEntry r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.MutableMapEntry
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilderEntriesIterator<K, V> r1 = r5.parentIterator
            java.lang.Object[] r2 = r5.getBuffer()
            int r3 = r5.getIndex()
            int r3 = r3 + (-2)
            r2 = r2[r3]
            java.lang.Object[] r3 = r5.getBuffer()
            int r4 = r5.getIndex()
            int r4 = r4 + (-1)
            r3 = r3[r4]
            r0.<init>(r1, r2, r3)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }
}
