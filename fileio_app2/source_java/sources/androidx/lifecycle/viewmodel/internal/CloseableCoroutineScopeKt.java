package androidx.lifecycle.viewmodel.internal;
/* compiled from: CloseableCoroutineScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"VIEW_MODEL_SCOPE_KEY", "", "createViewModelScope", "Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;", "asCloseable", "Lkotlinx/coroutines/CoroutineScope;", "lifecycle-viewmodel_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class CloseableCoroutineScopeKt {
    public static final java.lang.String VIEW_MODEL_SCOPE_KEY = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY";

    public static final androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope asCloseable(kotlinx.coroutines.CoroutineScope r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r0 = new androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope
            r0.<init>(r1)
            return r0
    }

    public static final androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope createViewModelScope() {
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.IllegalStateException -> Lb kotlin.NotImplementedError -> L10
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()     // Catch: java.lang.IllegalStateException -> Lb kotlin.NotImplementedError -> L10
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0     // Catch: java.lang.IllegalStateException -> Lb kotlin.NotImplementedError -> L10
            goto L14
        Lb:
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            goto L14
        L10:
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
        L14:
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r1 = new androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope
            r2 = 1
            r3 = 0
            kotlinx.coroutines.CompletableJob r2 = kotlinx.coroutines.SupervisorKt.SupervisorJob$default(r3, r2, r3)
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            kotlin.coroutines.CoroutineContext r0 = r0.plus(r2)
            r1.<init>(r0)
            return r1
    }
}
