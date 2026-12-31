package androidx.compose.ui.text.caches;
/* compiled from: SimpleArrayMap.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0011\b\u0017\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001d\b\u0016\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0002\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0005J\u0013\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\u0018\u0010!\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\"J\u001b\u0010#\u001a\u00028\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0005H\u0016J\u0018\u0010'\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0005H\u0004J\u0010\u0010)\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\b\u0010*\u001a\u00020\u0005H\u0004J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00028\u0001H\u0000¢\u0006\u0004\b,\u0010-J\u0006\u0010.\u001a\u00020\u0018J\u0013\u0010/\u001a\u00028\u00002\u0006\u00100\u001a\u00020\u0005¢\u0006\u0002\u00101J\u001d\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0002\u0010%J\u001e\u00103\u001a\u00020\u00162\u0016\u00104\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000J\u001d\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0002\u0010%J\u0015\u00106\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0002\u0010\"J\u001b\u00106\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0002\u00107J\u0015\u00108\u001a\u0004\u0018\u00018\u00012\u0006\u00100\u001a\u00020\u0005¢\u0006\u0002\u00101J\u001d\u00109\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0002\u0010%J#\u00109\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010:\u001a\u00028\u00012\u0006\u0010;\u001a\u00028\u0001¢\u0006\u0002\u0010<J\u001b\u0010=\u001a\u00028\u00012\u0006\u00100\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020@H\u0016J\u0013\u0010A\u001a\u00028\u00012\u0006\u00100\u001a\u00020\u0005¢\u0006\u0002\u00101R\u001a\u0010\t\u001a\u00020\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00058G¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u000b¨\u0006B"}, d2 = {"Landroidx/compose/ui/text/caches/SimpleArrayMap;", "K", "V", "", "capacity", "", "(I)V", "map", "(Landroidx/compose/ui/text/caches/SimpleArrayMap;)V", "_size", "get_size", "()I", "set_size", "hashes", "", "keyValues", "", "[Ljava/lang/Object;", "size", "size$annotations", "()V", "clear", "", "containsKey", "", "key", "(Ljava/lang/Object;)Z", "containsValue", "value", "ensureCapacity", "minimumCapacity", "equals", "other", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", "defaultValue", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "hashCode", "indexOf", "hash", "indexOfKey", "indexOfNull", "indexOfValue", "indexOfValue$ui_text_release", "(Ljava/lang/Object;)I", "isEmpty", "keyAt", "index", "(I)Ljava/lang/Object;", "put", "putAll", "array", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "(ILjava/lang/Object;)Ljava/lang/Object;", "toString", "", "valueAt", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SimpleArrayMap<K, V> {
    public static final int $stable = 8;
    private int _size;
    private int[] hashes;
    private java.lang.Object[] keyValues;

    static {
            return
    }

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
            if (r2 != 0) goto Le
            int[] r2 = androidx.compose.ui.text.caches.ContainerHelpersKt.EMPTY_INTS
            r1.hashes = r2
            java.lang.Object[] r2 = androidx.compose.ui.text.caches.ContainerHelpersKt.EMPTY_OBJECTS
            r1.keyValues = r2
            goto L18
        Le:
            int[] r0 = new int[r2]
            r1.hashes = r0
            int r2 = r2 << 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.keyValues = r2
        L18:
            r2 = 0
            r1._size = r2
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

    public SimpleArrayMap(androidx.compose.ui.text.caches.SimpleArrayMap<K, V> r4) {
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

    public static /* synthetic */ void size$annotations() {
            return
    }

    public final void clear() {
            r1 = this;
            int r0 = r1._size
            if (r0 <= 0) goto Lf
            int[] r0 = androidx.compose.ui.text.caches.ContainerHelpersKt.EMPTY_INTS
            r1.hashes = r0
            java.lang.Object[] r0 = androidx.compose.ui.text.caches.ContainerHelpersKt.EMPTY_OBJECTS
            r1.keyValues = r0
            r0 = 0
            r1._size = r0
        Lf:
            int r0 = r1._size
            if (r0 > 0) goto L14
            return
        L14:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    public final boolean containsKey(K r1) {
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

    public final boolean containsValue(V r1) {
            r0 = this;
            int r1 = r0.indexOfValue$ui_text_release(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public final void ensureCapacity(int r4) {
            r3 = this;
            int r0 = r3._size
            int[] r1 = r3.hashes
            int r2 = r1.length
            if (r2 >= r4) goto L1f
            int[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r3.hashes = r1
            java.lang.Object[] r1 = r3.keyValues
            int r4 = r4 << 1
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            r3.keyValues = r4
        L1f:
            int r4 = r3._size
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
            boolean r2 = r8 instanceof androidx.compose.ui.text.caches.SimpleArrayMap     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L37
            androidx.compose.ui.text.caches.SimpleArrayMap r8 = (androidx.compose.ui.text.caches.SimpleArrayMap) r8     // Catch: java.lang.Throwable -> L74
            int r2 = r7._size     // Catch: java.lang.Throwable -> L74
            int r3 = r8._size     // Catch: java.lang.Throwable -> L74
            if (r2 == r3) goto L12
            return r1
        L12:
            r3 = r1
        L13:
            if (r3 >= r2) goto L36
            java.lang.Object r4 = r7.keyAt(r3)     // Catch: java.lang.Throwable -> L74
            java.lang.Object r5 = r7.valueAt(r3)     // Catch: java.lang.Throwable -> L74
            java.lang.Object r6 = r8.get(r4)     // Catch: java.lang.Throwable -> L74
            if (r5 != 0) goto L2c
            if (r6 != 0) goto L2b
            boolean r4 = r8.containsKey(r4)     // Catch: java.lang.Throwable -> L74
            if (r4 != 0) goto L33
        L2b:
            return r1
        L2c:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.lang.Throwable -> L74
            if (r4 != 0) goto L33
            return r1
        L33:
            int r3 = r3 + 1
            goto L13
        L36:
            return r0
        L37:
            boolean r2 = r8 instanceof java.util.Map     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L74
            int r2 = r7._size     // Catch: java.lang.Throwable -> L74
            r3 = r8
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L74
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L74
            if (r2 == r3) goto L47
            return r1
        L47:
            int r2 = r7._size     // Catch: java.lang.Throwable -> L74
            r3 = r1
        L4a:
            if (r3 >= r2) goto L73
            java.lang.Object r4 = r7.keyAt(r3)     // Catch: java.lang.Throwable -> L74
            java.lang.Object r5 = r7.valueAt(r3)     // Catch: java.lang.Throwable -> L74
            r6 = r8
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Throwable -> L74
            java.lang.Object r6 = r6.get(r4)     // Catch: java.lang.Throwable -> L74
            if (r5 != 0) goto L69
            if (r6 != 0) goto L68
            r5 = r8
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L74
            boolean r4 = r5.containsKey(r4)     // Catch: java.lang.Throwable -> L74
            if (r4 != 0) goto L70
        L68:
            return r1
        L69:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.lang.Throwable -> L74
            if (r4 != 0) goto L70
            return r1
        L70:
            int r3 = r3 + 1
            goto L4a
        L73:
            return r0
        L74:
            return r1
    }

    public final V get(K r2) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto Lf
            java.lang.Object[] r0 = r1.keyValues
            int r2 = r2 << 1
            int r2 = r2 + 1
            r2 = r0[r2]
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public final V getOrDefault(K r1, V r2) {
            r0 = this;
            int r1 = r0.indexOfKey(r1)
            if (r1 < 0) goto Le
            java.lang.Object[] r2 = r0.keyValues
            int r1 = r1 << 1
            int r1 = r1 + 1
            r2 = r2[r1]
        Le:
            return r2
    }

    protected final int get_size() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    public int hashCode() {
            r9 = this;
            int[] r0 = r9.hashes
            java.lang.Object[] r1 = r9.keyValues
            int r2 = r9._size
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

    protected final int indexOf(java.lang.Object r6, int r7) {
            r5 = this;
            int r0 = r5._size
            if (r0 != 0) goto L6
            r6 = -1
            return r6
        L6:
            int[] r1 = r5.hashes
            int r1 = androidx.compose.ui.text.caches.ContainerHelpersKt.binarySearchInternal(r1, r0, r7)
            if (r1 >= 0) goto Lf
            return r1
        Lf:
            java.lang.Object[] r2 = r5.keyValues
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
            java.lang.Object[] r3 = r5.keyValues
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
            java.lang.Object[] r0 = r5.keyValues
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

    public final int indexOfKey(java.lang.Object r2) {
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

    protected final int indexOfNull() {
            r5 = this;
            int r0 = r5._size
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            int[] r1 = r5.hashes
            r2 = 0
            int r1 = androidx.compose.ui.text.caches.ContainerHelpersKt.binarySearchInternal(r1, r0, r2)
            if (r1 >= 0) goto L10
            return r1
        L10:
            java.lang.Object[] r2 = r5.keyValues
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
            java.lang.Object[] r3 = r5.keyValues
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
            java.lang.Object[] r0 = r5.keyValues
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

    public final int indexOfValue$ui_text_release(V r6) {
            r5 = this;
            int r0 = r5._size
            r1 = 1
            int r0 = r0 << r1
            java.lang.Object[] r2 = r5.keyValues
            if (r6 != 0) goto L14
            r6 = r1
        L9:
            if (r6 >= r0) goto L25
            r3 = r2[r6]
            if (r3 != 0) goto L11
            int r6 = r6 >> r1
            return r6
        L11:
            int r6 = r6 + 2
            goto L9
        L14:
            r3 = r1
        L15:
            if (r3 >= r0) goto L25
            r4 = r2[r3]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r4 == 0) goto L22
            int r6 = r3 >> 1
            return r6
        L22:
            int r3 = r3 + 2
            goto L15
        L25:
            r6 = -1
            return r6
    }

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1._size
            if (r0 > 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final K keyAt(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.keyValues
            int r2 = r2 << 1
            r2 = r0[r2]
            return r2
    }

    public final V put(K r8, V r9) {
            r7 = this;
            int r0 = r7._size
            if (r8 != 0) goto La
            int r1 = r7.indexOfNull()
            r2 = 0
            goto L12
        La:
            int r2 = r8.hashCode()
            int r1 = r7.indexOf(r8, r2)
        L12:
            if (r1 < 0) goto L1f
            int r8 = r1 << 1
            int r8 = r8 + 1
            java.lang.Object[] r0 = r7.keyValues
            r1 = r0[r8]
            r0[r8] = r9
            return r1
        L1f:
            int r1 = ~r1
            int[] r3 = r7.hashes
            int r4 = r3.length
            if (r0 < r4) goto L55
            r4 = 8
            if (r0 < r4) goto L2d
            int r4 = r0 >> 1
            int r4 = r4 + r0
            goto L32
        L2d:
            r5 = 4
            if (r0 < r5) goto L31
            goto L32
        L31:
            r4 = r5
        L32:
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r5 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r7.hashes = r3
            java.lang.Object[] r3 = r7.keyValues
            int r4 = r4 << 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r7.keyValues = r3
            int r3 = r7._size
            if (r0 != r3) goto L4f
            goto L55
        L4f:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
        L55:
            if (r1 >= r0) goto L6b
            int[] r3 = r7.hashes
            int r4 = r1 + 1
            kotlin.collections.ArraysKt.copyInto(r3, r3, r4, r1, r0)
            java.lang.Object[] r3 = r7.keyValues
            int r4 = r4 << 1
            int r5 = r1 << 1
            int r6 = r7._size
            int r6 = r6 << 1
            kotlin.collections.ArraysKt.copyInto(r3, r3, r4, r5, r6)
        L6b:
            int r3 = r7._size
            if (r0 != r3) goto L86
            int[] r0 = r7.hashes
            int r4 = r0.length
            if (r1 >= r4) goto L86
            r0[r1] = r2
            java.lang.Object[] r0 = r7.keyValues
            int r1 = r1 << 1
            r0[r1] = r8
            int r1 = r1 + 1
            r0[r1] = r9
            int r3 = r3 + 1
            r7._size = r3
            r8 = 0
            return r8
        L86:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
    }

    public final void putAll(androidx.compose.ui.text.caches.SimpleArrayMap<? extends K, ? extends V> r5) {
            r4 = this;
            int r0 = r5._size
            int r1 = r4._size
            int r1 = r1 + r0
            r4.ensureCapacity(r1)
            int r1 = r4._size
            r2 = 0
            if (r1 != 0) goto L22
            if (r0 <= 0) goto L32
            int[] r1 = r5.hashes
            int[] r3 = r4.hashes
            kotlin.collections.ArraysKt.copyInto(r1, r3, r2, r2, r0)
            java.lang.Object[] r5 = r5.keyValues
            java.lang.Object[] r1 = r4.keyValues
            int r3 = r0 << 1
            kotlin.collections.ArraysKt.copyInto(r5, r1, r2, r2, r3)
            r4._size = r0
            goto L32
        L22:
            if (r2 >= r0) goto L32
            java.lang.Object r1 = r5.keyAt(r2)
            java.lang.Object r3 = r5.valueAt(r2)
            r4.put(r1, r3)
            int r2 = r2 + 1
            goto L22
        L32:
            return
    }

    public final V putIfAbsent(K r2, V r3) {
            r1 = this;
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto La
            java.lang.Object r0 = r1.put(r2, r3)
        La:
            return r0
    }

    public final V remove(K r1) {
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

    public final boolean remove(K r2, V r3) {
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

    public final V removeAt(int r10) {
            r9 = this;
            java.lang.Object[] r0 = r9.keyValues
            int r1 = r10 << 1
            int r2 = r1 + 1
            r2 = r0[r2]
            int r3 = r9._size
            r4 = 1
            if (r3 > r4) goto L11
            r9.clear()
            goto L6b
        L11:
            int r5 = r3 + (-1)
            int[] r6 = r9.hashes
            int r7 = r6.length
            r8 = 8
            if (r7 <= r8) goto L4c
            int r7 = r6.length
            int r7 = r7 / 3
            if (r3 >= r7) goto L4c
            if (r3 <= r8) goto L25
            int r7 = r3 >> 1
            int r8 = r3 + r7
        L25:
            int[] r7 = new int[r8]
            r9.hashes = r7
            int r8 = r8 << r4
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r9.keyValues = r8
            if (r10 <= 0) goto L39
            r8 = 0
            kotlin.collections.ArraysKt.copyInto(r6, r7, r8, r8, r10)
            java.lang.Object[] r7 = r9.keyValues
            kotlin.collections.ArraysKt.copyInto(r0, r7, r8, r8, r1)
        L39:
            if (r10 >= r5) goto L65
            int[] r7 = r9.hashes
            int r8 = r10 + 1
            kotlin.collections.ArraysKt.copyInto(r6, r7, r10, r8, r3)
            java.lang.Object[] r10 = r9.keyValues
            int r4 = r8 << 1
            int r6 = r3 << 1
            kotlin.collections.ArraysKt.copyInto(r0, r10, r1, r4, r6)
            goto L65
        L4c:
            if (r10 >= r5) goto L5b
            int r0 = r10 + 1
            kotlin.collections.ArraysKt.copyInto(r6, r6, r10, r0, r3)
            java.lang.Object[] r10 = r9.keyValues
            int r0 = r0 << r4
            int r6 = r3 << 1
            kotlin.collections.ArraysKt.copyInto(r10, r10, r1, r0, r6)
        L5b:
            java.lang.Object[] r10 = r9.keyValues
            int r0 = r5 << 1
            r1 = 0
            r10[r0] = r1
            int r0 = r0 + r4
            r10[r0] = r1
        L65:
            int r10 = r9._size
            if (r3 != r10) goto L6c
            r9._size = r5
        L6b:
            return r2
        L6c:
            java.util.ConcurrentModificationException r10 = new java.util.ConcurrentModificationException
            r10.<init>()
            throw r10
    }

    public final V replace(K r1, V r2) {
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

    public final boolean replace(K r2, V r3, V r4) {
            r1 = this;
            int r2 = r1.indexOfKey(r2)
            if (r2 < 0) goto L11
            java.lang.Object r0 = r1.valueAt(r2)
            if (r0 != r3) goto L11
            r1.setValueAt(r2, r4)
            r2 = 1
            return r2
        L11:
            r2 = 0
            return r2
    }

    public final V setValueAt(int r3, V r4) {
            r2 = this;
            int r3 = r3 << 1
            int r3 = r3 + 1
            java.lang.Object[] r0 = r2.keyValues
            r1 = r0[r3]
            r0[r3] = r4
            return r1
    }

    protected final void set_size(int r1) {
            r0 = this;
            r0._size = r1
            return
    }

    public final int size() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto La
            java.lang.String r0 = "{}"
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5._size
            int r1 = r1 * 28
            r0.<init>(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            int r1 = r5._size
            r2 = 0
        L1b:
            if (r2 >= r1) goto L48
            if (r2 <= 0) goto L24
            java.lang.String r3 = ", "
            r0.append(r3)
        L24:
            java.lang.Object r3 = r5.keyAt(r2)
            java.lang.String r4 = "(this Map)"
            if (r3 == r5) goto L30
            r0.append(r3)
            goto L33
        L30:
            r0.append(r4)
        L33:
            r3 = 61
            r0.append(r3)
            java.lang.Object r3 = r5.valueAt(r2)
            if (r3 == r5) goto L42
            r0.append(r3)
            goto L45
        L42:
            r0.append(r4)
        L45:
            int r2 = r2 + 1
            goto L1b
        L48:
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final V valueAt(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.keyValues
            int r2 = r2 << 1
            int r2 = r2 + 1
            r2 = r0[r2]
            return r2
    }
}
