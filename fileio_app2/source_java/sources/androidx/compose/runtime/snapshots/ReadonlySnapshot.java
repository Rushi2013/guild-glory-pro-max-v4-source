package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\b\u0010\u001f\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u0015\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0001H\u0010¢\u0006\u0002\b#J\u0015\u0010$\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0001H\u0010¢\u0006\u0002\b%J\r\u0010&\u001a\u00020\tH\u0010¢\u0006\u0002\b'J\u0015\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\rH\u0010¢\u0006\u0002\b*J\u001e\u0010+\u001a\u00020\u00012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016R4\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8P@VX\u0090\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014¨\u0006,"}, d2 = {"Landroidx/compose/runtime/snapshots/ReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "id", "", "invalid", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "readObserver", "Lkotlin/Function1;", "", "", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;)V", "value", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/runtime/snapshots/StateObject;", "modified", "getModified$runtime_release", "()Landroidx/collection/MutableScatterSet;", "setModified", "(Landroidx/collection/MutableScatterSet;)V", "getReadObserver$runtime_release", "()Lkotlin/jvm/functions/Function1;", "readOnly", "", "getReadOnly", "()Z", "root", "getRoot", "()Landroidx/compose/runtime/snapshots/Snapshot;", "snapshots", "writeObserver", "getWriteObserver$runtime_release", "dispose", "hasPendingChanges", "nestedActivated", "snapshot", "nestedActivated$runtime_release", "nestedDeactivated", "nestedDeactivated$runtime_release", "notifyObjectsInitialized", "notifyObjectsInitialized$runtime_release", "recordModified", "state", "recordModified$runtime_release", "takeNestedSnapshot", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReadonlySnapshot extends androidx.compose.runtime.snapshots.Snapshot {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver;
    private int snapshots;

    static {
            return
    }

    public ReadonlySnapshot(int r2, androidx.compose.runtime.snapshots.SnapshotIdSet r3, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            r1.readObserver = r4
            r2 = 1
            r1.snapshots = r2
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
            r1 = this;
            boolean r0 = r1.getDisposed$runtime_release()
            if (r0 != 0) goto Lf
            r0 = r1
            androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
            r1.mo3428nestedDeactivated$runtime_release(r0)
            super.dispose()
        Lf:
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.collection.MutableScatterSet<androidx.compose.runtime.snapshots.StateObject> getModified$runtime_release() {
            r1 = this;
            r0 = 0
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
            r0 = 1
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.Snapshot getRoot() {
            r1 = this;
            r0 = r1
            androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getWriteObserver$runtime_release() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean hasPendingChanges() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedActivated$runtime_release */
    public void mo3427nestedActivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            int r1 = r0.snapshots
            int r1 = r1 + 1
            r0.snapshots = r1
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedDeactivated$runtime_release */
    public void mo3428nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            int r1 = r0.snapshots
            int r1 = r1 + (-1)
            r0.snapshots = r1
            if (r1 != 0) goto Lb
            r0.closeAndReleasePinning$runtime_release()
        Lb:
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime_release() {
            r0 = this;
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: recordModified$runtime_release */
    public void mo3429recordModified$runtime_release(androidx.compose.runtime.snapshots.StateObject r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotKt.access$reportReadonlySnapshotWrite()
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

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.Snapshot takeNestedSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r9) {
            r8 = this;
            r0 = r8
            androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
            androidx.compose.runtime.snapshots.SnapshotKt.access$validateOpen(r0)
            androidx.compose.runtime.snapshots.NestedReadonlySnapshot r1 = new androidx.compose.runtime.snapshots.NestedReadonlySnapshot
            int r2 = r8.getId()
            androidx.compose.runtime.snapshots.SnapshotIdSet r3 = r8.getInvalid$runtime_release()
            kotlin.jvm.functions.Function1 r4 = r8.getReadObserver$runtime_release()
            r5 = 4
            r6 = 0
            r7 = 0
            kotlin.jvm.functions.Function1 r9 = androidx.compose.runtime.snapshots.SnapshotKt.mergedReadObserver$default(r9, r4, r7, r5, r6)
            r1.<init>(r2, r3, r9, r0)
            androidx.compose.runtime.snapshots.Snapshot r1 = (androidx.compose.runtime.snapshots.Snapshot) r1
            return r1
    }
}
