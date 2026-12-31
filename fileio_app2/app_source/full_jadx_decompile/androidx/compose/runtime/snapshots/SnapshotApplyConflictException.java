package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotApplyConflictException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "snapshot", "Landroidx/compose/runtime/snapshots/Snapshot;", "(Landroidx/compose/runtime/snapshots/Snapshot;)V", "getSnapshot", "()Landroidx/compose/runtime/snapshots/Snapshot;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotApplyConflictException extends java.lang.Exception {
    public static final int $stable = 8;
    private final androidx.compose.runtime.snapshots.Snapshot snapshot;

    static {
            return
    }

    public SnapshotApplyConflictException(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            r0.<init>()
            r0.snapshot = r1
            return
    }

    public final androidx.compose.runtime.snapshots.Snapshot getSnapshot() {
            r1 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = r1.snapshot
            return r0
    }
}
