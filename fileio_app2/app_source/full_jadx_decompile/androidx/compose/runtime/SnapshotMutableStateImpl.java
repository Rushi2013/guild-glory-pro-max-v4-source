package androidx.compose.runtime;
/* compiled from: SnapshotState.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001$B\u001b\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\fJ\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u001bH\u0096\u0002J\"\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0016J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020#H\u0016R\u0017\u0010\b\u001a\u00028\u00008G¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableStateImpl;", "T", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "value", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;)V", "debuggerDisplayValue", "getDebuggerDisplayValue$annotations", "()V", "getDebuggerDisplayValue", "()Ljava/lang/Object;", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "next", "Landroidx/compose/runtime/SnapshotMutableStateImpl$StateStateRecord;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "getValue$annotations", "getValue", "setValue", "(Ljava/lang/Object;)V", "component1", "component2", "Lkotlin/Function1;", "", "mergeRecords", "previous", "current", "applied", "prependStateRecord", "toString", "", "StateStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class SnapshotMutableStateImpl<T> extends androidx.compose.runtime.snapshots.StateObjectImpl implements androidx.compose.runtime.snapshots.SnapshotMutableState<T> {
    public static final int $stable = 0;
    private androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T> next;
    private final androidx.compose.runtime.SnapshotMutationPolicy<T> policy;

    /* compiled from: SnapshotState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016R\u001c\u0010\u0005\u001a\u00028\u0001X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableStateImpl$StateStateRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "myValue", "(Ljava/lang/Object;)V", "value", "getValue", "()Ljava/lang/Object;", "setValue", "Ljava/lang/Object;", "assign", "", "create", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class StateStateRecord<T> extends androidx.compose.runtime.snapshots.StateRecord {
        private T value;

        public StateStateRecord(T r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r2 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r2
                T r2 = r2.value
                r1.value = r2
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r2 = this;
                androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = new androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord
                T r1 = r2.value
                r0.<init>(r1)
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        public final T getValue() {
                r1 = this;
                T r0 = r1.value
                return r0
        }

        public final void setValue(T r1) {
                r0 = this;
                r0.value = r1
                return
        }
    }

    static {
            return
    }

    public SnapshotMutableStateImpl(T r2, androidx.compose.runtime.SnapshotMutationPolicy<T> r3) {
            r1 = this;
            r1.<init>()
            r1.policy = r3
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r3 = new androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord
            r3.<init>(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            boolean r0 = r0.isInSnapshot()
            if (r0 == 0) goto L20
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = new androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord
            r0.<init>(r2)
            r2 = 1
            r0.setSnapshotId$runtime_release(r2)
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            r3.setNext$runtime_release(r0)
        L20:
            r1.next = r3
            return
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
            return
    }

    public static /* synthetic */ void getValue$annotations() {
            return
    }

    @Override // androidx.compose.runtime.MutableState
    public T component1() {
            r1 = this;
            java.lang.Object r0 = r1.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.MutableState
    public kotlin.jvm.functions.Function1<T, kotlin.Unit> component2() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableStateImpl$component2$1 r0 = new androidx.compose.runtime.SnapshotMutableStateImpl$component2$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    public final T getDebuggerDisplayValue() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord<T> r0 = r1.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord<T> r0 = r1.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public androidx.compose.runtime.SnapshotMutationPolicy<T> getPolicy() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutationPolicy<T> r0 = r1.policy
            return r0
    }

    @Override // androidx.compose.runtime.MutableState, androidx.compose.runtime.State
    public T getValue() {
            r2 = this;
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord<T> r0 = r2.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            r1 = r2
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.readable(r0, r1)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord mergeRecords(androidx.compose.runtime.snapshots.StateRecord r5, androidx.compose.runtime.snapshots.StateRecord r6, androidx.compose.runtime.snapshots.StateRecord r7) {
            r4 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r5 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            r1 = r6
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r1 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r7 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r7
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r4.getPolicy()
            java.lang.Object r2 = r1.getValue()
            java.lang.Object r3 = r7.getValue()
            boolean r0 = r0.equivalent(r2, r3)
            if (r0 == 0) goto L25
            goto L4c
        L25:
            androidx.compose.runtime.SnapshotMutationPolicy r6 = r4.getPolicy()
            java.lang.Object r5 = r5.getValue()
            java.lang.Object r0 = r1.getValue()
            java.lang.Object r1 = r7.getValue()
            java.lang.Object r5 = r6.merge(r5, r0, r1)
            if (r5 == 0) goto L4b
            androidx.compose.runtime.snapshots.StateRecord r6 = r7.create()
            java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.mergeRecords$lambda$4>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
            r7 = r6
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r7 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r7
            r7.setValue(r5)
            goto L4c
        L4b:
            r6 = 0
        L4c:
            return r6
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r2 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r2
            r1.next = r2
            return
    }

    @Override // androidx.compose.runtime.MutableState
    public void setValue(T r6) {
            r5 = this;
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord<T> r0 = r5.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r0
            androidx.compose.runtime.SnapshotMutationPolicy r1 = r5.getPolicy()
            java.lang.Object r2 = r0.getValue()
            boolean r1 = r1.equivalent(r2, r6)
            if (r1 != 0) goto L45
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord<T> r1 = r5.next
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L42
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L42
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L42
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0     // Catch: java.lang.Throwable -> L42
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.overwritableRecord(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L42
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r0     // Catch: java.lang.Throwable -> L42
            r0.setValue(r6)     // Catch: java.lang.Throwable -> L42
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L42
            monitor-exit(r2)
            r6 = r5
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r6)
            goto L45
        L42:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
        L45:
            return
    }

    public java.lang.String toString() {
            r3 = this;
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord<T> r0 = r3.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableStateImpl$StateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableState(value="
            r1.<init>(r2)
            java.lang.Object r0 = r0.getValue()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
