package androidx.collection;
/* compiled from: ScatterSet.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u00011B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u000b\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010J\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016J\u0006\u0010\u0017\u001a\u00020\u0013J\r\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0004H\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0016\u0010\"\u001a\u00020\u00132\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010#J\u0017\u0010\"\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002J\u0017\u0010\"\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u001e\u0010\"\u001a\u00020\u00132\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000eH\u0086\u0002¢\u0006\u0002\u0010$J\u0017\u0010\"\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0086\u0002J\u0017\u0010\"\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\u0002J\u0016\u0010%\u001a\u00020\u00132\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010#J\u0017\u0010%\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002J\u0017\u0010%\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u001e\u0010%\u001a\u00020\u00132\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000eH\u0086\u0002¢\u0006\u0002\u0010$J\u0017\u0010%\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0086\u0002J\u0017\u0010%\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\u0002J\u0013\u0010&\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u0014\u0010'\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0014\u0010'\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010'\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e¢\u0006\u0002\u0010\u000fJ\u0014\u0010'\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010J\u0014\u0010'\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0004H\u0001J \u0010*\u001a\u00020\u00132\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0,H\u0086\bø\u0001\u0000J\u0015\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0004H\u0000¢\u0006\u0002\b/J\b\u00100\u001a\u00020\u0004H\u0007R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/MutableScatterSet;", "E", "Landroidx/collection/ScatterSet;", "initialCapacity", "", "(I)V", "growthLimit", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "Landroidx/collection/ObjectList;", "", "([Ljava/lang/Object;)Z", "", "Lkotlin/sequences/Sequence;", "adjustStorage", "", "adjustStorage$collection", "asMutableSet", "", "clear", "dropDeletes", "dropDeletes$collection", "findAbsoluteInsertIndex", "(Ljava/lang/Object;)I", "findFirstAvailableSlot", "hash1", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "(Ljava/lang/Object;)V", "([Ljava/lang/Object;)V", "plusAssign", "remove", "removeAll", "removeElementAt", "index", "removeIf", "predicate", "Lkotlin/Function1;", "resizeStorage", "newCapacity", "resizeStorage$collection", "trim", "MutableSetWrapper", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableScatterSet<E> extends androidx.collection.ScatterSet<E> {
    private int growthLimit;

    /* compiled from: ScatterSet.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f0\u0001R\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0096\u0002J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016J\u0016\u0010\u0012\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¨\u0006\u0013"}, d2 = {"Landroidx/collection/MutableScatterSet$MutableSetWrapper;", "Landroidx/collection/ScatterSet$SetWrapper;", "Landroidx/collection/ScatterSet;", "", "(Landroidx/collection/MutableScatterSet;)V", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "", "clear", "", "iterator", "", "remove", "removeAll", "retainAll", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class MutableSetWrapper extends androidx.collection.ScatterSet<E>.SetWrapper implements java.util.Set<E>, kotlin.jvm.internal.markers.KMutableSet {
        final /* synthetic */ androidx.collection.MutableScatterSet<E> this$0;

        public MutableSetWrapper(androidx.collection.MutableScatterSet r1) {
                r0 = this;
                r0.this$0 = r1
                androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
                r0.<init>(r1)
                return
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public boolean add(E r2) {
                r1 = this;
                androidx.collection.MutableScatterSet<E> r0 = r1.this$0
                boolean r2 = r0.add(r2)
                return r2
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public boolean addAll(java.util.Collection<? extends E> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                androidx.collection.MutableScatterSet<E> r0 = r1.this$0
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                boolean r2 = r0.addAll(r2)
                return r2
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public void clear() {
                r1 = this;
                androidx.collection.MutableScatterSet<E> r0 = r1.this$0
                r0.clear()
                return
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<E> iterator() {
                r2 = this;
                androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1 r0 = new androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1
                androidx.collection.MutableScatterSet<E> r1 = r2.this$0
                r0.<init>(r1)
                java.util.Iterator r0 = (java.util.Iterator) r0
                return r0
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public boolean remove(java.lang.Object r2) {
                r1 = this;
                androidx.collection.MutableScatterSet<E> r0 = r1.this$0
                boolean r2 = r0.remove(r2)
                return r2
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public boolean removeAll(java.util.Collection<? extends java.lang.Object> r4) {
                r3 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                androidx.collection.MutableScatterSet<E> r0 = r3.this$0
                int r0 = r0.getSize()
                java.util.Iterator r4 = r4.iterator()
            Lf:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r4.next()
                androidx.collection.MutableScatterSet<E> r2 = r3.this$0
                r2.minusAssign(r1)
                goto Lf
            L1f:
                androidx.collection.MutableScatterSet<E> r4 = r3.this$0
                int r4 = r4.getSize()
                if (r0 == r4) goto L29
                r4 = 1
                goto L2a
            L29:
                r4 = 0
            L2a:
                return r4
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public boolean retainAll(java.util.Collection<? extends java.lang.Object> r18) {
                r17 = this;
                r0 = r18
                java.lang.String r1 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                r1 = r17
                androidx.collection.MutableScatterSet<E> r2 = r1.this$0
                r3 = r2
                androidx.collection.ScatterSet r3 = (androidx.collection.ScatterSet) r3
                long[] r3 = r3.metadata
                int r4 = r3.length
                int r4 = r4 + (-2)
                r5 = 0
                if (r4 < 0) goto L5a
                r6 = r5
                r7 = r6
            L18:
                r8 = r3[r6]
                long r10 = ~r8
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L54
                int r10 = r6 - r4
                int r10 = ~r10
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r5
            L32:
                if (r12 >= r10) goto L52
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L4e
                int r13 = r6 << 3
                int r13 = r13 + r12
                java.lang.Object[] r14 = r2.elements
                r14 = r14[r13]
                boolean r14 = r0.contains(r14)
                if (r14 != 0) goto L4e
                r2.removeElementAt(r13)
                r7 = 1
            L4e:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L32
            L52:
                if (r10 != r11) goto L5b
            L54:
                if (r6 == r4) goto L59
                int r6 = r6 + 1
                goto L18
            L59:
                r5 = r7
            L5a:
                r7 = r5
            L5b:
                return r7
        }
    }

    public MutableScatterSet() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public MutableScatterSet(int r2) {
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

    public /* synthetic */ MutableScatterSet(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 6
        L5:
            r0.<init>(r1)
            return
    }

    private final int findAbsoluteInsertIndex(E r21) {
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
            java.lang.Object[] r12 = r0.elements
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
            if (r2 == 0) goto Ld7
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
            r20.adjustStorage$collection()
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
            return r1
        Ld7:
            int r7 = r7 + 8
            int r6 = r6 + r7
            r6 = r6 & r5
            r3 = r18
            goto L1c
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
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.elements = r2
            return
    }

    public final boolean add(E r4) {
            r3 = this;
            int r0 = r3.getSize()
            int r1 = r3.findAbsoluteInsertIndex(r4)
            java.lang.Object[] r2 = r3.elements
            r2[r1] = r4
            int r4 = r3.getSize()
            if (r4 == r0) goto L14
            r4 = 1
            goto L15
        L14:
            r4 = 0
        L15:
            return r4
    }

    public final boolean addAll(androidx.collection.ObjectList<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.plusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean addAll(androidx.collection.ScatterSet<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.plusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean addAll(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.plusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean addAll(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.plusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean addAll(E[] r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.plusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final void adjustStorage$collection() {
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
            r6.dropDeletes$collection()
            goto L35
        L2c:
            int r0 = r6._capacity
            int r0 = androidx.collection.ScatterMapKt.nextCapacity(r0)
            r6.resizeStorage$collection(r0)
        L35:
            return
    }

    public final java.util.Set<E> asMutableSet() {
            r1 = this;
            androidx.collection.MutableScatterSet$MutableSetWrapper r0 = new androidx.collection.MutableScatterSet$MutableSetWrapper
            r0.<init>(r1)
            java.util.Set r0 = (java.util.Set) r0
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
            java.lang.Object[] r1 = r10.elements
            r2 = 0
            int r3 = r10._capacity
            kotlin.collections.ArraysKt.fill(r1, r2, r0, r3)
            r10.initializeGrowth()
            return
    }

    public final void dropDeletes$collection() {
            r27 = this;
            r0 = r27
            long[] r1 = r0.metadata
            int r2 = r0._capacity
            java.lang.Object[] r3 = r0.elements
            androidx.collection.ScatterMapKt.convertMetadataForCleanup(r1, r2)
            r5 = 0
            r6 = r5
            r7 = -1
        Le:
            if (r6 == r2) goto Le5
            int r8 = r6 >> 3
            r9 = r1[r8]
            r11 = r6 & 7
            int r11 = r11 << 3
            long r9 = r9 >> r11
            r12 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r12
            r14 = 128(0x80, double:6.3E-322)
            int r16 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r16 != 0) goto L2a
            int r7 = r6 + 1
            r26 = r7
            r7 = r6
            r6 = r26
            goto Le
        L2a:
            r16 = 254(0xfe, double:1.255E-321)
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 == 0) goto L33
        L30:
            int r6 = r6 + 1
            goto Le
        L33:
            r9 = r3[r6]
            if (r9 == 0) goto L3c
            int r9 = r9.hashCode()
            goto L3d
        L3c:
            r9 = r5
        L3d:
            r10 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r9 = r9 * r10
            int r10 = r9 << 16
            r9 = r9 ^ r10
            int r10 = r9 >>> 7
            int r16 = r0.findFirstAvailableSlot(r10)
            r10 = r10 & r2
            int r17 = r16 - r10
            r17 = r17 & r2
            int r4 = r17 / 8
            int r10 = r6 - r10
            r10 = r10 & r2
            int r10 = r10 / 8
            r18 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            r20 = -9223372036854775808
            if (r4 != r10) goto L78
            r4 = r9 & 127(0x7f, float:1.78E-43)
            long r9 = (long) r4
            r14 = r1[r8]
            long r12 = r12 << r11
            long r12 = ~r12
            long r12 = r12 & r14
            long r9 = r9 << r11
            long r9 = r9 | r12
            r1[r8] = r9
            int r4 = kotlin.collections.ArraysKt.getLastIndex(r1)
            r8 = r1[r5]
            long r8 = r8 & r18
            long r8 = r8 | r20
            r1[r4] = r8
            goto L30
        L78:
            int r4 = r16 >> 3
            r22 = r1[r4]
            r10 = r16 & 7
            int r10 = r10 << 3
            long r24 = r22 >> r10
            long r24 = r24 & r12
            int r17 = (r24 > r14 ? 1 : (r24 == r14 ? 0 : -1))
            if (r17 != 0) goto Lae
            r7 = r9 & 127(0x7f, float:1.78E-43)
            r24 = r6
            long r5 = (long) r7
            long r14 = r12 << r10
            long r14 = ~r14
            long r14 = r22 & r14
            long r5 = r5 << r10
            long r5 = r5 | r14
            r1[r4] = r5
            r4 = r1[r8]
            long r6 = r12 << r11
            long r6 = ~r6
            long r4 = r4 & r6
            r6 = 128(0x80, double:6.3E-322)
            long r6 = r6 << r11
            long r4 = r4 | r6
            r1[r8] = r4
            r4 = r3[r24]
            r3[r16] = r4
            r4 = 0
            r3[r24] = r4
            r6 = r24
            r7 = r6
            r4 = -1
            goto Ld3
        Lae:
            r24 = r6
            r5 = r9 & 127(0x7f, float:1.78E-43)
            long r5 = (long) r5
            long r8 = r12 << r10
            long r8 = ~r8
            long r8 = r22 & r8
            long r5 = r5 << r10
            long r5 = r5 | r8
            r1[r4] = r5
            r4 = -1
            if (r7 != r4) goto Lc5
            int r6 = r24 + 1
            int r7 = androidx.collection.ScatterMapKt.findEmptySlot(r1, r6, r2)
        Lc5:
            r5 = r3[r16]
            r3[r7] = r5
            r5 = r3[r24]
            r3[r16] = r5
            r5 = r3[r7]
            r3[r24] = r5
            int r6 = r24 + (-1)
        Ld3:
            int r5 = kotlin.collections.ArraysKt.getLastIndex(r1)
            r8 = 0
            r9 = r1[r8]
            long r9 = r9 & r18
            long r9 = r9 | r20
            r1[r5] = r9
            int r6 = r6 + 1
            r5 = r8
            goto Le
        Le5:
            r27.initializeGrowth()
            return
    }

    public final void minusAssign(androidx.collection.ObjectList<E> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object[] r0 = r4.content
            int r4 = r4._size
            r1 = 0
        La:
            if (r1 >= r4) goto L14
            r2 = r0[r1]
            r3.minusAssign(r2)
            int r1 = r1 + 1
            goto La
        L14:
            return
    }

    public final void minusAssign(androidx.collection.ScatterSet<E> r14) {
            r13 = this;
            java.lang.String r0 = "elements"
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
            r13.minusAssign(r9)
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

    public final void minusAssign(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.minusAssign(r0)
            goto L9
        L17:
            return
    }

    public final void minusAssign(E r15) {
            r14 = this;
            r0 = r14
            androidx.collection.ScatterSet r0 = (androidx.collection.ScatterSet) r0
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
            java.lang.Object[] r12 = r0.elements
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
            if (r5 == 0) goto L75
            r11 = -1
        L6f:
            if (r11 < 0) goto L74
            r14.removeElementAt(r11)
        L74:
            return
        L75:
            int r1 = r1 + 8
            int r2 = r2 + r1
            goto L19
    }

    public final void minusAssign(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.minusAssign(r0)
            goto L9
        L17:
            return
    }

    public final void minusAssign(E[] r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r4[r1]
            r3.minusAssign(r2)
            int r1 = r1 + 1
            goto L7
        L11:
            return
    }

    public final void plusAssign(androidx.collection.ObjectList<E> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object[] r0 = r4.content
            int r4 = r4._size
            r1 = 0
        La:
            if (r1 >= r4) goto L14
            r2 = r0[r1]
            r3.plusAssign(r2)
            int r1 = r1 + 1
            goto La
        L14:
            return
    }

    public final void plusAssign(androidx.collection.ScatterSet<E> r14) {
            r13 = this;
            java.lang.String r0 = "elements"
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
            r13.plusAssign(r9)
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

    public final void plusAssign(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.plusAssign(r0)
            goto L9
        L17:
            return
    }

    public final void plusAssign(E r3) {
            r2 = this;
            int r0 = r2.findAbsoluteInsertIndex(r3)
            java.lang.Object[] r1 = r2.elements
            r1[r0] = r3
            return
    }

    public final void plusAssign(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.plusAssign(r0)
            goto L9
        L17:
            return
    }

    public final void plusAssign(E[] r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r4[r1]
            r3.plusAssign(r2)
            int r1 = r1 + 1
            goto L7
        L11:
            return
    }

    public final boolean remove(E r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r0
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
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
            java.lang.Object[] r3 = r2.elements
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
            if (r3 == 0) goto L7f
            r12 = -1
        L74:
            if (r12 < 0) goto L78
            r3 = r13
            goto L79
        L78:
            r3 = 0
        L79:
            if (r3 == 0) goto L7e
            r0.removeElementAt(r12)
        L7e:
            return r3
        L7f:
            int r7 = r7 + 8
            int r4 = r4 + r7
            r4 = r4 & r6
            goto L1e
    }

    public final boolean removeAll(androidx.collection.ObjectList<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.minusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean removeAll(androidx.collection.ScatterSet<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.minusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean removeAll(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.minusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean removeAll(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.minusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final boolean removeAll(E[] r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.getSize()
            r1.minusAssign(r2)
            int r2 = r1.getSize()
            if (r0 == r2) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
    }

    public final void removeElementAt(int r9) {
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
            java.lang.Object[] r0 = r8.elements
            r1 = 0
            r0[r9] = r1
            return
    }

    public final void removeIf(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r15) {
            r14 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.Object[] r0 = r14.elements
            r1 = r14
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            long[] r1 = r1.metadata
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L57
            r3 = 0
            r4 = r3
        L13:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L52
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2d:
            if (r9 >= r7) goto L50
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            java.lang.Object r11 = r15.invoke(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L4c
            r14.removeElementAt(r10)
        L4c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2d
        L50:
            if (r7 != r8) goto L57
        L52:
            if (r4 == r2) goto L57
            int r4 = r4 + 1
            goto L13
        L57:
            return
    }

    public final void resizeStorage$collection(int r20) {
            r19 = this;
            r0 = r19
            long[] r1 = r0.metadata
            java.lang.Object[] r2 = r0.elements
            int r3 = r0._capacity
            r19.initializeStorage(r20)
            long[] r4 = r0.metadata
            java.lang.Object[] r5 = r0.elements
            int r6 = r0._capacity
            r7 = 0
            r8 = r7
        L13:
            if (r8 >= r3) goto L62
            int r9 = r8 >> 3
            r9 = r1[r9]
            r11 = r8 & 7
            int r11 = r11 << 3
            long r9 = r9 >> r11
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r13 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 >= 0) goto L5f
            r9 = r2[r8]
            if (r9 == 0) goto L30
            int r10 = r9.hashCode()
            goto L31
        L30:
            r10 = r7
        L31:
            r13 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r10 = r10 * r13
            int r13 = r10 << 16
            r10 = r10 ^ r13
            int r13 = r10 >>> 7
            int r13 = r0.findFirstAvailableSlot(r13)
            r10 = r10 & 127(0x7f, float:1.78E-43)
            long r14 = (long) r10
            int r10 = r13 >> 3
            r16 = r13 & 7
            int r16 = r16 << 3
            r17 = r4[r10]
            long r11 = r11 << r16
            long r11 = ~r11
            long r11 = r17 & r11
            long r14 = r14 << r16
            long r11 = r11 | r14
            r4[r10] = r11
            int r10 = r13 + (-7)
            r10 = r10 & r6
            r14 = r6 & 7
            int r10 = r10 + r14
            int r10 = r10 >> 3
            r4[r10] = r11
            r5[r13] = r9
        L5f:
            int r8 = r8 + 1
            goto L13
        L62:
            return
    }

    public final int trim() {
            r2 = this;
            int r0 = r2._capacity
            int r1 = r2._size
            int r1 = androidx.collection.ScatterMapKt.unloadedCapacity(r1)
            int r1 = androidx.collection.ScatterMapKt.normalizeCapacity(r1)
            if (r1 >= r0) goto L15
            r2.resizeStorage$collection(r1)
            int r1 = r2._capacity
            int r0 = r0 - r1
            return r0
        L15:
            r0 = 0
            return r0
    }
}
