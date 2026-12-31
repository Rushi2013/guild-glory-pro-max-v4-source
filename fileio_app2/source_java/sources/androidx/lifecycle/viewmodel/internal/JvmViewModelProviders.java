package androidx.lifecycle.viewmodel.internal;
/* compiled from: JvmViewModelProviders.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/JvmViewModelProviders;", "", "()V", "createViewModel", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class JvmViewModelProviders {
    public static final androidx.lifecycle.viewmodel.internal.JvmViewModelProviders INSTANCE = null;

    static {
            androidx.lifecycle.viewmodel.internal.JvmViewModelProviders r0 = new androidx.lifecycle.viewmodel.internal.JvmViewModelProviders
            r0.<init>()
            androidx.lifecycle.viewmodel.internal.JvmViewModelProviders.INSTANCE = r0
            return
    }

    private JvmViewModelProviders() {
            r0 = this;
            r0.<init>()
            return
    }

    public final <T extends androidx.lifecycle.ViewModel> T createViewModel(java.lang.Class<T> r5) {
            r4 = this;
            java.lang.String r0 = "Cannot create an instance of "
            java.lang.String r1 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.IllegalAccessException -> L1c java.lang.InstantiationException -> L32 java.lang.NoSuchMethodException -> L48
            java.lang.reflect.Constructor r2 = r5.getDeclaredConstructor(r2)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.InstantiationException -> L32 java.lang.NoSuchMethodException -> L48
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.IllegalAccessException -> L1c java.lang.InstantiationException -> L32 java.lang.NoSuchMethodException -> L48
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.InstantiationException -> L32 java.lang.NoSuchMethodException -> L48
            java.lang.String r2 = "{\n            modelClass…).newInstance()\n        }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.InstantiationException -> L32 java.lang.NoSuchMethodException -> L48
            androidx.lifecycle.ViewModel r1 = (androidx.lifecycle.ViewModel) r1     // Catch: java.lang.IllegalAccessException -> L1c java.lang.InstantiationException -> L32 java.lang.NoSuchMethodException -> L48
            return r1
        L1c:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            java.lang.StringBuilder r5 = r3.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r2.<init>(r5, r1)
            throw r2
        L32:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            java.lang.StringBuilder r5 = r3.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r2.<init>(r5, r1)
            throw r2
        L48:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            java.lang.StringBuilder r5 = r3.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r2.<init>(r5, r1)
            throw r2
    }
}
