package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: PersistentHashMapContentIterators.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u0004B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0002\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\r\u0010\u001a\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0019H\u0002J\t\u0010\u000b\u001a\u00020\fH\u0096\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J\u000e\u0010\u001f\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\u001bR\u0018\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u000eR.\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\bX\u0084\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u0013X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006 "}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "K", "V", "T", "", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "path", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;)V", "hasNext", "", "getHasNext$annotations", "()V", "getPath", "()[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "pathLastIndex", "", "getPathLastIndex", "()I", "setPathLastIndex", "(I)V", "checkHasNext", "", "currentKey", "()Ljava/lang/Object;", "ensureNextEntryIsReady", "moveToNextNodeWithData", "pathIndex", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class PersistentHashMapBaseIterator<K, V, T> implements java.util.Iterator<T>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private boolean hasNext;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] path;
    private int pathLastIndex;

    static {
            return
    }

    public PersistentHashMapBaseIterator(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K, V> r3, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r4) {
            r2 = this;
            r2.<init>()
            r2.path = r4
            r0 = 1
            r2.hasNext = r0
            r0 = 0
            r4 = r4[r0]
            java.lang.Object[] r1 = r3.getBuffer$runtime_release()
            int r3 = r3.entryCount$runtime_release()
            int r3 = r3 * 2
            r4.reset(r1, r3)
            r2.pathLastIndex = r0
            r2.ensureNextEntryIsReady()
            return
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

    private final void ensureNextEntryIsReady() {
            r5 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r5.path
            int r1 = r5.pathLastIndex
            r0 = r0[r1]
            boolean r0 = r0.hasNextKey()
            if (r0 == 0) goto Ld
            return
        Ld:
            int r0 = r5.pathLastIndex
        Lf:
            r1 = 0
            r2 = -1
            if (r2 >= r0) goto L52
            int r3 = r5.moveToNextNodeWithData(r0)
            if (r3 != r2) goto L2e
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r4 = r5.path
            r4 = r4[r0]
            boolean r4 = r4.hasNextNode()
            if (r4 == 0) goto L2e
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r3 = r5.path
            r3 = r3[r0]
            r3.moveToNextNode()
            int r3 = r5.moveToNextNodeWithData(r0)
        L2e:
            if (r3 == r2) goto L33
            r5.pathLastIndex = r3
            return
        L33:
            if (r0 <= 0) goto L3e
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r2 = r5.path
            int r3 = r0 + (-1)
            r2 = r2[r3]
            r2.moveToNextNode()
        L3e:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r2 = r5.path
            r2 = r2[r0]
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$Companion r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3 = r3.getEMPTY$runtime_release()
            java.lang.Object[] r3 = r3.getBuffer$runtime_release()
            r2.reset(r3, r1)
            int r0 = r0 + (-1)
            goto Lf
        L52:
            r5.hasNext = r1
            return
    }

    private static /* synthetic */ void getHasNext$annotations() {
            return
    }

    private final int moveToNextNodeWithData(int r4) {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r3.path
            r0 = r0[r4]
            boolean r0 = r0.hasNextKey()
            if (r0 == 0) goto Lb
            return r4
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r3.path
            r0 = r0[r4]
            boolean r0 = r0.hasNextNode()
            if (r0 == 0) goto L4d
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r3.path
            r0 = r0[r4]
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r0.currentNode()
            r1 = 6
            if (r4 != r1) goto L33
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r1 = r3.path
            int r2 = r4 + 1
            r1 = r1[r2]
            java.lang.Object[] r2 = r0.getBuffer$runtime_release()
            java.lang.Object[] r0 = r0.getBuffer$runtime_release()
            int r0 = r0.length
            r1.reset(r2, r0)
            goto L46
        L33:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r1 = r3.path
            int r2 = r4 + 1
            r1 = r1[r2]
            java.lang.Object[] r2 = r0.getBuffer$runtime_release()
            int r0 = r0.entryCount$runtime_release()
            int r0 = r0 * 2
            r1.reset(r2, r0)
        L46:
            int r4 = r4 + 1
            int r4 = r3.moveToNextNodeWithData(r4)
            return r4
        L4d:
            r4 = -1
            return r4
    }

    protected final K currentKey() {
            r2 = this;
            r2.checkHasNext()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r2.path
            int r1 = r2.pathLastIndex
            r0 = r0[r1]
            java.lang.Object r0 = r0.currentKey()
            return r0
    }

    protected final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] getPath() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r1.path
            return r0
    }

    protected final int getPathLastIndex() {
            r1 = this;
            int r0 = r1.pathLastIndex
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            boolean r0 = r1.hasNext
            return r0
    }

    @Override // java.util.Iterator
    public T next() {
            r2 = this;
            r2.checkHasNext()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator<K, V, T>[] r0 = r2.path
            int r1 = r2.pathLastIndex
            r0 = r0[r1]
            java.lang.Object r0 = r0.next()
            r2.ensureNextEntryIsReady()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    protected final void setPathLastIndex(int r1) {
            r0 = this;
            r0.pathLastIndex = r1
            return
    }
}
