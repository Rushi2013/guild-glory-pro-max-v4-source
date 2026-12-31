package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateMap.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00020\u0003B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013H\u0096\u0002J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0015\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016J\u0016\u0010\u0016\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotMapValueSet;", "K", "V", "Landroidx/compose/runtime/snapshots/SnapshotMapSet;", "map", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;)V", "add", "", "element", "(Ljava/lang/Object;)Ljava/lang/Void;", "addAll", "elements", "", "contains", "", "(Ljava/lang/Object;)Z", "containsAll", "iterator", "Landroidx/compose/runtime/snapshots/StateMapMutableValuesIterator;", "remove", "removeAll", "retainAll", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnapshotMapValueSet<K, V> extends androidx.compose.runtime.snapshots.SnapshotMapSet<K, V, V> {
    public SnapshotMapValueSet(androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // java.util.Set, java.util.Collection
    public java.lang.Void add(V r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.Void r1 = r0.add(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public java.lang.Void addAll(java.util.Collection<? extends V> r1) {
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
    public boolean contains(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r1.getMap()
            boolean r2 = r0.containsValue(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r4) {
            r3 = this;
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r0 = r4 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L2a
        L11:
            java.util.Iterator r4 = r4.iterator()
        L15:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r4.next()
            androidx.compose.runtime.snapshots.SnapshotStateMap r2 = r3.getMap()
            boolean r0 = r2.containsValue(r0)
            if (r0 != 0) goto L15
            r1 = 0
        L2a:
            return r1
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public androidx.compose.runtime.snapshots.StateMapMutableValuesIterator<K, V> iterator() {
            r3 = this;
            androidx.compose.runtime.snapshots.StateMapMutableValuesIterator r0 = new androidx.compose.runtime.snapshots.StateMapMutableValuesIterator
            androidx.compose.runtime.snapshots.SnapshotStateMap r1 = r3.getMap()
            androidx.compose.runtime.snapshots.SnapshotStateMap r2 = r3.getMap()
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = r2.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r2.getMap$runtime_release()
            java.util.Set r2 = r2.entrySet()
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r2
            java.util.Iterator r2 = r2.iterator()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            androidx.compose.runtime.snapshots.StateMapMutableValuesIterator r0 = r1.iterator()
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r1.getMap()
            boolean r2 = r0.removeValue$runtime_release(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r12) {
            r11 = this;
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Set r12 = kotlin.collections.CollectionsKt.toSet(r12)
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r11.getMap()
            r1 = 0
            r2 = r1
        Lc:
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.StateRecord r4 = r0.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.StateRecord r4 = (androidx.compose.runtime.snapshots.StateRecord) r4     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.StateRecord r4 = androidx.compose.runtime.snapshots.SnapshotKt.current(r4)     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r5 = r4.getMap$runtime_release()     // Catch: java.lang.Throwable -> Lbb
            int r4 = r4.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lbb
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
            monitor-exit(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r3 = r5.builder()
            r6 = r3
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r7 = r0.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L41:
            boolean r8 = r7.hasNext()
            r9 = 1
            if (r8 == 0) goto L61
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r10 = r8.getValue()
            boolean r10 = r12.contains(r10)
            if (r10 == 0) goto L41
            java.lang.Object r2 = r8.getKey()
            r6.remove(r2)
            r2 = r9
            goto L41
        L61:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r3 = r3.build()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r5 != 0) goto Lba
            androidx.compose.runtime.snapshots.StateRecord r5 = r0.getFirstStateRecord()
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5
            androidx.compose.runtime.snapshots.StateRecord r5 = (androidx.compose.runtime.snapshots.StateRecord) r5
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r7 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> Lb7
            androidx.compose.runtime.snapshots.Snapshot r7 = r7.getCurrent()     // Catch: java.lang.Throwable -> Lb7
            r8 = r0
            androidx.compose.runtime.snapshots.StateObject r8 = (androidx.compose.runtime.snapshots.StateObject) r8     // Catch: java.lang.Throwable -> Lb7
            androidx.compose.runtime.snapshots.StateRecord r5 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r5, r8, r7)     // Catch: java.lang.Throwable -> Lb7
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r8 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> Lb7
            monitor-enter(r8)     // Catch: java.lang.Throwable -> Lb7
            int r10 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lb4
            if (r10 != r4) goto La8
            r5.setMap$runtime_release(r3)     // Catch: java.lang.Throwable -> Lb4
            int r3 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lb4
            int r3 = r3 + r9
            r5.setModification$runtime_release(r3)     // Catch: java.lang.Throwable -> Lb4
            goto La9
        La8:
            r9 = r1
        La9:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r6)
            r3 = r0
            androidx.compose.runtime.snapshots.StateObject r3 = (androidx.compose.runtime.snapshots.StateObject) r3
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r7, r3)
            if (r9 == 0) goto Lc
            goto Lba
        Lb4:
            r12 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lb7
            throw r12     // Catch: java.lang.Throwable -> Lb7
        Lb7:
            r12 = move-exception
            monitor-exit(r6)
            throw r12
        Lba:
            return r2
        Lbb:
            r12 = move-exception
            monitor-exit(r3)
            throw r12
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r12) {
            r11 = this;
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Set r12 = kotlin.collections.CollectionsKt.toSet(r12)
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = r11.getMap()
            r1 = 0
            r2 = r1
        Lc:
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.StateRecord r4 = r0.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.StateRecord r4 = (androidx.compose.runtime.snapshots.StateRecord) r4     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.StateRecord r4 = androidx.compose.runtime.snapshots.SnapshotKt.current(r4)     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> Lbb
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r5 = r4.getMap$runtime_release()     // Catch: java.lang.Throwable -> Lbb
            int r4 = r4.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lbb
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
            monitor-exit(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r3 = r5.builder()
            r6 = r3
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r7 = r0.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L41:
            boolean r8 = r7.hasNext()
            r9 = 1
            if (r8 == 0) goto L61
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r10 = r8.getValue()
            boolean r10 = r12.contains(r10)
            if (r10 != 0) goto L41
            java.lang.Object r2 = r8.getKey()
            r6.remove(r2)
            r2 = r9
            goto L41
        L61:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r3 = r3.build()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r5 != 0) goto Lba
            androidx.compose.runtime.snapshots.StateRecord r5 = r0.getFirstStateRecord()
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5
            androidx.compose.runtime.snapshots.StateRecord r5 = (androidx.compose.runtime.snapshots.StateRecord) r5
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r7 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> Lb7
            androidx.compose.runtime.snapshots.Snapshot r7 = r7.getCurrent()     // Catch: java.lang.Throwable -> Lb7
            r8 = r0
            androidx.compose.runtime.snapshots.StateObject r8 = (androidx.compose.runtime.snapshots.StateObject) r8     // Catch: java.lang.Throwable -> Lb7
            androidx.compose.runtime.snapshots.StateRecord r5 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r5, r8, r7)     // Catch: java.lang.Throwable -> Lb7
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r8 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> Lb7
            monitor-enter(r8)     // Catch: java.lang.Throwable -> Lb7
            int r10 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lb4
            if (r10 != r4) goto La8
            r5.setMap$runtime_release(r3)     // Catch: java.lang.Throwable -> Lb4
            int r3 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lb4
            int r3 = r3 + r9
            r5.setModification$runtime_release(r3)     // Catch: java.lang.Throwable -> Lb4
            goto La9
        La8:
            r9 = r1
        La9:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r6)
            r3 = r0
            androidx.compose.runtime.snapshots.StateObject r3 = (androidx.compose.runtime.snapshots.StateObject) r3
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r7, r3)
            if (r9 == 0) goto Lc
            goto Lba
        Lb4:
            r12 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lb7
            throw r12     // Catch: java.lang.Throwable -> Lb7
        Lb7:
            r12 = move-exception
            monitor-exit(r6)
            throw r12
        Lba:
            return r2
        Lbb:
            r12 = move-exception
            monitor-exit(r3)
            throw r12
    }
}
