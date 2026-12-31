package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateMap.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004:\u0001NB\u0005¢\u0006\u0002\u0010\u0005J.\u0010&\u001a\u00020'2\u001e\u0010(\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*\u0012\u0004\u0012\u00020'0)H\u0080\b¢\u0006\u0002\b+J.\u0010,\u001a\u00020'2\u001e\u0010(\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*\u0012\u0004\u0012\u00020'0)H\u0080\b¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016J\u0015\u00100\u001a\u00020'2\u0006\u00101\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00102J\u0015\u00103\u001a\u00020'2\u0006\u00104\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00102J\u0018\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u00101\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u00106J\b\u00107\u001a\u00020'H\u0016J4\u00108\u001a\u0002H9\"\u0004\b\u0002\u001092\u001e\u0010:\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u0002H90)H\u0082\b¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020/2\u0006\u00104\u001a\u00020\u0011H\u0016J\u001f\u0010=\u001a\u0004\u0018\u00018\u00012\u0006\u00101\u001a\u00028\u00002\u0006\u00104\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010>J\u001e\u0010?\u001a\u00020/2\u0014\u0010@\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007H\u0016J\u0017\u0010A\u001a\u0004\u0018\u00018\u00012\u0006\u00101\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00106J.\u0010B\u001a\u00020'2\u001e\u0010(\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\u0012\u0004\u0012\u00020'0)H\u0080\b¢\u0006\u0002\bCJ\u0017\u0010D\u001a\u00020'2\u0006\u00104\u001a\u00028\u0001H\u0000¢\u0006\u0004\bE\u00102J\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007J\b\u0010G\u001a\u00020HH\u0016J5\u0010I\u001a\u00020/2*\u0010:\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010J\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010J0)H\u0082\bJ9\u0010K\u001a\u0002H9\"\u0004\b\u0002\u001092#\u0010:\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c\u0012\u0004\u0012\u0002H90)¢\u0006\u0002\bLH\u0082\b¢\u0006\u0002\u0010;J9\u0010M\u001a\u0002H9\"\u0004\b\u0002\u001092#\u0010:\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c\u0012\u0004\u0012\u0002H90)¢\u0006\u0002\bLH\u0082\b¢\u0006\u0002\u0010;R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078AX\u0080\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\nR&\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0005\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001aR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010#X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006O"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "K", "V", "Landroidx/compose/runtime/snapshots/StateObject;", "", "()V", "debuggerDisplayValue", "", "getDebuggerDisplayValue$annotations", "getDebuggerDisplayValue", "()Ljava/util/Map;", "entries", "", "", "getEntries", "()Ljava/util/Set;", "<set-?>", "Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "keys", "getKeys", "modification", "", "getModification$runtime_release", "()I", "readable", "Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "getReadable$runtime_release$annotations", "getReadable$runtime_release", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "size", "getSize", "values", "", "getValues", "()Ljava/util/Collection;", "all", "", "predicate", "Lkotlin/Function1;", "", "all$runtime_release", "any", "any$runtime_release", "clear", "", "containsKey", "key", "(Ljava/lang/Object;)Z", "containsValue", "value", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "mutate", "R", "block", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "prependStateRecord", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "remove", "removeIf", "removeIf$runtime_release", "removeValue", "removeValue$runtime_release", "toMap", "toString", "", "update", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "withCurrent", "Lkotlin/ExtensionFunctionType;", "writable", "StateMapStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotStateMap<K, V> implements androidx.compose.runtime.snapshots.StateObject, java.util.Map<K, V>, kotlin.jvm.internal.markers.KMutableMap {
    public static final int $stable = 0;
    private final java.util.Set<java.util.Map.Entry<K, V>> entries;
    private androidx.compose.runtime.snapshots.StateRecord firstStateRecord;
    private final java.util.Set<K> keys;
    private final java.util.Collection<V> values;

    /* compiled from: SnapshotStateMap.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\b\u0000\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "K", "V", "Landroidx/compose/runtime/snapshots/StateRecord;", "map", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;)V", "getMap$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "setMap$runtime_release", "modification", "", "getModification$runtime_release", "()I", "setModification$runtime_release", "(I)V", "assign", "", "value", "create", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class StateMapStateRecord<K, V> extends androidx.compose.runtime.snapshots.StateRecord {
        public static final int $stable = 8;
        private androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V> map;
        private int modification;

        static {
                return
        }

        public StateMapStateRecord(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V> r1) {
                r0 = this;
                r0.<init>()
                r0.map = r1
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r3) {
                r2 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r3 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r3
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
                monitor-enter(r0)
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V> r1 = r3.map     // Catch: java.lang.Throwable -> L18
                r2.map = r1     // Catch: java.lang.Throwable -> L18
                int r3 = r3.modification     // Catch: java.lang.Throwable -> L18
                r2.modification = r3     // Catch: java.lang.Throwable -> L18
                kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
                monitor-exit(r0)
                return
            L18:
                r3 = move-exception
                monitor-exit(r0)
                throw r3
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r2 = this;
                androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = new androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V> r1 = r2.map
                r0.<init>(r1)
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, V> getMap$runtime_release() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V> r0 = r1.map
                return r0
        }

        public final int getModification$runtime_release() {
                r1 = this;
                int r0 = r1.modification
                return r0
        }

        public final void setMap$runtime_release(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V> r1) {
                r0 = this;
                r0.map = r1
                return
        }

        public final void setModification$runtime_release(int r1) {
                r0 = this;
                r0.modification = r1
                return
        }
    }

    static {
            return
    }

    public SnapshotStateMap() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.persistentHashMapOf()
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = new androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord
            r1.<init>(r0)
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            boolean r2 = r2.isInSnapshot()
            if (r2 == 0) goto L22
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = new androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord
            r2.<init>(r0)
            r0 = 1
            r2.setSnapshotId$runtime_release(r0)
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            r1.setNext$runtime_release(r2)
        L22:
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            r3.firstStateRecord = r1
            androidx.compose.runtime.snapshots.SnapshotMapEntrySet r0 = new androidx.compose.runtime.snapshots.SnapshotMapEntrySet
            r0.<init>(r3)
            java.util.Set r0 = (java.util.Set) r0
            r3.entries = r0
            androidx.compose.runtime.snapshots.SnapshotMapKeySet r0 = new androidx.compose.runtime.snapshots.SnapshotMapKeySet
            r0.<init>(r3)
            java.util.Set r0 = (java.util.Set) r0
            r3.keys = r0
            androidx.compose.runtime.snapshots.SnapshotMapValueSet r0 = new androidx.compose.runtime.snapshots.SnapshotMapValueSet
            r0.<init>(r3)
            java.util.Collection r0 = (java.util.Collection) r0
            r3.values = r0
            return
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
            return
    }

    public static /* synthetic */ void getReadable$runtime_release$annotations() {
            return
    }

    private final <R> R mutate(kotlin.jvm.functions.Function1<? super java.util.Map<K, V>, ? extends R> r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.snapshots.StateRecord r2 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> La6
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> La6
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2     // Catch: java.lang.Throwable -> La6
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> La6
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> La6
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2     // Catch: java.lang.Throwable -> La6
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r3 = r2.getMap$runtime_release()     // Catch: java.lang.Throwable -> La6
            int r2 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> La6
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La6
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = r3.builder()
            java.lang.Object r4 = r10.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.build()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 != 0) goto La5
            androidx.compose.runtime.snapshots.StateRecord r3 = r9.getFirstStateRecord()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r5)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r3 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r3
            androidx.compose.runtime.snapshots.StateRecord r3 = (androidx.compose.runtime.snapshots.StateRecord) r3
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r5)
            androidx.compose.runtime.snapshots.Snapshot$Companion r6 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L9c
            androidx.compose.runtime.snapshots.Snapshot r6 = r6.getCurrent()     // Catch: java.lang.Throwable -> L9c
            r7 = r9
            androidx.compose.runtime.snapshots.StateObject r7 = (androidx.compose.runtime.snapshots.StateObject) r7     // Catch: java.lang.Throwable -> L9c
            androidx.compose.runtime.snapshots.StateRecord r3 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r3, r7, r6)     // Catch: java.lang.Throwable -> L9c
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r3 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r3     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r7 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L9c
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L9c
            int r8 = r3.getModification$runtime_release()     // Catch: java.lang.Throwable -> L93
            if (r8 != r2) goto L7b
            r3.setMap$runtime_release(r0)     // Catch: java.lang.Throwable -> L93
            int r0 = r3.getModification$runtime_release()     // Catch: java.lang.Throwable -> L93
            int r0 = r0 + r1
            r3.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L93
            r0 = r1
            goto L7c
        L7b:
            r0 = 0
        L7c:
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9c
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> L9c
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            r1 = r9
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r6, r1)
            if (r0 == 0) goto L0
            goto La5
        L93:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9c
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> L9c
            throw r10     // Catch: java.lang.Throwable -> L9c
        L9c:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
        La5:
            return r4
        La6:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
    }

    private final void update(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K, ? extends V>> r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = r0.getMap$runtime_release()
            java.lang.Object r6 = r6.invoke(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r6 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r6
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            if (r6 == r0) goto L7f
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r1)
            r2 = 1
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L76
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L76
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L76
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r0, r4, r3)     // Catch: java.lang.Throwable -> L76
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0     // Catch: java.lang.Throwable -> L76
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L76
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L76
            r0.setMap$runtime_release(r6)     // Catch: java.lang.Throwable -> L6d
            int r6 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L6d
            int r6 = r6 + r2
            r0.setModification$runtime_release(r6)     // Catch: java.lang.Throwable -> L6d
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)     // Catch: java.lang.Throwable -> L76
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            monitor-exit(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            r6 = r5
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r6)
            goto L7f
        L6d:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)     // Catch: java.lang.Throwable -> L76
            throw r6     // Catch: java.lang.Throwable -> L76
        L76:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            monitor-exit(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r6
        L7f:
            return
    }

    private final <R> R withCurrent(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K, V>, ? extends R> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            java.lang.Object r3 = r3.invoke(r0)
            return r3
    }

    private final <R> R writable(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K, V>, ? extends R> r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r1)
            r2 = 1
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L35
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L35
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L35
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r0, r4, r3)     // Catch: java.lang.Throwable -> L35
            java.lang.Object r6 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L35
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            monitor-exit(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            r0 = r5
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r0)
            return r6
        L35:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            monitor-exit(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r6
    }

    public final boolean all$runtime_release(kotlin.jvm.functions.Function1<? super java.util.Map.Entry<? extends K, ? extends V>, java.lang.Boolean> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r2.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            java.util.Set r0 = r0.entrySet()
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r3.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L12
            r3 = 0
            return r3
        L2c:
            r3 = 1
            return r3
    }

    public final boolean any$runtime_release(kotlin.jvm.functions.Function1<? super java.util.Map.Entry<? extends K, ? extends V>, java.lang.Boolean> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r2.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            java.util.Set r0 = r0.entrySet()
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet) r0
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r3.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L12
            r3 = 1
            return r3
        L2c:
            r3 = 0
            return r3
    }

    @Override // java.util.Map
    public void clear() {
            r5 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            r0.getMap$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.persistentHashMapOf()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            if (r1 == r0) goto L64
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L61
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L61
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L61
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r0, r4, r3)     // Catch: java.lang.Throwable -> L61
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0     // Catch: java.lang.Throwable -> L61
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L61
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L61
            r0.setMap$runtime_release(r1)     // Catch: java.lang.Throwable -> L5e
            int r1 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L5e
            int r1 = r1 + 1
            r0.setModification$runtime_release(r1)     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r2)
            r0 = r5
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r0)
            goto L64
        L5e:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            throw r0     // Catch: java.lang.Throwable -> L61
        L61:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L64:
            return
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    @Override // java.util.Map
    public boolean containsValue(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            boolean r2 = r0.containsValue(r2)
            return r2
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            java.util.Set r0 = r1.getEntries()
            return r0
    }

    @Override // java.util.Map
    public V get(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    public final java.util.Map<K, V> getDebuggerDisplayValue() {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            java.util.Map r0 = (java.util.Map) r0
            return r0
    }

    public java.util.Set<java.util.Map.Entry<K, V>> getEntries() {
            r1 = this;
            java.util.Set<java.util.Map$Entry<K, V>> r0 = r1.entries
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r1.firstStateRecord
            return r0
    }

    public java.util.Set<K> getKeys() {
            r1 = this;
            java.util.Set<K> r0 = r1.keys
            return r0
    }

    public final int getModification$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            int r0 = r0.getModification$runtime_release()
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K, V> getReadable$runtime_release() {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            r1 = r2
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.readable(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            return r0
    }

    public int getSize() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            int r0 = r0.size()
            return r0
    }

    public java.util.Collection<V> getValues() {
            r1 = this;
            java.util.Collection<V> r0 = r1.values
            return r0
    }

    @Override // java.util.Map
    public boolean isEmpty() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set<K> keySet() {
            r1 = this;
            java.util.Set r0 = r1.getKeys()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            r1.firstStateRecord = r2
            return
    }

    @Override // java.util.Map
    public V put(K r9, V r10) {
            r8 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r1.getMap$runtime_release()     // Catch: java.lang.Throwable -> L8a
            int r1 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8a
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = r2.builder()
            r3 = r0
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r3 = r3.put(r9, r10)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 != 0) goto L89
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L86
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r6, r5)     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L86
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L86
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L83
            if (r7 != r1) goto L77
            r2.setMap$runtime_release(r0)     // Catch: java.lang.Throwable -> L83
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L83
            r1 = 1
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L83
            goto L78
        L77:
            r1 = 0
        L78:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L86
            monitor-exit(r4)
            r0 = r8
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r1 == 0) goto L0
            goto L89
        L83:
            r9 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L86
            throw r9     // Catch: java.lang.Throwable -> L86
        L86:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L89:
            return r3
        L8a:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    @Override // java.util.Map
    public void putAll(java.util.Map<? extends K, ? extends V> r8) {
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r1.getMap$runtime_release()     // Catch: java.lang.Throwable -> L8b
            int r1 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = r2.builder()
            r3 = r0
            java.util.Map r3 = (java.util.Map) r3
            r3.putAll(r8)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 != 0) goto L8a
            androidx.compose.runtime.snapshots.StateRecord r2 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r4 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L87
            androidx.compose.runtime.snapshots.Snapshot r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L87
            r5 = r7
            androidx.compose.runtime.snapshots.StateObject r5 = (androidx.compose.runtime.snapshots.StateObject) r5     // Catch: java.lang.Throwable -> L87
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r5, r4)     // Catch: java.lang.Throwable -> L87
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2     // Catch: java.lang.Throwable -> L87
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L87
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L87
            int r6 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L84
            if (r6 != r1) goto L78
            r2.setMap$runtime_release(r0)     // Catch: java.lang.Throwable -> L84
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L84
            r1 = 1
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L84
            goto L79
        L78:
            r1 = 0
        L79:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            monitor-exit(r3)
            r0 = r7
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r4, r0)
            if (r1 == 0) goto L0
            goto L8a
        L84:
            r8 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            throw r8     // Catch: java.lang.Throwable -> L87
        L87:
            r8 = move-exception
            monitor-exit(r3)
            throw r8
        L8a:
            return
        L8b:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // java.util.Map
    public V remove(java.lang.Object r9) {
            r8 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r1.getMap$runtime_release()     // Catch: java.lang.Throwable -> L8a
            int r1 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8a
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = r2.builder()
            r3 = r0
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r3 = r3.remove(r9)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 != 0) goto L89
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L86
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r6, r5)     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> L86
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L86
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L83
            if (r7 != r1) goto L77
            r2.setMap$runtime_release(r0)     // Catch: java.lang.Throwable -> L83
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L83
            r1 = 1
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L83
            goto L78
        L77:
            r1 = 0
        L78:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L86
            monitor-exit(r4)
            r0 = r8
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r1 == 0) goto L0
            goto L89
        L83:
            r9 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L86
            throw r9     // Catch: java.lang.Throwable -> L86
        L86:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L89:
            return r3
        L8a:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    public final boolean removeIf$runtime_release(kotlin.jvm.functions.Function1<? super java.util.Map.Entry<K, V>, java.lang.Boolean> r11) {
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()
            monitor-enter(r2)
            r3 = 1
            androidx.compose.runtime.snapshots.StateRecord r4 = r10.getFirstStateRecord()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.snapshots.StateRecord r4 = (androidx.compose.runtime.snapshots.StateRecord) r4     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.snapshots.StateRecord r4 = androidx.compose.runtime.snapshots.SnapshotKt.current(r4)     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r4 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r4     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r5 = r4.getMap$runtime_release()     // Catch: java.lang.Throwable -> Ld2
            int r4 = r4.getModification$runtime_release()     // Catch: java.lang.Throwable -> Ld2
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Ld2
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            monitor-exit(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r2 = r5.builder()
            r6 = r2
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r7 = r10.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L3e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L5f
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r11.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L3e
            java.lang.Object r1 = r8.getKey()
            r6.remove(r1)
            r1 = r3
            goto L3e
        L5f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r2.build()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r5 != 0) goto Ld1
            androidx.compose.runtime.snapshots.StateRecord r5 = r10.getFirstStateRecord()
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5
            androidx.compose.runtime.snapshots.StateRecord r5 = (androidx.compose.runtime.snapshots.StateRecord) r5
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r7 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> Lc8
            androidx.compose.runtime.snapshots.Snapshot r7 = r7.getCurrent()     // Catch: java.lang.Throwable -> Lc8
            r8 = r10
            androidx.compose.runtime.snapshots.StateObject r8 = (androidx.compose.runtime.snapshots.StateObject) r8     // Catch: java.lang.Throwable -> Lc8
            androidx.compose.runtime.snapshots.StateRecord r5 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r5, r8, r7)     // Catch: java.lang.Throwable -> Lc8
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r5 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r5     // Catch: java.lang.Throwable -> Lc8
            java.lang.Object r8 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.access$getSync$p()     // Catch: java.lang.Throwable -> Lc8
            monitor-enter(r8)     // Catch: java.lang.Throwable -> Lc8
            int r9 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lbf
            if (r9 != r4) goto La7
            r5.setMap$runtime_release(r2)     // Catch: java.lang.Throwable -> Lbf
            int r2 = r5.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lbf
            int r2 = r2 + r3
            r5.setModification$runtime_release(r2)     // Catch: java.lang.Throwable -> Lbf
            r2 = r3
            goto La8
        La7:
            r2 = r0
        La8:
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)     // Catch: java.lang.Throwable -> Lc8
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lc8
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)     // Catch: java.lang.Throwable -> Lc8
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            monitor-exit(r6)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            r3 = r10
            androidx.compose.runtime.snapshots.StateObject r3 = (androidx.compose.runtime.snapshots.StateObject) r3
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r7, r3)
            if (r2 == 0) goto L2
            goto Ld1
        Lbf:
            r11 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)     // Catch: java.lang.Throwable -> Lc8
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lc8
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)     // Catch: java.lang.Throwable -> Lc8
            throw r11     // Catch: java.lang.Throwable -> Lc8
        Lc8:
            r11 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            monitor-exit(r6)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r11
        Ld1:
            return r1
        Ld2:
            r11 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            monitor-exit(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r11
    }

    public final boolean removeValue$runtime_release(V r4) {
            r3 = this;
            java.util.Set r0 = r3.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            r2 = r1
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto La
            goto L23
        L22:
            r1 = 0
        L23:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 == 0) goto L30
            java.lang.Object r4 = r1.getKey()
            r3.remove(r4)
            r4 = 1
            goto L31
        L30:
            r4 = 0
        L31:
            return r4
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    public final java.util.Map<K, V> toMap() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            java.util.Map r0 = (java.util.Map) r0
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r3.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SnapshotStateMap(value="
            r1.<init>(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = r0.getMap$runtime_release()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Collection<V> values() {
            r1 = this;
            java.util.Collection r0 = r1.getValues()
            return r0
    }
}
