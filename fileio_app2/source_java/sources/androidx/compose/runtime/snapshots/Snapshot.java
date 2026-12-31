package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 T2\u00020\u0001:\u0001TB\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\r\u00101\u001a\u00020\"H\u0000¢\u0006\u0002\b2J\r\u00103\u001a\u00020\"H\u0010¢\u0006\u0002\b4J\b\u00105\u001a\u00020\"H\u0016J\"\u00106\u001a\u0002H7\"\u0004\b\u0000\u001072\f\u00108\u001a\b\u0012\u0004\u0012\u0002H709H\u0086\b¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\bH&J\n\u0010<\u001a\u0004\u0018\u00010\u0000H\u0011J\u0015\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u0000H ¢\u0006\u0002\b?J\u0015\u0010@\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u0000H ¢\u0006\u0002\bAJ\r\u0010B\u001a\u00020\"H ¢\u0006\u0002\bCJ\u0015\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\u001aH ¢\u0006\u0002\bFJ\r\u0010G\u001a\u00020\"H\u0000¢\u0006\u0002\bHJ\r\u0010I\u001a\u00020\"H\u0010¢\u0006\u0002\bJJ\u0012\u0010K\u001a\u00020\"2\b\u0010>\u001a\u0004\u0018\u00010\u0000H\u0011J \u0010L\u001a\u00020\u00002\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\"\u0018\u00010!H&J\r\u0010M\u001a\u00020\u0003H\u0000¢\u0006\u0002\bNJ\n\u0010O\u001a\u0004\u0018\u00010\u0000H\u0007J\u0012\u0010P\u001a\u00020\"2\b\u0010Q\u001a\u0004\u0018\u00010\u0000H\u0007J\r\u0010R\u001a\u00020\"H\u0000¢\u0006\u0002\bSR\u001a\u0010\u0007\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003@PX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0016\u001a\u00020\b8À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X \u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u0003X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001e\u0010\u001fR(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\"\u0018\u00010!8 X¡\u0004¢\u0006\f\u0012\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0012\u0010(\u001a\u00020\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R$\u0010,\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00038P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u0011R \u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\"\u0018\u00010!X \u0004¢\u0006\u0006\u001a\u0004\b0\u0010%\u0082\u0001\u0004UVWX¨\u0006Y"}, d2 = {"Landroidx/compose/runtime/snapshots/Snapshot;", "", "id", "", "invalid", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "disposed", "", "getDisposed$runtime_release", "()Z", "setDisposed$runtime_release", "(Z)V", "<set-?>", "getId", "()I", "setId$runtime_release", "(I)V", "getInvalid$runtime_release", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "setInvalid$runtime_release", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "isPinned", "isPinned$runtime_release", "modified", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/runtime/snapshots/StateObject;", "getModified$runtime_release", "()Landroidx/collection/MutableScatterSet;", "pinningTrackingHandle", "getPinningTrackingHandle$annotations", "()V", "readObserver", "Lkotlin/Function1;", "", "getReadObserver$annotations", "getReadObserver", "()Lkotlin/jvm/functions/Function1;", "readOnly", "getReadOnly", "root", "getRoot", "()Landroidx/compose/runtime/snapshots/Snapshot;", "value", "writeCount", "getWriteCount$runtime_release", "setWriteCount$runtime_release", "writeObserver", "getWriteObserver$runtime_release", "closeAndReleasePinning", "closeAndReleasePinning$runtime_release", "closeLocked", "closeLocked$runtime_release", "dispose", "enter", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "hasPendingChanges", "makeCurrent", "nestedActivated", "snapshot", "nestedActivated$runtime_release", "nestedDeactivated", "nestedDeactivated$runtime_release", "notifyObjectsInitialized", "notifyObjectsInitialized$runtime_release", "recordModified", "state", "recordModified$runtime_release", "releasePinnedSnapshotLocked", "releasePinnedSnapshotLocked$runtime_release", "releasePinnedSnapshotsForCloseLocked", "releasePinnedSnapshotsForCloseLocked$runtime_release", "restoreCurrent", "takeNestedSnapshot", "takeoverPinnedSnapshot", "takeoverPinnedSnapshot$runtime_release", "unsafeEnter", "unsafeLeave", "oldSnapshot", "validateNotDisposed", "validateNotDisposed$runtime_release", "Companion", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/NestedReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/ReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Snapshot {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.snapshots.Snapshot.Companion Companion = null;
    public static final int PreexistingSnapshotId = 1;
    private boolean disposed;
    private int id;
    private androidx.compose.runtime.snapshots.SnapshotIdSet invalid;
    private int pinningTrackingHandle;

    /* compiled from: Snapshot.kt */
    @kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0001J\"\u0010\u0018\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001bH\u0086\b¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0001J\u0006\u0010\u001f\u001a\u00020 JO\u0010!\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 \u0018\u00010#2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 \u0018\u00010#2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001b¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0004H\u0007J&\u0010'\u001a\u00020(2\u001e\u0010)\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010+\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 0*J\u001a\u0010,\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 0#J\n\u0010-\u001a\u0004\u0018\u00010\u0007H\u0001J\u0012\u0010.\u001a\u00020 2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0001J0\u0010/\u001a\u00020 2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u00100\u001a\u00020\u00072\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 \u0018\u00010#H\u0001J\u0006\u00101\u001a\u00020 J6\u00102\u001a\u0002032\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 \u0018\u00010#2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 \u0018\u00010#J\u001e\u00104\u001a\u00020\u00072\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 \u0018\u00010#J\"\u00105\u001a\u0002H6\"\u0004\b\u0000\u001062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H60\u001bH\u0086\b¢\u0006\u0002\u0010\u001cJ4\u00107\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u0002H\u00190\u001b¢\u0006\u0002\b8H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\tR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0011\u001a\u00020\u000e*\u00020\u00128Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0011\u001a\u00020\u000e*\u00020\u00158Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016¨\u00069"}, d2 = {"Landroidx/compose/runtime/snapshots/Snapshot$Companion;", "", "()V", "PreexistingSnapshotId", "", "getPreexistingSnapshotId$annotations", "current", "Landroidx/compose/runtime/snapshots/Snapshot;", "getCurrent", "()Landroidx/compose/runtime/snapshots/Snapshot;", "currentThreadSnapshot", "getCurrentThreadSnapshot$annotations", "getCurrentThreadSnapshot", "isApplyObserverNotificationPending", "", "()Z", "isInSnapshot", "canBeReused", "Landroidx/compose/runtime/snapshots/TransparentObserverMutableSnapshot;", "getCanBeReused", "(Landroidx/compose/runtime/snapshots/TransparentObserverMutableSnapshot;)Z", "Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;", "(Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;)Z", "createNonObservableSnapshot", "global", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "makeCurrentNonObservable", "previous", "notifyObjectsInitialized", "", "observe", "readObserver", "Lkotlin/Function1;", "writeObserver", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "openSnapshotCount", "registerApplyObserver", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "observer", "Lkotlin/Function2;", "", "registerGlobalWriteObserver", "removeCurrent", "restoreCurrent", "restoreNonObservable", "nonObservable", "sendApplyNotifications", "takeMutableSnapshot", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "takeSnapshot", "withMutableSnapshot", "R", "withoutReadObservation", "Landroidx/compose/runtime/DisallowComposableCalls;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        public static /* synthetic */ void $r8$lambda$Bb0cCydqw6jHa8lL87_KyHycPgI(kotlin.jvm.functions.Function1 r0) {
                registerGlobalWriteObserver$lambda$9(r0)
                return
        }

        public static /* synthetic */ void $r8$lambda$GEUC571cySCO9vsVP4XWU3olfh0(kotlin.jvm.functions.Function2 r0) {
                registerApplyObserver$lambda$6(r0)
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final boolean getCanBeReused(androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r5) {
                r4 = this;
                long r0 = r5.getThreadId$runtime_release()
                long r2 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 != 0) goto Le
                r5 = 1
                goto Lf
            Le:
                r5 = 0
            Lf:
                return r5
        }

        private final boolean getCanBeReused(androidx.compose.runtime.snapshots.TransparentObserverSnapshot r5) {
                r4 = this;
                long r0 = r5.getThreadId$runtime_release()
                long r2 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 != 0) goto Le
                r5 = 1
                goto Lf
            Le:
                r5 = 0
            Lf:
                return r5
        }

        public static /* synthetic */ void getCurrentThreadSnapshot$annotations() {
                return
        }

        public static /* synthetic */ void getPreexistingSnapshotId$annotations() {
                return
        }

        public static /* synthetic */ java.lang.Object observe$default(androidx.compose.runtime.snapshots.Snapshot.Companion r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function0 r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                r0 = 0
                if (r6 == 0) goto L6
                r2 = r0
            L6:
                r5 = r5 & 2
                if (r5 == 0) goto Lb
                r3 = r0
            Lb:
                java.lang.Object r1 = r1.observe(r2, r3, r4)
                return r1
        }

        private static final void registerApplyObserver$lambda$6(kotlin.jvm.functions.Function2 r2) {
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r0)
                java.util.List r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getApplyObservers$p()     // Catch: java.lang.Throwable -> L16
                java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L16
                java.util.List r2 = kotlin.collections.CollectionsKt.minus(r1, r2)     // Catch: java.lang.Throwable -> L16
                androidx.compose.runtime.snapshots.SnapshotKt.access$setApplyObservers$p(r2)     // Catch: java.lang.Throwable -> L16
                kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
                monitor-exit(r0)
                return
            L16:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
        }

        private static final void registerGlobalWriteObserver$lambda$9(kotlin.jvm.functions.Function1 r2) {
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r0)
                java.util.List r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getGlobalWriteObservers$p()     // Catch: java.lang.Throwable -> L19
                java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L19
                java.util.List r2 = kotlin.collections.CollectionsKt.minus(r1, r2)     // Catch: java.lang.Throwable -> L19
                androidx.compose.runtime.snapshots.SnapshotKt.access$setGlobalWriteObservers$p(r2)     // Catch: java.lang.Throwable -> L19
                kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)
                androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot()
                return
            L19:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
        }

        public static /* synthetic */ androidx.compose.runtime.snapshots.MutableSnapshot takeMutableSnapshot$default(androidx.compose.runtime.snapshots.Snapshot.Companion r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                r0 = 0
                if (r5 == 0) goto L6
                r2 = r0
            L6:
                r4 = r4 & 2
                if (r4 == 0) goto Lb
                r3 = r0
            Lb:
                androidx.compose.runtime.snapshots.MutableSnapshot r1 = r1.takeMutableSnapshot(r2, r3)
                return r1
        }

        public static /* synthetic */ androidx.compose.runtime.snapshots.Snapshot takeSnapshot$default(androidx.compose.runtime.snapshots.Snapshot.Companion r0, kotlin.jvm.functions.Function1 r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L5
                r1 = 0
            L5:
                androidx.compose.runtime.snapshots.Snapshot r0 = r0.takeSnapshot(r1)
                return r0
        }

        public final androidx.compose.runtime.snapshots.Snapshot createNonObservableSnapshot() {
                r4 = this;
                androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                java.lang.Object r0 = r0.get()
                androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
                r1 = 0
                r2 = 6
                r3 = 0
                androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.createTransparentSnapshotWithNoParentReadObserver$default(r0, r3, r1, r2, r3)
                return r0
        }

        public final androidx.compose.runtime.snapshots.Snapshot getCurrent() {
                r1 = this;
                androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
                return r0
        }

        public final androidx.compose.runtime.snapshots.Snapshot getCurrentThreadSnapshot() {
                r1 = this;
                androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                java.lang.Object r0 = r0.get()
                androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
                return r0
        }

        public final <T> T global(kotlin.jvm.functions.Function0<? extends T> r3) {
                r2 = this;
                androidx.compose.runtime.snapshots.Snapshot r0 = r2.removeCurrent()
                java.lang.Object r3 = r3.invoke()
                androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
                r1.restoreCurrent(r0)
                return r3
        }

        public final boolean isApplyObserverNotificationPending() {
                r1 = this;
                androidx.compose.runtime.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getPendingApplyObserverCount$p()
                int r0 = r0.get()
                if (r0 <= 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                return r0
        }

        public final boolean isInSnapshot() {
                r1 = this;
                androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                return r0
        }

        public final androidx.compose.runtime.snapshots.Snapshot makeCurrentNonObservable(androidx.compose.runtime.snapshots.Snapshot r7) {
                r6 = this;
                boolean r0 = r7 instanceof androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot
                r1 = 0
                if (r0 == 0) goto L18
                r0 = r7
                androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r0 = (androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot) r0
                long r2 = r0.getThreadId$runtime_release()
                long r4 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L18
                r0.setReadObserver(r1)
                goto L38
            L18:
                boolean r0 = r7 instanceof androidx.compose.runtime.snapshots.TransparentObserverSnapshot
                if (r0 == 0) goto L2f
                r0 = r7
                androidx.compose.runtime.snapshots.TransparentObserverSnapshot r0 = (androidx.compose.runtime.snapshots.TransparentObserverSnapshot) r0
                long r2 = r0.getThreadId$runtime_release()
                long r4 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L2f
                r0.setReadObserver(r1)
                goto L38
            L2f:
                r0 = 0
                r2 = 6
                androidx.compose.runtime.snapshots.Snapshot r7 = androidx.compose.runtime.snapshots.SnapshotKt.createTransparentSnapshotWithNoParentReadObserver$default(r7, r1, r0, r2, r1)
                r7.makeCurrent()
            L38:
                return r7
        }

        public final void notifyObjectsInitialized() {
                r1 = this;
                androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
                r0.notifyObjectsInitialized$runtime_release()
                return
        }

        public final <T> T observe(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r9, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r10, kotlin.jvm.functions.Function0<? extends T> r11) {
                r8 = this;
                if (r9 != 0) goto L9
                if (r10 != 0) goto L9
                java.lang.Object r9 = r11.invoke()
                return r9
            L9:
                androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                java.lang.Object r0 = r0.get()
                androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
                boolean r1 = r0 instanceof androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot
                r2 = 0
                if (r1 == 0) goto L57
                r1 = r0
                androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r1 = (androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot) r1
                long r3 = r1.getThreadId$runtime_release()
                long r5 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 != 0) goto L57
                kotlin.jvm.functions.Function1 r3 = r1.getReadObserver$runtime_release()
                kotlin.jvm.functions.Function1 r4 = r1.getWriteObserver$runtime_release()
                r5 = r0
                androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r5 = (androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot) r5     // Catch: java.lang.Throwable -> L4f
                r6 = 0
                r7 = 4
                kotlin.jvm.functions.Function1 r9 = androidx.compose.runtime.snapshots.SnapshotKt.mergedReadObserver$default(r9, r3, r6, r7, r2)     // Catch: java.lang.Throwable -> L4f
                r5.setReadObserver(r9)     // Catch: java.lang.Throwable -> L4f
                androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r0 = (androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot) r0     // Catch: java.lang.Throwable -> L4f
                kotlin.jvm.functions.Function1 r9 = androidx.compose.runtime.snapshots.SnapshotKt.access$mergedWriteObserver(r10, r4)     // Catch: java.lang.Throwable -> L4f
                r0.setWriteObserver(r9)     // Catch: java.lang.Throwable -> L4f
                java.lang.Object r9 = r11.invoke()     // Catch: java.lang.Throwable -> L4f
                r1.setReadObserver(r3)
                r1.setWriteObserver(r4)
                return r9
            L4f:
                r9 = move-exception
                r1.setReadObserver(r3)
                r1.setWriteObserver(r4)
                throw r9
            L57:
                if (r0 == 0) goto L6a
                boolean r1 = r0 instanceof androidx.compose.runtime.snapshots.MutableSnapshot
                if (r1 == 0) goto L5e
                goto L6a
            L5e:
                if (r9 != 0) goto L65
                java.lang.Object r9 = r11.invoke()
                return r9
            L65:
                androidx.compose.runtime.snapshots.Snapshot r9 = r0.takeNestedSnapshot(r9)
                goto L7f
            L6a:
                androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r6 = new androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot
                boolean r1 = r0 instanceof androidx.compose.runtime.snapshots.MutableSnapshot
                if (r1 == 0) goto L73
                r2 = r0
                androidx.compose.runtime.snapshots.MutableSnapshot r2 = (androidx.compose.runtime.snapshots.MutableSnapshot) r2
            L73:
                r1 = r2
                r4 = 1
                r5 = 0
                r0 = r6
                r2 = r9
                r3 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                r9 = r6
                androidx.compose.runtime.snapshots.Snapshot r9 = (androidx.compose.runtime.snapshots.Snapshot) r9
            L7f:
                androidx.compose.runtime.snapshots.Snapshot r10 = r9.makeCurrent()     // Catch: java.lang.Throwable -> L93
                java.lang.Object r11 = r11.invoke()     // Catch: java.lang.Throwable -> L8e
                r9.restoreCurrent(r10)     // Catch: java.lang.Throwable -> L93
                r9.dispose()
                return r11
            L8e:
                r11 = move-exception
                r9.restoreCurrent(r10)     // Catch: java.lang.Throwable -> L93
                throw r11     // Catch: java.lang.Throwable -> L93
            L93:
                r10 = move-exception
                r9.dispose()
                throw r10
        }

        public final int openSnapshotCount() {
                r1 = this;
                androidx.compose.runtime.snapshots.SnapshotIdSet r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getOpenSnapshots$p()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
                int r0 = r0.size()
                return r0
        }

        public final androidx.compose.runtime.snapshots.ObserverHandle registerApplyObserver(kotlin.jvm.functions.Function2<? super java.util.Set<? extends java.lang.Object>, ? super androidx.compose.runtime.snapshots.Snapshot, kotlin.Unit> r3) {
                r2 = this;
                kotlin.jvm.functions.Function1 r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getEmptyLambda$p()
                androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot(r0)
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r0)
                java.util.List r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getApplyObservers$p()     // Catch: java.lang.Throwable -> L22
                java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L22
                java.util.List r1 = kotlin.collections.CollectionsKt.plus(r1, r3)     // Catch: java.lang.Throwable -> L22
                androidx.compose.runtime.snapshots.SnapshotKt.access$setApplyObservers$p(r1)     // Catch: java.lang.Throwable -> L22
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L22
                monitor-exit(r0)
                androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0 r0 = new androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0
                r0.<init>(r3)
                return r0
            L22:
                r3 = move-exception
                monitor-exit(r0)
                throw r3
        }

        public final androidx.compose.runtime.snapshots.ObserverHandle registerGlobalWriteObserver(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r3) {
                r2 = this;
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r0)
                java.util.List r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getGlobalWriteObservers$p()     // Catch: java.lang.Throwable -> L1e
                java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L1e
                java.util.List r1 = kotlin.collections.CollectionsKt.plus(r1, r3)     // Catch: java.lang.Throwable -> L1e
                androidx.compose.runtime.snapshots.SnapshotKt.access$setGlobalWriteObservers$p(r1)     // Catch: java.lang.Throwable -> L1e
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
                monitor-exit(r0)
                androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot()
                androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda1 r0 = new androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda1
                r0.<init>(r3)
                return r0
            L1e:
                r3 = move-exception
                monitor-exit(r0)
                throw r3
        }

        public final androidx.compose.runtime.snapshots.Snapshot removeCurrent() {
                r3 = this;
                androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                java.lang.Object r0 = r0.get()
                androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
                if (r0 == 0) goto L14
                androidx.compose.runtime.SnapshotThreadLocal r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                r2 = 0
                r1.set(r2)
            L14:
                return r0
        }

        public final void restoreCurrent(androidx.compose.runtime.snapshots.Snapshot r2) {
                r1 = this;
                if (r2 == 0) goto L9
                androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
                r0.set(r2)
            L9:
                return
        }

        public final void restoreNonObservable(androidx.compose.runtime.snapshots.Snapshot r2, androidx.compose.runtime.snapshots.Snapshot r3, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4) {
                r1 = this;
                if (r2 != r3) goto L2f
                boolean r3 = r2 instanceof androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot
                if (r3 == 0) goto Lc
                androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot r2 = (androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot) r2
                r2.setReadObserver(r4)
                goto L35
            Lc:
                boolean r3 = r2 instanceof androidx.compose.runtime.snapshots.TransparentObserverSnapshot
                if (r3 == 0) goto L16
                androidx.compose.runtime.snapshots.TransparentObserverSnapshot r2 = (androidx.compose.runtime.snapshots.TransparentObserverSnapshot) r2
                r2.setReadObserver(r4)
                goto L35
            L16:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r0 = "Non-transparent snapshot was reused: "
                r4.<init>(r0)
                java.lang.StringBuilder r2 = r4.append(r2)
                java.lang.String r2 = r2.toString()
                java.lang.String r2 = r2.toString()
                r3.<init>(r2)
                throw r3
            L2f:
                r3.restoreCurrent(r2)
                r3.dispose()
            L35:
                return
        }

        public final void sendApplyNotifications() {
                r4 = this;
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r0)
                java.util.concurrent.atomic.AtomicReference r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getCurrentGlobalSnapshot$p()     // Catch: java.lang.Throwable -> L25
                java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L25
                androidx.compose.runtime.snapshots.GlobalSnapshot r1 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r1     // Catch: java.lang.Throwable -> L25
                androidx.collection.MutableScatterSet r1 = r1.getModified$runtime_release()     // Catch: java.lang.Throwable -> L25
                r2 = 0
                if (r1 == 0) goto L1e
                boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L25
                r3 = 1
                if (r1 != r3) goto L1e
                r2 = r3
            L1e:
                monitor-exit(r0)
                if (r2 == 0) goto L24
                androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot()
            L24:
                return
            L25:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }

        public final androidx.compose.runtime.snapshots.MutableSnapshot takeMutableSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r3, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4) {
                r2 = this;
                androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
                boolean r1 = r0 instanceof androidx.compose.runtime.snapshots.MutableSnapshot
                if (r1 == 0) goto Lb
                androidx.compose.runtime.snapshots.MutableSnapshot r0 = (androidx.compose.runtime.snapshots.MutableSnapshot) r0
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 == 0) goto L15
                androidx.compose.runtime.snapshots.MutableSnapshot r3 = r0.takeNestedMutableSnapshot(r3, r4)
                if (r3 == 0) goto L15
                return r3
            L15:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "Cannot create a mutable snapshot of an read-only snapshot"
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
        }

        public final androidx.compose.runtime.snapshots.Snapshot takeSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r2) {
                r1 = this;
                androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
                androidx.compose.runtime.snapshots.Snapshot r2 = r0.takeNestedSnapshot(r2)
                return r2
        }

        public final <R> R withMutableSnapshot(kotlin.jvm.functions.Function0<? extends R> r5) {
                r4 = this;
                r0 = 0
                r1 = 3
                androidx.compose.runtime.snapshots.MutableSnapshot r0 = takeMutableSnapshot$default(r4, r0, r0, r1, r0)
                r1 = 1
                r2 = r0
                androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2     // Catch: java.lang.Throwable -> L37
                androidx.compose.runtime.snapshots.Snapshot r3 = r2.makeCurrent()     // Catch: java.lang.Throwable -> L37
                java.lang.Object r5 = r5.invoke()     // Catch: java.lang.Throwable -> L2c
                kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> L37
                r2.restoreCurrent(r3)     // Catch: java.lang.Throwable -> L37
                kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> L37
                androidx.compose.runtime.snapshots.SnapshotApplyResult r2 = r0.apply()     // Catch: java.lang.Throwable -> L37
                r2.check()     // Catch: java.lang.Throwable -> L37
                kotlin.jvm.internal.InlineMarker.finallyStart(r1)
                r0.dispose()
                kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
                return r5
            L2c:
                r5 = move-exception
                kotlin.jvm.internal.InlineMarker.finallyStart(r1)     // Catch: java.lang.Throwable -> L37
                r2.restoreCurrent(r3)     // Catch: java.lang.Throwable -> L37
                kotlin.jvm.internal.InlineMarker.finallyEnd(r1)     // Catch: java.lang.Throwable -> L37
                throw r5     // Catch: java.lang.Throwable -> L37
            L37:
                r5 = move-exception
                kotlin.jvm.internal.InlineMarker.finallyStart(r1)
                r0.dispose()
                kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
                throw r5
        }

        public final <T> T withoutReadObservation(kotlin.jvm.functions.Function0<? extends T> r5) {
                r4 = this;
                androidx.compose.runtime.snapshots.Snapshot r0 = r4.getCurrentThreadSnapshot()
                if (r0 == 0) goto Lb
                kotlin.jvm.functions.Function1 r1 = r0.getReadObserver()
                goto Lc
            Lb:
                r1 = 0
            Lc:
                androidx.compose.runtime.snapshots.Snapshot r2 = r4.makeCurrentNonObservable(r0)
                r3 = 1
                java.lang.Object r5 = r5.invoke()     // Catch: java.lang.Throwable -> L1f
                kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                r4.restoreNonObservable(r0, r2, r1)
                kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                return r5
            L1f:
                r5 = move-exception
                kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                r4.restoreNonObservable(r0, r2, r1)
                kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                throw r5
        }
    }

    static {
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = new androidx.compose.runtime.snapshots.Snapshot$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.snapshots.Snapshot.Companion = r0
            r0 = 8
            androidx.compose.runtime.snapshots.Snapshot.$stable = r0
            return
    }

    private Snapshot(int r1, androidx.compose.runtime.snapshots.SnapshotIdSet r2) {
            r0 = this;
            r0.<init>()
            r0.invalid = r2
            r0.id = r1
            if (r1 == 0) goto L12
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r0.getInvalid$runtime_release()
            int r1 = androidx.compose.runtime.snapshots.SnapshotKt.trackPinning(r1, r2)
            goto L13
        L12:
            r1 = -1
        L13:
            r0.pinningTrackingHandle = r1
            return
    }

    public /* synthetic */ Snapshot(int r1, androidx.compose.runtime.snapshots.SnapshotIdSet r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ int access$getPinningTrackingHandle$p(androidx.compose.runtime.snapshots.Snapshot r0) {
            int r0 = r0.pinningTrackingHandle
            return r0
    }

    private static /* synthetic */ void getPinningTrackingHandle$annotations() {
            return
    }

    public static /* synthetic */ void getReadObserver$annotations() {
            return
    }

    public static /* synthetic */ androidx.compose.runtime.snapshots.Snapshot takeNestedSnapshot$default(androidx.compose.runtime.snapshots.Snapshot r0, kotlin.jvm.functions.Function1 r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lc
            r2 = r2 & 1
            if (r2 == 0) goto L7
            r1 = 0
        L7:
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.takeNestedSnapshot(r1)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: takeNestedSnapshot"
            r0.<init>(r1)
            throw r0
    }

    public final void closeAndReleasePinning$runtime_release() {
            r2 = this;
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r0)
            r2.closeLocked$runtime_release()     // Catch: java.lang.Throwable -> Lf
            r2.releasePinnedSnapshotsForCloseLocked$runtime_release()     // Catch: java.lang.Throwable -> Lf
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public void closeLocked$runtime_release() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getOpenSnapshots$p()
            int r1 = r2.getId()
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r0.clear(r1)
            androidx.compose.runtime.snapshots.SnapshotKt.access$setOpenSnapshots$p(r0)
            return
    }

    public void dispose() {
            r2 = this;
            r0 = 1
            r2.disposed = r0
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r0)
            r2.releasePinnedSnapshotLocked$runtime_release()     // Catch: java.lang.Throwable -> Lf
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final <T> T enter(kotlin.jvm.functions.Function0<? extends T> r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r2.makeCurrent()
            r1 = 1
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L13
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.restoreCurrent(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return r3
        L13:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.restoreCurrent(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
    }

    public final boolean getDisposed$runtime_release() {
            r1 = this;
            boolean r0 = r1.disposed
            return r0
    }

    public int getId() {
            r1 = this;
            int r0 = r1.id
            return r0
    }

    public androidx.compose.runtime.snapshots.SnapshotIdSet getInvalid$runtime_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r1.invalid
            return r0
    }

    public abstract androidx.collection.MutableScatterSet<androidx.compose.runtime.snapshots.StateObject> getModified$runtime_release();

    public abstract kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getReadObserver();

    public abstract boolean getReadOnly();

    public abstract androidx.compose.runtime.snapshots.Snapshot getRoot();

    public int getWriteCount$runtime_release() {
            r1 = this;
            r0 = 0
            return r0
    }

    public abstract kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getWriteObserver$runtime_release();

    public abstract boolean hasPendingChanges();

    public final boolean isPinned$runtime_release() {
            r1 = this;
            int r0 = access$getPinningTrackingHandle$p(r1)
            if (r0 < 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public androidx.compose.runtime.snapshots.Snapshot makeCurrent() {
            r2 = this;
            androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
            java.lang.Object r0 = r0.get()
            androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0
            androidx.compose.runtime.SnapshotThreadLocal r1 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
            r1.set(r2)
            return r0
    }

    /* renamed from: nestedActivated$runtime_release */
    public abstract void mo3427nestedActivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1);

    /* renamed from: nestedDeactivated$runtime_release */
    public abstract void mo3428nestedDeactivated$runtime_release(androidx.compose.runtime.snapshots.Snapshot r1);

    public abstract void notifyObjectsInitialized$runtime_release();

    /* renamed from: recordModified$runtime_release */
    public abstract void mo3429recordModified$runtime_release(androidx.compose.runtime.snapshots.StateObject r1);

    public final void releasePinnedSnapshotLocked$runtime_release() {
            r1 = this;
            int r0 = r1.pinningTrackingHandle
            if (r0 < 0) goto La
            androidx.compose.runtime.snapshots.SnapshotKt.releasePinningLocked(r0)
            r0 = -1
            r1.pinningTrackingHandle = r0
        La:
            return
    }

    public void releasePinnedSnapshotsForCloseLocked$runtime_release() {
            r0 = this;
            r0.releasePinnedSnapshotLocked$runtime_release()
            return
    }

    public void restoreCurrent(androidx.compose.runtime.snapshots.Snapshot r2) {
            r1 = this;
            androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
            r0.set(r2)
            return
    }

    public final void setDisposed$runtime_release(boolean r1) {
            r0 = this;
            r0.disposed = r1
            return
    }

    public void setId$runtime_release(int r1) {
            r0 = this;
            r0.id = r1
            return
    }

    public void setInvalid$runtime_release(androidx.compose.runtime.snapshots.SnapshotIdSet r1) {
            r0 = this;
            r0.invalid = r1
            return
    }

    public void setWriteCount$runtime_release(int r2) {
            r1 = this;
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Updating write count is not supported for this snapshot"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    public abstract androidx.compose.runtime.snapshots.Snapshot takeNestedSnapshot(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r1);

    public final int takeoverPinnedSnapshot$runtime_release() {
            r2 = this;
            int r0 = r2.pinningTrackingHandle
            r1 = -1
            r2.pinningTrackingHandle = r1
            return r0
    }

    public final androidx.compose.runtime.snapshots.Snapshot unsafeEnter() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.makeCurrent()
            return r0
    }

    public final void unsafeLeave(androidx.compose.runtime.snapshots.Snapshot r3) {
            r2 = this;
            androidx.compose.runtime.SnapshotThreadLocal r0 = androidx.compose.runtime.snapshots.SnapshotKt.access$getThreadSnapshot$p()
            java.lang.Object r0 = r0.get()
            if (r0 != r2) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L27
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot leave snapshot; "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = " is not the current snapshot"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L27:
            r2.restoreCurrent(r3)
            return
    }

    public final void validateNotDisposed$runtime_release() {
            r1 = this;
            boolean r0 = r1.disposed
            if (r0 == 0) goto L9
            java.lang.String r0 = "Cannot use a disposed snapshot"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L9:
            return
    }
}
