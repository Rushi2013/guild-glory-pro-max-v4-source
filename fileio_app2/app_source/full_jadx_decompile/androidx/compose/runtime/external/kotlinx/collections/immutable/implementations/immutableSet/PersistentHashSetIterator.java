package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: PersistentHashSetIterator.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0015\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\t\u0010\u0006\u001a\u00020\u0007H\u0096\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u000e\u0010\u001b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0016R\u0018\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\tR \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetIterator;", "E", "", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)V", "hasNext", "", "getHasNext$annotations", "()V", "path", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeIterator;", "getPath", "()Ljava/util/List;", "pathLastIndex", "", "getPathLastIndex", "()I", "setPathLastIndex", "(I)V", "currentElement", "()Ljava/lang/Object;", "ensureNextElementIsReady", "", "moveToNextNodeWithData", "pathIndex", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class PersistentHashSetIterator<E> implements java.util.Iterator<E>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private boolean hasNext;
    private final java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> path;
    private int pathLastIndex;

    static {
            return
    }

    public PersistentHashSetIterator(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r5) {
            r4 = this;
            r4.<init>()
            r0 = 1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator[] r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator[r0]
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator
            r2.<init>()
            r3 = 0
            r1[r3] = r2
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            r4.path = r1
            r4.hasNext = r0
            java.lang.Object r0 = r1.get(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            java.lang.Object[] r5 = r5.getBuffer()
            r1 = 2
            r2 = 0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator.reset$default(r0, r5, r3, r1, r2)
            r4.pathLastIndex = r3
            r4.ensureNextElementIsReady()
            return
    }

    private final void ensureNextElementIsReady() {
            r5 = this;
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r5.path
            int r1 = r5.pathLastIndex
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            boolean r0 = r0.hasNextElement()
            if (r0 == 0) goto L11
            return
        L11:
            int r0 = r5.pathLastIndex
        L13:
            r1 = 0
            r2 = -1
            if (r2 >= r0) goto L66
            int r3 = r5.moveToNextNodeWithData(r0)
            if (r3 != r2) goto L3a
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r4 = r5.path
            java.lang.Object r4 = r4.get(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r4
            boolean r4 = r4.hasNextCell()
            if (r4 == 0) goto L3a
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r3 = r5.path
            java.lang.Object r3 = r3.get(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r3
            r3.moveToNextCell()
            int r3 = r5.moveToNextNodeWithData(r0)
        L3a:
            if (r3 == r2) goto L3f
            r5.pathLastIndex = r3
            return
        L3f:
            if (r0 <= 0) goto L4e
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r2 = r5.path
            int r3 = r0 + (-1)
            java.lang.Object r2 = r2.get(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r2
            r2.moveToNextCell()
        L4e:
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r2 = r5.path
            java.lang.Object r2 = r2.get(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r3 = r3.getEMPTY$runtime_release()
            java.lang.Object[] r3 = r3.getBuffer()
            r2.reset(r3, r1)
            int r0 = r0 + (-1)
            goto L13
        L66:
            r5.hasNext = r1
            return
    }

    private static /* synthetic */ void getHasNext$annotations() {
            return
    }

    private final int moveToNextNodeWithData(int r6) {
            r5 = this;
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r5.path
            java.lang.Object r0 = r0.get(r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            boolean r0 = r0.hasNextElement()
            if (r0 == 0) goto Lf
            return r6
        Lf:
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r5.path
            java.lang.Object r0 = r0.get(r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            boolean r0 = r0.hasNextNode()
            if (r0 == 0) goto L54
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r5.path
            java.lang.Object r0 = r0.get(r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.currentNode()
            int r6 = r6 + 1
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r1 = r5.path
            int r1 = r1.size()
            if (r6 != r1) goto L3d
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r1 = r5.path
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator
            r2.<init>()
            r1.add(r2)
        L3d:
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r1 = r5.path
            java.lang.Object r1 = r1.get(r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r1
            java.lang.Object[] r0 = r0.getBuffer()
            r2 = 2
            r3 = 0
            r4 = 0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator.reset$default(r1, r0, r4, r2, r3)
            int r6 = r5.moveToNextNodeWithData(r6)
            return r6
        L54:
            r6 = -1
            return r6
    }

    protected final E currentElement() {
            r2 = this;
            boolean r0 = r2.hasNext()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r2.path
            int r1 = r2.pathLastIndex
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            java.lang.Object r0 = r0.currentElement()
            return r0
    }

    protected final java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> getPath() {
            r1 = this;
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r1.path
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
    public E next() {
            r2 = this;
            boolean r0 = r2.hasNext
            if (r0 == 0) goto L16
            java.util.List<androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator<E>> r0 = r2.path
            int r1 = r2.pathLastIndex
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r0
            java.lang.Object r0 = r0.nextElement()
            r2.ensureNextElementIsReady()
            return r0
        L16:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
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
