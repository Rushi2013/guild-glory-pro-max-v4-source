package androidx.compose.ui.platform;
/* compiled from: GlobalSnapshotManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/GlobalSnapshotManager;", "", "()V", "sent", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "ensureStarted", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GlobalSnapshotManager {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.GlobalSnapshotManager INSTANCE = null;
    private static final java.util.concurrent.atomic.AtomicBoolean sent = null;
    private static final java.util.concurrent.atomic.AtomicBoolean started = null;

    static {
            androidx.compose.ui.platform.GlobalSnapshotManager r0 = new androidx.compose.ui.platform.GlobalSnapshotManager
            r0.<init>()
            androidx.compose.ui.platform.GlobalSnapshotManager.INSTANCE = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.GlobalSnapshotManager.started = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            androidx.compose.ui.platform.GlobalSnapshotManager.sent = r0
            r0 = 8
            androidx.compose.ui.platform.GlobalSnapshotManager.$stable = r0
            return
    }

    private GlobalSnapshotManager() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getSent$p() {
            java.util.concurrent.atomic.AtomicBoolean r0 = androidx.compose.ui.platform.GlobalSnapshotManager.sent
            return r0
    }

    public final void ensureStarted() {
            r9 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = androidx.compose.ui.platform.GlobalSnapshotManager.started
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L35
            r0 = 6
            r1 = 0
            kotlinx.coroutines.channels.Channel r0 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r2, r1, r1, r0, r1)
            androidx.compose.ui.platform.AndroidUiDispatcher$Companion r2 = androidx.compose.ui.platform.AndroidUiDispatcher.Companion
            kotlin.coroutines.CoroutineContext r2 = r2.getMain()
            kotlinx.coroutines.CoroutineScope r3 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r2)
            androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1 r2 = new androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1
            r2.<init>(r0, r1)
            r6 = r2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2 r2 = new androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.registerGlobalWriteObserver(r2)
        L35:
            return
    }
}
