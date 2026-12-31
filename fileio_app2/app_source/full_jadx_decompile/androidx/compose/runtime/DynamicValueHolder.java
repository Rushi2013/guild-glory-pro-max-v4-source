package androidx.compose.runtime;
/* compiled from: ValueHolders.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/DynamicValueHolder;", "T", "Landroidx/compose/runtime/ValueHolder;", "state", "Landroidx/compose/runtime/MutableState;", "(Landroidx/compose/runtime/MutableState;)V", "getState", "()Landroidx/compose/runtime/MutableState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "readValue", "map", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)Ljava/lang/Object;", "toProvided", "Landroidx/compose/runtime/ProvidedValue;", "local", "Landroidx/compose/runtime/CompositionLocal;", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DynamicValueHolder<T> implements androidx.compose.runtime.ValueHolder<T> {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState<T> state;

    static {
            return
    }

    public DynamicValueHolder(androidx.compose.runtime.MutableState<T> r1) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            return
    }

    public static /* synthetic */ androidx.compose.runtime.DynamicValueHolder copy$default(androidx.compose.runtime.DynamicValueHolder r0, androidx.compose.runtime.MutableState r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            androidx.compose.runtime.MutableState<T> r1 = r0.state
        L6:
            androidx.compose.runtime.DynamicValueHolder r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.runtime.MutableState<T> component1() {
            r1 = this;
            androidx.compose.runtime.MutableState<T> r0 = r1.state
            return r0
    }

    public final androidx.compose.runtime.DynamicValueHolder<T> copy(androidx.compose.runtime.MutableState<T> r2) {
            r1 = this;
            androidx.compose.runtime.DynamicValueHolder r0 = new androidx.compose.runtime.DynamicValueHolder
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.runtime.DynamicValueHolder
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.runtime.DynamicValueHolder r4 = (androidx.compose.runtime.DynamicValueHolder) r4
            androidx.compose.runtime.MutableState<T> r1 = r3.state
            androidx.compose.runtime.MutableState<T> r4 = r4.state
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final androidx.compose.runtime.MutableState<T> getState() {
            r1 = this;
            androidx.compose.runtime.MutableState<T> r0 = r1.state
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.runtime.MutableState<T> r0 = r1.state
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.runtime.ValueHolder
    public T readValue(androidx.compose.runtime.PersistentCompositionLocalMap r1) {
            r0 = this;
            androidx.compose.runtime.MutableState<T> r1 = r0.state
            java.lang.Object r1 = r1.getValue()
            return r1
    }

    @Override // androidx.compose.runtime.ValueHolder
    public androidx.compose.runtime.ProvidedValue<T> toProvided(androidx.compose.runtime.CompositionLocal<T> r10) {
            r9 = this;
            androidx.compose.runtime.ProvidedValue r8 = new androidx.compose.runtime.ProvidedValue
            androidx.compose.runtime.MutableState<T> r5 = r9.state
            r6 = 0
            r7 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DynamicValueHolder(state="
            r0.<init>(r1)
            androidx.compose.runtime.MutableState<T> r1 = r2.state
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
