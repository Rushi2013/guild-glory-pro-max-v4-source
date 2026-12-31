package androidx.lifecycle.viewmodel.internal;
/* compiled from: ViewModelProviders.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\t0\b\"\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0005\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\fH\u0000¢\u0006\u0002\b\nJK\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u001a\u0010\u0007\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\t0\b\"\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u001bJ%\u0010\u001c\u001a\u00020\u0004\"\b\b\u0000\u0010\u001d*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u0011H\u0000¢\u0006\u0002\b\u001eJ\u0019\u0010\u001f\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u000fH\u0000¢\u0006\u0004\b \u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/ViewModelProviders;", "", "()V", "VIEW_MODEL_PROVIDER_DEFAULT_KEY", "", "createInitializerFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "initializers", "", "Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "createInitializerFactory$lifecycle_viewmodel_release", "([Landroidx/lifecycle/viewmodel/ViewModelInitializer;)Landroidx/lifecycle/ViewModelProvider$Factory;", "", "createViewModelFromInitializers", "VM", "Landroidx/lifecycle/ViewModel;", "modelClass", "Lkotlin/reflect/KClass;", "extras", "Landroidx/lifecycle/viewmodel/CreationExtras;", "createViewModelFromInitializers$lifecycle_viewmodel_release", "(Lkotlin/reflect/KClass;Landroidx/lifecycle/viewmodel/CreationExtras;[Landroidx/lifecycle/viewmodel/ViewModelInitializer;)Landroidx/lifecycle/ViewModel;", "getDefaultCreationExtras", "owner", "Landroidx/lifecycle/ViewModelStoreOwner;", "getDefaultCreationExtras$lifecycle_viewmodel_release", "getDefaultFactory", "getDefaultFactory$lifecycle_viewmodel_release", "getDefaultKey", "T", "getDefaultKey$lifecycle_viewmodel_release", "unsupportedCreateViewModel", "unsupportedCreateViewModel$lifecycle_viewmodel_release", "()Landroidx/lifecycle/ViewModel;", "ViewModelKey", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ViewModelProviders {
    public static final androidx.lifecycle.viewmodel.internal.ViewModelProviders INSTANCE = null;
    private static final java.lang.String VIEW_MODEL_PROVIDER_DEFAULT_KEY = "androidx.lifecycle.ViewModelProvider.DefaultKey";

    /* compiled from: ViewModelProviders.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/ViewModelProviders$ViewModelKey;", "Landroidx/lifecycle/viewmodel/CreationExtras$Key;", "", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public static final class ViewModelKey implements androidx.lifecycle.viewmodel.CreationExtras.Key<java.lang.String> {
        public static final androidx.lifecycle.viewmodel.internal.ViewModelProviders.ViewModelKey INSTANCE = null;

        static {
                androidx.lifecycle.viewmodel.internal.ViewModelProviders$ViewModelKey r0 = new androidx.lifecycle.viewmodel.internal.ViewModelProviders$ViewModelKey
                r0.<init>()
                androidx.lifecycle.viewmodel.internal.ViewModelProviders.ViewModelKey.INSTANCE = r0
                return
        }

        private ViewModelKey() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.lifecycle.viewmodel.internal.ViewModelProviders r0 = new androidx.lifecycle.viewmodel.internal.ViewModelProviders
            r0.<init>()
            androidx.lifecycle.viewmodel.internal.ViewModelProviders.INSTANCE = r0
            return
    }

    private ViewModelProviders() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.lifecycle.ViewModelProvider.Factory createInitializerFactory$lifecycle_viewmodel_release(java.util.Collection<? extends androidx.lifecycle.viewmodel.ViewModelInitializer<?>> r3) {
            r2 = this;
            java.lang.String r0 = "initializers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.viewmodel.InitializerViewModelFactory r0 = new androidx.lifecycle.viewmodel.InitializerViewModelFactory
            r1 = 0
            androidx.lifecycle.viewmodel.ViewModelInitializer[] r1 = new androidx.lifecycle.viewmodel.ViewModelInitializer[r1]
            java.lang.Object[] r3 = r3.toArray(r1)
            androidx.lifecycle.viewmodel.ViewModelInitializer[] r3 = (androidx.lifecycle.viewmodel.ViewModelInitializer[]) r3
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            androidx.lifecycle.viewmodel.ViewModelInitializer[] r3 = (androidx.lifecycle.viewmodel.ViewModelInitializer[]) r3
            r0.<init>(r3)
            androidx.lifecycle.ViewModelProvider$Factory r0 = (androidx.lifecycle.ViewModelProvider.Factory) r0
            return r0
    }

    public final androidx.lifecycle.ViewModelProvider.Factory createInitializerFactory$lifecycle_viewmodel_release(androidx.lifecycle.viewmodel.ViewModelInitializer<?>... r3) {
            r2 = this;
            java.lang.String r0 = "initializers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.viewmodel.InitializerViewModelFactory r0 = new androidx.lifecycle.viewmodel.InitializerViewModelFactory
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            androidx.lifecycle.viewmodel.ViewModelInitializer[] r3 = (androidx.lifecycle.viewmodel.ViewModelInitializer[]) r3
            r0.<init>(r3)
            androidx.lifecycle.ViewModelProvider$Factory r0 = (androidx.lifecycle.ViewModelProvider.Factory) r0
            return r0
    }

    public final <VM extends androidx.lifecycle.ViewModel> VM createViewModelFromInitializers$lifecycle_viewmodel_release(kotlin.reflect.KClass<VM> r6, androidx.lifecycle.viewmodel.CreationExtras r7, androidx.lifecycle.viewmodel.ViewModelInitializer<?>... r8) {
            r5 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "initializers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.length
            r1 = 0
        L11:
            r2 = 0
            if (r1 >= r0) goto L24
            r3 = r8[r1]
            kotlin.reflect.KClass r4 = r3.getClazz$lifecycle_viewmodel_release()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 == 0) goto L21
            goto L25
        L21:
            int r1 = r1 + 1
            goto L11
        L24:
            r3 = r2
        L25:
            if (r3 == 0) goto L34
            kotlin.jvm.functions.Function1 r8 = r3.getInitializer$lifecycle_viewmodel_release()
            if (r8 == 0) goto L34
            java.lang.Object r7 = r8.invoke(r7)
            r2 = r7
            androidx.lifecycle.ViewModel r2 = (androidx.lifecycle.ViewModel) r2
        L34:
            if (r2 == 0) goto L37
            return r2
        L37:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "No initializer set for given class "
            r7.<init>(r8)
            java.lang.String r6 = androidx.lifecycle.viewmodel.internal.ViewModelProviders_jvmKt.getCanonicalName(r6)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public final androidx.lifecycle.viewmodel.CreationExtras getDefaultCreationExtras$lifecycle_viewmodel_release(androidx.lifecycle.ViewModelStoreOwner r2) {
            r1 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2 instanceof androidx.lifecycle.HasDefaultViewModelProviderFactory
            if (r0 == 0) goto L10
            androidx.lifecycle.HasDefaultViewModelProviderFactory r2 = (androidx.lifecycle.HasDefaultViewModelProviderFactory) r2
            androidx.lifecycle.viewmodel.CreationExtras r2 = r2.getDefaultViewModelCreationExtras()
            goto L14
        L10:
            androidx.lifecycle.viewmodel.CreationExtras$Empty r2 = androidx.lifecycle.viewmodel.CreationExtras.Empty.INSTANCE
            androidx.lifecycle.viewmodel.CreationExtras r2 = (androidx.lifecycle.viewmodel.CreationExtras) r2
        L14:
            return r2
    }

    public final androidx.lifecycle.ViewModelProvider.Factory getDefaultFactory$lifecycle_viewmodel_release(androidx.lifecycle.ViewModelStoreOwner r2) {
            r1 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2 instanceof androidx.lifecycle.HasDefaultViewModelProviderFactory
            if (r0 == 0) goto L10
            androidx.lifecycle.HasDefaultViewModelProviderFactory r2 = (androidx.lifecycle.HasDefaultViewModelProviderFactory) r2
            androidx.lifecycle.ViewModelProvider$Factory r2 = r2.getDefaultViewModelProviderFactory()
            goto L14
        L10:
            androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory r2 = androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory.INSTANCE
            androidx.lifecycle.ViewModelProvider$Factory r2 = (androidx.lifecycle.ViewModelProvider.Factory) r2
        L14:
            return r2
    }

    public final <T extends androidx.lifecycle.ViewModel> java.lang.String getDefaultKey$lifecycle_viewmodel_release(kotlin.reflect.KClass<T> r3) {
            r2 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r3 = androidx.lifecycle.viewmodel.internal.ViewModelProviders_jvmKt.getCanonicalName(r3)
            if (r3 == 0) goto L1b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            return r3
        L1b:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    public final <VM extends androidx.lifecycle.ViewModel> VM unsupportedCreateViewModel$lifecycle_viewmodel_release() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error."
            r0.<init>(r1)
            throw r0
    }
}
