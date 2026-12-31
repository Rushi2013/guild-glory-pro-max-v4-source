package androidx.collection;
/* compiled from: SimpleArrayMap.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B!\b\u0016\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0002\u0010\u0005B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0013\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00028\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ,\u0010 \u001a\u0002H!\"\n\b\u0002\u0010!*\u0004\u0018\u00018\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u0002H!H\u0082\b¢\u0006\u0002\u0010\u001fJ\b\u0010\"\u001a\u00020\u0007H\u0016J\u001d\u0010#\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0007H\u0002J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00028\u0001H\u0001¢\u0006\u0004\b*\u0010'J\b\u0010+\u001a\u00020\u0012H\u0016J\u0015\u0010,\u001a\u00028\u00002\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010.J\u001f\u0010/\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ \u00100\u001a\u00020\u00102\u0016\u0010\u0004\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016J\u001f\u00101\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ\u0017\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u001d\u00102\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00103J\u0015\u00104\u001a\u00028\u00012\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010.J\u001f\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001fJ%\u00105\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u00106\u001a\u00028\u00012\u0006\u00107\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00108J\u001d\u00109\u001a\u00028\u00012\u0006\u0010-\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010:J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010;\u001a\u00020<H\u0016J\u0015\u0010=\u001a\u00028\u00012\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010.R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Landroidx/collection/SimpleArrayMap;", "K", "V", "", "map", "(Landroidx/collection/SimpleArrayMap;)V", "capacity", "", "(I)V", "array", "", "[Ljava/lang/Object;", "hashes", "", "size", "clear", "", "containsKey", "", "key", "(Ljava/lang/Object;)Z", "containsValue", "value", "ensureCapacity", "minimumCapacity", "equals", "other", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", "defaultValue", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefaultInternal", "T", "hashCode", "indexOf", "hash", "(Ljava/lang/Object;I)I", "indexOfKey", "(Ljava/lang/Object;)I", "indexOfNull", "indexOfValue", "__restricted$indexOfValue", "isEmpty", "keyAt", "index", "(I)Ljava/lang/Object;", "put", "putAll", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "(ILjava/lang/Object;)Ljava/lang/Object;", "toString", "", "valueAt", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class SimpleArrayMap<K, V> {
    private java.lang.Object[] array;
    private int[] hashes;
    private int size;

    public SimpleArrayMap() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public SimpleArrayMap(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto L8
            int[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_INTS
            goto La
        L8:
            int[] r0 = new int[r2]
        La:
            r1.hashes = r0
            if (r2 != 0) goto L11
            java.lang.Object[] r2 = androidx.collection.internal.ContainerHelpersKt.EMPTY_OBJECTS
            goto L15
        L11:
            int r2 = r2 << 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
        L15:
            r1.array = r2
            return
    }

    public /* synthetic */ SimpleArrayMap(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public SimpleArrayMap(androidx.collection.SimpleArrayMap<? extends K, ? extends V> r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            if (r4 == 0) goto Lb
            r3.putAll(r4)
        Lb:
            return
    }

    private final <T extends V> T getOrDefaultInternal(java.lang.Object r1, T r2) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto Le
            java.lang.Object[] r2 = r0.array
            int r1 = r1 << 1
            int r1 = r1 + 1
            r2 = r2[r1]
        Le:
            return r2
    }

    private final int indexOf(K r6, int r7) {
            r5 = this;
            int r0 = r5.size
            if (r0 != 0) goto L6
            r6 = -1
            return r6
        L6:
            int[] r1 = r5.hashes
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r0, r7)
            if (r1 >= 0) goto Lf
            return r1
        Lf:
            java.lang.Object[] r2 = r5.array
            int r3 = r1 << 1
            r2 = r2[r3]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r2 == 0) goto L1c
            return r1
        L1c:
            int r2 = r1 + 1
        L1e:
            if (r2 >= r0) goto L36
            int[] r3 = r5.hashes
            r3 = r3[r2]
            if (r3 != r7) goto L36
            java.lang.Object[] r3 = r5.array
            int r4 = r2 << 1
            r3 = r3[r4]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            if (r3 == 0) goto L33
            return r2
        L33:
            int r2 = r2 + 1
            goto L1e
        L36:
            int r1 = r1 + (-1)
        L38:
            if (r1 < 0) goto L50
            int[] r0 = r5.hashes
            r0 = r0[r1]
            if (r0 != r7) goto L50
            java.lang.Object[] r0 = r5.array
            int r3 = r1 << 1
            r0 = r0[r3]
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L4d
            return r1
        L4d:
            int r1 = r1 + (-1)
            goto L38
        L50:
            int r6 = ~r2
            return r6
    }

    private final int indexOfNull() {
            r5 = this;
            int r0 = r5.size
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            int[] r1 = r5.hashes
            r2 = 0
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r0, r2)
            if (r1 >= 0) goto L10
            return r1
        L10:
            java.lang.Object[] r2 = r5.array
            int r3 = r1 << 1
            r2 = r2[r3]
            if (r2 != 0) goto L19
            return r1
        L19:
            int r2 = r1 + 1
        L1b:
            if (r2 >= r0) goto L2f
            int[] r3 = r5.hashes
            r3 = r3[r2]
            if (r3 != 0) goto L2f
            java.lang.Object[] r3 = r5.array
            int r4 = r2 << 1
            r3 = r3[r4]
            if (r3 != 0) goto L2c
            return r2
        L2c:
            int r2 = r2 + 1
            goto L1b
        L2f:
            int r1 = r1 + (-1)
        L31:
            if (r1 < 0) goto L45
            int[] r0 = r5.hashes
            r0 = r0[r1]
            if (r0 != 0) goto L45
            java.lang.Object[] r0 = r5.array
            int r3 = r1 << 1
            r0 = r0[r3]
            if (r0 != 0) goto L42
            return r1
        L42:
            int r1 = r1 + (-1)
            goto L31
        L45:
            int r0 = ~r2
            return r0
    }

    public final int __restricted$indexOfValue(V r6) {
            r5 = this;
            int r0 = r5.size
            int r0 = r0 * 2
            java.lang.Object[] r1 = r5.array
            r2 = 1
            if (r6 != 0) goto L15
            r6 = r2
        La:
            if (r6 >= r0) goto L26
            r3 = r1[r6]
            if (r3 != 0) goto L12
            int r6 = r6 >> r2
            return r6
        L12:
            int r6 = r6 + 2
            goto La
        L15:
            r3 = r2
        L16:
            if (r3 >= r0) goto L26
            r4 = r1[r3]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r4 == 0) goto L23
            int r6 = r3 >> 1
            return r6
        L23:
            int r3 = r3 + 2
            goto L16
        L26:
            r6 = -1
            return r6
    }

    public void clear() {
            r1 = this;
            int r0 = r1.size
            if (r0 <= 0) goto Lf
            int[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_INTS
            r1.hashes = r0
            java.lang.Object[] r0 = androidx.collection.internal.ContainerHelpersKt.EMPTY_OBJECTS
            r1.array = r0
            r0 = 0
            r1.size = r0
        Lf:
            int r0 = r1.size
            if (r0 > 0) goto L14
            return
        L14:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    public boolean containsKey(K r1) {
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

    public boolean containsValue(V r1) {
            r0 = this;
            int r1 = r0.__restricted$indexOfValue(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public void ensureCapacity(int r4) {
            r3 = this;
            int r0 = r3.size
            int[] r1 = r3.hashes
            int r2 = r1.length
            if (r2 >= r4) goto L1f
            int[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r3.hashes = r1
            java.lang.Object[] r1 = r3.array
            int r4 = r4 * 2
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            r3.array = r4
        L1f:
            int r4 = r3.size
            if (r4 != r0) goto L24
            return
        L24:
            java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
            r4.<init>()
            throw r4
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            r1 = 0
            boolean r2 = r8 instanceof androidx.collection.SimpleArrayMap     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L40
            int r2 = r7.size()     // Catch: java.lang.Throwable -> L7f
            r3 = r8
            androidx.collection.SimpleArrayMap r3 = (androidx.collection.SimpleArrayMap) r3     // Catch: java.lang.Throwable -> L7f
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L7f
            if (r2 == r3) goto L17
            return r1
        L17:
            androidx.collection.SimpleArrayMap r8 = (androidx.collection.SimpleArrayMap) r8     // Catch: java.lang.Throwable -> L7f
            int r2 = r7.size     // Catch: java.lang.Throwable -> L7f
            r3 = r1
        L1c:
            if (r3 >= r2) goto L3f
            java.lang.Object r4 = r7.keyAt(r3)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r5 = r7.valueAt(r3)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r6 = r8.get(r4)     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L35
            if (r6 != 0) goto L34
            boolean r4 = r8.containsKey(r4)     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L3c
        L34:
            return r1
        L35:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L3c
            return r1
        L3c:
            int r3 = r3 + 1
            goto L1c
        L3f:
            return r0
        L40:
            boolean r2 = r8 instanceof java.util.Map     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L7f
            int r2 = r7.size()     // Catch: java.lang.Throwable -> L7f
            r3 = r8
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L7f
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L7f
            if (r2 == r3) goto L52
            return r1
        L52:
            int r2 = r7.size     // Catch: java.lang.Throwable -> L7f
            r3 = r1
        L55:
            if (r3 >= r2) goto L7e
            java.lang.Object r4 = r7.keyAt(r3)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r5 = r7.valueAt(r3)     // Catch: java.lang.Throwable -> L7f
            r6 = r8
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r6 = r6.get(r4)     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L74
            if (r6 != 0) goto L73
            r5 = r8
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L7f
            boolean r4 = r5.containsKey(r4)     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L7b
        L73:
            return r1
        L74:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L7b
            return r1
        L7b:
            int r3 = r3 + 1
            goto L55
        L7e:
            return r0
        L7f:
            return r1
    }

    public V get(K r2) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto Lf
            java.lang.Object[] r0 = r1.array
            int r2 = r2 << 1
            int r2 = r2 + 1
            r2 = r0[r2]
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public V getOrDefault(java.lang.Object r1, V r2) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto Le
            java.lang.Object[] r2 = r0.array
            int r1 = r1 << 1
            int r1 = r1 + 1
            r2 = r2[r1]
        Le:
            return r2
    }

    public int hashCode() {
            r9 = this;
            int[] r0 = r9.hashes
            java.lang.Object[] r1 = r9.array
            int r2 = r9.size
            r3 = 0
            r4 = 1
            r5 = r3
            r6 = r5
        La:
            if (r5 >= r2) goto L1f
            r7 = r1[r4]
            r8 = r0[r5]
            if (r7 == 0) goto L17
            int r7 = r7.hashCode()
            goto L18
        L17:
            r7 = r3
        L18:
            r7 = r7 ^ r8
            int r6 = r6 + r7
            int r5 = r5 + 1
            int r4 = r4 + 2
            goto La
        L1f:
            return r6
    }

    public int indexOfKey(K r2) {
            r1 = this;
            if (r2 != 0) goto L7
            int r2 = r1.indexOfNull()
            goto Lf
        L7:
            int r0 = r2.hashCode()
            int r2 = r1.indexOf(r2, r0)
        Lf:
            return r2
    }

    public boolean isEmpty() {
            r1 = this;
            int r0 = r1.size
            if (r0 > 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public K keyAt(int r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 < 0) goto L9
            int r2 = r3.size
            if (r4 >= r2) goto L9
            r1 = r0
        L9:
            if (r1 != 0) goto L1d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r1)
        L1d:
            java.lang.Object[] r1 = r3.array
            int r4 = r4 << r0
            r4 = r1[r4]
            return r4
    }

    public V put(K r8, V r9) {
            r7 = this;
            int r0 = r7.size
            if (r8 == 0) goto L9
            int r1 = r8.hashCode()
            goto La
        L9:
            r1 = 0
        La:
            if (r8 == 0) goto L11
            int r2 = r7.indexOf(r8, r1)
            goto L15
        L11:
            int r2 = r7.indexOfNull()
        L15:
            if (r2 < 0) goto L22
            int r8 = r2 << 1
            int r8 = r8 + 1
            java.lang.Object[] r0 = r7.array
            r1 = r0[r8]
            r0[r8] = r9
            return r1
        L22:
            int r2 = ~r2
            int[] r3 = r7.hashes
            int r4 = r3.length
            if (r0 < r4) goto L58
            r4 = 8
            if (r0 < r4) goto L30
            int r4 = r0 >> 1
            int r4 = r4 + r0
            goto L35
        L30:
            r5 = 4
            if (r0 < r5) goto L34
            goto L35
        L34:
            r4 = r5
        L35:
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r5 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r7.hashes = r3
            java.lang.Object[] r3 = r7.array
            int r4 = r4 << 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r7.array = r3
            int r3 = r7.size
            if (r0 != r3) goto L52
            goto L58
        L52:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
        L58:
            if (r2 >= r0) goto L6e
            int[] r3 = r7.hashes
            int r4 = r2 + 1
            kotlin.collections.ArraysKt.copyInto(r3, r3, r4, r2, r0)
            java.lang.Object[] r3 = r7.array
            int r4 = r4 << 1
            int r5 = r2 << 1
            int r6 = r7.size
            int r6 = r6 << 1
            kotlin.collections.ArraysKt.copyInto(r3, r3, r4, r5, r6)
        L6e:
            int r3 = r7.size
            if (r0 != r3) goto L89
            int[] r0 = r7.hashes
            int r4 = r0.length
            if (r2 >= r4) goto L89
            r0[r2] = r1
            java.lang.Object[] r0 = r7.array
            int r1 = r2 << 1
            r0[r1] = r8
            int r1 = r1 + 1
            r0[r1] = r9
            int r3 = r3 + 1
            r7.size = r3
            r8 = 0
            return r8
        L89:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
    }

    public void putAll(androidx.collection.SimpleArrayMap<? extends K, ? extends V> r5) {
            r4 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.size
            int r1 = r4.size
            int r1 = r1 + r0
            r4.ensureCapacity(r1)
            int r1 = r4.size
            r2 = 0
            if (r1 != 0) goto L27
            if (r0 <= 0) goto L37
            int[] r1 = r5.hashes
            int[] r3 = r4.hashes
            kotlin.collections.ArraysKt.copyInto(r1, r3, r2, r2, r0)
            java.lang.Object[] r5 = r5.array
            java.lang.Object[] r1 = r4.array
            int r3 = r0 << 1
            kotlin.collections.ArraysKt.copyInto(r5, r1, r2, r2, r3)
            r4.size = r0
            goto L37
        L27:
            if (r2 >= r0) goto L37
            java.lang.Object r1 = r5.keyAt(r2)
            java.lang.Object r3 = r5.valueAt(r2)
            r4.put(r1, r3)
            int r2 = r2 + 1
            goto L27
        L37:
            return
    }

    public V putIfAbsent(K r2, V r3) {
            r1 = this;
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto La
            java.lang.Object r0 = r1.put(r2, r3)
        La:
            return r0
    }

    public V remove(K r1) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto Lb
            java.lang.Object r1 = r0.removeAt(r1)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public boolean remove(K r2, V r3) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.valueAt(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L15
            r1.removeAt(r2)
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public V removeAt(int r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            if (r12 < 0) goto La
            int r2 = r11.size
            if (r12 >= r2) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 != 0) goto L1f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected index to be within 0..size()-1, but was "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.String r2 = r2.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r2)
        L1f:
            java.lang.Object[] r2 = r11.array
            int r3 = r12 << 1
            int r4 = r3 + 1
            r4 = r2[r4]
            int r5 = r11.size
            if (r5 > r1) goto L30
            r11.clear()
            goto La3
        L30:
            int r6 = r5 + (-1)
            int[] r7 = r11.hashes
            int r8 = r7.length
            r9 = 8
            if (r8 <= r9) goto L84
            int r8 = r7.length
            int r8 = r8 / 3
            if (r5 >= r8) goto L84
            if (r5 <= r9) goto L44
            int r8 = r5 >> 1
            int r9 = r5 + r8
        L44:
            int[] r8 = java.util.Arrays.copyOf(r7, r9)
            java.lang.String r10 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r10)
            r11.hashes = r8
            java.lang.Object[] r8 = r11.array
            int r9 = r9 << r1
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r10)
            r11.array = r8
            int r8 = r11.size
            if (r5 != r8) goto L7e
            if (r12 <= 0) goto L6b
            int[] r8 = r11.hashes
            kotlin.collections.ArraysKt.copyInto(r7, r8, r0, r0, r12)
            java.lang.Object[] r8 = r11.array
            kotlin.collections.ArraysKt.copyInto(r2, r8, r0, r0, r3)
        L6b:
            if (r12 >= r6) goto L9d
            int[] r0 = r11.hashes
            int r8 = r12 + 1
            kotlin.collections.ArraysKt.copyInto(r7, r0, r12, r8, r5)
            java.lang.Object[] r12 = r11.array
            int r0 = r8 << 1
            int r1 = r5 << 1
            kotlin.collections.ArraysKt.copyInto(r2, r12, r3, r0, r1)
            goto L9d
        L7e:
            java.util.ConcurrentModificationException r12 = new java.util.ConcurrentModificationException
            r12.<init>()
            throw r12
        L84:
            if (r12 >= r6) goto L93
            int r0 = r12 + 1
            kotlin.collections.ArraysKt.copyInto(r7, r7, r12, r0, r5)
            java.lang.Object[] r12 = r11.array
            int r0 = r0 << r1
            int r2 = r5 << 1
            kotlin.collections.ArraysKt.copyInto(r12, r12, r3, r0, r2)
        L93:
            java.lang.Object[] r12 = r11.array
            int r0 = r6 << 1
            r2 = 0
            r12[r0] = r2
            int r0 = r0 + r1
            r12[r0] = r2
        L9d:
            int r12 = r11.size
            if (r5 != r12) goto La4
            r11.size = r6
        La3:
            return r4
        La4:
            java.util.ConcurrentModificationException r12 = new java.util.ConcurrentModificationException
            r12.<init>()
            throw r12
    }

    public V replace(K r1, V r2) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto Lb
            java.lang.Object r1 = r0.setValueAt(r1, r2)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public boolean replace(K r2, V r3, V r4) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.valueAt(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L15
            r1.setValueAt(r2, r4)
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public V setValueAt(int r4, V r5) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.size
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 != 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r0)
        L1d:
            int r4 = r4 << r1
            int r4 = r4 + r1
            java.lang.Object[] r0 = r3.array
            r1 = r0[r4]
            r0[r4] = r5
            return r1
    }

    public int size() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto La
            java.lang.String r0 = "{}"
            return r0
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
            if (r2 >= r0) goto L48
            if (r2 <= 0) goto L24
            java.lang.String r3 = ", "
            r1.append(r3)
        L24:
            java.lang.Object r3 = r5.keyAt(r2)
            java.lang.String r4 = "(this Map)"
            if (r3 == r1) goto L30
            r1.append(r3)
            goto L33
        L30:
            r1.append(r4)
        L33:
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.valueAt(r2)
            if (r3 == r1) goto L42
            r1.append(r3)
            goto L45
        L42:
            r1.append(r4)
        L45:
            int r2 = r2 + 1
            goto L1b
        L48:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public V valueAt(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.size
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 != 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r0)
        L1d:
            java.lang.Object[] r0 = r3.array
            int r4 = r4 << r1
            int r4 = r4 + r1
            r4 = r0[r4]
            return r4
    }
}
