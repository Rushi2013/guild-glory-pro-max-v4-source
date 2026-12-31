package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000bJ\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0001H\u0010¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0001H\u0010¢\u0006\u0002\b$J\r\u0010%\u001a\u00020\tH\u0010¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020\u000eH\u0010¢\u0006\u0002\b)J\u001e\u0010*\u001a\u00020\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\"\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014¨\u0006+"}, d2 = {"Landroidx/compose/runtime/snapshots/NestedReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "id", "", "invalid", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "readObserver", "Lkotlin/Function1;", "", "", "parent", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/snapshots/Snapshot;)V", "modified", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/runtime/snapshots/StateObject;", "getModified$runtime_release", "()Landroidx/collection/MutableScatterSet;", "getParent", "()Landroidx/compose/runtime/snapshots/Snapshot;", "getReadObserver$runtime_release", "()Lkotlin/jvm/functions/Function1;", "readOnly", "", "getReadOnly", "()Z", "root", "getRoot", "writeObserver", "getWriteObserver$runtime_release", "dispose", "hasPendingChanges", "nestedActivated", "", "snapshot", "nestedActivated$runtime_release", "nestedDeactivated", "nestedDeactivated$runtime_release", "notifyObjectsInitialized", "notifyObjectsInitialized$runtime_release", "recordModified", "state", "recordModified$runtime_release", "takeNestedSnapshot", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedReadonlySnapshot extends androidx.compose.runtime.snapshots.Snapshot {
    public static final int $stable = 8;
    private final androidx.compose.runtime.snapshots.Snapshot parent;
    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver;

    static {
            return
    }

    public NestedReadonlySnapshot(int r2, androidx.compose.runtime.snapshots.SnapshotIdSet r3, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4, androidx.compose.runtime.snapshots.Snapshot r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            r1.readObserver = r4
            r1.parent = r5
            r2 = r1
            androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2
            r5.mo3427nestedActivated$runtime_release(r2)
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
            r2 = this;
            boolean r0 = r2.getDisposed$runtime_release()
            if (r0 != 0) goto L20
            int r0 = r2.getId()
            androidx.compose.runtime.snapshots.Snapshot r1 = r2.parent
            int r1 = r1.getId()
            if (r0 == r1) goto L15
            r2.closeAndReleasePinning$runtime_release()
        L15:
            androidx.compose.runtime.snapshots.Snapshot r0 = r2.parent
            r1 = r2
            androidx.compose.runtime.snapshots.Snapshot r1 = (androidx.compose.runtime.snapshots.Snapshot) r1
            r0.mo3428nestedDeactivated$runtime_release(r1)
            super.dispose()
        L20:
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.collection.MutableScatterSet<androidx.compose.runtime.snapshots.StateObject> getModified$runtime_release() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final androidx.compose.runtime.snapshots.Snapshot getParent() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.parent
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
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.parent
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.getRoot()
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
            r0 = this;
            return
    }

    public java.lang.Void recordModified$runtime_release(androidx.compose.runtime.snapshots.StateObject r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotKt.access$reportReadonlySnapshotWrite()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: recordModified$runtime_release  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo3429recordModified$runtime_release(androidx.compose.runtime.snapshots.StateObject r1) {
            r0 = this;
            r0.recordModified$runtime_release(r1)
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.NestedReadonlySnapshot takeNestedSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r8) {
            r7 = this;
            androidx.compose.runtime.snapshots.NestedReadonlySnapshot r0 = new androidx.compose.runtime.snapshots.NestedReadonlySnapshot
            int r1 = r7.getId()
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r7.getInvalid$runtime_release()
            kotlin.jvm.functions.Function1 r3 = r7.getReadObserver$runtime_release()
            r4 = 4
            r5 = 0
            r6 = 0
            kotlin.jvm.functions.Function1 r8 = androidx.compose.runtime.snapshots.SnapshotKt.mergedReadObserver$default(r8, r3, r6, r4, r5)
            androidx.compose.runtime.snapshots.Snapshot r3 = r7.parent
            r0.<init>(r1, r2, r8, r3)
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public /* bridge */ /* synthetic */ androidx.compose.runtime.snapshots.Snapshot takeNestedSnapshot(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.NestedReadonlySnapshot r1 = r0.takeNestedSnapshot(r1)
            androidx.compose.runtime.snapshots.Snapshot r1 = (androidx.compose.runtime.snapshots.Snapshot) r1
            return r1
    }
}
