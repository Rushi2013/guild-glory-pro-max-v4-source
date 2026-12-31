package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/layout/DummyHandle;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "()V", "cancel", "", "markAsUrgent", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DummyHandle implements androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle {
    public static final androidx.compose.foundation.lazy.layout.DummyHandle INSTANCE = null;

    static {
            androidx.compose.foundation.lazy.layout.DummyHandle r0 = new androidx.compose.foundation.lazy.layout.DummyHandle
            r0.<init>()
            androidx.compose.foundation.lazy.layout.DummyHandle.INSTANCE = r0
            return
    }

    private DummyHandle() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
    public void cancel() {
            r0 = this;
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
    public void markAsUrgent() {
            r0 = this;
            return
    }
}
