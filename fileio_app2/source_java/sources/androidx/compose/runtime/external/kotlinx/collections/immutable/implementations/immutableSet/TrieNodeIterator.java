package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: PersistentHashSetIterator.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000b\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000b\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ%\u0010\u0014\u001a\u00020\u00122\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u0015R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeIterator;", "E", "", "()V", "buffer", "", "[Ljava/lang/Object;", "index", "", "currentElement", "()Ljava/lang/Object;", "currentNode", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "hasNextCell", "", "hasNextElement", "hasNextNode", "moveToNextCell", "", "nextElement", "reset", "([Ljava/lang/Object;I)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNodeIterator<E> {
    public static final int $stable = 8;
    private java.lang.Object[] buffer;
    private int index;

    static {
            return
    }

    public TrieNodeIterator() {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.getEMPTY$runtime_release()
            java.lang.Object[] r0 = r0.getBuffer()
            r1.buffer = r0
            return
    }

    public static /* synthetic */ void reset$default(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator r0, java.lang.Object[] r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.reset(r1, r2)
            return
    }

    public final E currentElement() {
            r2 = this;
            boolean r0 = r2.hasNextElement()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            java.lang.Object[] r0 = r2.buffer
            int r1 = r2.index
            r0 = r0[r1]
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<? extends E> currentNode() {
            r2 = this;
            boolean r0 = r2.hasNextNode()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            java.lang.Object[] r0 = r2.buffer
            int r1 = r2.index
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r0
            return r0
    }

    public final boolean hasNextCell() {
            r2 = this;
            int r0 = r2.index
            java.lang.Object[] r1 = r2.buffer
            int r1 = r1.length
            if (r0 >= r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final boolean hasNextElement() {
            r2 = this;
            boolean r0 = r2.hasNextCell()
            if (r0 == 0) goto L12
            java.lang.Object[] r0 = r2.buffer
            int r1 = r2.index
            r0 = r0[r1]
            boolean r0 = r0 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r0 != 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    public final boolean hasNextNode() {
            r2 = this;
            boolean r0 = r2.hasNextCell()
            if (r0 == 0) goto L12
            java.lang.Object[] r0 = r2.buffer
            int r1 = r2.index
            r0 = r0[r1]
            boolean r0 = r0 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    public final void moveToNextCell() {
            r1 = this;
            boolean r0 = r1.hasNextCell()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r1.index
            int r0 = r0 + 1
            r1.index = r0
            return
    }

    public final E nextElement() {
            r3 = this;
            boolean r0 = r3.hasNextElement()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            java.lang.Object[] r0 = r3.buffer
            int r1 = r3.index
            int r2 = r1 + 1
            r3.index = r2
            r0 = r0[r1]
            return r0
    }

    public final void reset(java.lang.Object[] r1, int r2) {
            r0 = this;
            r0.buffer = r1
            r0.index = r2
            return
    }
}
