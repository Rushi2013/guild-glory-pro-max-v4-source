package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: PersistentHashMapContentIterators.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeValuesIterator;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "()V", "next", "()Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNodeValuesIterator<K, V> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, V> {
    public static final int $stable = 0;

    static {
            return
    }

    public TrieNodeValuesIterator() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.Iterator
    public V next() {
            r2 = this;
            boolean r0 = r2.hasNextKey()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r2.getIndex()
            int r0 = r0 + 2
            r2.setIndex(r0)
            java.lang.Object[] r0 = r2.getBuffer()
            int r1 = r2.getIndex()
            int r1 = r1 + (-1)
            r0 = r0[r1]
            return r0
    }
}
