package androidx.compose.runtime;
/* compiled from: SnapshotIntState.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001%B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0019\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0002\u0010\u001aJ\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cH\u0096\u0002J\"\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020$H\u0016R\u001a\u0010\u0007\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0006R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableIntStateImpl;", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "", "value", "(I)V", "debuggerDisplayValue", "getDebuggerDisplayValue$annotations", "()V", "getDebuggerDisplayValue", "()I", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "intValue", "getIntValue", "setIntValue", "next", "Landroidx/compose/runtime/SnapshotMutableIntStateImpl$IntStateStateRecord;", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "component1", "()Ljava/lang/Integer;", "component2", "Lkotlin/Function1;", "", "mergeRecords", "previous", "current", "applied", "prependStateRecord", "toString", "", "IntStateStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class SnapshotMutableIntStateImpl extends androidx.compose.runtime.snapshots.StateObjectImpl implements androidx.compose.runtime.MutableIntState, androidx.compose.runtime.snapshots.SnapshotMutableState<java.lang.Integer> {
    public static final int $stable = 0;
    private androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord next;

    /* compiled from: SnapshotIntState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0016J\b\u0010\n\u001a\u00020\u0001H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableIntStateImpl$IntStateStateRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "value", "", "(I)V", "getValue", "()I", "setValue", "assign", "", "create", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class IntStateStateRecord extends androidx.compose.runtime.snapshots.StateRecord {
        private int value;

        public IntStateStateRecord(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r2 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r2
                int r2 = r2.value
                r1.value = r2
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r2 = this;
                androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = new androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord
                int r1 = r2.value
                r0.<init>(r1)
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        public final int getValue() {
                r1 = this;
                int r0 = r1.value
                return r0
        }

        public final void setValue(int r1) {
                r0 = this;
                r0.value = r1
                return
        }
    }

    static {
            return
    }

    public SnapshotMutableIntStateImpl(int r3) {
            r2 = this;
            r2.<init>()
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = new androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord
            r0.<init>(r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            boolean r1 = r1.isInSnapshot()
            if (r1 == 0) goto L1e
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r1 = new androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord
            r1.<init>(r3)
            r3 = 1
            r1.setSnapshotId$runtime_release(r3)
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            r0.setNext$runtime_release(r1)
        L1e:
            r2.next = r0
            return
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.MutableState
    public java.lang.Integer component1() {
            r1 = this;
            int r0 = r1.getIntValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.MutableState
    public /* bridge */ /* synthetic */ java.lang.Integer component1() {
            r1 = this;
            java.lang.Integer r0 = r1.component1()
            return r0
    }

    @Override // androidx.compose.runtime.MutableState
    public kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> component2() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableIntStateImpl$component2$1 r0 = new androidx.compose.runtime.SnapshotMutableIntStateImpl$component2$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    public final int getDebuggerDisplayValue() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = r1.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r0
            int r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = r1.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            return r0
    }

    @Override // androidx.compose.runtime.MutableIntState, androidx.compose.runtime.IntState
    public int getIntValue() {
            r2 = this;
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = r2.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            r1 = r2
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.readable(r0, r1)
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r0
            int r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public androidx.compose.runtime.SnapshotMutationPolicy<java.lang.Integer> getPolicy() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord mergeRecords(androidx.compose.runtime.snapshots.StateRecord r2, androidx.compose.runtime.snapshots.StateRecord r3, androidx.compose.runtime.snapshots.StateRecord r4) {
            r1 = this;
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r2)
            r0 = r3
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r4 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r4
            int r2 = r0.getValue()
            int r4 = r4.getValue()
            if (r2 != r4) goto L18
            goto L19
        L18:
            r3 = 0
        L19:
            return r3
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r2 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r2
            r1.next = r2
            return
    }

    @Override // androidx.compose.runtime.MutableIntState
    public void setIntValue(int r6) {
            r5 = this;
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = r5.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r0
            int r1 = r0.getValue()
            if (r1 == r6) goto L3d
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r1 = r5.next
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L3a
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L3a
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L3a
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0     // Catch: java.lang.Throwable -> L3a
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.overwritableRecord(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L3a
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r0     // Catch: java.lang.Throwable -> L3a
            r0.setValue(r6)     // Catch: java.lang.Throwable -> L3a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r2)
            r6 = r5
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r6)
            goto L3d
        L3a:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
        L3d:
            return
    }

    public java.lang.String toString() {
            r3 = this;
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = r3.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableIntStateImpl$IntStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableIntState(value="
            r1.<init>(r2)
            int r0 = r0.getValue()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
