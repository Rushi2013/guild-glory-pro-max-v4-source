package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateMap.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016J\"\u0010\u000b\u001a\u00020\t2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016J\u001d\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002J\"\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016J\u001b\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0012H\u0096\u0002J\u001c\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016J\"\u0010\u0014\u001a\u00020\u000f2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016J\"\u0010\u0015\u001a\u00020\u000f2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotMapEntrySet;", "K", "V", "Landroidx/compose/runtime/snapshots/SnapshotMapSet;", "", "map", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;)V", "add", "", "element", "addAll", "elements", "", "contains", "", "containsAll", "iterator", "", "remove", "removeAll", "retainAll", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnapshotMapEntrySet<K, V> extends androidx.compose.runtime.snapshots.SnapshotMapSet<K, V, java.util.Map.Entry<K, V>> {
    public SnapshotMapEntrySet(androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public java.lang.Void add(java.util.Map.Entry<K, V> r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Void r1 = r0.add(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public java.lang.Void addAll(java.util.Collection<? extends java.util.Map.Entry<K, V>> r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(java.util.Collection r1) {
            r0 = this;
            java.lang.Void r1 = r0.addAll(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMapEntry(r2)
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r2 = r1.contains(r2)
            return r2
    }

    public boolean contains(java.util.Map.Entry<K, V> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r2.getMap()
            java.lang.Object r1 = r3.getKey()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            return r3
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L28
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L15
            r1 = 0
        L28:
            return r1
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r3 = this;
            androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator r0 = new androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator
            androidx.compose.runtime.snapshots.SnapshotStateMap r1 = r3.getMap()
            androidx.compose.runtime.snapshots.SnapshotStateMap r2 = r3.getMap()
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = r2.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r2.getMap$runtime_release()
            java.util.Set r2 = r2.entrySet()
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r2
            java.util.Iterator r2 = r2.iterator()
            r0.<init>(r1, r2)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(java.lang.Object r2) {
            r1 = this;
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMapEntry(r2)
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r2 = r1.remove(r2)
            return r2
    }

    public boolean remove(java.util.Map.Entry<K, V> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r1.getMap()
            java.lang.Object r2 = r2.getKey()
            java.lang.Object r2 = r0.remove(r2)
            if (r2 == 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r5) {
            r4 = this;
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
        L5:
            r1 = r0
        L6:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            androidx.compose.runtime.snapshots.SnapshotStateMap r3 = r4.getMap()
            java.lang.Object r2 = r2.getKey()
            java.lang.Object r2 = r3.remove(r2)
            if (r2 != 0) goto L22
            if (r1 == 0) goto L5
        L22:
            r1 = 1
            goto L6
        L24:
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r13) {
            r12 = this;
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r13, r0)
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
            r1 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Map r1 = (java.util.Map) r1
            java.util.Iterator r13 = r13.iterator()
        L1d:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r13.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            java.lang.Object r2 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r1.put(r2, r0)
            goto L1d
        L41:
            androidx.compose.runtime.snapshots.SnapshotStateMap r13 = r12.getMap()
            r0 = 0
            r2 = r0
        L47:
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.StateRecord r4 = r13.getFirstStateRecord()     // Catch: java.lang.Throwable -> L108
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: java.lang.Throwable -> L108
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> L108
            androidx.compose.runtime.snapshots.StateRecord r4 = (androidx.compose.runtime.snapshots.StateRecord) r4     // Catch: java.lang.Throwable -> L108
            androidx.compose.runtime.snapshots.StateRecord r4 = androidx.compose.runtime.snapshots.SnapshotKt.current(r4)     // Catch: java.lang.Throwable -> L108
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> L108
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r5 = r4.getMap$runtime_release()     // Catch: java.lang.Throwable -> L108
            int r4 = r4.getModification$runtime_release()     // Catch: java.lang.Throwable -> L108
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L108
            monitor-exit(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r3 = r5.builder()
            r6 = r3
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r7 = r13.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L7c:
            boolean r8 = r7.hasNext()
            r9 = 1
            if (r8 == 0) goto Lae
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r10 = r8.getKey()
            boolean r10 = r1.containsKey(r10)
            if (r10 == 0) goto La5
            java.lang.Object r10 = r8.getKey()
            java.lang.Object r10 = r1.get(r10)
            java.lang.Object r11 = r8.getValue()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 != 0) goto L7c
        La5:
            java.lang.Object r2 = r8.getKey()
            r6.remove(r2)
            r2 = r9
            goto L7c
        Lae:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r3 = r3.build()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r5 != 0) goto L107
            androidx.compose.runtime.snapshots.StateRecord r5 = r13.getFirstStateRecord()
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5
            androidx.compose.runtime.snapshots.StateRecord r5 = (androidx.compose.runtime.snapshots.StateRecord) r5
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r7 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L104
            androidx.compose.runtime.snapshots.Snapshot r7 = r7.getCurrent()     // Catch: java.lang.Throwable -> L104
            r8 = r13
            androidx.compose.runtime.snapshots.StateObject r8 = (androidx.compose.runtime.snapshots.StateObject) r8     // Catch: java.lang.Throwable -> L104
            androidx.compose.runtime.snapshots.StateRecord r5 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r5, r8, r7)     // Catch: java.lang.Throwable -> L104
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5     // Catch: java.lang.Throwable -> L104
            java.lang.Object r8 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L104
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L104
            int r10 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> L101
            if (r10 != r4) goto Lf5
            r5.setMap$runtime_release(r3)     // Catch: java.lang.Throwable -> L101
            int r3 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> L101
            int r3 = r3 + r9
            r5.setModification$runtime_release(r3)     // Catch: java.lang.Throwable -> L101
            goto Lf6
        Lf5:
            r9 = r0
        Lf6:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L104
            monitor-exit(r6)
            r3 = r13
            androidx.compose.runtime.snapshots.StateObject r3 = (androidx.compose.runtime.snapshots.StateObject) r3
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r7, r3)
            if (r9 == 0) goto L47
            goto L107
        L101:
            r13 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L104
            throw r13     // Catch: java.lang.Throwable -> L104
        L104:
            r13 = move-exception
            monitor-exit(r6)
            throw r13
        L107:
            return r2
        L108:
            r13 = move-exception
            monitor-exit(r3)
            throw r13
    }
}
