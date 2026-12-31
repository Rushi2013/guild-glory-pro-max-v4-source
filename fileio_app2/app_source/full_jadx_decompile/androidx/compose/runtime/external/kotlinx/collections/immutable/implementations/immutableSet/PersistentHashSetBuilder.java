package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: PersistentHashSetBuilder.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0016\u0010#\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u0016\u0010$\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0096\u0002J\u0015\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u0016\u0010(\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016J\u0016\u0010)\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "E", "Lkotlin/collections/AbstractMutableSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet$Builder;", "set", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;)V", "<set-?>", "", "modCount", "getModCount$runtime_release", "()I", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "node", "getNode$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "ownership", "getOwnership$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "value", "size", "getSize", "setSize", "(I)V", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "", "build", "clear", "", "contains", "containsAll", "iterator", "", "remove", "removeAll", "retainAll", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentHashSetBuilder<E> extends kotlin.collections.AbstractMutableSet<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder<E> {
    public static final int $stable = 8;
    private int modCount;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> node;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership ownership;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> set;
    private int size;

    static {
            return
    }

    public PersistentHashSetBuilder(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> r1) {
            r0 = this;
            r0.<init>()
            r0.set = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership
            r1.<init>()
            r0.ownership = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> r1 = r0.set
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = r1.getNode$runtime_release()
            r0.node = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> r1 = r0.set
            int r1 = r1.size()
            r0.size = r1
            return
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E r5) {
            r4 = this;
            int r0 = r4.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r1 = r4.node
            r2 = 0
            if (r5 == 0) goto Le
            int r3 = r5.hashCode()
            goto Lf
        Le:
            r3 = r2
        Lf:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r1.mutableAdd(r3, r5, r2, r4)
            r4.node = r5
            int r5 = r4.size()
            if (r0 == r5) goto L1c
            r2 = 1
        L1c:
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(java.util.Collection<? extends E> r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L1d
            boolean r0 = r7 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = r0.build()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 == 0) goto L4d
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter
            r3 = 0
            r4 = 1
            r2.<init>(r3, r4, r1)
            int r1 = r6.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r5 = r6.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.getNode$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r5.mutableAddAll(r0, r3, r2, r6)
            int r7 = r7.size()
            int r7 = r7 + r1
            int r2 = r2.getCount()
            int r7 = r7 - r2
            if (r1 == r7) goto L45
            r6.node = r0
            r6.setSize(r7)
        L45:
            int r7 = r6.size()
            if (r1 == r7) goto L4c
            r3 = r4
        L4c:
            return r3
        L4d:
            boolean r7 = super.addAll(r7)
            return r7
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection build() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = r1.build()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet build() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = r1.build()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet.Builder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> build() {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r3.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> r1 = r3.set
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r1 = r1.getNode$runtime_release()
            if (r0 != r1) goto Ld
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet<E> r0 = r3.set
            goto L1f
        Ld:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership
            r0.<init>()
            r3.ownership = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r1 = r3.node
            int r2 = r3.size()
            r0.<init>(r1, r2)
        L1f:
            r3.set = r0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.getEMPTY$runtime_release()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r2.node = r0
            r0 = 0
            r2.setSize(r0)
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            r1 = 0
            if (r0 == 0) goto L12
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r2.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet) r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r3 = r3.getNode$runtime_release()
            boolean r3 = r0.containsAll(r3, r1)
            return r3
        L12:
            boolean r0 = r3 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            if (r0 == 0) goto L21
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r2.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder) r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r3 = r3.node
            boolean r3 = r0.containsAll(r3, r1)
            return r3
        L21:
            boolean r3 = super.containsAll(r3)
            return r3
    }

    public final int getModCount$runtime_release() {
            r1 = this;
            int r0 = r1.modCount
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> getNode$runtime_release() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r0 = r1.node
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership getOwnership$runtime_release() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r1.ownership
            return r0
    }

    @Override // kotlin.collections.AbstractMutableSet
    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<E> iterator() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetMutableIterator r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetMutableIterator
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r1 = r4.node
            r2 = 0
            if (r5 == 0) goto Le
            int r3 = r5.hashCode()
            goto Lf
        Le:
            r3 = r2
        Lf:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r5 = r1.mutableRemove(r3, r5, r2, r4)
            r4.node = r5
            int r5 = r4.size()
            if (r0 == r5) goto L1c
            r2 = 1
        L1c:
            return r2
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r6
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L1d
            boolean r0 = r6 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = r0.build()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 == 0) goto L56
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter
            r2 = 0
            r3 = 1
            r6.<init>(r2, r3, r1)
            int r1 = r5.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r4 = r5.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.getNode$runtime_release()
            java.lang.Object r0 = r4.mutableRemoveAll(r0, r2, r6, r5)
            int r6 = r6.getCount()
            int r6 = r1 - r6
            if (r6 != 0) goto L40
            r5.clear()
            goto L4e
        L40:
            if (r6 == r1) goto L4e
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r0
            r5.node = r0
            r5.setSize(r6)
        L4e:
            int r6 = r5.size()
            if (r1 == r6) goto L55
            r2 = r3
        L55:
            return r2
        L56:
            boolean r6 = super.removeAll(r6)
            return r6
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r6
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L1d
            boolean r0 = r6 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1c
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSet r0 = r0.build()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 == 0) goto L54
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter
            r2 = 0
            r3 = 1
            r6.<init>(r2, r3, r1)
            int r1 = r5.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r4 = r5.node
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = r0.getNode$runtime_release()
            java.lang.Object r0 = r4.mutableRetainAll(r0, r2, r6, r5)
            int r6 = r6.getCount()
            if (r6 != 0) goto L3e
            r5.clear()
            goto L4c
        L3e:
            if (r6 == r1) goto L4c
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode) r0
            r5.node = r0
            r5.setSize(r6)
        L4c:
            int r6 = r5.size()
            if (r1 == r6) goto L53
            r2 = r3
        L53:
            return r2
        L54:
            boolean r6 = super.retainAll(r6)
            return r6
    }

    public void setSize(int r1) {
            r0 = this;
            r0.size = r1
            int r1 = r0.modCount
            int r1 = r1 + 1
            r0.modCount = r1
            return
    }
}
