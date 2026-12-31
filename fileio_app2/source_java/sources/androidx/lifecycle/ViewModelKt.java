package androidx.lifecycle;
/* compiled from: ViewModel.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"VIEW_MODEL_SCOPE_LOCK", "Landroidx/lifecycle/viewmodel/internal/SynchronizedObject;", "viewModelScope", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/ViewModel;", "getViewModelScope", "(Landroidx/lifecycle/ViewModel;)Lkotlinx/coroutines/CoroutineScope;", "lifecycle-viewmodel_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ViewModelKt {
    private static final androidx.lifecycle.viewmodel.internal.SynchronizedObject VIEW_MODEL_SCOPE_LOCK = null;

    static {
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = new androidx.lifecycle.viewmodel.internal.SynchronizedObject
            r0.<init>()
            androidx.lifecycle.ViewModelKt.VIEW_MODEL_SCOPE_LOCK = r0
            return
    }

    public static final kotlinx.coroutines.CoroutineScope getViewModelScope(androidx.lifecycle.ViewModel r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = androidx.lifecycle.ViewModelKt.VIEW_MODEL_SCOPE_LOCK
            monitor-enter(r0)
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            java.lang.AutoCloseable r1 = r4.getCloseable(r1)     // Catch: java.lang.Throwable -> L22
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r1 = (androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope) r1     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L1e
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r1 = androidx.lifecycle.viewmodel.internal.CloseableCoroutineScopeKt.createViewModelScope()     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r3 = r1
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L22
            r4.addCloseable(r2, r3)     // Catch: java.lang.Throwable -> L22
        L1e:
            monitor-exit(r0)
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            return r1
        L22:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }
}
