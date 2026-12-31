package androidx.compose.runtime.external.kotlinx.collections.immutable.adapters;
/* compiled from: ReadOnlyCollectionAdapters.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00028\u0001H\u0096\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\u0018\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0018\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u000fH\u0016J\t\u0010\"\u001a\u00020\u0017H\u0096\u0001J\b\u0010#\u001a\u00020$H\u0016R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0012\u0010\u000e\u001a\u00020\u000fX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/adapters/ImmutableMapAdapter;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableMap;", "", "impl", "(Ljava/util/Map;)V", "entries", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableSet;", "", "getEntries", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableSet;", "keys", "getKeys", "size", "", "getSize", "()I", "values", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableCollection;", "getValues", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableCollection;", "containsKey", "", "key", "(Ljava/lang/Object;)Z", "containsValue", "value", "equals", "other", "", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "hashCode", "isEmpty", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImmutableMapAdapter<K, V> implements androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap<K, V>, java.util.Map<K, V>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<java.util.Map.Entry<K, V>> entries;
    private final java.util.Map<K, V> impl;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<K> keys;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection<V> values;

    static {
            return
    }

    public ImmutableMapAdapter(java.util.Map<K, ? extends V> r3) {
            r2 = this;
            r2.<init>()
            r2.impl = r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.adapters.ImmutableSetAdapter r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.adapters.ImmutableSetAdapter
            java.util.Set r1 = r3.keySet()
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            r2.keys = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.adapters.ImmutableCollectionAdapter r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.adapters.ImmutableCollectionAdapter
            java.util.Collection r1 = r3.values()
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection) r0
            r2.values = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.adapters.ImmutableSetAdapter r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.adapters.ImmutableSetAdapter
            java.util.Set r3 = r3.entrySet()
            r0.<init>(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            r2.entries = r0
            return
    }

    @Override // java.util.Map
    public void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public V compute(K r1, java.util.function.BiFunction<? super K, ? super V, ? extends V> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public V computeIfAbsent(K r1, java.util.function.Function<? super K, ? extends V> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public V computeIfPresent(K r1, java.util.function.BiFunction<? super K, ? super V, ? extends V> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    @Override // java.util.Map
    public boolean containsValue(java.lang.Object r2) {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            boolean r2 = r0.containsValue(r2)
            return r2
    }

    @Override // java.util.Map
    public final /* bridge */ androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = r1.getEntries()
            return r0
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ java.util.Set entrySet() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = r1.entrySet()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    @Override // java.util.Map
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            boolean r2 = r0.equals(r2)
            return r2
    }

    @Override // java.util.Map
    public V get(java.lang.Object r2) {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<java.util.Map.Entry<K, V>> getEntries() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<java.util.Map$Entry<K, V>> r0 = r1.entries
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<K> getKeys() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<K> r0 = r1.keys
            return r0
    }

    public int getSize() {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection<V> getValues() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection<V> r0 = r1.values
            return r0
    }

    @Override // java.util.Map
    public int hashCode() {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Map
    public boolean isEmpty() {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<K> keySet() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = r1.getKeys()
            return r0
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ java.util.Set keySet() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = r1.keySet()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    @Override // java.util.Map
    public V merge(K r1, V r2, java.util.function.BiFunction<? super V, ? super V, ? extends V> r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public V put(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public void putAll(java.util.Map<? extends K, ? extends V> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Map
    public V putIfAbsent(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public V remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Map
    public boolean remove(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public V replace(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public boolean replace(K r1, V r2, V r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            java.util.Map<K, V> r0 = r1.impl
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection<V> values() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection r0 = r1.getValues()
            return r0
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ java.util.Collection values() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection r0 = r1.values()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }
}
