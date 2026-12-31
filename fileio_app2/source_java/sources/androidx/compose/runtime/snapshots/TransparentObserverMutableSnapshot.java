package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020\u0006H\u0016J\b\u00109\u001a\u00020\tH\u0016J\u0015\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0010¢\u0006\u0002\b>J\u0015\u0010?\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0010¢\u0006\u0002\b@J\r\u0010A\u001a\u00020\u0006H\u0010¢\u0006\u0002\bBJ\u0015\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u001dH\u0010¢\u0006\u0002\bEJ4\u0010F\u001a\u00020\u00012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0016J\u001e\u0010G\u001a\u00020=2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0016R\u0014\u0010\f\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8P@VX\u0090\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004@VX\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R$\u00100\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b1\u0010\u0013\"\u0004\b2\u0010\u0015R@\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004@VX\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010&\"\u0004\b5\u0010(¨\u0006H"}, d2 = {"Landroidx/compose/runtime/snapshots/TransparentObserverMutableSnapshot;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "parentSnapshot", "specifiedReadObserver", "Lkotlin/Function1;", "", "", "specifiedWriteObserver", "mergeParentObservers", "", "ownsParentSnapshot", "(Landroidx/compose/runtime/snapshots/MutableSnapshot;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", "currentSnapshot", "getCurrentSnapshot", "()Landroidx/compose/runtime/snapshots/MutableSnapshot;", "value", "", "id", "getId", "()I", "setId$runtime_release", "(I)V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "getInvalid$runtime_release", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "setInvalid$runtime_release", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/runtime/snapshots/StateObject;", "modified", "getModified$runtime_release", "()Landroidx/collection/MutableScatterSet;", "setModified", "(Landroidx/collection/MutableScatterSet;)V", "<set-?>", "readObserver", "getReadObserver$runtime_release", "()Lkotlin/jvm/functions/Function1;", "setReadObserver", "(Lkotlin/jvm/functions/Function1;)V", "readOnly", "getReadOnly", "()Z", "threadId", "", "getThreadId$runtime_release", "()J", "writeCount", "getWriteCount$runtime_release", "setWriteCount$runtime_release", "writeObserver", "getWriteObserver$runtime_release", "setWriteObserver", "apply", "Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "dispose", "hasPendingChanges", "nestedActivated", "", "snapshot", "Landroidx/compose/runtime/snapshots/Snapshot;", "nestedActivated$runtime_release", "nestedDeactivated", "nestedDeactivated$runtime_release", "notifyObjectsInitialized", "notifyObjectsInitialized$runtime_release", "recordModified", "state", "recordModified$runtime_release", "takeNestedMutableSnapshot", "takeNestedSnapshot", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransparentObserverMutableSnapshot extends androidx.compose.runtime.snapshots.MutableSnapshot {
    public static final int $stable = 8;
    private final boolean mergeParentObservers;
    private final boolean ownsParentSnapshot;
    private final androidx.compose.runtime.snapshots.MutableSnapshot parentSnapshot;
    private kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver;
    private final long threadId;
    private kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> writeObserver;

    static {
            return
    }

    public TransparentObserverMutableSnapshot(androidx.compose.runtime.snapshots.MutableSnapshot r3, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r5, boolean r6, boolean r7) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet$Companion r0 = androidx.compose.runtime.snapshots.SnapshotIdSet.Companion
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r0.getEMPTY()
            if (r3 == 0) goto Le
            kotlin.jvm.functions.Function1 r1 = r3.getReadObserver$runtime_release()
            if (r1 != 0) goto L1c
        Le:
            java.util.concurrent.atomic.AtomicReference r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getCurrentGlobalSnapshot$p()
            java.lang.Object r1 = r1.get()
            androidx.compose.runtime.snapshots.GlobalSnapshot r1 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r1
            kotlin.jvm.functions.Function1 r1 = r1.getReadObserver$runtime_release()
        L1c:
            kotlin.jvm.functions.Function1 r4 = androidx.compose.runtime.snapshots.SnapshotKt.access$mergedReadObserver(r4, r1, r6)
            if (r3 == 0) goto L28
            kotlin.jvm.functions.Function1 r1 = r3.getWriteObserver$runtime_release()
            if (r1 != 0) goto L36
        L28:
            java.util.concurrent.atomic.AtomicReference r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getCurrentGlobalSnapshot$p()
            java.lang.Object r1 = r1.get()
            androidx.compose.runtime.snapshots.GlobalSnapshot r1 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r1
            kotlin.jvm.functions.Function1 r1 = r1.getWriteObserver$runtime_release()
        L36:
            kotlin.jvm.functions.Function1 r5 = androidx.compose.runtime.snapshots.SnapshotKt.access$mergedWriteObserver(r5, r1)
            r1 = 0
            r2.<init>(r1, r0, r4, r5)
            r2.parentSnapshot = r3
            r2.mergeParentObservers = r6
            r2.ownsParentSnapshot = r7
            kotlin.jvm.functions.Function1 r3 = super.getReadObserver$runtime_release()
            r2.readObserver = r3
            kotlin.jvm.functions.Function1 r3 = super.getWriteObserver$runtime_release()
            r2.writeObserver = r3
            long r3 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
            r2.threadId = r3
            return
    }

    private final androidx.compose.runtime.snapshots.MutableSnapshot getCurrentSnapshot() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.parentSnapshot
            if (r0 != 0) goto Le
            java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getCurrentGlobalSnapshot$p()
            java.lang.Object r0 = r0.get()
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = (androidx.compose.runtime.snapshots.MutableSnapshot) r0
        Le:
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public androidx.compose.runtime.snapshots.SnapshotApplyResult apply() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.SnapshotApplyResult r0 = r0.apply()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
            r1 = this;
            r0 = 1
            r1.setDisposed$runtime_release(r0)
            boolean r0 = r1.ownsParentSnapshot
            if (r0 == 0) goto Lf
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.parentSnapshot
            if (r0 == 0) goto Lf
            r0.dispose()
        Lf:
            return
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public int getId() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            int r0 = r0.getId()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.SnapshotIdSet getInvalid$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r0.getInvalid$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public androidx.collection.MutableScatterSet<androidx.compose.runtime.snapshots.StateObject> getModified$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            androidx.collection.MutableScatterSet r0 = r0.getModified$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public /* bridge */ /* synthetic */ kotlin.jvm.functions.Function1 getReadObserver() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.getReadObserver$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getReadObserver$runtime_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r1.readObserver
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public boolean getReadOnly() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            boolean r0 = r0.getReadOnly()
            return r0
    }

    public final long getThreadId$runtime_release() {
            r2 = this;
            long r0 = r2.threadId
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public int getWriteCount$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            int r0 = r0.getWriteCount$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getWriteObserver$runtime_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r1.writeObserver
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public boolean hasPendingChanges() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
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

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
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

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedDeactivated$runtime_release */
    public /* bridge */ /* synthetic */ void mo3428nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            r0.nestedDeactivated$runtime_release(r1)
            return
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            r0.notifyObjectsInitialized$runtime_release()
            return
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: recordModified$runtime_release */
    public void mo3429recordModified$runtime_release(androidx.compose.runtime.snapshots.StateObject r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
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

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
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

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public void setWriteCount$runtime_release(int r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r1.getCurrentSnapshot()
            r0.setWriteCount$runtime_release(r2)
            return
    }

    public void setWriteObserver(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r1) {
            r0 = this;
            r0.writeObserver = r1
            return
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public androidx.compose.runtime.snapshots.MutableSnapshot takeNestedMutableSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r11, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r12) {
            r10 = this;
            kotlin.jvm.functions.Function1 r0 = r10.getReadObserver$runtime_release()
            r1 = 0
            r2 = 4
            r3 = 0
            kotlin.jvm.functions.Function1 r6 = androidx.compose.runtime.snapshots.SnapshotKt.mergedReadObserver$default(r11, r0, r1, r2, r3)
            kotlin.jvm.functions.Function1 r11 = r10.getWriteObserver$runtime_release()
            kotlin.jvm.functions.Function1 r7 = androidx.compose.runtime.snapshots.SnapshotKt.access$mergedWriteObserver(r12, r11)
            boolean r11 = r10.mergeParentObservers
            if (r11 != 0) goto L2a
            androidx.compose.runtime.snapshots.MutableSnapshot r11 = r10.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.MutableSnapshot r5 = r11.takeNestedMutableSnapshot(r3, r7)
            androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r11 = new androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot
            r8 = 0
            r9 = 1
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            androidx.compose.runtime.snapshots.MutableSnapshot r11 = (androidx.compose.runtime.snapshots.MutableSnapshot) r11
            goto L32
        L2a:
            androidx.compose.runtime.snapshots.MutableSnapshot r11 = r10.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.MutableSnapshot r11 = r11.takeNestedMutableSnapshot(r6, r7)
        L32:
            return r11
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public androidx.compose.runtime.snapshots.Snapshot takeNestedSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r5) {
            r4 = this;
            kotlin.jvm.functions.Function1 r0 = r4.getReadObserver$runtime_release()
            r1 = 0
            r2 = 4
            r3 = 0
            kotlin.jvm.functions.Function1 r5 = androidx.compose.runtime.snapshots.SnapshotKt.mergedReadObserver$default(r5, r0, r1, r2, r3)
            boolean r0 = r4.mergeParentObservers
            if (r0 != 0) goto L1d
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r4.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.takeNestedSnapshot(r3)
            r1 = 1
            androidx.compose.runtime.snapshots.Snapshot r5 = androidx.compose.runtime.snapshots.SnapshotKt.access$createTransparentSnapshotWithNoParentReadObserver(r0, r5, r1)
            goto L25
        L1d:
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r4.getCurrentSnapshot()
            androidx.compose.runtime.snapshots.Snapshot r5 = r0.takeNestedSnapshot(r5)
        L25:
            return r5
    }
}
