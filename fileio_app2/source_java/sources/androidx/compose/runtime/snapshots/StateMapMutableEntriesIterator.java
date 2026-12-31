package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateMap.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00050\u0004B3\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0096\u0002¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator;", "K", "V", "Landroidx/compose/runtime/snapshots/StateMapMutableIterator;", "", "", "map", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "iterator", "", "", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;Ljava/util/Iterator;)V", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StateMapMutableEntriesIterator<K, V> extends androidx.compose.runtime.snapshots.StateMapMutableIterator<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>>, kotlin.jvm.internal.markers.KMutableIterator {
    public StateMapMutableEntriesIterator(androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> r1, java.util.Iterator<? extends java.util.Map.Entry<? extends K, ? extends V>> r2) {
            r0 = this;
            r0.<init>(r1, r2)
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
            r1 = this;
            r1.advance()
            java.util.Map$Entry r0 = r1.getCurrent()
            if (r0 == 0) goto L11
            androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator$next$1 r0 = new androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator$next$1
            r0.<init>(r1)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }
}
