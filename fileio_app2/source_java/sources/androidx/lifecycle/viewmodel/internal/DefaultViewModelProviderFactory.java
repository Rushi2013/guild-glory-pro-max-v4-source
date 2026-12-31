package androidx.lifecycle.viewmodel.internal;
/* compiled from: DefaultViewModelProviderFactory.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/DefaultViewModelProviderFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "()V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Lkotlin/reflect/KClass;", "extras", "Landroidx/lifecycle/viewmodel/CreationExtras;", "(Lkotlin/reflect/KClass;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/ViewModel;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DefaultViewModelProviderFactory implements androidx.lifecycle.ViewModelProvider.Factory {
    public static final androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory INSTANCE = null;

    static {
            androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory r0 = new androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory
            r0.<init>()
            androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory.INSTANCE = r0
            return
    }

    private DefaultViewModelProviderFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends androidx.lifecycle.ViewModel> T create(kotlin.reflect.KClass<T> r2, androidx.lifecycle.viewmodel.CreationExtras r3) {
            r1 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.viewmodel.internal.JvmViewModelProviders r3 = androidx.lifecycle.viewmodel.internal.JvmViewModelProviders.INSTANCE
            java.lang.Class r2 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r2)
            androidx.lifecycle.ViewModel r2 = r3.createViewModel(r2)
            return r2
    }
}
