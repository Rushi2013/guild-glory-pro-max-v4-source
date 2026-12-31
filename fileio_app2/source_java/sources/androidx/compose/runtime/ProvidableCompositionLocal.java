package androidx.compose.runtime;
/* compiled from: CompositionLocal.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H ¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0002\u0010\nJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0002\b\u0010H\u0086\u0004J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0002\u0010\nJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013H\u0010¢\u0006\u0002\b\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "T", "Landroidx/compose/runtime/CompositionLocal;", "defaultFactory", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "defaultProvidedValue", "Landroidx/compose/runtime/ProvidedValue;", "value", "defaultProvidedValue$runtime_release", "(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;", "provides", "providesComputed", "compute", "Lkotlin/Function1;", "Landroidx/compose/runtime/CompositionLocalAccessorScope;", "Lkotlin/ExtensionFunctionType;", "providesDefault", "updatedStateOf", "Landroidx/compose/runtime/ValueHolder;", "previous", "updatedStateOf$runtime_release", "valueHolderOf", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ProvidableCompositionLocal<T> extends androidx.compose.runtime.CompositionLocal<T> {
    public static final int $stable = 0;

    static {
            return
    }

    public ProvidableCompositionLocal(kotlin.jvm.functions.Function0<? extends T> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    private final androidx.compose.runtime.ValueHolder<T> valueHolderOf(androidx.compose.runtime.ProvidedValue<T> r3) {
            r2 = this;
            boolean r0 = r3.isDynamic$runtime_release()
            if (r0 == 0) goto L26
            androidx.compose.runtime.DynamicValueHolder r0 = new androidx.compose.runtime.DynamicValueHolder
            androidx.compose.runtime.MutableState r1 = r3.getState$runtime_release()
            if (r1 != 0) goto L20
            java.lang.Object r1 = r3.getValue()
            androidx.compose.runtime.SnapshotMutationPolicy r3 = r3.getMutationPolicy$runtime_release()
            if (r3 != 0) goto L1c
            androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
        L1c:
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r3)
        L20:
            r0.<init>(r1)
            androidx.compose.runtime.ValueHolder r0 = (androidx.compose.runtime.ValueHolder) r0
            goto L55
        L26:
            kotlin.jvm.functions.Function1 r0 = r3.getCompute$runtime_release()
            if (r0 == 0) goto L38
            androidx.compose.runtime.ComputedValueHolder r0 = new androidx.compose.runtime.ComputedValueHolder
            kotlin.jvm.functions.Function1 r3 = r3.getCompute$runtime_release()
            r0.<init>(r3)
            androidx.compose.runtime.ValueHolder r0 = (androidx.compose.runtime.ValueHolder) r0
            goto L55
        L38:
            androidx.compose.runtime.MutableState r0 = r3.getState$runtime_release()
            if (r0 == 0) goto L4a
            androidx.compose.runtime.DynamicValueHolder r0 = new androidx.compose.runtime.DynamicValueHolder
            androidx.compose.runtime.MutableState r3 = r3.getState$runtime_release()
            r0.<init>(r3)
            androidx.compose.runtime.ValueHolder r0 = (androidx.compose.runtime.ValueHolder) r0
            goto L55
        L4a:
            androidx.compose.runtime.StaticValueHolder r0 = new androidx.compose.runtime.StaticValueHolder
            java.lang.Object r3 = r3.getEffectiveValue$runtime_release()
            r0.<init>(r3)
            androidx.compose.runtime.ValueHolder r0 = (androidx.compose.runtime.ValueHolder) r0
        L55:
            return r0
    }

    public abstract androidx.compose.runtime.ProvidedValue<T> defaultProvidedValue$runtime_release(T r1);

    public final androidx.compose.runtime.ProvidedValue<T> provides(T r1) {
            r0 = this;
            androidx.compose.runtime.ProvidedValue r1 = r0.defaultProvidedValue$runtime_release(r1)
            return r1
    }

    public final androidx.compose.runtime.ProvidedValue<T> providesComputed(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.CompositionLocalAccessorScope, ? extends T> r10) {
            r9 = this;
            androidx.compose.runtime.ProvidedValue r8 = new androidx.compose.runtime.ProvidedValue
            r1 = r9
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r5 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public final androidx.compose.runtime.ProvidedValue<T> providesDefault(T r1) {
            r0 = this;
            androidx.compose.runtime.ProvidedValue r1 = r0.defaultProvidedValue$runtime_release(r1)
            androidx.compose.runtime.ProvidedValue r1 = r1.ifNotAlreadyProvided$runtime_release()
            return r1
    }

    @Override // androidx.compose.runtime.CompositionLocal
    public androidx.compose.runtime.ValueHolder<T> updatedStateOf$runtime_release(androidx.compose.runtime.ProvidedValue<T> r4, androidx.compose.runtime.ValueHolder<T> r5) {
            r3 = this;
            boolean r0 = r5 instanceof androidx.compose.runtime.DynamicValueHolder
            r1 = 0
            if (r0 == 0) goto L1c
            boolean r0 = r4.isDynamic$runtime_release()
            if (r0 == 0) goto L19
            r1 = r5
            androidx.compose.runtime.DynamicValueHolder r1 = (androidx.compose.runtime.DynamicValueHolder) r1
            androidx.compose.runtime.MutableState r5 = r1.getState()
            java.lang.Object r0 = r4.getEffectiveValue$runtime_release()
            r5.setValue(r0)
        L19:
            androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
            goto L4d
        L1c:
            boolean r0 = r5 instanceof androidx.compose.runtime.StaticValueHolder
            if (r0 == 0) goto L3a
            boolean r0 = r4.isStatic$runtime_release()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r4.getEffectiveValue$runtime_release()
            androidx.compose.runtime.StaticValueHolder r5 = (androidx.compose.runtime.StaticValueHolder) r5
            java.lang.Object r2 = r5.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L37
            r1 = r5
        L37:
            androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
            goto L4d
        L3a:
            boolean r0 = r5 instanceof androidx.compose.runtime.ComputedValueHolder
            if (r0 == 0) goto L4d
            kotlin.jvm.functions.Function1 r0 = r4.getCompute$runtime_release()
            androidx.compose.runtime.ComputedValueHolder r5 = (androidx.compose.runtime.ComputedValueHolder) r5
            kotlin.jvm.functions.Function1 r2 = r5.getCompute()
            if (r0 != r2) goto L4b
            r1 = r5
        L4b:
            androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
        L4d:
            if (r1 != 0) goto L53
            androidx.compose.runtime.ValueHolder r1 = r3.valueHolderOf(r4)
        L53:
            return r1
    }
}
