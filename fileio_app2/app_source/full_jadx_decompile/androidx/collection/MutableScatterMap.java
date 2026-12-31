package androidx.collection;
/* compiled from: ScatterMap.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001EB\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bJ\u0006\u0010\f\u001a\u00020\tJS\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u000028\u0010\u000f\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00028\u00010\u0010H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0015\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00028\u0000H\u0001¢\u0006\u0002\u0010\u0019J'\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\tH\u0002J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\"\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010#J\u0017\u0010\"\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0086\nJ\u0017\u0010\"\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0086\nJ\u001e\u0010\"\u001a\u00020\t2\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000'H\u0086\n¢\u0006\u0002\u0010(J\u0017\u0010\"\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000)H\u0086\nJ\u0017\u0010\"\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0086\nJ\u001d\u0010+\u001a\u00020\t2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\nJ*\u0010+\u001a\u00020\t2\u001a\u0010-\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.0'H\u0086\n¢\u0006\u0002\u0010/J\u001d\u0010+\u001a\u00020\t2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.H\u0086\nJ#\u0010+\u001a\u00020\t2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.0)H\u0086\nJ\u001d\u0010+\u001a\u00020\t2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000101H\u0086\nJ#\u0010+\u001a\u00020\t2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.0*H\u0086\nJ\u001d\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001¢\u0006\u0002\u00103J\u001a\u00104\u001a\u00020\t2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003J'\u00104\u001a\u00020\t2\u001a\u0010-\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.0'¢\u0006\u0002\u0010/J \u00104\u001a\u00020\t2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.0)J\u001a\u00104\u001a\u00020\t2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000101J \u00104\u001a\u00020\t2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.0*J\u0015\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u00106J\u001b\u00105\u001a\u0002072\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001¢\u0006\u0002\u00108J&\u00109\u001a\u00020\t2\u0018\u0010:\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002070\u0010H\u0086\bø\u0001\u0000J\u0017\u0010;\u001a\u0004\u0018\u00018\u00012\u0006\u0010<\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u0005H\u0002J\u001e\u0010@\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u00020\u0005J\u0019\u0010C\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020DH\u0082\bR\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006F"}, d2 = {"Landroidx/collection/MutableScatterMap;", "K", "V", "Landroidx/collection/ScatterMap;", "initialCapacity", "", "(I)V", "growthLimit", "adjustStorage", "", "asMutableMap", "", "clear", "compute", "key", "computeBlock", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "dropDeletes", "findFirstAvailableSlot", "hash1", "findInsertIndex", "(Ljava/lang/Object;)I", "getOrPut", "defaultValue", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "(Ljava/lang/Object;)V", "keys", "Landroidx/collection/ObjectList;", "Landroidx/collection/ScatterSet;", "", "([Ljava/lang/Object;)V", "", "Lkotlin/sequences/Sequence;", "plusAssign", "from", "pairs", "Lkotlin/Pair;", "([Lkotlin/Pair;)V", "pair", "", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeIf", "predicate", "removeValueAt", "index", "(I)Ljava/lang/Object;", "resizeStorage", "newCapacity", "set", "(Ljava/lang/Object;Ljava/lang/Object;)V", "trim", "writeMetadata", "", "MutableMapWrapper", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableScatterMap<K, V> extends androidx.collection.ScatterMap<K, V> {
    private int growthLimit;

    /* compiled from: ScatterMap.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00120\u0001R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001f\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00112\u0014\u0010\u0017\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0018H\u0016J\u0017\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aR&\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Landroidx/collection/MutableScatterMap$MutableMapWrapper;", "Landroidx/collection/ScatterMap$MapWrapper;", "Landroidx/collection/ScatterMap;", "", "(Landroidx/collection/MutableScatterMap;)V", "entries", "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "values", "", "getValues", "()Ljava/util/Collection;", "clear", "", "put", "key", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class MutableMapWrapper extends androidx.collection.ScatterMap<K, V>.MapWrapper implements java.util.Map<K, V>, kotlin.jvm.internal.markers.KMutableMap {
        final /* synthetic */ androidx.collection.MutableScatterMap<K, V> this$0;

        public MutableMapWrapper(androidx.collection.MutableScatterMap r1) {
                r0 = this;
                r0.this$0 = r1
                androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
                r0.<init>(r1)
                return
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public void clear() {
                r1 = this;
                androidx.collection.MutableScatterMap<K, V> r0 = r1.this$0
                r0.clear()
                return
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        public java.util.Set<java.util.Map.Entry<K, V>> getEntries() {
                r2 = this;
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1 r0 = new androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1
                androidx.collection.MutableScatterMap<K, V> r1 = r2.this$0
                r0.<init>(r1)
                java.util.Set r0 = (java.util.Set) r0
                return r0
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        public java.util.Set<K> getKeys() {
                r2 = this;
                androidx.collection.MutableScatterMap$MutableMapWrapper$keys$1 r0 = new androidx.collection.MutableScatterMap$MutableMapWrapper$keys$1
                androidx.collection.MutableScatterMap<K, V> r1 = r2.this$0
                r0.<init>(r1)
                java.util.Set r0 = (java.util.Set) r0
                return r0
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        public java.util.Collection<V> getValues() {
                r2 = this;
                androidx.collection.MutableScatterMap$MutableMapWrapper$values$1 r0 = new androidx.collection.MutableScatterMap$MutableMapWrapper$values$1
                androidx.collection.MutableScatterMap<K, V> r1 = r2.this$0
                r0.<init>(r1)
                java.util.Collection r0 = (java.util.Collection) r0
                return r0
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public V put(K r2, V r3) {
                r1 = this;
                androidx.collection.MutableScatterMap<K, V> r0 = r1.this$0
                java.lang.Object r2 = r0.put(r2, r3)
                return r2
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public void putAll(java.util.Map<? extends K, ? extends V> r4) {
                r3 = this;
                java.lang.String r0 = "from"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            Ld:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L28
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.Object r0 = r0.getValue()
                r2 = r3
                java.util.Map r2 = (java.util.Map) r2
                r2.put(r1, r0)
                goto Ld
            L28:
                return
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public V remove(java.lang.Object r2) {
                r1 = this;
                androidx.collection.MutableScatterMap<K, V> r0 = r1.this$0
                java.lang.Object r2 = r0.remove(r2)
                return r2
        }
    }

    public MutableScatterMap() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public MutableScatterMap(int r2) {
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

    public /* synthetic */ MutableScatterMap(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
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
            r25 = this;
            r0 = r25
            long[] r1 = r0.metadata
            int r2 = r0._capacity
            java.lang.Object[] r3 = r0.keys
            java.lang.Object[] r4 = r0.values
            androidx.collection.ScatterMapKt.convertMetadataForCleanup(r1, r2)
            r6 = 0
            r7 = r6
            r8 = -1
        L10:
            if (r7 == r2) goto Lfa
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
            r24 = r8
            r8 = r7
            r7 = r24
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
            if (r10 == 0) goto L3e
            int r10 = r10.hashCode()
            goto L3f
        L3e:
            r10 = r6
        L3f:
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
            if (r5 != r11) goto L6f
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
            r1[r5] = r9
            goto L32
        L6f:
            int r5 = r17 >> 3
            r19 = r1[r5]
            r11 = r17 & 7
            int r11 = r11 << 3
            long r21 = r19 >> r11
            long r21 = r21 & r13
            int r18 = (r21 > r15 ? 1 : (r21 == r15 ? 0 : -1))
            if (r18 != 0) goto Lb0
            r8 = r10 & 127(0x7f, float:1.78E-43)
            r21 = r7
            long r6 = (long) r8
            r22 = r2
            r23 = r3
            long r2 = r13 << r11
            long r2 = ~r2
            long r2 = r19 & r2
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
            r2 = r23[r21]
            r23[r17] = r2
            r2 = 0
            r23[r21] = r2
            r3 = r4[r21]
            r4[r17] = r3
            r4[r21] = r2
            r7 = r21
            r8 = r7
            r3 = r22
            r2 = -1
            goto Lea
        Lb0:
            r22 = r2
            r23 = r3
            r21 = r7
            r2 = r10 & 127(0x7f, float:1.78E-43)
            long r2 = (long) r2
            long r6 = r13 << r11
            long r6 = ~r6
            long r6 = r19 & r6
            long r2 = r2 << r11
            long r2 = r2 | r6
            r1[r5] = r2
            r2 = -1
            if (r8 != r2) goto Lce
            int r7 = r21 + 1
            r3 = r22
            int r8 = androidx.collection.ScatterMapKt.findEmptySlot(r1, r7, r3)
            goto Ld0
        Lce:
            r3 = r22
        Ld0:
            r5 = r23[r17]
            r23[r8] = r5
            r5 = r23[r21]
            r23[r17] = r5
            r5 = r23[r8]
            r23[r21] = r5
            r5 = r4[r17]
            r4[r8] = r5
            r5 = r4[r21]
            r4[r17] = r5
            r5 = r4[r8]
            r4[r21] = r5
            int r7 = r21 + (-1)
        Lea:
            int r5 = kotlin.collections.ArraysKt.getLastIndex(r1)
            r6 = 0
            r9 = r1[r6]
            r1[r5] = r9
            int r7 = r7 + 1
            r2 = r3
            r3 = r23
            goto L10
        Lfa:
            r25.initializeGrowth()
            return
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
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r1.keys = r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.values = r2
            return
    }

    private final void resizeStorage(int r21) {
            r20 = this;
            r0 = r20
            long[] r1 = r0.metadata
            java.lang.Object[] r2 = r0.keys
            java.lang.Object[] r3 = r0.values
            int r4 = r0._capacity
            r20.initializeStorage(r21)
            long[] r5 = r0.metadata
            java.lang.Object[] r6 = r0.keys
            java.lang.Object[] r7 = r0.values
            int r8 = r0._capacity
            r10 = 0
        L16:
            if (r10 >= r4) goto L6e
            int r11 = r10 >> 3
            r11 = r1[r11]
            r13 = r10 & 7
            int r13 = r13 << 3
            long r11 = r11 >> r13
            r13 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r13
            r15 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r11 >= 0) goto L69
            r11 = r2[r10]
            if (r11 == 0) goto L33
            int r12 = r11.hashCode()
            goto L34
        L33:
            r12 = 0
        L34:
            r15 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r12 = r12 * r15
            int r15 = r12 << 16
            r12 = r12 ^ r15
            int r15 = r12 >>> 7
            int r15 = r0.findFirstAvailableSlot(r15)
            r12 = r12 & 127(0x7f, float:1.78E-43)
            r16 = r10
            long r9 = (long) r12
            int r12 = r15 >> 3
            r17 = r15 & 7
            int r17 = r17 << 3
            r18 = r5[r12]
            long r13 = r13 << r17
            long r13 = ~r13
            long r13 = r18 & r13
            long r9 = r9 << r17
            long r9 = r9 | r13
            r5[r12] = r9
            int r12 = r15 + (-7)
            r12 = r12 & r8
            r13 = r8 & 7
            int r12 = r12 + r13
            int r12 = r12 >> 3
            r5[r12] = r9
            r6[r15] = r11
            r9 = r3[r16]
            r7[r15] = r9
            goto L6b
        L69:
            r16 = r10
        L6b:
            int r10 = r16 + 1
            goto L16
        L6e:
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

    public final java.util.Map<K, V> asMutableMap() {
            r1 = this;
            androidx.collection.MutableScatterMap$MutableMapWrapper r0 = new androidx.collection.MutableScatterMap$MutableMapWrapper
            r0.<init>(r1)
            java.util.Map r0 = (java.util.Map) r0
            return r0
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
            int r2 = r10._capacity
            r3 = 0
            kotlin.collections.ArraysKt.fill(r1, r3, r0, r2)
            java.lang.Object[] r1 = r10.keys
            int r2 = r10._capacity
            kotlin.collections.ArraysKt.fill(r1, r3, r0, r2)
            r10.initializeGrowth()
            return
    }

    public final V compute(K r4, kotlin.jvm.functions.Function2<? super K, ? super V, ? extends V> r5) {
            r3 = this;
            java.lang.String r0 = "computeBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r3.findInsertIndex(r4)
            if (r0 >= 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 == 0) goto L12
            r2 = 0
            goto L16
        L12:
            java.lang.Object[] r2 = r3.values
            r2 = r2[r0]
        L16:
            java.lang.Object r5 = r5.invoke(r4, r2)
            if (r1 == 0) goto L26
            int r0 = ~r0
            java.lang.Object[] r1 = r3.keys
            r1[r0] = r4
            java.lang.Object[] r4 = r3.values
            r4[r0] = r5
            goto L2a
        L26:
            java.lang.Object[] r4 = r3.values
            r4[r0] = r5
        L2a:
            return r5
    }

    public final int findInsertIndex(K r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            if (r1 == 0) goto Lb
            int r3 = r21.hashCode()
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            int r4 = r3 >>> 7
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0._capacity
            r6 = r4 & r5
            r7 = 0
        L1c:
            long[] r8 = r0.metadata
            int r9 = r6 >> 3
            r10 = r6 & 7
            int r10 = r10 << 3
            r11 = r8[r9]
            long r11 = r11 >>> r10
            r13 = 1
            int r9 = r9 + r13
            r14 = r8[r9]
            int r8 = 64 - r10
            long r8 = r14 << r8
            long r14 = (long) r10
            long r14 = -r14
            r10 = 63
            long r14 = r14 >> r10
            long r8 = r8 & r14
            long r8 = r8 | r11
            long r10 = (long) r3
            r14 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r16 = r10 * r14
            r18 = r3
            long r2 = r8 ^ r16
            long r14 = r2 - r14
            long r2 = ~r2
            long r2 = r2 & r14
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r14
        L4c:
            r16 = 0
            int r19 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r19 == 0) goto L6e
            int r16 = java.lang.Long.numberOfTrailingZeros(r2)
            int r16 = r16 >> 3
            int r16 = r6 + r16
            r16 = r16 & r5
            java.lang.Object[] r12 = r0.keys
            r12 = r12[r16]
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            if (r12 == 0) goto L67
            return r16
        L67:
            r16 = 1
            long r16 = r2 - r16
            long r2 = r2 & r16
            goto L4c
        L6e:
            long r2 = ~r8
            r12 = 6
            long r2 = r2 << r12
            long r2 = r2 & r8
            long r2 = r2 & r14
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto Ld8
            int r1 = r0.findFirstAvailableSlot(r4)
            int r2 = r0.growthLimit
            r5 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L9c
            long[] r2 = r0.metadata
            int r3 = r1 >> 3
            r7 = r2[r3]
            r2 = r1 & 7
            int r2 = r2 << 3
            long r2 = r7 >> r2
            long r2 = r2 & r5
            r7 = 254(0xfe, double:1.255E-321)
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 != 0) goto L95
            goto L9c
        L95:
            r20.adjustStorage()
            int r1 = r0.findFirstAvailableSlot(r4)
        L9c:
            int r2 = r0._size
            int r2 = r2 + r13
            r0._size = r2
            int r2 = r0.growthLimit
            long[] r3 = r0.metadata
            int r4 = r1 >> 3
            r7 = r3[r4]
            r3 = r1 & 7
            int r3 = r3 << 3
            long r7 = r7 >> r3
            long r7 = r7 & r5
            r14 = 128(0x80, double:6.3E-322)
            int r7 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r7 != 0) goto Lb8
            r19 = r13
            goto Lba
        Lb8:
            r19 = 0
        Lba:
            int r2 = r2 - r19
            r0.growthLimit = r2
            long[] r2 = r0.metadata
            int r7 = r0._capacity
            r8 = r2[r4]
            long r5 = r5 << r3
            long r5 = ~r5
            long r5 = r5 & r8
            long r8 = r10 << r3
            long r5 = r5 | r8
            r2[r4] = r5
            int r3 = r1 + (-7)
            r3 = r3 & r7
            r4 = r7 & 7
            int r3 = r3 + r4
            int r3 = r3 >> 3
            r2[r3] = r5
            int r1 = ~r1
            return r1
        Ld8:
            int r7 = r7 + 8
            int r6 = r6 + r7
            r6 = r6 & r5
            r3 = r18
            goto L1c
    }

    public final V getOrPut(K r2, kotlin.jvm.functions.Function0<? extends V> r3) {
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

    public final void minusAssign(androidx.collection.ObjectList<K> r4) {
            r3 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object[] r0 = r4.content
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

    public final void minusAssign(androidx.collection.ScatterSet<K> r14) {
            r13 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Object[] r0 = r14.elements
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

    public final void minusAssign(java.lang.Iterable<? extends K> r2) {
            r1 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.remove(r0)
            goto L9
        L17:
            return
    }

    public final void minusAssign(K r1) {
            r0 = this;
            r0.remove(r1)
            return
    }

    public final void minusAssign(kotlin.sequences.Sequence<? extends K> r2) {
            r1 = this;
            java.lang.String r0 = "keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.remove(r0)
            goto L9
        L17:
            return
    }

    public final void minusAssign(K[] r4) {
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

    public final void plusAssign(androidx.collection.ScatterMap<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.putAll(r2)
            return
    }

    public final void plusAssign(java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r2) {
            r1 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.putAll(r2)
            return
    }

    public final void plusAssign(java.util.Map<K, ? extends V> r2) {
            r1 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.putAll(r2)
            return
    }

    public final void plusAssign(kotlin.Pair<? extends K, ? extends V> r2) {
            r1 = this;
            java.lang.String r0 = "pair"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r1.set(r0, r2)
            return
    }

    public final void plusAssign(kotlin.sequences.Sequence<? extends kotlin.Pair<? extends K, ? extends V>> r2) {
            r1 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.putAll(r2)
            return
    }

    public final void plusAssign(kotlin.Pair<? extends K, ? extends V>[] r2) {
            r1 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.putAll(r2)
            return
    }

    public final V put(K r4, V r5) {
            r3 = this;
            int r0 = r3.findInsertIndex(r4)
            if (r0 >= 0) goto L7
            int r0 = ~r0
        L7:
            java.lang.Object[] r1 = r3.values
            r1 = r1[r0]
            java.lang.Object[] r2 = r3.keys
            r2[r0] = r4
            java.lang.Object[] r4 = r3.values
            r4[r0] = r5
            return r1
    }

    public final void putAll(androidx.collection.ScatterMap<K, V> r15) {
            r14 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.Object[] r0 = r15.keys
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

    public final void putAll(java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r3) {
            r2 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r3.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.component1()
            java.lang.Object r0 = r0.component2()
            r2.set(r1, r0)
            goto L9
        L21:
            return
    }

    public final void putAll(java.util.Map<K, ? extends V> r3) {
            r2 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r2.set(r1, r0)
            goto Ld
        L25:
            return
    }

    public final void putAll(kotlin.sequences.Sequence<? extends kotlin.Pair<? extends K, ? extends V>> r3) {
            r2 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r3.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.component1()
            java.lang.Object r0 = r0.component2()
            r2.set(r1, r0)
            goto L9
        L21:
            return
    }

    public final void putAll(kotlin.Pair<? extends K, ? extends V>[] r5) {
            r4 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L19
            r2 = r5[r1]
            java.lang.Object r3 = r2.component1()
            java.lang.Object r2 = r2.component2()
            r4.set(r3, r2)
            int r1 = r1 + 1
            goto L7
        L19:
            return
    }

    public final V remove(K r15) {
            r14 = this;
            r0 = r14
            androidx.collection.ScatterMap r0 = (androidx.collection.ScatterMap) r0
            r1 = 0
            if (r15 == 0) goto Lb
            int r2 = r15.hashCode()
            goto Lc
        Lb:
            r2 = r1
        Lc:
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r2 = r2 * r3
            int r3 = r2 << 16
            r2 = r2 ^ r3
            r3 = r2 & 127(0x7f, float:1.78E-43)
            int r4 = r0._capacity
            int r2 = r2 >>> 7
        L19:
            r2 = r2 & r4
            long[] r5 = r0.metadata
            int r6 = r2 >> 3
            r7 = r2 & 7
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
            long r7 = (long) r3
            r9 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r7 = r7 * r9
            long r7 = r7 ^ r5
            long r9 = r7 - r9
            long r7 = ~r7
            long r7 = r7 & r9
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
        L46:
            r11 = 0
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r13 == 0) goto L65
            int r11 = java.lang.Long.numberOfTrailingZeros(r7)
            int r11 = r11 >> 3
            int r11 = r11 + r2
            r11 = r11 & r4
            java.lang.Object[] r12 = r0.keys
            r12 = r12[r11]
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r15)
            if (r12 == 0) goto L5f
            goto L6f
        L5f:
            r11 = 1
            long r11 = r7 - r11
            long r7 = r7 & r11
            goto L46
        L65:
            long r7 = ~r5
            r13 = 6
            long r7 = r7 << r13
            long r5 = r5 & r7
            long r5 = r5 & r9
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 == 0) goto L78
            r11 = -1
        L6f:
            if (r11 < 0) goto L76
            java.lang.Object r15 = r14.removeValueAt(r11)
            return r15
        L76:
            r15 = 0
            return r15
        L78:
            int r1 = r1 + 8
            int r2 = r2 + r1
            goto L19
    }

    public final boolean remove(K r19, V r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r0
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            if (r1 == 0) goto Le
            int r4 = r19.hashCode()
            goto Lf
        Le:
            r4 = 0
        Lf:
            r5 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r4 = r4 * r5
            int r5 = r4 << 16
            r4 = r4 ^ r5
            r5 = r4 & 127(0x7f, float:1.78E-43)
            int r6 = r2._capacity
            int r4 = r4 >>> 7
            r4 = r4 & r6
            r7 = 0
        L1e:
            long[] r8 = r2.metadata
            int r9 = r4 >> 3
            r10 = r4 & 7
            int r10 = r10 << 3
            r11 = r8[r9]
            long r11 = r11 >>> r10
            r13 = 1
            int r9 = r9 + r13
            r14 = r8[r9]
            int r8 = 64 - r10
            long r8 = r14 << r8
            long r14 = (long) r10
            long r14 = -r14
            r10 = 63
            long r14 = r14 >> r10
            long r8 = r8 & r14
            long r8 = r8 | r11
            long r10 = (long) r5
            r14 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r10 = r10 * r14
            long r10 = r10 ^ r8
            long r14 = r10 - r14
            long r10 = ~r10
            long r10 = r10 & r14
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r14
        L4a:
            r16 = 0
            int r12 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r12 == 0) goto L6a
            int r12 = java.lang.Long.numberOfTrailingZeros(r10)
            int r12 = r12 >> 3
            int r12 = r12 + r4
            r12 = r12 & r6
            java.lang.Object[] r3 = r2.keys
            r3 = r3[r12]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r3 == 0) goto L63
            goto L74
        L63:
            r16 = 1
            long r16 = r10 - r16
            long r10 = r10 & r16
            goto L4a
        L6a:
            long r10 = ~r8
            r3 = 6
            long r10 = r10 << r3
            long r8 = r8 & r10
            long r8 = r8 & r14
            int r3 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r3 == 0) goto L88
            r12 = -1
        L74:
            if (r12 < 0) goto L86
            java.lang.Object[] r1 = r0.values
            r1 = r1[r12]
            r3 = r20
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L86
            r0.removeValueAt(r12)
            return r13
        L86:
            r8 = 0
            return r8
        L88:
            r3 = r20
            r8 = 0
            int r7 = r7 + 8
            int r4 = r4 + r7
            r4 = r4 & r6
            goto L1e
    }

    public final void removeIf(kotlin.jvm.functions.Function2<? super K, ? super V, java.lang.Boolean> r14) {
            r13 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r0 = r13
            androidx.collection.ScatterMap r0 = (androidx.collection.ScatterMap) r0
            long[] r0 = r0.metadata
            int r1 = r0.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L5b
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
            if (r6 == 0) goto L56
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2b:
            if (r8 >= r6) goto L54
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L50
            int r9 = r3 << 3
            int r9 = r9 + r8
            java.lang.Object[] r10 = r13.keys
            r10 = r10[r9]
            java.lang.Object[] r11 = r13.values
            r11 = r11[r9]
            java.lang.Object r10 = r14.invoke(r10, r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L50
            r13.removeValueAt(r9)
        L50:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2b
        L54:
            if (r6 != r7) goto L5b
        L56:
            if (r3 == r1) goto L5b
            int r3 = r3 + 1
            goto L11
        L5b:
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
            java.lang.Object[] r0 = r8.keys
            r1 = 0
            r0[r9] = r1
            java.lang.Object[] r0 = r8.values
            r0 = r0[r9]
            java.lang.Object[] r2 = r8.values
            r2[r9] = r1
            return r0
    }

    public final void set(K r3, V r4) {
            r2 = this;
            int r0 = r2.findInsertIndex(r3)
            if (r0 >= 0) goto L7
            int r0 = ~r0
        L7:
            java.lang.Object[] r1 = r2.keys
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
