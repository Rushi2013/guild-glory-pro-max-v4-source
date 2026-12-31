package androidx.collection;
/* compiled from: SparseArrayCompat.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a.\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a!\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0080\b\u001a&\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u000e\u001a'\u0010\u000f\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\u0010\u001a-\u0010\u000f\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u0002H\u0004H\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0080\b\u001a&\u0010\u0014\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a!\u0010\u0017\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0080\b\u001a.\u0010\u0019\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\t\u001a)\u0010\u001a\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00040\u0005H\u0080\b\u001a0\u0010\u001c\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u0012\u001a \u0010\u001d\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a+\u0010\u001d\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0080\b\u001a!\u0010\u001e\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0080\b\u001a)\u0010\u001f\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0080\b\u001a0\u0010!\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u0012\u001a6\u0010!\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\"\u001a\u0002H\u00042\u0006\u0010#\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010$\u001a.\u0010%\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\t\u001a\u0019\u0010&\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a\u0019\u0010'\u001a\u00020(\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0080\b\u001a&\u0010)\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0080\b¢\u0006\u0002\u0010\u0010\u001a\u0018\u0010*\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0002\u001a:\u0010+\u001a\u0002H,\"\u0004\b\u0000\u0010\u0004\"\n\b\u0001\u0010,*\u0004\u0018\u0001H\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u0002H,H\u0082\b¢\u0006\u0002\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"DELETED", "", "commonAppend", "", "E", "Landroidx/collection/SparseArrayCompat;", "key", "", "value", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)V", "commonClear", "commonContainsKey", "", "commonContainsValue", "(Landroidx/collection/SparseArrayCompat;Ljava/lang/Object;)Z", "commonGet", "(Landroidx/collection/SparseArrayCompat;I)Ljava/lang/Object;", "defaultValue", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Ljava/lang/Object;", "commonIndexOfKey", "commonIndexOfValue", "(Landroidx/collection/SparseArrayCompat;Ljava/lang/Object;)I", "commonIsEmpty", "commonKeyAt", "index", "commonPut", "commonPutAll", "other", "commonPutIfAbsent", "commonRemove", "commonRemoveAt", "commonRemoveAtRange", "size", "commonReplace", "oldValue", "newValue", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;Ljava/lang/Object;)Z", "commonSetValueAt", "commonSize", "commonToString", "", "commonValueAt", "gc", "internalGet", "T", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SparseArrayCompatKt {
    private static final java.lang.Object DELETED = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.collection.SparseArrayCompatKt.DELETED = r0
            return
    }

    public static final /* synthetic */ void access$gc(androidx.collection.SparseArrayCompat r0) {
            gc(r0)
            return
    }

    public static final /* synthetic */ java.lang.Object access$getDELETED$p() {
            java.lang.Object r0 = androidx.collection.SparseArrayCompatKt.DELETED
            return r0
    }

    public static final <E> void commonAppend(androidx.collection.SparseArrayCompat<E> r4, int r5, E r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.size
            if (r0 == 0) goto L17
            int[] r0 = r4.keys
            int r1 = r4.size
            int r1 = r1 + (-1)
            r0 = r0[r1]
            if (r5 > r0) goto L17
            r4.put(r5, r6)
            return
        L17:
            boolean r0 = r4.garbage
            if (r0 == 0) goto L25
            int r0 = r4.size
            int[] r1 = r4.keys
            int r1 = r1.length
            if (r0 < r1) goto L25
            access$gc(r4)
        L25:
            int r0 = r4.size
            int[] r1 = r4.keys
            int r1 = r1.length
            if (r0 < r1) goto L4a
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
        L4a:
            int[] r1 = r4.keys
            r1[r0] = r5
            java.lang.Object[] r5 = r4.values
            r5[r0] = r6
            int r0 = r0 + 1
            r4.size = r0
            return
    }

    public static final <E> void commonClear(androidx.collection.SparseArrayCompat<E> r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.size
            java.lang.Object[] r1 = r5.values
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r0) goto L13
            r4 = 0
            r1[r3] = r4
            int r3 = r3 + 1
            goto Lb
        L13:
            r5.size = r2
            r5.garbage = r2
            return
    }

    public static final <E> boolean commonContainsKey(androidx.collection.SparseArrayCompat<E> r1, int r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r1 = r1.indexOfKey(r2)
            if (r1 < 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public static final <E> boolean commonContainsValue(androidx.collection.SparseArrayCompat<E> r4, E r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4.garbage
            if (r0 == 0) goto Lc
            access$gc(r4)
        Lc:
            int r0 = r4.size
            r1 = 0
            r2 = r1
        L10:
            if (r2 >= r0) goto L1c
            java.lang.Object[] r3 = r4.values
            r3 = r3[r2]
            if (r3 != r5) goto L19
            goto L1d
        L19:
            int r2 = r2 + 1
            goto L10
        L1c:
            r2 = -1
        L1d:
            if (r2 < 0) goto L20
            r1 = 1
        L20:
            return r1
    }

    public static final <E> E commonGet(androidx.collection.SparseArrayCompat<E> r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1d
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r0 != r1) goto L18
            goto L1d
        L18:
            java.lang.Object[] r2 = r2.values
            r2 = r2[r3]
            goto L1e
        L1d:
            r2 = 0
        L1e:
            return r2
    }

    public static final <E> E commonGet(androidx.collection.SparseArrayCompat<E> r2, int r3, E r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1c
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r0 != r1) goto L18
            goto L1c
        L18:
            java.lang.Object[] r2 = r2.values
            r4 = r2[r3]
        L1c:
            return r4
    }

    public static final <E> int commonIndexOfKey(androidx.collection.SparseArrayCompat<E> r1, int r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1.garbage
            if (r0 == 0) goto Lc
            access$gc(r1)
        Lc:
            int[] r0 = r1.keys
            int r1 = r1.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r2)
            return r1
    }

    public static final <E> int commonIndexOfValue(androidx.collection.SparseArrayCompat<E> r3, E r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r3.garbage
            if (r0 == 0) goto Lc
            access$gc(r3)
        Lc:
            int r0 = r3.size
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1b
            java.lang.Object[] r2 = r3.values
            r2 = r2[r1]
            if (r2 != r4) goto L18
            return r1
        L18:
            int r1 = r1 + 1
            goto Lf
        L1b:
            r3 = -1
            return r3
    }

    public static final <E> boolean commonIsEmpty(androidx.collection.SparseArrayCompat<E> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r1 = r1.size()
            if (r1 != 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public static final <E> int commonKeyAt(androidx.collection.SparseArrayCompat<E> r1, int r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1.garbage
            if (r0 == 0) goto Lc
            access$gc(r1)
        Lc:
            int[] r1 = r1.keys
            r1 = r1[r2]
            return r1
    }

    public static final <E> void commonPut(androidx.collection.SparseArrayCompat<E> r5, int r6, E r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int[] r0 = r5.keys
            int r1 = r5.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r6)
            if (r0 < 0) goto L15
            java.lang.Object[] r5 = r5.values
            r5[r0] = r7
            goto L92
        L15:
            int r0 = ~r0
            int r1 = r5.size
            if (r0 >= r1) goto L2d
            java.lang.Object[] r1 = r5.values
            r1 = r1[r0]
            java.lang.Object r2 = access$getDELETED$p()
            if (r1 != r2) goto L2d
            int[] r1 = r5.keys
            r1[r0] = r6
            java.lang.Object[] r5 = r5.values
            r5[r0] = r7
            return
        L2d:
            boolean r1 = r5.garbage
            if (r1 == 0) goto L44
            int r1 = r5.size
            int[] r2 = r5.keys
            int r2 = r2.length
            if (r1 < r2) goto L44
            access$gc(r5)
            int[] r0 = r5.keys
            int r1 = r5.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r6)
            int r0 = ~r0
        L44:
            int r1 = r5.size
            int[] r2 = r5.keys
            int r2 = r2.length
            if (r1 < r2) goto L6b
            int r1 = r5.size
            int r1 = r1 + 1
            int r1 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r1)
            int[] r2 = r5.keys
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r5.keys = r2
            java.lang.Object[] r2 = r5.values
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r5.values = r1
        L6b:
            int r1 = r5.size
            int r1 = r1 - r0
            if (r1 == 0) goto L84
            int[] r1 = r5.keys
            int[] r2 = r5.keys
            int r3 = r0 + 1
            int r4 = r5.size
            kotlin.collections.ArraysKt.copyInto(r1, r2, r3, r0, r4)
            java.lang.Object[] r1 = r5.values
            java.lang.Object[] r2 = r5.values
            int r4 = r5.size
            kotlin.collections.ArraysKt.copyInto(r1, r2, r3, r0, r4)
        L84:
            int[] r1 = r5.keys
            r1[r0] = r6
            java.lang.Object[] r6 = r5.values
            r6[r0] = r7
            int r6 = r5.size
            int r6 = r6 + 1
            r5.size = r6
        L92:
            return
    }

    public static final <E> void commonPutAll(androidx.collection.SparseArrayCompat<E> r9, androidx.collection.SparseArrayCompat<? extends E> r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = r10.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto Laa
            int r2 = r10.keyAt(r1)
            java.lang.Object r3 = r10.valueAt(r1)
            int[] r4 = r9.keys
            int r5 = r9.size
            int r4 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r4, r5, r2)
            if (r4 < 0) goto L29
            java.lang.Object[] r2 = r9.values
            r2[r4] = r3
            goto La6
        L29:
            int r4 = ~r4
            int r5 = r9.size
            if (r4 >= r5) goto L41
            java.lang.Object[] r5 = r9.values
            r5 = r5[r4]
            java.lang.Object r6 = access$getDELETED$p()
            if (r5 != r6) goto L41
            int[] r5 = r9.keys
            r5[r4] = r2
            java.lang.Object[] r2 = r9.values
            r2[r4] = r3
            goto La6
        L41:
            boolean r5 = r9.garbage
            if (r5 == 0) goto L58
            int r5 = r9.size
            int[] r6 = r9.keys
            int r6 = r6.length
            if (r5 < r6) goto L58
            access$gc(r9)
            int[] r4 = r9.keys
            int r5 = r9.size
            int r4 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r4, r5, r2)
            int r4 = ~r4
        L58:
            int r5 = r9.size
            int[] r6 = r9.keys
            int r6 = r6.length
            if (r5 < r6) goto L7f
            int r5 = r9.size
            int r5 = r5 + 1
            int r5 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r5)
            int[] r6 = r9.keys
            int[] r6 = java.util.Arrays.copyOf(r6, r5)
            java.lang.String r7 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            r9.keys = r6
            java.lang.Object[] r6 = r9.values
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r6, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
            r9.values = r5
        L7f:
            int r5 = r9.size
            int r5 = r5 - r4
            if (r5 == 0) goto L98
            int[] r5 = r9.keys
            int[] r6 = r9.keys
            int r7 = r4 + 1
            int r8 = r9.size
            kotlin.collections.ArraysKt.copyInto(r5, r6, r7, r4, r8)
            java.lang.Object[] r5 = r9.values
            java.lang.Object[] r6 = r9.values
            int r8 = r9.size
            kotlin.collections.ArraysKt.copyInto(r5, r6, r7, r4, r8)
        L98:
            int[] r5 = r9.keys
            r5[r4] = r2
            java.lang.Object[] r2 = r9.values
            r2[r4] = r3
            int r2 = r9.size
            int r2 = r2 + 1
            r9.size = r2
        La6:
            int r1 = r1 + 1
            goto Lf
        Laa:
            return
    }

    public static final <E> E commonPutIfAbsent(androidx.collection.SparseArrayCompat<E> r6, int r7, E r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = commonGet(r6, r7)
            if (r0 != 0) goto L98
            int[] r1 = r6.keys
            int r2 = r6.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r2, r7)
            if (r1 < 0) goto L1b
            java.lang.Object[] r6 = r6.values
            r6[r1] = r8
            goto L98
        L1b:
            int r1 = ~r1
            int r2 = r6.size
            if (r1 >= r2) goto L33
            java.lang.Object[] r2 = r6.values
            r2 = r2[r1]
            java.lang.Object r3 = access$getDELETED$p()
            if (r2 != r3) goto L33
            int[] r2 = r6.keys
            r2[r1] = r7
            java.lang.Object[] r6 = r6.values
            r6[r1] = r8
            goto L98
        L33:
            boolean r2 = r6.garbage
            if (r2 == 0) goto L4a
            int r2 = r6.size
            int[] r3 = r6.keys
            int r3 = r3.length
            if (r2 < r3) goto L4a
            access$gc(r6)
            int[] r1 = r6.keys
            int r2 = r6.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r2, r7)
            int r1 = ~r1
        L4a:
            int r2 = r6.size
            int[] r3 = r6.keys
            int r3 = r3.length
            if (r2 < r3) goto L71
            int r2 = r6.size
            int r2 = r2 + 1
            int r2 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r2)
            int[] r3 = r6.keys
            int[] r3 = java.util.Arrays.copyOf(r3, r2)
            java.lang.String r4 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r6.keys = r3
            java.lang.Object[] r3 = r6.values
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r6.values = r2
        L71:
            int r2 = r6.size
            int r2 = r2 - r1
            if (r2 == 0) goto L8a
            int[] r2 = r6.keys
            int[] r3 = r6.keys
            int r4 = r1 + 1
            int r5 = r6.size
            kotlin.collections.ArraysKt.copyInto(r2, r3, r4, r1, r5)
            java.lang.Object[] r2 = r6.values
            java.lang.Object[] r3 = r6.values
            int r5 = r6.size
            kotlin.collections.ArraysKt.copyInto(r2, r3, r4, r1, r5)
        L8a:
            int[] r2 = r6.keys
            r2[r1] = r7
            java.lang.Object[] r7 = r6.values
            r7[r1] = r8
            int r7 = r6.size
            int r7 = r7 + 1
            r6.size = r7
        L98:
            return r0
    }

    public static final <E> void commonRemove(androidx.collection.SparseArrayCompat<E> r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1e
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r0 == r1) goto L1e
            java.lang.Object[] r0 = r2.values
            r0[r3] = r1
            r3 = 1
            r2.garbage = r3
        L1e:
            return
    }

    public static final <E> boolean commonRemove(androidx.collection.SparseArrayCompat<E> r1, int r2, java.lang.Object r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L1a
            java.lang.Object r0 = r1.valueAt(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L1a
            r1.removeAt(r2)
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public static final <E> void commonRemoveAt(androidx.collection.SparseArrayCompat<E> r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = access$getDELETED$p()
            if (r0 == r1) goto L1a
            java.lang.Object[] r0 = r2.values
            java.lang.Object r1 = access$getDELETED$p()
            r0[r3] = r1
            r3 = 1
            r2.garbage = r3
        L1a:
            return
    }

    public static final <E> void commonRemoveAtRange(androidx.collection.SparseArrayCompat<E> r1, int r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r2 + r3
            int r3 = java.lang.Math.min(r3, r0)
        Lb:
            if (r2 >= r3) goto L13
            r1.removeAt(r2)
            int r2 = r2 + 1
            goto Lb
        L13:
            return
    }

    public static final <E> E commonReplace(androidx.collection.SparseArrayCompat<E> r1, int r2, E r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L14
            java.lang.Object[] r0 = r1.values
            r0 = r0[r2]
            java.lang.Object[] r1 = r1.values
            r1[r2] = r3
            return r0
        L14:
            r1 = 0
            return r1
    }

    public static final <E> boolean commonReplace(androidx.collection.SparseArrayCompat<E> r1, int r2, E r3, E r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L1b
            java.lang.Object[] r0 = r1.values
            r0 = r0[r2]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L1b
            java.lang.Object[] r1 = r1.values
            r1[r2] = r4
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static final <E> void commonSetValueAt(androidx.collection.SparseArrayCompat<E> r1, int r2, E r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1.garbage
            if (r0 == 0) goto Lc
            access$gc(r1)
        Lc:
            java.lang.Object[] r1 = r1.values
            r1[r2] = r3
            return
    }

    public static final <E> int commonSize(androidx.collection.SparseArrayCompat<E> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1.garbage
            if (r0 == 0) goto Lc
            access$gc(r1)
        Lc:
            int r1 = r1.size
            return r1
    }

    public static final <E> java.lang.String commonToString(androidx.collection.SparseArrayCompat<E> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.size()
            if (r0 > 0) goto Lf
            java.lang.String r4 = "{}"
            return r4
        Lf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r4.size
            int r1 = r1 * 28
            r0.<init>(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            int r1 = r4.size
            r2 = 0
        L20:
            if (r2 >= r1) goto L47
            if (r2 <= 0) goto L29
            java.lang.String r3 = ", "
            r0.append(r3)
        L29:
            int r3 = r4.keyAt(r2)
            r0.append(r3)
            r3 = 61
            r0.append(r3)
            java.lang.Object r3 = r4.valueAt(r2)
            if (r3 == r4) goto L3f
            r0.append(r3)
            goto L44
        L3f:
            java.lang.String r3 = "(this Map)"
            r0.append(r3)
        L44:
            int r2 = r2 + 1
            goto L20
        L47:
            r4 = 125(0x7d, float:1.75E-43)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "buffer.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            return r4
    }

    public static final <E> E commonValueAt(androidx.collection.SparseArrayCompat<E> r1, int r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1.garbage
            if (r0 == 0) goto Lc
            access$gc(r1)
        Lc:
            java.lang.Object[] r1 = r1.values
            r1 = r1[r2]
            return r1
    }

    private static final <E> void gc(androidx.collection.SparseArrayCompat<E> r8) {
            int r0 = r8.size
            int[] r1 = r8.keys
            java.lang.Object[] r2 = r8.values
            r3 = 0
            r4 = r3
            r5 = r4
        L9:
            if (r4 >= r0) goto L21
            r6 = r2[r4]
            java.lang.Object r7 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r6 == r7) goto L1e
            if (r4 == r5) goto L1c
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L1c:
            int r5 = r5 + 1
        L1e:
            int r4 = r4 + 1
            goto L9
        L21:
            r8.garbage = r3
            r8.size = r5
            return
    }

    private static final <E, T extends E> T internalGet(androidx.collection.SparseArrayCompat<E> r2, int r3, T r4) {
            int[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L17
            java.lang.Object[] r0 = r2.values
            r0 = r0[r3]
            java.lang.Object r1 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r0 != r1) goto L13
            goto L17
        L13:
            java.lang.Object[] r2 = r2.values
            r4 = r2[r3]
        L17:
            return r4
    }
}
