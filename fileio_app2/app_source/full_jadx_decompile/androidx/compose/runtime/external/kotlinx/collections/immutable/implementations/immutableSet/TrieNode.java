package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: TrieNode.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u0000 _*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001_B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006¢\u0006\u0002\u0010\u0007B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0002\u0010\u001cJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0004H\u0002J\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\"J\u0015\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010%J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\"J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010(\u001a\u00020\u0004H\u0002J#\u0010)\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0002\u0010*J\u001c\u0010+\u001a\u00020$2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u0004J\u0015\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020$2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002J\u0010\u00101\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\u0015\u00102\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0000¢\u0006\u0002\b3JE\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010:J=\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010?J3\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010AJ5\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00042\n\u0010C\u001a\u0006\u0012\u0002\b\u00030D¢\u0006\u0002\u0010EJ6\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010G\u001a\u00020H2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030DJ+\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00109\u001a\u00020\tH\u0002¢\u0006\u0002\u0010JJ'\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001a\u001a\u00028\u00002\n\u0010C\u001a\u0006\u0012\u0002\b\u00030DH\u0002¢\u0006\u0002\u0010LJ,\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010G\u001a\u00020H2\u0006\u00109\u001a\u00020\tH\u0002J'\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001a\u001a\u00028\u00002\n\u0010C\u001a\u0006\u0012\u0002\b\u00030DH\u0002¢\u0006\u0002\u0010LJ(\u0010O\u001a\u0004\u0018\u00010\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010G\u001a\u00020H2\u0006\u00109\u001a\u00020\tH\u0002J\u001e\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010(\u001a\u00020\u00042\u0006\u00109\u001a\u00020\tH\u0002J(\u0010Q\u001a\u0004\u0018\u00010\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010G\u001a\u00020H2\u0006\u00109\u001a\u00020\tH\u0002J;\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u00109\u001a\u00020\tH\u0002¢\u0006\u0002\u0010?J5\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00042\n\u0010C\u001a\u0006\u0012\u0002\b\u00030D¢\u0006\u0002\u0010EJ2\u0010T\u001a\u0004\u0018\u00010\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010G\u001a\u00020H2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030DJ&\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010V\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u00109\u001a\u00020\tH\u0002J2\u0010W\u001a\u0004\u0018\u00010\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010G\u001a\u00020H2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030DJ,\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Y\u001a\u00020\u00042\f\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00109\u001a\u00020\tH\u0002J\u0016\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010.\u001a\u00020\u0004H\u0002J)\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0002\u0010\u001cJ\u001e\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010V\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J$\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Y\u001a\u00020\u00042\f\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006`"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "E", "", "bitmap", "", "buffer", "", "(I[Ljava/lang/Object;)V", "ownedBy", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "(I[Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "getBitmap", "()I", "setBitmap", "(I)V", "getBuffer", "()[Ljava/lang/Object;", "setBuffer", "([Ljava/lang/Object;)V", "[Ljava/lang/Object;", "getOwnedBy", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "setOwnedBy", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "add", "elementHash", "element", "shift", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "addElementAt", "positionMask", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "calculateSize", "collisionAdd", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "collisionContainsElement", "", "(Ljava/lang/Object;)Z", "collisionRemove", "collisionRemoveElementAtIndex", "i", "contains", "(ILjava/lang/Object;I)Z", "containsAll", "otherNode", "elementAtIndex", "index", "(I)Ljava/lang/Object;", "elementsIdentityEquals", "hasNoCellAt", "indexOfCellAt", "indexOfCellAt$runtime_release", "makeNode", "elementHash1", "element1", "elementHash2", "element2", "owner", "(ILjava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "makeNodeAtIndex", "elementIndex", "newElementHash", "newElement", "(IILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "moveElementToNode", "(IILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "mutableAdd", "mutator", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "mutableAddAll", "intersectionSizeRef", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "mutableAddElementAt", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "mutableCollisionAdd", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "mutableCollisionAddAll", "mutableCollisionRemove", "mutableCollisionRemoveAll", "mutableCollisionRemoveElementAtIndex", "mutableCollisionRetainAll", "mutableMoveElementToNode", "mutableRemove", "mutableRemoveAll", "mutableRemoveCellAtIndex", "cellIndex", "mutableRetainAll", "mutableUpdateNodeAtIndex", "nodeIndex", "newNode", "nodeAtIndex", "remove", "removeCellAtIndex", "updateNodeAtIndex", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNode<E> {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion Companion = null;
    private static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode EMPTY = null;
    private int bitmap;
    private java.lang.Object[] buffer;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership ownedBy;

    /* compiled from: TrieNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode$Companion;", "", "()V", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "", "getEMPTY$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode getEMPTY$runtime_release() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.access$getEMPTY$cp()
                return r0
        }
    }

    static {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion = r0
            r0 = 8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.$stable = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY = r0
            return
    }

    public TrieNode(int r2, java.lang.Object[] r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public TrieNode(int r1, java.lang.Object[] r2, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r3) {
            r0 = this;
            r0.<init>()
            r0.bitmap = r1
            r0.buffer = r2
            r0.ownedBy = r3
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode access$getEMPTY$cp() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> addElementAt(int r3, E r4) {
            r2 = this;
            int r0 = r2.indexOfCellAt$runtime_release(r3)
            java.lang.Object[] r1 = r2.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$addElementAtIndex(r1, r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r1 = r2.bitmap
            r3 = r3 | r1
            r0.<init>(r3, r4)
            return r0
    }

    private final int calculateSize() {
            r6 = this;
            int r0 = r6.bitmap
            if (r0 != 0) goto L8
            java.lang.Object[] r0 = r6.buffer
            int r0 = r0.length
            return r0
        L8:
            java.lang.Object[] r0 = r6.buffer
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Ld:
            if (r2 >= r1) goto L21
            r4 = r0[r2]
            boolean r5 = r4 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r5 == 0) goto L1c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r4
            int r4 = r4.calculateSize()
            goto L1d
        L1c:
            r4 = 1
        L1d:
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto Ld
        L21:
            return r3
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> collisionAdd(E r3) {
            r2 = this;
            boolean r0 = r2.collisionContainsElement(r3)
            if (r0 == 0) goto L7
            return r2
        L7:
            java.lang.Object[] r0 = r2.buffer
            r1 = 0
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$addElementAtIndex(r0, r1, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r0.<init>(r1, r3)
            return r0
    }

    private final boolean collisionContainsElement(E r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            boolean r2 = kotlin.collections.ArraysKt.contains(r0, r2)
            return r2
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> collisionRemove(E r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            int r2 = kotlin.collections.ArraysKt.indexOf(r0, r2)
            r0 = -1
            if (r2 == r0) goto Le
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r2 = r1.collisionRemoveElementAtIndex(r2)
            return r2
        Le:
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> collisionRemoveElementAtIndex(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$removeCellAtIndex(r0, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r1 = 0
            r0.<init>(r1, r3)
            return r0
    }

    private final E elementAtIndex(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            r2 = r0[r2]
            return r2
    }

    private final boolean elementsIdentityEquals(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.bitmap
            int r2 = r7.bitmap
            r3 = 0
            if (r1 == r2) goto Lc
            return r3
        Lc:
            java.lang.Object[] r1 = r6.buffer
            int r1 = r1.length
            r2 = r3
        L10:
            if (r2 >= r1) goto L20
            java.lang.Object[] r4 = r6.buffer
            r4 = r4[r2]
            java.lang.Object[] r5 = r7.buffer
            r5 = r5[r2]
            if (r4 == r5) goto L1d
            return r3
        L1d:
            int r2 = r2 + 1
            goto L10
        L20:
            return r0
    }

    private final boolean hasNoCellAt(int r2) {
            r1 = this;
            int r0 = r1.bitmap
            r2 = r2 & r0
            if (r2 != 0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            return r2
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> makeNode(int r11, E r12, int r13, E r14, int r15, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r16) {
            r10 = this;
            r2 = r12
            r4 = r14
            r0 = r15
            r7 = r16
            r1 = 30
            r3 = 0
            if (r0 <= r1) goto L14
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.Object[] r1 = new java.lang.Object[]{r12, r14}
            r0.<init>(r3, r1, r7)
            return r0
        L14:
            r1 = r11
            int r8 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r11, r15)
            r5 = r13
            int r6 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r13, r15)
            r9 = 1
            if (r8 == r6) goto L3c
            r0 = 2
            if (r8 >= r6) goto L2b
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r3] = r2
            r0[r9] = r4
            goto L31
        L2b:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r3] = r4
            r0[r9] = r2
        L31:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r2 = r9 << r8
            int r3 = r9 << r6
            r2 = r2 | r3
            r1.<init>(r2, r0, r7)
            return r1
        L3c:
            int r6 = r0 + 5
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r6
            r6 = r16
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.makeNode(r1, r2, r3, r4, r5, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r2 = r9 << r8
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1.<init>(r2, r0, r7)
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> makeNodeAtIndex(int r8, int r9, E r10, int r11, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r12) {
            r7 = this;
            java.lang.Object r2 = r7.elementAtIndex(r8)
            if (r2 == 0) goto Lb
            int r8 = r2.hashCode()
            goto Lc
        Lb:
            r8 = 0
        Lc:
            r1 = r8
            int r5 = r11 + 5
            r0 = r7
            r3 = r9
            r4 = r10
            r6 = r12
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = r0.makeNode(r1, r2, r3, r4, r5, r6)
            return r8
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> moveElementToNode(int r9, int r10, E r11, int r12) {
            r8 = this;
            java.lang.Object[] r0 = r8.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r7 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r10 = r2.makeNodeAtIndex(r3, r4, r5, r6, r7)
            r0[r9] = r10
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r9 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r10 = r8.bitmap
            r9.<init>(r10, r0)
            return r9
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableAddElementAt(int r3, E r4, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5) {
            r2 = this;
            int r0 = r2.indexOfCellAt$runtime_release(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r2.ownedBy
            if (r1 != r5) goto L16
            java.lang.Object[] r5 = r2.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$addElementAtIndex(r5, r0, r4)
            r2.buffer = r4
            int r4 = r2.bitmap
            r3 = r3 | r4
            r2.bitmap = r3
            return r2
        L16:
            java.lang.Object[] r1 = r2.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$addElementAtIndex(r1, r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r1 = r2.bitmap
            r3 = r3 | r1
            r0.<init>(r3, r4, r5)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableCollisionAdd(E r4, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r5) {
            r3 = this;
            boolean r0 = r3.collisionContainsElement(r4)
            if (r0 == 0) goto L7
            return r3
        L7:
            int r0 = r5.size()
            int r0 = r0 + 1
            r5.setSize(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r3.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r5.getOwnership$runtime_release()
            r2 = 0
            if (r0 != r1) goto L22
            java.lang.Object[] r5 = r3.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$addElementAtIndex(r5, r2, r4)
            r3.buffer = r4
            return r3
        L22:
            java.lang.Object[] r0 = r3.buffer
            java.lang.Object[] r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$addElementAtIndex(r0, r2, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r5.getOwnership$runtime_release()
            r0.<init>(r2, r4, r5)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableCollisionAddAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r11, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r12, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r13) {
            r10 = this;
            if (r10 != r11) goto L9
            java.lang.Object[] r11 = r10.buffer
            int r11 = r11.length
            r12.plusAssign(r11)
            return r10
        L9:
            java.lang.Object[] r0 = r10.buffer
            int r1 = r0.length
            java.lang.Object[] r2 = r11.buffer
            int r2 = r2.length
            int r1 = r1 + r2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object[] r2 = r11.buffer
            java.lang.Object[] r3 = r10.buffer
            int r3 = r3.length
            r4 = 0
            r5 = r4
            r6 = r5
        L21:
            int r7 = r2.length
            if (r5 >= r7) goto L4a
            r7 = 1
            if (r6 > r5) goto L29
            r8 = r7
            goto L2a
        L29:
            r8 = r4
        L2a:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r8)
            r8 = r2[r5]
            boolean r8 = r10.collisionContainsElement(r8)
            if (r8 != 0) goto L47
            int r8 = r3 + r6
            r9 = r2[r5]
            r0[r8] = r9
            int r6 = r6 + 1
            int r8 = r3 + r6
            int r9 = r0.length
            if (r8 > r9) goto L43
            goto L44
        L43:
            r7 = r4
        L44:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r7)
        L47:
            int r5 = r5 + 1
            goto L21
        L4a:
            java.lang.Object[] r2 = r10.buffer
            int r2 = r2.length
            int r6 = r6 + r2
            int r2 = r0.length
            int r2 = r2 - r6
            r12.plusAssign(r2)
            java.lang.Object[] r12 = r10.buffer
            int r12 = r12.length
            if (r6 != r12) goto L59
            return r10
        L59:
            java.lang.Object[] r12 = r11.buffer
            int r12 = r12.length
            if (r6 != r12) goto L5f
            return r11
        L5f:
            int r11 = r0.length
            if (r6 != r11) goto L63
            goto L6a
        L63:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L6a:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r11 = r10.ownedBy
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 == 0) goto L76
            r10.buffer = r0
            r11 = r10
            goto L7b
        L76:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r11 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r11.<init>(r4, r0, r13)
        L7b:
            return r11
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableCollisionRemove(E r3, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r4) {
            r2 = this;
            java.lang.Object[] r0 = r2.buffer
            int r3 = kotlin.collections.ArraysKt.indexOf(r0, r3)
            r0 = -1
            if (r3 == r0) goto L1a
            int r1 = r4.size()
            int r1 = r1 + r0
            r4.setSize(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r4 = r4.getOwnership$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r3 = r2.mutableCollisionRemoveElementAtIndex(r3, r4)
            return r3
        L1a:
            return r2
    }

    private final java.lang.Object mutableCollisionRemoveAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r8, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r9, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r10) {
            r7 = this;
            if (r7 != r8) goto Lb
            java.lang.Object[] r8 = r7.buffer
            int r8 = r8.length
            r9.plusAssign(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            return r8
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r7.ownedBy
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L16
            java.lang.Object[] r0 = r7.buffer
            goto L1b
        L16:
            java.lang.Object[] r0 = r7.buffer
            int r0 = r0.length
            java.lang.Object[] r0 = new java.lang.Object[r0]
        L1b:
            java.lang.Object[] r1 = r7.buffer
            r2 = 0
            r3 = r2
            r4 = r3
        L20:
            int r5 = r1.length
            r6 = 1
            if (r3 >= r5) goto L45
            if (r4 > r3) goto L28
            r5 = r6
            goto L29
        L28:
            r5 = r2
        L29:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r5)
            r5 = r1[r3]
            boolean r5 = r8.collisionContainsElement(r5)
            if (r5 != 0) goto L42
            r5 = r1[r3]
            r0[r4] = r5
            int r4 = r4 + 1
            int r5 = r0.length
            if (r4 > r5) goto L3e
            goto L3f
        L3e:
            r6 = r2
        L3f:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r6)
        L42:
            int r3 = r3 + 1
            goto L20
        L45:
            java.lang.Object[] r8 = r7.buffer
            int r8 = r8.length
            int r8 = r8 - r4
            r9.plusAssign(r8)
            if (r4 != 0) goto L51
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto L74
        L51:
            if (r4 != r6) goto L56
            r8 = r0[r2]
            goto L74
        L56:
            java.lang.Object[] r8 = r7.buffer
            int r8 = r8.length
            if (r4 != r8) goto L5d
            r8 = r7
            goto L74
        L5d:
            int r8 = r0.length
            if (r4 != r8) goto L66
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r8.<init>(r2, r0, r10)
            goto L74
        L66:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r8.<init>(r2, r9, r10)
        L74:
            return r8
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableCollisionRemoveElementAtIndex(int r3, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r4) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownedBy
            if (r0 != r4) goto Ld
            java.lang.Object[] r4 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$removeCellAtIndex(r4, r3)
            r2.buffer = r3
            return r2
        Ld:
            java.lang.Object[] r0 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$removeCellAtIndex(r0, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r1 = 0
            r0.<init>(r1, r3, r4)
            return r0
    }

    private final java.lang.Object mutableCollisionRetainAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r8, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r9, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r10) {
            r7 = this;
            if (r7 != r8) goto L9
            java.lang.Object[] r8 = r7.buffer
            int r8 = r8.length
            r9.plusAssign(r8)
            return r7
        L9:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r7.ownedBy
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L14
            java.lang.Object[] r0 = r7.buffer
            goto L20
        L14:
            java.lang.Object[] r0 = r7.buffer
            int r0 = r0.length
            java.lang.Object[] r1 = r8.buffer
            int r1 = r1.length
            int r0 = java.lang.Math.min(r0, r1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
        L20:
            java.lang.Object[] r1 = r7.buffer
            r2 = 0
            r3 = r2
            r4 = r3
        L25:
            int r5 = r1.length
            r6 = 1
            if (r3 >= r5) goto L4a
            if (r4 > r3) goto L2d
            r5 = r6
            goto L2e
        L2d:
            r5 = r2
        L2e:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r5)
            r5 = r1[r3]
            boolean r5 = r8.collisionContainsElement(r5)
            if (r5 == 0) goto L47
            r5 = r1[r3]
            r0[r4] = r5
            int r4 = r4 + 1
            int r5 = r0.length
            if (r4 > r5) goto L43
            goto L44
        L43:
            r6 = r2
        L44:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r6)
        L47:
            int r3 = r3 + 1
            goto L25
        L4a:
            r9.plusAssign(r4)
            if (r4 != 0) goto L52
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto L7b
        L52:
            if (r4 != r6) goto L57
            r8 = r0[r2]
            goto L7b
        L57:
            java.lang.Object[] r9 = r7.buffer
            int r9 = r9.length
            if (r4 != r9) goto L5e
            r8 = r7
            goto L7b
        L5e:
            java.lang.Object[] r9 = r8.buffer
            int r9 = r9.length
            if (r4 != r9) goto L64
            goto L7b
        L64:
            int r8 = r0.length
            if (r4 != r8) goto L6d
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            r8.<init>(r2, r0, r10)
            goto L7b
        L6d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r8.<init>(r2, r9, r10)
        L7b:
            return r8
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableMoveElementToNode(int r3, int r4, E r5, int r6, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r7) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownedBy
            if (r0 != r7) goto Ld
            java.lang.Object[] r0 = r2.buffer
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r2.makeNodeAtIndex(r3, r4, r5, r6, r7)
            r0[r3] = r4
            return r2
        Ld:
            java.lang.Object[] r0 = r2.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r2.makeNodeAtIndex(r3, r4, r5, r6, r7)
            r0[r3] = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r3 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r4 = r2.bitmap
            r3.<init>(r4, r0, r7)
            return r3
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableRemoveCellAtIndex(int r3, int r4, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownedBy
            if (r0 != r5) goto L12
            java.lang.Object[] r5 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$removeCellAtIndex(r5, r3)
            r2.buffer = r3
            int r3 = r2.bitmap
            r3 = r3 ^ r4
            r2.bitmap = r3
            return r2
        L12:
            java.lang.Object[] r0 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$removeCellAtIndex(r0, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r1 = r2.bitmap
            r4 = r4 ^ r1
            r0.<init>(r4, r3, r5)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableUpdateNodeAtIndex(int r4, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r5, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6) {
            r3 = this;
            java.lang.Object[] r0 = r5.buffer
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L18
            r1 = 0
            r0 = r0[r1]
            boolean r1 = r0 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r1 != 0) goto L18
            java.lang.Object[] r1 = r3.buffer
            int r1 = r1.length
            if (r1 != r2) goto L17
            int r4 = r3.bitmap
            r5.bitmap = r4
            return r5
        L17:
            r5 = r0
        L18:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r3.ownedBy
            if (r0 != r6) goto L21
            java.lang.Object[] r6 = r3.buffer
            r6[r4] = r5
            return r3
        L21:
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0[r4] = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r5 = r3.bitmap
            r4.<init>(r5, r0, r6)
            return r4
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> nodeAtIndex(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            r2 = r0[r2]
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r2
            return r2
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> removeCellAtIndex(int r3, int r4) {
            r2 = this;
            java.lang.Object[] r0 = r2.buffer
            java.lang.Object[] r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.access$removeCellAtIndex(r0, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r1 = r2.bitmap
            r4 = r4 ^ r1
            r0.<init>(r4, r3)
            return r0
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> updateNodeAtIndex(int r4, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r5) {
            r3 = this;
            java.lang.Object[] r0 = r5.buffer
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L18
            r1 = 0
            r0 = r0[r1]
            boolean r1 = r0 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r1 != 0) goto L18
            java.lang.Object[] r1 = r3.buffer
            int r1 = r1.length
            if (r1 != r2) goto L17
            int r4 = r3.bitmap
            r5.bitmap = r4
            return r5
        L17:
            r5 = r0
        L18:
            java.lang.Object[] r0 = r3.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0[r4] = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r5 = r3.bitmap
            r4.<init>(r5, r0)
            return r4
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> add(int r4, E r5, int r6) {
            r3 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r4, r6)
            int r0 = r0 << r1
            boolean r1 = r3.hasNoCellAt(r0)
            if (r1 == 0) goto L11
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r3.addElementAt(r0, r5)
            return r4
        L11:
            int r0 = r3.indexOfCellAt$runtime_release(r0)
            java.lang.Object[] r1 = r3.buffer
            r1 = r1[r0]
            boolean r2 = r1 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r2 == 0) goto L38
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = r3.nodeAtIndex(r0)
            r2 = 30
            if (r6 != r2) goto L2a
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r1.collisionAdd(r5)
            goto L30
        L2a:
            int r6 = r6 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r1.add(r4, r5, r6)
        L30:
            if (r1 != r4) goto L33
            return r3
        L33:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r3.updateNodeAtIndex(r0, r4)
            return r4
        L38:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L3f
            return r3
        L3f:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r3.moveElementToNode(r0, r4, r5, r6)
            return r4
    }

    public final boolean contains(int r4, E r5, int r6) {
            r3 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r4, r6)
            int r0 = r0 << r1
            boolean r1 = r3.hasNoCellAt(r0)
            if (r1 == 0) goto Le
            r4 = 0
            return r4
        Le:
            int r0 = r3.indexOfCellAt$runtime_release(r0)
            java.lang.Object[] r1 = r3.buffer
            r1 = r1[r0]
            boolean r2 = r1 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r2 == 0) goto L2e
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r3.nodeAtIndex(r0)
            r1 = 30
            if (r6 != r1) goto L27
            boolean r4 = r0.collisionContainsElement(r5)
            return r4
        L27:
            int r6 = r6 + 5
            boolean r4 = r0.contains(r4, r5, r6)
            return r4
        L2e:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            return r4
    }

    public final boolean containsAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r10, int r11) {
            r9 = this;
            r0 = 1
            if (r9 != r10) goto L4
            return r0
        L4:
            r1 = 30
            r2 = 0
            if (r11 <= r1) goto L1f
            java.lang.Object[] r10 = r10.buffer
            int r11 = r10.length
            r1 = r2
        Ld:
            if (r1 >= r11) goto L1e
            r3 = r10[r1]
            java.lang.Object[] r4 = r9.buffer
            boolean r3 = kotlin.collections.ArraysKt.contains(r4, r3)
            if (r3 != 0) goto L1b
            r0 = r2
            goto L1e
        L1b:
            int r1 = r1 + 1
            goto Ld
        L1e:
            return r0
        L1f:
            int r1 = r9.bitmap
            int r3 = r10.bitmap
            r1 = r1 & r3
            if (r1 == r3) goto L27
            return r2
        L27:
            if (r1 == 0) goto L7e
            int r3 = java.lang.Integer.lowestOneBit(r1)
            int r4 = r9.indexOfCellAt$runtime_release(r3)
            int r5 = r10.indexOfCellAt$runtime_release(r3)
            java.lang.Object[] r6 = r9.buffer
            r4 = r6[r4]
            java.lang.Object[] r6 = r10.buffer
            r5 = r6[r5]
            boolean r6 = r4 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            boolean r7 = r5 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>"
            if (r6 == 0) goto L5a
            if (r7 == 0) goto L5a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r5
            int r6 = r11 + 5
            boolean r4 = r4.containsAll(r5, r6)
            if (r4 != 0) goto L7c
            return r2
        L5a:
            if (r6 == 0) goto L72
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r4
            if (r5 == 0) goto L68
            int r6 = r5.hashCode()
            goto L69
        L68:
            r6 = r2
        L69:
            int r7 = r11 + 5
            boolean r4 = r4.contains(r6, r5, r7)
            if (r4 != 0) goto L7c
            return r2
        L72:
            if (r7 == 0) goto L75
            return r2
        L75:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L7c
            return r2
        L7c:
            r1 = r1 ^ r3
            goto L27
        L7e:
            return r0
    }

    public final int getBitmap() {
            r1 = this;
            int r0 = r1.bitmap
            return r0
    }

    public final java.lang.Object[] getBuffer() {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership getOwnedBy() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r1.ownedBy
            return r0
    }

    public final int indexOfCellAt$runtime_release(int r2) {
            r1 = this;
            int r0 = r1.bitmap
            int r2 = r2 + (-1)
            r2 = r2 & r0
            int r2 = java.lang.Integer.bitCount(r2)
            return r2
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableAdd(int r7, E r8, int r9, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r10) {
            r6 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r7, r9)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r6.hasNoCellAt(r0)
            if (r2 == 0) goto L1e
            int r7 = r10.size()
            int r7 = r7 + r1
            r10.setSize(r7)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r7 = r10.getOwnership$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r7 = r6.mutableAddElementAt(r0, r8, r7)
            return r7
        L1e:
            int r2 = r6.indexOfCellAt$runtime_release(r0)
            java.lang.Object[] r0 = r6.buffer
            r0 = r0[r2]
            boolean r3 = r0 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r3 == 0) goto L49
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r6.nodeAtIndex(r2)
            r1 = 30
            if (r9 != r1) goto L37
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r7 = r0.mutableCollisionAdd(r8, r10)
            goto L3d
        L37:
            int r9 = r9 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r7 = r0.mutableAdd(r7, r8, r9, r10)
        L3d:
            if (r0 != r7) goto L40
            return r6
        L40:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r8 = r10.getOwnership$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r7 = r6.mutableUpdateNodeAtIndex(r2, r7, r8)
            return r7
        L49:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L50
            return r6
        L50:
            int r0 = r10.size()
            int r0 = r0 + r1
            r10.setSize(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r10.getOwnership$runtime_release()
            r0 = r6
            r1 = r2
            r2 = r7
            r3 = r8
            r4 = r9
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r7 = r0.mutableMoveElementToNode(r1, r2, r3, r4, r5)
            return r7
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableAddAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r20, int r21, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r22, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r23) {
            r19 = this;
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            if (r7 != r8) goto L19
            int r0 = r22.getCount()
            int r1 = r19.calculateSize()
            int r0 = r0 + r1
            r10.setCount(r0)
            return r7
        L19:
            r0 = 30
            if (r9 <= r0) goto L26
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r23.getOwnership$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r7.mutableCollisionAddAll(r8, r10, r0)
            return r0
        L26:
            int r0 = r7.bitmap
            int r1 = r8.bitmap
            r1 = r1 | r0
            if (r1 != r0) goto L3b
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r7.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r2 = r23.getOwnership$runtime_release()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L3b
            r12 = r7
            goto L4b
        L3b:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r2 = java.lang.Integer.bitCount(r1)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r3 = r23.getOwnership$runtime_release()
            r0.<init>(r1, r2, r3)
            r12 = r0
        L4b:
            r13 = 0
            r14 = r1
            r15 = r13
        L4e:
            if (r14 == 0) goto L135
            int r6 = java.lang.Integer.lowestOneBit(r14)
            int r0 = r7.indexOfCellAt$runtime_release(r6)
            int r1 = r8.indexOfCellAt$runtime_release(r6)
            java.lang.Object[] r5 = r12.buffer
            boolean r2 = r7.hasNoCellAt(r6)
            if (r2 == 0) goto L6e
            java.lang.Object[] r0 = r8.buffer
            r0 = r0[r1]
        L68:
            r18 = r5
            r16 = r6
            goto L12d
        L6e:
            boolean r2 = r8.hasNoCellAt(r6)
            if (r2 == 0) goto L79
            java.lang.Object[] r1 = r7.buffer
            r0 = r1[r0]
            goto L68
        L79:
            java.lang.Object[] r2 = r7.buffer
            r2 = r2[r0]
            java.lang.Object[] r0 = r8.buffer
            r4 = r0[r1]
            boolean r0 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            boolean r1 = r4 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>"
            if (r0 == 0) goto L9c
            if (r1 == 0) goto L9c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r4
            int r0 = r9 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r2.mutableAddAll(r4, r0, r10, r11)
            goto L68
        L9c:
            if (r0 == 0) goto Lc8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r2
            int r0 = r23.size()
            if (r4 == 0) goto Lae
            int r1 = r4.hashCode()
            goto Laf
        Lae:
            r1 = r13
        Laf:
            int r3 = r9 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = r2.mutableAdd(r1, r4, r3, r11)
            int r2 = r23.size()
            if (r2 != r0) goto Lc4
            int r0 = r22.getCount()
            int r0 = r0 + 1
            r10.setCount(r0)
        Lc4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        Lc6:
            r0 = r1
            goto L68
        Lc8:
            if (r1 == 0) goto Lf3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r4
            int r0 = r23.size()
            if (r2 == 0) goto Lda
            int r1 = r2.hashCode()
            goto Ldb
        Lda:
            r1 = r13
        Ldb:
            int r3 = r9 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = r4.mutableAdd(r1, r2, r3, r11)
            int r2 = r23.size()
            if (r2 != r0) goto Lf0
            int r0 = r22.getCount()
            int r0 = r0 + 1
            r10.setCount(r0)
        Lf0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto Lc6
        Lf3:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r0 == 0) goto L107
            int r0 = r22.getCount()
            int r0 = r0 + 1
            r10.setCount(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r0 = r2
            goto L68
        L107:
            if (r2 == 0) goto L10f
            int r0 = r2.hashCode()
            r1 = r0
            goto L110
        L10f:
            r1 = r13
        L110:
            if (r4 == 0) goto L118
            int r0 = r4.hashCode()
            r3 = r0
            goto L119
        L118:
            r3 = r13
        L119:
            int r16 = r9 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r17 = r23.getOwnership$runtime_release()
            r0 = r19
            r18 = r5
            r5 = r16
            r16 = r6
            r6 = r17
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.makeNode(r1, r2, r3, r4, r5, r6)
        L12d:
            r18[r15] = r0
            int r15 = r15 + 1
            r14 = r14 ^ r16
            goto L4e
        L135:
            boolean r0 = r7.elementsIdentityEquals(r12)
            if (r0 == 0) goto L13d
            r12 = r7
            goto L144
        L13d:
            boolean r0 = r8.elementsIdentityEquals(r12)
            if (r0 == 0) goto L144
            r12 = r8
        L144:
            return r12
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> mutableRemove(int r5, E r6, int r7, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r8) {
            r4 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r5, r7)
            int r0 = r0 << r1
            boolean r1 = r4.hasNoCellAt(r0)
            if (r1 == 0) goto Ld
            return r4
        Ld:
            int r1 = r4.indexOfCellAt$runtime_release(r0)
            java.lang.Object[] r2 = r4.buffer
            r2 = r2[r1]
            boolean r3 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r3 == 0) goto L41
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r4.nodeAtIndex(r1)
            r2 = 30
            if (r7 != r2) goto L26
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r0.mutableCollisionRemove(r6, r8)
            goto L2c
        L26:
            int r7 = r7 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r0.mutableRemove(r5, r6, r7, r8)
        L2c:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6 = r4.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r7 = r8.getOwnership$runtime_release()
            if (r6 == r7) goto L38
            if (r0 == r5) goto L37
            goto L38
        L37:
            return r4
        L38:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6 = r8.getOwnership$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r4.mutableUpdateNodeAtIndex(r1, r5, r6)
            return r5
        L41:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r5 == 0) goto L59
            int r5 = r8.size()
            int r5 = r5 + (-1)
            r8.setSize(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r8.getOwnership$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r4.mutableRemoveCellAtIndex(r1, r0, r5)
            return r5
        L59:
            return r4
    }

    public final java.lang.Object mutableRemoveAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r17, int r18, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r19, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            if (r0 != r1) goto L16
            int r1 = r16.calculateSize()
            r3.plusAssign(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            return r1
        L16:
            r5 = 30
            if (r2 <= r5) goto L23
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r2 = r20.getOwnership$runtime_release()
            java.lang.Object r1 = r0.mutableCollisionRemoveAll(r1, r3, r2)
            return r1
        L23:
            int r5 = r0.bitmap
            int r6 = r1.bitmap
            r5 = r5 & r6
            if (r5 != 0) goto L2b
            return r0
        L2b:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6 = r0.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r7 = r20.getOwnership$runtime_release()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L39
            r6 = r0
            goto L50
        L39:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r7 = r0.bitmap
            java.lang.Object[] r8 = r0.buffer
            int r9 = r8.length
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r9)
            java.lang.String r9 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r9 = r20.getOwnership$runtime_release()
            r6.<init>(r7, r8, r9)
        L50:
            int r7 = r0.bitmap
        L52:
            if (r5 == 0) goto Lf0
            int r10 = java.lang.Integer.lowestOneBit(r5)
            int r11 = r0.indexOfCellAt$runtime_release(r10)
            int r12 = r1.indexOfCellAt$runtime_release(r10)
            r13 = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r13 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r13
            java.lang.Object[] r13 = r0.buffer
            r13 = r13[r11]
            java.lang.Object[] r14 = r1.buffer
            r12 = r14[r12]
            boolean r14 = r13 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            boolean r15 = r12 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>"
            if (r14 == 0) goto L86
            if (r15 == 0) goto L86
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r13 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r12
            int r8 = r2 + 5
            java.lang.Object r13 = r13.mutableRemoveAll(r12, r8, r3, r4)
            goto Le4
        L86:
            if (r14 == 0) goto Lb9
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r8)
            r8 = r13
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r8
            int r14 = r20.size()
            if (r12 == 0) goto L99
            int r15 = r12.hashCode()
            goto L9a
        L99:
            r15 = 0
        L9a:
            int r9 = r2 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = r8.mutableRemove(r15, r12, r9, r4)
            int r9 = r20.size()
            if (r14 == r9) goto Le4
            r9 = 1
            r3.plusAssign(r9)
            java.lang.Object[] r12 = r8.buffer
            int r13 = r12.length
            if (r13 != r9) goto Lb7
            r9 = 0
            r13 = r12[r9]
            boolean r9 = r13 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r9 != 0) goto Lb7
            goto Le4
        Lb7:
            r13 = r8
            goto Le4
        Lb9:
            r9 = 0
            if (r15 == 0) goto Ld8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r12
            if (r13 == 0) goto Lc8
            int r8 = r13.hashCode()
            goto Lc9
        Lc8:
            r8 = r9
        Lc9:
            int r9 = r2 + 5
            boolean r8 = r12.contains(r8, r13, r9)
            if (r8 == 0) goto Le4
            r8 = 1
            r3.plusAssign(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r13 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto Le4
        Ld8:
            r8 = 1
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r12)
            if (r9 == 0) goto Le4
            r3.plusAssign(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r13 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
        Le4:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r8 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            if (r13 != r8) goto Le9
            r7 = r7 ^ r10
        Le9:
            java.lang.Object[] r8 = r6.buffer
            r8[r11] = r13
            r5 = r5 ^ r10
            goto L52
        Lf0:
            r9 = 0
            int r1 = java.lang.Integer.bitCount(r7)
            if (r7 != 0) goto Lfb
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r6 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto L15c
        Lfb:
            int r3 = r0.bitmap
            if (r7 != r3) goto L107
            boolean r1 = r6.elementsIdentityEquals(r0)
            if (r1 == 0) goto L15c
            r6 = r0
            goto L15c
        L107:
            r3 = 1
            if (r1 != r3) goto L127
            if (r2 == 0) goto L127
            java.lang.Object[] r1 = r6.buffer
            int r2 = r6.indexOfCellAt$runtime_release(r7)
            r6 = r1[r2]
            boolean r1 = r6 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r1 == 0) goto L15c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r3 = r20.getOwnership$runtime_release()
            r1.<init>(r7, r2, r3)
            r6 = r1
            goto L15c
        L127:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Object[] r5 = r6.buffer
            r6 = r9
            r8 = r6
        L12d:
            int r10 = r5.length
            if (r6 >= r10) goto L153
            if (r8 > r6) goto L134
            r10 = r3
            goto L135
        L134:
            r10 = r9
        L135:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r10)
            r10 = r5[r6]
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r11 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r11 = r11.getEMPTY$runtime_release()
            if (r10 == r11) goto L150
            r10 = r5[r6]
            r2[r8] = r10
            int r8 = r8 + 1
            if (r8 > r1) goto L14c
            r10 = r3
            goto L14d
        L14c:
            r10 = r9
        L14d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r10)
        L150:
            int r6 = r6 + 1
            goto L12d
        L153:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r20.getOwnership$runtime_release()
            r6.<init>(r7, r2, r1)
        L15c:
            return r6
    }

    public final java.lang.Object mutableRetainAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r17, int r18, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r19, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            if (r0 != r1) goto L12
            int r1 = r16.calculateSize()
            r3.plusAssign(r1)
            return r0
        L12:
            r4 = 30
            if (r2 <= r4) goto L1f
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r2 = r20.getOwnership$runtime_release()
            java.lang.Object r1 = r0.mutableCollisionRetainAll(r1, r3, r2)
            return r1
        L1f:
            int r4 = r0.bitmap
            int r5 = r1.bitmap
            r4 = r4 & r5
            if (r4 != 0) goto L29
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            return r1
        L29:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r5 = r0.ownedBy
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r6 = r20.getOwnership$runtime_release()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L3b
            int r5 = r0.bitmap
            if (r4 != r5) goto L3b
            r5 = r0
            goto L4a
        L3b:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            int r6 = java.lang.Integer.bitCount(r4)
            java.lang.Object[] r6 = new java.lang.Object[r6]
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r7 = r20.getOwnership$runtime_release()
            r5.<init>(r4, r6, r7)
        L4a:
            r7 = r4
            r8 = 0
            r9 = 0
        L4d:
            r10 = 1
            if (r7 == 0) goto Lda
            int r11 = java.lang.Integer.lowestOneBit(r7)
            int r12 = r0.indexOfCellAt$runtime_release(r11)
            int r13 = r1.indexOfCellAt$runtime_release(r11)
            r14 = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r14 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r14
            java.lang.Object[] r14 = r0.buffer
            r12 = r14[r12]
            java.lang.Object[] r14 = r1.buffer
            r13 = r14[r13]
            boolean r14 = r12 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            boolean r15 = r13 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>"
            if (r14 == 0) goto L84
            if (r15 == 0) goto L84
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r12
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r13 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r13
            int r6 = r2 + 5
            r14 = r20
            java.lang.Object r12 = r12.mutableRetainAll(r13, r6, r3, r14)
            goto Lcd
        L84:
            if (r14 == 0) goto La3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r12
            if (r13 == 0) goto L92
            int r6 = r13.hashCode()
            goto L93
        L92:
            r6 = 0
        L93:
            int r14 = r2 + 5
            boolean r6 = r12.contains(r6, r13, r14)
            if (r6 == 0) goto La0
            r3.plusAssign(r10)
            r12 = r13
            goto Lcd
        La0:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto Lcd
        La3:
            if (r15 == 0) goto Lc1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r13 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r13
            if (r12 == 0) goto Lb1
            int r6 = r12.hashCode()
            goto Lb2
        Lb1:
            r6 = 0
        Lb2:
            int r14 = r2 + 5
            boolean r6 = r13.contains(r6, r12, r14)
            if (r6 == 0) goto Lbe
            r3.plusAssign(r10)
            goto Lcd
        Lbe:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto Lcd
        Lc1:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r6 == 0) goto Lcb
            r3.plusAssign(r10)
            goto Lcd
        Lcb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r12 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
        Lcd:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r6 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            if (r12 == r6) goto Ld2
            r8 = r8 | r11
        Ld2:
            java.lang.Object[] r6 = r5.buffer
            r6[r9] = r12
            int r9 = r9 + r10
            r7 = r7 ^ r11
            goto L4d
        Lda:
            int r3 = java.lang.Integer.bitCount(r8)
            if (r8 != 0) goto Le4
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.EMPTY
            goto L14b
        Le4:
            if (r8 != r4) goto Lf7
            boolean r2 = r5.elementsIdentityEquals(r0)
            if (r2 == 0) goto Lee
            r1 = r0
            goto L14b
        Lee:
            boolean r2 = r5.elementsIdentityEquals(r1)
            if (r2 == 0) goto Lf5
            goto L14b
        Lf5:
            r1 = r5
            goto L14b
        Lf7:
            if (r3 != r10) goto L115
            if (r2 == 0) goto L115
            java.lang.Object[] r1 = r5.buffer
            int r2 = r5.indexOfCellAt$runtime_release(r8)
            r1 = r1[r2]
            boolean r2 = r1 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r2 == 0) goto L14b
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r3 = r20.getOwnership$runtime_release()
            r2.<init>(r8, r1, r3)
            goto L14a
        L115:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object[] r2 = r5.buffer
            r4 = 0
            r5 = 0
        L11b:
            int r6 = r2.length
            if (r4 >= r6) goto L141
            if (r5 > r4) goto L122
            r6 = r10
            goto L123
        L122:
            r6 = 0
        L123:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r6)
            r6 = r2[r4]
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r7 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r7 = r7.getEMPTY$runtime_release()
            if (r6 == r7) goto L13e
            r6 = r2[r4]
            r1[r5] = r6
            int r5 = r5 + 1
            if (r5 > r3) goto L13a
            r6 = r10
            goto L13b
        L13a:
            r6 = 0
        L13b:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r6)
        L13e:
            int r4 = r4 + 1
            goto L11b
        L141:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r3 = r20.getOwnership$runtime_release()
            r2.<init>(r8, r1, r3)
        L14a:
            r1 = r2
        L14b:
            return r1
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> remove(int r5, E r6, int r7) {
            r4 = this;
            r0 = 1
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt.indexSegment(r5, r7)
            int r0 = r0 << r1
            boolean r1 = r4.hasNoCellAt(r0)
            if (r1 == 0) goto Ld
            return r4
        Ld:
            int r1 = r4.indexOfCellAt$runtime_release(r0)
            java.lang.Object[] r2 = r4.buffer
            r2 = r2[r1]
            boolean r3 = r2 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode
            if (r3 == 0) goto L34
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r4.nodeAtIndex(r1)
            r2 = 30
            if (r7 != r2) goto L26
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r0.collisionRemove(r6)
            goto L2c
        L26:
            int r7 = r7 + 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r0.remove(r5, r6, r7)
        L2c:
            if (r0 != r5) goto L2f
            return r4
        L2f:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r4.updateNodeAtIndex(r1, r5)
            return r5
        L34:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r5 == 0) goto L3f
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r4.removeCellAtIndex(r1, r0)
            return r5
        L3f:
            return r4
    }

    public final void setBitmap(int r1) {
            r0 = this;
            r0.bitmap = r1
            return
    }

    public final void setBuffer(java.lang.Object[] r1) {
            r0 = this;
            r0.buffer = r1
            return
    }

    public final void setOwnedBy(androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1) {
            r0 = this;
            r0.ownedBy = r1
            return
    }
}
