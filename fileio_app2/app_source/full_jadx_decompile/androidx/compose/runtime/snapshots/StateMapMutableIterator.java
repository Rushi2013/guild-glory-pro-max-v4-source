package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateMap.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\"\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B3\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u001c\u001a\u00020\u001dH\u0004J\u0006\u0010\u001e\u001a\u00020\u001fJ\"\u0010 \u001a\u0002H!\"\u0004\b\u0002\u0010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H!0#H\u0084\b¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u001dR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e¨\u0006&"}, d2 = {"Landroidx/compose/runtime/snapshots/StateMapMutableIterator;", "K", "V", "", "map", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "iterator", "", "", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;Ljava/util/Iterator;)V", "current", "getCurrent", "()Ljava/util/Map$Entry;", "setCurrent", "(Ljava/util/Map$Entry;)V", "getIterator", "()Ljava/util/Iterator;", "getMap", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "modification", "", "getModification", "()I", "setModification", "(I)V", "next", "getNext", "setNext", "advance", "", "hasNext", "", "modify", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "remove", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
abstract class StateMapMutableIterator<K, V> {
    private java.util.Map.Entry<? extends K, ? extends V> current;
    private final java.util.Iterator<java.util.Map.Entry<K, V>> iterator;
    private final androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> map;
    private int modification;
    private java.util.Map.Entry<? extends K, ? extends V> next;

    public StateMapMutableIterator(androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> r1, java.util.Iterator<? extends java.util.Map.Entry<? extends K, ? extends V>> r2) {
            r0 = this;
            r0.<init>()
            r0.map = r1
            r0.iterator = r2
            int r1 = r1.getModification$runtime_release()
            r0.modification = r1
            r0.advance()
            return
    }

    public static final /* synthetic */ int access$getModification(androidx.compose.runtime.snapshots.StateMapMutableIterator r0) {
            int r0 = r0.modification
            return r0
    }

    public static final /* synthetic */ void access$setModification(androidx.compose.runtime.snapshots.StateMapMutableIterator r0, int r1) {
            r0.modification = r1
            return
    }

    protected final void advance() {
            r1 = this;
            java.util.Map$Entry<? extends K, ? extends V> r0 = r1.next
            r1.current = r0
            java.util.Iterator<java.util.Map$Entry<K, V>> r0 = r1.iterator
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L15
            java.util.Iterator<java.util.Map$Entry<K, V>> r0 = r1.iterator
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            goto L16
        L15:
            r0 = 0
        L16:
            r1.next = r0
            return
    }

    protected final java.util.Map.Entry<K, V> getCurrent() {
            r1 = this;
            java.util.Map$Entry<? extends K, ? extends V> r0 = r1.current
            return r0
    }

    public final java.util.Iterator<java.util.Map.Entry<K, V>> getIterator() {
            r1 = this;
            java.util.Iterator<java.util.Map$Entry<K, V>> r0 = r1.iterator
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> getMap() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> r0 = r1.map
            return r0
    }

    protected final int getModification() {
            r1 = this;
            int r0 = r1.modification
            return r0
    }

    protected final java.util.Map.Entry<K, V> getNext() {
            r1 = this;
            java.util.Map$Entry<? extends K, ? extends V> r0 = r1.next
            return r0
    }

    public final boolean hasNext() {
            r1 = this;
            java.util.Map$Entry<? extends K, ? extends V> r0 = r1.next
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    protected final <T> T modify(kotlin.jvm.functions.Function0<? extends T> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r2.getMap()
            int r0 = r0.getModification$runtime_release()
            int r1 = access$getModification(r2)
            if (r0 != r1) goto L1e
            java.lang.Object r3 = r3.invoke()
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r2.getMap()
            int r0 = r0.getModification$runtime_release()
            access$setModification(r2, r0)
            return r3
        L1e:
            java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
            r3.<init>()
            throw r3
    }

    public final void remove() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r2.getMap()
            int r0 = r0.getModification$runtime_release()
            int r1 = access$getModification(r2)
            if (r0 != r1) goto L32
            java.util.Map$Entry<? extends K, ? extends V> r0 = r2.current
            if (r0 == 0) goto L2c
            androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> r1 = r2.map
            java.lang.Object r0 = r0.getKey()
            r1.remove(r0)
            r0 = 0
            r2.current = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r2.getMap()
            int r0 = r0.getModification$runtime_release()
            access$setModification(r2, r0)
            return
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L32:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    protected final void setCurrent(java.util.Map.Entry<? extends K, ? extends V> r1) {
            r0 = this;
            r0.current = r1
            return
    }

    protected final void setModification(int r1) {
            r0 = this;
            r0.modification = r1
            return
    }

    protected final void setNext(java.util.Map.Entry<? extends K, ? extends V> r1) {
            r0 = this;
            r0.next = r1
            return
    }
}
