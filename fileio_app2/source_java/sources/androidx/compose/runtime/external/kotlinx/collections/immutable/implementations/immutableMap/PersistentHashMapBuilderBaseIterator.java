package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: PersistentHashMapBuilderContentIterators.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005B9\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u001e\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u000e\u0010\u0015\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J5\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\r2\u000e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0001¢\u0006\u0002\u0010!R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilderBaseIterator;", "K", "V", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "path", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;)V", "expectedModCount", "", "lastIteratedKey", "Ljava/lang/Object;", "nextWasInvoked", "", "checkForComodification", "", "checkNextWasInvoked", "next", "()Ljava/lang/Object;", "remove", "resetPath", "keyHash", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "key", "pathIndex", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Ljava/lang/Object;I)V", "setValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class PersistentHashMapBuilderBaseIterator<K, V, T> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator<K, V, T> implements java.util.Iterator<T>, kotlin.jvm.internal.markers.KMutableIterator {
    public static final int $stable = 8;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> builder;
    private int expectedModCount;
    private K lastIteratedKey;
    private boolean nextWasInvoked;

    static {
            return
    }

    public PersistentHashMapBuilderBaseIterator(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r3) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r2.getNode$runtime_release()
            r1.<init>(r0, r3)
            r1.builder = r2
            int r2 = r2.getModCount$runtime_release()
            r1.expectedModCount = r2
            return
    }

    private final void checkForComodification() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r0 = r2.builder
            int r0 = r0.getModCount$runtime_release()
            int r1 = r2.expectedModCount
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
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

    private final void resetPath(int r6, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<?, ?> r7, K r8, int r9) {
            r5 = this;
            int r0 = r9 * 5
            r1 = 30
            if (r0 <= r1) goto L37
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator[] r6 = r5.getPath()
            r6 = r6[r9]
            java.lang.Object[] r0 = r7.getBuffer$runtime_release()
            java.lang.Object[] r7 = r7.getBuffer$runtime_release()
            int r7 = r7.length
            r1 = 0
            r6.reset(r0, r7, r1)
        L19:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator[] r6 = r5.getPath()
            r6 = r6[r9]
            java.lang.Object r6 = r6.currentKey()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 != 0) goto L33
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator[] r6 = r5.getPath()
            r6 = r6[r9]
            r6.moveToNextKey()
            goto L19
        L33:
            r5.setPathLastIndex(r9)
            return
        L37:
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeKt.indexSegment(r6, r0)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r7.hasEntryAt$runtime_release(r0)
            if (r2 == 0) goto L5f
            int r6 = r7.entryKeyIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator[] r8 = r5.getPath()
            r8 = r8[r9]
            java.lang.Object[] r0 = r7.getBuffer$runtime_release()
            int r7 = r7.entryCount$runtime_release()
            int r7 = r7 * 2
            r8.reset(r0, r7, r6)
            r5.setPathLastIndex(r9)
            return
        L5f:
            int r0 = r7.nodeIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r2 = r7.nodeAtIndex$runtime_release(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator[] r3 = r5.getPath()
            r3 = r3[r9]
            java.lang.Object[] r4 = r7.getBuffer$runtime_release()
            int r7 = r7.entryCount$runtime_release()
            int r7 = r7 * 2
            r3.reset(r4, r7, r0)
            int r9 = r9 + r1
            r5.resetPath(r6, r2, r8, r9)
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public T next() {
            r1 = this;
            r1.checkForComodification()
            java.lang.Object r0 = r1.currentKey()
            r1.lastIteratedKey = r0
            r0 = 1
            r1.nextWasInvoked = r0
            java.lang.Object r0 = super.next()
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public void remove() {
            r4 = this;
            r4.checkNextWasInvoked()
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r4.currentKey()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r2 = r4.builder
            java.util.Map r2 = (java.util.Map) r2
            K r3 = r4.lastIteratedKey
            java.util.Map r2 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r2)
            r2.remove(r3)
            if (r0 == 0) goto L22
            int r2 = r0.hashCode()
            goto L23
        L22:
            r2 = r1
        L23:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r3 = r4.builder
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = r3.getNode$runtime_release()
            r4.resetPath(r2, r3, r0, r1)
            goto L3a
        L2d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r0 = r4.builder
            java.util.Map r0 = (java.util.Map) r0
            K r2 = r4.lastIteratedKey
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r0.remove(r2)
        L3a:
            r0 = 0
            r4.lastIteratedKey = r0
            r4.nextWasInvoked = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r0 = r4.builder
            int r0 = r0.getModCount$runtime_release()
            r4.expectedModCount = r0
            return
    }

    public final void setValue(K r3, V r4) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r0 = r2.builder
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L9
            return
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r2.currentKey()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r1 = r2.builder
            java.util.Map r1 = (java.util.Map) r1
            r1.put(r3, r4)
            r3 = 0
            if (r0 == 0) goto L22
            int r4 = r0.hashCode()
            goto L23
        L22:
            r4 = r3
        L23:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r1 = r2.builder
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r1.getNode$runtime_release()
            r2.resetPath(r4, r1, r0, r3)
            goto L34
        L2d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r0 = r2.builder
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r3, r4)
        L34:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<K, V> r3 = r2.builder
            int r3 = r3.getModCount$runtime_release()
            r2.expectedModCount = r3
            return
    }
}
