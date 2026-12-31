package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateList.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00060\u0004j\u0002`\u0005:\u0001SB\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001fJ\u001d\u0010\u001c\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u0016\u0010#\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\b\u0010&\u001a\u00020 H\u0016J3\u0010'\u001a\u00020\u001d2\b\b\u0002\u0010(\u001a\u00020\u001d2\u001e\u0010)\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+0*H\u0082\bJ\u0016\u0010,\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001fJ\u0016\u0010-\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u0016\u0010.\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u0017H\u0096\u0002¢\u0006\u0002\u0010/J\u0015\u00100\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\b\u00102\u001a\u00020\u001dH\u0016J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0096\u0002J\u0015\u00105\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00028\u0000072\u0006\u0010!\u001a\u00020\u0017H\u0016J.\u00108\u001a\u0002H9\"\u0004\b\u0001\u001092\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u0002H90*H\u0082\b¢\u0006\u0002\u0010:J\"\u0010;\u001a\u00020\u001d2\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u001d0*H\u0002J\u0010\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020\rH\u0016J\u0015\u0010>\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001fJ\u0016\u0010?\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u0015\u0010@\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0002\u0010/J\u0016\u0010A\u001a\u00020 2\u0006\u0010B\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017J\u0016\u0010D\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J+\u0010E\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u0017H\u0000¢\u0006\u0002\bHJ\u001e\u0010I\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010B\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0016J\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000\bJ\b\u0010M\u001a\u00020NH\u0016J3\u0010O\u001a\u00020 2\b\b\u0002\u0010(\u001a\u00020\u001d2\u001e\u0010)\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+0*H\u0082\bJ3\u0010P\u001a\u0002H9\"\u0004\b\u0001\u001092\u001d\u0010)\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u0002H90*¢\u0006\u0002\bQH\u0082\b¢\u0006\u0002\u0010:J3\u0010R\u001a\u0002H9\"\u0004\b\u0001\u001092\u001d\u0010)\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u0002H90*¢\u0006\u0002\bQH\u0082\b¢\u0006\u0002\u0010:R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8AX\u0080\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006T"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "Landroidx/compose/runtime/snapshots/StateObject;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "()V", "debuggerDisplayValue", "", "getDebuggerDisplayValue$annotations", "getDebuggerDisplayValue", "()Ljava/util/List;", "<set-?>", "Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "readable", "Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "getReadable$runtime_release$annotations", "getReadable$runtime_release", "()Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "size", "", "getSize", "()I", "structure", "getStructure$runtime_release", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "conditionalUpdate", "structural", "block", "Lkotlin/Function1;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "mutate", "R", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "mutateBoolean", "prependStateRecord", "value", "remove", "removeAll", "removeAt", "removeRange", "fromIndex", "toIndex", "retainAll", "retainAllInRange", "start", "end", "retainAllInRange$runtime_release", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "toList", "toString", "", "update", "withCurrent", "Lkotlin/ExtensionFunctionType;", "writable", "StateListStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotStateList<T> implements androidx.compose.runtime.snapshots.StateObject, java.util.List<T>, java.util.RandomAccess, kotlin.jvm.internal.markers.KMutableList {
    public static final int $stable = 0;
    private androidx.compose.runtime.snapshots.StateRecord firstStateRecord;

    /* compiled from: SnapshotStateList.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0015\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "list", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;)V", "getList$runtime_release", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "setList$runtime_release", "modification", "", "getModification$runtime_release", "()I", "setModification$runtime_release", "(I)V", "structuralChange", "getStructuralChange$runtime_release", "setStructuralChange$runtime_release", "assign", "", "value", "create", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class StateListStateRecord<T> extends androidx.compose.runtime.snapshots.StateRecord {
        public static final int $stable = 8;
        private androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> list;
        private int modification;
        private int structuralChange;

        static {
                return
        }

        public StateListStateRecord(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> r1) {
                r0 = this;
                r0.<init>()
                r0.list = r1
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r3) {
                r2 = this;
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
                monitor-enter(r0)
                java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)     // Catch: java.lang.Throwable -> L22
                r1 = r3
                androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L22
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> r1 = r1.list     // Catch: java.lang.Throwable -> L22
                r2.list = r1     // Catch: java.lang.Throwable -> L22
                r1 = r3
                androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L22
                int r1 = r1.modification     // Catch: java.lang.Throwable -> L22
                r2.modification = r1     // Catch: java.lang.Throwable -> L22
                androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r3 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r3     // Catch: java.lang.Throwable -> L22
                int r3 = r3.structuralChange     // Catch: java.lang.Throwable -> L22
                r2.structuralChange = r3     // Catch: java.lang.Throwable -> L22
                kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L22
                monitor-exit(r0)
                return
            L22:
                r3 = move-exception
                monitor-exit(r0)
                throw r3
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r2 = this;
                androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = new androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> r1 = r2.list
                r0.<init>(r1)
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        public final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<T> getList$runtime_release() {
                r1 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> r0 = r1.list
                return r0
        }

        public final int getModification$runtime_release() {
                r1 = this;
                int r0 = r1.modification
                return r0
        }

        public final int getStructuralChange$runtime_release() {
                r1 = this;
                int r0 = r1.structuralChange
                return r0
        }

        public final void setList$runtime_release(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T> r1) {
                r0 = this;
                r0.list = r1
                return
        }

        public final void setModification$runtime_release(int r1) {
                r0 = this;
                r0.modification = r1
                return
        }

        public final void setStructuralChange$runtime_release(int r1) {
                r0 = this;
                r0.structuralChange = r1
                return
        }
    }

    static {
            return
    }

    public SnapshotStateList() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.persistentListOf()
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = new androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord
            r1.<init>(r0)
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            boolean r2 = r2.isInSnapshot()
            if (r2 == 0) goto L22
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = new androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord
            r2.<init>(r0)
            r0 = 1
            r2.setSnapshotId$runtime_release(r0)
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            r1.setNext$runtime_release(r2)
        L22:
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            r3.firstStateRecord = r1
            return
    }

    private final boolean conditionalUpdate(boolean r10, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T>> r11) {
            r9 = this;
            r0 = r9
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.snapshots.StateRecord r2 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> Lad
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> Lad
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lad
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r0 = r11.invoke(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            r4 = 0
            if (r2 == 0) goto L3f
            r1 = r4
            goto L9a
        L3f:
            androidx.compose.runtime.snapshots.StateRecord r2 = r9.getFirstStateRecord()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r5)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r5)
            androidx.compose.runtime.snapshots.Snapshot$Companion r6 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.Snapshot r6 = r6.getCurrent()     // Catch: java.lang.Throwable -> La4
            r7 = r9
            androidx.compose.runtime.snapshots.StateObject r7 = (androidx.compose.runtime.snapshots.StateObject) r7     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r7, r6)     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> La4
            java.lang.Object r7 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> La4
            monitor-enter(r7)     // Catch: java.lang.Throwable -> La4
            int r8 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9b
            if (r8 != r3) goto L84
            r2.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            if (r10 == 0) goto L7b
            int r0 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r1
            r2.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
        L7b:
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            r4 = r1
        L84:
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            r0 = r9
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r6, r0)
            if (r4 == 0) goto L3
        L9a:
            return r1
        L9b:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> La4
            throw r10     // Catch: java.lang.Throwable -> La4
        La4:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
        Lad:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
    }

    static /* synthetic */ boolean conditionalUpdate$default(androidx.compose.runtime.snapshots.SnapshotStateList r7, boolean r8, kotlin.jvm.functions.Function1 r9, int r10, java.lang.Object r11) {
            r11 = 1
            r10 = r10 & r11
            if (r10 == 0) goto L5
            r8 = r11
        L5:
            java.lang.Object r10 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r10)
            androidx.compose.runtime.snapshots.StateRecord r0 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> Lae
            int r1 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()     // Catch: java.lang.Throwable -> Lae
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lae
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)
            monitor-exit(r10)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r10 = r9.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r10 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r10
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            r2 = 0
            if (r0 == 0) goto L40
            r11 = r2
            goto L9b
        L40:
            androidx.compose.runtime.snapshots.StateRecord r0 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r4 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> La5
            androidx.compose.runtime.snapshots.Snapshot r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> La5
            r5 = r7
            androidx.compose.runtime.snapshots.StateObject r5 = (androidx.compose.runtime.snapshots.StateObject) r5     // Catch: java.lang.Throwable -> La5
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r0, r5, r4)     // Catch: java.lang.Throwable -> La5
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> La5
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> La5
            monitor-enter(r5)     // Catch: java.lang.Throwable -> La5
            int r6 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9c
            if (r6 != r1) goto L85
            r0.setList$runtime_release(r10)     // Catch: java.lang.Throwable -> L9c
            if (r8 == 0) goto L7c
            int r10 = r0.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L9c
            int r10 = r10 + r11
            r0.setStructuralChange$runtime_release(r10)     // Catch: java.lang.Throwable -> L9c
        L7c:
            int r10 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9c
            int r10 = r10 + r11
            r0.setModification$runtime_release(r10)     // Catch: java.lang.Throwable -> L9c
            r2 = r11
        L85:
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)     // Catch: java.lang.Throwable -> La5
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)
            monitor-exit(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)
            r10 = r7
            androidx.compose.runtime.snapshots.StateObject r10 = (androidx.compose.runtime.snapshots.StateObject) r10
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r4, r10)
            if (r2 == 0) goto L5
        L9b:
            return r11
        L9c:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)     // Catch: java.lang.Throwable -> La5
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)     // Catch: java.lang.Throwable -> La5
            throw r7     // Catch: java.lang.Throwable -> La5
        La5:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)
            monitor-exit(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)
            throw r7
        Lae:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)
            monitor-exit(r10)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)
            throw r7
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
            return
    }

    public static /* synthetic */ void getReadable$runtime_release$annotations() {
            return
    }

    private final <R> R mutate(kotlin.jvm.functions.Function1<? super java.util.List<T>, ? extends R> r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.snapshots.StateRecord r2 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> Lae
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> Lae
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lae
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r2.builder()
            java.lang.Object r4 = r10.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 != 0) goto Lad
            androidx.compose.runtime.snapshots.StateRecord r2 = r9.getFirstStateRecord()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r5)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r5)
            androidx.compose.runtime.snapshots.Snapshot$Companion r6 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.Snapshot r6 = r6.getCurrent()     // Catch: java.lang.Throwable -> La4
            r7 = r9
            androidx.compose.runtime.snapshots.StateObject r7 = (androidx.compose.runtime.snapshots.StateObject) r7     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r7, r6)     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> La4
            java.lang.Object r7 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> La4
            monitor-enter(r7)     // Catch: java.lang.Throwable -> La4
            int r8 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9b
            if (r8 != r3) goto L83
            r2.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            int r0 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r1
            r2.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            r0 = r1
            goto L84
        L83:
            r0 = 0
        L84:
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            r1 = r9
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r6, r1)
            if (r0 == 0) goto L0
            goto Lad
        L9b:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> La4
            throw r10     // Catch: java.lang.Throwable -> La4
        La4:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
        Lad:
            return r4
        Lae:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
    }

    private final boolean mutateBoolean(kotlin.jvm.functions.Function1<? super java.util.List<T>, java.lang.Boolean> r9) {
            r8 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L95
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L95
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L95
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L95
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L95
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L95
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L95
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L95
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r1.builder()
            java.lang.Object r3 = r9.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.build()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L8e
            androidx.compose.runtime.snapshots.StateRecord r1 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L8b
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r6, r5)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L8b
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L8b
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L88
            if (r7 != r2) goto L7c
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L88
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L88
            r2 = 1
            int r0 = r0 + r2
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L88
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L88
            int r0 = r0 + r2
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L88
            goto L7d
        L7c:
            r2 = 0
        L7d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r4)
            r0 = r8
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r2 == 0) goto L0
            goto L8e
        L88:
            r9 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L8b
            throw r9     // Catch: java.lang.Throwable -> L8b
        L8b:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L8e:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r9 = r3.booleanValue()
            return r9
        L95:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    private final void update(boolean r9, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends T>> r10) {
            r8 = this;
            r0 = r8
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> Lad
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lad
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> Lad
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lad
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r0 = r10.invoke(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 == 0) goto L3d
            goto L9a
        L3d:
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> La4
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r6, r5)     // Catch: java.lang.Throwable -> La4
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> La4
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> La4
            monitor-enter(r6)     // Catch: java.lang.Throwable -> La4
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9b
            if (r7 != r3) goto L83
            r2.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            if (r9 == 0) goto L79
            int r0 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r1
            r2.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
        L79:
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L9b
            r0 = r1
            goto L84
        L83:
            r0 = 0
        L84:
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r4)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            r1 = r8
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r1)
            if (r0 == 0) goto L3
        L9a:
            return
        L9b:
            r9 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La4
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> La4
            throw r9     // Catch: java.lang.Throwable -> La4
        La4:
            r9 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r4)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r9
        Lad:
            r9 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r9
    }

    static /* synthetic */ void update$default(androidx.compose.runtime.snapshots.SnapshotStateList r6, boolean r7, kotlin.jvm.functions.Function1 r8, int r9, java.lang.Object r10) {
            r10 = 1
            r9 = r9 & r10
            if (r9 == 0) goto L5
            r7 = r10
        L5:
            java.lang.Object r9 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r9)
            androidx.compose.runtime.snapshots.StateRecord r0 = r6.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> Lae
            int r1 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> Lae
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()     // Catch: java.lang.Throwable -> Lae
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lae
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)
            monitor-exit(r9)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r9 = r8.invoke(r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r9
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto L3e
            goto L9b
        L3e:
            androidx.compose.runtime.snapshots.StateRecord r0 = r6.getFirstStateRecord()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> La5
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> La5
            r4 = r6
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> La5
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r0, r4, r3)     // Catch: java.lang.Throwable -> La5
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> La5
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> La5
            monitor-enter(r4)     // Catch: java.lang.Throwable -> La5
            int r5 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9c
            if (r5 != r1) goto L84
            r0.setList$runtime_release(r9)     // Catch: java.lang.Throwable -> L9c
            if (r7 == 0) goto L7a
            int r9 = r0.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L9c
            int r9 = r9 + r10
            r0.setStructuralChange$runtime_release(r9)     // Catch: java.lang.Throwable -> L9c
        L7a:
            int r9 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L9c
            int r9 = r9 + r10
            r0.setModification$runtime_release(r9)     // Catch: java.lang.Throwable -> L9c
            r9 = r10
            goto L85
        L84:
            r9 = 0
        L85:
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)     // Catch: java.lang.Throwable -> La5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)
            monitor-exit(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)
            r0 = r6
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r0)
            if (r9 == 0) goto L5
        L9b:
            return
        L9c:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)     // Catch: java.lang.Throwable -> La5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)     // Catch: java.lang.Throwable -> La5
            throw r6     // Catch: java.lang.Throwable -> La5
        La5:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)
            monitor-exit(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)
            throw r6
        Lae:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)
            monitor-exit(r9)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)
            throw r6
    }

    private final <R> R withCurrent(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T>, ? extends R> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            java.lang.Object r3 = r3.invoke(r0)
            return r3
    }

    private final <R> R writable(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T>, ? extends R> r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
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

    @Override // java.util.List
    public void add(int r8, T r9) {
            r7 = this;
            r0 = r7
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8a
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L8a
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.add(r8, r9)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L34
            goto L83
        L34:
            androidx.compose.runtime.snapshots.StateRecord r1 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r4 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L87
            androidx.compose.runtime.snapshots.Snapshot r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L87
            r5 = r7
            androidx.compose.runtime.snapshots.StateObject r5 = (androidx.compose.runtime.snapshots.StateObject) r5     // Catch: java.lang.Throwable -> L87
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r5, r4)     // Catch: java.lang.Throwable -> L87
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L87
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L87
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L87
            int r6 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L84
            if (r6 != r2) goto L78
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L84
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L84
            r2 = 1
            int r0 = r0 + r2
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L84
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L84
            int r0 = r0 + r2
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L84
            goto L79
        L78:
            r2 = 0
        L79:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            monitor-exit(r3)
            r0 = r7
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r4, r0)
            if (r2 == 0) goto L3
        L83:
            return
        L84:
            r8 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            throw r8     // Catch: java.lang.Throwable -> L87
        L87:
            r8 = move-exception
            monitor-exit(r3)
            throw r8
        L8a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T r10) {
            r9 = this;
            r0 = r9
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L8b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.add(r10)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L35
            goto L84
        L35:
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L88
            r6 = r9
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r6, r5)     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L88
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L88
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            r8 = 1
            if (r7 != r2) goto L79
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            r3 = r8
        L79:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            monitor-exit(r4)
            r0 = r9
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r3 == 0) goto L3
            r3 = r8
        L84:
            return r3
        L85:
            r10 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            throw r10     // Catch: java.lang.Throwable -> L88
        L88:
            r10 = move-exception
            monitor-exit(r4)
            throw r10
        L8b:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List
    public boolean addAll(int r2, java.util.Collection<? extends T> r3) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1 r0 = new androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            boolean r2 = r1.mutateBoolean(r0)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends T> r10) {
            r9 = this;
            r0 = r9
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L8b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.addAll(r10)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L35
            goto L84
        L35:
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L88
            r6 = r9
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r6, r5)     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L88
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L88
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            r8 = 1
            if (r7 != r2) goto L79
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            r3 = r8
        L79:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            monitor-exit(r4)
            r0 = r9
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r3 == 0) goto L3
            r3 = r8
        L84:
            return r3
        L85:
            r10 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            throw r10     // Catch: java.lang.Throwable -> L88
        L88:
            r10 = move-exception
            monitor-exit(r4)
            throw r10
        L8b:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
            r5 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r5.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r1)
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L4e
            androidx.compose.runtime.snapshots.Snapshot r2 = r2.getCurrent()     // Catch: java.lang.Throwable -> L4e
            r3 = r5
            androidx.compose.runtime.snapshots.StateObject r3 = (androidx.compose.runtime.snapshots.StateObject) r3     // Catch: java.lang.Throwable -> L4e
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r0, r3, r2)     // Catch: java.lang.Throwable -> L4e
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L4e
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L4e
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r4 = androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.persistentListOf()     // Catch: java.lang.Throwable -> L4b
            r0.setList$runtime_release(r4)     // Catch: java.lang.Throwable -> L4b
            int r4 = r0.getModification$runtime_release()     // Catch: java.lang.Throwable -> L4b
            int r4 = r4 + 1
            r0.setModification$runtime_release(r4)     // Catch: java.lang.Throwable -> L4b
            int r4 = r0.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L4b
            int r4 = r4 + 1
            r0.setStructuralChange$runtime_release(r4)     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r1)
            r0 = r5
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r2, r0)
            return
        L4b:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4e
            throw r0     // Catch: java.lang.Throwable -> L4e
        L4e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // java.util.List
    public T get(int r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    public final java.util.List<T> getDebuggerDisplayValue() {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r1.firstStateRecord
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T> getReadable$runtime_release() {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            r1 = r2
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.readable(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            return r0
    }

    public int getSize() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            int r0 = r0.size()
            return r0
    }

    public final int getStructure$runtime_release() {
            r2 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r2.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            int r0 = r0.getStructuralChange$runtime_release()
            return r0
    }

    @Override // java.util.List
    public int indexOf(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            int r2 = r0.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<T> iterator() {
            r1 = this;
            java.util.ListIterator r0 = r1.listIterator()
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.List
    public int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            int r2 = r0.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public java.util.ListIterator<T> listIterator() {
            r2 = this;
            androidx.compose.runtime.snapshots.StateListIterator r0 = new androidx.compose.runtime.snapshots.StateListIterator
            r1 = 0
            r0.<init>(r2, r1)
            java.util.ListIterator r0 = (java.util.ListIterator) r0
            return r0
    }

    @Override // java.util.List
    public java.util.ListIterator<T> listIterator(int r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.StateListIterator r0 = new androidx.compose.runtime.snapshots.StateListIterator
            r0.<init>(r1, r2)
            java.util.ListIterator r0 = (java.util.ListIterator) r0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r1.getFirstStateRecord()
            r2.setNext$runtime_release(r0)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            r1.firstStateRecord = r2
            return
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int r1) {
            r0 = this;
            java.lang.Object r1 = r0.removeAt(r1)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(java.lang.Object r10) {
            r9 = this;
            r0 = r9
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L8b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.remove(r10)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L35
            goto L84
        L35:
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L88
            r6 = r9
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r6, r5)     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L88
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L88
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            r8 = 1
            if (r7 != r2) goto L79
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            r3 = r8
        L79:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            monitor-exit(r4)
            r0 = r9
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r3 == 0) goto L3
            r3 = r8
        L84:
            return r3
        L85:
            r10 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            throw r10     // Catch: java.lang.Throwable -> L88
        L88:
            r10 = move-exception
            monitor-exit(r4)
            throw r10
        L8b:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r10) {
            r9 = this;
            r0 = r9
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
        L3:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L8b
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L8b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.removeAll(r10)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r3 = 0
            if (r1 == 0) goto L35
            goto L84
        L35:
            androidx.compose.runtime.snapshots.StateRecord r1 = r9.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L88
            r6 = r9
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r6, r5)     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L88
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L88
            int r7 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            r8 = 1
            if (r7 != r2) goto L79
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L85
            int r0 = r0 + r8
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L85
            r3 = r8
        L79:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            monitor-exit(r4)
            r0 = r9
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r0)
            if (r3 == 0) goto L3
            r3 = r8
        L84:
            return r3
        L85:
            r10 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            throw r10     // Catch: java.lang.Throwable -> L88
        L88:
            r10 = move-exception
            monitor-exit(r4)
            throw r10
        L8b:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    public T removeAt(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.get(r9)
            r1 = r8
            androidx.compose.runtime.snapshots.SnapshotStateList r1 = (androidx.compose.runtime.snapshots.SnapshotStateList) r1
        L7:
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r1)
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L8e
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> L8e
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r2.removeAt(r9)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L38
            goto L87
        L38:
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L8b
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r6, r5)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L8b
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L8b
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L88
            if (r7 != r3) goto L7c
            r2.setList$runtime_release(r1)     // Catch: java.lang.Throwable -> L88
            int r1 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L88
            r3 = 1
            int r1 = r1 + r3
            r2.setStructuralChange$runtime_release(r1)     // Catch: java.lang.Throwable -> L88
            int r1 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L88
            int r1 = r1 + r3
            r2.setModification$runtime_release(r1)     // Catch: java.lang.Throwable -> L88
            goto L7d
        L7c:
            r3 = 0
        L7d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r4)
            r1 = r8
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r1)
            if (r3 == 0) goto L7
        L87:
            return r0
        L88:
            r9 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L8b
            throw r9     // Catch: java.lang.Throwable -> L8b
        L8b:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L8e:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    public final void removeRange(int r8, int r9) {
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.StateRecord r1 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> L97
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1)     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L97
            int r2 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.getList$runtime_release()     // Catch: java.lang.Throwable -> L97
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L97
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = r1.builder()
            r3 = r0
            java.util.List r3 = (java.util.List) r3
            java.util.List r3 = r3.subList(r8, r9)
            r3.clear()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.build()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L96
            androidx.compose.runtime.snapshots.StateRecord r1 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r3 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r4 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L93
            androidx.compose.runtime.snapshots.Snapshot r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L93
            r5 = r7
            androidx.compose.runtime.snapshots.StateObject r5 = (androidx.compose.runtime.snapshots.StateObject) r5     // Catch: java.lang.Throwable -> L93
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r5, r4)     // Catch: java.lang.Throwable -> L93
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L93
            java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L93
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L93
            int r6 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L90
            if (r6 != r2) goto L84
            r1.setList$runtime_release(r0)     // Catch: java.lang.Throwable -> L90
            int r0 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L90
            r2 = 1
            int r0 = r0 + r2
            r1.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L90
            int r0 = r1.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L90
            int r0 = r0 + r2
            r1.setStructuralChange$runtime_release(r0)     // Catch: java.lang.Throwable -> L90
            goto L85
        L84:
            r2 = 0
        L85:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L93
            monitor-exit(r3)
            r0 = r7
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r4, r0)
            if (r2 == 0) goto L0
            goto L96
        L90:
            r8 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L93
            throw r8     // Catch: java.lang.Throwable -> L93
        L93:
            r8 = move-exception
            monitor-exit(r3)
            throw r8
        L96:
            return
        L97:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$retainAll$1 r0 = new androidx.compose.runtime.snapshots.SnapshotStateList$retainAll$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            boolean r2 = r1.mutateBoolean(r0)
            return r2
    }

    public final int retainAllInRange$runtime_release(java.util.Collection<? extends T> r9, int r10, int r11) {
            r8 = this;
            int r0 = r8.size()
        L4:
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r1)
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> La0
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> La0
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> La0
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La0
            monitor-exit(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r1 = r2.builder()
            r4 = r1
            java.util.List r4 = (java.util.List) r4
            java.util.List r4 = r4.subList(r10, r11)
            r4.retainAll(r9)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 != 0) goto L9a
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L97
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r6, r5)     // Catch: java.lang.Throwable -> L97
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L97
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L97
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L97
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L94
            if (r7 != r3) goto L88
            r2.setList$runtime_release(r1)     // Catch: java.lang.Throwable -> L94
            int r1 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L94
            r3 = 1
            int r1 = r1 + r3
            r2.setModification$runtime_release(r1)     // Catch: java.lang.Throwable -> L94
            int r1 = r2.getStructuralChange$runtime_release()     // Catch: java.lang.Throwable -> L94
            int r1 = r1 + r3
            r2.setStructuralChange$runtime_release(r1)     // Catch: java.lang.Throwable -> L94
            goto L89
        L88:
            r3 = 0
        L89:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L97
            monitor-exit(r4)
            r1 = r8
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r1)
            if (r3 == 0) goto L4
            goto L9a
        L94:
            r9 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L97
            throw r9     // Catch: java.lang.Throwable -> L97
        L97:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L9a:
            int r9 = r8.size()
            int r0 = r0 - r9
            return r0
        La0:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    @Override // java.util.List
    public T set(int r9, T r10) {
            r8 = this;
            java.lang.Object r0 = r8.get(r9)
            r1 = r8
            androidx.compose.runtime.snapshots.SnapshotStateList r1 = (androidx.compose.runtime.snapshots.SnapshotStateList) r1
        L7:
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()
            monitor-enter(r1)
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()     // Catch: java.lang.Throwable -> L86
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L86
            int r3 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r2.getList$runtime_release()     // Catch: java.lang.Throwable -> L86
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L86
            monitor-exit(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r2.set(r9, r10)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L38
            goto L7f
        L38:
            androidx.compose.runtime.snapshots.StateRecord r2 = r8.getFirstStateRecord()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L83
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L83
            r6 = r8
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L83
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r2, r6, r5)     // Catch: java.lang.Throwable -> L83
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r2     // Catch: java.lang.Throwable -> L83
            java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotStateListKt.access$getSync$p()     // Catch: java.lang.Throwable -> L83
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L83
            int r7 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L80
            if (r7 != r3) goto L74
            r2.setList$runtime_release(r1)     // Catch: java.lang.Throwable -> L80
            int r1 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L80
            r3 = 1
            int r1 = r1 + r3
            r2.setModification$runtime_release(r1)     // Catch: java.lang.Throwable -> L80
            goto L75
        L74:
            r3 = 0
        L75:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r4)
            r1 = r8
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r5, r1)
            if (r3 == 0) goto L7
        L7f:
            return r0
        L80:
            r9 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L83
            throw r9     // Catch: java.lang.Throwable -> L83
        L83:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L86:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.List
    public java.util.List<T> subList(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto Lc
            if (r2 > r3) goto Lc
            int r0 = r1.size()
            if (r3 > r0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L14
            java.lang.String r0 = "fromIndex or toIndex are out of bounds"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L14:
            androidx.compose.runtime.snapshots.SubList r0 = new androidx.compose.runtime.snapshots.SubList
            r0.<init>(r1, r2, r3)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public java.lang.Object[] toArray() {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] r2) {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
            return r2
    }

    public final java.util.List<T> toList() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = r1.getReadable$runtime_release()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            androidx.compose.runtime.snapshots.StateRecord r0 = r3.getFirstStateRecord()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r0 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SnapshotStateList(value="
            r1.<init>(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r0.getList$runtime_release()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
