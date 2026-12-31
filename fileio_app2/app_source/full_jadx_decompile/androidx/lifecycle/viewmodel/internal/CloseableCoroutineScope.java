package androidx.lifecycle.viewmodel.internal;
/* compiled from: CloseableCoroutineScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;", "Ljava/lang/AutoCloseable;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "close", "", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class CloseableCoroutineScope implements java.lang.AutoCloseable, kotlinx.coroutines.CoroutineScope {
    private final kotlin.coroutines.CoroutineContext coroutineContext;

    public CloseableCoroutineScope(kotlin.coroutines.CoroutineContext r2) {
            r1 = this;
            java.lang.String r0 = "coroutineContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r1.coroutineContext = r2
            return
    }

    public CloseableCoroutineScope(kotlinx.coroutines.CoroutineScope r2) {
            r1 = this;
            java.lang.String r0 = "coroutineScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.coroutines.CoroutineContext r2 = r2.getCoroutineContext()
            r1.<init>(r2)
            return
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r3 = this;
            kotlin.coroutines.CoroutineContext r0 = r3.getCoroutineContext()
            r1 = 0
            r2 = 1
            kotlinx.coroutines.JobKt.cancel$default(r0, r1, r2, r1)
            return
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.coroutineContext
            return r0
    }
}
