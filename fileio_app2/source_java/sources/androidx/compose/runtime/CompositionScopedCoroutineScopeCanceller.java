package androidx.compose.runtime;
/* compiled from: Effects.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;", "Landroidx/compose/runtime/RememberObserver;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "onAbandoned", "", "onForgotten", "onRemembered", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionScopedCoroutineScopeCanceller implements androidx.compose.runtime.RememberObserver {
    public static final int $stable = 8;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;

    static {
            return
    }

    public CompositionScopedCoroutineScopeCanceller(kotlinx.coroutines.CoroutineScope r1) {
            r0 = this;
            r0.<init>()
            r0.coroutineScope = r1
            return
    }

    public final kotlinx.coroutines.CoroutineScope getCoroutineScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.coroutineScope
            return r0
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r2 = this;
            kotlinx.coroutines.CoroutineScope r0 = r2.coroutineScope
            androidx.compose.runtime.LeftCompositionCancellationException r1 = new androidx.compose.runtime.LeftCompositionCancellationException
            r1.<init>()
            java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
            kotlinx.coroutines.CoroutineScopeKt.cancel(r0, r1)
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r2 = this;
            kotlinx.coroutines.CoroutineScope r0 = r2.coroutineScope
            androidx.compose.runtime.LeftCompositionCancellationException r1 = new androidx.compose.runtime.LeftCompositionCancellationException
            r1.<init>()
            java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
            kotlinx.coroutines.CoroutineScopeKt.cancel(r0, r1)
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r0 = this;
            return
    }
}
