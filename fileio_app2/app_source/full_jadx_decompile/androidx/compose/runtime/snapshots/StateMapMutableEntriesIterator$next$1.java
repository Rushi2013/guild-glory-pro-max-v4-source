package androidx.compose.runtime.snapshots;
/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: SnapshotStateMap.kt */
@kotlin.Metadata(d1 = {"\u0000\r\n\u0000\n\u0002\u0010'\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0015\u0010\b\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0002\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0003\u0010\u0004R\u001c\u0010\u0006\u001a\u00028\u0001X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0005\u001a\u0004\b\u0007\u0010\u0004\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"androidx/compose/runtime/snapshots/StateMapMutableEntriesIterator$next$1", "", "key", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "value", "getValue", "setValue", "(Ljava/lang/Object;)V", "newValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StateMapMutableEntriesIterator$next$1<K, V> implements java.util.Map.Entry<K, V>, kotlin.jvm.internal.markers.KMutableMap.Entry {
    private final K key;
    final /* synthetic */ androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator<K, V> this$0;
    private V value;

    StateMapMutableEntriesIterator$next$1(androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator<K, V> r2) {
            r1 = this;
            r1.this$0 = r2
            r1.<init>()
            java.util.Map$Entry r0 = r2.getCurrent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getKey()
            r1.key = r0
            java.util.Map$Entry r2 = r2.getCurrent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r2 = r2.getValue()
            r1.value = r2
            return
    }

    @Override // java.util.Map.Entry
    public K getKey() {
            r1 = this;
            K r0 = r1.key
            return r0
    }

    @Override // java.util.Map.Entry
    public V getValue() {
            r1 = this;
            V r0 = r1.value
            return r0
    }

    @Override // java.util.Map.Entry
    public V setValue(V r4) {
            r3 = this;
            androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator<K, V> r0 = r3.this$0
            r1 = r0
            androidx.compose.runtime.snapshots.StateMapMutableIterator r1 = (androidx.compose.runtime.snapshots.StateMapMutableIterator) r1
            androidx.compose.runtime.snapshots.SnapshotStateMap r2 = r1.getMap()
            int r2 = r2.getModification$runtime_release()
            int r1 = androidx.compose.runtime.snapshots.StateMapMutableIterator.access$getModification(r1)
            if (r2 != r1) goto L28
            java.lang.Object r1 = r3.getValue()
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r0.getMap()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r2 = r3.getKey()
            r0.put(r2, r4)
            r3.setValue(r4)
            return r1
        L28:
            java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
            r4.<init>()
            throw r4
    }

    @Override // java.util.Map.Entry
    public void setValue(V r1) {
            r0 = this;
            r0.value = r1
            return
    }
}
