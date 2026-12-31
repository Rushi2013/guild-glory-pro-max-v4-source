package androidx.collection;
/* compiled from: LongSparseArray.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0000\u001a.\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u0005H\u0080\b\u001a!\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0080\b\u001a&\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u0005H\u0080\b\u001a(\u0010\u0017\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0080\b¢\u0006\u0002\u0010\u0018\u001a.\u0010\u0017\u001a\u0002H\f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u001a\u001a:\u0010\u001b\u001a\u0002H\u0004\"\n\b\u0000\u0010\u0004*\u0004\u0018\u0001H\f\"\u0004\b\u0001\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u0002H\u0004H\u0080\b¢\u0006\u0002\u0010\u001a\u001a!\u0010\u001c\u001a\u00020\u0003\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0080\b\u001a&\u0010\u001d\u001a\u00020\u0003\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u001e\u001a\u0019\u0010\u001f\u001a\u00020\u0013\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u0005H\u0080\b\u001a!\u0010 \u001a\u00020\u000e\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010!\u001a\u00020\u0003H\u0080\b\u001a.\u0010\"\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u0010\u001a)\u0010#\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\f0\u0005H\u0080\b\u001a0\u0010%\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u001a\u001a!\u0010&\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0080\b\u001a.\u0010&\u001a\u00020\u0013\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010'\u001a!\u0010(\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010!\u001a\u00020\u0003H\u0080\b\u001a0\u0010)\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010\u001a\u001a6\u0010)\u001a\u00020\u0013\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010*\u001a\u0002H\f2\u0006\u0010+\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010,\u001a.\u0010-\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u0002H\fH\u0080\b¢\u0006\u0002\u0010.\u001a\u0019\u0010/\u001a\u00020\u0003\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u0005H\u0080\b\u001a\u0019\u00100\u001a\u000201\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u0005H\u0080\b\u001a&\u00102\u001a\u0002H\f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010!\u001a\u00020\u0003H\u0080\b¢\u0006\u0002\u00103\u001a!\u00104\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0086\n\u001aT\u00105\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u000526\u00106\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(\r\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b07H\u0086\bø\u0001\u0000\u001a.\u0010:\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u0002H\u0004H\u0086\b¢\u0006\u0002\u0010\u001a\u001a7\u0010;\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00040<H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010=\u001a\u0019\u0010>\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0086\b\u001a\u0016\u0010?\u001a\u00020@\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005\u001a-\u0010A\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0005\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u0086\u0002\u001a-\u0010B\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\u0004H\u0007¢\u0006\u0002\u0010'\u001a.\u0010C\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u0002H\u0004H\u0086\n¢\u0006\u0002\u0010\u0010\u001a\u001c\u0010D\u001a\b\u0012\u0004\u0012\u0002H\u00040E\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"(\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00058Æ\u0002¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006F"}, d2 = {"DELETED", "", "size", "", "T", "Landroidx/collection/LongSparseArray;", "getSize$annotations", "(Landroidx/collection/LongSparseArray;)V", "getSize", "(Landroidx/collection/LongSparseArray;)I", "commonAppend", "", "E", "key", "", "value", "(Landroidx/collection/LongSparseArray;JLjava/lang/Object;)V", "commonClear", "commonContainsKey", "", "commonContainsValue", "(Landroidx/collection/LongSparseArray;Ljava/lang/Object;)Z", "commonGc", "commonGet", "(Landroidx/collection/LongSparseArray;J)Ljava/lang/Object;", "defaultValue", "(Landroidx/collection/LongSparseArray;JLjava/lang/Object;)Ljava/lang/Object;", "commonGetInternal", "commonIndexOfKey", "commonIndexOfValue", "(Landroidx/collection/LongSparseArray;Ljava/lang/Object;)I", "commonIsEmpty", "commonKeyAt", "index", "commonPut", "commonPutAll", "other", "commonPutIfAbsent", "commonRemove", "(Landroidx/collection/LongSparseArray;JLjava/lang/Object;)Z", "commonRemoveAt", "commonReplace", "oldValue", "newValue", "(Landroidx/collection/LongSparseArray;JLjava/lang/Object;Ljava/lang/Object;)Z", "commonSetValueAt", "(Landroidx/collection/LongSparseArray;ILjava/lang/Object;)V", "commonSize", "commonToString", "", "commonValueAt", "(Landroidx/collection/LongSparseArray;I)Ljava/lang/Object;", "contains", "forEach", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "getOrDefault", "getOrElse", "Lkotlin/Function0;", "(Landroidx/collection/LongSparseArray;JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNotEmpty", "keyIterator", "Lkotlin/collections/LongIterator;", "plus", "remove", "set", "valueIterator", "", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LongSparseArrayKt {
    private static final java.lang.Object DELETED = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.collection.LongSparseArrayKt.DELETED = r0
            return
    }

    public static final /* synthetic */ java.lang.Object access$getDELETED$p() {
            java.lang.Object r0 = androidx.collection.LongSparseArrayKt.DELETED
            return r0
    }

    public static final <E> void commonAppend(androidx.collection.LongSparseArray<E> r9, long r10, E r12) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.size
            if (r0 == 0) goto L19
            long[] r0 = r9.keys
            int r1 = r9.size
            int r1 = r1 + (-1)
            r1 = r0[r1]
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 > 0) goto L19
            r9.put(r10, r12)
            return
        L19:
            boolean r0 = r9.garbage
            if (r0 == 0) goto L4b
            int r0 = r9.size
            long[] r1 = r9.keys
            int r1 = r1.length
            if (r0 < r1) goto L4b
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        L2d:
            if (r4 >= r0) goto L47
            r6 = r2[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L44
            if (r4 == r5) goto L42
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L42:
            int r5 = r5 + 1
        L44:
            int r4 = r4 + 1
            goto L2d
        L47:
            r9.garbage = r3
            r9.size = r5
        L4b:
            int r0 = r9.size
            long[] r1 = r9.keys
            int r1 = r1.length
            if (r0 < r1) goto L70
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
        L70:
            long[] r1 = r9.keys
            r1[r0] = r10
            java.lang.Object[] r10 = r9.values
            r10[r0] = r12
            int r0 = r0 + 1
            r9.size = r0
            return
    }

    public static final <E> void commonClear(androidx.collection.LongSparseArray<E> r5) {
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

    public static final <E> boolean commonContainsKey(androidx.collection.LongSparseArray<E> r1, long r2) {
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

    public static final <E> boolean commonContainsValue(androidx.collection.LongSparseArray<E> r1, E r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r1 = r1.indexOfValue(r2)
            if (r1 < 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public static final <E> void commonGc(androidx.collection.LongSparseArray<E> r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            if (r4 >= r0) goto L28
            r6 = r2[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L25
            if (r4 == r5) goto L23
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L23:
            int r5 = r5 + 1
        L25:
            int r4 = r4 + 1
            goto Le
        L28:
            r9.garbage = r3
            r9.size = r5
            return
    }

    public static final <E> E commonGet(androidx.collection.LongSparseArray<E> r2, long r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1f
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = access$getDELETED$p()
            if (r4 != r0) goto L1a
            goto L1f
        L1a:
            java.lang.Object[] r2 = r2.values
            r2 = r2[r3]
            goto L20
        L1f:
            r2 = 0
        L20:
            return r2
    }

    public static final <E> E commonGet(androidx.collection.LongSparseArray<E> r2, long r3, E r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1e
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = access$getDELETED$p()
            if (r4 != r0) goto L1a
            goto L1e
        L1a:
            java.lang.Object[] r2 = r2.values
            r5 = r2[r3]
        L1e:
            return r5
    }

    public static final <T extends E, E> T commonGetInternal(androidx.collection.LongSparseArray<E> r2, long r3, T r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L1e
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = access$getDELETED$p()
            if (r4 != r0) goto L1a
            goto L1e
        L1a:
            java.lang.Object[] r2 = r2.values
            r5 = r2[r3]
        L1e:
            return r5
    }

    public static final <E> int commonIndexOfKey(androidx.collection.LongSparseArray<E> r9, long r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9.garbage
            if (r0 == 0) goto L30
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        L12:
            if (r4 >= r0) goto L2c
            r6 = r2[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L29
            if (r4 == r5) goto L27
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L27:
            int r5 = r5 + 1
        L29:
            int r4 = r4 + 1
            goto L12
        L2c:
            r9.garbage = r3
            r9.size = r5
        L30:
            long[] r0 = r9.keys
            int r9 = r9.size
            int r9 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r9, r10)
            return r9
    }

    public static final <E> int commonIndexOfValue(androidx.collection.LongSparseArray<E> r9, E r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9.garbage
            r1 = 0
            if (r0 == 0) goto L30
            int r0 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r1
            r5 = r4
        L12:
            if (r4 >= r0) goto L2c
            r6 = r3[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L29
            if (r4 == r5) goto L27
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L27:
            int r5 = r5 + 1
        L29:
            int r4 = r4 + 1
            goto L12
        L2c:
            r9.garbage = r1
            r9.size = r5
        L30:
            int r0 = r9.size
        L32:
            if (r1 >= r0) goto L3e
            java.lang.Object[] r2 = r9.values
            r2 = r2[r1]
            if (r2 != r10) goto L3b
            return r1
        L3b:
            int r1 = r1 + 1
            goto L32
        L3e:
            r9 = -1
            return r9
    }

    public static final <E> boolean commonIsEmpty(androidx.collection.LongSparseArray<E> r1) {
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

    public static final <E> long commonKeyAt(androidx.collection.LongSparseArray<E> r9, int r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            if (r10 < 0) goto Le
            int r1 = r9.size
            if (r10 >= r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r0
        Lf:
            if (r1 != 0) goto L23
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L23:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L4d
            int r1 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r0
            r5 = r4
        L2f:
            if (r4 >= r1) goto L49
            r6 = r3[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L46
            if (r4 == r5) goto L44
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L44:
            int r5 = r5 + 1
        L46:
            int r4 = r4 + 1
            goto L2f
        L49:
            r9.garbage = r0
            r9.size = r5
        L4d:
            long[] r9 = r9.keys
            r0 = r9[r10]
            return r0
    }

    public static final <E> void commonPut(androidx.collection.LongSparseArray<E> r9, long r10, E r12) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            long[] r0 = r9.keys
            int r1 = r9.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r10)
            if (r0 < 0) goto L15
            java.lang.Object[] r9 = r9.values
            r9[r0] = r12
            goto Lb6
        L15:
            int r0 = ~r0
            int r1 = r9.size
            if (r0 >= r1) goto L2d
            java.lang.Object[] r1 = r9.values
            r1 = r1[r0]
            java.lang.Object r2 = access$getDELETED$p()
            if (r1 != r2) goto L2d
            long[] r1 = r9.keys
            r1[r0] = r10
            java.lang.Object[] r9 = r9.values
            r9[r0] = r12
            return
        L2d:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L68
            int r1 = r9.size
            long[] r2 = r9.keys
            int r2 = r2.length
            if (r1 < r2) goto L68
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        L41:
            if (r4 >= r0) goto L5b
            r6 = r2[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L58
            if (r4 == r5) goto L56
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L56:
            int r5 = r5 + 1
        L58:
            int r4 = r4 + 1
            goto L41
        L5b:
            r9.garbage = r3
            r9.size = r5
            long[] r0 = r9.keys
            int r1 = r9.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r10)
            int r0 = ~r0
        L68:
            int r1 = r9.size
            long[] r2 = r9.keys
            int r2 = r2.length
            if (r1 < r2) goto L8f
            int r1 = r9.size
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
        L8f:
            int r1 = r9.size
            int r1 = r1 - r0
            if (r1 == 0) goto La8
            long[] r1 = r9.keys
            long[] r2 = r9.keys
            int r3 = r0 + 1
            int r4 = r9.size
            kotlin.collections.ArraysKt.copyInto(r1, r2, r3, r0, r4)
            java.lang.Object[] r1 = r9.values
            java.lang.Object[] r2 = r9.values
            int r4 = r9.size
            kotlin.collections.ArraysKt.copyInto(r1, r2, r3, r0, r4)
        La8:
            long[] r1 = r9.keys
            r1[r0] = r10
            java.lang.Object[] r10 = r9.values
            r10[r0] = r12
            int r10 = r9.size
            int r10 = r10 + 1
            r9.size = r10
        Lb6:
            return
    }

    public static final <E> void commonPutAll(androidx.collection.LongSparseArray<E> r5, androidx.collection.LongSparseArray<? extends E> r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            long r2 = r6.keyAt(r1)
            java.lang.Object r4 = r6.valueAt(r1)
            r5.put(r2, r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
    }

    public static final <E> E commonPutIfAbsent(androidx.collection.LongSparseArray<E> r1, long r2, E r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto Le
            r1.put(r2, r4)
        Le:
            return r0
    }

    public static final <E> void commonRemove(androidx.collection.LongSparseArray<E> r2, long r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long[] r0 = r2.keys
            int r1 = r2.size
            int r3 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r0, r1, r3)
            if (r3 < 0) goto L24
            java.lang.Object[] r4 = r2.values
            r4 = r4[r3]
            java.lang.Object r0 = access$getDELETED$p()
            if (r4 == r0) goto L24
            java.lang.Object[] r4 = r2.values
            java.lang.Object r0 = access$getDELETED$p()
            r4[r3] = r0
            r3 = 1
            r2.garbage = r3
        L24:
            return
    }

    public static final <E> boolean commonRemove(androidx.collection.LongSparseArray<E> r1, long r2, E r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L1a
            java.lang.Object r3 = r1.valueAt(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r3 == 0) goto L1a
            r1.removeAt(r2)
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public static final <E> void commonRemoveAt(androidx.collection.LongSparseArray<E> r2, int r3) {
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

    public static final <E> E commonReplace(androidx.collection.LongSparseArray<E> r1, long r2, E r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L14
            java.lang.Object[] r3 = r1.values
            r3 = r3[r2]
            java.lang.Object[] r1 = r1.values
            r1[r2] = r4
            return r3
        L14:
            r1 = 0
            return r1
    }

    public static final <E> boolean commonReplace(androidx.collection.LongSparseArray<E> r1, long r2, E r4, E r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L1b
            java.lang.Object[] r3 = r1.values
            r3 = r3[r2]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L1b
            java.lang.Object[] r1 = r1.values
            r1[r2] = r5
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static final <E> void commonSetValueAt(androidx.collection.LongSparseArray<E> r9, int r10, E r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            if (r10 < 0) goto Le
            int r1 = r9.size
            if (r10 >= r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r0
        Lf:
            if (r1 != 0) goto L23
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L23:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L4d
            int r1 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r0
            r5 = r4
        L2f:
            if (r4 >= r1) goto L49
            r6 = r3[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L46
            if (r4 == r5) goto L44
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L44:
            int r5 = r5 + 1
        L46:
            int r4 = r4 + 1
            goto L2f
        L49:
            r9.garbage = r0
            r9.size = r5
        L4d:
            java.lang.Object[] r9 = r9.values
            r9[r10] = r11
            return
    }

    public static final <E> int commonSize(androidx.collection.LongSparseArray<E> r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9.garbage
            if (r0 == 0) goto L30
            int r0 = r9.size
            long[] r1 = r9.keys
            java.lang.Object[] r2 = r9.values
            r3 = 0
            r4 = r3
            r5 = r4
        L12:
            if (r4 >= r0) goto L2c
            r6 = r2[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L29
            if (r4 == r5) goto L27
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L27:
            int r5 = r5 + 1
        L29:
            int r4 = r4 + 1
            goto L12
        L2c:
            r9.garbage = r3
            r9.size = r5
        L30:
            int r9 = r9.size
            return r9
    }

    public static final <E> java.lang.String commonToString(androidx.collection.LongSparseArray<E> r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.size()
            if (r0 > 0) goto Lf
            java.lang.String r5 = "{}"
            return r5
        Lf:
            int r0 = r5.size
            int r0 = r0 * 28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r5.size
            r2 = 0
        L20:
            if (r2 >= r0) goto L47
            if (r2 <= 0) goto L29
            java.lang.String r3 = ", "
            r1.append(r3)
        L29:
            long r3 = r5.keyAt(r2)
            r1.append(r3)
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.valueAt(r2)
            if (r3 == r1) goto L3f
            r1.append(r3)
            goto L44
        L3f:
            java.lang.String r3 = "(this Map)"
            r1.append(r3)
        L44:
            int r2 = r2 + 1
            goto L20
        L47:
            r5 = 125(0x7d, float:1.75E-43)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r0 = "StringBuilder(capacity).…builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            return r5
    }

    public static final <E> E commonValueAt(androidx.collection.LongSparseArray<E> r9, int r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            if (r10 < 0) goto Le
            int r1 = r9.size
            if (r10 >= r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r0
        Lf:
            if (r1 != 0) goto L23
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L23:
            boolean r1 = r9.garbage
            if (r1 == 0) goto L4d
            int r1 = r9.size
            long[] r2 = r9.keys
            java.lang.Object[] r3 = r9.values
            r4 = r0
            r5 = r4
        L2f:
            if (r4 >= r1) goto L49
            r6 = r3[r4]
            java.lang.Object r7 = access$getDELETED$p()
            if (r6 == r7) goto L46
            if (r4 == r5) goto L44
            r7 = r2[r4]
            r2[r5] = r7
            r3[r5] = r6
            r6 = 0
            r3[r4] = r6
        L44:
            int r5 = r5 + 1
        L46:
            int r4 = r4 + 1
            goto L2f
        L49:
            r9.garbage = r0
            r9.size = r5
        L4d:
            java.lang.Object[] r9 = r9.values
            r9 = r9[r10]
            return r9
    }

    public static final <T> boolean contains(androidx.collection.LongSparseArray<T> r1, long r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r1 = r1.containsKey(r2)
            return r1
    }

    public static final <T> void forEach(androidx.collection.LongSparseArray<T> r4, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super T, kotlin.Unit> r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r4.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L23
            long r2 = r4.keyAt(r1)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r3 = r4.valueAt(r1)
            r5.invoke(r2, r3)
            int r1 = r1 + 1
            goto Lf
        L23:
            return
    }

    public static final <T> T getOrDefault(androidx.collection.LongSparseArray<T> r1, long r2, T r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.Object r1 = r1.get(r2, r4)
            return r1
    }

    public static final <T> T getOrElse(androidx.collection.LongSparseArray<T> r1, long r2, kotlin.jvm.functions.Function0<? extends T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L14
            java.lang.Object r1 = r4.invoke()
        L14:
            return r1
    }

    public static final <T> int getSize(androidx.collection.LongSparseArray<T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r1 = r1.size()
            return r1
    }

    public static /* synthetic */ void getSize$annotations(androidx.collection.LongSparseArray r0) {
            return
    }

    public static final <T> boolean isNotEmpty(androidx.collection.LongSparseArray<T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            return r1
    }

    public static final <T> kotlin.collections.LongIterator keyIterator(androidx.collection.LongSparseArray<T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.collection.LongSparseArrayKt$keyIterator$1 r0 = new androidx.collection.LongSparseArrayKt$keyIterator$1
            r0.<init>(r1)
            kotlin.collections.LongIterator r0 = (kotlin.collections.LongIterator) r0
            return r0
    }

    public static final <T> androidx.collection.LongSparseArray<T> plus(androidx.collection.LongSparseArray<T> r3, androidx.collection.LongSparseArray<T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.collection.LongSparseArray r0 = new androidx.collection.LongSparseArray
            int r1 = r3.size()
            int r2 = r4.size()
            int r1 = r1 + r2
            r0.<init>(r1)
            r0.putAll(r3)
            r0.putAll(r4)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(androidx.collection.LongSparseArray r1, long r2, java.lang.Object r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r1 = r1.remove(r2, r4)
            return r1
    }

    public static final <T> void set(androidx.collection.LongSparseArray<T> r1, long r2, T r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r1.put(r2, r4)
            return
    }

    public static final <T> java.util.Iterator<T> valueIterator(androidx.collection.LongSparseArray<T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.collection.LongSparseArrayKt$valueIterator$1 r0 = new androidx.collection.LongSparseArrayKt$valueIterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }
}
