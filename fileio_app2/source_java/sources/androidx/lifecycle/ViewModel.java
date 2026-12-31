package androidx.lifecycle;
/* compiled from: ViewModel.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\nB\u001b\b\u0017\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0007\"\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0017J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\bJ\r\u0010\u0014\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\b\b\u0000\u0010\u0017*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u0010H\u0014R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/ViewModel;", "", "()V", "viewModelScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "closeables", "", "Ljava/lang/AutoCloseable;", "([Ljava/lang/AutoCloseable;)V", "(Lkotlinx/coroutines/CoroutineScope;[Ljava/lang/AutoCloseable;)V", "Ljava/io/Closeable;", "([Ljava/io/Closeable;)V", "impl", "Landroidx/lifecycle/viewmodel/internal/ViewModelImpl;", "addCloseable", "", "closeable", "key", "", "clear", "clear$lifecycle_viewmodel_release", "getCloseable", "T", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "onCleared", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public abstract class ViewModel {
    private final androidx.lifecycle.viewmodel.internal.ViewModelImpl impl;

    public ViewModel() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = new androidx.lifecycle.viewmodel.internal.ViewModelImpl
            r0.<init>()
            r1.impl = r0
            return
    }

    public ViewModel(kotlinx.coroutines.CoroutineScope r2) {
            r1 = this;
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = new androidx.lifecycle.viewmodel.internal.ViewModelImpl
            r0.<init>(r2)
            r1.impl = r0
            return
    }

    public ViewModel(kotlinx.coroutines.CoroutineScope r3, java.lang.AutoCloseable... r4) {
            r2 = this;
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.<init>()
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = new androidx.lifecycle.viewmodel.internal.ViewModelImpl
            int r1 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.AutoCloseable[] r4 = (java.lang.AutoCloseable[]) r4
            r0.<init>(r3, r4)
            r2.impl = r0
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ ViewModel(java.io.Closeable... r3) {
            r2 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.<init>()
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = new androidx.lifecycle.viewmodel.internal.ViewModelImpl
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.AutoCloseable[] r3 = (java.lang.AutoCloseable[]) r3
            r0.<init>(r3)
            r2.impl = r0
            return
    }

    public ViewModel(java.lang.AutoCloseable... r3) {
            r2 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.<init>()
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = new androidx.lifecycle.viewmodel.internal.ViewModelImpl
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.AutoCloseable[] r3 = (java.lang.AutoCloseable[]) r3
            r0.<init>(r3)
            r2.impl = r0
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ void addCloseable(java.io.Closeable r2) {
            r1 = this;
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = r1.impl
            if (r0 == 0) goto Le
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2
            r0.addCloseable(r2)
        Le:
            return
    }

    public void addCloseable(java.lang.AutoCloseable r2) {
            r1 = this;
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = r1.impl
            if (r0 == 0) goto Lc
            r0.addCloseable(r2)
        Lc:
            return
    }

    public final void addCloseable(java.lang.String r2, java.lang.AutoCloseable r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = r1.impl
            if (r0 == 0) goto L11
            r0.addCloseable(r2, r3)
        L11:
            return
    }

    public final void clear$lifecycle_viewmodel_release() {
            r1 = this;
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = r1.impl
            if (r0 == 0) goto L7
            r0.clear()
        L7:
            r1.onCleared()
            return
    }

    public final <T extends java.lang.AutoCloseable> T getCloseable(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.lifecycle.viewmodel.internal.ViewModelImpl r0 = r1.impl
            if (r0 == 0) goto Le
            java.lang.AutoCloseable r2 = r0.getCloseable(r2)
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    protected void onCleared() {
            r0 = this;
            return
    }
}
