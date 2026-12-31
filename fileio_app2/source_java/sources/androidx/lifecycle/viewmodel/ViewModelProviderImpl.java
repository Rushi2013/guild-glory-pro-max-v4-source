package androidx.lifecycle.viewmodel;
/* compiled from: ViewModelProviderImpl.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001d\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ1\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/viewmodel/ViewModelProviderImpl;", "", "owner", "Landroidx/lifecycle/ViewModelStoreOwner;", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "extras", "Landroidx/lifecycle/viewmodel/CreationExtras;", "(Landroidx/lifecycle/ViewModelStoreOwner;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;)V", "store", "Landroidx/lifecycle/ViewModelStore;", "(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;)V", "getViewModel", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Lkotlin/reflect/KClass;", "key", "", "getViewModel$lifecycle_viewmodel_release", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Landroidx/lifecycle/ViewModel;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ViewModelProviderImpl {
    private final androidx.lifecycle.viewmodel.CreationExtras extras;
    private final androidx.lifecycle.ViewModelProvider.Factory factory;
    private final androidx.lifecycle.ViewModelStore store;

    public ViewModelProviderImpl(androidx.lifecycle.ViewModelStore r2, androidx.lifecycle.ViewModelProvider.Factory r3, androidx.lifecycle.viewmodel.CreationExtras r4) {
            r1 = this;
            java.lang.String r0 = "store"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r1.<init>()
            r1.store = r2
            r1.factory = r3
            r1.extras = r4
            return
    }

    public ViewModelProviderImpl(androidx.lifecycle.ViewModelStoreOwner r2, androidx.lifecycle.ViewModelProvider.Factory r3, androidx.lifecycle.viewmodel.CreationExtras r4) {
            r1 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.ViewModelStore r2 = r2.getViewModelStore()
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ androidx.lifecycle.ViewModel getViewModel$lifecycle_viewmodel_release$default(androidx.lifecycle.viewmodel.ViewModelProviderImpl r0, kotlin.reflect.KClass r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto La
            androidx.lifecycle.viewmodel.internal.ViewModelProviders r2 = androidx.lifecycle.viewmodel.internal.ViewModelProviders.INSTANCE
            java.lang.String r2 = r2.getDefaultKey$lifecycle_viewmodel_release(r1)
        La:
            androidx.lifecycle.ViewModel r0 = r0.getViewModel$lifecycle_viewmodel_release(r1, r2)
            return r0
    }

    public final <T extends androidx.lifecycle.ViewModel> T getViewModel$lifecycle_viewmodel_release(kotlin.reflect.KClass<T> r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.ViewModelStore r0 = r2.store
            androidx.lifecycle.ViewModel r0 = r0.get(r4)
            boolean r1 = r3.isInstance(r0)
            if (r1 == 0) goto L2a
            androidx.lifecycle.ViewModelProvider$Factory r3 = r2.factory
            boolean r4 = r3 instanceof androidx.lifecycle.ViewModelProvider.OnRequeryFactory
            if (r4 == 0) goto L24
            androidx.lifecycle.ViewModelProvider$OnRequeryFactory r3 = (androidx.lifecycle.ViewModelProvider.OnRequeryFactory) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3.onRequery(r0)
        L24:
            java.lang.String r3 = "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            return r0
        L2a:
            androidx.lifecycle.viewmodel.MutableCreationExtras r0 = new androidx.lifecycle.viewmodel.MutableCreationExtras
            androidx.lifecycle.viewmodel.CreationExtras r1 = r2.extras
            r0.<init>(r1)
            androidx.lifecycle.viewmodel.internal.ViewModelProviders$ViewModelKey r1 = androidx.lifecycle.viewmodel.internal.ViewModelProviders.ViewModelKey.INSTANCE
            androidx.lifecycle.viewmodel.CreationExtras$Key r1 = (androidx.lifecycle.viewmodel.CreationExtras.Key) r1
            r0.set(r1, r4)
            androidx.lifecycle.ViewModelProvider$Factory r1 = r2.factory
            androidx.lifecycle.viewmodel.CreationExtras r0 = (androidx.lifecycle.viewmodel.CreationExtras) r0
            androidx.lifecycle.ViewModel r3 = androidx.lifecycle.viewmodel.ViewModelProviderImpl_androidKt.createViewModel(r1, r3, r0)
            androidx.lifecycle.ViewModelStore r0 = r2.store
            r0.put(r4, r3)
            return r3
    }
}
