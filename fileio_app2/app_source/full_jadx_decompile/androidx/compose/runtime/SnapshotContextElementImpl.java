package androidx.compose.runtime;
/* compiled from: ActualJvm.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\rH\u0016R\u0018\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/SnapshotContextElementImpl;", "Landroidx/compose/runtime/snapshots/SnapshotContextElement;", "Lkotlinx/coroutines/ThreadContextElement;", "Landroidx/compose/runtime/snapshots/Snapshot;", "snapshot", "(Landroidx/compose/runtime/snapshots/Snapshot;)V", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "restoreThreadContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "oldState", "updateThreadContext", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotContextElementImpl implements androidx.compose.runtime.snapshots.SnapshotContextElement, kotlinx.coroutines.ThreadContextElement<androidx.compose.runtime.snapshots.Snapshot> {
    public static final int $stable = 8;
    private final androidx.compose.runtime.snapshots.Snapshot snapshot;

    static {
            return
    }

    public SnapshotContextElementImpl(androidx.compose.runtime.snapshots.Snapshot r1) {
            r0 = this;
            r0.<init>()
            r0.snapshot = r1
            return
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r1, kotlin.jvm.functions.Function2<? super R, ? super kotlin.coroutines.CoroutineContext.Element, ? extends R> r2) {
            r0 = this;
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotContextElement.DefaultImpls.fold(r0, r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends kotlin.coroutines.CoroutineContext.Element> E get(kotlin.coroutines.CoroutineContext.Key<E> r1) {
            r0 = this;
            kotlin.coroutines.CoroutineContext$Element r1 = androidx.compose.runtime.snapshots.SnapshotContextElement.DefaultImpls.get(r0, r1)
            return r1
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public kotlin.coroutines.CoroutineContext.Key<?> getKey() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotContextElement$Key r0 = androidx.compose.runtime.snapshots.SnapshotContextElement.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            return r0
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext minusKey(kotlin.coroutines.CoroutineContext.Key<?> r1) {
            r0 = this;
            kotlin.coroutines.CoroutineContext r1 = androidx.compose.runtime.snapshots.SnapshotContextElement.DefaultImpls.minusKey(r0, r1)
            return r1
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext plus(kotlin.coroutines.CoroutineContext r1) {
            r0 = this;
            kotlin.coroutines.CoroutineContext r1 = androidx.compose.runtime.snapshots.SnapshotContextElement.DefaultImpls.plus(r0, r1)
            return r1
    }

    /* renamed from: restoreThreadContext  reason: avoid collision after fix types in other method */
    public void restoreThreadContext2(kotlin.coroutines.CoroutineContext r1, androidx.compose.runtime.snapshots.Snapshot r2) {
            r0 = this;
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.snapshot
            r1.unsafeLeave(r2)
            return
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public /* bridge */ /* synthetic */ void restoreThreadContext(kotlin.coroutines.CoroutineContext r1, androidx.compose.runtime.snapshots.Snapshot r2) {
            r0 = this;
            androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2
            r0.restoreThreadContext2(r1, r2)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlinx.coroutines.ThreadContextElement
    public androidx.compose.runtime.snapshots.Snapshot updateThreadContext(kotlin.coroutines.CoroutineContext r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.snapshot
            androidx.compose.runtime.snapshots.Snapshot r1 = r1.unsafeEnter()
            return r1
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public /* bridge */ /* synthetic */ androidx.compose.runtime.snapshots.Snapshot updateThreadContext(kotlin.coroutines.CoroutineContext r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.updateThreadContext(r1)
            return r1
    }
}
