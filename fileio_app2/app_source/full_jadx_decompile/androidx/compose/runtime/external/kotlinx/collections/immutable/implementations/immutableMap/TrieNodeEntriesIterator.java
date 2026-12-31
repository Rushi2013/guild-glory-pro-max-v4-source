package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: PersistentHashMapContentIterators.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012 \u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B\u0005¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeEntriesIterator;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "", "()V", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNodeEntriesIterator<K, V> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, java.util.Map.Entry<? extends K, ? extends V>> {
    public static final int $stable = 0;

    static {
            return
    }

    public TrieNodeEntriesIterator() {
            r0 = this;
            r0.<init>()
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
            r4 = this;
            boolean r0 = r4.hasNextKey()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r4.getIndex()
            int r0 = r0 + 2
            r4.setIndex(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.MapEntry r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.MapEntry
            java.lang.Object[] r1 = r4.getBuffer()
            int r2 = r4.getIndex()
            int r2 = r2 + (-2)
            r1 = r1[r2]
            java.lang.Object[] r2 = r4.getBuffer()
            int r3 = r4.getIndex()
            int r3 = r3 + (-1)
            r2 = r2[r3]
            r0.<init>(r1, r2)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }
}
