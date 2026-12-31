package androidx.compose.runtime;
/* compiled from: ValueHolders.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001e\u0012\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0006HÆ\u0003J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/ComputedValueHolder;", "T", "Landroidx/compose/runtime/ValueHolder;", "compute", "Lkotlin/Function1;", "Landroidx/compose/runtime/CompositionLocalAccessorScope;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "getCompute", "()Lkotlin/jvm/functions/Function1;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "readValue", "map", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)Ljava/lang/Object;", "toProvided", "Landroidx/compose/runtime/ProvidedValue;", "local", "Landroidx/compose/runtime/CompositionLocal;", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComputedValueHolder<T> implements androidx.compose.runtime.ValueHolder<T> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> compute;

    static {
            return
    }

    public ComputedValueHolder(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.CompositionLocalAccessorScope, ? extends T> r1) {
            r0 = this;
            r0.<init>()
            r0.compute = r1
            return
    }

    public static /* synthetic */ androidx.compose.runtime.ComputedValueHolder copy$default(androidx.compose.runtime.ComputedValueHolder r0, kotlin.jvm.functions.Function1 r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r1 = r0.compute
        L6:
            androidx.compose.runtime.ComputedValueHolder r0 = r0.copy(r1)
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> component1() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r0 = r1.compute
            return r0
    }

    public final androidx.compose.runtime.ComputedValueHolder<T> copy(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.CompositionLocalAccessorScope, ? extends T> r2) {
            r1 = this;
            androidx.compose.runtime.ComputedValueHolder r0 = new androidx.compose.runtime.ComputedValueHolder
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.runtime.ComputedValueHolder
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.runtime.ComputedValueHolder r4 = (androidx.compose.runtime.ComputedValueHolder) r4
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r1 = r3.compute
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r4 = r4.compute
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> getCompute() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r0 = r1.compute
            return r0
    }

    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r0 = r1.compute
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.runtime.ValueHolder
    public T readValue(androidx.compose.runtime.PersistentCompositionLocalMap r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r0 = r1.compute
            java.lang.Object r2 = r0.invoke(r2)
            return r2
    }

    @Override // androidx.compose.runtime.ValueHolder
    public androidx.compose.runtime.ProvidedValue<T> toProvided(androidx.compose.runtime.CompositionLocal<T> r10) {
            r9 = this;
            androidx.compose.runtime.ProvidedValue r8 = new androidx.compose.runtime.ProvidedValue
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r6 = r9.compute
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComputedValueHolder(compute="
            r0.<init>(r1)
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r1 = r2.compute
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
