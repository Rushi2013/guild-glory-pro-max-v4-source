package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: PersistentHashSetMutableIterator.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0014\u0010\u0010\u001a\u00020\f2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J\u000e\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u000eH\u0016J1\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\b2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetMutableIterator;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetIterator;", "", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)V", "expectedModCount", "", "lastIteratedElement", "Ljava/lang/Object;", "nextWasInvoked", "", "checkForComodification", "", "checkNextWasInvoked", "isCollision", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "next", "()Ljava/lang/Object;", "remove", "resetPath", "hashCode", "element", "pathIndex", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Ljava/lang/Object;I)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentHashSetMutableIterator<E> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator<E> implements java.util.Iterator<E>, kotlin.jvm.internal.markers.KMutableIterator {
    public static final int $stable = 8;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> builder;
    private int expectedModCount;
    private E lastIteratedElement;
    private boolean nextWasInvoked;

    static {
            return
    }

    public PersistentHashSetMutableIterator(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r2.getNode$runtime_release()
            r1.<init>(r0)
            r1.builder = r2
            int r2 = r2.getModCount$runtime_release()
            r1.expectedModCount = r2
            return
    }

    private final void checkForComodification() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> r0 = r2.builder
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

    private final boolean isCollision(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<?> r1) {
            r0 = this;
            int r1 = r1.getBitmap()
            if (r1 != 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    private final void resetPath(int r5, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<?> r6, E r7, int r8) {
            r4 = this;
            boolean r0 = r4.isCollision(r6)
            r1 = 1
            if (r0 == 0) goto L2c
            java.lang.Object[] r5 = r6.getBuffer()
            int r5 = kotlin.collections.ArraysKt.indexOf(r5, r7)
            r7 = -1
            if (r5 == r7) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r1)
            java.util.List r7 = r4.getPath()
            java.lang.Object r7 = r7.get(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r7 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r7
            java.lang.Object[] r6 = r6.getBuffer()
            r7.reset(r6, r5)
            r4.setPathLastIndex(r8)
            return
        L2c:
            int r0 = r8 * 5
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r5, r0)
            int r0 = r1 << r0
            int r0 = r6.indexOfCellAt$runtime_release(r0)
            java.util.List r2 = r4.getPath()
            java.lang.Object r2 = r2.get(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator) r2
            java.lang.Object[] r3 = r6.getBuffer()
            r2.reset(r3, r0)
            java.lang.Object[] r6 = r6.getBuffer()
            r6 = r6[r0]
            boolean r0 = r6 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r0 == 0) goto L5a
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r6 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r6
            int r8 = r8 + r1
            r4.resetPath(r5, r6, r7, r8)
            goto L5d
        L5a:
            r4.setPathLastIndex(r8)
        L5d:
            return
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator, java.util.Iterator
    public E next() {
            r2 = this;
            r2.checkForComodification()
            java.lang.Object r0 = super.next()
            r2.lastIteratedElement = r0
            r1 = 1
            r2.nextWasInvoked = r1
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator, java.util.Iterator
    public void remove() {
            r4 = this;
            r4.checkNextWasInvoked()
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r4.currentElement()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> r2 = r4.builder
            java.util.Collection r2 = (java.util.Collection) r2
            E r3 = r4.lastIteratedElement
            java.util.Collection r2 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r2)
            r2.remove(r3)
            if (r0 == 0) goto L22
            int r2 = r0.hashCode()
            goto L23
        L22:
            r2 = r1
        L23:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> r3 = r4.builder
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r3 = r3.getNode$runtime_release()
            r4.resetPath(r2, r3, r0, r1)
            goto L3a
        L2d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> r0 = r4.builder
            java.util.Collection r0 = (java.util.Collection) r0
            E r2 = r4.lastIteratedElement
            java.util.Collection r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r0)
            r0.remove(r2)
        L3a:
            r0 = 0
            r4.lastIteratedElement = r0
            r4.nextWasInvoked = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<E> r0 = r4.builder
            int r0 = r0.getModCount$runtime_release()
            r4.expectedModCount = r0
            return
    }
}
