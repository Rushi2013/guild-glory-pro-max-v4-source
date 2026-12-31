package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: SmallPersistentVector.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 (*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001(B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J#\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016J\u001d\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\u0016\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\nH\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0011\u001a\u00020\nH\u0016J\"\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020%0$H\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\nH\u0016J#\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006)"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "buffer", "", "", "([Ljava/lang/Object;)V", "[Ljava/lang/Object;", "size", "", "getSize", "()I", "add", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "element", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "index", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "addAll", "c", "", "elements", "bufferOfSize", "(I)[Ljava/lang/Object;", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "listIterator", "", "removeAll", "predicate", "Lkotlin/Function1;", "", "removeAt", "set", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SmallPersistentVector<E> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.Companion Companion = null;
    private static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector EMPTY = null;
    private final java.lang.Object[] buffer;

    /* compiled from: SmallPersistentVector.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector$Companion;", "", "()V", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "", "getEMPTY", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector getEMPTY() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.access$getEMPTY$cp()
                return r0
        }
    }

    static {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector$Companion r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.Companion = r0
            r0 = 8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.$stable = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.EMPTY = r0
            return
    }

    public SmallPersistentVector(java.lang.Object[] r2) {
            r1 = this;
            r1.<init>()
            r1.buffer = r2
            int r2 = r2.length
            r0 = 32
            if (r2 > r0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r2)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector access$getEMPTY$cp() {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.EMPTY
            return r0
    }

    private final java.lang.Object[] bufferOfSize(int r1) {
            r0 = this;
            java.lang.Object[] r1 = new java.lang.Object[r1]
            return r1
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection add(java.lang.Object r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.add(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> add(int r9, E r10) {
            r8 = this;
            int r0 = r8.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r9, r0)
            int r0 = r8.size()
            if (r9 != r0) goto L12
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = r8.add(r10)
            return r9
        L12:
            int r0 = r8.size()
            r1 = 32
            if (r0 >= r1) goto L44
            int r0 = r8.size()
            int r0 = r0 + 1
            java.lang.Object[] r0 = r8.bufferOfSize(r0)
            java.lang.Object[] r1 = r8.buffer
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r0
            r5 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object[] r1 = r8.buffer
            int r2 = r9 + 1
            int r3 = r8.size()
            kotlin.collections.ArraysKt.copyInto(r1, r0, r2, r9, r3)
            r0[r9] = r10
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r9 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r9.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r9
            return r9
        L44:
            java.lang.Object[] r0 = r8.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object[] r1 = r8.buffer
            int r2 = r9 + 1
            int r3 = r8.size()
            int r3 = r3 + (-1)
            kotlin.collections.ArraysKt.copyInto(r1, r0, r2, r9, r3)
            r0[r9] = r10
            java.lang.Object[] r9 = r8.buffer
            r10 = 31
            r9 = r9[r10]
            java.lang.Object[] r9 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.presizedBufferWith(r9)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r10 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            int r1 = r8.size()
            int r1 = r1 + 1
            r2 = 0
            r10.<init>(r0, r9, r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r10 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r10
            return r10
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> add(E r5) {
            r4 = this;
            int r0 = r4.size()
            r1 = 32
            if (r0 >= r1) goto L27
            java.lang.Object[] r0 = r4.buffer
            int r1 = r4.size()
            int r1 = r1 + 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = r4.size()
            r0[r1] = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r5.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
        L27:
            java.lang.Object[] r5 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.presizedBufferWith(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            java.lang.Object[] r1 = r4.buffer
            int r2 = r4.size()
            int r2 = r2 + 1
            r3 = 0
            r0.<init>(r1, r5, r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList, java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection addAll(java.util.Collection r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.addAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> addAll(int r9, java.util.Collection<? extends E> r10) {
            r8 = this;
            int r0 = r8.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r9, r0)
            int r0 = r8.size()
            int r1 = r10.size()
            int r0 = r0 + r1
            r1 = 32
            if (r0 > r1) goto L56
            int r0 = r8.size()
            int r1 = r10.size()
            int r0 = r0 + r1
            java.lang.Object[] r0 = r8.bufferOfSize(r0)
            java.lang.Object[] r1 = r8.buffer
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r0
            r5 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object[] r1 = r8.buffer
            int r2 = r10.size()
            int r2 = r2 + r9
            int r3 = r8.size()
            kotlin.collections.ArraysKt.copyInto(r1, r0, r2, r9, r3)
            java.util.Iterator r10 = r10.iterator()
        L3e:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r10.next()
            int r2 = r9 + 1
            r0[r9] = r1
            r9 = r2
            goto L3e
        L4e:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r9 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r9.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r9
            return r9
        L56:
            r0 = r8
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r0.builder()
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            r1.addAll(r9, r10)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = r0.build()
            return r9
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList, java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> addAll(java.util.Collection<? extends E> r5) {
            r4 = this;
            int r0 = r4.size()
            int r1 = r5.size()
            int r0 = r0 + r1
            r1 = 32
            if (r0 > r1) goto L41
            java.lang.Object[] r0 = r4.buffer
            int r1 = r4.size()
            int r2 = r5.size()
            int r1 = r1 + r2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = r4.size()
            java.util.Iterator r5 = r5.iterator()
        L29:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r5.next()
            int r3 = r1 + 1
            r0[r1] = r2
            r1 = r3
            goto L29
        L39:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r5.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
        L41:
            r0 = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r0.builder()
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            r1.addAll(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = r0.build()
            return r5
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder builder() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r1.builder()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder<E> builder() {
            r5 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder
            r1 = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r1
            java.lang.Object[] r2 = r5.buffer
            r3 = 0
            r4 = 0
            r0.<init>(r1, r4, r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder) r0
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int r2) {
            r1 = this;
            int r0 = r1.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r2, r0)
            java.lang.Object[] r0 = r1.buffer
            r2 = r0[r2]
            return r2
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            int r0 = r0.length
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int indexOf(java.lang.Object r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            int r2 = kotlin.collections.ArraysKt.indexOf(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.buffer
            int r2 = kotlin.collections.ArraysKt.lastIndexOf(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.util.ListIterator<E> listIterator(int r4) {
            r3 = this;
            int r0 = r3.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r4, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.BufferIterator r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.BufferIterator
            java.lang.Object[] r1 = r3.buffer
            int r2 = r3.size()
            r0.<init>(r1, r4, r2)
            java.util.ListIterator r0 = (java.util.ListIterator) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection removeAll(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.removeAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> removeAll(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r9) {
            r8 = this;
            java.lang.Object[] r0 = r8.buffer
            int r1 = r8.size()
            int r2 = r8.size()
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r2) goto L3a
            java.lang.Object[] r6 = r8.buffer
            r6 = r6[r4]
            java.lang.Object r7 = r9.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L30
            if (r5 != 0) goto L37
            java.lang.Object[] r0 = r8.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r5 = 1
            r1 = r4
            goto L37
        L30:
            if (r5 == 0) goto L37
            int r7 = r1 + 1
            r0[r1] = r6
            r1 = r7
        L37:
            int r4 = r4 + 1
            goto Ld
        L3a:
            int r9 = r8.size()
            if (r1 != r9) goto L44
            r9 = r8
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r9
            goto L56
        L44:
            if (r1 != 0) goto L4b
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r9 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.EMPTY
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r9
            goto L56
        L4b:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r9 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            java.lang.Object[] r0 = kotlin.collections.ArraysKt.copyOfRange(r0, r3, r1)
            r9.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r9
        L56:
            return r9
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> removeAt(int r5) {
            r4 = this;
            int r0 = r4.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r5, r0)
            int r0 = r4.size()
            r1 = 1
            if (r0 != r1) goto L13
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r5 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector.EMPTY
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
        L13:
            java.lang.Object[] r0 = r4.buffer
            int r2 = r4.size()
            int r2 = r2 - r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object[] r1 = r4.buffer
            int r2 = r5 + 1
            int r3 = r4.size()
            kotlin.collections.ArraysKt.copyInto(r1, r0, r5, r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r5.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> set(int r3, E r4) {
            r2 = this;
            int r0 = r2.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r3, r0)
            java.lang.Object[] r0 = r2.buffer
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0[r3] = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r3 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r3.<init>(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r3
            return r3
    }
}
