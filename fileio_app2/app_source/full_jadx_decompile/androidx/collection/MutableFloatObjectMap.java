package androidx.collection;
/* compiled from: FloatObjectMap.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0006\u0010\t\u001a\u00020\bJ\b\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J'\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0011\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086\nJ\u0011\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001bH\u0086\nJ\u0011\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0086\nJ\u0011\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001cH\u0086\nJ\u0017\u0010\u001d\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\nJ\u001d\u0010\u001f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0015\u0010#\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010$J\u001b\u0010#\u001a\u00020%2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0002\u0010&J&\u0010'\u001a\u00020\b2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020%0)H\u0086\bø\u0001\u0000J\u0017\u0010*\u001a\u0004\u0018\u00018\u00002\u0006\u0010+\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0004H\u0002J\u001e\u0010/\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u00100J\u0006\u00101\u001a\u00020\u0004J\u0019\u00102\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010 \u001a\u000203H\u0082\bR\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"Landroidx/collection/MutableFloatObjectMap;", "V", "Landroidx/collection/FloatObjectMap;", "initialCapacity", "", "(I)V", "growthLimit", "adjustStorage", "", "clear", "dropDeletes", "findAbsoluteInsertIndex", "key", "", "findFirstAvailableSlot", "hash1", "getOrPut", "defaultValue", "Lkotlin/Function0;", "(FLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "keys", "Landroidx/collection/FloatList;", "Landroidx/collection/FloatSet;", "", "plusAssign", "from", "put", "value", "(FLjava/lang/Object;)Ljava/lang/Object;", "putAll", "remove", "(F)Ljava/lang/Object;", "", "(FLjava/lang/Object;)Z", "removeIf", "predicate", "Lkotlin/Function2;", "removeValueAt", "index", "(I)Ljava/lang/Object;", "resizeStorage", "newCapacity", "set", "(FLjava/lang/Object;)V", "trim", "writeMetadata", "", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableFloatObjectMap<V> extends androidx.collection.FloatObjectMap<V> {
    private int growthLimit;

    public MutableFloatObjectMap() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public MutableFloatObjectMap(int r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            if (r2 < 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "Capacity must be a positive value."
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r0)
        L10:
            int r2 = androidx.collection.ScatterMapKt.unloadedCapacity(r2)
            r1.initializeStorage(r2)
            return
    }

    public /* synthetic */ MutableFloatObjectMap(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 6
        L5:
            r0.<init>(r1)
            return
    }

    private final void adjustStorage() {
            r6 = this;
            int r0 = r6._capacity
            r1 = 8
            if (r0 <= r1) goto L2c
            int r0 = r6._size
            long r0 = (long) r0
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            r2 = 32
            long r0 = r0 * r2
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            int r2 = r6._capacity
            long r2 = (long) r2
            long r2 = kotlin.ULong.m6797constructorimpl(r2)
            r4 = 25
            long r2 = r2 * r4
            long r2 = kotlin.ULong.m6797constructorimpl(r2)
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r0, r2)
            if (r0 > 0) goto L2c
            r6.dropDeletes()
            goto L35
        L2c:
            int r0 = r6._capacity
            int r0 = androidx.collection.ScatterMapKt.nextCapacity(r0)
            r6.resizeStorage(r0)
        L35:
            return
    }

    private final void dropDeletes() {
            r29 = this;
            r0 = r29
            long[] r1 = r0.metadata
            int r2 = r0._capacity
            float[] r3 = r0.keys
            java.lang.Object[] r4 = r0.values
            androidx.collection.ScatterMapKt.convertMetadataForCleanup(r1, r2)
            r6 = 0
            r7 = r6
            r8 = -1
        L10:
            if (r7 == r2) goto L106
            int r9 = r7 >> 3
            r10 = r1[r9]
            r12 = r7 & 7
            int r12 = r12 << 3
            long r10 = r10 >> r12
            r13 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r13
            r15 = 128(0x80, double:6.3E-322)
            int r17 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r17 != 0) goto L2c
            int r8 = r7 + 1
            r28 = r8
            r8 = r7
            r7 = r28
            goto L10
        L2c:
            r17 = 254(0xfe, double:1.255E-321)
            int r10 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r10 == 0) goto L35
        L32:
            int r7 = r7 + 1
            goto L10
        L35:
            r10 = r3[r7]
            int r10 = java.lang.Float.hashCode(r10)
            r11 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r10 = r10 * r11
            int r11 = r10 << 16
            r10 = r10 ^ r11
            int r11 = r10 >>> 7
            int r17 = r0.findFirstAvailableSlot(r11)
            r11 = r11 & r2
            int r18 = r17 - r11
            r18 = r18 & r2
            int r5 = r18 / 8
            int r11 = r7 - r11
            r11 = r11 & r2
            int r11 = r11 / 8
            r19 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            r21 = -9223372036854775808
            if (r5 != r11) goto L76
            r5 = r10 & 127(0x7f, float:1.78E-43)
            long r10 = (long) r5
            r15 = r1[r9]
            long r13 = r13 << r12
            long r13 = ~r13
            long r13 = r13 & r15
            long r10 = r10 << r12
            long r10 = r10 | r13
            r1[r9] = r10
            int r5 = kotlin.collections.ArraysKt.getLastIndex(r1)
            r9 = r1[r6]
            long r9 = r9 & r19
            long r9 = r9 | r21
            r1[r5] = r9
            goto L32
        L76:
            int r5 = r17 >> 3
            r23 = r1[r5]
            r11 = r17 & 7
            int r11 = r11 << 3
            long r25 = r23 >> r11
            long r25 = r25 & r13
            int r18 = (r25 > r15 ? 1 : (r25 == r15 ? 0 : -1))
            if (r18 != 0) goto Lb8
            r8 = r10 & 127(0x7f, float:1.78E-43)
            r25 = r7
            long r6 = (long) r8
            r26 = r2
            r27 = r3
            long r2 = r13 << r11
            long r2 = ~r2
            long r2 = r23 & r2
            long r6 = r6 << r11
            long r2 = r2 | r6
            r1[r5] = r2
            r2 = r1[r9]
            long r5 = r13 << r12
            long r5 = ~r5
            long r2 = r2 & r5
            long r5 = r15 << r12
            long r2 = r2 | r5
            r1[r9] = r2
            r2 = r27[r25]
            r27[r17] = r2
            r2 = 0
            r27[r25] = r2
            r2 = r4[r25]
            r4[r17] = r2
            r2 = 0
            r4[r25] = r2
            r7 = r25
            r8 = r7
            r3 = r26
            r2 = -1
            goto Lf2
        Lb8:
            r26 = r2
            r27 = r3
            r25 = r7
            r2 = r10 & 127(0x7f, float:1.78E-43)
            long r2 = (long) r2
            long r6 = r13 << r11
            long r6 = ~r6
            long r6 = r23 & r6
            long r2 = r2 << r11
            long r2 = r2 | r6
            r1[r5] = r2
            r2 = -1
            if (r8 != r2) goto Ld6
            int r7 = r25 + 1
            r3 = r26
            int r8 = androidx.collection.ScatterMapKt.findEmptySlot(r1, r7, r3)
            goto Ld8
        Ld6:
            r3 = r26
        Ld8:
            r5 = r27[r17]
            r27[r8] = r5
            r5 = r27[r25]
            r27[r17] = r5
            r5 = r27[r8]
            r27[r25] = r5
            r5 = r4[r17]
            r4[r8] = r5
            r5 = r4[r25]
            r4[r17] = r5
            r5 = r4[r8]
            r4[r25] = r5
            int r7 = r25 + (-1)
        Lf2:
            int r5 = kotlin.collections.ArraysKt.getLastIndex(r1)
            r6 = 0
            r9 = r1[r6]
            long r9 = r9 & r19
            long r9 = r9 | r21
            r1[r5] = r9
            int r7 = r7 + 1
            r2 = r3
            r3 = r27
            goto L10
        L106:
            r29.initializeGrowth()
            return
    }

    private final int findAbsoluteInsertIndex(float r20) {
            r19 = this;
            r0 = r19
            int r1 = java.lang.Float.hashCode(r20)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            int r2 = r1 >>> 7
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0._capacity
            r4 = r2 & r3
            r6 = 0
        L16:
            long[] r7 = r0.metadata
            int r8 = r4 >> 3
            r9 = r4 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r1
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r15 = r9 * r13
            r17 = r6
            long r5 = r7 ^ r15
            long r13 = r5 - r13
            long r5 = ~r5
            long r5 = r5 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r13
        L46:
            r15 = 0
            int r18 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r18 == 0) goto L63
            int r15 = java.lang.Long.numberOfTrailingZeros(r5)
            int r15 = r15 >> 3
            int r15 = r15 + r4
            r15 = r15 & r3
            float[] r11 = r0.keys
            r11 = r11[r15]
            int r11 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r11 != 0) goto L5d
            return r15
        L5d:
            r15 = 1
            long r15 = r5 - r15
            long r5 = r5 & r15
            goto L46
        L63:
            long r5 = ~r7
            r11 = 6
            long r5 = r5 << r11
            long r5 = r5 & r7
            long r5 = r5 & r13
            int r5 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r5 == 0) goto Lcc
            int r1 = r0.findFirstAvailableSlot(r2)
            int r3 = r0.growthLimit
            r4 = 255(0xff, double:1.26E-321)
            if (r3 != 0) goto L90
            long[] r3 = r0.metadata
            int r6 = r1 >> 3
            r6 = r3[r6]
            r3 = r1 & 7
            int r3 = r3 << 3
            long r6 = r6 >> r3
            long r6 = r6 & r4
            r13 = 254(0xfe, double:1.255E-321)
            int r3 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r3 != 0) goto L89
            goto L90
        L89:
            r19.adjustStorage()
            int r1 = r0.findFirstAvailableSlot(r2)
        L90:
            int r2 = r0._size
            int r2 = r2 + r12
            r0._size = r2
            int r2 = r0.growthLimit
            long[] r3 = r0.metadata
            int r6 = r1 >> 3
            r7 = r3[r6]
            r3 = r1 & 7
            int r3 = r3 << 3
            long r7 = r7 >> r3
            long r7 = r7 & r4
            r13 = 128(0x80, double:6.3E-322)
            int r7 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r7 != 0) goto Lac
            r18 = r12
            goto Lae
        Lac:
            r18 = 0
        Lae:
            int r2 = r2 - r18
            r0.growthLimit = r2
            long[] r2 = r0.metadata
            int r7 = r0._capacity
            r11 = r2[r6]
            long r4 = r4 << r3
            long r4 = ~r4
            long r4 = r4 & r11
            long r8 = r9 << r3
            long r3 = r4 | r8
            r2[r6] = r3
            int r5 = r1 + (-7)
            r5 = r5 & r7
            r6 = r7 & 7
            int r5 = r5 + r6
            int r5 = r5 >> 3
            r2[r5] = r3
            return r1
        Lcc:
            int r6 = r17 + 8
            int r4 = r4 + r6
            r4 = r4 & r3
            goto L16
    }

    private final int findFirstAvailableSlot(int r10) {
            r9 = this;
            int r0 = r9._capacity
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.metadata
            int r3 = r10 >> 3
            r4 = r10 & 7
            int r4 = r4 << 3
            r5 = r2[r3]
            long r5 = r5 >>> r4
            int r3 = r3 + 1
            r7 = r2[r3]
            int r2 = 64 - r4
            long r2 = r7 << r2
            long r7 = (long) r4
            long r7 = -r7
            r4 = 63
            long r7 = r7 >> r4
            long r2 = r2 & r7
            long r2 = r2 | r5
            long r4 = ~r2
            r6 = 7
            long r4 = r4 << r6
            long r2 = r2 & r4
            r4 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r4
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L37
            int r1 = java.lang.Long.numberOfTrailingZeros(r2)
            int r1 = r1 >> 3
            int r10 = r10 + r1
            r10 = r10 & r0
            return r10
        L37:
            int r1 = r1 + 8
            int r10 = r10 + r1
            r10 = r10 & r0
            goto L4
    }

    private final void initializeGrowth() {
            r2 = this;
            int r0 = r2.getCapacity()
            int r0 = androidx.collection.ScatterMapKt.loadedCapacity(r0)
            int r1 = r2._size
            int r0 = r0 - r1
            r2.growthLimit = r0
            return
    }

    private final void initializeMetadata(int r9) {
            r8 = this;
            if (r9 != 0) goto L5
            long[] r0 = androidx.collection.ScatterMapKt.EmptyGroup
            goto L1a
        L5:
            int r0 = r9 + 15
            r0 = r0 & (-8)
            int r0 = r0 >> 3
            long[] r0 = new long[r0]
            r6 = 6
            r7 = 0
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r4 = 0
            r5 = 0
            r1 = r0
            kotlin.collections.ArraysKt.fill$default(r1, r2, r4, r5, r6, r7)
        L1a:
            r8.metadata = r0
            long[] r0 = r8.metadata
            int r1 = r9 >> 3
            r9 = r9 & 7
            int r9 = r9 << 3
            r2 = r0[r1]
            r4 = 255(0xff, double:1.26E-321)
            long r4 = r4 << r9
            long r6 = ~r4
            long r2 = r2 & r6
            long r2 = r2 | r4
            r0[r1] = r2
            r8.initializeGrowth()
            return
    }

    private final void initializeStorage(int r2) {
            r1 = this;
            if (r2 <= 0) goto Lc
            r0 = 7
            int r2 = androidx.collection.ScatterMapKt.normalizeCapacity(r2)
            int r2 = java.lang.Math.max(r0, r2)
            goto Ld
        Lc:
            r2 = 0
        Ld:
            r1._capacity = r2
            r1.initializeMetadata(r2)
            float[] r0 = new float[r2]
            r1.keys = r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.values = r2
            return
    }

    private final void resizeStorage(int r22) {
            r21 = this;
            r0 = r21
            long[] r1 = r0.metadata
            float[] r2 = r0.keys
            java.lang.Object[] r3 = r0.values
            int r4 = r0._capacity
            r21.initializeStorage(r22)
            long[] r5 = r0.metadata
            float[] r6 = r0.keys
            java.lang.Object[] r7 = r0.values
            int r8 = r0._capacity
            r9 = 0
        L16:
            if (r9 >= r4) goto L70
            int r10 = r9 >> 3
            r10 = r1[r10]
            r12 = r9 & 7
            int r12 = r12 << 3
            long r10 = r10 >> r12
            r12 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r12
            r14 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 >= 0) goto L67
            r10 = r2[r9]
            int r11 = java.lang.Float.hashCode(r10)
            r14 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r11 = r11 * r14
            int r14 = r11 << 16
            r11 = r11 ^ r14
            int r14 = r11 >>> 7
            int r14 = r0.findFirstAvailableSlot(r14)
            r11 = r11 & 127(0x7f, float:1.78E-43)
            long r12 = (long) r11
            int r11 = r14 >> 3
            r17 = r14 & 7
            int r17 = r17 << 3
            r18 = r5[r11]
            r20 = r1
            r15 = 255(0xff, double:1.26E-321)
            long r0 = r15 << r17
            long r0 = ~r0
            long r0 = r18 & r0
            long r12 = r12 << r17
            long r0 = r0 | r12
            r5[r11] = r0
            int r11 = r14 + (-7)
            r11 = r11 & r8
            r12 = r8 & 7
            int r11 = r11 + r12
            int r11 = r11 >> 3
            r5[r11] = r0
            r6[r14] = r10
            r0 = r3[r9]
            r7[r14] = r0
            goto L69
        L67:
            r20 = r1
        L69:
            int r9 = r9 + 1
            r0 = r21
            r1 = r20
            goto L16
        L70:
            return
    }

    private final void writeMetadata(int r10, long r11) {
            r9 = this;
            long[] r0 = r9.metadata
            int r1 = r10 >> 3
            r2 = r10 & 7
            int r2 = r2 << 3
            r3 = r0[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r7 = r5 << r2
            long r7 = ~r7
            long r3 = r3 & r7
            long r7 = r11 << r2
            long r2 = r3 | r7
            r0[r1] = r2
            int r1 = r9._capacity
            int r10 = r10 + (-7)
            r10 = r10 & r1
            r1 = r1 & 7
            int r10 = r10 + r1
            int r1 = r10 >> 3
            r10 = r10 & 7
            int r10 = r10 << 3
            r2 = r0[r1]
            long r4 = r5 << r10
            long r4 = ~r4
            long r2 = r2 & r4
            long r10 = r11 << r10
            long r10 = r10 | r2
            r0[r1] = r10
            return
    }

    public final void clear() {
            r10 = this;
            r0 = 0
            r10._size = r0
            long[] r1 = r10.metadata
            long[] r2 = androidx.collection.ScatterMapKt.EmptyGroup
            if (r1 == r2) goto L2b
            long[] r3 = r10.metadata
            r8 = 6
            r9 = 0
            r4 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r6 = 0
            r7 = 0
            kotlin.collections.ArraysKt.fill$default(r3, r4, r6, r7, r8, r9)
            long[] r1 = r10.metadata
            int r2 = r10._capacity
            int r3 = r2 >> 3
            r2 = r2 & 7
            int r2 = r2 << 3
            r4 = r1[r3]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r2
            long r8 = ~r6
            long r4 = r4 & r8
            long r4 = r4 | r6
            r1[r3] = r4
        L2b:
            java.lang.Object[] r1 = r10.values
            r2 = 0
            int r3 = r10._capacity
            kotlin.collections.ArraysKt.fill(r1, r2, r0, r3)
            r10.initializeGrowth()
            return
    }

    public final V getOrPut(float r2, kotlin.jvm.functions.Function0<? extends V> r3) {
            r1 = this;
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto L12
            java.lang.Object r0 = r3.invoke()
            r1.set(r2, r0)
        L12:
            return r0
    }

    public final void minusAssign(float r1) {
            r0 = this;
            r0.remove(r1)
            return
    }

    public final void minusAssign(androidx.collection.FloatList r4) {
            r3 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            float[] r0 = r4.content
            int r4 = r4._size
            r1 = 0
        La:
            if (r1 >= r4) goto L14
            r2 = r0[r1]
            r3.remove(r2)
            int r1 = r1 + 1
            goto La
        L14:
            return
    }

    public final void minusAssign(androidx.collection.FloatSet r14) {
            r13 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            float[] r0 = r14.elements
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L48
            r2 = 0
            r3 = r2
        L10:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L43
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2a:
            if (r8 >= r6) goto L41
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r13.remove(r9)
        L3d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2a
        L41:
            if (r6 != r7) goto L48
        L43:
            if (r3 == r1) goto L48
            int r3 = r3 + 1
            goto L10
        L48:
            return
    }

    public final void minusAssign(float[] r4) {
            r3 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r4[r1]
            r3.remove(r2)
            int r1 = r1 + 1
            goto L7
        L11:
            return
    }

    public final void plusAssign(androidx.collection.FloatObjectMap<V> r2) {
            r1 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.putAll(r2)
            return
    }

    public final V put(float r4, V r5) {
            r3 = this;
            int r0 = r3.findAbsoluteInsertIndex(r4)
            java.lang.Object[] r1 = r3.values
            r1 = r1[r0]
            float[] r2 = r3.keys
            r2[r0] = r4
            java.lang.Object[] r4 = r3.values
            r4[r0] = r5
            return r1
    }

    public final void putAll(androidx.collection.FloatObjectMap<V> r15) {
            r14 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            float[] r0 = r15.keys
            java.lang.Object[] r1 = r15.values
            long[] r15 = r15.metadata
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L4c
            r3 = 0
            r4 = r3
        L12:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L47
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2c:
            if (r9 >= r7) goto L45
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L41
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r1[r10]
            r14.set(r11, r10)
        L41:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2c
        L45:
            if (r7 != r8) goto L4c
        L47:
            if (r4 == r2) goto L4c
            int r4 = r4 + 1
            goto L12
        L4c:
            return
    }

    public final V remove(float r15) {
            r14 = this;
            r0 = r14
            androidx.collection.FloatObjectMap r0 = (androidx.collection.FloatObjectMap) r0
            int r1 = java.lang.Float.hashCode(r15)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0._capacity
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
        L16:
            long[] r5 = r0.metadata
            int r6 = r1 >> 3
            r7 = r1 & 7
            int r7 = r7 << 3
            r8 = r5[r6]
            long r8 = r8 >>> r7
            int r6 = r6 + 1
            r10 = r5[r6]
            int r5 = 64 - r7
            long r5 = r10 << r5
            long r10 = (long) r7
            long r10 = -r10
            r7 = 63
            long r10 = r10 >> r7
            long r5 = r5 & r10
            long r5 = r5 | r8
            long r7 = (long) r2
            r9 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r7 = r7 * r9
            long r7 = r7 ^ r5
            long r9 = r7 - r9
            long r7 = ~r7
            long r7 = r7 & r9
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
        L42:
            r11 = 0
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r13 == 0) goto L5f
            int r11 = java.lang.Long.numberOfTrailingZeros(r7)
            int r11 = r11 >> 3
            int r11 = r11 + r1
            r11 = r11 & r3
            float[] r12 = r0.keys
            r12 = r12[r11]
            int r12 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r12 != 0) goto L59
            goto L69
        L59:
            r11 = 1
            long r11 = r7 - r11
            long r7 = r7 & r11
            goto L42
        L5f:
            long r7 = ~r5
            r13 = 6
            long r7 = r7 << r13
            long r5 = r5 & r7
            long r5 = r5 & r9
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 == 0) goto L72
            r11 = -1
        L69:
            if (r11 < 0) goto L70
            java.lang.Object r15 = r14.removeValueAt(r11)
            return r15
        L70:
            r15 = 0
            return r15
        L72:
            int r4 = r4 + 8
            int r1 = r1 + r4
            r1 = r1 & r3
            goto L16
    }

    public final boolean remove(float r18, V r19) {
            r17 = this;
            r0 = r17
            r1 = r0
            androidx.collection.FloatObjectMap r1 = (androidx.collection.FloatObjectMap) r1
            int r2 = java.lang.Float.hashCode(r18)
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r2 = r2 * r3
            int r3 = r2 << 16
            r2 = r2 ^ r3
            r3 = r2 & 127(0x7f, float:1.78E-43)
            int r4 = r1._capacity
            int r2 = r2 >>> 7
            r2 = r2 & r4
            r5 = 0
            r6 = r5
        L19:
            long[] r7 = r1.metadata
            int r8 = r2 >> 3
            r9 = r2 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r3
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L45:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L62
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r2
            r11 = r11 & r4
            float[] r15 = r1.keys
            r15 = r15[r11]
            int r15 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r15 != 0) goto L5c
            goto L6c
        L5c:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L45
        L62:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L7f
            r11 = -1
        L6c:
            if (r11 < 0) goto L7e
            java.lang.Object[] r1 = r0.values
            r1 = r1[r11]
            r7 = r19
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 == 0) goto L7e
            r0.removeValueAt(r11)
            return r12
        L7e:
            return r5
        L7f:
            r7 = r19
            int r6 = r6 + 8
            int r2 = r2 + r6
            r2 = r2 & r4
            goto L19
    }

    public final void removeIf(kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, java.lang.Boolean> r14) {
            r13 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r0 = r13
            androidx.collection.FloatObjectMap r0 = (androidx.collection.FloatObjectMap) r0
            long[] r0 = r0.metadata
            int r1 = r0.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L5f
            r2 = 0
            r3 = r2
        L11:
            r4 = r0[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L5a
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2b:
            if (r8 >= r6) goto L58
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L54
            int r9 = r3 << 3
            int r9 = r9 + r8
            float[] r10 = r13.keys
            r10 = r10[r9]
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            java.lang.Object[] r11 = r13.values
            r11 = r11[r9]
            java.lang.Object r10 = r14.invoke(r10, r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L54
            r13.removeValueAt(r9)
        L54:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2b
        L58:
            if (r6 != r7) goto L5f
        L5a:
            if (r3 == r1) goto L5f
            int r3 = r3 + 1
            goto L11
        L5f:
            return
    }

    public final V removeValueAt(int r9) {
            r8 = this;
            int r0 = r8._size
            int r0 = r0 + (-1)
            r8._size = r0
            long[] r0 = r8.metadata
            int r1 = r8._capacity
            int r2 = r9 >> 3
            r3 = r9 & 7
            int r3 = r3 << 3
            r4 = r0[r2]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r3
            long r6 = ~r6
            long r4 = r4 & r6
            r6 = 254(0xfe, double:1.255E-321)
            long r6 = r6 << r3
            long r3 = r4 | r6
            r0[r2] = r3
            int r2 = r9 + (-7)
            r2 = r2 & r1
            r1 = r1 & 7
            int r2 = r2 + r1
            int r1 = r2 >> 3
            r0[r1] = r3
            java.lang.Object[] r0 = r8.values
            r0 = r0[r9]
            java.lang.Object[] r1 = r8.values
            r2 = 0
            r1[r9] = r2
            return r0
    }

    public final void set(float r3, V r4) {
            r2 = this;
            int r0 = r2.findAbsoluteInsertIndex(r3)
            float[] r1 = r2.keys
            r1[r0] = r3
            java.lang.Object[] r3 = r2.values
            r3[r0] = r4
            return
    }

    public final int trim() {
            r2 = this;
            int r0 = r2._capacity
            int r1 = r2._size
            int r1 = androidx.collection.ScatterMapKt.unloadedCapacity(r1)
            int r1 = androidx.collection.ScatterMapKt.normalizeCapacity(r1)
            if (r1 >= r0) goto L15
            r2.resizeStorage(r1)
            int r1 = r2._capacity
            int r0 = r0 - r1
            return r0
        L15:
            r0 = 0
            return r0
    }
}
