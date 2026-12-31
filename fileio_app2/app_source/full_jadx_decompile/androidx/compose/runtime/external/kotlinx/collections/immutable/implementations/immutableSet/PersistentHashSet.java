package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: PersistentHashSet.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 !*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001!B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0002J\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\""}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "E", "Lkotlin/collections/AbstractSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "size", "", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;I)V", "getNode$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "getSize", "()I", "add", "element", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "addAll", "elements", "", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet$Builder;", "clear", "contains", "", "(Ljava/lang/Object;)Z", "containsAll", "iterator", "", "remove", "removeAll", "predicate", "Lkotlin/Function1;", "retainAll", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentHashSet<E> extends kotlin.collections.AbstractSet<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.Companion Companion = null;
    private static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet EMPTY = null;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> node;
    private final int size;

    /* compiled from: PersistentHashSet.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0001\u0010\bH\u0000¢\u0006\u0002\b\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet$Companion;", "", "()V", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "", "emptyOf", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "E", "emptyOf$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final <E> androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> emptyOf$runtime_release() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.access$getEMPTY$cp()
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
                return r0
        }
    }

    static {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet$Companion r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.Companion = r0
            r0 = 8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.$stable = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = r1.getEMPTY$runtime_release()
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.EMPTY = r0
            return
    }

    public PersistentHashSet(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.node = r1
            r0.size = r2
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet access$getEMPTY$cp() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.EMPTY
            return r0
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection add(java.lang.Object r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.add(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> add(E r4) {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r3.node
            r1 = 0
            if (r4 == 0) goto La
            int r2 = r4.hashCode()
            goto Lb
        La:
            r2 = r1
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r0.add(r2, r4, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r3.node
            if (r0 != r4) goto L17
            r4 = r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r4
            return r4
        L17:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            int r1 = r3.size()
            int r1 = r1 + 1
            r0.<init>(r4, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            return r0
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection addAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.addAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> addAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1 = r0
            java.util.Set r1 = (java.util.Set) r1
            r1.addAll(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r3 = r0.build()
            return r3
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder builder() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r1.builder()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder<E> builder() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder) r0
            return r0
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection clear() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r1.clear()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r0
            return r0
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> clear() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            return r0
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object r4) {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r3.node
            r1 = 0
            if (r4 == 0) goto La
            int r2 = r4.hashCode()
            goto Lb
        La:
            r2 = r1
        Lb:
            boolean r4 = r0.contains(r2, r4, r1)
            return r4
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            r1 = 0
            if (r0 == 0) goto L10
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r2.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet) r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r3 = r3.node
            boolean r3 = r0.containsAll(r3, r1)
            return r3
        L10:
            boolean r0 = r3 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            if (r0 == 0) goto L21
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r2.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder) r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r3 = r3.getNode$runtime_release()
            boolean r3 = r0.containsAll(r3, r1)
            return r3
        L21:
            boolean r3 = super.containsAll(r3)
            return r3
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> getNode$runtime_release() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r1.node
            return r0
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator<E> iterator() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r1 = r2.node
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection remove(java.lang.Object r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.remove(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> remove(E r4) {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r3.node
            r1 = 0
            if (r4 == 0) goto La
            int r2 = r4.hashCode()
            goto Lb
        La:
            r2 = r1
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r4 = r0.remove(r2, r4, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r3.node
            if (r0 != r4) goto L17
            r4 = r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r4
            return r4
        L17:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            int r1 = r3.size()
            int r1 = r1 + (-1)
            r0.<init>(r4, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            return r0
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection removeAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.removeAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection removeAll(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.removeAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> removeAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1 = r0
            java.util.Set r1 = (java.util.Set) r1
            r1.removeAll(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r3 = r0.build()
            return r3
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> removeAll(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r3) {
            r2 = this;
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1 = r0
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            kotlin.collections.CollectionsKt.removeAll(r1, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r3 = r0.build()
            return r3
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection retainAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.retainAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> retainAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            r0 = r2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet$Builder r0 = r0.builder()
            r1 = r0
            java.util.Set r1 = (java.util.Set) r1
            r1.retainAll(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r3 = r0.build()
            return r3
    }
}
