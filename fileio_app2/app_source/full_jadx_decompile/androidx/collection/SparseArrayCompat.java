package androidx.collection;
/* compiled from: SparseArrayCompat.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0017J\u0018\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0014\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0002\u0010\u001eJ\u001d\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010#J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0016J\u001d\u0010&\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0018\u0010'\u001a\u00020\u00132\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0016J\u001f\u0010)\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u001a\u0010*\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0004H\u0016J\u0018\u0010,\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u001f\u0010-\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J%\u0010-\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010.\u001a\u00028\u00002\u0006\u0010/\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00100J\u001d\u00101\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u000203H\u0016J\u0015\u00104\u001a\u00028\u00002\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\u001eR\u0012\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0004\n\u0002\u0010\u0011¨\u00065"}, d2 = {"Landroidx/collection/SparseArrayCompat;", "E", "", "initialCapacity", "", "(I)V", "garbage", "", "isEmpty", "getIsEmpty", "()Z", "keys", "", "size", "values", "", "", "[Ljava/lang/Object;", "append", "", "key", "value", "(ILjava/lang/Object;)V", "clear", "clone", "containsKey", "containsValue", "(Ljava/lang/Object;)Z", "delete", "get", "(I)Ljava/lang/Object;", "defaultValue", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOfKey", "indexOfValue", "(Ljava/lang/Object;)I", "keyAt", "index", "put", "putAll", "other", "putIfAbsent", "remove", "removeAt", "removeAtRange", "replace", "oldValue", "newValue", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "toString", "", "valueAt", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class SparseArrayCompat<E> implements java.lang.Cloneable {
    public /* synthetic */ boolean garbage;
    public /* synthetic */ int[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ java.lang.Object[] values;

    public SparseArrayCompat() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public SparseArrayCompat(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto Le
            int[] r2 = androidx.collection.internal.ContainerHelpersKt.EMPTY_INTS
            r1.keys = r2
            java.lang.Object[] r2 = androidx.collection.internal.ContainerHelpersKt.EMPTY_OBJECTS
            r1.values = r2
            goto L1a
        Le:
            int r2 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r2)
            int[] r0 = new int[r2]
            r1.keys = r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.values = r2
        L1a:
            return
    }

    public /* synthetic */ SparseArrayCompat(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 10
        L6:
            r0.<init>(r1)
            return
    }

    public void append(int r5, E r6) {
            r4 = this;
            int r0 = r4.size
            if (r0 == 0) goto L10
            int[] r1 = r4.keys
            int r2 = r0 + (-1)
            r1 = r1[r2]
            if (r5 > r1) goto L10
            r4.put(r5, r6)
            goto L4d
        L10:
            boolean r1 = r4.garbage
            if (r1 == 0) goto L1c
            int[] r1 = r4.keys
            int r1 = r1.length
            if (r0 < r1) goto L1c
            androidx.collection.SparseArrayCompatKt.access$gc(r4)
        L1c:
            int r0 = r4.size
            int[] r1 = r4.keys
            int r1 = r1.length
            if (r0 < r1) goto L41
            int r1 = r0 + 1
            int r1 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r1)
            int[] r2 = r4.keys
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r4.keys = r2
            java.lang.Object[] r2 = r4.values
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r4.values = r1
        L41:
            int[] r1 = r4.keys
            r1[r0] = r5
            java.lang.Object[] r5 = r4.values
            r5[r0] = r6
            int r0 = r0 + 1
            r4.size = r0
        L4d:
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

    public androidx.collection.SparseArrayCompat<E> clone() {
            r2 = this;
            java.lang.Object r0 = super.clone()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.collection.SparseArrayCompat r0 = (androidx.collection.SparseArrayCompat) r0
            int[] r1 = r2.keys
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            r0.keys = r1
            java.lang.Object[] r1 = r2.values
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0.values = r1
            return r0
    }

    /* renamed from: clone  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m34clone() {
            r1 = this;
            androidx.collection.SparseArrayCompat r0 = r1.clone()
            return r0
    }

    public boolean containsKey(int r1) {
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

    public boolean containsValue(E r5) {
            r4 = this;
            boolean r0 = r4.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r4)
        L7:
            int r0 = r4.size
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L17
            java.lang.Object[] r3 = r4.values
            r3 = r3[r2]
            if (r3 != r5) goto L14
            goto L18
        L14:
            int r2 = r2 + 1
            goto Lb
        L17:
            r2 = -1
        L18:
            if (r2 < 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }

    @kotlin.Deprecated(message = "Alias for remove(int).", replaceWith = @kotlin.ReplaceWith(expression = "remove(key)", imports = {}))
    public void delete(int r1) {
            r0 = this;
            r0.remove(r1)
            return
    }

    public E get(int r1) {
            r0 = this;
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.commonGet(r0, r1)
            return r1
    }

    public E get(int r1, E r2) {
            r0 = this;
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.commonGet(r0, r1, r2)
            return r1
    }

    public final boolean getIsEmpty() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            return r0
    }

    public int indexOfKey(int r3) {
            r2 = this;
            boolean r0 = r2.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r2)
        L7:
            int[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            return r3
    }

    public int indexOfValue(E r4) {
            r3 = this;
            boolean r0 = r3.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r3)
        L7:
            int r0 = r3.size
            r1 = 0
        La:
            if (r1 >= r0) goto L16
            java.lang.Object[] r2 = r3.values
            r2 = r2[r1]
            if (r2 != r4) goto L13
            goto L17
        L13:
            int r1 = r1 + 1
            goto La
        L16:
            r1 = -1
        L17:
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

    public int keyAt(int r2) {
            r1 = this;
            boolean r0 = r1.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r1)
        L7:
            int[] r0 = r1.keys
            r2 = r0[r2]
            return r2
    }

    public void put(int r5, E r6) {
            r4 = this;
            int[] r0 = r4.keys
            int r1 = r4.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r5)
            if (r0 < 0) goto L10
            java.lang.Object[] r5 = r4.values
            r5[r0] = r6
            goto L86
        L10:
            int r0 = ~r0
            int r1 = r4.size
            if (r0 >= r1) goto L28
            java.lang.Object[] r1 = r4.values
            r1 = r1[r0]
            java.lang.Object r2 = androidx.collection.SparseArrayCompatKt.access$getDELETED$p()
            if (r1 != r2) goto L28
            int[] r1 = r4.keys
            r1[r0] = r5
            java.lang.Object[] r5 = r4.values
            r5[r0] = r6
            goto L86
        L28:
            boolean r1 = r4.garbage
            if (r1 == 0) goto L3f
            int r1 = r4.size
            int[] r2 = r4.keys
            int r2 = r2.length
            if (r1 < r2) goto L3f
            androidx.collection.SparseArrayCompatKt.access$gc(r4)
            int[] r0 = r4.keys
            int r1 = r4.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r5)
            int r0 = ~r0
        L3f:
            int r1 = r4.size
            int[] r2 = r4.keys
            int r2 = r2.length
            if (r1 < r2) goto L64
            int r1 = r1 + 1
            int r1 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r1)
            int[] r2 = r4.keys
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r4.keys = r2
            java.lang.Object[] r2 = r4.values
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r4.values = r1
        L64:
            int r1 = r4.size
            int r2 = r1 - r0
            if (r2 == 0) goto L78
            int[] r2 = r4.keys
            int r3 = r0 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r2, r3, r0, r1)
            java.lang.Object[] r1 = r4.values
            int r2 = r4.size
            kotlin.collections.ArraysKt.copyInto(r1, r1, r3, r0, r2)
        L78:
            int[] r1 = r4.keys
            r1[r0] = r5
            java.lang.Object[] r5 = r4.values
            r5[r0] = r6
            int r5 = r4.size
            int r5 = r5 + 1
            r4.size = r5
        L86:
            return
    }

    public void putAll(androidx.collection.SparseArrayCompat<? extends E> r9) {
            r8 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L9e
            int r2 = r9.keyAt(r1)
            java.lang.Object r3 = r9.valueAt(r1)
            int[] r4 = r8.keys
            int r5 = r8.size
            int r4 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r4, r5, r2)
            if (r4 < 0) goto L24
            java.lang.Object[] r2 = r8.values
            r2[r4] = r3
            goto L9a
        L24:
            int r4 = ~r4
            int r5 = r8.size
            if (r4 >= r5) goto L3c
            java.lang.Object[] r5 = r8.values
            r5 = r5[r4]
            java.lang.Object r6 = androidx.collection.SparseArrayCompatKt.access$getDELETED$p()
            if (r5 != r6) goto L3c
            int[] r5 = r8.keys
            r5[r4] = r2
            java.lang.Object[] r2 = r8.values
            r2[r4] = r3
            goto L9a
        L3c:
            boolean r5 = r8.garbage
            if (r5 == 0) goto L53
            int r5 = r8.size
            int[] r6 = r8.keys
            int r6 = r6.length
            if (r5 < r6) goto L53
            androidx.collection.SparseArrayCompatKt.access$gc(r8)
            int[] r4 = r8.keys
            int r5 = r8.size
            int r4 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r4, r5, r2)
            int r4 = ~r4
        L53:
            int r5 = r8.size
            int[] r6 = r8.keys
            int r6 = r6.length
            if (r5 < r6) goto L78
            int r5 = r5 + 1
            int r5 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r5)
            int[] r6 = r8.keys
            int[] r6 = java.util.Arrays.copyOf(r6, r5)
            java.lang.String r7 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            r8.keys = r6
            java.lang.Object[] r6 = r8.values
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r6, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
            r8.values = r5
        L78:
            int r5 = r8.size
            int r6 = r5 - r4
            if (r6 == 0) goto L8c
            int[] r6 = r8.keys
            int r7 = r4 + 1
            kotlin.collections.ArraysKt.copyInto(r6, r6, r7, r4, r5)
            java.lang.Object[] r5 = r8.values
            int r6 = r8.size
            kotlin.collections.ArraysKt.copyInto(r5, r5, r7, r4, r6)
        L8c:
            int[] r5 = r8.keys
            r5[r4] = r2
            java.lang.Object[] r2 = r8.values
            r2[r4] = r3
            int r2 = r8.size
            int r2 = r2 + 1
            r8.size = r2
        L9a:
            int r1 = r1 + 1
            goto La
        L9e:
            return
    }

    public E putIfAbsent(int r6, E r7) {
            r5 = this;
            java.lang.Object r0 = androidx.collection.SparseArrayCompatKt.commonGet(r5, r6)
            if (r0 != 0) goto L8c
            int[] r1 = r5.keys
            int r2 = r5.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r2, r6)
            if (r1 < 0) goto L16
            java.lang.Object[] r6 = r5.values
            r6[r1] = r7
            goto L8c
        L16:
            int r1 = ~r1
            int r2 = r5.size
            if (r1 >= r2) goto L2e
            java.lang.Object[] r2 = r5.values
            r2 = r2[r1]
            java.lang.Object r3 = androidx.collection.SparseArrayCompatKt.access$getDELETED$p()
            if (r2 != r3) goto L2e
            int[] r2 = r5.keys
            r2[r1] = r6
            java.lang.Object[] r6 = r5.values
            r6[r1] = r7
            goto L8c
        L2e:
            boolean r2 = r5.garbage
            if (r2 == 0) goto L45
            int r2 = r5.size
            int[] r3 = r5.keys
            int r3 = r3.length
            if (r2 < r3) goto L45
            androidx.collection.SparseArrayCompatKt.access$gc(r5)
            int[] r1 = r5.keys
            int r2 = r5.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r2, r6)
            int r1 = ~r1
        L45:
            int r2 = r5.size
            int[] r3 = r5.keys
            int r3 = r3.length
            if (r2 < r3) goto L6a
            int r2 = r2 + 1
            int r2 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r2)
            int[] r3 = r5.keys
            int[] r3 = java.util.Arrays.copyOf(r3, r2)
            java.lang.String r4 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r5.keys = r3
            java.lang.Object[] r3 = r5.values
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r5.values = r2
        L6a:
            int r2 = r5.size
            int r3 = r2 - r1
            if (r3 == 0) goto L7e
            int[] r3 = r5.keys
            int r4 = r1 + 1
            kotlin.collections.ArraysKt.copyInto(r3, r3, r4, r1, r2)
            java.lang.Object[] r2 = r5.values
            int r3 = r5.size
            kotlin.collections.ArraysKt.copyInto(r2, r2, r4, r1, r3)
        L7e:
            int[] r2 = r5.keys
            r2[r1] = r6
            java.lang.Object[] r6 = r5.values
            r6[r1] = r7
            int r6 = r5.size
            int r6 = r6 + 1
            r5.size = r6
        L8c:
            return r0
    }

    public void remove(int r1) {
            r0 = this;
            androidx.collection.SparseArrayCompatKt.commonRemove(r0, r1)
            return
    }

    public boolean remove(int r2, java.lang.Object r3) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.valueAt(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L15
            r1.removeAt(r2)
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            return r2
    }

    public void removeAt(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.access$getDELETED$p()
            if (r0 == r1) goto L15
            java.lang.Object[] r0 = r2.values
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.access$getDELETED$p()
            r0[r3] = r1
            r3 = 1
            r2.garbage = r3
        L15:
            return
    }

    public void removeAtRange(int r2, int r3) {
            r1 = this;
            int r0 = r2 + r3
            int r3 = java.lang.Math.min(r3, r0)
        L6:
            if (r2 >= r3) goto Le
            r1.removeAt(r2)
            int r2 = r2 + 1
            goto L6
        Le:
            return
    }

    public E replace(int r3, E r4) {
            r2 = this;
            int r3 = r2.indexOfKey(r3)
            if (r3 < 0) goto Ld
            java.lang.Object[] r0 = r2.values
            r1 = r0[r3]
            r0[r3] = r4
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public boolean replace(int r2, E r3, E r4) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L16
            java.lang.Object[] r0 = r1.values
            r0 = r0[r2]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L16
            java.lang.Object[] r3 = r1.values
            r3[r2] = r4
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    public void setValueAt(int r2, E r3) {
            r1 = this;
            boolean r0 = r1.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r1)
        L7:
            java.lang.Object[] r0 = r1.values
            r0[r2] = r3
            return
    }

    public int size() {
            r1 = this;
            boolean r0 = r1.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r1)
        L7:
            int r0 = r1.size
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.size()
            if (r0 > 0) goto La
            java.lang.String r0 = "{}"
            goto L50
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r4.size
            int r1 = r1 * 28
            r0.<init>(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            int r1 = r4.size
            r2 = 0
        L1b:
            if (r2 >= r1) goto L42
            if (r2 <= 0) goto L24
            java.lang.String r3 = ", "
            r0.append(r3)
        L24:
            int r3 = r4.keyAt(r2)
            r0.append(r3)
            r3 = 61
            r0.append(r3)
            java.lang.Object r3 = r4.valueAt(r2)
            if (r3 == r4) goto L3a
            r0.append(r3)
            goto L3f
        L3a:
            java.lang.String r3 = "(this Map)"
            r0.append(r3)
        L3f:
            int r2 = r2 + 1
            goto L1b
        L42:
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "buffer.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L50:
            return r0
    }

    public E valueAt(int r2) {
            r1 = this;
            boolean r0 = r1.garbage
            if (r0 == 0) goto L7
            androidx.collection.SparseArrayCompatKt.access$gc(r1)
        L7:
            java.lang.Object[] r0 = r1.values
            r2 = r0[r2]
            return r2
    }
}
