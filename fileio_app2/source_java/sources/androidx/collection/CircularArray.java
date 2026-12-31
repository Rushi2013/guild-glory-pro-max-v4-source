package androidx.collection;
/* compiled from: CircularArray.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0016\u001a\u00020\u0012J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0016\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u000b\u0010\u001d\u001a\u00028\u0000¢\u0006\u0002\u0010\fJ\u000b\u0010\u001e\u001a\u00028\u0000¢\u0006\u0002\u0010\fJ\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0004J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\n\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/collection/CircularArray;", "E", "", "minCapacity", "", "(I)V", "capacityBitmask", "elements", "", "[Ljava/lang/Object;", "first", "getFirst", "()Ljava/lang/Object;", "head", "last", "getLast", "tail", "addFirst", "", "element", "(Ljava/lang/Object;)V", "addLast", "clear", "doubleCapacity", "get", "index", "(I)Ljava/lang/Object;", "isEmpty", "", "popFirst", "popLast", "removeFromEnd", "count", "removeFromStart", "size", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CircularArray<E> {
    private int capacityBitmask;
    private E[] elements;
    private int head;
    private int tail;

    public CircularArray() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public CircularArray(int r4) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r1 = 1
            if (r4 < r1) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            if (r2 != 0) goto L11
            java.lang.String r2 = "capacity must be >= 1"
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r2)
        L11:
            r2 = 1073741824(0x40000000, float:2.0)
            if (r4 > r2) goto L16
            r0 = r1
        L16:
            if (r0 != 0) goto L1d
            java.lang.String r0 = "capacity must be <= 2^30"
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r0)
        L1d:
            int r0 = java.lang.Integer.bitCount(r4)
            if (r0 == r1) goto L2a
            int r4 = r4 + (-1)
            int r4 = java.lang.Integer.highestOneBit(r4)
            int r4 = r4 << r1
        L2a:
            int r0 = r4 + (-1)
            r3.capacityBitmask = r0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r3.elements = r4
            return
    }

    public /* synthetic */ CircularArray(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 8
        L6:
            r0.<init>(r1)
            return
    }

    private final void doubleCapacity() {
            r7 = this;
            E[] r0 = r7.elements
            int r1 = r0.length
            int r2 = r7.head
            int r3 = r1 - r2
            int r4 = r1 << 1
            if (r4 < 0) goto L23
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r6 = 0
            kotlin.collections.ArraysKt.copyInto(r0, r5, r6, r2, r1)
            E[] r0 = r7.elements
            int r2 = r7.head
            kotlin.collections.ArraysKt.copyInto(r0, r5, r3, r6, r2)
            r7.elements = r5
            r7.head = r6
            r7.tail = r1
            int r4 = r4 + (-1)
            r7.capacityBitmask = r4
            return
        L23:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Max array capacity exceeded"
            r0.<init>(r1)
            throw r0
    }

    public final void addFirst(E r3) {
            r2 = this;
            int r0 = r2.head
            int r0 = r0 + (-1)
            int r1 = r2.capacityBitmask
            r0 = r0 & r1
            r2.head = r0
            E[] r1 = r2.elements
            r1[r0] = r3
            int r3 = r2.tail
            if (r0 != r3) goto L14
            r2.doubleCapacity()
        L14:
            return
    }

    public final void addLast(E r3) {
            r2 = this;
            E[] r0 = r2.elements
            int r1 = r2.tail
            r0[r1] = r3
            int r1 = r1 + 1
            int r3 = r2.capacityBitmask
            r3 = r3 & r1
            r2.tail = r3
            int r0 = r2.head
            if (r3 != r0) goto L14
            r2.doubleCapacity()
        L14:
            return
    }

    public final void clear() {
            r1 = this;
            int r0 = r1.size()
            r1.removeFromStart(r0)
            return
    }

    public final E get(int r3) {
            r2 = this;
            if (r3 < 0) goto L16
            int r0 = r2.size()
            if (r3 >= r0) goto L16
            E[] r0 = r2.elements
            int r1 = r2.head
            int r1 = r1 + r3
            int r3 = r2.capacityBitmask
            r3 = r3 & r1
            r3 = r0[r3]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            return r3
        L16:
            androidx.collection.CollectionPlatformUtils r3 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
            r3.<init>()
            java.lang.IndexOutOfBoundsException r3 = (java.lang.IndexOutOfBoundsException) r3
            throw r3
    }

    public final E getFirst() {
            r2 = this;
            int r0 = r2.head
            int r1 = r2.tail
            if (r0 == r1) goto Le
            E[] r1 = r2.elements
            r0 = r1[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        Le:
            androidx.collection.CollectionPlatformUtils r0 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            r0.<init>()
            java.lang.IndexOutOfBoundsException r0 = (java.lang.IndexOutOfBoundsException) r0
            throw r0
    }

    public final E getLast() {
            r3 = this;
            int r0 = r3.head
            int r1 = r3.tail
            if (r0 == r1) goto L13
            E[] r0 = r3.elements
            int r1 = r1 + (-1)
            int r2 = r3.capacityBitmask
            r1 = r1 & r2
            r0 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L13:
            androidx.collection.CollectionPlatformUtils r0 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            r0.<init>()
            java.lang.IndexOutOfBoundsException r0 = (java.lang.IndexOutOfBoundsException) r0
            throw r0
    }

    public final boolean isEmpty() {
            r2 = this;
            int r0 = r2.head
            int r1 = r2.tail
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final E popFirst() {
            r4 = this;
            int r0 = r4.head
            int r1 = r4.tail
            if (r0 == r1) goto L15
            E[] r1 = r4.elements
            r2 = r1[r0]
            r3 = 0
            r1[r0] = r3
            int r0 = r0 + 1
            int r1 = r4.capacityBitmask
            r0 = r0 & r1
            r4.head = r0
            return r2
        L15:
            androidx.collection.CollectionPlatformUtils r0 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            r0.<init>()
            java.lang.IndexOutOfBoundsException r0 = (java.lang.IndexOutOfBoundsException) r0
            throw r0
    }

    public final E popLast() {
            r4 = this;
            int r0 = r4.head
            int r1 = r4.tail
            if (r0 == r1) goto L15
            int r1 = r1 + (-1)
            int r0 = r4.capacityBitmask
            r0 = r0 & r1
            E[] r1 = r4.elements
            r2 = r1[r0]
            r3 = 0
            r1[r0] = r3
            r4.tail = r0
            return r2
        L15:
            androidx.collection.CollectionPlatformUtils r0 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            r0.<init>()
            java.lang.IndexOutOfBoundsException r0 = (java.lang.IndexOutOfBoundsException) r0
            throw r0
    }

    public final void removeFromEnd(int r6) {
            r5 = this;
            if (r6 > 0) goto L3
            return
        L3:
            int r0 = r5.size()
            if (r6 > r0) goto L3a
            int r0 = r5.tail
            if (r6 >= r0) goto L10
            int r1 = r0 - r6
            goto L11
        L10:
            r1 = 0
        L11:
            r2 = r1
        L12:
            r3 = 0
            if (r2 >= r0) goto L1c
            E[] r4 = r5.elements
            r4[r2] = r3
            int r2 = r2 + 1
            goto L12
        L1c:
            int r0 = r5.tail
            int r1 = r0 - r1
            int r6 = r6 - r1
            int r0 = r0 - r1
            r5.tail = r0
            if (r6 <= 0) goto L39
            E[] r0 = r5.elements
            int r0 = r0.length
            r5.tail = r0
            int r6 = r0 - r6
            r1 = r6
        L2e:
            if (r1 >= r0) goto L37
            E[] r2 = r5.elements
            r2[r1] = r3
            int r1 = r1 + 1
            goto L2e
        L37:
            r5.tail = r6
        L39:
            return
        L3a:
            androidx.collection.CollectionPlatformUtils r6 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r6 = new java.lang.ArrayIndexOutOfBoundsException
            r6.<init>()
            java.lang.IndexOutOfBoundsException r6 = (java.lang.IndexOutOfBoundsException) r6
            throw r6
    }

    public final void removeFromStart(int r5) {
            r4 = this;
            if (r5 > 0) goto L3
            return
        L3:
            int r0 = r4.size()
            if (r5 > r0) goto L37
            E[] r0 = r4.elements
            int r0 = r0.length
            int r1 = r4.head
            int r2 = r0 - r1
            if (r5 >= r2) goto L14
            int r0 = r1 + r5
        L14:
            r2 = 0
            if (r1 >= r0) goto L1e
            E[] r3 = r4.elements
            r3[r1] = r2
            int r1 = r1 + 1
            goto L14
        L1e:
            int r1 = r4.head
            int r0 = r0 - r1
            int r5 = r5 - r0
            int r1 = r1 + r0
            int r0 = r4.capacityBitmask
            r0 = r0 & r1
            r4.head = r0
            if (r5 <= 0) goto L36
            r0 = 0
        L2b:
            if (r0 >= r5) goto L34
            E[] r1 = r4.elements
            r1[r0] = r2
            int r0 = r0 + 1
            goto L2b
        L34:
            r4.head = r5
        L36:
            return
        L37:
            androidx.collection.CollectionPlatformUtils r5 = androidx.collection.CollectionPlatformUtils.INSTANCE
            java.lang.ArrayIndexOutOfBoundsException r5 = new java.lang.ArrayIndexOutOfBoundsException
            r5.<init>()
            java.lang.IndexOutOfBoundsException r5 = (java.lang.IndexOutOfBoundsException) r5
            throw r5
    }

    public final int size() {
            r2 = this;
            int r0 = r2.tail
            int r1 = r2.head
            int r0 = r0 - r1
            int r1 = r2.capacityBitmask
            r0 = r0 & r1
            return r0
    }
}
