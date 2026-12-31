package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u00103\u001a\u00020\u0006H\u0016J\b\u00104\u001a\u00020\bH\u0016J\u0015\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0001H\u0010¢\u0006\u0002\b8J\u0015\u00109\u001a\u0002062\u0006\u00107\u001a\u00020\u0001H\u0010¢\u0006\u0002\b:J\r\u0010;\u001a\u00020\u0006H\u0010¢\u0006\u0002\b<J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u001cH\u0010¢\u0006\u0002\b?J\u001e\u0010@\u001a\u00020\u00012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00158P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8P@VX\u0090\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004@VX\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\rR\u0014\u0010-\u001a\u00020.X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\"\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%¨\u0006A"}, d2 = {"Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "previousSnapshot", "specifiedReadObserver", "Lkotlin/Function1;", "", "", "mergeParentObservers", "", "ownsPreviousSnapshot", "(Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;ZZ)V", "currentSnapshot", "getCurrentSnapshot", "()Landroidx/compose/runtime/snapshots/Snapshot;", "value", "", "id", "getId", "()I", "setId$runtime_release", "(I)V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "getInvalid$runtime_release", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "setInvalid$runtime_release", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/runtime/snapshots/StateObject;", "modified", "getModified$runtime_release", "()Landroidx/collection/MutableScatterSet;", "setModified", "(Landroidx/collection/MutableScatterSet;)V", "<set-?>", "readObserver", "getReadObserver$runtime_release", "()Lkotlin/jvm/functions/Function1;", "setReadObserver", "(Lkotlin/jvm/functions/Function1;)V", "readOnly", "getReadOnly", "()Z", "root", "getRoot", "threadId", "", "getThreadId$runtime_release", "()J", "writeObserver", "getWriteObserver$runtime_release", "dispose", "hasPendingChanges", "nestedActivated", "", "snapshot", "nestedActivated$runtime_release", "nestedDeactivated", "nestedDeactivated$runtime_release", "notifyObjectsInitialized", "notifyObjectsInitialized$runtime_release", "recordModified", "state", "recordModified$runtime_release", "takeNestedSnapshot", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransparentObserverSnapshot extends androidx.compose.runtime.snapshots.Snapshot {
    public static final int $stable = 8;
    private final boolean mergeParentObservers;
    private final boolean ownsPreviousSnapshot;
    private final androidx.compose.runtime.snapshots.Snapshot previousSnapshot;
    private kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver;
    private final androidx.compose.runtime.snapshots.Snapshot root;
    private final long threadId;
    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> writeObserver;

    static {
            return
    }

    public TransparentObserverSnapshot(androidx.compose.runtime.snapshots.Snapshot r4, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r5, boolean r6, boolean r7) {
            r3 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet$Companion r0 = androidx.compose.runtime.snapshots.SnapshotIdSet.Companion
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r0.getEMPTY()
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            r3.previousSnapshot = r4
            r3.mergeParentObservers = r6
            r3.ownsPreviousSnapshot = r7
            if (r4 == 0) goto L19
            kotlin.jvm.functions.Function1 r4 = r4.getReadObserver()
            if (r4 != 0) goto L27
        L19:
            java.util.concurrent.atomic.AtomicReference r4 = androidx.compose.runtime.snapshots.SnapshotKt.access$getCurrentGlobalSnapshot$p()
            java.lang.Object r4 = r4.get()
            androidx.compose.runtime.snapshots.GlobalSnapshot r4 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r4
            kotlin.jvm.functions.Function1 r4 = r4.getReadObserver$runtime_release()
        L27:
            kotlin.jvm.functions.Function1 r4 = androidx.compose.runtime.snapshots.SnapshotKt.access$mergedReadObserver(r5, r4, r6)
            r3.readObserver = r4
            long r4 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
            r3.threadId = r4
            r4 = r3
            androidx.compose.runtime.snapshots.Snapshot r4 = (androidx.compose.runtime.snapshots.Snapshot) r4
            r3.root = r4
            return
    }

    private final androidx.compose.runtime.snapshots.Snapshot getCurrentSnapshot() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.previousSnapshot
            if (r0 != 0) goto Le
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getCurrentGlobalSnapshot$p()
            java.lang.Object r0 = r0.get()
            androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
        Le:
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
            r1 = this;
            r0 = 1
            r1.setDisposed$runtime_release(r0)
            boolean r0 = r1.ownsPreviousSnapshot
            if (r0 == 0) goto Lf
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.previousSnapshot
            if (r0 == 0) goto Lf
            r0.dispose()
        Lf:
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public int getId() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            int r0 = r0.getId()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.SnapshotIdSet getInvalid$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r0.getInvalid$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.collection.MutableScatterSet<androidx.compose.runtime.snapshots.StateObject> getModified$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            androidx.collection.MutableScatterSet r0 = r0.getModified$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public /* bridge */ /* synthetic */ kotlin.jvm.functions.Function1 getReadObserver() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.getReadObserver$runtime_release()
            return r0
    }

    public kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getReadObserver$runtime_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r1.readObserver
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean getReadOnly() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            boolean r0 = r0.getReadOnly()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.Snapshot getRoot() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.root
            return r0
    }

    public final long getThreadId$runtime_release() {
            r2 = this;
            long r0 = r2.threadId
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getWriteObserver$runtime_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r1.writeObserver
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean hasPendingChanges() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            boolean r0 = r0.hasPendingChanges()
            return r0
    }

    public java.lang.Void nestedActivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedActivated$runtime_release */
    public /* bridge */ /* synthetic */ void mo3427nestedActivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            r0.nestedActivated$runtime_release(r1)
            return
    }

    public java.lang.Void nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedDeactivated$runtime_release */
    public /* bridge */ /* synthetic */ void mo3428nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            r0.nestedDeactivated$runtime_release(r1)
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            r0.notifyObjectsInitialized$runtime_release()
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: recordModified$runtime_release */
    public void mo3429recordModified$runtime_release(androidx.compose.runtime.snapshots.StateObject r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.getCurrentSnapshot()
            r0.mo3429recordModified$runtime_release(r2)
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void setId$runtime_release(int r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void setInvalid$runtime_release(androidx.compose.runtime.snapshots.SnapshotIdSet r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    public void setModified(androidx.collection.MutableScatterSet<androidx.compose.runtime.snapshots.StateObject> r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMapKt.unsupported()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    public void setReadObserver(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r1) {
            r0 = this;
            r0.readObserver = r1
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.Snapshot takeNestedSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r5) {
            r4 = this;
            kotlin.jvm.functions.Function1 r0 = r4.getReadObserver$runtime_release()
            r1 = 0
            r2 = 4
            r3 = 0
            kotlin.jvm.functions.Function1 r5 = androidx.compose.runtime.snapshots.SnapshotKt.mergedReadObserver$default(r5, r0, r1, r2, r3)
            boolean r0 = r4.mergeParentObservers
            if (r0 != 0) goto L1d
            androidx.compose.runtime.snapshots.Snapshot r0 = r4.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.takeNestedSnapshot(r3)
            r1 = 1
            androidx.compose.runtime.snapshots.Snapshot r5 = androidx.compose.runtime.snapshots.SnapshotKt.access$createTransparentSnapshotWithNoParentReadObserver(r0, r5, r1)
            goto L25
        L1d:
            androidx.compose.runtime.snapshots.Snapshot r0 = r4.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.Snapshot r5 = r0.takeNestedSnapshot(r5)
        L25:
            return r5
    }
}
