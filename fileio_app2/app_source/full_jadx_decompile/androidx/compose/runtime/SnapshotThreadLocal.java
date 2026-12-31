package androidx.compose.runtime;
/* compiled from: ActualJvm.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\r\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0010R\u0012\u0010\u0004\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/SnapshotThreadLocal;", "T", "", "()V", "mainThreadValue", "Ljava/lang/Object;", "map", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/ThreadMap;", "Landroidx/compose/runtime/AtomicReference;", "writeMutex", "get", "()Ljava/lang/Object;", "set", "", "value", "(Ljava/lang/Object;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotThreadLocal<T> {
    public static final int $stable = 8;
    private T mainThreadValue;
    private final java.util.concurrent.atomic.AtomicReference<androidx.compose.runtime.internal.ThreadMap> map;
    private final java.lang.Object writeMutex;

    static {
            return
    }

    public SnapshotThreadLocal() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            androidx.compose.runtime.internal.ThreadMap r1 = androidx.compose.runtime.internal.ThreadMap_jvmKt.getEmptyThreadMap()
            r0.<init>(r1)
            r2.map = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.writeMutex = r0
            return
    }

    public final T get() {
            r4 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            long r2 = androidx.compose.runtime.ActualAndroid_androidKt.getMainThreadId()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L13
            T r0 = r4.mainThreadValue
            goto L1f
        L13:
            java.util.concurrent.atomic.AtomicReference<androidx.compose.runtime.internal.ThreadMap> r2 = r4.map
            java.lang.Object r2 = r2.get()
            androidx.compose.runtime.internal.ThreadMap r2 = (androidx.compose.runtime.internal.ThreadMap) r2
            java.lang.Object r0 = r2.get(r0)
        L1f:
            return r0
    }

    public final void set(T r6) {
            r5 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            long r2 = androidx.compose.runtime.ActualAndroid_androidKt.getMainThreadId()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L13
            r5.mainThreadValue = r6
            goto L32
        L13:
            java.lang.Object r2 = r5.writeMutex
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.runtime.internal.ThreadMap> r3 = r5.map     // Catch: java.lang.Throwable -> L33
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L33
            androidx.compose.runtime.internal.ThreadMap r3 = (androidx.compose.runtime.internal.ThreadMap) r3     // Catch: java.lang.Throwable -> L33
            boolean r4 = r3.trySet(r0, r6)     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L26
            monitor-exit(r2)
            return
        L26:
            java.util.concurrent.atomic.AtomicReference<androidx.compose.runtime.internal.ThreadMap> r4 = r5.map     // Catch: java.lang.Throwable -> L33
            androidx.compose.runtime.internal.ThreadMap r6 = r3.newWith(r0, r6)     // Catch: java.lang.Throwable -> L33
            r4.set(r6)     // Catch: java.lang.Throwable -> L33
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L33
            monitor-exit(r2)
        L32:
            return
        L33:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
    }
}
