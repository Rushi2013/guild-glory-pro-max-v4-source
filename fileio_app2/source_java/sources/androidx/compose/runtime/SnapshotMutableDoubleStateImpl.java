package androidx.compose.runtime;
/* compiled from: SnapshotDoubleState.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001!B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0015\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00190\u0018H\u0096\u0002J\"\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\fH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016R$\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Landroidx/compose/runtime/SnapshotMutableDoubleStateImpl;", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/MutableDoubleState;", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "", "value", "(D)V", "doubleValue", "getDoubleValue", "()D", "setDoubleValue", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "next", "Landroidx/compose/runtime/SnapshotMutableDoubleStateImpl$DoubleStateStateRecord;", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "component1", "()Ljava/lang/Double;", "component2", "Lkotlin/Function1;", "", "mergeRecords", "previous", "current", "applied", "prependStateRecord", "toString", "", "DoubleStateStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class SnapshotMutableDoubleStateImpl extends androidx.compose.runtime.snapshots.StateObjectImpl implements androidx.compose.runtime.MutableDoubleState, androidx.compose.runtime.snapshots.SnapshotMutableState<java.lang.Double> {
    public static final int $stable = 0;
    private androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord next;

    /* compiled from: SnapshotDoubleState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0016J\b\u0010\n\u001a\u00020\u0001H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableDoubleStateImpl$DoubleStateStateRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "value", "", "(D)V", "getValue", "()D", "setValue", "assign", "", "create", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class DoubleStateStateRecord extends androidx.compose.runtime.snapshots.StateRecord {
        private double value;

        public DoubleStateStateRecord(double r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r3) {
                r2 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r3 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r3
                double r0 = r3.value
                r2.value = r0
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r3 = this;
                androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = new androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord
                double r1 = r3.value
                r0.<init>(r1)
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        public final double getValue() {
                r2 = this;
                double r0 = r2.value
                return r0
        }

        public final void setValue(double r1) {
                r0 = this;
                r0.value = r1
                return
        }
    }

    static {
            return
    }

    public SnapshotMutableDoubleStateImpl(double r3) {
            r2 = this;
            r2.<init>()
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = new androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord
            r0.<init>(r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            boolean r1 = r1.isInSnapshot()
            if (r1 == 0) goto L1e
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r1 = new androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord
            r1.<init>(r3)
            r3 = 1
            r1.setSnapshotId$runtime_release(r3)
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            r0.setNext$runtime_release(r1)
        L1e:
            r2.next = r0
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.MutableState
    public java.lang.Double component1() {
            r2 = this;
            double r0 = r2.getDoubleValue()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.MutableState
    public /* bridge */ /* synthetic */ java.lang.Double component1() {
            r1 = this;
            java.lang.Double r0 = r1.component1()
            return r0
    }

    @Override // androidx.compose.runtime.MutableState
    public kotlin.jvm.functions.Function1<java.lang.Double, kotlin.Unit> component2() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$component2$1 r0 = new androidx.compose.runtime.SnapshotMutableDoubleStateImpl$component2$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    @Override // androidx.compose.runtime.MutableDoubleState, androidx.compose.runtime.DoubleState
    public double getDoubleValue() {
            r2 = this;
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = r2.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            r1 = r2
            androidx.compose.runtime.snapshots.StateObject r1 = (androidx.compose.runtime.snapshots.StateObject) r1
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.readable(r0, r1)
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r0
            double r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = r1.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public androidx.compose.runtime.SnapshotMutationPolicy<java.lang.Double> getPolicy() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord mergeRecords(androidx.compose.runtime.snapshots.StateRecord r5, androidx.compose.runtime.snapshots.StateRecord r6, androidx.compose.runtime.snapshots.StateRecord r7) {
            r4 = this;
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r5)
            r0 = r6
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r5)
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r7 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r7
            double r0 = r0.getValue()
            double r2 = r7.getValue()
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L1a
            goto L1b
        L1a:
            r6 = 0
        L1b:
            return r6
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r2 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r2
            r1.next = r2
            return
    }

    @Override // androidx.compose.runtime.MutableDoubleState
    public void setDoubleValue(double r6) {
            r5 = this;
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = r5.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r0
            double r1 = r0.getValue()
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L13
            goto L3c
        L13:
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r1 = r5.next
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.SnapshotKt.getSnapshotInitializer()
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L3d
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.overwritableRecord(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r0     // Catch: java.lang.Throwable -> L3d
            r0.setValue(r6)     // Catch: java.lang.Throwable -> L3d
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r2)
            r6 = r5
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r6)
        L3c:
            return
        L3d:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
    }

    public java.lang.String toString() {
            r4 = this;
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = r4.next
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.SnapshotMutableDoubleStateImpl$DoubleStateStateRecord r0 = (androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableDoubleState(value="
            r1.<init>(r2)
            double r2 = r0.getValue()
            java.lang.StringBuilder r0 = r1.append(r2)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r4.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
