package androidx.lifecycle.viewmodel;
/* compiled from: InitializerViewModelFactory.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J7\u0010\u0007\u001a\u00020\b\"\b\b\u0000\u0010\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H\t0\r¢\u0006\u0002\b\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011R\"\u0010\u0003\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/viewmodel/InitializerViewModelFactoryBuilder;", "", "()V", "initializers", "", "Lkotlin/reflect/KClass;", "Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "addInitializer", "", "T", "Landroidx/lifecycle/ViewModel;", "clazz", "initializer", "Lkotlin/Function1;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "Lkotlin/ExtensionFunctionType;", "build", "Landroidx/lifecycle/ViewModelProvider$Factory;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.lifecycle.viewmodel.ViewModelFactoryDsl
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class InitializerViewModelFactoryBuilder {
    private final java.util.Map<kotlin.reflect.KClass<?>, androidx.lifecycle.viewmodel.ViewModelInitializer<?>> initializers;

    public InitializerViewModelFactoryBuilder() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.initializers = r0
            return
    }

    public final <T extends androidx.lifecycle.ViewModel> void addInitializer(kotlin.reflect.KClass<T> r3, kotlin.jvm.functions.Function1<? super androidx.lifecycle.viewmodel.CreationExtras, ? extends T> r4) {
            r2 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map<kotlin.reflect.KClass<?>, androidx.lifecycle.viewmodel.ViewModelInitializer<?>> r0 = r2.initializers
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L1d
            java.util.Map<kotlin.reflect.KClass<?>, androidx.lifecycle.viewmodel.ViewModelInitializer<?>> r0 = r2.initializers
            androidx.lifecycle.viewmodel.ViewModelInitializer r1 = new androidx.lifecycle.viewmodel.ViewModelInitializer
            r1.<init>(r3, r4)
            r0.put(r3, r1)
            return
        L1d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "A `initializer` with the same `clazz` has already been added: "
            r4.<init>(r0)
            java.lang.String r3 = androidx.lifecycle.viewmodel.internal.ViewModelProviders_jvmKt.getCanonicalName(r3)
            java.lang.StringBuilder r3 = r4.append(r3)
            r4 = 46
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final androidx.lifecycle.ViewModelProvider.Factory build() {
            r2 = this;
            androidx.lifecycle.viewmodel.internal.ViewModelProviders r0 = androidx.lifecycle.viewmodel.internal.ViewModelProviders.INSTANCE
            java.util.Map<kotlin.reflect.KClass<?>, androidx.lifecycle.viewmodel.ViewModelInitializer<?>> r1 = r2.initializers
            java.util.Collection r1 = r1.values()
            androidx.lifecycle.ViewModelProvider$Factory r0 = r0.createInitializerFactory$lifecycle_viewmodel_release(r1)
            return r0
    }
}
