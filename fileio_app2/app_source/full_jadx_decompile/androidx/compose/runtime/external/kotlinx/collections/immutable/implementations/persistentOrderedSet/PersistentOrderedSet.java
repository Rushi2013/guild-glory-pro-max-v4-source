package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;
/* compiled from: PersistentOrderedSet.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 '*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001'B-\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001fJ\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0096\u0002J\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\"\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001e0%H\u0016J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet;", "E", "Lkotlin/collections/AbstractSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "firstElement", "", "lastElement", "hashMap", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/Links;", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;)V", "getFirstElement$runtime_release", "()Ljava/lang/Object;", "getHashMap$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;", "getLastElement$runtime_release", "size", "", "getSize", "()I", "add", "element", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "addAll", "elements", "", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet$Builder;", "clear", "contains", "", "(Ljava/lang/Object;)Z", "iterator", "", "remove", "removeAll", "predicate", "Lkotlin/Function1;", "retainAll", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentOrderedSet<E> extends kotlin.collections.AbstractSet<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.Companion Companion = null;
    private static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet EMPTY = null;
    private final java.lang.Object firstElement;
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> hashMap;
    private final java.lang.Object lastElement;

    /* compiled from: PersistentOrderedSet.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0001\u0010\bH\u0000¢\u0006\u0002\b\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet$Companion;", "", "()V", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet;", "", "emptyOf", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "E", "emptyOf$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.access$getEMPTY$cp()
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
                return r0
        }
    }

    static {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet$Companion r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.Companion = r0
            r0 = 8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.$stable = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r2 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap$Companion r3 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r3 = r3.emptyOf$runtime_release()
            r0.<init>(r1, r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.EMPTY = r0
            return
    }

    public PersistentOrderedSet(java.lang.Object r1, java.lang.Object r2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r3) {
            r0 = this;
            r0.<init>()
            r0.firstElement = r1
            r0.lastElement = r2
            r0.hashMap = r3
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet access$getEMPTY$cp() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.EMPTY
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
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r0 = r3.hashMap
            boolean r0 = r0.containsKey(r4)
            if (r0 == 0) goto Lc
            r4 = r3
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r4
            return r4
        Lc:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L25
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r0 = r3.hashMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links
            r1.<init>()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = r0.put(r4, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet
            r1.<init>(r4, r4, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r1
            return r1
        L25:
            java.lang.Object r0 = r3.lastElement
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r1 = r3.hashMap
            java.lang.Object r1 = r1.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links) r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r2 = r3.hashMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = r1.withNext(r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r1 = r2.put(r0, r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links
            r2.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = r1.put(r4, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet
            java.lang.Object r2 = r3.firstElement
            r1.<init>(r2, r4, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r1
            return r1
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
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder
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
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet$Companion r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = r0.emptyOf$runtime_release()
            return r0
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r0 = r1.hashMap
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    public final java.lang.Object getFirstElement$runtime_release() {
            r1 = this;
            java.lang.Object r0 = r1.firstElement
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> getHashMap$runtime_release() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r0 = r1.hashMap
            return r0
    }

    public final java.lang.Object getLastElement$runtime_release() {
            r1 = this;
            java.lang.Object r0 = r1.lastElement
            return r0
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r0 = r1.hashMap
            int r0 = r0.size()
            return r0
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator<E> iterator() {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetIterator r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetIterator
            java.lang.Object r1 = r3.firstElement
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r2 = r3.hashMap
            java.util.Map r2 = (java.util.Map) r2
            r0.<init>(r1, r2)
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
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<E> remove(E r5) {
            r4 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r0 = r4.hashMap
            java.lang.Object r0 = r0.get(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links) r0
            if (r0 != 0) goto Le
            r5 = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r5
            return r5
        Le:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<E, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links> r1 = r4.hashMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r5 = r1.remove(r5)
            boolean r1 = r0.getHasPrevious()
            if (r1 == 0) goto L3a
            r1 = r5
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r2 = r0.getPrevious()
            java.lang.Object r1 = r1.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links) r1
            java.lang.Object r2 = r0.getPrevious()
            java.lang.Object r3 = r0.getNext()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = r1.withNext(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r5 = r5.put(r2, r1)
        L3a:
            boolean r1 = r0.getHasNext()
            if (r1 == 0) goto L60
            r1 = r5
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r2 = r0.getNext()
            java.lang.Object r1 = r1.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links) r1
            java.lang.Object r2 = r0.getNext()
            java.lang.Object r3 = r0.getPrevious()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r1 = r1.withPrevious(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r5 = r5.put(r2, r1)
        L60:
            boolean r1 = r0.getHasPrevious()
            if (r1 != 0) goto L6b
            java.lang.Object r1 = r0.getNext()
            goto L6d
        L6b:
            java.lang.Object r1 = r4.firstElement
        L6d:
            boolean r2 = r0.getHasNext()
            if (r2 != 0) goto L78
            java.lang.Object r0 = r0.getPrevious()
            goto L7a
        L78:
            java.lang.Object r0 = r4.lastElement
        L7a:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet
            r2.<init>(r1, r0, r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r2
            return r2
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
