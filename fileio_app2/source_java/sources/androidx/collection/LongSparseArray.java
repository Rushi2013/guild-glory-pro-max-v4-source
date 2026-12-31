package androidx.collection;
/* compiled from: LongSparseArray.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001d\u0010%\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0018\u0010&\u001a\u00020\u00102\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0016J\u001f\u0010(\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010)\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001d\u0010)\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001f\u0010,\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ%\u0010,\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\u001d\u00100\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u000203H\u0016J\u0015\u00104\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0002\u00105R\u0012\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u00066"}, d2 = {"Landroidx/collection/LongSparseArray;", "E", "", "initialCapacity", "", "(I)V", "garbage", "", "keys", "", "size", "values", "", "", "[Ljava/lang/Object;", "append", "", "key", "", "value", "(JLjava/lang/Object;)V", "clear", "clone", "containsKey", "containsValue", "(Ljava/lang/Object;)Z", "delete", "get", "(J)Ljava/lang/Object;", "defaultValue", "(JLjava/lang/Object;)Ljava/lang/Object;", "indexOfKey", "indexOfValue", "(Ljava/lang/Object;)I", "isEmpty", "keyAt", "index", "put", "putAll", "other", "putIfAbsent", "remove", "(JLjava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(JLjava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "(ILjava/lang/Object;)V", "toString", "", "valueAt", "(I)Ljava/lang/Object;", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class LongSparseArray<E> implements java.lang.Cloneable {
    public /* synthetic */ boolean garbage;
    public /* synthetic */ long[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ java.lang.Object[] values;

    public LongSparseArray() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public LongSparseArray(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto Le
            long[] r2 = androidx.collection.internal.ContainerHelpersKt.EMPTY_LONGS
            r1.keys = r2
            java.lang.Object[] r2 = androidx.collection.internal.ContainerHelpersKt.EMPTY_OBJECTS
            r1.values = r2
            goto L1a
        Le:
            int r2 = androidx.collection.internal.ContainerHelpersKt.idealLongArraySize(r2)
            long[] r0 = new long[r2]
            r1.keys = r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.values = r2
        L1a:
            return
    }

    public /* synthetic */ LongSparseArray(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 10
        L6:
            r0.<init>(r1)
            return
    }

    public void append(long r10, E r12) {
            r9 = this;
            int r0 = r9.size
            if (r0 == 0) goto L12
            long[] r1 = r9.keys
            int r2 = r0 + (-1)
            r2 = r1[r2]
            int r1 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r1 > 0) goto L12
            r9.put(r10, r12)
            goto L6f
        L12:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L3e
            long[] r1 = r9.keys
            int r2 = r1.length
            if (r0 < r2) goto L3e
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        L20:
            if (r4 >= r0) goto L3a
            r6 = r2[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L37
            if (r4 == r5) goto L35
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L35:
            int r5 = r5 + 1
        L37:
            int r4 = r4 + 1
            goto L20
        L3a:
            r9.garbage = r3
            r9.size = r5
        L3e:
            int r0 = r9.size
            long[] r1 = r9.keys
            int r1 = r1.length
            if (r0 < r1) goto L63
            int r1 = r0 + 1
            int r1 = androidx.collection.internal.ContainerHelpersKt.idealLongArraySize(r1)
            long[] r2 = r9.keys
            long[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r9.keys = r2
            java.lang.Object[] r2 = r9.values
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r9.values = r1
        L63:
            long[] r1 = r9.keys
            r1[r0] = r10
            java.lang.Object[] r10 = r9.values
            r10[r0] = r12
            int r0 = r0 + 1
            r9.size = r0
        L6f:
            return
    }

    public void clear() {
            r5 = this;
            int r0 = r5.size
            java.lang.Object[] r1 = r5.values
            r2 = 0
            r3 = r2
        L6:
            if (r3 >= r0) goto Le
            r4 = 0
            r1[r3] = r4
            int r3 = r3 + 1
            goto L6
        Le:
            r5.size = r2
            r5.garbage = r2
            return
    }

    public androidx.collection.LongSparseArray<E> clone() {
            r2 = this;
            java.lang.Object r0 = super.clone()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.collection.LongSparseArray r0 = (androidx.collection.LongSparseArray) r0
            long[] r1 = r2.keys
            java.lang.Object r1 = r1.clone()
            long[] r1 = (long[]) r1
            r0.keys = r1
            java.lang.Object[] r1 = r2.values
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0.values = r1
            return r0
    }

    /* renamed from: clone  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m33clone() {
            r1 = this;
            androidx.collection.LongSparseArray r0 = r1.clone()
            return r0
    }

    public boolean containsKey(long r1) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public boolean containsValue(E r1) {
            r0 = this;
            int r1 = r0.indexOfValue(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    @kotlin.Deprecated(message = "Alias for `remove(key)`.", replaceWith = @kotlin.ReplaceWith(expression = "remove(key)", imports = {}))
    public void delete(long r3) {
            r2 = this;
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1f
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r4 == r0) goto L1f
            java.lang.Object[] r4 = r2.values
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            r4[r3] = r0
            r3 = 1
            r2.garbage = r3
        L1f:
            return
    }

    public E get(long r3) {
            r2 = this;
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1a
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r4 != r0) goto L15
            goto L1a
        L15:
            java.lang.Object[] r4 = r2.values
            r3 = r4[r3]
            goto L1b
        L1a:
            r3 = 0
        L1b:
            return r3
    }

    public E get(long r3, E r5) {
            r2 = this;
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L19
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r4 != r0) goto L15
            goto L19
        L15:
            java.lang.Object[] r4 = r2.values
            r5 = r4[r3]
        L19:
            return r5
    }

    public int indexOfKey(long r10) {
            r9 = this;
            boolean r0 = r9.garbage
            if (r0 == 0) goto L2b
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r0) goto L27
            r6 = r2[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L24
            if (r4 == r5) goto L22
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L22:
            int r5 = r5 + 1
        L24:
            int r4 = r4 + 1
            goto Ld
        L27:
            r9.garbage = r3
            r9.size = r5
        L2b:
            long[] r0 = r9.keys
            int r1 = r9.size
            int r10 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r10)
            return r10
    }

    public int indexOfValue(E r10) {
            r9 = this;
            boolean r0 = r9.garbage
            r1 = 0
            if (r0 == 0) goto L2b
            int r0 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r1
            r5 = r4
        Ld:
            if (r4 >= r0) goto L27
            r6 = r3[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L24
            if (r4 == r5) goto L22
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L22:
            int r5 = r5 + 1
        L24:
            int r4 = r4 + 1
            goto Ld
        L27:
            r9.garbage = r1
            r9.size = r5
        L2b:
            int r0 = r9.size
        L2d:
            if (r1 >= r0) goto L39
            java.lang.Object[] r2 = r9.values
            r2 = r2[r1]
            if (r2 != r10) goto L36
            goto L3a
        L36:
            int r1 = r1 + 1
            goto L2d
        L39:
            r1 = -1
        L3a:
            return r1
    }

    public boolean isEmpty() {
            r1 = this;
            int r0 = r1.size()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public long keyAt(int r10) {
            r9 = this;
            r0 = 0
            if (r10 < 0) goto L9
            int r1 = r9.size
            if (r10 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            if (r1 != 0) goto L1e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L1e:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L48
            int r1 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r0
            r5 = r4
        L2a:
            if (r4 >= r1) goto L44
            r6 = r3[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L41
            if (r4 == r5) goto L3f
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L3f:
            int r5 = r5 + 1
        L41:
            int r4 = r4 + 1
            goto L2a
        L44:
            r9.garbage = r0
            r9.size = r5
        L48:
            long[] r0 = r9.keys
            r1 = r0[r10]
            return r1
    }

    public void put(long r10, E r12) {
            r9 = this;
            long[] r0 = r9.keys
            int r1 = r9.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r10)
            if (r0 < 0) goto L10
            java.lang.Object[] r10 = r9.values
            r10[r0] = r12
            goto La5
        L10:
            int r0 = ~r0
            int r1 = r9.size
            if (r0 >= r1) goto L29
            java.lang.Object[] r1 = r9.values
            r1 = r1[r0]
            java.lang.Object r2 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r1 != r2) goto L29
            long[] r1 = r9.keys
            r1[r0] = r10
            java.lang.Object[] r10 = r9.values
            r10[r0] = r12
            goto La5
        L29:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L5e
            int r1 = r9.size
            long[] r2 = r9.keys
            int r3 = r2.length
            if (r1 < r3) goto L5e
            java.lang.Object[] r0 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        L39:
            if (r4 >= r1) goto L53
            r6 = r0[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L50
            if (r4 == r5) goto L4e
            r7 = r2[r4]
            r2[r5] = r7
            r0[r5] = r6
            r6 = 0
            r0[r4] = r6
        L4e:
            int r5 = r5 + 1
        L50:
            int r4 = r4 + 1
            goto L39
        L53:
            r9.garbage = r3
            r9.size = r5
            long[] r0 = r9.keys
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r5, r10)
            int r0 = ~r0
        L5e:
            int r1 = r9.size
            long[] r2 = r9.keys
            int r2 = r2.length
            if (r1 < r2) goto L83
            int r1 = r1 + 1
            int r1 = androidx.collection.internal.ContainerHelpersKt.idealLongArraySize(r1)
            long[] r2 = r9.keys
            long[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r9.keys = r2
            java.lang.Object[] r2 = r9.values
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r9.values = r1
        L83:
            int r1 = r9.size
            int r2 = r1 - r0
            if (r2 == 0) goto L97
            long[] r2 = r9.keys
            int r3 = r0 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r2, r3, r0, r1)
            java.lang.Object[] r1 = r9.values
            int r2 = r9.size
            kotlin.collections.ArraysKt.copyInto(r1, r1, r3, r0, r2)
        L97:
            long[] r1 = r9.keys
            r1[r0] = r10
            java.lang.Object[] r10 = r9.values
            r10[r0] = r12
            int r10 = r9.size
            int r10 = r10 + 1
            r9.size = r10
        La5:
            return
    }

    public void putAll(androidx.collection.LongSparseArray<? extends E> r6) {
            r5 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L1a
            long r2 = r6.keyAt(r1)
            java.lang.Object r4 = r6.valueAt(r1)
            r5.put(r2, r4)
            int r1 = r1 + 1
            goto La
        L1a:
            return
    }

    public E putIfAbsent(long r2, E r4) {
            r1 = this;
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto L9
            r1.put(r2, r4)
        L9:
            return r0
    }

    public void remove(long r3) {
            r2 = this;
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1f
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r4 == r0) goto L1f
            java.lang.Object[] r4 = r2.values
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            r4[r3] = r0
            r3 = 1
            r2.garbage = r3
        L1f:
            return
    }

    public boolean remove(long r1, E r3) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto L15
            java.lang.Object r2 = r0.valueAt(r1)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r2 == 0) goto L15
            r0.removeAt(r1)
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            return r1
    }

    public void removeAt(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r0 == r1) goto L15
            java.lang.Object[] r0 = r2.values
            java.lang.Object r1 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            r0[r3] = r1
            r3 = 1
            r2.garbage = r3
        L15:
            return
    }

    public E replace(long r2, E r4) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto Ld
            java.lang.Object[] r3 = r1.values
            r0 = r3[r2]
            r3[r2] = r4
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public boolean replace(long r1, E r3, E r4) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto L16
            java.lang.Object[] r2 = r0.values
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L16
            java.lang.Object[] r2 = r0.values
            r2[r1] = r4
            r1 = 1
            goto L17
        L16:
            r1 = 0
        L17:
            return r1
    }

    public void setValueAt(int r10, E r11) {
            r9 = this;
            r0 = 0
            if (r10 < 0) goto L9
            int r1 = r9.size
            if (r10 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            if (r1 != 0) goto L1e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L1e:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L48
            int r1 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r0
            r5 = r4
        L2a:
            if (r4 >= r1) goto L44
            r6 = r3[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L41
            if (r4 == r5) goto L3f
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L3f:
            int r5 = r5 + 1
        L41:
            int r4 = r4 + 1
            goto L2a
        L44:
            r9.garbage = r0
            r9.size = r5
        L48:
            java.lang.Object[] r0 = r9.values
            r0[r10] = r11
            return
    }

    public int size() {
            r9 = this;
            boolean r0 = r9.garbage
            if (r0 == 0) goto L2b
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r0) goto L27
            r6 = r2[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L24
            if (r4 == r5) goto L22
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L22:
            int r5 = r5 + 1
        L24:
            int r4 = r4 + 1
            goto Ld
        L27:
            r9.garbage = r3
            r9.size = r5
        L2b:
            int r0 = r9.size
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            int r0 = r5.size()
            if (r0 > 0) goto La
            java.lang.String r0 = "{}"
            goto L50
        La:
            int r0 = r5.size
            int r0 = r0 * 28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r5.size
            r2 = 0
        L1b:
            if (r2 >= r0) goto L42
            if (r2 <= 0) goto L24
            java.lang.String r3 = ", "
            r1.append(r3)
        L24:
            long r3 = r5.keyAt(r2)
            r1.append(r3)
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.valueAt(r2)
            if (r3 == r1) goto L3a
            r1.append(r3)
            goto L3f
        L3a:
            java.lang.String r3 = "(this Map)"
            r1.append(r3)
        L3f:
            int r2 = r2 + 1
            goto L1b
        L42:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L50:
            return r0
    }

    public E valueAt(int r10) {
            r9 = this;
            r0 = 0
            if (r10 < 0) goto L9
            int r1 = r9.size
            if (r10 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            if (r1 != 0) goto L1e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L1e:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L48
            int r1 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r0
            r5 = r4
        L2a:
            if (r4 >= r1) goto L44
            r6 = r3[r4]
            java.lang.Object r7 = androidx.collection.LongSparseArrayKt.access$getDELETED$p()
            if (r6 == r7) goto L41
            if (r4 == r5) goto L3f
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L3f:
            int r5 = r5 + 1
        L41:
            int r4 = r4 + 1
            goto L2a
        L44:
            r9.garbage = r0
            r9.size = r5
        L48:
            java.lang.Object[] r0 = r9.values
            r10 = r0[r10]
            return r10
    }
}
