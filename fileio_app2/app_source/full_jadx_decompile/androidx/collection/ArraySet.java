package androidx.collection;
/* compiled from: ArraySet.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010)\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001?B\u0019\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u0019\b\u0016\u0012\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0011\b\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020$2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000J\u0016\u0010#\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016J\b\u0010&\u001a\u00020$H\u0016J\u0016\u0010'\u001a\u00020 2\u0006\u0010!\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\"J\u0016\u0010(\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\fJ\u0013\u0010+\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010-\u001a\u00020\fH\u0016J\u0010\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u0012J\b\u00100\u001a\u00020 H\u0016J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0096\u0002J\u0015\u00103\u001a\u00020 2\u0006\u0010!\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J\u0016\u00104\u001a\u00020 2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000J\u0016\u00104\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016J\u0013\u00105\u001a\u00028\u00002\u0006\u00106\u001a\u00020\f¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016J\u0013\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\t¢\u0006\u0002\u0010\u0014J%\u00109\u001a\b\u0012\u0004\u0012\u0002H:0\t\"\u0004\b\u0001\u0010:2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H:0\t¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020=H\u0016J\u0013\u0010>\u001a\u00028\u00002\u0006\u00106\u001a\u00020\f¢\u0006\u0002\u00107R\u001a\u0010\u000e\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\rR$\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\tX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\nR\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010¨\u0006@"}, d2 = {"Landroidx/collection/ArraySet;", "E", "", "", "set", "(Landroidx/collection/ArraySet;)V", "", "(Ljava/util/Collection;)V", "array", "", "([Ljava/lang/Object;)V", "capacity", "", "(I)V", "_size", "get_size$collection", "()I", "set_size$collection", "", "getArray$collection", "()[Ljava/lang/Object;", "setArray$collection", "[Ljava/lang/Object;", "hashes", "", "getHashes$collection", "()[I", "setHashes$collection", "([I)V", "size", "getSize", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "", "elements", "clear", "contains", "containsAll", "ensureCapacity", "minimumCapacity", "equals", "other", "hashCode", "indexOf", "key", "isEmpty", "iterator", "", "remove", "removeAll", "removeAt", "index", "(I)Ljava/lang/Object;", "retainAll", "toArray", "T", "([Ljava/lang/Object;)[Ljava/lang/Object;", "toString", "", "valueAt", "ElementIterator", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ArraySet<E> implements java.util.Collection<E>, java.util.Set<E>, kotlin.jvm.internal.markers.KMutableCollection, kotlin.jvm.internal.markers.KMutableSet {
    private int _size;
    private java.lang.Object[] array;
    private int[] hashes;

    /* compiled from: ArraySet.jvm.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\t"}, d2 = {"Landroidx/collection/ArraySet$ElementIterator;", "Landroidx/collection/IndexBasedArrayIterator;", "(Landroidx/collection/ArraySet;)V", "elementAt", "index", "", "(I)Ljava/lang/Object;", "removeAt", "", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class ElementIterator extends androidx.collection.IndexBasedArrayIterator<E> {
        final /* synthetic */ androidx.collection.ArraySet<E> this$0;

        public ElementIterator(androidx.collection.ArraySet r1) {
                r0 = this;
                r0.this$0 = r1
                int r1 = r1.get_size$collection()
                r0.<init>(r1)
                return
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected E elementAt(int r2) {
                r1 = this;
                androidx.collection.ArraySet<E> r0 = r1.this$0
                java.lang.Object r2 = r0.valueAt(r2)
                return r2
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected void removeAt(int r2) {
                r1 = this;
                androidx.collection.ArraySet<E> r0 = r1.this$0
                r0.removeAt(r2)
                return
        }
    }

    public ArraySet() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public ArraySet(int r2) {
            r1 = this;
            r1.<init>()
            int[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_INTS
            r1.hashes = r0
            java.lang.Object[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_OBJECTS
            r1.array = r0
            if (r2 <= 0) goto L10
            androidx.collection.ArraySetKt.allocArrays(r1, r2)
        L10:
            return
    }

    public /* synthetic */ ArraySet(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public ArraySet(androidx.collection.ArraySet<? extends E> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            if (r2 == 0) goto L9
            r1.addAll(r2)
        L9:
            return
    }

    public ArraySet(java.util.Collection<? extends E> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            if (r2 == 0) goto L9
            r1.addAll(r2)
        L9:
            return
    }

    public ArraySet(E[] r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            if (r2 == 0) goto L18
            java.util.Iterator r2 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r2)
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r2.next()
            r1.add(r0)
            goto La
        L18:
            return
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r17.get_size$collection()
            r3 = 0
            if (r1 != 0) goto L11
            int r4 = androidx.collection.ArraySetKt.indexOfNull(r17)
            r5 = r3
            goto L1e
        L11:
            int r4 = r18.hashCode()
            int r5 = androidx.collection.ArraySetKt.indexOf(r0, r1, r4)
            r16 = r5
            r5 = r4
            r4 = r16
        L1e:
            if (r4 < 0) goto L22
            goto Laf
        L22:
            int r4 = ~r4
            int[] r6 = r17.getHashes$collection()
            int r6 = r6.length
            r7 = 1
            if (r2 < r6) goto L73
            r6 = 8
            if (r2 < r6) goto L33
            int r6 = r2 >> 1
            int r6 = r6 + r2
            goto L38
        L33:
            r8 = 4
            if (r2 < r8) goto L37
            goto L38
        L37:
            r6 = r8
        L38:
            int[] r8 = r17.getHashes$collection()
            java.lang.Object[] r15 = r17.getArray$collection()
            androidx.collection.ArraySetKt.allocArrays(r0, r6)
            int r6 = r17.get_size$collection()
            if (r2 != r6) goto L6d
            int[] r6 = r17.getHashes$collection()
            int r6 = r6.length
            if (r6 != 0) goto L51
            r3 = r7
        L51:
            if (r3 != 0) goto L73
            int[] r9 = r17.getHashes$collection()
            int r12 = r8.length
            r13 = 6
            r14 = 0
            r10 = 0
            r11 = 0
            kotlin.collections.ArraysKt.copyInto$default(r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object[] r10 = r17.getArray$collection()
            int r13 = r15.length
            r14 = 6
            r3 = 0
            r12 = 0
            r9 = r15
            r15 = r3
            kotlin.collections.ArraysKt.copyInto$default(r9, r10, r11, r12, r13, r14, r15)
            goto L73
        L6d:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
        L73:
            if (r4 >= r2) goto L8d
            int[] r3 = r17.getHashes$collection()
            int[] r6 = r17.getHashes$collection()
            int r8 = r4 + 1
            kotlin.collections.ArraysKt.copyInto(r3, r6, r8, r4, r2)
            java.lang.Object[] r3 = r17.getArray$collection()
            java.lang.Object[] r6 = r17.getArray$collection()
            kotlin.collections.ArraysKt.copyInto(r3, r6, r8, r4, r2)
        L8d:
            int r3 = r17.get_size$collection()
            if (r2 != r3) goto Lb0
            int[] r2 = r17.getHashes$collection()
            int r2 = r2.length
            if (r4 >= r2) goto Lb0
            int[] r2 = r17.getHashes$collection()
            r2[r4] = r5
            java.lang.Object[] r2 = r17.getArray$collection()
            r2[r4] = r1
            int r1 = r17.get_size$collection()
            int r1 = r1 + r7
            r0.set_size$collection(r1)
            r3 = r7
        Laf:
            return r3
        Lb0:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
    }

    public final void addAll(androidx.collection.ArraySet<? extends E> r9) {
            r8 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.get_size$collection()
            int r1 = r8.get_size$collection()
            int r1 = r1 + r0
            r8.ensureCapacity(r1)
            int r1 = r8.get_size$collection()
            if (r1 != 0) goto L44
            if (r0 <= 0) goto L51
            int[] r1 = r9.getHashes$collection()
            int[] r2 = r8.getHashes$collection()
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = r0
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object[] r1 = r9.getArray$collection()
            java.lang.Object[] r2 = r8.getArray$collection()
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r9 = r8.get_size$collection()
            if (r9 != 0) goto L3e
            r8.set_size$collection(r0)
            goto L51
        L3e:
            java.util.ConcurrentModificationException r9 = new java.util.ConcurrentModificationException
            r9.<init>()
            throw r9
        L44:
            r1 = 0
        L45:
            if (r1 >= r0) goto L51
            java.lang.Object r2 = r9.valueAt(r1)
            r8.add(r2)
            int r1 = r1 + 1
            goto L45
        L51:
            return
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(java.util.Collection<? extends E> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r2.get_size$collection()
            int r1 = r3.size()
            int r0 = r0 + r1
            r2.ensureCapacity(r0)
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L16:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.add(r1)
            r0 = r0 | r1
            goto L16
        L26:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
            r1 = this;
            int r0 = r1.get_size$collection()
            if (r0 == 0) goto L14
            int[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_INTS
            r1.setHashes$collection(r0)
            java.lang.Object[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_OBJECTS
            r1.setArray$collection(r0)
            r0 = 0
            r1.set_size$collection(r0)
        L14:
            int r0 = r1.get_size$collection()
            if (r0 != 0) goto L1b
            return
        L1b:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L9
            r2 = 0
            goto L1c
        L1b:
            r2 = 1
        L1c:
            return r2
    }

    public final void ensureCapacity(int r11) {
            r10 = this;
            int r0 = r10.get_size$collection()
            int[] r1 = r10.getHashes$collection()
            int r1 = r1.length
            if (r1 >= r11) goto L3a
            int[] r2 = r10.getHashes$collection()
            java.lang.Object[] r1 = r10.getArray$collection()
            androidx.collection.ArraySetKt.allocArrays(r10, r11)
            int r11 = r10.get_size$collection()
            if (r11 <= 0) goto L3a
            int[] r3 = r10.getHashes$collection()
            int r6 = r10.get_size$collection()
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            kotlin.collections.ArraysKt.copyInto$default(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object[] r4 = r10.getArray$collection()
            int r7 = r10.get_size$collection()
            r8 = 6
            r9 = 0
            r6 = 0
            r3 = r1
            kotlin.collections.ArraysKt.copyInto$default(r3, r4, r5, r6, r7, r8, r9)
        L3a:
            int r11 = r10.get_size$collection()
            if (r11 != r0) goto L41
            return
        L41:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            goto L30
        L4:
            boolean r1 = r7 instanceof java.util.Set
            r2 = 0
            if (r1 == 0) goto L2f
            int r1 = r6.size()
            r3 = r7
            java.util.Set r3 = (java.util.Set) r3
            int r3 = r3.size()
            if (r1 == r3) goto L17
            goto L2f
        L17:
            int r1 = r6.get_size$collection()     // Catch: java.lang.Throwable -> L2f
            r3 = r2
        L1c:
            if (r3 >= r1) goto L30
            java.lang.Object r4 = r6.valueAt(r3)     // Catch: java.lang.Throwable -> L2f
            r5 = r7
            java.util.Set r5 = (java.util.Set) r5     // Catch: java.lang.Throwable -> L2f
            boolean r4 = r5.contains(r4)     // Catch: java.lang.Throwable -> L2f
            if (r4 != 0) goto L2c
            goto L2f
        L2c:
            int r3 = r3 + 1
            goto L1c
        L2f:
            r0 = r2
        L30:
            return r0
    }

    public final java.lang.Object[] getArray$collection() {
            r1 = this;
            java.lang.Object[] r0 = r1.array
            return r0
    }

    public final int[] getHashes$collection() {
            r1 = this;
            int[] r0 = r1.hashes
            return r0
    }

    public int getSize() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    public final int get_size$collection() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
            r5 = this;
            int[] r0 = r5.getHashes$collection()
            int r1 = r5.get_size$collection()
            r2 = 0
            r3 = r2
        La:
            if (r2 >= r1) goto L12
            r4 = r0[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto La
        L12:
            return r3
    }

    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            if (r2 != 0) goto L7
            int r2 = androidx.collection.ArraySetKt.indexOfNull(r1)
            goto Lf
        L7:
            int r0 = r2.hashCode()
            int r2 = androidx.collection.ArraySetKt.indexOf(r1, r2, r0)
        Lf:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
            r1 = this;
            int r0 = r1.get_size$collection()
            if (r0 > 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<E> iterator() {
            r1 = this;
            androidx.collection.ArraySet$ElementIterator r0 = new androidx.collection.ArraySet$ElementIterator
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.removeAt(r1)
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public final boolean removeAll(androidx.collection.ArraySet<? extends E> r6) {
            r5 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.get_size$collection()
            int r1 = r5.get_size$collection()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r0) goto L1b
            java.lang.Object r4 = r6.valueAt(r3)
            r5.remove(r4)
            int r3 = r3 + 1
            goto Lf
        L1b:
            int r6 = r5.get_size$collection()
            if (r1 == r6) goto L22
            r2 = 1
        L22:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.remove(r1)
            r0 = r0 | r1
            goto La
        L1a:
            return r0
    }

    public final E removeAt(int r14) {
            r13 = this;
            int r0 = r13.get_size$collection()
            java.lang.Object[] r1 = r13.getArray$collection()
            r1 = r1[r14]
            r2 = 1
            if (r0 > r2) goto L12
            r13.clear()
            goto L9b
        L12:
            int r3 = r0 + (-1)
            int[] r4 = r13.getHashes$collection()
            int r4 = r4.length
            r5 = 8
            if (r4 <= r5) goto L71
            int r4 = r13.get_size$collection()
            int[] r6 = r13.getHashes$collection()
            int r6 = r6.length
            int r6 = r6 / 3
            if (r4 >= r6) goto L71
            int r4 = r13.get_size$collection()
            if (r4 <= r5) goto L3c
            int r4 = r13.get_size$collection()
            int r5 = r13.get_size$collection()
            int r2 = r5 >> 1
            int r5 = r4 + r2
        L3c:
            int[] r2 = r13.getHashes$collection()
            java.lang.Object[] r4 = r13.getArray$collection()
            androidx.collection.ArraySetKt.allocArrays(r13, r5)
            if (r14 <= 0) goto L5e
            int[] r7 = r13.getHashes$collection()
            r11 = 6
            r12 = 0
            r8 = 0
            r9 = 0
            r6 = r2
            r10 = r14
            kotlin.collections.ArraysKt.copyInto$default(r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object[] r7 = r13.getArray$collection()
            r6 = r4
            kotlin.collections.ArraysKt.copyInto$default(r6, r7, r8, r9, r10, r11, r12)
        L5e:
            if (r14 >= r3) goto L92
            int[] r5 = r13.getHashes$collection()
            int r6 = r14 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r5, r14, r6, r0)
            java.lang.Object[] r2 = r13.getArray$collection()
            kotlin.collections.ArraysKt.copyInto(r4, r2, r14, r6, r0)
            goto L92
        L71:
            if (r14 >= r3) goto L8b
            int[] r2 = r13.getHashes$collection()
            int[] r4 = r13.getHashes$collection()
            int r5 = r14 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r4, r14, r5, r0)
            java.lang.Object[] r2 = r13.getArray$collection()
            java.lang.Object[] r4 = r13.getArray$collection()
            kotlin.collections.ArraysKt.copyInto(r2, r4, r14, r5, r0)
        L8b:
            java.lang.Object[] r14 = r13.getArray$collection()
            r2 = 0
            r14[r3] = r2
        L92:
            int r14 = r13.get_size$collection()
            if (r0 != r14) goto L9c
            r13.set_size$collection(r3)
        L9b:
            return r1
        L9c:
            java.util.ConcurrentModificationException r14 = new java.util.ConcurrentModificationException
            r14.<init>()
            throw r14
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5.get_size$collection()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
        Lc:
            r3 = -1
            if (r3 >= r0) goto L25
            r3 = r6
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object[] r4 = r5.getArray$collection()
            r4 = r4[r0]
            boolean r3 = kotlin.collections.CollectionsKt.contains(r3, r4)
            if (r3 != 0) goto L22
            r5.removeAt(r0)
            r2 = r1
        L22:
            int r0 = r0 + (-1)
            goto Lc
        L25:
            return r2
    }

    public final void setArray$collection(java.lang.Object[] r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.array = r2
            return
    }

    public final void setHashes$collection(int[] r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.hashes = r2
            return
    }

    public final void set_size$collection(int r1) {
            r0 = this;
            r0._size = r1
            return
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray() {
            r3 = this;
            java.lang.Object[] r0 = r3.array
            r1 = 0
            int r2 = r3._size
            java.lang.Object[] r0 = kotlin.collections.ArraysKt.copyOfRange(r0, r1, r2)
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] r4) {
            r3 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r3._size
            java.lang.Object[] r4 = androidx.collection.ArraySetJvmUtil.resizeForToArray(r4, r0)
            java.lang.Object[] r0 = r3.array
            r1 = 0
            int r2 = r3._size
            kotlin.collections.ArraysKt.copyInto(r0, r4, r1, r1, r2)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            return r4
    }

    public java.lang.String toString() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto La
            java.lang.String r0 = "{}"
            goto L48
        La:
            int r0 = r4.get_size$collection()
            int r0 = r0 * 14
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r4.get_size$collection()
            r2 = 0
        L1f:
            if (r2 >= r0) goto L3a
            if (r2 <= 0) goto L28
            java.lang.String r3 = ", "
            r1.append(r3)
        L28:
            java.lang.Object r3 = r4.valueAt(r2)
            if (r3 == r4) goto L32
            r1.append(r3)
            goto L37
        L32:
            java.lang.String r3 = "(this Set)"
            r1.append(r3)
        L37:
            int r2 = r2 + 1
            goto L1f
        L3a:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L48:
            return r0
    }

    public final E valueAt(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.getArray$collection()
            r2 = r0[r2]
            return r2
    }
}
